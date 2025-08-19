package com.ss.android.ugc.aweme.movie.view;

import X.C085A;
import X.C0XNL;
import X.C1384390m1K;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.CreativeMovieTagAnchorConfig;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FeedMvTagView extends FrameLayout {
    public RemoteImageView a;
    public DmtTextView b;
    public ImageView c;
    public LinearLayout d;

    public final RemoteImageView getMMvIcon() {
        return this.a;
    }

    public final DmtTextView getMMvName() {
        return this.b;
    }

    public final ImageView getMRightArrow() {
        return this.c;
    }

    public final LinearLayout getMTagContainer() {
        return this.d;
    }

    public final void setMMvIcon(RemoteImageView remoteImageView) {
        this.a = remoteImageView;
    }

    public final void setMMvName(DmtTextView dmtTextView) {
        this.b = dmtTextView;
    }

    public final void setMRightArrow(ImageView imageView) {
        this.c = imageView;
    }

    public final void setMTagContainer(LinearLayout linearLayout) {
        this.d = linearLayout;
    }

    public final void setBackground(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                linearLayout.setBackground(getResources().getDrawable(iIntValue));
            }
        }
    }

    public final void setTagName(String str) {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            if (str == null) {
                str = ((C1384390m1K) CreativeMovieTagAnchorConfig.LIZIZ.getValue()).LIZ();
            }
            dmtTextView.setText(str);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.v.FeedMvTagView", "com_ss_android_ugc_aweme_movie_view_FeedMvTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIcon(UrlModel urlModel) {
        if (urlModel != null) {
            FrescoHelper.LJIIJJI(urlModel, this.a);
            return;
        }
        if (((C1384390m1K) CreativeMovieTagAnchorConfig.LIZIZ.getValue()).LIZJ()) {
            RemoteImageView remoteImageView = this.a;
            if (remoteImageView == null) {
                return;
            }
            remoteImageView.setImageResource(R.drawable.__res_0x7f084206);
            return;
        }
        RemoteImageView remoteImageView2 = this.a;
        if (remoteImageView2 == null) {
            return;
        }
        remoteImageView2.setImageResource(R.drawable.__res_0x7f080ec0);
    }

    public final void setTagContainer(Integer num) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        if (num != null) {
            int iIntValue = num.intValue();
            LinearLayout linearLayout = this.d;
            if (linearLayout != null && (layoutParams3 = linearLayout.getLayoutParams()) != null) {
                layoutParams3.width = iIntValue;
            }
            LinearLayout linearLayout2 = this.d;
            if (linearLayout2 != null && (layoutParams2 = linearLayout2.getLayoutParams()) != null) {
                layoutParams2.height = (int) C085A.LIZIZ(40);
            }
            RemoteImageView remoteImageView = this.a;
            if (remoteImageView != null) {
                layoutParams = remoteImageView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) C085A.LIZIZ(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedMvTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d05e9, this);
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m_9);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2qr_res_0x7f0abaaf);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j4j);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rw0);
    }
}
