package com.ss.android.ugc.aweme.contact.ui;

import X.C0BDA;
import X.C0BH0;
import X.C0XNL;
import X.C19330710dC;
import X.C19343610fH;
import X.C289700BGz;
import X.C901003Xh;
import X.InterfaceC19332310dS;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class BigContactGuideView extends FrameLayout implements InterfaceC19332310dS {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final List<C0BDA> d;
    public C19330710dC e;
    public final List<C0BH0> f;
    public final Lazy g;

    @Override // X.InterfaceC19332310dS
    public final View LIZ() {
        return this;
    }

    @Override // X.InterfaceC19332310dS
    public void setContactImageVisibility(int i) {
    }

    @Override // X.InterfaceC19332310dS
    public void setContactTextSize(float f) {
    }

    @Override // X.InterfaceC19332310dS
    public void setFindFriendVisibility(int i) {
    }

    public C19330710dC getBindParam() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final View getBtnContact() {
        return (View) this.a.getValue();
    }

    private final View getBtnContactContainer() {
        return (View) this.b.getValue();
    }

    private final String getEnterFrom() {
        String str;
        C19330710dC c19330710dC = this.e;
        if (c19330710dC == null || (str = c19330710dC.LIZ) == null) {
            return "";
        }
        return str;
    }

    private final String getEnterMethod() {
        String str;
        C19330710dC c19330710dC = this.e;
        if (c19330710dC == null || (str = c19330710dC.LJFF) == null) {
            return "";
        }
        return str;
    }

    private final List<C0BH0> getInstalledPlatformPkgList() {
        return (List) this.g.getValue();
    }

    private final RoundCornerFrameLayout getThirdPlatformContainer() {
        return (RoundCornerFrameLayout) this.c.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            TrackerAttributionWrapper.LIZLLL("big_contact_show", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideView", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideView", "onAttachedToWindow", "()V", "0");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10dE
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (this.a.isShown()) {
                        TrackerAttributionWrapper.LIZLLL("big_contact_show", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideView", "com.ss.android.ugc.aweme.contact.ui.BigContactGuideView$onAttachedToWindow$1", "onGlobalLayout", "()V", "0");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    }
                }
            });
        }
    }

    public final void LJ() {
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3_f_res_0x7f0ac442);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060080));
        }
        Iterator<C0BDA> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    public final void LIZLLL(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._35f_res_0x7f0ac350);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, i, 0, 0);
        }
    }

    @Override // X.InterfaceC19332310dS
    public void setOnCheckContactClick(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        View btnContactContainer = getBtnContactContainer();
        if (btnContactContainer != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnContactContainer, new ALambdaS888S0100000_4(action, (Function0<Unit>) 171));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.ui.BigContactGuideView", "com_ss_android_ugc_aweme_contact_ui_BigContactGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String str) {
        String enterMethod = getEnterMethod();
        if (StringsKt__StringsKt.isBlank(enterMethod)) {
            enterMethod = "empty_page";
        }
        if (Intrinsics.areEqual(str, "com.tencent.mm")) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            C289700BGz.LIZ((Activity) context, "weixin", getEnterFrom(), enterMethod);
        } else {
            if (!Intrinsics.areEqual(str, "com.tencent.mobileqq")) {
                return;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            C289700BGz.LIZ((Activity) context2, "qq", getEnterFrom(), enterMethod);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigContactGuideView(Context context) {
        RoundCornerFrameLayout thirdPlatformContainer;
        SimpleDraweeView simpleDraweeView;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 168));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 169));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 171));
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(context, 170));
        TiktokSkinHelper.isNightMode();
        View.inflate(context, R.layout.__res_0x7f0d0a90, this);
        String strLIZJ = C19343610fH.LIZIZ.LIZLLL().LIZJ();
        if (strLIZJ != null && strLIZJ.length() > 0 && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.msy)) != null) {
            simpleDraweeView.setImageURI(strLIZJ);
        }
        EventBusWrapper.register(this);
        View btnContactContainer = getBtnContactContainer();
        if (btnContactContainer != null) {
            ViewExtentionKt.LIZ(btnContactContainer);
        }
        View btnContactContainer2 = getBtnContactContainer();
        if (btnContactContainer2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnContactContainer2, new ALambdaS511S0200000_38(this, context, 24));
        }
        RoundCornerFrameLayout thirdPlatformContainer2 = getThirdPlatformContainer();
        if (thirdPlatformContainer2 != null) {
            thirdPlatformContainer2.setRadius(C901003Xh.LIZ(12.0f));
        }
        if (getInstalledPlatformPkgList().isEmpty() && (thirdPlatformContainer = getThirdPlatformContainer()) != null) {
            thirdPlatformContainer.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    public final void LIZIZ(C19330710dC c19330710dC) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        float f;
        ConstraintLayout.LayoutParams layoutParams2;
        String str;
        this.e = c19330710dC;
        List<String> list = c19330710dC.LIZLLL;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            layoutParams = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Iterator it2 = getInstalledPlatformPkgList().iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((C0BH0) next2).LIZ, next)) {
                        if (next2 != null) {
                            arrayList.add(next2);
                        }
                    }
                }
            }
        }
        int i = c19330710dC.LJ;
        int size = arrayList.size();
        ArrayList<C0BH0> arrayListSubList = arrayList;
        if (i < size) {
            arrayListSubList = arrayList.subList(0, i);
        }
        if (((ArrayList) this.f).size() == arrayListSubList.size()) {
            Iterator it3 = ((ArrayList) this.f).iterator();
            z = false;
            int i2 = 0;
            while (it3.hasNext()) {
                Object next3 = it3.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = ((C0BH0) next3).LIZ;
                C0BH0 c0bh0 = (C0BH0) CollectionsKt___CollectionsKt.getOrNull(arrayListSubList, i2);
                if (c0bh0 != null) {
                    str = c0bh0.LIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str2, str)) {
                    z = true;
                }
                i2 = i3;
            }
        } else {
            z = true;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3_f_res_0x7f0ac442);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            ((ArrayList) this.f).clear();
            for (C0BH0 c0bh02 : arrayListSubList) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0BDA c0bda = new C0BDA(context);
                c0bda.LIZ(c0bh02);
                ViewExtensionFunctionsKt.onDebounceClick(500L, c0bda, new ALambdaS511S0200000_38(this, c0bh02, 25));
                ((ArrayList) this.d).add(c0bda);
                viewGroup.addView(c0bda, new ViewGroup.LayoutParams(-1, -2));
            }
            ((ArrayList) this.f).addAll(arrayListSubList);
        }
        int iDp2px = UnitUtils.dp2px(((ArrayList) this.f).size() > 1 ? 8 : 0);
        viewGroup.setPadding(0, iDp2px, 0, iDp2px);
        RoundCornerFrameLayout thirdPlatformContainer = getThirdPlatformContainer();
        if (thirdPlatformContainer != null) {
            ViewExtentionKt.LIZIZ(thirdPlatformContainer, !((ArrayList) this.f).isEmpty());
        }
        C19330710dC c19330710dC2 = this.e;
        if (c19330710dC2 != null) {
            if (!((ArrayList) this.f).isEmpty()) {
                f = c19330710dC2.LIZIZ;
            } else {
                f = c19330710dC2.LIZJ;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._36n_res_0x7f0ac381);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.verticalBias = f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            }
        }
    }
}
