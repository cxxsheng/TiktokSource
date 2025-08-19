package com.bytedance.android.window.shop.product.presenter.discover;

import O.O;
import X.AbstractC609130No4;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C608240Nmd;
import X.C608440Nmx;
import X.C608490Nn2;
import X.InterfaceC608690NnM;
import X.InterfaceC609110No2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.presenter.discover.ECWindowGuessYouLickPCGPresenter;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.router.WindowEntranceInfoExtKt;
import com.bytedance.android.window.shop.router.WindowEntranceInfoScene;
import com.bytedance.android.window.shop.secondary.ECWindowSecondaryPageActivity;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowGuessYouLickPCGPresenter extends AbstractC609130No4 {
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C608490Nn2 f7349m;
    public final C608440Nmx n;

    @Override // X.AbstractC609130No4
    public final InterfaceC609110No2 LLJL() {
        return this.n;
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC608690NnM LLJLIL() {
        return this.f7349m;
    }

    @Override // X.AbstractC609130No4, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public final BaseWindowTabViewModel LLJZIJLIL() {
        return (BaseWindowTabViewModel) this.k.getValue();
    }

    public final ECWindowViewModel LLL() {
        return (ECWindowViewModel) this.j.getValue();
    }

    public final String LLJZ(WindowV2ProductItemVO windowV2ProductItemVO) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b7635.c68164.d6432593_i");
        C606080Nj9 c606080Nj9 = windowV2ProductItemVO.C;
        C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
        sb.append(c606080Nj9.LIZ(C608240Nmd.LJJIII));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Nmx] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Nn2] */
    public ECWindowGuessYouLickPCGPresenter(final Fragment fragment, final WindowLayoutType windowLayoutType) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 800));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 801));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 134));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 799));
        this.f7349m = new InterfaceC608690NnM() { // from class: X.0Nn2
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
                return this.LIZ.LLL().i.getSecAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                return this.LIZ.LLL().i.getAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return this.LIZ.LLL().s;
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LJ("ec_window_home_product_card");
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                WindowLayoutType windowLayoutType2 = windowLayoutType;
                if (windowLayoutType2 != null && C608580NnB.LIZ[windowLayoutType2.ordinal()] == 1) {
                    return WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
                }
                return WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }
        };
        this.n = new InterfaceC609110No2() { // from class: X.0Nmx
            @Override // X.InterfaceC609110No2
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZLLL(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJFF(WindowFollowCouponTagView tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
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
            public final void LJI(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (this.LIZ.LLJZIJLIL().cl1(C608240Nmd.LJI, item.a)) {
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LIZ.LLJZ(item), Boolean.FALSE);
                    btmItemBuilder.withBtmPage(this.LIZ.l.getValue());
                    BtmSDK.INSTANCE.obtainEventBtmParams(btmItemBuilder.build());
                    WindowBstReport.LJI(this.LIZ.getView(), this.LIZ.LLJZ(item), item, windowLayoutType, LJIIJ(item), this.LIZ.LLL(), this.LIZ.LLJZIJLIL());
                    C0O0W.LIZJ("window_visit_product", PostActionType.DO);
                }
            }

            @Override // X.InterfaceC609110No2
            public final void LIZJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                ECWindowViewModel eCWindowViewModelLLL = this.LIZ.LLL();
                this.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.b7635.c68164.d22909_i");
                sb.append(item.C.LIZ(C608240Nmd.LJJIII));
                String strRelease = StringBuilderCache.release(sb);
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                Pair[] pairArr = new Pair[8];
                pairArr[0] = TuplesKt.to("author_id", this.LIZ.LLL().i.getAuthorId());
                pairArr[1] = TuplesKt.to("entrance_location", "store_page_product_card");
                pairArr[2] = TuplesKt.to("enter_from", "store_page_product_card");
                String storeSourcePage = this.LIZ.LLL().i.getStoreSourcePage();
                String str = "";
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                pairArr[3] = TuplesKt.to("store_source_page", storeSourcePage);
                String storeSourceMethod = this.LIZ.LLL().i.getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "";
                }
                pairArr[4] = TuplesKt.to("store_source_method", storeSourceMethod);
                String storeGroupType = this.LIZ.LLL().i.getStoreGroupType();
                if (storeGroupType != null) {
                    str = storeGroupType;
                }
                pairArr[5] = TuplesKt.to("store_group_type", str);
                pairArr[6] = TuplesKt.to("store_type", "shop");
                pairArr[7] = TuplesKt.to("product_id", item.a);
                eCWindowViewModelLLL.doAnyEventActionWithBtm(strRelease, pageFinderVia, "show_store_entrance", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
            }

            @Override // X.InterfaceC609110No2
            public final void LJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                String str = item.r;
                String str2 = "";
                if (str != null) {
                    ECWindowGuessYouLickPCGPresenter eCWindowGuessYouLickPCGPresenter = this.LIZ;
                    ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str);
                    eCUrlBuilder.addParam("enter_from", "store_page_product_card");
                    eCUrlBuilder.addParam("pre_product_id", eCWindowGuessYouLickPCGPresenter.LLL().i.getPreProductId());
                    eCUrlBuilder.addParam("pre_group_id", eCWindowGuessYouLickPCGPresenter.LLL().i.getPreGroupId());
                    eCUrlBuilder.addParam("pre_room_id", eCWindowGuessYouLickPCGPresenter.LLL().i.getPreRoomId());
                    eCUrlBuilder.addParam("entrance_location", "store_page_product_card");
                    String storeSourcePage = eCWindowGuessYouLickPCGPresenter.LLL().i.getStoreSourcePage();
                    if (storeSourcePage == null) {
                        storeSourcePage = "";
                    }
                    eCUrlBuilder.addParam("store_source_page", storeSourcePage);
                    String storeSourceMethod = eCWindowGuessYouLickPCGPresenter.LLL().i.getStoreSourceMethod();
                    if (storeSourceMethod == null) {
                        storeSourceMethod = "";
                    }
                    eCUrlBuilder.addParam("store_source_method", storeSourceMethod);
                    String storeGroupType = eCWindowGuessYouLickPCGPresenter.LLL().i.getStoreGroupType();
                    if (storeGroupType == null) {
                        storeGroupType = "";
                    }
                    eCUrlBuilder.addParam("store_group_type", storeGroupType);
                    eCUrlBuilder.addParam("pass_through_api", (String) eCWindowGuessYouLickPCGPresenter.LLL().i.getPassThroughParam("pass_through_api"));
                    String strBuild = eCUrlBuilder.build();
                    if (strBuild != null && StringUtilsKt.isNonNullOrEmpty(strBuild)) {
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LIZ.LLJZ(item), Boolean.TRUE);
                        btmItemBuilder.withBtmPage(this.LIZ.l.getValue());
                        BtmSDK.INSTANCE.createBtmId(btmItemBuilder.build());
                        QContext qContext = this.LIZ.getQContext();
                        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                            fragmentActivityFindFragmentActivity = qContext.activity();
                        }
                        ECWindowViewModel eCWindowViewModelLLL = this.LIZ.LLL();
                        PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        C606020Nj3.LIZIZ(fragmentActivityFindFragmentActivity, eCWindowViewModelLLL, strBuild, "a1.b7635.c68164.d22909", pageFinderVia, null);
                        ECWindowViewModel eCWindowViewModelLLL2 = this.LIZ.LLL();
                        this.LIZ.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("a1.b7635.c68164.d22909_i");
                        sb.append(item.C.LIZ(C608240Nmd.LJJIII));
                        String strRelease = StringBuilderCache.release(sb);
                        PageFinder pageFinderVia2 = PageFinder.via(fragment);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                        Pair[] pairArr = new Pair[8];
                        pairArr[0] = TuplesKt.to("author_id", this.LIZ.LLL().i.getAuthorId());
                        pairArr[1] = TuplesKt.to("entrance_location", "store_page_product_card");
                        pairArr[2] = TuplesKt.to("enter_from", "store_page_product_card");
                        String storeSourcePage2 = this.LIZ.LLL().i.getStoreSourcePage();
                        if (storeSourcePage2 == null) {
                            storeSourcePage2 = "";
                        }
                        pairArr[3] = TuplesKt.to("store_source_page", storeSourcePage2);
                        String storeSourceMethod2 = this.LIZ.LLL().i.getStoreSourceMethod();
                        if (storeSourceMethod2 == null) {
                            storeSourceMethod2 = "";
                        }
                        pairArr[4] = TuplesKt.to("store_source_method", storeSourceMethod2);
                        String storeGroupType2 = this.LIZ.LLL().i.getStoreGroupType();
                        if (storeGroupType2 != null) {
                            str2 = storeGroupType2;
                        }
                        pairArr[5] = TuplesKt.to("store_group_type", str2);
                        pairArr[6] = TuplesKt.to("store_type", "shop");
                        pairArr[7] = TuplesKt.to("product_id", item.a);
                        eCWindowViewModelLLL2.doAnyEventActionWithBtm(strRelease, pageFinderVia2, "click_store_entrance", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Map<String, String> LJIIJ(WindowV2ProductItemVO windowV2ProductItemVO) {
                String string;
                Object obj;
                String trackTag;
                Object obj2;
                Object obj3;
                String strLIZ;
                Pair pair;
                Pair pair2;
                List<ECRitTag> list;
                ECRitTag eCRitTag;
                Pair[] pairArr = new Pair[40];
                pairArr[0] = TuplesKt.to("author_id", this.LIZ.LLL().i.getAuthorId());
                pairArr[1] = TuplesKt.to("sec_author_id", this.LIZ.LLL().i.getSecAuthorId());
                pairArr[2] = TuplesKt.to("enter_from", this.LIZ.LLL().i.getEnterFrom());
                pairArr[3] = TuplesKt.to("entrance_location", this.LIZ.LLL().i.getEntranceLocation());
                pairArr[4] = TuplesKt.to("store_source_page", this.LIZ.LLL().i.getStoreSourcePage());
                pairArr[5] = TuplesKt.to("store_source_method", this.LIZ.LLL().i.getStoreSourceMethod());
                pairArr[6] = TuplesKt.to("store_group_type", this.LIZ.LLL().i.getStoreGroupType());
                pairArr[7] = TuplesKt.to("live_anchor_id", this.LIZ.LLL().i.getLiveAnchorId());
                pairArr[8] = TuplesKt.to("page_name", this.LIZ.LLL().i.getPageName());
                pairArr[9] = TuplesKt.to("source_page", this.LIZ.LLL().i.getPageName());
                pairArr[10] = TuplesKt.to("page_type", this.LIZ.LLL().i.getPageType());
                pairArr[11] = TuplesKt.to("ecom_scene_id", "1004");
                pairArr[12] = TuplesKt.to("store_type", "window");
                pairArr[13] = TuplesKt.to("entrance_info", this.LIZ.LLL().K);
                pairArr[14] = TuplesKt.to("entrance_location", this.LIZ.LLL().i.getEntranceLocation());
                pairArr[15] = TuplesKt.to("source_page", "store_page");
                pairArr[16] = TuplesKt.to("store_type", "window");
                pairArr[17] = TuplesKt.to("ecom_entrance_form", "discover");
                pairArr[18] = TuplesKt.to("ecom_group_type", "product");
                pairArr[19] = TuplesKt.to("product_id", windowV2ProductItemVO.a);
                pairArr[20] = TuplesKt.to("product_form", C605920Nit.LJ(windowLayoutType));
                String str = windowV2ProductItemVO.b;
                String string2 = null;
                if (str == null || str.length() <= 0) {
                    str = windowV2ProductItemVO.a;
                }
                pairArr[21] = TuplesKt.to("commodity_id", str);
                Long l = windowV2ProductItemVO.c;
                if (l != null) {
                    string = l.toString();
                } else {
                    string = null;
                }
                pairArr[22] = TuplesKt.to("commodity_type", string);
                ECUrlModel brandTag = this.LIZ.LLL().i.getBrandTag();
                String str2 = ProfileManager.VERSION;
                if (brandTag == null) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[23] = TuplesKt.to("brand_verified", obj);
                pairArr[24] = TuplesKt.to("search_params", this.LIZ.LLL().i.getSearchParams());
                pairArr[25] = TuplesKt.to("pre_product_id", this.LIZ.LLL().i.getPreProductId());
                pairArr[26] = TuplesKt.to("pre_room_id", this.LIZ.LLL().i.getPreRoomId());
                pairArr[27] = TuplesKt.to("pre_group_id", this.LIZ.LLL().i.getPreGroupId());
                Integer followStatus = this.LIZ.LLL().i.getFollowStatus();
                if (followStatus != null) {
                    string2 = followStatus.toString();
                }
                if (string2 == null) {
                    string2 = "";
                }
                pairArr[28] = TuplesKt.to("follow_status", string2);
                Map<String, ? extends List<ECRitTag>> map = windowV2ProductItemVO.s;
                if (map == null || (list = map.get("ecom_shop_product_before")) == null || (eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (trackTag = eCRitTag.getTrackTag()) == null) {
                    trackTag = "";
                }
                pairArr[29] = TuplesKt.to("label_name", trackTag);
                if (windowV2ProductItemVO.LIZLLL() == null) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                pairArr[30] = TuplesKt.to("is_product_info", obj2);
                if (!C337620D5h.LIZJ(windowV2ProductItemVO.i)) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                pairArr[31] = TuplesKt.to("is_price_info", obj3);
                if (windowV2ProductItemVO.LIZIZ() == null) {
                    str2 = "0";
                }
                pairArr[32] = TuplesKt.to("is_recommend_info", str2);
                C604970NhM c604970NhM = windowV2ProductItemVO.v;
                if (c604970NhM == null) {
                    strLIZ = "";
                } else {
                    strLIZ = c604970NhM.LIZ();
                }
                pairArr[33] = TuplesKt.to("content_form", strLIZ);
                pairArr[34] = TuplesKt.to("classification_tab", this.LIZ.LLJZIJLIL().e);
                pairArr[35] = TuplesKt.to("classification_tab_id", this.LIZ.LLJZIJLIL().f);
                pairArr[36] = TuplesKt.to("classification_sub_tab_id", this.LIZ.LLJZIJLIL().g);
                pairArr[37] = TuplesKt.to("content_source", "shop");
                if (this.LIZ.LLL().i.isEcShare()) {
                    pair = TuplesKt.to("share_content", this.LIZ.LLL().i.getShareContent());
                } else {
                    pair = TuplesKt.to("", "");
                }
                pairArr[38] = pair;
                if (this.LIZ.LLL().i.isEcShare()) {
                    pair2 = TuplesKt.to("share_object", this.LIZ.LLL().i.getShareObject());
                } else {
                    pair2 = TuplesKt.to("", "");
                }
                pairArr[39] = pair2;
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                mapMutableMapOf.putAll(C605920Nit.LIZJ(windowV2ProductItemVO));
                mapMutableMapOf.put("tab_name", "discover");
                Object objLIZ = windowV2ProductItemVO.C.LIZ(C608240Nmd.LJ);
                if (objLIZ != null) {
                    mapMutableMapOf.put("tab_name_second", objLIZ);
                }
                return mapMutableMapOf;
            }

            @Override // X.InterfaceC609110No2
            public final void LIZIZ(final WindowV2ProductItemVO item) throws JSONException {
                String string;
                String str;
                String strLIZ;
                Object objLIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                long type;
                C608850Nnc c608850Nnc;
                String str2;
                String strOptString;
                Intrinsics.checkNotNullParameter(item, "item");
                C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
                Fragment fragment2 = fragment;
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
                if (!(fragment2.getActivity() instanceof ECWindowSecondaryPageActivity)) {
                    ECWindowViewModel eCWindowViewModelLLL = this.LIZ.LLL();
                    Scheduler schedulerIo = Schedulers.io();
                    final ECWindowGuessYouLickPCGPresenter eCWindowGuessYouLickPCGPresenter = this.LIZ;
                    Disposable disposableScheduleDirect = schedulerIo.scheduleDirect(new Runnable() { // from class: X.0Nmw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C607090Nkm c607090Nkm = (C607090Nkm) eCWindowGuessYouLickPCGPresenter.i.getValue();
                            if (c607090Nkm != null) {
                                c607090Nkm.LIZ(item, eCWindowGuessYouLickPCGPresenter.LLJZIJLIL().f);
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(disposableScheduleDirect, "scheduleDirect(...)");
                    eCWindowViewModelLLL.add(disposableScheduleDirect);
                }
                HashMap map = new HashMap();
                String storeSourcePage = this.LIZ.LLL().i.getStoreSourcePage();
                if (storeSourcePage == null) {
                    storeSourcePage = "store_page";
                }
                map.put("enter_from_merge", storeSourcePage);
                String storeSourceMethod = this.LIZ.LLL().i.getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "mini_window";
                }
                map.put("enter_method", storeSourceMethod);
                map.put("data_type", "commerce_data");
                int i = C605960Nix.LIZ;
                C605960Nix.LIZ(item, this.LIZ.getQContext(), map);
                ECWindowParam eCWindowParam = this.LIZ.LLL().i;
                JSONObject jSONObjectLIZLLL = C605920Nit.LIZLLL(item, eCWindowParam.getSearchParams());
                String strLLJZ = this.LIZ.LLJZ(item);
                Boolean bool = Boolean.TRUE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strLLJZ, bool);
                btmItemBuilder.withBtmPage(this.LIZ.l.getValue());
                BtmItem btmItemBuild = btmItemBuilder.build();
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                btmSDK.willJumpToNextPage(btmItemBuild);
                BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(this.LIZ.LLJZ(item), bool);
                btmItemBuilder2.withBtmPage(this.LIZ.l.getValue());
                String strObtainEventBtmParams = btmSDK.obtainEventBtmParams(btmItemBuilder2.build());
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[21];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", eCWindowParam.getEntranceLocation());
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("carrier_source", eCWindowParam.getPageName());
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", "discover");
                Integer followStatus = eCWindowParam.getFollowStatus();
                String str3 = "";
                if (followStatus == null || (string = followStatus.toString()) == null) {
                    string = "";
                }
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("follow_status", string);
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("tab_label", "list_card");
                String tempId = eCWindowParam.getTempId();
                if (tempId == null) {
                    tempId = "";
                }
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("temp_id", tempId);
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_form", C605920Nit.LJ(windowLayoutType));
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("ecom_group_type", "product");
                String storeSourcePage2 = eCWindowParam.getStoreSourcePage();
                if (storeSourcePage2 == null) {
                    storeSourcePage2 = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_page", storeSourcePage2);
                String storeSourceMethod2 = eCWindowParam.getStoreSourceMethod();
                if (storeSourceMethod2 == null) {
                    storeSourceMethod2 = "";
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod2);
                String storeGroupType = eCWindowParam.getStoreGroupType();
                if (storeGroupType == null) {
                    storeGroupType = "";
                }
                jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("pre_product_id", this.LIZ.LLL().i.getPreProductId());
                jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("pre_room_id", this.LIZ.LLL().i.getPreRoomId());
                jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("pre_group_id", this.LIZ.LLL().i.getPreGroupId());
                jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("store_type", "window");
                String str4 = item.b;
                String strLJIIIIZZ = null;
                if (str4 == null || str4.length() <= 0) {
                    str4 = item.a;
                }
                jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("promotion_id", str4);
                boolean zLIZJ = C337620D5h.LIZJ(item.i);
                String str5 = ProfileManager.VERSION;
                if (!zLIZJ) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("is_price_info", str);
                if (item.LIZIZ() == null) {
                    str5 = "0";
                }
                jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("is_recommend_info", str5);
                C604970NhM c604970NhM = item.v;
                if (c604970NhM == null) {
                    strLIZ = "";
                } else {
                    strLIZ = c604970NhM.LIZ();
                }
                jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("content_form", strLIZ);
                jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("content_source", "shop");
                String whichAccount = this.LIZ.LLL().i.getWhichAccount();
                if (whichAccount == null) {
                    whichAccount = "";
                }
                jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("which_account", whichAccount);
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                ECWindowGuessYouLickPCGPresenter eCWindowGuessYouLickPCGPresenter2 = this.LIZ;
                Map<String, String> map2 = item.q;
                if ((map2 != null && (objLIZ = map2.get("tab_name_second")) != null) || (objLIZ = item.C.LIZ(C608240Nmd.LJ)) != null) {
                    jSONObjectJsonObj.put("source_method_second", objLIZ);
                }
                jSONObjectJsonObj.put("tab_name", "discover");
                C606080Nj9 c606080Nj9 = item.C;
                C605410Ni4<String> c605410Ni42 = C608240Nmd.LJ;
                Object objLIZ2 = c606080Nj9.LIZ(c605410Ni42);
                if (objLIZ2 != null) {
                    jSONObjectJsonObj.put(c605410Ni42.LIZ, objLIZ2);
                }
                if (eCWindowParam.isEcShare()) {
                    jSONObjectJsonObj.accumulate("share_content", eCWindowParam.getShareContent());
                    jSONObjectJsonObj.accumulate("share_object", eCWindowParam.getShareObject());
                }
                Map<String, String> map3 = item.q;
                if (map3 != null) {
                    for (Map.Entry<String, String> entry : map3.entrySet()) {
                        jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                    }
                }
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) eCWindowGuessYouLickPCGPresenter2.LLL().i.getPassThroughParam("pass_through_api"));
                if (jSONObjectOrNull != null) {
                    jSONObjectJsonObj.put("ecom_scene_id", jSONObjectOrNull.optString("ecom_scene_id"));
                }
                C606040Nj5.LIZ(item.a);
                PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                Intrinsics.checkNotNull(pageFinderVia);
                C605920Nit.LJI(pageFinderVia);
                if (C337620D5h.LIZJ(item.E)) {
                    String str6 = item.E;
                    Intrinsics.checkNotNull(str6);
                    PageFinder pageFinderVia2 = PageFinder.via(this.LIZ.getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    String strLIZJ = C606020Nj3.LIZJ(C606020Nj3.LIZ(item, eCWindowParam.getAuthorId()), pageFinderVia2, str6, strObtainEventBtmParams);
                    C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
                    Context context = this.LIZ.getQContext().context();
                    String strValueOf = String.valueOf(eCWindowParam.getFollowStatus());
                    JSONObject jSONObjectLIZ = WindowEntranceInfoExtKt.LIZ(jSONObjectJsonObj, WindowEntranceInfoScene.ENTER_PRODUCT_DETAIL, null);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uid", eCWindowParam.getAuthorId()), TuplesKt.to("product_id", item.a));
                    C601050Nb2 c601050Nb2 = item.w;
                    if (c601050Nb2 != null) {
                        strLJIIIIZZ = c601050Nb2.LJIIIIZZ();
                    }
                    c608480Nn1.LIZJ(context, strLIZJ, strValueOf, jSONObjectLIZ, mapMutableMapOf, strLJIIIIZZ, null, false);
                } else {
                    C608480Nn1 c608480Nn12 = C608480Nn1.LJFF;
                    Context context2 = this.LIZ.getQContext().context();
                    String str7 = item.b;
                    if (str7 == null || str7.length() <= 0) {
                        str7 = item.a;
                    }
                    String pageName = eCWindowParam.getPageName();
                    String str8 = item.f5334m;
                    String str9 = item.a;
                    Integer followStatus2 = eCWindowParam.getFollowStatus();
                    String whichAccount2 = eCWindowParam.getWhichAccount();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(WindowEntranceInfoExtKt.LIZ(jSONObjectJsonObj, WindowEntranceInfoScene.ENTER_PRODUCT_DETAIL, null));
                    if (jSONObjectLIZLLL != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[1];
                    JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull((String) this.LIZ.LLL().i.getPassThroughParam("pass_through_api"));
                    if (jSONObjectOrNull2 != null && (strOptString = jSONObjectOrNull2.optString("ecom_scene_id")) != null) {
                        str3 = strOptString;
                    }
                    jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", str3);
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                    if ((item instanceof C608850Nnc) && (c608850Nnc = (C608850Nnc) item) != null && (str2 = c608850Nnc.f1891O) != null && (!StringsKt__StringsKt.isBlank(str2))) {
                        jSONObjectJsonObj2.put("cps_track", str2);
                        jSONObjectJsonObj2.put("cps_report_type", 0);
                    }
                    String str10 = (String) CollectionsKt___CollectionsKt.getOrNull(item.h, 0);
                    C601050Nb2 c601050Nb22 = item.w;
                    if (c601050Nb22 != null) {
                        strLJIIIIZZ = c601050Nb22.LJIIIIZZ();
                    }
                    Long l = item.c;
                    if (l != null) {
                        type = l.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    c608480Nn12.LIZIZ(context2, str7, pageName, str8, "", "", str9, followStatus2, "list_card", whichAccount2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectJsonObj2, str10, true, null, strLJIIIIZZ, type, Boolean.FALSE, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uid", this.LIZ.LLL().i.getAuthorId())), (String) item.C.LIZ(C608240Nmd.LJJ), (String) item.C.LIZ(C608240Nmd.LJJI), null, null, null, null, null);
                }
                WindowBstReport.LJFF(this.LIZ.getView(), this.LIZ.LLJZ(item), item, windowLayoutType, LJIIJ(item), this.LIZ.LLL(), this.LIZ.LLJZIJLIL());
                ECLogService eCLogService = ECLogService.INSTANCE;
                eCLogService.tag("WINDOW").i(O.C("[click product]productId:", item.a));
                eCLogService.tag("WINDOW").i(O.C("[click product]secAuthorId:", eCWindowParam.getSecAuthorId()));
            }
        };
    }
}
