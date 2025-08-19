package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import X.C0XNL;
import X.C166K;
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
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.PoiCoiDynamicView", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_PoiCoiDynamicView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(int i, DmtTextView dmtTextView) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28) {
            TextPaint paint = dmtTextView.getPaint();
            Typeface typeface = dmtTextView.getPaint().getTypeface();
            Typeface typeface2 = dmtTextView.getPaint().getTypeface();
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
        CoiStyles coiStyles2 = C166K.LIZ;
        try {
            coiStyles = (CoiStyles) SettingsManager.getInstance().getValue("poi_coi_double_item_styles", CoiStyles.class);
            if (coiStyles == null) {
                coiStyles = C166K.LIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.coi2.coi18", "gcoi1sty2", "java/lang/Throwable", ProfileManager.VERSION);
            coiStyles = C166K.LIZ;
        }
        this.b = coiStyles;
        setImportantForAccessibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x031a A[Catch: all -> 0x0363, TryCatch #0 {all -> 0x0363, blocks: (B:135:0x030f, B:137:0x031a, B:138:0x031e, B:142:0x0327, B:144:0x032f, B:145:0x0333, B:150:0x0348, B:153:0x0352, B:146:0x0338, B:148:0x0340, B:149:0x0344), top: B:174:0x030f }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0327 A[Catch: all -> 0x0363, TryCatch #0 {all -> 0x0363, blocks: (B:135:0x030f, B:137:0x031a, B:138:0x031e, B:142:0x0327, B:144:0x032f, B:145:0x0333, B:150:0x0348, B:153:0x0352, B:146:0x0338, B:148:0x0340, B:149:0x0344), top: B:174:0x030f }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0338 A[Catch: all -> 0x0363, TryCatch #0 {all -> 0x0363, blocks: (B:135:0x030f, B:137:0x031a, B:138:0x031e, B:142:0x0327, B:144:0x032f, B:145:0x0333, B:150:0x0348, B:153:0x0352, B:146:0x0338, B:148:0x0340, B:149:0x0344), top: B:174:0x030f }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x030f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<com.ss.android.ugc.aweme.poi.coi.model.CoiCellTypeInfo> r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiDynamicView.LIZ(java.util.List, boolean):void");
    }
}
