package com.ss.android.ugc.aweme.account.business.integration.ui;

import X.C778530UZc;
import X.C798360VDj;
import com.bytedance.common.profilesdk.ProfileManager;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate$loginClick$1$1", f = "IntegratedLoginFragmentDelegate.kt", i = {0, 0}, l = {371}, m = "invokeSuspend", n = {"mobParams", "phoneParams"}, s = {"L$0", "L$1"})
/* loaded from: classes13.dex */
public final class IntegratedLoginFragmentDelegate$loginClick$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IntegratedUser $user;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ IntegratedLoginFragmentDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedLoginFragmentDelegate$loginClick$1$1(IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate, IntegratedUser integratedUser, Continuation<? super IntegratedLoginFragmentDelegate$loginClick$1$1> continuation) {
        super(2, continuation);
        this.this$0 = integratedLoginFragmentDelegate;
        this.$user = integratedUser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IntegratedLoginFragmentDelegate$loginClick$1$1(this.this$0, this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        String str;
        HashMap<String, String> mapHashMapOf;
        C778530UZc c778530UZc;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c778530UZc = (C778530UZc) this.L$1;
                mapHashMapOf = (HashMap) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C798360VDj.LIZIZ.LIZIZ();
            Pair[] pairArr = new Pair[4];
            if (this.this$0.LJ().size() > 1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("is_notify_multi_account", str);
            pairArr[1] = TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZ(this.$user));
            pairArr[2] = TuplesKt.to("login_method", "integrated_one_click");
            pairArr[3] = TuplesKt.to("login_type", this.this$0.LJFF());
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            AccountIntegratedLoginUtils accountIntegratedLoginUtils = AccountIntegratedLoginUtils.LIZ;
            if (AccountIntegratedLoginUtils.LIZJ.get()) {
                c778530UZc = null;
            } else {
                c778530UZc = AccountIntegratedLoginUtils.LIZIZ;
                AccountIntegratedLoginUtils.LIZIZ = null;
            }
            IntegratedUser integratedUser = this.$user;
            this.L$0 = mapHashMapOf;
            this.L$1 = c778530UZc;
            this.label = 1;
            obj = accountIntegratedLoginUtils.LJII(integratedUser, c778530UZc, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate = this.this$0;
            integratedLoginFragmentDelegate.b.e = this.$user;
            HashMap<String, String> mapLIZJ = integratedLoginFragmentDelegate.LIZJ(new JSONObject());
            AccountIntegratedMobUtils.LJIIJJI(this.this$0.a, mapHashMapOf);
            this.this$0.b.fl1(this.$user);
            IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate2 = this.this$0;
            if (!integratedLoginFragmentDelegate2.b.Yk1(integratedLoginFragmentDelegate2.a, mapLIZJ, new HashMap<>())) {
                this.this$0.b.Zk1();
            }
        } else {
            IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate3 = this.this$0;
            integratedLoginFragmentDelegate3.b.al1(integratedLoginFragmentDelegate3.a, this.$user, c778530UZc, mapHashMapOf);
        }
        return Unit.INSTANCE;
    }
}
