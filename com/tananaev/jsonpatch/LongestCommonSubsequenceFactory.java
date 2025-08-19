package com.tananaev.jsonpatch;

import java.util.List;

/* loaded from: classes21.dex */
public class LongestCommonSubsequenceFactory {
    public <T> int findStartIndex(List<T> list, List<T> list2) {
        for (int i = 0; i < list2.size(); i++) {
            if (checkEquals(list, list2, i)) {
                return i;
            }
        }
        return -1;
    }

    public <T> List<T> search(List<T> list, List<T> list2) {
        if (list.size() > list2.size()) {
            return subsearch(list2, list);
        }
        return subsearch(list, list2);
    }

    private <T> List<T> subsearch(List<T> list, List<T> list2) {
        if (list.isEmpty()) {
            return list;
        }
        int size = list2.size() - list.size();
        for (int i = 0; i <= size; i++) {
            if (checkEquals(list, list2, i)) {
                return list;
            }
        }
        List<T> listSubsearch = subsearch(list.subList(0, list.size() - 1), list2);
        List<T> listSubsearch2 = subsearch(list.subList(1, list.size()), list2);
        if (listSubsearch2.size() > listSubsearch.size()) {
            return listSubsearch2;
        }
        return listSubsearch;
    }

    private <T> boolean checkEquals(List<T> list, List<T> list2, int i) {
        boolean z = true;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (z && list.get(i2).equals(list2.get(i2 + i))) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
