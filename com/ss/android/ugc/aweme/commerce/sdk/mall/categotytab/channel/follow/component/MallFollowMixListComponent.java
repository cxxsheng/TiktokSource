package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component;

import X.C039G;
import X.C0N0M;
import X.C0N6K;
import X.C0N6L;
import X.C0N6M;
import X.C0N6Q;
import X.C0N89;
import X.C0N8D;
import X.C0N8N;
import X.C0N94;
import X.C0O4K;
import X.C508750JqY;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECItemCardDigest;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.shopping.api.mall.MallLoadMoreStatus;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowCardRefreshModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallFollowMixListComponent extends MallBaseViewComponent<C0N6L, MallFollowContext> {
    public static final /* synthetic */ Collection j;
    public ECHybridListEngine d;
    public ECHybridListContainer e;
    public AppBarLayout f;
    public int g;
    public boolean h;
    public final C0N6M i = new LoadMoreAbility() { // from class: X.0N6M
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility
        public final void loadMore() {
            ((C0N6L) this.a.getViewModel()).g.setValue(MallLoadMoreStatus.START_LOAD_MORE);
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        j = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(204, 0, MallPageState.VISIBILITY_CHANGED, false, "onPageVisibilityChanged"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MallFollowMixListComponent";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = (ECHybridListContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wom);
        this.f = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pv);
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        C0N6K c0n6k;
        Integer numValueOf;
        Integer numValueOf2;
        Integer feedType;
        String roomId;
        String authorId;
        ECHybridListItemVO eCHybridListItemVOCreateFailure;
        Context context;
        ECHybridListContainer eCHybridListContainer;
        ECHybridRecyclerView recyclerView;
        ECHybridRecyclerView recyclerView2;
        ECHybridRecyclerView recyclerView3;
        ECHybridRecyclerView recyclerView4;
        ECHybridRecyclerView recyclerView5;
        C0N6Q c0n6q;
        int iLIZ;
        Object value;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        if (i == 201) {
            MallCategoryTab value3 = ((MallFollowContext) LIZLLL()).LJII.getValue();
            if (value3 != null && (c0n6q = ((MallFollowContext) LIZLLL()).LJI) != null) {
                Map<String, Object> map = ((MallFollowContext) LIZLLL()).LJIIJ;
                map.put("tab_index", Integer.valueOf(c0n6q.LIZJ));
                C0N6Q c0n6q2 = ((MallFollowContext) LIZLLL()).LJI;
                if (c0n6q2 != null && (mutableLiveData2 = c0n6q2.LIZIZ) != null && (value2 = mutableLiveData2.getValue()) != null) {
                    iLIZ = DuxUnitExtensionKt.LIZ(value2);
                } else {
                    iLIZ = 0;
                }
                map.put("top_offset", Integer.valueOf(iLIZ));
                MCTFMiddleware mCTFMiddleware = ((MallFollowContext) LIZLLL()).LIZJ;
                if (mCTFMiddleware == null || (mutableLiveData = mCTFMiddleware.LJFF) == null || (value = mutableLiveData.getValue()) == null) {
                    value = 0;
                }
                map.put("mall_context_id", value);
                map.put("ecom_scene_id", c0n6q.LIZLLL);
                map.put("enter_from", ((MallFollowContext) LIZLLL()).LJFF);
                String moduleId = value3.getModuleId();
                String str = "";
                if (moduleId == null) {
                    moduleId = "";
                }
                map.put("module_id", moduleId);
                String componentId = value3.getComponentId();
                if (componentId == null) {
                    componentId = "";
                }
                map.put("component_id", componentId);
                String btmCode = value3.getBtmCode();
                if (btmCode == null) {
                    btmCode = "";
                }
                map.put("btm_code", btmCode);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.");
                sb.append(value3.getBtmCode());
                map.put("btm_ab", StringBuilderCache.release(sb));
                String tabId = value3.getTabId();
                if (tabId == null) {
                    tabId = "";
                }
                map.put("tab_id", tabId);
                String name = value3.getName();
                if (name == null) {
                    name = "";
                }
                map.put("tab_name", name);
                String name2 = value3.getName();
                if (name2 != null) {
                    str = name2;
                }
                map.put("tab_name_multi", str);
                map.put("page_name", ((C0N6L) getViewModel()).a);
            }
            ((C0N6L) getViewModel()).i.observe(LIZJ(), new C508750JqY(new ALambdaS898S0100000_14(this, 529)));
            return;
        }
        if (i == 202) {
            View view = this.c;
            if (view != null && (context = view.getContext()) != null && (eCHybridListContainer = this.e) != null) {
                ((MallFollowContext) LIZLLL()).LJIIIIZZ.put(LynxHolderCreator.class, new LynxHolderCreator() { // from class: X.0N60
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
                    public final ECLynxCardHolder createLynxHolder(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        FrameLayout frameLayout = new FrameLayout(context2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new RecyclerView.LayoutParams(-1, -2));
                        ECLynxCardHolder eCLynxCardHolder = new ECLynxCardHolder(frameLayout, ((MallFollowContext) this.a.LIZLLL()).LIZLLL, ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
                        eCLynxCardHolder.B = ((MallFollowContext) this.a.LIZLLL()).LJIIJ;
                        return eCLynxCardHolder;
                    }
                });
                ECHybridListEngine.Builder builder = new ECHybridListEngine.Builder(context, ((MallFollowContext) LIZLLL()).LIZLLL);
                builder.bindView(eCHybridListContainer);
                LifecycleOwner viewLifecycleOwner = LIZJ().getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                builder.bindLifecycle(viewLifecycleOwner);
                builder.addFirstScreenCallback(new ALambdaS1001S0100000_14(this, 23));
                for (Map.Entry entry : ((LinkedHashMap) ((MallFollowContext) LIZLLL()).LJIIIIZZ).entrySet()) {
                    builder.registerAbility((Class) entry.getKey(), entry.getValue());
                }
                builder.registerAbility(LoadMoreAbility.class, this.i);
                ECHybridListEngine eCHybridListEngineBuild = builder.build();
                this.d = eCHybridListEngineBuild;
                if (eCHybridListEngineBuild != null && (recyclerView5 = eCHybridListEngineBuild.getRecyclerView()) != null) {
                    recyclerView5.setItemAnimator(null);
                }
                ECHybridListEngine eCHybridListEngine = this.d;
                if (eCHybridListEngine != null && (recyclerView4 = eCHybridListEngine.getRecyclerView()) != null) {
                    recyclerView4.setHasFixedSize(true);
                }
                ECHybridListEngine eCHybridListEngine2 = this.d;
                if (eCHybridListEngine2 != null && (recyclerView3 = eCHybridListEngine2.getRecyclerView()) != null) {
                    recyclerView3.setClipChildren(false);
                    recyclerView3.setClipToPadding(false);
                }
                ECHybridListEngine eCHybridListEngine3 = this.d;
                if (eCHybridListEngine3 != null && (recyclerView2 = eCHybridListEngine3.getRecyclerView()) != null) {
                    recyclerView2.setPageName(((C0N6L) getViewModel()).a);
                }
                ECHybridListEngine eCHybridListEngine4 = this.d;
                if (eCHybridListEngine4 != null && (recyclerView = eCHybridListEngine4.getRecyclerView()) != null) {
                    recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(this, 28));
                }
                ((C0N6L) getViewModel()).d.observe(LIZJ(), new C508750JqY(new ALambdaS898S0100000_14(this, 526)));
                ((C0N6L) getViewModel()).e.observe(LIZJ(), new C508750JqY(new ALambdaS898S0100000_14(this, 527)));
                ((C0N6L) getViewModel()).l.observe(LIZJ(), new C508750JqY(new ALambdaS898S0100000_14(this, 528)));
            }
            final MallFollowContext mallFollowContext = (MallFollowContext) LIZLLL();
            for (IDLXBridgeMethod iDLXBridgeMethod : CollectionsKt__CollectionsKt.mutableListOf(new C0N0M(mallFollowContext) { // from class: X.0N6O
                public final String d;

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                public final String getName() {
                    return this.d;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(mallFollowContext);
                    Intrinsics.checkNotNullParameter(mallFollowContext, "followContext");
                    this.d = "ec.reportMallChannelFilters";
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0N0M
                public final Pair<Boolean, String> LIZLLL(MallFollowContext viewModel, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                    List list;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object obj = params.get("filters");
                    List list2 = null;
                    if (obj instanceof List) {
                        list = (List) obj;
                    } else {
                        list = null;
                    }
                    Object obj2 = params.get("followTabShopFilters");
                    if (obj2 instanceof List) {
                        list2 = (List) obj2;
                    }
                    if (list != null) {
                        for (Object obj3 : list) {
                            if (obj3 instanceof String) {
                                this.c.LJIIL.LIZ.LIZ(obj3);
                                this.c.LJIILIIL.addFirst(obj3);
                            }
                        }
                    }
                    if (list2 != null) {
                        for (Object obj4 : list2) {
                            if (obj4 instanceof String) {
                                this.c.LJIIL.LIZIZ.LIZ(obj4);
                            }
                        }
                    }
                    return TuplesKt.to(Boolean.TRUE, "success");
                }
            })) {
                ECBridgeMethodFinder.Companion.registerLynxBridge(((MallFollowContext) LIZLLL()).LIZLLL, iDLXBridgeMethod.getName(), iDLXBridgeMethod);
            }
            return;
        }
        if (i == 203) {
            ECHybridListEngine eCHybridListEngine5 = this.d;
            if (eCHybridListEngine5 != null) {
                eCHybridListEngine5.LIZLLL();
            }
            ECBridgeMethodFinder.Companion companion = ECBridgeMethodFinder.Companion;
            String str2 = ((MallFollowContext) LIZLLL()).LIZLLL;
            companion.getClass();
            ECBridgeMethodFinder.Companion.LIZ(str2);
            return;
        }
        if (i == 204 && (c039g instanceof C0N6K) && (c0n6k = (C0N6K) c039g) != null) {
            C0N94 c0n94 = c0n6k.LIZIZ;
            boolean z = c0n6k.LIZ;
            if ((c0n94 instanceof C0N8D) && z && ((MallFollowContext) LIZLLL()).LJ && ((MallFollowContext) LIZLLL()).LIZIZ()) {
                ArrayList arrayList = new ArrayList();
                ECHybridListEngine eCHybridListEngine6 = this.d;
                if (eCHybridListEngine6 != null) {
                    VirtualLayoutManager layoutManager = eCHybridListEngine6.LJ.getLayoutManager();
                    if (layoutManager != null) {
                        numValueOf = Integer.valueOf(layoutManager.findFirstVisibleItemPosition());
                    } else {
                        numValueOf = null;
                    }
                    VirtualLayoutManager layoutManager2 = eCHybridListEngine6.LJ.getLayoutManager();
                    if (layoutManager2 != null) {
                        numValueOf2 = Integer.valueOf(layoutManager2.findLastVisibleItemPosition());
                    } else {
                        numValueOf2 = null;
                    }
                    if (numValueOf != null && numValueOf2 != null && numValueOf2.intValue() >= numValueOf.intValue()) {
                        ArrayList arrayList2 = new ArrayList();
                        int iIntValue = numValueOf.intValue();
                        int iIntValue2 = numValueOf2.intValue();
                        if (iIntValue <= iIntValue2) {
                            while (true) {
                                DataResolver dataResolver = eCHybridListEngine6.LJFF;
                                dataResolver.getClass();
                                try {
                                    ArrayList<ECHybridListItemVO> arrayList3 = dataResolver.k;
                                    if (arrayList3 == null || iIntValue < 0 || iIntValue >= arrayList3.size()) {
                                        eCHybridListItemVOCreateFailure = null;
                                    } else {
                                        eCHybridListItemVOCreateFailure = arrayList3.get(iIntValue);
                                    }
                                    Result.m1866constructorimpl(eCHybridListItemVOCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.abi.dat15", "gitatpos", "java/lang/Throwable", ProfileManager.VERSION);
                                    eCHybridListItemVOCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(eCHybridListItemVOCreateFailure);
                                }
                                if (!Result.m1872isFailureimpl(eCHybridListItemVOCreateFailure) && eCHybridListItemVOCreateFailure != null) {
                                    arrayList2.add(eCHybridListItemVOCreateFailure);
                                }
                                if (iIntValue == iIntValue2) {
                                    break;
                                } else {
                                    iIntValue++;
                                }
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            ECHybridListItemVO eCHybridListItemVO = (ECHybridListItemVO) it.next();
                            ECItemCardDigest eCItemCardDigest = eCHybridListItemVO.f5308t;
                            if (eCItemCardDigest != null) {
                                feedType = eCItemCardDigest.getFeedType();
                            } else {
                                feedType = null;
                            }
                            ECItemCardDigest eCItemCardDigest2 = eCHybridListItemVO.f5308t;
                            if (eCItemCardDigest2 != null) {
                                roomId = eCItemCardDigest2.getRoomId();
                            } else {
                                roomId = null;
                            }
                            ECItemCardDigest eCItemCardDigest3 = eCHybridListItemVO.f5308t;
                            if (eCItemCardDigest3 != null) {
                                authorId = eCItemCardDigest3.getAuthorId();
                            } else {
                                authorId = null;
                            }
                            if (feedType != null && roomId != null && roomId.length() != 0 && authorId != null && authorId.length() != 0) {
                                arrayList.add(new FollowCardRefreshModel(feedType, roomId, authorId));
                            }
                        }
                    }
                }
                ((C0N6L) getViewModel()).k.setValue(arrayList);
            }
            ECHybridListEngine eCHybridListEngine7 = this.d;
            if (eCHybridListEngine7 != null) {
                eCHybridListEngine7.onPageVisibleChange(z, "page", c0n94 instanceof C0N8N, c0n94 instanceof C0N89);
            }
        }
    }
}
