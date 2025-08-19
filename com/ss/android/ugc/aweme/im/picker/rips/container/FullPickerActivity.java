package com.ss.android.ugc.aweme.im.picker.rips.container;

import X.C0LUB;
import X.C0LUG;
import X.C0MQE;
import X.C0MRH;
import X.C1123620fEj;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1841160xu3;
import X.C1841180xu5;
import X.C1841250xuC;
import X.C1842000xvP;
import X.C1842040xvT;
import X.C1842120xvb;
import X.C1843620xy1;
import X.C572400MQh;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FullPickerActivity extends BaseImSlideActivity {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "PickerTestActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.pic.ri.con.FullPickerActivity", "com_ss_android_ugc_aweme_im_picker_rips_container_FullPickerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.pic.ri.con.FullPickerActivity", "com_ss_android_ugc_aweme_im_picker_rips_container_FullPickerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = FullPickerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1642);
        View viewFindViewById = findViewById(R.id.tcs);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        IMViewExtKt.LJII(viewFindViewById, StatusBarUtil.getStatusBarHeight());
        C1841160xu3 c1841160xu3 = new C1841160xu3();
        C1841250xuC c1841250xuC = new C1841250xuC(null, null, null, null, 1023);
        c1841250xuC.LIZLLL = null;
        c1841160xu3.LIZJ = c1841250xuC;
        c1841160xu3.LJ = new C1843620xy1("测试标题", null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        c1841160xu3.LIZ = new C0MQE(CollectionsKt__CollectionsJVMKt.listOf(new C1123620fEj("多tab页面1", CollectionsKt__CollectionsKt.listOf((Object[]) new C572400MQh[]{new C572400MQh("子tab页面1", CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new C1842000xvP(), null, null, new C0LUB<C1842040xvT, C1842120xvb>() { // from class: X.0xvU
            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZ(C0LUJ c0luj, C1842040xvT c1842040xvT, Continuation<? super C1842120xvb> continuation) {
                C1842040xvT c1842040xvT2 = c1842040xvT;
                return new C1842120xvb(String.valueOf(c1842040xvT2.LIZ), String.valueOf(c1842040xvT2.LIZ), c1842040xvT2, new C1842150xve((UrlModel) null, (C1838640xpz) null, c1842040xvT2.LIZIZ, c1842040xvT2.LIZJ, (C1838600xpv) null, 50), 112);
            }
        }, 0, 0, 118)), null, null, 12), new C572400MQh("子tab页面2", CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new C1842000xvP(), null, null, new C0LUB<C1842040xvT, C1842120xvb>() { // from class: X.0xvU
            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZ(C0LUJ c0luj, C1842040xvT c1842040xvT, Continuation<? super C1842120xvb> continuation) {
                C1842040xvT c1842040xvT2 = c1842040xvT;
                return new C1842120xvb(String.valueOf(c1842040xvT2.LIZ), String.valueOf(c1842040xvT2.LIZ), c1842040xvT2, new C1842150xve((UrlModel) null, (C1838640xpz) null, c1842040xvT2.LIZIZ, c1842040xvT2.LIZJ, (C1838600xpv) null, 50), 112);
            }
        }, 0, 0, 118)), null, null, 12)}))), null, 14);
        C0MRH.LIZ(this, new C1841180xu5(c1841160xu3));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FullPickerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
