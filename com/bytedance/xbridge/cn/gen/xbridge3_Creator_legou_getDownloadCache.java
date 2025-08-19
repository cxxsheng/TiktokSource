package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadFakeProgressUtil;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab.LegouDownloadOptAB;
import defpackage.f0;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class xbridge3_Creator_legou_getDownloadCache {
    public static IDLXBridgeMethod create() {
        return new f0() { // from class: X.12Oe
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                String string;
                int status;
                Integer numValueOf;
                float fFloatValue;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                DownloadInfo downloadInfoLIZIZ = C12OF.LIZIZ();
                InterfaceC19789912Og interfaceC19789912Og = (InterfaceC19789912Og) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19789912Og.class);
                if (downloadInfoLIZIZ == null || (string = Integer.valueOf(downloadInfoLIZIZ.getId()).toString()) == null) {
                    string = "";
                }
                interfaceC19789912Og.setId(string);
                if (downloadInfoLIZIZ != null) {
                    status = downloadInfoLIZIZ.getStatus();
                } else {
                    status = 0;
                }
                interfaceC19789912Og.setStatus(Integer.valueOf(status));
                if (downloadInfoLIZIZ != null) {
                    numValueOf = Integer.valueOf(downloadInfoLIZIZ.getDownloadProcess());
                } else {
                    numValueOf = null;
                }
                interfaceC19789912Og.setProgress(numValueOf);
                Lazy lazy = DownloadFakeProgressUtil.LIZ;
                Number progress = interfaceC19789912Og.getProgress();
                if (progress != null) {
                    fFloatValue = progress.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                DownloadFakeProgressUtil.LIZLLL(fFloatValue, ((Number) DownloadFakeProgressUtil.LIZ.getValue()).floatValue());
                interfaceC19789912Og.setCurrentBytes(Long.valueOf(DownloadFakeProgressUtil.LIZ(downloadInfoLIZIZ, LegouDownloadOptAB.LIZ())));
                if (downloadInfoLIZIZ != null) {
                    lValueOf = Long.valueOf(downloadInfoLIZIZ.getTotalBytes());
                } else {
                    lValueOf = null;
                }
                interfaceC19789912Og.setTotalBytes(lValueOf);
                interfaceC19789912Og.setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC19789912Og, null, 2, null);
            }
        };
    }
}
