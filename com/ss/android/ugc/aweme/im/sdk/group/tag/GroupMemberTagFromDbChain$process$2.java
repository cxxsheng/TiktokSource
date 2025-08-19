package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1723450uqC;
import X.C1748920vVH;
import X.C1749220vVl;
import X.C1749500vWD;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C559630LqQ;
import X.InterfaceC1729870v0Y;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFromDbChain$process$2", f = "GetGroupMemberTagEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupMemberTagFromDbChain$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1749500vWD $contextParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagFromDbChain$process$2(C1749500vWD c1749500vWD, Continuation<? super GroupMemberTagFromDbChain$process$2> continuation) {
        super(2, continuation);
        this.$contextParams = c1749500vWD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberTagFromDbChain$process$2(this.$contextParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC1729870v0Y interfaceC1729870v0YLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GroupMemberTagRequestParams groupMemberTagRequestParams = this.$contextParams.LIZIZ;
            if (groupMemberTagRequestParams.LIZIZ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String conversationId = groupMemberTagRequestParams.LIZIZ;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Map<String, Map<String, UserTagModel>> linkedHashMap = new LinkedHashMap<>();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select * from  ");
                    sb.append("GROUP_MEMBER_TAG_INFO");
                    sb.append("  where  ");
                    sb.append(GroupMemberTagColumn.COLUMN_CONVERSATION_ID.getKey());
                    sb.append(" = '");
                    sb.append(conversationId);
                    sb.append("' ");
                    interfaceC1729870v0YLIZ = C1754270vdu.LIZJ().LIZ(StringBuilderCache.release(sb));
                } catch (Exception e) {
                    e = e;
                    interfaceC1729870v0YLIZ = null;
                } catch (Throwable th) {
                    throw th;
                }
                if (interfaceC1729870v0YLIZ != null) {
                    try {
                        try {
                            linkedHashMap = C1748920vVH.LIZ(interfaceC1729870v0YLIZ);
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagDao2", "getConversationUserTag", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e, false, false, 12);
                            if (interfaceC1729870v0YLIZ != null) {
                                interfaceC1729870v0YLIZ.close();
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("type", "select");
                            linkedHashMap2.putAll(ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId)));
                            C1848800y6N.LJJJ(jCurrentTimeMillis2, "GROUP_MEMBER_TAG_INFO", linkedHashMap2);
                            C1749220vVl c1749220vVl = this.$contextParams.LIZJ;
                            c1749220vVl.getClass();
                            Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
                            c1749220vVl.LIZJ = linkedHashMap;
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("GroupMemberTagFromDbChain process cost:");
                            sb2.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                            return Unit.INSTANCE;
                        }
                        interfaceC1729870v0YLIZ.close();
                    } finally {
                    }
                }
                LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                linkedHashMap22.put("type", "select");
                linkedHashMap22.putAll(ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId)));
                C1848800y6N.LJJJ(jCurrentTimeMillis2, "GROUP_MEMBER_TAG_INFO", linkedHashMap22);
                C1749220vVl c1749220vVl2 = this.$contextParams.LIZJ;
                c1749220vVl2.getClass();
                Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
                c1749220vVl2.LIZJ = linkedHashMap;
                long jCurrentTimeMillis32 = System.currentTimeMillis();
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MEMBER_TAG;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("GroupMemberTagFromDbChain process cost:");
                sb22.append(jCurrentTimeMillis32 - jCurrentTimeMillis);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb22), null);
            } else {
                Map<String, Map<String, UserTagModel>> mapLIZIZ = C1748920vVH.LIZIZ(groupMemberTagRequestParams.LIZIZ, groupMemberTagRequestParams.LIZ());
                C1749220vVl c1749220vVl3 = this.$contextParams.LIZJ;
                c1749220vVl3.getClass();
                Intrinsics.checkNotNullParameter(mapLIZIZ, "<set-?>");
                c1749220vVl3.LIZJ = mapLIZIZ;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
