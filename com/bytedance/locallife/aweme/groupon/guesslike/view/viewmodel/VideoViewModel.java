package com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel;

import X.C1008860cFd;
import X.C19818112Zc;
import X.C1B2O;
import X.C424501eC;
import X.C930390aD4;
import X.C981170bWy;
import X.C991430bnW;
import X.C992170boi;
import X.C996080bv1;
import X.InterfaceC983780bbB;
import X.InterfaceC985750beM;
import X.InterfaceC997410bxA;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class VideoViewModel extends C992170boi implements InterfaceC997410bxA {
    public final Lazy LJIJI;
    public final C996080bv1 LJIJJ;
    public boolean LJIJJLI;
    public long LJIL;
    public long LJJ;
    public final Lazy LJJI;
    public Aweme LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;

    @Override // X.C992170boi
    public final int LJJIIJ() {
        return 1;
    }

    @Override // X.C992170boi
    public final boolean LJJIJIL() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC997410bxA
    public final GuessLikeCardData LJFF() {
        return LJJJJ();
    }

    @Override // X.C992170boi
    public final GuessLikeBizData LJJI() {
        GuessLikeCardData guessLikeCardDataLJJJJ = LJJJJ();
        if (guessLikeCardDataLJJJJ != null) {
            return guessLikeCardDataLJJJJ.getBizData();
        }
        return null;
    }

    public final GuessLikeCardData LJJJJ() {
        return (GuessLikeCardData) this.LJIJI.getValue();
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZLLL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZJ(NearbyC2CardState contextState) {
        GuessLikeBizData bizData;
        GuessLikeAdData adData;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (contextState == NearbyC2CardState.SCROLL) {
            GuessLikeCardData guessLikeCardDataLJJJJ = LJJJJ();
            if (guessLikeCardDataLJJJJ != null && (bizData = guessLikeCardDataLJJJJ.getBizData()) != null && (adData = bizData.getAdData()) != null && adData.isAd()) {
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.LJJ, 0L);
                AwemeRawAd awemeRawAdLJJIIZI = LJJIIZI();
                if (awemeRawAdLJJIIZI != null) {
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "break", null);
                    c19818112ZcLJ.LIZJ(LJJII(), "card_type");
                    c19818112ZcLJ.LIZLLL(Long.valueOf(jCoerceAtLeast), "duration");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
            this.LJJIII = true;
        }
    }

    @Override // X.C992170boi
    public final void LJJIJIIJIL(Map<String, String> selfMap) {
        Object obj;
        String str;
        NearbyPageType pageType;
        InterfaceC983780bbB interfaceC983780bbBLIZ;
        C1B2O fragment;
        Intrinsics.checkNotNullParameter(selfMap, "selfMap");
        Map<String, Object> mapLJII = this.LIZIZ.LJII();
        if (mapLJII != null) {
            obj = mapLJII.get("feed_type");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, "picture")) {
            str = "c50067.d63017_i";
        } else {
            str = "c50067.d68993_i";
        }
        InterfaceC985750beM interfaceC985750beM = this.LIZ.h;
        if (interfaceC985750beM != null && (pageType = interfaceC985750beM.getPageType()) != null && (interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType)) != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(this.LIZLLL);
            C1008860cFd.LJIIJJI(fragment, StringBuilderCache.release(sb), selfMap);
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJII(NearbyC2CardState contextState) {
        GuessLikeBizData bizData;
        GuessLikeAdData adData;
        AwemeRawAd awemeRawAdLJJIIZI;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.LJII(contextState);
        this.LJJ = System.currentTimeMillis();
        if (!this.LJIJJLI && this.LJIL > 0) {
            this.LJIJJLI = true;
            this.LJIJJ.LJFF("action_duration", "0");
            this.LJIJJ.LJII = LJJIJ();
            this.LJIJJ.LJIIIIZZ = LJJIIZ();
            this.LJIJJ.LJ();
        }
        if (this.LJJIII) {
            GuessLikeCardData guessLikeCardDataLJJJJ = LJJJJ();
            if (guessLikeCardDataLJJJJ != null && (bizData = guessLikeCardDataLJJJJ.getBizData()) != null && (adData = bizData.getAdData()) != null && adData.isAd() && (awemeRawAdLJJIIZI = LJJIIZI()) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("show", awemeRawAdLJJIIZI.getClickTrackUrlList(), awemeRawAdLJJIIZI.getCreativeId(), awemeRawAdLJJIIZI.getLogExtra());
                AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "show", null).LJIIIZ();
            }
            this.LJJIII = false;
        }
        LJIJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoViewModel(final C991430bnW guessLikeContext, GuessLikeNode node) {
        super(guessLikeContext, node);
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(node, 164));
        this.LJIJJ = new C996080bv1("recommend_image_load_monitor");
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 163));
        if (C424501eC.LIZ(guessLikeContext.f2771m)) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bwx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJJ();
                    ResourcesCompat.getDrawable(guessLikeContext.a.getContext().getResources(), R.drawable.__res_0x7f084a1d, guessLikeContext.a.getContext().getTheme());
                    ResourcesCompat.getDrawable(guessLikeContext.a.getContext().getResources(), R.drawable.__res_0x7f084a1a, guessLikeContext.a.getContext().getTheme());
                }
            });
        }
        this.LJJIII = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x03c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(android.content.Context r21, android.view.View r22, java.lang.String r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel.LJJJJI(android.content.Context, android.view.View, java.lang.String, boolean):void");
    }

    @Override // X.C992170boi
    public final void LJJIZ(long j, boolean z, long j2, ImageInfo imageInfo, Throwable th) {
        String str;
        Integer numValueOf;
        String strValueOf;
        String message;
        if (this.LJIJJLI) {
            return;
        }
        this.LJIL = j;
        C996080bv1 c996080bv1 = this.LJIJJ;
        String strValueOf2 = "0";
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c996080bv1.LJFF("load_result", str);
        if (th != null && (message = th.getMessage()) != null) {
            this.LJIJJ.LJFF(PushMessageHelper.ERROR_MESSAGE, message);
        }
        C996080bv1 c996080bv12 = this.LJIJJ;
        if (imageInfo != null) {
            numValueOf = Integer.valueOf(imageInfo.LIZJ);
        } else {
            numValueOf = null;
        }
        c996080bv12.LJFF("from", String.valueOf(numValueOf));
        long j3 = this.LJII;
        if (j3 <= 0) {
            return;
        }
        this.LJIJJLI = true;
        long j4 = j - j3;
        this.LJIJJ.LJFF(Scene.SCENE_SERVICE, this.LIZ.f2771m);
        this.LJIJJ.LJFF("type", "saas");
        C996080bv1 c996080bv13 = this.LJIJJ;
        if (j4 <= 0) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(j4);
        }
        c996080bv13.LJFF("actual_duration", strValueOf);
        C996080bv1 c996080bv14 = this.LJIJJ;
        if (j2 > 0) {
            strValueOf2 = String.valueOf(j2);
        }
        c996080bv14.LJFF("load_duration", strValueOf2);
        this.LJIJJ.LJII = LJJIJ();
        this.LJIJJ.LJIIIIZZ = LJJIIZ();
        this.LJIJJ.LJ();
    }
}
