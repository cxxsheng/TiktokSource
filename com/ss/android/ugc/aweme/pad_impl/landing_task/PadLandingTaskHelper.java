package com.ss.android.ugc.aweme.pad_impl.landing_task;

import X.C0VYM;
import X.C871930Y2i;
import Y.AConsumerS125S0100000_38;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.model.PadLandingTaskResponse;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import retrofit2.http.GET;

/* loaded from: classes33.dex */
public final class PadLandingTaskHelper {
    public static final PadLandingTaskHelper LIZ;
    public static final Keva LIZIZ;
    public static boolean LIZJ;
    public static long LIZLLL;
    public static final PadLandingApi LJ;

    public interface PadLandingApi {
        @GET("/aweme/v1/pad/landing/info/")
        Object getPadLandingTask(Continuation<? super PadLandingTaskResponse> continuation);
    }

    static {
        PadLandingTaskHelper padLandingTaskHelper = new PadLandingTaskHelper();
        LIZ = padLandingTaskHelper;
        Keva repo = Keva.getRepo("pad_landing_task");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(PadLandingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LJ = (PadLandingApi) objCreate;
        EventBusWrapper.register(padLandingTaskHelper);
    }

    public final void LIZJ() {
        AppMonitor.INSTANCE.getActivityCreatedOb().subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(319), 108));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCheckPadLanding isLogin=");
        sb.append(AccountProxyService.userService().isLogin());
        ALog.i("PadLandingTaskHelper", StringBuilderCache.release(sb));
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.103C
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "PadLandingTaskHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                ALog.i("PadLandingTaskHelper", "initCheckPadLanding onUserLogin");
                PadLandingTaskHelper.LIZ.getClass();
                PadLandingTaskHelper.LIZ(2000L, true, true);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                ALog.i("PadLandingTaskHelper", "initCheckPadLanding onUserSwitched");
                PadLandingTaskHelper.LIZ.getClass();
                PadLandingTaskHelper.LIZ(2000L, true, true);
            }
        });
        if (AccountProxyService.get().hasInitialized()) {
            LIZ(0L, false, false);
        } else {
            AccountProxyService.get().addTokenInitListener(new C0VYM() { // from class: X.103B
                @Override // X.C0VYM
                public final void onInitComplete() {
                    PadLandingTaskHelper.LIZ.getClass();
                    PadLandingTaskHelper.LIZ(0L, false, false);
                    AccountProxyService.get().removeTokenInitListener(this);
                }
            });
        }
    }

    @Subscribe
    public final void onVideoPlayerStatusEvent(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPlayerStatusEvent event.status=");
        sb.append(event.LIZJ);
        ALog.d("PadLandingTaskHelper", StringBuilderCache.release(sb));
        if (event.LIZJ == 0) {
            LIZJ = true;
            LIZLLL = System.currentTimeMillis();
            EventBusWrapper.unregister(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[Catch: Exception -> 0x00a4, TryCatch #1 {Exception -> 0x00a4, blocks: (B:19:0x0063, B:20:0x0066, B:22:0x006e, B:24:0x0078, B:26:0x0080, B:28:0x0087, B:30:0x0095, B:31:0x0099), top: B:42:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078 A[Catch: Exception -> 0x00a4, TryCatch #1 {Exception -> 0x00a4, blocks: (B:19:0x0063, B:20:0x0066, B:22:0x006e, B:24:0x0078, B:26:0x0080, B:28:0x0087, B:30:0x0095, B:31:0x0099), top: B:42:0x0063 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.pad_api.model.PadLandingTaskResponse> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper$getTaskInfo$1
            if (r0 == 0) goto L29
            r6 = r13
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper$getTaskInfo$1 r6 = (com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper$getTaskInfo$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L29
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            r7 = 0
            if (r0 == 0) goto L37
            if (r0 != r4) goto L2f
            java.lang.Object r3 = r6.L$1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r5 = r6.L$0
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper r5 = (com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper) r5
            goto L63
        L29:
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper$getTaskInfo$1 r6 = new com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper$getTaskInfo$1
            r6.<init>(r12, r13)
            goto L12
        L2f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L37:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "task_info"
            r1.append(r0)     // Catch: java.lang.Exception -> La6
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = r0.getCurUserId()     // Catch: java.lang.Exception -> La6
            r1.append(r0)     // Catch: java.lang.Exception -> La6
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> La6
            com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper$PadLandingApi r0 = com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper.LJ     // Catch: java.lang.Exception -> La6
            r6.L$0 = r12     // Catch: java.lang.Exception -> La6
            r6.L$1 = r3     // Catch: java.lang.Exception -> La6
            r6.label = r4     // Catch: java.lang.Exception -> La6
            java.lang.Object r2 = r0.getPadLandingTask(r6)     // Catch: java.lang.Exception -> La6
            if (r2 != r5) goto L61
            return r5
        L61:
            r5 = r12
            goto L66
        L63:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> La4
        L66:
            com.ss.android.ugc.aweme.pad_api.model.PadLandingTaskResponse r2 = (com.ss.android.ugc.aweme.pad_api.model.PadLandingTaskResponse) r2     // Catch: java.lang.Exception -> La4
            int r0 = r2.getStatus_code()     // Catch: java.lang.Exception -> La4
            if (r0 != 0) goto L78
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper.LIZIZ     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r2)     // Catch: java.lang.Exception -> La4
            r1.storeString(r3, r0)     // Catch: java.lang.Exception -> La4
            return r2
        L78:
            com.bytedance.keva.Keva r0 = com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper.LIZIZ     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = r0.getString(r3, r7)     // Catch: java.lang.Exception -> La4
            if (r1 == 0) goto L87
            java.lang.Class<com.ss.android.ugc.aweme.pad_api.model.PadLandingTaskResponse> r0 = com.ss.android.ugc.aweme.pad_api.model.PadLandingTaskResponse.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> La4
            return r0
        L87:
            int r0 = r2.getStatus_code()     // Catch: java.lang.Exception -> La4
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> La4
            com.ss.android.ugc.aweme.pad_api.model.PadLandingTask r0 = r2.getPadLandingInfo()     // Catch: java.lang.Exception -> La4
            if (r0 == 0) goto La1
            java.lang.String r8 = r0.getId()     // Catch: java.lang.Exception -> La4
        L99:
            r11 = 26
            r9 = r7
            r10 = r7
            LIZLLL(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> La4
            goto La3
        La1:
            r8 = r7
            goto L99
        La3:
            return r7
        La4:
            r4 = move-exception
            goto La8
        La6:
            r4 = move-exception
            r5 = r12
        La8:
            java.lang.String r3 = "c.s.a.u.aw.pad.lan19.pad22"
            java.lang.String r2 = "gtai"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r4.getMessage()
            java.lang.String r0 = "PadLandingTaskHelper"
            X.C109X.LIZJ(r0, r4)
            r0 = -1
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r2 = r4.getMessage()
            r6 = 28
            r0 = r5
            r3 = r7
            r4 = r7
            r5 = r7
            LIZLLL(r0, r1, r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZ(long j, boolean z, boolean z2) {
        ALog.i("PadLandingTaskHelper", "checkLandingTask");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PadLandingTaskHelper$checkLandingTask$1(j, z2, z, null), 3, null);
    }

    public static void LIZLLL(PadLandingTaskHelper padLandingTaskHelper, Integer num, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            num = 0;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        padLandingTaskHelper.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_code", num);
        eventMapBuilderNewBuilder.appendParam("task_id", str2);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
        eventMapBuilderNewBuilder.appendParam("intercept_type", str3);
        eventMapBuilderNewBuilder.appendParam("scheme_error_msg", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_landing_task_open", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper", "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper", "mobLandingTask", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
