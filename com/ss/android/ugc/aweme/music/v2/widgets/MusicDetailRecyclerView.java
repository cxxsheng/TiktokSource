package com.ss.android.ugc.aweme.music.v2.widgets;

import X.C085A;
import X.C0NQ8;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailRecyclerView extends RecyclerView {
    public final Lazy a;
    public boolean b;
    public boolean c;
    public boolean d;
    public String e;
    public String f;
    public boolean g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicDetailRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicDetailRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getAwemeId() {
        return this.f;
    }

    public final boolean getHasFeedListLoad() {
        return this.c;
    }

    public final boolean getHasRecordListLayout() {
        return this.b;
    }

    public final boolean getMCanRecordFirstCoverShow() {
        return this.d;
    }

    public final String getMusicId() {
        return this.e;
    }

    public final IAVMonitorService getMonitorService() {
        return (IAVMonitorService) this.a.getValue();
    }

    public final void setAwemeId(String str) {
        this.f = str;
    }

    public final void setHasFeedListLoad(boolean z) {
        this.c = z;
    }

    public final void setHasRecordListLayout(boolean z) {
        this.b = z;
    }

    public final void setMCanRecordFirstCoverShow(boolean z) {
        this.d = z;
    }

    public final void setMusicId(String str) {
        this.e = str;
    }

    public final void setScrollEnabled(boolean z) {
        this.g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        boolean z;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.g && super.onInterceptTouchEvent(e)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.v2.wid.MusicDetailRecyclerView", "com_ss_android_ugc_aweme_music_v2_widgets_MusicDetailRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent e) {
        boolean z;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.g && super.onTouchEvent(e)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.v2.wid.MusicDetailRecyclerView", "com_ss_android_ugc_aweme_music_v2_widgets_MusicDetailRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDetailRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(441));
        this.g = true;
        addItemDecoration(new C0NQ8((int) C085A.LIZ(1.5f)));
        setItemAnimator(null);
    }

    public /* synthetic */ MusicDetailRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
