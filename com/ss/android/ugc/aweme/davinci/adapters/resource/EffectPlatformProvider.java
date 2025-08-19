package com.ss.android.ugc.aweme.davinci.adapters.resource;

import X.C12NN;
import X.C717220Ry1;
import X.C723210SIi;
import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.effectmanager.knadapt.InputStreamByteRead;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.network.RequestType;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.EmptyByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EffectPlatformProvider {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final ArrayList<String> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final EffectConfig.Builder LIZ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        EffectConfig.Builder builder = new EffectConfig.Builder();
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        builder.deviceType(MODEL);
        builder.jsonConverter(new IJsonConverter(new IAndroidJsonConverter() { // from class: X.1FgW
            public final Gson LIZ = new Gson();

            @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
            public final <T> String convertObjToJson(T t2) {
                return GsonProtectorUtils.toJson(this.LIZ, t2);
            }

            @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
            public final <T> T convertJsonToObj(String json, Class<T> cls) {
                Intrinsics.checkNotNullParameter(json, "json");
                Intrinsics.checkNotNullParameter(cls, "cls");
                return (T) GsonProtectorUtils.fromJson(this.LIZ, json, (Class) cls);
            }

            @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
            public final <T> T convertJsonToObj(ByteReadStream stream, Class<T> cls) {
                Intrinsics.checkNotNullParameter(stream, "stream");
                Intrinsics.checkNotNullParameter(cls, "cls");
                return (T) GsonProtectorUtils.fromJson(this.LIZ, (Reader) new InputStreamReader(new C2317361FgZ(stream)), (Class) cls);
            }
        }));
        String effectVersion = TEEffectUtils.getEffectVersion();
        Intrinsics.checkNotNullExpressionValue(effectVersion, "getEffectVersion(...)");
        builder.sdkVersion(effectVersion);
        builder.deviceId("0");
        builder.channel("online");
        builder.appContext(this.LIZIZ.getValue());
        Context context = (Context) this.LIZIZ.getValue();
        if (context != null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
        }
        builder.effectDir(new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "effect").getAbsolutePath());
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        final C12NN c12nn = C723210SIi.LIZ().LIZ().LIZLLL;
        builder.effectNetWorker(new INetworkClient(c12nn) { // from class: X.12NO
            public final C12NN LIZ;

            {
                this.LIZ = c12nn;
            }

            @Override // com.ss.ugc.effectplatform.bridge.network.INetworkClient
            public final NetResponse fetchFromNetwork(NetRequest netRequest) throws NetworkErrorException {
                RequestType requestType;
                C12NM c12nmLIZ;
                InputStream inputStream;
                Intrinsics.checkNotNullParameter(netRequest, "netRequest");
                if (netRequest.getMethod() == HTTPMethod.POST) {
                    requestType = RequestType.POST;
                } else {
                    requestType = RequestType.GET;
                }
                C12NK c12nk = new C12NK(netRequest.getUrl());
                Intrinsics.checkNotNullParameter(requestType, "<set-?>");
                c12nk.LIZIZ = requestType;
                Map<String, String> headers = netRequest.getHeaders();
                if (headers != null && !headers.isEmpty()) {
                    HashMap<String, String> map = c12nk.LJ;
                    Map<String, String> headers2 = netRequest.getHeaders();
                    Intrinsics.checkNotNull(headers2);
                    map.putAll(headers2);
                }
                Map<String, Object> bodyParams = netRequest.getBodyParams();
                if (bodyParams != null && !bodyParams.isEmpty()) {
                    HashMap<String, Object> map2 = new HashMap<>();
                    map2.putAll(map2);
                    c12nk.LIZJ = map2;
                }
                NetResponse netResponse = new NetResponse(0, new EmptyByteReadStream(), 0L, null);
                C12NN c12nn2 = this.LIZ;
                if (c12nn2 != null && (c12nmLIZ = c12nn2.LIZ(c12nk)) != null) {
                    int i = c12nmLIZ.LIZJ;
                    if (i == 200 && (inputStream = c12nmLIZ.LIZ) != null) {
                        netResponse.LIZ = i;
                        netResponse.LIZJ = c12nmLIZ.LIZIZ;
                        Intrinsics.checkNotNull(inputStream);
                        netResponse.LIZIZ = new InputStreamByteRead(inputStream);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("status code = ");
                        sb.append(c12nmLIZ.LIZJ);
                        throw new NetworkErrorException(StringBuilderCache.release(sb));
                    }
                }
                return netResponse;
            }
        });
        builder.hosts("https://effect.snssdk.com");
        builder.region("CN");
        builder.retryCount(1);
        builder.platform("android");
        return builder;
    }

    public final EffectPlatform LIZIZ(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (this.LIZJ.contains(panel)) {
            return (EffectPlatform) this.LJ.getValue();
        }
        return (EffectPlatform) this.LIZLLL.getValue();
    }

    public EffectPlatformProvider(C717220Ry1 resourceConfig) {
        Intrinsics.checkNotNullParameter(resourceConfig, "resourceConfig");
        this.LIZ = "609bd440a0fc11eba70087ddecefe0f9";
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(20));
        ArrayList<String> arrayList = new ArrayList<>();
        String str = resourceConfig.LIZLLL;
        if (str != null && str.length() != 0) {
            String str2 = resourceConfig.LIZLLL;
            Intrinsics.checkNotNull(str2);
            arrayList.add(str2);
        }
        this.LIZJ = arrayList;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 201));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(resourceConfig, this, 30));
    }
}
