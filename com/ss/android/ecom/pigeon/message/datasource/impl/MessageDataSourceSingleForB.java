package com.ss.android.ecom.pigeon.message.datasource.impl;

import X.AbstractC1100010ece;
import X.C1100030ecg;
import Y.AComparatorS78S0000000_25;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.datasource.MessageDataSourceConfig;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class MessageDataSourceSingleForB<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbstractC1100010ece<CONV_TYPE, MSG_TYPE> {
    public final PigeonChannelBC<CONV_TYPE, MSG_TYPE> LJIILIIL;
    public volatile String LJIILJJIL;

    @Override // X.AbstractC1100010ece, com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final AbsPigeonChannel LJ() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC1100010ece
    /* renamed from: LJIILLIIL */
    public final PigeonChannelBC<CONV_TYPE, MSG_TYPE> LJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void release() {
        super.release();
        this.LJIILIIL.LIZIZ.LJ(this);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIIJJI() {
        this.LJIILJJIL = "0";
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new MessageDataSourceSingleForB$initMessageList$1(this, null), 3, null);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void loadMoreHistory() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(this, null), 3, null);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List<MSG_TYPE> LJIIJ(List<? extends IMProxyMessage> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<MSG_TYPE> listLJIIJ = super.LJIIJ(list);
        LJIIZILJ(listLJIIJ);
        return listLJIIJ;
    }

    public final void LJIIZILJ(List<? extends IMessageBCModel> list) {
        List listTake = CollectionsKt___CollectionsKt.take(list, 10);
        if (listTake.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MessageDataSourceSingleForB$checkReadIndex$1(listTake, this, null), 3, null);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void start(MessageDataSourceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LIZLLL().setUpMsgReadStatus(false);
        super.start(config);
        LIZLLL().setUpMsgReadStatus(false);
        this.LJIILIIL.LIZIZ.LIZIZ(this);
        CONV_TYPE currentConversation = getCurrentConversation();
        if (currentConversation != null) {
            currentConversation.queryReadIndex(false);
        }
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForB$loadMoreHistory$1", f = "MessageDataSourceSingleForB.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForB$loadMoreHistory$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> messageDataSourceSingleForB, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = messageDataSourceSingleForB;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, PigeonDispatchers.INSTANCE.getIo(), null, new MessageDataSourceSingleForB$loadMoreHistory$1$netHistoryList$1(this.this$0, null), 2, null);
                    this.label = 1;
                    obj = deferredAsync$default.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.this$0.LJIIJ.onLoadOlder(CollectionsKt___CollectionsKt.sortedWith((List) obj, new AComparatorS78S0000000_25(37)), true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.mes.dat3.im.MessageDataSourceSingleForB$loadMoreHistory$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                PigeonLogger.ee("ChatMessageModel#requestInitChatHistory", e);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<IMProxyMessage> LJIJ(int i) throws InterruptedException {
        int i2;
        ArrayList arrayList = new ArrayList();
        if (!(!TextUtils.equals(this.LJIILJJIL, GeckoXAdapter.INVALID_BUCKET_ID))) {
            return arrayList;
        }
        String str = this.LJIILJJIL;
        this.LJIILJJIL = GeckoXAdapter.INVALID_BUCKET_ID;
        if (i > 0) {
            i2 = 10;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        int i4 = 0;
        do {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            final CONV_TYPE conv_typeLJFF = LJFF();
            if (conv_typeLJFF == null) {
                return arrayList;
            }
            final Semaphore semaphore = new Semaphore(i3);
            this.LJIILIIL.getPaasInternalContext().LIZJ.LIZIZ().LJI(conv_typeLJFF.getBizConversationId(), conv_typeLJFF.getPigeonBizType(), str, new IOperationCallback<BizResponse>() { // from class: X.0ecY
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                public final void onFail(PigeonError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    objectRef2.element = error;
                    semaphore.release();
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0ecg] */
                @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                public final void onSuccess(BizResponse bizResponse) {
                    BizResponse data = bizResponse;
                    Intrinsics.checkNotNullParameter(data, "data");
                    objectRef.element = new C1100110eco(this.LIZ.LIZIZ, conv_typeLJFF, true).LIZ(data);
                    semaphore.release();
                }
            });
            semaphore.acquire();
            C1100030ecg c1100030ecg = (C1100030ecg) objectRef.element;
            if (c1100030ecg != null && objectRef2.element == 0) {
                for (Object obj : c1100030ecg.LIZ) {
                    IMProxyMessage iMProxyMessage = (IMProxyMessage) obj;
                    String str2 = iMProxyMessage.getExt().get("frontend_need_hidden");
                    String str3 = iMProxyMessage.getExt().get("visibility_type");
                    if (!Intrinsics.areEqual(str2, ProfileManager.VERSION) && !Intrinsics.areEqual(str3, ProfileManager.VERSION) && !Intrinsics.areEqual(str3, GeckoXAdapter.INVALID_BUCKET_ID)) {
                        arrayList.add(obj);
                    }
                }
                str = c1100030ecg.LIZIZ;
                if ((!TextUtils.equals(str, GeckoXAdapter.INVALID_BUCKET_ID)) && arrayList.size() < i) {
                    break;
                    break;
                }
                break;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("historyRespIs ");
            sb.append(objectRef.element);
            sb.append(" and errorIs ");
            sb.append(objectRef2.element);
            PigeonLogger.ee("loadMessageFromPigeon", StringBuilderCache.release(sb));
            i4++;
            i3 = 0;
        } while (i4 < i2);
        this.LJIILJJIL = str;
        return arrayList;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List LJIIIIZZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<? extends IMessageBCModel> listLJIIIIZZ = super.LJIIIIZZ(i, list);
        LJIIZILJ(listLJIIIIZZ);
        return listLJIIIIZZ;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List<MSG_TYPE> LJIIIZ(List<? extends IMProxyMessage> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<MSG_TYPE> listLJIIIZ = super.LJIIIZ(list, z);
        LJIIZILJ(listLJIIIZ);
        return listLJIIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDataSourceSingleForB(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannel, IMProxyClient proxyClient, IMProxyConversation imProxyConversation) {
        super(pigeonChannel, proxyClient, imProxyConversation);
        Intrinsics.checkNotNullParameter(pigeonChannel, "pigeonChannel");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
        this.LJIILIIL = pigeonChannel;
        this.LJIILJJIL = "0";
    }
}
