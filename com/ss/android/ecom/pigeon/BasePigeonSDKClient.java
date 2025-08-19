package com.ss.android.ecom.pigeon;

import X.C1099140ebF;
import X.C1100420edJ;
import X.C1100450edM;
import X.C1100700edl;
import X.C1100780edt;
import X.C1100830edy;
import X.InterfaceC1099990ecc;
import X.InterfaceC1100100ecn;
import X.InterfaceC1100940ee9;
import X.InterfaceC1101100eeP;
import X.InterfaceC376380EiX;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.init.impl.AbsPigeonBridge;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.conv.ConvDomainService;
import com.ss.android.ecom.pigeon.conv.PigeonChannelService;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelGroup;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.user.UserDomainService;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes19.dex */
public abstract class BasePigeonSDKClient implements InterfaceC1101100eeP {
    public PigeonChannelService channelService;
    public volatile ConvDomainService convService;
    public volatile int currentLoginState;
    public volatile PigeonSessionInfo currentSessionInfo;
    public InterfaceC1100100ecn depContext;
    public final C1099140ebF dummyCallback;
    public C1100420edJ internalContext;
    public final ReentrantReadWriteLock lock;
    public long loginStartTimeMs;
    public volatile C1100450edM msgService;
    public List<IOperationCallback<Unit>> pendingLoginListenerList;
    public AbsPigeonBridge pigeonBridgeInstance;
    public PigeonOptions pigeonOptionInstance;
    public final IMProxyClient proxyClient;
    public final Function0<PigeonSessionInfo> sessionGetter;
    public final Function1<PigeonSessionInfo, Unit> sessionSetter;
    public volatile UserDomainService userService;

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient", f = "BasePigeonSDKClient.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {250, 261, 266, 267}, m = "loginPigeon", n = {"this", "pigeonBizType", "userLoginResultArg", "this", "pigeonBizType", "userInfoTask", "this", "pigeonBizType", "linkInfoTask", "this", "pigeonBizType", "userInfoContainer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasePigeonSDKClient.this.loginPigeon(null, null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient", f = "BasePigeonSDKClient.kt", i = {0}, l = {402}, m = "runActivation", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430111 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2430111(Continuation<? super C2430111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasePigeonSDKClient.this.runActivation(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient", f = "BasePigeonSDKClient.kt", i = {0, 1}, l = {428, 444}, m = "runLogin", n = {"this", "this"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430131 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2430131(Continuation<? super C2430131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasePigeonSDKClient.this.runLogin(null, null, this);
        }
    }

    public final PigeonSessionInfo getCurrentSessionInfo() {
        return this.currentSessionInfo;
    }

    public final IMProxyClient getProxyClient() {
        return this.proxyClient;
    }

    public final void fetchAllConversation() {
        this.proxyClient.getConversationListModel().getAllConversation();
    }

    public final void fetchAllRemainConversation() {
        this.proxyClient.getConversationListModel().getAllRemainConversation();
    }

    public final PigeonChannelService getChannelService() {
        PigeonChannelService pigeonChannelService = this.channelService;
        if (pigeonChannelService != null) {
            return pigeonChannelService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("channelService");
        return null;
    }

    public final ConvDomainService getConvService() {
        ConvDomainService convDomainService = this.convService;
        if (convDomainService != null) {
            return convDomainService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("convService");
        return null;
    }

    public final InterfaceC1100100ecn getDepContext() {
        InterfaceC1100100ecn interfaceC1100100ecn = this.depContext;
        if (interfaceC1100100ecn != null) {
            return interfaceC1100100ecn;
        }
        Intrinsics.throwUninitializedPropertyAccessException("depContext");
        return null;
    }

    public final C1100420edJ getInternalContext() {
        C1100420edJ c1100420edJ = this.internalContext;
        if (c1100420edJ != null) {
            return c1100420edJ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalContext");
        return null;
    }

    public final C1100450edM getMsgService() {
        C1100450edM c1100450edM = this.msgService;
        if (c1100450edM != null) {
            return c1100450edM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("msgService");
        return null;
    }

    public final PigeonOptions getPigeonOptionInstance() {
        PigeonOptions pigeonOptions = this.pigeonOptionInstance;
        if (pigeonOptions != null) {
            return pigeonOptions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pigeonOptionInstance");
        return null;
    }

    public final UserDomainService getUserService() {
        UserDomainService userDomainService = this.userService;
        if (userDomainService != null) {
            return userDomainService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userService");
        return null;
    }

    public final void refreshLoadedConversations() {
        this.proxyClient.getConversationListModel().refreshLoadedConversations();
    }

    public int getLoginStateEnum() {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        try {
            return this.currentLoginState;
        } finally {
            lock.unlock();
        }
    }

    public PigeonSessionInfo getSessionInfo() {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        try {
            return this.currentSessionInfo;
        } finally {
            lock.unlock();
        }
    }

    public void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release ");
        sb.append(this);
        PigeonLogger.ii(BuildConfig.BUILD_TYPE, StringBuilderCache.release(sb));
        this.currentLoginState = 0;
        this.proxyClient.release();
        if (this.channelService != null) {
            ((LinkedHashMap) getChannelService().LJFF).clear();
        }
        if (this.convService != null) {
            getConvService().getClass();
        }
    }

    public void deactivate() {
        int readHoldCount;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loginProcess#deactivate@loginState");
        sb.append(this.currentLoginState);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sessionInfo ");
        sb2.append(this.currentSessionInfo);
        sb2.append(", ");
        sb2.append(this);
        PigeonLogger.ii(strRelease, StringBuilderCache.release(sb2));
        ConvDomainService convService = getConvService();
        convService.LIZ.deactivate();
        IPigeonFrontierDepend iPigeonFrontierDependDZ0 = convService.LIZIZ.dZ0();
        iPigeonFrontierDependDZ0.removeListener(convService);
        iPigeonFrontierDependDZ0.tryDisconnect();
        ((InterfaceC376380EiX) convService.LJII.getValue()).LIZIZ();
        C1100830edy.g = true;
        ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.currentLoginState == 100) {
                this.currentLoginState = 101;
                return;
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void setCurrentSessionInfo(PigeonSessionInfo pigeonSessionInfo) {
        this.currentSessionInfo = pigeonSessionInfo;
    }

    public final void setChannelService(PigeonChannelService pigeonChannelService) {
        Intrinsics.checkNotNullParameter(pigeonChannelService, "<set-?>");
        this.channelService = pigeonChannelService;
    }

    public final void setConvService(ConvDomainService convDomainService) {
        Intrinsics.checkNotNullParameter(convDomainService, "<set-?>");
        this.convService = convDomainService;
    }

    public final void setDepContext(InterfaceC1100100ecn interfaceC1100100ecn) {
        Intrinsics.checkNotNullParameter(interfaceC1100100ecn, "<set-?>");
        this.depContext = interfaceC1100100ecn;
    }

    public final void setInternalContext(C1100420edJ c1100420edJ) {
        Intrinsics.checkNotNullParameter(c1100420edJ, "<set-?>");
        this.internalContext = c1100420edJ;
    }

    public final void setMsgService(C1100450edM c1100450edM) {
        Intrinsics.checkNotNullParameter(c1100450edM, "<set-?>");
        this.msgService = c1100450edM;
    }

    public final void setPigeonOptionInstance(PigeonOptions pigeonOptions) {
        Intrinsics.checkNotNullParameter(pigeonOptions, "<set-?>");
        this.pigeonOptionInstance = pigeonOptions;
    }

    public final void setUserService(UserDomainService userDomainService) {
        Intrinsics.checkNotNullParameter(userDomainService, "<set-?>");
        this.userService = userDomainService;
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$2", f = "BasePigeonSDKClient.kt", i = {}, l = {406}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2430122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
        public final /* synthetic */ PigeonSessionInfo $session;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430122(PigeonSessionInfo pigeonSessionInfo, Continuation<? super C2430122> continuation) {
            super(2, continuation);
            this.$session = pigeonSessionInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2430122 c2430122 = BasePigeonSDKClient.this.new C2430122(this.$session, continuation);
            c2430122.L$0 = obj;
            return c2430122;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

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
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new BasePigeonSDKClient$runActivation$2$taskGroup$1(BasePigeonSDKClient.this, this.$session, null), 3, null));
                this.label = 1;
                obj = AwaitKt.awaitAll(listListOf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ebF] */
    public BasePigeonSDKClient(IMProxyClient proxyClient) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        this.proxyClient = proxyClient;
        this.sessionGetter = new ALambdaS856S0100000_25(this, 94);
        this.sessionSetter = new ALambdaS909S0100000_25(this, 45);
        this.lock = new ReentrantReadWriteLock();
        this.pendingLoginListenerList = new ArrayList();
        this.dummyCallback = new IOperationCallback<Unit>() { // from class: X.0ebF
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(Unit data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        };
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$2", f = "BasePigeonSDKClient.kt", i = {}, l = {451}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2430142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Object>>, Object> {
        public final /* synthetic */ PigeonSessionInfo $sessionInfo;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430142(PigeonSessionInfo pigeonSessionInfo, Continuation<? super C2430142> continuation) {
            super(2, continuation);
            this.$sessionInfo = pigeonSessionInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2430142 c2430142 = BasePigeonSDKClient.this.new C2430142(this.$sessionInfo, continuation);
            c2430142.L$0 = obj;
            return c2430142;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Object>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objAwaitAll = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objAwaitAll);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objAwaitAll);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Deferred[]{BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BasePigeonSDKClient$runLogin$2$taskGroup$1(BasePigeonSDKClient.this, null), 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BasePigeonSDKClient$runLogin$2$taskGroup$2(BasePigeonSDKClient.this, this.$sessionInfo, null), 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BasePigeonSDKClient$runLogin$2$taskGroup$3(BasePigeonSDKClient.this, null), 3, null)});
                this.label = 1;
                objAwaitAll = AwaitKt.awaitAll(listListOf, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return objAwaitAll;
        }
    }

    public static final void runActivation$lambda$12(BasePigeonSDKClient this$0) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ReentrantReadWriteLock reentrantReadWriteLock = this$0.lock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this$0.currentLoginState = 100;
            this$0.notifyLoginSuccess(true, "activate");
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static final void runLogin$lambda$14(BasePigeonSDKClient this$0) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ReentrantReadWriteLock reentrantReadWriteLock = this$0.lock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this$0.currentLoginState = 100;
            notifyLoginSuccess$default(this$0, false, null, 3, null);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void notifyLoginFail(PigeonError pigeonError) {
        long jUptimeMillis;
        Iterator<T> it = this.pendingLoginListenerList.iterator();
        while (it.hasNext()) {
            ((IOperationCallback) it.next()).onFail(pigeonError);
        }
        this.pendingLoginListenerList.clear();
        try {
            C1100780edt c1100780edt = new C1100780edt(getDepContext(), "pigeon_login_result");
            int errorCode = pigeonError.getErrorCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pigeonError.getErrorMsg());
            sb.append('|');
            sb.append(pigeonError.LIZJ);
            String strRelease = StringBuilderCache.release(sb);
            if (this.loginStartTimeMs > 0) {
                jUptimeMillis = SystemClock.uptimeMillis() - this.loginStartTimeMs;
            } else {
                jUptimeMillis = -1;
            }
            c1100780edt.LIZLLL(errorCode, jUptimeMillis, strRelease, false);
            c1100780edt.LIZJ();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.BasePigeonSDKClient", "notifyLoginFail", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.loginStartTimeMs = 0L;
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginInternal$2", f = "BasePigeonSDKClient.kt", i = {}, l = {CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginInternal$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ UserLoginResult $loginResult;
        public final /* synthetic */ String $pigeonBizType;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, UserLoginResult userLoginResult, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pigeonBizType = str;
            this.$loginResult = userLoginResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasePigeonSDKClient.this.new AnonymousClass2(this.$pigeonBizType, this.$loginResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int readHoldCount;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loginProcess#login@loginState");
                    sb.append(BasePigeonSDKClient.this.currentLoginState);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("login coroutine running: ");
                    sb2.append(this.$pigeonBizType);
                    PigeonLogger.ii(strRelease, StringBuilderCache.release(sb2));
                    BasePigeonSDKClient basePigeonSDKClient = BasePigeonSDKClient.this;
                    String str = this.$pigeonBizType;
                    UserLoginResult userLoginResult = this.$loginResult;
                    this.label = 1;
                    if (basePigeonSDKClient.runLogin(str, userLoginResult, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.BasePigeonSDKClient$loginInternal$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loginProcess#login@loginState");
                sb3.append(BasePigeonSDKClient.this.currentLoginState);
                PigeonLogger.ee(StringBuilderCache.release(sb3), "onRunLoginException, mutate to default", e);
                BasePigeonSDKClient basePigeonSDKClient2 = BasePigeonSDKClient.this;
                ReentrantReadWriteLock reentrantReadWriteLock = basePigeonSDKClient2.lock;
                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                int i2 = 0;
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                } else {
                    readHoldCount = 0;
                }
                for (int i3 = 0; i3 < readHoldCount; i3++) {
                    lock.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    basePigeonSDKClient2.currentLoginState = 0;
                    PigeonError.Companion.getClass();
                    basePigeonSDKClient2.notifyLoginFail(PigeonError.Companion.LIZIZ(e));
                } finally {
                    while (i2 < readHoldCount) {
                        lock.lock();
                        i2++;
                    }
                    writeLock.unlock();
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginInternal$3", f = "BasePigeonSDKClient.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginInternal$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IOperationCallback<Unit> $callback;
        public final /* synthetic */ UserLoginResult $loginResult;
        public final /* synthetic */ String $pigeonBizType;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(String str, UserLoginResult userLoginResult, IOperationCallback<? super Unit> iOperationCallback, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$pigeonBizType = str;
            this.$loginResult = userLoginResult;
            this.$callback = iOperationCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasePigeonSDKClient.this.new AnonymousClass3(this.$pigeonBizType, this.$loginResult, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Finally extract failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int readHoldCount;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    PigeonLogger.ii("loginProcess#login@loginState" + BasePigeonSDKClient.this.currentLoginState, "activation coroutine running: " + this.$pigeonBizType);
                    BasePigeonSDKClient basePigeonSDKClient = BasePigeonSDKClient.this;
                    this.label = 1;
                    if (basePigeonSDKClient.runActivation(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.BasePigeonSDKClient$loginInternal$3", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                PigeonLogger.ee("loginProcess#login@loginState" + BasePigeonSDKClient.this.currentLoginState, "onRunLoginException, mutate to default", e);
                BasePigeonSDKClient basePigeonSDKClient2 = BasePigeonSDKClient.this;
                ReentrantReadWriteLock reentrantReadWriteLock = basePigeonSDKClient2.lock;
                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                int i2 = 0;
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                } else {
                    readHoldCount = 0;
                }
                for (int i3 = 0; i3 < readHoldCount; i3++) {
                    lock.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    basePigeonSDKClient2.currentLoginState = 0;
                    while (i2 < readHoldCount) {
                        lock.lock();
                        i2++;
                    }
                    writeLock.unlock();
                    BasePigeonSDKClient.this.loginInternal(this.$pigeonBizType, this.$loginResult, this.$callback);
                } catch (Throwable th) {
                    while (i2 < readHoldCount) {
                        lock.lock();
                        i2++;
                    }
                    writeLock.unlock();
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runActivation(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ecom.pigeon.BasePigeonSDKClient.C2430111
            if (r0 == 0) goto L89
            r8 = r10
            com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$1 r8 = (com.ss.android.ecom.pigeon.BasePigeonSDKClient.C2430111) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L89
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r1 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            java.lang.String r6 = "login@loginState"
            java.lang.String r4 = "loginProcess#runActivation"
            r5 = 1
            if (r0 == 0) goto L4f
            if (r0 != r5) goto L8f
            java.lang.Object r2 = r8.L$0
            com.ss.android.ecom.pigeon.BasePigeonSDKClient r2 = (com.ss.android.ecom.pigeon.BasePigeonSDKClient) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            int r0 = r2.currentLoginState
            r1.append(r0)
            java.lang.String r0 = "#runActivation activate success!"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ecom.pigeon.base.PigeonLogger.ii(r4, r0)
            Y.ARunnableS361S0100000_25 r1 = new Y.ARunnableS361S0100000_25
            r0 = 9
            r1.<init>(r2, r0)
            com.ss.android.ecom.pigeon.base.utils.ThreadUtilsKt.LIZIZ(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4f:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            int r0 = r9.currentLoginState
            r1.append(r0)
            java.lang.String r0 = "#runActivation ready to activate domains!"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ecom.pigeon.base.PigeonLogger.ii(r4, r0)
            com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo r3 = r9.getSessionInfo()
            if (r3 == 0) goto L97
            com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers r0 = com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r2 = r0.getDefault()
            com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$2 r1 = new com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$2
            r0 = 0
            r1.<init>(r3, r0)
            r8.L$0 = r9
            r8.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r8)
            if (r0 != r7) goto L87
            return r7
        L87:
            r2 = r9
            goto L2a
        L89:
            com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$1 r8 = new com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$1
            r8.<init>(r10)
            goto L12
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L97:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.BasePigeonSDKClient.runActivation(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void logout(IOperationCallback<? super Unit> iOperationCallback) {
        int i;
        int readHoldCount;
        if (this.convService != null && this.channelService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loginProcess#logout@loginState");
            sb.append(this.currentLoginState);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sessionInfo ");
            sb2.append(this.currentSessionInfo);
            sb2.append(", ");
            sb2.append(this);
            PigeonLogger.ii(strRelease, StringBuilderCache.release(sb2));
            C1100450edM msgService = getMsgService();
            msgService.LIZ.LIZIZ(msgService.LJI);
            ConvDomainService convService = getConvService();
            ((InterfaceC1100940ee9) convService.LJFF.getValue()).onLogout();
            convService.LIZ.logout();
            IPigeonFrontierDepend iPigeonFrontierDependDZ0 = convService.LIZIZ.dZ0();
            iPigeonFrontierDependDZ0.removeListener(convService);
            iPigeonFrontierDependDZ0.tryDisconnect();
            ((InterfaceC376380EiX) convService.LJII.getValue()).LIZIZ();
            C1100830edy.g = true;
            PigeonChannelService channelService = getChannelService();
            synchronized (channelService) {
                i = 0;
                channelService.LJI = false;
                Iterator it = ((LinkedHashMap) channelService.LJFF).entrySet().iterator();
                while (it.hasNext()) {
                    ((AbsPigeonChannel) ((Map.Entry) it.next()).getValue()).onDestroy();
                }
            }
            ((InterfaceC1099990ecc) channelService.LJII.getValue()).stop();
            ((InterfaceC1099990ecc) channelService.LJIIIIZZ.getValue()).stop();
            ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                this.currentSessionInfo = null;
                this.currentLoginState = 0;
                PigeonError pigeonError = new PigeonError(10500);
                pigeonError.LIZJ = "logout";
                notifyLoginFail(pigeonError);
                if (iOperationCallback != null) {
                    iOperationCallback.onSuccess(Unit.INSTANCE);
                    return;
                }
                return;
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
        PigeonLogger.ee("loginProcess#logout", "convService or channelService has not been initialized!");
    }

    private final void notifyLoginSuccess(boolean z, String str) {
        long jUptimeMillis;
        int i;
        Iterator<T> it = this.pendingLoginListenerList.iterator();
        while (it.hasNext()) {
            ((IOperationCallback) it.next()).onSuccess(Unit.INSTANCE);
        }
        this.pendingLoginListenerList.clear();
        try {
            C1100780edt c1100780edt = new C1100780edt(getDepContext(), "pigeon_login_result");
            if (this.loginStartTimeMs > 0) {
                jUptimeMillis = SystemClock.uptimeMillis() - this.loginStartTimeMs;
            } else {
                jUptimeMillis = -1;
            }
            c1100780edt.LIZLLL(0, jUptimeMillis, "", true);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            c1100780edt.LIZ(Integer.valueOf(i), "is_direct_success");
            c1100780edt.LIZ(str, "source");
            c1100780edt.LIZJ();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.BasePigeonSDKClient", "notifyLoginSuccess", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.loginStartTimeMs = 0L;
    }

    public final PigeonChannelGroup getGroupChannel(String pigeonBizType, int i) {
        PigeonChannelGroup pigeonChannelGroup;
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        PigeonChannelService channelService = getChannelService();
        synchronized (channelService) {
            Pair<Integer, String> pair = new Pair<>(Integer.valueOf(i), pigeonBizType);
            Object obj = ((LinkedHashMap) channelService.LJFF).get(pair);
            if ((obj instanceof PigeonChannelGroup) && (pigeonChannelGroup = (PigeonChannelGroup) obj) != null) {
                return pigeonChannelGroup;
            }
            PigeonChannelGroup pigeonChannelGroup2 = new PigeonChannelGroup(channelService.LIZ, channelService.LIZJ, channelService.LIZIZ, channelService.LIZLLL, pigeonBizType, i, channelService.LJ.invoke());
            channelService.LJFF.put(pair, pigeonChannelGroup2);
            pigeonChannelGroup2.onInit();
            synchronized (channelService) {
                if (channelService.LJI) {
                    pigeonChannelGroup2.onStart();
                }
            }
            return pigeonChannelGroup2;
        }
    }

    public void login(String pigeonBizType, UserLoginResult userLoginResult, IOperationCallback<? super Unit> iOperationCallback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        if (iOperationCallback == null) {
            iOperationCallback = this.dummyCallback;
        }
        loginInternal(pigeonBizType, userLoginResult, iOperationCallback);
    }

    public void init(Context context, PigeonOptions pigeonOption, AbsPigeonBridge pigeonBridge) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pigeonOption, "pigeonOption");
        Intrinsics.checkNotNullParameter(pigeonBridge, "pigeonBridge");
        this.pigeonBridgeInstance = pigeonBridge;
        setPigeonOptionInstance(pigeonOption);
        setDepContext(new C1100700edl(context, pigeonBridge, pigeonOption, this));
        PigeonLogger pigeonLogger = PigeonLogger.LIZ;
        ILogDepend logDepend = pigeonBridge.getLogDepend();
        pigeonLogger.getClass();
        PigeonLogger.LIZIZ = logDepend;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init! ");
        sb.append(this);
        PigeonLogger.ii("init", StringBuilderCache.release(sb));
        setUserService(new UserDomainService(getDepContext(), pigeonOption, this.sessionGetter));
        setConvService(new ConvDomainService(this.proxyClient, getDepContext(), pigeonOption, this.sessionGetter, new ALambdaS909S0100000_25(this, 44)));
        setMsgService(new C1100450edM(getDepContext(), pigeonOption, this.proxyClient, new ALambdaS856S0100000_25(this, 93)));
        setInternalContext(new C1100420edJ(getDepContext(), getConvService(), getMsgService()));
        setChannelService(new PigeonChannelService(this.proxyClient, getInternalContext(), pigeonOption, this.sessionGetter, new ALambdaS839S0100000_8(this, com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE)));
        ((LinkedHashMap) getChannelService().LJFF).clear();
        getConvService().LJFF(pigeonBridge);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runLogin(java.lang.String r11, com.ss.android.ecom.pigeon.user.dto.UserLoginResult r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.ss.android.ecom.pigeon.BasePigeonSDKClient.C2430131
            if (r0 == 0) goto Lc0
            r6 = r13
            com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$1 r6 = (com.ss.android.ecom.pigeon.BasePigeonSDKClient.C2430131) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc0
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            java.lang.String r4 = "login@loginState"
            r1 = 1
            r7 = 2
            java.lang.String r3 = "loginProcess#runLogin"
            if (r0 == 0) goto L5a
            if (r0 == r1) goto L52
            if (r0 != r7) goto Lc7
            java.lang.Object r8 = r6.L$0
            com.ss.android.ecom.pigeon.BasePigeonSDKClient r8 = (com.ss.android.ecom.pigeon.BasePigeonSDKClient) r8
            kotlin.ResultKt.throwOnFailure(r2)
        L2d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            int r0 = r8.currentLoginState
            r1.append(r0)
            java.lang.String r0 = "#runLogin login success!"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ecom.pigeon.base.PigeonLogger.ii(r3, r0)
            Y.ARunnableS361S0100000_25 r1 = new Y.ARunnableS361S0100000_25
            r0 = 10
            r1.<init>(r8, r0)
            com.ss.android.ecom.pigeon.base.utils.ThreadUtilsKt.LIZIZ(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            java.lang.Object r8 = r6.L$0
            com.ss.android.ecom.pigeon.BasePigeonSDKClient r8 = (com.ss.android.ecom.pigeon.BasePigeonSDKClient) r8
            kotlin.ResultKt.throwOnFailure(r2)
            goto L75
        L5a:
            kotlin.ResultKt.throwOnFailure(r2)
            int r0 = r10.currentLoginState
            if (r0 != 0) goto L69
            java.lang.String r0 = "login FAILED, login state is logout."
            com.ss.android.ecom.pigeon.base.PigeonLogger.ee(r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L69:
            r6.L$0 = r10
            r6.label = r1
            java.lang.Object r2 = r10.loginPigeon(r11, r12, r6)
            if (r2 != r5) goto L74
            return r5
        L74:
            r8 = r10
        L75:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 != 0) goto L85
            java.lang.String r0 = "login FAILED, login pigeon failed."
            com.ss.android.ecom.pigeon.base.PigeonLogger.ee(r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L85:
            com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo r9 = r8.currentSessionInfo
            if (r9 != 0) goto L91
            java.lang.String r0 = "login FAILED, session info is NULL!"
            com.ss.android.ecom.pigeon.base.PigeonLogger.ee(r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L91:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            int r0 = r8.currentLoginState
            r1.append(r0)
            java.lang.String r0 = "#runLogin ready to login domains!"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ecom.pigeon.base.PigeonLogger.ii(r3, r0)
            com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers r0 = com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r2 = r0.getDefault()
            com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$2 r1 = new com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$2
            r0 = 0
            r1.<init>(r9, r0)
            r6.L$0 = r8
            r6.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r5) goto L2d
            return r5
        Lc0:
            com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$1 r6 = new com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$1
            r6.<init>(r13)
            goto L12
        Lc7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.BasePigeonSDKClient.runLogin(java.lang.String, com.ss.android.ecom.pigeon.user.dto.UserLoginResult, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void loginInternal(String str, UserLoginResult userLoginResult, IOperationCallback<? super Unit> iOperationCallback) {
        int readHoldCount;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loginProcess#login@loginState");
        sb.append(this.currentLoginState);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pigeonBizType: ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(this);
        PigeonLogger.ii(strRelease, StringBuilderCache.release(sb2));
        ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C1100780edt c1100780edt = new C1100780edt(getDepContext(), "pigeon_login_begin");
            c1100780edt.LIZ(Integer.valueOf(this.currentLoginState), "current_state");
            c1100780edt.LIZJ();
            this.pendingLoginListenerList.add(iOperationCallback);
            int i3 = this.currentLoginState;
            if (i3 != 0) {
                if (i3 != 100) {
                    if (i3 != 101) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("loginProcess#login@loginState");
                        sb3.append(this.currentLoginState);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(this.currentLoginState);
                        sb4.append(", login in progress!");
                        PigeonLogger.ii(strRelease2, StringBuilderCache.release(sb4));
                        return;
                    }
                    this.loginStartTimeMs = SystemClock.uptimeMillis();
                    this.currentLoginState = 12;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("loginProcess#login@loginState");
                    sb5.append(this.currentLoginState);
                    String strRelease3 = StringBuilderCache.release(sb5);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("mutate to ");
                    sb6.append(this.currentLoginState);
                    sb6.append(", start activating.");
                    PigeonLogger.ii(strRelease3, StringBuilderCache.release(sb6));
                } else {
                    notifyLoginSuccess$default(this, true, null, 2, null);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("loginProcess#login@loginState");
                    sb7.append(this.currentLoginState);
                    PigeonLogger.ii(StringBuilderCache.release(sb7), "notifySuccess");
                    while (i < readHoldCount) {
                        lock.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return;
                }
            } else {
                this.loginStartTimeMs = SystemClock.uptimeMillis();
                this.currentLoginState = 10;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("loginProcess#login@loginState");
                sb8.append(this.currentLoginState);
                String strRelease4 = StringBuilderCache.release(sb8);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("mutate to ");
                sb9.append(this.currentLoginState);
                sb9.append(", start login.");
                PigeonLogger.ii(strRelease4, StringBuilderCache.release(sb9));
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            if (this.currentLoginState == 10) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("loginProcess#login@loginState");
                sb10.append(this.currentLoginState);
                String strRelease5 = StringBuilderCache.release(sb10);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("right before enter login coroutine: ");
                sb11.append(str);
                PigeonLogger.ii(strRelease5, StringBuilderCache.release(sb11));
                BuildersKt__Builders_commonKt.launch$default(getDepContext(), PigeonDispatchers.INSTANCE.getDefault(), null, new AnonymousClass2(str, userLoginResult, null), 2, null);
                return;
            }
            if (this.currentLoginState != 12) {
                return;
            }
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("loginProcess#login@loginState");
            sb12.append(this.currentLoginState);
            String strRelease6 = StringBuilderCache.release(sb12);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("right before enter activation coroutine: ");
            sb13.append(str);
            PigeonLogger.ii(strRelease6, StringBuilderCache.release(sb13));
            BuildersKt__Builders_commonKt.launch$default(getDepContext(), PigeonDispatchers.INSTANCE.getDefault(), null, new AnonymousClass3(str, userLoginResult, iOperationCallback, null), 2, null);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loginPigeon(java.lang.String r14, com.ss.android.ecom.pigeon.user.dto.UserLoginResult r15, kotlin.coroutines.Continuation<? super java.lang.Boolean> r16) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.BasePigeonSDKClient.loginPigeon(java.lang.String, com.ss.android.ecom.pigeon.user.dto.UserLoginResult, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void notifyLoginSuccess$default(BasePigeonSDKClient basePigeonSDKClient, boolean z, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                str = "login";
            }
            basePigeonSDKClient.notifyLoginSuccess(z, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyLoginSuccess");
    }
}
