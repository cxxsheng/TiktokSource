package com.dragon.reader.lib.util;

import com.dragon.reader.lib.parserlevel.model.RawData;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public final class RawDataExKt {
    public static final int getTextLength(List<? extends RawData> list) {
        int length;
        int i = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                CharSequence charSequence = ((RawData) it.next()).text;
                if (charSequence != null) {
                    length = charSequence.length();
                } else {
                    length = 0;
                }
                i += length;
            }
        }
        return i;
    }
}
