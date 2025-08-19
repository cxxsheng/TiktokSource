package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid;

import X.C0XNL;
import X.C1392005Qd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.ec.model.response.anchorv3.PromotionAppointment;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InnerProductCardButton extends AppCompatTextView {
    public InnerProductCardButton() {
        throw null;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.hy.InnerProductCardButton", "com_ss_android_ugc_aweme_commerce_sdk_feed_hybrid_InnerProductCardButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setButtonInfo(PromotionProductStruct promotionProductStruct) {
        PromotionProductActivitiesStruct activities;
        String strLIZIZ;
        PromotionProductButtonStruct buyButton;
        if (promotionProductStruct != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setText(C1392005Qd.LIZIZ(context, R.string.__res_0x7f1117e4, new Object[0]));
            PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
            if (extraInfo != null && (buyButton = extraInfo.getBuyButton()) != null) {
                setText(buyButton.getText());
            }
            setBackgroundResource(R.drawable.__res_0x7f081112);
            PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
            Intrinsics.checkNotNull(baseInfo);
            if (baseInfo.getStatus() != 2) {
                setAlpha(0.5f);
                setBackgroundResource(R.drawable.__res_0x7f081113);
                return;
            }
            PromotionProductBaseStruct baseInfo2 = promotionProductStruct.getBaseInfo();
            if (baseInfo2 != null && baseInfo2.isSoldOut()) {
                setAlpha(0.5f);
                setBackgroundResource(R.drawable.__res_0x7f081113);
                return;
            }
            setAlpha(1.0f);
            PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo == null || (activities = privilegeInfo.getActivities()) == null || activities.getAppointActivity() == null) {
                return;
            }
            PromotionAppointment appointActivity = activities.getAppointActivity();
            if (appointActivity != null && appointActivity.isAppointment()) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                strLIZIZ = C1392005Qd.LIZIZ(context2, R.string.__res_0x7f1117ea, new Object[0]);
            } else {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                strLIZIZ = C1392005Qd.LIZIZ(context3, R.string.__res_0x7f1117ed, new Object[0]);
            }
            setText(strLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerProductCardButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
