package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC793760UyB;
import X.AbstractC794300Uz3;
import X.C0UXR;
import X.C0V19;
import X.C793650Uy0;
import X.C793750UyA;
import X.C794250Uyy;
import X.InterfaceC793810UyG;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountAddLiteUserExperiment;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.EmailPasswordTransformer;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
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
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class EmailPasswordTransformer extends AbstractC794300Uz3<C0V19<C794250Uyy>> {
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", this.LIZJ.getSuggestMethod())));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.EmailPasswordTransformer$subscribe$1", f = "EmailPasswordTransformer.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.login.EmailPasswordTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793750UyA $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793750UyA c793750UyA, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = c793750UyA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmailPasswordTransformer.this.new AnonymousClass1(this.$callback, continuation);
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
                    EmailPasswordTransformer emailPasswordTransformer = EmailPasswordTransformer.this;
                    C0UXR c0uxr = new C0UXR(emailPasswordTransformer.LIZLLL, null, emailPasswordTransformer.LJ, AccountAddLiteUserExperiment.LIZ(), false, false, 106);
                    this.label = 1;
                    obj = interfaceC793810UyG.LJIL(c0uxr, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0V19 c0v19 = (C0V19) obj;
            if (c0v19 != null) {
                if (c0v19.success) {
                    LJFF(c0v19);
                } else {
                    LIZLLL(c0v19, c0v19.error);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0UyA] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794250Uyy>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ?? r4 = new AbstractC793760UyB() { // from class: X.0UyA
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794250Uyy> c0v19) {
                if (c0v19 != null) {
                    EmailPasswordTransformer emailPasswordTransformer = this.c;
                    if (!emailPasswordTransformer.LJFF) {
                        JSONObject jSONObjectLIZJ = AbstractC794300Uz3.LIZJ(c0v19);
                        C793650Uy0 c793650Uy0 = new C793650Uy0();
                        BaseAccountFlowFragment baseAccountFlowFragment = emailPasswordTransformer.LIZJ;
                        Intrinsics.checkNotNull(c793650Uy0);
                        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", emailPasswordTransformer.LIZJ.getSuggestMethod())));
                        c793650Uy0.LJ(emailPasswordTransformer.LIZIZ(jSONObjectLIZJ));
                        Map<String, String> map = c793650Uy0.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                        C0V2E.LIZJ(0, map);
                    }
                    emitter.onSuccess(c0v19);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, this.c.LIZJ.EV(), null, c0v19));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794250Uyy> c0v19, int i) throws JSONException {
                String str;
                EmailPasswordTransformer emailPasswordTransformer = this.c;
                if (!emailPasswordTransformer.LJFF) {
                    C0V2E.LIZJ(1, emailPasswordTransformer.LJFF(AbstractC794300Uz3.LIZJ(c0v19)));
                }
                MaybeEmitter<C0V19<C794250Uyy>> maybeEmitter = emitter;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                Scene scene = Scene.LOGIN;
                Step stepEV = this.c.LIZJ.EV();
                this.c.getClass();
                JSONObject jSONObjectLIZJ = AbstractC794300Uz3.LIZJ(c0v19);
                EmailPasswordTransformer emailPasswordTransformer2 = this.c;
                try {
                    jSONObjectLIZJ.put("email", emailPasswordTransformer2.LIZLLL);
                    jSONObjectLIZJ.put("password", emailPasswordTransformer2.LJ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.n.tra19.log4.EmailPasswordTransformer$subscribe$callback$1", "oer", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("email or pwd parse error");
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, stepEV, jSONObjectLIZJ, c0v19));
                emitter.onComplete();
            }
        };
        if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            if (AccountAddLiteUserExperiment.LIZ()) {
                BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext()).LJJJIL(this.LIZLLL, this.LJ, UserApi.LIZ(), r4);
                return;
            } else {
                BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext()).LJIILLIIL(this.LIZLLL, this.LJ, r4);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(r4, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailPasswordTransformer(BaseAccountFlowFragment fragment, String emailNumber, String code, boolean z) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(emailNumber, "emailNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZJ = fragment;
        this.LIZLLL = emailNumber;
        this.LJ = code;
        this.LJFF = z;
    }
}
