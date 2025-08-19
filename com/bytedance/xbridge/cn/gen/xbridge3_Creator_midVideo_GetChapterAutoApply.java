package com.bytedance.xbridge.cn.gen;

import X.C0KGN;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.chapter.experiment.ChapterAIAutoApplyEnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class xbridge3_Creator_midVideo_GetChapterAutoApply {
    public static IDLXBridgeMethod create() {
        return new C0KGN() { // from class: X.19UC
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                int iValueOf;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KGO.class);
                C0KGO c0kgo = (C0KGO) xBaseModelCreateXModel;
                int iLIZ = -1;
                if (ChapterAIAutoApplyEnable.LIZ()) {
                    C19UD.LIZ.getClass();
                    if (ChapterAIAutoApplyEnable.LIZ()) {
                        iLIZ = C855730Xaq.LIZJ.LIZ(-1, "chapter_auto_apply");
                    }
                    iValueOf = Integer.valueOf(iLIZ);
                } else {
                    iValueOf = -1;
                }
                c0kgo.setChapterAutoApply(iValueOf);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "");
                callback.onFailure(1, "", null);
            }
        };
    }
}
