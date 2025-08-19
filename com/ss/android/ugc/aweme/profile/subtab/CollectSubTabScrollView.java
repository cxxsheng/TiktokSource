package com.ss.android.ugc.aweme.profile.subtab;

import X.C01AW;
import X.C0XNL;
import X.C10OQ;
import X.C19274310Ly;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CollectSubTabScrollView extends ProfileSubTabScrollView {
    public C10OQ k;

    public final C10OQ getSubTabManager() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView
    public final boolean LIZIZ() {
        if ((C01AW.LIZ || (C19274310Ly.LIZ() && (getContext() instanceof ProfileIndividualCollectionActivity))) && this.k != null) {
            return true;
        }
        return false;
    }

    public final void setSubTabManager(C10OQ c10oq) {
        this.k = c10oq;
    }

    @Override // com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.sub2.CollectSubTabScrollView", "com_ss_android_ugc_aweme_profile_subtab_CollectSubTabScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectSubTabScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
