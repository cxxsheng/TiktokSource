package com.ss.android.ugc.aweme.account.region;

import O.O;
import X.C799130VGi;
import X.C799140VGj;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.region.AccountOverseaLoginConfigKeva;
import com.ss.android.ugc.aweme.account.region.FetchOverseaLoginConfigTask;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class FetchOverseaLoginConfigTask implements LegoTask {
    public static final FetchOverseaLoginConfigTask a = new FetchOverseaLoginConfigTask();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.region.FetchOverseaLoginConfigTask$run$1", f = "FetchOverseaLoginConfigTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.region.FetchOverseaLoginConfigTask$run$1, reason: invalid class name */
    /* loaded from: classes13.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object objFromJson = null;
                try {
                    Keva keva = (Keva) AccountOverseaLoginConfigKeva.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(keva, "<get-keva>(...)");
                    String string = keva.getString("config", "");
                    if (string != null) {
                        try {
                            if (!StringsKt__StringsKt.isBlank(string)) {
                                objFromJson = GsonUtil.getGson().fromJson(string, new TypeToken<C799140VGj>() { // from class: X.0Uxb
                                }.getType());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.region.AccountOverseaLoginConfigKeva", "getValidCacheConfig", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.w("CommonKevaUtils", O.C("can not read or parse data to ", C799140VGj.class.getSimpleName(), ", content=", string), e);
                        }
                    }
                    C799140VGj c799140VGj = (C799140VGj) objFromJson;
                    if (c799140VGj != null) {
                        long j = ((Keva) AccountOverseaLoginConfigKeva.LIZ.getValue()).getLong("save_time_seconds", 0L);
                        if (j > 0) {
                            if (TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - j <= c799140VGj.LIZ()) {
                                C799130VGi.LIZ = c799140VGj;
                                return Unit.INSTANCE;
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.region.AccountOverseaLoginConfigKeva", "getValidCacheConfig", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                BDAccountDelegate.getCommonRequestProxy().LJI("/passport/login/env/", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sub_channel", AppContextManager.INSTANCE.getSubChannel())), new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uxc
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) {
                        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        if (commonRequestResponse != null && commonRequestResponse.data != null) {
                            try {
                                Gson gson = GsonUtil.getGson();
                                JSONObject jSONObject = commonRequestResponse.data;
                                if (jSONObject != null) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                }
                                C799140VGj config = (C799140VGj) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C799140VGj.class);
                                FetchOverseaLoginConfigTask.a.getClass();
                                C799130VGi.LIZ = config;
                                Lazy lazy = AccountOverseaLoginConfigKeva.LIZ;
                                Intrinsics.checkNotNull(config);
                                Intrinsics.checkNotNullParameter(config, "config");
                                Lazy lazy2 = AccountOverseaLoginConfigKeva.LIZ;
                                ((Keva) lazy2.getValue()).storeString("config", GsonProtectorUtils.toJson(GsonUtil.getGson(), config));
                                ((Keva) lazy2.getValue()).storeLong("save_time_seconds", TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.region.FetchOverseaLoginConfigTask$run$1$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                AccountLog.LIZLLL("AccountRegionTask", th);
                            }
                        }
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
