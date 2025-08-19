package com.ss.android.ugc.aweme.homepage.dialog_monitor;

import X.C502710Jgo;
import X.C824910WHm;
import X.C824920WHn;
import X.C828150WTy;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ui.UserActionConsumer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;

/* loaded from: classes14.dex */
public final class DialogMonitorSDKV2 {
    public static volatile boolean LIZ;
    public static UserActionConsumer LIZIZ;
    public static C828150WTy LIZJ;
    public static int LIZLLL = -1;
    public static final CoroutineScope LJ = CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("DialogMonitorSDKV2").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C502710Jgo(CoroutineExceptionHandler.Key)));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(428));

    public static boolean LIZ(View view) {
        String name = view.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "PopupDecorView", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.dia10.DialogMonitorSDKV2", "trcat1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Activity LIZJ(Window window) {
        Context context;
        if (window.getContext() instanceof ContextThemeWrapper) {
            Context context2 = window.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
            context = ((ContextWrapper) context2).getBaseContext();
        } else {
            context = window.getContext();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return ActivityStack.getValidTopActivity();
    }

    public static String LIZIZ(View view) {
        TextView textView;
        CharSequence text;
        String string;
        if (view instanceof ViewGroup) {
            Iterator<View> it = new C824920WHn((ViewGroup) view).iterator();
            while (true) {
                C824910WHm c824910WHm = (C824910WHm) it;
                if (!c824910WHm.hasNext()) {
                    break;
                }
                String strLIZIZ = LIZIZ((View) c824910WHm.next());
                if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                    return strLIZIZ;
                }
            }
        } else {
            if (!(view instanceof TextView) || (textView = (TextView) view) == null || !ViewExtensionsKt.isVisibile(textView) || (text = textView.getText()) == null || (string = text.toString()) == null || StringsKt__StringsKt.isBlank(string)) {
                break;
            }
            return string;
        }
        return null;
    }
}
