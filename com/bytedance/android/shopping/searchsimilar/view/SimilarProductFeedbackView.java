package com.bytedance.android.shopping.searchsimilar.view;

import X.C0DKJ;
import X.C0XNL;
import X.C324970Cho;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SimilarProductFeedbackView extends LinearLayout {
    public final LinearLayout a;
    public int b;
    public C0DKJ c;
    public RecyclerView d;

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = -1;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            this.b = recyclerView.getChildAdapterPosition(view);
        }
        C324970Cho.LIZ.getClass();
        int i = C324970Cho.LIZJ;
        C0DKJ c0dkj = this.c;
        if (c0dkj != null && i != this.b && i >= 0 && i < c0dkj.getItemCount()) {
            c0dkj.notifyItemChanged(i, 1);
        }
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SimilarProductFeedbackView", "com_bytedance_android_shopping_searchsimilar_view_SimilarProductFeedbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z) {
            setVisibility(0);
            LIZ(view);
            C324970Cho c324970Cho = C324970Cho.LIZ;
            int i = this.b;
            c324970Cho.getClass();
            C324970Cho.LIZJ = i;
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarProductFeedbackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0d8c, this);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7__res_0x7f0a325b);
    }
}
