package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.C0UZT;
import X.C0V5V;
import X.C778530UZc;
import X.C793370UxY;
import X.C793510Uxm;
import X.C798360VDj;
import X.InterfaceC793810UyG;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.OneKeyRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.saas.api.bean.IntegratedLoginParams;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class IntegratedLoginTransformer implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final C793370UxY LIZIZ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedLoginTransformer$subscribe$1", f = "IntegratedLoginTransformer.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedLoginTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793510Uxm $originCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793510Uxm c793510Uxm, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCallback = c793510Uxm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IntegratedLoginTransformer.this.new AnonymousClass1(this.$originCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CommonRequestResponse commonRequestResponse;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            long j;
            long j2;
            Object objLJIIZILJ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLJIIZILJ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLJIIZILJ);
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
                if (interfaceC793810UyG != null) {
                    C793370UxY c793370UxY = IntegratedLoginTransformer.this.LIZIZ;
                    String str6 = c793370UxY.LIZJ;
                    String str7 = c793370UxY.LIZLLL;
                    String str8 = c793370UxY.LJ;
                    boolean z = c793370UxY.LJFF;
                    C778530UZc c778530UZc = c793370UxY.LJI;
                    if (c778530UZc != null) {
                        str = c778530UZc.LIZ;
                        str2 = c778530UZc.LIZIZ;
                        str3 = c778530UZc.LIZLLL;
                        str4 = c778530UZc.LJFF;
                        str5 = c778530UZc.LJI;
                        j = c778530UZc.LIZJ;
                        j2 = c778530UZc.LJ;
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                        str4 = null;
                        str5 = null;
                        j = 0;
                        j2 = 0;
                    }
                    String str9 = str;
                    long j3 = j;
                    IntegratedLoginParams integratedLoginParams = new IntegratedLoginParams(str6, str7, str8, z, new C0UZT(str9, j3, str2, j2, str3, str4, str5), c793370UxY.LJII);
                    this.label = 1;
                    objLJIIZILJ = interfaceC793810UyG.LJIIZILJ(integratedLoginParams, null, this);
                    if (objLJIIZILJ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    commonRequestResponse = null;
                    this.$originCallback.onResponse(commonRequestResponse);
                    return Unit.INSTANCE;
                }
            }
            commonRequestResponse = (CommonRequestResponse) objLJIIZILJ;
            this.$originCallback.onResponse(commonRequestResponse);
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<CommonRequestResponse> emitter) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C798360VDj.LIZIZ.LIZLLL();
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION));
        mapHashMapOf.putAll(UserApi.LIZ());
        C793370UxY c793370UxY = this.LIZIZ;
        Intrinsics.checkNotNullParameter(c793370UxY, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sec_user_id", c793370UxY.LIZJ);
        linkedHashMap.put("sec_uid", c793370UxY.LIZJ);
        String str = c793370UxY.LIZLLL;
        if (str != null) {
            String strEncryptWithXor = StringUtils.encryptWithXor(str);
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
            linkedHashMap.put("mobile", strEncryptWithXor);
        }
        String str2 = c793370UxY.LJ;
        if (str2 != null) {
            linkedHashMap.put("mobile_card", str2);
        }
        linkedHashMap.put("from_relation", String.valueOf(c793370UxY.LJFF));
        C778530UZc c778530UZc = c793370UxY.LJI;
        if (c778530UZc != null) {
            String str3 = c778530UZc.LIZ;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("mask_mobile", str3);
            String str5 = c778530UZc.LIZIZ;
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap.put("token", str5);
            String str6 = c778530UZc.LIZLLL;
            if (str6 == null) {
                str6 = "";
            }
            linkedHashMap.put("validate_token", str6);
            String str7 = c778530UZc.LJFF;
            if (str7 == null) {
                str7 = "";
            }
            linkedHashMap.put("from", str7);
            String str8 = c778530UZc.LJI;
            if (str8 != null) {
                str4 = str8;
            }
            linkedHashMap.put("provider_app_id", str4);
        }
        C0V5V.LIZ(c793370UxY.LJII, new ALambdaS903S0100000_19(linkedHashMap, (Map<String, String>) 163));
        mapHashMapOf.putAll(linkedHashMap);
        C793510Uxm c793510Uxm = new C793510Uxm(emitter, this);
        if (!OneKeyRelatedRequestUseSaaSOpt.LIZ()) {
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/complex_env/one_login/", mapHashMapOf, c793510Uxm);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), null, null, new AnonymousClass1(c793510Uxm, null), 3, null);
        }
    }

    public IntegratedLoginTransformer(BaseAccountFlowFragment fragment, C793370UxY params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = params;
    }
}
