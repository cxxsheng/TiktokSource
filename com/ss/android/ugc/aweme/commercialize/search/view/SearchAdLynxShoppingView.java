package com.ss.android.ugc.aweme.commercialize.search.view;

import X.C0XNL;
import X.InterfaceC894340Yw1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxShoppingView;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdLynxShoppingView extends LinearLayout {
    public SearchAdLynxView a;
    public DmtTextView b;
    public AwemeRawAd c;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (SearchAdLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.but);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w03);
        SearchAdLynxView searchAdLynxView = this.a;
        if (searchAdLynxView != null) {
            searchAdLynxView.setCallback(new InterfaceC894340Yw1() { // from class: X.0YOf
                @Override // X.InterfaceC894340Yw1
                public final Unit LIZIZ() {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZ.c, "othershow_fail", null);
                    c19818112ZcLJ.LIZLLL("ec_card", "refer");
                    c19818112ZcLJ.LJIIIZ();
                    return Unit.INSTANCE;
                }

                @Override // X.InterfaceC894340Yw1
                public final Unit loadSuccess() {
                    DmtTextView dmtTextView = this.LIZ.b;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(0);
                    }
                    SearchAdLynxShoppingView searchAdLynxShoppingView = this.LIZ;
                    searchAdLynxShoppingView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(searchAdLynxShoppingView.getContext(), 12.0f));
                    return Unit.INSTANCE;
                }

                @Override // X.InterfaceC894340Yw1
                public final Unit LIZ(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DmtTextView dmtTextView = this.LIZ.b;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                    this.LIZ.setPadding(0, 0, 0, 0);
                    return Unit.INSTANCE;
                }
            });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.SearchAdLynxShoppingView", "com_ss_android_ugc_aweme_commercialize_search_view_SearchAdLynxShoppingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdLynxShoppingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
