package com.ss.android.ugc.aweme.account.utils;

import X.C0VHP;
import X.C0VHQ;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.network.UserApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.utils.LoginSuccessUtils$refreshAwemeUser$1", f = "LoginSuccessUtils.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class LoginSuccessUtils$refreshAwemeUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle;
    public final /* synthetic */ String $source;
    public final /* synthetic */ Ref.ObjectRef<User> $user;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginSuccessUtils$refreshAwemeUser$1(Ref.ObjectRef<User> objectRef, String str, Bundle bundle, Continuation<? super LoginSuccessUtils$refreshAwemeUser$1> continuation) {
        super(2, continuation);
        this.$user = objectRef;
        this.$source = str;
        this.$bundle = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginSuccessUtils$refreshAwemeUser$1(this.$user, this.$source, this.$bundle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.utils.LoginSuccessUtils$refreshAwemeUser$1$1", f = "LoginSuccessUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.utils.LoginSuccessUtils$refreshAwemeUser$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super User>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super User> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return UserApi.LIZIZ(null, true, "AuthSequenceManager_startLoginSuccess");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<User> objectRef;
        T t2;
        String uid;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String registerFrom = null;
        int i2 = 1;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = this.$user;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(null), 3, null);
            this.L$0 = objectRef;
            this.label = 1;
            Object objAwait = deferredAsync$default.await(this);
            t2 = objAwait;
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = t2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshAwemeUser success, uid:");
        User user = this.$user.element;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(" refreshFrom: ");
        sb.append(this.$source);
        AccountLog.LIZJ("LoginSuccessUtils", StringBuilderCache.release(sb));
        C0VHQ.LIZ.LJIIJ(0, this.$bundle, "", true);
        User user2 = this.$user.element;
        if (user2 != null) {
            registerFrom = user2.getRegisterFrom();
        }
        if (TextUtils.equals("hotsoon", registerFrom)) {
            String string = this.$bundle.getString("login_path", "");
            Intrinsics.checkNotNull(string);
            User user3 = this.$user.element;
            if (user3 != null && user3.getAwemeHotsoonAuth() > 0) {
                i2 = 0;
            }
            C0VHP.LJIIIIZZ(i2, string);
        }
        return Unit.INSTANCE;
    }
}
