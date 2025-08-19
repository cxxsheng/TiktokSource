package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.permission.Permissions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_luckycatApplyAlbumPermission {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0Kxw
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatApplyAlbumPermission";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
                Context context;
                setContextProviderFactory(xContextProviderFactory);
                if (xContextProviderFactory != null) {
                    context = (Context) xContextProviderFactory.provideInstance(Context.class);
                } else {
                    context = null;
                }
                this.a = context;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
                String[] strArr;
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
                    } else if (i >= 33) {
                        strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
                    } else {
                        strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
                    }
                    int length = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (ContextCompat.checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), strArr[i2]) == 0) {
                                i2++;
                            } else {
                                z = false;
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", true);
                        jSONObject.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113784));
                        C639802Uv.LIZ(callback, 1, "", jSONObject);
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 33) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113785));
                        C639802Uv.LIZ(callback, 1, "", jSONObject2);
                        return;
                    }
                    Context context = this.a;
                    if (context != null && (context instanceof Activity)) {
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        Permissions.requestPermissions((Activity) context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new Permissions.Callback() { // from class: X.0Kxx
                            @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
                            public final void onRequestPermissionResult(String[] strArr2, int[] grantResults) throws JSONException {
                                boolean z2;
                                Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                                if (grantResults.length == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    int i3 = grantResults[0];
                                    if (i3 == 0) {
                                        XBridgeMethod.Callback callback2 = callback;
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("success", true);
                                        jSONObject3.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113785));
                                        C639802Uv.LIZ(callback2, 1, "", jSONObject3);
                                        return;
                                    }
                                    if (i3 == -1) {
                                        XBridgeMethod.Callback callback3 = callback;
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject4.put("success", false);
                                        jSONObject4.put("message", C817760Vvn.LJFF(R.string.__res_0x7f113786));
                                        C639802Uv.LIZ(callback3, 1, "", jSONObject4);
                                        return;
                                    }
                                    C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                                    return;
                                }
                                C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                            }
                        });
                    } else {
                        C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.js.xb.alb16", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("permission failed, t=");
                    sb.append(th);
                    ALog.i("luckycatApplyAlbumPermission", StringBuilderCache.release(sb));
                }
            }
        };
    }
}
