package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C09HB;
import X.C0WV8;
import X.C0X32;
import X.C829940WaL;
import X.C829960WaN;
import Y.ACListenerS21S0300000_20;
import Y.AObjectS326S0200000_8;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.os.Build;
import android.util.Range;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.utils.CommercializeTrack;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public abstract class DanmakuListItemViewHolder extends EzLayoutViewHolder<DanmakuStruct> implements OIDisplayListener {
    public static float i = -1.0f;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public DanmakuStruct h;

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 1.0f;
    }

    public abstract int h2(boolean z);

    public abstract int j2();

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        return C829960WaN.LIZ(this);
    }

    public final Activity getActivity() {
        return C0WV8.LIZ(getContext());
    }

    public final ImageView i2() {
        return (ImageView) this.g.getValue();
    }

    public final TextView k2() {
        return (TextView) this.e.getValue();
    }

    public final ImageView l2() {
        return (ImageView) this.f.getValue();
    }

    public final C0X32 m2() {
        return (C0X32) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String danmaKuId;
        DanmakuStruct danmakuStruct = this.h;
        if (danmakuStruct == null || (danmaKuId = danmakuStruct.getDanmaKuId()) == null) {
            return String.valueOf(hashCode());
        }
        return danmaKuId;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public DanmakuListItemViewHolder(int i2) {
        super(i2);
        this.b = LazyKt__LazyJVMKt.lazy(new AObjectS326S0200000_8(this, Reflection.getOrCreateKotlinClass(C0X32.class), 6));
        this.c = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 346));
        this.d = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 344));
        this.e = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 343));
        this.f = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 345));
        this.g = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 342));
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        String danmaKuId;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        C829960WaN.LIZIZ(contextState, cardCallback);
        DanmakuStruct danmakuStruct = this.h;
        if (danmakuStruct != null && danmakuStruct.isAd()) {
            Aweme aweme = m2().i;
            DanmakuStruct danmakuStruct2 = this.h;
            if (danmakuStruct2 != null) {
                danmaKuId = danmakuStruct2.getDanmaKuId();
            } else {
                danmaKuId = null;
            }
            CommercializeTrack.LIZJ(aweme, danmaKuId, CommercializeTrack.DanmakuPosition.LIST);
        }
    }

    public void o2(DanmakuStruct item, int i2) {
        Intrinsics.checkNotNullParameter(item, "item");
        long offsetTime = item.getOffsetTime() / 1000;
        long j = 60;
        long j2 = offsetTime / j;
        long j3 = offsetTime % j;
        StringBuilder sb = StringBuilderCache.get();
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(':');
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = (TextView) this.c.getValue();
        if (i < 0.0f) {
            i = textView.getPaint().measureText("000:00");
        }
        textView.setMinWidth(MathKt__MathJVMKt.roundToInt(i));
        textView.setText(strRelease);
        p2(item, false);
        q2(item, false);
        View view = this.itemView;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append((char) 65292);
        sb2.append(item.getText());
        sb2.append("，按钮");
        view.setContentDescription(StringBuilderCache.release(sb2));
    }

    public final void p2(DanmakuStruct danmakuStruct, boolean z) {
        final boolean z2;
        String str;
        if (danmakuStruct.getDiggType() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ImageView imageViewL2 = l2();
        Intrinsics.checkNotNullExpressionValue(imageViewL2, "<get-mDiggButton>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewL2, new ACListenerS21S0300000_20(imageViewL2, this, danmakuStruct, 8));
        int i2 = R.drawable.__res_0x7f082cfd;
        if (!z) {
            if (!z2) {
                i2 = R.drawable.__res_0x7f082d02;
            }
            l2().setImageResource(i2);
            ImageView imageViewL22 = l2();
            AhaUtil.Companion.getClass();
            ImageViewCompat.setImageTintList(imageViewL22, ColorStateList.valueOf(C829940WaL.LIZ(getContext(), h2(z2))));
            ImageView imageViewL23 = l2();
            if (z2) {
                str = "已喜欢";
            } else {
                str = "喜欢";
            }
            imageViewL23.setContentDescription(str);
            return;
        }
        l2().setScaleX(0.8f);
        l2().setScaleY(0.8f);
        if (z2) {
            l2().setImageResource(R.drawable.__res_0x7f082cfd);
            ImageView imageViewL24 = l2();
            AhaUtil.Companion.getClass();
            ImageViewCompat.setImageTintList(imageViewL24, ColorStateList.valueOf(C829940WaL.LIZ(getContext(), h2(true))));
        }
        l2().animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).setListener(new AnimatorListenerAdapter() { // from class: X.0WaK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimationEnd(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                String str2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.l2().setScaleX(1.0f);
                this.a.l2().setScaleY(1.0f);
                ImageView imageViewL25 = this.a.l2();
                if (z2) {
                    str2 = "已喜欢";
                } else {
                    str2 = "已取消喜欢";
                }
                if (imageViewL25 != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        imageViewL25.setAccessibilityPaneTitle(str2);
                    } else {
                        imageViewL25.announceForAccessibility(str2);
                    }
                }
                if (!z2) {
                    this.a.l2().setImageResource(R.drawable.__res_0x7f082d02);
                    ImageView imageViewL26 = this.a.l2();
                    AhaUtil.Companion.getClass();
                    ImageViewCompat.setImageTintList(imageViewL26, ColorStateList.valueOf(C829940WaL.LIZ(this.a.getContext(), this.a.h2(false))));
                }
            }
        }).start();
    }

    public final void q2(DanmakuStruct danmakuStruct, boolean z) {
        String str;
        ImageView imageViewI2 = i2();
        Intrinsics.checkNotNullExpressionValue(imageViewI2, "<get-dislikeButton>(...)");
        ViewExtensionsKt.LJIIIIZZ(imageViewI2);
        ImageView imageViewI22 = i2();
        Intrinsics.checkNotNullExpressionValue(imageViewI22, "<get-dislikeButton>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewI22, new ACListenerS21S0300000_20(imageViewI22, this, danmakuStruct, 9));
        final boolean z2 = true;
        if (danmakuStruct.getDislikeType() != 1) {
            z2 = false;
        }
        int i2 = R.drawable.__res_0x7f082d0c;
        if (!z) {
            int iJ2 = j2();
            if (!z2) {
                i2 = R.drawable.__res_0x7f082d0f;
            }
            i2().setImageResource(i2);
            ImageView imageViewI23 = i2();
            AhaUtil.Companion.getClass();
            ImageViewCompat.setImageTintList(imageViewI23, ColorStateList.valueOf(C829940WaL.LIZ(getContext(), iJ2)));
            ImageView imageViewI24 = i2();
            if (z2) {
                str = "已不喜欢";
            } else {
                str = "不喜欢";
            }
            imageViewI24.setContentDescription(str);
            return;
        }
        i2().setScaleX(0.8f);
        i2().setScaleY(0.8f);
        if (z2) {
            i2().setImageResource(R.drawable.__res_0x7f082d0c);
            ImageView imageViewI25 = i2();
            AhaUtil.Companion.getClass();
            ImageViewCompat.setImageTintList(imageViewI25, ColorStateList.valueOf(C829940WaL.LIZ(getContext(), j2())));
        }
        i2().animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).setListener(new AnimatorListenerAdapter() { // from class: X.0WaJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimationEnd(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                String str2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.i2().setScaleX(1.0f);
                this.a.i2().setScaleY(1.0f);
                ImageView imageViewI26 = this.a.i2();
                if (z2) {
                    str2 = "已不喜欢";
                } else {
                    str2 = "已取消不喜欢";
                }
                if (imageViewI26 != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        imageViewI26.setAccessibilityPaneTitle(str2);
                    } else {
                        imageViewI26.announceForAccessibility(str2);
                    }
                }
                if (!z2) {
                    this.a.i2().setImageResource(R.drawable.__res_0x7f082d0f);
                    ImageView imageViewI27 = this.a.i2();
                    AhaUtil.Companion.getClass();
                    ImageViewCompat.setImageTintList(imageViewI27, ColorStateList.valueOf(C829940WaL.LIZ(this.a.getContext(), this.a.h2(false))));
                }
            }
        }).start();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i2, List payloads) {
        DanmakuStruct item = (DanmakuStruct) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i2, payloads);
        this.h = item;
        if (payloads != null && !payloads.isEmpty()) {
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            for (Object obj2 : payloads) {
                if (Intrinsics.areEqual(obj2, (Object) 0)) {
                    p2(item, true);
                    q2(item, false);
                } else if (Intrinsics.areEqual(obj2, (Object) 1)) {
                    p2(item, false);
                    q2(item, true);
                }
            }
            return;
        }
        o2(item, i2);
    }
}
