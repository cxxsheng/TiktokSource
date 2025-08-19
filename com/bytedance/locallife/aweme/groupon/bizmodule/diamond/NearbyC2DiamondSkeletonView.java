package com.bytedance.locallife.aweme.groupon.bizmodule.diamond;

import X.C0XNL;
import X.C1224850hs0;
import X.C989930bl6;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NearbyC2DiamondSkeletonView extends FrameLayout {
    public final Activity a;

    public final Activity getActivity() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.NearbyC2DiamondSkeletonView", "com_bytedance_locallife_aweme_groupon_bizmodule_diamond_NearbyC2DiamondSkeletonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2DiamondSkeletonView(Context context, AttributeSet attributeSet) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view;
        Activity activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        LinearLayout linearLayout;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity2 = context instanceof Activity ? (Activity) context : null;
        this.a = activity2;
        if (!C989930bl6.LIZIZ() || activity2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C1224850hs0.LIZIZ(activity2, R.layout.__res_0x7f0d268d, "diamond_loading_view")) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d268d, this, true);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f5b);
        Intrinsics.checkNotNull(viewGroup);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            if (C989930bl6.LIZIZ() && (activity = this.a) != null) {
                View viewLIZIZ = C1224850hs0.LIZIZ(activity, R.layout.__res_0x7f0d268e, "diamond_loading_view");
                if ((viewLIZIZ instanceof LinearLayout) && (linearLayout = (LinearLayout) viewLIZIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(0, -1, 1.0f));
                    linearLayout.setGravity(17);
                    linearLayout.setOrientation(1);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = linearLayout;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d268e, viewGroup, false);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d268e, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
            }
            arrayList.add(view);
            i++;
        } while (i < 5);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            viewGroup.addView((View) it.next());
        }
    }
}
