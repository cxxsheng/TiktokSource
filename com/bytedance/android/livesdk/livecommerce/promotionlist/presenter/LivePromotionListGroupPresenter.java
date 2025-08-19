package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.C0O67;
import X.C0OV6;
import X.C1896680zLb;
import X.C1GAE;
import X.C1GO1;
import X.C2219541BnB;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C2344151Gig;
import X.C2344481GjD;
import X.C2344881Gjr;
import X.C2344941Gjx;
import X.C2344951Gjy;
import X.C2344961Gjz;
import X.C2345151GkI;
import X.C2345171GkK;
import X.C2345211GkO;
import X.C2345231GkQ;
import X.C2345241GkR;
import X.C2345251GkS;
import X.C2345261GkT;
import X.C2345271GkU;
import X.C2345291GkW;
import X.C2345311GkY;
import X.C2346251Gm4;
import X.C2346261Gm5;
import X.C291470BNu;
import X.C622090OLk;
import X.InterfaceC1902420zUr;
import X.InterfaceC2345301GkX;
import Y.ACListenerS74S0100000_37;
import Y.AObjectS152S0100000_14;
import Y.AObjectS186S0100000_51;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.live.api.commerce.event.ECShoppingCartTaskEvent;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicType;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.IronListHeaderModule;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.IronPromotionListToast;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListHintBarModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListListingModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListTabModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListTopModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.ECHostLiveNoPromotionLayoutImpl;
import com.bytedance.android.livesdk.livecommerce.view.ECLoadingStateView;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListFloatBottomHeightEventData;
import com.bytedance.android.shopping.ligo.context.LigoViewManager;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LivePromotionListGroupPresenter extends AbstractC2345521Gkt implements ILigoContainerAbility, ILigoEventListener {
    public ECLoadingStateView e;
    public ECHostLiveNoPromotionLayoutImpl f;
    public IronPromotionListBackgroundView g;
    public IronPromotionListToast h;
    public boolean i;
    public View j;
    public FrameLayout k;
    public Space l;

    /* renamed from: m, reason: collision with root package name */
    public Space f6842m;
    public FrameLayout n;
    public final Lazy o;
    public boolean p;
    public float q;
    public final List<InterfaceC2345301GkX> r;
    public C2219541BnB<?> s;

    /* renamed from: t, reason: collision with root package name */
    public LigoViewManager f6843t;
    public final Set<ViewGroup> u;
    public boolean v;

    public final PromotionListController LLJLIL() {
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
        super.onUnBind();
        C2219541BnB<?> c2219541BnB = this.s;
        if (c2219541BnB != null) {
            c2219541BnB.removeEventListener(this);
        }
        IronPromotionListToast ironPromotionListToast = this.h;
        ECCustomizedElementView eCCustomizedElementView = null;
        if (ironPromotionListToast == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toastView");
            ironPromotionListToast = null;
        }
        ironPromotionListToast.LIZ();
        IronPromotionListBackgroundView ironPromotionListBackgroundView = this.g;
        if (ironPromotionListBackgroundView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
            ironPromotionListBackgroundView = null;
        }
        if (ironPromotionListBackgroundView.l && ironPromotionListBackgroundView.j != null) {
            ECCustomizedElementView eCCustomizedElementView2 = ironPromotionListBackgroundView.j;
            if (eCCustomizedElementView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightInterestView");
            } else {
                eCCustomizedElementView = eCCustomizedElementView2;
            }
            eCCustomizedElementView.LIZLLL();
        }
        LivePromotionListParams livePromotionListParamsFl1 = LLJJL().fl1();
        if (livePromotionListParamsFl1 != null && livePromotionListParamsFl1.getRoomId() != null) {
            LLJLIL().LJJLIIIJ().clear();
        }
        for (ViewGroup viewGroup : this.u) {
            LigoViewManager ligoViewManager = this.f6843t;
            if (ligoViewManager != null) {
                ligoViewManager.unload(viewGroup);
            }
        }
        this.u.clear();
        this.v = false;
        ((ArrayList) this.r).clear();
    }

    /* JADX WARN: Type inference failed for: r1v39, types: [X.1GkJ] */
    @Override // X.AbstractC2345521Gkt
    public final void LLJL() {
        String roomId;
        String roomUniqueKey;
        C1896680zLb c1896680zLbLIZ;
        Map<String, Object> mapGeneraInitialData;
        Map mutableMap;
        final C622090OLk c622090OLkHl1 = LLJJL().hl1();
        c622090OLkHl1.getClass();
        C2219541BnB<?> c2219541BnB = new C2219541BnB<>(this);
        c622090OLkHl1.h = c2219541BnB;
        LiveRoomParams liveRoomParams = (LiveRoomParams) c622090OLkHl1.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        String str = null;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
            roomUniqueKey = null;
        }
        ControllerCenter.LJIIIIZZ(roomId, roomUniqueKey).LLIIZ(c2219541BnB);
        this.s = c2219541BnB;
        c2219541BnB.addEventListener(this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveRoomParams liveRoomParams2 = (LiveRoomParams) c622090OLkHl1.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        if (liveRoomParams2 != null && (mapGeneraInitialData = liveRoomParams2.generaInitialData()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapGeneraInitialData)) != null) {
            try {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                JSONObject jSONObjectAddToCartEntranceInfo = liveRoomParams2.addToCartEntranceInfo();
                Iterator<String> itKeys = jSONObjectAddToCartEntranceInfo.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!mutableMap.containsKey(next)) {
                        linkedHashMap2.put(next, jSONObjectAddToCartEntranceInfo.get(next));
                    }
                }
                mutableMap.put("cart_track_params", linkedHashMap2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.pre.liv180", "glig1ini1d", "java/lang/Exception", ProfileManager.VERSION);
                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
            }
            linkedHashMap.putAll(mutableMap);
        }
        linkedHashMap.put("ecom_scene_id", ControllerCenter.LIZIZ(null).LIZ());
        String liveListChannel = LLJJL().gl1().getLiveListChannel();
        if (liveListChannel != null) {
            linkedHashMap.put("live_list_channel", liveListChannel);
        }
        Fragment lifecycleOwner = getFragment();
        ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(c622090OLkHl1, 179);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f6843t = new LigoViewManager(lifecycleOwner, linkedHashMap, c622090OLkHl1.h, aLambdaS845S0100000_14, null, new C0O67() { // from class: X.0OI8
            @Override // X.C0O67
            public final String LIZ() {
                return "good_list";
            }

            @Override // X.C0O67
            public final void LIZIZ(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C622230OLy c622230OLy = new C622230OLy(eventName, c622090OLkHl1);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        c622230OLy.LIZJ(entry.getKey(), entry.getValue());
                    }
                }
                c622230OLy.LJII(null);
            }
        });
        LLJJL().x = this.s;
        LLJJL().y = this.f6843t;
        ECLoadingStateView eCLoadingStateView = (ECLoadingStateView) getQuery().find(R.id.hdf).view();
        eCLoadingStateView.setRetryClickListener(new ACListenerS74S0100000_37(this, 12));
        this.e = eCLoadingStateView;
        ECHostLiveNoPromotionLayoutImpl eCHostLiveNoPromotionLayoutImpl = (ECHostLiveNoPromotionLayoutImpl) getQuery().find(R.id.sfy).view();
        eCHostLiveNoPromotionLayoutImpl.setIronNoPromotion(PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f11293c));
        this.f = eCHostLiveNoPromotionLayoutImpl;
        this.g = (IronPromotionListBackgroundView) getQuery().find(R.id.ndx).view();
        this.h = (IronPromotionListToast) getQuery().find(R.id.l8s).view();
        FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.f_v_res_0x7f0a2cfa).view();
        frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1GkF
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i4 - i2 != i8 - i6) {
                    C2330211G3c.LIZLLL(this.a.LLJJL(), new AbstractC2344901Gjt() { // from class: X.1GkG
                    });
                }
            }
        });
        this.k = frameLayout;
        this.k = (FrameLayout) getQuery().find(R.id.f_v_res_0x7f0a2cfa).view();
        Space space = (Space) getQuery().find(R.id.oyl).view();
        space.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1GjZ
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i3 - i;
                if (i9 != 0 && i9 != i7 - i5) {
                    LivePromotionListViewModel livePromotionListViewModelLLJJL = this.a.LLJJL();
                    UIUtils.getScreenWidth(this.a.getQContext().context());
                    C2330211G3c.LIZLLL(livePromotionListViewModelLLJJL, new AbstractC2344901Gjt() { // from class: X.1GjT
                    });
                }
            }
        });
        this.l = space;
        this.f6842m = (Space) getQuery().find(R.id.oyh).view();
        this.n = (FrameLayout) getQuery().find(R.id.i3o).view();
        LivePromotionListViewModel livePromotionListViewModelLLJJL = LLJJL();
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_CARD_TAG_SDK_CACHE()) {
            c1896680zLbLIZ = C1896680zLb.c.LIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()));
        } else {
            c1896680zLbLIZ = null;
        }
        livePromotionListViewModelLLJJL.Z = c1896680zLbLIZ;
        C2219541BnB<?> c2219541BnB2 = this.s;
        if (c2219541BnB2 != null) {
            c2219541BnB2.registerTokenView("livelist_tab", (ViewGroup) getQuery().find(R.id.i75).view(), getQuery().find(R.id.c7__res_0x7f0a18e9).view());
        }
        C2219541BnB<?> c2219541BnB3 = this.s;
        if (c2219541BnB3 != null) {
            c2219541BnB3.registerTokenView("livelist", (ViewGroup) getQuery().find(R.id.i5c).view(), getQuery().find(R.id.i5b).view());
        }
        C2219541BnB<?> c2219541BnB4 = this.s;
        if (c2219541BnB4 != null) {
            c2219541BnB4.registerTokenView("livelist_banner", (ViewGroup) getQuery().find(R.id.i0c).view(), getQuery().find(R.id.kjg).view());
        }
        C2219541BnB<?> c2219541BnB5 = this.s;
        if (c2219541BnB5 != null) {
            c2219541BnB5.setLoadLigoBatchListener(AFLambdaS356S0000000_4.get$arr$(112));
        }
        C2219541BnB<?> c2219541BnB6 = this.s;
        if (c2219541BnB6 != null) {
            c2219541BnB6.setUnloadLigoBatchListener(AFLambdaS356S0000000_4.get$arr$(113));
        }
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter$observeData$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LJI;
            }
        }, new LivePromotionListGroupPresenter$observeData$2(this));
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter$observeData$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LIZLLL;
            }
        }, new LivePromotionListGroupPresenter$observeData$4(this));
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter$observeData$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LJII;
            }
        }, new LivePromotionListGroupPresenter$observeData$6(this));
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter$observeData$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LJIIIZ;
            }
        }, new LivePromotionListGroupPresenter$observeData$8(this));
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter$observeData$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C2345151GkI) obj).LJIIJJI);
            }
        }, new LivePromotionListGroupPresenter$observeData$10(this));
        C2308241FGp.LIZ(LLJJL(), getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter$observeData$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2345151GkI) obj).LJIIJ);
            }
        }, new ALambdaS898S0100000_14(this, 153));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344951Gjy.class), new LivePromotionListGroupPresenter$observeData$13(this));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344961Gjz.class), new LivePromotionListGroupPresenter$observeData$14(this));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C1GAE.class), new LivePromotionListGroupPresenter$observeData$15(this));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2345211GkO.class), new LivePromotionListGroupPresenter$observeData$16(this));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2346251Gm4.class), new ALambdaS935S0100000_51(this, 70));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2345241GkR.class), new ALambdaS935S0100000_51(this, 71));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2346261Gm5.class), new ALambdaS935S0100000_51(this, 72));
        LLJJL().v.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 5));
        LLJJL().v.b.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS186S0100000_51(this, 1));
        C2219541BnB<?> c2219541BnB7 = this.s;
        if (c2219541BnB7 != null) {
            c2219541BnB7.addGlobalPropertyChangeListener("bottom_open_region_height", new IGlobalPropertyChangeListener<Integer>() { // from class: X.1Gjo
                @Override // com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener
                public final void onValueChanged(Integer num) {
                    int iIntValue;
                    Integer num2 = num;
                    LivePromotionListViewModel livePromotionListViewModelLLJJL2 = this.LIZ.LLJJL();
                    int iIntValue2 = 0;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    C2330211G3c.LJ(livePromotionListViewModelLLJJL2, new C2344621GjR(iIntValue));
                    C2219541BnB<?> c2219541BnB8 = this.LIZ.LLJJL().x;
                    if (c2219541BnB8 != null) {
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        }
                        final LiveLigoListFloatBottomHeightEventData liveLigoListFloatBottomHeightEventData = new LiveLigoListFloatBottomHeightEventData(iIntValue2);
                        c2219541BnB8.sendEvent(new AbstractC2344841Gjn<LiveLigoListFloatBottomHeightEventData>(liveLigoListFloatBottomHeightEventData) { // from class: X.1Gjp
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("ecom.promotion_list.bottom_height_changed", liveLigoListFloatBottomHeightEventData);
                                Intrinsics.checkNotNullParameter(liveLigoListFloatBottomHeightEventData, "data");
                            }
                        });
                    }
                }
            }, "live_commerce", true);
        }
        final LivePromotionListViewModel livePromotionListViewModelLLJJL2 = LLJJL();
        String openMethod = livePromotionListViewModelLLJJL2.gl1().getOpenMethod();
        String shoppingCartTaskItemId = livePromotionListViewModelLLJJL2.gl1().getShoppingCartTaskItemId();
        String shoppingCartTaskMetaID = livePromotionListViewModelLLJJL2.gl1().getShoppingCartTaskMetaID();
        int shoppingCartTaskScene = livePromotionListViewModelLLJJL2.gl1().getShoppingCartTaskScene();
        if (TextUtils.equals(openMethod, "live_shopping_cart") && !TextUtils.isEmpty(shoppingCartTaskItemId) && !TextUtils.isEmpty(shoppingCartTaskMetaID)) {
            if (shoppingCartTaskScene != 1) {
                if (shoppingCartTaskScene == 2) {
                    str = "live_room_click_cart_by_task_list";
                }
            } else {
                str = "live_room_click_cart_by_accident";
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(shoppingCartTaskMetaID) && !TextUtils.isEmpty(shoppingCartTaskItemId)) {
                LivePromotionListRepository livePromotionListRepository = livePromotionListViewModelLLJJL2.p;
                ?? r1 = new InterfaceC1902420zUr<C2345171GkK>() { // from class: X.1GkJ
                    @Override // X.InterfaceC1902420zUr
                    public final void onError(Throwable th) {
                    }

                    @Override // X.InterfaceC1902420zUr
                    public final void onSuccess(C2345171GkK c2345171GkK) {
                        C2345171GkK c2345171GkK2 = c2345171GkK;
                        if (c2345171GkK2 != null && TextUtils.equals(c2345171GkK2.LIZIZ(), "ok") && c2345171GkK2.LIZ() == 0) {
                            C2330211G3c.LIZLLL(livePromotionListViewModelLLJJL2, new C2345241GkR(c2345171GkK2));
                        }
                        EventBusWrapper.post(new ECShoppingCartTaskEvent("", "", 1, 1, "", ""));
                    }
                };
                livePromotionListRepository.LJIIJJI.getClass();
                CoreRequests.LJIIL(shoppingCartTaskMetaID, shoppingCartTaskItemId, str, r1);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener
    public void onEvent(LigoEvent event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C2345261GkT) {
            C2330211G3c.LIZLLL(LLJJL(), new C2345311GkY(((C2345261GkT) event).LIZIZ));
            return;
        }
        if (event instanceof C2345291GkW) {
            LivePromotionListViewModel livePromotionListViewModelLLJJL = LLJJL();
            event.getClass();
            C2330211G3c.LIZLLL(livePromotionListViewModelLLJJL, new C2345271GkU());
            return;
        }
        if (event instanceof C2345251GkS) {
            boolean z = ((C2345251GkS) event).LIZIZ;
            View view = getFragment().getView();
            if (view == null) {
                return;
            }
            if (z) {
                view.animate().translationY(0.0f).setDuration(300L).start();
                return;
            } else {
                view.animate().translationY(view.getMeasuredHeight()).setDuration(300L).start();
                return;
            }
        }
        if (event instanceof C2345231GkQ) {
            C2345231GkQ c2345231GkQ = (C2345231GkQ) event;
            if (c2345231GkQ.LIZIZ) {
                LLJJL().ol1();
                return;
            }
            if (c2345231GkQ.LIZJ) {
                LLJJL().rl1(0, true);
            } else {
                LLJJL().rl1(null, false);
            }
            if (!c2345231GkQ.LIZLLL) {
                return;
            }
            C2330211G3c.LIZLLL(LLJJL(), C2344941Gjx.LIZ);
            return;
        }
        if (!(event instanceof C2344881Gjr)) {
            return;
        }
        C2330211G3c.LIZLLL(LLJJL(), new C2344481GjD(new C1GO1(new DynamicRegion(null, DynamicType.UNKNOWN.getValue(), null, null, 0), "quit", true, null)));
    }

    public final void LLJLLL(String str, boolean z) {
        Context context = getQContext().context();
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            ECToast.INSTANCE.showToast(context, str, Boolean.valueOf(z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListGroupPresenter(Fragment fragment, String str) {
        super(fragment, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 180));
        this.r = new ArrayList();
        this.u = new LinkedHashSet();
    }

    public static final void LLJLILLLLZIIL(LivePromotionListGroupPresenter livePromotionListGroupPresenter, int i) {
        Space space = livePromotionListGroupPresenter.l;
        if (space != null) {
            Context context = livePromotionListGroupPresenter.getQContext().context();
            Lazy lazy = UtilityKotlinExtentionsKt.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            C291470BNu.LJFF(space, (int) UtilityKotlinExtentionsKt.LIZ(i, context));
        }
        Space space2 = livePromotionListGroupPresenter.f6842m;
        if (space2 != null) {
            Context context2 = livePromotionListGroupPresenter.getQContext().context();
            Lazy lazy2 = UtilityKotlinExtentionsKt.LIZ;
            Intrinsics.checkNotNullParameter(context2, "context");
            C291470BNu.LJFF(space2, (int) UtilityKotlinExtentionsKt.LIZ(i, context2));
        }
        livePromotionListGroupPresenter.q = UtilityKotlinExtentionsKt.LIZ(i, livePromotionListGroupPresenter.getQContext().context());
        if (i > 0) {
            livePromotionListGroupPresenter.getQuery().find(R.id.i75).view().setBackgroundColor(-1);
            livePromotionListGroupPresenter.getQuery().find(R.id.i0c).view().setBackgroundColor(-1);
        }
    }

    public final void LLJZ(boolean z, boolean z2) {
        int i;
        View view;
        int i2 = 0;
        if (z2) {
            if (!z) {
                i2 = 8;
            }
            this.p = z;
            LLJJL().p.LJIIIZ = z;
            getQContext().getUiManager().setVisibility(IronListHeaderModule.class, i2);
            QUIManager uiManager = getQContext().getUiManager();
            if (LLJJL().bl1()) {
                i = 8;
            } else {
                i = i2;
            }
            uiManager.setVisibility(LivePromotionListTopModule.class, i);
            getQContext().getUiManager().setVisibility(LivePromotionListTabModule.class, i2);
            getQContext().getUiManager().setVisibility(LivePromotionListHintBarModule.class, i2);
            getQContext().getUiManager().setVisibility(LivePromotionListListingModule.class, i2);
            if (!z && (view = this.j) != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (!this.p) {
            return;
        }
        if (!z) {
            i2 = 4;
        }
        getQContext().getUiManager().setVisibility(LivePromotionListHintBarModule.class, i2);
        getQContext().getUiManager().setVisibility(LivePromotionListListingModule.class, i2);
    }
}
