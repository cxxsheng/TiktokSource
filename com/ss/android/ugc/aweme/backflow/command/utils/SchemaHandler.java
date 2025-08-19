package com.ss.android.ugc.aweme.backflow.command.utils;

import X.C014N;
import X.C1027220cjF;
import X.C1155710g4U;
import X.C1350720l91;
import X.C1350850l9E;
import X.C1350860l9F;
import X.C20648415kF;
import X.C2333401GFj;
import X.C459930Hu0;
import X.InterfaceC1350750l94;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import com.ss.android.ugc.aweme.backflow.command.ShareCommandActivity;
import com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler;
import com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler;
import com.ss.android.ugc.aweme.backflow.experiment.ReflowFailToastExperiment;
import com.ss.android.ugc.aweme.backflow.experiment.UGCommandActivityClipExperiment;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class SchemaHandler {
    public static final ShareCommandApi LIZ;

    public interface ShareCommandApi {
        @GET("/aweme/v2/platform/share/command/trans/")
        ListenableFuture<Schema> getSchema(@Header("x-tt-request-tag") String str, @Query(MiPushCommandMessage.KEY_COMMAND) String str2, @Query("support_type") String str3, @Query("clipboard_timestamp") long j, @Query("patterns") String str4, @Query("start_from") String str5);

        @GET("/aweme/v1/schema/trans/")
        ListenableFuture<Schema> getUrlSchema(@Header("x-tt-request-tag") String str, @Query("url") String str2, @Query("support_type") String str3, @Query("start_from") String str4);

        @GET("/aweme/v1/user/contact/referral/")
        ListenableFuture<C1350850l9E> parseSmsCode(@Query("referral_code") String str);
    }

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(C1350860l9F.LIZ).create(ShareCommandApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (ShareCommandApi) objCreate;
    }

    public static void LIZLLL(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("token_form", str);
        eventMapBuilderNewBuilder.appendParam("token_from", str2);
        eventMapBuilderNewBuilder.appendParam("error_msg", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_find_failure", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler", "com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler", "mobTokenFindFailure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(ListenableFuture listenableFuture, final String str, final String str2, final int i, final String str3, final String str4, final boolean z, final Bundle bundle) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
        final C2333401GFj c2333401GFj = new C2333401GFj(listenableFuture);
        Runnable runnable = new Runnable(c2333401GFj) { // from class: X.12kx
            public CallbackRunnable _d_p;
            public C2333401GFj<V> a;

            @Override // java.lang.Runnable
            public final void run() {
                ListenableFuture<V> listenableFuture2;
                C2333401GFj<V> c2333401GFj2 = this.a;
                if (c2333401GFj2 == null || (listenableFuture2 = c2333401GFj2.h) == null) {
                    return;
                }
                this.a = null;
                if (listenableFuture2.isDone()) {
                    c2333401GFj2.LJIILIIL(listenableFuture2);
                    return;
                }
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Future timed out: ");
                    sb.append(listenableFuture2);
                    c2333401GFj2.LJIIL(new TimeoutException(StringBuilderCache.release(sb)));
                } finally {
                    listenableFuture2.cancel(true);
                }
            }

            {
                this.a = c2333401GFj;
            }
        };
        c2333401GFj.i = scheduledExecutor.schedule(runnable, 3L, timeUnit);
        listenableFuture.LIZLLL(MoreExecutors.directExecutor(), runnable);
        Futures.addCallback(c2333401GFj, new FutureCallback<Schema>() { // from class: X.0l9A
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(t2);
                SchemaHandler.ShareCommandApi shareCommandApi = SchemaHandler.LIZ;
                SchemaHandler.LIZLLL(str2, str4, t2.getMessage());
                CrashlyticsWrapper.log(4, "SchemeHandler", "normal reflow, onFailure");
                C1350720l91.LIZ(1, "request_error", str2, str4, "");
                C20648415kF.LIZIZ(14, new JSONObject());
                InterfaceC1350750l94 interfaceC1350750l94 = CommandObserver.f8614m;
                if (interfaceC1350750l94 != null) {
                    interfaceC1350750l94.onFailure();
                }
                CommandObserver.f8614m = null;
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(Schema schema) {
                String string;
                String schema2;
                Schema schema3 = schema;
                CrashlyticsWrapper.log(4, "SchemeHandler", "normal reflow, onSuccess");
                HashMap map = new HashMap(1);
                String str5 = "";
                if (schema3 == null || (string = schema3.toString()) == null) {
                    string = "";
                }
                map.put("msg", string);
                C1155710g4U.LIZ("request trans", map);
                if (schema3 == null) {
                    schema2 = null;
                } else {
                    try {
                        schema2 = schema3.getSchema();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ut.SchemaHandler$addCommandTask$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                String queryParameter = Uri.parse(schema2).getQueryParameter("common_extra");
                if (queryParameter != null) {
                    str5 = queryParameter;
                }
                if (!TextUtils.isEmpty(str5) && StringsKt__StringsKt.indexOf$default((CharSequence) str5, "poi_distribution_info", 0, false, 6, (Object) null) > 0) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("common_extra", str5);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("token_distri_info_request_schema_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler", "com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler$addCommandTask$1", "onSuccess", "(Lcom/ss/android/ugc/aweme/share/command/Schema;)V", "0");
                }
                SchemaHandler.ShareCommandApi shareCommandApi = SchemaHandler.LIZ;
                SchemaHandler.LIZIZ(schema3, str2, i, str3, str, z, str4, false, bundle);
            }
        }, MainThreadExecutor.INSTANCE);
    }

    public static void LIZIZ(Schema schema, String str, int i, String str2, String str3, boolean z, String str4, boolean z2, Bundle bundle) {
        Activity currentActivity;
        C1027220cjF.LIZIZ().getECShareMonitorService().endMetric("share_reflow_monitor", "trans_duration");
        boolean z3 = bundle.getBoolean("IS_FROM_SCAN", false);
        boolean z4 = bundle.getBoolean("backflow_check_orientation_landscape", true);
        HashMap map = new HashMap(1);
        if (z4 && C459930Hu0.LIZ() && !PadCommonServiceImpl.LIZJ().isPad()) {
            CrashlyticsWrapper.log(4, "ShareCommandActivity", "change to landscape after backflow, return");
            map.put("msg", "landscape");
            C1155710g4U.LIZ("start check valid schema", map);
        } else if (schema == null) {
            LIZLLL(str, str4, "null");
            CrashlyticsWrapper.log(4, "ShareCommandActivity", "result == null, return");
            C1350720l91.LIZ(1, "result_null", str, str4, "");
            InterfaceC1350750l94 interfaceC1350750l94 = CommandObserver.f8614m;
            if (interfaceC1350750l94 != null) {
                interfaceC1350750l94.onFailure();
            }
            CommandObserver.f8614m = null;
            map.put("msg", "result null");
            C1155710g4U.LIZ("start check valid schema", map);
        } else {
            if (((Boolean) ReflowFailToastExperiment.LIZ.getValue()).booleanValue() && LoaderUtil.INSTANCE.isNotNullOrEmpty(schema.getReflowFailToast()) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                String reflowFailToast = schema.getReflowFailToast();
                Intrinsics.checkNotNullExpressionValue(reflowFailToast, "getReflowFailToast(...)");
                IDuxToastOperation iDuxToastOperationLJFF = duxToastV2.LJFF(currentActivity, new DuxToastContent.DuxToastTextContent(reflowFailToast), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                if (iDuxToastOperationLJFF != null) {
                    iDuxToastOperationLJFF.makeShow(3000, 17);
                }
            }
            if (schema.getInvalidCommand() == 1) {
                LIZLLL(str, str4, "error_invalid");
                CrashlyticsWrapper.log(4, "ShareCommandActivity", "result invalid , return");
                C1350720l91.LIZ(1, "err_schema_invalid", str, str4, schema.getLogPbImprId());
                InterfaceC1350750l94 interfaceC1350750l942 = CommandObserver.f8614m;
                if (interfaceC1350750l942 != null) {
                    interfaceC1350750l942.onFailure();
                }
                CommandObserver.f8614m = null;
                map.put("msg", "error_invalid");
                C1155710g4U.LIZ("start check valid schema", map);
                UGPermissionsCert.LIZ.getClass();
                String token = UGPermissionsCert.LIZIZ.getToken();
                if (token != null) {
                    TimonClipboardSuite.LJIIL.LJIIZILJ(token);
                }
            } else if (schema.getStatusCode() != 0) {
                LIZLLL(str, str4, "error_status");
                CrashlyticsWrapper.log(4, "ShareCommandActivity", "result.statusCode != 0, return");
                map.put("msg", "result.statusCode != 0");
                C1155710g4U.LIZ("start check valid schema", map);
                C1350720l91.LIZ(schema.getStatusCode(), "status_error", str, str4, schema.getLogPbImprId());
                if (z3) {
                    if (!TextUtils.isEmpty(schema.getStatusMsg())) {
                        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), schema.getStatusMsg()).show();
                    } else {
                        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1180cc).show();
                    }
                }
                InterfaceC1350750l94 interfaceC1350750l943 = CommandObserver.f8614m;
                if (interfaceC1350750l943 != null) {
                    interfaceC1350750l943.onFailure();
                }
                CommandObserver.f8614m = null;
            } else if (TextUtils.isEmpty(schema.getSchema())) {
                LIZLLL(str, str4, "error_schema");
                CrashlyticsWrapper.log(4, "ShareCommandActivity", "result schema isEmpty, return");
                C1350720l91.LIZ(1, "empty_schema_error", str, str4, schema.getLogPbImprId());
                InterfaceC1350750l94 interfaceC1350750l944 = CommandObserver.f8614m;
                if (interfaceC1350750l944 != null) {
                    interfaceC1350750l944.onFailure();
                }
                CommandObserver.f8614m = null;
                map.put("msg", "schema isEmpty");
                C1155710g4U.LIZ("start check valid schema", map);
            } else if (schema.getSchemeDetail() == null && !z2) {
                LIZLLL(str, str4, "error_schemeDetail");
                CrashlyticsWrapper.log(4, "ShareCommandActivity", "result schemeDetail == null, return");
                C1350720l91.LIZ(1, "empty_schema_detail_error", str, str4, schema.getLogPbImprId());
                InterfaceC1350750l94 interfaceC1350750l945 = CommandObserver.f8614m;
                if (interfaceC1350750l945 != null) {
                    interfaceC1350750l945.onFailure();
                }
                CommandObserver.f8614m = null;
                map.put("msg", "schemeDetail == null");
                C1155710g4U.LIZ("start check valid schema", map);
            } else {
                LIZJ(i, bundle, null, schema, str, str2, str3, str4, z, z2);
                return;
            }
        }
        C20648415kF.LIZIZ(12, new JSONObject());
    }

    public static void LIZJ(final int i, final Bundle bundle, final User user, final Schema schema, final String str, final String str2, final String str3, final String str4, final boolean z, final boolean z2) {
        Integer numValueOf;
        if (schema != null) {
            numValueOf = Integer.valueOf(schema.getSchemaType());
        } else {
            numValueOf = null;
        }
        Lazy lazy = UGCommandActivityClipExperiment.LIZ;
        ABManager aBManager = ABManager.getInstance();
        int[] iArr = C014N.LIZ;
        int[] iArr2 = (int[]) aBManager.getValueSafely(true, "ug_share_command_activity_clip_schema_list", 31744, int[].class, iArr);
        if (iArr2 != null) {
            iArr = iArr2;
        }
        if (((Boolean) UGCommandActivityClipExperiment.LIZ.getValue()).booleanValue() && numValueOf != null && ArraysKt___ArraysKt.contains(iArr, numValueOf.intValue())) {
            boolean z3 = bundle.getBoolean("key_clear_clip_board", false);
            boolean z4 = bundle.getBoolean("show_dialog_in_current_share_user_page");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                String string = bundle.getString("enter_from");
                if (string == null) {
                    string = "";
                }
                new UgCommandDialogHandler(currentActivity, false, z3).LJ(schema, str, i, str2, str3, z, str4, str3, z4, string);
                return;
            }
            return;
        }
        MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0l8o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                Intent intent = new Intent(appContextManager.getApplicationContext(), (Class<?>) ShareCommandActivity.class);
                intent.putExtra("command_code", str3);
                intent.putExtra("command_type", str);
                intent.putExtra("qr_code_type", i);
                intent.putExtra("clip_str", str2);
                intent.putExtra("is_go_to_page_directly", z);
                intent.putExtra("reflow_time", str4);
                intent.putExtra("params", bundle);
                intent.putExtra("schema_result", schema);
                intent.putExtra("from_tc", z2);
                User user2 = user;
                if (user2 != null) {
                    intent.putExtra("user", (Serializable) user2);
                }
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appContextManager.getApplicationContext(), intent);
                CrashlyticsWrapper.log(4, "SchemeHandler", "VideoShareCommandJumpHander, start ShareCommandActivity");
            }
        });
    }
}
