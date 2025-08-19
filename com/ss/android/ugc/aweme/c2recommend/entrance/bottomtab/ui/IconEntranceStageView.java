package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui;

import X.C0XNL;
import X.C782350Ufm;
import X.C862303Ik;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.IconEntranceConfig;
import com.ss.android.ugc.aweme.homepage.ui.view.antiburn.AntiBurnDuxImageView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class IconEntranceStageView extends BaseTabStageView {
    public final IconEntranceConfig f;
    public final AntiBurnDuxImageView g;

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public IconEntranceConfig getConfig() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJI(Function0<Unit> function0) {
        function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJFF(Function0<Unit> function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.ent.bot34.ui.IconEntranceStageView", "com_ss_android_ugc_aweme_c2recommend_entrance_bottomtab_ui_IconEntranceStageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IconEntranceStageView(Context context, IconEntranceConfig config) {
        boolean zBooleanValue;
        LifecycleOwner lifecycleOwner;
        IHomeBottomTabAbility bottomTabAbility;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        C782350Ufm viewModel2;
        MutableLiveData<Boolean> mutableLiveData2;
        Boolean value;
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f = config;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(iRoundToInt, iRoundToInt));
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (viewModel2 = bottomTabAbility2.getViewModel()) != null && (mutableLiveData2 = viewModel2.a) != null && (value = mutableLiveData2.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        AntiBurnDuxImageView antiBurnDuxImageView = new AntiBurnDuxImageView(context, null, 6, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(antiBurnDuxImageView, layoutParams);
        antiBurnDuxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (zBooleanValue) {
            antiBurnDuxImageView.setImageDrawable(getConfig().LJIIIIZZ);
        } else {
            antiBurnDuxImageView.setImageDrawable(getConfig().LJIIIZ);
        }
        this.g = antiBurnDuxImageView;
        addView(antiBurnDuxImageView);
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(lifecycleOwner, new C862303Ik(new ALambdaS904S0100000_20(this, 106)));
        }
    }
}
