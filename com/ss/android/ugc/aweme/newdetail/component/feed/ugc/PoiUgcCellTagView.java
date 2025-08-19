package com.ss.android.ugc.aweme.newdetail.component.feed.ugc;

import X.AbstractC1383370lzg;
import X.C085A;
import X.C0XNL;
import X.C840850Wrw;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PoiUgcCellTagView extends AbstractC1383370lzg {
    public int d;
    public int e;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.PoiUgcCellTagView", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcCellTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcCellTagView(Context context, AttributeSet attributeSet) {
        int iLIZJ;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZIZ = (int) ((C085A.LIZIZ(42) * 30.0f) / 34.0f);
        if (getTagMode() == RateTagMode.TAG_MODE_PIC) {
            iLIZJ = C840850Wrw.LIZJ() - ((int) C085A.LIZIZ(32));
        } else {
            iLIZJ = (C840850Wrw.LIZJ() - iLIZIZ) - ((int) C085A.LIZ(62.0f));
        }
        this.d = iLIZJ;
        this.e = getMaxWidth();
    }

    public final void LIZLLL(List<RateTag> list, Map<String, String> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        List<RateCommonTag> listLIZIZ = LIZIZ(list);
        if (list != null && !list.isEmpty() && listLIZIZ != null && !listLIZIZ.isEmpty()) {
            setVisibility(0);
            setWidthRemaining(getMaxWidth());
            LIZ(listLIZIZ, params, z);
            return;
        }
        setVisibility(8);
    }
}
