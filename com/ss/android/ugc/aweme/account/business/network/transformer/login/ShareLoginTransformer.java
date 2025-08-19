package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794300Uz3;
import X.C01H9;
import X.C0VF9;
import X.C793460Uxh;
import X.C793600Uxv;
import X.C793650Uy0;
import X.C795340V1t;
import X.C795740V3h;
import X.InterfaceC793810UyG;
import X.InterfaceC795370V1w;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.OneKeyRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.user.network.UserApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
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
public final class ShareLoginTransformer extends AbstractC794300Uz3<C795340V1t> {
    public final BaseAccountFlowFragment LIZJ;
    public final Scene LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final HashMap<String, String> LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.ShareLoginTransformer$subscribe$1", f = "ShareLoginTransformer.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.login.ShareLoginTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793600Uxv $originCall;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793600Uxv c793600Uxv, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCall = c793600Uxv;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShareLoginTransformer.this.new AnonymousClass1(this.$originCall, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [X.0UXP] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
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
                    ShareLoginTransformer shareLoginTransformer = ShareLoginTransformer.this;
                    final String str = shareLoginTransformer.LJFF;
                    final String str2 = shareLoginTransformer.LJ;
                    final String strValueOf = String.valueOf(shareLoginTransformer.LJI);
                    ?? r3 = new C01H9(str, str2, strValueOf) { // from class: X.0UXP
                        public final String LIZ;
                        public final String LIZIZ;
                        public final String LIZJ;
                        public final boolean LIZLLL = true;

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof C0UXP)) {
                                return false;
                            }
                            C0UXP c0uxp = (C0UXP) obj2;
                            return Intrinsics.areEqual(this.LIZ, c0uxp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uxp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uxp.LIZJ) && this.LIZLLL == c0uxp.LIZLLL;
                        }

                        public final int hashCode() {
                            String str3 = this.LIZ;
                            int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                            String str4 = this.LIZIZ;
                            int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
                            String str5 = this.LIZJ;
                            return ((iHashCode2 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ShareLoginParams(platform=");
                            sb.append(this.LIZ);
                            sb.append(", authCode=");
                            sb.append(this.LIZIZ);
                            sb.append(", platformAppId=");
                            sb.append(this.LIZJ);
                            sb.append(", needLiteUser=");
                            sb.append(this.LIZLLL);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        @Override // X.C01H9
                        public final Map<String, String> toMap() {
                            String str3;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String str4 = this.LIZ;
                            if (str4 != null) {
                                linkedHashMap.put("platform", str4);
                            }
                            String str5 = this.LIZIZ;
                            if (str5 != null) {
                                linkedHashMap.put("code", str5);
                            }
                            String str6 = this.LIZJ;
                            if (str6 != null) {
                                linkedHashMap.put("platform_app_id", str6);
                            }
                            if (this.LIZLLL) {
                                str3 = ProfileManager.VERSION;
                            } else {
                                str3 = "0";
                            }
                            linkedHashMap.put("user_api_need_combine", str3);
                            return linkedHashMap;
                        }

                        {
                            this.LIZ = str;
                            this.LIZIZ = str2;
                            this.LIZJ = strValueOf;
                        }
                    };
                    this.label = 1;
                    obj = interfaceC793810UyG.LJJ(r3, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C795340V1t c795340V1t = (C795340V1t) obj;
            if (c795340V1t != null) {
                this.$originCall.onResponse(c795340V1t);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<C795340V1t> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/auth/share_login/");
        this.LIZJ.getContext();
        InterfaceC795370V1w interfaceC795370V1wLJII = C0VF9.LJII();
        C793600Uxv c793600Uxv = new C793600Uxv(c795740V3h, this, emitter);
        if (!OneKeyRelatedRequestUseSaaSOpt.LIZ()) {
            ((C0VF9) interfaceC795370V1wLJII).LJIIIZ(this.LJ, String.valueOf(this.LJI), this.LJFF, UserApi.LIZ(), c793600Uxv);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new AnonymousClass1(c793600Uxv, null), 3, null);
        }
    }

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        String strLIZIZ;
        HashMap<String, String> map = this.LJIIIIZZ;
        if (map != null && map.containsKey("login_method")) {
            strLIZIZ = this.LJIIIIZZ.get("login_method");
        } else if (this.LIZJ.EV() == Step.CHAIN_ONE_KEY_LOGIN) {
            strLIZIZ = AccountMobHelper.LIZIZ(this.LJII);
        } else {
            strLIZIZ = "douyin_one_click";
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", strLIZIZ), TuplesKt.to("platform", "douyin"), TuplesKt.to("normal_verify_type", "jump")));
        c793650Uy0.LJ(this.LJIIIIZZ);
        c793650Uy0.LJ(this.LJIIIZ);
        Pair[] pairArr = new Pair[2];
        String strOptString = jSONObject.optString("error_code");
        if (strOptString == null) {
            strOptString = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        pairArr[0] = TuplesKt.to("normal_share_login_error_code", strOptString);
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_DESC);
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        pairArr[1] = TuplesKt.to("normal_share_login_fail_info", strOptString2);
        c793650Uy0.LJ(MapsKt__MapsKt.hashMapOf(pairArr));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        return map2;
    }

    public final Map<String, String> LJI(JSONObject jSONObject) {
        String strLIZIZ;
        HashMap<String, String> map = this.LJIIIIZZ;
        if (map != null && map.containsKey("login_method")) {
            strLIZIZ = this.LJIIIIZZ.get("login_method");
        } else if (this.LIZJ.EV() == Step.CHAIN_ONE_KEY_LOGIN) {
            strLIZIZ = AccountMobHelper.LIZIZ(this.LJII);
        } else {
            strLIZIZ = "douyin_one_click";
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", strLIZIZ), TuplesKt.to("platform", "douyin"), TuplesKt.to("normal_verify_type", "jump")));
        HashMap<String, String> map2 = this.LJIIIIZZ;
        if (map2 != null) {
            String str = map2.get("login_success_method");
            if (StringExtKt.isNotNullOrEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(",normal_share_login");
                map2.put("login_success_method", StringBuilderCache.release(sb));
            } else {
                map2.put("login_success_method", "normal_share_login");
            }
            c793650Uy0.LJ(map2);
        }
        c793650Uy0.LJ(LIZIZ(jSONObject));
        Map<String, String> map3 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map3, "builder(...)");
        return map3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareLoginTransformer(BaseAccountFlowFragment fragment, Scene scene, String code, String platform, int i, int i2, HashMap<String, String> map, HashMap<String, String> map2) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LIZJ = fragment;
        this.LIZLLL = scene;
        this.LJ = code;
        this.LJFF = platform;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = map;
        this.LJIIIZ = map2;
    }
}
