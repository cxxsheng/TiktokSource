package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view;

import X.C0FUK;
import X.C0XNL;
import X.C394760FTb;
import X.C395020FUb;
import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class CommonSubscribeSubcategoryChannelView extends ConstraintLayout {
    public static final /* synthetic */ int l = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;

    private final DuxRadio getLeftCheckLightView() {
        return (DuxRadio) this.i.getValue();
    }

    private final DuxRadio getLeftCheckView() {
        return (DuxRadio) this.g.getValue();
    }

    private final View getLeftClickView() {
        return (View) this.c.getValue();
    }

    private final SmartImageView getLeftIconView() {
        return (SmartImageView) this.a.getValue();
    }

    private final DuxTextView getLeftTitleView() {
        return (DuxTextView) this.e.getValue();
    }

    private final DuxRadio getRightCheckLightView() {
        return (DuxRadio) this.j.getValue();
    }

    private final DuxRadio getRightCheckView() {
        return (DuxRadio) this.h.getValue();
    }

    private final View getRightClickView() {
        return (View) this.d.getValue();
    }

    private final SmartImageView getRightIconView() {
        return (SmartImageView) this.b.getValue();
    }

    private final DuxTextView getRightTitleView() {
        return (DuxTextView) this.f.getValue();
    }

    public final DuxRadio D1(int i) {
        if (i == 0) {
            if (this.k) {
                return getLeftCheckView();
            }
            return getLeftCheckLightView();
        }
        if (this.k) {
            return getRightCheckView();
        }
        return getRightCheckLightView();
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.v.CommonSubscribeSubcategoryChannelView", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_view_CommonSubscribeSubcategoryChannelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void I1(Subcategory subcategory) {
        SubscribeChannel subscribeChannel;
        DuxRadio duxRadioD1;
        SubscribeChannel subscribeChannel2;
        List<SubscribeChannel> channelList = subcategory.getChannelList();
        if (channelList != null && (subscribeChannel2 = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(channelList, 0)) != null) {
            boolean zLIZLLL = C394760FTb.LIZLLL(subscribeChannel2);
            DuxRadio duxRadioD12 = D1(0);
            if (duxRadioD12 != null) {
                duxRadioD12.setChecked(zLIZLLL);
            }
        }
        List<SubscribeChannel> channelList2 = subcategory.getChannelList();
        if (channelList2 != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(channelList2, 1)) != null) {
            boolean zLIZLLL2 = C394760FTb.LIZLLL(subscribeChannel);
            DuxRadio duxRadioD13 = D1(1);
            if (duxRadioD13 != null) {
                duxRadioD13.setChecked(zLIZLLL2);
            }
            if (subcategory.isButtonLinkage() && (duxRadioD1 = D1(0)) != null) {
                if (zLIZLLL2) {
                    duxRadioD1.setEnabled(false);
                    duxRadioD1.setChecked(true);
                } else {
                    duxRadioD1.setEnabled(true);
                }
            }
        }
    }

    public final void L1(Subcategory subcategory, boolean z) {
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        List<SubscribeChannel> channelList = subcategory.getChannelList();
        if (channelList == null) {
            return;
        }
        if (channelList.size() > 1 && C394760FTb.LIZJ(subcategory)) {
            if (z) {
                ViewExtensionsKt.LJIIIIZZ(this);
            }
            I1(subcategory);
        } else {
            if (z) {
                ViewExtensionsKt.makeGone(this);
            }
            I1(subcategory);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribeSubcategoryChannelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 151));
        this.b = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 156));
        this.c = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 150));
        this.d = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 155));
        this.e = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 152));
        this.f = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 157));
        this.g = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 149));
        this.h = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 154));
        this.i = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 148));
        this.j = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 153));
        this.k = true;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d1548, this);
        if (UIUtils.getScreenWidth(context) < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            DuxTextView leftTitleView = getLeftTitleView();
            if (leftTitleView != null) {
                leftTitleView.setTextSize(1, 15.0f);
            }
            DuxTextView rightTitleView = getRightTitleView();
            if (rightTitleView != null) {
                rightTitleView.setTextSize(1, 15.0f);
            }
        }
    }

    public final void H1(Subcategory subcategory, String sceneTag, boolean z, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        this.k = z;
        List<SubscribeChannel> channelList = subcategory.getChannelList();
        if (channelList != null && channelList.size() > 1) {
            E1(subcategory, sceneTag, 0, function1);
            E1(subcategory, sceneTag, 1, function1);
        }
    }

    public final void E1(Subcategory subcategory, String str, int i, Function1<? super Integer, Unit> function1) {
        SmartImageView rightIconView;
        DuxTextView rightTitleView;
        View rightClickView;
        List<SubscribeChannel> channelList = subcategory.getChannelList();
        if (channelList == null) {
            return;
        }
        SubscribeChannel subscribeChannel = channelList.get(i);
        ACListenerS1S0201000_2 aCListenerS1S0201000_2 = new ACListenerS1S0201000_2(i, this, function1, 29);
        if (i == 0) {
            rightIconView = getLeftIconView();
        } else {
            rightIconView = getRightIconView();
        }
        if (rightIconView != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(C0FUK.LIZIZ);
            rightIconView.setCircleOptions(builderNewBuilder.build());
            C395020FUb c395020FUb = C395020FUb.LIZ;
            boolean z = this.k;
            c395020FUb.getClass();
            C395020FUb.LJFF(rightIconView, z);
            C395020FUb.LIZJ(rightIconView, subscribeChannel.getIconUrl(), str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightIconView, aCListenerS1S0201000_2);
        }
        if (i == 0) {
            rightTitleView = getLeftTitleView();
        } else {
            rightTitleView = getRightTitleView();
        }
        if (rightTitleView != null) {
            rightTitleView.setText(subscribeChannel.getTextDesc());
            if (!this.k) {
                C395020FUb.LIZ.getClass();
                C395020FUb.LIZ(rightTitleView);
            }
        }
        if (i == 0) {
            rightClickView = getLeftClickView();
        } else {
            rightClickView = getRightClickView();
        }
        if (rightClickView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightClickView, aCListenerS1S0201000_2);
        }
        DuxRadio duxRadioD1 = D1(i);
        if (duxRadioD1 != null) {
            ViewExtensionsKt.LJIIIIZZ(duxRadioD1);
        }
    }
}
