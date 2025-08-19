package com.ss.android.ugc.aweme.feed.visual_speech.ui;

import Y.AObjectS157S0100000_19;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VisualSpeechAbstractTextViewHolder extends RecyclerView.ViewHolder {
    public final TextView a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final SmartImageView e;
    public final View f;
    public int g;
    public Companion.SectionStatus h;
    public long i;
    public final AObjectS157S0100000_19 j;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class SectionStatus {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ SectionStatus[] $VALUES;
            public static final SectionStatus LIVE;
            public static final SectionStatus PLAY;

            public static EnumEntries<SectionStatus> getEntries() {
                return $ENTRIES;
            }

            public static SectionStatus[] values() {
                return (SectionStatus[]) $VALUES.clone();
            }

            static {
                SectionStatus sectionStatus = new SectionStatus("PLAY", 0);
                PLAY = sectionStatus;
                SectionStatus sectionStatus2 = new SectionStatus("LIVE", 1);
                LIVE = sectionStatus2;
                SectionStatus[] sectionStatusArr = {sectionStatus, sectionStatus2};
                $VALUES = sectionStatusArr;
                $ENTRIES = EnumEntriesKt.enumEntries(sectionStatusArr);
            }

            public static SectionStatus valueOf(String str) {
                return (SectionStatus) Enum.valueOf(SectionStatus.class, str);
            }

            public SectionStatus(String str, int i) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechAbstractTextViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jh_res_0x7f0abfd9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pu3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3ji_res_0x7f0abfda);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jg_res_0x7f0abfd8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ntk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4b0_res_0x7f0ac4f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = -2;
        this.h = Companion.SectionStatus.PLAY;
        this.i = -1L;
        this.j = new AObjectS157S0100000_19(this, 59);
    }

    public final void h2(Integer num) {
        Companion.SectionStatus sectionStatus;
        Companion.SectionStatus sectionStatus2;
        int i = this.g;
        if (num != null && num.intValue() == i && (sectionStatus2 = Companion.SectionStatus.LIVE) != this.h) {
            this.h = sectionStatus2;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0815d0);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(this.e);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0z1p
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend()));
                    }
                }
            });
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextReverse3));
            this.b.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f081343));
            this.f.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0815d5));
            return;
        }
        int i2 = this.g;
        if ((num != null && num.intValue() == i2) || (sectionStatus = Companion.SectionStatus.PLAY) == this.h) {
            return;
        }
        this.h = sectionStatus;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0815d2);
        lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad2.into(this.e);
        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
        lightenImageRequestBuilderLoad2.display();
        this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextReverse3));
        this.b.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f081342));
        this.f.setBackground(null);
    }
}
