package com.bytedance.xbridge.cn.gen;

import X.AbstractC1124390fFy;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_imCollectEmoji {
    public static IDLXBridgeMethod create() {
        return new AbstractC1124390fFy() { // from class: X.0fG2
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1124400fFz params = (InterfaceC1124400fFz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String scene = params.getScene();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle start scene=");
                sb.append(scene);
                sb.append(",params=");
                sb.append(params.toJSON());
                IMLog.i(StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(scene, "plantTree") && !Intrinsics.areEqual(scene, "petElf")) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    return;
                }
                List<InterfaceC1124440fG3> emojiList = params.getEmojiList();
                ArrayList arrayList = new ArrayList();
                for (InterfaceC1124440fG3 interfaceC1124440fG3 : emojiList) {
                    String uri = interfaceC1124440fG3.getUri();
                    String url = interfaceC1124440fG3.getUrl();
                    String hashString = interfaceC1124440fG3.getHashString();
                    if (hashString == null) {
                        hashString = "";
                    }
                    arrayList.add(new C1741790vJm("", uri, url, hashString, interfaceC1124440fG3.getHeight().intValue(), interfaceC1124440fG3.getWidth().intValue(), interfaceC1124440fG3.getImageType(), 128));
                }
                EmojiServiceProxy.get().LJIILLIIL();
                C1741480vJH.LIZ.LIZLLL(arrayList, null, new InterfaceC1741830vJq() { // from class: X.0fG1
                    @Override // X.InterfaceC1741830vJq
                    public final void LIZIZ(int i, String str, C1741810vJo result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                    }

                    @Override // X.InterfaceC1741830vJq
                    public final void onError(String toastMsg) {
                        Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("add error, toastMsg=");
                        sb2.append(toastMsg);
                        IMLog.LIZJ(StringBuilderCache.release(sb2));
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    }

                    @Override // X.InterfaceC1741830vJq
                    public final void LIZ(int i, List emojiList2) {
                        Intrinsics.checkNotNullParameter(emojiList2, "emojiList");
                        CompletionBlock<InterfaceC1124380fFx> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1124380fFx.class);
                        ((InterfaceC1124380fFx) xBaseModelCreateXModel).setCode(1);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("imCollectEmoji success , emojiList.size=");
                        sb2.append(emojiList2.size());
                        sb2.append(",createStatusCode=");
                        sb2.append(i);
                        IMLog.i(StringBuilderCache.release(sb2));
                    }

                    @Override // X.InterfaceC1741830vJq
                    public final void LJIILJJIL(int i, int i2) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("add fail, createStatusCode=");
                        sb2.append(i);
                        sb2.append(", errorCode=");
                        sb2.append(i2);
                        IMLog.LIZJ(StringBuilderCache.release(sb2));
                    }
                });
            }
        };
    }
}
