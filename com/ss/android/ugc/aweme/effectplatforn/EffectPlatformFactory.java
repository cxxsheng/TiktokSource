package com.ss.android.ugc.aweme.effectplatforn;

import X.C0GU1;
import X.C0U9C;
import X.C1280500jJl;
import X.C1345690l0u;
import X.C1765660vwH;
import X.C19785612Mp;
import X.C1GAI;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2315641Fdn;
import X.C2316291Feq;
import X.C2316521FfD;
import X.C2317371Fga;
import X.C708990Rkk;
import X.InterfaceC2211151BZe;
import X.InterfaceC2314641FcB;
import X.InterfaceC2314741FcL;
import X.InterfaceC2314811FcS;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.lifecycle.LifecycleOwner;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.android.ug.Log;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.property.EffectFileCacheOptiConfig;
import com.ss.android.ugc.aweme.property.EffectPreloadConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.ss.android.ugc.aweme.setting.CKExchangeDataOptimize;
import com.ss.android.ugc.aweme.setting.CKResourceEnableCacheBridge;
import com.ss.android.ugc.aweme.setting.EPFixParcelModel;
import com.ss.android.ugc.aweme.setting.EPFixParcelRequirements;
import com.ss.android.ugc.aweme.setting.EPFixParcelType;
import com.ss.android.ugc.aweme.setting.EffectPlatformEnablePreloadResource;
import com.ss.android.ugc.aweme.setting.EpByteBenchExtraParamsAB;
import com.ss.android.ugc.aweme.setting.EpJsonOptimizeAB;
import com.ss.android.ugc.aweme.setting.EpModelNameMappingAB;
import com.ss.android.ugc.aweme.setting.EpReadDavCache;
import com.ss.android.ugc.aweme.setting.EpRemoveDeviceInfo;
import com.ss.android.ugc.aweme.setting.EpSkipModelListRequestBlock;
import com.ss.android.ugc.aweme.setting.EpUploadCommonEvent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectBeanAb;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDData;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.xiaomi.clientreport.data.Config;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class EffectPlatformFactory implements IEffectPlatformFactory {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public static long LIZIZ;
    public static volatile EffectPlatformFactory LIZJ;

    public static EffectPlatformFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (EffectPlatformFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new EffectPlatformFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory
    public final String getAccessKey() {
        return C2268221DjV.LIZ().LJJZZIII().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory
    public final List<Host> getHosts() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Host("https://effect.snssdk.com"));
        return arrayList;
    }

    static {
        new AtomicLong(-1L);
        new AtomicLong(-1L);
        new AtomicInteger(-1);
        new AtomicInteger(-1);
    }

    public static IEffectPlatformFactory LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEffectPlatformFactory.class, false);
        if (serviceFromMap != null) {
            return (IEffectPlatformFactory) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory
    public final String getEffectChannel() {
        String element = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZJ();
        boolean z = C0U9C.LIZ;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        return element;
    }

    @Override // com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory
    public final C0GU1 create(EffectPlatformBuilder effectPlatformBuilder) {
        Intrinsics.checkNotNullParameter(effectPlatformBuilder, "effectPlatformBuilder");
        return create(effectPlatformBuilder, true);
    }

    @Override // com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory
    public final C0GU1 create(EffectConfiguration.Builder builder, Function1<? super EffectConfiguration, Unit> function1) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        EffectConfiguration effectConfigurationBuild = builder.build();
        if (function1 != null) {
            Intrinsics.checkNotNull(effectConfigurationBuild);
            function1.invoke(effectConfigurationBuild);
        }
        return new C2316521FfD(effectConfigurationBuild);
    }

    @Override // com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory
    public final C0GU1 create(EffectPlatformBuilder effectPlatformBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(effectPlatformBuilder, "effectPlatformBuilder");
        C2317371Fga.LIZLLL(z);
        EffectConfiguration.Builder builderCreateEffectConfigurationBuilder = createEffectConfigurationBuilder(effectPlatformBuilder, z);
        if (effectPlatformBuilder.getEffectFetcher() == null) {
            if (AlgorithmResourceManager.Companion.isInitialized()) {
                builderCreateEffectConfigurationBuilder.knEffectFetcher(new InterfaceC2314811FcS() { // from class: X.1Fd8
                    public final C2314861FcX LIZ = AlgorithmResourceManager.Companion.getInstance().LIZJ();

                    @Override // X.InterfaceC2314811FcS
                    public final C2314901Fcb<C2316131Fea> fetchEffect(C2301681EwN arguments) {
                        Intrinsics.checkNotNullParameter(arguments, "arguments");
                        TENativeLibsLoader.loadLibrary();
                        return this.LIZ.fetchEffect(arguments);
                    }
                });
            }
        } else {
            builderCreateEffectConfigurationBuilder.knEffectFetcher(effectPlatformBuilder.getEffectFetcher());
        }
        final C0GU1 c0gu1Create = create(builderCreateEffectConfigurationBuilder, AFLambdaS410S0000000_50.get$arr$(65));
        return new C0GU1() { // from class: X.0GU0
            public final /* synthetic */ C0GU1 a;

            @Override // X.C0GU1, X.C0GDR
            public final void LIZ(List<String> p0, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.LIZ(p0, map, iFetchEffectListByIdsListener);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LIZIZ(String str, String str2, IUpdateTagListener p2) {
                Intrinsics.checkNotNullParameter(p2, "p2");
                this.a.LIZIZ(str, str2, p2);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LIZJ(List p0, boolean z2, Map map, IFetchEffectListListener iFetchEffectListListener) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.LIZJ(p0, z2, map, iFetchEffectListListener);
            }

            @Override // X.C0GDR
            public final void LIZLLL(Effect effect) {
                this.a.LIZLLL(effect);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LJ(ProviderEffect p0, C1357710lKI p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                this.a.LJ(p0, p1);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LJFF(String str, IFetchResourceListener iFetchResourceListener) {
                this.a.LJFF(str, iFetchResourceListener);
            }

            @Override // X.C0GU1
            public final void LJI(LifecycleOwner lifecycleOwner) {
                this.a.LJI(lifecycleOwner);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LJII(String p0, Map<String, String> map, IFetchFavoriteList p2) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p2, "p2");
                this.a.LJII(p0, map, p2);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LJIIIIZZ(String str, List<String> list, String str2, IIsTagNeedUpdatedListener p3) {
                Intrinsics.checkNotNullParameter(p3, "p3");
                this.a.LJIIIIZZ(str, list, str2, p3);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LJIIIZ(IModFavoriteList p3, String p0, List p1, boolean z2) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                Intrinsics.checkNotNullParameter(p3, "p3");
                this.a.LJIIIZ(p3, p0, p1, z2);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LJIIJ(int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener, String p0, String str, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.LJIIJ(i, i2, iFetchPanelInfoListener, p0, str, z2, z3);
            }

            @Override // X.C0GDR
            public final void LJIIJJI(String effectId, Map<String, String> map, IFetchEffectListener iFetchEffectListener) {
                Intrinsics.checkNotNullParameter(effectId, "effectId");
                this.a.LJIIJJI(effectId, map, iFetchEffectListener);
            }

            @Override // X.C0GDR
            public final void LJIIL(Effect effect) {
                this.a.LJIIL(effect);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void LJIILIIL(String p0, boolean z2, String str, int i, int i2, int i3, String str2, boolean z3, boolean z4, IFetchPanelInfoListener iFetchPanelInfoListener) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.LJIILIIL(p0, z2, str, i, i2, i3, str2, z3, z4, iFetchPanelInfoListener);
            }

            @Override // X.C0GU1
            public final void LJIILJJIL(String p0, String str, int i, int i2, String str2, IFetchCategoryEffectListener p6) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p6, "p6");
                this.a.LJIILJJIL(p0, str, i, i2, str2, p6);
            }

            @Override // X.C0GDR
            public final void LJIILL(String panel, boolean z2, IFetchEffectChannelListener listener) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJIILL(panel, z2, listener);
            }

            @Override // X.C0GDR
            public final void LJIILLIIL(Effect effect, boolean z2, IFetchEffectListener iFetchEffectListener) {
                this.a.LJIILLIIL(effect, z2, iFetchEffectListener);
            }

            @Override // X.C0GU1
            public final void LJIIZILJ(String str, String str2, C413290G2i c413290G2i) {
                this.a.LJIIZILJ(str, str2, c413290G2i);
            }

            @Override // X.C0GU1
            public final void LJIJ(String p0, boolean z2, IFetchPanelInfoListener iFetchPanelInfoListener) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.LJIJ(p0, z2, iFetchPanelInfoListener);
            }

            @Override // X.C0GDR
            public final void LJIJJLI(String panel) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                this.a.LJIJJLI(panel);
            }

            @Override // X.C0GDR
            public final void LJIL(Effect effect, IFetchEffectListener iFetchEffectListener) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                this.a.LJIL(effect, iFetchEffectListener);
            }

            @Override // X.C0GU1
            public final void LJJI(String p0, boolean z2, IFetchEffectChannelListener p2) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p2, "p2");
                this.a.LJJI(p0, false, p2);
            }

            @Override // X.C0GU1
            public final void LJJIFFI(String p0, ICheckChannelListener p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                this.a.LJJIFFI(p0, p1);
            }

            @Override // X.C0GU1
            public final void LJJII(boolean z2, Effect p1, String p2) {
                Intrinsics.checkNotNullParameter(p1, "p1");
                Intrinsics.checkNotNullParameter(p2, "p2");
                this.a.LJJII(z2, p1, p2);
            }

            @Override // X.C0GDR
            public final void LJJIII(String creationId, String imageUri, String word, Integer num, Integer num2, C0GDO listener) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                Intrinsics.checkNotNullParameter(word, "word");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJIII(creationId, imageUri, word, num, num2, listener);
            }

            @Override // X.C0GU1
            public final void LJJIIZ(int i, int i2, int i3, C413300G2j c413300G2j, String str, String str2, String str3, Map map, boolean z2) {
                this.a.LJJIIZ(i, i2, i3, c413300G2j, str, str2, str3, map, z2);
            }

            @Override // X.C0GU1
            public final void LJJIIZI(List<Effect> list, IFetchEffectListListener iFetchEffectListListener) {
                this.a.LJJIIZI(list, iFetchEffectListListener);
            }

            @Override // X.C0GDR
            public final void LJJIJ(String panel, C412910G0w c412910G0w) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                this.a.LJJIJ(panel, c412910G0w);
            }

            @Override // X.C0GU1
            public final void LJJIJIIJI(long j, Map<String, String> map, IEffectPlatformBaseListener<GetCustomizedEffectIDData> iEffectPlatformBaseListener) {
                this.a.LJJIJIIJI(j, map, iEffectPlatformBaseListener);
            }

            @Override // X.C0GU1
            public final void LJJIJIIJIL(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.LJJIJIIJIL(p0);
            }

            @Override // X.C0GU1
            public final void LJJIJIL(long j, List list, C1877040ypv c1877040ypv) {
                this.a.LJJIJIL(j, list, c1877040ypv);
            }

            @Override // X.C0GDR
            public final void LJJIJL(int i, int i2, int i3, IFetchCategoryEffectListener listener, String panel, String str, String str2, boolean z2) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJIJL(i, i2, i3, listener, panel, str, str2, z2);
            }

            @Override // X.C0GU1
            public final void LJJIJLIJ(Map map, C1FGV c1fgv) {
                this.a.LJJIJLIJ(map, c1fgv);
            }

            @Override // X.C0GDR
            public final void LJJIL(String str, String str2, int i, int i2, C0GDM listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJIL(str, str2, i, i2, listener);
            }

            @Override // X.C0GDR
            public final boolean LJJIZ(String panel) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                return this.a.LJJIZ(panel);
            }

            @Override // X.C0GDR
            public final void LJJJ(String keyWord, String str, int i, int i2, String str2, C0GDN listener) {
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJ(keyWord, str, i, i2, str2, listener);
            }

            @Override // X.C0GDR
            public final void LJJJI(int i, int i2, IFetchPanelInfoListener listener, String panel, String str, boolean z2, boolean z3, boolean z4) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJI(i, i2, listener, panel, str, z2, z3, z4);
            }

            @Override // X.C0GDR
            public final void LJJJIL(IFetchEffectChannelListener listener, String panel, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJIL(listener, panel, z2, z3);
            }

            @Override // X.C0GDR
            public final void LJJJJ(InterfaceC1379040lsh interfaceC1379040lsh, InfoStickerEffect sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                this.a.LJJJJ(interfaceC1379040lsh, sticker);
            }

            @Override // X.C0GDR
            public final boolean LJJJJI(List<String> requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                return this.a.LJJJJI(requirements);
            }

            @Override // X.C0GDR
            public final void LJJJJIZL(String str, Map<String, String> map, IEffectPlatformBaseListener<RecommendSearchWordsResponse> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJJIZL(str, map, listener);
            }

            @Override // X.C0GDR
            public final boolean LJJJJJ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return this.a.LJJJJJ(effect);
            }

            @Override // X.C0GU1
            public final void LJJJJJL(long j, String str, String str2, C1392720mEl c1392720mEl) {
                this.a.LJJJJJL(j, str, str2, c1392720mEl);
            }

            @Override // X.C0GU1
            public final String LJJJJL(long j, String str, String str2, String str3, boolean z2, String str4, C2316901Ffp c2316901Ffp, Map map, String[] strArr, String[] strArr2, C0GU3 c0gu3) {
                return this.a.LJJJJL(j, str, str2, str3, z2, str4, c2316901Ffp, map, strArr, strArr2, c0gu3);
            }

            @Override // X.C0GDR
            public final boolean LJJJJLI(String modelNames) {
                Intrinsics.checkNotNullParameter(modelNames, "modelNames");
                return this.a.LJJJJLI(modelNames);
            }

            @Override // X.C0GU1
            public final String LJJJJLL(long j, String str, String str2, String str3, String str4, C2316901Ffp c2316901Ffp, Map map, IEffectPlatformUploadListener iEffectPlatformUploadListener) {
                return this.a.LJJJJLL(j, str, str2, str3, str4, c2316901Ffp, map, iEffectPlatformUploadListener);
            }

            @Override // X.C0GDR
            public final void LJJJJZ(String str, String searchId, int i, int i2, String keyword, Map extraParams, ISearchEffectListenerV2 listener) {
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJJZ(str, searchId, i, i2, keyword, extraParams, listener);
            }

            @Override // X.C0GDR
            public final void LJJJJZI(String panel, int i, int i2, Map<String, String> map, IEffectPlatformBaseListener<QueryInfoStickerResponse> iEffectPlatformBaseListener) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                this.a.LJJJJZI(panel, i, i2, map, iEffectPlatformBaseListener);
            }

            @Override // X.C0GDR
            public final void LJJJLIIL(int i, String creationId, String imageUri, Integer num, Integer num2, C0GDJ listener) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJLIIL(i, creationId, imageUri, num, num2, listener);
            }

            @Override // X.C0GDR
            public final void LJJJLL(String panel, int i, int i2, Map<String, String> map, IEffectPlatformBaseListener<QueryInfoStickerResponse> iEffectPlatformBaseListener) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                this.a.LJJJLL(panel, i, i2, map, iEffectPlatformBaseListener);
            }

            @Override // X.C0GDR
            public final void LJJJLZIJ(Effect effect, IFetchEffectListener listener) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJLZIJ(effect, listener);
            }

            @Override // X.C0GDR
            public final void LJJJZ(String panel, String str, int i, Map map, ICheckChannelListener listener) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJJZ(panel, str, i, map, listener);
            }

            @Override // X.C0GU1
            public final void LJJL(long j, Map map, C2238031Cbu c2238031Cbu) {
                this.a.LJJL(j, map, c2238031Cbu);
            }

            @Override // X.C0GDR
            public final void LJJLI(IFetchEffectChannelListener listener, String panel, Map map, boolean z2) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(map, "map");
                this.a.LJJLI(listener, panel, map, z2);
            }

            @Override // X.C0GU1
            public final void LJJLIIIIJ(List<String> p0, Map<String, String> map, IFetchEffectListByIdsListener p2) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p2, "p2");
                this.a.LJJLIIIIJ(p0, map, p2);
            }

            @Override // X.C0GU1
            public final void LJJLIIIJ(String p0, IFetchEffectChannelListener p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                this.a.LJJLIIIJ(p0, p1);
            }

            @Override // X.C0GDR
            public final void LJJLIIIJILLIZJL(int i, int i2, int i3, IFetchCategoryEffectListener listener, String panel, String str, String str2, Map map, boolean z2) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a.LJJLIIIJILLIZJL(i, i2, i3, listener, panel, str, str2, map, z2);
            }

            @Override // X.C0GU1
            public final void clearCache(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.clearCache(p0);
            }

            @Override // X.C0GU1, X.C0GDR
            public final void destroy() {
                this.a.destroy();
            }

            @Override // X.C0GDR
            public final void downloadEffect(String effectId, IFetchEffectListener iFetchEffectListener) {
                Intrinsics.checkNotNullParameter(effectId, "effectId");
                this.a.downloadEffect(effectId, iFetchEffectListener);
            }

            @Override // X.C0GDR
            public final void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener) {
                this.a.fetchEffect(effect, iFetchEffectListener);
            }

            @Override // X.C0GDR
            public final EffectConfiguration getEffectConfiguration() {
                return this.a.getEffectConfiguration();
            }

            @Override // X.C0GU1, X.C0GDR
            public final EffectManager getEffectManager() {
                return this.a.getEffectManager();
            }

            @Override // X.C0GU1
            public final void removeListener() {
                this.a.removeListener();
            }

            {
                this.a = this.b;
            }

            @Override // X.C0GDR
            public final boolean LJIJI(Effect effect) {
                return LJJIIJZLJL(effect, false, false);
            }

            @Override // X.C0GDR
            public final boolean LJIJJ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return LJJ(effect, false, false);
            }

            @Override // X.C0GU1
            public final boolean LJJIIJ(Effect effect) {
                TENativeLibsLoader.loadLibrary();
                return this.b.LJJIIJ(effect);
            }

            @Override // X.C0GDR
            public final boolean LJJ(Effect effect, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                TENativeLibsLoader.loadLibrary();
                return this.b.LJJ(effect, z2, z3);
            }

            @Override // X.C0GDR
            public final boolean LJJIIJZLJL(Effect effect, boolean z2, boolean z3) {
                TENativeLibsLoader.loadLibrary();
                return this.b.LJJIIJZLJL(effect, z2, z3);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory
    public final EffectConfiguration.Builder createEffectConfigurationBuilder(final EffectPlatformBuilder effectPlatformBuilder, boolean z) {
        String serverDeviceId;
        Intrinsics.checkNotNullParameter(effectPlatformBuilder, "effectPlatformBuilder");
        if (effectPlatformBuilder.getContext() != null) {
            if (effectPlatformBuilder.getRegion() == null) {
                effectPlatformBuilder.setRegion(C1GAI.LJ(3));
            }
            if (effectPlatformBuilder.getAccessKey() == null) {
                effectPlatformBuilder.setAccessKey(C2268221DjV.LIZ().LJJZZIII().LIZIZ());
            }
            if (effectPlatformBuilder.getCacheDir() == null) {
                effectPlatformBuilder.setCacheDir(C2316521FfD.c);
            }
            if (Intrinsics.areEqual(effectPlatformBuilder.getCacheDir(), C2316521FfD.c)) {
                effectPlatformBuilder.setEffectMaxCacheSize(ABManager.getInstance().getIntValue(true, "creative_tool_effect_cache_threshold", 31744, 800) * Config.DEFAULT_MAX_FILE_LENGTH);
            }
            if (effectPlatformBuilder.getSdkVersion() == null) {
                C2268221DjV.LIZ().LJJZZIII().getEffectSDKVersion();
                effectPlatformBuilder.setSdkVersion(BuildConfig.VERSION_NAME);
            }
            if (effectPlatformBuilder.getChannel() == null) {
                String element = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZJ();
                boolean z2 = C0U9C.LIZ;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                effectPlatformBuilder.setChannel(element);
            }
            if (effectPlatformBuilder.getAppVersion() == null) {
                effectPlatformBuilder.setAppVersion(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
            }
            if (effectPlatformBuilder.getAppID() == null) {
                String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
                Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
                effectPlatformBuilder.setAppID(strLJJLIIIJJIZ);
            }
            if (effectPlatformBuilder.getAppLanguage() == null) {
                effectPlatformBuilder.setAppLanguage("zh-Hans");
            }
            if (effectPlatformBuilder.getSystemLanguage() == null) {
                effectPlatformBuilder.setSystemLanguage(Locale.CHINA.getLanguage());
            }
            if (effectPlatformBuilder.getRetryCount() == null) {
                effectPlatformBuilder.setRetryCount(1);
            }
            if (effectPlatformBuilder.getHosts() == null) {
                effectPlatformBuilder.setHosts(getHosts());
            }
            if (effectPlatformBuilder.getEffectNetWorker() == null) {
                effectPlatformBuilder.setEffectNetWorker(new C19785612Mp());
            }
            if (effectPlatformBuilder.getExecutorService() == null) {
                effectPlatformBuilder.setExecutorService(ThreadPoolHelper.getIOExecutor());
            }
            if (z && effectPlatformBuilder.getCyCode() == null) {
                effectPlatformBuilder.setCyCode(C1GAI.LIZ(3));
                C1345690l0u.LIZ = effectPlatformBuilder.getCyCode();
            }
            if (effectPlatformBuilder.getJsonConverter() == null) {
                effectPlatformBuilder.setJsonConverter(C1280500jJl.LIZ());
            }
            if (effectPlatformBuilder.getRequestStrategy() == null) {
                effectPlatformBuilder.setRequestStrategy(2);
            }
            if (effectPlatformBuilder.getEffectMaxCacheSize().longValue() <= 0) {
                effectPlatformBuilder.setEffectMaxCacheSize(838860800L);
            }
            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().fixEffectContextLeak()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("builder#context: ");
                sb.append(effectPlatformBuilder.getContext());
                sb.append(", isActivity: ");
                sb.append(effectPlatformBuilder.getContext() instanceof Activity);
                sb.append(", fix leak!");
                Log.d("EffectPlatformFactory", StringBuilderCache.release(sb));
                effectPlatformBuilder.setContext(effectPlatformBuilder.getContext().getApplicationContext());
            }
            int i = Keva.getRepo("ab_repo_cold_boot").getInt("io_pool_size_repo", 0);
            if (1 > i || i >= 5) {
                i = 5;
            }
            ModelConfigArbiter.Companion.setSkipRequestAB(EpSkipModelListRequestBlock.isEnabled());
            EffectRequestUtil.INSTANCE.setRemoveDeviceInfo(EpRemoveDeviceInfo.isEnabled());
            DataExchangeUtil.INSTANCE.setEnableOptimize(CKExchangeDataOptimize.isEnabled());
            EffectBeanAb effectBeanAb = EffectBeanAb.INSTANCE;
            effectBeanAb.setFixEffectParcelRequirements(EPFixParcelRequirements.isEnabled());
            effectBeanAb.setFixEffectParcelTypes(EPFixParcelType.isEnabled());
            effectBeanAb.setFixEffectModelNames(EPFixParcelModel.isEnabled());
            EffectFileCacheOptiConfig.LIZ();
            C2315641Fdn.LJ = new InterfaceC2314741FcL() { // from class: X.1FcK
                @Override // X.InterfaceC2314741FcL
                public final void LIZ() {
                    CreativeMonitorExperiment.LIZLLL(null, 1, "newep so load failed!!!");
                }
            };
            EffectConfiguration.Builder builder = new EffectConfiguration.Builder();
            builder.accessKey(effectPlatformBuilder.getAccessKey());
            builder.channel(effectPlatformBuilder.getChannel());
            builder.sdkVersion(effectPlatformBuilder.getSdkVersion());
            builder.appVersion(effectPlatformBuilder.getAppVersion());
            builder.platform("android");
            builder.deviceType(Build.MODEL);
            builder.JsonConverter(effectPlatformBuilder.getJsonConverter());
            builder.monitorService(new C1765660vwH());
            if (AppLog.getServerDeviceId() == null) {
                serverDeviceId = "0";
            } else {
                serverDeviceId = AppLog.getServerDeviceId();
            }
            builder.deviceId(serverDeviceId);
            builder.appID(effectPlatformBuilder.getAppID());
            builder.appLanguage(effectPlatformBuilder.getAppLanguage());
            builder.sysLanguage(effectPlatformBuilder.getSystemLanguage());
            builder.iop("", "", effectPlatformBuilder.getCyCode());
            Integer retryCount = effectPlatformBuilder.getRetryCount();
            Intrinsics.checkNotNullExpressionValue(retryCount, "getRetryCount(...)");
            builder.retryCount(retryCount.intValue());
            builder.effectDir(effectPlatformBuilder.getCacheDir());
            builder.effectNetWorker(effectPlatformBuilder.getEffectNetWorker());
            builder.region(effectPlatformBuilder.getRegion());
            builder.hosts(effectPlatformBuilder.getHosts());
            builder.context(effectPlatformBuilder.getContext());
            builder.executor(effectPlatformBuilder.getExecutorService());
            builder.threadCoreSize(i);
            builder.knEffectFetcher(effectPlatformBuilder.getEffectFetcher());
            Integer requestStrategy = effectPlatformBuilder.getRequestStrategy();
            Intrinsics.checkNotNullExpressionValue(requestStrategy, "getRequestStrategy(...)");
            builder.requestStrategy(requestStrategy.intValue());
            Long effectMaxCacheSize = effectPlatformBuilder.getEffectMaxCacheSize();
            Intrinsics.checkNotNullExpressionValue(effectMaxCacheSize, "getEffectMaxCacheSize(...)");
            builder.effectMaxCacheSize(effectMaxCacheSize.longValue());
            builder.abInsertHead(effectPlatformBuilder.isInsertHead());
            String[] insertHeadPanels = effectPlatformBuilder.getInsertHeadPanels();
            if (insertHeadPanels == null) {
                insertHeadPanels = new String[0];
            }
            builder.abInsertHeadPanels(insertHeadPanels);
            builder.objIdConversionConfig(new C2316291Feq());
            builder.preloadReadEnable(EffectPlatformEnablePreloadResource.open());
            builder.osVersion(Build.VERSION.RELEASE);
            builder.mobControl(EpUploadCommonEvent.isEnabled());
            builder.modelMapping(EpModelNameMappingAB.isEnabled());
            builder.enableAsyncMarkUse(true);
            builder.ignoreCacheModifiedTime(true);
            builder.enablePredictCacheClear(false);
            builder.enableCKCache(CKResourceEnableCacheBridge.isEnabled());
            builder.enableEpReadDavCache(EpReadDavCache.isEnable());
            builder.jsonOptimizeType(EpJsonOptimizeAB.optimizeType());
            C708990Rkk c708990Rkk = new C708990Rkk();
            c708990Rkk.LIZ = EffectPreloadConfig.LIZ().getEffectPreloadFactor().getMaxDownloadTaskSize();
            c708990Rkk.LIZIZ = EffectPreloadConfig.LIZ().getEffectPreloadFactor().getMaxPreloadTaskSize();
            c708990Rkk.LIZJ = EffectPreloadConfig.LIZ().getPreloadLimitFactor();
            builder.taskManagerConfig(c708990Rkk);
            builder.networkType(new InterfaceC2314641FcB() { // from class: X.1Fgu
                @Override // X.InterfaceC2314641FcB
                public final String LIZ() {
                    Context applicationContext;
                    if (effectPlatformBuilder.getContext() != null && (applicationContext = effectPlatformBuilder.getContext().getApplicationContext()) != null) {
                        String networkAccessType = NetworkUtils.getNetworkAccessType(NetworkUtils.getNetworkTypeFast(applicationContext));
                        Intrinsics.checkNotNull(networkAccessType);
                        return networkAccessType;
                    }
                    return "";
                }
            });
            builder.extraParams(new InterfaceC2211151BZe() { // from class: X.1Fhv
                @Override // X.InterfaceC2211151BZe
                public final Map<String, String> getExtraParams() {
                    String str;
                    if (EpByteBenchExtraParamsAB.isEnabled() && System.currentTimeMillis() - EffectPlatformFactory.LIZIZ > 60000) {
                        int intSafely = DataTransferHelperKt.toIntSafely(effectPlatformBuilder.getAppID());
                        if (intSafely == 0) {
                            intSafely = 1128;
                        }
                        InterfaceC1778310wGg interfaceC1778310wGgLIZIZ = C1787420wVN.LIZJ().LIZIZ(intSafely);
                        HashMap<String, String> map = new HashMap<>();
                        interfaceC1778310wGgLIZIZ.LJIJ(map);
                        EffectPlatformFactory.LIZ.put("bytebench_param", FormatExtensionKtKt.toJSONString(map));
                        EffectPlatformFactory.LIZIZ = System.currentTimeMillis();
                    }
                    ConcurrentHashMap<String, String> concurrentHashMap = EffectPlatformFactory.LIZ;
                    if (NetworkUtils.isWifiFast(C2317371Fga.LIZ)) {
                        str = "wifi";
                    } else {
                        str = "4g";
                    }
                    concurrentHashMap.put("ac", str);
                    return concurrentHashMap;
                }
            });
            Intrinsics.checkNotNull(builder);
            return builder;
        }
        "context is null.".toString();
        throw new IllegalArgumentException("context is null.");
    }
}
