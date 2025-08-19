package com.bytedance.xbridge.cn.gen;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.model.SendEmojiRequest;
import defpackage.m1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class xbridge3_Creator_sendImEmoji {
    public static final xbridge3_Creator_sendImEmoji INSTANCE = new xbridge3_Creator_sendImEmoji();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new m1() { // from class: X.1DdF
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC2264351DdG params = (InterfaceC2264351DdG) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    SendEmojiRequest sendEmojiRequest = new SendEmojiRequest(SendEmojiRequest.SceneType.DOUYIN);
                    sendEmojiRequest.LIZJ = params.getToUserId();
                    sendEmojiRequest.LIZLLL = params.getCShortId();
                    sendEmojiRequest.LIZIZ = params.getConversationType().intValue();
                    Emoji emoji = new Emoji();
                    emoji.setId(Long.parseLong(params.getId()));
                    emoji.setDisplayName(params.getDisplayName());
                    emoji.setWidth(params.getWidth().intValue());
                    emoji.setHeight(params.getHeight().intValue());
                    emoji.setStaticType(params.getStaticType());
                    emoji.setAnimateType(params.getAnimateType());
                    UrlModel urlModel = new UrlModel();
                    urlModel.setWidth(Integer.valueOf(params.getStaticUrl().getWidth().intValue()));
                    urlModel.setHeight(Integer.valueOf(params.getStaticUrl().getHeight().intValue()));
                    urlModel.setUri(params.getStaticUrl().getUri());
                    urlModel.setUrlList(params.getStaticUrl().getUrlList());
                    emoji.setStaticUrl(urlModel);
                    UrlModel urlModel2 = new UrlModel();
                    urlModel2.setWidth(Integer.valueOf(params.getAnimateUrl().getWidth().intValue()));
                    urlModel2.setHeight(Integer.valueOf(params.getAnimateUrl().getHeight().intValue()));
                    urlModel2.setUri(params.getAnimateUrl().getUri());
                    urlModel2.setUrlList(params.getAnimateUrl().getUrlList());
                    emoji.setAnimateUrl(urlModel2);
                    emoji.setStickerType(params.getStickerType().intValue());
                    sendEmojiRequest.LJ = emoji;
                    IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getMessageService().LIZJ(sendEmojiRequest, new ALambdaS920S0100000_36(callback, (CompletionBlock<InterfaceC1496760owZ>) 133));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.sen51", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
