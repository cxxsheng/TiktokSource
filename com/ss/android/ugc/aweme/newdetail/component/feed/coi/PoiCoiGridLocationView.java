package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import X.C0XNL;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class PoiCoiGridLocationView extends LinearLayout {
    public final View a;
    public final DmtTextView b;
    public final DmtTextView c;
    public final float d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.PoiCoiGridLocationView", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_PoiCoiGridLocationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLocationDistance(List<String> list) {
        String str;
        boolean z;
        int i;
        String strRelease;
        String str2 = null;
        if (list != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            str = null;
        }
        if (list != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 1);
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        int i2 = 8;
        if (z && (str2 == null || StringsKt__StringsKt.isBlank(str2))) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.b.setText(str);
        DmtTextView dmtTextView = this.b;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            i = 0;
        } else {
            i = 8;
        }
        dmtTextView.setVisibility(i);
        DmtTextView dmtTextView2 = this.c;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 183);
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = str2;
        }
        dmtTextView2.setText(strRelease);
        DmtTextView dmtTextView3 = this.c;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            i2 = 0;
        }
        dmtTextView3.setVisibility(i2);
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && str != null && !StringsKt__StringsKt.isBlank(str)) {
            float fMeasureText = this.c.getPaint().measureText(this.c.getText().toString());
            TextPaint paint = this.b.getPaint();
            float fMeasureText2 = paint.measureText(str);
            float fDip2Px = (this.d - fMeasureText) - UIUtils.dip2Px(getContext(), 28.0f);
            if (fMeasureText2 > fDip2Px) {
                int iMin = Math.min(((int) (fDip2Px / (fMeasureText2 / str.length()))) - 1, str.length());
                float fMeasureText3 = 0.0f;
                while (fMeasureText3 < fDip2Px && iMin <= str.length()) {
                    Context context = getContext();
                    String strSubstring = str.substring(0, iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String string = context.getString(R.string.__res_0x7f1168d1, strSubstring);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    fMeasureText3 = paint.measureText(string);
                    if (fMeasureText3 == fDip2Px) {
                        break;
                    } else if (fMeasureText3 < fDip2Px) {
                        iMin++;
                    } else {
                        iMin--;
                    }
                }
                if (iMin > str.length()) {
                    iMin = str.length();
                }
                DmtTextView dmtTextView4 = this.b;
                Context context2 = getContext();
                String strSubstring2 = str.substring(0, iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                dmtTextView4.setText(context2.getString(R.string.__res_0x7f1168d1, strSubstring2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCoiGridLocationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2885, this);
        this.a = viewInflate;
        this.d = ((ScreenUtils.getScreenWidth(context) - UIUtils.dip2Px(context, 40.0f)) / 2) - UIUtils.dip2Px(context, 12.0f);
        setOrientation(0);
        setPadding(DimensUtilKt.getDp(4), 0, DimensUtilKt.getDp(8), 0);
        setGravity(16);
        setBackgroundResource(R.drawable.__res_0x7f084ce5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tzt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tzs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
