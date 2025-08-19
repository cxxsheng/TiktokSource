package com.bytedance.android.shopping.store.tabkit.mixframe.presenter;

import X.C0N0F;
import X.C0NKU;
import X.C603250Nea;
import X.C603390Neo;
import X.InterfaceC603750NfO;
import Y.AObjectS71S0200000_14;
import Y.ASListenerS4S0000000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.StatusBarFontTool;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.bridge.ECLynxCardGetListDataBridge;
import com.bytedance.android.ec.hybrid.list.bridge.ECLynxCardSetListDataBridge;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorSceneWrapper;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorScenes;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.widget.ECRoundedLinearLayout;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameLoadMoreModule;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECTabKitMixEnginePresenter extends QFragmentPresenter {
    public final C603390Neo a;
    public final Lazy b;
    public final Lazy c;
    public List<? extends IDLXBridgeMethod> d;

    public final C603250Nea LLJL() {
        return (C603250Nea) this.c.getValue();
    }

    public final MixFrameViewModel LLJLIL() {
        return (MixFrameViewModel) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        String str;
        String str2;
        Map<String, String> mapLJII;
        Map<String, String> mapLJII2;
        super.onUnBind();
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ECBridgeMethodFinder.Companion.unregisterLynxBridge(LLJLIL().l, ((IDLXBridgeMethod) it.next()).getName());
        }
        MixFrameViewModel mixFrameViewModelLLJLIL = LLJLIL();
        Pair<String, String>[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        C603390Neo c603390Neo = this.a;
        String str3 = null;
        if (c603390Neo != null && (mapLJII2 = c603390Neo.LJII()) != null) {
            str = mapLJII2.get("entrance_location");
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("entrance_location", str);
        if (LLJL().H) {
            str2 = "101";
        } else {
            str2 = "102";
        }
        pairArr[2] = TuplesKt.to("click_area", str2);
        C603390Neo c603390Neo2 = this.a;
        if (c603390Neo2 != null && (mapLJII = c603390Neo2.LJII()) != null) {
            str3 = mapLJII.get("biz_tag");
        }
        pairArr[3] = TuplesKt.to("biz_tag", str3);
        mixFrameViewModelLLJLIL.doEventAction("page_leave", pairArr);
    }

    public final Fragment LLJJL(Fragment fragment) {
        Fragment fragmentRequireParentFragment = fragment.requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        if (!(fragmentRequireParentFragment instanceof InterfaceC603750NfO)) {
            return LLJJL(fragmentRequireParentFragment);
        }
        return fragmentRequireParentFragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Integer numLJIILIIL;
        Object objCreateFailure;
        String strLJIIJJI;
        JSONObject jSONObject = BtmExtKt.toJSONObject(LLJL().hl1().getParamsMap());
        int i = !LLJL().v ? 1 : 0;
        HashMap map = new HashMap();
        map.put("frame_data", GsonProtectorUtils.toJson(new Gson(), LLJL().b.getValue()));
        map.put("tab_data", GsonProtectorUtils.toJson(new Gson(), this.a));
        map.put("router_params", jSONObject);
        map.put("screen_state", LLJL().a.getValue());
        map.put("monitor_enter_type", Integer.valueOf(i ^ 1));
        if (i != 0) {
            map.put("monitor_page_begin_time", C0NKU.LIZ);
            LLJL().v = true;
        }
        C603390Neo c603390Neo = this.a;
        Window window = null;
        if (c603390Neo != null) {
            numLJIILIIL = c603390Neo.LJIILIIL();
        } else {
            numLJIILIIL = null;
        }
        map.put("monitor_tab_begin_time", C0NKU.LIZ(numLJIILIIL));
        final HashMap map2 = new HashMap();
        map2.put("meta_info", map);
        ECHybridListContainer eCHybridListContainer = (ECHybridListContainer) getQuery().find(R.id.g_f_res_0x7f0a32b4).view();
        ECHybridListEngine.Builder builder = new ECHybridListEngine.Builder(getQContext().context(), LLJLIL().l);
        builder.bindView(eCHybridListContainer);
        builder.bindLifecycle(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()));
        builder.setEarlyCountForAutoLoad(2);
        builder.setPerformanceTraceMonitorScene(new HybridMonitorSceneWrapper(HybridMonitorScenes.EC_STORE_FPS, "moments", null, null, 12, null));
        builder.addFirstScreenCallback(new ALambdaS1001S0100000_14(this, 16));
        builder.registerAbility(LoadMoreAbility.class, new LoadMoreAbility() { // from class: com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixEnginePresenter$initEngine$engine$2
            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility
            public final void loadMore() {
                if (this.a.LLJLIL().i) {
                    MixFrameViewModel mixFrameViewModelLLJLIL = this.a.LLJLIL();
                    AFLambdaS368S0000000_14 callback = AFLambdaS368S0000000_14.get$arr$(180);
                    mixFrameViewModelLLJLIL.getClass();
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (!mixFrameViewModelLLJLIL.k && mixFrameViewModelLLJLIL.i) {
                        mixFrameViewModelLLJLIL.k = true;
                        mixFrameViewModelLLJLIL.j.setValue(LoadStatus.LoadMoreIn);
                        mixFrameViewModelLLJLIL.e.setHybridListNetStart(Long.valueOf(new Date().getTime()));
                        mixFrameViewModelLLJLIL.Yk1(mixFrameViewModelLLJLIL.bl1(true), callback, false);
                    }
                }
            }
        });
        builder.registerAbility(LynxHolderCreator.class, new LynxHolderCreator() { // from class: X.0NIN
            @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
            public final ECLynxCardHolder createLynxHolder(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ECRoundedLinearLayout eCRoundedLinearLayout = new ECRoundedLinearLayout(context, null, 6);
                eCRoundedLinearLayout.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCRoundedLinearLayout, new RecyclerView.LayoutParams(-1, -2));
                ECLynxCardHolder eCLynxCardHolder = new ECLynxCardHolder(eCRoundedLinearLayout, this.a.LLJLIL().l, ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
                eCLynxCardHolder.setGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("metaInfo", map2)));
                return eCLynxCardHolder;
            }
        });
        builder.registerAbility(LoadMoreHolderCreator.class, new LoadMoreHolderCreator() { // from class: X.0NJu
            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
            public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C596200NJv.r;
                Fragment fragment = this.a.getFragment();
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                QUIManager qUIManager = new QUIManager();
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View view = companion.get(context).getView(R.layout.__res_0x7f0d3468, null, false);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new LinearLayout.LayoutParams(-1, DimensUtilKt.getDp(44)));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, DimensUtilKt.getDp(12), 0, DimensUtilKt.getDp(12));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, -2));
                MixFrameLoadMoreModule mixFrameLoadMoreModule = new MixFrameLoadMoreModule(fragment, view);
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                qUIManager.init(mixFrameLoadMoreModule, context2, fragment);
                return new C596200NJv(view, qUIManager);
            }
        });
        builder.setLoadSession(LLJLIL().e);
        ECHybridListEngine eCHybridListEngineBuild = builder.build();
        try {
            objCreateFailure = (List) new Gson().fromJson(ECSettingKeys.getEC_TABKIT_API_CACHE_CONFIG(), new TypeToken<List<? extends String>>() { // from class: X.01lE
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.mix8.pre.ect13", "ineng", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Iterable arrayList = (List) objCreateFailure;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), 1);
        }
        eCHybridListEngineBuild.getRecyclerView().changeExposureLimit(0.6d);
        eCHybridListEngineBuild.getRecyclerView().addOnScrollListener(new ASListenerS4S0000000_14(2));
        ECHybridListEngine.preLoadCard$default(eCHybridListEngineBuild, linkedHashMap, null, null, false, 14, null);
        LLJLIL().f.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS71S0200000_14(this, eCHybridListEngineBuild, 18));
        List<? extends IDLXBridgeMethod> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new IDLXBridgeMethod[]{new ECLynxCardSetListDataBridge(eCHybridListEngineBuild), new ECLynxCardGetListDataBridge(eCHybridListEngineBuild), new C0N0F(new ALambdaS898S0100000_14(this, 390))});
        this.d = listListOf;
        for (IDLXBridgeMethod iDLXBridgeMethod : listListOf) {
            ECBridgeMethodFinder.Companion.registerLynxBridge(LLJLIL().l, iDLXBridgeMethod.getName(), iDLXBridgeMethod);
        }
        FragmentActivity activity = getFragment().getActivity();
        C603390Neo c603390Neo2 = this.a;
        if (c603390Neo2 != null) {
            strLJIIJJI = c603390Neo2.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strLJIIJJI, "black");
        StatusBarFontTool statusBarFontTool = StatusBarFontTool.INSTANCE;
        if (activity != null) {
            window = activity.getWindow();
        }
        statusBarFontTool.trySetStatusBar(activity, window, zAreEqual);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTabKitMixEnginePresenter(Fragment fragment, C603390Neo c603390Neo) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = c603390Neo;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 117));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 116));
        this.d = CollectionsKt__CollectionsKt.emptyList();
    }
}
