package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes37.dex */
public class RangeList implements Serializable {
    public transient Comparator<Range> comparator = new Comparator<Range>(this) { // from class: com.bytedance.im.core.model.RangeList.1
        @Override // java.util.Comparator
        public final int compare(Range range, Range range2) {
            long j = range.start;
            long j2 = range2.start;
            if (j < j2) {
                return -1;
            }
            if (j == j2) {
                return 0;
            }
            return 1;
        }
    };

    @SerializedName("list")
    public List<Range> ranges;

    public synchronized boolean isRangeListNullOrEmpty() {
        return isListEmpty(this.ranges);
    }

    public RangeList() {
    }

    public synchronized Range getMaxRange() {
        if (!isListEmpty(this.ranges)) {
            return this.ranges.get(r1.size() - 1);
        }
        return null;
    }

    public synchronized Range getMinRange() {
        if (!isListEmpty(this.ranges)) {
            return this.ranges.get(0);
        }
        return null;
    }

    public final synchronized String toString() {
        String string;
        List<Range> list = this.ranges;
        if (list != null) {
            string = list.toString();
        } else {
            string = "[]";
        }
        return string;
    }

    public synchronized RangeList copy() {
        RangeList rangeList;
        rangeList = new RangeList(new ArrayList());
        List<Range> list = this.ranges;
        if (list != null) {
            Iterator<Range> it = list.iterator();
            while (it.hasNext()) {
                rangeList.ranges.add(it.next().copy());
            }
        }
        return rangeList;
    }

    public RangeList(List<Range> list) {
        this.ranges = list;
    }

    public static <T> boolean isListEmpty(Collection<T> collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    public synchronized boolean check(long j) {
        if (isListEmpty(this.ranges)) {
            return false;
        }
        for (Range range : this.ranges) {
            if (range.start <= j && j <= range.end) {
                return true;
            }
        }
        return false;
    }

    public synchronized void merge(Range range) {
        if (!range.isValid()) {
            return;
        }
        if (isListEmpty(this.ranges)) {
            ArrayList arrayList = new ArrayList();
            this.ranges = arrayList;
            arrayList.add(range);
            return;
        }
        this.ranges.add(range);
        Collections.sort(this.ranges, this.comparator);
        LinkedList linkedList = new LinkedList();
        for (Range range2 : this.ranges) {
            if (!linkedList.isEmpty() && ((Range) linkedList.getLast()).end + 1 >= range2.start) {
                ((Range) linkedList.getLast()).end = Math.max(((Range) linkedList.getLast()).end, range2.end);
            } else {
                linkedList.add(range2);
            }
        }
        this.ranges = linkedList;
    }
}
