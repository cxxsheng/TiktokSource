package com.ss.android.ugc.aweme.ad.feed.summercharge.card;

import X.C085A;
import X.C0XNL;
import X.C21409518ji;
import X.C2227308hI;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.summercharge.card.AdSummerChargeCard;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.SummerChargeCardInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AdSummerChargeCard extends FrameLayout {
    public Function0<Unit> a;
    public Function0<Unit> b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public Bitmap f;
    public View g;
    public AnimatedDrawable2 h;
    public File i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8500m;
    public boolean n;
    public volatile boolean o;
    public boolean p;
    public final float q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public SummerChargeCardInfo f8501t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    public final Function0<Unit> getChargeFullCallback() {
        return this.a;
    }

    public final Function0<Unit> getOnCardClick() {
        return this.b;
    }

    private final C21409518ji getChargeAnimatableListener() {
        return (C21409518ji) this.u.getValue();
    }

    private final Runnable getFallbackRunnable() {
        return (Runnable) this.y.getValue();
    }

    private final Runnable getGroupElementRunnable() {
        return (Runnable) this.w.getValue();
    }

    private final Runnable getGroupElementRunnable2() {
        return (Runnable) this.x.getValue();
    }

    private final Runnable getSingleElementRunnable() {
        return (Runnable) this.v.getValue();
    }

    public final HashMap<Animator, ImageView> getChargeIconAnimMap() {
        return (HashMap) this.k.getValue();
    }

    public final LinkedList<ImageView> getChargeIconQueue() {
        return (LinkedList) this.j.getValue();
    }

    public final void LIZJ() {
        LinkedList<ImageView> chargeIconQueue = getChargeIconQueue();
        ImageView imageView = new ImageView(getContext());
        int i = this.r;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(i, i));
        imageView.setImageBitmap(this.f);
        chargeIconQueue.addFirst(imageView);
    }

    public final void LIZLLL() {
        setVisibility(8);
        this.l = false;
        this.p = false;
        LJIIIIZZ(true);
        TimonTransmit.android_view_View_removeCallbacks(this, getFallbackRunnable());
    }

    public final void LJFF() {
        if (!this.l) {
            return;
        }
        LJI();
        AnimatedDrawable2 animatedDrawable2 = this.h;
        if (animatedDrawable2 != null) {
            animatedDrawable2.setAnimationListener(getChargeAnimatableListener());
        }
        AnimatedDrawable2 animatedDrawable22 = this.h;
        if (animatedDrawable22 != null) {
            animatedDrawable22.start();
        }
        this.o = false;
    }

    public final void LJI() {
        TimonTransmit.android_view_View_postDelayed(this, getGroupElementRunnable(), 900L);
        if (!this.n) {
            TimonTransmit.android_view_View_postDelayed(this, getGroupElementRunnable2(), 2600L);
        }
    }

    public final void LIZ() {
        long jLongValue;
        Long countdown;
        if (this.p) {
            return;
        }
        this.p = true;
        Runnable fallbackRunnable = getFallbackRunnable();
        SummerChargeCardInfo summerChargeCardInfo = this.f8501t;
        if (summerChargeCardInfo != null && (countdown = summerChargeCardInfo.getCountdown()) != null) {
            jLongValue = countdown.longValue();
        } else {
            jLongValue = 5000;
        }
        TimonTransmit.android_view_View_postDelayed(this, fallbackRunnable, jLongValue);
    }

    public final void LJ() {
        if (this.o) {
            return;
        }
        AnimatedDrawable2 animatedDrawable2 = this.h;
        if (animatedDrawable2 != null) {
            animatedDrawable2.setAnimationListener(null);
        }
        AnimatedDrawable2 animatedDrawable22 = this.h;
        if (animatedDrawable22 != null) {
            animatedDrawable22.pause();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, getSingleElementRunnable());
        TimonTransmit.android_view_View_removeCallbacks(this, getGroupElementRunnable());
        this.o = true;
    }

    public final void LJII() {
        if (!this.f8500m && getChargeIconQueue().isEmpty()) {
            int i = 0;
            do {
                LIZJ();
                i++;
            } while (i < 13);
            this.f8500m = true;
        }
        getSingleElementRunnable().run();
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 100L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 200L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 250L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 400L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 500L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 550L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 600L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 800L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 900L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 950L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 1100L);
        TimonTransmit.android_view_View_postDelayed(this, getSingleElementRunnable(), 1200L);
    }

    public final void setChargeFullCallback(Function0<Unit> function0) {
        this.a = function0;
    }

    public final void setOnCardClick(Function0<Unit> function0) {
        this.b = function0;
    }

    private final void setChargeWebP(UrlModel urlModel) {
        Object objLIZ = this.i;
        if (objLIZ == null) {
            objLIZ = C2227308hI.LIZ(urlModel);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(objLIZ);
        lightenImageRequestBuilderLoad.autoPlayAnimations(false);
        lightenImageRequestBuilderLoad.into(this.c);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("AdSummerChargeCard");
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.18jf
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                String message;
                Intrinsics.checkNotNullParameter(uri, "uri");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load charge webp failed ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                AdALogHelper.LIZIZ("AdSummerChargeCard", StringBuilderCache.release(sb));
                this.LIZIZ.LIZ();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (animatable instanceof AnimatedDrawable2) {
                    AdSummerChargeCard adSummerChargeCard = this.LIZIZ;
                    adSummerChargeCard.h = (AnimatedDrawable2) animatable;
                    adSummerChargeCard.LJIIIZ(true);
                    return;
                }
                this.LIZIZ.LIZ();
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.summercharge.car.AdSummerChargeCard", "com_ss_android_ugc_aweme_ad_feed_summercharge_card_AdSummerChargeCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(final boolean z) {
        SummerChargeCardInfo summerChargeCardInfo = this.f8501t;
        if (summerChargeCardInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("summerCardInfo is null!! cant run loadResAndStart(");
            sb.append(z);
            sb.append(')');
            AdALogHelper.LIZIZ("AdSummerChargeCard", StringBuilderCache.release(sb));
            return;
        }
        if (LJIIIZ(z)) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(summerChargeCardInfo.getElementUrl()));
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("AdSummerChargeCard");
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.18jg
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                AdSummerChargeCard adSummerChargeCard = this.a;
                adSummerChargeCard.f = bitmap;
                adSummerChargeCard.LJIIIZ(z);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                String message;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load element bitmap failed ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                AdALogHelper.LIZIZ("AdSummerChargeCard", StringBuilderCache.release(sb2));
                if (z) {
                    this.a.LIZ();
                }
            }
        });
        if (!z) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(summerChargeCardInfo.getImageUrl()));
            lightenImageRequestBuilderLoad2.with(getContext());
            lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad2.download(new ImageDownloadListener() { // from class: X.18jj
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    this.LIZ.i = file;
                }
            });
            return;
        }
        setChargeWebP(summerChargeCardInfo.getImageUrl());
    }

    public final void LJIIIIZZ(boolean z) {
        this.o = true;
        AnimatedDrawable2 animatedDrawable2 = this.h;
        if (animatedDrawable2 != null) {
            animatedDrawable2.setAnimationListener(null);
        }
        AnimatedDrawable2 animatedDrawable22 = this.h;
        if (animatedDrawable22 != null) {
            animatedDrawable22.stop();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, getSingleElementRunnable());
        TimonTransmit.android_view_View_removeCallbacks(this, getGroupElementRunnable());
        if (z) {
            Set<Map.Entry<Animator, ImageView>> setEntrySet = getChargeIconAnimMap().entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                ((Animator) entry.getKey()).cancel();
                ((View) entry.getValue()).setAlpha(0.0f);
            }
        }
        getChargeIconAnimMap().clear();
    }

    public final boolean LJIIIZ(boolean z) {
        boolean z2;
        boolean z3;
        AnimatedDrawable2 animatedDrawable2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStartCharge: ");
        sb.append(z);
        sb.append(' ');
        if (this.h != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(' ');
        if (this.h != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(' ');
        sb.append(this.l);
        StringBuilderCache.release(sb);
        if (this.l && z && (animatedDrawable2 = this.h) != null && this.f != null) {
            this.o = false;
            this.n = false;
            animatedDrawable2.setAnimationListener(getChargeAnimatableListener());
            animatedDrawable2.start();
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSummerChargeCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2124, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zi_), new ACListenerS40S0100000_2(this, 1387));
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.deo);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.der);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.den);
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(62));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(164));
        this.q = C085A.LIZIZ(4);
        this.r = (int) C085A.LIZIZ(40);
        this.s = (int) C085A.LIZIZ(50);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 126));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 130));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 128));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 129));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, NitaOptAB.OPEN_ALL));
    }
}
