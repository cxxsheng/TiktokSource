package com.bytedance.android.shopping.anchorv4.data;

import X.C0CSZ;
import X.C0CU9;
import X.C0D2I;
import X.C0D2J;
import X.C0D2O;
import X.C19CT;
import X.C325020Cht;
import X.C325050Chw;
import X.C325060Chx;
import X.C325070Chy;
import X.C326910Ckw;
import X.C326930Cky;
import X.C328050Cmm;
import X.C328060Cmn;
import X.C328490CnU;
import X.C328520CnX;
import X.C328790Cny;
import X.C328810Co0;
import X.C329140CoX;
import X.C329150CoY;
import X.C333640Cvn;
import X.C333980CwL;
import X.C334320Cwt;
import X.C337140D3l;
import X.InterfaceC326920Ckx;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.preload.SlcExprPreloaderKt;
import com.bytedance.android.shopping.anchorv3.guessulike.api.GULFeedbackApi;
import com.bytedance.android.shopping.anchorv3.guessulike.api.GULFeedbackDislikeApi;
import com.bytedance.android.shopping.anchorv3.guessulike.api.GuessULikeApi;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GULFeedbackDislikeReq;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GULFeedbackResponseDTO;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GuessULikeResponseDTO;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.LubanParam;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.SchemaPackRequest;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4FissionBackFlowReq;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.android.shopping.anchorv4.data.api.AnchorV4Api;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.IFindSameGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.ShopGuideInfoResponse;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.combine.CombineExtensionsKt;
import com.bytedance.jedi.model.combine.Strategies;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Response;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS121S0110000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4Repository extends Repository {
    public static final C0CSZ w = new Object() { // from class: X.0CSZ
    };
    public static final long x;
    public static final String y;
    public final C328790Cny a;
    public int b;
    public int c;
    public PackResponseDTO d;
    public PackResponseDTO e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public WeakReference<Object> i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7046m;
    public final Lazy n;
    public final C0D2I o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7047t;
    public final Lazy u;
    public final Lazy v;

    public final CompositeDisposable LJJIIJ() {
        return (CompositeDisposable) this.g.getValue();
    }

    public final List<C0CU9> LJJIIJZLJL() {
        return (List) this.f.getValue();
    }

    public final void LJJIIZI() {
        Iterator<T> it = LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            ((C0CU9) it.next()).EC();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0CSZ] */
    static {
        String str;
        C328490CnU.LIZ.getClass();
        x = C328490CnU.LIZIZ.getCacheNum();
        if (ECAppInfoService.INSTANCE.isSaas()) {
            str = "/aweme/v2/shop/promotion/pack/saas/";
        } else {
            str = "/aweme/v2/shop/promotion/pack/";
        }
        y = str;
    }

    public final void LJJIIZ(PackResponseDTO packResponseDTO) {
        this.d = packResponseDTO;
        Iterator<T> it = LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            ((C0CU9) it.next()).Up0(packResponseDTO, false);
        }
    }

    public final void LJJIJIIJI(PdpPackRequestParam pdpPackRequestParam) {
        Object obj;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null) {
            WeakReference<Object> weakReference = this.i;
            if (weakReference != null) {
                obj = weakReference.get();
            } else {
                obj = null;
            }
            AddressResult address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, "a1.b8094.c0.d0", 0, 4, null);
            if (address$default != null && (jSONObject = address$default.toJSONObject(true, null, null)) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                pdpPackRequestParam.updateAddressDetail(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    public final Observable<PackResponseDTO> LJJIII(final PdpPackRequestParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        LJJIJIIJI(requestParam);
        Observable<PackResponseDTO> map = CombineExtensionsKt.withCache((AbstractFetcher) this.j.getValue(), this.a, new CombineExtensionsKt.AnonymousClass1()).applyStrategy(Strategies.INSTANCE.fetcherOnly()).request(requestParam).subscribeOn(Schedulers.io()).map(new AFunctionS441S0100000_7((Function1) new Function1<PackResponseDTO, PackResponseDTO>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchPackInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ PackResponseDTO invoke(PackResponseDTO packResponseDTO) {
                PackResponseDTO it = packResponseDTO;
                Intrinsics.checkNotNullParameter(it, "it");
                C328490CnU c328490CnU = C328490CnU.LIZ;
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                PdpPackRequestParam pdpPackRequestParam = requestParam;
                anchorV4DataManager.getClass();
                Boolean boolValueOf = Boolean.valueOf(AnchorV4DataManager.LJI(pdpPackRequestParam));
                c328490CnU.getClass();
                if (C328490CnU.LIZ(boolValueOf) && it.getStatusCode() == 0) {
                    it.setTimestamp(System.currentTimeMillis());
                    this.a.put(requestParam, it);
                }
                return it;
            }
        }, 7));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Integer LJJ(PdpPackRequestParam pdpPackRequestParam) {
        Integer num;
        Integer numValueOf;
        Integer num2;
        Integer numValueOf2;
        Integer num3;
        Integer numValueOf3;
        String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) pdpPackRequestParam.getEcomSceneId(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        switch (str.hashCode()) {
            case 1507424:
                if (str.equals("1001")) {
                    C328490CnU.LIZ.getClass();
                    Map<String, Integer> sceneIds = C328490CnU.LIZIZ.getSceneIds();
                    if (sceneIds == null || (num3 = sceneIds.get("1001")) == null || (numValueOf3 = Integer.valueOf(num3.intValue() * 1000)) == null) {
                        return null;
                    }
                    return Integer.valueOf(numValueOf3.intValue() * 1000);
                }
                break;
            case 1507425:
                if (str.equals("1002")) {
                    C328490CnU.LIZ.getClass();
                    Map<String, Integer> sceneIds2 = C328490CnU.LIZIZ.getSceneIds();
                    if (sceneIds2 == null || (num2 = sceneIds2.get("1002")) == null || (numValueOf2 = Integer.valueOf(num2.intValue() * 1000)) == null) {
                        return null;
                    }
                    return Integer.valueOf(numValueOf2.intValue() * 1000);
                }
                break;
            case 1507427:
                if (str.equals("1004")) {
                    C328490CnU.LIZ.getClass();
                    Map<String, Integer> sceneIds3 = C328490CnU.LIZIZ.getSceneIds();
                    if (sceneIds3 == null || (num = sceneIds3.get("1004")) == null || (numValueOf = Integer.valueOf(num.intValue() * 1000)) == null) {
                        return null;
                    }
                    return Integer.valueOf(numValueOf.intValue() * 1000);
                }
                break;
        }
        C328490CnU.LIZ.getClass();
        return Integer.valueOf(C328490CnU.LIZIZ.getDefaultTime() * 1000);
    }

    public final Observable<ChunkDataStream<PackResponseDTO>> LJJI(PdpPackRequestParam requestParam, boolean z) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        try {
            LJJIJIIJI(requestParam);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.dat.anc34", "fetchupac1int1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Observable<ChunkDataStream<PackResponseDTO>> observableRequest = ((AbstractFetcher) this.k.getValue()).request(requestParam);
        if (z) {
            observableRequest = observableRequest.subscribeOn(Schedulers.io());
        }
        Intrinsics.checkNotNullExpressionValue(observableRequest, "let(...)");
        return observableRequest;
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.0D2I] */
    public AnchorV4Repository(String sessionId, C328790Cny packCache) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(packCache, "packCache");
        this.a = packCache;
        this.b = 0;
        this.c = 1;
        this.f = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$watchList$2) new Function0<List<C0CU9>>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$watchList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<C0CU9> invoke() {
                return new ArrayList();
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$compositeDisposable$2) new Function0<CompositeDisposable>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$compositeDisposable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ CompositeDisposable invoke() {
                return new CompositeDisposable();
            }
        });
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(308));
        this.j = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$packFetcher$2) new Function0<C0D2O>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$packFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0D2O] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C0D2O invoke() {
                return new AbstractFetcher<PdpPackRequestParam, PackResponseDTO, PdpPackRequestParam, PackResponseDTO>() { // from class: X.0D2O
                    public static final /* synthetic */ int LIZIZ = 0;
                    public final AnchorV4Api LIZ;

                    {
                        String strLIZ;
                        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
                        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                        if (eCAppInfoService.isTobSaas()) {
                            strLIZ = "https://saas.ecombdapi.com";
                        } else if (eCAppInfoService.isSaas()) {
                            strLIZ = "https://isaas.ecombdapi.com";
                        } else {
                            strLIZ = C0D2T.LIZ();
                        }
                        this.LIZ = (AnchorV4Api) eCNetworkService.create(strLIZ, AnchorV4Api.class);
                    }

                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
                    public final Object convertKeyActual(Object req) {
                        Intrinsics.checkNotNullParameter(req, "req");
                        return req;
                    }

                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable<PackResponseDTO> requestActual(PdpPackRequestParam pdpPackRequestParam) {
                        Observable<PackResponseDTO> observableRequestPack;
                        final PdpPackRequestParam req = pdpPackRequestParam;
                        Intrinsics.checkNotNullParameter(req, "req");
                        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
                        if (iVisitUnit != null) {
                            iVisitUnit.hookToRequest(VisitActions.PDP_REQ_PACK.getKey(), new Function0<JSONObject>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4PackFetcher$requestPack$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ JSONObject invoke() {
                                    return req.asJsonDescription();
                                }
                            });
                        }
                        if (req instanceof AnchorV3PromotionRequestParam) {
                            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = (AnchorV3PromotionRequestParam) req;
                            AnchorV4Api anchorV4Api = this.LIZ;
                            AnchorV4Repository.w.getClass();
                            String str = AnchorV4Repository.y;
                            String userId = anchorV3PromotionRequestParam.getUserId();
                            String secUserId = anchorV3PromotionRequestParam.getSecUserId();
                            String authorId = anchorV3PromotionRequestParam.getAuthorId();
                            String authorId2 = anchorV3PromotionRequestParam.getAuthorId();
                            String secAuthorId = anchorV3PromotionRequestParam.getSecAuthorId();
                            List<String> promotionIds = anchorV3PromotionRequestParam.getPromotionIds();
                            String itemId = anchorV3PromotionRequestParam.getItemId();
                            String enterFrom = anchorV3PromotionRequestParam.getEnterFrom();
                            String metaParam = anchorV3PromotionRequestParam.getMetaParam();
                            Integer width = anchorV3PromotionRequestParam.getWidth();
                            String qianchuanAB = null;
                            if (width == null || width.intValue() <= 0) {
                                width = null;
                            }
                            Integer height = anchorV3PromotionRequestParam.getHeight();
                            if (height == null || height.intValue() <= 0) {
                                height = null;
                            }
                            String rankId = anchorV3PromotionRequestParam.getRankId();
                            Integer internalFeedAB = anchorV3PromotionRequestParam.getInternalFeedAB();
                            LubanParam lubanParam = anchorV3PromotionRequestParam.getLubanParam();
                            if (lubanParam != null) {
                                qianchuanAB = lubanParam.getQianchuanAB();
                            }
                            String cpsTrack = anchorV3PromotionRequestParam.getCpsTrack();
                            String addressId = anchorV3PromotionRequestParam.getAddressId();
                            String marketChannel = anchorV3PromotionRequestParam.getMarketChannel();
                            boolean zLIZ = C0D2S.LIZ();
                            observableRequestPack = anchorV4Api.requestPack(str, userId, secUserId, authorId, authorId2, secAuthorId, promotionIds, itemId, enterFrom, metaParam, width, height, rankId, internalFeedAB, null, qianchuanAB, 1, cpsTrack, addressId, marketChannel, Integer.valueOf(zLIZ ? 1 : 0), anchorV3PromotionRequestParam.getProductId(), anchorV3PromotionRequestParam.getCreativeId(), anchorV3PromotionRequestParam.getPromotionId(), 1, GsonUtil.toJson(anchorV3PromotionRequestParam.getV4ServerParams()), anchorV3PromotionRequestParam.getPackApiImagesConstraint(), C451301iW.LIZIZ(StringExtensionsKt.toJSONObjectOrNull(anchorV3PromotionRequestParam.m331getRequestAdditions())), anchorV3PromotionRequestParam.getSameProductScene(), anchorV3PromotionRequestParam.isPreload(), "2.24", anchorV3PromotionRequestParam.getChannelId(), anchorV3PromotionRequestParam.getChannelType(), String.valueOf(39600), anchorV3PromotionRequestParam.getBizCampaignType(), anchorV3PromotionRequestParam.getNGroupBuyToken());
                        } else if (req instanceof SchemaPackRequest) {
                            AnchorV4Api anchorV4Api2 = this.LIZ;
                            AnchorV4Repository.w.getClass();
                            String str2 = AnchorV4Repository.y;
                            String json = GsonProtectorUtils.toJson(GsonHelper.get(), req);
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            observableRequestPack = anchorV4Api2.requestPack(str2, json);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        Observable<PackResponseDTO> observableSubscribeOn = observableRequestPack.subscribeOn(Schedulers.io());
                        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                        return observableSubscribeOn;
                    }

                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
                    public final Object convertValActual(Object req, Object resp) {
                        Intrinsics.checkNotNullParameter(req, "req");
                        Intrinsics.checkNotNullParameter(resp, "resp");
                        return resp;
                    }
                };
            }
        });
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(309));
        this.l = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$shopGuideInfoFetcher$2) new Function0<C325060Chx>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$shopGuideInfoFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Chx] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C325060Chx invoke() {
                return new SimpleFetcher<Unit, ShopGuideInfoResponse>() { // from class: X.0Chx
                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable requestActual(Object req) {
                        Intrinsics.checkNotNullParameter(req, "req");
                        AnchorV4Api.LIZ.getClass();
                        return C335110CyA.LIZIZ.getShopGuideId(1);
                    }
                };
            }
        });
        this.f7046m = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$findSameGoodsFetcher$2) new Function0<C326930Cky>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$findSameGoodsFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Cky] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C326930Cky invoke() {
                return new SimpleFetcher<InterfaceC326920Ckx, IFindSameGoodsResponseWrapperDTO>() { // from class: X.0Cky
                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable requestActual(Object obj) {
                        InterfaceC326920Ckx req = (InterfaceC326920Ckx) obj;
                        Intrinsics.checkNotNullParameter(req, "req");
                        AnchorV4Api.LIZ.getClass();
                        return C335110CyA.LIZIZ.getSameGoodsList(Long.valueOf(C326940Ckz.LIZ(0L, req.getPageCursorInt())), Long.valueOf(C326940Ckz.LIZ(0L, req.getPageCounterInt())), req.getSceneIdStr(), req.getBlockNameStr(), req.getSceneProductIdStr(), req.getRecommendProductIdStr());
                    }
                };
            }
        });
        this.n = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$picSearchGoodsFetcher$2) new Function0<C326910Ckw>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$picSearchGoodsFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ckw] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C326910Ckw invoke() {
                return new SimpleFetcher<InterfaceC326920Ckx, PicSearchGoodsResponseWrapperDTO>() { // from class: X.0Ckw
                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable requestActual(Object obj) {
                        InterfaceC326920Ckx req = (InterfaceC326920Ckx) obj;
                        Intrinsics.checkNotNullParameter(req, "req");
                        AnchorV4Api.LIZ.getClass();
                        return C335110CyA.LIZIZ.getPicSearchGoodsList(req.getEnterFromStr(), req.getSearchChannelStr(), req.getSearchSourceStr(), req.getProductIdStr(), req.getShownCountInt(), req.getProductNameStr(), req.getImageUriStr());
                    }
                };
            }
        });
        this.o = new SimpleFetcher<C0D2J, GuessULikeResponseDTO>() { // from class: X.0D2I
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object obj) {
                final C0D2J req = (C0D2J) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                GuessULikeApi.LIZ.getClass();
                IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
                if (iVisitUnit != null) {
                    iVisitUnit.hookToRequest(VisitActions.PDP_REQ_GUL.getKey(), new Function0<JSONObject>() { // from class: com.bytedance.android.shopping.anchorv3.guessulike.api.GuessULikeApi$Companion$fetchRecommendData$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                            C0D2J c0d2j = req;
                            c0d2j.getClass();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("product_id", c0d2j.LIZ);
                            jSONObject.put("count", c0d2j.LIZIZ);
                            jSONObject.put("page_num", c0d2j.LIZJ);
                            jSONObject.put("page_name", c0d2j.LIZLLL);
                            jSONObject.put("cursor", c0d2j.LJ);
                            jSONObject.put("feedbacks", c0d2j.LJFF);
                            jSONObject.put("filters", c0d2j.LJI);
                            jSONObject.put("enter_from", c0d2j.LJII);
                            jSONObject.put("meta_param", c0d2j.LJIIIIZZ);
                            jSONObject.put("internal_feed_ab", c0d2j.LJIIIZ);
                            jSONObject.put("product_is_invalid", c0d2j.LJIIJ);
                            jSONObject.put("width", c0d2j.LJIIJJI);
                            jSONObject.put("height", c0d2j.LJIIL);
                            jSONObject.put("author_id", c0d2j.LJIILIIL);
                            jSONObject.put("shop_id", c0d2j.LJIILJJIL);
                            jSONObject.put("video_id", c0d2j.LJIILL);
                            jSONObject.put("ecom_scene_id", c0d2j.LJIILLIIL);
                            jSONObject.put("force_insert_type_list", c0d2j.LJIIZILJ);
                            jSONObject.put("pdp_session_id", c0d2j.LJIJ);
                            return jSONObject;
                        }
                    });
                }
                Observable<GuessULikeResponseDTO> observableObserveOn = C325040Chv.LIZIZ.fetchRecommendData(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, req.LJ, req.LJFF, req.LJI, req.LJII, Integer.valueOf(req.LJIIIZ), req.LJIIIIZZ, req.LJIIJ, 1, Integer.valueOf(req.LJIIJJI), Integer.valueOf(req.LJIIL), req.LJIILIIL, req.LJIILJJIL, req.LJIILL, req.LJIILLIIL, req.LJIIZILJ, req.LJIJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                return observableObserveOn;
            }
        };
        this.p = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$detailFetcher$2) new Function0<C329140CoX>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$detailFetcher$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C329140CoX invoke() {
                return new C329140CoX();
            }
        });
        this.q = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$shopRecommendFetcher$2) new Function0<C328050Cmm>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$shopRecommendFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Cmm] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C328050Cmm invoke() {
                return new AbstractFetcher<C328060Cmn, PromotionRecommendResponse, C328060Cmn, PromotionRecommendResponse>() { // from class: X.0Cmm
                    public final AnchorV3Api LIZ = (AnchorV3Api) ECNetworkService.INSTANCE.create(C0D2T.LIZ(), AnchorV3Api.class);

                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
                    public final Object convertKeyActual(Object req) {
                        Intrinsics.checkNotNullParameter(req, "req");
                        return req;
                    }

                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable<PromotionRecommendResponse> requestActual(C328060Cmn c328060Cmn) {
                        C328060Cmn req = c328060Cmn;
                        Intrinsics.checkNotNullParameter(req, "req");
                        Observable<PromotionRecommendResponse> observableSubscribeOn = this.LIZ.getShopPromotionRecommend(req.LIZ(), req.LIZLLL(), req.LJ(), req.LIZJ(), req.LJFF(), req.LIZIZ()).subscribeOn(Schedulers.io());
                        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                        return observableSubscribeOn;
                    }

                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
                    public final Object convertValActual(Object req, Object resp) {
                        Intrinsics.checkNotNullParameter(req, "req");
                        Intrinsics.checkNotNullParameter(resp, "resp");
                        return resp;
                    }
                };
            }
        });
        this.r = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$searchSuggestWordFetcher$2) new Function0<C325070Chy>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$searchSuggestWordFetcher$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C325070Chy invoke() {
                return new C325070Chy();
            }
        });
        this.s = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$autoApplyCouponFetcher$2) new Function0<C329150CoY>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$autoApplyCouponFetcher$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C329150CoY invoke() {
                return new C329150CoY();
            }
        });
        this.f7047t = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$gulFeedbackFetcher$2) new Function0<C325020Cht>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$gulFeedbackFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Cht] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C325020Cht invoke() {
                return new SimpleFetcher<Unit, GULFeedbackResponseDTO>() { // from class: X.0Cht
                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable requestActual(Object req) {
                        Intrinsics.checkNotNullParameter(req, "req");
                        GULFeedbackApi.LIZ.getClass();
                        Observable<GULFeedbackResponseDTO> observableObserveOn = C325030Chu.LIZIZ.fetchGULFeedbackData().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                        return observableObserveOn;
                    }
                };
            }
        });
        this.u = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$gulFeedbackDislikeFetcher$2) new Function0<C19CT>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$gulFeedbackDislikeFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.19CT] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C19CT invoke() {
                return new SimpleFetcher<GULFeedbackDislikeReq, CommerceBaseResponse>() { // from class: X.19CT
                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable requestActual(Object obj) {
                        GULFeedbackDislikeReq req = (GULFeedbackDislikeReq) obj;
                        Intrinsics.checkNotNullParameter(req, "req");
                        GULFeedbackDislikeApi.LIZ.getClass();
                        Observable<CommerceBaseResponse> observableSubscribeOn = C19CU.LIZIZ.postGULFeedbackDislike(req.getCreativeId(), req.getDislikeId(), req.getDislikeName(), req.getLogExtra(), req.getEnterMethod(), req.getDislikeAdType(), req.getFeedbackType()).subscribeOn(Schedulers.io());
                        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                        return observableSubscribeOn;
                    }
                };
            }
        });
        this.v = LazyKt__LazyJVMKt.lazy((AnchorV4Repository$fissionBackFlowFetcher$2) new Function0<C325050Chw>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fissionBackFlowFetcher$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Chw] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C325050Chw invoke() {
                return new SimpleFetcher<AnchorV4FissionBackFlowReq, CommerceBaseResponse>() { // from class: X.0Chw
                    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
                    public final Observable requestActual(Object obj) {
                        AnchorV4FissionBackFlowReq req = (AnchorV4FissionBackFlowReq) obj;
                        Intrinsics.checkNotNullParameter(req, "req");
                        AnchorV4Api.LIZ.getClass();
                        Observable<CommerceBaseResponse> observableSubscribeOn = C335110CyA.LIZIZ.postFissionBackFlow(req.getSecActivityInfo(), req.getShareScene()).subscribeOn(Schedulers.io());
                        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                        return observableSubscribeOn;
                    }
                };
            }
        });
    }

    @Deprecated(message = "后续删除")
    public final void LJJIJ(PdpPackRequestParam pdpPackRequestParam, PackResponseDTO packResponseDTO) {
        PackResponseDTO packResponseDTO2;
        List<ISlice> components;
        List<ISlice> components2;
        if (!ECSettingKeys.getPDP_CHUNK_CACHE_FIX()) {
            Integer chunkCount = packResponseDTO.getChunkCount();
            if (chunkCount != null && chunkCount.intValue() == 2) {
                PackResponseDTO packResponseDTO3 = this.d;
                PackResponseDTO packResponseDTO4 = this.e;
                if (packResponseDTO3 != null && packResponseDTO4 != null) {
                    ArrayList arrayList = new ArrayList();
                    PackParsedDTO parsedDTO = packResponseDTO3.getParsedDTO();
                    if (parsedDTO != null && (components2 = parsedDTO.getComponents()) != null) {
                        Iterator<T> it = components2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    }
                    PackParsedDTO parsedDTO2 = packResponseDTO4.getParsedDTO();
                    if (parsedDTO2 != null && (components = parsedDTO2.getComponents()) != null) {
                        Iterator<T> it2 = components.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next());
                        }
                    }
                    PackParsedDTO parsedDTO3 = packResponseDTO3.getParsedDTO();
                    if (parsedDTO3 != null) {
                        parsedDTO3.setComponents(arrayList);
                    }
                    C328490CnU c328490CnU = C328490CnU.LIZ;
                    AnchorV4DataManager.LIZ.getClass();
                    Boolean boolValueOf = Boolean.valueOf(AnchorV4DataManager.LJI(pdpPackRequestParam));
                    c328490CnU.getClass();
                    if (C328490CnU.LIZ(boolValueOf) && (packResponseDTO2 = this.d) != null) {
                        packResponseDTO2.setTimestamp(System.currentTimeMillis());
                        this.a.put(pdpPackRequestParam, this.d);
                        return;
                    }
                    return;
                }
                return;
            }
            Integer chunkCount2 = packResponseDTO.getChunkCount();
            if (chunkCount2 != null && chunkCount2.intValue() == 1) {
                this.a.put(pdpPackRequestParam, this.d);
            }
        }
    }

    public final void LJJIFFI(final PdpPackRequestParam reqParam, boolean z, final Function1<? super Throwable, Unit> function1) {
        int iIntValue;
        long timestamp;
        boolean z2;
        Map<String, SlcElement> templates;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        if (BusinessSample.LIZ()) {
            C328520CnX.LIZ.getClass();
            if (!C328520CnX.LIZIZ) {
                C328520CnX.LIZIZ = true;
            }
        }
        PackResponseDTO actual = this.a.getActual(reqParam);
        Integer numLJJ = LJJ(reqParam);
        if (numLJJ != null) {
            iIntValue = numLJJ.intValue();
        } else {
            iIntValue = 120000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (actual != null) {
            timestamp = actual.getTimestamp();
        } else {
            timestamp = 0;
        }
        if (jCurrentTimeMillis - timestamp <= iIntValue) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2 && 1 != 0 && actual != null) {
            PackParsedDTO parsedDTO = actual.getParsedDTO();
            if (parsedDTO != null && (templates = parsedDTO.getTemplates()) != null) {
                for (SlcElement slcElement : templates.values()) {
                    if (slcElement != null) {
                        AnchorV4DataManager.LIZ.getClass();
                        SlcExprPreloaderKt.LIZIZ((SlcExprContext) AnchorV4DataManager.LJII.getValue(), slcElement, null, null);
                    }
                }
            }
            LJJIIZ(actual);
        }
        CompositeDisposable compositeDisposableLJJIIJ = LJJIIJ();
        Observable<R> map = LJJIII(reqParam).map(new AFunctionS441S0100000_7((Function1) new Function1<PackResponseDTO, PackResponseDTO>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchPack$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ PackResponseDTO invoke(PackResponseDTO packResponseDTO) {
                Map<String, SlcElement> templates2;
                PackResponseDTO it = packResponseDTO;
                Intrinsics.checkNotNullParameter(it, "it");
                PackParsedDTO parsedDTO2 = it.getParsedDTO();
                if (parsedDTO2 != null && (templates2 = parsedDTO2.getTemplates()) != null) {
                    for (SlcElement slcElement2 : templates2.values()) {
                        if (slcElement2 != null) {
                            AnchorV4DataManager.LIZ.getClass();
                            SlcExprPreloaderKt.LIZIZ((SlcExprContext) AnchorV4DataManager.LJII.getValue(), slcElement2, null, null);
                        }
                    }
                }
                AnchorV4Repository anchorV4Repository = this.this$0;
                C0CSZ c0csz = AnchorV4Repository.w;
                anchorV4Repository.getClass();
                if (C337140D3l.LIZIZ()) {
                    ThreadUtilKt.LIZIZ(new ALambdaS121S0110000_7(it, false, 0));
                }
                return it;
            }
        }, 7));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        compositeDisposableLJJIIJ.add(SchedulerUtilKt.io2main(map).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<PackResponseDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchPack$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PackResponseDTO packResponseDTO) {
                PackResponseDTO packResponseDTO2 = packResponseDTO;
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                PdpPackRequestParam pdpPackRequestParam = reqParam;
                anchorV4DataManager.getClass();
                AnchorV4DataManager.LJ(pdpPackRequestParam, "fetchPack success");
                AnchorV4Repository anchorV4Repository = this;
                Intrinsics.checkNotNull(packResponseDTO2);
                anchorV4Repository.LJJIIZ(packResponseDTO2);
                return Unit.INSTANCE;
            }
        }, 27), new AConsumerS95S0100000_7((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchPack$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                String message;
                String message2;
                Throwable th2 = th;
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                PdpPackRequestParam pdpPackRequestParam = reqParam;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchPack exception:");
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                String strRelease = StringBuilderCache.release(sb);
                anchorV4DataManager.getClass();
                AnchorV4DataManager.LJ(pdpPackRequestParam, strRelease);
                if (!ECExperiments.LJIIIZ()) {
                    ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getCurrentActivity(), C333640Cvn.LIZJ(R.string.__res_0x7f116154), true, false);
                }
                Function1<Throwable, Unit> function12 = function1;
                if (function12 != null) {
                    Intrinsics.checkNotNull(th2);
                    function12.invoke(th2);
                }
                this.LJJIIZI();
                if (th2 == null || (message2 = th2.getMessage()) == null) {
                    message2 = "not defined";
                }
                C333980CwL.LIZJ(-1, message2);
                return Unit.INSTANCE;
            }
        }, 27)));
    }

    public final void LJJII(final PdpPackRequestParam reqParam, boolean z, final String str, final Function3<? super Integer, ? super String, ? super Throwable, Unit> function3, Function0<Unit> function0) {
        int iIntValue;
        long timestamp;
        Map<String, SlcElement> templates;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        final boolean z2 = false;
        if (z) {
            PackResponseDTO actual = this.a.getActual(reqParam);
            Integer numLJJ = LJJ(reqParam);
            if (numLJJ != null) {
                iIntValue = numLJJ.intValue();
            } else {
                iIntValue = 120000;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (actual != null) {
                timestamp = actual.getTimestamp();
            } else {
                timestamp = 0;
            }
            if (jCurrentTimeMillis - timestamp <= iIntValue) {
                z2 = true;
                if (1 != 0 && actual != null) {
                    PackParsedDTO parsedDTO = actual.getParsedDTO();
                    if (parsedDTO != null && (templates = parsedDTO.getTemplates()) != null) {
                        for (SlcElement slcElement : templates.values()) {
                            if (slcElement != null) {
                                AnchorV4DataManager.LIZ.getClass();
                                SlcExprPreloaderKt.LIZIZ((SlcExprContext) AnchorV4DataManager.LJII.getValue(), slcElement, null, null);
                            }
                        }
                    }
                    LJJIIZ(actual);
                }
            } else if (actual != null) {
            }
        }
        if (z2 && !C334320Cwt.LIZJ) {
            function0.invoke();
            AnchorV4DataManager.LIZ.getClass();
            AnchorV4DataManager.LJ(reqParam, "fetchChunk cache");
        } else {
            reqParam.updateFullResp(z2);
            final String strValueOf = String.valueOf(System.nanoTime());
            LJJIIJ().add(LJJI(reqParam, true).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<ChunkDataStream<PackResponseDTO>, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$doChunkPackFetch$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChunkDataStream<PackResponseDTO> chunkDataStream) {
                    ChunkDataStream<PackResponseDTO> key = chunkDataStream;
                    Intrinsics.checkNotNull(key);
                    Intrinsics.checkNotNullParameter(key, "key");
                    final SsResponse<?> ssResponseRemove = C328810Co0.LIZ.remove(key);
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    final PdpPackRequestParam pdpPackRequestParam = reqParam;
                    final Function3<Integer, String, Throwable, Unit> function32 = function3;
                    final String str2 = strValueOf;
                    final boolean z3 = z2;
                    final AnchorV4Repository anchorV4Repository = this;
                    final String str3 = str;
                    key.subscribe(new ChunkDataObserver<PackResponseDTO>() { // from class: X.0Cnu
                        @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                        public final void onComplete() {
                            C334970Cxw c334970Cxw;
                            Object extraInfo;
                            Response responseRaw;
                            if (!z3) {
                                C334280Cwp c334280CwpLIZ = C333680Cvr.LIZ(str3);
                                ChunkReadingReport chunkReadingReport = null;
                                if (c334280CwpLIZ != null && (c334970Cxw = c334280CwpLIZ.LIZLLL) != null) {
                                    SsResponse<?> ssResponse = ssResponseRemove;
                                    if (ssResponse != null && (responseRaw = ssResponse.raw()) != null) {
                                        extraInfo = responseRaw.getExtraInfo();
                                    } else {
                                        extraInfo = null;
                                    }
                                    PackResponseDTO packResponseDTO = objectRef.element;
                                    if (packResponseDTO != null) {
                                        chunkReadingReport = packResponseDTO.getChunkReadingReport();
                                    }
                                    Long l = objectRef2.element;
                                    C335000Cxz c335000Cxz = c334970Cxw.LIZJ;
                                    c335000Cxz.LJIIJ = extraInfo;
                                    c335000Cxz.LJIIJJI = chunkReadingReport;
                                    c334970Cxw.LIZIZ.LJIJJ = l;
                                }
                            }
                        }

                        @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                        public final void onFailed(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                            PdpPackRequestParam pdpPackRequestParam2 = pdpPackRequestParam;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchChunk exception1:");
                            sb.append(e.getMessage());
                            String strRelease = StringBuilderCache.release(sb);
                            anchorV4DataManager.getClass();
                            AnchorV4DataManager.LJ(pdpPackRequestParam2, strRelease);
                            Function3<Integer, String, Throwable, Unit> function33 = function32;
                            if (function33 != null) {
                                function33.invoke(-1, String.valueOf(e.getMessage()), e);
                            }
                            anchorV4Repository.LJJIIZI();
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v41, types: [T, java.lang.Long] */
                        /* JADX WARN: Type inference failed for: r6v1, types: [T, com.bytedance.android.ec.model.api.CommerceBaseResponse, com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO, java.lang.Object] */
                        @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                        public final void onNext(PackResponseDTO packResponseDTO) {
                            Integer chunkCount;
                            Map<String, SlcElement> templates2;
                            Function3<Integer, String, Throwable, Unit> function33;
                            final PackResponseDTO dto = packResponseDTO;
                            Intrinsics.checkNotNullParameter(dto, "dto");
                            Ref.ObjectRef<Long> objectRef3 = objectRef2;
                            if (objectRef3.element == null) {
                                objectRef3.element = Long.valueOf(System.currentTimeMillis());
                            }
                            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                            PdpPackRequestParam pdpPackRequestParam2 = pdpPackRequestParam;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchChunk success:");
                            sb.append(dto.getStatusCode());
                            sb.append(" chunkIndex=");
                            sb.append(dto.getChunkIndex());
                            String strRelease = StringBuilderCache.release(sb);
                            anchorV4DataManager.getClass();
                            AnchorV4DataManager.LJ(pdpPackRequestParam2, strRelease);
                            if (dto.getStatusCode() != 17) {
                                if (dto.getStatusCode() == 7192 && (function33 = function32) != null) {
                                    function33.invoke(Integer.valueOf(dto.getStatusCode()), "7192", null);
                                }
                                objectRef.element = dto;
                                PackParsedDTO parsedDTO2 = dto.getParsedDTO();
                                if (parsedDTO2 != null && (templates2 = parsedDTO2.getTemplates()) != null) {
                                    for (SlcElement slcElement2 : templates2.values()) {
                                        if (slcElement2 != null) {
                                            AnchorV4DataManager.LIZ.getClass();
                                            SlcExprPreloaderKt.LIZIZ((SlcExprContext) AnchorV4DataManager.LJII.getValue(), slcElement2, null, null);
                                        }
                                    }
                                }
                                dto.markAsChunk(str2);
                                dto.markAsHitCache(z3);
                                dto.updatePdpBcmParams();
                                Integer chunkIndex = dto.getChunkIndex();
                                if ((chunkIndex == null || chunkIndex.intValue() != 0) && (((chunkCount = dto.getChunkCount()) == null || chunkCount.intValue() != 1) && dto.getChunkCount() != null)) {
                                    AnchorV4Repository anchorV4Repository2 = anchorV4Repository;
                                    anchorV4Repository2.e = dto;
                                    Iterator it = ((List) anchorV4Repository2.h.getValue()).iterator();
                                    while (it.hasNext()) {
                                        ((C0CU9) it.next()).os0(dto);
                                    }
                                    anchorV4Repository.LJJIJ(pdpPackRequestParam, dto);
                                    return;
                                }
                                Lazy lazy = UIUtils.LIZ;
                                Handler handlerLIZIZ = UIUtils.LIZIZ();
                                final AnchorV4Repository anchorV4Repository3 = anchorV4Repository;
                                final PdpPackRequestParam pdpPackRequestParam3 = pdpPackRequestParam;
                                AsyncStackHandler.postAtFrontOfQueue(handlerLIZIZ, new Runnable() { // from class: X.0CnT
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z4 = PdpMessageOpt.LIZ;
                                        anchorV4Repository3.LJJIIZ(dto);
                                        anchorV4Repository3.LJJIJ(pdpPackRequestParam3, dto);
                                    }
                                });
                                anchorV4Repository.getClass();
                                if (C337140D3l.LIZIZ()) {
                                    ThreadUtilKt.LIZIZ(new ALambdaS121S0110000_7(dto, true, 0));
                                }
                            }
                        }
                    });
                    return Unit.INSTANCE;
                }
            }, 27), new AConsumerS95S0100000_7((Function1) new ALambdaS230S0300000_7(reqParam, (PdpPackRequestParam) function3, (Function3<? super Integer, ? super String, ? super Throwable, Unit>) this, (AnchorV4Repository) 5), 27)));
        }
        if (ECExperiments.LIZ()) {
            ThreadUtilKt.LIZ(new ALambdaS838S0100000_7(this, 356));
        }
    }
}
