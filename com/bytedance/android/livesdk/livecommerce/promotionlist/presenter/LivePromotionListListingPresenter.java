package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.AbstractC624930OWi;
import X.C048Q;
import X.C0E24;
import X.C0OE5;
import X.C0OIF;
import X.C0ONJ;
import X.C0OP6;
import X.C0OS9;
import X.C0OV6;
import X.C1358510lLa;
import X.C1886380z4z;
import X.C2219541BnB;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C2344151Gig;
import X.C2344481GjD;
import X.C2344491GjE;
import X.C2344521GjH;
import X.C2344561GjL;
import X.C2344571GjM;
import X.C2344691GjY;
import X.C2344731Gjc;
import X.C2344741Gjd;
import X.C2344751Gje;
import X.C2344831Gjm;
import X.C2344921Gjv;
import X.C2344991Gk2;
import X.C2345001Gk3;
import X.C2345151GkI;
import X.C2345361Gkd;
import X.C291510BNy;
import X.C362260E2b;
import X.C623310OQc;
import X.C623880OSh;
import X.C624620OVd;
import X.InterfaceC1094970eUW;
import X.InterfaceC2344591GjO;
import X.InterfaceC624020OSv;
import X.InterfaceC624920OWh;
import X.InterfaceC624960OWl;
import Y.AObjectS186S0100000_51;
import Y.ASListenerS16S0100000_26;
import Y.ASListenerS37S0100000_51;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.IItemListHandler;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler;
import com.bytedance.android.ec.common.api.UpdateLocalViewArgument;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.EditShopCartSuccessEvent;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.action.ECShowPromotionCardGuide;
import com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionLinearLayoutManager;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionRecyclerView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListFragment;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener;
import com.bytedance.android.shopping.ligo.container.event.AddCartExtraData;
import com.bytedance.android.shopping.ligo.container.event.AddCartProductInfoData;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoCartStatusChangeEventData;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS218S1100000_42;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS626S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class LivePromotionListListingPresenter extends AbstractC2345521Gkt implements InterfaceC624020OSv {
    public C624620OVd e;
    public PromotionRecyclerView f;
    public PromotionLinearLayoutManager g;
    public LivePromotionListPageAdapter h;
    public boolean i;
    public boolean j;
    public final C2344741Gjd k;
    public final Lazy<C291510BNy> l;

    /* renamed from: m, reason: collision with root package name */
    public final C2344731Gjc f6844m;
    public final Lazy n;
    public boolean o;

    @Override // X.InterfaceC624020OSv
    public final Bundle LJJLIIJ() {
        int iIntValue;
        Bundle bundle = new Bundle();
        Integer num = LLJJL().D;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        bundle.putInt("add_cart_toast_order", iIntValue);
        return bundle;
    }

    public final PromotionListController LLJLLL() {
        String roomId;
        C0OV6 c0ov6 = LLJJL().o;
        LivePromotionListParams livePromotionListParamsFl1 = LLJJL().fl1();
        if (livePromotionListParamsFl1 != null) {
            roomId = livePromotionListParamsFl1.getRoomId();
        } else {
            roomId = null;
        }
        return C2344151Gig.LIZJ(c0ov6, roomId).LJJIIJ().LJJIJL();
    }

    @Override // X.AbstractC2345521Gkt, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C0OS9 c0os9;
        if (this.d) {
            LivePromotionListPageAdapter livePromotionListPageAdapter = this.h;
            if (livePromotionListPageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                livePromotionListPageAdapter = null;
            }
            livePromotionListPageAdapter.LLLLLL();
            PromotionRecyclerView promotionRecyclerView = this.f;
            if (promotionRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                promotionRecyclerView = null;
            }
            promotionRecyclerView.setAdapter(null);
            PromotionRecyclerView promotionRecyclerView2 = this.f;
            if (promotionRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                promotionRecyclerView2 = null;
            }
            promotionRecyclerView2.clearOnScrollListeners();
            C2219541BnB<?> c2219541BnB = LLJJL().x;
            if (c2219541BnB != null) {
                c2219541BnB.removeGlobalPropertyChangeListener("cart_icon_loc", this.f6844m, "live_commerce");
            }
        }
        EventBusWrapper.unregister(this);
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        String sceneName = MonitorScenes.FLUENCY_SCENE_PROMOTIONS_FRAGMENT.getSceneName();
        companion.getClass();
        FpsMonitorFactory.Companion.LIZ(sceneName);
        Iterator<C0OP6> it = LLJJL().jl1().iterator();
        while (it.hasNext()) {
            it.next().getClientData().setBottomDynamicRegion(null);
        }
        Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
        InterfaceC624960OWl ability = C623880OSh.LIZ().LIZ().getAbility();
        if ((ability instanceof C0OS9) && (c0os9 = (C0OS9) ability) != null) {
            c0os9.LIZ = null;
        }
        C623880OSh.LIZ().LIZ().LIZIZ();
        super.onUnBind();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.1Gja] */
    /* JADX WARN: Type inference failed for: r0v66, types: [X.1GjF] */
    /* JADX WARN: Type inference failed for: r18v0, types: [X.0ONu] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1GjV] */
    @Override // X.AbstractC2345521Gkt
    public final void LLJL() throws JSONException {
        C0OS9 c0os9;
        PrerenderDialogFragment prerenderDialogFragment;
        AppCompatDialog dialog;
        Window window;
        CoordinatorLayout.Behavior behavior;
        LivePromotionListExplainBarBehavior livePromotionListExplainBarBehavior;
        CoordinatorLayout.LayoutParams layoutParams;
        this.e = LLJJL().f6847O;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionRecyclerView");
        this.f = (PromotionRecyclerView) view;
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getECOM_LIVE_ENABLE_EXPLAIN_BAR()) {
            PromotionRecyclerView promotionRecyclerView = this.f;
            if (promotionRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                promotionRecyclerView = null;
            }
            ViewGroup.LayoutParams layoutParams2 = promotionRecyclerView.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                behavior = layoutParams.getBehavior();
            } else {
                behavior = null;
            }
            if ((behavior instanceof LivePromotionListExplainBarBehavior) && (livePromotionListExplainBarBehavior = (LivePromotionListExplainBarBehavior) behavior) != null) {
                livePromotionListExplainBarBehavior.a = new ALambdaS935S0100000_51(this, 78);
            }
        }
        PromotionRecyclerView promotionRecyclerView2 = this.f;
        if (promotionRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView2 = null;
        }
        promotionRecyclerView2.setItemAnimator(null);
        PromotionRecyclerView promotionRecyclerView3 = this.f;
        if (promotionRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView3 = null;
        }
        promotionRecyclerView3.setHasFixedSize(true);
        this.g = new PromotionLinearLayoutManager(getQContext().context());
        PromotionRecyclerView promotionRecyclerView4 = this.f;
        if (promotionRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView4 = null;
        }
        PromotionLinearLayoutManager promotionLinearLayoutManager = this.g;
        if (promotionLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            promotionLinearLayoutManager = null;
        }
        promotionRecyclerView4.setLayoutManager(promotionLinearLayoutManager);
        LifecycleOwner lifecycleOwnerLifecycleOwnerSafe = ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        LivePromotionListViewModel livePromotionListViewModelLLJJL = LLJJL();
        C2345361Gkd c2345361Gkd = LLJJL().S;
        PromotionRecyclerView promotionRecyclerView5 = this.f;
        if (promotionRecyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView5 = null;
        }
        PromotionLinearLayoutManager promotionLinearLayoutManager2 = this.g;
        if (promotionLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            promotionLinearLayoutManager2 = null;
        }
        this.h = new LivePromotionListPageAdapter(lifecycleOwnerLifecycleOwnerSafe, livePromotionListViewModelLLJJL, c2345361Gkd, promotionRecyclerView5, promotionLinearLayoutManager2, LLJJL().s, LLJJL().g, new IPromotionListItemBtmHandler() { // from class: X.0ONu
            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getGuideModuleBtm(Integer num) {
                return IPromotionListItemBtmHandler.DefaultImpls.getGuideModuleBtm(this, num);
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String get3DBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d430426_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d430426";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getAddCartBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d6618_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d6618";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getButtonBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d3827_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d3827";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getGivenProductBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d846165_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d846165";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getItemBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d4334_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d4334";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getMatchingBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d37442_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d37442";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getPlayBackBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d748637_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d748637";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getSimpleSkuBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d40711_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d40711";
            }

            @Override // com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler
            public final String getStepperBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b0715.c9204.d157532_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b0715.c9204.d157532";
            }
        }, new IItemListHandler() { // from class: X.1GjV
            @Override // com.bytedance.android.ec.common.api.IItemListHandler
            public final void LLLZIIL(C0OP6 promotion) {
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                this.a.LLJLLL().LLIZLLLIL(promotion);
            }

            @Override // com.bytedance.android.ec.common.api.IItemListHandler
            public final void refreshItem(String promotionId) {
                Intrinsics.checkNotNullParameter(promotionId, "promotionId");
                C624620OVd c624620OVd = this.a.e;
                if (c624620OVd == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listingViewModel");
                    c624620OVd = null;
                }
                c624620OVd.LJIIJ(CollectionsKt__CollectionsJVMKt.listOf(promotionId), false, UpdateLocalViewType.UPDATE_ALL);
            }

            @Override // com.bytedance.android.ec.common.api.IItemListHandler
            public final void getPromotionById(String promotionId, int i, boolean z) {
                Intrinsics.checkNotNullParameter(promotionId, "promotionId");
                LivePromotionListViewModel livePromotionListViewModelLLJJL2 = this.a.LLJJL();
                livePromotionListViewModelLLJJL2.getClass();
                livePromotionListViewModelLLJJL2.p.LJIJ(promotionId, i, z);
            }
        }, new InterfaceC2344591GjO() { // from class: X.1Gja
            @Override // X.InterfaceC2344591GjO
            public final void LIZ() {
                LivePromotionListViewModel livePromotionListViewModelLLJJL2 = this.LIZ.LLJJL();
                if (livePromotionListViewModelLLJJL2.G) {
                    livePromotionListViewModelLLJJL2.P.LJIIIIZZ(livePromotionListViewModelLLJJL2.gl1().getRoomId());
                }
                LivePromotionListListingPresenter livePromotionListListingPresenter = this.LIZ;
                if (livePromotionListListingPresenter.j) {
                    livePromotionListListingPresenter.j = false;
                    C2330211G3c.LIZLLL(livePromotionListListingPresenter.LLJJL(), C2344771Gjg.LIZ);
                    PromotionRecyclerView promotionRecyclerView6 = this.LIZ.f;
                    if (promotionRecyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        promotionRecyclerView6 = null;
                    }
                    final LivePromotionListListingPresenter livePromotionListListingPresenter2 = this.LIZ;
                    TimonTransmit.android_view_View_post(promotionRecyclerView6, new Runnable() { // from class: X.1Gjb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2219541BnB<?> c2219541BnB = livePromotionListListingPresenter2.LLJJL().x;
                            if (c2219541BnB != null) {
                                c2219541BnB.addGlobalPropertyChangeListener("cart_icon_loc", livePromotionListListingPresenter2.f6844m, "live_commerce", true);
                            }
                        }
                    });
                }
            }
        });
        PromotionRecyclerView promotionRecyclerView6 = this.f;
        if (promotionRecyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView6 = null;
        }
        LivePromotionListPageAdapter livePromotionListPageAdapter = this.h;
        if (livePromotionListPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            livePromotionListPageAdapter = null;
        }
        promotionRecyclerView6.setAdapter(livePromotionListPageAdapter);
        PromotionRecyclerView promotionRecyclerView7 = this.f;
        if (promotionRecyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView7 = null;
        }
        promotionRecyclerView7.addOnScrollListener(new ASListenerS37S0100000_51(this, 1));
        PromotionRecyclerView recyclerView = this.f;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        InterfaceC1094970eUW interfaceC1094970eUW = new InterfaceC1094970eUW() { // from class: X.1Cb2
            @Override // X.InterfaceC1094970eUW
            public final void LIZIZ(Pair<Integer, Integer> range) {
                Intrinsics.checkNotNullParameter(range, "range");
            }

            @Override // X.InterfaceC1094970eUW
            public final void LIZ(int i) {
                this.LIZ.LLJZ(CollectionsKt__CollectionsJVMKt.listOf(new UpdateLocalViewArgument(i, UpdateLocalViewType.UPDATE_EXPOSE)));
            }
        };
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (recyclerView.getVisibility() == 0) {
            recyclerView.addOnScrollListener(new ASListenerS16S0100000_26(interfaceC1094970eUW, 19));
        }
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        MonitorScenes monitorScenes = MonitorScenes.FLUENCY_SCENE_PROMOTIONS_FRAGMENT;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("instant_type", String.valueOf(LLJJL().o.LJJIIJ().LJJIIJZLJL().LJJLIIIIJ()));
        MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(monitorScenes, null, jSONObject);
        companion.getClass();
        C362260E2b c362260E2bLIZIZ = FpsMonitorFactory.Companion.LIZIZ(monitorSceneWrapper);
        PromotionRecyclerView promotionRecyclerView8 = this.f;
        if (promotionRecyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView8 = null;
        }
        c362260E2bLIZIZ.startRecyclerView(promotionRecyclerView8);
        Fragment fragment = getFragment();
        if ((fragment instanceof LivePromotionListFragment) && (prerenderDialogFragment = (PrerenderDialogFragment) fragment) != null && (dialog = prerenderDialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null && ECSettingKeys.getADJUST_FPS_MONITOR()) {
            FpsTracer fpsTracer = c362260E2bLIZIZ.LIZIZ;
            Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
            fpsTracer.setWindow(window);
        }
        C0E24 c0e24LIZLLL = FpsMonitorFactory.Companion.LIZLLL(monitorScenes);
        c0e24LIZLLL.LIZ(String.valueOf(LLJJL().o.LJJIIJ().LJJIIJZLJL().LJJLIIIIJ()), "instant_type");
        PromotionRecyclerView promotionRecyclerView9 = this.f;
        if (promotionRecyclerView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView9 = null;
        }
        c0e24LIZLLL.startRecyclerView(promotionRecyclerView9);
        LLJJL().U = new ALambdaS882S0100000_51(this, 91);
        LLJJL().V = new LivePromotionListListingPresenter$initViews$11(this);
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344521GjH.class), new LivePromotionListListingPresenter$observeData$1(this));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344571GjM.class), new ALambdaS932S0100000_48(this, 21));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344561GjL.class), new ALambdaS935S0100000_51(this, 79));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344921Gjv.class), new ALambdaS933S0100000_49(this, 124));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344831Gjm.class), new ALambdaS935S0100000_51(this, 80));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344481GjD.class), new LivePromotionListListingPresenter$observeData$6(this));
        LiveData<PagedList<C2344691GjY>> liveData = LLJJL().u;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageListLiveData");
            liveData = null;
        }
        liveData.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS186S0100000_51(this, 2));
        C2308241FGp.LIZ(LLJJL(), getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter$observeData$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2345151GkI) obj).LJIIJ);
            }
        }, new ALambdaS933S0100000_49(this, 125));
        if (eCLiveABUtils.getECOM_LIVE_ENABLE_EXPLAIN_BAR()) {
            C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344491GjE.class), new ALambdaS933S0100000_49(this, 123));
        }
        Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
        InterfaceC624920OWh interfaceC624920OWhLIZ = C623880OSh.LIZ().LIZ();
        final ?? r0 = new C0ONJ() { // from class: X.1GjF
            @Override // X.C0ONJ
            public final void LIZ(ECShowPromotionCardGuide params) {
                PromotionLinearLayoutManager promotionLinearLayoutManager3;
                Intrinsics.checkNotNullParameter(params, "params");
                LivePromotionListListingPresenter livePromotionListListingPresenter = this.LIZ;
                if (livePromotionListListingPresenter.h != null && (promotionLinearLayoutManager3 = livePromotionListListingPresenter.g) != null) {
                    int iFindFirstVisibleItemPosition = promotionLinearLayoutManager3.findFirstVisibleItemPosition();
                    PromotionLinearLayoutManager promotionLinearLayoutManager4 = this.LIZ.g;
                    LivePromotionListPageAdapter livePromotionListPageAdapter2 = null;
                    if (promotionLinearLayoutManager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                        promotionLinearLayoutManager4 = null;
                    }
                    int iFindLastVisibleItemPosition = promotionLinearLayoutManager4.findLastVisibleItemPosition();
                    ArrayList arrayList = (ArrayList) this.LIZ.LLJJL().jl1();
                    Iterator it = arrayList.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(((C0OP6) it.next()).getPromotionId(), params.getPromotionId())) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf.intValue() >= 0) {
                        int iIntValue = numValueOf.intValue();
                        LivePromotionListPageAdapter livePromotionListPageAdapter3 = this.LIZ.h;
                        if (livePromotionListPageAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            livePromotionListPageAdapter2 = livePromotionListPageAdapter3;
                        }
                        int i2 = iIntValue + (livePromotionListPageAdapter2.d ? 1 : 0);
                        if (iFindFirstVisibleItemPosition <= i2 && i2 < iFindLastVisibleItemPosition) {
                            ((C0OP6) arrayList.get(i2)).getClientData().LJ = params;
                            this.LIZ.LLJZ(CollectionsKt__CollectionsJVMKt.listOf(new UpdateLocalViewArgument(i2, UpdateLocalViewType.UPDATE_ALL)));
                        }
                    }
                }
            }
        };
        interfaceC624920OWhLIZ.LIZJ("show_promotion_card_guide", new AbstractC624930OWi<ECShowPromotionCardGuide>(r0) { // from class: X.0ONI
            public final C0ONJ LIZ;

            {
                Intrinsics.checkNotNullParameter(r0, "handler");
                this.LIZ = r0;
            }

            @Override // X.AbstractC624930OWi
            public final void LIZ(Context context, ECShowPromotionCardGuide eCShowPromotionCardGuide, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
                String bizName;
                ECShowPromotionCardGuide eCShowPromotionCardGuide2 = eCShowPromotionCardGuide;
                if (eCShowPromotionCardGuide2 != null) {
                    bizName = eCShowPromotionCardGuide2.getBizName();
                } else {
                    bizName = null;
                }
                if (bizName != null && eCShowPromotionCardGuide2.getPromotionId() != null && eCShowPromotionCardGuide2.getUrl() != null) {
                    ECSPService eCSPService = ECSPService.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ec_live_show_promotion_card_guide_ability_");
                    sb.append(eCShowPromotionCardGuide2.getBizName());
                    if (eCSPService.getInt(StringBuilderCache.release(sb), 0) == 0) {
                        this.LIZ.LIZ(eCShowPromotionCardGuide2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ec_live_show_promotion_card_guide_ability_");
                        sb2.append(eCShowPromotionCardGuide2.getBizName());
                        eCSPService.setInt(StringBuilderCache.release(sb2), 1);
                        if (interfaceC2346711Gmo != null) {
                            interfaceC2346711Gmo.onSuccess();
                            return;
                        }
                        return;
                    }
                    if (interfaceC2346711Gmo == null) {
                        return;
                    }
                    interfaceC2346711Gmo.onFail(1, null);
                    return;
                }
                if (interfaceC2346711Gmo == null) {
                    return;
                }
                interfaceC2346711Gmo.onFail(0, null);
            }
        });
        EventBusWrapper.register(this);
        InterfaceC624960OWl ability = C623880OSh.LIZ().LIZ().getAbility();
        if ((ability instanceof C0OS9) && (c0os9 = (C0OS9) ability) != null) {
            c0os9.LIZ = this;
        }
    }

    public static View LLJLILLLLZIIL(C0OIF c0oif) {
        C0OP6 c0op6;
        ECPromotionCartStepperInfo stepperInfo;
        PromotionParams promotion = c0oif.getPromotion();
        if (promotion != null && (c0op6 = promotion.a) != null && (stepperInfo = c0op6.getStepperInfo()) != null) {
            Integer numValueOf = Integer.valueOf(stepperInfo.getCartNum());
            if (numValueOf.intValue() > 0) {
                numValueOf.intValue();
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0oif.itemView, R.id._1ux_res_0x7f0ab50c);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0oif.itemView, R.id.nl0);
    }

    public final void LLJZ(final List<UpdateLocalViewArgument> list) {
        Object objCreateFailure;
        PromotionRecyclerView promotionRecyclerView = this.f;
        PromotionRecyclerView promotionRecyclerView2 = null;
        if (promotionRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView = null;
        }
        if (!promotionRecyclerView.isComputingLayout()) {
            try {
                for (UpdateLocalViewArgument updateLocalViewArgument : list) {
                    LivePromotionListPageAdapter livePromotionListPageAdapter = this.h;
                    if (livePromotionListPageAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        livePromotionListPageAdapter = null;
                    }
                    livePromotionListPageAdapter.notifyItemChanged(updateLocalViewArgument.getPosition(), updateLocalViewArgument.getType());
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.pre.liv165", "oadaditcha", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        PromotionRecyclerView promotionRecyclerView3 = this.f;
        if (promotionRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            promotionRecyclerView2 = promotionRecyclerView3;
        }
        TimonTransmit.android_view_View_post(promotionRecyclerView2, new Runnable() { // from class: X.1CdO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure2;
                List<UpdateLocalViewArgument> list2 = list;
                LivePromotionListListingPresenter livePromotionListListingPresenter = this;
                try {
                    for (UpdateLocalViewArgument updateLocalViewArgument2 : list2) {
                        LivePromotionListPageAdapter livePromotionListPageAdapter2 = livePromotionListListingPresenter.h;
                        if (livePromotionListPageAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            livePromotionListPageAdapter2 = null;
                        }
                        livePromotionListPageAdapter2.notifyItemChanged(updateLocalViewArgument2.getPosition(), updateLocalViewArgument2.getType());
                    }
                    objCreateFailure2 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.pro23.pre.LivePromotionListListingPresenter$onAdapterDataItemChange$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl2 != null) {
                    ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl2);
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEditShopCartSuccess(EditShopCartSuccessEvent event) {
        int iIntValue;
        C2219541BnB<?> c2219541BnB;
        Integer intOrNull;
        long jLongValue;
        C0OP6 next;
        AddCartProductInfoData addCartProductInfoData;
        Integer numInvoke;
        Intrinsics.checkNotNullParameter(event, "event");
        Function0<Integer> function0 = LLJJL().W;
        if (function0 != null && (numInvoke = function0.invoke()) != null) {
            iIntValue = numInvoke.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == (!LLJJL().G ? 1 : 0) && (c2219541BnB = LLJJL().x) != null) {
            boolean zAreEqual = Intrinsics.areEqual(event.getAction(), "sub");
            String productId = event.getProductId();
            String comboId = event.getComboId();
            String comboNum = event.getComboNum();
            if (comboNum != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(comboNum);
            } else {
                intOrNull = null;
            }
            String from = event.getFrom();
            if (from == null) {
                from = "edit_cart_from_other";
            }
            C623310OQc c623310OQc = LLJJL().M;
            String productId2 = event.getProductId();
            if (productId2 == null) {
                productId2 = "";
            }
            Long lLIZ = c623310OQc.LIZ(productId2);
            if (lLIZ != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = -1;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<C0OP6> it = LLJJL().jl1().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getProductId(), event.getProductId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0OP6 c0op6 = next;
            if (c0op6 != null) {
                addCartProductInfoData = new AddCartProductInfoData(c0op6.getProductId(), c0op6.mo264getTitle(), c0op6.mo263getPrice());
            } else {
                addCartProductInfoData = new AddCartProductInfoData(null, null, null);
            }
            c2219541BnB.sendEvent(new C2344751Gje(new LiveLigoCartStatusChangeEventData(zAreEqual ? 1 : 0, productId, comboId, intOrNull, from, new AddCartExtraData("live_product_list", jLongValue, jCurrentTimeMillis, addCartProductInfoData))));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:245:0x055b  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAddToShopCartSuccess(com.bytedance.android.ec.model.event.AddShopCartSuccessEvent r30) {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter.onAddToShopCartSuccess(com.bytedance.android.ec.model.event.AddShopCartSuccessEvent):void");
    }

    public final void LLJZIJLIL(int i, int i2) {
        Object objCreateFailure;
        if (i >= 0) {
            try {
                PromotionLinearLayoutManager promotionLinearLayoutManager = this.g;
                PromotionLinearLayoutManager promotionLinearLayoutManager2 = null;
                if (promotionLinearLayoutManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                    promotionLinearLayoutManager = null;
                }
                promotionLinearLayoutManager.a = true;
                PromotionLinearLayoutManager promotionLinearLayoutManager3 = this.g;
                if (promotionLinearLayoutManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                } else {
                    promotionLinearLayoutManager2 = promotionLinearLayoutManager3;
                }
                promotionLinearLayoutManager2.scrollToPositionWithOffset(i, i2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.pre.liv165", "scr1tposwoff1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Gjc] */
    public LivePromotionListListingPresenter(Fragment fragment, String str) {
        super(fragment, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = true;
        this.k = new C2344741Gjd(new ALambdaS882S0100000_51(this, 93), new ALambdaS882S0100000_51(this, 94));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(271));
        this.f6844m = new IGlobalPropertyChangeListener<String>() { // from class: X.1Gjc
            @Override // com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener
            public final void onValueChanged(String str2) {
                AbstractC623910OSk abstractC623910OSk = this.LIZ.LLJJL().n;
                if (abstractC623910OSk instanceof C623930OSm) {
                    C623930OSm c623930OSm = (C623930OSm) abstractC623910OSk;
                    this.LIZ.LJZL(c623930OSm.LIZ, c623930OSm.LIZIZ);
                    this.LIZ.LLJJL().n = null;
                }
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 92));
        this.o = true;
    }

    @Override // X.InterfaceC624020OSv
    public final void LJZL(String productId, String str) {
        ALambdaS218S1100000_42 aLambdaS218S1100000_42;
        Unit unit;
        C0OIF c0oif;
        Intrinsics.checkNotNullParameter(productId, "productId");
        ECLogService.INSTANCE.tag("LiveAddCart").i("onAddCart");
        PromotionLinearLayoutManager promotionLinearLayoutManager = this.g;
        C0OP6 c0op6 = null;
        if (promotionLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            promotionLinearLayoutManager = null;
        }
        int iFindFirstVisibleItemPosition = promotionLinearLayoutManager.findFirstVisibleItemPosition();
        PromotionLinearLayoutManager promotionLinearLayoutManager2 = this.g;
        if (promotionLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            promotionLinearLayoutManager2 = null;
        }
        int iFindLastVisibleItemPosition = promotionLinearLayoutManager2.findLastVisibleItemPosition();
        Integer num = LLJJL().D;
        if (num != null && num.intValue() == 1) {
            aLambdaS218S1100000_42 = new ALambdaS218S1100000_42(str, this, 0);
        } else {
            aLambdaS218S1100000_42 = null;
        }
        List<C0OP6> listJl1 = LLJJL().jl1();
        if (!listJl1.isEmpty()) {
            Iterator<C0OP6> it = listJl1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it.next().getProductId(), productId)) {
                    Iterator<C0OP6> it2 = listJl1.iterator();
                    int i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (Intrinsics.areEqual(it2.next().getProductId(), productId)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    LivePromotionListPageAdapter livePromotionListPageAdapter = this.h;
                    if (livePromotionListPageAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        livePromotionListPageAdapter = null;
                    }
                    int i2 = i + (livePromotionListPageAdapter.d ? 1 : 0);
                    if (iFindFirstVisibleItemPosition <= i2 && i2 < iFindLastVisibleItemPosition) {
                        PromotionRecyclerView promotionRecyclerView = this.f;
                        if (promotionRecyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            promotionRecyclerView = null;
                        }
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = promotionRecyclerView.findViewHolderForAdapterPosition(i2);
                        if ((viewHolderFindViewHolderForAdapterPosition instanceof C0OIF) && (c0oif = (C0OIF) viewHolderFindViewHolderForAdapterPosition) != null) {
                            Integer num2 = LLJJL().C;
                            if ((num2 == null || num2.intValue() != 2) && !C2344991Gk2.LIZ(LLJJL().gl1().getRoomId(), LLJJL().o.LJJIIZI())) {
                                View view = c0oif.getView(PromotionCardModuleName.AddCartModule);
                                PromotionParams promotion = c0oif.getPromotion();
                                if (promotion != null) {
                                    c0op6 = promotion.a;
                                }
                                UtilityKotlinExtentionsKt.LIZLLL(view, c0op6, new ALambdaS626S0200000_51(this, (LivePromotionListListingPresenter) aLambdaS218S1100000_42, (Function0<Unit>) 2));
                                return;
                            }
                            Context context = getQContext().context();
                            PromotionParams promotion2 = c0oif.getPromotion();
                            if (promotion2 != null) {
                                c0op6 = promotion2.a;
                            }
                            if (!LLJLIL(context, c0op6, c0oif.getView(PromotionCardModuleName.ImageAreaModule), false, null, aLambdaS218S1100000_42) && aLambdaS218S1100000_42 != null) {
                                aLambdaS218S1100000_42.invoke();
                                return;
                            }
                            return;
                        }
                        if (aLambdaS218S1100000_42 != null) {
                            aLambdaS218S1100000_42.invoke();
                            unit = Unit.INSTANCE;
                        } else {
                            return;
                        }
                    } else if (aLambdaS218S1100000_42 != null) {
                        aLambdaS218S1100000_42.invoke();
                        unit = Unit.INSTANCE;
                    } else {
                        return;
                    }
                    if (unit != null) {
                        return;
                    }
                }
            }
        }
        if (aLambdaS218S1100000_42 != null) {
            aLambdaS218S1100000_42.invoke();
        }
    }

    public final boolean LLJLIL(final Context context, C0OP6 c0op6, View view, boolean z, String str, Function0<Unit> function0) {
        String cover;
        View promotionListCartEntryIconView;
        String str2;
        View view2;
        float[] promotionListCartLocalCartEntryLoc;
        if (view == null) {
            return true;
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class);
        Object service = eCSdk.getService(IECCommonService.class);
        float[] fArrLIZ = null;
        if (c0op6 != null) {
            cover = c0op6.getCover();
        } else {
            cover = null;
        }
        if (context == null || cover == null || service == null) {
            return true;
        }
        if (iLiveCommerceService != null) {
            promotionListCartEntryIconView = iLiveCommerceService.getPromotionListCartEntryIconView();
        } else {
            promotionListCartEntryIconView = null;
        }
        if (z) {
            view2 = new FrameLayout(context) { // from class: X.048O
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d34fc, this, true);
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECAddCartMotionCommonLayout", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECAddCartMotionCommonLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
        } else {
            C048Q c048q = new C048Q(context);
            if (str == null) {
                str2 = cover;
            } else {
                str2 = str;
            }
            ImageHelper.LJ(c048q.a, str2, new C1886380z4z("ec_live", "list_add_cart_view"), null, null, 120);
            view2 = c048q;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredWidth = view2.getMeasuredWidth();
        int measuredHeight = view2.getMeasuredHeight();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 0.3f), ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 0.3f));
        if (iLiveCommerceService != null) {
            promotionListCartLocalCartEntryLoc = iLiveCommerceService.getPromotionListCartLocalCartEntryLoc();
            if (promotionListCartLocalCartEntryLoc != null) {
                fArrLIZ = promotionListCartLocalCartEntryLoc;
            }
            if (!C2344991Gk2.LIZ(LLJJL().gl1().getRoomId(), LLJJL().o.LJJIIZI()) && fArrLIZ != null) {
                int i = C0OE5.LIZ;
                float[] fArrLIZJ = C0OE5.LIZJ(view);
                if (str != null) {
                    cover = str;
                }
                return C2344991Gk2.LIZIZ(context, fArrLIZJ, fArrLIZ, 0L, cover, new ALambdaS324S0300000_51(promotionListCartLocalCartEntryLoc, (float[]) iLiveCommerceService, (ILiveCommerceService) function0, (Function0<Unit>) 10));
            }
            int i2 = C0OE5.LIZ;
            return C2345001Gk3.LIZ(context, C0OE5.LIZJ(view), promotionListCartLocalCartEntryLoc, view, promotionListCartEntryIconView, 0L, view2, Float.valueOf(measuredWidth), Float.valueOf(measuredHeight), true, animatorSet, new ALambdaS324S0300000_51(promotionListCartLocalCartEntryLoc, (float[]) iLiveCommerceService, (ILiveCommerceService) function0, (Function0<Unit>) 11));
        }
        promotionListCartLocalCartEntryLoc = null;
        if (promotionListCartEntryIconView != null) {
            fArrLIZ = C1358510lLa.LIZ(promotionListCartEntryIconView);
        }
        if (!C2344991Gk2.LIZ(LLJJL().gl1().getRoomId(), LLJJL().o.LJJIIZI())) {
        }
        int i22 = C0OE5.LIZ;
        return C2345001Gk3.LIZ(context, C0OE5.LIZJ(view), promotionListCartLocalCartEntryLoc, view, promotionListCartEntryIconView, 0L, view2, Float.valueOf(measuredWidth), Float.valueOf(measuredHeight), true, animatorSet, new ALambdaS324S0300000_51(promotionListCartLocalCartEntryLoc, (float[]) iLiveCommerceService, (ILiveCommerceService) function0, (Function0<Unit>) 11));
    }
}
