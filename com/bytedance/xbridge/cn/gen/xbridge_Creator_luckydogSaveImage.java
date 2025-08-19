package com.bytedance.xbridge.cn.gen;

import android.graphics.Bitmap;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.xbridge.BridgeScheduleStrategy;
import com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge_Creator_luckydogSaveImage {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0L6K
            public String a = "";
            public final String b = "luckydogSaveImage";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final boolean canRunInBackground() {
                List<String> listLIZ;
                C541650L6a strategySettings = BridgeScheduleStrategy.INSTANCE.getStrategySettings();
                if (strategySettings != null && (listLIZ = strategySettings.LIZ()) != null) {
                    return listLIZ.contains(this.b);
                }
                return super.canRunInBackground();
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(final XReadableMap xReadableMap, final XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
                Object objCreateFailure;
                try {
                    String strOptString = XCollectionsKt.optString(xReadableMap, "base64", "");
                    this.a = XCollectionsKt.optString(xReadableMap, "format", "jpg");
                    byte[] bArrDecode = Base64.decode(strOptString, 0);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    if (strOptString.length() == 0 || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("status_code", 0);
                        onFailure(callback, -3, "param is error", linkedHashMap);
                    } else {
                        if ((!Intrinsics.areEqual(this.a, "jpg")) && (!Intrinsics.areEqual(this.a, "png"))) {
                            this.a = "jpg";
                        }
                        LuckyCatConfigManager.getInstance().cacheBitmapToAlbum(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, this.a, new ISaveBitmapCallBack() { // from class: X.0L6J
                            @Override // com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack
                            public final void onFail() {
                                XBridgeMethod.Callback callback2 = callback;
                                if (callback2 != null) {
                                    C0L6K c0l6k = this.LIZ;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("status_code", 0);
                                    c0l6k.onFailure(callback2, 0, "saveImage fail", linkedHashMap2);
                                }
                            }

                            @Override // com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack
                            public final void onNoPermission() {
                                XBridgeMethod.Callback callback2 = callback;
                                if (callback2 != null) {
                                    C0L6K c0l6k = this.LIZ;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("status_code", -1);
                                    c0l6k.onFailure(callback2, 0, "no permission", linkedHashMap2);
                                }
                            }

                            @Override // com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack
                            public final void onSuccess() {
                                XBridgeMethod.Callback callback2 = callback;
                                if (callback2 != null) {
                                    C0L6K c0l6k = this.LIZ;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("status_code", 1);
                                    XCoreBridgeMethod.onSuccess$default(c0l6k, callback2, linkedHashMap2, null, 4, null);
                                }
                            }
                        });
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc65", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Exception when call handle ");
                    sb.append(callback);
                    String strRelease = StringBuilderCache.release(sb);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("status_code", 0);
                    onFailure(callback, 0, strRelease, linkedHashMap2);
                }
            }
        };
    }
}
