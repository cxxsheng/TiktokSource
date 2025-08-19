package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_deleteCalendarEventV2 {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fkf
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "deleteCalendarEventV2";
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
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context context = this.a;
                if (context != null && (context instanceof Activity)) {
                    String strOptString = XCollectionsKt.optString(params, "remind_tag", "");
                    CalendarReminderManagerProxyNew calendarReminderManagerProxyNew = new CalendarReminderManagerProxyNew(context);
                    Activity activity = (Activity) context;
                    InterfaceC1146120fp1 interfaceC1146120fp1 = new InterfaceC1146120fp1() { // from class: X.0fkg
                        @Override // X.InterfaceC1146120fp1
                        public final void onResult(int i) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        C639802Uv.LIZ(callback, 0, "failed", new JSONObject());
                                        return;
                                    }
                                    XBridgeMethod.Callback callback2 = callback;
                                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113659);
                                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                                    C639802Uv.LIZ(callback2, 0, strLJFF, new JSONObject());
                                    return;
                                }
                                C639802Uv.LIZ(callback, 0, "failed", new JSONObject());
                                return;
                            }
                            C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                        }
                    };
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    RunnableC436420GxB.LIZ(new RunnableC1146040fot(calendarReminderManagerProxyNew, activity, strOptString, interfaceC1146120fp1));
                    return;
                }
                C639802Uv.LIZ(callback, 0, "failed", new JSONObject());
            }
        };
    }
}
