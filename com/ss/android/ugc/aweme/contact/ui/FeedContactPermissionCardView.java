package com.ss.android.ugc.aweme.contact.ui;

import X.C0XNL;
import X.C105T;
import X.C1146250fpE;
import X.C1163980gHp;
import X.C1675210taO;
import X.C19343610fH;
import X.C19344610fR;
import X.C19351810gb;
import X.C19352310gg;
import X.InterfaceC19352610gj;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardView;
import com.ss.android.ugc.aweme.contact.experiment.FeedContactPermissionCardUIConfigExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedContactPermissionCardView extends AbsFeedCardView {
    public final ImageView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final ImageView i;
    public final View j;
    public Aweme k;
    public final String l;

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final boolean LJIILLIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMCardView() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public ImageView getMCloseBtn() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public DmtTextView getMNegativeBtn() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public DmtTextView getMPositiveBtn() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMTag() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMEnterFrom() {
        return getMHelper().getEventType();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIJJI() {
        super.LJIIJJI();
        DmtTextView mNegativeBtn = getMNegativeBtn();
        String strLIZJ = FeedContactPermissionCardUIConfigExp.LIZ().LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "以后再说";
        }
        mNegativeBtn.setText(strLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIL() {
        DmtTextView mPositiveBtn = getMPositiveBtn();
        String strLIZLLL = FeedContactPermissionCardUIConfigExp.LIZ().LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "开启推荐";
        }
        mPositiveBtn.setText(strLIZLLL);
        ViewExtensionFunctionsKt.onDebounceClick(500L, mPositiveBtn, new ALambdaS922S0100000_38(this, 260));
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILIIL() {
        Fragment fragment;
        LJIJ("decrease_rec");
        C1163980gHp cardContext = getCardContext();
        if (cardContext != null && (fragment = cardContext.LIZ) != null) {
            C1675210taO.LIZ(this.k, getMHelper().getEventType(), "close", fragment);
        }
        LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILL() {
        Fragment fragment;
        LJIJ("close");
        C1163980gHp cardContext = getCardContext();
        if (cardContext != null && (fragment = cardContext.LIZ) != null) {
            C1675210taO.LIZ(this.k, getMHelper().getEventType(), "dislike", fragment);
        }
        LJIIZILJ();
    }

    public final void LJIIZILJ() {
        getMHelper().LIZJ();
        Set<String> set = C19351810gb.LIZ;
        C19351810gb.LJ("click_negative_btn", getMHelper().getAwemeUniqueKey());
        EventBusWrapper.post(new C19352310gg(1, getMHelper().getEventType(), false));
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIIZ() {
        super.LJIIIZ();
        String strLIZIZ = FeedContactPermissionCardUIConfigExp.LIZ().LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "https://p3.douyinpic.com/aweme-client-static-resource/feed-contact-permission-card-image-2.png~tplv-obj.image";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.loadBitmap(new C19344610fR() { // from class: X.10gd
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                this.a.d.setImageDrawable(new BitmapDrawable(this.a.getResources(), bitmap));
            }
        });
        DmtTextView dmtTextView = this.e;
        String strLJFF = FeedContactPermissionCardUIConfigExp.LIZ().LJFF();
        if (strLJFF == null) {
            strLJFF = "推荐通讯录朋友";
        }
        dmtTextView.setText(strLJFF);
        DmtTextView dmtTextView2 = this.f;
        String strLJ = FeedContactPermissionCardUIConfigExp.LIZ().LJ();
        if (strLJ == null) {
            strLJ = "授权通讯录后，将为你推荐通讯录中的朋友，或向他们推荐你。你可以在隐私设置中更改授权。";
        }
        dmtTextView2.setText(strLJ);
    }

    public final void LJIJ(String str) {
        C105T mobService = C19343610fH.LIZIZ.getMobService();
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ(getMHelper().getEventType());
        c1146250fpE.LIZIZ(str);
        c1146250fpE.LJ("big_card");
        mobService.LIZIZ(c1146250fpE.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.ui.FeedContactPermissionCardView", "com_ss_android_ugc_aweme_contact_ui_FeedContactPermissionCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedContactPermissionCardView(Context context, InterfaceC19352610gj helper) {
        super(context, helper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0a9b, this);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.image);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uvg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.udi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r27);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mov);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c6h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.l = "FeedContactPermissionCardView";
    }
}
