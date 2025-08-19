package com.bytedance.nita.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public interface NitaViewFactory {
    View inflate(Context context, ViewGroup viewGroup, int i);

    String name();

    public static final class DefaultImpls {
        public static String name(NitaViewFactory nitaViewFactory) {
            String simpleName = nitaViewFactory.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "this::class.java.simpleName");
            return simpleName;
        }
    }
}
