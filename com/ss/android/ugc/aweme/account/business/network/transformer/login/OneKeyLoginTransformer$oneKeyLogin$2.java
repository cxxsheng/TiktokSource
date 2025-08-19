package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794690Uzg;
import X.C0V0J;
import X.C0V1C;
import X.C778600UZj;
import X.C794660Uzd;
import X.C794670Uze;
import X.C795230V1i;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyLoginConflictInterceptExp;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.user.network.UserApi;
import java.util.HashMap;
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
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyLoginTransformer$oneKeyLogin$2", f = "OneKeyLoginTransformer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class OneKeyLoginTransformer$oneKeyLogin$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C794660Uzd $authorizeCallback;
    public final /* synthetic */ C794670Uze $loginByTicketCallback;
    public final /* synthetic */ AbstractC794690Uzg $oneKeyLoginAdapter;
    public int label;
    public final /* synthetic */ OneKeyLoginTransformer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyLoginTransformer$oneKeyLogin$2(OneKeyLoginTransformer oneKeyLoginTransformer, C794660Uzd c794660Uzd, C794670Uze c794670Uze, AbstractC794690Uzg abstractC794690Uzg, Continuation<? super OneKeyLoginTransformer$oneKeyLogin$2> continuation) {
        super(2, continuation);
        this.this$0 = oneKeyLoginTransformer;
        this.$authorizeCallback = c794660Uzd;
        this.$loginByTicketCallback = c794670Uze;
        this.$oneKeyLoginAdapter = abstractC794690Uzg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneKeyLoginTransformer$oneKeyLogin$2(this.this$0, this.$authorizeCallback, this.$loginByTicketCallback, this.$oneKeyLoginAdapter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException, NumberFormatException {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C778600UZj c778600UZjLIZIZ = OneKeyLoginUtils.LIZIZ();
            if (AccountOneKeyLoginConflictInterceptExp.LIZ()) {
                String mobile = this.this$0.LIZLLL.getMobile();
                if (c778600UZjLIZIZ != null) {
                    str = c778600UZjLIZIZ.LJ;
                } else {
                    str = null;
                }
                if (!OneKeyLoginUtils.LIZLLL(mobile, str)) {
                    this.$authorizeCallback.LJ(new C0V1C("invalid mobile"));
                    return Unit.INSTANCE;
                }
            }
            if (c778600UZjLIZIZ != null) {
                C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.this$0.LIZJ.requireContext());
                String str2 = c778600UZjLIZIZ.LIZ;
                String str3 = c778600UZjLIZIZ.LIZJ;
                String str4 = c778600UZjLIZIZ.LIZLLL;
                boolean z = C795230V1i.LIZ;
                HashMap<String, String> mapLIZ = UserApi.LIZ();
                Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
                C795230V1i.LIZIZ(mapLIZ);
                c0v0jCreateBDAccountApi.LJJIIZ(str2, str3, str4, mapLIZ, this.$loginByTicketCallback);
            } else {
                this.$oneKeyLoginAdapter.LJ(new C0V1C(-1000, "等待预取token失败"));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
