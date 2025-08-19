package com.ss.android.ugc.incentive_social.sendgold.vm;

import X.C1048603wf;
import X.C1157360g79;
import X.C1311400k7b;
import X.C2184971AWm;
import X.C818150VwQ;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS182S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SendGoldAnimPresenter extends C818150VwQ {
    public static final /* synthetic */ int s = 0;
    public Fragment a;
    public VideoItemParams b;
    public int c;
    public ConstraintLayout d;
    public SmartImageView f;
    public SmartImageView g;
    public SmartImageView h;
    public C1048603wf i;
    public String p;
    public final int[] e = {4, 5, 6};
    public final ArrayList<ImageView> j = new ArrayList<>();
    public final ArrayList<Integer> k = new ArrayList<>();
    public final ArrayList<Integer> l = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<Integer> f14044m = new ArrayList<>();
    public final ArrayList<Integer> n = new ArrayList<>();
    public ArrayList<Float> o = new ArrayList<>();
    public final Lazy q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(572));
    public final AObjectS182S0100000_46 r = new AObjectS182S0100000_46(this, 237);

    public final void W() {
        Iterator<ImageView> it = this.j.iterator();
        while (it.hasNext()) {
            ImageView next = it.next();
            next.clearAnimation();
            next.setVisibility(8);
        }
        T();
    }

    public final void T() {
        Iterator<ImageView> it = this.j.iterator();
        while (it.hasNext()) {
            ImageView next = it.next();
            next.clearAnimation();
            ConstraintLayout constraintLayout = this.d;
            if (constraintLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(constraintLayout, next);
            }
        }
        this.j.clear();
    }

    public final void V() {
        SmartImageView smartImageView = this.f;
        if (smartImageView != null) {
            smartImageView.clearAnimation();
        }
        SmartImageView smartImageView2 = this.g;
        if (smartImageView2 != null) {
            smartImageView2.clearAnimation();
        }
        SmartImageView smartImageView3 = this.h;
        if (smartImageView3 != null) {
            smartImageView3.clearAnimation();
        }
        SmartImageView smartImageView4 = this.f;
        if (smartImageView4 != null) {
            smartImageView4.setVisibility(8);
        }
        SmartImageView smartImageView5 = this.g;
        if (smartImageView5 != null) {
            smartImageView5.setVisibility(8);
        }
        SmartImageView smartImageView6 = this.h;
        if (smartImageView6 != null) {
            smartImageView6.setVisibility(8);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C1311400k7b c1311400k7b;
        QLiveData<C2184971AWm> qLiveData;
        super.observeVM(fragment);
        this.a = fragment;
        if (fragment != null && (c1311400k7b = (C1311400k7b) this.q.getValue()) != null && (qLiveData = c1311400k7b.a) != null) {
            qLiveData.observe(fragment, this.r);
        }
    }

    public final void Z(boolean z) {
        this.c = 0;
        V();
        W();
        C1048603wf c1048603wf = this.i;
        if (c1048603wf != null) {
            c1048603wf.clearAnimation();
        }
        if (z) {
            C1048603wf c1048603wf2 = this.i;
            if (c1048603wf2 != null) {
                c1048603wf2.setVisibility(8);
            }
            this.i = null;
            return;
        }
        C1048603wf c1048603wf3 = this.i;
        if (c1048603wf3 == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(c1048603wf3, new Runnable() { // from class: X.057d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1048603wf c1048603wf4 = this.a.i;
                if (c1048603wf4 != null) {
                    c1048603wf4.setVisibility(8);
                }
                this.a.i = null;
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.03wf] */
    public final void Y(View view) {
        final Context context;
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null && (context = constraintLayout.getContext()) != null && this.i == null) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            int screenWidth = (UIUtils.getScreenWidth(context) - rect.left) + UnitUtils.dp2px(4.0d);
            int statusBarHeight = (rect.top - UIUtils.getStatusBarHeight(context)) + UnitUtils.dp2px(2.0d);
            final AttributeSet attributeSet = null;
            final int i = 0;
            this.i = new ConstraintLayout(context, attributeSet, i) { // from class: X.03wf
                @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.ui.TipsView", "com_ss_android_ugc_incentive_social_sendgold_ui_TipsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, attributeSet, i);
                    Intrinsics.checkNotNullParameter(context, "context");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14db, this, true);
                }
            };
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.topToTop = 0;
            layoutParams.endToEnd = 0;
            layoutParams.setMargins(0, statusBarHeight, screenWidth, 0);
            ConstraintLayout constraintLayout2 = this.d;
            if (constraintLayout2 != null) {
                constraintLayout2.addView(this.i, layoutParams);
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            C1048603wf c1048603wf = this.i;
            if (c1048603wf != null) {
                c1048603wf.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            C1048603wf c1048603wf2 = this.i;
            if (c1048603wf2 != null) {
                int iIntValue = Integer.valueOf(c1048603wf2.getMeasuredWidth()).intValue();
                C1048603wf c1048603wf3 = this.i;
                if (c1048603wf3 != null) {
                    c1048603wf3.setPivotX(iIntValue);
                }
                C1048603wf c1048603wf4 = this.i;
                if (c1048603wf4 != null) {
                    c1048603wf4.setPivotY(UnitUtils.dp2px(21.0d));
                }
            }
            C1048603wf c1048603wf5 = this.i;
            if (c1048603wf5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1048603wf5, new ACListenerS40S0100000_2(this, 4459));
            }
            C1048603wf c1048603wf6 = this.i;
            if (c1048603wf6 != null) {
                c1048603wf6.setVisibility(8);
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        String str;
        Object settingsByKey;
        String str2;
        Object settingsByKey2;
        String str3;
        Object settingsByKey3;
        String str4;
        Object settingsByKey4;
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.b = videoItemParams;
        this.d = (ConstraintLayout) getQuery().find(R.id.j30).view();
        this.f = (SmartImageView) getQuery().find(R.id.j32).view();
        this.g = (SmartImageView) getQuery().find(R.id.j33).view();
        this.h = (SmartImageView) getQuery().find(R.id.j31).view();
        SmartImageView smartImageView = this.f;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        SmartImageView smartImageView2 = this.g;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(8);
        }
        SmartImageView smartImageView3 = this.h;
        if (smartImageView3 != null) {
            smartImageView3.setVisibility(8);
        }
        SmartImageView smartImageView4 = this.f;
        if (smartImageView4 != null) {
            ILuckyDogCommonSettingsService settingsService = C1157360g79.LIZ().getSettingsService();
            if (settingsService != null && (settingsByKey4 = settingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.effect_config.balance_low_coin")) != null && (settingsByKey4 instanceof String)) {
                str4 = (String) settingsByKey4;
            } else {
                str4 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/effect_balance_low_coin.png";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str4);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(smartImageView4);
            lightenImageRequestBuilderLoad.display();
        }
        SmartImageView smartImageView5 = this.g;
        if (smartImageView5 != null) {
            ILuckyDogCommonSettingsService settingsService2 = C1157360g79.LIZ().getSettingsService();
            if (settingsService2 != null && (settingsByKey3 = settingsService2.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.effect_config.balance_middle_coin")) != null && (settingsByKey3 instanceof String)) {
                str3 = (String) settingsByKey3;
            } else {
                str3 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/effect_balance_middle_coin.png";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str3);
            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad2.into(smartImageView5);
            lightenImageRequestBuilderLoad2.display();
        }
        SmartImageView smartImageView6 = this.h;
        if (smartImageView6 != null) {
            ILuckyDogCommonSettingsService settingsService3 = C1157360g79.LIZ().getSettingsService();
            if (settingsService3 != null && (settingsByKey2 = settingsService3.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.effect_config.balance_high_coin")) != null && (settingsByKey2 instanceof String)) {
                str2 = (String) settingsByKey2;
            } else {
                str2 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/effect_balance_high_coin.png";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str2);
            lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad3.into(smartImageView6);
            lightenImageRequestBuilderLoad3.display();
        }
        ILuckyDogCommonSettingsService settingsService4 = C1157360g79.LIZ().getSettingsService();
        if (settingsService4 != null && (settingsByKey = settingsService4.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.panel_config.coin")) != null && (settingsByKey instanceof String)) {
            str = (String) settingsByKey;
        } else {
            str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/panel_effect_coin.png";
        }
        this.p = str;
    }

    public final void X(int i) {
        Context context;
        T();
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null && (context = constraintLayout.getContext()) != null) {
            int iDp2px = UnitUtils.dp2px(28.0d);
            int screenWidth = UIUtils.getScreenWidth(context);
            float fDp2px = (screenWidth + UnitUtils.dp2px(-18.0d)) / 2;
            float fDp2px2 = UnitUtils.dp2px(301.0d);
            this.k.clear();
            this.l.clear();
            this.o.clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        double[] dArr = {-93.0d, -27.0d, -5.0d, 59.0d, 83.0d, 123.0d};
                        double[] dArr2 = {323.0d, 272.0d, 342.0d, 261.0d, 335.0d, 295.0d};
                        int i2 = 0;
                        do {
                            arrayList.add(Double.valueOf(dArr[i2]));
                            i2++;
                        } while (i2 < 6);
                        int i3 = 0;
                        do {
                            arrayList2.add(Double.valueOf(dArr2[i3]));
                            i3++;
                        } while (i3 < 6);
                        this.o = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(4.0f), Float.valueOf(3.0f), Float.valueOf(5.0f));
                    }
                } else {
                    double[] dArr3 = {-89.0d, -43.0d, -3.0d, 71.0d, 99.0d};
                    double[] dArr4 = {327.0d, 274.0d, 346.0d, 272.0d, 322.0d};
                    int i4 = 0;
                    do {
                        arrayList.add(Double.valueOf(dArr3[i4]));
                        i4++;
                    } while (i4 < 5);
                    int i5 = 0;
                    do {
                        arrayList2.add(Double.valueOf(dArr4[i5]));
                        i5++;
                    } while (i5 < 5);
                    this.o = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(4.0f), Float.valueOf(3.0f));
                }
            } else {
                double[] dArr5 = {-67.0d, -45.0d, 57.0d, 73.0d};
                double[] dArr6 = {332.0d, 283.0d, 332.0d, 275.0d};
                int i6 = 0;
                do {
                    arrayList.add(Double.valueOf(dArr5[i6]));
                    i6++;
                } while (i6 < 4);
                int i7 = 0;
                do {
                    arrayList2.add(Double.valueOf(dArr6[i7]));
                    i7++;
                } while (i7 < 4);
                this.o = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(3.0f));
            }
            int i8 = this.e[i];
            for (int i9 = 0; i9 < i8; i9++) {
                this.k.add(Integer.valueOf((UnitUtils.dp2px(((Number) arrayList.get(i9)).doubleValue() - 14) + screenWidth) / 2));
                ArrayList<Integer> arrayList3 = this.l;
                Object obj = arrayList2.get(i9);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                arrayList3.add(Integer.valueOf(UnitUtils.dp2px(((Number) obj).doubleValue())));
            }
            int i10 = this.e[i];
            for (int i11 = 0; i11 < i10; i11++) {
                SmartImageView smartImageView = new SmartImageView(context);
                this.j.add(smartImageView);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iDp2px, iDp2px);
                layoutParams.bottomToBottom = 0;
                layoutParams.endToEnd = 0;
                layoutParams.setMargins(0, 0, (int) fDp2px, (int) fDp2px2);
                ConstraintLayout constraintLayout2 = this.d;
                if (constraintLayout2 != null) {
                    constraintLayout2.addView(smartImageView, layoutParams);
                }
                smartImageView.setVisibility(8);
                String str = this.p;
                if (str != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                }
            }
        }
    }

    public static Animator U(View view, long j, float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (view != null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", f, f2), ObjectAnimator.ofFloat(view, "scaleY", f, f2));
            animatorSet.setDuration(j);
        }
        return animatorSet;
    }
}
