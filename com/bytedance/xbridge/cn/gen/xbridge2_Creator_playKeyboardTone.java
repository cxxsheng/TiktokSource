package com.bytedance.xbridge.cn.gen;

import X.AbstractC1215350hcg;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge2_Creator_playKeyboardTone {
    public static IDLXBridgeMethod create() {
        return new AbstractC1215350hcg() { // from class: X.0hcj
            public final HashMap<String, Integer> d = new HashMap<>();
            public int e = 10000;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int iIntValue;
                InterfaceC1215360hch params = (InterfaceC1215360hch) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String str = C1565570qjY.LIZ;
                String fileName = params.getKeyName();
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                String channelPath = ResLoadUtils.getChannelPath(new File(C1565570qjY.LIZIZ), C1565570qjY.LIZ, "kefu_dailpad_audio_res");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(channelPath);
                sb.append(File.separator);
                sb.append(fileName);
                String strRelease = StringBuilderCache.release(sb);
                Integer num = this.d.get(strRelease);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = this.e + 1;
                    this.e = iIntValue;
                }
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    iXrtcSdkServiceLJ.LJJJJJL(iIntValue, strRelease);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01Zp
                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.emptyMap();
                    }

                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }
                }, null, 2, null);
            }
        };
    }
}
