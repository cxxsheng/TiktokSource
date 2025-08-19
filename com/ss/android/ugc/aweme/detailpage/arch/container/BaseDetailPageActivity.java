package com.ss.android.ugc.aweme.detailpage.arch.container;

import X.AbstractC1224890hs4;
import X.C05CR;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseDetailPageActivity extends AmeSSActivity implements QViewModelOwner {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 49));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 48));
    public final ViewModelProvider.NewInstanceFactory c = new ViewModelProvider.NewInstanceFactory();

    public abstract VideoCutDetailBusinessComponent X3();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return this.c;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C05CR c05cr = (C05CR) this.a.getValue();
        Boolean state = Boolean.TRUE;
        c05cr.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        c05cr.b.setValue(state);
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.det41.arc.con.BaseDetailPageActivity", "com_ss_android_ugc_aweme_detailpage_arch_container_BaseDetailPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        AbstractC1224890hs4 abstractC1224890hs4 = (AbstractC1224890hs4) this.b.getValue();
        abstractC1224890hs4.a.getLifecycle().addObserver(abstractC1224890hs4);
        abstractC1224890hs4.b.init(abstractC1224890hs4.LIZIZ(), abstractC1224890hs4.a);
        abstractC1224890hs4.b.bind(abstractC1224890hs4.LIZIZ().getClass(), null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, abstractC1224890hs4.b.rootView());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(final int i, final int i2, final Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        C05CR c05cr = (C05CR) this.a.getValue();
        Object obj = new Object(i, i2, intent) { // from class: X.084S
            public final int LIZ;
            public final int LIZIZ;
            public final Intent LIZJ;

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (!(obj2 instanceof C084S)) {
                    return false;
                }
                C084S c084s = (C084S) obj2;
                return this.LIZ == c084s.LIZ && this.LIZIZ == c084s.LIZIZ && Intrinsics.areEqual(this.LIZJ, c084s.LIZJ);
            }

            public final int hashCode() {
                int i3 = ((this.LIZ * 31) + this.LIZIZ) * 31;
                Intent intent2 = this.LIZJ;
                return i3 + (intent2 == null ? 0 : intent2.hashCode());
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ActivityResultBean(requestCode=");
                sb.append(this.LIZ);
                sb.append(", resultCode=");
                sb.append(this.LIZIZ);
                sb.append(", data=");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = i;
                this.LIZIZ = i2;
                this.LIZJ = intent;
            }
        };
        c05cr.getClass();
        c05cr.a.setValue(obj);
        SceneContextTracker.pop(zPush);
    }
}
