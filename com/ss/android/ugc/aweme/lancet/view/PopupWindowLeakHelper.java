package com.ss.android.ugc.aweme.lancet.view;

import X.AnonymousClass1463;
import X.C893080Ytz;
import android.content.Context;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PopupWindowLeakHelper {
    public static final PopupWindowLeakHelper INSTANCE = new PopupWindowLeakHelper();
    public static final Lazy popupWindowContext$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(467));

    private final Field getPopupWindowContext() {
        return (Field) popupWindowContext$delegate.getValue();
    }

    public final void tryRegisterPopupOwner(PopupWindow popupWindow) {
        Field popupWindowContext;
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        PopupWindowLeakOpt popupWindowLeakOpt = PopupWindowLeakOpt.INSTANCE;
        if (popupWindowLeakOpt.getEnable() && (popupWindowContext = getPopupWindowContext()) != null) {
            try {
                Object obj = popupWindowContext.get(popupWindow);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.content.Context");
                Context context = (Context) obj;
                if (context instanceof AppCompatActivity) {
                    if (popupWindowLeakOpt.getForAll()) {
                        INSTANCE.registerObserverInternal((AppCompatActivity) context, popupWindow);
                    } else if (popupWindowLeakOpt.getForDetail() && (context instanceof AnonymousClass1463)) {
                        INSTANCE.registerObserverInternal((AppCompatActivity) context, popupWindow);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.v.PopupWindowLeakHelper", "tryRegisterPopupOwner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private final void registerObserverInternal(AppCompatActivity appCompatActivity, PopupWindow popupWindow) {
        LifecycleOwner lifecycleOwnerLIZLLL = C893080Ytz.LIZLLL(appCompatActivity);
        lifecycleOwnerLIZLLL.getLifecycle().addObserver(new AutoDismissPopupObserver(lifecycleOwnerLIZLLL.getLifecycle(), popupWindow));
    }
}
