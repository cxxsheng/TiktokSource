package com.ss.android.ugc.aweme.services;

import X.C0XNL;
import X.InterfaceC679930Qey;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1", f = "AIGCLoraServiceImpl.kt", i = {}, l = {568, 569}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, Context context, Ref.ObjectRef<Job> objectRef2, Continuation<? super AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1> continuation) {
        super(2, continuation);
        this.$loadingDialog = objectRef;
        this.$context = context;
        this.$job = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1(this.$loadingDialog, this.$context, this.$job, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1", f = "AIGCLoraServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, Context context, Ref.ObjectRef<Job> objectRef2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.$context = context;
            this.$job = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.$context, this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0Qey] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<InterfaceC679930Qey> objectRef = this.$loadingDialog;
                Context context = this.$context;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                final Ref.ObjectRef<Job> objectRef2 = this.$job;
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                creativeStyleProgressBuilder.LIZ.LIZJ = "加载中";
                creativeStyleProgressBuilder.LIZ.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public final void com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1__onClick$___twin___(View view) {
                        Job job = objectRef2.element;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                    }

                    public static void com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1 aIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1, view);
                        } else {
                            OperateMonitor.onClick(view, aIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1.getClass().getName());
                            com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1, view);
                        }
                    }

                    public static void com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1 aIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1, View view) {
                        String simpleName;
                        aIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1.com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(aIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1", "com_ss_android_ugc_aweme_services_AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$dialogJob$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                objectRef.element = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.show();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$loadingDialog, this.$context, this.$job, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
