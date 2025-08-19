package com.bytedance.xbridge.cn.gen;

import X.AbstractC1144500fmP;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_getSystemRingerMode {
    public static IDLXBridgeMethod create() {
        return new AbstractC1144500fmP() { // from class: X.0fmO
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                int ringerMode = AudioUtils.getRingerMode(AppContextManager.INSTANCE.getApplicationContext());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ringerMode=");
                sb.append(ringerMode);
                ALog.d("getSystemRingerMode", StringBuilderCache.release(sb));
                InterfaceC1144510fmQ interfaceC1144510fmQ = (InterfaceC1144510fmQ) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1144510fmQ.class));
                interfaceC1144510fmQ.setRingerMode(Integer.valueOf(ringerMode));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1144510fmQ, null, 2, null);
            }
        };
    }
}
