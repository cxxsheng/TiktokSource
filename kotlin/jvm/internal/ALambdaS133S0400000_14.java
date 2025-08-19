package kotlin.jvm.internal;

import X.C0N5N;
import X.C0NS2;
import X.C0NV6;
import X.C0NVU;
import X.C0NYB;
import X.C0NYF;
import X.C0NYG;
import X.C0OWG;
import X.C0OYF;
import X.C357980Dtx;
import X.C358020Du1;
import X.C358040Du3;
import X.C586530Msi;
import X.C587130Mtg;
import X.C587240Mtr;
import X.C588060MvB;
import X.C588210MvQ;
import X.C598100NRd;
import X.C598120NRf;
import X.C598130NRg;
import X.C599390NWc;
import X.C599500NWn;
import X.C599930NYe;
import X.C605410Ni4;
import X.C608240Nmd;
import X.C611280NrX;
import X.C611310Nra;
import X.C623840OSd;
import X.InterfaceC2346711Gmo;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.action.ECBizParamsChangeStore;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$FromSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.DefaultCardShowStrategy;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.api.mall.model.DynamicApiDTO;
import com.bytedance.android.shopping.api.mall.model.DynamicApiParamDTO;
import com.bytedance.android.shopping.api.window.AwemeInfo;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.api.ShopType;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.router.ShopHelper;
import com.bytedance.android.window.shop.holder.WindowProductVideoHangingHolder;
import com.bytedance.android.window.shop.home.WindowEventContext;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ALambdaS133S0400000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0400000_14(C0N5N c0n5n, C0N5N c0n5n2, List<ChannelVO> list, BtmData btmData, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l3 = c0n5n;
        this.l1 = c0n5n2;
        this.l0 = list;
        this.l2 = btmData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0400000_14(WindowControllableAppBarSnapBehavior windowControllableAppBarSnapBehavior, AppBarLayout appBarLayout, ECWindowRootPresenter eCWindowRootPresenter, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l1 = windowControllableAppBarSnapBehavior;
        this.l0 = appBarLayout;
        this.l3 = eCWindowRootPresenter;
        this.l2 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0400000_14(ExplainCardViewModel explainCardViewModel, ExplainCardViewModel explainCardViewModel2, ECUIPromotion eCUIPromotion, DefaultCardShowStrategy defaultCardShowStrategy, Function1<? super ECUIPromotion, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = explainCardViewModel;
        this.l1 = explainCardViewModel2;
        this.l3 = eCUIPromotion;
        this.l0 = defaultCardShowStrategy;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aLambdaS133S0400000_14.l2;
        if (explainCardViewModel != null) {
            explainCardViewModel.il1(((ECUIPromotion) aLambdaS133S0400000_14.l1).getProductId(), ((ECUIPromotion) aLambdaS133S0400000_14.l1).getPromotionId(), new ALambdaS237S0300000_14((ECUIPromotion) aLambdaS133S0400000_14.l1, (ECUIPromotion) aLambdaS133S0400000_14.l3, (DefaultCardShowStrategy) aLambdaS133S0400000_14.l0, (Function1<? super ECUIPromotion, Unit>) 29));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        ((ECWindowRootPresenter) aLambdaS133S0400000_14.l3).a0().w.setValue(new Pair<>(Integer.valueOf(((WindowControllableAppBarSnapBehavior) aLambdaS133S0400000_14.l1).currentOffset()), Integer.valueOf(((AppBarLayout) aLambdaS133S0400000_14.l0).getTotalScrollRange())));
        ((Runnable) aLambdaS133S0400000_14.l2).run();
        ((ECWindowRootPresenter) aLambdaS133S0400000_14.l3).n0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        Map<String, Object> map;
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS133S0400000_14.l3;
        ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = eCMallFeed.LJJJJLL;
        C586530Msi c586530Msi = (C586530Msi) aLambdaS133S0400000_14.l0;
        if (c586530Msi != null) {
            map = c586530Msi.LIZIZ;
        } else {
            map = null;
        }
        eCMallFavoriteSectionHelper.LJIL(0, map, new ALambdaS92S0400000_14(c586530Msi, (C586530Msi) eCMallFeed, (ECMallFeed) aLambdaS133S0400000_14.l1, (Function0<Boolean>) aLambdaS133S0400000_14.l2, (Function0<Unit>) 8), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        ECHybridListAdapter adapter;
        if (((VirtualLayoutManager) aLambdaS133S0400000_14.l0).findFirstVisibleItemPosition() > 7) {
            ECHybridListEngine eCHybridListEngine = ((ECMallFeed) aLambdaS133S0400000_14.l3).LJJIL;
            if (eCHybridListEngine != null && (adapter = eCHybridListEngine.getAdapter()) != null) {
                int itemCount = adapter.getItemCount();
                ECHybridRecyclerView eCHybridRecyclerView = (ECHybridRecyclerView) aLambdaS133S0400000_14.l1;
                final Function0 function0 = (Function0) aLambdaS133S0400000_14.l2;
                eCHybridRecyclerView.scrollToPosition(Math.min(7, itemCount));
                TimonTransmit.android_view_View_post(eCHybridRecyclerView, new Runnable() { // from class: X.0JZp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        } else {
            ((Function0) aLambdaS133S0400000_14.l2).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        C358020Du1 c358020Du1;
        C358040Du3 c358040Du3LIZIZ = C357980Dtx.LIZIZ((CommerceBaseResponse) aLambdaS133S0400000_14.l0);
        C598120NRf c598120NRfLIZIZ = C0NS2.LIZIZ((ECStoreParam) aLambdaS133S0400000_14.l1, (C598100NRd) aLambdaS133S0400000_14.l2);
        ECStorePerfMonitor eCStorePerfMonitor = (ECStorePerfMonitor) aLambdaS133S0400000_14.l3;
        C599390NWc c599390NWc = eCStorePerfMonitor.LJIIIZ;
        StoreTabConfig storeTabConfigLIZ = null;
        if (c358040Du3LIZIZ != null) {
            c358020Du1 = c358040Du3LIZIZ.LIZIZ;
        } else {
            c358020Du1 = null;
        }
        c599390NWc.LJJIFFI = c358020Du1;
        if (c358040Du3LIZIZ != null) {
            ECStoreParam eCStoreParam = (ECStoreParam) aLambdaS133S0400000_14.l1;
            if (c598120NRfLIZIZ != null) {
                storeTabConfigLIZ = C598130NRg.LIZ(c598120NRfLIZIZ, true, null);
            }
            ECStorePerfMonitor.LJJJJJ(eCStorePerfMonitor, c358040Du3LIZIZ, storeTabConfigLIZ, eCStoreParam);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        Fragment fragmentFindFragmentByTag;
        DialogFragment dialogFragment;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        C0OYF c0oyf = (C0OYF) aLambdaS133S0400000_14.l3;
        Context context = (Context) aLambdaS133S0400000_14.l1;
        c0oyf.getClass();
        if (EComABUtils.isCloseSearchFragmentEnable()) {
            try {
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ec_search_dialog_fragment");
                } else {
                    fragmentFindFragmentByTag = null;
                }
                if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.abi.liv646", "closeafr", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        C0OYF c0oyf2 = (C0OYF) aLambdaS133S0400000_14.l3;
        ECBizParamsChangeStore eCBizParamsChangeStore = (ECBizParamsChangeStore) aLambdaS133S0400000_14.l2;
        c0oyf2.getClass();
        boolean z = EntryController.T1;
        RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ = ControllerCenter.LJ(null, null).LJJLIIIJLLLLLLLZ();
        String strDecode = Uri.decode(eCBizParamsChangeStore.getRelatedInfo());
        if (strDecode == null) {
            strDecode = "";
        }
        relatedInfoManagerLJJLIIIJLLLLLLLZ.LJIIJJI(strDecode, IRelatedInfoManager$FromSource.LIVE_LIST_TAB_RESORT_ABILITY);
        C0OWG c0owgLIZ = C623840OSd.LIZ();
        if (c0owgLIZ != null) {
            c0owgLIZ.vA(true);
        }
        InterfaceC2346711Gmo interfaceC2346711Gmo = (InterfaceC2346711Gmo) aLambdaS133S0400000_14.l0;
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        String awemeId;
        C611310Nra c611310Nra;
        AwemeInfo awemeInfoLIZLLL;
        BaseTabViewModel baseTabViewModel = (BaseTabViewModel) aLambdaS133S0400000_14.l1;
        C605410Ni4<Set<String>> c605410Ni4 = C608240Nmd.LJIIJJI;
        QModel qModel = (QModel) aLambdaS133S0400000_14.l0;
        C611310Nra c611310Nra2 = null;
        if (!(qModel instanceof C611310Nra) || (c611310Nra = (C611310Nra) qModel) == null || (awemeInfoLIZLLL = c611310Nra.LIZLLL()) == null || (awemeId = awemeInfoLIZLLL.getAwemeId()) == null) {
            awemeId = "";
        }
        if (baseTabViewModel.cl1(c605410Ni4, awemeId)) {
            WindowProductVideoHangingHolder windowProductVideoHangingHolder = (WindowProductVideoHangingHolder) aLambdaS133S0400000_14.l2;
            QModel qModel2 = (QModel) aLambdaS133S0400000_14.l0;
            if (qModel2 instanceof C611310Nra) {
                c611310Nra2 = (C611310Nra) qModel2;
            }
            WindowEventContext windowEventContext = ((C611280NrX) aLambdaS133S0400000_14.l3).LLJJL().f7344O;
            windowProductVideoHangingHolder.getClass();
            WindowProductVideoHangingHolder.t2("video_show", c611310Nra2, windowEventContext);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        ((ECWindowDialogStyleRootPresenter) aLambdaS133S0400000_14.l3).a0().w.setValue(new Pair<>(Integer.valueOf(((WindowControllableAppBarSnapBehavior) aLambdaS133S0400000_14.l1).currentOffset()), Integer.valueOf(((AppBarLayout) aLambdaS133S0400000_14.l0).getTotalScrollRange())));
        ((ECWindowDialogStyleRootPresenter) aLambdaS133S0400000_14.l3).a0().x.setValue(Float.valueOf(((ECWindowDialogStyleRootPresenter) aLambdaS133S0400000_14.l3).U()));
        MutableLiveData<Float> mutableLiveData = ((ECWindowDialogStyleRootPresenter) aLambdaS133S0400000_14.l3).a0().y;
        ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter = (ECWindowDialogStyleRootPresenter) aLambdaS133S0400000_14.l3;
        mutableLiveData.setValue(Float.valueOf(eCWindowDialogStyleRootPresenter.i0(((View) eCWindowDialogStyleRootPresenter.j.getValue()).getHeight())));
        ((Runnable) aLambdaS133S0400000_14.l2).run();
        ((ECWindowDialogStyleRootPresenter) aLambdaS133S0400000_14.l3).n0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS133S0400000_14 aLambdaS133S0400000_14) {
        Observable<ECStorePreloadInfoResponse> observableLJII;
        Integer intOrNull;
        Activity activity;
        ShopHelper.LIZJ((Context) aLambdaS133S0400000_14.l0, (Uri) aLambdaS133S0400000_14.l3, 1);
        ECStoreParam eCStoreParam = (ECStoreParam) aLambdaS133S0400000_14.l2;
        Activity activity2 = (Activity) aLambdaS133S0400000_14.l1;
        Uri uri = (Uri) aLambdaS133S0400000_14.l3;
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJIJI(eCStoreParam);
        }
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(activity2);
        if (C0NV6.LJI) {
            String strSafeGetQuery = UriUtilKt.safeGetQuery(uri, "shop_type");
            if (strSafeGetQuery != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSafeGetQuery)) != null && intOrNull.intValue() != 0 && C0NV6.LIZIZ) {
                eCStoreParam.setShopType(intOrNull);
                if (fragmentActivityFindFragmentActivity != null) {
                    activity = fragmentActivityFindFragmentActivity;
                } else {
                    activity = activity2;
                }
                if (intOrNull.intValue() == ShopType.WHITE_BRAND.getType()) {
                    C599930NYe.LIZJ(activity, eCStoreParam, uri, C0NYG.class);
                } else if (intOrNull.intValue() == ShopType.RED_MAN.getType()) {
                    C599930NYe.LIZJ(activity, eCStoreParam, uri, C0NYF.class);
                } else {
                    ShopHelper.LIZIZ(activity2, eCStoreParam, fragmentActivityFindFragmentActivity, uri);
                }
            } else {
                if (C0NV6.LIZIZ) {
                    if (!eCStoreParam.isCroppedStyle()) {
                        if (fragmentActivityFindFragmentActivity != null) {
                            C0NYB.LIZ(eCStoreParam, fragmentActivityFindFragmentActivity, uri);
                        } else {
                            C0NYB.LIZ(eCStoreParam, activity2, uri);
                        }
                    } else {
                        observableLJII = new ECStoreDataSource().LJI(eCStoreParam);
                    }
                } else {
                    observableLJII = new ECStoreDataSource().LJII(eCStoreParam);
                }
                Observable<R> map = observableLJII.map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(169), 8));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                SchedulerUtilKt.io2main(map).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS92S0400000_14(activity2, eCStoreParam, fragmentActivityFindFragmentActivity, uri, 12), 69), new AConsumerS101S0100000_14((Function1) new ALambdaS92S0400000_14(activity2, eCStoreParam, fragmentActivityFindFragmentActivity, uri, 13), 69));
            }
        } else {
            ShopHelper.LIZIZ(activity2, eCStoreParam, fragmentActivityFindFragmentActivity, uri);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS133S0400000_14 aLambdaS133S0400000_14) throws JSONException {
        Integer num;
        Object obj;
        Integer num2;
        String strLJJIIZ;
        C588210MvQ c588210MvQLIZ;
        DynamicApiParamDTO bffDynamicStruct;
        Map<String, Object> dynamicParams;
        Map<String, Object> mapLIZIZ;
        C587130Mtg c587130Mtg = (C587130Mtg) aLambdaS133S0400000_14.l0;
        if (c587130Mtg.LIZ) {
            ECHybridNetworkVO eCHybridNetworkVO = c587130Mtg.LIZJ;
            if (eCHybridNetworkVO != null && (mapLIZIZ = eCHybridNetworkVO.LIZIZ()) != null) {
                obj = mapLIZIZ.get("tab_id");
            } else {
                obj = null;
            }
            if (obj instanceof Integer) {
                num2 = (Integer) obj;
            } else {
                num2 = null;
            }
            if (Intrinsics.areEqual(((C587130Mtg) aLambdaS133S0400000_14.l0).LIZIZ, "favorite_feed") && num2 != null) {
                ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = (ECMallFavoriteSectionHelper) aLambdaS133S0400000_14.l3;
                int iIntValue = num2.intValue();
                ECHybridListEngine eCHybridListEngine = (ECHybridListEngine) aLambdaS133S0400000_14.l1;
                String str = ((C587130Mtg) aLambdaS133S0400000_14.l0).LJFF;
                if (str != null) {
                    Lazy<List<String>> lazy = ECMallFavoriteSectionHelper.LJJII;
                    eCMallFavoriteSectionHelper.LJIILLIIL(iIntValue, eCHybridListEngine, str, false);
                    Function3 function3 = (Function3) aLambdaS133S0400000_14.l2;
                    if (function3 != null) {
                        Boolean bool = Boolean.TRUE;
                        function3.invoke(bool, Boolean.valueOf(((C587130Mtg) aLambdaS133S0400000_14.l0).LJ), bool);
                    }
                    ((ECMallFavoriteSectionHelper) aLambdaS133S0400000_14.l3).LJIILIIL.put(num2.intValue(), false);
                    ((ECMallFavoriteSectionHelper) aLambdaS133S0400000_14.l3).LJIIL.put(num2.intValue(), false);
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper2 = (ECMallFavoriteSectionHelper) aLambdaS133S0400000_14.l3;
            C587130Mtg c587130Mtg2 = (C587130Mtg) aLambdaS133S0400000_14.l0;
            String str2 = c587130Mtg2.LIZIZ;
            String str3 = c587130Mtg2.LJFF;
            if (str3 != null) {
                eCMallFavoriteSectionHelper2.getClass();
                DynamicApiDTO dynamicApiDTO = (DynamicApiDTO) GsonProtectorUtils.fromJson(new Gson(), str3, DynamicApiDTO.class);
                if (dynamicApiDTO == null || (bffDynamicStruct = dynamicApiDTO.getBffDynamicStruct()) == null || (dynamicParams = bffDynamicStruct.getDynamicParams()) == null || (strLJJIIZ = ToolsKt.LJJIIZ(dynamicParams)) == null) {
                    strLJJIIZ = "";
                }
                C588060MvB c588060MvB = eCMallFavoriteSectionHelper2.LJIJJLI;
                if (c588060MvB != null && (c588210MvQLIZ = c588060MvB.LIZ()) != null) {
                    c588210MvQLIZ.LIZLLL(str2, strLJJIIZ);
                }
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        } else {
            ECHybridNetworkVO eCHybridNetworkVO2 = c587130Mtg.LIZJ;
            if (eCHybridNetworkVO2 != null) {
                ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper3 = (ECMallFavoriteSectionHelper) aLambdaS133S0400000_14.l3;
                Function3 function32 = (Function3) aLambdaS133S0400000_14.l2;
                Object obj2 = eCHybridNetworkVO2.LIZIZ().get("tab_id");
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                if (Intrinsics.areEqual(c587130Mtg.LIZIZ, "favorite_feed") && num != null) {
                    eCMallFavoriteSectionHelper3.LJIILIIL.put(num.intValue(), false);
                    eCMallFavoriteSectionHelper3.LJIIL.put(num.intValue(), false);
                    if (function32 != null) {
                        Boolean bool2 = Boolean.FALSE;
                        function32.invoke(bool2, bool2, Boolean.TRUE);
                    }
                }
            }
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper4 = (ECMallFavoriteSectionHelper) aLambdaS133S0400000_14.l3;
            ECHybridListEngine eCHybridListEngine2 = (ECHybridListEngine) aLambdaS133S0400000_14.l1;
            Lazy<List<String>> lazy2 = ECMallFavoriteSectionHelper.LJJII;
            eCMallFavoriteSectionHelper4.getClass();
            ECMallFavoriteSectionHelper.LJJII(eCHybridListEngine2, 3, 0);
        }
        C587240Mtr c587240MtrLJIILJJIL = ((ECMallFavoriteSectionHelper) aLambdaS133S0400000_14.l3).LJIILJJIL();
        String requestKey = ((C587130Mtg) aLambdaS133S0400000_14.l0).LIZLLL;
        c587240MtrLJIILJJIL.getClass();
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        CompletableDeferred<Object> completableDeferred = c587240MtrLJIILJJIL.LIZ.get(requestKey);
        if (completableDeferred != null) {
            Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
        }
        c587240MtrLJIILJJIL.LIZ.remove(requestKey);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022d  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS133S0400000_14 r39) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS133S0400000_14.invoke$4(kotlin.jvm.internal.ALambdaS133S0400000_14):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0400000_14(Context context, Uri uri, ECStoreParam eCStoreParam, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l3 = uri;
        this.l2 = eCStoreParam;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0400000_14(ECMallFeed eCMallFeed, ECMallFeed eCMallFeed2, C586530Msi c586530Msi, Function0<Boolean> function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l3 = eCMallFeed;
        this.l0 = eCMallFeed2;
        this.l1 = c586530Msi;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0400000_14(BaseTabViewModel baseTabViewModel, QModel qModel, WindowProductVideoHangingHolder windowProductVideoHangingHolder, C611280NrX c611280NrX, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseTabViewModel;
        this.l0 = qModel;
        this.l2 = windowProductVideoHangingHolder;
        this.l3 = c611280NrX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0400000_14(C587130Mtg c587130Mtg, C587130Mtg c587130Mtg2, ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper, ECHybridListEngine eCHybridListEngine, Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit> function3) {
        super(0);
        this.$t = function3;
        this.l0 = c587130Mtg;
        this.l3 = c587130Mtg2;
        this.l1 = eCMallFavoriteSectionHelper;
        this.l2 = eCHybridListEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0400000_14(C0OYF c0oyf, Context context, ECBizParamsChangeStore eCBizParamsChangeStore, InterfaceC2346711Gmo interfaceC2346711Gmo, int i) {
        super(0);
        this.$t = i;
        this.l3 = c0oyf;
        this.l1 = context;
        this.l2 = eCBizParamsChangeStore;
        this.l0 = interfaceC2346711Gmo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0400000_14(CommerceBaseResponse commerceBaseResponse, ECStoreParam eCStoreParam, C598100NRd c598100NRd, ECStorePerfMonitor eCStorePerfMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = commerceBaseResponse;
        this.l1 = eCStoreParam;
        this.l2 = c598100NRd;
        this.l3 = eCStorePerfMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0400000_14(VirtualLayoutManager virtualLayoutManager, VirtualLayoutManager virtualLayoutManager2, ECMallFeed eCMallFeed, Function0<Unit> function0, ECHybridRecyclerView eCHybridRecyclerView) {
        super(0);
        this.$t = eCHybridRecyclerView;
        this.l0 = virtualLayoutManager;
        this.l3 = virtualLayoutManager2;
        this.l2 = eCMallFeed;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0400000_14(WindowControllableAppBarSnapBehavior windowControllableAppBarSnapBehavior, AppBarLayout appBarLayout, ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l1 = windowControllableAppBarSnapBehavior;
        this.l0 = appBarLayout;
        this.l3 = eCWindowDialogStyleRootPresenter;
        this.l2 = runnable;
    }
}
