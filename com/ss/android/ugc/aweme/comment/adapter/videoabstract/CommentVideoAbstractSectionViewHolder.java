package com.ss.android.ugc.aweme.comment.adapter.videoabstract;

import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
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
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentVideoAbstractSectionViewHolder extends RecyclerView.ViewHolder {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final SmartImageView d;
    public final View e;
    public int f;
    public Companion.SectionStatus g;
    public long h;
    public final AObjectS157S0100000_19 i;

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

    public final void h2(Integer num) {
        Companion.SectionStatus sectionStatus;
        Companion.SectionStatus sectionStatus2;
        int i = this.f;
        if (num != null && num.intValue() == i && (sectionStatus2 = Companion.SectionStatus.LIVE) != this.g) {
            this.g = sectionStatus2;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f08547e);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(this.d);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0z1o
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
            this.e.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0808c3));
            return;
        }
        int i2 = this.f;
        if ((num != null && num.intValue() == i2) || (sectionStatus = Companion.SectionStatus.PLAY) == this.g) {
            return;
        }
        this.g = sectionStatus;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f08547f);
        lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad2.into(this.d);
        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
        lightenImageRequestBuilderLoad2.display();
        this.e.setBackground(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentVideoAbstractSectionViewHolder(View itemView) {
        FragmentActivity fragmentActivity;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jh_res_0x7f0abfd9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3ji_res_0x7f0abfda);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jg_res_0x7f0abfd8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ntk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4b0_res_0x7f0ac4f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = -2;
        this.g = Companion.SectionStatus.PLAY;
        this.h = -1L;
        this.i = new AObjectS157S0100000_19(this, 40);
        Context context = this.itemView.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            CommentService.LIZ.getClass();
            CommentColorMode commentColorModeLLIL = CommentServiceImpl.LLLL().LLIL(fragmentActivity);
            commentColorModeLLIL = commentColorModeLLIL == null ? CommentColorMode.MODE_LIGHT : commentColorModeLLIL;
            smartImageView.setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(fragmentActivity, R.color.TextPrimary, commentColorModeLLIL), PorterDuff.Mode.SRC_IN));
            textView.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.TextPrimary, commentColorModeLLIL));
            textView2.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.TextPrimary, commentColorModeLLIL));
            textView3.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.TextPrimary, commentColorModeLLIL));
        }
    }
}
