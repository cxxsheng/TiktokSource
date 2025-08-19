package com.ss.android.ugc.aweme.social.camera.text.component;

import X.C0GYR;
import X.C0R66;
import X.C1G59;
import X.C2252381Cz3;
import X.C421890GZk;
import X.C680160QfL;
import X.C680170QfM;
import X.C756860Tfl;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC421850GZg;
import X.InterfaceC421950GZq;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextBgFileUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes2.dex */
public final class InfiniSocialTextPreOpenComponent extends LogicComponent<InterfaceC421850GZg> implements InterfaceC421850GZg, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public EnterTextOption d;
    public AwemeDraft e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextPreOpenComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.SHOOT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        prepare();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialTextPreOpenComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSocialTextPreOpenComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC421850GZg
    public final void prepare() {
        LifecycleOwner lifecycleOwnerLJIIIIZZ;
        LifecycleCoroutineScope lifecycleScope;
        ComponentActivity componentActivity = (ComponentActivity) this.b.getValue(this, f[0]);
        if (componentActivity == null || (lifecycleOwnerLJIIIIZZ = C0R66.LJIIIIZZ(this.a, componentActivity)) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJIIIIZZ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // X.InterfaceC421850GZg
    public final boolean r01() {
        String shootWay;
        EditReportModel editReportModel;
        Boolean inMainShoot;
        String str;
        String enterFrom;
        String str2;
        Boolean inMainShoot2;
        Creation creation;
        FeatureConfig featureConfig;
        EditReportModel editReportModel2;
        String shootWay2;
        EditReportModel editReportModel3;
        Creation creation2;
        FeatureConfig featureConfig2;
        boolean z = false;
        Activity activity = (Activity) this.b.getValue(this, f[0]);
        if (activity == null) {
            return false;
        }
        AwemeDraft awemeDraft = this.e;
        EnterTextOption enterTextOption = this.d;
        if (enterTextOption == EnterTextOption.Direct) {
            C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
            C1G59.LJIILIIL(c756860Tfl, "InfiniSocialTextPreOpenComponent, tryEnterText success use enterTextDirect way");
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (shortVideoContext != null && (creation2 = shortVideoContext.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null) {
                inMainShoot = featureConfig2.getInMainShoot();
            } else {
                inMainShoot = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InfiniSocialTextPreOpenComponent, show enter normal, inMainShoot = ");
            sb.append(inMainShoot);
            sb.append(", creationId = ");
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            if (shortVideoContext2 != null) {
                str = shortVideoContext2.F;
            } else {
                str = null;
            }
            sb.append(str);
            C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
            InterfaceC421950GZq interfaceC421950GZqLIZJ = C2252381Cz3.LIZIZ.LIZJ();
            ShortVideoContext shortVideoContext3 = getShortVideoContext();
            String str3 = "";
            if (shortVideoContext3 == null || (editReportModel3 = shortVideoContext3.getEditReportModel()) == null || (enterFrom = editReportModel3.getEnterFrom()) == null) {
                enterFrom = "";
            }
            ShortVideoContext shortVideoContext4 = getShortVideoContext();
            if (shortVideoContext4 != null && (editReportModel2 = shortVideoContext4.getEditReportModel()) != null && (shootWay2 = editReportModel2.getShootWay()) != null) {
                str3 = shootWay2;
            }
            ShortVideoContext shortVideoContext5 = getShortVideoContext();
            if (shortVideoContext5 != null) {
                str2 = shortVideoContext5.F;
            } else {
                str2 = null;
            }
            ShortVideoContext shortVideoContext6 = getShortVideoContext();
            if (shortVideoContext6 != null && (creation = shortVideoContext6.U6) != null && (featureConfig = creation.getFeatureConfig()) != null) {
                inMainShoot2 = featureConfig.getInMainShoot();
            } else {
                inMainShoot2 = null;
            }
            interfaceC421950GZqLIZJ.LJI(activity, new C421890GZk(str3, enterFrom, str2, inMainShoot2));
        } else if (awemeDraft != null && enterTextOption == EnterTextOption.Recover_Edit) {
            C1G59.LJIILIIL(C756860Tfl.LIZIZ, "InfiniSocialTextPreOpenComponent, tryEnterText success use enterEditPageByDraft way");
            ShortVideoContext shortVideoContext7 = getShortVideoContext();
            if (shortVideoContext7 != null && (editReportModel = shortVideoContext7.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            C0GYR.LIZIZ(activity, awemeDraft, shootWay);
        } else {
            C1G59.LJIILIIL(C756860Tfl.LIZIZ, "InfiniSocialTextPreOpenComponent, tryEnterText fail");
            this.d = EnterTextOption.Unknown;
            this.e = null;
            return z;
        }
        z = true;
        this.d = EnterTextOption.Unknown;
        this.e = null;
        return z;
    }

    public InfiniSocialTextPreOpenComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, FragmentActivity.class);
        this.c = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.d = EnterTextOption.Unknown;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextPreOpenComponent$prepare$1", f = "InfiniSocialTextPreOpenComponent.kt", i = {}, l = {91, 93}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextPreOpenComponent$prepare$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InfiniSocialTextPreOpenComponent.this.new AnonymousClass1(continuation);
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
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare launch default thread = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            log.d("InfiniSocialTextPreOpenComponent", StringBuilderCache.release(sb));
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            C03781 c03781 = new C03781(InfiniSocialTextPreOpenComponent.this, null);
            this.label = 2;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, c03781, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextPreOpenComponent$prepare$1$1", f = "InfiniSocialTextPreOpenComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextPreOpenComponent$prepare$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C03781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ InfiniSocialTextPreOpenComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03781(InfiniSocialTextPreOpenComponent infiniSocialTextPreOpenComponent, Continuation<? super C03781> continuation) {
                super(2, continuation);
                this.this$0 = infiniSocialTextPreOpenComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03781(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String strLIZIZ;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    if (!SocialTextBgFileUtil.LIZ()) {
                        C2252381Cz3.LIZIZ.LIZJ().LJII("");
                        InfiniSocialTextPreOpenComponent infiniSocialTextPreOpenComponent = this.this$0;
                        Context context = (Context) infiniSocialTextPreOpenComponent.b.getValue(infiniSocialTextPreOpenComponent, InfiniSocialTextPreOpenComponent.f[0]);
                        if (context != null) {
                            SocialTextBgFileUtil.LIZIZ(context);
                        }
                        if (!SocialTextBgFileUtil.LIZ()) {
                            C2252381Cz3.LIZIZ.LIZJ().LJII("");
                        }
                    }
                    Pair pairLIZ = C0GYR.LIZ();
                    this.this$0.e = (AwemeDraft) pairLIZ.getFirst();
                    this.this$0.d = (EnterTextOption) pairLIZ.getSecond();
                    C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InfiniSocialTextPreOpenComponent, prepare call recoverDraft = ");
                    AwemeDraft awemeDraft = this.this$0.e;
                    if (awemeDraft != null) {
                        strLIZIZ = awemeDraft.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    sb.append(strLIZIZ);
                    sb.append(", enterOption = ");
                    sb.append(this.this$0.d);
                    C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
