package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension;
import com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobFeedParam;
import com.ss.android.ugc.aweme.feed.detail.jsb.CommonDetailDataExtension;
import com.ss.android.ugc.aweme.feed.detail.music.MusicDetailAwemeDataExtension;
import com.ss.android.ugc.aweme.feed.detail.prop_card.PropDetailAwemeDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interest.IInterestService;
import com.ss.android.ugc.aweme.interest.InterestServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.NewFaceStickerStruct;
import defpackage.p0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class xbridge3_Creator_openAwemeDetailList {
    public static IDLXBridgeMethod create() {
        return new p0() { // from class: X.0kuf
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "openAwemeDetailList";
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
                Object obj;
                Object obj2;
                String str;
                String str2;
                String string;
                String musicID;
                String musicID2;
                Object next;
                Music music;
                Boolean boolValueOf;
                String authorUid;
                String aid;
                String flashMobID;
                Object next2;
                IInterestService iInterestServiceLIZLLL;
                String interestPoint;
                InterfaceC1341830kug params = (InterfaceC1341830kug) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                List<Object> awemeList = params.getAwemeList();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
                Iterator<T> it = awemeList.iterator();
                while (it.hasNext()) {
                    arrayList.add(GsonUtil.fromJson(GsonUtil.toJson(it.next()), Aweme.class));
                }
                if (arrayList.isEmpty()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "invalid param: awemelist to Object failed", null, 4, null);
                    return;
                }
                if (params.getEnterFrom().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "invalid param: enterFrom is null or empty", null, 4, null);
                    return;
                }
                String detailExtensionKey = params.getDetailExtensionKey();
                Map<String, Object> propInfo = null;
                if (detailExtensionKey != null) {
                    switch (detailExtensionKey.hashCode()) {
                        case -87266131:
                            if (detailExtensionKey.equals("prop_detail")) {
                                String currentAwemeID = params.getCurrentAwemeID();
                                InterfaceC1341840kuh bizParams = params.getBizParams();
                                if (bizParams != null) {
                                    propInfo = bizParams.getPropInfo();
                                }
                                NewFaceStickerStruct newFaceStickerStruct = (NewFaceStickerStruct) GsonUtil.fromJson(GsonUtil.toJson(propInfo), NewFaceStickerStruct.class);
                                String str3 = newFaceStickerStruct.effectId;
                                if (str3 != null && str3.length() != 0) {
                                    DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                                    Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
                                    DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(validTopActivity);
                                    DetailFeedParam detailFeedParam = new DetailFeedParam();
                                    detailFeedParam.setAid(currentAwemeID);
                                    detailFeedParam.setVideoType(15);
                                    detailFeedParam.setEnterFrom(params.getEnterFrom());
                                    detailFeedParam.setStickerId(newFaceStickerStruct.effectId);
                                    HashMap<String, String> logExtra = detailFeedParam.logExtra;
                                    Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
                                    logExtra.put("enter_from", params.getEnterFrom());
                                    HashMap<String, String> logExtra2 = detailFeedParam.logExtra;
                                    Intrinsics.checkNotNullExpressionValue(logExtra2, "logExtra");
                                    logExtra2.put("previous_page", params.getEnterFrom());
                                    HashMap<String, String> logExtra3 = detailFeedParam.logExtra;
                                    Intrinsics.checkNotNullExpressionValue(logExtra3, "logExtra");
                                    logExtra3.put("shoot_way", params.getEnterFrom());
                                    detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                                    detailFeedRouterBuildRoute.dataExtension(PropDetailAwemeDataExtension.class, arrayList);
                                    detailFeedRouterBuildRoute.withParam("sticker_id", newFaceStickerStruct.effectId);
                                    detailFeedRouterBuildRoute.withParam("enter_from", params.getEnterFrom());
                                    detailFeedRouterBuildRoute.withParam("video_type", 15);
                                    detailFeedRouterBuildRoute.withParam("profile_enterprise_type", 0);
                                    detailFeedRouterBuildRoute.withParam("extra_sticker_from", params.getEnterFrom());
                                    detailFeedRouterBuildRoute.open();
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1341850kui.class);
                                    InterfaceC1341850kui interfaceC1341850kui = (InterfaceC1341850kui) xBaseModelCreateXModel;
                                    interfaceC1341850kui.setCode(1);
                                    interfaceC1341850kui.setMsg("");
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                    return;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "invalid param: prop id is empty", null, 4, null);
                                return;
                            }
                            break;
                        case 570402602:
                            if (detailExtensionKey.equals("interest")) {
                                Activity ownerActivity = bridgeContext.getOwnerActivity();
                                if (ownerActivity == null) {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no activity", null, 4, null);
                                    return;
                                }
                                Iterator it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (Intrinsics.areEqual(((Aweme) next2).getAid(), params.getCurrentAwemeID())) {
                                        }
                                    } else {
                                        next2 = null;
                                    }
                                }
                                Aweme aweme = (Aweme) next2;
                                if (aweme == null) {
                                    aweme = (Aweme) CollectionsKt___CollectionsKt.first((List) arrayList);
                                }
                                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                                if (iAwemeServiceLJIJI != null) {
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        Aweme aweme2 = (Aweme) it3.next();
                                        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aweme2.getAid());
                                        if (awemeById != null) {
                                            aweme2.setUserDigg(awemeById.getUserDigg());
                                            aweme2.setCollectStatus(awemeById.getCollectStatus());
                                        }
                                    }
                                }
                                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInterestService.class, false);
                                if (serviceFromMap != null) {
                                    iInterestServiceLIZLLL = (IInterestService) serviceFromMap;
                                } else {
                                    iInterestServiceLIZLLL = InterestServiceImpl.LIZLLL();
                                }
                                if (iInterestServiceLIZLLL != null) {
                                    InterfaceC1341840kuh bizParams2 = params.getBizParams();
                                    if (bizParams2 != null && (interestPoint = bizParams2.getInterestPoint()) != null) {
                                        String enterFrom = params.getEnterFrom();
                                        Map<String, Object> logExtra4 = params.getLogExtra();
                                        if (logExtra4 == null) {
                                            logExtra4 = MapsKt__MapsKt.emptyMap();
                                        }
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator it4 = arrayList.iterator();
                                        while (it4.hasNext()) {
                                            String aid2 = ((Aweme) it4.next()).getAid();
                                            if (aid2 != null) {
                                                arrayList2.add(aid2);
                                            }
                                        }
                                        iInterestServiceLIZLLL.LIZJ(ownerActivity, new C1231950i3S(interestPoint, aweme, arrayList, enterFrom, logExtra4, arrayList2));
                                    } else {
                                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no interestPoint", null, 4, null);
                                        return;
                                    }
                                }
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1341850kui.class);
                                InterfaceC1341850kui interfaceC1341850kui2 = (InterfaceC1341850kui) xBaseModelCreateXModel2;
                                interfaceC1341850kui2.setCode(1);
                                interfaceC1341850kui2.setMsg("");
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                                return;
                            }
                            break;
                        case 1184669215:
                            if (detailExtensionKey.equals("flash_mob_detail")) {
                                String currentAwemeID2 = params.getCurrentAwemeID();
                                InterfaceC1341840kuh bizParams3 = params.getBizParams();
                                if (bizParams3 != null && (flashMobID = bizParams3.getFlashMobID()) != null && flashMobID.length() != 0) {
                                    DetailFeedRouter.Companion companion2 = DetailFeedRouter.Companion;
                                    Activity validTopActivity2 = ActivityStack.getValidTopActivity();
                                    Intrinsics.checkNotNullExpressionValue(validTopActivity2, "getValidTopActivity(...)");
                                    DetailFeedRouter detailFeedRouterBuildRoute2 = companion2.buildRoute(validTopActivity2);
                                    FlashMobFeedParam flashMobFeedParam = new FlashMobFeedParam();
                                    flashMobFeedParam.setAid(currentAwemeID2);
                                    flashMobFeedParam.setFlashMobId(flashMobID);
                                    flashMobFeedParam.setEnterFrom(params.getEnterFrom());
                                    HashMap<String, String> logExtra5 = flashMobFeedParam.logExtra;
                                    Intrinsics.checkNotNullExpressionValue(logExtra5, "logExtra");
                                    logExtra5.put("enter_from", params.getEnterFrom());
                                    HashMap<String, String> logExtra6 = flashMobFeedParam.logExtra;
                                    Intrinsics.checkNotNullExpressionValue(logExtra6, "logExtra");
                                    logExtra6.put("shoot_way", params.getEnterFrom());
                                    detailFeedRouterBuildRoute2.feedParam(flashMobFeedParam);
                                    detailFeedRouterBuildRoute2.dataExtension(FlashMobDetailAwemeDataExtension.class, arrayList);
                                    detailFeedRouterBuildRoute2.open();
                                    XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1341850kui.class);
                                    InterfaceC1341850kui interfaceC1341850kui3 = (InterfaceC1341850kui) xBaseModelCreateXModel3;
                                    interfaceC1341850kui3.setCode(1);
                                    interfaceC1341850kui3.setMsg("");
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
                                    return;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "invalid param: flashMobID is empty", null, 4, null);
                                return;
                            }
                            break;
                        case 1579606955:
                            if (detailExtensionKey.equals("music_detail")) {
                                InterfaceC1341840kuh bizParams4 = params.getBizParams();
                                if (bizParams4 != null && (musicID = bizParams4.getMusicID()) != null && musicID.length() != 0) {
                                    DetailFeedParam detailFeedParam2 = new DetailFeedParam();
                                    detailFeedParam2.setAid(params.getCurrentAwemeID());
                                    InterfaceC1341840kuh bizParams5 = params.getBizParams();
                                    if (bizParams5 != null) {
                                        musicID2 = bizParams5.getMusicID();
                                    } else {
                                        musicID2 = null;
                                    }
                                    detailFeedParam2.setMusicId(musicID2);
                                    detailFeedParam2.setEnterFrom(params.getEnterFrom());
                                    detailFeedParam2.setEventType("music_card");
                                    Iterator it5 = arrayList.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            next = it5.next();
                                            if (Intrinsics.areEqual(((Aweme) next).getAid(), params.getCurrentAwemeID())) {
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    Aweme aweme3 = (Aweme) next;
                                    JSONObject jSONObject = new JSONObject();
                                    Map<String, Object> shootActivityMobJSON = params.getShootActivityMobJSON();
                                    if (shootActivityMobJSON != null) {
                                        for (Map.Entry<String, Object> entry : shootActivityMobJSON.entrySet()) {
                                            jSONObject.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    DetailFeedRouter.Companion companion3 = DetailFeedRouter.Companion;
                                    Activity validTopActivity3 = ActivityStack.getValidTopActivity();
                                    Intrinsics.checkNotNullExpressionValue(validTopActivity3, "getValidTopActivity(...)");
                                    DetailFeedRouter detailFeedRouterBuildRoute3 = companion3.buildRoute(validTopActivity3);
                                    detailFeedRouterBuildRoute3.feedParam(detailFeedParam2);
                                    detailFeedRouterBuildRoute3.dataExtension(MusicDetailAwemeDataExtension.class, arrayList);
                                    if (aweme3 != null) {
                                        music = aweme3.getMusic();
                                    } else {
                                        music = null;
                                    }
                                    detailFeedRouterBuildRoute3.withParam("feed_data_music", (Serializable) music);
                                    if (aweme3 != null) {
                                        boolValueOf = Boolean.valueOf(aweme3.isAd());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    detailFeedRouterBuildRoute3.withParam("feed_data_is_ad", boolValueOf);
                                    if (aweme3 != null) {
                                        authorUid = aweme3.getAuthorUid();
                                    } else {
                                        authorUid = null;
                                    }
                                    detailFeedRouterBuildRoute3.withParam("feed_data_author_id", authorUid);
                                    if (aweme3 != null) {
                                        aid = aweme3.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    detailFeedRouterBuildRoute3.withParam("id", aid);
                                    detailFeedRouterBuildRoute3.withParam("from_group_id", params.getCurrentAwemeID());
                                    detailFeedRouterBuildRoute3.withParam("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    detailFeedRouterBuildRoute3.open();
                                    XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1341850kui.class);
                                    InterfaceC1341850kui interfaceC1341850kui4 = (InterfaceC1341850kui) xBaseModelCreateXModel4;
                                    interfaceC1341850kui4.setCode(1);
                                    interfaceC1341850kui4.setMsg("");
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel4, null, 2, null);
                                    return;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "invalid param: music id is empty", null, 4, null);
                                return;
                            }
                            break;
                    }
                }
                String currentAwemeID3 = params.getCurrentAwemeID();
                DetailFeedRouter.Companion companion4 = DetailFeedRouter.Companion;
                Activity validTopActivity4 = ActivityStack.getValidTopActivity();
                Intrinsics.checkNotNullExpressionValue(validTopActivity4, "getValidTopActivity(...)");
                DetailFeedRouter detailFeedRouterBuildRoute4 = companion4.buildRoute(validTopActivity4);
                DetailFeedParam detailFeedParam3 = new DetailFeedParam();
                detailFeedParam3.setAid(currentAwemeID3);
                detailFeedParam3.setEnterFrom(params.getEnterFrom());
                HashMap<String, String> logExtra7 = detailFeedParam3.logExtra;
                Intrinsics.checkNotNullExpressionValue(logExtra7, "logExtra");
                logExtra7.put("enter_from", params.getEnterFrom());
                HashMap<String, String> logExtra8 = detailFeedParam3.logExtra;
                Intrinsics.checkNotNullExpressionValue(logExtra8, "logExtra");
                logExtra8.put("shoot_way", params.getEnterFrom());
                Map<String, Object> logExtra9 = params.getLogExtra();
                if (logExtra9 != null) {
                    for (Map.Entry<String, Object> entry2 : logExtra9.entrySet()) {
                        if (Intrinsics.areEqual(entry2.getKey(), "search_params")) {
                            string = FormatExtensionKtKt.toJSONString(entry2.getValue());
                        } else {
                            string = entry2.getValue().toString();
                        }
                        HashMap<String, String> logExtra10 = detailFeedParam3.logExtra;
                        Intrinsics.checkNotNullExpressionValue(logExtra10, "logExtra");
                        logExtra10.put(entry2.getKey(), string);
                    }
                }
                Map<String, Object> logExtra11 = params.getLogExtra();
                if (logExtra11 != null) {
                    obj = logExtra11.get("show_panel_tab");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str2 = (String) obj) != null && str2.length() > 0) {
                    detailFeedParam3.setCommentListTab(Integer.parseInt(str2));
                }
                Map<String, Object> logExtra12 = params.getLogExtra();
                if (logExtra12 != null) {
                    obj2 = logExtra12.get("cid");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof String) && (str = (String) obj2) != null && str.length() > 0) {
                    detailFeedParam3.setCid(str);
                }
                detailFeedRouterBuildRoute4.feedParam(detailFeedParam3);
                detailFeedRouterBuildRoute4.dataExtension(CommonDetailDataExtension.class, arrayList);
                detailFeedRouterBuildRoute4.open();
                XBaseModel xBaseModelCreateXModel5 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1341850kui.class);
                InterfaceC1341850kui interfaceC1341850kui5 = (InterfaceC1341850kui) xBaseModelCreateXModel5;
                interfaceC1341850kui5.setCode(1);
                interfaceC1341850kui5.setMsg("");
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel5, null, 2, null);
            }
        };
    }
}
