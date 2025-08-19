package com.ss.android.ugc.aweme.social.camera.text.scene;

import X.AbstractC687310Qqs;
import X.AbstractC694000R3z;
import X.C0GR4;
import X.C0GX3;
import X.C0QW0;
import X.C0R40;
import X.C421870GZi;
import X.C429650GmG;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C701690RXo;
import X.C763150Tpu;
import X.InterfaceC421850GZg;
import X.InterfaceC421880GZj;
import X.InterfaceC429730GmO;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import Y.AObjectS286S0100000_16;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes2.dex */
public final class SocialTextScene extends AbstractC687310Qqs implements InterfaceC680210QfQ, C0GR4, InterfaceC429730GmO {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public CameraShootMode g;
    public final Lazy h;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.AbstractC687310Qqs
    public final String getTag() {
        return "SocialTextScene";
    }

    @Override // X.AbstractC687310Qqs
    public final void hide() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.d.getValue(this, i[2]);
    }

    public final void LLJJJ() {
        C701690RXo.LJ().LJI(C421870GZi.LIZ, C701690RXo.LJ().LIZJ);
        CameraShootMode cameraShootMode = this.g;
        if (cameraShootMode != null) {
            C0QW0 c0qw0 = C0QW0.LIZIZ;
            ObjectContainer objectContainer = this.a;
            Intrinsics.checkNotNull(cameraShootMode);
            c0qw0.LIZIZ(objectContainer, cameraShootMode);
        } else {
            C0QW0.LIZIZ.LIZIZ(this.a, CameraShootMode.SHOOT_MODE_PHOTO);
        }
        InterfaceC421850GZg interfaceC421850GZg = (InterfaceC421850GZg) this.f.getValue(this, i[4]);
        if (interfaceC421850GZg != null) {
            interfaceC421850GZg.prepare();
        }
    }

    @Override // X.AbstractC687310Qqs
    public final void show() {
        InterfaceC421850GZg interfaceC421850GZg = (InterfaceC421850GZg) this.f.getValue(this, i[4]);
        if (interfaceC421850GZg == null || !interfaceC421850GZg.r01()) {
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.h.getValue(), null, null, new SocialTextScene$enterTextDowngrade$1(this, null), 3, null);
        }
        C421870GZi.LIZ = C701690RXo.LJ().LIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialTextScene.class, "recordLogicCallbackApi", "getRecordLogicCallbackApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SocialTextScene.class, "activityCallbackRegisterApi", "getActivityCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SocialTextScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SocialTextScene.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SocialTextScene.class, "preOpenApiComponent", "getPreOpenApiComponent()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextPreOpenApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C429650GmG<InterfaceC429730GmO> c429650GmGXo;
        super.onDestroyView();
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2RequireActivity, "requireActivity(...)");
        if (componentCallbacks2RequireActivity instanceof C0GX3) {
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            if (c0gx3 != null) {
                c0gx3.X(this);
            }
        } else {
            C680160QfL c680160QfL = this.b;
            KProperty<?>[] kPropertyArr = i;
            C0GX3 c0gx32 = (C0GX3) c680160QfL.getValue(this, kPropertyArr[0]);
            if (c0gx32 != null) {
                c0gx32.X(this);
            }
            InterfaceC688480Qsl interfaceC688480Qsl = (InterfaceC688480Qsl) this.c.getValue(this, kPropertyArr[1]);
            if (interfaceC688480Qsl != null && (c429650GmGXo = interfaceC688480Qsl.xo()) != null) {
                c429650GmGXo.LJFF(this);
            }
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.h.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // X.InterfaceC429730GmO
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getBooleanExtra("key_is_start_main_activity", false)) {
            LLJJJ();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$onDestroyView$1", f = "SocialTextScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$onDestroyView$1, reason: invalid class name */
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
                InterfaceC421880GZj interfaceC421880GZjLIZJ = C763150Tpu.LIZIZ.LIZJ();
                if (interfaceC421880GZjLIZJ != null) {
                    interfaceC421880GZjLIZJ.LJ(false);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C692300Qyv c692300QyvD11;
        super.onActivityCreated(bundle);
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.e.getValue(this, i[3]);
        if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 329));
        }
    }

    public SocialTextScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC688480Qsl.class);
        this.d = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC421850GZg.class);
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(329));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLJJJIL(kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterEditByDraft$1
            if (r0 == 0) goto Lad
            r8 = r10
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterEditByDraft$1 r8 = (com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterEditByDraft$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lad
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r1 = r8.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 0
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L80
            if (r0 != r5) goto Lb4
            java.lang.Object r2 = r8.L$2
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r3 = r8.L$1
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Object r6 = r8.L$0
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene r6 = (com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L30:
            T r0 = r2.element
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r5 = r0.getFirst()
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r5 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r5
            T r0 = r2.element
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.getSecond()
            if (r5 == 0) goto L79
            com.ss.android.ugc.aweme.social.camera.text.component.EnterTextOption r0 = com.ss.android.ugc.aweme.social.camera.text.component.EnterTextOption.Recover_Edit
            if (r1 != r0) goto L79
            X.0Tfl r2 = X.C756860Tfl.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SocialTextScene, enterEditByDraft, creationId = "
            r1.append(r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.getShortVideoContext()
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.F
        L5b:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.getShortVideoContext()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto L75
            java.lang.String r4 = r0.getShootWay()
        L75:
            X.C0GYR.LIZIZ(r3, r5, r4)
            r7 = 1
        L79:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L7e:
            r0 = r4
            goto L5b
        L80:
            kotlin.ResultKt.throwOnFailure(r1)
            android.app.Activity r3 = r9.getActivity()
            if (r3 != 0) goto L8e
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L8e:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterEditByDraft$2 r0 = new com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterEditByDraft$2
            r0.<init>(r2, r4)
            r8.L$0 = r9
            r8.L$1 = r3
            r8.L$2 = r2
            r8.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r8)
            if (r0 != r6) goto Lab
            return r6
        Lab:
            r6 = r9
            goto L30
        Lad:
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterEditByDraft$1 r8 = new com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterEditByDraft$1
            r8.<init>(r9, r10)
            goto L12
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene.LLJJJIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 12350 && i3 == -1) {
            LLJJJ();
            return true;
        }
        return false;
    }

    @Override // X.AbstractC687310Qqs, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        C429650GmG<InterfaceC429730GmO> c429650GmGXo;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2RequireActivity, "requireActivity(...)");
        if (componentCallbacks2RequireActivity instanceof C0GX3) {
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            if (c0gx3 != null) {
                c0gx3.LLIIZ(this);
            }
        } else {
            C680160QfL c680160QfL = this.b;
            KProperty<?>[] kPropertyArr = i;
            C0GX3 c0gx32 = (C0GX3) c680160QfL.getValue(this, kPropertyArr[0]);
            if (c0gx32 != null) {
                c0gx32.LLIIZ(this);
            }
            InterfaceC688480Qsl interfaceC688480Qsl = (InterfaceC688480Qsl) this.c.getValue(this, kPropertyArr[1]);
            if (interfaceC688480Qsl != null && (c429650GmGXo = interfaceC688480Qsl.xo()) != null) {
                c429650GmGXo.LIZIZ(this);
            }
        }
        Context sceneContext = getSceneContext();
        Intrinsics.checkNotNull(sceneContext);
        return new FrameLayout(sceneContext);
    }
}
