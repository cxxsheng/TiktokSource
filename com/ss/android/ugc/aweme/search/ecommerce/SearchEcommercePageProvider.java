package com.ss.android.ugc.aweme.search.ecommerce;

import X.C0YI0;
import X.C0YI4;
import X.C0ZJ0;
import X.C901250ZHc;
import X.C901260ZHd;
import X.C901270ZHe;
import X.C901340ZHl;
import X.C901350ZHm;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildSearchTabConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.autoplay.SearchAutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop.ShopCachalotViewModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ICachalotModuleRegistry;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.ISearchEcommercePageProvider;
import com.ss.android.ugc.aweme.search.filter.good.SkeletonCroppedImageView;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SearchEcommercePageProvider implements ISearchEcommercePageProvider {
    public static volatile SearchEcommercePageProvider LIZ;

    public static SearchEcommercePageProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchEcommercePageProvider.class) {
                if (LIZ == null) {
                    LIZ = new SearchEcommercePageProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ISearchEcommercePageProvider
    public final C901250ZHc LIZ() {
        new ShopCachalotViewModule(null, null);
        int i = C901250ZHc.f2658J;
        C901350ZHm c901350ZHm = new C901350ZHm(new C0ZJ0(), new C901260ZHd() { // from class: X.0ZHe
            public SkeletonCroppedImageView g;

            @Override // X.C901260ZHd, X.C901310ZHi, X.InterfaceC901450ZHw
            public final void LIZIZ() {
                super.LIZIZ();
                SkeletonCroppedImageView skeletonCroppedImageView = this.g;
                if (skeletonCroppedImageView != null) {
                    skeletonCroppedImageView.setVisibility(8);
                }
                C1176270gbe.LJIJJ = false;
            }

            @Override // X.C901260ZHd, X.C901310ZHi, X.InterfaceC901450ZHw
            public final void showLoading() {
                if (C1176270gbe.LJIJJ) {
                    SkeletonCroppedImageView skeletonCroppedImageView = this.g;
                    if (skeletonCroppedImageView != null) {
                        skeletonCroppedImageView.setVisibility(0);
                        return;
                    }
                    return;
                }
                super.showLoading();
            }

            @Override // X.C901260ZHd, X.C0ZI1
            public final View LIZLLL() {
                if (!C1176270gbe.LJIJJ) {
                    return null;
                }
                SkeletonCroppedImageView skeletonCroppedImageView = this.g;
                if (skeletonCroppedImageView == null) {
                    skeletonCroppedImageView = new SkeletonCroppedImageView(LJIILLIIL().LIZ, null, 6);
                    this.g = skeletonCroppedImageView;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(skeletonCroppedImageView, new ViewGroup.LayoutParams(-1, -1));
                    skeletonCroppedImageView.setVisibility(8);
                    skeletonCroppedImageView.setBackground(new ColorDrawable(-1));
                    try {
                        Context context = skeletonCroppedImageView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(skeletonCroppedImageView.getContext().getResources(), R.drawable.__res_0x7f081b87);
                        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                        skeletonCroppedImageView.setImageBitmap(C1180830gj0.LIZJ(context, bitmapDecodeResource));
                        return skeletonCroppedImageView;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.sta12.ShopStatusViewModule", "getSkeletonViewWithResult", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return skeletonCroppedImageView;
            }

            @Override // X.C901310ZHi
            public final View LJIJJ() {
                View view;
                String emptyTitle;
                String string;
                String emptyDesc;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ2;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ3;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ4;
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(LJIILLIIL().LIZ)) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ == null || (view = iCommodityBusinessServiceLIZ.LJIILL(LJIILLIIL().LIZ, false)) == null) {
                        view = new View(LJIILLIIL().LIZ);
                    }
                } else {
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ == null || (view = iSearchBusinessServiceLIZIZ.LJI(-1, LJIILLIIL().LIZ, false)) == null) {
                        view = new View(LJIILLIIL().LIZ);
                    }
                }
                if (view instanceof C0ZAZ) {
                    C0ZAZ c0zaz = (C0ZAZ) view;
                    DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(LJIILLIIL().LIZ);
                    builder.LIZLLL(R.drawable.__res_0x7f0840c0);
                    C0ZHR c0zhrLIZ = C901440ZHv.LIZ(LJIILLIIL());
                    String string2 = null;
                    if (c0zhrLIZ != null && (buildSearchTabConfigLJIIIZ4 = c0zhrLIZ.LJIIIZ()) != null) {
                        emptyTitle = buildSearchTabConfigLJIIIZ4.getEmptyTitle();
                    } else {
                        emptyTitle = null;
                    }
                    if (!TextUtils.isEmpty(emptyTitle)) {
                        C0ZHR c0zhrLIZ2 = C901440ZHv.LIZ(LJIILLIIL());
                        if (c0zhrLIZ2 != null && (buildSearchTabConfigLJIIIZ3 = c0zhrLIZ2.LJIIIZ()) != null) {
                            string = buildSearchTabConfigLJIIIZ3.getEmptyTitle();
                        } else {
                            string = null;
                        }
                    } else {
                        string = LJIILLIIL().LIZ.getString(R.string.__res_0x7f11b499);
                    }
                    builder.LJFF(string);
                    C0ZHR c0zhrLIZ3 = C901440ZHv.LIZ(LJIILLIIL());
                    if (c0zhrLIZ3 != null && (buildSearchTabConfigLJIIIZ2 = c0zhrLIZ3.LJIIIZ()) != null) {
                        emptyDesc = buildSearchTabConfigLJIIIZ2.getEmptyDesc();
                    } else {
                        emptyDesc = null;
                    }
                    if (!TextUtils.isEmpty(emptyDesc)) {
                        C0ZHR c0zhrLIZ4 = C901440ZHv.LIZ(LJIILLIIL());
                        if (c0zhrLIZ4 != null && (buildSearchTabConfigLJIIIZ = c0zhrLIZ4.LJIIIZ()) != null) {
                            string2 = buildSearchTabConfigLJIIIZ.getEmptyDesc();
                        }
                    } else {
                        string2 = LJIILLIIL().LIZ.getString(R.string.__res_0x7f11b49a);
                    }
                    builder.LIZJ(string2);
                    DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                    c0zaz.setStatus(dmtDefaultStatusBuild);
                }
                return view;
            }

            @Override // X.C901310ZHi
            public final void LJJ(DmtStatusView statusView) {
                Intrinsics.checkNotNullParameter(statusView, "statusView");
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(LJIILLIIL().LIZ)) {
                    statusView.setForceLightTheme(Boolean.TRUE);
                    return;
                }
                statusView.setForceLightTheme(Boolean.FALSE);
                statusView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                statusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(statusView.getContext(), R.color.BGPrimary));
            }
        }, new ShopCachalotViewModule(new C0YI4() { // from class: X.0YI0
            @Override // X.C0YI4
            public final C0YI3 LJIJJ(C898510Z6o data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new C0YI3() { // from class: X.0YI2
                    @Override // X.C0LMX
                    public final List<Aweme> getAwemeList() {
                        return LJIILL(LJIILLIIL().LJIIIZ);
                    }

                    @Override // X.AbstractC1023460cdB
                    public final List<Aweme> getItems() {
                        return LJIILL(LJIILLIIL().LJIIIZ);
                    }

                    @Override // X.AbstractC901320ZHj
                    public final boolean LJIIJJI() {
                        if (LJIILL(LJIILLIIL().LJIIIZ).isEmpty()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC901320ZHj
                    public final boolean LJIILIIL() {
                        if (LJIILL(LJIILLIIL().LJIIJ).isEmpty()) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:104:0x01af  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
                    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0122  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x018d  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LJIILL(java.lang.Object r14) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 438
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0YI2.LJIILL(java.lang.Object):java.util.List");
                    }
                };
            }

            @Override // X.C0YI4
            public final FeedStructModel LJIJI(Aweme aweme) {
                FeedModel feedModel;
                List<FeedStructModel> flatList;
                Object data;
                boolean zEquals;
                String aid;
                Aweme aweme2;
                String aid2;
                String aid3;
                SearchUser searchUser;
                Aweme liveInfo;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Object obj = LJIILLIIL().LJIIIZ;
                if ((obj instanceof C898510Z6o) && (feedModel = (FeedModel) obj) != null && (flatList = feedModel.getFlatList()) != null) {
                    for (FeedStructModel feedStructModel : flatList) {
                        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                        if (businessDataItem != null) {
                            data = businessDataItem.getData();
                        } else {
                            data = null;
                        }
                        if (data instanceof SearchAggregateCommodity) {
                            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) data;
                            Aweme aweme3 = searchAggregateCommodity.getAweme();
                            if (aweme3 != null) {
                                aid2 = aweme3.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (!TextUtils.equals(aid2, aweme.getAid())) {
                                Integer resultType = searchAggregateCommodity.getResultType();
                                if (resultType != null && resultType.intValue() == 9) {
                                    List<SearchUser> users = searchAggregateCommodity.getUsers();
                                    if (users != null && (searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0)) != null && (liveInfo = searchUser.getLiveInfo()) != null) {
                                        aid3 = liveInfo.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    if (TextUtils.equals(aid3, aweme.getAid())) {
                                    }
                                }
                                zEquals = false;
                            }
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                        if (data instanceof SearchDynamicPatch) {
                            List<Aweme> awemeList = ((DynamicPatch) data).getAwemeList();
                            if (awemeList != null && (aweme2 = awemeList.get(0)) != null) {
                                aid = aweme2.getAid();
                            } else {
                                aid = null;
                            }
                            zEquals = TextUtils.equals(aid, aweme.getAid());
                        }
                        if (zEquals) {
                            return feedStructModel;
                        }
                    }
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:78:0x01aa  */
            @Override // X.C0YI4, X.InterfaceC884600YgJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIILIIL(androidx.recyclerview.widget.RecyclerView.ViewHolder r32, java.lang.Object r33) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 641
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0YI0.LJIILIIL(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        }, new SearchAutoPlayModule()), "a1128.b2308", (String) null, 48);
        C901250ZHc c901250ZHc = new C901250ZHc();
        ModuleFragment.D.getClass();
        C901340ZHl.LIZ(c901250ZHc, c901350ZHm);
        return c901250ZHc;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.ISearchEcommercePageProvider
    public final void registerModule(ICachalotModuleRegistry registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.registerModule("shop_network", C0ZJ0.class);
        registry.registerModule("shop_status_view", C901270ZHe.class);
        registry.registerModule("shop_feed_view", ShopCachalotViewModule.class);
        registry.registerModule("shop_jump_module", C0YI0.class);
        registry.registerModule("shop_auto_play", SearchAutoPlayModule.class);
    }
}
