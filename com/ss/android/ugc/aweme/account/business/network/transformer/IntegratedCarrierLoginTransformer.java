package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794300Uz3;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C795740V3h;
import X.C798360VDj;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class IntegratedCarrierLoginTransformer extends AbstractC794300Uz3<CommonRequestResponse> {
    public final BaseAccountLoginFragment LIZJ;
    public final Step LIZLLL;
    public final Scene LJ;
    public final OneLoginPhoneBean LJFF;
    public boolean LJI;
    public String LJII;
    public boolean LJIIIIZZ;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C798360VDj.LIZIZ.LIZLLL();
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/passport/auth/one_login_with_mask_mobile/");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1("/passport/auth/one_login_with_mask_mobile/", c795740V3h, emitter, null), 2, null);
    }

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        Object obj;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountLoginFragment baseAccountLoginFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("login_method", "one_click");
        pairArr[1] = TuplesKt.to("carrier_verify_type", LiveAudienceAvatarConfig.DEFAULT);
        pairArr[2] = TuplesKt.to("platform", "carrier_one_click");
        pairArr[3] = TuplesKt.to("carrier", this.LJFF.getFromMobLabel());
        String str = "0";
        pairArr[4] = TuplesKt.to("is_intermediate_process", "0");
        if (!this.LJI) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("carrier_token_is_cache", obj);
        pairArr[6] = TuplesKt.to("carrier_token_cache_source", this.LJII);
        if (this.LJIIIIZZ) {
            str = ProfileManager.VERSION;
        }
        pairArr[7] = TuplesKt.to("carrier_token_cache_is_prefetching", str);
        baseAccountLoginFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super X.C778600UZj> r15) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedCarrierLoginTransformer.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedCarrierLoginTransformer$subscribe$1", f = "IntegratedCarrierLoginTransformer.kt", i = {1}, l = {57, 105}, m = "invokeSuspend", n = {"originCall"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedCarrierLoginTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MaybeEmitter<CommonRequestResponse> $emitter;
        public final /* synthetic */ C795740V3h $networkMonitor;
        public final /* synthetic */ String $path;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, C795740V3h c795740V3h, MaybeEmitter<CommonRequestResponse> maybeEmitter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$networkMonitor = c795740V3h;
            this.$emitter = maybeEmitter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IntegratedCarrierLoginTransformer.this.new AnonymousClass1(this.$path, this.$networkMonitor, this.$emitter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0140 A[PHI: r8
          0x0140: PHI (r8v5 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:57:0x013e, B:55:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0144 A[PHI: r8
          0x0144: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:57:0x013e, B:59:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0147 A[PHI: r8 r9
          0x0147: PHI (r8v2 java.lang.String) = (r8v4 java.lang.String), (r8v5 java.lang.String) binds: [B:61:0x0145, B:59:0x0142] A[DONT_GENERATE, DONT_INLINE]
          0x0147: PHI (r9v1 java.lang.String) = (r9v3 java.lang.String), (r9v4 java.lang.String) binds: [B:61:0x0145, B:59:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x015e  */
        /* JADX WARN: Type inference failed for: r6v4, types: [X.0UXN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 372
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedCarrierLoginTransformer.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedCarrierLoginTransformer(BaseAccountLoginFragment fragment, Step step, Scene scene, OneLoginPhoneBean phoneBean) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        this.LIZJ = fragment;
        this.LIZLLL = step;
        this.LJ = scene;
        this.LJFF = phoneBean;
        this.LJII = "";
    }
}
