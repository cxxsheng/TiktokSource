package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C1835430xko;
import X.C1838770xqC;
import X.C575850MbU;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoContactWithActivitySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$startMangoContactSelectPanel$1", f = "MangoContactSelectHelper.kt", i = {0, 0}, l = {141, 156}, m = "invokeSuspend", n = {"$this$launch", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes6.dex */
public final class MangoContactSelectHelper$startMangoContactSelectPanel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ C575850MbU $params;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MangoContactSelectHelper$startMangoContactSelectPanel$1(C575850MbU c575850MbU, FragmentActivity fragmentActivity, Continuation<? super MangoContactSelectHelper$startMangoContactSelectPanel$1> continuation) {
        super(2, continuation);
        this.$params = c575850MbU;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MangoContactSelectHelper$startMangoContactSelectPanel$1 mangoContactSelectHelper$startMangoContactSelectPanel$1 = new MangoContactSelectHelper$startMangoContactSelectPanel$1(this.$params, this.$activity, continuation);
        mangoContactSelectHelper$startMangoContactSelectPanel$1.L$0 = obj;
        return mangoContactSelectHelper$startMangoContactSelectPanel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$startMangoContactSelectPanel$1$1", f = "MangoContactSelectHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$startMangoContactSelectPanel$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $activity;
        public final /* synthetic */ boolean $hasSocialGroup;
        public final /* synthetic */ C575850MbU $params;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, FragmentActivity fragmentActivity, C575850MbU c575850MbU, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$hasSocialGroup = z;
            this.$activity = fragmentActivity;
            this.$params = c575850MbU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$hasSocialGroup, this.$activity, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$hasSocialGroup) {
                    MangoContactSelectHelper.LJIIIZ(this.$activity, this.$params);
                } else {
                    FragmentActivity context = this.$activity;
                    C575850MbU c575850MbU = this.$params;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_CONTACT, "startMangoCreateGroupPanelDirectly", null);
                    if (ABMangoContactWithActivitySetting.LIZ()) {
                        ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(c575850MbU, 525);
                        Intrinsics.checkNotNullParameter(context, "context");
                        ContactSelectActivity.e = aLambdaS897S0100000_13;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) ContactSelectActivity.class));
                    } else if (context != null) {
                        new MangoCreateGroupPanelHelper(context, false, c575850MbU, false, true, null, new ALambdaS973S0100000_36(c575850MbU, 34)).LIZIZ();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        CoroutineScope coroutineScope;
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            jCurrentTimeMillis = System.currentTimeMillis();
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this.$params, 524);
            AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(173);
            this.L$0 = coroutineScope;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            obj = C1838770xqC.LJIIIZ(aLambdaS897S0100000_13, aFLambdaS424S0000000_11);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean z = !((Collection) obj).isEmpty();
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("querySocialGroup cost = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        CoroutineScopeKt.ensureActive(coroutineScope);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(z, this.$activity, this.$params, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
