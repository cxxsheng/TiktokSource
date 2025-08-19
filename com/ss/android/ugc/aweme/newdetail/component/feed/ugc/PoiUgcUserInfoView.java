package com.ss.android.ugc.aweme.newdetail.component.feed.ugc;

import X.AbstractC1383370lzg;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PoiUgcUserInfoView extends AbstractC1383370lzg {
    public int d;
    public int e;
    public DuxTextView f;
    public Integer g;

    @Override // X.AbstractC1383370lzg
    public int getMaxWidth() {
        return this.d;
    }

    @Override // X.AbstractC1383370lzg
    public int getWidthRemaining() {
        return this.e;
    }

    @Override // X.AbstractC1383370lzg
    public void setMaxWidth(int i) {
        this.d = i;
    }

    @Override // X.AbstractC1383370lzg
    public void setWidthRemaining(int i) {
        this.e = i;
    }

    @Override // X.AbstractC1383370lzg, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi132", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcUserInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcUserInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = ScreenUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 76.0f));
        this.e = getMaxWidth();
    }

    public final void LIZLLL(List<RateTag> list, Map<String, String> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        List<RateCommonTag> listLIZIZ = LIZIZ(list);
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            LIZ(listLIZIZ, params, z);
        }
    }
}
