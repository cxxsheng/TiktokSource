package com.bytedance.xbridge.cn.gen;

import X.AbstractC1061710dcs;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.jsb.IntAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class xbridge3_Creator_comment_openStickerPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC1061710dcs() { // from class: X.0dZr
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objFromJson;
                Object objCreateFailure;
                InterfaceC1061800dd1 params = (InterfaceC1061800dd1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null) {
                    Map<String, Object> stickerModel = params.getStickerModel();
                    if (stickerModel != null) {
                        try {
                            GsonBuilder gsonBuilder = new GsonBuilder();
                            gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                            objFromJson = gsonBuilder.create().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(stickerModel)), Emoji.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.com4.st.CommentOpenStickerPanelMethodIDL", "h", "java/lang/Exception", ProfileManager.VERSION);
                            Emoji.class.toString();
                            e.getMessage();
                        }
                    } else {
                        objFromJson = null;
                    }
                    Emoji emoji = (Emoji) objFromJson;
                    if (emoji != null) {
                        String idStr = emoji.getIdStr();
                        if (idStr != null && idStr.length() != 0) {
                            try {
                                String idStr2 = emoji.getIdStr();
                                if (idStr2 == null) {
                                    idStr2 = "";
                                }
                                long j = Long.parseLong(idStr2);
                                if (j > 0) {
                                    emoji.setId(j);
                                }
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.jsb.com4.st.CommentOpenStickerPanelMethodIDL", "h", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1869exceptionOrNullimpl(objCreateFailure);
                        }
                        String referString = params.getReferString();
                        EmojiDetailParams.Builder builder = new EmojiDetailParams.Builder();
                        builder.context(ownerActivity);
                        builder.emoji(emoji);
                        builder.callerType(1);
                        builder.LIZ.LJIIL = referString;
                        builder.enterMethod("single_click");
                        builder.LIZ(EmojiDetailParams.Scene.COMMENT);
                        builder.LIZ.LJIIJ = "video_comment";
                        EmojiServiceProxy.get().showEmojiDetailDialog(builder.build());
                    }
                }
            }
        };
    }
}
