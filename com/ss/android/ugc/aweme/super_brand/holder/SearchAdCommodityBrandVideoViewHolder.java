package com.ss.android.ugc.aweme.super_brand.holder;

import X.AbstractC1023460cdB;
import X.C0Y3X;
import X.C0Y6Z;
import X.C0YN2;
import X.C19818112Zc;
import X.C21400218iD;
import X.C21403418ij;
import X.C875460YFx;
import X.InterfaceC870240XyF;
import X.InterfaceC870590Xyo;
import X.InterfaceC870620Xyr;
import X.InterfaceC871300Xzx;
import X.InterfaceC872300Y3t;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchSimpleVideoView;
import com.ss.android.ugc.aweme.super_brand.holder.SearchAdCommodityBrandVideoViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchAdCommodityBrandVideoViewHolder extends C0Y6Z {
    public static final /* synthetic */ int k = 0;
    public final InterfaceC872300Y3t d;
    public final a0 e;
    public AbstractC1023460cdB<?, ?> f;
    public InterfaceC870620Xyr g;
    public int h;
    public boolean i;
    public final Lazy j;

    public final SearchSimpleVideoView i2() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchSimpleVideoView) value;
    }

    public final void j2() {
        AwemeRawAd awemeRawAdLIZIZ;
        long videoLength;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Video video;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Aweme aweme = this.b;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "play", null);
        Aweme aweme2 = this.b;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            videoLength = video.getVideoLength();
        } else {
            videoLength = 0;
        }
        c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength), "video_length");
        c19818112ZcLJ.LIZJ(1, "play_order");
        Aweme aweme3 = this.b;
        if (aweme3 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
        Aweme aweme4 = this.b;
        if (aweme4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
            C875460YFx.LIZIZ(awemeRawAdLIZIZ2);
        }
    }

    @Override // X.C0Y6Z, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        iLocalTestService.stopAutoSnapShotMonitor(itemView);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC870620Xyr interfaceC870620Xyr = this.g;
        String logExtra = null;
        if (interfaceC870620Xyr != null) {
            Aweme aweme = this.b;
            if (aweme != null) {
                awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ4 = null;
            }
            interfaceC870620Xyr.LLLJ(awemeRawAdLIZIZ4);
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            C875460YFx.LIZJ(awemeRawAdLIZIZ3);
        }
        TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.0Y6U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a0 a0Var = this.a.e;
                if (a0Var != null) {
                    a0Var.LJII();
                }
            }
        });
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Aweme aweme3 = this.b;
        if (aweme3 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        Aweme aweme4 = this.b;
        if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
            logExtra = awemeRawAdLIZIZ.getLogExtra();
        }
        iLocalTestService.startAutoSnapShotMonitor(itemView, creativeIdStr, logExtra, "result_ad", "", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    @Override // X.C0Y6Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r9, int r10) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.super_brand.holder.SearchAdCommodityBrandVideoViewHolder.h2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdCommodityBrandVideoViewHolder(View itemView, InterfaceC872300Y3t provider, a0 a0Var, AbstractC1023460cdB<?, ?> baseListModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(baseListModel, "baseListModel");
        this.d = provider;
        this.e = a0Var;
        this.f = baseListModel;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_desc);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1035));
        i2().setAutoPlayComponent(new C0Y3X(new ALambdaS852S0100000_21(this, 1033), new ALambdaS852S0100000_21(this, 1034)));
        i2().LIZ(new InterfaceC871300Xzx() { // from class: X.0Xyp
            @Override // X.InterfaceC871300Xzx
            public final void LIZIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x01c4  */
            @Override // X.InterfaceC871300Xzx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r12) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 455
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C870600Xyp.LIZ(android.view.View):void");
            }

            @Override // X.InterfaceC871300Xzx
            public final void LIZJ(float f, float f2, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }
        });
        SearchSimpleVideoView searchSimpleVideoViewI2 = i2();
        InterfaceC870240XyF interfaceC870240XyF = new InterfaceC870240XyF() { // from class: X.0Xyq
            @Override // X.InterfaceC870240XyF
            public final void LIZ() {
                AwemeRawAd awemeRawAdLIZIZ;
                C872910Y6c c872910Y6c = C872910Y6c.LIZ;
                Aweme aweme = this.LIZ.b;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                c872910Y6c.LJ(awemeRawAdLIZIZ);
            }
        };
        searchSimpleVideoViewI2.getClass();
        searchSimpleVideoViewI2.o = interfaceC870240XyF;
        InterfaceC870590Xyo interfaceC870590Xyo = new InterfaceC870590Xyo() { // from class: X.0Y6R
            @Override // X.InterfaceC870590Xyo
            public final void LJFF() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onError(String errorStr) {
                Intrinsics.checkNotNullParameter(errorStr, "errorStr");
            }

            @Override // X.InterfaceC870590Xyo
            public final void onLoading() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onPause() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onViewAttachedToWindow() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onFirstFrame() {
                this.a.h = C0Y1L.LIZIZ().LJFF;
                this.a.j2();
            }

            @Override // X.InterfaceC870590Xyo
            public final void onPlay() {
                this.a.h = C0Y1L.LIZIZ().LJFF;
            }

            @Override // X.InterfaceC870590Xyo
            public final void onViewDetachedFromWindow() {
                long videoLength;
                Video video;
                C872910Y6c c872910Y6c = C872910Y6c.LIZ;
                long progress = this.a.i2().getProgress();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.b);
                Aweme aweme = this.a.b;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    videoLength = video.getVideoLength();
                } else {
                    videoLength = 0;
                }
                c872910Y6c.LJII(progress, awemeRawAdLIZIZ, videoLength, this.a.h + 1);
            }

            @Override // X.InterfaceC870590Xyo
            public final void onEnded() {
                AwemeRawAd awemeRawAdLIZIZ;
                long videoLength;
                String creativeIdStr;
                AwemeRawAd awemeRawAdLIZIZ2;
                Video video;
                Video video2;
                SearchAdCommodityBrandVideoViewHolder searchAdCommodityBrandVideoViewHolder = this.a;
                searchAdCommodityBrandVideoViewHolder.i = true;
                searchAdCommodityBrandVideoViewHolder.h++;
                C0Y1L.LIZIZ().LJFF = this.a.h;
                IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                Aweme aweme = this.a.b;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "over", null);
                Aweme aweme2 = this.a.b;
                long videoLength2 = 0;
                if (aweme2 != null && (video2 = aweme2.getVideo()) != null) {
                    videoLength = video2.getVideoLength();
                } else {
                    videoLength = 0;
                }
                c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength), "video_length");
                Aweme aweme3 = this.a.b;
                if (aweme3 != null && (video = aweme3.getVideo()) != null) {
                    videoLength2 = video.getVideoLength();
                }
                c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength2), "duration");
                c19818112ZcLJ.LIZJ(Integer.valueOf(this.a.h + 1), "play_order");
                Aweme aweme4 = this.a.b;
                if (aweme4 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                    creativeIdStr = "";
                }
                c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
                c19818112ZcLJ.LJIIIZ();
            }

            @Override // X.InterfaceC870590Xyo
            public final void LJJIZ(int i) {
                SearchAdCommodityBrandVideoViewHolder searchAdCommodityBrandVideoViewHolder = this.a;
                if (searchAdCommodityBrandVideoViewHolder.i) {
                    searchAdCommodityBrandVideoViewHolder.j2();
                    this.a.i = false;
                }
            }
        };
        InterfaceC870590Xyo interfaceC870590Xyo2 = new InterfaceC870590Xyo() { // from class: X.0Y6V
            @Override // X.InterfaceC870590Xyo
            public final void LJFF() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void LJJIZ(int i) {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onEnded() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onFirstFrame() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onLoading() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onPause() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onPlay() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onViewAttachedToWindow() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onViewDetachedFromWindow() {
            }

            @Override // X.InterfaceC870590Xyo
            public final void onError(String errorStr) {
                Intrinsics.checkNotNullParameter(errorStr, "errorStr");
            }
        };
        SearchSimpleVideoView searchSimpleVideoViewI22 = i2();
        searchSimpleVideoViewI22.getClass();
        CollectionsKt__MutableCollectionsKt.addAll(searchSimpleVideoViewI22.n, new InterfaceC870590Xyo[]{interfaceC870590Xyo, interfaceC870590Xyo2});
        C0YN2.LJIIJ(i2(), 4, true, true, true, true);
    }
}
