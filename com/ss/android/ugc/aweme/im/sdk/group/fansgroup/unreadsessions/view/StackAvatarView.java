package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.view;

import X.C05ID;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StackAvatarView extends FrameLayout {
    private final void setMaskImage(View view) {
        ImageView imageView;
        if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_j_res_0x7f0a4c98)) != null) {
            imageView.setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.unreadsessions.v.StackAvatarView", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_unreadsessions_view_StackAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStackList(C05ID c05id) {
        ImageView imageView;
        ArrayList arrayList = new ArrayList();
        if (arrayList.size() == 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            ImageView imageView2 = null;
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1773, (ViewGroup) null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (viewInflate != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
                imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k_j_res_0x7f0a4c98);
            } else {
                imageView = null;
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView);
            frescoLoadParams.setUrlModel((UrlModel) arrayList.get(size));
            frescoLoadParams.setCallerId("cause_StackAvatarView");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            layoutParams.leftMargin = 0;
            setMaskImage(viewInflate);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            addView(viewInflate, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackAvatarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
