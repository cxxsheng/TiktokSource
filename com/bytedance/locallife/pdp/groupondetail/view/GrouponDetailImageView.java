package com.bytedance.locallife.pdp.groupondetail.view;

import X.C0XNL;
import X.C1906080zal;
import X.C2182508a4;
import X.C2184108aK;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GrouponDetailImageView extends RoundFrameLayout {
    public final SmartImageView c;
    public final FrameLayout d;
    public final DuxTextView e;

    @Override // com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.GrouponDetailImageView", "com_bytedance_locallife_pdp_groupondetail_view_GrouponDetailImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVO(C2184108aK vo) {
        int iIntValue;
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        Intrinsics.checkNotNullParameter(vo, "vo");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) vo.LJ());
        lightenImageRequestBuilderLoad.into(this.c);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.08aM
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (imageInfo != null) {
                    SmartImageView smartImageView = this.LIZIZ.c;
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    layoutParams.height = (imageInfo.getHeight() * (C305480BrT.LIZJ() - (C1906080zal.LIZIZ(12) * 4))) / imageInfo.getWidth();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                }
            }
        });
        int iLIZIZ4 = 0;
        if (TextUtils.isEmpty(vo.LIZLLL())) {
            this.d.setVisibility(8);
        } else {
            this.e.setText(vo.LIZLLL());
            this.d.setVisibility(0);
        }
        Integer numLJFF = vo.LJFF();
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        if ((iIntValue & 1) == 1) {
            iLIZIZ = C1906080zal.LIZIZ(12);
        } else {
            iLIZIZ = 0;
        }
        Integer numLJFF2 = vo.LJFF();
        if (numLJFF2 != null && (numLJFF2.intValue() & 2) == 2) {
            iLIZIZ2 = C1906080zal.LIZIZ(12);
        } else {
            iLIZIZ2 = 0;
        }
        Integer numLJFF3 = vo.LJFF();
        if (numLJFF3 != null && (numLJFF3.intValue() & 8) == 8) {
            iLIZIZ3 = C1906080zal.LIZIZ(12);
        } else {
            iLIZIZ3 = 0;
        }
        Integer numLJFF4 = vo.LJFF();
        if (numLJFF4 != null && (numLJFF4.intValue() & 4) == 4) {
            iLIZIZ4 = C1906080zal.LIZIZ(12);
        }
        setRadius(iLIZIZ, iLIZIZ2, iLIZIZ3, iLIZIZ4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GrouponDetailImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponDetailImageView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d218f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.image);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.image)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fv_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.desc_container)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.desc)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = duxTextView;
        C2182508a4.LJ(duxTextView, 14.0f);
    }
}
