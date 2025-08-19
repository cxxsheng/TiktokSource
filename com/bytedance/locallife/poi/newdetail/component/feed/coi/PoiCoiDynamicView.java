package com.bytedance.locallife.poi.newdetail.component.feed.coi;

import X.C0XNL;
import X.C166L;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiCoiDynamicView extends LinearLayout {
    public final ColorDrawable a;
    public final CoiStyles b;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicView", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiDynamicView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(int i, DuxTextView duxTextView) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28) {
            TextPaint paint = duxTextView.getPaint();
            Typeface typeface = duxTextView.getPaint().getTypeface();
            Typeface typeface2 = duxTextView.getPaint().getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, i, z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCoiDynamicView(Context context, AttributeSet attributeSet) {
        CoiStyles coiStyles;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060040));
        setOrientation(0);
        CoiStyles coiStyles2 = C166L.LIZ;
        try {
            coiStyles = (CoiStyles) HostServiceUtilsKt.LJJJJLI().LIZ(CoiStyles.class, null, "poi_coi_double_item_styles");
            if (coiStyles == null) {
                coiStyles = C166L.LIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.f.coi2.coi18", "gcoi1sty2", "java/lang/Throwable", ProfileManager.VERSION);
            coiStyles = C166L.LIZ;
        }
        this.b = coiStyles;
        setImportantForAccessibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0324 A[Catch: all -> 0x036d, TryCatch #1 {all -> 0x036d, blocks: (B:138:0x0319, B:140:0x0324, B:141:0x0328, B:145:0x0331, B:147:0x0339, B:148:0x033d, B:153:0x0352, B:156:0x035c, B:149:0x0342, B:151:0x034a, B:152:0x034e), top: B:179:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0331 A[Catch: all -> 0x036d, TryCatch #1 {all -> 0x036d, blocks: (B:138:0x0319, B:140:0x0324, B:141:0x0328, B:145:0x0331, B:147:0x0339, B:148:0x033d, B:153:0x0352, B:156:0x035c, B:149:0x0342, B:151:0x034a, B:152:0x034e), top: B:179:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0342 A[Catch: all -> 0x036d, TryCatch #1 {all -> 0x036d, blocks: (B:138:0x0319, B:140:0x0324, B:141:0x0328, B:145:0x0331, B:147:0x0339, B:148:0x033d, B:153:0x0352, B:156:0x035c, B:149:0x0342, B:151:0x034a, B:152:0x034e), top: B:179:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0319 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<com.ss.android.ugc.aweme.poi.coi.CoiCellTypeInfo> r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.component.feed.coi.PoiCoiDynamicView.LIZ(java.util.List, boolean):void");
    }
}
