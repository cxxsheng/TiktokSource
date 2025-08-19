package com.ss.android.ugc.aweme.im.compatible;

import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class RipsChatRoomFullScreenFragmentCompanion {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(337));

    @JvmStatic
    public static final void LIZ(PopupWindow popupWindow) {
        ((List) LIZ.getValue()).add(new WeakReference(popupWindow));
    }
}
