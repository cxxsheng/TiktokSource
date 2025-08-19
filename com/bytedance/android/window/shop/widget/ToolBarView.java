package com.bytedance.android.window.shop.widget;

import X.AbstractC615260Nxx;
import X.C047Y;
import X.C0XNL;
import X.C284780AzB;
import X.C337620D5h;
import X.C606710NkA;
import X.C606780NkH;
import X.C606790NkI;
import X.C606840NkN;
import X.C612340NtF;
import X.C615120Nxj;
import X.C615160Nxn;
import X.C615190Nxq;
import X.C615240Nxv;
import X.C615250Nxw;
import X.C615330Ny4;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS27S0200000_14;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS359S0200000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.popup.WindowPopupContentGroup;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ToolBarView extends ConstraintLayout {
    public Function1<? super WindowLayoutType, Unit> a;
    public Function2<? super String, ? super Map<String, String>, Unit> b;
    public Function1<? super String, Unit> c;
    public LifecycleOwner d;
    public Disposable e;
    public SortBarView f;
    public ConstraintLayout g;
    public SimpleDraweeView h;
    public LinearLayout i;
    public C606840NkN j;
    public View k;

    public final Disposable getDisposable() {
        return this.e;
    }

    public final Function2<String, Map<String, String>, Unit> getDoEventAction() {
        return this.b;
    }

    public final Function1<String, Unit> getFilterTypeChangeCB() {
        return this.c;
    }

    public final Function1<WindowLayoutType, Unit> getLayoutChangeCallback() {
        return this.a;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.d;
    }

    public final WindowLayoutType getCurrentLayoutType() {
        C606840NkN c606840NkN = this.j;
        if (c606840NkN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarVO");
            c606840NkN = null;
        }
        return c606840NkN.k;
    }

    public final SortBarView getSortBarView() {
        SortBarView sortBarView = this.f;
        if (sortBarView != null) {
            return sortBarView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sortBarView");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void E1() {
        C284780AzB c284780AzB;
        C606840NkN c606840NkN = this.j;
        if (c606840NkN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarVO");
            c606840NkN = null;
        }
        List<C284780AzB> list = c606840NkN.l;
        if (list != null && (c284780AzB = (C284780AzB) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS359S0200000_6(this, c284780AzB, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            this.e = SchedulerUtilKt.io2main(observableCreate).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, LivePhotoEditExperiments.DEFAULT), 106));
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_i_res_0x7f0acae7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setSortBarView((SortBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_x_res_0x7f0acace);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_y_res_0x7f0acacf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_m_res_0x7f0acaeb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_z_res_0x7f0acad0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    public final WindowPopupContentGroup getHintPopupContentGroup() {
        C284780AzB c284780AzB;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C615330Ny4(PageSessionHandleDelay.DEFAULT));
        C615250Nxw c615250Nxw = new C615250Nxw(-2, -2, 11, 0, 0, 7, true, -13026492, new C615160Nxn(8.0f, 8.0f, 8.0f, 8.0f));
        AbstractC615260Nxx[] abstractC615260NxxArr = new AbstractC615260Nxx[3];
        abstractC615260NxxArr[0] = new C612340NtF(new C615120Nxj(12));
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        C615160Nxn c615160Nxn = C615160Nxn.LJ;
        C606840NkN c606840NkN = this.j;
        String str = null;
        if (c606840NkN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarVO");
            c606840NkN = null;
        }
        List<C284780AzB> list = c606840NkN.l;
        if (list != null && (c284780AzB = (C284780AzB) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            str = c284780AzB.LIZLLL;
        }
        abstractC615260NxxArr[1] = new C615190Nxq(listEmptyList, new C615240Nxv(-2, 18, 0, c615160Nxn, 13, -1, C337620D5h.LJIIIZ(str), true));
        abstractC615260NxxArr[2] = new C612340NtF(new C615120Nxj(12));
        return new WindowPopupContentGroup(listListOf, c615250Nxw, CollectionsKt__CollectionsKt.listOf((Object[]) abstractC615260NxxArr));
    }

    public final void setDisposable(Disposable disposable) {
        this.e = disposable;
    }

    public final void setDoEventAction(Function2<? super String, ? super Map<String, String>, Unit> function2) {
        this.b = function2;
    }

    public final void setFilterTypeChangeCB(Function1<? super String, Unit> function1) {
        this.c = function1;
    }

    public final void setLayoutChangeCallback(Function1<? super WindowLayoutType, Unit> function1) {
        this.a = function1;
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.d = lifecycleOwner;
    }

    public final void setSortBarView(SortBarView sortBarView) {
        Intrinsics.checkNotNullParameter(sortBarView, "<set-?>");
        this.f = sortBarView;
    }

    public final void setCurrentLayoutType(WindowLayoutType layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        C606840NkN c606840NkN = this.j;
        if (c606840NkN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarVO");
            c606840NkN = null;
        }
        c606840NkN.getClass();
        c606840NkN.k = layout;
    }

    public final void H1(C284780AzB c284780AzB) {
        int i;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_q_res_0x7f0acac7)).setText(c284780AzB.LIZIZ);
        ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_p_res_0x7f0acac6);
        if (c284780AzB.LIZJ) {
            i = R.drawable.__res_0x7f081b3c;
        } else {
            i = R.drawable.__res_0x7f081b3b;
        }
        ECDraweeView.setPlaceholderImage$default(eCDraweeView, i, null, 2, null);
    }

    public final void I1(WindowLayoutType layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        int i = C606790NkI.LIZ[layout.ordinal()];
        SimpleDraweeView simpleDraweeView = null;
        if (i != 1) {
            if (i == 2) {
                SimpleDraweeView simpleDraweeView2 = this.h;
                if (simpleDraweeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutControlIcon");
                } else {
                    simpleDraweeView = simpleDraweeView2;
                }
                simpleDraweeView.setImageResource(R.drawable.__res_0x7f081b73);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        SimpleDraweeView simpleDraweeView3 = this.h;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutControlIcon");
        } else {
            simpleDraweeView = simpleDraweeView3;
        }
        simpleDraweeView.setImageResource(R.drawable.__res_0x7f081b47);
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ToolBarView", "com_bytedance_android_window_shop_widget_ToolBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(C606840NkN c606840NkN) {
        C284780AzB c284780AzB;
        String str;
        this.j = c606840NkN;
        C606710NkA c606710NkA = c606840NkN.j;
        if (c606710NkA != null) {
            int childCount = getSortBarView().getChildCount();
            for (int i = 0; i < childCount; i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSortBarView().getChildAt(i), null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getSortBarView());
            Iterator it = ((ArrayList) c606710NkA.j).iterator();
            while (it.hasNext()) {
                C606780NkH c606780NkH = (C606780NkH) it.next();
                SortBarView sortBarView = getSortBarView();
                long j = c606780NkH.LIZ;
                String title = c606780NkH.LIZIZ;
                boolean z = c606780NkH.LIZJ;
                boolean z2 = c606780NkH.LIZLLL;
                boolean z3 = c606780NkH.LJ;
                sortBarView.getClass();
                Intrinsics.checkNotNullParameter(title, "title");
                Context context = sortBarView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C047Y c047y = new C047Y(sortBarView, j, title, z, z2, context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c047y, new ACListenerS41S0100000_3(sortBarView, 261));
                c047y.c.setTextColor(sortBarView.c);
                if (z3) {
                    c047y.LIZ(true, false);
                }
                sortBarView.addView(c047y, new LinearLayout.LayoutParams(-2, -1));
            }
            getSortBarView().LIZ("inner_selection", new ALambdaS1001S0100000_14(c606710NkA, 22));
        }
        C606840NkN c606840NkN2 = this.j;
        if (c606840NkN2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolBarVO");
            c606840NkN2 = null;
        }
        Function2<? super String, ? super Map<String, String>, Unit> function2 = this.b;
        if (function2 != null) {
            Pair[] pairArr = new Pair[1];
            if (c606840NkN2.k == WindowLayoutType.SINGLECOLUMN) {
                str = "single_product";
            } else {
                str = "double_product";
            }
            pairArr[0] = TuplesKt.to("switch_type", str);
            function2.invoke("store_product_form_switch_show", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        I1(c606840NkN2.k);
        SimpleDraweeView simpleDraweeView = this.h;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutControlIcon");
            simpleDraweeView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS27S0200000_14(c606840NkN2, this, 17));
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutControlArea");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        List<C284780AzB> list = c606840NkN2.l;
        if (list != null && (c284780AzB = (C284780AzB) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            Function2<? super String, ? super Map<String, String>, Unit> function22 = this.b;
            if (function22 != null) {
                function22.invoke("win_goods_filter_button_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", c284780AzB.LIZIZ)));
            }
            LinearLayout linearLayout = this.i;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("windowTypeFilterArea");
                linearLayout = null;
            }
            ExtensionsKt.visible(linearLayout);
            H1(c284780AzB);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS19S0200000_6(this, c284780AzB, 57));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
