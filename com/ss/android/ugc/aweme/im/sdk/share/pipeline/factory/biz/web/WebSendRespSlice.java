package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.web;

import X.C1847130y3g;
import X.C1847620y4T;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WebSendRespSlice implements SendRespSliceFactory {
    public static volatile WebSendRespSlice LIZ;

    public static WebSendRespSlice LJ() {
        if (LIZ == null) {
            synchronized (WebSendRespSlice.class) {
                if (LIZ == null) {
                    LIZ = new WebSendRespSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C1847620y4T, C1847620y4T> LIZLLL() {
        return new InterfaceC2397151Ily<C1847620y4T, C1847620y4T>() { // from class: X.0yER
            @Override // X.InterfaceC2397151Ily
            public final Observable<C1847620y4T> LIZ(C1847620y4T c1847620y4T, C1847130y3g shareContext) {
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                String str9;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams;
                String str10;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams2;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams3;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams4;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams5;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams6;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams7;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams8;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams9;
                ShareWebContent.GroupBuyTrackParams groupBuyTrackParams10;
                C1847620y4T input = c1847620y4T;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                if (TextUtils.equals("2604", shareContext.LIZJ.getExtras().getString("aweType"))) {
                    boolean z = input.LIZJ;
                    Message message = input.LIZLLL;
                    Intrinsics.checkNotNullParameter(message, "message");
                    HashMap map = new HashMap();
                    map.put("platform", "chat");
                    map.put("share_mode", "normal_share");
                    if (!z) {
                        map.put("to_user_id", String.valueOf(C1754620veT.LJ(message.getConversationId())));
                    }
                    map.put("conversation_id", message.getConversationId());
                    if (message.getContentObj() instanceof ShareWebContent) {
                        Object contentObj = message.getContentObj();
                        Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent");
                        ShareWebContent shareWebContent = (ShareWebContent) contentObj;
                        ShareWebContent.ImExtra imExtra = shareWebContent.getImExtra();
                        String str11 = "";
                        if (imExtra == null || (groupBuyTrackParams10 = imExtra.groupBuyTrackParams) == null || (str = groupBuyTrackParams10.poiId) == null) {
                            str = "";
                        }
                        if (!TextUtils.isEmpty(str)) {
                            map.put("poi_id", str);
                        }
                        ShareWebContent.ImExtra imExtra2 = shareWebContent.getImExtra();
                        if (imExtra2 == null || (groupBuyTrackParams9 = imExtra2.groupBuyTrackParams) == null || (str2 = groupBuyTrackParams9.productId) == null) {
                            str2 = "";
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            map.put("product_id", str2);
                        }
                        ShareWebContent.ImExtra imExtra3 = shareWebContent.getImExtra();
                        if (imExtra3 == null || (groupBuyTrackParams8 = imExtra3.groupBuyTrackParams) == null || (str3 = groupBuyTrackParams8.poiBackendType) == null) {
                            str3 = "";
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            map.put("poi_backend_type", str3);
                        }
                        ShareWebContent.ImExtra imExtra4 = shareWebContent.getImExtra();
                        if (imExtra4 == null || (groupBuyTrackParams7 = imExtra4.groupBuyTrackParams) == null || (str4 = groupBuyTrackParams7.poiDeviceSamecity) == null) {
                            str4 = "";
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            map.put("poi_device_samecity", str4);
                        }
                        ShareWebContent.ImExtra imExtra5 = shareWebContent.getImExtra();
                        if (imExtra5 == null || (groupBuyTrackParams6 = imExtra5.groupBuyTrackParams) == null || (str5 = groupBuyTrackParams6.productType) == null) {
                            str5 = "";
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            map.put("product_type", str5);
                        }
                        ShareWebContent.ImExtra imExtra6 = shareWebContent.getImExtra();
                        if (imExtra6 == null || (groupBuyTrackParams5 = imExtra6.groupBuyTrackParams) == null || (str6 = groupBuyTrackParams5.productBizLine) == null) {
                            str6 = "";
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            map.put("product_bizline", str6);
                        }
                        ShareWebContent.ImExtra imExtra7 = shareWebContent.getImExtra();
                        if (imExtra7 == null || (groupBuyTrackParams4 = imExtra7.groupBuyTrackParams) == null || (str7 = groupBuyTrackParams4.lifeShareExt) == null) {
                            str7 = "";
                        }
                        if (!TextUtils.isEmpty(str7)) {
                            map.put("life_share_ext", str7);
                        }
                        ShareWebContent.ImExtra imExtra8 = shareWebContent.getImExtra();
                        if (imExtra8 == null || (groupBuyTrackParams3 = imExtra8.groupBuyTrackParams) == null || (str8 = groupBuyTrackParams3.enterFrom) == null) {
                            str8 = "";
                        }
                        if (!TextUtils.isEmpty(str8)) {
                            map.put("enter_from", str8);
                        }
                        ShareWebContent.ImExtra imExtra9 = shareWebContent.getImExtra();
                        if (imExtra9 == null || (groupBuyTrackParams2 = imExtra9.groupBuyTrackParams) == null || (str9 = groupBuyTrackParams2.enterMethod) == null) {
                            str9 = "";
                        }
                        if (!TextUtils.isEmpty(str9)) {
                            map.put("enter_method", str9);
                        }
                        ShareWebContent.ImExtra imExtra10 = shareWebContent.getImExtra();
                        if (imExtra10 != null && (groupBuyTrackParams = imExtra10.groupBuyTrackParams) != null && (str10 = groupBuyTrackParams.orderId) != null) {
                            str11 = str10;
                        }
                        if (!TextUtils.isEmpty(str11)) {
                            map.put("order_id", str11);
                        }
                    }
                    C1866710yZG.LJFF("share_poi_goods", map);
                }
                Observable<C1847620y4T> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "web");
    }
}
