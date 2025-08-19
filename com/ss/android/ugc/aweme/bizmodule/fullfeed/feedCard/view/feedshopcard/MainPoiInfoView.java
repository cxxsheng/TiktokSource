package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard;

import X.C0XNL;
import X.C1010780cIj;
import X.InterfaceC2154508Pk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.RecommendInfoStruct;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MainPoiInfoView extends ConstraintLayout {
    public ViewGroup a;
    public DmtTextView b;
    public DmtTextView c;
    public ViewGroup d;
    public SmartImageView e;
    public DmtTextView f;
    public View g;
    public SmartImageView h;
    public DmtTextView i;
    public View j;
    public SmartImageView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f8754m;
    public InterfaceC2154508Pk n;
    public FeedShopCardStruct o;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.MainPoiInfoView", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_MainPoiInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainPoiInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainPoiInfoView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26e5, this, true);
    }

    public static void D1(SmartImageView smartImageView, DmtTextView dmtTextView, View view, RecommendInfoStruct recommendInfoStruct, boolean z) {
        UrlModel headImage;
        String dishName = null;
        if (smartImageView != null) {
            C1010780cIj c1010780cIj = C1010780cIj.LIZ;
            if (recommendInfoStruct != null) {
                headImage = recommendInfoStruct.getHeadImage();
            } else {
                headImage = null;
            }
            c1010780cIj.getClass();
            C1010780cIj.LIZLLL(smartImageView, headImage);
        }
        if (z) {
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            C1010780cIj c1010780cIj2 = C1010780cIj.LIZ;
            if (recommendInfoStruct != null) {
                dishName = recommendInfoStruct.getDishName();
            }
            c1010780cIj2.getClass();
            C1010780cIj.LIZ(dmtTextView, dishName);
            return;
        }
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}
