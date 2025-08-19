package com.bytedance.xbridge.cn.gen;

import X.AbstractC1125510fHm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge2_Creator_ug_signInStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC1125510fHm() { // from class: X.0fHl
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object obj;
                Integer num;
                Object obj2;
                Boolean bool;
                Long lValueOf;
                InterfaceC1125520fHn params = (InterfaceC1125520fHn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    boolean zIsSet = params.isSet();
                    String key = params.getKey();
                    if (zIsSet) {
                        Map<String, Object> data = params.getData();
                        if (data != null) {
                            obj = data.get("expire_time");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Integer) {
                            num = (Integer) obj;
                        } else {
                            num = null;
                        }
                        if (data == null) {
                            obj2 = null;
                        } else {
                            obj2 = data.get("sign_in_status");
                        }
                        if (obj2 instanceof Boolean) {
                            bool = (Boolean) obj2;
                        } else {
                            bool = null;
                        }
                        boolean z = C5651022c.LIZ;
                        if (num != null) {
                            lValueOf = Long.valueOf(num.intValue());
                        } else {
                            lValueOf = null;
                        }
                        if (key != null && lValueOf != null) {
                            String curUserId = AccountProxyService.userService().getCurUserId();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("status_expire_time_");
                            sb.append(key);
                            sb.append('_');
                            sb.append(curUserId);
                            C5651022c.LIZLLL.storeLong(StringBuilderCache.release(sb), lValueOf.longValue());
                        }
                        if (bool != null) {
                            bool.booleanValue();
                            boolean zBooleanValue = bool.booleanValue();
                            if (key != null) {
                                String curUserId2 = AccountProxyService.userService().getCurUserId();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("status_");
                                sb2.append(key);
                                sb2.append('_');
                                sb2.append(curUserId2);
                                C5651022c.LIZLLL.storeBoolean(StringBuilderCache.release(sb2), zBooleanValue);
                            }
                        }
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1125530fHo.class));
                        ((InterfaceC1125530fHo) xBaseModelCreateXModel).setSignInStatus(bool);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("set signStatus success, key:");
                        sb3.append(key);
                        sb3.append(" status:");
                        sb3.append(bool);
                        sb3.append(" expireTime:");
                        sb3.append(num);
                        ALog.i("signInStatusMethod", StringBuilderCache.release(sb3));
                        return;
                    }
                    Boolean boolLIZLLL = C5651022c.LIZLLL(key);
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1125530fHo.class));
                    ((InterfaceC1125530fHo) xBaseModelCreateXModel2).setSignInStatus(boolLIZLLL);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("get signStatus success, key:");
                    sb4.append(key);
                    sb4.append(" status:");
                    sb4.append(boolLIZLLL);
                    ALog.i("signInStatusMethod", StringBuilderCache.release(sb4));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.ugs1", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "signInStatusMethod";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, message, null, 4, null);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("get signStatus fail, error:");
                    sb5.append(e.getMessage());
                    ALog.i("signInStatusMethod", StringBuilderCache.release(sb5));
                }
            }
        };
    }
}
