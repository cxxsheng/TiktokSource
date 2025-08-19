package com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback;

import X.C0MYV;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS117S0101000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class FansAvatarQueueView extends ConstraintLayout {
    public final List<DuxAvatar> getAvatars() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : ViewKt.getChildren(this)) {
            if (obj instanceof DuxAvatar) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.FansAvatarQueueView", "com_ss_android_ugc_aweme_im_sdk_module_creatorfeedback_FansAvatarQueueView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansAvatarQueueView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0c3e, this);
    }

    public final void configAvatarSize(DuxAvatar.AvatarSize size, int i) {
        int i2;
        float f;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(size, "size");
        Iterator<T> it = ViewKt.getChildren(this).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View view = (View) it.next();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.avatar.DuxAvatar");
            DuxAvatar duxAvatar = (DuxAvatar) view;
            duxAvatar.setAvatarSize(size);
            if (size.getDpValue() >= DuxAvatar.AvatarSize.DP_40.getDpValue()) {
                f = 3;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 2;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            C0MYV.LIZJ(duxAvatar, new ALambdaS117S0101000_13(iRoundToInt, size, 4));
            duxAvatar.setAvatarInset(iRoundToInt);
            duxAvatar.getContentImageView().setContentPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (!Intrinsics.areEqual(view, CollectionsKt___CollectionsKt.first((List) ViewKt.getChildren(this)))) {
                C0MYV.LIZJ(duxAvatar, new ALambdaS897S0100000_13(size, 523));
            }
        }
        int childCount = getChildCount();
        for (i2 = 0; i2 < childCount; i2++) {
            if (i2 >= 3) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "getChildAt(...)");
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
            }
        }
    }
}
