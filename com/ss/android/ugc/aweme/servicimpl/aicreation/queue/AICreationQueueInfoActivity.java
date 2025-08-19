package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C06TN;
import X.C0GF6;
import X.C0GGU;
import X.C0GJ7;
import X.C0GJP;
import X.C0GOE;
import X.C0HQ8;
import X.C0RXU;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C417470GIk;
import X.C418230GLi;
import X.C418540GMn;
import X.C500380Jd3;
import X.C532640Knz;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueMobParams;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.property.AICreationAIProcessForOldPath;
import com.ss.android.ugc.aweme.property.AICreationLoraQueryInQueuePage;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueDialog;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.ALambdaS997S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity extends AmeSSActivity {
    public static final /* synthetic */ int w = 0;
    public AICreationQueueDialog a;
    public AICreationQueueMobParams c;
    public Effect d;
    public AICreationLoraCustomBusinessParams e;
    public LoraUgcPrompt f;
    public boolean g;
    public String h;
    public String i;
    public String j;
    public long k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C417470GIk f12267m;
    public String n;
    public String o;
    public String p;
    public Job q;
    public Long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public ShortVideoContext f12268t;
    public ArrayList<String> u;
    public String b = "";
    public final C0GGU v = new CoroutineExceptionHandler() { // from class: X.0GGU
        @Override // kotlin.coroutines.CoroutineContext.Element
        public final CoroutineContext.Key<?> getKey() {
            return CoroutineExceptionHandler.Key;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
            return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
            return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext plus(CoroutineContext coroutineContext) {
            return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public final void handleException(CoroutineContext context, Throwable exception) {
            int i;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(exception, "exception");
            if (exception instanceof UploadTaskException) {
                final AICreationQueueInfoActivity aICreationQueueInfoActivity = this.a;
                TimonTransmit.android_app_Activity_runOnUiThread(aICreationQueueInfoActivity, new Runnable() { // from class: X.0GKu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AICreationQueueDialog aICreationQueueDialog = aICreationQueueInfoActivity.a;
                        if (aICreationQueueDialog != null) {
                            aICreationQueueDialog.setQueueState(QueueState.Failed, null, true);
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lora queue failed, errorCode=");
                UploadTaskException uploadTaskException = (UploadTaskException) exception;
                sb.append(uploadTaskException.getErrorCode());
                C1G59.LJII(c1776250wDM, "ai_creation_async", StringBuilderCache.release(sb));
                AICreationQueueInfoActivity aICreationQueueInfoActivity2 = this.a;
                if (aICreationQueueInfoActivity2.g) {
                    i = 5;
                } else {
                    i = 3;
                }
                long j = aICreationQueueInfoActivity2.k;
                String effectId = uploadTaskException.getEffectId();
                int errorCode = uploadTaskException.getErrorCode();
                AICreationQueueStateHandlerKt.LJFF(false, Long.valueOf(j), null, effectId, i, Integer.valueOf(errorCode), uploadTaskException.getErrorMsg(), this.a.l);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final ShortVideoContext j4() {
        ShortVideoContext shortVideoContextLIZIZ = this.f12268t;
        if (shortVideoContextLIZIZ == null) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("key_short_video_context");
            if (parcelableExtra instanceof ShortVideoContext) {
                shortVideoContextLIZIZ = (ShortVideoContext) parcelableExtra;
            } else {
                shortVideoContextLIZIZ = null;
            }
            if (shortVideoContextLIZIZ == null) {
                Intent intent = new Intent();
                intent.putExtra("restore", 0);
                shortVideoContextLIZIZ = C0RXU.LIZIZ(intent);
                Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
            }
            String str = shortVideoContextLIZIZ.F;
            if (str == null || str.length() == 0) {
                shortVideoContextLIZIZ.LJJJJZI(C500380Jd3.LIZ());
            }
            this.f12268t = shortVideoContextLIZIZ;
        }
        return shortVideoContextLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        long jLIZ;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        String str = this.h;
        Long l = this.r;
        if (str != null && str.length() != 0 && l != null) {
            if (l.longValue() > AICreationLoraQueryInQueuePage.LIZIZ()) {
                jLIZ = l.longValue() - AICreationLoraQueryInQueuePage.LIZIZ();
            } else {
                jLIZ = AICreationLoraQueryInQueuePage.LIZ();
            }
            o4(jLIZ, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueInfoActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueInfoActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean d4() {
        boolean z;
        boolean z2;
        EditReportModel editReportModel;
        String shootWay;
        IExternalExperimentService experimentService;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) != null && experimentService.LL()) {
            z = true;
        } else {
            z = false;
        }
        ShortVideoContext shortVideoContext = this.f12268t;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null && (shootWay = editReportModel.getShootWay()) != null && (Intrinsics.areEqual(shootWay, "im_mango") || Intrinsics.areEqual(shootWay, "detail_page_sticker_shoot") || Intrinsics.areEqual(shootWay, "sticker_shoot"))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C532640Knz c532640Knz;
        super.onDestroy();
        C06TN.LIZ(this.a);
        this.a = null;
        C417470GIk c417470GIk = this.f12267m;
        if (c417470GIk != null && (c532640Knz = c417470GIk.LIZJ) != null) {
            c532640Knz.LIZ();
        }
        AICreationLoraPreUpload.LIZ.getClass();
        AICreationLoraPreUpload.LIZIZ();
        String str = this.n;
        if (str != null && str.length() != 0 && C0HQ8.LJIILL(this.n)) {
            C0HQ8.LJII(this.n);
        }
        String str2 = this.o;
        if (str2 != null && str2.length() != 0 && C0HQ8.LJIILL(this.o)) {
            C0HQ8.LJII(this.o);
        }
        Job job = this.q;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.q = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String code;
        String str;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams;
        String enterFrom;
        String shootWay;
        String shootEnterFrom;
        String tabName;
        String strLJIIJ;
        QueueState queueState;
        super.finish();
        overridePendingTransition(0, 0);
        AICreationQueueDialog aICreationQueueDialog = this.a;
        if (aICreationQueueDialog != null && (queueState = aICreationQueueDialog.getQueueState()) != null) {
            code = queueState.getCode();
        } else {
            code = null;
        }
        if (Intrinsics.areEqual(code, "3002467")) {
            ShortVideoContext shortVideoContextJ4 = j4();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//tools/ai_creation/add/lora/custom");
            smartRouteBuildRoute.withParam("is_internal", true);
            smartRouteBuildRoute.withParam("type", "lora_custom");
            AICreationQueueMobParams aICreationQueueMobParams = this.c;
            if (aICreationQueueMobParams != null) {
                str = aICreationQueueMobParams.l;
            } else {
                str = null;
            }
            smartRouteBuildRoute.withParam("aigc_create_way", str);
            AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams2 = this.e;
            if (aICreationLoraCustomBusinessParams2 != null) {
                aICreationLoraCustomBusinessParams = new AICreationLoraCustomBusinessParams(aICreationLoraCustomBusinessParams2.a, null, aICreationLoraCustomBusinessParams2.c, true, true, null, aICreationLoraCustomBusinessParams2.g, aICreationLoraCustomBusinessParams2.h, aICreationLoraCustomBusinessParams2.i, aICreationLoraCustomBusinessParams2.j, aICreationLoraCustomBusinessParams2.k, aICreationLoraCustomBusinessParams2.l, aICreationLoraCustomBusinessParams2.f8550m);
            } else {
                aICreationLoraCustomBusinessParams = null;
            }
            if (!(aICreationLoraCustomBusinessParams instanceof Parcelable)) {
                aICreationLoraCustomBusinessParams = null;
            }
            smartRouteBuildRoute.withParam("lora_custom_params", aICreationLoraCustomBusinessParams);
            EditReportModel editReportModel = shortVideoContextJ4.getEditReportModel();
            if (editReportModel != null) {
                enterFrom = editReportModel.getEnterFrom();
            } else {
                enterFrom = null;
            }
            smartRouteBuildRoute.withParam("enter_from", enterFrom);
            EditReportModel editReportModel2 = shortVideoContextJ4.getEditReportModel();
            if (editReportModel2 != null) {
                shootWay = editReportModel2.getShootWay();
            } else {
                shootWay = null;
            }
            smartRouteBuildRoute.withParam("shoot_way", shootWay);
            EditReportModel editReportModel3 = shortVideoContextJ4.getEditReportModel();
            if (editReportModel3 != null) {
                shootEnterFrom = editReportModel3.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            smartRouteBuildRoute.withParam("shoot_enter_from", shootEnterFrom);
            smartRouteBuildRoute.withParam("shoot_mode", shortVideoContextJ4.x2);
            smartRouteBuildRoute.withParam("creation_id", shortVideoContextJ4.F);
            smartRouteBuildRoute.withParam("key_short_video_context", shortVideoContextJ4);
            AICreationQueueMobParams aICreationQueueMobParams2 = this.c;
            if (aICreationQueueMobParams2 != null) {
                tabName = aICreationQueueMobParams2.getTabName();
            } else {
                tabName = null;
            }
            smartRouteBuildRoute.withParam("ai_creation_queue_tab_name", tabName);
            Effect effect = this.d;
            if (effect == null || (strLJIIJ = C418540GMn.LJIIJ(effect)) == null) {
                strLJIIJ = "lora_ai_ugc";
            }
            smartRouteBuildRoute.withParam("aigc_type", strLJIIJ);
            smartRouteBuildRoute.open();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$2", f = "AICreationQueueInfoActivity.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AICreationQueueInfoActivity.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AICreationQueueInfoActivity aICreationQueueInfoActivity = AICreationQueueInfoActivity.this;
                this.label = 1;
                if (aICreationQueueInfoActivity.h4(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$3", f = "AICreationQueueInfoActivity.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AICreationQueueInfoActivity.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AICreationQueueInfoActivity aICreationQueueInfoActivity = AICreationQueueInfoActivity.this;
                this.label = 1;
                if (aICreationQueueInfoActivity.h4(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$4", f = "AICreationQueueInfoActivity.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AICreationQueueInfoActivity.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AICreationQueueInfoActivity aICreationQueueInfoActivity = AICreationQueueInfoActivity.this;
                this.label = 1;
                if (aICreationQueueInfoActivity.h4(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$5", f = "AICreationQueueInfoActivity.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$onCreate$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AICreationQueueInfoActivity.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AICreationQueueInfoActivity aICreationQueueInfoActivity = AICreationQueueInfoActivity.this;
                this.label = 1;
                if (aICreationQueueInfoActivity.h4(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h4(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$1
            r8 = r13
            if (r0 == 0) goto Lb1
            r12 = r14
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$1 r12 = (com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb1
            int r2 = r2 - r1
            r12.label = r2
        L13:
            java.lang.Object r2 = r12.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r5 = 2
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L30
            if (r0 == r1) goto L28
            if (r0 != r5) goto Lb8
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            return r2
        L28:
            java.lang.Object r3 = r12.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity r3 = (com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity) r3
            kotlin.ResultKt.throwOnFailure(r2)
            goto L8b
        L30:
            kotlin.ResultKt.throwOnFailure(r2)
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationUgcLoraHelper r7 = com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationUgcLoraHelper.LIZ
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r8.d
            if (r0 == 0) goto L88
            java.util.List r0 = r0.getCovers()
            if (r0 == 0) goto L88
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.effectmanager.common.model.UrlModel r0 = (com.ss.android.ugc.effectmanager.common.model.UrlModel) r0
            if (r0 == 0) goto L88
            java.util.List r9 = r0.getUrl_list()
        L4b:
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams r0 = r8.e
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse r0 = r0.a
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = r0.getModel()
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r0.getCoverImpl()
            if (r0 == 0) goto L86
            java.util.List r10 = r0.getUrlListImpl()
        L63:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            X.0TIK r0 = r0.getCurrentUser()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAvatarMedium()
            if (r0 == 0) goto L84
            java.util.List r11 = r0.getUrlList()
        L79:
            r12.L$0 = r8
            r12.label = r1
            java.lang.Object r2 = r7.LIZJ(r8, r9, r10, r11, r12)
            if (r2 != r6) goto L8a
            return r6
        L84:
            r11 = r4
            goto L79
        L86:
            r10 = r4
            goto L63
        L88:
            r9 = r4
            goto L4b
        L8a:
            r3 = r8
        L8b:
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r0 = r2.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r2.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            r3.o = r0
            r3.n = r2
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$2 r0 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$2
            r0.<init>(r2, r3, r4)
            r12.L$0 = r4
            r12.label = r5
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r12)
            if (r2 != r6) goto L27
            return r6
        Lb1:
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$1 r12 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$1
            r12.<init>(r8, r14)
            goto L13
        Lb8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity.h4(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AICreationQueueMobParams aICreationQueueMobParams;
        Float fValueOf;
        String value;
        Effect effect;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams;
        Boolean boolValueOf;
        long jLIZ;
        IBenchmarkService iBenchmarkServiceBenchmarkService;
        String name = AICreationQueueInfoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        AICreationQueueInfoActivity aICreationQueueInfoActivity = this;
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(aICreationQueueInfoActivity.getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(aICreationQueueInfoActivity, 1);
        }
        aICreationQueueInfoActivity.overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(aICreationQueueInfoActivity, R.layout.__res_0x7f0d02bc);
        aICreationQueueInfoActivity.e = (AICreationLoraCustomBusinessParams) aICreationQueueInfoActivity.getIntent().getParcelableExtra("lora_custom_params");
        LoraUgcPrompt loraUgcPrompt = (LoraUgcPrompt) aICreationQueueInfoActivity.getIntent().getParcelableExtra("lora_preset_keywords");
        if (loraUgcPrompt == null) {
            AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams2 = aICreationQueueInfoActivity.e;
            if (aICreationLoraCustomBusinessParams2 != null) {
                loraUgcPrompt = aICreationLoraCustomBusinessParams2.b;
            } else {
                loraUgcPrompt = null;
            }
        }
        aICreationQueueInfoActivity.f = loraUgcPrompt;
        aICreationQueueInfoActivity.g = aICreationQueueInfoActivity.getIntent().getBooleanExtra("is_lora_ugc", false);
        aICreationQueueInfoActivity.h = aICreationQueueInfoActivity.getIntent().getStringExtra("ai_creation_queue_task_id");
        aICreationQueueInfoActivity.s = System.currentTimeMillis();
        String stringExtra = aICreationQueueInfoActivity.getIntent().getStringExtra("ai_creation_queue_image_path");
        if (stringExtra == null) {
            stringExtra = "";
        }
        aICreationQueueInfoActivity.b = stringExtra;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queue image path = ");
        sb.append(aICreationQueueInfoActivity.b);
        C1G59.LJIILJJIL(c1776250wDM, "ai_creation_async", StringBuilderCache.release(sb));
        aICreationQueueInfoActivity.d = (Effect) aICreationQueueInfoActivity.getIntent().getParcelableExtra("ai_creation_queue_effect");
        long longExtra = aICreationQueueInfoActivity.getIntent().getLongExtra("ai_creation_queue_waiting_time", 60000L);
        aICreationQueueInfoActivity.r = Long.valueOf(longExtra);
        String stringExtra2 = aICreationQueueInfoActivity.getIntent().getStringExtra("ai_creation_queue_waiting_time_tip");
        Parcelable parcelableExtra = aICreationQueueInfoActivity.getIntent().getParcelableExtra("ai_creation_queue_mob_params");
        if (parcelableExtra instanceof AICreationQueueMobParams) {
            aICreationQueueMobParams = (AICreationQueueMobParams) parcelableExtra;
        } else {
            aICreationQueueMobParams = null;
        }
        aICreationQueueInfoActivity.c = aICreationQueueMobParams;
        aICreationQueueInfoActivity.i = aICreationQueueInfoActivity.getIntent().getStringExtra("ai_creation_queue_scene");
        String stringExtra3 = aICreationQueueInfoActivity.getIntent().getStringExtra("ai_creation_queue_sticker_id");
        ArrayList<AICreationLoraImageCheckResult> parcelableArrayListExtra = aICreationQueueInfoActivity.getIntent().getParcelableArrayListExtra("ai_creation_queue_check_result");
        List<String> stringArrayListExtra = aICreationQueueInfoActivity.getIntent().getStringArrayListExtra("ai_creation_queue_check_camera_uri_result");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iBenchmarkServiceBenchmarkService = orNull.benchmarkService()) != null) {
            fValueOf = Float.valueOf(iBenchmarkServiceBenchmarkService.getByteBenchDeviceScore());
        } else {
            fValueOf = null;
        }
        Effect effect2 = aICreationQueueInfoActivity.d;
        if (effect2 == null || (value = C418540GMn.LJIIJ(effect2)) == null) {
            if (aICreationQueueInfoActivity.g) {
                value = AIType.AIUGCLora.getValue();
            } else {
                value = null;
            }
        }
        aICreationQueueInfoActivity.j = value;
        aICreationQueueInfoActivity.u = aICreationQueueInfoActivity.getIntent().getStringArrayListExtra("model_id_list");
        String str = aICreationQueueInfoActivity.i;
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case 102976443:
                if (str.equals("limit")) {
                    aICreationQueueInfoActivity.n4(QueueState.CountLimit, null);
                    if (aICreationQueueInfoActivity.g) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(aICreationQueueInfoActivity.v)), null, null, aICreationQueueInfoActivity.new AnonymousClass5(null), 3, null);
                        break;
                    }
                }
                break;
            case 107944136:
                if (str.equals("query")) {
                    QueueState queueState = QueueState.Query;
                    queueState.setDescription(stringExtra2);
                    aICreationQueueInfoActivity.n4(queueState, Long.valueOf(longExtra));
                    String str2 = aICreationQueueInfoActivity.h;
                    if (str2 != null && str2.length() != 0) {
                        String str3 = aICreationQueueInfoActivity.h;
                        Intrinsics.checkNotNull(str3);
                        if (longExtra > AICreationLoraQueryInQueuePage.LIZIZ()) {
                            jLIZ = longExtra - AICreationLoraQueryInQueuePage.LIZIZ();
                        } else {
                            jLIZ = AICreationLoraQueryInQueuePage.LIZ();
                        }
                        aICreationQueueInfoActivity.o4(jLIZ, str3);
                    }
                    if (aICreationQueueInfoActivity.g && !C0HQ8.LJIILL(aICreationQueueInfoActivity.b)) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(aICreationQueueInfoActivity.v)), null, null, aICreationQueueInfoActivity.new AnonymousClass2(null), 3, null);
                        break;
                    }
                }
                break;
            case 1916701180:
                if (str.equals("ai_lora_create_model")) {
                    aICreationQueueInfoActivity.l = Boolean.TRUE;
                    if (stringExtra3 != null && stringExtra3.length() != 0) {
                        aICreationQueueInfoActivity.n4(QueueState.Waiting, null);
                        if (aICreationQueueInfoActivity.f12267m == null) {
                            aICreationQueueInfoActivity.f12267m = new C417470GIk(new ALambdaS997S0100000_9(aICreationQueueInfoActivity, 6), new ALambdaS946S0100000_9(aICreationQueueInfoActivity, 35));
                        }
                        aICreationQueueInfoActivity.k = System.currentTimeMillis();
                        if (!aICreationQueueInfoActivity.g || ((aICreationLoraCustomBusinessParams = aICreationQueueInfoActivity.e) != null && aICreationLoraCustomBusinessParams.e)) {
                            C417470GIk c417470GIk = aICreationQueueInfoActivity.f12267m;
                            if (c417470GIk != null) {
                                C417470GIk.LIZIZ(c417470GIk, stringExtra3, aICreationQueueInfoActivity.d, parcelableArrayListExtra, stringArrayListExtra, fValueOf, false, false, null, null, null, null, null, false, 8160);
                            }
                        } else if (((Boolean) AICreationAIProcessForOldPath.LIZ.getValue()).booleanValue()) {
                            aICreationQueueInfoActivity = aICreationQueueInfoActivity;
                            aICreationQueueInfoActivity.l4(stringExtra3, parcelableArrayListExtra, stringArrayListExtra, null, fValueOf);
                        } else {
                            C417470GIk c417470GIk2 = aICreationQueueInfoActivity.f12267m;
                            if (c417470GIk2 != null) {
                                Effect effect3 = aICreationQueueInfoActivity.d;
                                Boolean boolValueOf2 = Boolean.valueOf(aICreationQueueInfoActivity.g);
                                LoraUgcPrompt loraUgcPrompt2 = aICreationQueueInfoActivity.f;
                                AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams3 = aICreationQueueInfoActivity.e;
                                if (aICreationLoraCustomBusinessParams3 != null) {
                                    boolValueOf = Boolean.valueOf(aICreationLoraCustomBusinessParams3.d);
                                } else {
                                    boolValueOf = null;
                                }
                                C417470GIk.LIZIZ(c417470GIk2, stringExtra3, effect3, parcelableArrayListExtra, stringArrayListExtra, fValueOf, false, false, boolValueOf2, loraUgcPrompt2, boolValueOf, null, null, false, 7264);
                            }
                        }
                    } else {
                        aICreationQueueInfoActivity.n4(QueueState.Failed, null);
                    }
                    if (aICreationQueueInfoActivity.g) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(aICreationQueueInfoActivity.v)), null, null, aICreationQueueInfoActivity.new AnonymousClass3(null), 3, null);
                        break;
                    }
                }
                break;
            case 1922411652:
                if (str.equals("ai_lora_create_style")) {
                    Boolean bool = Boolean.FALSE;
                    aICreationQueueInfoActivity.l = bool;
                    int i = 5;
                    if (aICreationQueueInfoActivity.g) {
                        aICreationQueueInfoActivity.n4(QueueState.Waiting, null);
                        if (!aICreationQueueInfoActivity.g) {
                            i = 3;
                        }
                        AICreationQueueStateHandlerKt.LJII(i, bool, stringExtra3);
                        aICreationQueueInfoActivity.k = System.currentTimeMillis();
                        if (((Boolean) AICreationAIProcessForOldPath.LIZ.getValue()).booleanValue()) {
                            aICreationQueueInfoActivity = aICreationQueueInfoActivity;
                            aICreationQueueInfoActivity.l4(stringExtra3, null, null, null, fValueOf);
                        } else {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(aICreationQueueInfoActivity.v)), null, null, new AICreationQueueInfoActivity$handleLoraUgcCreateStyle$1(aICreationQueueInfoActivity, stringExtra3, fValueOf, null), 3, null);
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(aICreationQueueInfoActivity.v)), null, null, aICreationQueueInfoActivity.new AnonymousClass4(null), 3, null);
                        break;
                    } else if (stringExtra3 != null && stringExtra3.length() != 0) {
                        aICreationQueueInfoActivity.n4(QueueState.Waiting, null);
                        if (!aICreationQueueInfoActivity.g) {
                            i = 3;
                        }
                        AICreationQueueStateHandlerKt.LJII(i, bool, stringExtra3);
                        aICreationQueueInfoActivity.k = System.currentTimeMillis();
                        if (((Boolean) AICreationAIProcessForOldPath.LIZ.getValue()).booleanValue() && (effect = aICreationQueueInfoActivity.d) != null && C418540GMn.LJJIIJ(effect)) {
                            aICreationQueueInfoActivity.l4(stringExtra3, null, null, aICreationQueueInfoActivity.u, fValueOf);
                            break;
                        } else {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(aICreationQueueInfoActivity.v)), null, null, new AICreationQueueInfoActivity$handleLoraCreateStyle$1(aICreationQueueInfoActivity, stringExtra3, fValueOf, null), 3, null);
                            break;
                        }
                    } else {
                        aICreationQueueInfoActivity.n4(QueueState.Failed, null);
                        break;
                    }
                }
                break;
        }
    }

    public static Object a4(final String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        AICreationEffectDownloader.LIZ.getClass();
        AICreationEffectDownloader.LJFF().LIZJ(CollectionsKt__CollectionsJVMKt.listOf(str), false, null, new IFetchEffectListListener() { // from class: X.0GGH
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                Continuation<Effect> continuation2 = safeContinuation;
                String str2 = str;
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                Object objCreateFailure = ResultKt.createFailure(new UploadTaskException.GetEffectException(str2, msg));
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                Object objFirstOrNull;
                List<Effect> list2 = list;
                if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                    Continuation<Effect> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(objFirstOrNull);
                    continuation2.resumeWith(objFirstOrNull);
                } else {
                    Continuation<Effect> continuation3 = safeContinuation;
                    Object objCreateFailure = ResultKt.createFailure(new UploadTaskException.GetEffectException(str, "effect null"));
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation3.resumeWith(objCreateFailure);
                }
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void n4(QueueState queueState, Object obj) {
        boolean z;
        List<AigcRefImageResource> list;
        String str = this.b;
        AICreationQueueMobParams aICreationQueueMobParams = this.c;
        Effect effect = this.d;
        LoraUgcPrompt loraUgcPrompt = this.f;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.e;
        if (aICreationLoraCustomBusinessParams != null && (list = aICreationLoraCustomBusinessParams.c) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        AICreationQueueDialog aICreationQueueDialog = new AICreationQueueDialog(this, str, aICreationQueueMobParams, effect, loraUgcPrompt, !z);
        this.a = aICreationQueueDialog;
        aICreationQueueDialog.setOnCancelViewListener(new C0GOE() { // from class: X.0GLk
            @Override // X.C0GOE
            public final void LIZ(View view, boolean z2) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.finish();
            }
        }, Boolean.TRUE);
        AICreationQueueDialog aICreationQueueDialog2 = this.a;
        if (aICreationQueueDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(aICreationQueueDialog2);
        }
        AICreationQueueDialog aICreationQueueDialog3 = this.a;
        if (aICreationQueueDialog3 != null) {
            aICreationQueueDialog3.setQueueState(queueState, obj, true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AICreationQueueInfoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void o4(long j, String str) {
        C418230GLi c418230GLi;
        C418230GLi c418230GLi2;
        if (!getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        if ((this.g && (c418230GLi2 = (C418230GLi) AICreationLoraQueryInQueuePage.LIZIZ.getValue()) != null && Intrinsics.areEqual(c418230GLi2.LIZIZ(), Boolean.TRUE)) || (!this.g && (c418230GLi = (C418230GLi) AICreationLoraQueryInQueuePage.LIZIZ.getValue()) != null && Intrinsics.areEqual(c418230GLi.LIZ(), Boolean.TRUE))) {
            this.q = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.v)), null, null, new AICreationQueueInfoActivity$startQueryTaskStatus$1(j, this, str, null), 3, null);
        }
    }

    public static Object Z3(AICreationQueueInfoActivity aICreationQueueInfoActivity, long j, String str, Continuation continuation) {
        aICreationQueueInfoActivity.getClass();
        return BuildersKt.withContext(Dispatchers.getMain(), new AICreationQueueInfoActivity$generateSuccess$2(aICreationQueueInfoActivity, j, true, str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0356 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0399 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec A[PHI: r3 r5 r11
      0x00ec: PHI (r3v9 java.lang.String) = (r3v8 java.lang.String), (r3v13 java.lang.String) binds: [B:37:0x00e9, B:20:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r5v8 java.lang.Integer) = (r5v7 java.lang.Integer), (r5v12 java.lang.Integer) binds: [B:37:0x00e9, B:20:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r11v6 int) = (r11v5 int), (r11v10 int) binds: [B:37:0x00e9, B:20:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0 A[PHI: r1 r3 r5 r11
      0x00f0: PHI (r1v23 java.lang.String) = (r1v22 java.lang.String), (r1v25 java.lang.String) binds: [B:40:0x00ed, B:23:0x00a4] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r3v10 java.lang.String) = (r3v9 java.lang.String), (r3v12 java.lang.String) binds: [B:40:0x00ed, B:23:0x00a4] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r5v9 java.lang.Integer) = (r5v8 java.lang.Integer), (r5v11 java.lang.Integer) binds: [B:40:0x00ed, B:23:0x00a4] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r11v7 int) = (r11v6 int), (r11v9 int) binds: [B:40:0x00ed, B:23:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0163 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0245 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c4(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse r29, com.ss.android.ugc.effectmanager.effect.model.Effect r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity.c4(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse, com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object X3(AICreationQueueInfoActivity aICreationQueueInfoActivity, Integer num, String str, Continuation continuation, int i) {
        boolean z;
        String str2 = str;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        aICreationQueueInfoActivity.getClass();
        return BuildersKt.withContext(Dispatchers.getMain(), new AICreationQueueInfoActivity$generateFailed$2(aICreationQueueInfoActivity, z, num, str2, null), continuation);
    }

    public static Object Y3(AICreationQueueInfoActivity aICreationQueueInfoActivity, Long l, String str, Continuation continuation, int i) {
        boolean z;
        String str2 = str;
        Long l2 = l;
        if ((i & 2) != 0) {
            l2 = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        aICreationQueueInfoActivity.getClass();
        return BuildersKt.withContext(Dispatchers.getMain(), new AICreationQueueInfoActivity$generateSameStyleRunning$2(aICreationQueueInfoActivity, l2, z, str2, null), continuation);
    }

    public final void l4(String str, ArrayList<AICreationLoraImageCheckResult> arrayList, List<String> list, List<String> list2, Float f) {
        String creationId;
        Boolean boolValueOf;
        List<AigcRefImageResource> list3;
        String str2;
        String string;
        boolean zBooleanValue;
        ArrayList arrayList2;
        AICreationLoraImageCheckResult next;
        String str3;
        String effectId;
        AICreationLoraImageCheckResult next2 = null;
        new C417470GIk(null, null);
        ShortVideoContext shortVideoContext = this.f12268t;
        if (shortVideoContext == null || (creationId = shortVideoContext.F) == null) {
            creationId = C500380Jd3.LIZ();
        }
        final Effect effect = this.d;
        String str4 = this.j;
        Boolean boolValueOf2 = Boolean.valueOf(this.g);
        LoraUgcPrompt loraUgcPrompt = this.f;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.e;
        if (aICreationLoraCustomBusinessParams != null) {
            boolValueOf = Boolean.valueOf(aICreationLoraCustomBusinessParams.d);
        } else {
            boolValueOf = null;
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams2 = this.e;
        if (aICreationLoraCustomBusinessParams2 != null) {
            list3 = aICreationLoraCustomBusinessParams2.c;
            str2 = aICreationLoraCustomBusinessParams2.g;
        } else {
            list3 = null;
            str2 = null;
        }
        final ALambdaS946S0100000_9 aLambdaS946S0100000_9 = new ALambdaS946S0100000_9(this, 36);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Lazy lazy = AIGCTaskProcessor.LIZ;
        if (f != null) {
            string = f.toString();
        } else {
            string = null;
        }
        Boolean bool = Boolean.FALSE;
        int size = 0;
        if (boolValueOf2 != null) {
            zBooleanValue = boolValueOf2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        AIGCUnifyLocalRequestParams aIGCUnifyLocalRequestParams = new AIGCUnifyLocalRequestParams(str, effect, str4, null, zBooleanValue, loraUgcPrompt, str2, list2, AigcMediaEnum.Image.getValue(), null, false, null);
        if (arrayList != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<AICreationLoraImageCheckResult> it = arrayList.iterator();
            while (it.hasNext()) {
                AICreationLoraImageCheckResult next3 = it.next();
                String str5 = next3.d;
                Iterator<AICreationLoraImageCheckResult> it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        double d = next2.g;
                        do {
                            AICreationLoraImageCheckResult next4 = it2.next();
                            double d2 = next4.g;
                            if (Double.compare(d, d2) > 0) {
                                next2 = next4;
                                d = d2;
                            }
                        } while (it2.hasNext());
                    }
                }
                arrayList2.add(new LoraAigcResource(str5, C0GJ7.LIZIZ(next3, list, next2)));
                next2 = null;
            }
            IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
            Integer numValueOf = Integer.valueOf(arrayList.size());
            if (list != null) {
                size = list.size();
            }
            Integer numValueOf2 = Integer.valueOf(size);
            Iterator<AICreationLoraImageCheckResult> it3 = arrayList.iterator();
            if (!it3.hasNext()) {
                next = null;
            } else {
                next = it3.next();
                if (it3.hasNext()) {
                    double d3 = next.g;
                    do {
                        AICreationLoraImageCheckResult next5 = it3.next();
                        double d4 = next5.g;
                        if (Double.compare(d3, d4) > 0) {
                            next = next5;
                            d3 = d4;
                        }
                    } while (it3.hasNext());
                }
            }
            AICreationLoraImageCheckResult aICreationLoraImageCheckResult = next;
            if (aICreationLoraImageCheckResult != null) {
                str3 = aICreationLoraImageCheckResult.i;
            } else {
                str3 = null;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<AICreationLoraImageCheckResult> it4 = arrayList.iterator();
            while (it4.hasNext()) {
                arrayList3.add(it4.next().i);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(ReportExperiment.MASK_REPORT), 31, null);
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            iAIGCMobServiceLJJLIIIJJIZ.LIZIZ(numValueOf, numValueOf2, str3, strJoinToString$default, 2, effectId);
        } else {
            arrayList2 = null;
        }
        String strLIZLLL = C0GJP.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = C0GJP.LIZIZ();
        }
        AIGCTaskProcessor.LJII(this, creationId, str, string, bool, boolValueOf, aIGCUnifyLocalRequestParams, arrayList2, list3, strLIZLLL, null, new C0GF6() { // from class: X.0GFK
            @Override // X.C0GF6
            public final void LIZ() {
            }

            @Override // X.C0GF6
            public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
            }

            @Override // X.C0GF6
            public final void LJ(AigcProcessResponse aigcProcessResponse) {
            }

            @Override // X.C0GF6
            public final void LJFF() {
            }

            @Override // X.C0GF6
            public final void LIZLLL(int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc) {
                AigcProcessResponse response;
                if (localAigcProcessResponse != null) {
                    response = localAigcProcessResponse.getResponse();
                } else {
                    response = null;
                }
                Function2<AigcProcessResponse, Effect, Unit> function2 = aLambdaS946S0100000_9;
                if (function2 != null) {
                    function2.invoke(response, effect);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x071f A[LOOP:2: B:248:0x0719->B:250:0x071f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k4(java.lang.String r100, int r101, java.lang.String r102, com.ss.android.ugc.effectmanager.effect.model.Effect r103, java.lang.String r104, kotlin.coroutines.Continuation<? super java.lang.Boolean> r105) {
        /*
            Method dump skipped, instructions count: 2039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity.k4(java.lang.String, int, java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
