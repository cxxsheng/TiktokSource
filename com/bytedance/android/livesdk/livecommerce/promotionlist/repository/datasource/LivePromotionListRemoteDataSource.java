package com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource;

import X.C0OQA;
import X.C0OWH;
import X.C0OY9;
import X.C0OYD;
import X.C1490130ols;
import X.C2345431Gkk;
import X.C2345451Gkm;
import X.C2345511Gks;
import X.C2345571Gky;
import X.C2345651Gl6;
import X.C2347091GnQ;
import X.InterfaceC19884712kM;
import X.InterfaceC2345481Gkp;
import Y.AConsumerS138S0100000_51;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$RelatedInfoId;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LivePromotionListRemoteDataSource implements InterfaceC2345481Gkp {
    @Override // X.InterfaceC2345481Gkp
    public final Observable<ECPromotionListTopData> LIZIZ(final String str, final String str2, final String str3, final String str4) {
        String str5 = C0OY9.LIZ;
        final String str6 = C0OYD.LJJJJI;
        Observable<ECPromotionListTopData> observableLIZIZ = C0OY9.LIZIZ(str6, new InterfaceC19884712kM() { // from class: X.0OYM
            @Override // X.InterfaceC19884712kM
            public final C21386718g2 execute() {
                String str7;
                String str8 = str3;
                String str9 = str4;
                String str10 = str;
                String str11 = str2;
                String str12 = str6;
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                if (C624970OWm.LJII()) {
                    str7 = "author_open_id";
                } else {
                    str7 = "author_id";
                }
                filterNullArrayList.add(C19884912kO.LIZ(str7, str8));
                filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str9));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str10));
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str11));
                Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                SsResponse<String> ssResponseLJ = C0OY9.LJ(str12, filterNullArrayList);
                return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJ, ECPromotionListTopData.class), mapLIZ, ssResponseLJ);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "getListInteraction(...)");
        return observableLIZIZ;
    }

    @Override // X.InterfaceC2345481Gkp
    public final Observable<C0OQA> LIZJ(String str, C2345431Gkk params, List<C1490130ols> list, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        Observable<C0OQA> observableLJIIIIZZ = C0OY9.LJIIIIZZ(-1, C0OWH.LIZ(params.LIZJ, params.LJ), params.LIZ, params.LIZIZ, params.LIZJ, params.LJ, params.LIZLLL, params.LIZIZ(), null, str, list, map, ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2());
        Intrinsics.checkNotNullExpressionValue(observableLJIIIIZZ, "getPagePromotionById(...)");
        return observableLJIIIIZZ;
    }

    public final Observable<C2345651Gl6> LJI(C2345431Gkk params, String str, final Map<String, String> map, final int i) {
        final String strRelease;
        Intrinsics.checkNotNullParameter(params, "params");
        final String str2 = params.LIZ;
        final String str3 = params.LIZIZ;
        final String str4 = params.LIZJ;
        final String str5 = params.LJ;
        final String str6 = params.LIZLLL;
        final String strLIZIZ = params.LIZIZ();
        final int iLIZ = C0OWH.LIZ(params.LIZJ, params.LJ);
        String str7 = C0OY9.LIZ;
        if (str != null && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0OYD.LIZ);
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = C0OYD.LJII;
        }
        Observable<C2345651Gl6> observableLIZIZ = C0OY9.LIZIZ(strRelease, new InterfaceC19884712kM<C2345651Gl6>() { // from class: X.0OXU
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C2345651Gl6> execute() {
                String str8;
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                if (C624970OWm.LJII()) {
                    str8 = "author_open_id";
                } else {
                    str8 = "author_id";
                }
                filterNullArrayList.add(C19884912kO.LIZ(str8, str2));
                filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str3));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str4));
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str5));
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        filterNullArrayList.add(C19884912kO.LIZ((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
                filterNullArrayList.add(C19884912kO.LIZ("container_room_id", str6));
                filterNullArrayList.add(C19884912kO.LIZ("entrance_info", strLIZIZ));
                filterNullArrayList.add(C19884912kO.LIZ("request_scene", String.valueOf(i)));
                filterNullArrayList.add(C19884912kO.LIZ("use_new_price", String.valueOf(1)));
                filterNullArrayList.add(C19884912kO.LIZ("height_percent", String.valueOf(iLIZ)));
                filterNullArrayList.add(C19884912kO.LIZ("enable_ab_opt", String.valueOf(EComABUtils.enableListAbOpt())));
                filterNullArrayList.add(C19884912kO.LIZ("routine_optimize", String.valueOf(EComABUtils.enableServerRoutineOpt())));
                filterNullArrayList.add(C19884912kO.LIZ("use_promotion_v2", String.valueOf(ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2())));
                filterNullArrayList.add(C19884912kO.LIZ("routine_optimize_reverse_step", String.valueOf(EComABUtils.serverRoutineReverseStep())));
                String strLJJJJI = PromotionListController.LJZL(str4, str5).LJJJJI();
                if (!TextUtils.isEmpty(strLJJJJI)) {
                    filterNullArrayList.add(C19884912kO.LIZ("header_callback", strLJJJJI));
                }
                Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                SsResponse<String> ssResponseLJ = C0OY9.LJ(strRelease, filterNullArrayList);
                return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJ, C2345651Gl6.class), mapLIZ, ssResponseLJ);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "queryLivePromotionListTop(...)");
        return observableLIZIZ;
    }

    @Override // X.InterfaceC2345481Gkp
    @Deprecated(message = "尽量不要直接调用此方法, 可以直接使用包含了向下重试能力的标准能力", replaceWith = @ReplaceWith(expression = "requestFirstPageDataWithProductBlockingCheck", imports = {}))
    public final void LJ(C2345431Gkk params, int i, int i2, int i3, IDisposableScope disposableScope, Function3<? super Boolean, ? super Integer, ? super C2345451Gkm, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJFF(params, i, i, i2, i3, 1, disposableScope, callback);
    }

    @Override // X.InterfaceC2345481Gkp
    public final Observable<C2345451Gkm> LIZ(C2345431Gkk params, final int i, final int i2, int i3, final boolean z, boolean z2) {
        final String strLJJJZ;
        final String strLJJL;
        final int i4;
        final int i5;
        String str;
        int i6 = i3;
        Intrinsics.checkNotNullParameter(params, "params");
        final boolean z3 = params.LJIL;
        params.LJIL = false;
        if (i6 == 1 && params.LJIJ == 9) {
            i6 = z3 ? 5 : 4;
        }
        PromotionListController promotionListControllerLJIIIIZZ = ControllerCenter.LJIIIIZZ(params.LIZJ, params.LJ);
        C2345571Gky c2345571Gky = PromotionCategory.Companion;
        String str2 = params.LJIJI;
        c2345571Gky.getClass();
        if (C2345571Gky.LIZIZ(str2) && i == 0 && promotionListControllerLJIIIIZZ.LJJI()) {
            strLJJJZ = promotionListControllerLJIIIIZZ.LJJJZ();
            strLJJL = promotionListControllerLJIIIIZZ.LJJL();
        } else {
            strLJJJZ = null;
            strLJJL = null;
        }
        if (z2 || (C2345571Gky.LIZIZ(params.LJIJI) && i == 0)) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        if (C2347091GnQ.LIZ(params.LJIJ) && z2) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        boolean z4 = params.LJIIIIZZ;
        int i7 = params.LJIIIZ;
        if (z) {
            z4 = false;
            i7 = -1;
        }
        final String str3 = params.LIZ;
        final String str4 = params.LIZIZ;
        final String str5 = params.LIZJ;
        final String str6 = params.LJ;
        final String str7 = params.LIZLLL;
        final boolean z5 = params.LJFF;
        final String str8 = params.LJIJI;
        final String strLIZIZ = params.LIZIZ();
        final int i8 = params.LJIJ;
        final boolean z6 = params.LJIIL;
        final String str9 = params.LJIILIIL;
        final boolean z7 = params.LJIILJJIL;
        final int iLIZ = C0OWH.LIZ(params.LIZJ, params.LJ);
        final String liveListRecommendedABTag = EComABUtils.getLiveListRecommendedABTag();
        String str10 = C0OY9.LIZ;
        if (!z) {
            str = C0OYD.LJFF;
        } else {
            str = C0OYD.LJI;
        }
        final int i9 = i7;
        final boolean z8 = z4;
        final String str11 = str;
        final int i10 = i6;
        Observable<C2345451Gkm> observableLIZIZ = C0OY9.LIZIZ(str, new InterfaceC19884712kM<C2345451Gkm>() { // from class: X.0OXV
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C2345451Gkm> execute() throws JSONException, NumberFormatException {
                String str12;
                String str13;
                String addressType;
                String receiveAddressId;
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str5));
                if (C624970OWm.LJII()) {
                    str12 = "author_open_id";
                } else {
                    str12 = "author_id";
                }
                filterNullArrayList.add(C19884912kO.LIZ(str12, str3));
                filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str4));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str5));
                filterNullArrayList.add(C19884912kO.LIZ("container_room_id", str7));
                filterNullArrayList.add(C19884912kO.LIZ("is_linkmic", String.valueOf(z5)));
                filterNullArrayList.add(C19884912kO.LIZ("unique_index", str8));
                filterNullArrayList.add(C19884912kO.LIZ("entrance_info", strLIZIZ));
                filterNullArrayList.add(C19884912kO.LIZ("use_new_price", String.valueOf(1)));
                filterNullArrayList.add(C19884912kO.LIZ("force_refresh", String.valueOf(i8)));
                boolean z9 = z6;
                String str14 = ProfileManager.VERSION;
                if (!z9) {
                    str13 = "0";
                } else {
                    str13 = ProfileManager.VERSION;
                }
                filterNullArrayList.add(C19884912kO.LIZ("close_order_banner", str13));
                if (!z3) {
                    str14 = "0";
                }
                filterNullArrayList.add(C19884912kO.LIZ("use_recommend_store", str14));
                filterNullArrayList.add(C19884912kO.LIZ("offset", String.valueOf(i)));
                filterNullArrayList.add(C19884912kO.LIZ("limit", String.valueOf(i2)));
                filterNullArrayList.add(C19884912kO.LIZ("recommended_product_displayed", String.valueOf(z7)));
                filterNullArrayList.add(C19884912kO.LIZ("request_scene", String.valueOf(i10)));
                filterNullArrayList.add(C19884912kO.LIZ("recommended_ab_tag", liveListRecommendedABTag));
                filterNullArrayList.add(C19884912kO.LIZ("use_promotion_v2", String.valueOf(ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2())));
                int i11 = i9;
                if (i11 > 0) {
                    filterNullArrayList.add(C19884912kO.LIZ("apply_coupon", String.valueOf(i11)));
                } else {
                    filterNullArrayList.add(C19884912kO.LIZ("auto_apply_coupon", String.valueOf(z8)));
                }
                filterNullArrayList.add(C19884912kO.LIZ("height_percent", String.valueOf(iLIZ)));
                int i12 = i4;
                if (i12 != 0) {
                    filterNullArrayList.add(C19884912kO.LIZ("open_panel", String.valueOf(i12)));
                }
                filterNullArrayList.add(C19884912kO.LIZ("open_cart", String.valueOf(i5)));
                RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ = EntryController.LJZI(str5, str6).LJJLIIIJLLLLLLLZ();
                IRelatedInfoManager$Scene iRelatedInfoManager$Scene = IRelatedInfoManager$Scene.PROMOTION_LIST;
                String strLJI = relatedInfoManagerLJJLIIIJLLLLLLLZ.LJI(iRelatedInfoManager$Scene);
                RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ2 = EntryController.LJZI(str5, str6).LJJLIIIJLLLLLLLZ();
                IRelatedInfoManager$RelatedInfoId iRelatedInfoManager$RelatedInfoId = IRelatedInfoManager$RelatedInfoId.SEARCH_PRODUCT_ID_LIST;
                String strLIZLLL = relatedInfoManagerLJJLIIIJLLLLLLLZ2.LIZLLL(iRelatedInfoManager$RelatedInfoId.getIdStr(), iRelatedInfoManager$Scene);
                String strLIZLLL2 = EntryController.LJZI(str5, str6).LJJLIIIJLLLLLLLZ().LIZLLL(iRelatedInfoManager$RelatedInfoId.getIdStr(), IRelatedInfoManager$Scene.GOODS_LIST_TAB);
                String addressStrategy = null;
                if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(strLJI) || TextUtils.isEmpty(strLIZLLL)) {
                    if (C2347091GnQ.LIZ(i8) && str9 != null && TextUtils.isEmpty(strLIZLLL2)) {
                        strLJI = str9;
                    } else if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(strLJI)) {
                        strLJI = null;
                    }
                }
                if (!TextUtils.isEmpty(strLJJJZ) && !TextUtils.isEmpty(strLJJL)) {
                    JSONObject jSONObjectLJIIZILJ = C337620D5h.LJIIZILJ(strLJI);
                    jSONObjectLJIIZILJ.put("recommend_product_id", strLJJJZ);
                    jSONObjectLJIIZILJ.put("recommend_promotion_id", strLJJL);
                    filterNullArrayList.add(C19884912kO.LIZ("related_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIZILJ)));
                } else if (!TextUtils.isEmpty(strLJI)) {
                    filterNullArrayList.add(C19884912kO.LIZ("related_info", strLJI));
                }
                if (!z) {
                    filterNullArrayList.add(C19884912kO.LIZ("enable_ab_opt", String.valueOf(EComABUtils.enableListAbOpt())));
                }
                filterNullArrayList.add(C19884912kO.LIZ("routine_optimize", String.valueOf(EComABUtils.enableServerRoutineOpt())));
                filterNullArrayList.add(C19884912kO.LIZ("routine_optimize_reverse_step", String.valueOf(EComABUtils.serverRoutineReverseStep())));
                String strLJJJJI = PromotionListController.LJZL(str5, str6).LJJJJI();
                if (!TextUtils.isEmpty(strLJJJJI)) {
                    filterNullArrayList.add(C19884912kO.LIZ("header_callback", strLJJJJI));
                }
                Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                SsResponse<String> ssResponseLJ = C0OY9.LJ(str11, filterNullArrayList);
                C2345451Gkm c2345451Gkm = (C2345451Gkm) C0OY9.LJII(ssResponseLJ, C2345451Gkm.class);
                String roomId = str5;
                String roomUniqueKey = str6;
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
                if (c2345451Gkm != null) {
                    if (c2345451Gkm.statusCode == 0) {
                        LivePromotionPageRoomInfo livePromotionPageRoomInfoLJIIZILJ = c2345451Gkm.LJIIZILJ();
                        if (livePromotionPageRoomInfoLJIIZILJ != null) {
                            ControllerCenter.LIZJ(roomId, roomUniqueKey).LJJIJIIJIL().LJJIJLIJ(livePromotionPageRoomInfoLJIIZILJ.getVirtualRoomId());
                        }
                        LivePromotionPageRoomInfo livePromotionPageRoomInfoLJIIZILJ2 = c2345451Gkm.LJIIZILJ();
                        if (livePromotionPageRoomInfoLJIIZILJ2 != null) {
                            addressType = livePromotionPageRoomInfoLJIIZILJ2.getAddressType();
                        } else {
                            addressType = null;
                        }
                        LivePromotionPageRoomInfo livePromotionPageRoomInfoLJIIZILJ3 = c2345451Gkm.LJIIZILJ();
                        if (livePromotionPageRoomInfoLJIIZILJ3 != null) {
                            receiveAddressId = livePromotionPageRoomInfoLJIIZILJ3.getReceiveAddressId();
                        } else {
                            receiveAddressId = null;
                        }
                        LivePromotionPageRoomInfo livePromotionPageRoomInfoLJIIZILJ4 = c2345451Gkm.LJIIZILJ();
                        if (livePromotionPageRoomInfoLJIIZILJ4 != null) {
                            addressStrategy = livePromotionPageRoomInfoLJIIZILJ4.getAddressStrategy();
                        }
                        C624720OVn.LIZJ(receiveAddressId, addressType, addressStrategy);
                    }
                    if (c2345451Gkm.getLogId() != null) {
                        C0OP7.LJIIL(c2345451Gkm.getLogId(), c2345451Gkm.LJIIJJI());
                    }
                }
                return C0OY9.LIZJ(c2345451Gkm, mapLIZ, ssResponseLJ);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "queryLivePromotionListPage(...)");
        return observableLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x006f  */
    @Override // X.InterfaceC2345481Gkp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final X.C2345431Gkk r21, final int r22, final int r23, boolean r24, final com.bytedance.android.ec.core.async.IDisposableScope r25, final kotlin.jvm.functions.Function2 r26, final kotlin.jvm.functions.Function0 r27) {
        /*
            r20 = this;
            java.lang.String r0 = "params"
            r7 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "disposableScope"
            r10 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "onSucceed"
            r11 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "onFailed"
            r12 = r27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r24 != 0) goto L6f
            X.1Gky r1 = com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory.Companion
            java.lang.String r0 = r7.LJIJI
            r1.getClass()
            boolean r0 = X.C2345571Gky.LIZIZ(r0)
            if (r0 != 0) goto L6f
            r19 = 0
        L2d:
            r15 = 0
            r9 = r23
            r8 = r22
            r6 = r20
            r13 = r6
            r14 = r7
            r16 = r8
            r17 = r9
            r18 = r15
            io.reactivex.Observable r1 = r13.LIZ(r14, r15, r16, r17, r18, r19)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource$requestFirstPageDataWithProductBlockingCheck$1 r5 = new com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource$requestFirstPageDataWithProductBlockingCheck$1
            r5.<init>()
            Y.AConsumerS138S0100000_51 r3 = new Y.AConsumerS138S0100000_51
            r0 = 20
            r3.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS888S0100000_4 r2 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 60
            r2.<init>(r12, r0)
            Y.AConsumerS138S0100000_51 r1 = new Y.AConsumerS138S0100000_51
            r0 = 20
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            java.lang.String r0 = "subscribe(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.ec.core.async.DisposableScopeKt.addTo(r1, r10)
            return
        L6f:
            r19 = 1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource.LIZLLL(X.1Gkk, int, int, boolean, com.bytedance.android.ec.core.async.IDisposableScope, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0):void");
    }

    public final void LJFF(final C2345431Gkk c2345431Gkk, final int i, final int i2, final int i3, final int i4, final int i5, final IDisposableScope iDisposableScope, final Function3<? super Boolean, ? super Integer, ? super C2345451Gkm, Unit> function3) {
        boolean z;
        C2345571Gky c2345571Gky = PromotionCategory.Companion;
        String str = c2345431Gkk.LJIJI;
        c2345571Gky.getClass();
        if (C2345571Gky.LIZIZ(str) && i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Disposable disposableSubscribe = LIZ(c2345431Gkk, i2, i3, 1, false, z).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource$requestFirstPageDataAdaptedForProductBlocking$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2345451Gkm c2345451Gkm) {
                C2345451Gkm c2345451Gkm2 = c2345451Gkm;
                if (c2345451Gkm2.statusCode == 0) {
                    if (c2345451Gkm2.LJJI() && c2345451Gkm2.LJIIIIZZ() > 0 && i5 <= 20) {
                        this.LJFF(c2345431Gkk, i, c2345451Gkm2.LJIIIIZZ(), i3, i4, i5 + 1, iDisposableScope, function3);
                    } else {
                        function3.invoke(Boolean.TRUE, Integer.valueOf((i2 + i3) - i), c2345451Gkm2);
                        C2345431Gkk c2345431Gkk2 = c2345431Gkk;
                        C2345511Gks.LIZ(c2345431Gkk2.LIZJ, c2345431Gkk2.LJ, Action.SHOP_LIST_DATA_FROM, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_from", ProfileManager.VERSION)));
                    }
                } else {
                    function3.invoke(Boolean.FALSE, Integer.valueOf((i2 + i3) - i), null);
                }
                return Unit.INSTANCE;
            }
        }, 20), new AConsumerS138S0100000_51((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource$requestFirstPageDataAdaptedForProductBlocking$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                function3.invoke(Boolean.FALSE, Integer.valueOf((i2 + i3) - i), null);
                return Unit.INSTANCE;
            }
        }, 20));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, iDisposableScope);
    }
}
