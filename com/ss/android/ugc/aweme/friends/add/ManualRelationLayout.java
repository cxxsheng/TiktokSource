package com.ss.android.ugc.aweme.friends.add;

import X.C05AE;
import X.C0MCE;
import X.C0MCF;
import X.C0MCG;
import X.C0MCH;
import X.C0MCI;
import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class ManualRelationLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public int a;
    public String b;
    public final C0MCI c;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        LIZ(getWidth());
    }

    private final List<C0MCH> getItems() {
        Activity activity;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        ABManager aBManager = ABManager.getInstance();
        C0MCF[] c0mcfArr = C0MCG.LIZ;
        C0MCF[] c0mcfArr2 = (C0MCF[]) aBManager.getValueSafely(true, "find_friends_top_icons", 31744, C0MCF[].class, c0mcfArr);
        if (c0mcfArr2 != null) {
            c0mcfArr = c0mcfArr2;
        }
        ArrayList arrayList = new ArrayList(c0mcfArr.length);
        for (C0MCF c0mcf : c0mcfArr) {
            ALambdaS312S0300000_38 aLambdaS312S0300000_38 = new ALambdaS312S0300000_38(c0mcf, activity, this, 2);
            c0mcf.getClass();
            String strLIZJ = c0mcf.LIZJ();
            String str = "";
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZIZ = c0mcf.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String strLIZ = c0mcf.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            arrayList.add(new C0MCH(strLIZJ, strLIZIZ, str, aLambdaS312S0300000_38));
        }
        return arrayList;
    }

    public final void setEnterFrom(String str) {
        this.b = str;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LIZ(UIUtils.getScreenWidth(getContext()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.add25.ManualRelationLayout", "com_ss_android_ugc_aweme_friends_add_ManualRelationLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        int i2;
        int i3;
        int childCount = getChildCount();
        if (childCount != 0 && i > 0 && this.a != i) {
            this.a = i;
            int iDp2px = UnitUtils.dp2px(16);
            int iDp2px2 = UnitUtils.dp2px(4);
            int iDp2px3 = UnitUtils.dp2px(6);
            int iCoerceAtMost = (int) (((i - (iDp2px * 2)) - ((iDp2px2 * 2) * (r2 - 1))) / RangesKt___RangesKt.coerceAtMost(childCount, 4));
            for (int i4 = 0; i4 < childCount; i4++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iCoerceAtMost, UnitUtils.dp2px(80));
                    if (i4 == 0) {
                        i2 = iDp2px;
                    } else {
                        i2 = iDp2px2;
                    }
                    layoutParams.setMarginStart(i2);
                    if (i4 == childCount - 1) {
                        i3 = iDp2px;
                    } else {
                        i3 = iDp2px2;
                    }
                    layoutParams.setMarginEnd(i3);
                    layoutParams.topMargin = iDp2px3;
                    layoutParams.bottomMargin = iDp2px3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualRelationLayout(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.c = C0MCI.LIZ;
        for (C0MCH data : getItems()) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C0MCE c0mce = new C0MCE(context2);
            Intrinsics.checkNotNullParameter(data, "data");
            c0mce.c = data;
            c0mce.a.setText(data.LIZ);
            C05AE.LIZ(c0mce, data.LIZ);
            RemoteImageView remoteImageView = c0mce.b;
            if (TiktokSkinHelper.isNightMode()) {
                str = data.LIZJ;
            } else {
                str = data.LIZIZ;
            }
            FrescoHelper.bindImage(remoteImageView, str);
            addView(c0mce);
        }
        LIZ(UIUtils.getScreenWidth(context));
    }
}
