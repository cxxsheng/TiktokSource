package com.ss.android.ugc.aweme.qrcode.assist.log;

import X.C05AV;
import X.C05AW;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ScanLogView extends FrameLayout {
    public C05AW a;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ass36.log.ScanLogView", "com_ss_android_ugc_aweme_qrcode_assist_log_ScanLogView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanLogView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context);
        addView(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        this.a = new C05AW();
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.a);
        C05AW c05aw = this.a;
        if (c05aw != null) {
            List logItems = CollectionsKt___CollectionsKt.toMutableList((Collection) C05AV.LIZ);
            Intrinsics.checkNotNullParameter(logItems, "logItems");
            ((ArrayList) c05aw.a).clear();
            ((ArrayList) c05aw.a).addAll(logItems);
            c05aw.notifyDataSetChanged();
        }
        C05AW c05aw2 = this.a;
        if (c05aw2 != null && c05aw2.getItemCount() > 1) {
            recyclerView.scrollToPosition(c05aw2.getItemCount() - 1);
        }
    }
}
