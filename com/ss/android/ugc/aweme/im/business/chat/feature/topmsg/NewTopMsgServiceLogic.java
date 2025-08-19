package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import X.C1723450uqC;
import X.C1745320vPT;
import X.C373660Ee9;
import X.InterfaceC1728110uxi;
import X.InterfaceC373650Ee8;
import android.content.Context;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class NewTopMsgServiceLogic extends RipsServiceLogic implements InterfaceC373650Ee8 {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final Conversation c;
    public final ReadOnlyProperty d;
    public final List<Message> e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewTopMsgServiceLogic.class, "chatStickApiServiceLogic", "getChatStickApiServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = (ChatStickTopBarServiceLogic) this.d.getValue(this, f[0]);
        if (chatStickTopBarServiceLogic != null) {
            chatStickTopBarServiceLogic.LJIL(104, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = (ChatStickTopBarServiceLogic) this.d.getValue(this, f[0]);
        if (chatStickTopBarServiceLogic != null) {
            chatStickTopBarServiceLogic.f10477m.remove(104);
        }
        ((ArrayList) this.e).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTopMsgServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = C1723450uqC.LIZ().LJII(((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId());
        new ArrayList();
        this.d = getInjectionAware().LJI(this, ChatStickTopBarServiceLogic.class, null);
        this.e = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC373650Ee8
    public final Object LJIIL(List<GeneralFloatingBarExtModel> list, Continuation<? super List<C373660Ee9>> continuation) {
        String conversationId;
        String str;
        Long longOrNull;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GeneralFloatingBarExtModel) obj).LIZJ() == 104) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            conversationId = null;
            if (!it.hasNext()) {
                break;
            }
            Map<String, String> mapLIZLLL = ((GeneralFloatingBarExtModel) it.next()).LIZLLL();
            if (mapLIZLLL != null && (str = mapLIZLLL.get("msg_id")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                arrayList2.add(longOrNull);
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("featureInterceptor msgIdList:");
        sb.append(arrayList2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        final ALambdaS231S0300000_8 aLambdaS231S0300000_8 = new ALambdaS231S0300000_8(this, (NewTopMsgServiceLogic) arrayList, (List<GeneralFloatingBarExtModel>) safeContinuation, (Continuation<? super List<C373660Ee9>>) 18);
        if (arrayList2.isEmpty()) {
            aLambdaS231S0300000_8.invoke(CollectionsKt__CollectionsKt.emptyList());
        } else {
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            Conversation conversation = this.c;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            }
            messageOperatorImplLIZ.LIZLLL(conversationId, arrayList2, new IRequestListener<List<? extends Message>>() { // from class: X.0FXq
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBar;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ensureAsyncDataReady onFailure:");
                    sb2.append(iMError);
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    aLambdaS231S0300000_8.invoke(CollectionsKt__CollectionsKt.emptyList());
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
                /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.util.List<? extends com.bytedance.im.core.model.Message> r12) {
                    /*
                        r11 = this;
                        java.util.List r12 = (java.util.List) r12
                        com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.NewFloatingBar
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "ensureAsyncDataReady onSuccess:"
                        r1.append(r0)
                        r1.append(r12)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r6 = 0
                        com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r6)
                        kotlin.jvm.functions.Function1<java.util.List<com.bytedance.im.core.model.Message>, kotlin.Unit> r5 = r1
                        if (r12 == 0) goto Lbc
                        com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic r4 = r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r3.<init>()
                        java.util.Iterator r10 = r12.iterator()
                    L27:
                        boolean r0 = r10.hasNext()
                        if (r0 == 0) goto Lc0
                        java.lang.Object r7 = r10.next()
                        r8 = r7
                        com.bytedance.im.core.model.Message r8 = (com.bytedance.im.core.model.Message) r8
                        boolean r0 = r8.isDeleted()
                        if (r0 != 0) goto L27
                        r4.getClass()
                        com.bytedance.ies.im.core.client.MessageOperatorImpl r0 = X.C1745320vPT.LIZ()
                        r0.getClass()
                        com.bytedance.im.core.internal.utils.IMessageUtils r0 = X.C20433614qh.LJIIZILJ()
                        boolean r2 = r0.LLLLLLZ(r8)
                        com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r9 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.TopMsg
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "msgAvailable:"
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r9, r0, r6)
                        int r1 = r8.getMsgType()
                        r0 = 8
                        r9 = 1
                        if (r1 == r0) goto L95
                        int r1 = r8.getMsgType()
                        r0 = 110(0x6e, float:1.54E-43)
                        if (r1 != r0) goto La1
                        java.lang.Object r1 = r8.getContentObj()
                        if (r1 != 0) goto L82
                        com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
                        com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r8, r9)
                        if (r1 == 0) goto L87
                    L82:
                        boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
                        if (r0 != 0) goto L87
                        r1 = r6
                    L87:
                        boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
                        if (r0 == 0) goto La1
                        com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r1
                        if (r1 == 0) goto La1
                        boolean r0 = r1.isBulletAwemeMedia()
                        if (r0 != r9) goto La1
                    L95:
                        if (r2 == 0) goto L27
                        boolean r0 = X.C1732790v5G.LJIIIIZZ(r8)
                        if (r0 == 0) goto L27
                    L9d:
                        r3.add(r7)
                        goto L27
                    La1:
                        int r1 = r8.getMsgType()
                        r0 = 77
                        if (r1 == r0) goto L95
                        int r1 = r8.getMsgType()
                        r0 = 12
                        if (r1 == r0) goto L95
                        int r1 = r8.getMsgType()
                        r0 = 168(0xa8, float:2.35E-43)
                        if (r1 == r0) goto L95
                        if (r2 == 0) goto L27
                        goto L9d
                    Lbc:
                        java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
                    Lc0:
                        r5.invoke(r3)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C395950FXq.onSuccess(java.lang.Object):void");
                }
            });
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(com.bytedance.im.core.model.Message r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$generateTopMsgContent$1
            if (r0 == 0) goto L85
            r5 = r9
            com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$generateTopMsgContent$1 r5 = (com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$generateTopMsgContent$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L85
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r0 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 1
            if (r1 == 0) goto L3f
            if (r1 != r3) goto La3
            java.lang.Object r2 = r5.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r8 = r5.L$0
            com.bytedance.im.core.model.Message r8 = (com.bytedance.im.core.model.Message) r8
            kotlin.ResultKt.throwOnFailure(r0)
        L2a:
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            if (r0 == 0) goto L3d
            java.lang.String r3 = X.C1729700v0H.LIZIZ(r0, r2)
        L32:
            boolean r0 = X.C1726050uuO.LIZ(r8)
            if (r0 == 0) goto L8b
            java.lang.String r0 = X.C1726050uuO.LIZIZ(r8)
            return r0
        L3d:
            r3 = 0
            goto L32
        L3f:
            kotlin.ResultKt.throwOnFailure(r0)
            if (r8 != 0) goto L4e
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.NewFloatingBar
            java.lang.String r0 = "generateTopMsgContent error, topMessage is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r1, r0)
            java.lang.String r0 = ""
            return r0
        L4e:
            java.lang.String r2 = r8.getConversationId()
            X.0FF8 r6 = new X.0FF8
            r6.<init>()
            long r0 = r8.getSender()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r6.LIZ
            r0.LIZ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE_DB_NET
            r6.LIZIZ(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings.LIZ()
            r1 = r0 ^ 1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r6.LIZ
            r0.LJII = r1
            java.lang.String r1 = "NewTopMsgServiceLogic-generateTopMsgContent-sender"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r6.LIZ
            r0.LJ = r1
            r5.L$0 = r8
            r5.L$1 = r2
            r5.label = r3
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIJJLI(r0, r5)
            if (r0 != r4) goto L2a
            return r4
        L85:
            com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$generateTopMsgContent$1 r5 = new com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$generateTopMsgContent$1
            r5.<init>(r7, r9)
            goto L12
        L8b:
            java.lang.String r2 = X.C1729590v06.LIZ(r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = ": "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        La3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic.LJIILLIIL(com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC373650Ee8
    public final Object LJIILIIL(String str, final GeneralFloatingBar generalFloatingBar, Continuation<? super Boolean> continuation) {
        String str2;
        Long longOrNull;
        if (generalFloatingBar.getBarType() == 104) {
            Map<String, String> extra = generalFloatingBar.getExtra();
            if (extra != null && (str2 = extra.get("msg_id")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                long jLongValue = longOrNull.longValue();
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                C1745320vPT.LIZ().LIZLLL(str, CollectionsKt__CollectionsJVMKt.listOf(Boxing.boxLong(jLongValue)), new IRequestListener<List<? extends Message>>() { // from class: X.0Ehm
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ensureAsyncDataReady onFailure:");
                        sb.append(iMError);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        C1745020vOz.LJII((Context) this.getInjectionAware().get(Context.class, null), R.string.__res_0x7f112c3b, 0, 12);
                        Continuation<Boolean> continuation2 = safeContinuation;
                        Boolean bool = Boolean.FALSE;
                        Result.m1866constructorimpl(bool);
                        continuation2.resumeWith(bool);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Message> list) {
                        final Message message;
                        List<? extends Message> list2 = list;
                        if (list2 != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                            ActionType actionType = ActionType.CONV_TOP_MSG;
                            final Continuation<Boolean> continuation2 = safeContinuation;
                            final GeneralFloatingBar generalFloatingBar2 = generalFloatingBar;
                            final NewTopMsgServiceLogic newTopMsgServiceLogic = this;
                            C1736770vBg.LJIILJJIL(message, false, actionType, new IRequestListener<Long>() { // from class: X.0Ehl
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Long l) {
                                    Continuation<Boolean> continuation3 = continuation2;
                                    Boolean bool = Boolean.TRUE;
                                    Result.m1866constructorimpl(bool);
                                    continuation3.resumeWith(bool);
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    Long lValueOf;
                                    IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("doGlobalRemove fail, barId: ");
                                    sb.append(generalFloatingBar2.getBarId());
                                    sb.append(", topMsgId: ");
                                    Message message2 = message;
                                    if (message2 != null) {
                                        lValueOf = Long.valueOf(message2.getMsgId());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb.append(lValueOf);
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                    C1745020vOz.LJII((Context) newTopMsgServiceLogic.getInjectionAware().get(Context.class, null), R.string.__res_0x7f112c3b, 0, 12);
                                    Continuation<Boolean> continuation3 = continuation2;
                                    Boolean bool = Boolean.FALSE;
                                    Result.m1866constructorimpl(bool);
                                    continuation3.resumeWith(bool);
                                }
                            });
                            return;
                        }
                        Continuation<Boolean> continuation3 = safeContinuation;
                        Boolean bool = Boolean.FALSE;
                        Result.m1866constructorimpl(bool);
                        continuation3.resumeWith(bool);
                    }
                });
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return orThrow;
            }
            IMModuleTag iMModuleTag = IMModuleTag.TopMsg;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("globalRemoveInterceptor error! msgId is null,barModel=");
            sb.append(generalFloatingBar);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return Boxing.boxBoolean(false);
        }
        return null;
    }
}
