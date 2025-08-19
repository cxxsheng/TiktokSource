package com.bytedance.minigame.merge.cpapi.impl.handler.udpsocket;

import X.C1C7C;
import X.C1C7D;
import X.C1C7E;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class OperateUdpSocketSyncApiHandler extends C1C7D {
    private final ApiCallbackData checkAddressAndPort(C1C7C c1c7c) {
        String str = c1c7c.LJ;
        if (str != null && str.length() != 0) {
            if (c1c7c.LIZLLL == null) {
                return AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "port");
            }
            return null;
        }
        return AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "address");
    }

    private final byte[] getMessage(C1C7C c1c7c) {
        String str = c1c7c.LJFF;
        if (str != null && str.length() != 0) {
            String str2 = c1c7c.LJFF;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.message");
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }
        JSONArray jSONArray = c1c7c.LJI;
        if (jSONArray != null) {
            return ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateUdpSocketSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C1C7D
    public ApiCallbackData handleApi(C1C7C paramParser, ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str2 = paramParser.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        if (!Intrinsics.areEqual(paramParser.LIZIZ, "create") && ((str = paramParser.LIZJ) == null || str.length() == 0)) {
            return AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "socketId");
        }
        String str3 = paramParser.LIZIZ;
        switch (str3.hashCode()) {
            case -1352294148:
                if (str3.equals("create")) {
                    C1C7E c1c7e = new C1C7E();
                    c1c7e.LIZ.put("socketId", ((UdpSocketService) getContext().getService(UdpSocketService.class)).create());
                    return buildOkResult(c1c7e.LIZ);
                }
                break;
            case 3023933:
                if (str3.equals("bind")) {
                    C1C7E c1c7e2 = new C1C7E();
                    c1c7e2.LIZ.put("port", Integer.valueOf(((UdpSocketService) getContext().getService(UdpSocketService.class)).bind(str2, paramParser.LIZLLL)));
                    return buildOkResult(c1c7e2.LIZ);
                }
                break;
            case 3526536:
                if (str3.equals("send")) {
                    ApiCallbackData apiCallbackDataCheckAddressAndPort = checkAddressAndPort(paramParser);
                    if (apiCallbackDataCheckAddressAndPort != null) {
                        return apiCallbackDataCheckAddressAndPort;
                    }
                    byte[] message = getMessage(paramParser);
                    if (message == null) {
                        return AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "message");
                    }
                    UdpSocketService udpSocketService = (UdpSocketService) getContext().getService(UdpSocketService.class);
                    String str4 = paramParser.LJ;
                    Intrinsics.checkNotNull(str4);
                    Integer num = paramParser.LIZLLL;
                    Intrinsics.checkNotNull(num);
                    int iIntValue = num.intValue();
                    Boolean bool = paramParser.LJIIIZ;
                    Intrinsics.checkNotNullExpressionValue(bool, "paramParser.setBroadcast");
                    udpSocketService.send(str2, str4, iIntValue, bool.booleanValue(), message, paramParser.LJII, paramParser.LJIIIIZZ);
                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                }
                break;
            case 94756344:
                if (str3.equals("close")) {
                    ((UdpSocketService) getContext().getService(UdpSocketService.class)).close(str2);
                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                }
                break;
            case 951351530:
                if (str3.equals("connect")) {
                    ApiCallbackData apiCallbackDataCheckAddressAndPort2 = checkAddressAndPort(paramParser);
                    if (apiCallbackDataCheckAddressAndPort2 != null) {
                        return apiCallbackDataCheckAddressAndPort2;
                    }
                    UdpSocketService udpSocketService2 = (UdpSocketService) getContext().getService(UdpSocketService.class);
                    String str5 = paramParser.LJ;
                    Intrinsics.checkNotNull(str5);
                    Integer num2 = paramParser.LIZLLL;
                    Intrinsics.checkNotNull(num2);
                    udpSocketService2.connect(str2, str5, num2.intValue());
                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                }
                break;
        }
        return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "operateType");
    }
}
