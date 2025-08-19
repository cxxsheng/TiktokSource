package com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel;

import X.C021T;
import X.C1008860cFd;
import X.C1009520cGh;
import X.C19818112Zc;
import X.C1B2O;
import X.C424501eC;
import X.C930390aD4;
import X.C981170bWy;
import X.C991430bnW;
import X.C992170boi;
import X.C995940bun;
import X.C996080bv1;
import X.C996440bvb;
import X.C997990by6;
import X.InterfaceC983780bbB;
import X.InterfaceC985750beM;
import X.InterfaceC991360bnP;
import X.InterfaceC997410bxA;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.thread.ExecutorType;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeInfoArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUiData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LiveViewModel extends C992170boi implements InterfaceC997410bxA, InterfaceC991360bnP {
    public final Lazy LJIJI;
    public final C996080bv1 LJIJJ;
    public boolean LJIJJLI;
    public long LJIL;
    public boolean LJJ;
    public long LJJI;
    public boolean LJJIFFI;

    @Override // X.InterfaceC991360bnP
    public final void LJIILL(String str) {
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

    @Override // X.C992170boi
    public final int LJJIIJ() {
        int iIntValue;
        GuessLikeControlInfo controlInfo;
        Integer uiStyle;
        GuessLikeCardData guessLikeCardDataLJJJJ = LJJJJ();
        if (guessLikeCardDataLJJJJ != null && (controlInfo = guessLikeCardDataLJJJJ.getControlInfo()) != null && (uiStyle = controlInfo.getUiStyle()) != null) {
            iIntValue = uiStyle.intValue();
        } else {
            iIntValue = 0;
        }
        return CameraPositionSearchWaitTime.DEFAULT + iIntValue;
    }

    @Override // X.C992170boi
    public final void LJJIL() {
        String roomId;
        super.LJJIL();
        Map<String, String> mapLIZJ = this.LIZ.LIZJ(this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapLIZJ);
        linkedHashMap.put("first_inner_item", ProfileManager.VERSION);
        linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
        String strLJJIFFI = LJJIFFI();
        if (C1009520cGh.LIZ(strLJJIFFI)) {
            linkedHashMap.put("outer_card_id", strLJJIFFI);
        }
        linkedHashMap.put("outer_card_order", String.valueOf(this.LIZLLL));
        GuessLikeBizData guessLikeBizDataLJJI = LJJI();
        if (guessLikeBizDataLJJI != null) {
            roomId = guessLikeBizDataLJJI.getRoomId();
        } else {
            roomId = null;
        }
        if (C1009520cGh.LIZ(roomId)) {
            linkedHashMap.put("initial_item_id", roomId);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("log_info", new JSONObject(linkedHashMap).put("life_extra_info", new JSONObject(linkedHashMap))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("action_type", "click");
        linkedHashMap2.put("life_fresh_action_type", "fresh_dual_outer");
        linkedHashMap2.put("locallife_live_env_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        linkedHashMap2.put("enter_method", "double_cover");
        linkedHashMap2.put("enter_from_merge", ((LinkedHashMap) mapLIZJ).get("enter_from"));
        LJJIJIIJIL(linkedHashMap2);
        this.LIZ.LJ("livesdk_live_show", linkedHashMap2, this);
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZLLL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.C992170boi
    public final void LJJIJIIJIL(Map<String, String> selfMap) {
        NearbyPageType pageType;
        InterfaceC983780bbB interfaceC983780bbBLIZ;
        C1B2O fragment;
        Intrinsics.checkNotNullParameter(selfMap, "selfMap");
        InterfaceC985750beM interfaceC985750beM = this.LIZ.h;
        if (interfaceC985750beM != null && (pageType = interfaceC985750beM.getPageType()) != null && (interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType)) != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c50067.d583368_i");
            sb.append(this.LIZLLL);
            C1008860cFd.LJIIJJI(fragment, StringBuilderCache.release(sb), selfMap);
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZJ(NearbyC2CardState contextState) {
        GuessLikeBizData bizData;
        GuessLikeAdData adData;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (contextState == NearbyC2CardState.SCROLL) {
            GuessLikeCardData guessLikeCardDataLJJJJ = LJJJJ();
            if (guessLikeCardDataLJJJJ != null && (bizData = guessLikeCardDataLJJJJ.getBizData()) != null && (adData = bizData.getAdData()) != null && adData.isAd()) {
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.LJJI, 0L);
                AwemeRawAd awemeRawAdLJJIIZI = LJJIIZI();
                if (awemeRawAdLJJIIZI != null) {
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "break", null);
                    c19818112ZcLJ.LIZLLL(Long.valueOf(jCoerceAtLeast), "duration");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
            this.LJJIFFI = true;
        }
    }

    @Override // X.InterfaceC991360bnP
    public final void LJI(JSONObject jSONObject) {
        GuessLikeCardData guessLikeCardDataLJJJJ;
        GuessLikeUiData uiData;
        GuessLikeInfoArea infoArea;
        C996440bvb saleInfo;
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                String strOptString = jSONObject.optString("price_info");
                if (strOptString != null && (guessLikeCardDataLJJJJ = LJJJJ()) != null && (uiData = guessLikeCardDataLJJJJ.getUiData()) != null && (infoArea = uiData.getInfoArea()) != null && (saleInfo = infoArea.getSaleInfo()) != null) {
                    saleInfo.LIZJ((C997990by6) C021T.LIZ(strOptString, C997990by6.class));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.LiveViewModel", "hpri1mer", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", e.toString());
            }
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJII(NearbyC2CardState contextState) {
        GuessLikeBizData bizData;
        GuessLikeAdData adData;
        AwemeRawAd awemeRawAdLJJIIZI;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.LJII(contextState);
        this.LJJI = System.currentTimeMillis();
        if (!this.LJIJJLI && this.LJIL > 0) {
            this.LJIJJLI = true;
            this.LJIJJ.LJFF("action_duration", "0");
            this.LJIJJ.LJII = LJJIJ();
            this.LJIJJ.LJIIIIZZ = LJJIIZ();
            this.LJIJJ.LJ();
        }
        if (this.LJJIFFI) {
            GuessLikeCardData guessLikeCardDataLJJJJ = LJJJJ();
            if (guessLikeCardDataLJJJJ != null && (bizData = guessLikeCardDataLJJJJ.getBizData()) != null && (adData = bizData.getAdData()) != null && adData.isAd() && (awemeRawAdLJJIIZI = LJJIIZI()) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("show", awemeRawAdLJJIIZI.getClickTrackUrlList(), awemeRawAdLJJIIZI.getCreativeId(), awemeRawAdLJJIIZI.getLogExtra());
                AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "show", null).LJIIIZ();
            }
            this.LJJIFFI = false;
        }
        LJIJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveViewModel(C991430bnW guessLikeContext, GuessLikeNode node) {
        super(guessLikeContext, node);
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(node, 156));
        this.LJIJJ = new C996080bv1("recommend_image_load_monitor");
        if (C424501eC.LIZ(guessLikeContext.f2771m)) {
            C995940bun.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, new ALambdaS548S0200000_23(this, guessLikeContext, 18));
        }
        this.LJJIFFI = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x030c A[Catch: all -> 0x03d4, TryCatch #0 {all -> 0x03d4, blocks: (B:109:0x02fa, B:111:0x030c, B:114:0x031c, B:115:0x031f, B:117:0x0325, B:121:0x033e, B:122:0x0340), top: B:208:0x02fa }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x031f A[Catch: all -> 0x03d4, TryCatch #0 {all -> 0x03d4, blocks: (B:109:0x02fa, B:111:0x030c, B:114:0x031c, B:115:0x031f, B:117:0x0325, B:121:0x033e, B:122:0x0340), top: B:208:0x02fa }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(android.content.Context r24, java.lang.String r25, com.bytedance.locallife.aweme.groupon.guesslike.view.component.LiveComponentView r26) {
        /*
            Method dump skipped, instructions count: 1290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LiveViewModel.LJJJJI(android.content.Context, java.lang.String, com.bytedance.locallife.aweme.groupon.guesslike.view.component.LiveComponentView):void");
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
