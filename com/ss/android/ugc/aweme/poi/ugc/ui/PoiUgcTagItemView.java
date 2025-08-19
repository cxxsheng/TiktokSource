package com.ss.android.ugc.aweme.poi.ugc.ui;

import X.C0XNL;
import X.C1HGI;
import X.C2226408h9;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcTagItemView extends DmtTextView {
    public PoiUgcTag a;
    public PoiBundle b;
    public C2226408h9 c;
    public boolean d;
    public Drawable e;
    public Drawable f;

    public final PoiUgcTag getPoiUgcTag() {
        return this.a;
    }

    public final void LJJI() {
        setBackground(this.f);
        setTextViewByData(this.a);
        this.d = false;
    }

    public final void LJJIFFI() {
        PoiUgcTag poiUgcTag = this.a;
        int count = 0;
        if (poiUgcTag != null && poiUgcTag.getCount() > 0) {
            PoiUgcTag poiUgcTag2 = this.a;
            if (poiUgcTag2 != null) {
                count = poiUgcTag2.getCount();
            }
            PoiUgcTag poiUgcTag3 = this.a;
            if (poiUgcTag3 != null) {
                poiUgcTag3.setCount(count - 1);
            }
            setTextViewByData(this.a);
            LJIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r4.b
            r3 = 1
            if (r0 == 0) goto L5f
            int r1 = r0.ugcSceneType
            com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType r0 = com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType.SPU_UGC_LIST
            int r0 = r0.getValue()
            if (r1 != r0) goto L5f
            boolean r2 = X.C1914620zoX.LIZIZ()
            if (r2 == 0) goto L1a
        L15:
            android.graphics.drawable.Drawable r0 = r4.e
            r4.setBackground(r0)
        L1a:
            X.08h9 r0 = r4.c
            r1 = 0
            if (r0 == 0) goto L5d
            X.1IWJ r0 = r0.LIZJ
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.LJII()
        L27:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L43
            X.08h9 r0 = r4.c
            if (r0 == 0) goto L39
            X.1IWJ r0 = r0.LIZJ
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.LJII()
        L39:
            int r0 = X.C0W7D.LIZ(r1)
        L3d:
            r4.setTextColor(r0)
            r4.d = r3
            return
        L43:
            if (r2 == 0) goto L51
            android.content.Context r1 = r4.getContext()
            r0 = 2131099990(0x7f060156, float:1.7812349E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            goto L3d
        L51:
            android.content.Context r1 = r4.getContext()
            r0 = 2131100229(0x7f060245, float:1.7812834E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            goto L3d
        L5d:
            r0 = r1
            goto L27
        L5f:
            r2 = 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.ui.PoiUgcTagItemView.LJIL():void");
    }

    public final void setPoiUgcTag(PoiUgcTag poiUgcTag) {
        this.a = poiUgcTag;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.PoiUgcTagItemView", "com_ss_android_ugc_aweme_poi_ugc_ui_PoiUgcTagItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTextViewByData(PoiUgcTag poiUgcTag) {
        boolean z;
        long count;
        String displayText;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (poiUgcTag != null && poiUgcTag.getOptionType() == PoiUgcSearchOptionType.SORT_BY.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            setText(poiUgcTag.getDisplayText());
            setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06024c));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        if (poiUgcTag != null) {
            count = poiUgcTag.getCount();
        } else {
            count = 0;
        }
        sb.append(C1HGI.LIZ(count));
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new RelativeSizeSpan(0.846f), 0, strRelease.length(), 17);
        if (poiUgcTag != null) {
            displayText = poiUgcTag.getDisplayText();
        } else {
            displayText = null;
        }
        setText(new SpannableStringBuilder(displayText).append((CharSequence) spannableString));
        if (poiUgcTag != null && poiUgcTag.getCount() > 0) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06024c);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060247);
        }
        setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    public final void LJJ(PoiBundle poiBundle, PoiUgcTag poiUgcTag, C2226408h9 c2226408h9) {
        this.b = poiBundle;
        this.a = poiUgcTag;
        this.c = c2226408h9;
        if (PoiUgcUiHelperKt.LJFF(c2226408h9)) {
            this.e = DrawableDslKt.shapeDrawable(new ALambdaS510S0200000_37(c2226408h9, this, 63));
            this.f = DrawableDslKt.shapeDrawable(new ALambdaS510S0200000_37(this, c2226408h9, 64));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcTagItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setGravity(17);
        setPadding((int) UIUtils.dip2Px(context, 12.0f), (int) UIUtils.dip2Px(context, 5.0f), (int) UIUtils.dip2Px(context, 12.0f), (int) UIUtils.dip2Px(context, 5.0f));
        setTextAppearance(R.style.__res_0x7f120602);
        this.e = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(context, 543));
        this.f = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(context, 544));
    }
}
