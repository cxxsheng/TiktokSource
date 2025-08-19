package com.ss.android.ugc.aweme.campaign_impl.bridges;

import X.C0KIV;
import X.C20710515uG;
import Y.AConsumerS99S0100000_12;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS110S1300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class CampaignUploadImageMethod extends XCoreBridgeMethod implements StatefulMethod {
    public static final /* synthetic */ int c = 0;
    public final XBridgeMethod.Access a = XBridgeMethod.Access.PRIVATE;
    public final String b = "campaign.uploadImageX";

    public interface IPostImageApi {
        @FormUrlEncoded
        @POST
        Observable<UploadImageResponse> post(@Url String str, @FieldMap Map<String, Object> map);
    }

    public static final class UploadImageResponse extends BaseResponse {

        @SerializedName("data")
        public final C0KIV a;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UploadImageResponse) && Intrinsics.areEqual(this.a, ((UploadImageResponse) obj).a);
        }

        public final int hashCode() {
            C0KIV c0kiv = this.a;
            if (c0kiv == null) {
                return 0;
            }
            return c0kiv.hashCode();
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadImageResponse(dataInfo=");
            sb.append(this.a);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final C0KIV LJJLIIIJLJLI() {
            return this.a;
        }

        public UploadImageResponse() {
            this(null);
        }

        public UploadImageResponse(C0KIV c0kiv) {
            this.a = c0kiv;
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    public static void LIZIZ(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("detail_error", str);
        jSONObject.put("result", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("campaign_imagex_upload_jsb", jSONObject, "com.ss.android.ugc.aweme.campaign_impl.bridges.CampaignUploadImageMethod", "com.ss.android.ugc.aweme.campaign_impl.bridges.CampaignUploadImageMethod", "monitor", "(Ljava/lang/String;I)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.util.LinkedHashMap] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(xReadableMap, "xReadableMap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(xBridgePlatformType, "xBridgePlatformType");
        C20710515uG.LIZ(this.b);
        BDImageXUploader bDImageXUploader = null;
        mutableMap = 0;
        T mutableMap = 0;
        try {
            BDImageXUploader bDImageXUploader2 = new BDImageXUploader();
            try {
                String string = xReadableMap.getString("imageData");
                byte[][] bArr = new byte[1][];
                XReadableMap map2 = xReadableMap.getMap("authConf");
                String string2 = xReadableMap.getString("reportUrl");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                XReadableMap map3 = xReadableMap.getMap("reportData");
                if (map3 != null && (map = map3.toMap()) != null) {
                    mutableMap = MapsKt__MapsKt.toMutableMap(map);
                }
                objectRef.element = mutableMap;
                if (mutableMap == 0) {
                    objectRef.element = new LinkedHashMap();
                }
                if (map2 != null && !TextUtils.isEmpty(string)) {
                    bArr[0] = Base64.decode(string, 0);
                    LIZJ(bDImageXUploader2, map2, bArr, new ALambdaS110S1300000_12(this, (CampaignUploadImageMethod) string2, (String) objectRef, (Ref.ObjectRef<Map<String, Object>>) callback, (XBridgeMethod.Callback) 0));
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("errorCode", -1);
                onFailure(callback, -3, "authConf or imageData is null", linkedHashMap);
                CampaignLogger.INSTANCE.e("campaign.uploadImageX", "authConf or imageData is null");
                LIZIZ(-3, "invalidate param");
            } catch (Exception e) {
                e = e;
                bDImageXUploader = bDImageXUploader2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.cam20", "h", "java/lang/Exception", ProfileManager.VERSION);
                if (bDImageXUploader != null) {
                    bDImageXUploader.close();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unExcepted error ");
                sb.append(e.getMessage());
                String strRelease = StringBuilderCache.release(sb);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("errorCode", -3);
                onFailure(callback, 0, strRelease, linkedHashMap2);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("upLoadImage error , ");
                sb2.append(e.getMessage());
                campaignLogger.i("campaign.uploadImageX", StringBuilderCache.release(sb2));
                LIZIZ(-3, "");
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static void LIZJ(final BDImageXUploader bDImageXUploader, XReadableMap xReadableMap, byte[][] bArr, final Function2 function2) {
        bDImageXUploader.setTopAccessKey(xReadableMap.getString("accessKey"));
        bDImageXUploader.setTopSecretKey(xReadableMap.getString("secretKey"));
        bDImageXUploader.setTopSessionToken(xReadableMap.getString("sessionToken"));
        bDImageXUploader.setServiceID(xReadableMap.getString("serviceId"));
        bDImageXUploader.setUploadDomain("imagex.bytedanceapi.com");
        bDImageXUploader.setFileData(1, bArr);
        bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.0KlI
            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final int imageXUploadCheckNetState(int i, int i2) {
                return 0;
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onLog(int i, int i2, String info) {
                Intrinsics.checkNotNullParameter(info, "info");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append(' ');
                sb.append(i2);
                sb.append(' ');
                sb.append(info);
                campaignLogger.d("campaign.uploadImageX", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                if (i != 0) {
                    String string = null;
                    if (i != 6) {
                        if (i == 7) {
                            Function2<Boolean, Object, Unit> function22 = function2;
                            Boolean bool = Boolean.FALSE;
                            if (bDImageXInfo != null) {
                                string = Long.valueOf(bDImageXInfo.mErrorCode).toString();
                            }
                            function22.invoke(bool, string);
                            return;
                        }
                        return;
                    }
                    Function2<Boolean, Object, Unit> function23 = function2;
                    Boolean bool2 = Boolean.TRUE;
                    if (bDImageXInfo != null) {
                        string = bDImageXInfo.mImageTosKey;
                    }
                    function23.invoke(bool2, string);
                    return;
                }
                BDImageXUploader bDImageXUploader2 = bDImageXUploader;
                if (bDImageXUploader2 == null) {
                    return;
                }
                bDImageXUploader2.close();
            }
        });
        bDImageXUploader.start();
    }

    public final void LIZ(final String str, final Map<String, ? extends Object> map, final XBridgeMethod.Callback callback, final Object obj, final boolean z) {
        Function3<Boolean, Integer, String, Unit> function3 = new Function3<Boolean, Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.campaign_impl.bridges.CampaignUploadImageMethod$handlePostImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, String str2) {
                Boolean bool2 = bool;
                Integer num2 = num;
                String str3 = str2;
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("postImageUri ");
                sb.append(bool2);
                sb.append(" , ");
                sb.append(num2);
                sb.append(" , ");
                sb.append(str3);
                campaignLogger.i("campaign.uploadImageX", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                    CampaignUploadImageMethod campaignUploadImageMethod = this.this$0;
                    XBridgeMethod.Callback callback2 = callback;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object obj2 = obj;
                    if (obj2 != null) {
                        linkedHashMap.put("errorCode", 0);
                        linkedHashMap.put("storeid", obj2.toString());
                        if (str3 != null) {
                            linkedHashMap.put("tips", str3);
                        }
                    }
                    XCoreBridgeMethod.onSuccess$default(campaignUploadImageMethod, callback2, linkedHashMap, null, 4, null);
                    this.this$0.getClass();
                    CampaignUploadImageMethod.LIZIZ(0, "");
                } else if (!z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("uploadImageUri fail ");
                    sb2.append(str3);
                    String strRelease = StringBuilderCache.release(sb2);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("errorCode", -2);
                    if (num2 != null) {
                        linkedHashMap2.put("detailError", Integer.valueOf(num2.intValue()));
                    }
                    this.this$0.onSuccess(callback, linkedHashMap2, strRelease);
                    this.this$0.getClass();
                    CampaignUploadImageMethod.LIZIZ(-2, str3);
                } else {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CampaignUploadImageMethod$handlePostImage$1_invoke");
                    final CampaignUploadImageMethod campaignUploadImageMethod2 = this.this$0;
                    final String str4 = str;
                    final Map<String, Object> map2 = map;
                    final XBridgeMethod.Callback callback3 = callback;
                    final Object obj3 = obj;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0KZi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            campaignUploadImageMethod2.LIZ(str4, map2, callback3, obj3, false);
                        }
                    }, 1000L);
                }
                return Unit.INSTANCE;
            }
        };
        if (TextUtils.isEmpty(str)) {
            function3.invoke(Boolean.FALSE, -3, "param invalidate");
            return;
        }
        try {
            ((IPostImageApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(str).create(IPostImageApi.class)).post(str, map).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function3) function3, (Function3<? super Boolean, ? super Integer, ? super String, Unit>) 139), 14), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function3) function3, (Function3<? super Boolean, ? super Integer, ? super String, Unit>) 140), 14));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.cam20", "poimuri", "java/lang/Throwable", ProfileManager.VERSION);
            function3.invoke(Boolean.FALSE, -5, th.getMessage());
        }
    }
}
