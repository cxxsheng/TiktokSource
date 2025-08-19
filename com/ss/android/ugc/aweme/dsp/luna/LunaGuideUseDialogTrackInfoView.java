package com.ss.android.ugc.aweme.dsp.luna;

import X.C0XNL;
import X.C2198111Ati;
import X.InterfaceC830780Wbh;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.SingleSongInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LunaGuideUseDialogTrackInfoView extends LinearLayout {
    public LinearLayout a;
    public View b;
    public TextView c;
    public ImageView d;
    public LinearLayout e;
    public View f;
    public TextView g;
    public ImageView h;
    public LinearLayout i;
    public View j;
    public TextView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super DialogTouchArea, Unit> f9594m;

    public final InterfaceC830780Wbh getTrackInfoViewShowErrorListener() {
        return null;
    }

    public final void setTrackInfoViewShowErrorListener(InterfaceC830780Wbh interfaceC830780Wbh) {
    }

    public final Function1<DialogTouchArea, Unit> getOnLyricViewTouchAreaClick() {
        return this.f9594m;
    }

    public final void setOnLyricViewTouchAreaClick(Function1<? super DialogTouchArea, Unit> function1) {
        this.f9594m = function1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaGuideUseDialogTrackInfoView", "com_ss_android_ugc_aweme_dsp_luna_LunaGuideUseDialogTrackInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(GuideUseLunaDialogInfoResponse guideUseLunaDialogInfoResponse) {
        SingleSongInfo singleSongInfo;
        if (guideUseLunaDialogInfoResponse != null) {
            singleSongInfo = guideUseLunaDialogInfoResponse.getSingleSongInfo();
        } else {
            singleSongInfo = null;
        }
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.j;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (singleSongInfo != null) {
            if (singleSongInfo.getCollectedCount() == null && singleSongInfo.getCommentCount() == null && singleSongInfo.getSharedCount() == null) {
                return;
            }
            Integer collectedCount = singleSongInfo.getCollectedCount();
            if (collectedCount != null) {
                int iIntValue = collectedCount.intValue();
                LinearLayout linearLayout = this.a;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                TextView textView = this.c;
                if (textView != null) {
                    textView.setText(C2198111Ati.LIZ(iIntValue));
                }
                TextView textView2 = this.c;
                if (textView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("收藏 ");
                    sb.append(C2198111Ati.LIZ(iIntValue));
                    textView2.setContentDescription(StringBuilderCache.release(sb));
                }
            }
            Integer commentCount = singleSongInfo.getCommentCount();
            if (commentCount != null) {
                int iIntValue2 = commentCount.intValue();
                LinearLayout linearLayout2 = this.e;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                TextView textView3 = this.g;
                if (textView3 != null) {
                    textView3.setText(C2198111Ati.LIZ(iIntValue2));
                }
                TextView textView4 = this.g;
                if (textView4 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("评论 ");
                    sb2.append(C2198111Ati.LIZ(iIntValue2));
                    textView4.setContentDescription(StringBuilderCache.release(sb2));
                }
            }
            Integer sharedCount = singleSongInfo.getSharedCount();
            if (sharedCount == null) {
                return;
            }
            int iIntValue3 = sharedCount.intValue();
            LinearLayout linearLayout3 = this.i;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            TextView textView5 = this.k;
            if (textView5 != null) {
                textView5.setText(C2198111Ati.LIZ(iIntValue3));
            }
            TextView textView6 = this.k;
            if (textView6 == null) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("分享 ");
            sb3.append(C2198111Ati.LIZ(iIntValue3));
            textView6.setContentDescription(StringBuilderCache.release(sb3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaGuideUseDialogTrackInfoView(Context context, AttributeSet attributeSet) {
        Integer numValueOf;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e1a});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060192)));
            typedArrayObtainStyledAttributes.recycle();
        } else {
            numValueOf = null;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d241d, this);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p___res_0x7f0a6c3c);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d6j);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d5x);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d5__res_0x7f0a1f30);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p___res_0x7f0a6c3d);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.eap);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d_j);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d_i_res_0x7f0a2054);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p_z_res_0x7f0a6c57);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x4e);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x1__res_0x7f0a9cee);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x3h);
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            ImageView imageView = this.d;
            if (imageView != null) {
                ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(iIntValue));
            }
            TextView textView = this.c;
            if (textView != null) {
                textView.setTextColor(iIntValue);
            }
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                ImageViewCompat.setImageTintList(imageView2, ColorStateList.valueOf(iIntValue));
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                textView2.setTextColor(iIntValue);
            }
            ImageView imageView3 = this.l;
            if (imageView3 != null) {
                ImageViewCompat.setImageTintList(imageView3, ColorStateList.valueOf(iIntValue));
            }
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setTextColor(iIntValue);
            }
        }
    }
}
