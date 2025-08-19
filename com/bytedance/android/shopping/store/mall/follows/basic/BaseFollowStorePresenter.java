package com.bytedance.android.shopping.store.mall.follows.basic;

import X.C0N0F;
import X.C0NJ8;
import X.C318980CVp;
import X.C337620D5h;
import Y.AObjectS71S0200000_14;
import Y.ASListenerS4S0000000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.player.IHostMuteStatusChangeListener;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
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
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.widget.ECRoundedLinearLayout;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreLoadMoreModule;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStorePresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.android.shopping.store.mall.follows.bridge.ECLynxCardGetDisplayTypeBridge;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes7.dex */
public class BaseFollowStorePresenter<T extends BaseFollowStoreViewModel> extends QFragmentPresenter implements IHostMuteStatusChangeListener {
    public final Class<T> a;
    public final Lazy b;
    public List<? extends IDLXBridgeMethod> c;

    @Override // com.bytedance.android.ec.host.api.player.IHostMuteStatusChangeListener
    public final void onMuteStatusChanged(int i) {
    }

    public final T LLJJL() {
        return (T) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ECBridgeMethodFinder.Companion.unregisterLynxBridge(LLJJL().j, ((IDLXBridgeMethod) it.next()).getName());
        }
    }

    public ECHybridListEngine LLJL() {
        int iLJI;
        List<String> listLJFF;
        Integer numValueOf;
        ECHybridListContainer eCHybridListContainer = (ECHybridListContainer) getQuery().find(R.id.gzl).view();
        ECHybridListEngine.Builder builder = new ECHybridListEngine.Builder(getQContext().context(), LLJJL().j);
        builder.bindView(eCHybridListContainer);
        builder.bindLifecycle(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()));
        builder.setEarlyCountForAutoLoad(2);
        builder.setPerformanceTraceMonitorScene(new HybridMonitorSceneWrapper("ec_perf_shop_follow_fps", null, null));
        builder.addFirstScreenCallback(new ALambdaS1001S0100000_14(this, 12));
        builder.registerAbility(LoadMoreAbility.class, new LoadMoreAbility(this) { // from class: X.0NJ6
            public final /* synthetic */ BaseFollowStorePresenter<T> a;

            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility
            public final void loadMore() {
                if (this.a.LLJJL().e) {
                    BaseFollowStoreViewModel.el1(this.a.LLJJL(), LoadStatus.LoadMoreIn, null, false, null, 14);
                }
            }

            {
                this.a = this;
            }
        });
        builder.registerAbility(LynxHolderCreator.class, new LynxHolderCreator(this) { // from class: X.0NIP
            public final /* synthetic */ BaseFollowStorePresenter<T> a;

            {
                this.a = this;
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
            public final ECLynxCardHolder createLynxHolder(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ECRoundedLinearLayout eCRoundedLinearLayout = new ECRoundedLinearLayout(context, null, 6);
                eCRoundedLinearLayout.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCRoundedLinearLayout, new RecyclerView.LayoutParams(-1, -2));
                ECLynxCardHolder eCLynxCardHolder = new ECLynxCardHolder(eCRoundedLinearLayout, this.a.LLJJL().j, ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), "xtab_follow_page", null, true);
                eCLynxCardHolder.setGlobalProps(this.a.LLJJL().Zk1());
                return eCLynxCardHolder;
            }
        });
        builder.registerAbility(LoadMoreHolderCreator.class, new LoadMoreHolderCreator(this) { // from class: X.0NJq
            public final /* synthetic */ BaseFollowStorePresenter<T> a;

            {
                this.a = this;
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
            public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
                int i;
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C596170NJs.r;
                Fragment fragment = this.a.getFragment();
                boolean zDl1 = this.a.LLJJL().dl1();
                Class<T> clazz = this.a.a;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                QUIManager qUIManager = new QUIManager();
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View view = companion.get(context).getView(R.layout.__res_0x7f0d346b, null, false);
                if (zDl1) {
                    i = 0;
                } else {
                    i = -1;
                }
                view.setBackgroundColor(i);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new LinearLayout.LayoutParams(-1, DimensUtilKt.getDp(44)));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, DimensUtilKt.getDp(12), 0, DimensUtilKt.getDp(12));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, -2));
                FollowStoreLoadMoreModule followStoreLoadMoreModule = new FollowStoreLoadMoreModule(view, fragment, clazz);
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                qUIManager.init(followStoreLoadMoreModule, context2, fragment);
                return new C596170NJs(view, qUIManager);
            }
        });
        builder.setLoadSession(LLJJL().b);
        C0NJ8 c0nj8Bl1 = LLJJL().bl1();
        if (c0nj8Bl1 != null) {
            iLJI = c0nj8Bl1.LJI();
        } else {
            iLJI = 0;
        }
        builder.setEarlyCountForAutoLoad(iLJI);
        ECHybridListEngine eCHybridListEngineBuild = builder.build();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0NJ8 c0nj8Bl12 = LLJJL().bl1();
        if (c0nj8Bl12 != null && (listLJFF = c0nj8Bl12.LJFF()) != null) {
            for (Object obj : listLJFF) {
                C0NJ8 c0nj8Bl13 = LLJJL().bl1();
                if (c0nj8Bl13 != null) {
                    numValueOf = Integer.valueOf(c0nj8Bl13.LJ());
                } else {
                    numValueOf = null;
                }
                linkedHashMap.put(obj, Integer.valueOf(C337620D5h.LJFF(1, numValueOf)));
            }
        }
        ECHybridListEngine.preLoadCard$default(eCHybridListEngineBuild, linkedHashMap, null, null, false, 14, null);
        eCHybridListContainer.setEngine(eCHybridListEngineBuild);
        eCHybridListEngineBuild.getRecyclerView().changeExposureLimit(0.6d);
        eCHybridListEngineBuild.getRecyclerView().addOnScrollListener(new ASListenerS4S0000000_14(1));
        LLJJL().c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS71S0200000_14(eCHybridListEngineBuild, this, 13));
        return eCHybridListEngineBuild;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onBind(QModel qModel) {
        EventBusWrapper.register(this);
        ECHybridListEngine eCHybridListEngineLLJL = LLJL();
        List<? extends IDLXBridgeMethod> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new IDLXBridgeMethod[]{new ECLynxCardSetListDataBridge(eCHybridListEngineLLJL), new ECLynxCardGetListDataBridge(eCHybridListEngineLLJL), new ECLynxCardGetDisplayTypeBridge(eCHybridListEngineLLJL), new C0N0F(new ALambdaS898S0100000_14(this, (BaseFollowStorePresenter<BaseFollowStoreViewModel>) 330))});
        this.c = listListOf;
        for (IDLXBridgeMethod iDLXBridgeMethod : listListOf) {
            ECBridgeMethodFinder.Companion.registerLynxBridge(LLJJL().j, iDLXBridgeMethod.getName(), iDLXBridgeMethod);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onItemMissEvent(C318980CVp itemMissEvent) {
        Intrinsics.checkNotNullParameter(itemMissEvent, "itemMissEvent");
        if (C337620D5h.LIZJ(itemMissEvent.LIZIZ)) {
            ECToast.INSTANCE.showToast(getQContext().context(), itemMissEvent.LIZIZ, null);
        }
        if (C337620D5h.LIZJ(itemMissEvent.LIZ)) {
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.shop.cardDismiss", LLJJL().j, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item_id", itemMissEvent.LIZ)), false, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFollowStorePresenter(Class vmClazz, Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(vmClazz, "vmClazz");
        this.a = vmClazz;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, (BaseFollowStorePresenter<BaseFollowStoreViewModel>) 477));
        this.c = CollectionsKt__CollectionsKt.emptyList();
    }
}
