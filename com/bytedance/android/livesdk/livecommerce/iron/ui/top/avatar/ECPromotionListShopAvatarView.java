package com.bytedance.android.livesdk.livecommerce.iron.ui.top.avatar;

import X.C0XNL;
import X.C1886380z4z;
import X.C321390Cc2;
import X.C617050O2a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionListShopAvatarView extends ConstraintLayout {
    public final ECDraweeView a;
    public final TextView b;
    public final View c;
    public String d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.top5.ava.ECPromotionListShopAvatarView", "com_bytedance_android_livesdk_livecommerce_iron_ui_top_avatar_ECPromotionListShopAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTitleVisibility(boolean z) {
        if (z) {
            String str = this.d;
            if (str != null && str.length() > 0) {
                this.b.setVisibility(0);
                this.b.setText(str);
                this.c.setVisibility(0);
                return;
            } else {
                this.b.setVisibility(8);
                this.c.setVisibility(8);
                return;
            }
        }
        this.b.setVisibility(8);
        this.c.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECPromotionListShopAvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(C617050O2a avatarInfo, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(avatarInfo, "avatarInfo");
        this.a.setVisibility(0);
        ECDraweeView eCDraweeView = this.a;
        ECUrlModel eCUrlModel = new ECUrlModel();
        eCUrlModel.setUrlList(avatarInfo.LIZ);
        eCUrlModel.setWidth((int) avatarInfo.LIZIZ);
        eCUrlModel.setHeight((int) avatarInfo.LIZJ);
        ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_live", "promotion_list_header_store_avatar"), null, null, null, null);
        this.d = avatarInfo.LIZLLL;
        this.b.setVisibility(8);
        C321390Cc2.LIZIZ(this, null, "bind_key_live_promotion_list", new ALambdaS888S0100000_4(function0, (Function0<Unit>) 57));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPromotionListShopAvatarView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0e06, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = eCDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bge);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mnu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        eCDraweeView.setAdjustMode(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        textView.setVisibility(8);
    }
}
