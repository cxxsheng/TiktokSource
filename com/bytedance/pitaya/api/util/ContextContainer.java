package com.bytedance.pitaya.api.util;

import X.InterfaceC1257520iih;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ContextContainer {
    public static final ContextContainer INSTANCE = new ContextContainer();
    public static WeakReference<Context> LIZ;
    public static InterfaceC1257520iih LIZIZ;

    public final Context getContext() {
        Context context;
        WeakReference<Context> weakReference = LIZ;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<Context> weakReference2 = LIZ;
            if (weakReference2 == null) {
                return null;
            }
            return weakReference2.get();
        }
        InterfaceC1257520iih interfaceC1257520iih = LIZIZ;
        if (interfaceC1257520iih == null || (context = interfaceC1257520iih.getContext()) == null) {
            return null;
        }
        INSTANCE.setContext(context);
        return context;
    }

    public final void setContext(Context context) {
        WeakReference<Context> weakReference;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference<Context> weakReference2 = LIZ;
        if (weakReference2 != null && weakReference2.get() != null) {
            return;
        }
        if (context instanceof Application) {
            weakReference = new WeakReference<>(((ContextWrapper) context).getBaseContext());
        } else {
            weakReference = new WeakReference<>(context);
        }
        LIZ = weakReference;
    }
}
