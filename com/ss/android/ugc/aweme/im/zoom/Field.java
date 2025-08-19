package com.ss.android.ugc.aweme.im.zoom;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class Field {
    public final Class<?> LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public final Object LIZ(Object obj) {
        try {
            java.lang.reflect.Field field = (java.lang.reflect.Field) this.LIZJ.getValue();
            if (field != null) {
                return field.get(obj);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.zo.fie1", "g", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public Field(Class<?> clazz, String name) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = clazz;
        this.LIZIZ = name;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 191));
    }

    public final void LIZIZ(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        try {
            java.lang.reflect.Field field = (java.lang.reflect.Field) this.LIZJ.getValue();
            if (field != null) {
                field.set(obj, obj2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.zo.fie1", "se", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
