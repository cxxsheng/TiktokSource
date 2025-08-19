package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui;

import X.C0XNL;
import X.C1BUX;
import X.C782350Ufm;
import X.C862203Ij;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.DoubleCardTextEntranceConfig;
import com.ss.android.ugc.aweme.homepage.config.HomePageUIConfigProcessorImpl;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DoubleCardTextEntranceStageView extends BaseTabStageView {
    public final DoubleCardTextEntranceConfig f;
    public final DoubleCardEntranceStageView g;
    public final DuxTextView h;

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public DoubleCardTextEntranceConfig getConfig() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final boolean LIZ() {
        return this.g.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LIZIZ() {
        this.g.LIZIZ();
        super.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJFF(Function0<Unit> function0) {
        this.g.LJFF(new ALambdaS851S0100000_20(function0, (Function0<? extends ViewModelStoreOwner>) 271));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJI(Function0<Unit> function0) {
        this.g.LJI(new ALambdaS851S0100000_20(function0, (Function0<? extends ViewModelStoreOwner>) 272));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.ent.bot34.ui.DoubleCardTextEntranceStageView", "com_ss_android_ugc_aweme_c2recommend_entrance_bottomtab_ui_DoubleCardTextEntranceStageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DoubleCardTextEntranceStageView(Context context, DoubleCardTextEntranceConfig config) {
        IHomePageUIConfigProcessor iHomePageUIConfigProcessorLIZ;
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
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageUIConfigProcessor.class, false);
        if (serviceFromMap != null) {
            iHomePageUIConfigProcessorLIZ = (IHomePageUIConfigProcessor) serviceFromMap;
        } else {
            iHomePageUIConfigProcessorLIZ = HomePageUIConfigProcessorImpl.LIZ();
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (viewModel2 = bottomTabAbility2.getViewModel()) != null && (mutableLiveData2 = viewModel2.a) != null && (value = mutableLiveData2.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setGravity(17);
        DoubleCardEntranceStageView doubleCardEntranceStageView = new DoubleCardEntranceStageView(context, getConfig().LJI, true);
        this.g = doubleCardEntranceStageView;
        linearLayout.addView(doubleCardEntranceStageView);
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
        iHomePageUIConfigProcessorLIZ.v3(duxTextView);
        duxTextView.setTypeface(duxTextView.getTypeface(), 1);
        duxTextView.setTextColor(C1BUX.LIZIZ.LIZIZ(Boolean.FALSE, zBooleanValue, true));
        duxTextView.setText(getConfig().LJII);
        this.h = duxTextView;
        linearLayout.addView(duxTextView);
        addView(linearLayout);
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(lifecycleOwner, new C862203Ij(new ALambdaS904S0100000_20(this, 105)));
        }
    }
}
