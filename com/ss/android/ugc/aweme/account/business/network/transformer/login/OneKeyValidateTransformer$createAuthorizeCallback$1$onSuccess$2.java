package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.C01H9;
import X.C0V0W;
import X.C0V1B;
import X.C795230V1i;
import X.C795340V1t;
import X.InterfaceC793810UyG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyValidateTransformer$createAuthorizeCallback$1$onSuccess$2", f = "OneKeyValidateTransformer.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class OneKeyValidateTransformer$createAuthorizeCallback$1$onSuccess$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0V0W $adapter;
    public final /* synthetic */ String $from;
    public final /* synthetic */ String $providerAppId;
    public final /* synthetic */ String $token;
    public int label;
    public final /* synthetic */ OneKeyValidateTransformer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyValidateTransformer$createAuthorizeCallback$1$onSuccess$2(String str, String str2, String str3, OneKeyValidateTransformer oneKeyValidateTransformer, C0V0W c0v0w, Continuation<? super OneKeyValidateTransformer$createAuthorizeCallback$1$onSuccess$2> continuation) {
        super(2, continuation);
        this.$from = str;
        this.$token = str2;
        this.$providerAppId = str3;
        this.this$0 = oneKeyValidateTransformer;
        this.$adapter = c0v0w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneKeyValidateTransformer$createAuthorizeCallback$1$onSuccess$2(this.$from, this.$token, this.$providerAppId, this.this$0, this.$adapter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0UXO] */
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
                String str = this.$from;
                String str2 = this.$token;
                String str3 = this.$providerAppId;
                String strLIZIZ = PhoneNumberUtil.LIZIZ(this.this$0.LIZLLL);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                ?? r4 = new C01H9(str, str2, str3, strLIZIZ, this.this$0.LJ.getMobile(), C795230V1i.LIZ) { // from class: X.0UXO
                    public final String LIZ;
                    public final String LIZIZ;
                    public final String LIZJ;
                    public final String LIZLLL;
                    public final String LJ;
                    public final boolean LJFF;
                    public final boolean LJI;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C0UXO)) {
                            return false;
                        }
                        C0UXO c0uxo = (C0UXO) obj2;
                        return Intrinsics.areEqual(this.LIZ, c0uxo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uxo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uxo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uxo.LIZLLL) && Intrinsics.areEqual(this.LJ, c0uxo.LJ) && this.LJFF == c0uxo.LJFF && this.LJI == c0uxo.LJI;
                    }

                    public final int hashCode() {
                        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
                        String str4 = this.LJ;
                        return ((((iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ValidateMobileLoginParams(from=");
                        sb.append(this.LIZ);
                        sb.append(", token=");
                        sb.append(this.LIZIZ);
                        sb.append(", providerAppId=");
                        sb.append(this.LIZJ);
                        sb.append(", mobile=");
                        sb.append(this.LIZLLL);
                        sb.append(", maskMobile=");
                        sb.append(this.LJ);
                        sb.append(", needLiteUser=");
                        sb.append(this.LJFF);
                        sb.append(", needVcd=");
                        sb.append(this.LJI);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    @Override // X.C01H9
                    public final Map<String, String> toMap() throws UnsupportedEncodingException {
                        Object obj2;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("from", this.LIZ);
                        linkedHashMap.put("token", this.LIZIZ);
                        String strEncryptWithXor = StringUtils.encryptWithXor(this.LIZLLL);
                        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
                        linkedHashMap.put("mobile", strEncryptWithXor);
                        linkedHashMap.put("provider_app_id", this.LIZJ);
                        String str4 = this.LJ;
                        if (str4 != null && str4.length() > 0) {
                            String strEncryptWithXor2 = StringUtils.encryptWithXor(str4);
                            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
                            linkedHashMap.put("mask_mobile", strEncryptWithXor2);
                        }
                        String str5 = "0";
                        if (!this.LJFF) {
                            obj2 = "0";
                        } else {
                            obj2 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("user_api_need_combine", obj2);
                        if (this.LJI) {
                            str5 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_vcd_multi_account", str5);
                        linkedHashMap.put("mix_mode", ProfileManager.VERSION);
                        return linkedHashMap;
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "from");
                        Intrinsics.checkNotNullParameter(str2, "token");
                        Intrinsics.checkNotNullParameter(str3, "providerAppId");
                        Intrinsics.checkNotNullParameter(strLIZIZ, "mobile");
                        this.LIZ = str;
                        this.LIZIZ = str2;
                        this.LIZJ = str3;
                        this.LIZLLL = strLIZIZ;
                        this.LJ = str;
                        this.LJFF = true;
                        this.LJI = z;
                    }
                };
                this.label = 1;
                obj = interfaceC793810UyG.LJJII(r4, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        C795340V1t c795340V1t = (C795340V1t) obj;
        if (c795340V1t != null) {
            if (c795340V1t.success) {
                LJIIIIZZ(c795340V1t);
            } else {
                C0V0W c0v0w = this.$adapter;
                c0v0w.getClass();
                C0V1B c0v1b = new C0V1B();
                c0v1b.LJIIIIZZ = 4;
                c0v1b.LIZJ = String.valueOf(c795340V1t.error);
                c0v1b.LIZLLL = c795340V1t.errorMsg;
                JSONObject jSONObject = c795340V1t.result;
                if (jSONObject != null) {
                    c0v1b.LJI = jSONObject.optJSONObject("data");
                }
                c0v0w.LJII(c0v1b);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
