package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import X.C0FQE;
import X.C0KO3;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C1750190vXK;
import X.C20433614qh;
import X.C527600Kfr;
import X.C527780Kg9;
import X.C559630LqQ;
import X.C581710Mkw;
import Y.AConsumerS99S0100000_12;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupPFPConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupPFPBatchResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class GroupPFPHelper implements IP2PMessageObserver {
    public static final GroupPFPHelper a = new GroupPFPHelper();
    public static final ConcurrentHashMap<String, ConcurrentHashSet<String>> b = new ConcurrentHashMap<>();
    public static final LruCache<String, C527780Kg9> c = new LruCache<>(((C527600Kfr) IMGroupPFPConfigSettings.LIZIZ.getValue()).LIZLLL());
    public static final ConcurrentHashMap<String, Long> d = new ConcurrentHashMap<>();
    public static final ConcurrentHashSet<C0KO3> e = new ConcurrentHashSet<>();

    @Override // com.bytedance.im.core.model.IP2PMessageObserver
    public final int supportP2PMsgType() {
        return MessageType.MESSAGE_TYPE_ANY.getValue();
    }

    public static long LIZLLL(Message message) {
        C527780Kg9 c527780Kg9LJ;
        if (message == null || !CommonExtKt.LJIJ(message) || (c527780Kg9LJ = LJ(message)) == null) {
            return 0L;
        }
        return c527780Kg9LJ.LIZ();
    }

    public static boolean LJIIIZ(ExchangeMediaContent exchangeMediaContent) {
        Long followBatch;
        if (exchangeMediaContent == null || (followBatch = exchangeMediaContent.getFollowBatch()) == null || followBatch.longValue() != 0) {
            return false;
        }
        return true;
    }

    public final void LJIILIIL(List<Message> list) {
        IMLog2.LIZ(IMModuleTag.GROUP_PFP, "onUpdateMessage ", null);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupPFPHelper$onUpdateMessage$1(list, null), 2, null);
    }

    public static String LIZJ(String str) {
        if (str != null && str.length() != 0) {
            if (str.length() > 7) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = str.substring(0, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        return "";
    }

    public static int LJI(Message message) {
        String conversationId;
        C527780Kg9 c527780Kg9LJFF;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        long jLIZLLL = LIZLLL(message);
        if (message == null || conversationId == null || conversationId.length() == 0 || jLIZLLL <= 0 || (c527780Kg9LJFF = LJFF(Long.valueOf(jLIZLLL), conversationId)) == null) {
            return 0;
        }
        return c527780Kg9LJFF.LIZJ();
    }

    public static void LJIILJJIL(C0KO3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashSet<C0KO3> concurrentHashSet = e;
        boolean zAdd = concurrentHashSet.add(listener);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("注册， 注册是否成功 = ");
        sb.append(zAdd);
        sb.append(" 集合大小为 = ");
        sb.append(concurrentHashSet.size());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static void LJIJI(C0KO3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashSet<C0KO3> concurrentHashSet = e;
        boolean zRemove = concurrentHashSet.remove(listener);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("反注册后， 反注册是否成功 = ");
        sb.append(zRemove);
        sb.append(" 集合大小为 = ");
        sb.append(concurrentHashSet.size());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LJIIJJI(String str) {
        if (str != null && str.length() != 0) {
            C1723450uqC.LIZ().getClass();
            Intrinsics.checkNotNullParameter(this, "observer");
            C20433614qh.LJIJ().registerP2PMessageObserver(this);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupPFPHelper$onEnterChatRoom$1(str, null), 2, null);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$onGetP2PMessage$1", f = "GroupPFPHelper.kt", i = {}, l = {572}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$onGetP2PMessage$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Message $message;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Message message, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = message;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            String strValueOf;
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
                    C527780Kg9 c527780Kg9 = (C527780Kg9) GsonUtil.LJ(C527780Kg9.class, this.$message.getContent());
                    if (c527780Kg9 == null) {
                        return Unit.INSTANCE;
                    }
                    c527780Kg9.LJIIIIZZ = C581710Mkw.LIZ();
                    String conversationId = this.$message.getConversationId();
                    if (conversationId != null && conversationId.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        strValueOf = this.$message.getConversationId();
                    } else {
                        strValueOf = String.valueOf(this.$message.getConversationShortId());
                    }
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    this.label = 1;
                    if (groupPFPHelper.LJIJJLI(strValueOf, c527780Kg9, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.re.vh.sto2.cha31.GroupPFPHelper$onGetP2PMessage$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LJI(th);
                C559630LqQ.LIZLLL(th, false);
            }
            return Unit.INSTANCE;
        }
    }

    public static C527780Kg9 LJ(Message message) {
        String conversationId;
        if (message != null && (conversationId = message.getConversationId()) != null && conversationId.length() != 0) {
            Long l = d.get(String.valueOf(message.getMsgId()));
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue != 0) {
                    C527780Kg9 c527780Kg9LJFF = LJFF(Long.valueOf(jLongValue), message.getConversationId());
                    if (c527780Kg9LJFF != null) {
                        return c527780Kg9LJFF;
                    }
                }
            }
            String str = message.getExt().get("a:gpe_info");
            if (str != null && str.length() != 0) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupPFPHelper$getGroupInfoByExtInternal$1(str, message, null), 2, null);
            }
        }
        return null;
    }

    public static boolean LJIIIIZZ(Message message) {
        C527780Kg9 c527780Kg9LJ;
        if (message == null || !CommonExtKt.LJIJ(message) || (c527780Kg9LJ = LJ(message)) == null || c527780Kg9LJ.LJFF() != 2 || ((!Intrinsics.areEqual(String.valueOf(c527780Kg9LJ.LIZIZ()), C0FQE.LIZIZ().getUid()) || c527780Kg9LJ.LIZJ() < 2) && Intrinsics.areEqual(String.valueOf(c527780Kg9LJ.LIZIZ()), C0FQE.LIZIZ().getUid()))) {
            return false;
        }
        return true;
    }

    public static void LJIJ(Message msg) {
        C527780Kg9 c527780Kg9LJ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.isSelf() || (c527780Kg9LJ = LJ(msg)) == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("详情页请求最新轮次信息 batchid = ");
        sb.append(c527780Kg9LJ.LIZ());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        String conversationId = msg.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        LJIILLIIL(msg.getConversationShortId(), conversationId, SetsKt__SetsKt.mutableSetOf(String.valueOf(c527780Kg9LJ.LIZ())));
    }

    public final void LJIIL(String str) {
        C1723450uqC.LIZ().getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        C20433614qh.LJIJ().c2(this);
        if (str != null && str.length() != 0) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLeaveChatRoom 退出回话 groupPFPMsgInfoLRU size = ");
            sb.append(c.size());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupPFPHelper$onLeaveChatRoom$1(str, null), 2, null);
        }
    }

    public static void LJII(String str, GroupPFPBatchResponse groupPFPBatchResponse) {
        if (str == null || str.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupPFPHelper$handleConversationInfoOtherResponse$1(str, groupPFPBatchResponse, null), 2, null);
    }

    public static void LIZIZ(Message quoteMsg, final Function2 function2) {
        Intrinsics.checkNotNullParameter(quoteMsg, "quoteMsg");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recall checkQuoteMessage quoteMsg = ");
        sb.append(quoteMsg.getMsgId());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1745320vPT.LIZ().LJIIIIZZ(quoteMsg.getConversationId(), quoteMsg.getUuid(), new IRequestListener<Message>() { // from class: X.0Jjr
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMLog2.LIZJ(IMModuleTag.GROUP_PFP, "Recall 未请求到引用的msg");
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.bytedance.im.core.model.Message r5) {
                /*
                    r4 = this;
                    com.bytedance.im.core.model.Message r5 = (com.bytedance.im.core.model.Message) r5
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_PFP
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "Recall 是否在主线程  = "
                    r1.append(r0)
                    boolean r0 = X.C470940ISb.LIZ()
                    r1.append(r0)
                    r0 = 32
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r3 = 0
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r3)
                    kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit> r2 = r1
                    if (r2 == 0) goto L3b
                    if (r5 == 0) goto L3c
                    boolean r1 = r5.isRecalled()
                    r0 = 1
                    if (r1 != r0) goto L3c
                L2e:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    if (r5 == 0) goto L38
                    java.lang.String r3 = r5.getUuid()
                L38:
                    r2.invoke(r0, r3)
                L3b:
                    return
                L3c:
                    r0 = 0
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C504600Jjr.onSuccess(java.lang.Object):void");
            }
        });
    }

    public static C527780Kg9 LJFF(Long l, String str) {
        if (str != null && str.length() != 0 && l != null && l.longValue() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(l);
            return c.get(StringBuilderCache.release(sb));
        }
        return null;
    }

    public static Disposable LJIILLIIL(long j, String conversationId, Set batchIdSet) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(batchIdSet, "batchIdSet");
        return LJIILL(j, batchIdSet, new ALambdaS63S1000000_12(conversationId, 92));
    }

    @Override // com.bytedance.im.core.model.IP2PMessageObserver
    public final void onGetP2PMessage(int i, int i2, Message message) {
        if (message == null || message.getMsgType() != MessageType.MESSAGE_TYPE_GROUP_PFP_RECALL.getValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(message, null), 2, null);
    }

    public static void LJIL(long j, String str, String str2) {
        if (str != null && str.length() != 0) {
            IMKevaConfig.Companion.getClass();
            long groupPFPConversationGlobalVersion = C1750190vXK.LIZ().getGroupPFPConversationGlobalVersion(str);
            if (j > groupPFPConversationGlobalVersion) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("source = ");
                sb.append(str2);
                sb.append(" updateBatchInfo 更新全局版本 = ");
                sb.append(j);
                sb.append(" globalVersionKv = ");
                sb.append(groupPFPConversationGlobalVersion);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                C1750190vXK.LIZ().setGroupPFPConversationGlobalVersion(str, j);
            }
        }
    }

    public static Disposable LJIILL(long j, Set set, Function1 function1) {
        String strLJIIIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) set);
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            IMKevaConfig.Companion.getClass();
            if (jCurrentTimeMillis - C1750190vXK.LIZ().getGroupPFPBatchIdLastRequestTime((String) obj) > ((C527600Kfr) IMGroupPFPConfigSettings.LIZIZ.getValue()).LIZIZ() * 1000) {
                arrayList.add(obj);
            }
        }
        Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestGroupPFPInfo realRequestId size = ");
        sb.append(set2.size());
        sb.append(" batchIdSet = ");
        sb.append(set2);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        try {
            strLJIIIZ = GsonUtil.LJIIIZ(set2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.re.vh.sto2.cha31.gro59", "regrpfpi", "java/lang/Throwable", ProfileManager.VERSION);
            strLJIIIZ = "[]";
        }
        if (Intrinsics.areEqual(strLJIIIZ, "[]")) {
            return null;
        }
        return CommonNetApiUtil.LIZ.getGroupPFPInfo(j, strLJIIIZ).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS482S0200000_9(set2, (Set<String>) function1, (Function1<? super GroupPFPBatchResponse, Unit>) 34), 50), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(401), 50));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIZILJ(long r11, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$requestGroupPFPInfoByRecall$1
            if (r0 == 0) goto Laa
            r7 = r14
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$requestGroupPFPInfoByRecall$1 r7 = (com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$requestGroupPFPInfoByRecall$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Laa
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper r6 = com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper.a
            r5 = 2
            r3 = 1
            if (r0 == 0) goto L48
            if (r0 == r3) goto L96
            if (r0 != r5) goto Lb1
            java.lang.Object r1 = r7.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r13 = r7.L$0
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.throwOnFailure(r2)
        L2f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r1.next()
            X.0Kg9 r0 = (X.C527780Kg9) r0
            r7.L$0 = r13
            r7.L$1 = r1
            r7.label = r5
            java.lang.Object r0 = r6.LJIJJLI(r13, r0, r7)
            if (r0 != r8) goto L2f
            return r8
        L48:
            kotlin.ResultKt.throwOnFailure(r2)
            if (r13 == 0) goto Lbf
            int r0 = r13.length()
            if (r0 == 0) goto Lbf
            r1 = 0
            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r0 == 0) goto Lbf
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r13)
            if (r0 == 0) goto Lbc
            long r1 = r0.getConversationShortId()
            java.lang.String r0 = java.lang.String.valueOf(r11)
            java.util.Set r9 = kotlin.collections.SetsKt__SetsJVMKt.setOf(r0)
            r7.L$0 = r13
            r7.label = r3
            kotlin.coroutines.SafeContinuation r4 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r7)
            r4.<init>(r0)
            kotlin.jvm.internal.ALambdaS893S0100000_9 r3 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 205(0xcd, float:2.87E-43)
            r3.<init>(r4, r0)
            LJIILL(r1, r9, r3)
            java.lang.Object r2 = r4.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L93
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L93:
            if (r2 != r8) goto L9d
            return r8
        L96:
            java.lang.Object r13 = r7.L$0
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.throwOnFailure(r2)
        L9d:
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupPFPBatchResponse r2 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupPFPBatchResponse) r2
            java.util.List r0 = r2.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto Lb9
            java.util.Iterator r1 = r0.iterator()
            goto L2f
        Laa:
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$requestGroupPFPInfoByRecall$1 r7 = new com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$requestGroupPFPInfoByRecall$1
            r7.<init>(r10, r14)
            goto L12
        Lb1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper.LJIIZILJ(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJIJJLI(String str, C527780Kg9 c527780Kg9, Continuation<? super Unit> continuation) {
        ConcurrentHashSet<String> concurrentHashSetPutIfAbsent;
        if (str != null && str.length() != 0) {
            long jLIZ = c527780Kg9.LIZ();
            if (jLIZ == 0) {
                return Unit.INSTANCE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(jLIZ);
            String strRelease = StringBuilderCache.release(sb);
            LJIL(c527780Kg9.LJ(), str, "updateBatchInfoByRecall");
            C527780Kg9 c527780Kg9LJFF = LJFF(Boxing.boxLong(jLIZ), str);
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" recall \n                conversationId = ");
            sb2.append(str);
            sb2.append("\n                oldGroupPFPMsgInfo = ");
            sb2.append(c527780Kg9LJFF);
            sb2.append("\n                groupPFPMsgInfo    = ");
            sb2.append(c527780Kg9);
            sb2.append("\n            ");
            IMLog2.LJIIJ(iMModuleTag, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)), null);
            if (c527780Kg9LJFF != null) {
                if (c527780Kg9.LIZLLL() > 0) {
                    if (Intrinsics.areEqual(String.valueOf(c527780Kg9.LIZLLL()), C0FQE.LIZIZ().getUid())) {
                        if (c527780Kg9LJFF.LJI() < c527780Kg9.LJI()) {
                            c.put(strRelease, c527780Kg9);
                            Object objLJIIJ = LJIIJ(strRelease, c527780Kg9, "用户主动撤回 且 版本较新", continuation);
                            if (objLJIIJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objLJIIJ;
                            }
                            return Unit.INSTANCE;
                        }
                        Object objLJIIZILJ = LJIIZILJ(c527780Kg9.LIZ(), str, continuation);
                        if (objLJIIZILJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objLJIIZILJ;
                        }
                        return Unit.INSTANCE;
                    }
                    if (c527780Kg9LJFF.LJI() < c527780Kg9.LJI()) {
                        if (c527780Kg9LJFF.LJFF() == 2 && c527780Kg9.LJFF() != 2) {
                            c527780Kg9.LJIIIIZZ(c527780Kg9LJFF.LJFF());
                        }
                        c.put(strRelease, c527780Kg9);
                        Object objLJIIJ2 = LJIIJ(strRelease, c527780Kg9, "其他用户进行了撤回", continuation);
                        if (objLJIIJ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objLJIIJ2;
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
            ConcurrentHashMap<String, ConcurrentHashSet<String>> concurrentHashMap = b;
            ConcurrentHashSet<String> concurrentHashSet = concurrentHashMap.get(str);
            if (concurrentHashSet == null && (concurrentHashSetPutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentHashSet = new ConcurrentHashSet<>()))) != null) {
                concurrentHashSet = concurrentHashSetPutIfAbsent;
            }
            concurrentHashSet.add(strRelease);
            c.put(strRelease, c527780Kg9);
            Object objLJIIJ3 = LJIIJ(strRelease, c527780Kg9, "新增轮次信息 - 撤回链路", continuation);
            if (objLJIIJ3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJIIJ3;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static void LIZ(Message currentMessage, long j, boolean z, final Function2 block) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(block, "block");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(currentMessage.getConversationId());
        if (conversationLJII == null) {
            block.invoke(0L, Boolean.TRUE);
        } else {
            C1745320vPT.LIZ().LJFF(j, conversationLJII, new IRequestListener<Message>() { // from class: X.0Jk8
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    block.invoke(0L, Boolean.TRUE);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    final Message message2 = message;
                    if (message2 != null) {
                        final Function2 function2 = block;
                        C470940ISb.LIZIZ(new Runnable() { // from class: X.0Jk7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function2<Long, Boolean, Unit> function22 = function2;
                                Long lValueOf = Long.valueOf(message2.getMsgId());
                                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                                function22.invoke(lValueOf, Boolean.valueOf(!GroupPFPHelper.LJIIIIZZ(message2)));
                            }
                        });
                    } else {
                        block.invoke(0L, Boolean.TRUE);
                    }
                }
            });
            block.invoke(Long.valueOf(j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(java.lang.String r9, X.C527780Kg9 r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$1
            if (r0 == 0) goto L9d
            r4 = r12
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$1 r4 = (com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L39
            if (r0 != r5) goto La4
            java.lang.Object r10 = r4.L$1
            X.0Kg9 r10 = (X.C527780Kg9) r10
            java.lang.Object r9 = r4.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            r0.setGroupPFPBatchInfo(r9, r10)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r10 == 0) goto Lac
            long r6 = r10.LIZ()
            r1 = 0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r6 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_PFP
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "notifyGroupPFPInfoChange source = "
            r2.append(r0)
            r2.append(r11)
            java.lang.String r0 = " batchId = "
            r2.append(r0)
            long r0 = r10.LIZ()
            r2.append(r0)
            java.lang.String r0 = "  groupPFPMsgInfo = "
            r2.append(r0)
            r2.append(r10)
            java.lang.String r0 = " threadName = "
            r2.append(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            java.lang.String r0 = r0.getName()
            r2.append(r0)
            r0 = 32
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r2 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r6, r0, r2)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$2 r0 = new com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$2
            r0.<init>(r10, r2)
            r4.L$0 = r9
            r4.L$1 = r10
            r4.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r0 != r3) goto L2a
            return r3
        L9d:
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$1 r4 = new com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$notifyGroupPFPInfoChange$1
            r4.<init>(r8, r12)
            goto L12
        La4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lac:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper.LJIIJ(java.lang.String, X.0Kg9, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJIJJ(String str, C527780Kg9 c527780Kg9, boolean z, Continuation<? super Unit> continuation) {
        ConcurrentHashSet<String> concurrentHashSetPutIfAbsent;
        if (str != null && str.length() != 0) {
            long jLIZ = c527780Kg9.LIZ();
            if (jLIZ == 0) {
                return Unit.INSTANCE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(jLIZ);
            String strRelease = StringBuilderCache.release(sb);
            LJIL(c527780Kg9.LJ(), str, "updateBatchInfoByExt");
            C527780Kg9 c527780Kg9LJFF = LJFF(Boxing.boxLong(jLIZ), str);
            if (c527780Kg9LJFF != null) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" byExt\n                    conversationId = ");
                sb2.append(str);
                sb2.append("  threadName = ");
                sb2.append(ThreadMethodProxy.currentThread().getName());
                sb2.append(" isMsgSender = ");
                sb2.append(z);
                sb2.append("\n                    oldGroupPFPMsgInfo = ");
                sb2.append(c527780Kg9LJFF);
                sb2.append("\n                    newGroupPFPMsgInfo = ");
                sb2.append(c527780Kg9);
                sb2.append("\n                ");
                IMLog2.LIZ(iMModuleTag, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)), null);
                if (c527780Kg9.LJI() > c527780Kg9LJFF.LJI() || (c527780Kg9LJFF.LJFF() != 2 && z)) {
                    c527780Kg9LJFF.LJIIIZ(c527780Kg9.LJI());
                    c527780Kg9LJFF.LJII(c527780Kg9.LIZJ());
                    c527780Kg9LJFF.LJIIIIZZ = c527780Kg9.LJIIIIZZ;
                    if (z) {
                        c527780Kg9LJFF.LJIIIIZZ(2);
                    }
                    c.put(strRelease, c527780Kg9LJFF);
                    Object objLJIIJ = LJIIJ(strRelease, c527780Kg9LJFF, "ext更新版本", continuation);
                    if (objLJIIJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objLJIIJ;
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            ConcurrentHashMap<String, ConcurrentHashSet<String>> concurrentHashMap = b;
            ConcurrentHashSet<String> concurrentHashSet = concurrentHashMap.get(str);
            if (concurrentHashSet == null && (concurrentHashSetPutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentHashSet = new ConcurrentHashSet<>()))) != null) {
                concurrentHashSet = concurrentHashSetPutIfAbsent;
            }
            concurrentHashSet.add(strRelease);
            c.put(strRelease, c527780Kg9);
            Object objLJIIJ2 = LJIIJ(strRelease, c527780Kg9, "新增轮次信息 - ext", continuation);
            if (objLJIIJ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJIIJ2;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
