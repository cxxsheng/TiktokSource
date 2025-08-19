package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card;

import X.AbstractC997870bxu;
import X.C0XNL;
import X.C972830bJW;
import X.C985030bdC;
import X.C997880bxv;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2CardAnchorView extends AbstractC997870bxu {
    public ViewGroup i;

    @Override // X.AbstractC997870bxu, X.InterfaceC997790bxm
    public View getView() {
        return this;
    }

    public final boolean LJII() {
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(getMPageType());
        if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC997870bxu
    public final void LJI() {
        ViewGroup.LayoutParams layoutParams;
        float fDp2px;
        super.LJI();
        SmartImageView split = getSplit();
        if (split != null && (layoutParams = split.getLayoutParams()) != null) {
            if (LJII()) {
                fDp2px = DuxUnitExtensionKt.dp2px(1.0f);
            } else {
                fDp2px = DuxUnitExtensionKt.dp2px(0.5f);
            }
            layoutParams.width = (int) fDp2px;
        }
    }

    @Override // X.AbstractC997870bxu
    public final void LJ() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        float f;
        NearbyVideoAttribute nearbyVideoAttribute;
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            NearbyVideoAttribute.NearbyTags nearbyTags = null;
            if (!LIZLLL()) {
                viewGroup.setBackground(null);
                return;
            }
            Aweme mAweme = getMAweme();
            if (mAweme != null && (nearbyVideoAttribute = mAweme.nearbyVideoAttribute) != null) {
                nearbyTags = nearbyVideoAttribute.grouponBottomTag;
            }
            Integer numLIZIZ = C997880bxv.LIZIZ(nearbyTags);
            if (numLIZIZ != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = numLIZIZ.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f0614ba);
            }
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(getMPageType());
            if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                viewGroup.getLayoutParams().height = DuxUnitExtensionKt.dp2px(18);
                f = 4.0f;
            } else {
                viewGroup.getLayoutParams().height = DuxUnitExtensionKt.dp2px(20);
                f = 100.0f;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(f));
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            viewGroup.setBackground(gradientDrawable);
        }
    }

    @Override // X.AbstractC997870bxu
    public final void LJFF() {
        int iDp2px;
        int iDp2px2;
        int i;
        super.LJFF();
        SmartImageView icGroup = getIcGroup();
        if (icGroup != null) {
            if (!LJII() && getGrouponIcon() != null) {
                i = 0;
            } else {
                i = 8;
            }
            icGroup.setVisibility(i);
        }
        SmartImageView icGroup2 = getIcGroup();
        if (icGroup2 != null) {
            if (LJII()) {
                iDp2px2 = DuxUnitExtensionKt.dp2px(6);
            } else {
                iDp2px2 = DuxUnitExtensionKt.dp2px(8);
            }
            ViewExtKt.LIZJ(iDp2px2, icGroup2);
        }
        DuxTextView tvName = getTvName();
        if (tvName != null) {
            if (LJII()) {
                SmartImageView icGroup3 = getIcGroup();
                if (icGroup3 != null && icGroup3.getVisibility() == 0) {
                    iDp2px = DuxUnitExtensionKt.dp2px(4);
                } else {
                    iDp2px = DuxUnitExtensionKt.dp2px(6);
                }
            } else {
                SmartImageView icGroup4 = getIcGroup();
                if (icGroup4 != null && icGroup4.getVisibility() == 0) {
                    iDp2px = DuxUnitExtensionKt.dp2px(4);
                } else {
                    iDp2px = DuxUnitExtensionKt.dp2px(8);
                }
            }
            ViewExtKt.LIZJ(iDp2px, tvName);
        }
    }

    @Override // X.AbstractC997870bxu, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.car.NearbyC2CardAnchorView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_card_NearbyC2CardAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2CardAnchorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d2670, this);
        setTvAnchor((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1n__res_0x7f0ab3ff));
        setIcAnchor((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kw4));
        setTvName((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob2));
        setIcGroup((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxs));
        setSplit((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ytt));
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ah_res_0x7f0ac4bd);
        setTvRightTag((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._266_res_0x7f0abd43));
        setOrientation(0);
    }
}
