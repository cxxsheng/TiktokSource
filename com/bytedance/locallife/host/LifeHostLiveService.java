package com.bytedance.locallife.host;

import X.C16M8;
import X.C16VP;
import X.InterfaceC1490600omd;
import X.InterfaceC1677370tds;
import X.InterfaceC2320731Fm0;
import X.InterfaceC2321171Fmi;
import X.InterfaceC2340311GcU;
import X.InterfaceC2343791Gi6;
import X.InterfaceC2343801Gi7;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.IGXRegisterCenter;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.host.growth.ILifeUserGrowthService;
import com.bytedance.locallife.host.virgo.LifeVirgoService;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineRegisterCenter;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateInfoSource;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poi.service.IGXDevTool;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailServiceImpl;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LifeHostLiveService implements ILifeLiveHostService {
    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public void initialize() {
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public InterfaceC1490600omd getLifeGoodsDetailService() {
        return new InterfaceC1490600omd() { // from class: X.0omU
            @Override // X.InterfaceC1490600omd
            public final void LIZJ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                GoodsDetailServiceImpl.LJFF().LJ(activity, null);
            }

            @Override // X.InterfaceC1490600omd
            public final void LJFF(Activity activity, DetailEnterPage detailEnterPage) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                GoodsDetailServiceImpl.LJFF().LIZLLL(activity, null, detailEnterPage);
            }

            @Override // X.InterfaceC1490600omd
            public final boolean LIZIZ(PoiBizCode bizCode, DetailEnterPage detailEnterPage) {
                Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                return GoodsDetailServiceImpl.LJFF().LIZIZ(bizCode, detailEnterPage);
            }

            @Override // X.InterfaceC1490600omd
            public final Object LIZLLL(Uri uri, String uniqueKey, boolean z) {
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                return PoiServiceImpl.LLJJJJLIIL().LIZLLL(uri, uniqueKey, z);
            }

            @Override // X.InterfaceC1490600omd
            public final boolean LIZ(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
                return GoodsDetailServiceImpl.LJFF().LIZ(bizCode, activityId, detailEnterPage, params);
            }

            @Override // X.InterfaceC1490600omd
            public final void LJ(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, boolean z) {
                Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
                GoodsDetailServiceImpl.LJFF().LIZJ(bizCode, activityId, detailEnterPage, params, z, null);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public InterfaceC1677370tds getLifeLiveAdaptService() {
        return new InterfaceC1677370tds() { // from class: X.0tdr
            @Override // X.InterfaceC1677370tds
            public final boolean LIZIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                List<Class> allLiveActivity = LiveHostOuterService.LJ().getAllLiveActivity();
                if (allLiveActivity == null) {
                    return false;
                }
                Iterator<Class> it = allLiveActivity.iterator();
                while (it.hasNext()) {
                    if (it.next().isInstance(activity)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC1677370tds
            public final void LIZJ(View view, Map<String, ? extends Object> map) {
                HybridCard hybridCard;
                if ((view instanceof HybridCard) && (hybridCard = (HybridCard) view) != null) {
                    hybridCard.load(null, map);
                }
            }

            @Override // X.InterfaceC1677370tds
            public final HybridCard LIZ(Context context, Uri uri, final Function2 onloadFail, final Function0 onLoadSuccess) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(onloadFail, "onloadFail");
                Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
                return LiveOuterService.LLLLLLIL().LLF().LIZIZ(context, uri, new CommonLifecycle() { // from class: X.0PsI
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        super.onLoadSuccess(view);
                        onLoadSuccess.invoke();
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str, String str2) {
                        super.onLoadFail(view, str, str2);
                        onloadFail.invoke(str, str2);
                    }
                });
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public InterfaceC2320731Fm0 getLifeLiveDslService() {
        return new InterfaceC2320731Fm0() { // from class: X.1Flv
            @Override // X.InterfaceC2320731Fm0
            public final boolean LIZ() {
                Hive.INSTANCE.getClass();
                return Hive.LIZJ("m.l.plugin.life_live_dsl");
            }

            @Override // X.InterfaceC2320731Fm0
            public final void LIZIZ(final Function1<? super InterfaceC2320871FmE, Unit> instanceCallback) {
                Intrinsics.checkNotNullParameter(instanceCallback, "instanceCallback");
                C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IGXEngineTemplateInfoSource.class).LIZIZ(true);
                c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.1Flw
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                    public final void onSuccess(Object obj, String str) {
                        final IGXEngineTemplateInfoSource iGXEngineTemplateInfoSource = (IGXEngineTemplateInfoSource) obj;
                        instanceCallback.invoke(new InterfaceC2320871FmE() { // from class: X.1Flz
                            @Override // X.InterfaceC2320871FmE
                            public final void LIZ(String templateId) {
                                Intrinsics.checkNotNullParameter(templateId, "templateId");
                                iGXEngineTemplateInfoSource.LIZ(templateId);
                            }
                        });
                    }
                });
                c2320431FlWLIZIZ.LIZJ();
            }

            @Override // X.InterfaceC2320731Fm0
            public final void LIZJ(final Function1<? super IGXRegisterCenter, Unit> instanceCallback) {
                Intrinsics.checkNotNullParameter(instanceCallback, "instanceCallback");
                C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IGXEngineRegisterCenter.class).LIZIZ(true);
                c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0JcS
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                    public final void onSuccess(Object obj, String str) {
                        instanceCallback.invoke(obj);
                    }
                });
                c2320431FlWLIZIZ.LIZJ();
            }

            @Override // X.InterfaceC2320731Fm0
            public final void LIZLLL(final Function1<? super IGXTemplateEngine, Unit> instanceCallback) {
                Intrinsics.checkNotNullParameter(instanceCallback, "instanceCallback");
                C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IGXEngineTemplateEngine.class).LIZIZ(true);
                c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0JcQ
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                    public final void onSuccess(Object obj, String str) {
                        instanceCallback.invoke(obj);
                    }
                });
                c2320431FlWLIZIZ.LIZJ();
            }

            @Override // X.InterfaceC2320731Fm0
            public final void LJ(final Function0 successCallback, final Function2 failCallback) {
                Intrinsics.checkNotNullParameter(successCallback, "successCallback");
                Intrinsics.checkNotNullParameter(failCallback, "failCallback");
                PluginLoadTask plugin = Hive.INSTANCE.getPlugin("m.l.plugin.life_live_dsl");
                plugin.LIZ();
                plugin.LIZIZ(true);
                plugin.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.14Pr
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                    public final void onSuccess(String str) {
                        successCallback.invoke();
                    }
                }).addOnFail(new PluginLoadFailCallback() { // from class: X.0JgU
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                        PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final void onFail(String str, int i) {
                        Function2<String, Integer, Unit> function2 = failCallback;
                        Intrinsics.checkNotNull(str);
                        function2.invoke(str, Integer.valueOf(i));
                    }
                }).requireByUser("life_live_dsl_plugin");
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public InterfaceC2343791Gi6 getLifeLivePluginJsbService() {
        return new InterfaceC2343791Gi6() { // from class: X.1Gi4
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public C16VP getLifeLivedebugService() {
        return new C16VP() { // from class: X.1Fmq
            @Override // X.C16VP
            public final void clearDebugData() {
                ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).clearDebugData();
            }

            @Override // X.C16VP
            public final boolean getEnterDebugEnable() {
                return ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).getEnterDebugEnable();
            }

            @Override // X.C16VP
            public final boolean isPPEEnable() {
                IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
                if (iPoiDebugService == null || !iPoiDebugService.isPPEEnable()) {
                    return false;
                }
                return true;
            }

            @Override // X.C16VP
            public final JSONObject getParams(String str) {
                return ((IGXDevTool) ServiceManager.get().getService(IGXDevTool.class)).getParams(str);
            }

            @Override // X.C16VP
            public final void autoConnect(Context context, JSONObject params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                ((IGXDevTool) ServiceManager.get().getService(IGXDevTool.class)).autoConnect(context, params);
            }

            @Override // X.C16VP
            public final void showLiveLifeDebugDialogFragment(Context context, String uniqueKey) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).showLiveLifeDebugDialogFragment(context, uniqueKey);
            }

            @Override // X.C16VP
            public final void addDebugData(String uniqueKey, String type, String name, String str, Object obj) {
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(name, "name");
                ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(uniqueKey, type, name, str, obj);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public InterfaceC2321171Fmi getLifeNitaService() {
        return new InterfaceC2321171Fmi() { // from class: X.1BKj
            @Override // X.InterfaceC2321171Fmi
            public final void LIZ(String viewTag, int[] layoutArray) {
                Intrinsics.checkNotNullParameter(viewTag, "viewTag");
                Intrinsics.checkNotNullParameter(layoutArray, "layoutArray");
                Nita.INSTANCE.addNitaView(new C2207291BKi(viewTag, layoutArray));
            }

            @Override // X.InterfaceC2321171Fmi
            public final void LIZJ(int i, Context context, String viewTag) {
                Intrinsics.checkNotNullParameter(viewTag, "viewTag");
                Nita.INSTANCE.preCreateView(viewTag, i, context);
            }

            @Override // X.InterfaceC2321171Fmi
            public final boolean LJ(int i, Context context, String viewTag) {
                Intrinsics.checkNotNullParameter(viewTag, "viewTag");
                Nita.INSTANCE.getClass();
                return Nita.LJIIJJI(i, context, viewTag);
            }

            @Override // X.InterfaceC2321171Fmi
            public final View LIZIZ(Activity context, int i, String viewTag) {
                Intrinsics.checkNotNullParameter(viewTag, "viewTag");
                Intrinsics.checkNotNullParameter(context, "context");
                return Nita.INSTANCE.getNitaView(viewTag).getView(i, context, false);
            }

            @Override // X.InterfaceC2321171Fmi
            public final void LIZLLL(int i, String viewTag, View view) {
                Intrinsics.checkNotNullParameter(viewTag, "viewTag");
                Intrinsics.checkNotNullParameter(view, "view");
                Nita.INSTANCE.getClass();
                Nita.LJIILLIIL(i, viewTag, view);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public ILifeUserGrowthService getLifeUserGrowthService() {
        return new ILifeUserGrowthService() { // from class: X.1GcM
            @Override // com.bytedance.locallife.host.growth.ILifeUserGrowthService
            public final Map<String, String> LIZ(ILifeUserGrowthService.SaaSTraceBizTag key) {
                TraceBizTag traceBizTag;
                Intrinsics.checkNotNullParameter(key, "key");
                switch (C2340241GcN.LIZ[key.ordinal()]) {
                    case 1:
                        traceBizTag = TraceBizTag.POI_DETAIL;
                        break;
                    case 2:
                        traceBizTag = TraceBizTag.PRODUCT_DETAIL;
                        break;
                    case 3:
                        traceBizTag = TraceBizTag.LIVE_SHELF;
                        break;
                    case 4:
                        traceBizTag = TraceBizTag.LIVE_EXPLAIN_CARD;
                        break;
                    case 5:
                        traceBizTag = TraceBizTag.LIVE_SHARE;
                        break;
                    case 6:
                        traceBizTag = TraceBizTag.LIVE_COLLECT;
                        break;
                    case 7:
                        traceBizTag = TraceBizTag.LIVE_AUTO_DRAW;
                        break;
                    case 8:
                        traceBizTag = TraceBizTag.MALL_DIAMOND;
                        break;
                    case 9:
                        traceBizTag = TraceBizTag.MALL_FEED;
                        break;
                    case 10:
                        traceBizTag = TraceBizTag.NEARBY_FEED;
                        break;
                    case 11:
                        traceBizTag = TraceBizTag.MALL_HOME_PAGE;
                        break;
                    default:
                        traceBizTag = TraceBizTag.POI_DETAIL;
                        break;
                }
                Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(traceBizTag);
                if (mapLIZ == null) {
                    return new LinkedHashMap();
                }
                return mapLIZ;
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public InterfaceC2343801Gi7 getLifeUserInteractService() {
        return new InterfaceC2343801Gi7() { // from class: X.1Gi5
        };
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public InterfaceC2340311GcU getLifeVirgoService() {
        return LifeVirgoService.LIZ;
    }

    @Override // com.bytedance.locallife.host.ILifeLiveHostService
    public C16M8 getLiveFloatWindowService() {
        return new C16M8() { // from class: X.0ajs
            @Override // X.C16M8
            public final void LJFF() {
                FloatWindowHelper.LJI();
            }

            @Override // X.C16M8
            public final Integer getFloatWindowBottomMargin() {
                return FloatWindowHelper.LIZ();
            }

            @Override // X.C16M8
            public final boolean isFloatWindowShowing() {
                return FloatWindowHelper.LIZJ();
            }

            @Override // X.C16M8
            public final boolean LIZIZ() {
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LIZIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.C16M8
            public final boolean LJIILIIL() {
                if (LiveAdOuterService.LJIIL().LJII() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C16M8
            public final long LJII() {
                Room roomLJII = LiveAdOuterService.LJIIL().LJII();
                if (roomLJII != null) {
                    return roomLJII.getRoomId();
                }
                return 0L;
            }

            @Override // X.C16M8
            public final Boolean LJIIJ() {
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) com.bytedance.android.live.utility.ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService != null) {
                    return Boolean.valueOf(iLiveVideoFloatWindowService.isFloatWindowShowing());
                }
                return null;
            }

            @Override // X.C16M8
            public final void LJIIJJI() {
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) com.bytedance.android.live.utility.ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService != null) {
                    iLiveVideoFloatWindowService.removeVideoFloatManagerListener(C950740ajt.LIZ(null));
                }
            }

            @Override // X.C16M8
            public final void LIZJ(int i) {
                PoiLiveServiceDelegate.LJIL().LJIJJ(i);
            }

            @Override // X.C16M8
            public final void setFloatWindowBottomMargin(int i) {
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
                if (FloatWindowHelper.LIZIZ() && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) com.bytedance.android.live.utility.ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
                    iLiveVideoFloatWindowService.setFloatWindowBottomMargin(i);
                }
            }

            @Override // X.C16M8
            public final JSONObject getCurrentRoomInfo(FragmentActivity activity) {
                ILiveAdService iLiveAdService;
                Intrinsics.checkNotNullParameter(activity, "activity");
                ILiveService liveService = TTLiveService.getLiveService();
                JSONObject currentRoomInfo = null;
                if (liveService != null && (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) != null) {
                    try {
                        currentRoomInfo = iLiveAdService.getCurrentRoomInfo(activity);
                        return currentRoomInfo;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.hos.l.lif33", "gcuroi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return currentRoomInfo;
            }

            @Override // X.C16M8
            public final void LIZLLL(FragmentActivity fragmentActivity, Window window) {
                ILiveLocalLifeService iLiveLocalLifeService;
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.toFullScreen(fragmentActivity, "com.bytedance.locallife.pdp.GoodsDetailDialogFragment", window);
                }
            }

            @Override // X.C16M8
            public final void LJ(FragmentActivity fragmentActivity, Window window) {
                ILiveLocalLifeService iLiveLocalLifeService;
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.detachWindow(fragmentActivity, "com.bytedance.locallife.pdp.GoodsDetailDialogFragment", window);
                }
            }

            @Override // X.C16M8
            public final void LJI(FragmentActivity fragmentActivity, Window window) {
                ILiveLocalLifeService iLiveLocalLifeService;
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.attachWindow(fragmentActivity, "com.bytedance.locallife.pdp.GoodsDetailDialogFragment", window, null);
                }
            }

            @Override // X.C16M8
            public final void LJIIIIZZ(FragmentActivity fragmentActivity, Window window) {
                ILiveLocalLifeService iLiveLocalLifeService;
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.toHalfScreen(fragmentActivity, "com.bytedance.locallife.pdp.GoodsDetailDialogFragment", window);
                }
            }

            @Override // X.C16M8
            public final void LJIIL(FrameLayout rootView, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                if (FloatWindowHelper.LIZIZ()) {
                    ((ILiveVideoFloatWindowService) com.bytedance.android.live.utility.ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).hideFloatWindow(fragment, rootView);
                }
            }

            @Override // X.C16M8
            public final void LIZ(Fragment fragment, FrameLayout rootView, HashMap<String, String> mobParams) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                innerFloatExtra.setMobParams(mobParams);
                FloatWindowHelper.LJFF(fragment, rootView, innerFloatExtra);
            }

            @Override // X.C16M8
            public final void LJIIIZ(DitoFragment fragment, FrameLayout rootView, C1916950zsI manager) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(manager, "manager");
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) com.bytedance.android.live.utility.ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService != null) {
                    iLiveVideoFloatWindowService.removeVideoFloatManagerListener(C950740ajt.LIZ(null));
                }
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) com.bytedance.android.live.utility.ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService2 != null) {
                    iLiveVideoFloatWindowService2.addVideoFloatManagerListener(C950740ajt.LIZ(manager));
                }
                InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                innerFloatExtra.setEnterRoomId(Long.valueOf(manager.LIZ.e));
                innerFloatExtra.setMobParams(manager.LIZ());
                innerFloatExtra.setEnterFromMerge("page_poi_page_aweme");
                innerFloatExtra.setEnterMethod("poi_live_window");
                innerFloatExtra.setMute(true);
                FloatWindowHelper.LJFF(fragment, rootView, innerFloatExtra);
            }

            @Override // X.C16M8
            public final void LJIILJJIL(FragmentActivity fragmentActivity, String str, boolean z, HashMap mobParams, Function0 function0) {
                Long longOrNull;
                Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                if (str != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                } else {
                    longOrNull = null;
                }
                innerFloatExtra.setEnterRoomId(longOrNull);
                innerFloatExtra.setMute(z);
                innerFloatExtra.setMobParams(mobParams);
                InnerContextEntity.UserCustomJump userCustomJump = new InnerContextEntity.UserCustomJump();
                userCustomJump.setEnable(true);
                userCustomJump.setAction(function0);
                innerFloatExtra.setUserCustomJump(userCustomJump);
                FloatWindowHelper.LJ(fragmentActivity, innerFloatExtra);
            }
        };
    }
}
