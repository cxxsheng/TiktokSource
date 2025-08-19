package com.ss.android.ecom.pigeon.conv.channel;

import X.C1100420edJ;
import X.InterfaceC1100100ecn;
import X.InterfaceC1100530edU;
import X.InterfaceC1100940ee9;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.conv.store.IConvStore;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.store.IMsgStore;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes19.dex */
public abstract class AbsPigeonChannel<CONV_TYPE extends IConversationModel, MSG_TYPE extends IMessageModel> implements InterfaceC1100530edU<CONV_TYPE, MSG_TYPE> {
    public final Lazy convStore$delegate;
    public final InterfaceC1100100ecn depContext;
    public final int inboxType;
    public final Lazy msgStore$delegate;
    public final InterfaceC1100940ee9 overallConvStore;
    public final C1100420edJ paasInternalContext;
    public final String pigeonBizType;
    public final PigeonOptions pigeonOptions;
    public final IMProxyClient proxyClient;
    public final Function0<PigeonSessionInfo> sessionInfoGetter;

    public abstract /* synthetic */ IConvDataSource<CONV_TYPE> createDataSource();

    @Override // X.InterfaceC1100530edU
    public abstract /* synthetic */ boolean isConvTypeValid(int i);

    @Override // X.InterfaceC1100530edU
    public abstract /* synthetic */ boolean isForCMode();

    @Override // X.InterfaceC1100530edU
    public abstract /* synthetic */ CONV_TYPE mapConversation(IMProxyConversation iMProxyConversation);

    @Override // X.InterfaceC1100530edU
    public abstract /* synthetic */ MSG_TYPE mapMessage(IMProxyMessage iMProxyMessage);

    public void onInit() {
    }

    public final InterfaceC1100100ecn getDepContext() {
        return this.depContext;
    }

    @Override // X.InterfaceC1100530edU
    public int getInboxType() {
        return this.inboxType;
    }

    @Override // X.InterfaceC1100530edU
    public final C1100420edJ getPaasInternalContext() {
        return this.paasInternalContext;
    }

    @Override // X.InterfaceC1100530edU
    public String getPigeonBizType() {
        return this.pigeonBizType;
    }

    @Override // X.InterfaceC1100530edU
    public PigeonOptions getPigeonOptions() {
        return this.pigeonOptions;
    }

    @Override // X.InterfaceC1100530edU
    public IMProxyClient getProxyClient() {
        return this.proxyClient;
    }

    @Override // X.InterfaceC1100530edU
    public Function0<PigeonSessionInfo> getSessionInfoGetter() {
        return this.sessionInfoGetter;
    }

    public final void fetchAllConversation() {
        getProxyClient().getConversationListModel().fetchAllConversation(getInboxType());
    }

    public void fetchAllOpenConversation() {
        getProxyClient().getConversationListModel().fetchAllOpenConversation(getInboxType());
    }

    @Override // X.InterfaceC1100530edU
    public IConvStore<CONV_TYPE> getConvStore() {
        return (IConvStore) this.convStore$delegate.getValue();
    }

    public IMsgStore<MSG_TYPE> getMsgStore() {
        return (IMsgStore) this.msgStore$delegate.getValue();
    }

    public void markAllConversationRead() {
        BuildersKt__Builders_commonKt.launch$default(this.depContext, null, null, new AnonymousClass1(this, null), 3, null);
    }

    public void onDestroy() {
        getConvStore().onDestroy();
        getMsgStore().onDestroy();
    }

    public void onStart() {
        getConvStore().onStart();
        getMsgStore().onStart();
    }

    public String getUid() {
        UserLoginResult userInfo;
        PigeonSessionInfo pigeonSessionInfoInvoke = getSessionInfoGetter().invoke();
        if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null) {
            return userInfo.getPigeonId();
        }
        return null;
    }

    public final void fetchPageConversationList(int i) {
        getProxyClient().getConversationListModel().fetchPageConversationList(i);
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel$markAllConversationRead$1", f = "AbsPigeonChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel$markAllConversationRead$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ AbsPigeonChannel<CONV_TYPE, MSG_TYPE> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbsPigeonChannel<CONV_TYPE, MSG_TYPE> absPigeonChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = absPigeonChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                List<CONV_TYPE> allConversation = this.this$0.getConvStore().getAllConversation();
                AbsPigeonChannel<CONV_TYPE, MSG_TYPE> absPigeonChannel = this.this$0;
                Iterator<T> it = allConversation.iterator();
                while (it.hasNext()) {
                    absPigeonChannel.getProxyClient().getConversationListModel().markConversationRead(((IConversationModel) it.next()).getConversationIdIMCloud());
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public AbsPigeonChannel(IMProxyClient proxyClient, PigeonOptions pigeonOptions, C1100420edJ paasInternalContext, Function0<PigeonSessionInfo> sessionInfoGetter, String pigeonBizType, int i, InterfaceC1100940ee9 overallConvStore) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(paasInternalContext, "paasInternalContext");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(overallConvStore, "overallConvStore");
        this.proxyClient = proxyClient;
        this.pigeonOptions = pigeonOptions;
        this.paasInternalContext = paasInternalContext;
        this.sessionInfoGetter = sessionInfoGetter;
        this.pigeonBizType = pigeonBizType;
        this.inboxType = i;
        this.overallConvStore = overallConvStore;
        this.convStore$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25((AbsPigeonChannel) this, 105));
        this.msgStore$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25((AbsPigeonChannel) this, 106));
        this.depContext = paasInternalContext.LIZ;
    }
}
