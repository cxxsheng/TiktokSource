package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794070Uyg;
import X.C0UXQ;
import X.C0V19;
import X.C0V2N;
import X.C0V5I;
import X.C793650Uy0;
import X.C794080Uyh;
import X.C794200Uyt;
import X.C794220Uyv;
import X.InterfaceC793810UyG;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer;
import com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class PhoneSmsForceBindAfterUpSmsTransformer implements MaybeOnSubscribe<C0V19<C794200Uyt>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Uyg, X.0Uyh] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794200Uyt>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("bind_logic_type", "2"), TuplesKt.to("verify_ticket", this.LIZJ));
        ?? r5 = new AbstractC794070Uyg() { // from class: X.0Uyh
            /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
            @Override // X.AbstractC795540V2n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(com.bytedance.sdk.account.api.call.BaseApiResponse r11) {
                /*
                    r10 = this;
                    r4 = -1
                    r9 = r11
                    if (r9 == 0) goto L39
                    int r0 = r9.error
                    if (r0 < 0) goto L39
                    r5 = 0
                    if (r9 == 0) goto L39
                    java.lang.String r0 = r9.errorMsg
                    if (r0 == 0) goto L39
                    int r0 = r0.length()
                    if (r0 == 0) goto L39
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r1 = r10.c
                    com.ss.android.ugc.aweme.account.business.network.NetworkException r3 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                    if (r9 == 0) goto L1d
                    int r4 = r9.error
                L1d:
                    if (r9 == 0) goto L21
                    java.lang.String r5 = r9.errorMsg
                L21:
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r0 = r10.c
                    com.ss.android.ugc.aweme.account.business.common.Scene r6 = r0.LIZLLL
                    com.ss.android.ugc.aweme.account.business.common.Step r7 = r0.LJ
                    r8 = 0
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uyt>> r0 = r2
                    r1.getClass()
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer.LIZ(r0, r3)
                L33:
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uyt>> r0 = r2
                    r0.onComplete()
                    return
                L39:
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r2 = r10.c
                    com.ss.android.ugc.aweme.account.business.network.NetworkException r3 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                    r4 = 10000(0x2710, float:1.4013E-41)
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r0 = r10.c
                    com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r1 = r0.LIZ
                    r0 = 2131822345(0x7f110709, float:1.9277459E38)
                    java.lang.String r5 = r1.getString(r0)
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r0 = r10.c
                    com.ss.android.ugc.aweme.account.business.common.Scene r6 = r0.LIZLLL
                    com.ss.android.ugc.aweme.account.business.common.Step r7 = r0.LJ
                    r8 = 0
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uyt>> r0 = r2
                    r2.getClass()
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer.LIZ(r0, r3)
                    goto L33
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794080Uyh.LJ(com.bytedance.sdk.account.api.call.BaseApiResponse):void");
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794200Uyt> c0v19) {
                C810080VjP c810080VjP;
                if (c0v19 == null) {
                    PhoneSmsForceBindAfterUpSmsTransformer phoneSmsForceBindAfterUpSmsTransformer = this.c;
                    String string = this.c.LIZ.getString(R.string.__res_0x7f110709);
                    PhoneSmsForceBindAfterUpSmsTransformer phoneSmsForceBindAfterUpSmsTransformer2 = this.c;
                    NetworkException networkException = new NetworkException(10000, string, phoneSmsForceBindAfterUpSmsTransformer2.LIZLLL, phoneSmsForceBindAfterUpSmsTransformer2.LJ, null, c0v19);
                    MaybeEmitter<C0V19<C794200Uyt>> maybeEmitter = emitter;
                    phoneSmsForceBindAfterUpSmsTransformer.getClass();
                    PhoneSmsForceBindAfterUpSmsTransformer.LIZ(maybeEmitter, networkException);
                } else {
                    PhoneSmsForceBindAfterUpSmsTransformer phoneSmsForceBindAfterUpSmsTransformer3 = this.c;
                    MaybeEmitter<C0V19<C794200Uyt>> maybeEmitter2 = emitter;
                    phoneSmsForceBindAfterUpSmsTransformer3.getClass();
                    C794200Uyt c794200Uyt = (C794200Uyt) c0v19.LIZ;
                    if (c794200Uyt != null) {
                        c810080VjP = c794200Uyt.LJI;
                    } else {
                        c810080VjP = null;
                    }
                    if (c810080VjP != null) {
                        DmtToast.makeNeutralToast(phoneSmsForceBindAfterUpSmsTransformer3.LIZ.getContext(), R.string.__res_0x7f11070d).show();
                        C793650Uy0 c793650Uy0 = new C793650Uy0();
                        c793650Uy0.LIZLLL("status", "success");
                        c793650Uy0.LIZ(c0v19.error, "error_code");
                        c793650Uy0.LIZLLL("fail_info", c0v19.errorMsg);
                        c793650Uy0.LIZLLL("params_for_special", "uc_login");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_verify_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer", "handleSuccessBeforeEmit", "(Lcom/bytedance/sdk/account/api/call/MobileApiResponse;)V", "0");
                        BaseAccountFlowFragment baseAccountFlowFragment = phoneSmsForceBindAfterUpSmsTransformer3.LIZ;
                        Scene scene = Scene.LOGIN;
                        Step stepEV = baseAccountFlowFragment.EV();
                        C810080VjP mUserInfo = ((C794200Uyt) c0v19.LIZ).LJI;
                        Intrinsics.checkNotNullExpressionValue(mUserInfo, "mUserInfo");
                        C0V6R.LJFF(baseAccountFlowFragment, scene, stepEV, mUserInfo);
                    } else {
                        C793650Uy0 c793650Uy02 = new C793650Uy0();
                        c793650Uy02.LIZLLL("status", "fail");
                        c793650Uy02.LIZ(c0v19.error, "error_code");
                        c793650Uy02.LIZLLL("fail_info", c0v19.errorMsg);
                        c793650Uy02.LIZLLL("params_for_special", "uc_login");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_verify_submit", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer", "handleSuccessBeforeEmit", "(Lcom/bytedance/sdk/account/api/call/MobileApiResponse;)V", "0");
                        BaseAccountFlowFragment baseAccountFlowFragment2 = phoneSmsForceBindAfterUpSmsTransformer3.LIZ;
                        String string2 = baseAccountFlowFragment2.getString(R.string.__res_0x7f110709);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        C0V6R.LIZLLL(baseAccountFlowFragment2, 10000, string2, Scene.LOGIN, Step.PHONE_PASSWORD_LOGIN, null, c0v19);
                    }
                    maybeEmitter2.onSuccess(c0v19);
                }
                emitter.onComplete();
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(X.C0V19<X.C794200Uyt> r11, int r12) {
                /*
                    r10 = this;
                    r4 = r12
                    r9 = r11
                    if (r4 < 0) goto L42
                    r5 = 0
                    if (r9 == 0) goto L42
                    java.lang.String r0 = r9.errorMsg
                    if (r0 == 0) goto L42
                    int r0 = r0.length()
                    if (r0 == 0) goto L42
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r1 = r10.c
                    com.ss.android.ugc.aweme.account.business.network.NetworkException r3 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                    if (r9 == 0) goto L19
                    java.lang.String r5 = r9.errorMsg
                L19:
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r0 = r10.c
                    com.ss.android.ugc.aweme.account.business.common.Scene r6 = r0.LIZLLL
                    com.ss.android.ugc.aweme.account.business.common.Step r7 = r0.LJ
                    r8 = 0
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uyt>> r0 = r2
                    r1.getClass()
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer.LIZ(r0, r3)
                    r0 = 1041(0x411, float:1.459E-42)
                    if (r4 != r0) goto L3c
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r0 = r10.c
                    com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r0 = r0.LIZ
                    androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                    if (r0 == 0) goto L3c
                    r0.onBackPressed()
                L3c:
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uyt>> r0 = r2
                    r0.onComplete()
                    return
                L42:
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r2 = r10.c
                    com.ss.android.ugc.aweme.account.business.network.NetworkException r3 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                    r4 = 10000(0x2710, float:1.4013E-41)
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r0 = r10.c
                    com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r1 = r0.LIZ
                    r0 = 2131822345(0x7f110709, float:1.9277459E38)
                    java.lang.String r5 = r1.getString(r0)
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer r0 = r10.c
                    com.ss.android.ugc.aweme.account.business.common.Scene r6 = r0.LIZLLL
                    com.ss.android.ugc.aweme.account.business.common.Step r7 = r0.LJ
                    r8 = 0
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uyt>> r0 = r2
                    r2.getClass()
                    com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer.LIZ(r0, r3)
                    goto L3c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794080Uyh.LIZLLL(X.0V19, int):void");
            }
        };
        if (!PhoneRelatedRequestUseSaaSOpt.LIZ()) {
            BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJIFFI("", "", this.LIZIZ, mapMapOf, r5);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), null, null, new AnonymousClass1(r5, null), 3, null);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer$subscribe$1", f = "PhoneSmsForceBindAfterUpSmsTransformer.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C794080Uyh $originCall;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C794080Uyh c794080Uyh, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCall = c794080Uyh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneSmsForceBindAfterUpSmsTransformer.this.new AnonymousClass1(this.$originCall, continuation);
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
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
                if (interfaceC793810UyG != null) {
                    PhoneSmsForceBindAfterUpSmsTransformer phoneSmsForceBindAfterUpSmsTransformer = PhoneSmsForceBindAfterUpSmsTransformer.this;
                    C0UXQ c0uxq = new C0UXQ(null, null, phoneSmsForceBindAfterUpSmsTransformer.LIZIZ, null, 2, false, phoneSmsForceBindAfterUpSmsTransformer.LIZJ, 75);
                    this.label = 1;
                    obj = interfaceC793810UyG.LJIIJJI(c0uxq, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0V19 c0v19 = (C0V19) obj;
            if (c0v19 != null) {
                if (c0v19.success) {
                    C794200Uyt c794200Uyt = new C794200Uyt("", "", PhoneSmsForceBindAfterUpSmsTransformer.this.LIZIZ);
                    C794220Uyv c794220Uyv = (C794220Uyv) c0v19.LIZ;
                    c794200Uyt.LJI = c794220Uyv.LJFF;
                    c794200Uyt.LIZLLL = c794220Uyv.LIZLLL;
                    C0V2N.LIZJ(c794200Uyt, C0V5I.LIZJ(c0v19));
                    LJFF(new C0V19(c0v19.success, c0v19.api, c794200Uyt));
                } else {
                    C794200Uyt c794200Uyt2 = new C794200Uyt("", "", PhoneSmsForceBindAfterUpSmsTransformer.this.LIZIZ);
                    C794220Uyv c794220Uyv2 = (C794220Uyv) c0v19.LIZ;
                    c794200Uyt2.LJI = c794220Uyv2.LJFF;
                    c794200Uyt2.LIZLLL = c794220Uyv2.LIZLLL;
                    C0V2N.LIZJ(c794200Uyt2, C0V5I.LIZJ(c0v19));
                    C0V19 c0v192 = new C0V19(c0v19.success, c0v19.api, c794200Uyt2);
                    LIZLLL(c0v192, c0v192.error);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    public static void LIZ(MaybeEmitter maybeEmitter, NetworkException networkException) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("status", "fail");
        c793650Uy0.LIZ(networkException.getErrorCode(), "error_code");
        c793650Uy0.LIZLLL("fail_info", networkException.getMessage());
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_verify_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindAfterUpSmsTransformer", "handleErrorBeforeEmit", "(Ljava/lang/Throwable;)V", "0");
        maybeEmitter.onError(networkException);
    }

    public PhoneSmsForceBindAfterUpSmsTransformer(UpSmsLoginFragment fragment, Scene scene, Step step, String profileKey, String verifyTicket) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = fragment;
        this.LIZIZ = profileKey;
        this.LIZJ = verifyTicket;
        this.LIZLLL = scene;
        this.LJ = step;
    }
}
