package com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel;

import X.AbstractC2344901Gjt;
import X.AbstractC2345391Gkg;
import X.AbstractC2345681Gl9;
import X.AbstractC623910OSk;
import X.C01PG;
import X.C0E4G;
import X.C0OIJ;
import X.C0OIQ;
import X.C0OJ6;
import X.C0OJ7;
import X.C0OJ8;
import X.C0OJB;
import X.C0OP6;
import X.C0OP7;
import X.C0OV6;
import X.C0OVU;
import X.C0OY4;
import X.C1880920ywB;
import X.C1896680zLb;
import X.C1919170zvs;
import X.C1FA4;
import X.C1GAE;
import X.C2214561Bf9;
import X.C2219541BnB;
import X.C2301581EwD;
import X.C2330211G3c;
import X.C2344151Gig;
import X.C2344511GjG;
import X.C2344521GjH;
import X.C2344551GjK;
import X.C2344611GjQ;
import X.C2344631GjS;
import X.C2344671GjW;
import X.C2344681GjX;
import X.C2344691GjY;
import X.C2344781Gjh;
import X.C2344951Gjy;
import X.C2344961Gjz;
import X.C2345081GkB;
import X.C2345101GkD;
import X.C2345361Gkd;
import X.C2345371Gke;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345571Gky;
import X.C2346211Gm0;
import X.C2346251Gm4;
import X.C2346411GmK;
import X.C2346421GmL;
import X.C2346531GmW;
import X.C2346561GmZ;
import X.C2347091GnQ;
import X.C622090OLk;
import X.C622130OLo;
import X.C622810OOe;
import X.C623310OQc;
import X.C624620OVd;
import X.InterfaceC1702306eo;
import X.InterfaceC1902420zUr;
import X.InterfaceC2214391Bes;
import X.InterfaceC2345501Gkr;
import X.InterfaceC2345951Gla;
import X.InterfaceC2346131Gls;
import X.InterfaceC2347081GnP;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionLiveListConfig;
import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.NodeType;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.iron.helper.IronAiClientPreloadPdpController;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEnhancedSearchEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionHeaderLayoutControl;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionSingleEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionListABConfig;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageBottomData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageDynamicOpenRegion;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageHeaderData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageHintData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageListTop;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.Toggle;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.ToggleElement;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.monitor.LivePromotionListRepositoryMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListProductRefreshHandler;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.subviewmodel.LivePromotionListAiClientViewModel;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.subviewmodel.LivePromotionListExplainBarViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.ligo.api.cache.ViewCacheWrapper;
import com.bytedance.android.shopping.ligo.context.LigoViewManager;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LivePromotionListViewModel extends AbstractC2345391Gkg implements InterfaceC2345501Gkr {
    public static final /* synthetic */ int L0 = 0;
    public JSONObject A;
    public int B;
    public Integer C;
    public Integer D;
    public int E;
    public boolean F;
    public boolean G;
    public int H;
    public final C2346211Gm0 H0;
    public LivePromotionPageRoomInfo I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f6846J;
    public LivePromotionListScene K;
    public int L;
    public final C623310OQc M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public final C624620OVd f6847O;
    public final C2345371Gke P;
    public final LivePromotionListAiClientViewModel Q;
    public final LivePromotionListExplainBarViewModel R;
    public final C2345361Gkd S;
    public volatile C0OP6 T;
    public Function0<Integer> U;
    public Function1<? super String, Pair<float[], float[]>> V;
    public Function0<Integer> W;

    /* renamed from: X, reason: collision with root package name */
    public LivePromotionListViewModel f6848X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1880920ywB f6849Y;
    public C1896680zLb Z;
    public LivePromotionListParams i;
    public C622090OLk j;
    public C2345431Gkk k;
    public final InterfaceC2214391Bes l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2346131Gls f6850m;
    public AbstractC623910OSk n;
    public C0OV6 o;
    public final LivePromotionListRepository p;
    public IPromotionJumpDispatcher q;
    public WeakReference<ISkuPanelService> r;
    public C2344781Gjh s;

    /* renamed from: t, reason: collision with root package name */
    public C0E4G<C2344691GjY> f6851t;
    public LiveData<PagedList<C2344691GjY>> u;
    public final C0OJ6 v;
    public final C0OVU w;
    public C2219541BnB<?> x;
    public LigoViewManager y;
    public int z;

    public final PromotionCategory cl1() {
        return this.p.LJIILLIIL();
    }

    @Override // X.InterfaceC2345501Gkr
    public final void uV() {
        C2330211G3c.LIZLLL(this, C2344511GjG.LIZ);
    }

    public final LivePromotionListParams fl1() {
        if (this.i != null) {
            return gl1();
        }
        return null;
    }

    public final LivePromotionListParams gl1() {
        LivePromotionListParams livePromotionListParams = this.i;
        if (livePromotionListParams != null) {
            return livePromotionListParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    public final C622090OLk hl1() {
        C622090OLk c622090OLk = this.j;
        if (c622090OLk != null) {
            return c622090OLk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("promotionListParams");
        return null;
    }

    public final C2345431Gkk il1() {
        C2345431Gkk c2345431Gkk = this.k;
        if (c2345431Gkk != null) {
            return c2345431Gkk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestParam");
        return null;
    }

    public final List<C0OP6> jl1() {
        return this.p.LJIIJ.LJIIJ();
    }

    public final boolean bl1() {
        if (!ll1().LJLLJ() && !this.F) {
            return false;
        }
        return true;
    }

    public final int dl1() {
        List<PromotionCategory> list;
        Integer numValueOf;
        LivePromotionListLocalDataSource livePromotionListLocalDataSource = this.p.LJIIJ;
        PromotionCategory promotionCategory = livePromotionListLocalDataSource.LJIIIIZZ;
        if (promotionCategory != null && (list = livePromotionListLocalDataSource.LJIIIZ) != null && (numValueOf = Integer.valueOf(list.indexOf(promotionCategory))) != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final C0OIJ el1() {
        InterfaceC2345951Gla interfaceC2345951GlaLJJLIIIJLLLLLLLZ = ll1().LJJLIIIJLLLLLLLZ();
        if (interfaceC2345951GlaLJJLIIIJLLLLLLLZ != null) {
            return interfaceC2345951GlaLJJLIIIJLLLLLLLZ.LJ();
        }
        return null;
    }

    public final PromotionListController ll1() {
        String roomId;
        C0OV6 c0ov6 = this.o;
        LivePromotionListParams livePromotionListParamsFl1 = fl1();
        if (livePromotionListParamsFl1 != null) {
            roomId = livePromotionListParamsFl1.getRoomId();
        } else {
            roomId = null;
        }
        return C2344151Gig.LIZJ(c0ov6, roomId).LJJIIJ().LJJIJL();
    }

    public final C0OV6 ml1() {
        String roomId;
        C0OV6 c0ov6 = this.o;
        LivePromotionListParams livePromotionListParamsFl1 = fl1();
        if (livePromotionListParamsFl1 != null) {
            roomId = livePromotionListParamsFl1.getRoomId();
        } else {
            roomId = null;
        }
        return C2344151Gig.LIZJ(c0ov6, roomId);
    }

    @Override // X.AbstractC2345391Gkg
    public final List<AbstractC2345681Gl9> Zk1() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2345681Gl9[]{this.f6847O, this.P, this.Q, this.S, this.R});
    }

    public final void ol1() {
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        LivePromotionListRepository livePromotionListRepository = this.p;
        livePromotionListRepository.LJIIJ.LIZJ();
        PromotionListController promotionListControllerLJIJJ = livePromotionListRepository.LJIJJ();
        if (promotionListControllerLJIJJ != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI()) != null) {
            livePromotionListCacheCenterLJJJI.LJIILIIL();
        }
        C2345431Gkk c2345431Gkk = livePromotionListRepository.LIZLLL;
        if (c2345431Gkk != null) {
            c2345431Gkk.LJIJJLI = true;
            c2345431Gkk.LJIJI = "";
        }
        livePromotionListRepository.LJJ(9, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.1Gkb] */
    public final void ql1() {
        LivePromotionListRepository livePromotionListRepository = this.p;
        String anchorId = gl1().getAnchorId();
        String anchorSecId = gl1().getAnchorSecId();
        String roomId = gl1().getRoomId();
        String strLJJIIZI = ml1().LJJIIZI();
        boolean zLJJJJJ = ll1().LJJJJJ();
        String strLJIIL = C622130OLo.LJIIL(gl1().getLiveListChannel(), "live_list_card", gl1().getExtraEntranceInfo());
        Intrinsics.checkNotNullExpressionValue(strLJIIL, "getPromotionListEntranceInfo(...)");
        livePromotionListRepository.LJIL(anchorId, anchorSecId, roomId, strLJJIIZI, zLJJJJJ, strLJIIL, new InterfaceC1902420zUr<C2345101GkD>() { // from class: X.1Gkb
            @Override // X.InterfaceC1902420zUr
            public final void onError(Throwable th) {
            }

            @Override // X.InterfaceC1902420zUr
            public final void onSuccess(C2345101GkD c2345101GkD) {
                this.LIZ.setState(new ALambdaS935S0100000_51(c2345101GkD, 102));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.1Gm0] */
    public LivePromotionListViewModel() {
        InterfaceC2214391Bes livePromotionListRepositoryMonitor;
        super(0);
        if (ECLiveABUtils.INSTANCE.getENABLE_LIST_STREAM_MONITOR()) {
            livePromotionListRepositoryMonitor = new LivePromotionListRepositoryMonitor();
        } else {
            livePromotionListRepositoryMonitor = new InterfaceC2214391Bes() { // from class: X.1Ber
                @Override // X.InterfaceC2214391Bes
                public final void LIZ(AbstractC2211121BZb node) {
                    Intrinsics.checkNotNullParameter(node, "node");
                }

                @Override // X.InterfaceC2214391Bes
                public final void LIZIZ(AbstractC2346201Glz action, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC2214391Bes
                public final void clear() {
                }
            };
        }
        this.l = livePromotionListRepositoryMonitor;
        this.o = ControllerCenter.LIZLLL(null, null);
        this.p = new LivePromotionListRepository(new ALambdaS882S0100000_51(this, 117), this.d, livePromotionListRepositoryMonitor);
        C0OJ6 c0oj6 = new C0OJ6();
        c0oj6.d = this.o.LJJIIJ().LJJIIJZLJL().LJJLIIIJ();
        this.v = c0oj6;
        this.w = new C0OVU();
        this.A = new JSONObject();
        this.G = true;
        this.f6846J = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 186));
        this.K = LivePromotionListScene.NORMAL;
        this.M = new C623310OQc();
        this.f6847O = new C624620OVd(new ALambdaS934S0100000_50(this, 51), new ALambdaS882S0100000_51(this, 118));
        this.P = new C2345371Gke(new ALambdaS882S0100000_51(this, 119));
        this.Q = new LivePromotionListAiClientViewModel(new ALambdaS882S0100000_51(this, 108));
        this.R = new LivePromotionListExplainBarViewModel(this);
        this.S = new C2345361Gkd(new ALambdaS882S0100000_51(this, 109), new ALambdaS882S0100000_51(this, 110), new ALambdaS845S0100000_14(this, 185), new ALambdaS882S0100000_51(this, 111), new ALambdaS882S0100000_51(this, 112), new ALambdaS882S0100000_51(this, 113));
        this.f6849Y = new C1880920ywB();
        this.H0 = new InterfaceC2347081GnP() { // from class: X.1Gm0
            @Override // X.InterfaceC2347081GnP
            public final int LIZ() {
                Function0<Integer> function0 = this.LIZ.U;
                if (function0 != null) {
                    return function0.invoke().intValue();
                }
                return 0;
            }
        };
    }

    @Override // X.AbstractC2345391Gkg, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        WeakReference<ISkuPanelService> weakReference;
        super.onCleared();
        WeakReference<ISkuPanelService> weakReference2 = this.r;
        if (weakReference2 != null && weakReference2.get() != null && (weakReference = this.r) != null) {
            weakReference.clear();
        }
        LivePromotionListRepository livePromotionListRepository = this.p;
        livePromotionListRepository.LJIILIIL = null;
        livePromotionListRepository.LJIILJJIL.LIZ();
        LivePromotionListProductRefreshHandler livePromotionListProductRefreshHandler = livePromotionListRepository.LJFF;
        if (livePromotionListProductRefreshHandler != null) {
            livePromotionListProductRefreshHandler.LIZ.LIZ();
        }
        PromotionListController promotionListControllerLJIJJ = livePromotionListRepository.LJIJJ();
        if (promotionListControllerLJIJJ != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI()) != null) {
            if (!livePromotionListCacheCenterLJJJI.LJIILJJIL()) {
                livePromotionListCacheCenterLJJJI.LJIILIIL();
                livePromotionListCacheCenterLJJJI.LJIILL(13, false);
            }
            LivePromotionListCacheCenter.LJII(livePromotionListCacheCenterLJJJI);
        }
        ((ArrayList) livePromotionListRepository.LJIILLIIL).clear();
        if (this.i != null) {
            PromotionListController promotionListControllerLl1 = ll1();
            if (this.G) {
                promotionListControllerLl1.LJJLIL().clear();
                LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI2 = promotionListControllerLl1.LJJJI();
                if (livePromotionListCacheCenterLJJJI2 != null) {
                    promotionListControllerLl1.LJJLIL().add(new C0OY4(livePromotionListCacheCenterLJJJI2, livePromotionListCacheCenterLJJJI2, gl1().getRoomId(), this.G));
                }
            } else {
                Iterator<T> it = promotionListControllerLl1.LJJLIL().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C0OY4) next).LIZJ, gl1().getRoomId())) {
                        if (next != null) {
                            promotionListControllerLl1.LJJLIL().remove(next);
                        }
                    }
                }
            }
        }
        this.l.clear();
        C1880920ywB c1880920ywB = this.f6849Y;
        c1880920ywB.getClass();
        ECLogService.INSTANCE.tag("ItemCacheCenter").i("Clear list item view cache center");
        Iterator<Map.Entry<String, List<ViewCacheWrapper>>> it2 = c1880920ywB.LIZ.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator<T> it3 = it2.next().getValue().iterator();
            while (it3.hasNext()) {
                C2214561Bf9.LIZ(((ViewCacheWrapper) it3.next()).getView());
            }
        }
        c1880920ywB.LIZ.clear();
        this.M.LIZ.evictAll();
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_JUMPDISPATCHER_OOM_FIX()) {
            ECLiveEventHelper.LIZIZ = null;
            ECLiveEventHelper.LIZJ = null;
        }
    }

    @Override // X.InterfaceC2345501Gkr
    public final void Jy(String str) {
        C2330211G3c.LIZLLL(this, new C1GAE(new C2301581EwD(str)));
    }

    @Override // X.InterfaceC2345501Gkr
    public final void N6(C2344681GjX<PageListLoadStatus> wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        setState(new ALambdaS935S0100000_51(wrapper, (C2344681GjX<PageListLoadStatus>) 103));
    }

    @Override // X.InterfaceC2345501Gkr
    public final void n40(final C01PG message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C2330211G3c.LIZLLL(this, new AbstractC2344901Gjt(message) { // from class: X.1Gm5
            public final C01PG LIZ;

            {
                Intrinsics.checkNotNullParameter(message, "message");
                this.LIZ = message;
            }
        });
    }

    @Override // X.InterfaceC2345501Gkr
    public final void aX(int i) {
        TransmitHandler transmitHandler = C0OP7.LIZ;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            iAdapterService.notifyMiniApp(i);
        }
        C0OJ7 value = this.v.a.getValue();
        if (value != null) {
            value.LJIIIIZZ = i;
        }
    }

    @Override // X.InterfaceC2345501Gkr
    public final void ly0(C2345421Gkj response) {
        boolean userChooseStore;
        List<ECPromotionInterationData> interactionData;
        Intrinsics.checkNotNullParameter(response, "response");
        LivePromotionPageRoomInfo livePromotionPageRoomInfo = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo != null) {
            userChooseStore = livePromotionPageRoomInfo.getUserChooseStore();
        } else {
            userChooseStore = false;
        }
        ll1().LLJJL(userChooseStore);
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (!eCLiveABUtils.getENABLE_REQUEST_INTERACTION()) {
            ECPromotionListTopData eCPromotionListTopData = response.LJIIJ;
            if (eCPromotionListTopData != null) {
                interactionData = eCPromotionListTopData.getInteractionData(eCLiveABUtils.getEC_LIVE_LIST_USE_PROMOTION_V2());
            } else {
                interactionData = null;
            }
            kN0(interactionData, true, false);
        }
        if (ll1().LJLLJ()) {
            C2330211G3c.LIZLLL(this, C2344961Gjz.LIZ);
        }
    }

    @Override // X.InterfaceC2345501Gkr
    public final void ye(List<? extends C0OP6> totalPromotions) {
        Intrinsics.checkNotNullParameter(totalPromotions, "totalPromotions");
        LivePromotionListAiClientViewModel livePromotionListAiClientViewModel = this.Q;
        String roomId = gl1().getRoomId();
        IPromotionJumpDispatcher iPromotionJumpDispatcher = this.q;
        C622090OLk promotionListParams = hl1();
        livePromotionListAiClientViewModel.getClass();
        Intrinsics.checkNotNullParameter(promotionListParams, "promotionListParams");
        if (roomId != null) {
            IronAiClientPreloadPdpController ironAiClientPreloadPdpController = (IronAiClientPreloadPdpController) livePromotionListAiClientViewModel.d.getValue();
            ironAiClientPreloadPdpController.getClass();
            ironAiClientPreloadPdpController.LIZ = totalPromotions;
            ironAiClientPreloadPdpController.LIZIZ = iPromotionJumpDispatcher;
            ironAiClientPreloadPdpController.LIZJ = promotionListParams;
            Disposable disposableLIZJ = ((IronAiClientPreloadPdpController) livePromotionListAiClientViewModel.d.getValue()).LIZJ(roomId);
            if (disposableLIZJ != null) {
                DisposableScopeKt.addTo(disposableLIZJ, livePromotionListAiClientViewModel);
            }
        }
    }

    @Override // X.InterfaceC2345501Gkr
    public final void Ba(final int i, final String str) {
        AsyncTaskKt.asyncEvent("livesdk_list_load_result", new Runnable() { // from class: X.1Gl7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                String str3 = "0";
                if (i == 0) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                C622230OLy c622230OLy = new C622230OLy("livesdk_list_load_result", this.hl1());
                c622230OLy.LIZJ("is_success", str2);
                String str4 = str;
                if (str4 != null && str4.length() > 0) {
                    str3 = str4;
                }
                c622230OLy.LIZJ("tab_unique_index", str3);
                c622230OLy.LJII(null);
            }
        });
    }

    @Override // X.InterfaceC2345501Gkr
    public final void GS(String str, List newCategories) {
        Intrinsics.checkNotNullParameter(newCategories, "newCategories");
        setState(new ALambdaS935S0100000_51(newCategories, (List<PromotionCategory>) 100));
        C2330211G3c.LIZLLL(this, new C1GAE(new C2301581EwD(str)));
    }

    @Override // X.InterfaceC2345501Gkr
    public final void P7(PageListLoadStatus status, boolean z) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (z) {
            C2330211G3c.LIZLLL(this, new C2344551GjK(status));
        } else {
            C2330211G3c.LIZLLL(this, new C2344611GjQ(status));
        }
    }

    @Override // X.InterfaceC2345501Gkr
    public final void mk(String str, List<String> list) {
        String promotionId;
        C2330211G3c.LIZLLL(this, new C2344671GjW(str, list));
        if (str != null) {
            C0OP6 c0op6 = this.T;
            if (c0op6 != null) {
                promotionId = c0op6.getPromotionId();
            } else {
                promotionId = null;
            }
            C2330211G3c.LIZLLL(this, new C1GAE(new C2301581EwD("讲解商品已更新", Intrinsics.areEqual(str, promotionId), 2)));
            this.T = this.p.LJIIJ.LJFF;
            this.g.remove("livesdk_ecom_gift_bar_show", str);
            this.g.remove("livesdk_show_product_explaining", str);
        }
    }

    public final void pl1(PromotionCategory category, boolean z) {
        String uniqueIndex;
        Intrinsics.checkNotNullParameter(category, "category");
        PromotionCategory promotionCategoryLJIILLIIL = this.p.LJIILLIIL();
        if (promotionCategoryLJIILLIIL != null) {
            uniqueIndex = promotionCategoryLJIILLIIL.getUniqueIndex();
        } else {
            uniqueIndex = null;
        }
        if (!Intrinsics.areEqual(uniqueIndex, category.getUniqueIndex()) || z) {
            C2330211G3c.LIZLLL(this, new C2344521GjH(category));
            this.p.LJIILJJIL(category);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    @Override // X.InterfaceC2345501Gkr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fi0(java.lang.String r14, boolean r15) {
        /*
            r13 = this;
            java.lang.String r0 = "toast"
            r10 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r2 = r13
            if (r15 != 0) goto L14
            r0 = 22
            kotlin.jvm.internal.AFLambdaS411S0000000_51 r0 = kotlin.jvm.internal.AFLambdaS411S0000000_51.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS411S0000000_51 r0 = (kotlin.jvm.internal.AFLambdaS411S0000000_51) r0
            r2.setState(r0)
        L14:
            X.1Gkk r1 = r2.il1()
            boolean r0 = r2.G
            if (r0 == 0) goto L42
            X.1Gls r0 = r2.f6850m
            if (r0 != 0) goto L26
            java.lang.String r0 = "liveRoomService"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L26:
            boolean r0 = r0.isLinkmic()
            if (r0 != 0) goto L42
            r0 = 0
        L2d:
            r1.LJFF = r0
            r3 = 10
            r0 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r5 = 0
            r7 = 1
            r9 = 0
            r12 = 76
            r6 = r5
            r8 = r7
            r11 = r7
            nl1(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        L42:
            r0 = 1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel.fi0(java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC2345501Gkr
    public final void nV(Integer num, String str) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        nl1(this, iIntValue, null, "", null, false, false, false, str, false, 378);
        if (ECLiveABUtils.INSTANCE.getENABLE_REQUEST_INTERACTION()) {
            this.p.LJIIZILJ(gl1().getRoomId(), gl1().getAnchorId(), gl1().getAnchorSecId(), false, new ALambdaS935S0100000_51(this, 104));
        }
    }

    @Override // X.InterfaceC2345501Gkr
    public final void Xs0(String str, List categories) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(categories, "categories");
        LivePromotionListRepository livePromotionListRepository = this.p;
        Function0<Integer> function0 = this.U;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = 0;
        }
        livePromotionListRepository.getClass();
        List<PromotionCategory> listLJIILJJIL = livePromotionListRepository.LJIIJ.LJIILJJIL(categories);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIILJJIL) {
            if (((PromotionCategory) obj).getNeedReload()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            PromotionCategory promotionCategory = (PromotionCategory) it.next();
            livePromotionListRepository.LJJIII(1, 2, promotionCategory.getUniqueIndex(), promotionCategory.getHasPromotions(), iIntValue, false, false, false, false, null);
        }
        setState(new ALambdaS935S0100000_51(listLJIILJJIL, (List<PromotionCategory>) 101));
        C2330211G3c.LIZLLL(this, new C1GAE(new C2301581EwD(str)));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[PHI: r7
      0x0094: PHI (r7v4 android.view.View) = (r7v2 android.view.View), (r7v5 android.view.View) binds: [B:26:0x0092, B:22:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void rl1(java.lang.Integer r16, boolean r17) throws org.json.JSONException {
        /*
            r15 = this;
            r5 = 3
            r6 = 0
            r9 = 1
            r3 = 1
            r14 = 134(0x86, float:1.88E-43)
            r11 = r17
            r8 = r16
            r4 = r15
            r7 = r6
            r10 = r9
            r12 = r6
            r13 = r9
            nl1(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService> r0 = com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService.class
            java.lang.Object r1 = r1.getService(r0)
            com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService r1 = (com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService) r1
            if (r1 == 0) goto L30
            java.lang.String r0 = "live"
            com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource r2 = r1.withCustomEventSource(r0)
            if (r2 == 0) goto L30
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "list_back_from_other_page"
            r2.sendEvent(r0, r1)
        L30:
            com.bytedance.android.shopping.ligo.context.LigoViewManager r6 = r4.y
            if (r6 == 0) goto Le3
            java.util.HashMap<android.view.ViewGroup, java.util.HashMap<java.lang.String, com.bytedance.android.ec.model.live.ligo.DynamicRegionModel>> r0 = r6.g
            java.util.Set r1 = r0.keySet()
            java.lang.String r0 = "<get-keys>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r9 = r1.iterator()
        L43:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Le3
            java.lang.Object r5 = r9.next()
            android.view.View r5 = (android.view.View) r5
            java.util.HashMap<android.view.ViewGroup, java.util.HashMap<java.lang.String, com.bytedance.android.ec.model.live.ligo.DynamicRegionModel>> r0 = r6.g
            java.lang.Object r0 = r0.get(r5)
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 == 0) goto L43
            java.util.Collection r0 = r0.values()
            if (r0 == 0) goto L43
            java.util.Iterator r8 = r0.iterator()
        L63:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r1 = r8.next()
            com.bytedance.android.ec.model.live.ligo.DynamicRegionModel r1 = (com.bytedance.android.ec.model.live.ligo.DynamicRegionModel) r1
            com.bytedance.android.ec.model.live.ligo.DynamicRegionIdentifier r0 = r1.getIdentifier()
            java.lang.Integer r0 = r0.getId()
            r4 = 0
            if (r0 == 0) goto L84
            int r0 = r0.intValue()
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            if (r7 != 0) goto L94
        L84:
            com.bytedance.android.ec.model.live.ligo.DynamicRegionIdentifier r0 = r1.getIdentifier()
            java.lang.String r0 = r0.getTag()
            if (r0 == 0) goto Le1
            android.view.View r7 = r5.findViewWithTag(r0)
            if (r7 == 0) goto L9b
        L94:
            r0 = 2131374310(0x7f0a30e6, float:1.8368736E38)
            java.lang.Object r4 = r7.getTag(r0)
        L9b:
            boolean r0 = r4 instanceof com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
            if (r0 == 0) goto L63
            com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent r4 = (com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent) r4
            if (r4 == 0) goto L63
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "LigoViewManager"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "id: "
            r1.append(r0)
            int r0 = r7.getId()
            r1.append(r0)
            java.lang.String r0 = " send pageVisibilityChange="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "visible"
            r2.put(r0, r3)
            java.lang.String r1 = "source"
            java.lang.String r0 = "page"
            r2.put(r1, r0)
            java.lang.String r0 = "pageVisibilityChange"
            r4.sendJsEvent(r0, r2)
            goto L63
        Le1:
            r7 = r4
            goto L9b
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel.rl1(java.lang.Integer, boolean):void");
    }

    @Override // X.InterfaceC2345501Gkr
    public final void lY(List<String> list, boolean z, UpdateLocalViewType updateType) {
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.f6847O.LJIIJ(list, z, updateType);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean al1(android.view.View r17, X.C0OP6 r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19) {
        /*
            r16 = this;
            java.lang.String r0 = "cartView"
            r6 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = r16
            X.0OLk r1 = r5.hl1()
            java.lang.Class<com.bytedance.android.ec.common.api.jump.model.PageParams> r0 = com.bytedance.android.ec.common.api.jump.model.PageParams.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r0 = r1.getParamsModel(r0)
            com.bytedance.android.ec.common.api.jump.model.PageParams r0 = (com.bytedance.android.ec.common.api.jump.model.PageParams) r0
            r12 = 0
            if (r0 == 0) goto L35
            X.0OSe r1 = r0.d
        L1e:
            X.0OSt r0 = X.C624000OSt.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r2 = "LiveAddCart"
            r4 = 1
            if (r0 == 0) goto L37
            com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r0.tag(r2)
            java.lang.String r0 = "addCartSuccessForAnim -> play add cart anim for search page promotion card."
            r1.i(r0)
            return r4
        L35:
            r1 = r12
            goto L1e
        L37:
            r3 = 0
            if (r18 == 0) goto L50
            com.bytedance.android.ec.model.promotion.ECUIPromotionClientData r0 = r18.getClientData()
            if (r0 == 0) goto L50
            com.bytedance.android.ec.model.promotion.ECUIPromotionLiveListConfig r0 = r0.LJII
            if (r0 == 0) goto L50
            java.lang.Integer r0 = r0.getAddCartOpt()
            if (r0 == 0) goto L50
            int r0 = r0.intValue()
            if (r0 != 0) goto L68
        L50:
            com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams r0 = r5.i
            if (r0 == 0) goto Lcc
            com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams r0 = r5.gl1()
            java.lang.String r1 = r0.getContainerRoomId()
        L5c:
            X.0OV6 r0 = r5.o
            java.lang.String r0 = r0.LJJIIZI()
            boolean r0 = X.C2344991Gk2.LIZ(r1, r0)
            if (r0 == 0) goto L69
        L68:
            r3 = 1
        L69:
            com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r0.tag(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addCartSuccessForAnim -> addCartOpt = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            if (r3 != 0) goto Lce
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.common.api.ILiveCommerceService> r0 = com.bytedance.android.ec.common.api.ILiveCommerceService.class
            java.lang.Object r1 = r1.getService(r0)
            com.bytedance.android.ec.common.api.ILiveCommerceService r1 = (com.bytedance.android.ec.common.api.ILiveCommerceService) r1
            if (r1 == 0) goto Lca
            float[] r5 = r1.getPromotionListCartLocalCartEntryLoc()
        L94:
            android.content.Context r3 = r6.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            float[] r4 = X.C0OOH.LIZ(r6)
            if (r1 == 0) goto Lc8
            android.view.View r7 = r1.getPromotionListCartEntryIconView()
        La7:
            r0 = 1092616192(0x41200000, float:10.0)
            if (r5 == 0) goto Lc6
            java.lang.Float r11 = java.lang.Float.valueOf(r0)
            java.lang.Float r12 = java.lang.Float.valueOf(r0)
        Lb3:
            kotlin.jvm.internal.ALambdaS324S0300000_51 r15 = new kotlin.jvm.internal.ALambdaS324S0300000_51
            r0 = 16
            r2 = r19
            r15.<init>(r5, r1, r2, r0)
            r10 = 0
            r8 = 0
            r13 = 0
            r14 = r10
            boolean r0 = X.C2345001Gk3.LIZ(r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15)
            return r0
        Lc6:
            r11 = r12
            goto Lb3
        Lc8:
            r7 = r12
            goto La7
        Lca:
            r5 = r12
            goto L94
        Lcc:
            r1 = r12
            goto L5c
        Lce:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel.al1(android.view.View, X.0OP6, kotlin.jvm.functions.Function0):boolean");
    }

    @Override // X.InterfaceC2345501Gkr
    public final void kN0(List list, boolean z, boolean z2) {
        if (bl1()) {
            return;
        }
        C0OVU c0ovu = this.w;
        List<C0OP6> totalPromotions = this.p.LJIIJ.LJIILLIIL();
        if (totalPromotions == null) {
            totalPromotions = CollectionsKt__CollectionsKt.emptyList();
        }
        synchronized (c0ovu) {
            Intrinsics.checkNotNullParameter(totalPromotions, "totalPromotions");
            ArrayList arrayList = null;
            if (z) {
                ((ArrayList) c0ovu.LIZIZ).clear();
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        ECPromotionInterationData eCPromotionInterationData = (ECPromotionInterationData) obj;
                        if (!z2 || C0OVU.LIZ(totalPromotions, eCPromotionInterationData.getCheckParam())) {
                            arrayList2.add(obj);
                        }
                    }
                    ((ArrayList) c0ovu.LIZIZ).addAll(arrayList2);
                }
                c0ovu.LIZJ = null;
            } else {
                if (list != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        ECPromotionInterationData eCPromotionInterationData2 = (ECPromotionInterationData) obj2;
                        if (!z2 || C0OVU.LIZ(totalPromotions, eCPromotionInterationData2.getCheckParam())) {
                            arrayList.add(obj2);
                        }
                    }
                }
                c0ovu.LIZJ = arrayList;
                if (arrayList != null) {
                    ((ArrayList) c0ovu.LIZIZ).addAll(0, arrayList);
                }
            }
            if (!c0ovu.LIZ) {
                c0ovu.LIZ = z;
            }
        }
        C2330211G3c.LIZLLL(this, new AbstractC2344901Gjt() { // from class: X.1Gmt
        });
    }

    @Override // X.InterfaceC2345501Gkr
    public final void b20(C2345421Gkj response, List<PromotionCategory> list, int i) throws JSONException {
        LivePromotionPageHeaderData livePromotionPageHeaderData;
        C0OIQ authorReputation;
        int i2;
        Integer addCartOpt;
        Integer numValueOf;
        boolean z;
        String hourlyPurchaseShopId;
        String storeId;
        String receiveAddressId;
        String addressType;
        String addressStrategy;
        int roomType;
        String callback;
        List<String> listLIZIZ;
        int showAuthorConnect;
        boolean z2;
        Toggle toggle;
        List<ToggleElement> elements;
        LivePromotionPageHeaderData livePromotionPageHeaderData2;
        String string;
        C0OIQ authorReputation2;
        String json;
        boolean z3;
        Map<String, List<ECRitTag>> anchorTags;
        Map<String, ECBlockTagsDTO> blockTags;
        C0OIQ authorReputation3;
        C0OJB storeEntranceInfo;
        C0OJ8 authorShopInfo;
        List<ECPromotionEntry> entries;
        ECPromotionHeaderLayoutControl layoutControl;
        ECPromotionEnhancedSearchEntry enhanceSearchEntry;
        C0OJ8 authorShopInfo2;
        C0OIQ c0oiq;
        JsonObject applyResp;
        InterfaceC1702306eo<C2346421GmL> interfaceC1702306eoDl1;
        C2346421GmL value;
        InterfaceC1702306eo<C2346421GmL> interfaceC1702306eoDl12;
        C2346421GmL value2;
        C2345101GkD listBanner;
        C2345081GkB c2345081GkB;
        int size;
        List<String> listLIZ;
        DynamicRegion listOpenSidebar;
        C0OJ8 authorShopInfo3;
        C0OIQ c0oiq2;
        String storeSchema;
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(response, "response");
        LivePromotionListABConfig livePromotionListABConfig = response.LJIIIZ;
        ECPromotionSingleEntry singleEntry = null;
        if (livePromotionListABConfig != null && (storeSchema = livePromotionListABConfig.getStoreSchema()) != null && StringUtilKt.isNotNullOrEmpty(storeSchema)) {
            UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(storeSchema);
            JSONObject jSONObject = new JSONObject();
            ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
            LiveRoomParams liveRoomParams = (LiveRoomParams) hl1().getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            if (liveRoomParams == null || (mapEmptyMap = liveRoomParams.getReportParams()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            eCEventUtilsV2.getClass();
            jSONObject.put("live_guide_store", ECEventUtilsV2.LIZLLL(mapEmptyMap));
            urlBuilderV2.addOrReplaceParam("entrance_info", jSONObject);
            urlBuilderV2.build();
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData3 = response.LJIIJJI;
        if (livePromotionPageHeaderData3 != null) {
            livePromotionPageHeaderData3.getSearchSchema();
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData4 = response.LJIIJJI;
        if ((livePromotionPageHeaderData4 == null || (authorShopInfo3 = livePromotionPageHeaderData4.getAuthorShopInfo()) == null || (c0oiq2 = authorShopInfo3.LIZLLL) == null || Double.valueOf(c0oiq2.LIZIZ).toString() == null) && (livePromotionPageHeaderData = response.LJIIJJI) != null && (authorReputation = livePromotionPageHeaderData.getAuthorReputation()) != null) {
            Double.valueOf(authorReputation.LIZIZ).getClass();
        }
        LivePromotionPageDynamicOpenRegion livePromotionPageDynamicOpenRegion = response.LJIJJ;
        if (livePromotionPageDynamicOpenRegion != null && (listOpenSidebar = livePromotionPageDynamicOpenRegion.getListOpenSidebar()) != null && listOpenSidebar.getRegionType() == 7) {
            this.K = LivePromotionListScene.INSTANT_RETAIL_FUSION;
            C2330211G3c.LIZLLL(this, new C2344631GjS(UtilityKotlinExtentionsKt.LIZJ(4)));
        } else {
            this.K = LivePromotionListScene.NORMAL;
        }
        LivePromotionListABConfig livePromotionListABConfig2 = response.LJIIIZ;
        if (livePromotionListABConfig2 != null && livePromotionListABConfig2.getShortenedBuyNowButton() == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.L = i2;
        this.P.f = response.LJIJ;
        C2345361Gkd c2345361Gkd = this.S;
        LivePromotionPageBottomData livePromotionPageBottomData = response.LJIILL;
        if (!c2345361Gkd.i) {
            c2345361Gkd.i = true;
            ECLiveABUtils.INSTANCE.getEnableLiveFixBottomSelect();
        }
        c2345361Gkd.j.postValue(livePromotionPageBottomData);
        if (ECLiveABUtils.INSTANCE.getENABLE_LIST_COMPLETE_DATA_FIX()) {
            C2345571Gky c2345571Gky = PromotionCategory.Companion;
            String str = il1().LJIJI;
            c2345571Gky.getClass();
            if (C2345571Gky.LIZIZ(str)) {
                this.z = response.LJI;
            }
        } else {
            this.z = response.LJI;
        }
        LivePromotionListABConfig livePromotionListABConfig3 = response.LJIIIZ;
        if (livePromotionListABConfig3 != null) {
            addCartOpt = livePromotionListABConfig3.getAddCartOpt();
        } else {
            addCartOpt = null;
        }
        this.C = addCartOpt;
        LivePromotionListABConfig livePromotionListABConfig4 = response.LJIIIZ;
        if (livePromotionListABConfig4 != null) {
            numValueOf = Integer.valueOf(livePromotionListABConfig4.getAddCartToastOrder());
        } else {
            numValueOf = null;
        }
        this.D = numValueOf;
        LivePromotionPageDynamicOpenRegion livePromotionPageDynamicOpenRegion2 = response.LJIJJ;
        if (livePromotionPageDynamicOpenRegion2 != null && livePromotionPageDynamicOpenRegion2.getListOpenTop() != null) {
            this.F = true;
        }
        PromotionListController promotionListControllerLl1 = ll1();
        LivePromotionPageRoomInfo livePromotionPageRoomInfo = response.LJIIIIZZ;
        this.I = livePromotionPageRoomInfo;
        if (livePromotionPageRoomInfo != null && livePromotionPageRoomInfo.getMinimumGuaranteeAddress() == 1) {
            z = true;
        } else {
            z = false;
        }
        promotionListControllerLl1.LLJJJ(z);
        LivePromotionPageRoomInfo livePromotionPageRoomInfo2 = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo2 != null) {
            hourlyPurchaseShopId = livePromotionPageRoomInfo2.getHourlyPurchaseShopId();
        } else {
            hourlyPurchaseShopId = null;
        }
        String str2 = "";
        if (hourlyPurchaseShopId == null) {
            hourlyPurchaseShopId = "";
        }
        promotionListControllerLl1.LLIIL(hourlyPurchaseShopId);
        LivePromotionPageRoomInfo livePromotionPageRoomInfo3 = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo3 == null || (storeId = livePromotionPageRoomInfo3.getStoreId()) == null) {
            storeId = "";
        }
        promotionListControllerLl1.LLJJJIL(storeId);
        LivePromotionPageRoomInfo livePromotionPageRoomInfo4 = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo4 != null) {
            receiveAddressId = livePromotionPageRoomInfo4.getReceiveAddressId();
        } else {
            receiveAddressId = null;
        }
        promotionListControllerLl1.LLJJI(receiveAddressId);
        LivePromotionPageRoomInfo livePromotionPageRoomInfo5 = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo5 != null) {
            addressType = livePromotionPageRoomInfo5.getAddressType();
        } else {
            addressType = null;
        }
        promotionListControllerLl1.LLFFF(addressType);
        LivePromotionPageRoomInfo livePromotionPageRoomInfo6 = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo6 != null) {
            addressStrategy = livePromotionPageRoomInfo6.getAddressStrategy();
        } else {
            addressStrategy = null;
        }
        promotionListControllerLl1.LLFF(addressStrategy);
        LivePromotionPageRoomInfo livePromotionPageRoomInfo7 = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo7 != null) {
            roomType = livePromotionPageRoomInfo7.getRoomType();
        } else {
            roomType = 0;
        }
        promotionListControllerLl1.LLJJIJI(roomType);
        LivePromotionPageHeaderData livePromotionPageHeaderData5 = response.LJIIJJI;
        if (livePromotionPageHeaderData5 != null) {
            callback = livePromotionPageHeaderData5.getCallback();
        } else {
            callback = null;
        }
        promotionListControllerLl1.LLIFFJFJJ(callback);
        C1FA4 c1fa4 = response.LJIILLIIL;
        if (c1fa4 != null) {
            listLIZIZ = c1fa4.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        promotionListControllerLl1.LJLLLL(listLIZIZ);
        C2345571Gky c2345571Gky2 = PromotionCategory.Companion;
        String str3 = il1().LJIJI;
        c2345571Gky2.getClass();
        if (C2345571Gky.LIZIZ(str3)) {
            C1919170zvs c1919170zvs = response.LJIIZILJ;
            if (c1919170zvs != null) {
                listLIZ = c1919170zvs.LIZ();
            } else {
                listLIZ = null;
            }
            promotionListControllerLl1.LJLLL(listLIZ);
        }
        if (i == 0) {
            List<? extends C0OP6> list2 = response.LIZ;
            if (list2 != null) {
                size = list2.size();
            } else {
                size = -1;
            }
            promotionListControllerLl1.LLIIIJ(size);
        }
        promotionListControllerLl1.LLJJJJJIL(response.LJI);
        if (C2347091GnQ.LIZ(i) || i == 10) {
            LivePromotionListABConfig livePromotionListABConfig5 = response.LJIIIZ;
            if (livePromotionListABConfig5 != null) {
                showAuthorConnect = livePromotionListABConfig5.getShowAuthorConnect();
            } else {
                showAuthorConnect = 0;
            }
            this.E = showAuthorConnect;
            setState(new ALambdaS935S0100000_51(response, 99));
            LivePromotionPageListTop livePromotionPageListTop = response.LJIIL;
            if (livePromotionPageListTop != null && (toggle = livePromotionPageListTop.getToggle()) != null && (elements = toggle.getElements()) != null && elements.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            promotionListControllerLl1.LLIL(Boolean.valueOf(z2));
        }
        setState(new ALambdaS273S0300000_51(response, (C2345421Gkj) this, (LivePromotionListViewModel) list, (List<PromotionCategory>) 2));
        LivePromotionPageHeaderData livePromotionPageHeaderData6 = response.LJIIJJI;
        if (livePromotionPageHeaderData6 != null && (listBanner = livePromotionPageHeaderData6.getListBanner()) != null && (c2345081GkB = listBanner.b) != null && c2345081GkB.LIZ == 14) {
            ql1();
        }
        aX(response.LJI);
        this.B = i;
        if (C2347091GnQ.LIZ(i)) {
            if (response.LJIJI) {
                if (EComABUtils.isArsEnable()) {
                    C2346411GmK c2346411GmKLJIILLIIL = ml1().LJIILLIIL();
                    if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoDl12 = c2346411GmKLJIILLIIL.dl1()) != null && (value2 = interfaceC1702306eoDl12.getValue()) != null) {
                        value2.LIZLLL(new C2346531GmW(Action.SHOP_LIST_OPEN, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("use_cache", "0"))));
                    }
                    C2346411GmK c2346411GmKLJIILLIIL2 = ml1().LJIILLIIL();
                    if (c2346411GmKLJIILLIIL2 != null && (interfaceC1702306eoDl1 = c2346411GmKLJIILLIIL2.dl1()) != null && (value = interfaceC1702306eoDl1.getValue()) != null) {
                        final Action action = Action.SHOP_LIST_OPEN;
                        value.LIZLLL(new C2346561GmZ(action) { // from class: X.1Gmb
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(action, NodeType.SUCCESS);
                                Intrinsics.checkNotNullParameter(action, "action");
                            }
                        });
                    }
                }
                C2330211G3c.LIZLLL(this, C2344951Gjy.LIZ);
            }
            if (!response.LJIJ) {
                LivePromotionPageHintData livePromotionPageHintData = response.LJIILIIL;
                if (livePromotionPageHintData != null) {
                    applyResp = livePromotionPageHintData.getApplyResp();
                } else {
                    applyResp = null;
                }
                C2330211G3c.LIZLLL(this, new C2346251Gm4(applyResp));
                if (EComABUtils.useNewLiveListAutoApplyCouponOpt() == 1) {
                    il1().LJIIIIZZ = false;
                    if (il1().LJIIIZ > 0) {
                        il1().LJIIIZ = 1;
                    }
                }
            } else {
                this.p.LJJIIJ();
            }
        }
        C0OJ6 c0oj6 = this.v;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", gl1().getAnchorId());
        linkedHashMap.put("anchor_sec_id", gl1().getAnchorSecId());
        linkedHashMap.put("room_id", gl1().getRoomId());
        linkedHashMap.put("room_unique_key", this.o.LJJIIZI());
        String strLJIIL = C622130OLo.LJIIL(gl1().getLiveListChannel(), "live_list_card", gl1().getExtraEntranceInfo());
        Intrinsics.checkNotNullExpressionValue(strLJIIL, "getPromotionListEntranceInfo(...)");
        linkedHashMap.put("entrance_info", strLJIIL);
        LivePromotionPageHeaderData livePromotionPageHeaderData7 = response.LJIIJJI;
        if ((livePromotionPageHeaderData7 == null || (authorShopInfo2 = livePromotionPageHeaderData7.getAuthorShopInfo()) == null || (c0oiq = authorShopInfo2.LIZLLL) == null || (string = Double.valueOf(c0oiq.LIZIZ).toString()) == null) && ((livePromotionPageHeaderData2 = response.LJIIJJI) == null || (authorReputation2 = livePromotionPageHeaderData2.getAuthorReputation()) == null || (string = Double.valueOf(authorReputation2.LIZIZ).toString()) == null)) {
            string = "";
        }
        linkedHashMap.put("author_sell_score", string);
        String liveListChannel = gl1().getLiveListChannel();
        if (liveListChannel == null) {
            liveListChannel = "";
        }
        linkedHashMap.put("live_list_channel", liveListChannel);
        ECUIPromotionLiveListConfig eCUIPromotionLiveListConfig = this.p.LJIIJ.LJIIJ.LJ;
        if (eCUIPromotionLiveListConfig == null || (json = Json.INSTANCE.toJson(eCUIPromotionLiveListConfig.copy(eCUIPromotionLiveListConfig.getShouldShowFindSimilar(), eCUIPromotionLiveListConfig.similarLabel, eCUIPromotionLiveListConfig.similarNewDesign, eCUIPromotionLiveListConfig.addCartOpt))) == null) {
            json = "";
        }
        linkedHashMap.put("promotion_live_list_config", json);
        String str4 = this.N;
        if (str4 != null) {
            str2 = str4;
        }
        linkedHashMap.put("btm_page_id", str2);
        if (this.j != null) {
            c0oj6.f = hl1();
        }
        MutableLiveData<C0OJ7> mutableLiveData = c0oj6.a;
        String couponId = gl1().getCouponId();
        LivePromotionPageRoomInfo livePromotionPageRoomInfo8 = response.LJIIIIZZ;
        if (livePromotionPageRoomInfo8 != null && livePromotionPageRoomInfo8.getRoomType() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData8 = response.LJIIJJI;
        if (livePromotionPageHeaderData8 != null) {
            anchorTags = livePromotionPageHeaderData8.getAnchorTags();
        } else {
            anchorTags = null;
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData9 = response.LJIIJJI;
        if (livePromotionPageHeaderData9 != null) {
            blockTags = livePromotionPageHeaderData9.getBlockTags();
        } else {
            blockTags = null;
        }
        Map mapLIZJ = C622810OOe.LIZJ(blockTags, false);
        LivePromotionPageHeaderData livePromotionPageHeaderData10 = response.LJIIJJI;
        if (livePromotionPageHeaderData10 != null) {
            authorReputation3 = livePromotionPageHeaderData10.getAuthorReputation();
        } else {
            authorReputation3 = null;
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData11 = response.LJIIJJI;
        if (livePromotionPageHeaderData11 != null) {
            storeEntranceInfo = livePromotionPageHeaderData11.getStoreEntranceInfo();
        } else {
            storeEntranceInfo = null;
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData12 = response.LJIIJJI;
        if (livePromotionPageHeaderData12 != null) {
            authorShopInfo = livePromotionPageHeaderData12.getAuthorShopInfo();
        } else {
            authorShopInfo = null;
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData13 = response.LJIIJJI;
        if (livePromotionPageHeaderData13 != null) {
            entries = livePromotionPageHeaderData13.getEntries();
        } else {
            entries = null;
        }
        boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(couponId);
        int i3 = response.LJI;
        LivePromotionPageHeaderData livePromotionPageHeaderData14 = response.LJIIJJI;
        if (livePromotionPageHeaderData14 != null) {
            layoutControl = livePromotionPageHeaderData14.getLayoutControl();
        } else {
            layoutControl = null;
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData15 = response.LJIIJJI;
        if (livePromotionPageHeaderData15 != null) {
            enhanceSearchEntry = livePromotionPageHeaderData15.getEnhanceSearchEntry();
        } else {
            enhanceSearchEntry = null;
        }
        LivePromotionPageHeaderData livePromotionPageHeaderData16 = response.LJIIJJI;
        if (livePromotionPageHeaderData16 != null) {
            singleEntry = livePromotionPageHeaderData16.getSingleEntry();
        }
        mutableLiveData.postValue(new C0OJ7(anchorTags, mapLIZJ, authorReputation3, storeEntranceInfo, authorShopInfo, entries, linkedHashMap, zIsNotNullOrEmpty, i3, z3, layoutControl, enhanceSearchEntry, singleEntry));
        ly0(response);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x027c  */
    /* JADX WARN: Type inference failed for: r3v10, types: [X.1Gjj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kl1(android.content.Context r34, com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams r35, X.InterfaceC2346131Gls r36, com.bytedance.android.ec.common.api.jump.model.LiveRoomParams r37, java.lang.String r38, boolean r39, X.AbstractC623910OSk r40, X.C0OV6 r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel.kl1(android.content.Context, com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams, X.1Gls, com.bytedance.android.ec.common.api.jump.model.LiveRoomParams, java.lang.String, boolean, X.0OSk, X.0OV6):void");
    }

    public static void nl1(LivePromotionListViewModel livePromotionListViewModel, int i, Integer num, String str, Integer num2, boolean z, boolean z2, boolean z3, String str2, boolean z4, int i2) {
        int iIntValue;
        Integer numInvoke;
        PromotionCategory promotionCategoryLJIILLIIL;
        boolean z5 = z4;
        String uniqueIndex = str;
        boolean z6 = z2;
        boolean z7 = z;
        boolean z8 = z3;
        Integer num3 = num;
        String str3 = null;
        if ((i2 & 2) != 0) {
            num3 = null;
        }
        if ((i2 & 4) != 0 && ((promotionCategoryLJIILLIIL = livePromotionListViewModel.p.LJIILLIIL()) == null || (uniqueIndex = promotionCategoryLJIILLIIL.getUniqueIndex()) == null)) {
            uniqueIndex = "";
        }
        if ((i2 & 8) != 0) {
            num2 = null;
        }
        if ((i2 & 16) != 0) {
            z7 = false;
        }
        if ((i2 & 32) != 0) {
            z6 = false;
        }
        if ((i2 & 64) != 0) {
            z8 = false;
        }
        if ((i2 & 128) == 0) {
            str3 = str2;
        }
        if ((i2 & 256) != 0) {
            z5 = false;
        }
        livePromotionListViewModel.getClass();
        Intrinsics.checkNotNullParameter(uniqueIndex, "uniqueIndex");
        LivePromotionListRepository livePromotionListRepository = livePromotionListViewModel.p;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            Function0<Integer> function0 = livePromotionListViewModel.U;
            if (function0 != null && (numInvoke = function0.invoke()) != null) {
                iIntValue = numInvoke.intValue();
            } else {
                iIntValue = 0;
            }
        }
        livePromotionListRepository.LJJIII(i, num3, uniqueIndex, true, iIntValue, z8, z7, z6, z5, new ALambdaS224S1100000_50(livePromotionListViewModel, str3, 5));
    }
}
