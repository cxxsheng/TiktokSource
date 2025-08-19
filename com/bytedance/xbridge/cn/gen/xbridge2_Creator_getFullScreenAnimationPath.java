package com.bytedance.xbridge.cn.gen;

import X.AbstractC21301518Hq;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import java.io.File;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class xbridge2_Creator_getFullScreenAnimationPath {
    public static IDLXBridgeMethod create() {
        return new AbstractC21301518Hq() { // from class: X.18Mc
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String absolutePath;
                File[] fileArrListFiles;
                File file;
                InterfaceC21302018Hv params = (InterfaceC21302018Hv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC21302318Hy interfaceC21302318Hy = (InterfaceC21302318Hy) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC21302318Hy.class);
                String name = params.getAnimationName();
                Intrinsics.checkNotNullParameter(name, "name");
                EmojiServiceProxy.get().LJJIL();
                File file2 = new File(C1737240vCR.LIZ.LJIIJ());
                if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null) {
                    int length = fileArrListFiles.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        File file3 = fileArrListFiles[i];
                        if (Intrinsics.areEqual(file3.getName(), name)) {
                            File[] fileArrListFiles2 = new File(file3.getAbsolutePath()).listFiles();
                            if (fileArrListFiles2 == null || (file = (File) ArraysKt___ArraysKt.firstOrNull(fileArrListFiles2)) == null) {
                                break;
                            } else {
                                absolutePath = file.getAbsolutePath();
                            }
                        } else {
                            i++;
                        }
                    }
                    absolutePath = null;
                } else {
                    absolutePath = null;
                }
                interfaceC21302318Hy.setAnimationPath(absolutePath);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC21302318Hy, null, 2, null);
            }
        };
    }
}
