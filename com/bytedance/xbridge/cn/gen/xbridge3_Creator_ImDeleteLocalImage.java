package com.bytedance.xbridge.cn.gen;

import X.C0KHL;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_ImDeleteLocalImage {
    public static final xbridge3_Creator_ImDeleteLocalImage INSTANCE = new xbridge3_Creator_ImDeleteLocalImage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C0KHL() { // from class: X.0KHM
            public final String d;

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                sb.append("/im/download/");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("facial/");
                this.d = StringBuilderCache.release(sb2);
            }

            public final void LIZ(CompletionBlock completionBlock, String str) {
                File file = new File(str);
                if (IMFacialManager.LIZJ() && StringsKt__StringsJVMKt.startsWith$default(str, this.d, false, 2, null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "../", false, 2, (Object) null)) {
                    if (!file.exists()) {
                        IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "path not exists");
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -2, "path not exists", null, 4, null);
                        return;
                    }
                    if (!file.isFile()) {
                        IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "path is not a file");
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, "path is not a file", null, 4, null);
                        return;
                    }
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delete success: ");
                        sb.append(file.getAbsolutePath());
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(C0KHN.class), null, 2, null);
                        return;
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_MANGGUO_CARD;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delete filed: ");
                    sb2.append(file.getAbsolutePath());
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -4, "path is not a file", null, 4, null);
                }
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KHK params = (C0KHK) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "DeleteLocalImageMethod", null);
                try {
                    Iterator<T> it = params.getData().iterator();
                    while (it.hasNext()) {
                        LIZ(callback, ((C0KHJ) it.next()).getDecryptImageUrl());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.del10", "h", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
                    String stackTraceString = Log.getStackTraceString(e);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    IMLog2.LIZJ(iMModuleTag, stackTraceString);
                    String stackTraceString2 = Log.getStackTraceString(e);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString2, "getStackTraceString(...)");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, stackTraceString2, null, 4, null);
                }
            }
        };
    }
}
