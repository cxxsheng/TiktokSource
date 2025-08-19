package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.db.wrapper.ICursor;
import java.util.Collection;

/* loaded from: classes37.dex */
public interface ICommonUtil {
    String LLLLIIL(Collection<?> collection, String str);

    String Z1(String str, Collection collection);

    long addProperty(long j, long j2);

    int[] c1();

    long convertToKB(long j);

    int getCursorIntValue(ICursor iCursor, int i, String str);

    long getCursorLongValue(ICursor iCursor, int i, String str);

    long getCursorLongValue(ICursor iCursor, String str);

    long getLong(String str);

    long getLong(String str, long j);

    String getSafeString(String str);

    boolean hasProperty(long j, long j2);

    boolean isStrangerSyncOptimization();

    long removeProperty(long j, long j2);
}
