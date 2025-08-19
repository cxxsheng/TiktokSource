package com.bytedance.android.livesdk.livecommerce.iron.ui;

import X.C0DU9;
import X.C0OP6;
import X.C0XNL;
import X.C2344151Gig;
import X.C2345081GkB;
import X.C622090OLk;
import X.InterfaceC2344971Gk0;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.ExplainingPromotionBar;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ECPromotionListHintBannerView extends FrameLayout {
    public String a;
    public C2345081GkB b;
    public final RelativeLayout c;
    public final ExplainingPromotionBar d;
    public final ECDraweeView e;
    public final ECCustomizedElementView f;
    public final ECCustomizedElementView g;
    public final ECDraweeView h;
    public PromotionListController i;
    public final int j;

    public final void LIZLLL() {
        this.f.LIZLLL();
        this.g.LIZLLL();
        this.c.setVisibility(8);
    }

    public final boolean LJ() {
        if (getVisibility() == 0) {
            if (this.d.getVisibility() == 0 || this.c.getVisibility() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String getCurrentPromotionId() {
        String currentPromotionId;
        ExplainingPromotionBar explainingPromotionBar = this.d;
        if (explainingPromotionBar.getVisibility() != 0 || (currentPromotionId = explainingPromotionBar.getCurrentPromotionId()) == null) {
            return "";
        }
        return currentPromotionId;
    }

    public final View getCartAddMotionDestination() {
        Object next;
        Object obj = null;
        if (!LJ()) {
            return null;
        }
        Iterator<T> it = ViewKt.getChildren(this.f).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((View) next).getTag(), "cart_add_destination")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View view = (View) next;
        if (view == null) {
            Iterator<T> it2 = ViewKt.getChildren(this.g).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((View) next2).getTag(), "cart_add_destination")) {
                    obj = next2;
                    break;
                }
            }
            return (View) obj;
        }
        return view;
    }

    public final void setPromotionListController(PromotionListController promotionListController) {
        this.i = promotionListController;
    }

    public final void setRoomId(String str) {
        this.a = str;
    }

    public final void setPreviousPromotionId(String str) {
        this.d.setPreviousPromotionId(str);
    }

    public final void LJII(int i) {
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, i, layoutParams2.bottomMargin);
    }

    public final void LJFF(int i) {
        List<ECCustomizedElement> list;
        String strLJIIIIZZ;
        ECCustomizedElement eCCustomizedElement;
        C2345081GkB c2345081GkB = this.b;
        if (c2345081GkB != null && (list = c2345081GkB.LJFF) != null) {
            InterfaceC2344971Gk0 interfaceC2344971Gk0LJJLIIIJJIZ = C2344151Gig.LIZIZ(this.i, this.a).LJJLIIIJJIZ();
            if (interfaceC2344971Gk0LJJLIIIJJIZ != null && (strLJIIIIZZ = interfaceC2344971Gk0LJJLIIIJJIZ.LJIIIIZZ(i)) != null && StringUtilKt.isNotNullOrEmpty(strLJIIIIZZ) && (eCCustomizedElement = list.get(2)) != null) {
                eCCustomizedElement.setText(strLJIIIIZZ);
            }
            this.f.LIZ(list, true);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.ECPromotionListHintBannerView", "com_bytedance_android_livesdk_livecommerce_iron_ui_ECPromotionListHintBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(int i, int i2) {
        C0DU9.LJ(this.c, false, 0, i, 0, i2);
        C0DU9.LJ(this.d, false, 0, i, 0, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPromotionListHintBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(26.0f));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3472, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hug);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ExplainingPromotionBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gpf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ECCustomizedElementView eCCustomizedElementView = (ECCustomizedElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = eCCustomizedElementView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ECCustomizedElementView eCCustomizedElementView2 = (ECCustomizedElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = eCCustomizedElementView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4oq_res_0x7f0ac6f9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        eCCustomizedElementView.setCountDownEndCallback(new ALambdaS882S0100000_51(this, 74));
        eCCustomizedElementView2.setCountDownEndCallback(new ALambdaS882S0100000_51(this, 75));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c.getVisibility() == 0) {
            C2345081GkB c2345081GkB = this.b;
            if (c2345081GkB != null && c2345081GkB.LIZ == 5) {
                return;
            }
            if (this.g.getLeft() - this.f.getRight() < this.j) {
                ECCustomizedElementView eCCustomizedElementView = this.g;
                eCCustomizedElementView.layout(eCCustomizedElementView.getLeft(), 0, this.g.getLeft(), 0);
            } else {
                if (this.h.getVisibility() != 0) {
                    return;
                }
                ECDraweeView eCDraweeView = this.h;
                eCDraweeView.layout(eCDraweeView.getLeft(), 0, this.h.getLeft(), 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C2345081GkB r18, final org.json.JSONObject r19, boolean r20, boolean r21, final int r22, X.C622090OLk r23) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView.LIZIZ(X.1GkB, org.json.JSONObject, boolean, boolean, int, X.0OLk):void");
    }

    public final void LIZ(C0OP6 promotion, final JSONObject entranceInfo, final boolean z, final int i, final C622090OLk c622090OLk, Function0<Unit> clickListener, final Function0<Unit> extraHideListener) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(extraHideListener, "extraHideListener");
        ExplainingPromotionBar explainingPromotionBar = this.d;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView$bindExplainingPromotionBar$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                extraHideListener.invoke();
                ECPromotionListHintBannerView eCPromotionListHintBannerView = this;
                JSONObject entranceInfo2 = entranceInfo;
                boolean z2 = z;
                int i2 = i;
                C622090OLk c622090OLk2 = c622090OLk;
                eCPromotionListHintBannerView.getClass();
                Intrinsics.checkNotNullParameter(entranceInfo2, "entranceInfo");
                C2345081GkB c2345081GkB = eCPromotionListHintBannerView.b;
                if (c2345081GkB != null) {
                    eCPromotionListHintBannerView.LIZIZ(c2345081GkB, entranceInfo2, true, z2, i2, c622090OLk2);
                }
                return Unit.INSTANCE;
            }
        };
        explainingPromotionBar.getClass();
        explainingPromotionBar.d = promotion.getPromotionId();
        explainingPromotionBar.a.setText(String.valueOf(promotion.getIronIndex()));
        explainingPromotionBar.b.setText(promotion.mo264getTitle());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(explainingPromotionBar, new ACListenerS40S0100000_2(clickListener, 814));
        explainingPromotionBar.e = function0;
    }
}
