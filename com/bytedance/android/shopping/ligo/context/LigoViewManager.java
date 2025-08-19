package com.bytedance.android.shopping.ligo.context;

import X.C0O67;
import X.C2214401Bet;
import X.C2214421Bev;
import X.C2214561Bf9;
import X.C277670Ani;
import X.InterfaceC1880930ywC;
import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.live.ligo.ILiveLigoDebugService;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicRegionIdentifier;
import com.bytedance.android.ec.model.live.ligo.DynamicRegionModel;
import com.bytedance.android.ec.model.live.ligo.DynamicType;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentFactory;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoFragmentComponentFactory;
import com.bytedance.android.shopping.api.ligo.api.ILigoLoadCallback;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.android.shopping.api.ligo.api.cache.ViewCacheWrapper;
import com.bytedance.android.shopping.ligo.monitor.LigoMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LigoViewManager implements ILigoViewManager, LifecycleEventObserver {
    public static final /* synthetic */ int k = 0;
    public final LifecycleOwner a;
    public final Map<String, Object> b;
    public final ILigoContext<?> c;
    public final Function0<Map<String, Object>> d;
    public final Function0<InterfaceC1880930ywC> e;
    public final C0O67 f;
    public final HashMap<ViewGroup, HashMap<String, DynamicRegionModel>> g;
    public final LigoComponentRegistry h;
    public final Lazy i;
    public final Lazy j;

    public final LigoMonitor LJFF() {
        return (LigoMonitor) this.i.getValue();
    }

    public static boolean LIZLLL(ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        int i = layoutParams.width;
        if (i != -1 && i != -2) {
            return false;
        }
        int i2 = layoutParams.height;
        if (i2 != -1 && i2 != -2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final void LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        HashMap<String, DynamicRegionModel> map = this.g.get(parent);
        if (map != null) {
            Iterator<Map.Entry<String, DynamicRegionModel>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                View viewLJ = LJ(parent, it.next().getValue());
                if (viewLJ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(parent, parent.indexOfChild(viewLJ));
                }
            }
        }
        this.g.remove(parent);
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final void unload(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unload: parent: ");
        sb.append(parent.hashCode());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LJIIIZ(parent);
        this.g.remove(parent);
    }

    public final void LJIIIZ(ViewGroup viewGroup) {
        Collection<DynamicRegionModel> collectionValues;
        FragmentManager childFragmentManager;
        Fragment fragmentFindFragmentById;
        Fragment fragmentFindFragmentByTag;
        Fragment fragment;
        HashMap<String, DynamicRegionModel> map = this.g.get(viewGroup);
        if (map != null && (collectionValues = map.values()) != null) {
            for (DynamicRegionModel dynamicRegionModel : collectionValues) {
                ECLogService eCLogService = ECLogService.INSTANCE;
                ECLogService.ECLogger eCLoggerTag = eCLogService.tag("LigoViewManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[unload] cache: {");
                sb.append(dynamicRegionModel.getIdentifier());
                sb.append(" data: {name=");
                sb.append(dynamicRegionModel.getModel().getRegionName());
                sb.append(" type=");
                sb.append(dynamicRegionModel.getModel().getDynamicType());
                sb.append(", url=");
                sb.append(dynamicRegionModel.getModel().getTemplateUrl());
                sb.append(", params");
                sb.append(dynamicRegionModel.getModel().getRegionParams());
                sb.append("}}");
                eCLoggerTag.d(StringBuilderCache.release(sb));
                LifecycleOwner lifecycleOwner = this.a;
                if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
                    childFragmentManager = fragment.getChildFragmentManager();
                } else {
                    childFragmentManager = null;
                }
                Integer id = dynamicRegionModel.getIdentifier().getId();
                if (id != null) {
                    int iIntValue = id.intValue();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, iIntValue);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        Intrinsics.checkNotNull(dynamicRegionModel);
                        LJIIJ(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dynamicRegionModel);
                    } else if (childFragmentManager != null && (fragmentFindFragmentById = childFragmentManager.findFragmentById(iIntValue)) != null) {
                        LJIIIIZZ(fragmentFindFragmentById, childFragmentManager);
                    }
                } else {
                    String tag = dynamicRegionModel.getIdentifier().getTag();
                    if (tag != null) {
                        View viewFindViewWithTag = viewGroup.findViewWithTag(tag);
                        if (viewFindViewWithTag != null) {
                            Intrinsics.checkNotNull(dynamicRegionModel);
                            LJIIJ(viewGroup, viewFindViewWithTag, dynamicRegionModel);
                        } else if (childFragmentManager != null && (fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(tag)) != null) {
                            LJIIIIZZ(fragmentFindFragmentByTag, childFragmentManager);
                        }
                    } else {
                        ILogger.DefaultImpls.w$default(eCLogService.tag("LigoViewManager"), "[unload] no view find to remove", null, 2, null);
                    }
                }
            }
        }
    }

    public static View LJ(ViewGroup viewGroup, DynamicRegionModel dynamicRegionModel) {
        String tag;
        View viewFindViewWithTag;
        Integer id = dynamicRegionModel.getIdentifier().getId();
        if ((id == null || (viewFindViewWithTag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, id.intValue())) == null) && ((tag = dynamicRegionModel.getIdentifier().getTag()) == null || (viewFindViewWithTag = viewGroup.findViewWithTag(tag)) == null)) {
            return null;
        }
        return viewFindViewWithTag;
    }

    public static void LJIIIIZZ(Fragment fragment, FragmentManager fragmentManager) {
        ECLogService.INSTANCE.tag("LigoViewManager").d("[unload] parent has fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.setTransition(0);
        fragmentTransactionBeginTransaction.setTransitionStyle(0);
        fragmentTransactionBeginTransaction.setCustomAnimations(0, 0, 0, 0);
        fragmentTransactionBeginTransaction.remove(fragment);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    public final void LJII(ViewGroup viewGroup, String str) {
        InterfaceC1880930ywC interfaceC1880930ywCInvoke;
        int iIndexOfChild;
        if (str == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashMap<String, DynamicRegionModel> map = this.g.get(viewGroup);
        if (map != null) {
            for (Map.Entry<String, DynamicRegionModel> entry : map.entrySet()) {
                View viewLJ = LJ(viewGroup, entry.getValue());
                if (viewLJ != null && (iIndexOfChild = viewGroup.indexOfChild(viewLJ)) != -1) {
                    arrayList.add(new ViewCacheWrapper(viewLJ, iIndexOfChild, entry));
                }
            }
        }
        Function0<InterfaceC1880930ywC> function0 = this.e;
        if (function0 != null && (interfaceC1880930ywCInvoke = function0.invoke()) != null) {
            interfaceC1880930ywCInvoke.LIZ(str, arrayList);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277670Ani.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ECLogService.INSTANCE.tag("LigoViewManager").d("onDestroy clear cache");
                Set<ViewGroup> setKeySet = this.g.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                for (ViewGroup viewGroup : setKeySet) {
                    Intrinsics.checkNotNull(viewGroup);
                    LJIIIZ(viewGroup);
                }
                this.g.clear();
                ((LinkedHashMap) LJFF().LIZ().LIZIZ).clear();
                return;
            }
            return;
        }
        ECLogService.INSTANCE.tag("LigoViewManager").d("onCreate clear cache");
        this.g.clear();
        ((LinkedHashMap) LJFF().LIZ().LIZIZ).clear();
    }

    public final boolean LJIIJJI(View view, DynamicRegion dynamicRegion) {
        IECLiveHybridComponent iECLiveHybridComponent;
        Map<String, Object> mapInvoke;
        LJFF().LIZ().LIZ(dynamicRegion);
        int dynamicType = dynamicRegion.getDynamicType();
        if (dynamicType == DynamicType.LYNX.getValue()) {
            String templateUrl = dynamicRegion.getTemplateUrl();
            if (templateUrl != null && templateUrl.length() > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, Object> map = this.b;
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                Function0<Map<String, Object>> function0 = this.d;
                if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                    linkedHashMap.putAll(mapInvoke);
                }
                String regionParams = dynamicRegion.getRegionParams();
                if (regionParams != null) {
                    linkedHashMap.put("dynamic_region_params", regionParams);
                }
                String templateUrl2 = dynamicRegion.getTemplateUrl();
                if (templateUrl2 != null && templateUrl2.length() > 0) {
                    C2214401Bet c2214401BetLIZ = LJFF().LIZ();
                    c2214401BetLIZ.getClass();
                    linkedHashMap.put("dynamic_region_perf_params", ((LinkedHashMap) c2214401BetLIZ.LIZIZ).get(dynamicRegion.getTemplateUrl()));
                }
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_dynamic_params", linkedHashMap));
                UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(dynamicRegion.getTemplateUrl());
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ECMegaUrlDataUtils.INSTANCE.setMegaObjectById(string, new JSONObject(mapMapOf));
                urlBuilderV2.addOrReplaceParam("mega_object_id", string);
                String strBuild = urlBuilderV2.build();
                Object tag = view.getTag(R.id.gyx);
                if ((tag instanceof IECLiveHybridComponent) && (iECLiveHybridComponent = (IECLiveHybridComponent) tag) != null) {
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("id: ");
                    sb.append(view.getId());
                    sb.append(" renderTemplate");
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                    iECLiveHybridComponent.updateBusinessGlobalProps(mapMapOf);
                    iECLiveHybridComponent.renderTemplate(strBuild, mapMapOf);
                    LJFF().LIZJ(dynamicRegion);
                    return true;
                }
                LJFF().LIZIZ(dynamicRegion, "10005", "cannot get annie card.");
            } else {
                LJFF().LIZIZ(dynamicRegion, "10001", "template_url is null");
                return false;
            }
        } else if (dynamicType == DynamicType.NATIVE.getValue()) {
            String templateUrl3 = dynamicRegion.getTemplateUrl();
            if (templateUrl3 != null && templateUrl3.length() > 0) {
                LigoComponentRegistry ligoComponentRegistry = this.h;
                Uri uri = Uri.parse(dynamicRegion.getTemplateUrl());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                ILigoComponentFactory componentFactory = ligoComponentRegistry.getComponentFactory(uri);
                if (componentFactory == null) {
                    LJFF().LIZIZ(dynamicRegion, "10005", "cannot get NA component.");
                    return false;
                }
                if (componentFactory instanceof ILigoViewComponent) {
                    ((ILigoViewComponent) componentFactory).updateView(view, dynamicRegion);
                    ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("LigoViewManager");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("id: ");
                    sb2.append(view.getId());
                    sb2.append(" update compose success");
                    eCLoggerTag2.i(StringBuilderCache.release(sb2));
                }
                LJFF().LIZJ(dynamicRegion);
                return true;
            }
            LJFF().LIZIZ(dynamicRegion, "10001", "template_url is null");
            return false;
        }
        LigoMonitor ligoMonitorLJFF = LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unknown dynamic_type ");
        sb3.append(dynamicRegion.getDynamicType());
        ligoMonitorLJFF.LIZIZ(dynamicRegion, "10004", StringBuilderCache.release(sb3));
        return false;
    }

    public final void LJIIJ(ViewGroup viewGroup, View view, DynamicRegionModel dynamicRegionModel) {
        boolean z;
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("LigoViewManager").d("[unload] parent has view");
        int iIndexOfChild = viewGroup.indexOfChild(view);
        if (iIndexOfChild == -1) {
            return;
        }
        LigoComponentRegistry ligoComponentRegistry = this.h;
        Uri uri = Uri.parse(dynamicRegionModel.getModel().getTemplateUrl());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ILigoComponentFactory componentFactory = ligoComponentRegistry.getComponentFactory(uri);
        if (componentFactory != null && (componentFactory instanceof ILigoViewComponent)) {
            ((ILigoViewComponent) componentFactory).unload(view);
            ECLogService.ECLogger eCLoggerTag = eCLogService.tag("LigoViewManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id: ");
            sb.append(view.getId());
            sb.append(" unload compose success");
            eCLoggerTag.i(StringBuilderCache.release(sb));
        } else {
            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("LigoViewManager");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id: ");
            sb2.append(view.getId());
            sb2.append(" unload compose error compose: ");
            if (componentFactory != null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            sb2.append(" isCompose: ");
            sb2.append(componentFactory instanceof ILigoViewComponent);
            ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
        }
        C2214561Bf9.LIZ(view);
        LifecycleEventObserver lifecycleEventObserver = dynamicRegionModel.getLifecycleEventObserver();
        if (lifecycleEventObserver != null) {
            this.a.getLifecycle().removeObserver(lifecycleEventObserver);
        }
        ECLogService.ECLogger eCLoggerTag3 = eCLogService.tag("LigoViewManager");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[unload] parent find index: ");
        sb3.append(iIndexOfChild);
        eCLoggerTag3.i(StringBuilderCache.release(sb3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, iIndexOfChild);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, X.0AxQ, androidx.lifecycle.LifecycleObserver] */
    public final void LIZJ(ViewGroup viewGroup, Object obj, DynamicRegionIdentifier dynamicRegionIdentifier, DynamicRegion dynamicRegion) {
        String tag;
        IECLocalService eCLocalService;
        ILiveLigoDebugService iLiveLigoDebugServiceLiveLigoDebugService;
        final IECLiveHybridComponent iECLiveHybridComponent;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Integer num = null;
        if (obj instanceof View) {
            View view = (View) obj;
            if (view.getId() == -1) {
                int iGenerateViewId = ViewCompat.generateViewId();
                view.setId(iGenerateViewId);
                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.shopping.ligo.context.LigoViewManager.initDynamicView()");
                dynamicRegionIdentifier.setId(Integer.valueOf(iGenerateViewId));
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("generate view id: ");
                sb.append(view.getId());
                eCLoggerTag.d(StringBuilderCache.release(sb));
            }
            Integer numValueOf = Integer.valueOf(view.getId());
            Object tag2 = view.getTag(R.id.gyx);
            if ((tag2 instanceof IECLiveHybridComponent) && (iECLiveHybridComponent = (IECLiveHybridComponent) tag2) != null) {
                ?? r1 = new LifecycleEventObserver() { // from class: X.0AxQ
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) throws JSONException {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        int i = C277350AnC.LIZ[event.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                IECLiveHybridComponent iECLiveHybridComponent2 = iECLiveHybridComponent;
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("visible", false);
                                jSONObject.put("source", "page");
                                iECLiveHybridComponent2.sendJsEvent("pageVisibilityChange", jSONObject);
                                return;
                            }
                            return;
                        }
                        IECLiveHybridComponent iECLiveHybridComponent3 = iECLiveHybridComponent;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("visible", true);
                        jSONObject2.put("source", "page");
                        iECLiveHybridComponent3.sendJsEvent("pageVisibilityChange", jSONObject2);
                    }
                };
                this.a.getLifecycle().addObserver(r1);
                objectRef.element = r1;
            }
            tag = null;
            num = numValueOf;
        } else if (obj instanceof Fragment) {
            tag = ((Fragment) obj).getTag();
        } else {
            tag = null;
        }
        HashMap<String, DynamicRegionModel> map = this.g.get(viewGroup);
        if (map == null) {
            map = new HashMap<>();
        }
        String regionName = dynamicRegion.getRegionName();
        if (regionName == null) {
            regionName = "";
        }
        map.put(regionName, new DynamicRegionModel(new DynamicRegionIdentifier(num, tag), dynamicRegion, (LifecycleEventObserver) objectRef.element));
        this.g.put(viewGroup, map);
        if (((Boolean) this.j.getValue()).booleanValue() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && (iLiveLigoDebugServiceLiveLigoDebugService = eCLocalService.liveLigoDebugService()) != null) {
            iLiveLigoDebugServiceLiveLigoDebugService.injectParams(viewGroup, dynamicRegion, this, this.c);
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final DynamicRegionIdentifier load(ViewGroup parent, DynamicRegion data, boolean z, ILigoLoadCallback iLigoLoadCallback) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        LigoMonitor ligoMonitorLJFF = LJFF();
        ligoMonitorLJFF.getClass();
        ligoMonitorLJFF.LIZ().LIZ(data);
        ligoMonitorLJFF.LIZ.LIZIZ("livesdk_ligo_load_start", C2214421Bev.LIZ(data));
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("LigoViewManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load: parent: ");
        sb.append(parent.hashCode());
        sb.append(" data: {name: ");
        sb.append(data.getRegionName());
        sb.append(" type=");
        sb.append(data.getDynamicType());
        sb.append(", url=");
        sb.append(data.getTemplateUrl());
        sb.append(", params=");
        sb.append(data.getRegionParams());
        sb.append('}');
        eCLoggerTag.d(StringBuilderCache.release(sb));
        HashMap<String, DynamicRegionModel> map = this.g.get(parent);
        if (map != null) {
            String regionName = data.getRegionName();
            String str = "";
            if (regionName == null) {
                regionName = "";
            }
            DynamicRegionModel dynamicRegionModel = map.get(regionName);
            if (dynamicRegionModel != null) {
                ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("LigoViewManager");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cache: {");
                sb2.append(dynamicRegionModel.getIdentifier());
                sb2.append(" data: {name: ");
                sb2.append(dynamicRegionModel.getModel().getRegionName());
                sb2.append(" type=");
                sb2.append(dynamicRegionModel.getModel().getDynamicType());
                sb2.append(", url=");
                sb2.append(dynamicRegionModel.getModel().getTemplateUrl());
                sb2.append(", params");
                sb2.append(dynamicRegionModel.getModel().getRegionParams());
                sb2.append("}}");
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                Integer id = dynamicRegionModel.getIdentifier().getId();
                if (id != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, id.intValue())) != null) {
                    eCLogService.tag("LigoViewManager").d("parent has view");
                    if (Intrinsics.areEqual(data, dynamicRegionModel.getModel())) {
                        LJFF().LIZJ(data);
                        return dynamicRegionModel.getIdentifier();
                    }
                    eCLogService.tag("LigoViewManager").d("data equal not model");
                    if (iLigoLoadCallback != null) {
                        iLigoLoadCallback.onReload(dynamicRegionModel.getModel().getTemplateUrl(), dynamicRegionModel.getModel().getDynamicType());
                    }
                    if (data.getDynamicType() != dynamicRegionModel.getModel().getDynamicType()) {
                        int iIndexOfChild = parent.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        ECLogService.ECLogger eCLoggerTag3 = eCLogService.tag("LigoViewManager");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parent find index: ");
                        sb3.append(iIndexOfChild);
                        eCLoggerTag3.i(StringBuilderCache.release(sb3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(parent, iIndexOfChild);
                        Pair<Object, DynamicRegionIdentifier> pairLJI = LJI(parent, iIndexOfChild, data, z, iLigoLoadCallback);
                        if (pairLJI == null) {
                            return new DynamicRegionIdentifier(-1, null);
                        }
                        LIZJ(parent, pairLJI.getFirst(), pairLJI.getSecond(), data);
                        ECLogService.ECLogger eCLoggerTag4 = eCLogService.tag("LigoViewManager");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("create new view id: ");
                        sb4.append(pairLJI.getSecond());
                        eCLoggerTag4.i(StringBuilderCache.release(sb4));
                        return pairLJI.getSecond();
                    }
                    if (LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, data)) {
                        HashMap<String, DynamicRegionModel> map2 = this.g.get(parent);
                        if (map2 == null) {
                            map2 = new HashMap<>();
                        }
                        String regionName2 = data.getRegionName();
                        if (regionName2 != null) {
                            str = regionName2;
                        }
                        map2.put(str, DynamicRegionModel.copy$default(dynamicRegionModel, null, data, null, 5, null));
                        this.g.put(parent, map2);
                        eCLogService.tag("LigoViewManager").d("update cache success");
                    }
                    return dynamicRegionModel.getIdentifier();
                }
            }
        }
        eCLogService.tag("LigoViewManager").d("begin init view");
        Pair<Object, DynamicRegionIdentifier> pairLJI2 = LJI(parent, -1, data, z, iLigoLoadCallback);
        if (pairLJI2 == null) {
            return new DynamicRegionIdentifier(-1, null);
        }
        LIZJ(parent, pairLJI2.getFirst(), pairLJI2.getSecond(), data);
        ECLogService.ECLogger eCLoggerTag5 = eCLogService.tag("LigoViewManager");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("init view ");
        sb5.append(pairLJI2.getSecond());
        eCLoggerTag5.d(StringBuilderCache.release(sb5));
        return pairLJI2.getSecond();
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final DynamicRegionIdentifier LIZIZ(ViewGroup parent, DynamicRegion data, String str, boolean z, ILigoLoadCallback iLigoLoadCallback) {
        InterfaceC1880930ywC interfaceC1880930ywCInvoke;
        List<ViewCacheWrapper> listLIZIZ;
        List<ViewCacheWrapper> listSortedWith;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        LigoMonitor ligoMonitorLJFF = LJFF();
        ligoMonitorLJFF.getClass();
        ligoMonitorLJFF.LIZ().LIZ(data);
        ligoMonitorLJFF.LIZ.LIZIZ("livesdk_ligo_load_start", C2214421Bev.LIZ(data));
        HashMap<String, DynamicRegionModel> map = this.g.get(parent);
        String str2 = "";
        if (map != null) {
            String regionName = data.getRegionName();
            if (regionName == null) {
                regionName = "";
            }
            DynamicRegionModel dynamicRegionModel = map.get(regionName);
            if (dynamicRegionModel != null) {
                View viewLJ = LJ(parent, dynamicRegionModel);
                if (viewLJ == null) {
                    return new DynamicRegionIdentifier(-1, null);
                }
                if (Intrinsics.areEqual(data, dynamicRegionModel.getModel())) {
                    LJFF().LIZJ(data);
                    return dynamicRegionModel.getIdentifier();
                }
                if (iLigoLoadCallback != null) {
                    iLigoLoadCallback.onReload(dynamicRegionModel.getModel().getTemplateUrl(), dynamicRegionModel.getModel().getDynamicType());
                }
                if (data.getDynamicType() != dynamicRegionModel.getModel().getDynamicType()) {
                    int iIndexOfChild = parent.indexOfChild(viewLJ);
                    if (iIndexOfChild == -1) {
                        return new DynamicRegionIdentifier(-1, null);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(parent, iIndexOfChild);
                    Pair<Object, DynamicRegionIdentifier> pairLJI = LJI(parent, iIndexOfChild, data, z, iLigoLoadCallback);
                    if (pairLJI == null) {
                        return new DynamicRegionIdentifier(-1, null);
                    }
                    LIZJ(parent, pairLJI.getFirst(), pairLJI.getSecond(), data);
                    LJII(parent, str);
                    return pairLJI.getSecond();
                }
                if (LJIIJJI(viewLJ, data)) {
                    HashMap<String, DynamicRegionModel> map2 = this.g.get(parent);
                    if (map2 == null) {
                        map2 = new HashMap<>();
                    }
                    String regionName2 = data.getRegionName();
                    if (regionName2 != null) {
                        str2 = regionName2;
                    }
                    map2.put(str2, DynamicRegionModel.copy$default(dynamicRegionModel, null, data, null, 5, null));
                    this.g.put(parent, map2);
                    ECLogService.INSTANCE.tag("LigoViewManager").d("update cache success");
                }
                return dynamicRegionModel.getIdentifier();
            }
        }
        Function0<InterfaceC1880930ywC> function0 = this.e;
        if (function0 != null && (interfaceC1880930ywCInvoke = function0.invoke()) != null && (listLIZIZ = interfaceC1880930ywCInvoke.LIZIZ(str)) != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZIZ, new AComparatorS72S0000000_19(10))) != null) {
            LJFF().LIZ().LIZ(data);
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                View view = ((ViewCacheWrapper) it.next()).getView();
                ViewParent parent2 = view.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
            }
            HashMap<String, DynamicRegionModel> map3 = new HashMap<>();
            for (ViewCacheWrapper viewCacheWrapper : listSortedWith) {
                parent.addView(viewCacheWrapper.getView());
                map3.put(viewCacheWrapper.getRegionInfo().getKey(), viewCacheWrapper.getRegionInfo().getValue());
            }
            this.g.put(parent, map3);
            HashMap<String, DynamicRegionModel> map4 = this.g.get(parent);
            if (map4 != null) {
                String regionName3 = data.getRegionName();
                if (regionName3 == null) {
                    regionName3 = "";
                }
                DynamicRegionModel dynamicRegionModel2 = map4.get(regionName3);
                if (dynamicRegionModel2 != null) {
                    View viewLJ2 = LJ(parent, dynamicRegionModel2);
                    if (viewLJ2 == null) {
                        return new DynamicRegionIdentifier(-1, null);
                    }
                    if (Intrinsics.areEqual(data, dynamicRegionModel2.getModel())) {
                        LJFF().LIZJ(data);
                        return dynamicRegionModel2.getIdentifier();
                    }
                    if (iLigoLoadCallback != null) {
                        iLigoLoadCallback.onReload(dynamicRegionModel2.getModel().getTemplateUrl(), dynamicRegionModel2.getModel().getDynamicType());
                    }
                    if (data.getDynamicType() != dynamicRegionModel2.getModel().getDynamicType()) {
                        int iIndexOfChild2 = parent.indexOfChild(viewLJ2);
                        if (iIndexOfChild2 == -1) {
                            return new DynamicRegionIdentifier(-1, null);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(parent, iIndexOfChild2);
                        Pair<Object, DynamicRegionIdentifier> pairLJI2 = LJI(parent, iIndexOfChild2, data, z, iLigoLoadCallback);
                        if (pairLJI2 == null) {
                            return new DynamicRegionIdentifier(-1, null);
                        }
                        LIZJ(parent, pairLJI2.getFirst(), pairLJI2.getSecond(), data);
                        LJII(parent, str);
                        return pairLJI2.getSecond();
                    }
                    if (LJIIJJI(viewLJ2, data)) {
                        HashMap<String, DynamicRegionModel> map5 = this.g.get(parent);
                        if (map5 == null) {
                            map5 = new HashMap<>();
                        }
                        String regionName4 = data.getRegionName();
                        if (regionName4 != null) {
                            str2 = regionName4;
                        }
                        map5.put(str2, DynamicRegionModel.copy$default(dynamicRegionModel2, null, data, null, 5, null));
                        this.g.put(parent, map5);
                        ECLogService.INSTANCE.tag("LigoViewManager").d("update cache success");
                    }
                    return dynamicRegionModel2.getIdentifier();
                }
            }
            return new DynamicRegionIdentifier(-1, null);
        }
        Pair<Object, DynamicRegionIdentifier> pairLJI3 = LJI(parent, -1, data, z, iLigoLoadCallback);
        if (pairLJI3 == null) {
            return new DynamicRegionIdentifier(-1, null);
        }
        LIZJ(parent, pairLJI3.getFirst(), pairLJI3.getSecond(), data);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init view ");
        sb.append(pairLJI3.getSecond());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LJII(parent, str);
        return pairLJI3.getSecond();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Object, DynamicRegionIdentifier> LJI(ViewGroup viewGroup, int i, final DynamicRegion dynamicRegion, boolean z, final ILigoLoadCallback iLigoLoadCallback) {
        ILigoComponentHandler iLigoComponentHandlerCreateHandler;
        FragmentManager childFragmentManager;
        Fragment fragment;
        ILigoComponentHandler iLigoComponentHandlerCreateHandler2;
        ViewGroup.LayoutParams layoutParams;
        Lifecycle lifecycle;
        ViewGroup.LayoutParams layoutParams2;
        ComponentActivity componentActivity;
        Map<String, Object> mapInvoke;
        LJFF().LIZ().LIZ(dynamicRegion);
        int dynamicType = dynamicRegion.getDynamicType();
        if (dynamicType == DynamicType.LYNX.getValue()) {
            String templateUrl = dynamicRegion.getTemplateUrl();
            if (templateUrl != null && templateUrl.length() > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, Object> map = this.b;
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                Function0<Map<String, Object>> function0 = this.d;
                if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                    linkedHashMap.putAll(mapInvoke);
                }
                String regionParams = dynamicRegion.getRegionParams();
                if (regionParams != null) {
                    linkedHashMap.put("dynamic_region_params", regionParams);
                }
                String templateUrl2 = dynamicRegion.getTemplateUrl();
                if (templateUrl2 != null && templateUrl2.length() > 0) {
                    C2214401Bet c2214401BetLIZ = LJFF().LIZ();
                    c2214401BetLIZ.getClass();
                    linkedHashMap.put("dynamic_region_perf_params", ((LinkedHashMap) c2214401BetLIZ.LIZIZ).get(dynamicRegion.getTemplateUrl()));
                }
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_dynamic_params", linkedHashMap));
                UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(dynamicRegion.getTemplateUrl());
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ECMegaUrlDataUtils.INSTANCE.setMegaObjectById(string, new JSONObject(mapMapOf));
                urlBuilderV2.addOrReplaceParam("mega_object_id", string);
                final String strBuild = urlBuilderV2.build();
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                IECLiveHybridCallback iECLiveHybridCallback = new IECLiveHybridCallback() { // from class: X.1Bex
                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onFirstScreen(View view) {
                        IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onLoadSuccess(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
                        this.a.LJFF().LIZ().LIZIZ(dynamicRegion);
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load lynx success, schema=");
                        sb.append(strBuild);
                        eCLoggerTag.i(StringBuilderCache.release(sb));
                        ILigoLoadCallback iLigoLoadCallback2 = iLigoLoadCallback;
                        if (iLigoLoadCallback2 != null) {
                            iLigoLoadCallback2.onLoadSuccess();
                        }
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onRuntimeReady(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, lynxView);
                        C2214401Bet c2214401BetLIZ2 = this.a.LJFF().LIZ();
                        DynamicRegion dynamicRegion2 = dynamicRegion;
                        c2214401BetLIZ2.getClass();
                        Intrinsics.checkNotNullParameter(dynamicRegion2, "dynamicRegion");
                        c2214401BetLIZ2.LIZJ(dynamicRegion2.getTemplateUrl(), "on_runtime_ready");
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onPageFinished(View view, String str) {
                        IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onInnerFallback(int i2, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load lynx failed by inner fallback!schema=");
                        sb.append(strBuild);
                        ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                        ILigoLoadCallback iLigoLoadCallback2 = iLigoLoadCallback;
                        if (iLigoLoadCallback2 != null) {
                            iLigoLoadCallback2.onFallback(Integer.valueOf(i2), errorMessage);
                        }
                        this.a.LJFF().LIZLLL(dynamicRegion, String.valueOf(i2), errorMessage);
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onLoadFailed(View lynxView, String str) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load lynx failed! schema=");
                        sb.append(strBuild);
                        ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                        ILigoLoadCallback iLigoLoadCallback2 = iLigoLoadCallback;
                        if (iLigoLoadCallback2 != null) {
                            iLigoLoadCallback2.onLoadFailed(str);
                        }
                        this.a.LJFF().LIZLLL(dynamicRegion, "", str);
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onPageStart(View lynxView, String str) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback.DefaultImpls.onPageStart(this, lynxView, str);
                        C2214401Bet c2214401BetLIZ2 = this.a.LJFF().LIZ();
                        DynamicRegion dynamicRegion2 = dynamicRegion;
                        c2214401BetLIZ2.getClass();
                        Intrinsics.checkNotNullParameter(dynamicRegion2, "dynamicRegion");
                        c2214401BetLIZ2.LIZJ(dynamicRegion2.getTemplateUrl(), "on_page_start");
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onTemplateLoaded(View view, boolean z2) {
                        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z2);
                        C2214401Bet c2214401BetLIZ2 = this.a.LJFF().LIZ();
                        DynamicRegion dynamicRegion2 = dynamicRegion;
                        c2214401BetLIZ2.getClass();
                        Intrinsics.checkNotNullParameter(dynamicRegion2, "dynamicRegion");
                        c2214401BetLIZ2.LIZJ(dynamicRegion2.getTemplateUrl(), "on_template_loaded");
                        ECLogService.INSTANCE.tag("LigoViewManager").i("onTemplateLoaded");
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final boolean onFallback(int i2, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load lynx failed by fallback! errcode=");
                        sb.append(i2);
                        sb.append(", schema=");
                        sb.append(strBuild);
                        ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                        ILigoLoadCallback iLigoLoadCallback2 = iLigoLoadCallback;
                        if (iLigoLoadCallback2 != null) {
                            iLigoLoadCallback2.onFallback(Integer.valueOf(i2), errorMessage);
                        }
                        this.a.LJFF().LIZLLL(dynamicRegion, String.valueOf(i2), errorMessage);
                        return false;
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onTemplateLoaded(View view, boolean z2, String str) {
                        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z2, str);
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                        return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                    public final void onReceivedError(View view, String str, String str2) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
                        LigoMonitor ligoMonitorLJFF = this.a.LJFF();
                        DynamicRegion dynamicRegion2 = dynamicRegion;
                        ligoMonitorLJFF.getClass();
                        Intrinsics.checkNotNullParameter(dynamicRegion2, "dynamicRegion");
                        C2214431Bew c2214431Bew = ligoMonitorLJFF.LIZJ;
                        c2214431Bew.getClass();
                        C2214451Bey c2214451Bey = new C2214451Bey();
                        c2214451Bey.LIZ = c2214431Bew.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lynx_runtime_error_");
                        sb.append(dynamicRegion2.getRegionName());
                        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
                        c2214451Bey.LIZJ = C2214431Bew.LIZ(dynamicRegion2, new Pair("error_code", ""), new Pair("error_msg", str2));
                        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
                        C2214481Bf1.LIZ.getClass();
                        C2214481Bf1.LIZ("Ligo").LJ(5, c2214461BezLIZ);
                    }
                };
                ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                    lifecycle = componentActivity.getLifecycle();
                } else {
                    lifecycle = null;
                }
                IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, strBuild, mapMapOf, null, iECLiveHybridCallback, hybridType, lifecycle, true, false, null, null);
                if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                    iECLiveHybridComponentCreateLiveHybridComponent.updateBusinessGlobalProps(mapMapOf);
                    ECLogService eCLogService = ECLogService.INSTANCE;
                    eCLogService.tag("LigoViewManager").i("create annie component success");
                    View hybridView = iECLiveHybridComponentCreateLiveHybridComponent.getHybridView();
                    if (hybridView != null) {
                        if (!z || !LIZLLL(viewGroup) || (layoutParams2 = viewGroup.getLayoutParams()) == null) {
                            layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                        }
                        viewGroup.addView(hybridView, i, layoutParams2);
                        if (hybridView.getId() == -1) {
                            hybridView.setId(ViewCompat.generateViewId());
                            SceneContextHookUtil.setViewInvokePoint(hybridView, "com.bytedance.android.shopping.ligo.context.LigoViewManager.initDynamicView()");
                        }
                        hybridView.setTag(R.id.gyx, iECLiveHybridComponentCreateLiveHybridComponent);
                        eCLogService.tag("LigoViewManager").i("create annie card success");
                    }
                    View hybridView2 = iECLiveHybridComponentCreateLiveHybridComponent.getHybridView();
                    if (hybridView2 != null) {
                        LJFF().LIZJ(dynamicRegion);
                        return new Pair<>(hybridView2, new DynamicRegionIdentifier(Integer.valueOf(hybridView2.getId()), null));
                    }
                }
                LJFF().LIZIZ(dynamicRegion, "10003", "lynx component create failed.");
                return null;
            }
            LJFF().LIZIZ(dynamicRegion, "10001", "template_url is null");
            return null;
        }
        if (dynamicType == DynamicType.NATIVE.getValue()) {
            String templateUrl3 = dynamicRegion.getTemplateUrl();
            if (templateUrl3 != null && templateUrl3.length() > 0) {
                LigoComponentRegistry ligoComponentRegistry = this.h;
                Uri uri = Uri.parse(dynamicRegion.getTemplateUrl());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                ILigoComponentFactory componentFactory = ligoComponentRegistry.getComponentFactory(uri);
                if (componentFactory == null) {
                    if (iLigoLoadCallback != null) {
                        iLigoLoadCallback.onLoadFailed("component factory is null");
                    }
                    LJFF().LIZIZ(dynamicRegion, "10002", "unregistered component.");
                    return null;
                }
                ECLogService eCLogService2 = ECLogService.INSTANCE;
                eCLogService2.tag("LigoViewManager").i("create native component success");
                if (componentFactory instanceof ILigoViewComponent) {
                    ILigoContext<?> iLigoContext = this.c;
                    if (iLigoContext != null) {
                        iLigoComponentHandlerCreateHandler2 = iLigoContext.createHandler();
                    } else {
                        iLigoComponentHandlerCreateHandler2 = null;
                    }
                    View viewCreateView = ((ILigoViewComponent) componentFactory).createView(viewGroup, dynamicRegion, iLigoComponentHandlerCreateHandler2);
                    if (viewCreateView == null) {
                        LJFF().LIZIZ(dynamicRegion, "10003", "native component create failed.");
                        return null;
                    }
                    if (!z || !LIZLLL(viewGroup) || (layoutParams = viewGroup.getLayoutParams()) == null) {
                        layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    }
                    viewGroup.addView(viewCreateView, i, layoutParams);
                    eCLogService2.tag("LigoViewManager").i("create native view success");
                    LJFF().LIZ().LIZIZ(dynamicRegion);
                    if (iLigoLoadCallback != null) {
                        iLigoLoadCallback.onLoadSuccess();
                    }
                    LJFF().LIZJ(dynamicRegion);
                    return new Pair<>(viewCreateView, new DynamicRegionIdentifier(Integer.valueOf(viewCreateView.getId()), null));
                }
                if (componentFactory instanceof ILigoFragmentComponentFactory) {
                    ILigoContext<?> iLigoContext2 = this.c;
                    if (iLigoContext2 != null) {
                        iLigoComponentHandlerCreateHandler = iLigoContext2.createHandler();
                    } else {
                        iLigoComponentHandlerCreateHandler = null;
                    }
                    Fragment fragmentCreateFragment = ((ILigoFragmentComponentFactory) componentFactory).createFragment(dynamicRegion.getRegionParams(), iLigoComponentHandlerCreateHandler);
                    LifecycleOwner lifecycleOwner = this.a;
                    if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
                        childFragmentManager = fragment.getChildFragmentManager();
                    } else {
                        childFragmentManager = null;
                    }
                    if (fragmentCreateFragment != null && childFragmentManager != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ligo_fragment_");
                        sb.append(fragmentCreateFragment.hashCode());
                        String strRelease = StringBuilderCache.release(sb);
                        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.setTransition(0);
                        fragmentTransactionBeginTransaction.setTransitionStyle(0);
                        fragmentTransactionBeginTransaction.setCustomAnimations(0, 0, 0, 0);
                        fragmentTransactionBeginTransaction.add(viewGroup.getId(), fragmentCreateFragment, strRelease);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                    eCLogService2.tag("LigoViewManager").i("create fragment success");
                    if (fragmentCreateFragment != null) {
                        LJFF().LIZ().LIZIZ(dynamicRegion);
                        if (iLigoLoadCallback != null) {
                            iLigoLoadCallback.onLoadSuccess();
                        }
                        LJFF().LIZJ(dynamicRegion);
                        return new Pair<>(fragmentCreateFragment, new DynamicRegionIdentifier(null, fragmentCreateFragment.getTag()));
                    }
                    if (iLigoLoadCallback != null) {
                        iLigoLoadCallback.onLoadFailed("fragment create failed.");
                    }
                    LJFF().LIZIZ(dynamicRegion, "10003", "fragment create failed.");
                    return null;
                }
                if (iLigoLoadCallback != null) {
                    iLigoLoadCallback.onLoadFailed("unknown native component factory");
                }
                LJFF().LIZIZ(dynamicRegion, "10006", "unknown native component factory");
                return null;
            }
            if (iLigoLoadCallback != null) {
                iLigoLoadCallback.onLoadFailed("template_url is null");
            }
            LJFF().LIZIZ(dynamicRegion, "10001", "template_url is null");
            return null;
        }
        if (iLigoLoadCallback != null) {
            iLigoLoadCallback.onLoadFailed("unknown dynamicType");
        }
        LigoMonitor ligoMonitorLJFF = LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unknown dynamic_type ");
        sb2.append(dynamicRegion.getDynamicType());
        ligoMonitorLJFF.LIZIZ(dynamicRegion, "10004", StringBuilderCache.release(sb2));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LigoViewManager(LifecycleOwner lifecycleOwner, Map<String, ? extends Object> map, ILigoContext<?> iLigoContext, Function0<? extends Map<String, ? extends Object>> function0, Function0<? extends InterfaceC1880930ywC> function02, C0O67 eventTracker) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.a = lifecycleOwner;
        this.b = map;
        this.c = iLigoContext;
        this.d = function0;
        this.e = function02;
        this.f = eventTracker;
        this.g = new HashMap<>();
        this.h = LigoComponentRegistry.LIZIZ.getValue();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 17));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(7));
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
