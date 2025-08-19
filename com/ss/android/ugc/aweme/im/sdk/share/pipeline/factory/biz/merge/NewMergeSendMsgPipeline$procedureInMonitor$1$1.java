package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge;

import X.C1744080vNT;
import X.C1748520vUd;
import X.C580420Mir;
import X.C580430Mis;
import X.C580440Mit;
import X.C580470Miw;
import X.InterfaceC1709990uUU;
import X.InterfaceC580460Miv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.NewMergeMsgSendSlice;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.NewMergeSendMsgPipeline$procedureInMonitor$1$1", f = "NewMergeSendMsgPipeline.kt", i = {0}, l = {48}, m = "invokeSuspend", n = {"taskBuilder"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class NewMergeSendMsgPipeline$procedureInMonitor$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IImShareCallback> $callback;
    public final /* synthetic */ List<IMContact> $contactList;
    public final /* synthetic */ Throwable $exception;
    public final /* synthetic */ C580420Mir $messageSender;
    public final /* synthetic */ C580440Mit $newMergeContentData;
    public final /* synthetic */ SharePackage $sharePackage;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMergeSendMsgPipeline$procedureInMonitor$1$1(C580420Mir c580420Mir, C580440Mit c580440Mit, Throwable th, List<IImShareCallback> list, SharePackage sharePackage, List<IMContact> list2, Continuation<? super NewMergeSendMsgPipeline$procedureInMonitor$1$1> continuation) {
        super(2, continuation);
        this.$messageSender = c580420Mir;
        this.$newMergeContentData = c580440Mit;
        this.$exception = th;
        this.$callback = list;
        this.$sharePackage = sharePackage;
        this.$contactList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMergeSendMsgPipeline$procedureInMonitor$1$1(this.$messageSender, this.$newMergeContentData, this.$exception, this.$callback, this.$sharePackage, this.$contactList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC580460Miv interfaceC580460Miv;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Unit unit = null;
        if (i != 0) {
            if (i == 1) {
                interfaceC580460Miv = (InterfaceC580460Miv) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C580420Mir c580420Mir = this.$messageSender;
            interfaceC580460Miv = c580420Mir.LIZJ;
            MutableStateFlow<List<Message>> mutableStateFlow = c580420Mir.LIZ;
            NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1 newMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1 = new NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1(null);
            this.L$0 = interfaceC580460Miv;
            this.label = 1;
            obj = FlowKt.first(mutableStateFlow, newMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<Message> list = (List) obj;
        C580470Miw c580470Miw = this.$newMergeContentData.LIZJ;
        interfaceC580460Miv.LIZLLL();
        try {
            C580430Mis c580430Mis = C580430Mis.LIZ;
            C580440Mit c580440Mit = this.$newMergeContentData;
            Throwable th = this.$exception;
            c580430Mis.getClass();
            C580430Mis.LJFF(list, c580440Mit, c580470Miw, th, interfaceC580460Miv);
            if (list != null) {
                C580420Mir c580420Mir2 = this.$messageSender;
                for (Message message : list) {
                    String strLIZLLL = C1748520vUd.LIZLLL(c580420Mir2.LIZLLL);
                    if (strLIZLLL != null) {
                        Object contentObj = message.getContentObj();
                        Intrinsics.checkNotNullExpressionValue(contentObj, "getContentObj(...)");
                        C1744080vNT.LJ(contentObj, LinkScene.SHARE_ENGINE);
                        Object contentObj2 = message.getContentObj();
                        Intrinsics.checkNotNullExpressionValue(contentObj2, "getContentObj(...)");
                        C1744080vNT.LIZ(contentObj2, strLIZLLL, LinkScene.SHARE_MERGE);
                    }
                }
            }
            final IMContact iMContact = this.$messageSender.LIZLLL;
            C580430Mis c580430Mis2 = C580430Mis.LIZ;
            final List<IImShareCallback> list2 = this.$callback;
            final SharePackage sharePackage = this.$sharePackage;
            final List<IMContact> list3 = this.$contactList;
            c580430Mis2.getClass();
            interfaceC580460Miv.LJFF(new InterfaceC1709990uUU() { // from class: X.0Mid
                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZJ(Conversation conversation, List list4) {
                }

                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZLLL(Conversation conversation, Message message2) {
                }

                @Override // X.InterfaceC1709990uUU
                public final /* synthetic */ void LJ(Conversation conversation, List list4, Map map) {
                }

                @Override // X.InterfaceC1709990uUU
                public final void LIZ(Conversation conversation, Message message2) {
                    Intrinsics.checkNotNullParameter(conversation, "conversation");
                    List<IImShareCallback> list4 = list2;
                    SharePackage sharePackage2 = sharePackage;
                    List<IMContact> list5 = list3;
                    Iterator<T> it = list4.iterator();
                    while (it.hasNext()) {
                        ((IImShareCallback) it.next()).onShareSuccessWithUser(sharePackage2, list5);
                    }
                    List<IImShareCallback> list6 = list2;
                    SharePackage sharePackage3 = sharePackage;
                    IMContact iMContact2 = iMContact;
                    Iterator<T> it2 = list6.iterator();
                    while (it2.hasNext()) {
                        ((IImShareCallback) it2.next()).onShareSuccessWithSingleUser(sharePackage3, iMContact2);
                    }
                    NewMergeMsgSendSlice.LIZLLL = false;
                }

                @Override // X.InterfaceC1709990uUU
                public final void LIZIZ(Conversation conversation, Message message2, IMError iMError) {
                    Long lValueOf;
                    IMModuleTag iMModuleTag = IMModuleTag.SHARE_MERGE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send msg failed, error is ");
                    sb.append(iMError);
                    sb.append(", msgid is ");
                    if (message2 != null) {
                        lValueOf = Long.valueOf(message2.getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    List<IImShareCallback> list4 = list2;
                    SharePackage sharePackage2 = sharePackage;
                    List<IMContact> list5 = list3;
                    Iterator<T> it = list4.iterator();
                    while (it.hasNext()) {
                        ((IImShareCallback) it.next()).onShareFailedWithUser(sharePackage2, list5, iMError);
                    }
                    NewMergeMsgSendSlice.LIZLLL = false;
                }
            });
            unit = Unit.INSTANCE;
            return unit;
        } catch (EmptyException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pip1.fac.biz.me.NewMergeSendMsgPipeline$procedureInMonitor$1$1", "invokeSuspend", "com/ss/android/ugc/aweme/im/sdk/share/pipeline/factory/biz/merge/EmptyException", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.SHARE_MERGE, "empty error", e);
            if (list != null) {
                for (Message message2 : list) {
                    C580430Mis.LIZ.getClass();
                    C580430Mis.LJI(message2);
                }
                return Unit.INSTANCE;
            }
            return unit;
        }
    }
}
