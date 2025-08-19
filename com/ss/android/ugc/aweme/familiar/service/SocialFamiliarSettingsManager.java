package com.ss.android.ugc.aweme.familiar.service;

import X.C800102xg;
import X.InterfaceC1678410tfY;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class SocialFamiliarSettingsManager implements InterfaceC1678410tfY {
    public static final SocialFamiliarSettingsManager LIZ = new SocialFamiliarSettingsManager();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("social_familiar_settings", 1);
    public static SocialFamiliarSettingData LIZJ;

    static {
        Lego lego = Lego.INSTANCE;
        if (!lego.isBootFinish()) {
            lego.transaction().add(new LegoTask() { // from class: com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager.2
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
                public final int targetProcess() {
                    return 1;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    SocialFamiliarSettingsManager.LIZ.get();
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    @Override // X.InterfaceC1678410tfY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData get() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData r0 = com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager.LIZJ
            if (r0 != 0) goto L57
            com.bytedance.keva.Keva r2 = com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager.LIZIZ
            java.lang.String r0 = "keva"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.String r0 = "<get-key>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = ""
            java.lang.String r6 = r2.getString(r1, r0)
            r5 = 0
            if (r6 == 0) goto L50
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L39
            if (r0 != 0) goto L50
            X.0LTR r0 = new X.0LTR     // Catch: java.lang.Exception -> L39
            r0.<init>()     // Catch: java.lang.Exception -> L39
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L39
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L39
            java.lang.Object r0 = r1.fromJson(r6, r0)     // Catch: java.lang.Exception -> L39
            goto L51
        L39:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fa.se.SocialFamiliarSettingsManager"
            java.lang.String r0 = "getFromDisk"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "can not read or parse data to SocialFamiliarSettingData, content="
            java.lang.String r1 = O.O.C(r0, r6)
            java.lang.String r0 = "CommonKevaUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L50:
            r0 = r5
        L51:
            com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData r0 = (com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData) r0
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager.LIZJ = r0
        L57:
            return r0
        L58:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager.get():com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager$1", f = "SocialFamiliarSettingsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager$1, reason: invalid class name */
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
                SocialFamiliarSettingsManager.LIZ.get();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static void LIZJ(SocialFamiliarSettingData socialFamiliarSettingData) {
        if (socialFamiliarSettingData == null) {
            return;
        }
        LIZJ = socialFamiliarSettingData;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SocialFamiliarSettingsManager$update$2(socialFamiliarSettingData, null), 3, null);
    }

    @Override // X.InterfaceC1678410tfY
    public final void LIZIZ(Function1<? super SocialFamiliarSettingData, SocialFamiliarSettingData> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SocialFamiliarSettingData socialFamiliarSettingData = get();
        if (socialFamiliarSettingData != null) {
            LIZJ(block.invoke(socialFamiliarSettingData));
        }
    }

    @Override // X.InterfaceC1678410tfY
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
        LIZJ(socialFamiliarSettingData);
        ISocialCommonBusinessInnerService.LIZ.getClass();
        Iterator it = C800102xg.LIZ().iterator();
        while (it.hasNext()) {
            ((ISocialCommonBusinessInnerService) it.next()).LJIIL(socialFamiliarSettingData);
        }
    }
}
