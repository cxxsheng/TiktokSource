package com.bytedance.user.engagement.widget.service.impl;

import O.O;
import X.C443000HIp;
import X.C462860Hyj;
import X.C462870Hyk;
import X.C462910Hyo;
import X.C462970Hyu;
import X.C463080Hz5;
import X.InterfaceC455930HnY;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.settings.LocalSettings;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.service.WidgetService;
import com.bytedance.user.engagement.widget.service.impl.WidgetSettingsServiceImpl;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class WidgetSettingsServiceImpl {
    public static final WidgetSettingsServiceImpl LIZ = new WidgetSettingsServiceImpl();
    public static final Set<Function1<Boolean, Unit>> LIZIZ = new HashSet();

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0Hyi] */
    public static void LIZIZ(boolean z) {
        boolean z2;
        SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
        if (!settingsServiceImpl.LIZIZ().LJJJJZ() && !settingsServiceImpl.LIZIZ().sdkNeedRequestSettings() && !z) {
            C463080Hz5.LJ("WidgetSettingsServiceImpl", "enable_icon_widget and sdk_need_request_settings is false,needn't request sdk settings");
            return;
        }
        C463080Hz5.LIZ("WidgetSettingsServiceImpl", "try request sdk settings");
        C462860Hyj c462860Hyj = new Object() { // from class: X.0Hyj
        };
        final Map mapLIZ = C443000HIp.LIZ();
        boolean z3 = true;
        if (C462970Hyu.LIZIZ() == WidgetService.IconWidgetAbilityStatus.SETTINGS_NOT_READY) {
            z2 = true;
        } else {
            z2 = false;
        }
        C462870Hyk.a.getClass();
        C462910Hyo c462910Hyo = WidgetAddAbilityType.Companion;
        int iLIZIZ = settingsServiceImpl.LIZIZ().LJJIJIIJI().LIZIZ();
        c462910Hyo.getClass();
        if (C462910Hyo.LIZ(iLIZIZ) != WidgetAddAbilityType.UNKNOWN) {
            z3 = false;
        }
        final Boolean boolValueOf = Boolean.valueOf(z2 | z3);
        final ?? r1 = new InterfaceC455930HnY() { // from class: X.0Hyi
            @Override // X.InterfaceC455930HnY
            public final void onSuccess() {
                C463080Hz5.LIZ("WidgetSettingsServiceImpl", "success request sdk settings");
                int i = 0;
                Object[] array = WidgetSettingsServiceImpl.LIZIZ.toArray(new Function1[0]);
                if (array != null) {
                    Function1[] function1Arr = (Function1[]) array;
                    int length = function1Arr.length;
                    while (i < length) {
                        Function1 function1 = function1Arr[i];
                        i++;
                        function1.invoke(Boolean.TRUE);
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }

            @Override // X.InterfaceC455930HnY
            public final void onFailed(String str) {
                C463080Hz5.LIZIZ("WidgetSettingsServiceImpl", Intrinsics.stringPlus("failed request sdk settings:", str));
                int i = 0;
                Object[] array = WidgetSettingsServiceImpl.LIZIZ.toArray(new Function1[0]);
                if (array != null) {
                    Function1[] function1Arr = (Function1[]) array;
                    int length = function1Arr.length;
                    while (i < length) {
                        Function1 function1 = function1Arr[i];
                        i++;
                        function1.invoke(Boolean.FALSE);
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        };
        synchronized (c462860Hyj) {
            new Runnable(mapLIZ, boolValueOf, r1) { // from class: X.0Hnb
                public CallbackRunnable _d_p;
                public final Map<String, String> a;
                public final String b = "settings_source_sdk";
                public final boolean c;
                public final InterfaceC455930HnY d;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (this.c) {
                            C463080Hz5.LIZ("UserEngagementRequestSettingsTask", "forceRequest is true,ignore frequency");
                        } else {
                            SettingsServiceImpl settingsServiceImpl2 = SettingsServiceImpl.LIZ;
                            LocalSettings localSettingsLIZ = settingsServiceImpl2.LIZ();
                            if (System.currentTimeMillis() - localSettingsLIZ.LJFF() <= settingsServiceImpl2.LIZIZ().LIZ()) {
                                C463080Hz5.LIZ("UserEngagementRequestSettingsTask", "not request settings because frequency");
                                InterfaceC455930HnY interfaceC455930HnY = this.d;
                                if (interfaceC455930HnY != null) {
                                    interfaceC455930HnY.onSuccess();
                                    return;
                                }
                                return;
                            }
                        }
                        LIZ();
                        SettingsServiceImpl.LIZ.LIZ().LJ(System.currentTimeMillis());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.us.eng1.com.set1.RequestSettingsTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C463080Hz5.LIZIZ("UserEngagementRequestSettingsTask", O.C("RequestSettingsTask parse failed：", Log.getStackTraceString(e)));
                        InterfaceC455930HnY interfaceC455930HnY2 = this.d;
                        if (interfaceC455930HnY2 != null) {
                            interfaceC455930HnY2.onFailed(O.C("exception:", Log.getStackTraceString(e)));
                        }
                    }
                }

                public final void LIZ() {
                    Map<String, String> mapLIZ2 = C463100Hz7.LIZ.LIZ();
                    HashMap map = (HashMap) mapLIZ2;
                    map.put("caller_name", "UserEngagement");
                    map.put("device_platform", "android");
                    SettingsServiceImpl settingsServiceImpl2 = SettingsServiceImpl.LIZ;
                    long settingsTime = settingsServiceImpl2.LIZ().getSettingsTime();
                    map.put("settings_time", String.valueOf(settingsTime));
                    map.put("request_source", this.b);
                    Map<String, String> map2 = this.a;
                    if (map2 != null) {
                        map.putAll(map2);
                    }
                    String url = ToolUtils.LIZJ(C455970Hnc.LIZ("/service/settings/v3/"), mapLIZ2);
                    C455940HnZ c455940HnZLIZLLL = C463110Hz8.LIZLLL();
                    Map<String, String> mapLIZ3 = ToolUtils.LIZ(null);
                    c455940HnZLIZLLL.getClass();
                    Intrinsics.checkNotNullParameter(url, "url");
                    String str = c455940HnZLIZLLL.LIZ.get(url, C455940HnZ.LIZIZ(mapLIZ3), null);
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("message");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (TextUtils.equals(strOptString, "demotion")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.b);
                        sb.append(" updateSettings resp demotion");
                        C463080Hz5.LIZ("UserEngagementRequestSettingsTask", StringBuilderCache.release(sb));
                        InterfaceC455930HnY interfaceC455930HnY = this.d;
                        if (interfaceC455930HnY != null) {
                            if (settingsTime > 0) {
                                interfaceC455930HnY.onSuccess();
                                return;
                            } else {
                                interfaceC455930HnY.onFailed("server demotion");
                                return;
                            }
                        }
                        return;
                    }
                    if (TextUtils.equals(strOptString, "success") && jSONObjectOptJSONObject != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.b);
                        sb2.append(" updateSettings resp ");
                        sb2.append(str);
                        C463080Hz5.LIZ("UserEngagementRequestSettingsTask", StringBuilderCache.release(sb2));
                        long jOptLong = jSONObjectOptJSONObject.optLong("settings_time", -1L);
                        if (jOptLong >= 0) {
                            settingsServiceImpl2.LIZ().LJLL(jOptLong);
                        }
                        new RunnableC455920HnX(jSONObjectOptJSONObject.optJSONObject("settings"), this.b, this.d).run();
                        return;
                    }
                    InterfaceC455930HnY interfaceC455930HnY2 = this.d;
                    if (interfaceC455930HnY2 != null) {
                        interfaceC455930HnY2.onFailed("server response is invalid ");
                    }
                }

                {
                    this.a = mapLIZ;
                    this.c = boolValueOf.booleanValue();
                    this.d = r1;
                }
            }.run();
        }
    }

    public final void LIZ(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[tryTriggerWidgetSettingsRequest]forceRequestSettings:");
        sb.append(z);
        sb.append(" runInCurThread:");
        sb.append(z2);
        C463080Hz5.LIZ("WidgetSettingsServiceImpl", StringBuilderCache.release(sb));
        if (z2) {
            LIZIZ(z);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetSettingsServiceImpl$triggerWidgetSettingsRequest$1(z, null), 2, null);
        }
    }
}
