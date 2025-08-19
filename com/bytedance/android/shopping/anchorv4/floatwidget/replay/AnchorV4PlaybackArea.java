package com.bytedance.android.shopping.anchorv4.floatwidget.replay;

import X.C0CWC;
import X.C0XNL;
import X.C328270Cn8;
import X.C329630CpK;
import X.C337140D3l;
import X.C357840Dtj;
import X.InterfaceC325100Ci1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.host.api.replay.PlaybackProgressEvent;
import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes53.dex */
public final class AnchorV4PlaybackArea extends CardView implements InterfaceC325100Ci1 {
    public Function0<Unit> A;
    public final /* synthetic */ C328270Cn8 a;
    public final View b;
    public final View c;
    public final SimpleDraweeView d;
    public final LottieAnimationView e;
    public final View f;
    public PlayerBlock g;
    public final View h;
    public final SimpleDraweeView i;
    public final TextView j;
    public final TextView k;
    public final ECLottieAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f7048m;
    public final SimpleDraweeView n;
    public int o;
    public int p;
    public boolean q;
    public C0CWC r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f7049t;
    public boolean u;
    public PlayInfo v;
    public ECPDPBaseVideo w;
    public long x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorV4PlaybackArea(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static int LIZIZ(float f, int i, int i2) {
        return (int) (i + ((i2 - i) * f));
    }

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    static {
        new Object() { // from class: X.0CQp
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public final int getCurVideoProgress() {
        float playProgress;
        long jLIZ;
        C329630CpK videoModel;
        PlayerBlock playerBlock = this.g;
        if (playerBlock != null) {
            playProgress = playerBlock.getPlayProgress();
        } else {
            playProgress = 0.0f;
        }
        float f = playProgress / 100;
        PlayerBlock playerBlock2 = this.g;
        if (playerBlock2 != null && (videoModel = playerBlock2.getVideoModel()) != null) {
            jLIZ = videoModel.LIZ();
        } else {
            jLIZ = 0;
        }
        return (int) ((f * jLIZ) / 1000.0f);
    }

    public final void LIZJ() {
        if (this.g != null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlt);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PlayerBlock playerBlock = new PlayerBlock(context, null, null, false, false, false, 1022);
        int iLIZ = C357840Dtj.LIZ(30);
        int iLIZ2 = C357840Dtj.LIZ(36);
        ImageView imageView = playerBlock.h;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = iLIZ;
        layoutParams.height = iLIZ2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        if (viewGroup != null) {
            viewGroup.addView(playerBlock, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        this.g = playerBlock;
    }

    public final void LIZLLL(int i) {
        if (!this.q) {
            if (this.y && getVisibility() == 0) {
                setTranslationY(-i);
                return;
            }
            return;
        }
        if (i > 1000) {
            setVisibility(4);
        } else {
            setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.flo7.rep2.AnchorV4PlaybackArea", "com_bytedance_android_shopping_anchorv4_floatwidget_replay_AnchorV4PlaybackArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onPlaybackPageReturned(PlaybackProgressEvent event) {
        PlayerBlock playerBlock;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.x > 0) {
            if (event.getProgress() - (this.x * 1000) > 0.0f && (playerBlock = this.g) != null) {
                playerBlock.LJJIIZ(event.getProgress());
                return;
            }
            return;
        }
        PlayerBlock playerBlock2 = this.g;
        if (playerBlock2 == null) {
            return;
        }
        playerBlock2.LJJIIZ(event.getProgress());
    }

    @Override // androidx.cardview.widget.CardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.flo7.rep2.AnchorV4PlaybackArea", "com_bytedance_android_shopping_anchorv4_floatwidget_replay_AnchorV4PlaybackArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num = this.s;
        Integer num2 = this.f7049t;
        if (num != null && num2 != null) {
            int iIntValue = num2.intValue();
            int iIntValue2 = num.intValue();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = LIZIZ(f, iIntValue2, iIntValue);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
        if (getVisibility() == 0 && this.z) {
            if (f == 1.0f && getAlpha() != 1.0f) {
                setAlpha(1.0f);
            } else {
                if (f >= 1.0f || getAlpha() == 0.0f) {
                    return;
                }
                setAlpha(0.0f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4PlaybackArea(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C328270Cn8();
        this.o = -1;
        this.p = -1;
        if (C337140D3l.LJFF()) {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d340a, this, true);
        } else {
            PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d340a, this, true);
        }
        setRadius(C357840Dtj.LIZIZ(12));
        setElevation(C357840Dtj.LIZIZ(10));
        setMaxCardElevation(C357840Dtj.LIZIZ(10));
        setCardBackgroundColor(0);
        setAlpha(0.99f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v01);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v00);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0z__res_0x7f0aaf9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0z__res_0x7f0aaf9b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (!C337140D3l.LIZLLL()) {
            LIZJ();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b7u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b7w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b7v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4nm_res_0x7f0ac6cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f7048m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4nl_res_0x7f0ac6cc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (ECLottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.n = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        setVisibility(4);
    }

    public /* synthetic */ AnchorV4PlaybackArea(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d7  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Cis, androidx.lifecycle.LifecycleObserver] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO r15, final X.C0CWC r16, kotlin.jvm.functions.Function0<java.lang.Boolean> r17, final com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r18) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea.LIZ(com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO, X.0CWC, kotlin.jvm.functions.Function0, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = this.o;
        if (i6 >= 0 && (i5 = this.p) >= 0 && (i6 != i || i5 != i2)) {
            layout(i6, i5, (i3 - i) + i6, (i4 - i2) + i5);
        } else {
            super.onLayout(z, i, i2, i3, i4);
        }
    }
}
