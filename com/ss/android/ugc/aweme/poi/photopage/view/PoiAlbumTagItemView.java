package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiAlbumTagItemView extends DuxTextView {
    public final Drawable i;
    public final Drawable j;

    public /* synthetic */ PoiAlbumTagItemView(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumTagItemView", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumTagItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(TabInfo tabInfo) {
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tabInfo.getTabName());
        sb.append('(');
        sb.append(tabInfo.getTabCount());
        sb.append(')');
        setText(StringBuilderCache.release(sb));
        setBackground(this.j);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06023b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAlbumTagItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setGravity(17);
        setPadding((int) UIUtils.dip2Px(context, 10.0f), (int) UIUtils.dip2Px(context, 5.0f), (int) UIUtils.dip2Px(context, 10.0f), (int) UIUtils.dip2Px(context, 5.0f));
        setTextAppearance(R.style.__res_0x7f120602);
        this.i = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(context, 533));
        this.j = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(context, 534));
    }
}
