package com.ss.android.ugc.aweme.commercialize.feed.photo.components;

import X.C1671220tTx;
import X.C19818112Zc;
import X.C21332718Tq;
import X.C2227308hI;
import X.InterfaceC1667600tO7;
import X.InterfaceC1667680tOF;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import com.ss.android.ugc.aweme.feed.model.ProgressBarConfig;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesProgressBarDecorator {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public Pair<? extends SmartImageView, ? extends SmartImageView> LIZJ;
    public Pair<? extends SmartImageView, ? extends SmartImageView> LIZLLL;
    public int LJ;
    public Animator LJFF;
    public Animator LJI;
    public List<ProgressBarConfig> LJII;
    public int LJIIIIZZ;
    public final InterfaceC1667680tOF LJIIIZ;
    public final C1671220tTx LJIIJ;

    public final Pair<SmartImageView, SmartImageView> LIZ() {
        Context context = this.LIZ.getContext();
        SmartImageView smartImageView = new SmartImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(UnitUtils.dp2px(18.0d), UnitUtils.dp2px(18.0d)));
        SmartImageView smartImageView2 = new SmartImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, new ViewGroup.LayoutParams(UnitUtils.dp2px(66.24d), UnitUtils.dp2px(18.0d)));
        this.LIZ.addView(smartImageView2);
        this.LIZ.addView(smartImageView);
        return new Pair<>(smartImageView, smartImageView2);
    }

    public final void LIZIZ(Aweme aweme) {
        ImageAdData imageAdData;
        List<ProgressBarConfig> progressBarAreaConfigs;
        String awesomeSplashId;
        if (aweme != null && this.LJIIIZ != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (imageAdData = awemeRawAdLIZIZ.getImageAdData()) != null && (progressBarAreaConfigs = imageAdData.getProgressBarAreaConfigs()) != null && !progressBarAreaConfigs.isEmpty()) {
                List<ImageUrlStruct> list = aweme.images;
                if (list != null && progressBarAreaConfigs.size() == list.size()) {
                    ArrayList arrayList = new ArrayList();
                    for (ProgressBarConfig progressBarConfig : progressBarAreaConfigs) {
                        UrlModel urlModelLIZJ = progressBarConfig.LIZJ();
                        if (urlModelLIZJ != null) {
                            arrayList.add(urlModelLIZJ);
                        }
                        UrlModel urlModelLIZLLL = progressBarConfig.LIZLLL();
                        if (urlModelLIZLLL != null) {
                            arrayList.add(urlModelLIZLLL);
                        }
                    }
                    AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                    if (awemeSplashInfoLJIILLIIL != null && (awesomeSplashId = awemeSplashInfoLJIILLIIL.getAwesomeSplashId()) != null && awesomeSplashId.length() != 0) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((UrlModel) it.next()).getUri());
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            String str = (String) next;
                            if (str != null && str.length() != 0) {
                                arrayList3.add(next);
                            }
                        }
                        SplashAdServices.LJI().getPreloadManager();
                        if (!C21332718Tq.LIZ.LJIILL(awesomeSplashId, arrayList3)) {
                            LIZJ(aweme, "resource_loading_failed");
                            return;
                        }
                    }
                    this.LJII = progressBarAreaConfigs;
                    UrlModel urlModel = (UrlModel) CollectionsKt___CollectionsKt.first((List) arrayList);
                    final ALambdaS558S0200000_33 aLambdaS558S0200000_33 = new ALambdaS558S0200000_33(this, (SlidesProgressBarDecorator) progressBarAreaConfigs, (List<ProgressBarConfig>) 9);
                    final ALambdaS558S0200000_33 aLambdaS558S0200000_332 = new ALambdaS558S0200000_33(this, aweme, 10);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.with(this.LIZ.getContext());
                    lightenImageRequestBuilderLoad.callerId("ProgressBarDecorator");
                    lightenImageRequestBuilderLoad.LJJJJIZL = true;
                    lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08g5
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCanceled() {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            C1275970jCS.LIZ(bitmap);
                            SplashAdLogger.COMMON.d("ProgressBarDecorator", "download charge webp onCompleted");
                            Function0<Unit> function0 = aLambdaS558S0200000_33;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            SplashAdLogger.COMMON.d("ProgressBarDecorator", "download charge webp onFailed");
                            Function0<Unit> function0 = aLambdaS558S0200000_332;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                    return;
                }
                LIZJ(aweme, "null value");
                return;
            }
            LIZJ(aweme, "no data");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tTx] */
    public SlidesProgressBarDecorator(ViewGroup rootView, ViewGroup progressBar) {
        InterfaceC1667680tOF interfaceC1667680tOF;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        this.LIZ = rootView;
        this.LIZIZ = progressBar;
        this.LJ = -1;
        this.LJIIIIZZ = -1;
        if (progressBar instanceof InterfaceC1667680tOF) {
            interfaceC1667680tOF = (InterfaceC1667680tOF) progressBar;
        } else {
            interfaceC1667680tOF = null;
        }
        this.LJIIIZ = interfaceC1667680tOF;
        this.LJIIJ = new InterfaceC1667600tO7() { // from class: X.0tTx
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
            /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r4v13, types: [android.view.View] */
            @Override // X.InterfaceC1667600tO7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(float r18, int r19) {
                /*
                    Method dump skipped, instructions count: 454
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1671220tTx.LIZ(float, int):void");
            }
        };
    }

    public static void LIZJ(Aweme aweme, String str) {
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow_fail", null);
        c19818112ZcLJ.LIZLLL("progress_bar", "refer");
        c19818112ZcLJ.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, str)));
        c19818112ZcLJ.LJIIIZ();
    }

    public static void LIZLLL(final SmartImageView smartImageView, UrlModel urlModel) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("ProgressBarDecorator");
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.08g4
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                String message;
                Intrinsics.checkNotNullParameter(uri, "uri");
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load charge webp failed ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                splashAdLogger.d("ProgressBarDecorator", StringBuilderCache.release(sb));
                smartImageView.setVisibility(4);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                SplashAdLogger.COMMON.d("ProgressBarDecorator", "load charge webp onCompleted");
                smartImageView.setVisibility(0);
            }
        });
    }
}
