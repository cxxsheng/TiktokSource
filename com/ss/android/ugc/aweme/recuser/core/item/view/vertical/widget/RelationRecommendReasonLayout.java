package com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget;

import X.C08CP;
import X.C0XNL;
import X.C19322910bw;
import X.C19323810c5;
import X.C19324010c7;
import X.C556160Lkp;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationRecommendReasonLayout extends LinearLayout {
    public C19322910bw a;
    public C19324010c7 b;
    public User c;
    public final TextView d;
    public final GroupedAvatars e;
    public final TextView f;
    public final AObjectS175S0100000_38 g;

    public final TextView getMRecommendReason() {
        return this.d;
    }

    public final void LIZIZ(TextView textView) {
        if (textView != null) {
            int i = this.b.LIZIZ;
            if (i != 1) {
                if (i == 2) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060095));
                    return;
                }
                return;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse3));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.w.RelationRecommendReasonLayout", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_widget_RelationRecommendReasonLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationRecommendReasonLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ccc, this, true);
        setOrientation(1);
        this.b = new C19324010c7(new C19323810c5());
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmj);
        this.e = (GroupedAvatars) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vm5);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l4__res_0x7f0a51bf);
        this.g = new AObjectS175S0100000_38(this, 192);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.profile.model.FollowStatus r12, com.ss.android.ugc.aweme.profile.model.User r13) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationRecommendReasonLayout.LIZ(com.ss.android.ugc.aweme.profile.model.FollowStatus, com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void LIZJ(RelationItemViewMobParams mobParams, C19324010c7 config, C19322910bw itemConfig) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
        this.b = config;
        this.a = itemConfig;
        config.getClass();
        ViewExtentionKt.LIZIZ(this, true);
        int i = this.b.LIZJ;
        if (i > 0) {
            this.d.setTextSize(i);
        }
        LIZIZ(this.d);
        LIZIZ(this.f);
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 830)), this.g);
    }
}
