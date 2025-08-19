package com.bytedance.xbridge.cn.gen;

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
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.sidebar.IHomeSideBarService;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import com.ss.android.ugc.aweme.sidebar.service.HomeSideBarService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public class xbridge_Creator_invokeSidebarGuideAnimation {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KTj
            public final String a = "invokeSidebarGuideAnimation";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Type inference failed for: r0v21, types: [T, android.graphics.Bitmap] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                final String strOptString = XCollectionsKt.optString(params, "businessId", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invokeSidebarGuideAnimation called,businessID:");
                sb.append(strOptString);
                ALog.d("invokeSidebarGuideAnimation", StringBuilderCache.release(sb));
                String strOptString2 = XCollectionsKt.optString(params, "image", "");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (strOptString2 != null && strOptString2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && strOptString != null && strOptString.length() != 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(StringsKt__StringsJVMKt.replace$default(strOptString2, "data:image/png;base64,", "", false, 4, (Object) null), 0);
                        objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.js.inv4", "h", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("invokeSidebarGuideAnimation error:");
                        sb2.append(e.getMessage());
                        ALog.d("invokeSidebarGuideAnimation", StringBuilderCache.release(sb2));
                        HashMap map = new HashMap();
                        map.put("result", "fail");
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        map.put(MiPushCommandMessage.KEY_REASON, message);
                        onFailure(callback, 0, "", map);
                    }
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Kqc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IHomeSideBarService iHomeSideBarServiceLIZ = HomeSideBarService.LIZ();
                            C0XTA c0xta = new C0XTA(strOptString, "", objectRef.element);
                            final C522240KTj c522240KTj = this;
                            final XBridgeMethod.Callback callback2 = callback;
                            iHomeSideBarServiceLIZ.showEntranceAnim(c0xta, new InterfaceC852270XOs() { // from class: X.0Kqb
                                @Override // X.InterfaceC852270XOs
                                public final void onShowCancel() {
                                    ALog.d("invokeSidebarGuideAnimation", "showEntranceAnim onShowCancel");
                                    C522240KTj c522240KTj2 = c522240KTj;
                                    XBridgeMethod.Callback callback3 = callback2;
                                    HashMap map2 = new HashMap();
                                    map2.put("result", "cancel");
                                    XCoreBridgeMethod.onSuccess$default(c522240KTj2, callback3, map2, null, 4, null);
                                }

                                @Override // X.InterfaceC852270XOs
                                public final void onShowEnd() {
                                    ALog.d("invokeSidebarGuideAnimation", "showEntranceAnim onShowEnd");
                                    C522240KTj c522240KTj2 = c522240KTj;
                                    XBridgeMethod.Callback callback3 = callback2;
                                    HashMap map2 = new HashMap();
                                    map2.put("result", "end");
                                    XCoreBridgeMethod.onSuccess$default(c522240KTj2, callback3, map2, null, 4, null);
                                }

                                @Override // X.InterfaceC852270XOs
                                public final void onShowStart() {
                                    ALog.d("invokeSidebarGuideAnimation", "showEntranceAnim onShowStart");
                                    C522240KTj c522240KTj2 = c522240KTj;
                                    XBridgeMethod.Callback callback3 = callback2;
                                    HashMap map2 = new HashMap();
                                    map2.put("result", "success");
                                    XCoreBridgeMethod.onSuccess$default(c522240KTj2, callback3, map2, null, 4, null);
                                }

                                @Override // X.InterfaceC852270XOs
                                public final void LIZ(SideBarEntryAnimFailReason reason) {
                                    Intrinsics.checkNotNullParameter(reason, "reason");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("showEntranceAnim fail:");
                                    sb3.append(reason.getCode());
                                    sb3.append(',');
                                    sb3.append(reason.name());
                                    ALog.d("invokeSidebarGuideAnimation", StringBuilderCache.release(sb3));
                                    C522240KTj c522240KTj2 = c522240KTj;
                                    XBridgeMethod.Callback callback3 = callback2;
                                    HashMap map2 = new HashMap();
                                    map2.put("result", "fail");
                                    map2.put(MiPushCommandMessage.KEY_REASON, reason.name());
                                    c522240KTj2.onFailure(callback3, 0, "", map2);
                                }
                            });
                        }
                    });
                    return;
                }
                HashMap map2 = new HashMap();
                map2.put("result", "fail");
                map2.put(MiPushCommandMessage.KEY_REASON, "params is null");
                onFailure(callback, 0, "", map2);
            }
        };
    }
}
