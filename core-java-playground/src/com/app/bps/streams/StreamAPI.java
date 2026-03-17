package com.app.bps.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPI {

	public static void main(String[] args) {

		List<String> list = Arrays.asList("A", "B", "C", "D", "E", "A");
		List<String> nextList = Arrays.asList("F", "G", "H");
 
        //allMatch
		boolean allMatch = list.stream().allMatch(s -> list.contains(s));
		System.out.println("allMatch:" + allMatch);
		//allMatch
		boolean anyMatch = list.stream().anyMatch(s -> s.equals("E"));
		System.out.println("anyMatch:" + anyMatch);
		//noneMatch
		boolean noneMatch = list.stream().noneMatch(s -> s.equals("F"));
		System.out.println("noneMatch:" + noneMatch);
        //findFirst 
		Optional<String> findFirst = list.stream().findFirst();
		System.out.println("findFirst:" + findFirst.orElse(null));
        //findAny
		Optional<String> findAny = list.stream().findAny();
		System.out.println("findAny:" + findAny.orElse(null));
        //max
		Optional<String> max = list.stream().max(String::compareTo);
		System.out.println("max:" + max.orElse(null));
        //min 
		Optional<String> min = list.stream().min(String::compareTo);
		System.out.println("min:" + min.orElse(null));
		//count
		long count = list.stream().count();
		System.out.println("count:" + count);
        //limit
		Stream<String> limit = list.stream().limit(3);
		System.out.println("limit:" + limit.toList());
		//skip
		Stream<String> skip = list.stream().skip(3);
		System.out.println("skip:" + skip.toList());
        //distinct
		Stream<String> distinct = list.stream().distinct();
		System.out.println("distinct:" + distinct.toList());
        //filter 
		Stream<String> filter = list.stream().filter(f -> !f.equals("A"));
		System.out.println("filter:"+filter.toList());
       //map 
		Stream<String> map = list.stream().map(m -> m.toLowerCase());
		System.out.println("filter:"+map.toList());
		//sorted
		Stream<String> sorted=list.stream().sorted();
		System.out.println("sorted:"+sorted.toList() );
		//peek
		List<String> peek=list.stream().map(m -> m.toLowerCase())  
				                .peek(n->System.out.println("peek:"+n+"  "))
				                .toList();		
		//sortedComparator
		Stream<String> sortedComparator=list.stream().sorted(Comparator.naturalOrder());
		System.out.println("sortedComparator:"+sortedComparator.toList() );		
		//concat
        Stream<String>	concat=Stream.concat(list.stream(), nextList.stream());
        System.out.println("concat:"+concat.toList());
		//colelct
        List<String> colelct= list.stream().map(m -> m.toLowerCase()).collect(Collectors.toList());
		System.out.println("colelct:"+colelct);
		//empty
        Stream empty=Stream.empty();
        System.out.println("emepty:"+empty+" empty count: "+empty.count());
        //flatMap
        List<List<String>> listOfLists=Arrays.asList(list,nextList);
        Stream<String> flatMap=listOfLists.stream().flatMap(List::stream);
        System.out.println("flatMap:"+flatMap.toList());
        //of T
        Stream<String> of=Stream.of("Z");
        System.out.println("of:"+of.toList());
        //of T...
        Stream<String> ofValues=Stream.of("X","Y","Z");
        System.out.println("ofValues:"+ofValues.toList());
        //ofNullable
        List<String> listWithNull = Arrays.asList("A", null, "B", null, "C");
        Stream<String> ofNullable=listWithNull.stream().flatMap(Stream::ofNullable);
        System.out.println("ofNullable:"+ofNullable.toList());
       
        
	}

}
