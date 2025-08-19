package com.ss.android.ugc.aweme.ad.container.bottomsheet;

import X.C0XNL;
import X.C10838045p;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdDownloadButton extends ConstraintLayout implements DownloadStatusChangeListener {
    public Map<Integer, View> a;
    public boolean b;
    public int c;
    public final int d;
    public final GradientDrawable e;
    public final GradientDrawable f;
    public final GradientDrawable g;
    public AwemeRawAd h;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        AwemeRawAd awemeRawAd;
        String buttonText;
        TextView textView = (TextView) D1(R.id.y1f);
        if (textView != null && (awemeRawAd = this.h) != null && (buttonText = awemeRawAd.getButtonText()) != null) {
            textView.setText(buttonText);
        }
    }

    private final void setProgress(int i) {
        if (!this.b) {
            this.c = i;
            setBackgroundDrawable(this.f);
            invalidate();
        }
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        ImageView imageView = (ImageView) D1(R.id.status_icon);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) D1(R.id.y1f);
        if (textView != null) {
            textView.setText(getContext().getResources().getString(R.string.detail_download_restart));
        }
        this.c = 0;
        setBackgroundDrawable(this.e);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        ImageView imageView = (ImageView) D1(R.id.status_icon);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) D1(R.id.y1f);
        if (textView != null) {
            textView.setText(getContext().getResources().getString(R.string.detail_download_install));
        }
        this.b = true;
        setBackgroundDrawable(this.e);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        ImageView imageView = (ImageView) D1(R.id.status_icon);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) D1(R.id.y1f);
        if (textView != null) {
            textView.setText(getContext().getResources().getString(R.string.detail_download_open));
        }
        this.b = true;
        setBackgroundDrawable(this.e);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.SearchAdDownloadButton", "com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchAdDownloadButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.c;
        if (i > 0 && i <= this.d && !this.b) {
            float measuredWidth = getMeasuredWidth() * ((this.c / this.d) - 0);
            GradientDrawable gradientDrawable = this.g;
            if (gradientDrawable != null) {
                int i2 = (int) 0.0f;
                gradientDrawable.setBounds(i2, i2, (int) (measuredWidth - 0.0f), getMeasuredHeight() - i2);
            }
            GradientDrawable gradientDrawable2 = this.g;
            if (gradientDrawable2 != null) {
                gradientDrawable2.draw(canvas);
            }
            if (this.c == this.d) {
                setBackgroundDrawable(this.e);
                this.b = true;
            }
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchAdDownloadButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        ImageView imageView = (ImageView) D1(R.id.status_icon);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) D1(R.id.status_icon);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageResource(R.drawable.__res_0x7f083238);
        }
        TextView textView = (TextView) D1(R.id.y1f);
        if (textView != null) {
            textView.setText(getContext().getResources().getString(R.string.__res_0x7f1123ba, Integer.valueOf(i)));
        }
        setProgress(i);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        ImageView imageView = (ImageView) D1(R.id.status_icon);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) D1(R.id.status_icon);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageResource(R.drawable.__res_0x7f083239);
        }
        TextView textView = (TextView) D1(R.id.y1f);
        if (textView != null) {
            textView.setText(getContext().getResources().getString(R.string.__res_0x7f1123bc, Integer.valueOf(i)));
        }
        setProgress(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdDownloadButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = 100;
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f = gradientDrawable;
        gradientDrawable.setColor(getResources().getColor(R.color.__res_0x7f06001f, null));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.g = gradientDrawable2;
        gradientDrawable2.setColor(getResources().getColor(R.color.__res_0x7f060156, null));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.e = gradientDrawable3;
        gradientDrawable3.setColor(getResources().getColor(R.color.__res_0x7f060156, null));
        setBackgroundDrawable(gradientDrawable3);
        this.b = false;
        setOutlineProvider(new C10838045p(UnitUtils.dp2px(8.0d)));
        setClipToOutline(true);
    }
}
