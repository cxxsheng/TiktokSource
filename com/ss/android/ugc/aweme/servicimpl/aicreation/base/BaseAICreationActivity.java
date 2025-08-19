package com.ss.android.ugc.aweme.servicimpl.aicreation.base;

import X.C1E8G;
import X.InterfaceC425230Gf8;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class BaseAICreationActivity extends AmeSSActivity implements C1E8G {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 506));

    @Override // X.C1E8G
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.ba.BaseAICreationActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_base_BaseAICreationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ((InterfaceC425230Gf8) this.a.getValue()).LIZJ(newBase);
        super.attachBaseContext(((InterfaceC425230Gf8) this.a.getValue()).LIZIZ(newBase));
        ((InterfaceC425230Gf8) this.a.getValue()).LIZ(newBase);
        SceneContextTracker.pop(zPush);
    }
}
