package com.ss.android.ugc.aweme.poi.ugc.ui;

import X.C0XNL;
import X.C1914620zoX;
import X.C1HGI;
import X.C2226408h9;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpressionSentiment;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcImpressionItemView extends ConstraintLayout {
    public final PoiBundle a;
    public Map<Integer, View> b;
    public PoiUgcImpression c;
    public boolean d;
    public C2226408h9 e;
    public Drawable f;
    public Drawable g;
    public Drawable h;

    public final PoiUgcImpression getImpression() {
        return this.c;
    }

    public final PoiBundle getPoiBundle() {
        return this.a;
    }

    public final boolean E1() {
        if (D1(R.id.ln2).getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setImpression(PoiUgcImpression poiUgcImpression) {
        this.c = poiUgcImpression;
    }

    public final View D1(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.PoiUgcImpressionItemView", "com_ss_android_ugc_aweme_poi_ugc_ui_PoiUgcImpressionItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcImpressionItemView(Context context, PoiBundle poiBundle) throws Throwable {
        int i;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = poiBundle;
        this.b = new LinkedHashMap();
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue() && !C1914620zoX.LIZIZ()) {
            i = R.layout.__res_0x7f0d295b;
        } else {
            i = R.layout.__res_0x7f0d295c;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, true);
        this.f = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(context, 541));
        this.g = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(context, 540));
        this.h = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(context, 539));
    }

    public final void H1(PoiUgcImpression impression, boolean z, C2226408h9 c2226408h9) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(impression, "impression");
        this.c = impression;
        this.d = z;
        this.e = c2226408h9;
        ((TextView) D1(R.id.ln2)).setText(impression.getText());
        TextView textView = (TextView) D1(R.id.lnz);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(C1HGI.LIZ(impression.getCount()));
        sb.append(')');
        textView.setText(StringBuilderCache.release(sb));
        ((TextView) D1(R.id.ln1)).setText(impression.getText());
        TextView textView2 = (TextView) D1(R.id.lny);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('(');
        sb2.append(C1HGI.LIZ(impression.getCount()));
        sb2.append(')');
        textView2.setText(StringBuilderCache.release(sb2));
        if (z) {
            D1(R.id.f58).setVisibility(0);
            FrescoHelper.LJIIJJI(impression.getIconLight(), (RemoteImageView) D1(R.id.f58));
        }
        View viewD1 = D1(R.id.root);
        int sentiment = impression.getSentiment();
        PoiUgcImpressionSentiment poiUgcImpressionSentiment = PoiUgcImpressionSentiment.POI_UGC_IMPRESSION_SENTIMENT_POS;
        if (sentiment == poiUgcImpressionSentiment.getValue()) {
            drawable = this.g;
        } else {
            drawable = this.h;
        }
        viewD1.setBackground(drawable);
        if (impression.getSentiment() != poiUgcImpressionSentiment.getValue()) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06024d);
            ((TextView) D1(R.id.ln1)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            ((TextView) D1(R.id.lny)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        if (PoiUgcUiHelperKt.LJFF(c2226408h9)) {
            this.f = DrawableDslKt.shapeDrawable(new ALambdaS510S0200000_37(c2226408h9, this, 62));
        }
        this.g = DrawableDslKt.shapeDrawable(new ALambdaS480S0200000_7(this, c2226408h9, 196));
        this.h = DrawableDslKt.shapeDrawable(new ALambdaS480S0200000_7(this, c2226408h9, 197));
    }
}
