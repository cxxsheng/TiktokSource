package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497820oyH;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.expirement.IsEnableToUpdateAwemeFeDataExp;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class xbridge3_Creator_updateAwemeFeData {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497820oyH() { // from class: X.0teb
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FeedEventCardInfo feedEventCardInfo;
                FeedEventCardClientData feedEventCardClientData;
                String str;
                String str2;
                InterfaceC1497840oyJ params = (InterfaceC1497840oyJ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!((Boolean) IsEnableToUpdateAwemeFeDataExp.LIZ.getValue()).booleanValue()) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497830oyI.class);
                    ((InterfaceC1497830oyI) xBaseModelCreateXModel).setUpdateSuccess(0);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                String awemeId = params.getAwemeId();
                String feData = params.getFeData();
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI == null) {
                    return;
                }
                Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(awemeId);
                if (awemeById != null && (feedEventCardInfo = awemeById.feedEventCardInfo) != null && feedEventCardInfo.feData != null) {
                    Aweme aweme = new Aweme();
                    aweme.setAwemeType(awemeById.getAwemeType());
                    aweme.setAid(awemeById.getAid());
                    FeedEventCardInfo feedEventCardInfo2 = new FeedEventCardInfo();
                    FeedEventCardInfo feedEventCardInfo3 = awemeById.feedEventCardInfo;
                    if (feedEventCardInfo3 != null) {
                        feedEventCardClientData = feedEventCardInfo3.clientData;
                    } else {
                        feedEventCardClientData = null;
                    }
                    feedEventCardInfo2.clientData = feedEventCardClientData;
                    if (feedEventCardInfo3 != null) {
                        str = feedEventCardInfo3.schema;
                    } else {
                        str = null;
                    }
                    feedEventCardInfo2.schema = str;
                    feedEventCardInfo2.feData = feData;
                    if (feedEventCardInfo3 != null) {
                        str2 = feedEventCardInfo3.extra;
                    } else {
                        str2 = null;
                    }
                    feedEventCardInfo2.extra = str2;
                    aweme.feedEventCardInfo = feedEventCardInfo2;
                    iAwemeServiceLJIJI.LLIIIZ(aweme);
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497830oyI.class);
                    ((InterfaceC1497830oyI) xBaseModelCreateXModel2).setUpdateSuccess(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    return;
                }
                XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497830oyI.class);
                ((InterfaceC1497830oyI) xBaseModelCreateXModel3).setUpdateSuccess(0);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
            }
        };
    }
}
