package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.C01H9;
import X.C0V2H;
import X.C793870UyM;
import X.C793930UyS;
import X.InterfaceC793810UyG;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.AccountAddLiteUserExperiment;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.user.network.UserApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class CheckQrCodeStatusTransformer implements MaybeOnSubscribe<C0V2H> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.CheckQrCodeStatusTransformer$subscribe$1", f = "CheckQrCodeStatusTransformer.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.CheckQrCodeStatusTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793930UyS $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793930UyS c793930UyS, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = c793930UyS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckQrCodeStatusTransformer.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [X.01iE] */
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
                if (interfaceC793810UyG != 0) {
                    final String str = CheckQrCodeStatusTransformer.this.LIZIZ;
                    final boolean zLIZ = AccountAddLiteUserExperiment.LIZ();
                    ?? r2 = new C01H9(str, zLIZ) { // from class: X.01iE
                        public final String LIZ;
                        public final String LIZIZ;
                        public final boolean LIZJ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 instanceof C449501iE) {
                                return CheckNpe.checkEqual(((C449501iE) obj2).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("CheckQrConnectParams:%s,%s,%s", LIZ());
                        }

                        @Override // X.C01H9
                        public final Map<String, String> toMap() {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("token", this.LIZ);
                            linkedHashMap.put("service", this.LIZIZ);
                            String str2 = "0";
                            linkedHashMap.put(Scene.SCENE_SERVICE, "0");
                            if (this.LIZJ) {
                                str2 = ProfileManager.VERSION;
                            }
                            linkedHashMap.put("user_api_need_combine", str2);
                            return linkedHashMap;
                        }

                        {
                            Intrinsics.checkNotNullParameter(str, "token");
                            this.LIZ = str;
                            this.LIZIZ = "aweme.snssdk.com";
                            this.LIZJ = zLIZ;
                        }
                    };
                    this.label = 1;
                    obj = interfaceC793810UyG.LJJIIJZLJL(r2, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0V2H c0v2h = (C0V2H) obj;
            if (c0v2h != null) {
                if (c0v2h.success) {
                    MaybeEmitter<C0V2H> maybeEmitter = this.$callback.c;
                    C793870UyM.LIZ(maybeEmitter, new ALambdaS544S0200000_19((MaybeEmitter) maybeEmitter, (MaybeEmitter<C0V2H>) c0v2h, (C0V2H) 20));
                } else {
                    C793930UyS c793930UyS = this.$callback;
                    int i2 = c0v2h.error;
                    MaybeEmitter<C0V2H> maybeEmitter2 = c793930UyS.c;
                    C793870UyM.LIZ(maybeEmitter2, new ALambdaS111S0201000_19((MaybeEmitter) maybeEmitter2, (MaybeEmitter<C0V2H>) i2, (int) c0v2h, (C0V2H) 0));
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<C0V2H> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C793930UyS c793930UyS = new C793930UyS(emitter);
        if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            if (AccountAddLiteUserExperiment.LIZ()) {
                BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJII(this.LIZIZ, UserApi.LIZ(), c793930UyS);
                return;
            } else {
                BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJIIIIZZ(this.LIZIZ, c793930UyS);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), null, null, new AnonymousClass1(c793930UyS, null), 3, null);
    }

    public CheckQrCodeStatusTransformer(BaseAccountFlowFragment fragment, String token) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = fragment;
        this.LIZIZ = token;
    }
}
