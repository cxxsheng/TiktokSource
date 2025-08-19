package com.ss.android.ugc.aweme.account.business.integration.ui;

import X.C778530UZc;
import X.C798360VDj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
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
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.integration.ui.AccountIntegratedLoginContainerFragment$loginClick$1", f = "AccountIntegratedLoginContainerFragment.kt", i = {0, 0}, l = {278}, m = "invokeSuspend", n = {"phoneOneKeyLoginParam", "mobParams"}, s = {"L$0", "L$1"})
/* loaded from: classes13.dex */
public final class AccountIntegratedLoginContainerFragment$loginClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IntegratedUser $user;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AccountIntegratedLoginContainerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountIntegratedLoginContainerFragment$loginClick$1(AccountIntegratedLoginContainerFragment accountIntegratedLoginContainerFragment, IntegratedUser integratedUser, Continuation<? super AccountIntegratedLoginContainerFragment$loginClick$1> continuation) {
        super(2, continuation);
        this.this$0 = accountIntegratedLoginContainerFragment;
        this.$user = integratedUser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountIntegratedLoginContainerFragment$loginClick$1(this.this$0, this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        C778530UZc c778530UZc;
        String str;
        HashMap<String, String> mapHashMapOf;
        IntegratedLoginViewModel integratedLoginViewModel;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                mapHashMapOf = (HashMap) this.L$1;
                c778530UZc = (C778530UZc) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C798360VDj.LIZIZ.LIZIZ();
            AccountIntegratedLoginUtils accountIntegratedLoginUtils = AccountIntegratedLoginUtils.LIZ;
            if (AccountIntegratedLoginUtils.LIZJ.get()) {
                c778530UZc = null;
            } else {
                c778530UZc = AccountIntegratedLoginUtils.LIZIZ;
                AccountIntegratedLoginUtils.LIZIZ = null;
            }
            Pair[] pairArr = new Pair[4];
            if (this.this$0.sW().size() > 1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("is_notify_multi_account", str);
            pairArr[1] = TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZ(this.$user));
            pairArr[2] = TuplesKt.to("login_method", "integrated_one_click");
            pairArr[3] = TuplesKt.to("login_type", this.this$0.uW());
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            IntegratedUser integratedUser = this.$user;
            this.L$0 = c778530UZc;
            this.L$1 = mapHashMapOf;
            this.label = 1;
            obj = accountIntegratedLoginUtils.LJII(integratedUser, c778530UZc, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            AccountIntegratedLoginContainerFragment accountIntegratedLoginContainerFragment = this.this$0;
            IntegratedLoginViewModel integratedLoginViewModel2 = accountIntegratedLoginContainerFragment.S;
            if (integratedLoginViewModel2 != null) {
                integratedLoginViewModel2.e = this.$user;
            }
            HashMap<String, String> mapPW = accountIntegratedLoginContainerFragment.pW(new JSONObject());
            AccountIntegratedMobUtils.LJIIJJI(this.this$0, mapHashMapOf);
            IntegratedLoginViewModel integratedLoginViewModel3 = this.this$0.S;
            if (integratedLoginViewModel3 != null) {
                integratedLoginViewModel3.fl1(this.$user);
            }
            IntegratedLoginViewModel integratedLoginViewModel4 = this.this$0.S;
            if ((integratedLoginViewModel4 == null || !integratedLoginViewModel4.Yk1(this.this$0, mapPW, new HashMap<>())) && (integratedLoginViewModel = this.this$0.S) != null) {
                integratedLoginViewModel.Zk1();
            }
        } else {
            AccountIntegratedLoginContainerFragment accountIntegratedLoginContainerFragment2 = this.this$0;
            IntegratedLoginViewModel integratedLoginViewModel5 = accountIntegratedLoginContainerFragment2.S;
            if (integratedLoginViewModel5 != null) {
                integratedLoginViewModel5.al1(accountIntegratedLoginContainerFragment2, this.$user, c778530UZc, mapHashMapOf);
            }
        }
        return Unit.INSTANCE;
    }
}
