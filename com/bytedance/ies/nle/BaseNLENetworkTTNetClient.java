package com.bytedance.ies.nle;

import android.accounts.NetworkErrorException;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEHTTPClientDelegateWrapper;
import com.bytedance.ies.nle.editor_jni.MsgExtParam;
import com.bytedance.ies.nle.editor_jni.NLEHttpClientCallbackAction;
import com.bytedance.ies.nle.editor_jni.NLEHttpClientCallbackDelegate;
import com.bytedance.ies.nle.editor_jni.NLEHttpType;
import com.bytedance.ies.nle.editor_jni.SWIGTYPE_p_void;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.gamora.editor.nle.NLENetworkTTNetClient;
import com.ss.android.ugc.gamora.editor.nle.http.NLERequestApi;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes35.dex */
public abstract class BaseNLENetworkTTNetClient extends INLEHTTPClientDelegateWrapper {
    public abstract void LIZIZ(Function0<Unit> function0);

    /* JADX WARN: Type inference failed for: r4v3, types: [X.12hF] */
    public final void LIZ(String str, final NLEHttpType nLEHttpType, final long j, HashMap<String, String> map, byte[] bArr, String str2, final SWIGTYPE_p_void sWIGTYPE_p_void, final NLEHttpClientCallbackDelegate nLEHttpClientCallbackDelegate) throws NetworkErrorException, IOException {
        Pair pair;
        SsResponse<TypedInput> ssResponseExecute;
        InputStream inputStreamIn;
        RequestBody requestBodyCreate;
        SsResponse<TypedInput> ssResponseExecute2;
        InputStream inputStreamIn2;
        if (str != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!TextUtils.isEmpty(str)) {
                try {
                    Uri uri = Uri.parse(str);
                    StringBuilder sb = new StringBuilder();
                    String scheme = uri.getScheme();
                    String host = uri.getHost();
                    int port = uri.getPort();
                    if (host != null) {
                        if (scheme != null) {
                            sb.append(scheme);
                            sb.append("://");
                        }
                        sb.append(host);
                        if (port > 0) {
                            sb.append(':');
                            sb.append(port);
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
                    String encodedPath = uri.getEncodedPath();
                    String encodedQuery = uri.getEncodedQuery();
                    if (encodedQuery == null) {
                        pair = new Pair(string, encodedPath);
                    } else {
                        Object[] array = StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0]);
                        if (array != null) {
                            String[] strArr = (String[]) array;
                            int length = strArr.length;
                            int i = 0;
                            while (i < length) {
                                String str3 = strArr[i];
                                i++;
                                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, '=', 0, false, 6, (Object) null);
                                if (iIndexOf$default >= 0) {
                                    String strSubstring = str3.substring(0, iIndexOf$default);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(\n                …SET\n                    )");
                                    String strSubstring2 = str3.substring(iIndexOf$default + 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                                    String strDecode2 = URLDecoder.decode(strSubstring2, "UTF-8");
                                    Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(\n                …                        )");
                                    linkedHashMap.put(strDecode, strDecode2);
                                } else {
                                    String strDecode3 = URLDecoder.decode(str3, "UTF-8");
                                    Intrinsics.checkNotNullExpressionValue(strDecode3, "decode(\n                …SET\n                    )");
                                    linkedHashMap.put(strDecode3, "");
                                }
                            }
                            pair = new Pair(string, encodedPath);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                    }
                    String baseUrl = (String) pair.first;
                    ?? r4 = new Object() { // from class: X.12hF
                        public final void LIZIZ(byte[] bArr2) {
                            long length2;
                            MsgExtParam msgExtParam = new MsgExtParam();
                            msgExtParam.setEHttpType(nLEHttpType);
                            msgExtParam.setUiReqId(j);
                            NLEHttpClientCallbackDelegate nLEHttpClientCallbackDelegate2 = nLEHttpClientCallbackDelegate;
                            if (nLEHttpClientCallbackDelegate2 != null) {
                                SWIGTYPE_p_void sWIGTYPE_p_void2 = sWIGTYPE_p_void;
                                NLEHttpClientCallbackAction nLEHttpClientCallbackAction = NLEHttpClientCallbackAction.SUCCESS;
                                if (bArr2 == null) {
                                    length2 = 0;
                                } else {
                                    length2 = bArr2.length;
                                }
                                nLEHttpClientCallbackDelegate2.onCallback(sWIGTYPE_p_void2, nLEHttpClientCallbackAction, bArr2, length2, msgExtParam);
                            }
                        }

                        public final void LIZ(int i2, Throwable th) {
                            String message;
                            MsgExtParam msgExtParam = new MsgExtParam();
                            NLEHttpType nLEHttpType2 = nLEHttpType;
                            if (nLEHttpType2 == null) {
                                nLEHttpType2 = NLEHttpType.HTTP_GET;
                            }
                            msgExtParam.setEHttpType(nLEHttpType2);
                            msgExtParam.setUiReqId(j);
                            msgExtParam.setErrorCode(i2);
                            if (th == null || (message = th.getMessage()) == null) {
                                message = "Network Failed";
                            }
                            msgExtParam.setErrorMsg(message);
                            NLEHttpClientCallbackDelegate nLEHttpClientCallbackDelegate2 = nLEHttpClientCallbackDelegate;
                            if (nLEHttpClientCallbackDelegate2 != null) {
                                nLEHttpClientCallbackDelegate2.onCallback(sWIGTYPE_p_void, NLEHttpClientCallbackAction.FAIL, null, 0L, msgExtParam);
                            }
                        }
                    };
                    byte[] bytes = null;
                    int iCode = -1001;
                    if (nLEHttpType == NLEHttpType.HTTP_POST) {
                        if (str2 != null && bArr != null) {
                            requestBodyCreate = RequestBody.create(MediaType.parse(str2), bArr);
                        } else {
                            requestBodyCreate = null;
                        }
                        Intrinsics.checkNotNullExpressionValue(baseUrl, "baseUrl");
                        NLENetworkTTNetClient nLENetworkTTNetClient = (NLENetworkTTNetClient) this;
                        NLERequestApi nLERequestApi = nLENetworkTTNetClient.LIZ.get(baseUrl);
                        if (nLERequestApi == null) {
                            nLERequestApi = (NLERequestApi) RetrofitUtils.createSsService(baseUrl, NLERequestApi.class);
                            nLENetworkTTNetClient.LIZ.put(baseUrl, nLERequestApi);
                            Intrinsics.checkNotNull(nLERequestApi);
                        }
                        Call<TypedInput> callPostBody = nLERequestApi.postBody(UserPublishActiveness.INVALID_VALUE, str, requestBodyCreate, map);
                        if (callPostBody != null && (ssResponseExecute2 = callPostBody.execute()) != null) {
                            if (ssResponseExecute2.isSuccessful()) {
                                TypedInput typedInputBody = ssResponseExecute2.body();
                                if (typedInputBody != null && (inputStreamIn2 = typedInputBody.in()) != null) {
                                    bytes = ByteStreamsKt.readBytes(inputStreamIn2);
                                }
                                TypedInput typedInputBody2 = ssResponseExecute2.body();
                                if (typedInputBody2 != null) {
                                    typedInputBody2.length();
                                }
                                r4.LIZIZ(bytes);
                                return;
                            }
                            iCode = ssResponseExecute2.code();
                        }
                        r4.LIZ(iCode, null);
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(baseUrl, "baseUrl");
                    boolean z = !StringsKt__StringsKt.contains$default((CharSequence) baseUrl, (CharSequence) "cdn", false, 2, (Object) null);
                    NLENetworkTTNetClient nLENetworkTTNetClient2 = (NLENetworkTTNetClient) this;
                    NLERequestApi nLERequestApi2 = nLENetworkTTNetClient2.LIZ.get(baseUrl);
                    if (nLERequestApi2 == null) {
                        nLERequestApi2 = (NLERequestApi) RetrofitUtils.createSsService(baseUrl, NLERequestApi.class);
                        nLENetworkTTNetClient2.LIZ.put(baseUrl, nLERequestApi2);
                        Intrinsics.checkNotNull(nLERequestApi2);
                    }
                    Call<TypedInput> callDoGet = nLERequestApi2.doGet(z, UserPublishActiveness.INVALID_VALUE, str, linkedHashMap, map);
                    if (callDoGet != null && (ssResponseExecute = callDoGet.execute()) != null) {
                        if (ssResponseExecute.isSuccessful()) {
                            TypedInput typedInputBody3 = ssResponseExecute.body();
                            if (typedInputBody3 != null && (inputStreamIn = typedInputBody3.in()) != null) {
                                bytes = ByteStreamsKt.readBytes(inputStreamIn);
                            }
                            TypedInput typedInputBody4 = ssResponseExecute.body();
                            if (typedInputBody4 != null) {
                                typedInputBody4.length();
                            }
                            r4.LIZIZ(bytes);
                            return;
                        }
                        iCode = ssResponseExecute.code();
                    }
                    r4.LIZ(iCode, null);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.nl.uti.url2", "paur", "java/lang/Exception", ProfileManager.VERSION);
                    throw new IOException("parseUrl url is fail !!!");
                }
            }
            throw new IOException("parseUrl url is null !!!");
        }
        throw new NetworkErrorException("url or item is null");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEHTTPClientDelegateWrapper
    public final boolean requestNet(final String str, final NLEHttpType nLEHttpType, final long j, final HashMap<String, String> map, HashMap<String, String> map2, final String str2, final byte[] bArr, final SWIGTYPE_p_void sWIGTYPE_p_void, final NLEHttpClientCallbackDelegate nLEHttpClientCallbackDelegate) {
        LIZIZ(new Function0<Unit>() { // from class: com.bytedance.ies.nle.BaseNLENetworkTTNetClient.requestNet.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                try {
                    BaseNLENetworkTTNetClient.this.LIZ(str, nLEHttpType, j, map, bArr, str2, sWIGTYPE_p_void, nLEHttpClientCallbackDelegate);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.nl.BaseNLENetworkTTNetClient$requestNet$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    MsgExtParam msgExtParam = new MsgExtParam();
                    NLEHttpType nLEHttpType2 = nLEHttpType;
                    if (nLEHttpType2 == null) {
                        nLEHttpType2 = NLEHttpType.HTTP_GET;
                    }
                    msgExtParam.setEHttpType(nLEHttpType2);
                    msgExtParam.setUiReqId(j);
                    msgExtParam.setErrorCode(-1);
                    byte[] bytes = Intrinsics.stringPlus("Network Failed: ", e.getMessage()).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    NLEHttpClientCallbackDelegate nLEHttpClientCallbackDelegate2 = nLEHttpClientCallbackDelegate;
                    if (nLEHttpClientCallbackDelegate2 != null) {
                        nLEHttpClientCallbackDelegate2.onCallback(sWIGTYPE_p_void, NLEHttpClientCallbackAction.FAIL, bytes, bytes.length, msgExtParam);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        return true;
    }
}
