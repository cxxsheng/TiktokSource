package com.ss.android.ugc.aweme.im.sdk.share.helper;

import X.AbstractC1066940dlJ;
import X.C0XNL;
import X.C1752360vap;
import X.C1846860y3F;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareIMItemView extends AbstractC1066940dlJ {
    public final ActionsManager f;
    public final C1846860y3F g;

    public final C1846860y3F getData() {
        return this.g;
    }

    @Override // X.AbstractC1066940dlJ, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.h.ShareIMItemView", "com_ss_android_ugc_aweme_im_sdk_share_helper_ShareIMItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC1066940dlJ
    public final void LIZ(View view) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(getTargetShareButtonView().getText(), getTargetShareButtonView().getResources().getString(R.string.__res_0x7f114917))) {
            ActionsManager actionsManager = this.f;
            SharePackage sharePackage = actionsManager.n;
            Aweme awemeExtractAwemeFromSharePackage = actionsManager.b;
            if (awemeExtractAwemeFromSharePackage == null) {
                awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(sharePackage);
            }
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            C1752360vap c1752360vap = C1752360vap.LIZ;
            IMContact contact = getContact();
            if (fragmentActivity == null) {
                Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
                if (activityLIZIZ instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activityLIZIZ;
                } else {
                    fragmentActivity = null;
                }
            }
            C1752360vap.LIZ(c1752360vap, awemeExtractAwemeFromSharePackage, contact, sharePackage, fragmentActivity, null, "offsite_share_panel", "click_postscript", null, null, null, 896);
            return;
        }
        IMShareAction iMShareAction = new IMShareAction(this.f, getContact(), false, this.g.LJIIIZ, new ALambdaS908S0100000_24(this, 518), 4);
        if (this.g.LJIIJJI) {
            iMShareAction.s = AFLambdaS365S0000000_12.get$arr$(439);
        }
        iMShareAction.LIZIZ(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareIMItemView(Context context, IMContact contact, ActionsManager actionsManager, C1846860y3F data) {
        super(context, contact);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = actionsManager;
        this.g = data;
    }
}
