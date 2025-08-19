package com.bytedance.sdk.xbridge.cn.protocol;

import X.C1430060nCz;
import X.C1520680pZ9;
import X.C1520690pZA;
import X.C1520740pZF;
import X.C1520950pZa;
import X.C1520960pZb;
import X.InterfaceC1520580pYz;
import X.InterfaceC1520620pZ3;
import X.InterfaceC1520640pZ5;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthErrorCode;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthMode;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.RefType;
import com.bytedance.sdk.xbridge.cn.service.BridgeLoader;
import com.bytedance.sdk.xbridge.cn.utils.ThreadPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.AbstractCollection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes26.dex */
public abstract class BDXBridge<INPUT, OUTPUT> implements BridgeLoader {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Map<String, Object> LJFF;
    public final Lazy LJI;
    public final C1520690pZA LJII;
    public BaseBDXBridgeContext LJIIIIZZ;
    public InterfaceC1520620pZ3<INPUT, OUTPUT> LJIIIZ;
    public volatile boolean LJIIJ;
    public final String containerId;

    public boolean dealWithNamespace(BaseBridgeCall<INPUT> call, BridgeResultCallback<OUTPUT> callback) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    public InterfaceC1520640pZ5<INPUT, OUTPUT> getBridgeCallInterceptor() {
        return null;
    }

    public abstract BaseBridgeHandler<INPUT, OUTPUT> getBridgeHandler();

    public IDLXBridgeMethod.XBridgeThreadType getThreadType(BaseBridgeCall<INPUT> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return null;
    }

    public boolean hasAsyncTask() {
        return false;
    }

    public abstract void onRelease();

    public void transmitJsbAuthResult$anniex_release(BaseBridgeCall<INPUT> call, C1520960pZb authResult) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(authResult, "authResult");
    }

    public final String getContainerId() {
        return this.containerId;
    }

    public final Context getContext() {
        return this.LIZ;
    }

    public final C1520690pZA getRuntimeConfig() {
        return this.LJII;
    }

    public final String getUrl() {
        return this.LIZJ;
    }

    public final C1520950pZa getAuthManager() {
        return (C1520950pZa) this.LIZIZ.getValue();
    }

    public final MethodFinder getInternalMethodFinder() {
        return (MethodFinder) this.LIZLLL.getValue();
    }

    public final void release() {
        if (hasAsyncTask()) {
            synchronized (this) {
                LIZ();
            }
        } else {
            LIZ();
        }
    }

    public final void LIZ() {
        Iterator it = ((List) this.LJ.getValue()).iterator();
        while (it.hasNext()) {
            ((MethodFinder) it.next()).release();
        }
        BaseBDXBridgeContext baseBDXBridgeContext = this.LJIIIIZZ;
        if (baseBDXBridgeContext != null) {
            baseBDXBridgeContext.release();
        }
        onRelease();
        this.LJIIJ = true;
    }

    public final void setUrl(String str) {
        this.LIZJ = str;
    }

    public final void setBridgeResultIntercept(InterfaceC1520620pZ3<INPUT, OUTPUT> intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        this.LJIIIZ = intercept;
    }

    public final void addSettings(Map<String, ? extends Object> settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LJFF.putAll(settings);
    }

    public final Object getSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((LinkedHashMap) this.LJFF).get(key);
    }

    public final void initialize(BaseBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        this.LJIIIIZZ = bridgeContext;
        bridgeContext.registerService(BridgeLoader.class, this);
    }

    public final void registerStatefulMethod(IDLXBridgeMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        getInternalMethodFinder().registerStatefulMethod(method);
    }

    @DebugMetadata(c = "com.bytedance.sdk.xbridge.cn.protocol.BDXBridge$handleCall$2", f = "BDXBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.sdk.xbridge.cn.protocol.BDXBridge$handleCall$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $handleMethod;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$handleMethod = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$handleMethod, continuation);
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
                this.$handleMethod.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.sdk.xbridge.cn.protocol.BDXBridge$handleCallV2$1", f = "BDXBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.sdk.xbridge.cn.protocol.BDXBridge$handleCallV2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BaseBridgeCall<INPUT> $call;
        public final /* synthetic */ BridgeResultCallback<OUTPUT> $callback;
        public int label;
        public final /* synthetic */ BDXBridge<INPUT, OUTPUT> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BDXBridge<INPUT, OUTPUT> bDXBridge, BaseBridgeCall<INPUT> baseBridgeCall, BridgeResultCallback<OUTPUT> bridgeResultCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bDXBridge;
            this.$call = baseBridgeCall;
            this.$callback = bridgeResultCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$call, this.$callback, continuation);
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
                this.this$0.realHandleCall(this.$call, this.$callback);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void addCustomMethodFinder(MethodFinder finder) {
        Intrinsics.checkNotNullParameter(finder, "finder");
        ((List) this.LJ.getValue()).add(finder);
    }

    public final void addUnSupportMethod(HashSet<String> method) {
        Intrinsics.checkNotNullParameter(method, "method");
        ((AbstractCollection) this.LJI.getValue()).addAll(method);
    }

    public final <T> void unRegisterService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        BaseBDXBridgeContext baseBDXBridgeContext = this.LJIIIIZZ;
        if (baseBDXBridgeContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerContext");
            baseBDXBridgeContext = null;
        }
        baseBDXBridgeContext.unRegisterService(clazz);
    }

    public final Map<String, Object> getParamsMap(BaseBridgeCall<INPUT> baseBridgeCall) {
        if (XBridge.INSTANCE.getConfig().LIZ) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("methodName", baseBridgeCall.getMethodName()), TuplesKt.to("url", baseBridgeCall.LIZLLL()), TuplesKt.to("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(baseBridgeCall.LIZ())));
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("methodName", baseBridgeCall.getMethodName()));
    }

    public final <T> void registerService(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        BaseBDXBridgeContext baseBDXBridgeContext = this.LJIIIIZZ;
        if (baseBDXBridgeContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerContext");
            baseBDXBridgeContext = null;
        }
        baseBDXBridgeContext.registerService(clazz, t2);
    }

    public final void addAuthenticator(Authenticator authenticator, AuthPriority priority) {
        Intrinsics.checkNotNullParameter(authenticator, "authenticator");
        Intrinsics.checkNotNullParameter(priority, "priority");
        C1520950pZa authManager = getAuthManager();
        authManager.getClass();
        if (C1520680pZ9.LIZ[priority.ordinal()] == 1) {
            authManager.LIZ.add(0, authenticator);
        } else {
            authManager.LIZ.add(authenticator);
        }
    }

    public final void addCustomMethodFinder(MethodFinder finder, Integer num) {
        Intrinsics.checkNotNullParameter(finder, "finder");
        if (num == null) {
            addCustomMethodFinder(finder);
        } else {
            ((List) this.LJ.getValue()).add(num.intValue(), finder);
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.BridgeLoader
    public IDLXBridgeMethod findMethod(String bizId, String methodName) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        IDLXBridgeMethod iDLXBridgeMethod = C1430060nCz.LIZJ.get(bizId, methodName);
        if (iDLXBridgeMethod != null) {
            return iDLXBridgeMethod;
        }
        Iterator it = ((List) this.LJ.getValue()).iterator();
        while (it.hasNext()) {
            IDLXBridgeMethod iDLXBridgeMethodFindMethod = ((MethodFinder) it.next()).findMethod(bizId, methodName);
            if (iDLXBridgeMethodFindMethod != null) {
                return iDLXBridgeMethodFindMethod;
            }
        }
        return null;
    }

    public BDXBridge(Context context, String containerId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.LIZ = context;
        this.containerId = containerId;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(211));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(469));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 256));
        this.LJFF = new LinkedHashMap();
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(45));
        this.LJII = new C1520690pZA();
    }

    public final void handleCallV2(final BaseBridgeCall<INPUT> call, final BridgeResultCallback<OUTPUT> callback) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IDLXBridgeMethod.XBridgeThreadType threadType = getThreadType(call);
        call.LJIIL = threadType;
        if (threadType != null) {
            int i = C1520740pZF.LIZ[threadType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (ThreadPool.LIZ()) {
                            realHandleCall(call, callback);
                            return;
                        } else {
                            ThreadPool.LIZJ(new Runnable(this) { // from class: X.0pIX
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ BDXBridge<INPUT, OUTPUT> a;

                                {
                                    this.a = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.realHandleCall(call, callback);
                                }
                            });
                            return;
                        }
                    }
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, ExecutorsKt.from((ExecutorService) OptimizeConfigKt.LIZ.getValue()), null, new AnonymousClass1(this, call, callback, null), 2, null);
                    return;
                }
            } else {
                realHandleCall(call, callback);
                return;
            }
        }
        Lazy lazy = OptimizeConfigKt.LIZ;
        if (Intrinsics.areEqual(getSettings("can_run_in_background_fix"), Boolean.FALSE)) {
            ThreadPool.LIZJ(new Runnable(this) { // from class: X.0pIY
                public CallbackRunnable _d_p;
                public final /* synthetic */ BDXBridge<INPUT, OUTPUT> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.realHandleCall(call, callback);
                }
            });
        } else {
            realHandleCall(call, callback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleCall(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<INPUT> r22, com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback<OUTPUT> r23) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.protocol.BDXBridge.handleCall(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall, com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realHandleCall(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<INPUT> r22, com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback<OUTPUT> r23) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.protocol.BDXBridge.realHandleCall(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall, com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback):void");
    }

    public final <T> void registerService(Class<T> clazz, T t2, RefType refType) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(refType, "refType");
        BaseBDXBridgeContext baseBDXBridgeContext = this.LJIIIIZZ;
        if (baseBDXBridgeContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerContext");
            baseBDXBridgeContext = null;
        }
        baseBDXBridgeContext.registerService(clazz, t2, refType);
    }

    public static void LIZIZ(BaseBridgeCall baseBridgeCall, C1520960pZb c1520960pZb, IDLXBridgeMethod iDLXBridgeMethod) {
        String value;
        String desc;
        String value2;
        baseBridgeCall.LJIIZILJ = c1520960pZb.LIZ;
        AuthErrorCode authErrorCode = c1520960pZb.LIZLLL;
        if (authErrorCode == null) {
            authErrorCode = AuthErrorCode.UN_KNOWN;
        }
        Intrinsics.checkNotNullParameter(authErrorCode, "<set-?>");
        baseBridgeCall.LJIJI = c1520960pZb.LJI;
        baseBridgeCall.LJIILLIIL = c1520960pZb.LJIIJJI;
        baseBridgeCall.LJIL = c1520960pZb.LIZ();
        String str = c1520960pZb.LJIIJ;
        if (str == null) {
            str = "0";
        }
        baseBridgeCall.LJIILIIL = str;
        baseBridgeCall.LJIILJJIL = "0";
        AuthBridgeAccess authBridgeAccess = c1520960pZb.LJII;
        if (authBridgeAccess == null || (value = authBridgeAccess.getValue()) == null) {
            value = iDLXBridgeMethod.getAccess().getValue();
        }
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        baseBridgeCall.LJJ = value;
        AuthMode authMode = c1520960pZb.LJIIL;
        String str2 = "unset";
        if (authMode == null || (desc = authMode.getDesc()) == null) {
            desc = "unset";
        }
        baseBridgeCall.LJJII = desc;
        baseBridgeCall.LJJI = c1520960pZb.LJIIIIZZ.getCode();
        AuthBridgeAccess authBridgeAccess2 = c1520960pZb.LJIIIZ;
        if (authBridgeAccess2 != null && (value2 = authBridgeAccess2.getValue()) != null) {
            str2 = value2;
        }
        baseBridgeCall.LJJIFFI = str2;
        baseBridgeCall.LJJIIJ = c1520960pZb.LJIILJJIL;
        baseBridgeCall.LJJIIZI = c1520960pZb.LJFF;
        if (baseBridgeCall instanceof WebBridgeCall) {
            WebBridgeCall webBridgeCall = (WebBridgeCall) baseBridgeCall;
            webBridgeCall.LJJJJ = c1520960pZb.LJIILIIL.getCode();
            webBridgeCall.LJJJJI = c1520960pZb.LJIILL;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.BridgeLoader
    public IDLXBridgeMethod findMethod(String bizId, String methodName, String sessionId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (((HashSet) this.LJI.getValue()).contains(methodName)) {
            return null;
        }
        IDLXBridgeMethod iDLXBridgeMethod = C1430060nCz.LIZJ.get(bizId, methodName);
        if (iDLXBridgeMethod != null) {
            return iDLXBridgeMethod;
        }
        Iterator it = ((List) this.LJ.getValue()).iterator();
        while (it.hasNext()) {
            IDLXBridgeMethod iDLXBridgeMethodFindMethod = ((MethodFinder) it.next()).findMethod(bizId, methodName);
            if (iDLXBridgeMethodFindMethod != null) {
                return iDLXBridgeMethodFindMethod;
            }
        }
        return null;
    }

    public final InterfaceC1520580pYz<OUTPUT> getInterceptorCallBack(final BaseBridgeCall<INPUT> call, final INPUT input, final IDLXBridgeMethod method, final BridgeCallContext callContext, final BridgeResultCallback<OUTPUT> resultCallBack) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        Intrinsics.checkNotNullParameter(resultCallBack, "resultCallBack");
        return new InterfaceC1520580pYz<OUTPUT>(call, callContext, this, input, method, resultCallBack) { // from class: X.0pZ2
            public final /* synthetic */ INPUT LIZ;
            public final /* synthetic */ IDLXBridgeMethod LIZIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = input;
                this.LIZIZ = method;
            }
        };
    }
}
