package com.ss.android.ugc.aweme.ad.similaradvert;

import X.C0XNL;
import X.C215361199w;
import X.C2227308hI;
import X.C541390L5a;
import X.C541500L5l;
import X.C541520L5n;
import X.C541550L5q;
import X.InterfaceC541490L5k;
import X.InterfaceC541510L5m;
import X.InterfaceC541560L5r;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS157S0101000_12;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class AdSimilarAdvertView extends FrameLayout {
    public Map<Integer, View> a;
    public int b;
    public int c;
    public int d;
    public int e;
    public long f;
    public long g;
    public CountDownLatch h;
    public InterfaceC541490L5k i;
    public InterfaceC541560L5r j;
    public String k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<Integer, C541520L5n> f8514m;
    public final Map<Integer, Boolean> n;
    public final C541500L5l o;

    public final int getAdStatus() {
        return this.e;
    }

    public final InterfaceC541490L5k getCallback() {
        return this.i;
    }

    public final CountDownLatch getCountDownLatch() {
        return this.h;
    }

    public final int getItemViewCount() {
        return this.d;
    }

    public final InterfaceC541560L5r getItemViewLoadCallback() {
        return this.j;
    }

    public final HashMap<Integer, C541520L5n> getItemViewMap() {
        return this.f8514m;
    }

    public final long getShowStartTime() {
        return this.f;
    }

    public final long getStayTime() {
        return this.g;
    }

    public final String getTitle() {
        return this.k;
    }

    public final int getViewHeight() {
        return this.c;
    }

    public final int getViewWidth() {
        return this.b;
    }

    public final float getTranslationYPix() {
        return ((Number) this.l.getValue()).floatValue();
    }

    public final void LIZLLL() {
        C541520L5n c541520L5n;
        this.f = System.currentTimeMillis();
        setVisibility(0);
        setAlpha(1.0f);
        LIZ(R.id.gme).animate().setStartDelay(240L).setDuration(240L).alpha(1.0f).translationY(0.0f).start();
        LIZ(R.id.ni__res_0x7f0a5aef).animate().setStartDelay(240L).setDuration(240L).alpha(1.0f).translationY(0.0f).start();
        if (this.d == 1 && (c541520L5n = this.f8514m.get(0)) != null) {
            C541390L5a.LIZ(c541520L5n, 0, new ALambdaS843S0100000_12(this, 39)).start();
        }
        if (this.d > 1) {
            for (Map.Entry<Integer, C541520L5n> entry : this.f8514m.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                C541520L5n value = entry.getValue();
                int i = iIntValue + 1;
                int i2 = this.d;
                if (i == i2) {
                    C541390L5a.LIZ(value, iIntValue, new ALambdaS157S0101000_12(this, iIntValue, 1)).start();
                } else if (i < i2) {
                    C541390L5a.LIZ(value, iIntValue, new ALambdaS157S0101000_12(this, iIntValue, 2)).start();
                }
            }
        }
        InterfaceC541490L5k interfaceC541490L5k = this.i;
        if (interfaceC541490L5k != null) {
            interfaceC541490L5k.onShowStart();
        }
    }

    public final void LJ() {
        ((DmtTextView) LIZ(R.id.gme)).setAlpha(0.0f);
        LIZ(R.id.ni__res_0x7f0a5aef).setAlpha(0.0f);
        LIZ(R.id.gme).setTranslationY(getTranslationYPix());
        LIZ(R.id.ni__res_0x7f0a5aef).setTranslationY(getTranslationYPix());
        for (Map.Entry<Integer, C541520L5n> entry : this.f8514m.entrySet()) {
            entry.getKey().intValue();
            C541520L5n value = entry.getValue();
            value.setAlpha(0.0f);
            value.setTranslationY(getTranslationYPix());
        }
        Iterator<Integer> it = this.n.keySet().iterator();
        while (it.hasNext()) {
            this.n.put(Integer.valueOf(it.next().intValue()), Boolean.FALSE);
        }
        setVisibility(8);
        this.f = 0L;
    }

    public final void setAdStatus(int i) {
        this.e = i;
    }

    public final void setCallback(InterfaceC541490L5k interfaceC541490L5k) {
        this.i = interfaceC541490L5k;
    }

    public final void setItemViewCount(int i) {
        this.d = i;
    }

    public final void setItemViewLoadCallback(InterfaceC541560L5r interfaceC541560L5r) {
        this.j = interfaceC541560L5r;
    }

    public final void setShowStartTime(long j) {
        this.f = j;
    }

    public final void setStayTime(long j) {
        this.g = j;
    }

    public final void setViewHeight(int i) {
        this.c = i;
    }

    public final void setViewWidth(int i) {
        this.b = i;
    }

    public final void setCountDownLatch(CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(countDownLatch, "<set-?>");
        this.h = countDownLatch;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k = str;
    }

    public final int LIZJ(float f) {
        return (int) UIUtils.dip2Px(getContext(), f);
    }

    public final View LIZ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sim61.AdSimilarAdvertView", "com_ss_android_ugc_aweme_ad_similaradvert_AdSimilarAdvertView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0L5l] */
    public AdSimilarAdvertView(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.h = new CountDownLatch(3);
        this.k = "";
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4((Context) context, 130));
        this.f8514m = new HashMap<>();
        Boolean bool = Boolean.FALSE;
        this.n = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, bool), TuplesKt.to(1, bool), TuplesKt.to(2, bool));
        View.inflate(context, R.layout.__res_0x7f0d20f1, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.ni__res_0x7f0a5aef), new ACListenerS49S0100000_12(this, 11));
        this.o = new InterfaceC541510L5m() { // from class: X.0L5l
            @Override // X.InterfaceC541510L5m
            public final void onClick() {
                InterfaceC541490L5k callback = this.LIZ.getCallback();
                if (callback != null) {
                    callback.LIZJ();
                }
            }
        };
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            this.b = getMeasuredWidth();
            this.c = getMeasuredHeight();
        }
    }

    public final void LIZIZ(C215361199w data, String str) {
        List<? extends Aweme> listFilterNotNull;
        Video video;
        UrlModel originCover;
        FrameLayout.LayoutParams layoutParams;
        String str2 = str;
        Intrinsics.checkNotNullParameter(data, "data");
        List<Aweme> listLIZ = data.LIZ();
        if (listLIZ != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZ)) != null) {
            ((TextView) LIZ(R.id.gme)).setText(str2);
            if (str2 == null) {
                str2 = "";
            }
            this.k = str2;
            this.d = listFilterNotNull.size();
            this.h = new CountDownLatch(this.d);
            LIZ(R.id.gme).setClickable(true);
            this.f8514m.clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LIZ(R.id.pr1));
            int i = this.d;
            for (final int i2 = 0; i2 < i; i2++) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final C541520L5n c541520L5n = new C541520L5n(context);
                c541520L5n.setRadius(LIZJ(2.0f));
                c541520L5n.setAdStatus(this.e);
                c541520L5n.setTitle(this.k);
                c541520L5n.setAlpha(0.0f);
                c541520L5n.setTranslationY(getTranslationYPix());
                c541520L5n.setImageDisplayListener(new DummyImageDisplayListener() { // from class: X.0L5o
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        this.LIZIZ.n.put(Integer.valueOf(i2), Boolean.FALSE);
                        InterfaceC541560L5r itemViewLoadCallback = this.LIZIZ.getItemViewLoadCallback();
                        if (itemViewLoadCallback != null) {
                            itemViewLoadCallback.onFailed(i2);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        this.LIZIZ.getCountDownLatch().countDown();
                        this.LIZIZ.n.put(Integer.valueOf(i2), Boolean.TRUE);
                        InterfaceC541560L5r itemViewLoadCallback = this.LIZIZ.getItemViewLoadCallback();
                        if (itemViewLoadCallback != null) {
                            itemViewLoadCallback.onComplete(i2);
                        }
                    }
                });
                c541520L5n.setItemViewCallback(this.o);
                if (i2 == 0) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, LIZJ(115.0f), 1.0f);
                    layoutParams2.gravity = 80;
                    layoutParams2.setMargins(0, 0, 0, LIZJ(10.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c541520L5n, layoutParams2);
                } else {
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, LIZJ(115.0f), 1.0f);
                    layoutParams3.gravity = 80;
                    layoutParams3.setMargins(LIZJ(4.0f), 0, 0, LIZJ(10.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c541520L5n, layoutParams3);
                }
                c541520L5n.h = listFilterNotNull;
                c541520L5n.g = i2;
                Aweme aweme = listFilterNotNull.get(i2);
                if (aweme != null) {
                    Video video2 = aweme.getVideo();
                    if ((video2 != null && (originCover = video2.getCover()) != null) || ((video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null)) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
                        lightenImageRequestBuilderLoad.callerId("AdSimilarAdvertItemView");
                        lightenImageRequestBuilderLoad.into((ISmartImageView) c541520L5n.LIZ(R.id.mee));
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0L5p
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                                DummyImageDisplayListener imageDisplayListener = c541520L5n.getImageDisplayListener();
                                if (imageDisplayListener != null) {
                                    imageDisplayListener.onFailed(uri, view, th);
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                                DummyImageDisplayListener imageDisplayListener = c541520L5n.getImageDisplayListener();
                                if (imageDisplayListener != null) {
                                    imageDisplayListener.onComplete(uri, view, imageInfo, animatable);
                                }
                            }
                        });
                    }
                    int i3 = c541520L5n.e;
                    int size = listFilterNotNull.size();
                    if (i3 != 1) {
                        if (i3 == 2) {
                            c541520L5n.LIZ(R.id.rog).setVisibility(0);
                            ((ImageView) c541520L5n.LIZ(R.id.rof)).setVisibility(0);
                            c541520L5n.LIZ(R.id.roh).setVisibility(0);
                            c541520L5n.LIZ(R.id.yb2).setVisibility(8);
                            c541520L5n.LIZ(R.id.yb4).setVisibility(8);
                            ViewGroup.LayoutParams layoutParams4 = c541520L5n.LIZ(R.id.rog).getLayoutParams();
                            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                                layoutParams = (FrameLayout.LayoutParams) layoutParams4;
                            } else {
                                layoutParams = null;
                            }
                            if (size == 1 && i2 == 0) {
                                if (layoutParams != null) {
                                    layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, (int) UIUtils.dip2Px(c541520L5n.getContext(), 80.0f), layoutParams.bottomMargin);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c541520L5n.LIZ(R.id.rog), layoutParams);
                                }
                            } else if (layoutParams != null) {
                                layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, (int) UIUtils.dip2Px(c541520L5n.getContext(), 4.0f), layoutParams.bottomMargin);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c541520L5n.LIZ(R.id.rog), layoutParams);
                            }
                        }
                    } else {
                        c541520L5n.LIZ(R.id.rog).setVisibility(8);
                        ((ImageView) c541520L5n.LIZ(R.id.rof)).setVisibility(8);
                        c541520L5n.LIZ(R.id.roh).setVisibility(8);
                        c541520L5n.LIZ(R.id.yb2).setVisibility(0);
                        c541520L5n.LIZ(R.id.yb4).setVisibility(0);
                    }
                    ((TextView) c541520L5n.LIZ(R.id.yb2)).setText(aweme.getDesc());
                    ((TextView) c541520L5n.LIZ(R.id.rog)).setText(aweme.getDesc());
                }
                int i4 = this.d - 1;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            ViewGroup.LayoutParams layoutParams5 = c541520L5n.getLayoutParams();
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            float fLIZ = C541550L5q.LIZIZ;
                            if (0.0f == fLIZ) {
                                fLIZ = (C541550L5q.LIZ(context2) - UIUtils.dip2Px(context2, 8.0f)) / 3;
                                C541550L5q.LIZIZ = fLIZ;
                            }
                            layoutParams5.height = (int) (fLIZ * 1.36f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c541520L5n, layoutParams5);
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams6 = c541520L5n.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
                        layoutParams7.height = LIZJ(115.0f);
                        layoutParams7.width = LIZJ(115.0f);
                        layoutParams7.weight = 0.0f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c541520L5n, layoutParams7);
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams8 = c541520L5n.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams9 = (LinearLayout.LayoutParams) layoutParams8;
                    layoutParams9.height = LIZJ(115.0f);
                    layoutParams9.width = LIZJ(230.0f);
                    layoutParams9.weight = 0.0f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c541520L5n, layoutParams9);
                }
                ((ViewGroup) LIZ(R.id.pr1)).addView(c541520L5n);
                this.f8514m.put(Integer.valueOf(i2), c541520L5n);
                c541520L5n.setVisibility(8);
            }
            int i5 = this.d - 1;
            if (i5 != 0 && i5 != 1) {
                if (i5 == 2) {
                    ViewGroup.LayoutParams layoutParams10 = LIZ(R.id.pr1).getLayoutParams();
                    layoutParams10.width = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.pr1), layoutParams10);
                }
            } else {
                ViewGroup.LayoutParams layoutParams11 = LIZ(R.id.pr1).getLayoutParams();
                layoutParams11.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.pr1), layoutParams11);
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AdSimilarAdvertView$bindData$1(this, null), 2, null);
        }
    }
}
