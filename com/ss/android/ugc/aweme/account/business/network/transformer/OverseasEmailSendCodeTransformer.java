package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794190Uys;
import X.AbstractC794300Uz3;
import X.C01H9;
import X.C0V0J;
import X.C0V19;
import X.C0V2N;
import X.C794170Uyq;
import X.C794180Uyr;
import X.C798800VFb;
import X.InterfaceC793810UyG;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import io.reactivex.MaybeEmitter;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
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
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OverseasEmailSendCodeTransformer extends AbstractC794300Uz3<C0V19<C798800VFb>> {
    public final BaseAccountFlowFragment LIZJ;
    public final C794180Uyr LIZLLL;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        return MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Uyq] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C798800VFb>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ?? r4 = new AbstractC794190Uys() { // from class: X.0Uyq
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C798800VFb> c0v19) {
                if (c0v19 != null) {
                    emitter.onSuccess(c0v19);
                    return;
                }
                MaybeEmitter<C0V19<C798800VFb>> maybeEmitter = emitter;
                C793500Uxl c793500Uxl = NetworkException.Companion;
                C794180Uyr c794180Uyr = this.LIZLLL;
                Scene scene = c794180Uyr.LIZJ;
                Step step = c794180Uyr.LIZLLL;
                c793500Uxl.getClass();
                maybeEmitter.onError(C793500Uxl.LIZ(scene, step));
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C798800VFb> c0v19, int i) {
                if (c0v19 != null) {
                    MaybeEmitter<C0V19<C798800VFb>> maybeEmitter = emitter;
                    int i2 = c0v19.error;
                    String str = c0v19.errorMsg;
                    C794180Uyr c794180Uyr = this.LIZLLL;
                    Scene scene = c794180Uyr.LIZJ;
                    Step step = c794180Uyr.LIZLLL;
                    JSONObject jSONObject = c0v19.result;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    maybeEmitter.onError(new NetworkException(i2, str, scene, step, jSONObject, c0v19));
                    return;
                }
                MaybeEmitter<C0V19<C798800VFb>> maybeEmitter2 = emitter;
                C793500Uxl c793500Uxl = NetworkException.Companion;
                C794180Uyr c794180Uyr2 = this.LIZLLL;
                Scene scene2 = c794180Uyr2.LIZJ;
                Step step2 = c794180Uyr2.LIZLLL;
                c793500Uxl.getClass();
                maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
            }
        };
        if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext());
            C794180Uyr c794180Uyr = this.LIZLLL;
            c0v0jCreateBDAccountApi.LJJIJLIJ(c794180Uyr.LIZ, c794180Uyr.LIZIZ, MapsKt__MapsKt.emptyMap(), r4);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(r4, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.OverseasEmailSendCodeTransformer$subscribe$1", f = "OverseasEmailSendCodeTransformer.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.OverseasEmailSendCodeTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C794170Uyq $originCall;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C794170Uyq c794170Uyq, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCall = c794170Uyq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OverseasEmailSendCodeTransformer.this.new AnonymousClass1(this.$originCall, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [X.0UXL] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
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
                    C794180Uyr c794180Uyr = OverseasEmailSendCodeTransformer.this.LIZLLL;
                    ?? r2 = new C01H9(c794180Uyr.LIZ, c794180Uyr.LIZIZ) { // from class: X.0UXL
                        public final String LIZ;
                        public final int LIZIZ;

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof C0UXL)) {
                                return false;
                            }
                            C0UXL c0uxl = (C0UXL) obj2;
                            return Intrinsics.areEqual(this.LIZ, c0uxl.LIZ) && this.LIZIZ == c0uxl.LIZIZ;
                        }

                        public final int hashCode() {
                            String str = this.LIZ;
                            return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SendEmailCodeParams(email=");
                            sb.append(this.LIZ);
                            sb.append(", type=");
                            sb.append(this.LIZIZ);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        @Override // X.C01H9
                        public final Map<String, String> toMap() throws UnsupportedEncodingException {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String str = this.LIZ;
                            if (str != null && str.length() > 0) {
                                String strEncryptWithXor = StringUtils.encryptWithXor(str);
                                Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
                                linkedHashMap.put("email", strEncryptWithXor);
                            }
                            String strEncryptWithXor2 = StringUtils.encryptWithXor(String.valueOf(this.LIZIZ));
                            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
                            linkedHashMap.put("type", strEncryptWithXor2);
                            linkedHashMap.put("mix_mode", ProfileManager.VERSION);
                            return linkedHashMap;
                        }

                        {
                            this.LIZ = str;
                            this.LIZIZ = i;
                        }
                    };
                    this.label = 1;
                    obj = interfaceC793810UyG.LIZLLL(r2, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            BaseApiResponse baseApiResponse = (BaseApiResponse) obj;
            if (baseApiResponse != null) {
                C794180Uyr c794180Uyr2 = OverseasEmailSendCodeTransformer.this.LIZLLL;
                C798800VFb c798800VFb = new C798800VFb(c794180Uyr2.LIZIZ, c794180Uyr2.LIZ, new LinkedHashMap());
                if (!baseApiResponse.success) {
                    z = false;
                }
                C0V19 c0v19 = new C0V19(z, 10055, c798800VFb);
                JSONObject jSONObject = baseApiResponse.result;
                if (jSONObject != null) {
                    C0V2N.LIZJ(c798800VFb, jSONObject);
                }
                c798800VFb.LIZLLL = baseApiResponse.result;
                onResponse(c0v19);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverseasEmailSendCodeTransformer(BaseAccountFlowFragment fragment, C794180Uyr params) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = fragment;
        this.LIZLLL = params;
    }
}
