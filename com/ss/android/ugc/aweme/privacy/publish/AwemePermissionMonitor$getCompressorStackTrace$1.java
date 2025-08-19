package com.ss.android.ugc.aweme.privacy.publish;

import X.C444480HOh;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor$getCompressorStackTrace$1", f = "AwemePermissionMonitor.kt", i = {}, l = {481}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class AwemePermissionMonitor$getCompressorStackTrace$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function3<String, String, String, Unit> $afterCompressorCallback;
    public final /* synthetic */ String $stack;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AwemePermissionMonitor$getCompressorStackTrace$1(String str, Function3<? super String, ? super String, ? super String, Unit> function3, Continuation<? super AwemePermissionMonitor$getCompressorStackTrace$1> continuation) {
        super(2, continuation);
        this.$stack = str;
        this.$afterCompressorCallback = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemePermissionMonitor$getCompressorStackTrace$1(this.$stack, this.$afterCompressorCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor$getCompressorStackTrace$1$1", f = "AwemePermissionMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor$getCompressorStackTrace$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function3<String, String, String, Unit> $afterCompressorCallback;
        public final /* synthetic */ String $stack;
        public final /* synthetic */ Ref.ObjectRef<String> $stack1;
        public final /* synthetic */ Ref.ObjectRef<String> $stack2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function3<? super String, ? super String, ? super String, Unit> function3, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$afterCompressorCallback = function3;
            this.$stack1 = objectRef;
            this.$stack2 = objectRef2;
            this.$stack = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$afterCompressorCallback, this.$stack1, this.$stack2, this.$stack, continuation);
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
                this.$afterCompressorCallback.invoke(this.$stack1.element, this.$stack2.element, this.$stack);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ?? r9;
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
            String str = this.$stack;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                r9 = "";
            } else {
                try {
                    byte[] bytes = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "com.ss.android.ugc", "", false, 4, (Object) null), "SourceFile", "", false, 4, (Object) null).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    String strEncodeToString = Base64.encodeToString(C444480HOh.LIZ(bytes), 2);
                    Intrinsics.checkNotNull(strEncodeToString);
                    str = strEncodeToString;
                    r9 = str;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pri.pu.ut.StackTraceCompressor", "compressStackTrace", "java/lang/Throwable", ProfileManager.VERSION);
                    r9 = str;
                }
            }
            int length = r9.length();
            int i2 = length / 2;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = r9;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = r9;
            if (length > 0) {
                ?? Substring = r9.substring(0, i2);
                Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
                objectRef.element = Substring;
                ?? Substring2 = r9.substring(i2, length);
                Intrinsics.checkNotNullExpressionValue(Substring2, "substring(...)");
                objectRef2.element = Substring2;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$afterCompressorCallback, objectRef, objectRef2, this.$stack, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
