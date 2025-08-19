package com.bytedance.android.window.shop.product.presenter.group;

import X.AbstractC609130No4;
import X.C06TT;
import X.C0NPE;
import X.C337620D5h;
import X.C504530Jjk;
import X.C605410Ni4;
import X.C606020Nj3;
import X.C606080Nj9;
import X.C608240Nmd;
import X.C608410Nmu;
import X.C608500Nn3;
import X.C608740NnR;
import X.C608970Nno;
import X.InterfaceC608690NnM;
import X.InterfaceC609110No2;
import X.InterfaceC609170No8;
import X.InterfaceC609470Noc;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.event.BaseEventContext;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.event.WindowProductTagShowEvent;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ECWindowComponentUtil;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class ECWindowProductCardGroupPresenterBase extends AbstractC609130No4 {
    public static final /* synthetic */ int r = 0;
    public final InterfaceC609470Noc i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Object> f7351m;
    public final Lazy n;
    public final C608500Nn3 o;
    public final ECWindowProductCardGroupPresenterBase$behavior$1 p;
    public final ECWindowProductCardGroupPresenterBase$eventReporter$1 q;

    static {
        new C608410Nmu();
    }

    public String LLL() {
        return "product_card";
    }

    public abstract BaseWindowTabViewModel LLLFF();

    @Override // X.AbstractC609130No4
    public InterfaceC609110No2 LLJL() {
        return this.p;
    }

    @Override // X.AbstractC609130No4
    public InterfaceC608690NnM LLJLIL() {
        return this.o;
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC609170No8 LLJLILLLLZIIL() {
        return this.q;
    }

    public final ECWindowViewModel LLLFFI() {
        return (ECWindowViewModel) this.l.getValue();
    }

    public final String LLJZ() {
        String str;
        BaseWindowTabViewModel baseWindowTabViewModelLLLFF = LLLFF();
        if (!(baseWindowTabViewModelLLLFF instanceof BaseWindowTabViewModel) || baseWindowTabViewModelLLLFF == null || (str = baseWindowTabViewModelLLLFF.f) == null) {
            return null;
        }
        return str;
    }

    @Override // X.AbstractC609130No4, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        LLLFF();
        LLLFFI();
    }

    public final String LLJZIJLIL(WindowV2ProductItemVO windowV2ProductItemVO) {
        C606080Nj9 c606080Nj9 = windowV2ProductItemVO.C;
        C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
        Object objLIZ = c606080Nj9.LIZ(C608240Nmd.LJJIII);
        C0NPE c0npe = (C0NPE) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJIIJ);
        if (c0npe != null) {
            int i = c0npe.a & (-1073741825);
            if (i != 307) {
                if (i == 308) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b7635.c68164.d866576_i");
                    sb.append(objLIZ);
                    return StringBuilderCache.release(sb);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("a1.b7635.c68164.d345368_i");
                sb2.append(objLIZ);
                return StringBuilderCache.release(sb2);
            }
        }
        Object objLIZ2 = windowV2ProductItemVO.C.LIZ(C608240Nmd.LJIJ);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(objLIZ2, bool)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("a1.b7635.c68164.d689913_i");
            sb3.append(objLIZ);
            return StringBuilderCache.release(sb3);
        }
        if (Intrinsics.areEqual(windowV2ProductItemVO.C.LIZ(C608240Nmd.LJIJJ), bool)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("a1.b7635.c68164.d183883_i");
            sb4.append(objLIZ);
            return StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("a1.b7635.c68164.d73007_i");
        sb5.append(objLIZ);
        return StringBuilderCache.release(sb5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Nn3] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase$behavior$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase$eventReporter$1] */
    public ECWindowProductCardGroupPresenterBase(final Fragment fragment, final WindowLayoutType windowLayoutType, InterfaceC609470Noc interfaceC609470Noc) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = interfaceC609470Noc;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 805));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 803));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 806));
        this.f7351m = new LinkedHashMap();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 802));
        this.o = new InterfaceC608690NnM() { // from class: X.0Nn3
            @Override // X.InterfaceC608690NnM
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final void LJI() {
            }

            @Override // X.InterfaceC608690NnM
            public final boolean isClickable() {
                return true;
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZ() {
                return this.LIZ.LLLFFI().i.getSecAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                return this.LIZ.LLLFFI().i.getAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return this.LIZ.LLLFFI().s;
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LJ("ec_window_home_product_card");
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                WindowLayoutType windowLayoutType2 = windowLayoutType;
                if (windowLayoutType2 != null && C608590NnC.LIZ[windowLayoutType2.ordinal()] == 1) {
                    return WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
                }
                return WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }
        };
        this.p = new InterfaceC609110No2() { // from class: com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase$behavior$1
            @Override // X.InterfaceC609110No2
            public final void LJI(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZLLL(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJII(C608970Nno item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIIZZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                if (!C06TT.LIZ(tag.getId()) && (tag instanceof WindowFollowCouponTagView)) {
                    this.LIZ.LLLFF().bl1(new ALambdaS539S0200000_14(this.LIZ, tag, 138));
                    DisposableScopeKt.addTo(ECWindowComponentUtil.LIZ(this.LIZ.LLLFFI(), ((WindowFollowCouponTagView) tag).getFansCouponSceneParam()), this.LIZ.LLLFFI());
                }
            }

            @Override // X.InterfaceC609110No2
            public final void LIZJ(final WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                BaseWindowTabViewModel baseWindowTabViewModelLLLFF = this.LIZ.LLLFF();
                C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
                if (!baseWindowTabViewModelLLLFF.cl1(C608240Nmd.LJIIIIZZ, item.a)) {
                    return;
                }
                if (!C337620D5h.LJIIIIZZ((Boolean) this.LIZ.LLLFF().k.LIZ(C608240Nmd.LJIJI))) {
                    ECWindowViewModel eCWindowViewModelLLLFFI = this.LIZ.LLLFFI();
                    Scheduler schedulerIo = Schedulers.io();
                    final ECWindowProductCardGroupPresenterBase eCWindowProductCardGroupPresenterBase = this.LIZ;
                    Disposable disposableScheduleDirect = schedulerIo.scheduleDirect(new Runnable() { // from class: X.0Nmv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Boolean boolValueOf;
                            C607090Nkm c607090Nkm = (C607090Nkm) eCWindowProductCardGroupPresenterBase.j.getValue();
                            if (c607090Nkm != null) {
                                WindowV2ProductItemVO windowV2ProductItemVO = item;
                                String strLLJZ = eCWindowProductCardGroupPresenterBase.LLJZ();
                                if (strLLJZ == null) {
                                    strLLJZ = "";
                                }
                                boolValueOf = Boolean.valueOf(c607090Nkm.LIZ(windowV2ProductItemVO, strLLJZ));
                            } else {
                                boolValueOf = null;
                            }
                            Boolean bool = Boolean.TRUE;
                            if (Intrinsics.areEqual(boolValueOf, bool)) {
                                eCWindowProductCardGroupPresenterBase.LLLFF().k.LIZLLL(C608240Nmd.LJIJI, bool);
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(disposableScheduleDirect, "scheduleDirect(...)");
                    eCWindowViewModelLLLFFI.add(disposableScheduleDirect);
                }
                this.LIZ.LLLFF().bl1(new ALambdaS539S0200000_14(item, this.LIZ, 137));
            }

            @Override // X.InterfaceC609110No2
            public final void LJFF(WindowFollowCouponTagView tag) {
                String strLIZJ;
                C608740NnR c608740NnR;
                C608740NnR c608740NnR2;
                Intrinsics.checkNotNullParameter(tag, "tag");
                BaseWindowTabViewModel baseWindowTabViewModelLLLFF = this.LIZ.LLLFF();
                C605410Ni4<Set<String>> c605410Ni4 = C608240Nmd.LJII;
                StringBuilder sb = StringBuilderCache.get();
                C504530Jjk<C608740NnR> fansCouponSceneParam = tag.getFansCouponSceneParam();
                String strLIZ = null;
                if (fansCouponSceneParam != null && (c608740NnR2 = fansCouponSceneParam.LIZIZ) != null) {
                    strLIZJ = c608740NnR2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                sb.append(strLIZJ);
                C504530Jjk<C608740NnR> fansCouponSceneParam2 = tag.getFansCouponSceneParam();
                if (fansCouponSceneParam2 != null && (c608740NnR = fansCouponSceneParam2.LIZIZ) != null) {
                    strLIZ = c608740NnR.LIZ();
                }
                sb.append(strLIZ);
                if (baseWindowTabViewModelLLLFF.cl1(c605410Ni4, StringBuilderCache.release(sb))) {
                    this.LIZ.LLLFF().bl1(new ALambdaS539S0200000_14(this.LIZ, tag, 139));
                }
            }

            @Override // X.InterfaceC609110No2
            public final void LJ(WindowV2ProductItemVO item) throws JSONException {
                String strBuild;
                Intrinsics.checkNotNullParameter(item, "item");
                if (StringUtilsKt.isNonNullOrEmpty(item.r)) {
                    int i = item.f;
                    if (i == 1) {
                        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(item.r);
                        ECWindowProductCardGroupPresenterBase eCWindowProductCardGroupPresenterBase = this.LIZ;
                        JSONObject jSONObject = BtmExtKt.toJSONObject(eCWindowProductCardGroupPresenterBase.LLLFFI().dl1());
                        jSONObject.put("author_id", eCWindowProductCardGroupPresenterBase.LLLFFI().i.getAuthorId());
                        urlBuilderV2.addOrReplaceParam("meta_info", jSONObject);
                        String strBuild2 = urlBuilderV2.build();
                        QContext qContext = this.LIZ.getQContext();
                        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                            fragmentActivityFindFragmentActivity = qContext.activity();
                        }
                        ECWindowViewModel eCWindowViewModelLLLFFI = this.LIZ.LLLFFI();
                        PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        C606020Nj3.LIZIZ(fragmentActivityFindFragmentActivity, eCWindowViewModelLLLFFI, strBuild2, "a1.b7635.c68164.d22909", pageFinderVia, null);
                        this.LIZ.LLLFFI().doEventAction("window_tag_click", TuplesKt.to("entrance_location", "store_page_product_card"), TuplesKt.to("enter_from", "store_page_product_card"), TuplesKt.to("product_id", item.a), TuplesKt.to("tag_type", "101"));
                        return;
                    }
                    if (i != 2) {
                        return;
                    }
                    String str = item.r;
                    if (str != null) {
                        ECWindowProductCardGroupPresenterBase eCWindowProductCardGroupPresenterBase2 = this.LIZ;
                        ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str);
                        eCUrlBuilder.addParam("enter_from", "store_page_product_card");
                        eCUrlBuilder.addParam("pre_product_id", eCWindowProductCardGroupPresenterBase2.LLLFFI().i.getPreProductId());
                        eCUrlBuilder.addParam("pre_group_id", eCWindowProductCardGroupPresenterBase2.LLLFFI().i.getPreGroupId());
                        eCUrlBuilder.addParam("pre_room_id", eCWindowProductCardGroupPresenterBase2.LLLFFI().i.getPreRoomId());
                        eCUrlBuilder.addParam("entrance_location", "store_page_product_card");
                        String storeSourcePage = eCWindowProductCardGroupPresenterBase2.LLLFFI().i.getStoreSourcePage();
                        if (storeSourcePage == null) {
                            storeSourcePage = "";
                        }
                        eCUrlBuilder.addParam("store_source_page", storeSourcePage);
                        String storeSourceMethod = eCWindowProductCardGroupPresenterBase2.LLLFFI().i.getStoreSourceMethod();
                        if (storeSourceMethod == null) {
                            storeSourceMethod = "";
                        }
                        eCUrlBuilder.addParam("store_source_method", storeSourceMethod);
                        String storeGroupType = eCWindowProductCardGroupPresenterBase2.LLLFFI().i.getStoreGroupType();
                        if (storeGroupType == null) {
                            storeGroupType = "";
                        }
                        eCUrlBuilder.addParam("store_group_type", storeGroupType);
                        eCUrlBuilder.addParam("pass_through_api", (String) eCWindowProductCardGroupPresenterBase2.LLLFFI().i.getPassThroughParam("pass_through_api"));
                        strBuild = eCUrlBuilder.build();
                    } else {
                        strBuild = null;
                    }
                    QContext qContext2 = this.LIZ.getQContext();
                    FragmentActivity fragmentActivityFindFragmentActivity2 = ECUIExtensionsKt.findFragmentActivity(qContext2.context());
                    if (!(fragmentActivityFindFragmentActivity2 instanceof FragmentActivity) || fragmentActivityFindFragmentActivity2 == null) {
                        fragmentActivityFindFragmentActivity2 = qContext2.activity();
                    }
                    ECWindowViewModel eCWindowViewModelLLLFFI2 = this.LIZ.LLLFFI();
                    if (strBuild == null) {
                        strBuild = "";
                    }
                    PageFinder pageFinderVia2 = PageFinder.via(this.LIZ.getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    C606020Nj3.LIZIZ(fragmentActivityFindFragmentActivity2, eCWindowViewModelLLLFFI2, strBuild, "a1.b7635.c68164.d22909", pageFinderVia2, null);
                    ECWindowViewModel eCWindowViewModelLLLFFI3 = this.LIZ.LLLFFI();
                    PageFinder pageFinderVia3 = PageFinder.via(fragment);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
                    Pair[] pairArr = new Pair[8];
                    pairArr[0] = TuplesKt.to("author_id", this.LIZ.LLLFFI().i.getAuthorId());
                    pairArr[1] = TuplesKt.to("entrance_location", "store_page_product_card");
                    pairArr[2] = TuplesKt.to("enter_from", "store_page_product_card");
                    String storeSourcePage2 = this.LIZ.LLLFFI().i.getStoreSourcePage();
                    if (storeSourcePage2 == null) {
                        storeSourcePage2 = "";
                    }
                    pairArr[3] = TuplesKt.to("store_source_page", storeSourcePage2);
                    String storeSourceMethod2 = this.LIZ.LLLFFI().i.getStoreSourceMethod();
                    if (storeSourceMethod2 == null) {
                        storeSourceMethod2 = "";
                    }
                    pairArr[4] = TuplesKt.to("store_source_method", storeSourceMethod2);
                    String storeGroupType2 = this.LIZ.LLLFFI().i.getStoreGroupType();
                    if (storeGroupType2 == null) {
                        storeGroupType2 = "";
                    }
                    pairArr[5] = TuplesKt.to("store_group_type", storeGroupType2);
                    pairArr[6] = TuplesKt.to("store_type", "shop");
                    pairArr[7] = TuplesKt.to("product_id", item.a);
                    eCWindowViewModelLLLFFI3.doAnyEventActionWithBtm("a1.b7635.c68164.d22909", pageFinderVia3, "click_store_entrance", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:139:0x0467  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x04b9 A[PHI: r11
              0x04b9: PHI (r11v1 java.lang.String) = (r11v5 java.lang.String), (r11v6 java.lang.String) binds: [B:135:0x045e, B:133:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:156:0x04fe  */
            /* JADX WARN: Removed duplicated region for block: B:194:0x067b  */
            /* JADX WARN: Removed duplicated region for block: B:197:0x0689  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0335  */
            @Override // X.InterfaceC609110No2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(final com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r47) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1772
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase$behavior$1.LIZIZ(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO):void");
            }
        };
        this.q = new InterfaceC609170No8() { // from class: com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase$eventReporter$1
            public final Set<EventTags> LIZ;
            public final Set<EventTags> LIZIZ;

            @Override // X.InterfaceC609170No8
            public final Set<EventTags> LIZ() {
                return this.LIZIZ;
            }

            {
                Set<EventTags> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(EventTags.SECKILL_INFO);
                this.LIZ = setMutableSetOf;
                this.LIZIZ = setMutableSetOf;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC609170No8
            public final void LIZIZ(WindowV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams) {
                Object value;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                ECWindowViewModel eCWindowViewModelLLLFFI = this.LIZJ.LLLFFI();
                BaseWindowTabViewModel baseWindowTabViewModelLLLFF = this.LIZJ.LLLFF();
                WindowLayoutType windowLayoutType2 = windowLayoutType;
                String strLLJZ = this.LIZJ.LLJZ();
                if (strLLJZ == null) {
                    strLLJZ = "";
                }
                MapsKt__MapsKt.plus(eventParams, C608410Nmu.LIZ(eCWindowViewModelLLLFFI, baseWindowTabViewModelLLLFF, item, windowLayoutType2, strLLJZ, null));
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LIZJ.LLJZIJLIL(item), Boolean.FALSE);
                btmItemBuilder.withBtmPage(this.LIZJ.n.getValue());
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("category_id", this.LIZJ.LLLFF().f);
                BcmExtKt.setDescription(btmItemBuilder, bcmParams);
                BtmSDK.INSTANCE.obtainEventBtmParams(btmItemBuilder.build());
                if (!this.LIZJ.LLLFF().cl1(C608240Nmd.LJI, item.a)) {
                    return;
                }
                String strLLL = this.LIZJ.LLL();
                ECWindowProductCardGroupPresenterBase eCWindowProductCardGroupPresenterBase = this.LIZJ;
                Iterator<ECRitTag> it = ritTagList.iterator();
                while (it.hasNext()) {
                    WindowProductTagShowEvent windowProductTagShowEvent = new WindowProductTagShowEvent(false, it.next().getTrackParam(), strLLL, item);
                    BaseEventContext[] baseEventContextArr = new BaseEventContext[2];
                    baseEventContextArr[0] = eCWindowProductCardGroupPresenterBase.LLLFFI().f7344O;
                    BaseWindowTabViewModel baseWindowTabViewModelLLLFF2 = eCWindowProductCardGroupPresenterBase.LLLFF();
                    if ((baseWindowTabViewModelLLLFF2 instanceof BaseWindowTabViewModel) && baseWindowTabViewModelLLLFF2 != null) {
                        value = baseWindowTabViewModelLLLFF2.j.getValue();
                    } else {
                        value = null;
                    }
                    baseEventContextArr[1] = value;
                    windowProductTagShowEvent.with(baseEventContextArr);
                    windowProductTagShowEvent.post(null, null);
                }
                this.LIZJ.f7351m.putAll(eventParams);
                WindowBstReport.LJI(this.LIZJ.getView(), this.LIZJ.LLJZIJLIL(item), item, windowLayoutType, eventParams, this.LIZJ.LLLFFI(), this.LIZJ.LLLFF());
                this.LIZJ.LLLFF().bl1(new ALambdaS845S0100000_14(this.LIZJ, 804));
            }
        };
    }
}
