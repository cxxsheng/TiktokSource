package com.ss.android.ugc.aweme.contact.ui;

import X.C0BH0;
import X.C0XNL;
import X.C19330710dC;
import X.InterfaceC19332310dS;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BigContactGuideViewNew extends FrameLayout implements InterfaceC19332310dS {
    public final int a;
    public final Lazy b;
    public final Lazy c;
    public C19330710dC d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final List<C0BH0> h;

    @Override // X.InterfaceC19332310dS
    public final View LIZ() {
        return this;
    }

    public C19330710dC getBindParam() {
        return this.d;
    }

    public final int getTheme() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final View getBtnContact() {
        return (View) this.b.getValue();
    }

    private final View getBtnContactContainer() {
        return (View) this.c.getValue();
    }

    private final String getEnterFrom() {
        String str;
        C19330710dC c19330710dC = this.d;
        if (c19330710dC == null || (str = c19330710dC.LIZ) == null) {
            return "";
        }
        return str;
    }

    private final String getEnterMethod() {
        String str;
        C19330710dC c19330710dC = this.d;
        if (c19330710dC == null || (str = c19330710dC.LJFF) == null) {
            return "";
        }
        return str;
    }

    private final ImageView getIvContactBig() {
        return (ImageView) this.e.getValue();
    }

    private final DmtTextView getTvContactText() {
        return (DmtTextView) this.g.getValue();
    }

    private final DmtTextView getTvFindFriend() {
        return (DmtTextView) this.f.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            TrackerAttributionWrapper.LIZLLL("big_contact_show", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideViewNew", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideViewNew", "onAttachedToWindow", "()V", "0");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10dF
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (this.a.isShown()) {
                        TrackerAttributionWrapper.LIZLLL("big_contact_show", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideViewNew", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideViewNew$onAttachedToWindow$1", "onGlobalLayout", "()V", "0");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC19332310dS
    public void setContactImageVisibility(int i) {
        ImageView ivContactBig = getIvContactBig();
        if (ivContactBig != null) {
            ivContactBig.setVisibility(i);
        }
    }

    @Override // X.InterfaceC19332310dS
    public void setContactTextSize(float f) {
        DmtTextView tvContactText = getTvContactText();
        if (tvContactText != null) {
            tvContactText.setTextSize(f);
        }
    }

    @Override // X.InterfaceC19332310dS
    public void setFindFriendVisibility(int i) {
        DmtTextView tvFindFriend = getTvFindFriend();
        if (tvFindFriend != null) {
            tvFindFriend.setVisibility(i);
        }
    }

    @Override // X.InterfaceC19332310dS
    public void setOnCheckContactClick(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        View btnContactContainer = getBtnContactContainer();
        if (btnContactContainer != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnContactContainer, new ALambdaS888S0100000_4(action, (Function0<Unit>) 172));
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.ui.BigContactGuideViewNew", "com_ss_android_ugc_aweme_contact_ui_BigContactGuideViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C19330710dC c19330710dC) {
        float f;
        ConstraintLayout.LayoutParams layoutParams;
        this.d = c19330710dC;
        if (!((ArrayList) this.h).isEmpty()) {
            f = c19330710dC.LIZIZ;
        } else {
            f = c19330710dC.LIZJ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._36n_res_0x7f0ac381);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.verticalBias = f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        if (this.a == 2) {
            ImageView ivContactBig = getIvContactBig();
            if (ivContactBig != null) {
                ivContactBig.setImageResource(R.drawable.__res_0x7f0816a2);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._10w_res_0x7f0ab5fb);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._10v_res_0x7f0ab5fa);
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097));
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cgm);
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigContactGuideViewNew(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 172));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 173));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 174));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 176));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 175));
        this.h = new ArrayList();
        TiktokSkinHelper.isNightMode();
        View.inflate(context, R.layout.__res_0x7f0d0a91, this);
        EventBusWrapper.register(this);
        View btnContactContainer = getBtnContactContainer();
        if (btnContactContainer != null) {
            ViewExtentionKt.LIZ(btnContactContainer);
        }
        DmtTextView tvFindFriend = getTvFindFriend();
        if (tvFindFriend != null) {
            String stringValue = SettingsManager.getInstance().getStringValue("setting_other_way_to_add_friends", "更多添加朋友的方式");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            tvFindFriend.setText(stringValue);
        }
        DmtTextView tvFindFriend2 = getTvFindFriend();
        if (tvFindFriend2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, tvFindFriend2, new ALambdaS511S0200000_38(context, this, 26));
        }
        View btnContactContainer2 = getBtnContactContainer();
        if (btnContactContainer2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnContactContainer2, new ALambdaS511S0200000_38(this, context, 27));
        }
    }
}
