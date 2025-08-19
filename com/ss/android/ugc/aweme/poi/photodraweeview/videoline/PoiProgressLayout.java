package com.ss.android.ugc.aweme.poi.photodraweeview.videoline;

import X.C0XNL;
import X.C207595165e;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiProgressLayout extends LinearLayout {
    public final Map<String, ProgressBar> a;
    public final List<ProgressBar> b;
    public String c;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.videoline.PoiProgressLayout", "com_ss_android_ugc_aweme_poi_photodraweeview_videoline_PoiProgressLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<C207595165e> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((LinkedHashMap) this.a).clear();
        ((ArrayList) this.b).clear();
        int size = awemeList.size();
        for (int i = 0; i < size; i++) {
            if (awemeList.get(i).LIZ == 0) {
                addView(LIZIZ(awemeList.get(i).LIZIZ));
            } else {
                addView(LIZIZ(UGCMonitor.TYPE_VIDEO));
            }
        }
    }

    public final ProgressBar LIZIZ(String str) {
        ProgressBar progressBar = new ProgressBar(getContext(), null, R.style.__res_0x7f1209fc);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, DimensUtilKt.getDp(15), 1.0f);
        Double dValueOf = Double.valueOf(2.5d);
        layoutParams.rightMargin = DimensUtilKt.getDp(dValueOf);
        layoutParams.leftMargin = DimensUtilKt.getDp(dValueOf);
        progressBar.setPadding(0, DimensUtilKt.getDp(6), 0, DimensUtilKt.getDp(6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressBar, layoutParams);
        progressBar.setMax(10000);
        progressBar.setProgressDrawable(progressBar.getContext().getResources().getDrawable(R.drawable.__res_0x7f084cde));
        this.a.put(str, progressBar);
        ((ArrayList) this.b).add(progressBar);
        return progressBar;
    }

    public final void LIZLLL(int i) {
        int i2;
        if (!Intrinsics.areEqual(this.c, UGCMonitor.TYPE_VIDEO)) {
            return;
        }
        ProgressBar progressBar = (ProgressBar) ((LinkedHashMap) this.a).get(UGCMonitor.TYPE_VIDEO);
        if (progressBar != null) {
            progressBar.setProgress(i);
        }
        int size = ((ArrayList) this.b).size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            if (!Intrinsics.areEqual(((ArrayList) this.b).get(i3), progressBar)) {
                ProgressBar progressBar2 = (ProgressBar) ((ArrayList) this.b).get(i3);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 10000;
                }
                progressBar2.setProgress(i2);
            } else {
                z = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiProgressLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = new ArrayList();
        this.c = "";
    }

    public final void LIZJ(int i, boolean z) {
        if (!this.a.isEmpty() && i >= 0) {
            if (i < ((ArrayList) this.b).size()) {
                Map<String, ProgressBar> map = this.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), ((ArrayList) this.b).get(i))) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setKeySet = linkedHashMap.keySet();
                if (setKeySet.isEmpty()) {
                    return;
                } else {
                    this.c = (String) CollectionsKt___CollectionsKt.first(setKeySet);
                }
            }
            int size = this.b.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i2 < i) {
                    ((ProgressBar) ((ArrayList) this.b).get(i2)).setProgress(10000);
                } else if (i2 == i) {
                    if (z) {
                        ((ProgressBar) ((ArrayList) this.b).get(i2)).setProgress(10000);
                    } else {
                        ((ProgressBar) ((ArrayList) this.b).get(i2)).setProgress(0);
                    }
                } else {
                    ((ProgressBar) ((ArrayList) this.b).get(i2)).setProgress(0);
                }
            }
        }
    }
}
