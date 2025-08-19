package com.ss.android.ugc.aweme.common.circle;

import X.C055D;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.circle.socialrelation.FriendCountTest;
import com.ss.android.ugc.aweme.common.circle.socialrelation.FriendListTest;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SocialRelationDebugView extends FrameLayout {
    public final List<C055D> a;
    public C055D b;
    public int c;

    public final void LIZ(int i) {
        this.b = this.a.get(i);
        this.c = i;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vwo);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("关系平台化--");
            sb.append(this.b.LIZ());
            textView.setText(StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ci.SocialRelationDebugView", "com_ss_android_ugc_aweme_common_circle_SocialRelationDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialRelationDebugView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d2cd2, this);
        List<C055D> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C055D[]{FriendCountTest.LIZ, FriendListTest.LIZ});
        this.a = listListOf;
        this.b = (C055D) CollectionsKt___CollectionsKt.first((List) listListOf);
    }
}
