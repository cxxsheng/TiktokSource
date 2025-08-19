package com.ss.android.ugc.aweme.lancet;

import androidx.collection.RenamedSimpleArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes.dex */
public class SimpleArrayMapLancet {
    public static Field mArrayField;
    public static Field mBaseCacheField;
    public static Field mBaseCacheSizeField;
    public static Field mHashesField;
    public static Field mTwiceBaseCacheField;
    public static Field mTwiceBaseCacheSizeField;
    public static final AtomicBoolean sHasInited = new AtomicBoolean(false);
    public static int sMapBaseSize;

    public static void initMapFields() throws NoSuchFieldException, SecurityException {
        if (!sHasInited.compareAndSet(false, true)) {
            return;
        }
        try {
            Field declaredField = RenamedSimpleArrayMap.class.getDeclaredField("BASE_SIZE");
            declaredField.setAccessible(true);
            sMapBaseSize = ((Integer) declaredField.get(null)).intValue();
            Field declaredField2 = RenamedSimpleArrayMap.class.getDeclaredField("mTwiceBaseCache");
            mTwiceBaseCacheField = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = RenamedSimpleArrayMap.class.getDeclaredField("mTwiceBaseCacheSize");
            mTwiceBaseCacheSizeField = declaredField3;
            declaredField3.setAccessible(true);
            Field declaredField4 = RenamedSimpleArrayMap.class.getDeclaredField("mBaseCache");
            mBaseCacheField = declaredField4;
            declaredField4.setAccessible(true);
            Field declaredField5 = RenamedSimpleArrayMap.class.getDeclaredField("mBaseCacheSize");
            mBaseCacheSizeField = declaredField5;
            declaredField5.setAccessible(true);
            Field declaredField6 = RenamedSimpleArrayMap.class.getDeclaredField("mHashes");
            mHashesField = declaredField6;
            declaredField6.setAccessible(true);
            Field declaredField7 = RenamedSimpleArrayMap.class.getDeclaredField("mArray");
            mArrayField = declaredField7;
            declaredField7.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.sim20", "inmafie1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void allocArraysLancet(int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Origin.callVoid();
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.sim20", "all6arr6la", "java/lang/ClassCastException", ProfileManager.VERSION);
            protectSimpleArrayMap(This.get(), i);
        }
    }

    public static void protectSimpleArrayMap(Object obj, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        initMapFields();
        int i2 = sMapBaseSize;
        if (i2 <= 0) {
            return;
        }
        try {
            if (i != i2 * 2) {
                if (i == i2) {
                    Field field = mBaseCacheField;
                    if (field != null) {
                        field.set(null, null);
                    }
                    Field field2 = mBaseCacheSizeField;
                    if (field2 != null) {
                        field2.set(null, 0);
                    }
                }
            } else {
                Field field3 = mTwiceBaseCacheField;
                if (field3 != null) {
                    field3.set(null, null);
                }
                Field field4 = mTwiceBaseCacheSizeField;
                if (field4 != null) {
                    field4.set(null, 0);
                }
            }
            Field field5 = mHashesField;
            if (field5 != null) {
                field5.set(obj, new int[i]);
            }
            Field field6 = mArrayField;
            if (field6 != null) {
                field6.set(obj, new Object[i << 1]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.sim20", "pro14simarma", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
