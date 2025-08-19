package com.bytedance.android.shopping.feed.widget;

import X.C0D80;
import X.C0D81;
import X.C0D82;
import X.C0DE8;
import X.C0XNL;
import X.C1425305bE;
import X.C333640Cvn;
import X.C337520D4x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFeedAbilityBarView extends C1425305bE {
    public final C0D80 a;
    public final C0D80 b;
    public final C0D81 c;
    public final C0D80 d;
    public C0DE8 e;
    public final HashMap<String, String> f;

    public final C0D81 getCollectionAbilityView() {
        return this.c;
    }

    public final C0D80 getCommentAbilityView() {
        return this.a;
    }

    public final C0D80 getShareAbilityView() {
        return this.d;
    }

    public final C0D80 getShopAbilityView() {
        return this.b;
    }

    @Override // X.C1425305bE, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ProductFeedAbilityBarView", "com_bytedance_android_shopping_feed_widget_ProductFeedAbilityBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0241  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0DE8 r14) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.widget.ProductFeedAbilityBarView.LIZIZ(X.0DE8):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductFeedAbilityBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0D80 c0d80LIZ = C0D82.LIZ(R.drawable.__res_0x7f0819ef, context, C333640Cvn.LIZJ(R.string.__res_0x7f1182e9));
        this.a = c0d80LIZ;
        C0D80 c0d80LIZ2 = C0D82.LIZ(R.drawable.__res_0x7f0819f1, context, C333640Cvn.LIZJ(R.string.__res_0x7f1182f4));
        this.b = c0d80LIZ2;
        C0D81 c0d81 = new C0D81(context);
        this.c = c0d81;
        C0D80 c0d80LIZ3 = C0D82.LIZ(R.drawable.__res_0x7f0819f0, context, C333640Cvn.LIZJ(R.string.__res_0x7f1182f3));
        this.d = c0d80LIZ3;
        this.f = new HashMap<>();
        C1425305bE.LIZ(this, c0d80LIZ2);
        C1425305bE.LIZ(this, c0d80LIZ);
        if (!C337520D4x.LJ(C337520D4x.LIZIZ())) {
            C1425305bE.LIZ(this, c0d80LIZ3);
        }
        C1425305bE.LIZ(this, c0d81);
    }
}
