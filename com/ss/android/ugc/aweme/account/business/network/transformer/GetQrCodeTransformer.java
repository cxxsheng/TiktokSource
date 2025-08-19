package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.C01H9;
import X.C0V2G;
import X.C781550UeU;
import X.C793890UyO;
import X.C793900UyP;
import X.InterfaceC793810UyG;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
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
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class GetQrCodeTransformer implements MaybeOnSubscribe<C0V2G> {
    public final BaseAccountFlowFragment LIZ;

    public GetQrCodeTransformer(BaseAccountFlowFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.GetQrCodeTransformer$subscribe$1", f = "GetQrCodeTransformer.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.GetQrCodeTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793900UyP $originCall;
        public final /* synthetic */ String $service;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, C793900UyP c793900UyP, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$service = str;
            this.$originCall = c793900UyP;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$service, this.$originCall, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [X.01bD] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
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
                    String str2 = this.$service;
                    if (C781550UeU.LIZ()) {
                        str = "pad";
                    } else {
                        str = "";
                    }
                    ?? r0 = new C01H9(str2, str) { // from class: X.01bD
                        public final String LIZ;
                        public final boolean LIZIZ;
                        public final String LIZJ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 instanceof C406001bD) {
                                return CheckNpe.checkEqual(((C406001bD) obj2).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("GetQrCodeParams:%s,%s,%s", LIZ());
                        }

                        @Override // X.C01H9
                        public final Map<String, String> toMap() {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (!TextUtils.isEmpty(this.LIZ)) {
                                linkedHashMap.put("service", this.LIZ);
                            }
                            String str3 = "0";
                            linkedHashMap.put(Scene.SCENE_SERVICE, "0");
                            if (this.LIZIZ) {
                                str3 = ProfileManager.VERSION;
                            }
                            linkedHashMap.put("need_logo", str3);
                            linkedHashMap.put("source", this.LIZJ);
                            return linkedHashMap;
                        }

                        {
                            Intrinsics.checkNotNullParameter(str2, "service");
                            Intrinsics.checkNotNullParameter(str, "source");
                            this.LIZ = str2;
                            this.LIZIZ = true;
                            this.LIZJ = str;
                        }
                    };
                    this.label = 1;
                    obj = interfaceC793810UyG.LJIILJJIL(r0, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0V2G c0v2g = (C0V2G) obj;
            if (c0v2g != null) {
                if (c0v2g.success) {
                    MaybeEmitter<C0V2G> maybeEmitter = this.$originCall.c;
                    C793890UyO.LIZ(maybeEmitter, new ALambdaS544S0200000_19((MaybeEmitter) maybeEmitter, (MaybeEmitter<C0V2G>) c0v2g, (C0V2G) 22));
                } else {
                    C793900UyP c793900UyP = this.$originCall;
                    int i2 = c0v2g.error;
                    MaybeEmitter<C0V2G> maybeEmitter2 = c793900UyP.c;
                    C793890UyO.LIZ(maybeEmitter2, new ALambdaS111S0201000_19(i2, (int) c0v2g, (C0V2G) maybeEmitter2, (MaybeEmitter<C0V2G>) 1));
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<C0V2G> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("need_logo", ProfileManager.VERSION));
        if (C781550UeU.LIZ()) {
            mapHashMapOf.put("source", "pad");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        String strRelease = StringBuilderCache.release(sb);
        C793900UyP c793900UyP = new C793900UyP(emitter);
        if (!RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJIIZI(strRelease, mapHashMapOf, c793900UyP);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), null, null, new AnonymousClass1(strRelease, c793900UyP, null), 3, null);
        }
    }
}
