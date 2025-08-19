package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C039G;
import X.C0I72;
import X.C0O4K;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.experiment.DixintongOptExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class MADixintongMobComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MADixintongMobComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            try {
                if (((Boolean) DixintongOptExperiment.LIZ.getValue()).booleanValue()) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ex.dix1", "opopt", "java/lang/Throwable", ProfileManager.VERSION);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (C0I72.LIZJ == null) {
                    try {
                        C0I72.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.e9where.analysis.sdk.ApiAgent");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.pla25.mai5.dix", "mdixtondit1sd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                if (C0I72.LIZLLL == null) {
                    try {
                        C0I72.LIZLLL = C0I72.LIZJ.getMethod("onResume", Context.class);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tet.pla25.mai5.dix", "mdixtondit1sd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return;
                    }
                }
                if (C0I72.LIZ == null) {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(ApplicationHolder.getApplication(), "dixintong_ditui_sdk", 0);
                    C0I72.LIZ = sharedPreferences;
                    C0I72.LIZIZ = sharedPreferences.getInt("dixintong_ditui_launch_times", 0);
                }
                int i2 = C0I72.LIZIZ;
                C0I72.LIZIZ = i2 + 1;
                if (i2 < 10) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C0I72.LIZLLL, null, new Object[]{activity});
                    } catch (IllegalAccessException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.tet.pla25.mai5.dix", "mdixtondit1sd", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    } catch (InvocationTargetException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ho.tet.pla25.mai5.dix", "mdixtondit1sd", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ho.tet.pla25.mai5.dix", "mdixtondit1sd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    }
                    SharedPreferences.Editor editorEdit = C0I72.LIZ.edit();
                    editorEdit.putInt("dixintong_ditui_launch_times", C0I72.LIZIZ);
                    editorEdit.apply();
                }
            }
        }
    }
}
