package com.bytedance.locallife.host;

import X.AnonymousClass0968;
import X.C0HE0;
import X.C1534280pv5;
import X.C1534290pv6;
import X.C15M1;
import X.C15MI;
import X.C15MQ;
import X.C166J;
import X.C16BM;
import X.C16ID;
import X.C16KB;
import X.C16MH;
import X.C16VN;
import X.C1898700zOr;
import X.C1915570zq4;
import X.C20549615Ml;
import X.InterfaceC1014750cP8;
import X.InterfaceC1014890cPM;
import X.InterfaceC1015660cQb;
import X.InterfaceC1018910cVq;
import X.InterfaceC1189740gxN;
import X.InterfaceC1493080oqd;
import X.InterfaceC1493690orc;
import X.InterfaceC1494020os9;
import X.InterfaceC1494380osj;
import X.InterfaceC1507250pDU;
import X.InterfaceC1533830puM;
import X.InterfaceC1534470pvO;
import X.InterfaceC1559560qZr;
import X.InterfaceC1898720zOt;
import X.InterfaceC1908420zeX;
import X.InterfaceC1909200zfn;
import X.InterfaceC1909220zfp;
import X.InterfaceC1912430zl0;
import X.InterfaceC1912620zlJ;
import X.InterfaceC1913310zmQ;
import X.InterfaceC1913790znC;
import X.InterfaceC1914300zo1;
import X.InterfaceC1914350zo6;
import X.InterfaceC1915280zpb;
import X.InterfaceC1915550zq2;
import X.InterfaceC1916990zsM;
import X.InterfaceC1917380zsz;
import X.InterfaceC1918020zu1;
import X.InterfaceC1918030zu2;
import X.InterfaceC20692015rH;
import X.InterfaceC207655167m;
import X.InterfaceC207656167n;
import X.InterfaceC207658167p;
import X.InterfaceC2160508Rs;
import X.InterfaceC2180308Zi;
import X.InterfaceC2329271Fzm;
import X.InterfaceC835740Wjh;
import Y.AOSubscribeS784S0100000_49;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fontscale.AdapteBigFontsettings;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.event.DitoEventBus;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.host.account.LifeAccountService;
import com.bytedance.locallife.host.btm.LifeBtmService;
import com.bytedance.locallife.host.nearby.LifeNearbyService;
import com.bytedance.locallife.host.poi.LifePoiService;
import com.bytedance.locallife.host.poi.LifeTradeService;
import com.bytedance.locallife.host.search.LifeSearchService;
import com.bytedance.locallife.host.share.GroupbuyCoverUrl;
import com.bytedance.locallife.host.share.ImExtraParams;
import com.bytedance.locallife.host.share.ImExtraTrackParams;
import com.bytedance.locallife.host.share.UrlMapWithSize;
import com.bytedance.locallife.host.share.pdp.GoodsSharePackage;
import com.bytedance.locallife.host.share.pdp.PoiGoodsShareHandle;
import com.bytedance.locallife.host.share.pdp.bulletservcie.CardType;
import com.bytedance.locallife.host.share.pdp.bulletservcie.LifeImShareInfoManager;
import com.bytedance.locallife.host.share.pdp.qrcode.PoiGoodsQrCodeParams;
import com.bytedance.locallife.host.tempo.LifeTempoService;
import com.bytedance.locallife.model.album.AlbumPageInfo;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.behavior.Behavior;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AdaptationScreenUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiToolKitService;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewData;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewModel;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiPreviewPhotoModel;
import com.ss.android.ugc.aweme.poi.service.IPoiToolKitService;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.share.PoiSharePackage;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImagePreviewActivity;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.setting.model.WebShareModeOrder;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.aweme.video.PoiSimPlayerVideoView;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.Serializable;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LifeHostService implements ILifeHostService {
    public final Lazy lifePoiDebugService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(246));

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC835740Wjh getLifeSaasService() {
        return null;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public void initialize() {
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1014750cP8 getApmService() {
        return new InterfaceC1014750cP8() { // from class: X.0ze8
            @Override // X.InterfaceC1014750cP8
            public final void LIZ(String serviceName, JSONObject jSONObject, JSONObject jSONObject2) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                ApmAgent.monitorEvent(serviceName, jSONObject, jSONObject2, null);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1918020zu1 getCrashlyticsService() {
        return new InterfaceC1918020zu1() { // from class: X.0HNF
            @Override // X.InterfaceC1918020zu1
            public final void LIZ(Throwable th) {
                CrashlyticsWrapper.logException(th);
            }

            @Override // X.InterfaceC1918020zu1
            public final void LIZIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                CrashlyticsWrapper.catchException(new Exception(throwable));
            }

            @Override // X.InterfaceC1918020zu1
            public final void log(String str, String str2) {
                CrashlyticsWrapper.log(str, str2);
            }

            @Override // X.InterfaceC1918020zu1
            public final void log(int i, String str, String str2) {
                CrashlyticsWrapper.log(i, str, str2);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C16BM getFeedsService() {
        return new C16BM() { // from class: X.16BJ
            @Override // X.InterfaceC1019070cW6
            public final List<String> LJI() {
                return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.PREVIEW_FEED_SERVICE.getValues());
            }

            @Override // X.C16BM
            public final boolean LJJIL(Function0<Unit> callBack) {
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                return PhotosScaleService.INSTANCE.LJI(PhotoScaleScene.POI, callBack);
            }

            @Override // X.C16BM
            public final void LJJJJLI(BaseDitoModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                C207624166h.LIZJ(model);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
            /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
            @Override // X.C16BM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJJJIZL(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "ditoViewModel"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    int r0 = r7.hashCode()
                    java.lang.String r4 = java.lang.String.valueOf(r0)
                    java.util.Map<java.lang.String, X.0cdB<?, ?>> r0 = X.C207624166h.LIZ
                    boolean r0 = r0.containsKey(r4)
                    if (r0 == 0) goto Lc9
                    java.util.Map<java.lang.String, java.lang.String> r0 = X.C207624166h.LIZIZ
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r3 = r0.get(r4)
                    java.util.List r0 = X.C1912220zkf.LJ(r7)
                    java.util.Iterator r2 = r0.iterator()
                L25:
                    boolean r0 = r2.hasNext()
                    r1 = 0
                    if (r0 == 0) goto L3d
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    com.bytedance.locallife.dito.model.BaseDitoModel r0 = (com.bytedance.locallife.dito.model.BaseDitoModel) r0
                    X.0zhc r0 = r0.LIZIZ
                    java.lang.String r0 = r0.LIZIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                    if (r0 == 0) goto L25
                L3d:
                    com.bytedance.locallife.dito.model.BaseDitoModel r1 = (com.bytedance.locallife.dito.model.BaseDitoModel) r1
                    boolean r0 = r1 instanceof com.bytedance.locallife.dito.common.view.DitoLoadMoreModel
                    if (r0 == 0) goto L81
                    java.lang.Object r0 = r1.LIZJ()
                    X.08n1 r0 = (X.C2262808n1) r0
                    if (r0 == 0) goto L81
                    boolean r0 = r0.LIZJ()
                    r3 = 1
                    if (r0 != r3) goto L81
                L52:
                    java.util.Map<java.lang.String, java.lang.String> r0 = X.C207624166h.LIZLLL
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r1 = r0.get(r4)
                    java.lang.String r0 = "poi_page"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lc9
                    java.util.List r0 = X.C1912220zkf.LJ(r7)
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    java.util.Iterator r2 = r0.iterator()
                L6f:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L83
                    java.lang.Object r1 = r2.next()
                    boolean r0 = r1 instanceof X.C16KA
                    if (r0 == 0) goto L6f
                    r5.add(r1)
                    goto L6f
                L81:
                    r3 = 0
                    goto L52
                L83:
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
                    r2.<init>(r0)
                    java.util.Iterator r1 = r5.iterator()
                L92:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto La9
                    java.lang.Object r0 = r1.next()
                    com.bytedance.locallife.dito.model.BaseDitoModel r0 = (com.bytedance.locallife.dito.model.BaseDitoModel) r0
                    java.lang.Object r0 = r0.LIZJ()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    r2.add(r0)
                    goto L92
                La9:
                    boolean r0 = r2.isEmpty()
                    if (r0 == 0) goto Lb3
                    java.util.List r2 = X.C207624166h.LIZ(r7)
                Lb3:
                    java.util.Map<java.lang.String, X.0cdB<?, ?>> r0 = X.C207624166h.LIZ
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r1 = r0.get(r4)
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel
                    if (r0 == 0) goto Lc9
                    com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel r1 = (com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel) r1
                    if (r1 == 0) goto Lc9
                    r1.LJIJJ(r2, r3)
                    r1.LJIIZILJ()
                Lc9:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16BJ.LJJJJIZL(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel):void");
            }

            @Override // X.C16BM
            public final void LJ(int i, boolean z) {
                PhotosScaleService.INSTANCE.LJ(z, PhotoScaleScene.POI, i);
            }

            @Override // X.C16BM
            public final void LJJIJIL(Context context, C16BL model) throws JSONException {
                String string;
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                int iIntValue4;
                int iIntValue5;
                int iIntValue6;
                boolean z;
                JSONObject jSONObjectOptJSONObject;
                String string2;
                String str;
                String strOptString;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                String strOptString6;
                String strOptString7;
                String strOptString8;
                String strOptString9;
                String string3;
                String string4;
                Intrinsics.checkNotNullParameter(model, "model");
                C16DW c16dw = new C16DW();
                Bundle bundle = new Bundle();
                String str2 = model.LIZ;
                Number number = model.LIZIZ;
                if (number != null) {
                    string = number.toString();
                } else {
                    string = null;
                }
                Number number2 = model.LIZJ;
                if (number2 != null) {
                    iIntValue = number2.intValue();
                } else {
                    iIntValue = 0;
                }
                String str3 = model.LIZLLL;
                String str4 = model.LJ;
                Number number3 = model.LJFF;
                if (number3 != null) {
                    iIntValue2 = number3.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Number number4 = model.LJI;
                if (number4 != null) {
                    iIntValue3 = number4.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Number number5 = model.LJII;
                int iIntValue7 = 20;
                if (number5 != null) {
                    iIntValue4 = number5.intValue();
                } else {
                    iIntValue4 = 20;
                }
                Number number6 = model.LJIIIIZZ;
                if (number6 != null) {
                    iIntValue7 = number6.intValue();
                }
                String awemeList = model.LJIIIZ;
                Number number7 = model.LJIIJ;
                if (number7 != null) {
                    iIntValue5 = number7.intValue();
                } else {
                    iIntValue5 = 0;
                }
                Object obj = model.LJIIJJI;
                Object obj2 = model.LJIIL;
                String str5 = model.LJIILIIL;
                Number number8 = model.LJIILJJIL;
                if (number8 != null) {
                    iIntValue6 = number8.intValue();
                } else {
                    iIntValue6 = 0;
                }
                String str6 = model.LJIILL;
                String str7 = model.LJIILLIIL;
                Number number9 = model.LJIIZILJ;
                if (number9 != null && number9.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (str2 != null && str2.length() != 0) {
                    Intrinsics.checkNotNull(str2);
                    bundle.putString("id", str2);
                }
                if (string != null && string.length() != 0) {
                    Intrinsics.checkNotNull(string);
                    bundle.putString("video_current_position", string);
                }
                if (str5 != null && str5.length() != 0) {
                    Intrinsics.checkNotNull(str5);
                    bundle.putString("react_session_id", str5);
                }
                if (str2 != null && str2.length() != 0) {
                    Intrinsics.checkNotNull(str2);
                    c16dw.LJIILIIL = str2;
                }
                c16dw.LJJJJZI = iIntValue;
                if (str3 != null && str3.length() != 0) {
                    Intrinsics.checkNotNull(str3);
                    c16dw.LJJJLIIL = (PoiStruct) GsonUtil.fromJson(str3, PoiStruct.class);
                }
                if (obj != null) {
                    if (obj instanceof Map) {
                        string4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600502Fs.LIZLLL((Map) obj));
                    } else {
                        string4 = obj.toString();
                    }
                    Intrinsics.checkNotNull(string4);
                    c16dw.LJJJLL = string4;
                }
                if (str4 != null && str4.length() != 0) {
                    Intrinsics.checkNotNull(str4);
                    c16dw.LJIIL = str4;
                    c16dw.LJJIJL = str4;
                }
                c16dw.LJJJLZIJ = iIntValue3;
                if (iIntValue3 == 14) {
                    c16dw.LJJLIIIJJI = true;
                    c16dw.LJJLIIIJJIZ = SetsKt__SetsKt.mutableSetOf(Integer.valueOf(iIntValue5));
                }
                if (str6 != null && str6.length() != 0) {
                    Intrinsics.checkNotNull(str6);
                    c16dw.LJLIIL = str6;
                }
                c16dw.LJJJJZ = Integer.valueOf(iIntValue2);
                c16dw.LJJL = iIntValue4;
                c16dw.LJJLI = iIntValue7;
                c16dw.LJJLIIIIJ = iIntValue6;
                if (awemeList != null && awemeList.length() != 0) {
                    Intrinsics.checkNotNull(awemeList);
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    c16dw.LJJJZ = awemeList;
                }
                String str8 = C11HP.LIZ;
                JSONObject jSONObjectPut = new JSONObject().put("cover_item_shrink", C11HP.LIZLLL);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(COVER_I… COVER_ITEM_SHRINK_VALUE)");
                c16dw.LIZ(jSONObjectPut);
                if (obj2 != null) {
                    if (obj2 instanceof Map) {
                        string2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600502Fs.LIZLLL((Map) obj2));
                    } else {
                        string2 = obj2.toString();
                    }
                    Intrinsics.checkNotNull(string2);
                    try {
                        HashMap map = (HashMap) GsonUtil.fromJson(string2, (Class) new HashMap().getClass());
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Set setKeySet = map.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        Iterator it = setKeySet.iterator();
                        while (true) {
                            str = "";
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            Object obj3 = map.get(next);
                            if (obj3 != null && (string3 = obj3.toString()) != null) {
                                str = string3;
                            }
                            linkedHashMap.put(next, str);
                        }
                        String str9 = (String) linkedHashMap.get("extra_params");
                        if (str9 != null && str9.length() != 0) {
                            Intrinsics.checkNotNull(str9);
                            c16dw.LJJJLL = str9;
                        }
                        c16dw.LJJLIIIJ = linkedHashMap;
                        String str10 = (String) linkedHashMap.get("enter_from");
                        if (str10 != null && str10.length() != 0) {
                            Intrinsics.checkNotNull(str10);
                            if (str10 != null) {
                                bundle.putString("refer", str10);
                                if (bundle.equals("poi_hotel_general_search") && str2 != null && str2.length() != 0) {
                                    bundle.putString("list_item_id", str2);
                                }
                            }
                        }
                        String str11 = (String) linkedHashMap.get("module_name");
                        if (str11 != null && str11.length() != 0) {
                            Intrinsics.checkNotNull(str11);
                            if (str11 != null) {
                                c16dw.LJIIJJI = str11;
                            }
                        }
                        String str12 = (String) linkedHashMap.get("search_id");
                        if (str12 != null && str12.length() != 0) {
                            Intrinsics.checkNotNull(str12);
                            bundle.putString("search_id", str12);
                        }
                        String str13 = (String) linkedHashMap.get("search_result_id");
                        if (str13 != null && str13.length() != 0) {
                            Intrinsics.checkNotNull(str13);
                            bundle.putString("search_result_id", str13);
                        }
                        String str14 = (String) linkedHashMap.get("trace_session_id");
                        if (str14 != null && str14.length() != 0) {
                            Intrinsics.checkNotNull(str14);
                            JSONObject jSONObjectLJ = C167H.LJ(str14);
                            if (jSONObjectLJ == null) {
                                strOptString = null;
                            } else {
                                strOptString = jSONObjectLJ.optString("poi_enter_page");
                            }
                            bundle.putString("previous_page", strOptString);
                            if (jSONObjectLJ == null) {
                                strOptString2 = null;
                            } else {
                                strOptString2 = jSONObjectLJ.optString("search_params");
                            }
                            bundle.putString("search_params", strOptString2);
                            if (jSONObjectLJ == null) {
                                strOptString3 = null;
                            } else {
                                strOptString3 = jSONObjectLJ.optString("poi_backend_type");
                            }
                            c16dw.LJJIIJZLJL = strOptString3;
                            if (jSONObjectLJ == null) {
                                strOptString4 = null;
                            } else {
                                strOptString4 = jSONObjectLJ.optString("poi_backend_type");
                            }
                            c16dw.LJJIJLIJ = strOptString4;
                            if (jSONObjectLJ == null) {
                                strOptString5 = null;
                            } else {
                                strOptString5 = jSONObjectLJ.optString("poi_device_samecity");
                            }
                            c16dw.LJJIIZ = strOptString5;
                            if (jSONObjectLJ == null || (strOptString6 = jSONObjectLJ.optString("poi_device_samecity")) == null) {
                                strOptString6 = "";
                            }
                            c16dw.LJJIL = strOptString6;
                            if (jSONObjectLJ == null || (strOptString7 = jSONObjectLJ.optString("poi_enter_page", "")) == null) {
                                strOptString7 = "";
                            }
                            c16dw.LJIIIZ = strOptString7;
                            if (jSONObjectLJ != null && (strOptString9 = jSONObjectLJ.optString("poi_enter_method", "")) != null) {
                                str = strOptString9;
                            }
                            c16dw.LJIIJ = str;
                            if (jSONObjectLJ == null) {
                                strOptString8 = null;
                            } else {
                                strOptString8 = jSONObjectLJ.optString("group_id");
                            }
                            c16dw.LJJJJLL = strOptString8;
                        }
                        String str15 = (String) linkedHashMap.get("challenge_id");
                        if (str15 != null && str15.length() != 0) {
                            Intrinsics.checkNotNull(str15);
                            bundle.putString("challenge_id", str15);
                        }
                        String str16 = (String) linkedHashMap.get("enter_hot_item_feed_page");
                        if (str16 != null && str16.length() != 0) {
                            Intrinsics.checkNotNull(str16);
                            c16dw.LJLIL = str16;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.hos.fee143.lif22", "infebun", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                if (str7 != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str7);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("extra_params");
                        if (jSONObjectOptJSONObject2 != null) {
                            HashMap map2 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2), (Class) new HashMap().getClass());
                            Intrinsics.checkNotNull(map2);
                            linkedHashMap2.putAll(map2);
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("poi_video_play_dictionary");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strOptString10 = jSONObjectOptJSONObject3.optString("poi_config_first_click_enter_method");
                            if (strOptString10 != null && strOptString10.length() != 0) {
                                Intrinsics.checkNotNull(strOptString10);
                                c16dw.LJLILLLLZI = strOptString10;
                            }
                            String strOptString11 = jSONObjectOptJSONObject3.optString("poi_config_slide_enter_method");
                            if (strOptString11 != null && strOptString11.length() != 0) {
                                Intrinsics.checkNotNull(strOptString11);
                                c16dw.LJLJI = strOptString11;
                            }
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("extra_params");
                            if (jSONObjectOptJSONObject4 != null) {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                HashMap map3 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4), (Class) new HashMap().getClass());
                                linkedHashMap3.putAll(linkedHashMap2);
                                Intrinsics.checkNotNull(map3);
                                linkedHashMap3.putAll(map3);
                                c16dw.LJLJJI = linkedHashMap3;
                            }
                        }
                        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("poi_groupon_dictionary");
                        if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("session_params")) != null) {
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            HashMap map4 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), (Class) new HashMap().getClass());
                            linkedHashMap4.putAll(linkedHashMap2);
                            Intrinsics.checkNotNull(map4);
                            linkedHashMap4.putAll(map4);
                            c16dw.LJLJJL = linkedHashMap4;
                        }
                        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("poi_detail_dictionary");
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        if (jSONObjectOptJSONObject6 != null) {
                            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("extra_params");
                            if (jSONObjectOptJSONObject7 != null) {
                                HashMap map5 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject7), (Class) new HashMap().getClass());
                                Intrinsics.checkNotNull(map5);
                                linkedHashMap5.putAll(map5);
                            }
                            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject6.optJSONObject("enter_detail_params");
                            if (jSONObjectOptJSONObject8 != null) {
                                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                linkedHashMap6.putAll(linkedHashMap2);
                                linkedHashMap6.putAll(linkedHashMap5);
                                HashMap map6 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject8), (Class) new HashMap().getClass());
                                Intrinsics.checkNotNull(map6);
                                linkedHashMap6.putAll(map6);
                                c16dw.LJLJJLL = linkedHashMap6;
                            }
                            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject6.optJSONObject("session_params");
                            if (jSONObjectOptJSONObject9 != null) {
                                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                linkedHashMap7.putAll(linkedHashMap2);
                                linkedHashMap7.putAll(linkedHashMap5);
                                HashMap map7 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject9), (Class) new HashMap().getClass());
                                Intrinsics.checkNotNull(map7);
                                linkedHashMap7.putAll(map7);
                                c16dw.LJLJL = linkedHashMap7;
                            }
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lo.hos.fee143.lif22", "infebun", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                bundle.putString("enter_from", "from_fe_to_feed");
                bundle.putString("video_from", "from_fe_to_feed");
                String str17 = c16dw.LJJLIIIJ.get("trace_session_id");
                if (C028N.LIZ(str17)) {
                    c16dw.LJJLIIIJL = str17;
                } else {
                    String str18 = c16dw.LJJLIIIJ.get("enter_from");
                    if (str18 != null && str18.length() != 0) {
                        Intrinsics.checkNotNull(str18);
                        if (str18 != null) {
                            c16dw.LJJLIIIJL = C167H.LIZLLL(MapsKt__MapsKt.hashMapOf(TuplesKt.to("detail_enter_page", str18)));
                        }
                    }
                }
                PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
                bundle.putSerializable("poi_feed_param", poiFeedParamLIZIZ);
                if (poiFeedParamLIZIZ.isShowFlippedRestaurant() || poiFeedParamLIZIZ.isShowRoomBook()) {
                    z = false;
                }
                bundle.putBoolean("disable_swipe_to_left", z);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.16BD] */
            @Override // X.C16BM
            public final C16BD LJIIJ(int i, FragmentActivity fragmentActivity, Object obj) {
                VideoItemParams videoItemParams;
                if (obj instanceof VideoItemParams) {
                    videoItemParams = (VideoItemParams) obj;
                } else {
                    videoItemParams = null;
                }
                return new C16M9(i, fragmentActivity, videoItemParams) { // from class: X.16BD
                    public final boolean LIZ;
                    public final boolean LIZIZ;
                    public InterfaceC1914010znY LIZJ;
                    public final C16BC LIZLLL;
                    public final boolean LJ;
                    public boolean LJFF;

                    @Override // X.C16M9
                    public final boolean LIZLLL() {
                        return this.LIZ;
                    }

                    @Override // X.C16M9
                    public final void LIZJ() {
                        C16BC c16bc = this.LIZLLL;
                        if (c16bc != null) {
                            c16bc.LIZIZ();
                        }
                    }

                    @Override // X.C16M9
                    public final void onCreate() {
                        C16BC c16bc;
                        if (!this.LIZIZ && (c16bc = this.LIZLLL) != null) {
                            c16bc.LIZIZ();
                        }
                    }

                    @Override // X.C16M9
                    public final void LIZIZ() {
                        if (this.LIZIZ) {
                            if (this.LJ) {
                                C16BC c16bc = this.LIZLLL;
                                if (c16bc != null) {
                                    c16bc.LIZJ();
                                    return;
                                }
                                return;
                            }
                            C16BC c16bc2 = this.LIZLLL;
                            if (c16bc2 == null) {
                                return;
                            }
                            c16bc2.LIZIZ();
                        }
                    }

                    @Override // X.C16M9
                    public final void onDestroy() {
                        if (this.LJ) {
                            C16BC c16bc = this.LIZLLL;
                            if (c16bc != null) {
                                c16bc.LIZJ();
                                return;
                            }
                            return;
                        }
                        C16BC c16bc2 = this.LIZLLL;
                        if (c16bc2 == null) {
                            return;
                        }
                        c16bc2.LIZIZ();
                    }

                    @Override // X.C16M9
                    public final void LJ(InterfaceC1914010znY interfaceC1914010znY) {
                        if (interfaceC1914010znY != null) {
                            this.LIZJ = interfaceC1914010znY;
                        }
                    }

                    @Override // X.C16M9
                    public final void onWindowFocusChanged(boolean z) {
                        C16BC c16bc;
                        if (z && this.LJ && this.LIZIZ && !this.LJFF && (c16bc = this.LIZLLL) != null) {
                            c16bc.LIZJ();
                        }
                    }

                    @Override // X.C16M9
                    public final void LIZ(float f, float f2) {
                        boolean z;
                        InterfaceC1914010znY interfaceC1914010znY;
                        if (f > f2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LJFF = z;
                        if (this.LIZ && (interfaceC1914010znY = this.LIZJ) != null) {
                            interfaceC1914010znY.onShowHeightChange(RangesKt___RangesKt.coerceAtMost(f, f2), f2);
                        }
                    }

                    {
                        InterfaceC1914010znY interfaceC1914010znY;
                        boolean z;
                        Aweme aweme;
                        C1025120cfr c1025120cfr;
                        final FeedItemFragmentVM feedItemFragmentVM;
                        Integer numValueOf;
                        if (videoItemParams == null || (((aweme = videoItemParams.getAweme()) != null && (((numValueOf = Integer.valueOf(aweme.getAwemeType())) != null && ((numValueOf.intValue() == 2 || numValueOf.intValue() == 68) && !PhotosScaleService.INSTANCE.LJIIJ(PhotoScaleScene.POI))) || videoItemParams == null)) || (c1025120cfr = videoItemParams.feedItemFragment) == null || (feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)) == null)) {
                            interfaceC1914010znY = null;
                        } else {
                            interfaceC1914010znY = new InterfaceC1914010znY(videoItemParams, feedItemFragmentVM) { // from class: X.19XX
                                public final FeedItemFragmentVM LIZ;
                                public final VideoItemParams LIZIZ;
                                public final VideoScalingParams LIZJ = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
                                public final C21588719Uc LIZLLL = new C21588719Uc(0.0f, 0.0f, PanelType.POI);

                                {
                                    this.LIZ = feedItemFragmentVM;
                                    this.LIZIZ = videoItemParams;
                                }

                                @Override // X.InterfaceC1914010znY
                                public final void onShowHeightChange(float f, float f2) {
                                    MutableLiveData<VideoScalingParams> mutableLiveData;
                                    if (GeneralVideoScalingSettings.LIZ()) {
                                        C21588719Uc c21588719Uc = this.LIZLLL;
                                        c21588719Uc.LIZ = f;
                                        c21588719Uc.LIZIZ = f2;
                                        c21588719Uc.LIZLLL = C14HE.LJIJ;
                                        VideoItemParams videoItemParams2 = this.LIZIZ;
                                        if (videoItemParams2 != null) {
                                            VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams2, this.LIZLLL);
                                            return;
                                        }
                                        return;
                                    }
                                    VideoScalingParams videoScalingParams = this.LIZJ;
                                    videoScalingParams.LIZ = f;
                                    videoScalingParams.LIZIZ = f2;
                                    videoScalingParams.LIZJ = C14HE.LJIJ;
                                    videoScalingParams.LJFF = false;
                                    videoScalingParams.LJI = true;
                                    videoScalingParams.LIZ(PhotoScaleScene.POI);
                                    FeedItemFragmentVM feedItemFragmentVM2 = this.LIZ;
                                    if (feedItemFragmentVM2 == null || (mutableLiveData = feedItemFragmentVM2.d5) == null) {
                                        return;
                                    }
                                    mutableLiveData.setValue(this.LIZJ);
                                }
                            };
                        }
                        this.LIZJ = interfaceC1914010znY;
                        if (videoItemParams == null && fragmentActivity != null) {
                            Object objTryGetCurVideoItemParams = CommonFeedServiceImpl.LJJJ().tryGetCurVideoItemParams(fragmentActivity);
                            if (objTryGetCurVideoItemParams instanceof VideoItemParams) {
                                videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams;
                            } else {
                                videoItemParams = null;
                            }
                        }
                        C16BC c16bc = new C16BC(videoItemParams);
                        this.LIZLLL = c16bc;
                        if (i <= 75 && this.LIZJ != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LIZ = z;
                        this.LIZIZ = i <= 75;
                        this.LJ = c16bc.LIZ();
                    }
                };
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC2180308Zi getHostResourceService() {
        return new InterfaceC2180308Zi() { // from class: X.12ZX
            @Override // X.InterfaceC2180308Zi
            public final Drawable LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return ContextCompat.getDrawable(C12ZW.LIZ(32, context), R.drawable.__res_0x7f0840bf);
            }

            @Override // X.InterfaceC2180308Zi
            public final Drawable LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return ContextCompat.getDrawable(C12ZW.LIZ(16, context), R.drawable.__res_0x7f0840bf);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C166J getLifeAccountService() {
        return LifeAccountService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C16ID getLifeAdService() {
        return new C16ID() { // from class: X.16IC
            @Override // X.C16ID
            public final C160N LIZ() {
                return new C160N();
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.19Fc] */
            @Override // X.C16ID
            public final C21549719Fc LIZIZ() {
                return new InterfaceC2341191Gdu() { // from class: X.19Fc
                    @Override // X.InterfaceC2341191Gdu
                    public final JSONObject LJ(FragmentActivity activity) {
                        ILiveAdService iLiveAdService;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        ILiveService liveService = TTLiveService.getLiveService();
                        if (liveService != null && (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) != null) {
                            return iLiveAdService.getCurrentRoomInfo(activity);
                        }
                        return null;
                    }

                    @Override // X.InterfaceC2341191Gdu
                    public final String LJFF(long j) {
                        LiveAdItem liveAdItemLJIIJ = LiveAdOuterService.LJIIL().LJIIJ(j);
                        if (liveAdItemLJIIJ != null) {
                            return liveAdItemLJIIJ.getActionExtra();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC2341191Gdu
                    public final void LIZ(long j, String finalLogExtra) {
                        Intrinsics.checkNotNullParameter(finalLogExtra, "finalLogExtra");
                        LiveAdOuterService.LJIIL().LIZ(j, finalLogExtra);
                    }

                    @Override // X.InterfaceC2341191Gdu
                    public final void LIZIZ(String label, JSONObject jSONObject, Object obj) {
                        IRoomState iRoomState;
                        Intrinsics.checkNotNullParameter(label, "label");
                        LiveAdOuterService.LJIIL().LJIIIZ();
                        C19FC c19fc = C19FC.LIZ;
                        if (obj instanceof IRoomState) {
                            iRoomState = (IRoomState) obj;
                        } else {
                            iRoomState = null;
                        }
                        c19fc.LIZIZ(label, iRoomState, jSONObject);
                    }

                    @Override // X.InterfaceC2341191Gdu
                    public final void LIZJ(String label, String refer, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(label, "label");
                        Intrinsics.checkNotNullParameter(refer, "refer");
                        LiveAdOuterService.LJIIL().LJIIIZ();
                        C19FC.LIZ.LIZJ(label, refer, jSONObject);
                    }

                    @Override // X.InterfaceC2341191Gdu
                    public final void LIZLLL(String label, boolean z, Bundle params) {
                        Intrinsics.checkNotNullParameter(label, "label");
                        Intrinsics.checkNotNullParameter(params, "params");
                        LiveAdOuterService.LJIIL().LJIIIZ();
                        C19FC.LIZ.LIZ(label, z, params);
                    }
                };
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1912620zlJ getLifeAlogService() {
        return new InterfaceC1912620zlJ() { // from class: X.0p5D
            @Override // X.InterfaceC1912620zlJ
            public final void LIZ(String str) {
                ALogService.LIZ("GoodsBizCodeUtil", str);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void LJII(String str, String str2) {
                ALogService.LIZLLL(str, str2);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void d(String str, String str2) {
                ALog.d(str, str2);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void e(String str, String str2) {
                ALog.e(str, str2);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void i(String str, String str2) {
                ALog.i(str, str2);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void w(String str, String str2) {
                ALog.w(str, str2);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void e(String str, Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                ALog.e(str, tr);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void w(String str, Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                ALog.w("CollectActionHelper", str, tr);
            }

            @Override // X.InterfaceC1912620zlJ
            public final void e(String str, String str2, Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                ALog.e(str, str2, tr);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1914300zo1 getLifeAsyncLayoutInflaterService() {
        return new InterfaceC1914300zo1() { // from class: X.16Ig
            @Override // X.InterfaceC1914300zo1
            public final C20271314Dk LIZ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return new C20271314Dk(C1180390giI.LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, activity));
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC207655167m getLifeAwemeService() {
        return new InterfaceC207655167m() { // from class: X.167T
            @Override // X.InterfaceC207655167m
            public final Map LJI(String str) {
                return C0YR2.LIZLLL(null, "enter_poi_detail", str);
            }

            @Override // X.InterfaceC207655167m
            public final int LJFF(String str) {
                Aweme awemeLJI = AwemeService.LJIJI().LJI(str);
                if (awemeLJI != null && awemeLJI.isAd()) {
                    return 1;
                }
                return 0;
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[PHI: r2
              0x003f: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:20:0x003c, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC207655167m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1919760zwp LIZJ(java.lang.String r7) {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.LJI(r7)
                    X.0zwp r4 = new X.0zwp
                    r3 = 0
                    if (r5 == 0) goto L3b
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
                    if (r0 == 0) goto L3b
                    java.lang.Long r0 = r0.getCreativeId()
                    if (r0 == 0) goto L3b
                    java.lang.String r2 = r0.toString()
                L1d:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
                    if (r0 == 0) goto L3f
                    java.lang.String r1 = r0.getLogExtra()
                L27:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
                    if (r0 == 0) goto L37
                    java.lang.Long r0 = r0.getGroupId()
                    if (r0 == 0) goto L37
                    java.lang.String r3 = r0.toString()
                L37:
                    r4.<init>(r2, r1, r3)
                    return r4
                L3b:
                    r2 = r3
                    if (r5 == 0) goto L3f
                    goto L1d
                L3f:
                    r1 = r3
                    if (r5 == 0) goto L37
                    goto L27
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C167T.LIZJ(java.lang.String):X.0zwp");
            }

            @Override // X.InterfaceC207655167m
            public final PoiBundle LIZ(PoiBundle poiBundle, Intent intent) {
                String str;
                String str2 = poiBundle.realAwemeId;
                if (str2 != null && C028N.LIZ(str2)) {
                    str = poiBundle.realAwemeId;
                } else {
                    str = poiBundle.awemeid;
                    if (str == null) {
                        str = "";
                    }
                }
                PoiMobUtils.LJ(AwemeService.LJIJI().getAwemeById(str), poiBundle, intent);
                return poiBundle;
            }

            /* JADX WARN: Removed duplicated region for block: B:104:0x0128 A[PHI: r9 r10
              0x0128: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v6 java.lang.String), (r9v6 java.lang.String) binds: [B:80:0x00e8, B:82:0x00ee, B:84:0x00f4] A[DONT_GENERATE, DONT_INLINE]
              0x0128: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String), (r10v5 java.lang.String) binds: [B:80:0x00e8, B:82:0x00ee, B:84:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:107:0x012d A[PHI: r4
              0x012d: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:67:0x00c9, B:65:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[PHI: r9
              0x005a: PHI (r9v16 java.lang.String) = (r9v9 java.lang.String), (r9v17 java.lang.String) binds: [B:23:0x0058, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[PHI: r9
              0x0066: PHI (r9v10 java.lang.String) = (r9v9 java.lang.String), (r9v16 java.lang.String), (r9v16 java.lang.String) binds: [B:23:0x0058, B:25:0x005e, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[PHI: r9 r10
              0x0069: PHI (r9v15 java.lang.String) = (r9v10 java.lang.String), (r9v16 java.lang.String) binds: [B:29:0x0067, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]
              0x0069: PHI (r10v12 java.lang.String) = (r10v7 java.lang.String), (r10v13 java.lang.String) binds: [B:29:0x0067, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00a7 A[PHI: r9 r10
              0x00a7: PHI (r9v11 java.lang.String) = (r9v10 java.lang.String), (r9v15 java.lang.String), (r9v15 java.lang.String), (r9v15 java.lang.String) binds: [B:29:0x0067, B:31:0x006b, B:33:0x006f, B:35:0x0073] A[DONT_GENERATE, DONT_INLINE]
              0x00a7: PHI (r10v8 java.lang.String) = (r10v7 java.lang.String), (r10v12 java.lang.String), (r10v12 java.lang.String), (r10v12 java.lang.String) binds: [B:29:0x0067, B:31:0x006b, B:33:0x006f, B:35:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00ac A[PHI: r4
              0x00ac: PHI (r4v6 java.lang.String) = (r4v4 java.lang.String), (r4v7 java.lang.String) binds: [B:16:0x0048, B:14:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x00db A[PHI: r9
              0x00db: PHI (r9v7 java.lang.String) = (r9v0 java.lang.String), (r9v8 java.lang.String) binds: [B:74:0x00d9, B:72:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x00e7 A[PHI: r9
              0x00e7: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v7 java.lang.String), (r9v7 java.lang.String) binds: [B:74:0x00d9, B:76:0x00df, B:78:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:81:0x00ea A[PHI: r9 r10
              0x00ea: PHI (r9v6 java.lang.String) = (r9v1 java.lang.String), (r9v7 java.lang.String) binds: [B:80:0x00e8, B:78:0x00e5] A[DONT_GENERATE, DONT_INLINE]
              0x00ea: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:80:0x00e8, B:78:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC207655167m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C207654167l LJ(android.content.Intent r16, java.lang.String r17, java.lang.String r18) {
                /*
                    Method dump skipped, instructions count: 316
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C167T.LJ(android.content.Intent, java.lang.String, java.lang.String):X.167l");
            }

            @Override // X.InterfaceC207655167m
            public final void LIZLLL(String str, String str2, PoiBundle poiBundle, Intent intent) {
                Aweme awemeById;
                String bizId;
                String bizId2;
                PoiExtJsonStruct poiExtJsonStruct;
                PoiAnchorInfoExtra poiAnchorInfoExtra;
                PoiExtJsonStruct poiExtJsonStruct2;
                PoiAnchorInfoExtra poiAnchorInfoExtra2;
                PoiExtJsonStruct poiExtJsonStruct3;
                PoiAnchorInfoExtra poiAnchorInfoExtra3;
                String bizId3;
                String bizId4;
                PoiExtJsonStruct poiExtJsonStruct4;
                PoiAnchorInfoExtra poiAnchorInfoExtra4;
                PoiExtJsonStruct poiExtJsonStruct5;
                PoiAnchorInfoExtra poiAnchorInfoExtra5;
                PoiExtJsonStruct poiExtJsonStruct6;
                PoiAnchorInfoExtra poiAnchorInfoExtra6;
                Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String poiId = null;
                if (((C028N.LIZ(str) && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null) || (C028N.LIZ(str2) && (awemeById = AwemeService.LJIJI().getAwemeById(str2)) != null)) && poiBundle.adParams != null) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeById);
                    if (awemeRawAdLIZIZ != null) {
                        HashMap<String, String> adParams = poiBundle.adParams;
                        Intrinsics.checkNotNullExpressionValue(adParams, "adParams");
                        adParams.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                        HashMap<String, String> adParams2 = poiBundle.adParams;
                        Intrinsics.checkNotNullExpressionValue(adParams2, "adParams");
                        adParams2.put("creative_id", awemeRawAdLIZIZ.getCreativeIdStr());
                        HashMap<String, String> adParams3 = poiBundle.adParams;
                        Intrinsics.checkNotNullExpressionValue(adParams3, "adParams");
                        adParams3.put("group_id", C167U.LIZ(awemeById));
                        HashMap<String, String> adParams4 = poiBundle.adParams;
                        Intrinsics.checkNotNullExpressionValue(adParams4, "adParams");
                        adParams4.put("system_origin", String.valueOf(awemeRawAdLIZIZ.getSystemOrigin()));
                        HashMap<String, String> adParams5 = poiBundle.adParams;
                        Intrinsics.checkNotNullExpressionValue(adParams5, "adParams");
                        adParams5.put("is_other_channel", C167U.LIZIZ(awemeById));
                    }
                    if (Intrinsics.areEqual(intent.getStringExtra("is_new_feed_anchor"), "true")) {
                        PoiStruct poiAnchorStructV2 = awemeById.getPoiAnchorStructV2();
                        if (poiAnchorStructV2 != null && (poiExtJsonStruct6 = poiAnchorStructV2.poiJsonStruct) != null && (poiAnchorInfoExtra6 = poiExtJsonStruct6.getPoiAnchorInfoExtra()) != null) {
                            bizId3 = poiAnchorInfoExtra6.getBizId();
                        } else {
                            bizId3 = null;
                        }
                        if (!TextUtils.isEmpty(bizId3)) {
                            HashMap<String, String> map = poiBundle.adParams;
                            Intrinsics.checkNotNull(map);
                            PoiStruct poiAnchorStructV22 = awemeById.getPoiAnchorStructV2();
                            if (poiAnchorStructV22 != null && (poiExtJsonStruct5 = poiAnchorStructV22.poiJsonStruct) != null && (poiAnchorInfoExtra5 = poiExtJsonStruct5.getPoiAnchorInfoExtra()) != null) {
                                bizId4 = poiAnchorInfoExtra5.getBizId();
                            } else {
                                bizId4 = null;
                            }
                            map.put("groupon_id", bizId4);
                            PoiStruct poiAnchorStructV23 = awemeById.getPoiAnchorStructV2();
                            if (poiAnchorStructV23 != null && (poiExtJsonStruct4 = poiAnchorStructV23.poiJsonStruct) != null && (poiAnchorInfoExtra4 = poiExtJsonStruct4.getPoiAnchorInfoExtra()) != null) {
                                poiId = poiAnchorInfoExtra4.getPoiId();
                            }
                            map.put("poi_id", poiId);
                            return;
                        }
                        return;
                    }
                    PoiStruct poiStruct = awemeById.getPoiStruct();
                    if (poiStruct != null && (poiExtJsonStruct3 = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra3 = poiExtJsonStruct3.getPoiAnchorInfoExtra()) != null) {
                        bizId = poiAnchorInfoExtra3.getBizId();
                    } else {
                        bizId = null;
                    }
                    if (TextUtils.isEmpty(bizId)) {
                        return;
                    }
                    HashMap<String, String> adParams6 = poiBundle.adParams;
                    Intrinsics.checkNotNullExpressionValue(adParams6, "adParams");
                    PoiStruct poiStruct2 = awemeById.getPoiStruct();
                    if (poiStruct2 != null && (poiExtJsonStruct2 = poiStruct2.poiJsonStruct) != null && (poiAnchorInfoExtra2 = poiExtJsonStruct2.getPoiAnchorInfoExtra()) != null) {
                        bizId2 = poiAnchorInfoExtra2.getBizId();
                    } else {
                        bizId2 = null;
                    }
                    adParams6.put("groupon_id", bizId2);
                    HashMap<String, String> adParams7 = poiBundle.adParams;
                    Intrinsics.checkNotNullExpressionValue(adParams7, "adParams");
                    PoiStruct poiStruct3 = awemeById.getPoiStruct();
                    if (poiStruct3 != null && (poiExtJsonStruct = poiStruct3.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null) {
                        poiId = poiAnchorInfoExtra.getPoiId();
                    }
                    adParams7.put("poi_id", poiId);
                }
            }

            @Override // X.InterfaceC207655167m
            public final String LIZIZ(String str, String str2, String str3, String str4, Map map) {
                Aweme awemeById;
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null) {
                    awemeById = iAwemeServiceLJIJI.getAwemeById(str);
                } else {
                    awemeById = null;
                }
                PoiMobUtils.LIZ.getClass();
                return PoiMobUtils.LJIIL(awemeById, str2, str3, str4, map);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1015660cQb getLifeBtmService() {
        return LifeBtmService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1898720zOt getLifeBulletBroadcastService() {
        return C1898700zOr.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC207658167p getLifeCityService() {
        return C20549615Ml.a;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1918030zu2 getLifeCollectService() {
        return new InterfaceC1918030zu2() { // from class: X.1635
            @Override // X.InterfaceC1918030zu2
            public final void LJIJJ() {
            }

            @Override // X.InterfaceC1019070cW6
            public final List<String> LJI() {
                return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.COLLECT_SERVICE.getValues());
            }

            @Override // X.InterfaceC1918030zu2
            public final void LJIIIZ() {
                EventBusWrapper.post(new C1341480ku7());
            }

            @Override // X.InterfaceC1918030zu2
            public final void LJJJJ(String poiId, int i) {
                Intrinsics.checkNotNullParameter(poiId, "poiId");
                C522260KTl.LIZ(i, poiId);
            }

            @Override // X.InterfaceC1918030zu2
            public final void LJJII(boolean z, C20745915zy params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (z) {
                    PoiMobServiceImpl.LJJIJIL().LJJ(params);
                } else {
                    PoiMobServiceImpl.LJJIJIL().LJJIIJZLJL(params);
                }
            }

            @Override // X.InterfaceC1918030zu2
            public final void LJJIJ(int i, String str, boolean z) {
                C20744015zf c20744015zf = new C20744015zf(z ? 1 : 0, str, 5);
                c20744015zf.LIZLLL = i;
                C207611165u.LIZ(c20744015zf);
            }

            @Override // X.InterfaceC1918030zu2
            public final void LJJIIJ(ConcurrentHashMap<String, Object> concurrentHashMap, boolean z, String str) {
                if (concurrentHashMap != null) {
                    concurrentHashMap.put("collect_guide_new", Boolean.valueOf(z));
                    if (str == null) {
                        str = "";
                    }
                    concurrentHashMap.put("guide_schema", str);
                }
            }

            @Override // X.InterfaceC1918030zu2
            public final String LJJJJJ(String favoriteRouter, String str, List mobParam, Map map) {
                String string;
                Intrinsics.checkNotNullParameter(mobParam, "mobParam");
                Intrinsics.checkNotNullParameter(favoriteRouter, "favoriteRouter");
                if (C207531162s.LIZJ(map) && (string = PublishEventKt.getString(map, "guide_schema")) != null) {
                    List<String> list = C028M.LIZ;
                    return C028Y.LIZIZ(C028M.LIZIZ(string, "source_btm_token", str), mobParam);
                }
                return C028Y.LIZ(favoriteRouter, mobParam);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1913310zmQ getLifeDebugService() {
        return new InterfaceC1913310zmQ() { // from class: X.16IE
            @Override // X.InterfaceC1913310zmQ
            public final void LIZ() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJ() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJFF() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJI() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJII() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIIL() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIILIIL() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1913310zmQ
            public final void LJIILLIIL() {
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1915280zpb getLifeDeviceService() {
        return new InterfaceC1915280zpb() { // from class: X.16Pg
            @Override // X.InterfaceC1915280zpb
            public final boolean LIZIZ() {
                return IPadCommonServiceDelegate.INSTANCE.LIZIZ();
            }

            @Override // X.InterfaceC1915280zpb
            public final boolean isFoldDevice() {
                return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
            }

            @Override // X.InterfaceC1915280zpb
            public final boolean isPad() {
                return IPadCommonServiceDelegate.INSTANCE.isPad();
            }

            @Override // X.InterfaceC1915280zpb
            public final int LIZ() {
                return IECSplitService.LIZ.getInstance().LIZ();
            }

            @Override // X.InterfaceC1915280zpb
            public final boolean LJIL() {
                IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                DuxWindowAdaptManager.INSTANCE.getClass();
                return iPadMultiScreenDelegate.LIZLLL(DuxWindowAdaptManager.LJI(null).LIZJ, DuxWindowAdaptManager.LJI(null).LIZLLL);
            }

            @Override // X.InterfaceC1915280zpb
            public final int LJJ(Activity activity) {
                return C14HE.LJIIZILJ(activity);
            }

            @Override // X.InterfaceC1915280zpb
            public final int LJIJJLI(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return AdaptationScreenUtils.LIZ(activity);
            }

            @Override // X.InterfaceC1915280zpb
            public final boolean LJIJJ(FragmentActivity activity, Function0 getContentFragment) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(getContentFragment, "getContentFragment");
                return IPadMultiScreenDelegate.INSTANCE.LJJIJ(activity, "local_life_poi_detail", 0, getContentFragment);
            }

            @Override // X.InterfaceC1915280zpb
            public final boolean LIZJ(FragmentActivity activity, boolean z, String str, Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return IPadMultiScreenDelegate.INSTANCE.LIZJ(activity, z, str, function0);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public AnonymousClass0968 getLifeEventService() {
        return new AnonymousClass0968() { // from class: X.16Fz
            @Override // X.AnonymousClass0968
            public final void LIZ(InterfaceC20787516Fy listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                CopyOnWriteArraySet<InterfaceC20787516Fy> copyOnWriteArraySet = C16G0.LIZ;
                copyOnWriteArraySet.remove(listener);
                if (copyOnWriteArraySet.isEmpty()) {
                    synchronized (C20787416Fx.class) {
                        if (copyOnWriteArraySet.isEmpty()) {
                            C20787416Fx c20787416Fx = C20787416Fx.LIZ;
                            c20787416Fx.getClass();
                            EventBusWrapper.unregister(c20787416Fx);
                        }
                    }
                }
            }

            @Override // X.AnonymousClass0968
            public final void LIZIZ(InterfaceC20787516Fy listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                CopyOnWriteArraySet<InterfaceC20787516Fy> copyOnWriteArraySet = C16G0.LIZ;
                if (copyOnWriteArraySet.isEmpty()) {
                    synchronized (C20787416Fx.class) {
                        if (copyOnWriteArraySet.isEmpty()) {
                            C20787416Fx c20787416Fx = C20787416Fx.LIZ;
                            c20787416Fx.getClass();
                            EventBusWrapper.register(c20787416Fx);
                        }
                        copyOnWriteArraySet.add(listener);
                    }
                    return;
                }
                copyOnWriteArraySet.add(listener);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1494020os9 getLifeExperimentService() {
        return C1534280pv5.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1534470pvO getLifeFileService() {
        return new InterfaceC1534470pvO() { // from class: X.1DQg
            @Override // X.InterfaceC1534470pvO
            public final boolean LIZ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return C0HQ8.LJIILL(string);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1915550zq2 getLifeFontScaleService() {
        return new InterfaceC1915550zq2() { // from class: X.16RZ
            @Override // X.InterfaceC1915550zq2
            public final float getCurrentFontScale() {
                return LargeFontModeService.LIZ().getCurrentFontScale();
            }

            @Override // X.InterfaceC1915550zq2
            public final float LIZJ() {
                float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
                if (currentFontScale >= 1.15f) {
                    return 1.15f;
                }
                return currentFontScale;
            }

            @Override // X.InterfaceC1915550zq2
            public final void LIZIZ(LynxInitConfig lynxInitConfig) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(lynxInitConfig, "lynxInitConfig");
                if (AnonymousClass0979.LIZ()) {
                    lynxInitConfig.setFontScaleEnable(Boolean.TRUE);
                    float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
                    if (fontScale >= 1.15f) {
                        fValueOf = Float.valueOf(1.15f);
                    } else {
                        fValueOf = Float.valueOf(fontScale);
                    }
                    lynxInitConfig.setFontScale(fValueOf);
                }
            }

            @Override // X.InterfaceC1915550zq2
            public final Float LIZ(CubeConfig cubeConfig) {
                C785590Ul0 c785590Ul0;
                List<String> listLIZ;
                Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
                if (!AnonymousClass0979.LIZ() || (c785590Ul0 = (C785590Ul0) AdapteBigFontsettings.LIZ.getValue()) == null || (listLIZ = c785590Ul0.LIZ()) == null || !listLIZ.contains(cubeConfig.getScene()) || Intrinsics.areEqual(cubeConfig.getLynxInitConfig().getFontScaleEnable(), Boolean.FALSE)) {
                    return null;
                }
                float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
                if (currentFontScale >= 1.15f) {
                    return Float.valueOf(1.15f);
                }
                return Float.valueOf(currentFontScale);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1917380zsz getLifeFpsService() {
        return new InterfaceC1917380zsz() { // from class: X.0zsf
            @Override // X.InterfaceC1917380zsz
            public final void LIZJ() {
                C1916860zs9.LIZ();
            }

            @Override // X.InterfaceC1917380zsz
            public final void LIZLLL() {
                C1916860zs9.LIZIZ();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0zse] */
            @Override // X.InterfaceC1917380zsz
            public final C1917170zse LIZ(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return new InterfaceC1916920zsF(scene) { // from class: X.0zse
                    public final FpsMonitor LIZ;

                    @Override // X.InterfaceC1916920zsF
                    public final void start() {
                        this.LIZ.start();
                    }

                    @Override // X.InterfaceC1916920zsF
                    public final void stop() {
                        this.LIZ.stop();
                    }

                    @Override // X.InterfaceC1916920zsF
                    public final void LLI(Window window) {
                        this.LIZ.LLI(window);
                    }

                    {
                        this.LIZ = FpsMonitorFactory.Companion.create(scene);
                    }

                    @Override // X.InterfaceC1916920zsF
                    public final void LIZ(Object obj, String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        this.LIZ.LIZ(obj, key);
                    }
                };
            }

            @Override // X.InterfaceC1917380zsz
            public final boolean LIZIZ(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return C3243017m.LIZ(scene);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1533830puM getLifeGeckoxService() {
        return new InterfaceC1533830puM() { // from class: X.0pql
            @Override // X.InterfaceC1533830puM
            public final String LIZJ() {
                String strLIZ = C1532150pre.LJ.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                return strLIZ;
            }

            @Override // X.InterfaceC1533830puM
            public final boolean LJI() {
                return GeckoUtils.checkExist(C1532150pre.LJ.LIZ(), "live_local_life_shelf_components");
            }

            @Override // X.InterfaceC1533830puM
            public final C1531610pqm LJ() {
                boolean z;
                Forest forestLIZ = C1528750pmA.LIZ.LIZ();
                if (C1275410jBY.LIZ == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new C1531610pqm(forestLIZ, z);
            }

            @Override // X.InterfaceC1533830puM
            public final long LIZ(String str) {
                C1532150pre c1532150pre = C1532150pre.LJ;
                c1532150pre.getClass();
                Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), str);
                if (latestChannelVersion != null) {
                    return latestChannelVersion.longValue();
                }
                return -1L;
            }

            @Override // X.InterfaceC1533830puM
            public final GeckoModel LJII(Uri uri) {
                String path;
                Intrinsics.checkNotNullParameter(uri, "uri");
                String queryParameter = uri.getQueryParameter("surl");
                if (queryParameter == null || (path = Uri.parse(queryParameter).getPath()) == null) {
                    return null;
                }
                return UriParser.INSTANCE.parseChannelBundleByPrefix(queryParameter, GeckoXAdapter.Companion.getPrefixAsGeckoCDN(path));
            }

            @Override // X.InterfaceC1533830puM
            public final String LJIIIIZZ(String ak) {
                GlobalConfigSettings.ResourceMeta resourceMeta;
                GlobalConfigSettings.CurrentLevelConfig config;
                Map<String, String> prefix2AccessKey;
                Intrinsics.checkNotNullParameter(ak, "ak");
                GlobalConfigSettings globalSettings = GeckoGlobalManager.inst().getGlobalSettings();
                if (globalSettings != null && (resourceMeta = globalSettings.getResourceMeta()) != null && (config = resourceMeta.getConfig()) != null && (prefix2AccessKey = config.getPrefix2AccessKey()) != null) {
                    return prefix2AccessKey.get(ak);
                }
                return null;
            }

            @Override // X.InterfaceC1533830puM
            public final void LJFF(String accessKey, String channel) {
                Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                Intrinsics.checkNotNullParameter(channel, "channel");
                IESGurdKit.LIZ(accessKey, channel);
            }

            @Override // X.InterfaceC1533830puM
            public final String LIZIZ(String accessKey, String channel) {
                Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                Intrinsics.checkNotNullParameter(channel, "channel");
                C1532150pre.LJ.getClass();
                return GeckoUtils.getChannelPath("offlineX", accessKey, channel);
            }

            @Override // X.InterfaceC1533830puM
            public final long LIZLLL(String accessKey, String channel) {
                Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                Intrinsics.checkNotNullParameter(channel, "channel");
                C1532150pre.LJ.getClass();
                Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", accessKey, channel);
                if (latestChannelVersion != null) {
                    return latestChannelVersion.longValue();
                }
                return -1L;
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1559560qZr getLifeHostAppInfoService() {
        return new InterfaceC1559560qZr() { // from class: X.0IET
            @Override // X.InterfaceC1559560qZr
            public final void LIZ() {
            }

            @Override // X.InterfaceC1559560qZr
            public final Observable<Boolean> getAppEnterBackgroundOb() {
                return AppMonitor.INSTANCE.getAppEnterBackgroundOb();
            }

            @Override // X.InterfaceC1559560qZr
            public final int getAppId() {
                return AppContextManager.INSTANCE.getAppId();
            }

            @Override // X.InterfaceC1559560qZr
            public final Context getApplicationContext() {
                return AppContextManager.INSTANCE.getApplicationContext();
            }

            @Override // X.InterfaceC1559560qZr
            public final String getBussinessVersionName() {
                return AppContextManager.INSTANCE.getBussinessVersionName();
            }

            @Override // X.InterfaceC1559560qZr
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // X.InterfaceC1559560qZr
            public final Activity getCurrentActivity() {
                return AppMonitor.INSTANCE.getCurrentActivity();
            }

            @Override // X.InterfaceC1559560qZr
            public final String getInstallId() {
                return TeaAgent.getInstallId();
            }

            @Override // X.InterfaceC1559560qZr
            public final long getUpdateVersionCode() {
                return AppContextManager.INSTANCE.getUpdateVersionCode();
            }

            @Override // X.InterfaceC1559560qZr
            public final List<Activity> getActivityStack() {
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                return ArraysKt___ArraysKt.toList(activityStack);
            }

            @Override // X.InterfaceC1559560qZr
            public final String getColdLaunchTime() {
                return String.valueOf(C997103oM.LIZ.LJIIIIZZ);
            }

            @Override // X.InterfaceC1559560qZr
            public final String getDeviceId() {
                String serverDeviceId = TeaAgent.getServerDeviceId();
                Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                return serverDeviceId;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1559560qZr
            public final String getAppName() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "douyin";
                }
                return (String) callScope.getCallResult().value;
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C15MI getLifeLocationService() {
        return C15M1.a;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC207656167n getLifeLogPbService() {
        return new InterfaceC207656167n() { // from class: X.0eP7
            @Override // X.InterfaceC207656167n
            public final boolean LIZ(String str) {
                return C16EO.LJJJJIZL(str);
            }

            @Override // X.InterfaceC207656167n
            public final String LIZIZ(String str) {
                String strLIZIZ = C1972707hK.LIZ.LIZIZ(str);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAwemeLogPb(...)");
                return strLIZIZ;
            }

            @Override // X.InterfaceC207656167n
            public final JSONObject LIZJ(Map<String, String> map) throws JSONException {
                JSONObject jSONObjectLJJJJLL = C16EO.LJJJJLL(map);
                Intrinsics.checkNotNullExpressionValue(jSONObjectLJJJJLL, "transformParams(...)");
                return jSONObjectLJJJJLL;
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC2329271Fzm getLifeLynxService() {
        return new InterfaceC2329271Fzm() { // from class: X.1Fzl
            @Override // X.InterfaceC2329271Fzm
            public final void LIZIZ(ContextProviderFactory factory) {
                Intrinsics.checkNotNullParameter(factory, "factory");
            }

            @Override // X.InterfaceC2329271Fzm
            public final List<Behavior> getBehaviorList() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC2329271Fzm
            public final boolean LIZ() {
                return LynxServiceImpl.LIZLLL().LIZ();
            }

            @Override // X.InterfaceC2329271Fzm
            public final ILynxKitService LJFF() {
                AnnieX.INSTANCE.getClass();
                if (AnnieX.LIZLLL()) {
                    return null;
                }
                return (ILynxKitService) ServiceManager.get().getServiceForReal(ILynxKitService.class);
            }

            @Override // X.InterfaceC2329271Fzm
            public final List<AbstractC1559250qZM> LIZJ(ContextProviderFactory contextProviderFactory) {
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                return BulletService.createIBulletServicebyMonsterPlugin(false).getDefaultBehaviorWrapper(contextProviderFactory);
            }

            @Override // X.InterfaceC2329271Fzm
            public final C1526580pif LIZLLL(CubeConfig cubeConfig, C1526580pif lynxKitInitParams) {
                Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
                Intrinsics.checkNotNullParameter(lynxKitInitParams, "lynxKitInitParams");
                String groupName = cubeConfig.getLynxInitConfig().getGroupName();
                if (groupName != null) {
                    lynxKitInitParams.LIZJ(groupName, cubeConfig.getLynxInitConfig().getShareGroup(), cubeConfig.getLynxInitConfig().getEnableCanvas(), cubeConfig.getLynxInitConfig().getJsPaths(), cubeConfig.getLynxInitConfig().getEnableDynamicV8(), cubeConfig.getLynxInitConfig().getEnableCanvasOptimize(), Boolean.valueOf(cubeConfig.getLynxInitConfig().getEnableJsGroupThread()));
                }
                return lynxKitInitParams;
            }

            @Override // X.InterfaceC2329271Fzm
            public final void LJ(Application application, final Function1<? super Throwable, Unit> onFailed, final Function0<Unit> onSuccess) {
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                LynxServiceImpl.LIZLLL().LIZIZ(application, new ILynxService.OnLynxInitialized() { // from class: X.0ODm
                    @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                    public final void onSuccess() {
                        onSuccess.invoke();
                    }

                    @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                    public final void onFailed(Throwable th) {
                        onFailed.invoke(th);
                    }
                });
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1909220zfp getLifeMiniAppService() {
        return new InterfaceC1909220zfp() { // from class: X.16IB
            @Override // X.InterfaceC1909220zfp
            public final void preloadMiniApp(ArrayList<String> schemaList) {
                Intrinsics.checkNotNullParameter(schemaList, "schemaList");
                MiniAppServiceProxy.inst().getService().preloadMiniApp(schemaList);
            }

            @Override // X.InterfaceC1909220zfp
            public final String LIZ(String url, Map<String, String> bdpLogParams) {
                String schema;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(bdpLogParams, "bdpLogParams");
                SchemaInfo.Builder builder = new SchemaInfo.Builder(url);
                for (Map.Entry<String, String> entry : bdpLogParams.entrySet()) {
                    builder.bdpLogField(entry.getKey(), entry.getValue());
                }
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    return schema;
                }
                return url;
            }

            @Override // X.InterfaceC1909220zfp
            public final String LIZLLL(PoiBundle poiBundle, String url, String str) throws JSONException {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(url);
                if (schemaInfo == null) {
                    return null;
                }
                JSONObject bdpLog = schemaInfo.getBdpLog();
                if (bdpLog != null) {
                    bdpLog.put("enter_from_merge", poiBundle.from);
                    bdpLog.put("enter_position", "auto_detail");
                    bdpLog.put("entrance_form", "poi_detail");
                    bdpLog.put("product_id", poiBundle.grouponProductId);
                    bdpLog.put("service_type", poiBundle.serviceType);
                    bdpLog.put("poi_enter_page", poiBundle.from);
                    bdpLog.put("poi_enter_method", poiBundle.clickMethod);
                    bdpLog.put("page_poi_id", poiBundle.poiId);
                    bdpLog.put("detail_enter_page", "poi_page");
                    bdpLog.put("detail_enter_method", "auto_mv");
                    if (str == null) {
                        str = "";
                    }
                    bdpLog.put("supplier_id", str);
                }
                return schemaInfo.toSchema();
            }

            @Override // X.InterfaceC1909220zfp
            public final void LIZIZ(Context context, String schema, String str, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                C0YT7.LIZ(context, schema, str, new ExtraParams(), map);
            }

            @Override // X.InterfaceC1909220zfp
            public final boolean LIZJ(Context context, String schema, final Function0<Unit> function0, final Function0<Unit> function02) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return MiniAppServiceProxy.inst().getService().openMiniApp(context, schema, new ExtraParams(), new AbsBdpAppStatusListener() { // from class: X.0Usk
                    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onAppExit(int i) {
                        Function0<Unit> function03 = function0;
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                        Function0<Unit> function03;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.onLaunchFinish(i, msg, bundle);
                        if (i != 0 && (function03 = function02) != null) {
                            function03.invoke();
                        }
                    }
                });
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C16MH getLifeNearbyService() {
        return LifeNearbyService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1908420zeX getLifeNetworkService() {
        return new InterfaceC1908420zeX() { // from class: X.16MU
            @Override // X.InterfaceC1908420zeX
            public final String LIZIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1908420zeX
            public final void LJII(Object obj) {
                C440801gp.LIZIZ.LIZ(obj);
            }

            @Override // X.InterfaceC1908420zeX
            public final Map<String, String> LJIIJJI(Uri uri) {
                return C16MT.LIZIZ(uri);
            }

            @Override // X.InterfaceC1908420zeX
            public final Map<String, String> LJI(Map<String, String> queryParams) {
                Intrinsics.checkNotNullParameter(queryParams, "queryParams");
                return C16MT.LIZJ(new C20947082k(queryParams));
            }

            @Override // X.InterfaceC1908420zeX
            public final String LJIILJJIL(Bundle bundle) {
                C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
                if (bundle != null) {
                    return bundle.getString("prefetch_request_data_key");
                }
                return null;
            }

            @Override // X.InterfaceC1908420zeX
            public final <T> T LIZLLL(Bundle bundle) {
                String string;
                C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
                if (bundle != null && (string = bundle.getString("prefetch_request_data_key", "")) != null) {
                    return (T) PrefetchManager.LIZJ(string);
                }
                return null;
            }

            @Override // X.InterfaceC1908420zeX
            public final Map<String, String> LJIIIZ(Map<String, String> map) {
                Map<String, String> mapLIZIZ = PoiUserGrowthServiceImpl.LIZJ().LIZIZ(TraceBizTag.POI_DETAIL, map);
                if (mapLIZIZ == null) {
                    return new LinkedHashMap();
                }
                return mapLIZIZ;
            }

            @Override // X.InterfaceC1908420zeX
            public final <T> T LJIILIIL(Map<String, String> map) {
                String str;
                C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
                if (map != null) {
                    str = (String) ((LinkedHashMap) map).get("prefetch_request_data_key");
                } else {
                    str = null;
                }
                return (T) PrefetchManager.LIZJ(str);
            }

            @Override // X.InterfaceC1908420zeX
            public final Integer LJFF(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (throwable instanceof ApiException) {
                    return Integer.valueOf(((ApiException) throwable).getErrorCode());
                }
                if (throwable instanceof CronetIOException) {
                    return Integer.valueOf(((CronetIOException) throwable).getStatusCode());
                }
                if (throwable instanceof HttpResponseException) {
                    return Integer.valueOf(((HttpResponseException) throwable).getStatusCode());
                }
                return null;
            }

            @Override // X.InterfaceC1908420zeX
            public final Object LJIIJ(Object obj, Bundle bundle) {
                C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
                return PrefetchManager.LIZIZ(bundle, new ALambdaS870S0100000_39(obj, (Object) 440)).LIZIZ;
            }

            @Override // X.InterfaceC1908420zeX
            public final Map<String, String> LJIIL(String str, Map<String, String> map) {
                PoiBundle poiBundle = new PoiBundle();
                poiBundle.bizCode = str;
                poiBundle.requestHeaderParamsMap = map;
                return C16MT.LIZ(poiBundle);
            }

            @Override // X.InterfaceC1908420zeX
            public final <T> T create(String baseUrl, Class<T> clazz) {
                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                return (T) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl).build().create(clazz);
            }

            @Override // X.InterfaceC1908420zeX
            public final Object LIZJ(Class clazz, String baseUrl, List interceptors) {
                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(interceptors, "interceptors");
                return RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl).addInterceptors(interceptors).build().create(clazz);
            }

            @Override // X.InterfaceC1908420zeX
            public final void LJ(final String resName, String url, final Function1<? super String, Unit> callback) {
                Intrinsics.checkNotNullParameter(resName, "resName");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(callback, "callback");
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(url);
                absDownloadTaskWith.autoDeleteAfterFailed(true);
                absDownloadTaskWith.name(resName);
                absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0Gio
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        String savePath;
                        super.onSuccessed(downloadInfo);
                        Function1<String, Unit> function1 = callback;
                        if (downloadInfo != null) {
                            savePath = downloadInfo.getSavePath();
                        } else {
                            savePath = null;
                        }
                        String path = new File(savePath, resName).getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                        function1.invoke(path);
                    }
                });
                absDownloadTaskWith.download();
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
            @Override // X.InterfaceC1908420zeX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final <T> T LJIIIIZZ(java.lang.String r5, boolean r6, java.lang.Class<T> r7, java.util.List<? extends com.bytedance.retrofit2.intercept.Interceptor> r8, java.lang.String r9, com.bytedance.retrofit2.Converter.Factory r10, java.lang.String r11) {
                /*
                    r4 = this;
                    java.lang.String r0 = "baseUrl"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "clazz"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "interceptors"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "scene"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    if (r11 == 0) goto L29
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.1Fo0> r1 = X.C1903480zWZ.LIZ
                    monitor-enter(r1)
                    java.lang.Object r0 = r1.get(r11)     // Catch: java.lang.Throwable -> L23
                    X.1Fo0 r0 = (X.InterfaceC2321971Fo0) r0     // Catch: java.lang.Throwable -> L23
                    r1.remove(r11)     // Catch: java.lang.Throwable -> L23
                    goto L26
                L23:
                    r0 = move-exception
                    monitor-exit(r1)
                    throw r0
                L26:
                    monitor-exit(r1)
                    if (r0 != 0) goto L2e
                L29:
                    X.0zWr r0 = new X.0zWr
                    r0.<init>(r9)
                L2e:
                    X.0zep r3 = com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager.LIZ(r5, r6, r0)
                    java.util.Iterator r2 = r8.iterator()
                L36:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L48
                    java.lang.Object r1 = r2.next()
                    com.bytedance.retrofit2.intercept.Interceptor r1 = (com.bytedance.retrofit2.intercept.Interceptor) r1
                    com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r3.LIZ
                    r0.addInterceptor(r1)
                    goto L36
                L48:
                    if (r10 == 0) goto L53
                    io.reactivex.functions.Consumer r0 = io.reactivex.plugins.RxJavaPlugins.LIZIZ()
                    com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r3.LIZ
                    r0.addConverterFactory(r10)
                L53:
                    com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r3.LIZ
                    com.bytedance.ies.ugc.aweme.network.IRetrofit r1 = r0.build()
                    java.lang.String r0 = "build(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.lang.Object r0 = r1.create(r7)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16MU.LJIIIIZZ(java.lang.String, boolean, java.lang.Class, java.util.List, java.lang.String, com.bytedance.retrofit2.Converter$Factory, java.lang.String):java.lang.Object");
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1493690orc getLifePhotoService() {
        return new InterfaceC1493690orc() { // from class: X.0orb
            @Override // X.InterfaceC1019070cW6
            public final List<String> LJI() {
                return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.ALBUM_SERVICE.getValues());
            }

            @Override // X.InterfaceC1493690orc
            public final void LJJJJJL(Context context, String paramsStr) {
                String str;
                boolean zBooleanValue;
                int i;
                List<String> urlList;
                String str2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(paramsStr, "paramsStr");
                PhotoPreviewModel photoPreviewModel = (PhotoPreviewModel) C02A8.LIZ(paramsStr, PhotoPreviewModel.class);
                PhotoPreviewData data = photoPreviewModel.getData();
                if (data != null) {
                    int defaultIndex = photoPreviewModel.getDefaultIndex();
                    boolean zBooleanValue2 = false;
                    if (defaultIndex < 0 || defaultIndex >= data.getPhotos().size()) {
                        defaultIndex = 0;
                    }
                    List<PoiPreviewPhotoModel> photos = data.getPhotos();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(photos, 10));
                    Iterator<T> it = photos.iterator();
                    while (true) {
                        str = "";
                        if (!it.hasNext()) {
                            break;
                        }
                        PoiPreviewPhotoModel poiPreviewPhotoModel = (PoiPreviewPhotoModel) it.next();
                        if (poiPreviewPhotoModel.getMeidaType() == 1) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        UrlModel url = poiPreviewPhotoModel.getUrl();
                        if (url != null && (urlList = url.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                            str = str2;
                        }
                        arrayList.add(new C207595165e(i, 0L, str, 0, 0, null, null, null, 508));
                    }
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    C16GV c16gv = new C16GV(context, null, 0);
                    String uniqueId = photoPreviewModel.getUniqueId();
                    Boolean useDefaultBounce = photoPreviewModel.getUseDefaultBounce();
                    if (useDefaultBounce != null) {
                        zBooleanValue = useDefaultBounce.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(mutableList, null, null, null, zBooleanValue, uniqueId, null, null, 1662), false, R.drawable.__res_0x7f084d2d, null, null);
                    String traceSessionId = photoPreviewModel.getTraceSessionId();
                    if (traceSessionId != null) {
                        str = traceSessionId;
                    }
                    poiPreviewDialog.setSessionId(str);
                    Boolean useDefaultBounce2 = photoPreviewModel.getUseDefaultBounce();
                    if (useDefaultBounce2 != null) {
                        zBooleanValue2 = useDefaultBounce2.booleanValue();
                    }
                    poiPreviewDialog.setEnableEnterAlbumPage(zBooleanValue2);
                    Intrinsics.checkNotNull(photoPreviewModel);
                    c16gv.LIZJ(photoPreviewModel, poiPreviewDialog);
                    poiPreviewDialog.addIndicatorView(c16gv);
                    poiPreviewDialog.show(defaultIndex);
                    return;
                }
                throw new IllegalArgumentException("数据错误");
            }

            @Override // X.InterfaceC1493690orc
            public final void LJIL(Context context, List<String> titleList, List<String> imageUrlList, boolean z, boolean z2, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(titleList, "titleList");
                Intrinsics.checkNotNullParameter(imageUrlList, "imageUrlList");
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = imageUrlList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C207595165e(0, 0L, it.next(), 0, 0, null, null, null, 508));
                }
                PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(arrayList, null, null, null, false, null, null, null, 2046), true, R.drawable.__res_0x7f084d2d, null, null);
                C0L25 c0l25 = new C0L25(context);
                c0l25.LIZIZ(arrayList.size(), i, null, z, titleList);
                poiPreviewDialog.addIndicatorView(c0l25);
                poiPreviewDialog.setInfinityLoop(z2);
                poiPreviewDialog.show(i);
            }

            @Override // X.InterfaceC1493690orc
            public final void LJII(String str, HashMap extraDataMap, int i, HashMap trackParams, AlbumPageInfo albumPageInfo, String str2, int i2, String str3, String str4, SimpleDraweeView anchorView) {
                com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo albumPageInfo2;
                Intrinsics.checkNotNullParameter(extraDataMap, "extraDataMap");
                Intrinsics.checkNotNullParameter(trackParams, "trackParams");
                Intrinsics.checkNotNullParameter(albumPageInfo, "albumPageInfo");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                try {
                    Object objLIZ = C02A8.LIZ(C02A8.LIZJ(albumPageInfo), com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo.class);
                    Intrinsics.checkNotNull(objLIZ);
                    albumPageInfo2 = (com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo) objLIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.hos.pho.lif59", "tra3albpagi", "java/lang/Exception", ProfileManager.VERSION);
                    albumPageInfo2 = new com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo("", "", 100, null, null, Boolean.TRUE, 1);
                }
                C16GY.LIZIZ(currentActivity, 1, new C20787716Ga(str, null, null, extraDataMap, null, i2, false, null, null, false, trackParams, 1, false, i, albumPageInfo2, str2, null, null, str4, str3, null, null, null, false, false, false, false, null, null, false, false, false, -1693778, 1), anchorView, null);
            }

            @Override // X.InterfaceC1493690orc
            public final void LJJI(Context context, List<String> images, List<String> titleList, int i, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, Boolean bool, Boolean bool2) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(images, "images");
                Intrinsics.checkNotNullParameter(titleList, "titleList");
                C1492300opN.LIZIZ(context, new GalleryPreviewParams(C1492300opN.LIZ(images), titleList, null, z, z2, z4, i, z3, null, str, null, null, str2, bool, bool2, null, null, null, 232708, null));
                ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIIJ();
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[PHI: r4
              0x004c: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:14:0x004a, B:12:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[PHI: r4
              0x0054: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:14:0x004a, B:16:0x004e, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[PHI: r3 r4
              0x0058: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:20:0x0056, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]
              0x0058: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:20:0x0056, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
            @Override // X.InterfaceC1493690orc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIII(android.view.View r48, com.ss.android.ugc.aweme.poi.model.PoiBundle r49, java.lang.String r50, int r51, int r52, boolean r53, java.util.HashMap<java.lang.String, java.lang.String> r54, boolean r55, java.lang.String r56, java.lang.String r57, boolean r58, boolean r59, boolean r60, boolean r61, java.lang.String r62, java.util.List<com.ss.android.ugc.aweme.poi.model.AlbumTabListModel> r63, java.lang.Boolean r64, java.lang.Boolean r65, java.lang.Boolean r66) {
                /*
                    Method dump skipped, instructions count: 230
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1493680orb.LJJIII(android.view.View, com.ss.android.ugc.aweme.poi.model.PoiBundle, java.lang.String, int, int, boolean, java.util.HashMap, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, java.util.List, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean):void");
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C15MQ getLifePoiBottomBarService() {
        return new C15MQ() { // from class: X.15MF
            @Override // X.C15MQ
            public final void LIZ() {
                C19843212df.LIZIZ = true;
            }

            @Override // X.C15MQ
            public final boolean LIZIZ() {
                return C19843212df.LIZIZ;
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1916990zsM getLifePoiService() {
        return LifePoiService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1507250pDU getLifeRouterService() {
        return new InterfaceC1507250pDU() { // from class: X.167j
            @Override // X.InterfaceC1507250pDU
            public final boolean LIZJ() {
                IPoiToolKitService iPoiToolKitServiceLIZIZ = PoiToolKitService.LIZIZ();
                if (iPoiToolKitServiceLIZIZ != null && true == iPoiToolKitServiceLIZIZ.LIZJ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1019070cW6
            public final List<String> LJI() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{AbilityEnum.UPLOAD_SERVICE.getValues(), AbilityEnum.COMMENT_SERVICE.getValues(), AbilityEnum.OCR_SERVICE.getValues()});
            }

            @Override // X.InterfaceC1507250pDU
            public final void LJIILLIIL(final C807580VfN c807580VfN) {
                LifeServiceOCRScanActivity.z = new InterfaceC807590VfO() { // from class: X.167q
                    @Override // X.InterfaceC807590VfO
                    public final void onFailure(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        InterfaceC207661167s interfaceC207661167s = c807580VfN;
                        if (interfaceC207661167s != null) {
                            interfaceC207661167s.onFailure(msg);
                        }
                    }

                    @Override // X.InterfaceC807590VfO
                    public final void LIZ(String str, Number number, Number number2) {
                        InterfaceC207661167s interfaceC207661167s = c807580VfN;
                        if (interfaceC207661167s != null) {
                            interfaceC207661167s.LIZ(str, number, number2);
                        }
                    }
                };
            }

            @Override // X.InterfaceC1507250pDU
            public final void LJJIIZI(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                C20781916Du.LJII = url;
            }

            @Override // X.InterfaceC1507250pDU
            public final void openSchema(Context context, String str) {
                SmartRouter.buildRoute(context, str).open();
            }

            @Override // X.InterfaceC1507250pDU
            public final C166M LJFF(Context context, String schema) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(schema, "schema");
                return new C166M(context, schema);
            }

            @Override // X.InterfaceC1507250pDU
            public final void LJJJ(Context context, Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//poi/detail");
                for (Map.Entry entry : params.entrySet()) {
                    smartRouteBuildRoute.withParam((String) entry.getKey(), (Serializable) entry.getValue());
                }
                smartRouteBuildRoute.open();
            }

            @Override // X.InterfaceC1507250pDU
            public final void LJIJ(FragmentActivity activity, Intent intent, TokenCert tokenCert) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(intent, "intent");
                AppJumpEntry.startActivity((Activity) activity, intent, (Cert) tokenCert);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x00a0  */
            @Override // X.InterfaceC1507250pDU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIJI(android.content.Context r39, com.bytedance.locallife.model.poi.resp.PoiStruct r40, com.ss.android.ugc.aweme.poi.model.PoiBundle r41) {
                /*
                    r38 = this;
                    java.lang.String r0 = "context"
                    r5 = r39
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    com.ss.ugc.aweme.poi.POIModel r7 = new com.ss.ugc.aweme.poi.POIModel
                    r8 = 0
                    r26 = 0
                    java.util.LinkedHashMap r33 = new java.util.LinkedHashMap
                    r33.<init>()
                    java.util.LinkedHashMap r34 = new java.util.LinkedHashMap
                    r34.<init>()
                    java.util.LinkedHashMap r35 = new java.util.LinkedHashMap
                    r35.<init>()
                    r9 = r8
                    r10 = r8
                    r11 = r8
                    r12 = r8
                    r13 = r8
                    r14 = r8
                    r15 = r8
                    r16 = r8
                    r17 = r8
                    r18 = r8
                    r19 = r8
                    r20 = r8
                    r21 = r8
                    r22 = r8
                    r23 = r8
                    r24 = r8
                    r25 = r8
                    r28 = r8
                    r29 = r8
                    r30 = r8
                    r31 = r8
                    r32 = r8
                    r36 = r8
                    r37 = r8
                    r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
                    r6 = r40
                    if (r6 == 0) goto L9a
                    java.lang.String r0 = r6.poiId
                    r7.setPoiId(r0)
                    java.lang.String r0 = r6.getAddressStr()
                    r7.setPoiAddress(r0)
                    com.bytedance.locallife.model.poi.resp.PoiBackendType r0 = r6.poiBackendType
                    if (r0 == 0) goto L6c
                    java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)     // Catch: java.lang.Exception -> L60
                    goto L6e
                L60:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.lo.hos.ro.lif41"
                    java.lang.String r2 = "gpoibac2tyj"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L6c:
                    java.lang.String r0 = ""
                L6e:
                    r7.setPoiBackendType(r0)
                    java.lang.String r0 = r6.poiId
                    r7.setSelectPoiId(r0)
                    java.lang.String r0 = r6.poiName
                    r7.setSelectPoiName(r0)
                    java.lang.Double r0 = r6.poiLatitude
                    r7.setPoiLatitude(r0)
                    java.lang.Double r0 = r6.poiLongitude
                    r7.setPoiLongitude(r0)
                    java.lang.String r0 = r6.poiId
                    r7.setSourcePoiId(r0)
                    java.lang.String r0 = r6.poiName
                    r7.setSourcePoiName(r0)
                    com.bytedance.locallife.model.poi.resp.AnchorPostExtra r0 = r6.anchorPostExtra
                    if (r0 == 0) goto La0
                    java.lang.String r0 = r0.getAnchorContent()
                L97:
                    r7.setPoiContentExtra(r0)
                L9a:
                    r0 = r41
                    X.C1346260l1p.LIZ(r7, r0, r5)
                    return
                La0:
                    r0 = 0
                    goto L97
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C207652167j.LJIJI(android.content.Context, com.bytedance.locallife.model.poi.resp.PoiStruct, com.ss.android.ugc.aweme.poi.model.PoiBundle):void");
            }

            @Override // X.InterfaceC1507250pDU
            public final void LJJJJL(Context context, PoiBundle poiBundle, String str, String str2, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intent intent = new Intent(context, (Class<?>) PoiUploadImagePreviewActivity.class);
                intent.putExtra("poi_bundle", poiBundle);
                intent.putExtra("choose_image_enter_method", str);
                intent.putExtra("choose_image_enter_from", str2);
                intent.putExtra("shoot_reward", z ? 1 : 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }

            @Override // X.InterfaceC1507250pDU
            public final void LJJIIZ(Context context, int i, int i2, boolean z, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(context, "context");
                C817940Vw5.LIZ(context, i2, i, z, z2, z3);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1913790znC getLifeSPService() {
        return new InterfaceC1913790znC() { // from class: X.0Vft
            public static final Keva LIZIZ;

            static {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("local-life-saas", 0);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            }

            @Override // X.InterfaceC1913790znC
            public final Object LIZLLL(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Object objLIZ = "";
                C807910Vfu c807910Vfu = C807920Vfv.LIZ;
                c807910Vfu.getClass();
                try {
                    if ("" instanceof Boolean) {
                        objLIZ = Boolean.valueOf(c807910Vfu.LIZ.getBoolean(key, ((Boolean) "").booleanValue()));
                    } else {
                        objLIZ = c807910Vfu.LIZ(key, "");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.ut.rea10", "g", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                Intrinsics.checkNotNullExpressionValue(objLIZ, "get(...)");
                return objLIZ;
            }

            @Override // X.InterfaceC1913790znC
            public final boolean LIZ(Object value, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return C807920Vfv.LIZ.LIZIZ(key, value);
            }

            @Override // X.InterfaceC1913790znC
            public final void LIZIZ(String repoName, String key, boolean z) {
                Intrinsics.checkNotNullParameter(repoName, "repoName");
                Intrinsics.checkNotNullParameter(key, "key");
                if (!Intrinsics.areEqual(repoName, "local-life-saas")) {
                    Keva.getRepo(repoName).storeBoolean(key, z);
                } else {
                    LIZIZ.storeBoolean(key, z);
                }
            }

            @Override // X.InterfaceC1913790znC
            public final void LJ(long j, String repoName, String key) {
                Intrinsics.checkNotNullParameter(repoName, "repoName");
                Intrinsics.checkNotNullParameter(key, "key");
                if (!Intrinsics.areEqual(repoName, "local-life-saas")) {
                    Keva.getRepo(repoName).storeLong(key, j);
                } else {
                    LIZIZ.storeLong(key, j);
                }
            }

            @Override // X.InterfaceC1913790znC
            public final void LIZJ(String repoName, String key, String value) {
                Intrinsics.checkNotNullParameter(repoName, "repoName");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                if (!Intrinsics.areEqual(repoName, "local-life-saas")) {
                    Keva.getRepo(repoName).storeString(key, value);
                } else {
                    LIZIZ.storeString(key, value);
                }
            }

            @Override // X.InterfaceC1913790znC
            public final boolean getBoolean(String repoName, String key, boolean z) {
                Intrinsics.checkNotNullParameter(repoName, "repoName");
                Intrinsics.checkNotNullParameter(key, "key");
                if (!Intrinsics.areEqual(repoName, "local-life-saas")) {
                    return Keva.getRepo(repoName).getBoolean(key, z);
                }
                return LIZIZ.getBoolean(key, z);
            }

            @Override // X.InterfaceC1913790znC
            public final long getLong(String repoName, String key, long j) {
                Intrinsics.checkNotNullParameter(repoName, "repoName");
                Intrinsics.checkNotNullParameter(key, "key");
                if (!Intrinsics.areEqual(repoName, "local-life-saas")) {
                    return Keva.getRepo(repoName).getLong(key, j);
                }
                return LIZIZ.getLong(key, j);
            }

            @Override // X.InterfaceC1913790znC
            public final String getString(String repoName, String key, String str) {
                Intrinsics.checkNotNullParameter(repoName, "repoName");
                Intrinsics.checkNotNullParameter(key, "key");
                if (!Intrinsics.areEqual(repoName, "local-life-saas")) {
                    return Keva.getRepo(repoName).getString(key, str);
                }
                return LIZIZ.getString(key, str);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C0HE0 getLifeScreenShotService() {
        return new C0HE0() { // from class: X.15qT
            @Override // X.C0HE0
            public final boolean LJFF() {
                return C3260018d.LIZ;
            }

            @Override // X.C0HE0
            public final C20726915wu LJII() {
                return C20726915wu.LIZIZ;
            }

            @Override // X.C0HE0
            public final boolean LIZ() {
                return TargetSdkAdaptKt.needAdaptToTarget33();
            }

            @Override // X.C0HE0
            public final boolean isAppBackground() {
                return AppMonitor.INSTANCE.isAppBackground();
            }

            @Override // X.C0HE0
            public final boolean isUserAgreePrivacyPolicy() {
                return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            }

            @Override // X.C0HE0
            public final int LJIIIIZZ() {
                PoiSetting poiSettingLIZ = C16KL.LIZ();
                if (poiSettingLIZ != null) {
                    return poiSettingLIZ.LJJIIZI();
                }
                return 0;
            }

            @Override // X.C0HE0
            public final long LIZLLL(Context c) {
                Intrinsics.checkNotNullParameter(c, "c");
                return DeviceInfo.LJII(c);
            }

            @Override // X.C0HE0
            public final int LJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return PermissionUtils.LIZ(context);
            }

            @Override // X.C0HE0
            public final int LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (C3260018d.LIZ) {
                    return PermissionUtils.LIZ(context);
                }
                return PermissionUtils.checkExternalStoragePermission(context);
            }

            @Override // X.C0HE0
            public final void LJI(String poiId, String str, String str2, String str3, final C20744615zl c20744615zl) throws Throwable {
                Intrinsics.checkNotNullParameter(poiId, "poiId");
                C20687615qZ.LIZ().collectPoi(poiId, 1, null, str, str2, str3, null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PoiCollectResponse>() { // from class: X.15qh
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        InterfaceC20688515qi interfaceC20688515qi = c20744615zl;
                        if (interfaceC20688515qi != null) {
                            interfaceC20688515qi.onError();
                        }
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(PoiCollectResponse t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        InterfaceC20688515qi interfaceC20688515qi = c20744615zl;
                        if (interfaceC20688515qi != null) {
                            interfaceC20688515qi.onSuccess();
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0HE0
            public final void LIZJ(FragmentActivity activity, View view, String originImagePath, String poiDetailStr, PoiBundle poiBundle, final C20744515zk c20744515zk) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
                Intrinsics.checkNotNullParameter(poiDetailStr, "poiDetailStr");
                ImageSharePackage imageSharePackageLIZ = ImageSharePackage.a.LIZ(originImagePath, "poi_page", "click_screenshot_tab");
                boolean z = C3115012o.LIZ;
                if (z) {
                    imageSharePackageLIZ.getExtras().putBoolean("hideBottomTips", true);
                }
                PoiDetail poiDetail = (PoiDetail) C02A8.LIZ(poiDetailStr, PoiDetail.class);
                PoiStruct poiStruct = poiDetail.poiStruct;
                Intrinsics.checkNotNullExpressionValue(poiStruct, "poiStruct");
                Integer num = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                Object[] objArr4 = 0;
                PoiSharePackage poiSharePackageLIZJ = C20686915qS.LIZJ(activity, poiStruct, poiDetail.poiExtension, "poi_page", poiBundle, null);
                FloatingTipsParams floatingTipsParams = null;
                EnterRelationParams.V2.getClass();
                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(1, null);
                builderLIZ.LIZ.F = "poi_page";
                builderLIZ.setEnterMethod("click_screenshot_tab");
                builderLIZ.LIZ.h = CollectionsKt__CollectionsKt.listOf((Object[]) new SharePackage[]{imageSharePackageLIZ, poiSharePackageLIZJ});
                builderLIZ.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), "key_config_share_panel_cover_height");
                if (z) {
                    floatingTipsParams = new FloatingTipsParams(view, num, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 62);
                }
                builderLIZ.LIZ.W = floatingTipsParams;
                builderLIZ.LIZJ(activity.getString(R.string.__res_0x7f116aa9), "key_config_share_panel_check_tips");
                builderLIZ.LIZJ(activity.getString(R.string.__res_0x7f116aaa), "key_config_share_panel_uncheck_tips");
                builderLIZ.setCallback(new Callback() { // from class: X.15qa
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) {
                        InterfaceC20688015qd interfaceC20688015qd;
                        if (((RelationPanelData) obj).getShareStatus() == 1 && (interfaceC20688015qd = c20744515zk) != null) {
                            interfaceC20688015qd.onSuccess();
                        }
                    }
                });
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService().enterChooseContact(activity, builderLIZ.LIZ);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1189740gxN getLifeSearchService() {
        return LifeSearchService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1493080oqd getLifeSessionService() {
        return new InterfaceC1493080oqd() { // from class: X.167I
            @Override // X.InterfaceC1493080oqd
            public final String LIZ() {
                return C167H.LIZJ();
            }

            @Override // X.InterfaceC1493080oqd
            public final void LIZIZ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                C167H.LJFF(id);
            }

            @Override // X.InterfaceC1493080oqd
            public final JSONObject LIZJ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return C167H.LJ(id);
            }

            @Override // X.InterfaceC1493080oqd
            public final void LJII(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                synchronized (C167H.class) {
                }
            }

            @Override // X.InterfaceC1493080oqd
            public final String generateSession(HashMap<String, String> info) {
                Intrinsics.checkNotNullParameter(info, "info");
                return C167H.LIZLLL(info);
            }

            @Override // X.InterfaceC1493080oqd
            public final void LJFF(String sessionId, String caller) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(caller, "caller");
                synchronized (C167H.class) {
                }
            }

            @Override // X.InterfaceC1493080oqd
            public final boolean LJ(String sessionId, String caller, HashMap map) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(caller, "caller");
                return C167H.LJI(sessionId, caller, map);
            }

            @Override // X.InterfaceC1493080oqd
            public final void LJI(String id, HashMap<String, String> map, Function2<? super HashMap<String, String>, ? super ConcurrentHashMap<String, String>, Boolean> function2) {
                ConcurrentHashMap<String, String> concurrentHashMap;
                Intrinsics.checkNotNullParameter(id, "id");
                if (function2 != null) {
                    synchronized (C167H.class) {
                        concurrentHashMap = C167H.LIZ.get(id);
                    }
                    if (function2.invoke(map, concurrentHashMap).booleanValue()) {
                        return;
                    }
                }
                C167H.LJII(id, map);
            }

            @Override // X.InterfaceC1493080oqd
            public final void LIZLLL(String sessionId, PoiBundle poiBundle, Map<String, String> map, Map<String, String> map2) {
                String str;
                Object next;
                String str2;
                String str3;
                ConcurrentHashMap<String, String> concurrentHashMap;
                ConcurrentHashMap<String, String> concurrentHashMap2;
                ConcurrentHashMap<String, String> concurrentHashMap3;
                ConcurrentHashMap<String, String> concurrentHashMap4;
                ConcurrentHashMap<String, String> concurrentHashMap5;
                ConcurrentHashMap<String, String> concurrentHashMap6;
                ConcurrentHashMap<String, String> concurrentHashMap7;
                ConcurrentHashMap<String, String> concurrentHashMap8;
                ConcurrentHashMap<String, String> concurrentHashMap9;
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
                synchronized (C167H.class) {
                    HashMap<String, ConcurrentHashMap<String, String>> map3 = C167H.LIZ;
                    Pair[] pairArr = new Pair[23];
                    String str4 = poiBundle.poiId;
                    if (str4 == null) {
                        str4 = "";
                    }
                    pairArr[0] = TuplesKt.to("poi_id", str4);
                    String str5 = poiBundle.backendType;
                    if (str5 == null) {
                        str5 = "";
                    }
                    pairArr[1] = TuplesKt.to("poi_backend_type", str5);
                    pairArr[2] = TuplesKt.to("poi_device_samecity", "");
                    String str6 = poiBundle.awemeid;
                    if (str6 == null) {
                        str6 = "";
                    }
                    pairArr[3] = TuplesKt.to("group_id", str6);
                    String str7 = poiBundle.authorId;
                    if (str7 == null) {
                        str7 = "";
                    }
                    pairArr[4] = TuplesKt.to("author_id", str7);
                    String str8 = poiBundle.enterSource;
                    if (str8 == null) {
                        str8 = "";
                    }
                    pairArr[5] = TuplesKt.to("enter_source", str8);
                    String str9 = poiBundle.from;
                    if (str9 == null) {
                        str9 = "";
                    }
                    pairArr[6] = TuplesKt.to("poi_enter_page", str9);
                    String[] strArr = new String[3];
                    strArr[0] = poiBundle.enterMethod;
                    if (map2 == null) {
                        str = null;
                    } else {
                        str = map2.get("enter_method");
                    }
                    strArr[1] = str;
                    strArr[2] = poiBundle.clickMethod;
                    Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) strArr).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (C041T.LIZ((String) next)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str10 = (String) next;
                    if (str10 == null) {
                        str10 = "";
                    }
                    pairArr[7] = TuplesKt.to("poi_enter_method", str10);
                    String str11 = poiBundle.poiId;
                    if (str11 == null) {
                        str11 = "";
                    }
                    pairArr[8] = TuplesKt.to("page_poi_id", str11);
                    String str12 = poiBundle.previousEnterFrom;
                    if (str12 == null) {
                        str12 = "";
                    }
                    pairArr[9] = TuplesKt.to("previous_enter_from", str12);
                    pairArr[10] = TuplesKt.to("detail_enter_page", "poi_page");
                    String str13 = poiBundle.from;
                    if (str13 == null) {
                        str13 = "";
                    }
                    pairArr[11] = TuplesKt.to("entrance_enter_page", str13);
                    String str14 = poiBundle.requestId;
                    if (str14 == null) {
                        str14 = "";
                    }
                    pairArr[12] = TuplesKt.to("aweme_request_id", str14);
                    String str15 = poiBundle.imChatType;
                    if (str15 == null) {
                        str15 = "";
                    }
                    pairArr[13] = TuplesKt.to("chat_type", str15);
                    String str16 = poiBundle.imGroupType;
                    if (str16 == null) {
                        str16 = "";
                    }
                    pairArr[14] = TuplesKt.to("group_type", str16);
                    String str17 = poiBundle.imGroupOwnerType;
                    if (str17 == null) {
                        str17 = "";
                    }
                    pairArr[15] = TuplesKt.to("group_owner_type", str17);
                    String str18 = poiBundle.imPrivateType;
                    if (str18 == null) {
                        str18 = "";
                    }
                    pairArr[16] = TuplesKt.to("private_type", str18);
                    String str19 = poiBundle.outerGroupId;
                    if (str19 == null) {
                        str19 = "";
                    }
                    pairArr[17] = TuplesKt.to("outer_group_id", str19);
                    String str20 = poiBundle.outGroupType;
                    if (str20 == null) {
                        str20 = "";
                    }
                    pairArr[18] = TuplesKt.to("outer_group_type", str20);
                    if (poiBundle.fromRecommendCard) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    pairArr[19] = TuplesKt.to("is_recommend_card", str2);
                    String str21 = poiBundle.cityCode;
                    if (str21 == null) {
                        str21 = "";
                    }
                    pairArr[20] = TuplesKt.to("city_info", str21);
                    String str22 = poiBundle.bizCode;
                    if (str22 == null) {
                        str22 = "";
                    }
                    pairArr[21] = TuplesKt.to("biz_code", str22);
                    if (poiBundle.enterBy75Page) {
                        str3 = "75";
                    } else {
                        str3 = "full";
                    }
                    pairArr[22] = TuplesKt.to("75_full_flag", str3);
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    if (map != null) {
                        mapHashMapOf.putAll(map);
                    }
                    map3.put(sessionId, C01V0.LIZ(mapHashMapOf));
                    HashMap<String, String> map4 = poiBundle.adParams;
                    if (map4 != null) {
                        String str23 = map4.get("entrance_enter_method");
                        if (str23 != null && (concurrentHashMap9 = C167H.LIZ.get(sessionId)) != null) {
                            concurrentHashMap9.put("entrance_enter_method", str23);
                        }
                        String str24 = map4.get("system_origin");
                        if (str24 != null) {
                            ConcurrentHashMap<String, String> concurrentHashMap10 = C167H.LIZ.get(sessionId);
                            if (concurrentHashMap10 != null) {
                                concurrentHashMap10.put("ad_type", str24);
                            }
                        } else {
                            str24 = null;
                        }
                        if (Intrinsics.areEqual(str24, ProfileManager.VERSION) && str24 != null && (concurrentHashMap8 = C167H.LIZ.get(sessionId)) != null) {
                            concurrentHashMap8.put("ad_entrance", "douplus");
                        }
                        String str25 = map4.get("creative_id");
                        if (str25 != null && (concurrentHashMap7 = C167H.LIZ.get(sessionId)) != null) {
                            concurrentHashMap7.put("creative_id", str25);
                        }
                        String str26 = map4.get("log_extra");
                        if (str26 != null && (concurrentHashMap6 = C167H.LIZ.get(sessionId)) != null) {
                            concurrentHashMap6.put("log_extra", str26);
                        }
                        String str27 = map4.get("group_id");
                        if (str27 != null && (concurrentHashMap5 = C167H.LIZ.get(sessionId)) != null) {
                            concurrentHashMap5.put("ad_groupid", str27);
                        }
                        String str28 = map4.get("groupon_id");
                        if (str28 != null && (concurrentHashMap4 = C167H.LIZ.get(sessionId)) != null) {
                            concurrentHashMap4.put("groupon_id", str28);
                        }
                        String str29 = map4.get("is_other_channel");
                        if (str29 != null && (concurrentHashMap3 = C167H.LIZ.get(sessionId)) != null) {
                            concurrentHashMap3.put("is_other_channel", str29);
                        }
                    }
                    String str30 = poiBundle.adExtraData;
                    if (str30 != null && (concurrentHashMap2 = C167H.LIZ.get(sessionId)) != null) {
                        concurrentHashMap2.put("ad_extra_data", str30);
                    }
                    if (C041T.LIZ(poiBundle.lifeShareExt) && (concurrentHashMap = C167H.LIZ.get(sessionId)) != null) {
                        concurrentHashMap.put("life_share_ext", poiBundle.lifeShareExt);
                    }
                    if (C1489230okQ.LIZ()) {
                        LocalLifeService.LIZIZ().LJIIJ(sessionId, C167H.LIZ.get(sessionId));
                    } else {
                        C412000Fyt c412000Fyt = C412000Fyt.LIZLLL.get(sessionId);
                        if (c412000Fyt != null) {
                            C412000Fyt.LIZIZ(c412000Fyt, C167H.LIZ.get(sessionId));
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC2160508Rs getLifeSettingsService() {
        return C1534290pv6.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC20692015rH getLifeShareService() {
        return new InterfaceC20692015rH() { // from class: X.15qQ
            @Override // X.InterfaceC1019070cW6
            public final List<String> LJI() {
                return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.SHARE_SERVICE.getValues());
            }

            @Override // X.InterfaceC20692015rH
            public final String LJIIJJI() {
                PoiSetting poiSettingLIZ = C16KL.LIZ();
                if (poiSettingLIZ != null) {
                    return poiSettingLIZ.LJIILJJIL();
                }
                return null;
            }

            @Override // X.InterfaceC20692015rH
            public final String LJJIJIIJI() {
                PoiSetting poiSettingLIZ = C16KL.LIZ();
                if (poiSettingLIZ != null) {
                    return poiSettingLIZ.LJIILL();
                }
                return null;
            }

            @Override // X.InterfaceC20692015rH
            public final List<DitoEventBus> LJJIJIIJIL() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new DitoEventBus() { // from class: X.15uL
                    @Subscribe
                    public final void onEvent(ShareCompleteEvent event) throws JSONException {
                        Intrinsics.checkNotNullParameter(event, "event");
                        DitoViewModel ditoViewModel = this.LIZ;
                        if (ditoViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            ditoViewModel = null;
                        }
                        MutableLiveData mutableLiveDataLJJJJZI = ditoViewModel.g.LJJJJZI(1, "share_im_success");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("share_complete_event", event);
                        mutableLiveDataLJJJJZI.setValue(jSONObject);
                    }
                });
                arrayList.add(new DitoEventBus() { // from class: X.15uM
                    @Subscribe
                    public final void onEvent(ChatRoomEvent event) throws JSONException {
                        Intrinsics.checkNotNullParameter(event, "event");
                        DitoViewModel ditoViewModel = this.LIZ;
                        if (ditoViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            ditoViewModel = null;
                        }
                        MutableLiveData mutableLiveDataLJJJJZI = ditoViewModel.g.LJJJJZI(1, "share_im_dialog_close_event");
                        JSONObject jSONObject = new JSONObject();
                        String event2 = event.getEvent();
                        if (event2 == null) {
                            event2 = "";
                        }
                        jSONObject.put("", event2);
                        mutableLiveDataLJJJJZI.setValue(jSONObject);
                    }
                });
                return arrayList;
            }

            @Override // X.InterfaceC20692015rH
            public final String LJJIJL(boolean z) {
                return C269260Aa9.LIZ(z);
            }

            @Override // X.InterfaceC20692015rH
            public final String LJIIIIZZ(String str) {
                String lifeShareExt;
                CommandShareParams commandShareParams = (CommandShareParams) C02A8.LIZ(str, CommandShareParams.class);
                if (commandShareParams == null || (lifeShareExt = commandShareParams.getLifeShareExt()) == null) {
                    return "";
                }
                return lifeShareExt;
            }

            @Override // X.InterfaceC20692015rH
            public final Map<String, String> LJJJI(String commandShareParams) {
                Intrinsics.checkNotNullParameter(commandShareParams, "commandShareParams");
                String lifeShareExt = ((CommandShareParams) C02A8.LIZ(commandShareParams, CommandShareParams.class)).getLifeShareExt();
                if (lifeShareExt == null) {
                    return new HashMap();
                }
                return MapsKt__MapsKt.hashMapOf(TuplesKt.to("life_share_ext", lifeShareExt));
            }

            @Override // X.InterfaceC20692015rH
            public final Map<String, String> LJIILL(String commandShareParams, Map<String, String> allTrackParams) {
                Intrinsics.checkNotNullParameter(commandShareParams, "commandShareParams");
                Intrinsics.checkNotNullParameter(allTrackParams, "allTrackParams");
                String strLIZIZ = C1020240cXz.LIZIZ(((CommandShareParams) C02A8.LIZ(commandShareParams, CommandShareParams.class)).getLifeShareExt(), allTrackParams);
                if (strLIZIZ == null) {
                    return new HashMap();
                }
                return MapsKt__MapsKt.hashMapOf(TuplesKt.to("life_share_ext", strLIZIZ));
            }

            @Override // X.InterfaceC20692015rH
            public final void LJJJJLL(Activity activity, String str, PoiBundle poiBundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                PoiDetail poiDetail = (PoiDetail) C02A8.LIZ(str, PoiDetail.class);
                PoiStruct poiStruct = poiDetail.poiStruct;
                Intrinsics.checkNotNullExpressionValue(poiStruct, "poiStruct");
                C20686915qS.LIZLLL(activity, poiStruct, poiBundle, poiDetail.poiExtension, false, null, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r18v0, types: [com.ss.android.ugc.aweme.sharer.ui.ITipParams] */
            /* JADX WARN: Type inference failed for: r4v1, types: [com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams] */
            /* JADX WARN: Type inference failed for: r6v1 */
            /* JADX WARN: Type inference failed for: r6v2 */
            /* JADX WARN: Type inference failed for: r6v3 */
            /* JADX WARN: Type inference failed for: r6v4 */
            /* JADX WARN: Type inference failed for: r6v5 */
            /* JADX WARN: Type inference failed for: r6v6 */
            /* JADX WARN: Type inference failed for: r6v7 */
            /* JADX WARN: Type inference failed for: r6v8 */
            @Override // X.InterfaceC20692015rH
            public final void LJJJJZI(Activity activity, String poiDetailStr, PoiBundle poiBundle, JSONObject jSONObject) {
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(poiDetailStr, "poiDetailStr");
                PoiDetail poiDetail = (PoiDetail) C02A8.LIZ(poiDetailStr, PoiDetail.class);
                PoiStruct poiStruct = poiDetail.poiStruct;
                Intrinsics.checkNotNullExpressionValue(poiStruct, "poiStruct");
                PoiExtension poiExtension = poiDetail.poiExtension;
                View floatingTipsParams = null;
                if (C3115012o.LIZ && (activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    List<Fragment> fragments = supportFragmentManager.getFragments();
                    Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                    int size = fragments.size() - 1;
                    while (true) {
                        if (-1 >= size) {
                            break;
                        }
                        Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.getOrNull(fragments, size);
                        if (fragment != null && fragment.isVisible()) {
                            if (fragment != null) {
                                floatingTipsParams = fragment.getView();
                            }
                            floatingTipsParams = new FloatingTipsParams(floatingTipsParams, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 62);
                        } else {
                            size--;
                        }
                    }
                }
                C20686915qS.LIZLLL(activity, poiStruct, poiBundle, poiExtension, false, jSONObject, floatingTipsParams);
            }

            @Override // X.InterfaceC20692015rH
            public final void LJJIZ(Activity activity, C20687415qX shareInfoWrapper, Map<String, String> map, String str, String traceSessionId, View view, JSONObject jSONObject) throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String str2;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                boolean z;
                String strOptString;
                String json;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                String str9;
                String str10;
                String str11;
                String enterFrom;
                String enterMethod;
                String orderId;
                String str12;
                String str13;
                String coverUrl400;
                String str14;
                String str15;
                boolean z2;
                Object obj;
                String str16;
                JSONObject jSONObjectOptJSONObject;
                Map<String, String> mapEmptyMap = map;
                String str17 = str;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(shareInfoWrapper, "shareInfoWrapper");
                Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                FloatingTipsParams floatingTipsParams = new FloatingTipsParams(view, null, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, 62);
                C20687215qV c20687215qV = shareInfoWrapper.LIZ;
                WebShareInfo webShareInfo = new WebShareInfo(c20687215qV.LJ(), c20687215qV.LIZ(), c20687215qV.LIZIZ(), c20687215qV.LJFF(), "", "", null, "");
                FrescoHelper.LJIJJ(webShareInfo.getImage(), null);
                String strLIZJ = c20687215qV.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType("web");
                builder.LIZIZ = "web";
                String title = webShareInfo.getTitle();
                if (title == null) {
                    title = "";
                }
                builder.LIZJ = title;
                String desc = webShareInfo.getDesc();
                if (desc == null) {
                    desc = "";
                }
                builder.LIZLLL = desc;
                String strLIZ = C1020260cY1.LIZ(C1280360jJX.LIZ(webShareInfo.getUrl()), mapEmptyMap);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                builder.LJ = strLIZ;
                String urlV2 = webShareInfo.getUrlV2();
                if (urlV2 == null) {
                    urlV2 = "";
                }
                builder.LJFF = urlV2;
                String urlV2Version = webShareInfo.getUrlV2Version();
                if (urlV2Version == null) {
                    urlV2Version = "";
                }
                builder.LJI = urlV2Version;
                GoodsSharePackage goodsSharePackage = new GoodsSharePackage(builder, shareInfoWrapper.LIZIZ, mapEmptyMap);
                Bundle extras = goodsSharePackage.getExtras();
                extras.putString("schema_type", "45");
                extras.putString("panel_name", "share_3row_panel");
                extras.putString("app_name", activity.getString(R.string.app_name));
                extras.putString("thumb_url", webShareInfo.getImage());
                extras.putString("url_for_im_share", C1020260cY1.LIZ(strLIZJ, mapEmptyMap));
                extras.putString("tips", webShareInfo.getTips());
                extras.putString("aweType", shareInfoWrapper.LIZJ);
                if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                }
                extras.putString("extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (mapEmptyMap == null || (str2 = mapEmptyMap.get("enter_from")) == null) {
                    str2 = "";
                }
                extras.putString("enter_from", str2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("share_content_type", "share_poi_goods");
                FragmentBundleDataDelegateKt.put(extras, "mob_param_send_message_response", linkedHashMap);
                if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("log_params")) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "{}";
                }
                extras.putString("business_log_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                extras.putString("session_id", traceSessionId);
                if (mapEmptyMap != null && (str16 = mapEmptyMap.get("poi_enter_id")) != null) {
                    extras.putString("poi_enter_id", str16);
                }
                String str18 = shareInfoWrapper.LJ;
                if (str18 != null && str18.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    Intrinsics.checkNotNull(str18);
                    CommandShareParams commandShareParams = (CommandShareParams) GsonUtil.fromJson(str18, CommandShareParams.class);
                    goodsSharePackage.d = C1020240cXz.LIZIZ(commandShareParams.getLifeShareExt(), mapEmptyMap);
                    CommandShareParams commandShareParams2 = new CommandShareParams();
                    commandShareParams2.setObjectId(commandShareParams.getObjectId());
                    commandShareParams2.setExtraParams(commandShareParams.getExtraParams());
                    commandShareParams2.setSchemaType(45);
                    commandShareParams2.setObjectNames(commandShareParams.getObjectNames());
                    if (str17 != null) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("activity_id", str17);
                        String shareUrl = commandShareParams.getShareUrl();
                        if (shareUrl != null && shareUrl.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            Uri uri = Uri.parse(shareUrl);
                            if (Intrinsics.areEqual(uri.getScheme(), "aweme") && Intrinsics.areEqual(uri.getHost(), "webview")) {
                                try {
                                    Object objDecode = URLDecoder.decode(uri.getQueryParameter("url"), "UTF-8");
                                    Result.m1866constructorimpl(objDecode);
                                    obj = objDecode;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.lo.hos.sha.pd.goo21", "pashurfosc", "java/lang/Throwable", ProfileManager.VERSION);
                                    Object objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                    obj = objCreateFailure;
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                                Object obj2 = obj;
                                if (thM1869exceptionOrNullimpl != null) {
                                    obj2 = shareUrl;
                                }
                                shareUrl = (String) obj2;
                            }
                        }
                        List<String> list = C028L.LIZ;
                        String strLIZ2 = C028L.LIZ(C1020260cY1.LIZ(shareUrl, mapEmptyMap), linkedHashMap2, null, 12);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://webview/?url=");
                        sb.append(URLEncoder.encode(strLIZ2, "UTF-8"));
                        commandShareParams2.setShareUrl(StringBuilderCache.release(sb));
                    }
                    extras.putSerializable("extra_command_share_params", commandShareParams2);
                }
                ImExtraParams imExtraParams = shareInfoWrapper.LJFF;
                if (imExtraParams != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    if (mapEmptyMap != null) {
                        str3 = mapEmptyMap.get("poi_id");
                    } else {
                        str3 = null;
                    }
                    jSONObject2.put("poi_id", str3);
                    if (mapEmptyMap != null) {
                        str4 = mapEmptyMap.get("poi_backend_type");
                    } else {
                        str4 = null;
                    }
                    jSONObject2.put("poi_backend_type", str4);
                    if (mapEmptyMap != null) {
                        str5 = mapEmptyMap.get("poi_device_samecity");
                    } else {
                        str5 = null;
                    }
                    jSONObject2.put("poi_device_samecity", str5);
                    if (mapEmptyMap != null) {
                        str6 = mapEmptyMap.get("product_id");
                    } else {
                        str6 = null;
                    }
                    jSONObject2.put("product_id", str6);
                    if (mapEmptyMap != null) {
                        str7 = mapEmptyMap.get("service_type");
                    } else {
                        str7 = null;
                    }
                    jSONObject2.put("service_type", str7);
                    if (mapEmptyMap != null) {
                        str8 = mapEmptyMap.get("supplier_id");
                    } else {
                        str8 = null;
                    }
                    jSONObject2.put("supplier_id", str8);
                    if (mapEmptyMap == null || (str9 = mapEmptyMap.get("city_info")) == null) {
                        str9 = "";
                    }
                    jSONObject2.put("city_code", str9);
                    if (mapEmptyMap == null || (str10 = mapEmptyMap.get("product_type")) == null) {
                        str10 = "";
                    }
                    jSONObject2.put("product_type", str10);
                    if (mapEmptyMap == null || (str11 = mapEmptyMap.get("product_bizline")) == null) {
                        str11 = "";
                    }
                    jSONObject2.put("product_bizline", str11);
                    ImExtraTrackParams trackParams = imExtraParams.getTrackParams();
                    if (trackParams == null || (enterFrom = trackParams.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    jSONObject2.put("enter_from", enterFrom);
                    ImExtraTrackParams trackParams2 = imExtraParams.getTrackParams();
                    if (trackParams2 == null || (enterMethod = trackParams2.getEnterMethod()) == null) {
                        enterMethod = "";
                    }
                    jSONObject2.put("enter_method", enterMethod);
                    ImExtraTrackParams trackParams3 = imExtraParams.getTrackParams();
                    if (trackParams3 == null || (orderId = trackParams3.getOrderId()) == null) {
                        orderId = "";
                    }
                    jSONObject2.put("order_id", orderId);
                    jSONObject2.put("life_share_ext", goodsSharePackage.d);
                    if (mapEmptyMap != null) {
                        str12 = mapEmptyMap.get("poi_enter_page");
                    } else {
                        str12 = null;
                    }
                    if (!TextUtils.isEmpty(str12)) {
                        if (mapEmptyMap != null) {
                            str15 = mapEmptyMap.get("poi_enter_page");
                        } else {
                            str15 = null;
                        }
                        jSONObject2.put("poi_enter_page", str15);
                    }
                    if (mapEmptyMap != null) {
                        str13 = mapEmptyMap.get("detail_enter_page");
                    } else {
                        str13 = null;
                    }
                    if (!TextUtils.isEmpty(str13)) {
                        if (mapEmptyMap != null) {
                            str14 = mapEmptyMap.get("detail_enter_page");
                        } else {
                            str14 = null;
                        }
                        jSONObject2.put("detail_enter_page", str14);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("groupbuy_goods_name", imExtraParams.getGoodsName());
                    jSONObject3.put("groupbuy_type", imExtraParams.getGoodsType());
                    jSONObject3.put("groupbuy_discount_price", imExtraParams.getDiscountPrice());
                    jSONObject3.put("groupbuy_price", imExtraParams.getGoodsPrice());
                    jSONObject3.put("groupbuy_track_params", jSONObject2);
                    jSONObject3.put("share_source", imExtraParams.getShareSource());
                    List<GroupbuyCoverUrl> coverUrls = imExtraParams.getCoverUrls();
                    if (coverUrls != null) {
                        ArrayList arrayList = new ArrayList();
                        for (GroupbuyCoverUrl groupbuyCoverUrl : coverUrls) {
                            UrlMapWithSize urlMapWithSize = groupbuyCoverUrl.getUrlMapWithSize();
                            if (urlMapWithSize != null && urlMapWithSize.getCoverUrl400() != null) {
                                UrlMapWithSize urlMapWithSize2 = groupbuyCoverUrl.getUrlMapWithSize();
                                if (urlMapWithSize2 == null || (coverUrl400 = urlMapWithSize2.getCoverUrl400()) == null) {
                                    coverUrl400 = "";
                                }
                                arrayList.add(coverUrl400);
                            } else {
                                String url = groupbuyCoverUrl.getUrl();
                                if (url == null) {
                                    url = "";
                                }
                                arrayList.add(url);
                            }
                        }
                        jSONObject3.put("groupbuy_cover_urls", new JSONArray((Collection) arrayList));
                    }
                    extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                }
                extras.putSerializable(IImFetchBulletDataCallback.class.getCanonicalName(), C1489410oki.class);
                String image = webShareInfo.getImage();
                goodsSharePackage.c = image;
                FrescoHelper.LJIJJ(image, null);
                CardType cardType = CardType.Goods;
                if (str17 == null) {
                    str17 = "";
                }
                Pair[] pairArr = new Pair[1];
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                String str19 = goodsSharePackage.d;
                if (str19 == null) {
                    str19 = "";
                }
                jSONObject5.put("life_share_ext", str19);
                pairArr[0] = TuplesKt.to("common_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5))));
                LifeImShareInfoManager.LIZIZ(cardType, goodsSharePackage, traceSessionId, str17, MapsKt__MapsKt.hashMapOf(pairArr));
                SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
                builder2.supportIm(!IMProxy.get().isImReduction());
                if (!IMProxy.get().isImReduction()) {
                    ShareDependService.LIZ.getClass();
                    ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(goodsSharePackage, "", -1, null);
                    Intrinsics.checkNotNull(imChannelLJJJI);
                    builder2.addChannel(new PoiGoodsShareHandle.JsbShareImChannel(imChannelLJJJI, goodsSharePackage, floatingTipsParams));
                }
                builder2.setTipsParams((ITipParams) floatingTipsParams);
                builder2.sharePackage(goodsSharePackage);
                builder2.addChannel(PoiGoodsShareHandle.LIZ(new WechatChannel(), goodsSharePackage));
                builder2.addChannel(PoiGoodsShareHandle.LIZ(new WechatMomentChannel(), goodsSharePackage));
                builder2.addChannel(PoiGoodsShareHandle.LIZ(new QQChannel(), goodsSharePackage));
                builder2.addChannel(PoiGoodsShareHandle.LIZ(new QzoneChannel(), goodsSharePackage));
                builder2.addChannel(PoiGoodsShareHandle.LIZ(new WeiboChannel(activity, null, 2, null), goodsSharePackage));
                builder2.shareTitle(R.string.__res_0x7f1181c2);
                builder2.cancelTitle(R.string.__res_0x7f110cca);
                List<C14PZ> listLIZLLL = shareInfoWrapper.LIZ.LIZLLL();
                ArrayList arrayList2 = new ArrayList();
                if (listLIZLLL != null) {
                    for (C14PZ c14pz : listLIZLLL) {
                        arrayList2.add(new WebShareMode(c14pz.LIZLLL(), c14pz.LIZ(), c14pz.LIZJ(), c14pz.LIZIZ()));
                    }
                }
                builder2.channelComparator(new WebShareModeOrder(arrayList2));
                builder2.hideNotInstalledChannel(true);
                String str20 = shareInfoWrapper.LIZLLL;
                if (str20 != null && str20.length() != 0) {
                    String str21 = shareInfoWrapper.LIZLLL;
                    if (str21 == null) {
                        str21 = "";
                    }
                    builder2.addSheetAction(new SheetAction(str21) { // from class: X.15le
                        public final String a;

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final boolean badge() {
                            return false;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final boolean dismissForDisableAction() {
                            return false;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final boolean enable() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final String key() {
                            return "report";
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int labelId() {
                            return R.string.__res_0x7f116970;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final String labelText() {
                            return "";
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int thinIconId() {
                            return iconId();
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            if (TiktokSkinHelper.isNightMode()) {
                                return R.drawable.__res_0x7f083371;
                            }
                            return R.drawable.__res_0x7f083370;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void setLabel(TextView textView) {
                            C0M60.LIZ(this, textView);
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void onFirstVisibleToUser(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void onIconViewAttachedToWindow(ImageView iconView) {
                            Intrinsics.checkNotNullParameter(iconView, "iconView");
                        }

                        {
                            Intrinsics.checkNotNullParameter(str21, "reportUrl");
                            this.a = str21;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context, SharePackage sharePackage) {
                            GoodsSharePackage goodsSharePackage2;
                            Map<String, String> map2;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                            if ((sharePackage instanceof GoodsSharePackage) && (goodsSharePackage2 = (GoodsSharePackage) sharePackage) != null && (map2 = goodsSharePackage2.b) != null) {
                                SmartRouter.buildRoute(context, this.a).open();
                                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                eventMapBuilder.appendParam("platform", "report");
                                eventMapBuilder.appendParam("share_mode", "normal_share");
                                eventMapBuilder.appendParam("poi_id", map2.get("poi_id"));
                                eventMapBuilder.appendParam("poi_backend_type", map2.get("poi_backend_type"));
                                eventMapBuilder.appendParam("poi_device_samecity", map2.get("poi_device_samecity"));
                                eventMapBuilder.appendParam("product_id", map2.get("product_id"));
                                String str22 = map2.get("product_type");
                                String str23 = "";
                                if (str22 == null) {
                                    str22 = "";
                                }
                                eventMapBuilder.appendParam("product_type", str22);
                                String str24 = map2.get("product_bizline");
                                if (str24 != null) {
                                    str23 = str24;
                                }
                                eventMapBuilder.appendParam("product_bizline", str23);
                                String str25 = ((GoodsSharePackage) sharePackage).d;
                                Intrinsics.checkNotNull(eventMapBuilder);
                                if (str25 != null) {
                                    eventMapBuilder.appendParam("life_share_ext", str25);
                                }
                                Map<String, String> mapBuilder = eventMapBuilder.builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                C1015280cPz.LIZJ("share_poi_goods", mapBuilder);
                            }
                        }
                    });
                }
                builder2.addSheetAction(new BaseCopyAction(goodsSharePackage) { // from class: X.15l7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(45, "", true);
                        Intrinsics.checkNotNullParameter(goodsSharePackage, "sharePackage");
                    }

                    @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        String str22;
                        String str23;
                        String str24;
                        String str25;
                        String str26;
                        String str27;
                        String str28;
                        String str29;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        super.execute(context, sharePackage);
                        GoodsSharePackage goodsSharePackage2 = (GoodsSharePackage) sharePackage;
                        Map<String, String> map2 = goodsSharePackage2.b;
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("platform", "copy");
                        eventMapBuilder.appendParam("share_mode", "normal_share");
                        String str30 = null;
                        if (map2 != null) {
                            str22 = map2.get("product_id");
                        } else {
                            str22 = null;
                        }
                        eventMapBuilder.appendParam("product_id", str22);
                        if (map2 != null) {
                            str23 = map2.get("poi_id");
                        } else {
                            str23 = null;
                        }
                        eventMapBuilder.appendParam("poi_id", str23);
                        if (map2 != null) {
                            str24 = map2.get("poi_backend_type");
                        } else {
                            str24 = null;
                        }
                        eventMapBuilder.appendParam("poi_backend_type", str24);
                        if (map2 != null) {
                            str30 = map2.get("poi_device_samecity");
                        }
                        eventMapBuilder.appendParam("poi_device_samecity", str30);
                        String str31 = "";
                        if (map2 == null || (str25 = map2.get("product_type")) == null) {
                            str25 = "";
                        }
                        eventMapBuilder.appendParam("product_type", str25);
                        if (map2 == null || (str26 = map2.get("product_bizline")) == null) {
                            str26 = "";
                        }
                        eventMapBuilder.appendParam("product_bizline", str26);
                        if (map2 == null || (str27 = map2.get("poi_enter_page")) == null) {
                            str27 = "";
                        }
                        eventMapBuilder.appendParam("poi_enter_page", str27);
                        if (map2 == null || (str28 = map2.get("poi_enter_id")) == null) {
                            str28 = "";
                        }
                        eventMapBuilder.appendParam("poi_enter_id", str28);
                        if (map2 != null && (str29 = map2.get("detail_enter_page")) != null) {
                            str31 = str29;
                        }
                        eventMapBuilder.appendParam("detail_enter_page", str31);
                        C1020240cXz.LIZJ(C1020240cXz.LIZLLL(sharePackage), eventMapBuilder);
                        String str32 = goodsSharePackage2.d;
                        if (str32 != null) {
                            eventMapBuilder.appendParam("life_share_ext", str32);
                        }
                        Map<String, String> mapBuilder = eventMapBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1015280cPz.LIZJ("share_poi_goods", mapBuilder);
                    }
                });
                if (C3067010s.LIZ() && goodsSharePackage.a != null) {
                    strOptString = null;
                    builder2.addSheetAction(new QrCodeSharePlatformAction(45, goodsSharePackage, null, PoiGoodsQrCodeParams.INSTANCE));
                } else {
                    strOptString = null;
                }
                builder2.banChannel("qzone");
                builder2.setBottomOfTitleViewTag(SharePanelBottomOfTitleViewTag.LIFE_SERVICE);
                final InterfaceC20687815qb interfaceC20687815qb = shareInfoWrapper.LJI;
                builder2.listener(new InterfaceC1093650eSO() { // from class: X.15qY
                    @Override // X.InterfaceC1093650eSO
                    public final void LIZ(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        InterfaceC20687815qb interfaceC20687815qb2 = interfaceC20687815qb;
                        if (interfaceC20687815qb2 != null) {
                            interfaceC20687815qb2.LIZ();
                        }
                    }

                    @Override // X.InterfaceC1093650eSO
                    public final void LIZIZ(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        InterfaceC20687815qb interfaceC20687815qb2 = interfaceC20687815qb;
                        if (interfaceC20687815qb2 != null) {
                            interfaceC20687815qb2.onDismiss();
                        }
                    }

                    @Override // X.InterfaceC1093650eSO
                    public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        InterfaceC20687815qb interfaceC20687815qb2 = interfaceC20687815qb;
                        if (interfaceC20687815qb2 != null) {
                            interfaceC20687815qb2.LIZJ(action.key());
                        }
                    }

                    @Override // X.InterfaceC1093660eSP
                    public final void LIZJ(InterfaceC1094210eTI channel, boolean z3, SharePackage sharePackage, Context context) {
                        Intrinsics.checkNotNullParameter(channel, "channel");
                        Intrinsics.checkNotNullParameter(context, "context");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "h5_page");
                        eventMapBuilderNewBuilder.appendParam("platform", channel.key());
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1015280cPz.LIZJ("h5_share", mapBuilder);
                        InterfaceC20687815qb interfaceC20687815qb2 = interfaceC20687815qb;
                        if (interfaceC20687815qb2 != null) {
                            interfaceC20687815qb2.LIZIZ(channel.key(), z3);
                        }
                    }
                });
                ShareDependService.LIZ.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder2.build(), R.style.__res_0x7f120718));
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("log_params");
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C1020240cXz.LIZJ(mapEmptyMap, eventMapBuilder);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (strOptString != null) {
                    Gson gson = GsonProvider.CC.get().getGson();
                    try {
                        Object objFromJson = gson.fromJson(strOptString, new TypeToken<Map<String, Object>>() { // from class: X.01m2
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        for (Map.Entry entry : MapsKt__MapsKt.toMap((Map) objFromJson).entrySet()) {
                            Object value = entry.getValue();
                            if (value instanceof String) {
                                json = (String) value;
                            } else {
                                json = gson.toJson(value);
                            }
                            linkedHashMap3.put(entry.getKey(), json);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.lo.hos.sha.pd.poi116", "jsontstrma", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                C1020240cXz.LIZJ(linkedHashMap3, eventMapBuilder);
                eventMapBuilder.appendParam("platform", "copy");
                eventMapBuilder.appendParam("share_mode", "normal_share");
                Map<String, String> mapBuilder = eventMapBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1015280cPz.LIZJ("life_share_show", mapBuilder);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C16VN getLifeTTCJPayService() {
        return new C16VN() { // from class: X.16VL
            @Override // X.C16VN
            public final JSONObject LIZ() {
                TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
                C16VN.LIZ.getClass();
                return companion.getCJPayInfo(C16VM.LIZIZ);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1909200zfn getLifeTempoService() {
        return LifeTempoService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1014890cPM getLifeTrackerService() {
        return new InterfaceC1014890cPM() { // from class: X.0cPD
            @Override // X.InterfaceC1014890cPM
            public final void LIZ() {
                SecApiImpl.LIZ().reportData("share");
            }

            @Override // X.InterfaceC1014890cPM
            public final boolean LIZIZ() {
                C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
                if (c1014920cPPLIZIZ != null) {
                    return c1014920cPPLIZIZ.LJIIIIZZ();
                }
                return true;
            }

            @Override // X.InterfaceC1014890cPM
            public final boolean LIZLLL() {
                C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
                if (c1014920cPPLIZIZ != null) {
                    return c1014920cPPLIZIZ.LJIIJJI();
                }
                return false;
            }

            @Override // X.InterfaceC1014890cPM
            public final List<String> LJFF() {
                C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
                if (c1014920cPPLIZIZ != null) {
                    return c1014920cPPLIZIZ.LJ();
                }
                return null;
            }

            @Override // X.InterfaceC1014890cPM
            public final int LJI() {
                C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
                if (c1014920cPPLIZIZ != null) {
                    return c1014920cPPLIZIZ.LJFF();
                }
                return 0;
            }

            @Override // X.InterfaceC1014890cPM
            public final boolean LJ() {
                C390001Wt c390001Wt = (C390001Wt) SettingsManager.getInstance().getValueSafely("poi_biz_enter_id_config", C390001Wt.class, null);
                if (c390001Wt != null) {
                    return c390001Wt.LIZIZ();
                }
                return true;
            }

            @Override // X.InterfaceC1014890cPM
            public final List<InterfaceC1015310cQ2> LIZJ() {
                ArrayList arrayList = new ArrayList();
                ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                List listLIZIZ = LifeServiceManager.LIZIZ(InterfaceC1014830cPG.class);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    List<InterfaceC1015310cQ2> listLIZ = ((InterfaceC1014830cPG) it.next()).LIZ();
                    if (listLIZ == null) {
                        listLIZ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listLIZ);
                }
                arrayList.addAll(arrayList2);
                arrayList.add(new InterfaceC1015310cQ2() { // from class: X.0cP5
                    @Override // X.InterfaceC1015310cQ2
                    public final void LIZ(Context context, C1014730cP6 trackModel) {
                        String str;
                        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                        if (Intrinsics.areEqual(trackModel.LIZ, "life_finish_payment_page_show")) {
                            Object obj = trackModel.LIZIZ.get("poi_id");
                            String str2 = null;
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            Object obj2 = trackModel.LIZIZ.get("product_id");
                            if (obj2 instanceof String) {
                                str2 = (String) obj2;
                            }
                            if (C983300baP.LJ) {
                                C983300baP.LJFF = str;
                                C983300baP.LJI = str2;
                            }
                        }
                    }
                });
                arrayList.add(new InterfaceC1015310cQ2() { // from class: X.0cQ4
                    @Override // X.InterfaceC1015310cQ2
                    public final void LIZ(Context context, C1014730cP6 trackModel) {
                        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                        NearbyPageType nearbyPageType = C1000010c1M.LIZ;
                        if (C1015350cQ6.LIZ.getEnableOutGrouponCheck()) {
                            C1015400cQB.LIZ(trackModel);
                        } else {
                            if (nearbyPageType == null) {
                                return;
                            }
                            C1015400cQB.LIZ(trackModel);
                        }
                    }
                });
                return arrayList;
            }

            @Override // X.InterfaceC1014890cPM
            public final void sendEvent(String eventName, JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, jsonObject, "com.bytedance.locallife.host.tracker.LifeTrackerService", "com.bytedance.locallife.host.tracker.LifeTrackerService", "sendEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }

            @Override // X.InterfaceC1014890cPM
            public final void sendEvent(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.bytedance.locallife.host.tracker.LifeTrackerService", "com.bytedance.locallife.host.tracker.LifeTrackerService", "sendEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public C16KB getLifeTradeService() {
        return LifeTradeService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1018910cVq getLifeUtilsService() {
        return new InterfaceC1018910cVq() { // from class: X.1Dni
            public static final Gson LIZIZ;

            @Override // X.InterfaceC1018910cVq
            public final Float getDensity() {
                return C1510400pIZ.LIZ();
            }

            @Override // X.InterfaceC1018910cVq
            public final Gson getGson() {
                Gson gson = LIZIZ;
                Intrinsics.checkNotNullExpressionValue(gson, "gson");
                return gson;
            }

            @Override // X.InterfaceC1019070cW6
            public final List<String> LJI() {
                return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.MAP_SERVICE.getValues());
            }

            static {
                Gson gsonLIZIZ;
                GsonProvider gsonProviderLIZIZ = GsonHolder.LIZIZ();
                if (gsonProviderLIZIZ == null || (gsonLIZIZ = gsonProviderLIZIZ.getGson()) == null) {
                    gsonLIZIZ = C02A8.LIZIZ();
                }
                LIZIZ = gsonLIZIZ;
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [X.1Dnh] */
            @Override // X.InterfaceC1018910cVq
            public final void LJIJJLI() {
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
                if (C2270841Dnj.LIZ) {
                    IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin2 = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                    if (iPluginServiceCreateIPluginServicebyMonsterPlugin2 != null && iPluginServiceCreateIPluginServicebyMonsterPlugin2.checkPluginInstalled("com.bytedance.aweme.map.plugin") && (iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) != null) {
                        Observable.create(new AOSubscribeS784S0100000_49(iPluginServiceCreateIPluginServicebyMonsterPlugin, 2)).subscribeOn(Schedulers.io()).subscribe();
                    }
                    C2270841Dnj.LIZ = false;
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (applicationContext != null) {
                    final ?? r3 = new InterfaceC2270811Dng() { // from class: X.1Dnh
                    };
                    IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin3 = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                    if (iPluginServiceCreateIPluginServicebyMonsterPlugin3 != null && iPluginServiceCreateIPluginServicebyMonsterPlugin3.needUpgradePlugin("com.bytedance.aweme.map.plugin")) {
                        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                        c2219431Bn0.LIZ = applicationContext;
                        c2219431Bn0.LIZIZ = "com.bytedance.aweme.map.plugin";
                        c2219431Bn0.LIZJ = true;
                        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.1Dne
                            public final /* synthetic */ C2270801Dnf LIZIZ = C2270801Dnf.LIZ;

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onFailed(String str, boolean z, int i) {
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                                C789140Uqj.LIZ(this, str, z, i);
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                                C789140Uqj.LIZIZ(this, str, z);
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final void onFailed(String str, boolean z) {
                                this.LIZIZ.getClass();
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final void onSuccess(String str, boolean z) {
                                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin4;
                                C2270801Dnf c2270801Dnf = this.LIZIZ;
                                InterfaceC2270811Dng interfaceC2270811Dng = r3;
                                c2270801Dnf.getClass();
                                if (interfaceC2270811Dng != null && (iPluginServiceCreateIPluginServicebyMonsterPlugin4 = OldPluginService.createIPluginServicebyMonsterPlugin(false)) != null) {
                                    Observable.create(new AOSubscribeS784S0100000_49(iPluginServiceCreateIPluginServicebyMonsterPlugin4, 2)).subscribeOn(Schedulers.io()).subscribe();
                                }
                            }
                        };
                        iPluginServiceCreateIPluginServicebyMonsterPlugin3.install(new C2219421Bmz(c2219431Bn0));
                        return;
                    }
                    IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin4 = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                    if (iPluginServiceCreateIPluginServicebyMonsterPlugin4 == null) {
                        return;
                    }
                    Observable.create(new AOSubscribeS784S0100000_49(iPluginServiceCreateIPluginServicebyMonsterPlugin4, 2)).subscribeOn(Schedulers.io()).subscribe();
                }
            }

            @Override // X.InterfaceC1018910cVq
            public final void LJIIZILJ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C207611165u.LIZ(new C1225040hsJ(params));
            }

            @Override // X.InterfaceC1018910cVq
            public final void LJJ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C207611165u.LIZ(new C895903Vi("awe_favorite_goods_action", params));
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1912430zl0 getLifeVideoService() {
        return new InterfaceC1912430zl0() { // from class: X.16Io
            @Override // X.InterfaceC1019070cW6
            public final List<String> LJI() {
                return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.VIDEO_PLAY_SERVICE.getValues());
            }

            @Override // X.InterfaceC1912430zl0
            public final PoiSimPlayerVideoView LJJIJLIJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new PoiSimPlayerVideoView(context);
            }

            @Override // X.InterfaceC1912430zl0
            public final void LJJJJI(Object event) {
                Aweme aweme;
                p pVar;
                int i;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C21629419e5) {
                    C21629419e5 c21629419e5 = (C21629419e5) event;
                    Object obj = c21629419e5.LIZIZ;
                    if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                        String strLIZ = p.LIZ(c21629419e5.LIZJ, aweme.getAid());
                        q qVar = q.a.LIZ;
                        if (qVar == null || (pVar = qVar.LIZJ(strLIZ)) == null) {
                            pVar = new p(aweme, new C0Y1C(1), strLIZ);
                        }
                        pVar.LJI = C0Y1L.LIZIZ().LIZ();
                        C0Y1L.LIZIZ().LIZLLL(null);
                        if (c21629419e5.LJIIIZ) {
                            i = 4;
                        } else {
                            i = 3;
                        }
                        pVar.LIZIZ = i;
                        pVar.LIZLLL = c21629419e5.LJFF;
                        qVar.LIZLLL(pVar, strLIZ);
                    }
                }
            }

            @Override // X.InterfaceC1912430zl0
            public final void LJJJJZ(BaseDitoModel<?> baseDitoModel, String str) {
                Aweme awemeById;
                Aweme aweme;
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(str)) != null) {
                    Object objLIZJ = null;
                    if (baseDitoModel != null) {
                        objLIZJ = baseDitoModel.LIZJ();
                    }
                    if ((objLIZJ instanceof Aweme) && (aweme = (Aweme) objLIZJ) != null) {
                        aweme.setUserDigg(awemeById.getUserDigg());
                        aweme.setStatistics(awemeById.getStatistics());
                        aweme.photosCurPos = awemeById.photosCurPos;
                    }
                }
            }

            @Override // X.InterfaceC1912430zl0
            public final BaseDitoModel<?> LJIILJJIL(DitoViewModel ditoViewModel, String str) {
                Object aid;
                boolean zAreEqual;
                Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                Iterator<T> it = C1912220zkf.LJ(ditoViewModel).iterator();
                while (true) {
                    aid = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    BaseDitoModel baseDitoModel = (BaseDitoModel) next;
                    if (baseDitoModel instanceof C16KA) {
                        Aweme aweme = (Aweme) baseDitoModel.LIZJ();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        zAreEqual = Intrinsics.areEqual(aid, str);
                    } else if (baseDitoModel instanceof C1009530cGi) {
                        Aweme aweme2 = (Aweme) baseDitoModel.LIZJ();
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        }
                        zAreEqual = Intrinsics.areEqual(aid, str);
                    } else {
                        continue;
                    }
                    if (zAreEqual) {
                        aid = next;
                        break;
                    }
                }
                return (BaseDitoModel) aid;
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    public InterfaceC1494380osj getNpthService() {
        return new InterfaceC1494380osj() { // from class: X.0ilS
            @Override // X.InterfaceC1494380osj
            public final void LIZIZ(String str) {
                Npth.removeTag(str);
            }

            @Override // X.InterfaceC1494380osj
            public final void ensureNotReachHere(Throwable th) {
                Ensure.ensureNotReachHere(th);
            }

            @Override // X.InterfaceC1494380osj
            public final void LIZ(String str, String str2) {
                Npth.addTag(str, str2);
            }

            @Override // X.InterfaceC1494380osj
            public final void ensureNotReachHere(Throwable th, String str) {
                Ensure.ensureNotReachHere(th, str);
            }

            @Override // X.InterfaceC1494380osj
            public final void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
                Ensure.ensureNotReachHere(th, str, map);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostService
    /* renamed from: getLifePoiDebugService, reason: collision with other method in class */
    public InterfaceC1914350zo6 mo591getLifePoiDebugService() {
        return getLifePoiDebugService();
    }

    private final C1915570zq4 getLifePoiDebugService() {
        return (C1915570zq4) this.lifePoiDebugService$delegate.getValue();
    }
}
