package com.ss.android.ugc.aweme.fund.redpacket.preview;

import X.AbstractC2184481AUp;
import X.C08WG;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C23435090c;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0200000_28;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.roundcorner.RoundCornerFrameLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketCoverPreviewActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int w = 0;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;

    /* renamed from: t, reason: collision with root package name */
    public VideoPlayHelper f10290t;
    public float u;
    public AbstractC2184481AUp v;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 577));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 578));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10289m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 576));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 574));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 570));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 573));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 571));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 572));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 579));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "red_packet_send";
    }

    public final void closePanel() {
        AbstractC2184481AUp abstractC2184481AUp = this.v;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIIIIZZ();
        }
        this.v = null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        AbstractC2184481AUp abstractC2184481AUp = this.v;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIILJJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        AbstractC2184481AUp abstractC2184481AUp = this.v;
        if (abstractC2184481AUp != null && !abstractC2184481AUp.LJIILLIIL()) {
            return;
        }
        finish();
        overridePendingTransition(0, R.anim.__res_0x7f0101b8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AbstractC2184481AUp abstractC2184481AUp = this.v;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIIIIZZ();
        }
        VideoPlayHelper videoPlayHelper = this.f10290t;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        RoundCornerFrameLayout roundCornerFrameLayout = (RoundCornerFrameLayout) this.f10289m.getValue();
        Intrinsics.checkNotNullExpressionValue(roundCornerFrameLayout, "<get-rpContainer>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundCornerFrameLayout, new ACListenerS40S0200000_28(roundCornerFrameLayout, this, 9));
        DuxImageView duxImageView = (DuxImageView) this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(duxImageView, "<get-backIv>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 585));
        AbstractC2184481AUp abstractC2184481AUp = this.v;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        VideoPlayHelper videoPlayHelper = this.f10290t;
        if (videoPlayHelper != null) {
            videoPlayHelper.LIZLLL();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.pre2.RedPacketCoverPreviewActivity", "com_ss_android_ugc_aweme_fund_redpacket_preview_RedPacketCoverPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fun.red.pre2.RedPacketCoverPreviewActivity", "com_ss_android_ugc_aweme_fund_redpacket_preview_RedPacketCoverPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    public final boolean X3(MotionEvent ev) {
        AbstractC2184481AUp abstractC2184481AUp;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.u = ev.getY();
        } else if (action == 1) {
            float y = ev.getY();
            float f = this.u;
            if (y - f > 25.0f) {
                AbstractC2184481AUp abstractC2184481AUp2 = this.v;
                if (abstractC2184481AUp2 != null) {
                    abstractC2184481AUp2.LJIJI();
                }
            } else if (f - ev.getY() > 25.0f && (abstractC2184481AUp = this.v) != null) {
                abstractC2184481AUp.LJIJ();
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = this.d.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = RedPacketCoverPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0150);
        overridePendingTransition(R.anim.__res_0x7f0101b7, 0);
        this.e = getIntent().getStringExtra("extra_cover_id");
        this.f = getIntent().getStringExtra("extra_cover_url");
        this.g = getIntent().getStringExtra("extra_video_addr");
        this.h = getIntent().getStringExtra("extra_effect_key");
        this.i = getIntent().getStringExtra("extra_cover_desc");
        this.j = getIntent().getStringExtra("extra_cover_sub_title");
        ViewGroup.LayoutParams layoutParams = ((View) this.k.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, UIUtils.getStatusBarHeight(this), 0, 0);
        ((TextView) this.l.getValue()).getPaint().setFakeBoldText(true);
        String str = this.f;
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(str);
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams((ImageView) this.n.getValue());
            frescoLoadParams.LIZLLL = this.f;
            frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
            frescoLoadParams.LJJIIJ = getDrawable(R.drawable.im_red_packet_card_bg);
            frescoLoadParams.setCallerId("cause_RedPacketCoverPreviewActivity");
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        }
        String str2 = this.g;
        if (str2 != null && str2.length() != 0) {
            Intrinsics.checkNotNull(str2);
            ((View) this.s.getValue()).setVisibility(0);
            VideoPlayHelper videoPlayHelper = new VideoPlayHelper(String.valueOf(str2.hashCode()));
            videoPlayHelper.LIZIZ((KeepSurfaceTextureView) this.s.getValue(), str2);
            videoPlayHelper.LJI(true);
            this.f10290t = videoPlayHelper;
            videoPlayHelper.LJ();
        }
        TextView textView = (TextView) this.p.getValue();
        if (textView != null) {
            String strLIZJ = this.i;
            if (strLIZJ == null || strLIZJ.length() == 0) {
                strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114821);
            }
            textView.setText(strLIZJ);
        }
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        this.p.getValue();
        redPacketUtils.getClass();
        View viewFindViewById = findViewById(R.id.oal);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        new C08WG(this, (ViewGroup) viewFindViewById, this.j, true);
        new ALambdaS877S0100000_46(this, 575).invoke();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RedPacketCoverPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
