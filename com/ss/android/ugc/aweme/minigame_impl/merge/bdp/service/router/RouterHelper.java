package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router;

import X.C21689219nj;
import X.C290310BJi;
import X.InterfaceC290330BJk;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.m;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.interceptor.LynxViewPopupInterceptor;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.interceptor.SmartRouterInterceptor;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class RouterHelper {
    public static final ArrayList<InterfaceC290330BJk> LIZ;
    public static final Lazy LIZIZ;

    static {
        ArrayList<InterfaceC290330BJk> arrayList = new ArrayList<>();
        LIZ = arrayList;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(754));
        arrayList.add(new InterfaceC290330BJk() { // from class: X.1CFP
            @Override // X.InterfaceC290330BJk
            public final boolean match(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                String host = Uri.parse(schema).getHost();
                if (host == null) {
                    host = "";
                }
                if (Intrinsics.areEqual(host, "webcast_lynxview") && StringsKt__StringsKt.contains((CharSequence) schema, (CharSequence) "coinpay", true)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC290330BJk
            public final void LIZIZ(Activity activity, String str, String str2, Function2 function2, JSONObject jSONObject) {
                C290320BJj.LIZ(this, activity, str, str2, function2, jSONObject);
            }

            @Override // X.InterfaceC290330BJk
            public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intent intent = new Intent();
                intent.putExtra("schema", schema);
                intent.putExtra("appId", str);
                BdpTransferActivity.X3(activity, intent, 12, new C1CFQ());
                return true;
            }
        });
        arrayList.add(new LynxViewPopupInterceptor());
        arrayList.add(new C21689219nj());
        arrayList.add(new C290310BJi());
        arrayList.add(new InterfaceC290330BJk() { // from class: X.1CFO
            @Override // X.InterfaceC290330BJk
            public final boolean match(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "//im/group_invite_dialog", false, 2, (Object) null);
            }

            @Override // X.InterfaceC290330BJk
            public final void LIZIZ(Activity activity, String str, String str2, Function2 function2, JSONObject jSONObject) {
                C290320BJj.LIZ(this, activity, str, str2, function2, jSONObject);
            }

            @Override // X.InterfaceC290330BJk
            public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intent intent = new Intent();
                intent.putExtra("schema", schema);
                BdpTransferActivity.X3(activity, intent, 13, new C1CFQ());
                return true;
            }
        });
        arrayList.add(new SmartRouterInterceptor());
    }

    public static void LIZ(Activity activity, String schema, String str, Function2 function2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (TextUtils.isEmpty(schema)) {
            BdpLogger.e("RouterHelper", "interceptGameSchema: pass, empty schema");
        } else {
            SchemaInfo schemaInfoBuild = SchemaInfo.Companion.parse(schema);
            if (schemaInfoBuild == null && (schemaInfoBuild = new SchemaInfo.Builder(schema).build()) == null) {
                BdpLogger.e("RouterHelper", "interceptGameSchema: pass, null schemaInfo");
            } else if (!schemaInfoBuild.isGame()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptGameSchema: pass, not mini game ");
                sb.append(schemaInfoBuild.getTechType());
                BdpLogger.i("RouterHelper", StringBuilderCache.release(sb));
            } else if (!MiniGameServiceProxy.inst().getService().checkMiniAppEnable(activity)) {
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_GAME;
                miniAppPluginSelector.getClass();
                m.LIZ(MiniAppPluginSelector.LIZ(bizType).LIZJ(), false, new PluginInstallCallback() { // from class: X.1HJe
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onSuccess(String str2, boolean z) {
                        BdpLogger.e("RouterHelper", "load minigame plugin succeed.");
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onCancel(String str2, boolean z, int i) {
                        BdpLogger.e("RouterHelper", "load minigame plugin canceled.");
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onFailed(String str2, boolean z, int i) {
                        BdpLogger.e("RouterHelper", "load minigame plugin failed.");
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onFailedWithMessage(String str2, boolean z, int i, Throwable th) {
                        BdpLogger.e("RouterHelper", "load minigame plugin failed.");
                    }
                });
                BdpLogger.i("RouterHelper", "interceptGameSchema: pass, game plugin not installed");
            } else {
                MiniGameServiceProxy.inst().getService().openMiniApp(activity, schema, (ExtraParams) null);
                BdpLogger.i("RouterHelper", "interceptGameSchema: intercepted to game plugin");
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, null);
                    return;
                }
                return;
            }
        }
        if (TextUtils.isEmpty(schema)) {
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, "empty schema");
                return;
            }
            return;
        }
        try {
            Iterator<InterfaceC290330BJk> it = LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC290330BJk next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                InterfaceC290330BJk interfaceC290330BJk = next;
                if (interfaceC290330BJk.match(schema)) {
                    interfaceC290330BJk.LIZIZ(activity, schema, str, function2, jSONObject);
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.ro.RouterHelper", "opsc", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, "unknown error");
        }
    }
}
