package com.bytedance.android.window.shop.product.presenter.hotsale;

import X.C06TT;
import X.C337620D5h;
import X.C601050Nb2;
import X.C604970NhM;
import X.C605920Nit;
import X.C606020Nj3;
import X.C606040Nj5;
import X.C608240Nmd;
import X.C608480Nn1;
import X.C608610NnE;
import X.C608620NnF;
import X.C608860Nnd;
import X.C608970Nno;
import X.InterfaceC609110No2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.models.LikeShoppingModel;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowProductForm;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.router.WindowEntranceInfoExtKt;
import com.bytedance.android.window.shop.router.WindowEntranceInfoScene;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1 implements InterfaceC609110No2 {
    public boolean LIZ;
    public final /* synthetic */ ECWindowHotsaleRecommendPCGPresenter LIZIZ;

    public ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1(ECWindowHotsaleRecommendPCGPresenter eCWindowHotsaleRecommendPCGPresenter) {
        this.LIZIZ = eCWindowHotsaleRecommendPCGPresenter;
    }

    @Override // X.InterfaceC609110No2
    public final void LIZ(View tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC609110No2
    public final void LIZJ(WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC609110No2
    public final void LIZLLL(WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC609110No2
    public final void LJ(WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC609110No2
    public final void LJFF(WindowFollowCouponTagView tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC609110No2
    public final void LJIIIIZZ(WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC609110No2
    public final void LJII(C608970Nno item) {
        C608860Nnd c608860Nnd;
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof C608970Nno) && (c608860Nnd = item.S) != null) {
            long jLongValue = Long.valueOf(c608860Nnd.b).longValue();
            String str = item.b;
            if (str != null) {
                LJIIJ(jLongValue, str);
            }
        }
    }

    @Override // X.InterfaceC609110No2
    public final void LJI(WindowV2ProductItemVO item) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!((BaseTabViewModel) this.LIZIZ.j.getValue()).cl1(C608240Nmd.LJIIJ, item.a)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c3406.d643143_i");
        Integer num = (Integer) item.C.LIZ(C608240Nmd.LJJIII);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        sb.append(iIntValue);
        String strRelease = StringBuilderCache.release(sb);
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strRelease, Boolean.FALSE);
        btmItemBuilder.withBtmPage(this.LIZIZ.k.getValue());
        String strObtainEventBtmParams = BtmSDK.INSTANCE.obtainEventBtmParams(btmItemBuilder.build());
        ECWindowParam eCWindowParam = this.LIZIZ.LLJZ().i;
        ECWindowProductForm eCWindowProductForm = ECWindowProductForm.DOUBLE_PRODUCT;
        QContext qContext = this.LIZIZ.getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        Map mapLIZ = WindowTabEventReporter.LIZ(item, eCWindowParam, eCWindowProductForm, fragmentActivityFindFragmentActivity, "live_top_102");
        Map<String, String> map = item.q;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        mapLIZ.put("btm_id", strObtainEventBtmParams);
        mapLIZ.put("bst_tag", "bst_tag");
        View view = this.LIZIZ.getView();
        ECWindowViewModel reporter = this.LIZIZ.LLJZ();
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        WindowBstReport.LJ(view, strRelease, item, new C608620NnF(mapLIZ, reporter));
        ((BaseTabViewModel) this.LIZIZ.j.getValue()).bl1(new ALambdaS288S0300000_14(item, this, this.LIZIZ, 37));
    }

    @Override // X.InterfaceC609110No2
    public final void LJIIIZ(WindowV2ProductItemVO item) throws JSONException {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZIZ.getClass();
        if (!BstSDK.getABPageControl().isBstBindEnable("window")) {
            return;
        }
        LikeShoppingModel likeShoppingModel = new LikeShoppingModel(item.a, 0, "product", 1);
        Map<String, String> baseParams = this.LIZIZ.LLJZ().getBaseParams();
        ECWindowParam eCWindowParam = this.LIZIZ.LLJZ().i;
        ECWindowProductForm eCWindowProductForm = ECWindowProductForm.DOUBLE_PRODUCT;
        QContext qContext = this.LIZIZ.getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        Map mapLIZ = WindowTabEventReporter.LIZ(item, eCWindowParam, eCWindowProductForm, fragmentActivityFindFragmentActivity, "live_top_102");
        Map<String, String> map = item.q;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        Map mapPlus = MapsKt__MapsKt.plus(baseParams, mapLIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapPlus);
        linkedHashMap.remove("btm_id");
        likeShoppingModel.getExtraInfo().putAll(linkedHashMap);
        BstBindBuilder bstBindBuilder = new BstBindBuilder();
        bstBindBuilder.setView(this.LIZIZ.getView());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c3406.d643143_i");
        sb.append(item.C.LIZ(C608240Nmd.LJJIII));
        bstBindBuilder.setBtm(StringBuilderCache.release(sb));
        bstBindBuilder.setModel(likeShoppingModel);
        bstBindBuilder.setUniqueKey(item);
        bstBindBuilder.addForbidAutoEvent(EventType.INSTANCE.getCLICK());
        BstBindItem bstBindItemBuild = bstBindBuilder.build();
        if (bstBindItemBuild != null) {
            BstSDK.bindView(bstBindItemBuild);
        }
    }

    @Override // X.InterfaceC609110No2
    public final void LIZIZ(WindowV2ProductItemVO item) throws JSONException {
        int iIntValue;
        Long lValueOf;
        String string;
        String str;
        String strLIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strLJIIIIZZ;
        long type;
        String strOptString;
        int iIntValue2;
        String strLJIIIIZZ2;
        C608970Nno c608970Nno;
        C608860Nnd c608860Nnd;
        Intrinsics.checkNotNullParameter(item, "item");
        if (C06TT.LIZ(item.a.hashCode())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c3406.d643143_i");
        Integer num = (Integer) item.C.LIZ(C608240Nmd.LJJIII);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        sb.append(iIntValue);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = Boolean.TRUE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strRelease, bool);
        btmItemBuilder.withBtmPage(this.LIZIZ.k.getValue());
        BtmItem btmItemBuild = btmItemBuilder.build();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        btmSDK.willJumpToNextPage(btmItemBuild);
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(strRelease, bool);
        btmItemBuilder2.withBtmPage(this.LIZIZ.k.getValue());
        String strObtainEventBtmParams = btmSDK.obtainEventBtmParams(btmItemBuilder2.build());
        if ((item instanceof C608970Nno) && (c608970Nno = (C608970Nno) item) != null && (c608860Nnd = c608970Nno.S) != null) {
            lValueOf = Long.valueOf(c608860Nnd.b);
        } else {
            lValueOf = null;
        }
        String str2 = "";
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            String str3 = item.b;
            if (str3 != null) {
                str2 = str3;
            }
            LJIIJ(jLongValue, str2);
        } else {
            ECWindowParam eCWindowParam = this.LIZIZ.LLJZ().i;
            JSONObject jSONObjectLIZLLL = C605920Nit.LIZLLL(item, eCWindowParam.getSearchParams());
            JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[21];
            jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", eCWindowParam.getEntranceLocation());
            jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("carrier_source", eCWindowParam.getPageName());
            jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", "live_top");
            jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method_second", "live_top_102");
            Integer followStatus = eCWindowParam.getFollowStatus();
            if (followStatus == null || (string = followStatus.toString()) == null) {
                string = "";
            }
            jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("follow_status", string);
            jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("tab_label", "list_card");
            String tempId = eCWindowParam.getTempId();
            if (tempId == null) {
                tempId = "";
            }
            jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("temp_id", tempId);
            jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("ecom_group_type", "product");
            String storeSourcePage = eCWindowParam.getStoreSourcePage();
            if (storeSourcePage == null) {
                storeSourcePage = "";
            }
            jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
            String storeSourceMethod = eCWindowParam.getStoreSourceMethod();
            if (storeSourceMethod == null) {
                storeSourceMethod = "";
            }
            jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
            String storeGroupType = eCWindowParam.getStoreGroupType();
            if (storeGroupType == null) {
                storeGroupType = "";
            }
            jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
            jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("pre_product_id", this.LIZIZ.LLJZ().i.getPreProductId());
            jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("pre_room_id", this.LIZIZ.LLJZ().i.getPreRoomId());
            jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("pre_group_id", this.LIZIZ.LLJZ().i.getPreGroupId());
            jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("store_type", "window");
            String str4 = item.b;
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
            String whichAccount = eCWindowParam.getWhichAccount();
            if (whichAccount == null) {
                whichAccount = "";
            }
            jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("which_account", whichAccount);
            JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
            ECWindowHotsaleRecommendPCGPresenter eCWindowHotsaleRecommendPCGPresenter = this.LIZIZ;
            if (eCWindowParam.isEcShare()) {
                jSONObjectJsonObj.accumulate("share_content", eCWindowParam.getShareContent());
                jSONObjectJsonObj.accumulate("share_object", eCWindowParam.getShareObject());
            }
            Map<String, String> map = item.q;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                }
            }
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getPassThroughParam("pass_through_api"));
            if (jSONObjectOrNull != null) {
                jSONObjectJsonObj.put("ecom_scene_id", jSONObjectOrNull.optString("ecom_scene_id"));
            }
            JSONObject jSONObjectLIZ = WindowEntranceInfoExtKt.LIZ(jSONObjectJsonObj, WindowEntranceInfoScene.ENTER_PRODUCT_DETAIL, null);
            C606040Nj5.LIZ(item.a);
            PageFinder pageFinderVia = PageFinder.via(this.LIZIZ.getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            C605920Nit.LJI(pageFinderVia);
            if (C337620D5h.LIZJ(item.E)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("c3406.d643143_i");
                Integer num2 = (Integer) item.C.LIZ(C608240Nmd.LJJIII);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 1;
                }
                sb2.append(iIntValue2);
                String strRelease2 = StringBuilderCache.release(sb2);
                String str6 = item.E;
                Intrinsics.checkNotNull(str6);
                PageFinder pageFinderVia2 = PageFinder.via(this.LIZIZ.getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                String strLIZJ = C606020Nj3.LIZJ(null, pageFinderVia2, str6, strRelease2);
                C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
                Context context = this.LIZIZ.getQContext().context();
                String strValueOf = String.valueOf(eCWindowParam.getFollowStatus());
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uid", eCWindowParam.getAuthorId()), TuplesKt.to("product_id", item.a));
                C601050Nb2 c601050Nb2 = item.w;
                if (c601050Nb2 != null) {
                    strLJIIIIZZ2 = c601050Nb2.LJIIIIZZ();
                } else {
                    strLJIIIIZZ2 = null;
                }
                c608480Nn1.LIZJ(context, strLIZJ, strValueOf, jSONObjectLIZ, mapMutableMapOf, strLJIIIIZZ2, null, false);
            } else {
                C608480Nn1 c608480Nn12 = C608480Nn1.LJFF;
                Context context2 = this.LIZIZ.getQContext().context();
                String str7 = item.b;
                if (str7 == null || str7.length() <= 0) {
                    str7 = item.a;
                }
                String pageName = eCWindowParam.getPageName();
                String str8 = item.f5334m;
                String authorId = eCWindowParam.getAuthorId();
                String secAuthorId = eCWindowParam.getSecAuthorId();
                String str9 = item.a;
                Integer followStatus2 = eCWindowParam.getFollowStatus();
                String whichAccount2 = eCWindowParam.getWhichAccount();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                if (jSONObjectLIZLLL != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[1];
                JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull((String) this.LIZIZ.LLJZ().i.getPassThroughParam("pass_through_api"));
                if (jSONObjectOrNull2 != null && (strOptString = jSONObjectOrNull2.optString("ecom_scene_id")) != null) {
                    str2 = strOptString;
                }
                jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", str2);
                JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                String str10 = (String) CollectionsKt___CollectionsKt.getOrNull(item.h, 0);
                C601050Nb2 c601050Nb22 = item.w;
                if (c601050Nb22 != null) {
                    strLJIIIIZZ = c601050Nb22.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                Long l = item.c;
                if (l != null) {
                    type = l.longValue();
                } else {
                    type = SourceType.UNKNOWN.getType();
                }
                c608480Nn12.LIZIZ(context2, str7, pageName, str8, authorId, secAuthorId, str9, followStatus2, "list_card", whichAccount2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectJsonObj2, str10, true, null, strLJIIIIZZ, type, Boolean.FALSE, null, (String) item.C.LIZ(C608240Nmd.LJJ), (String) item.C.LIZ(C608240Nmd.LJJI), null, null, null, null, null);
            }
        }
        ECWindowParam eCWindowParam2 = this.LIZIZ.LLJZ().i;
        ECWindowProductForm eCWindowProductForm = ECWindowProductForm.DOUBLE_PRODUCT;
        QContext qContext = this.LIZIZ.getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        Map mapLIZ = WindowTabEventReporter.LIZ(item, eCWindowParam2, eCWindowProductForm, fragmentActivityFindFragmentActivity, "live_top_102");
        if (strObtainEventBtmParams != null) {
            mapLIZ.put("btm_id", strObtainEventBtmParams);
        }
        Map<String, String> map2 = item.q;
        if (map2 != null) {
            mapLIZ.putAll(map2);
        }
        mapLIZ.put("bst_tag", "bst_tag");
        View view = this.LIZIZ.getView();
        ECWindowViewModel reporter = this.LIZIZ.LLJZ();
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        WindowBstReport.LIZJ(view, strRelease, btmItemBuilder2, item, new C608610NnE(mapLIZ, reporter));
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("WINDOW");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[click hotsale recommend product]productId:");
        sb3.append(item.a);
        eCLoggerTag.i(StringBuilderCache.release(sb3));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("WINDOW");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[click hotsale recommend product]secAuthorId:");
        sb4.append(this.LIZIZ.LLJZ().i.getSecAuthorId());
        eCLoggerTag2.i(StringBuilderCache.release(sb4));
    }

    public final void LJIIJ(long j, String str) {
        ECUrlBuilder eCUrlBuilder = new ECUrlBuilder("sslocal://goods/window/innerflow");
        ECWindowHotsaleRecommendPCGPresenter eCWindowHotsaleRecommendPCGPresenter = this.LIZIZ;
        eCUrlBuilder.addNotNullParam("author_id", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getAuthorId());
        eCUrlBuilder.addNotNullParam("uid", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getAuthorId());
        eCUrlBuilder.addNotNullParam("sec_uid", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getSecAuthorId());
        eCUrlBuilder.addNotNullParam("enter_from", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getEnterFrom());
        eCUrlBuilder.addNotNullParam("enter_method", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getEnterMethod());
        eCUrlBuilder.addNotNullParam("which_account", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getWhichAccount());
        eCUrlBuilder.addNotNullParam("search_hint", PluginResourcesKt.pluginResources(eCWindowHotsaleRecommendPCGPresenter.getQContext().context()).getString(R.string.__res_0x7f1118fe));
        eCUrlBuilder.addNotNullParam("product_source_page", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getEntranceLocation());
        eCUrlBuilder.addNotNullParam("store_source_page", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getStoreSourcePage());
        eCUrlBuilder.addNotNullParam("store_source_method", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getStoreSourceMethod());
        eCUrlBuilder.addNotNullParam("store_group_type", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getStoreGroupType());
        eCUrlBuilder.addNotNullParam("search_params", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getSearchParams());
        eCUrlBuilder.addNotNullParam("entrance_location", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getEntranceLocation());
        eCUrlBuilder.addNotNullParam("tmp_id", eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getTempId());
        eCUrlBuilder.addNotNullParam("inner_flow_type", "6");
        eCUrlBuilder.addNotNullParam("custom_ids", String.valueOf(j));
        eCUrlBuilder.addNotNullParam("promotion_id", str);
        eCUrlBuilder.addNotNullParam("pass_through_api", (String) eCWindowHotsaleRecommendPCGPresenter.LLJZ().i.getPassThroughParam("pass_through_api"));
        this.LIZIZ.LLJZ().N.LIZJ();
        ECRouterService.INSTANCE.openSchema(this.LIZIZ.getQContext().context(), eCUrlBuilder.build());
    }
}
