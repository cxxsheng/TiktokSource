package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1748920vVH;
import X.C1749220vVl;
import X.C1749500vWD;
import X.C1750190vXK;
import X.C1754270vdu;
import X.C20446214sj;
import X.InterfaceC20446414sl;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFullUpdateDBChain$process$2", f = "GetGroupMemberTagEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupMemberTagFullUpdateDBChain$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1749500vWD $contextParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagFullUpdateDBChain$process$2(C1749500vWD c1749500vWD, Continuation<? super GroupMemberTagFullUpdateDBChain$process$2> continuation) {
        super(2, continuation);
        this.$contextParams = c1749500vWD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberTagFullUpdateDBChain$process$2(this.$contextParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long owner;
        ConversationCoreInfo coreInfo;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1749500vWD c1749500vWD = this.$contextParams;
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749500vWD.LIZIZ;
            C1749220vVl c1749220vVl = c1749500vWD.LIZJ;
            DisplayTagSetting displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(groupMemberTagRequestParams.LIZLLL, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT));
            String strLJJIJLIJ = ConversationExtKt.LJJIJLIJ(groupMemberTagRequestParams.LIZLLL);
            if (!this.$contextParams.LIZJ.LIZ) {
                IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "GroupMemberTagFullUpdateDBChain dataResult is not success");
                return Unit.INSTANCE;
            }
            if (c1749220vVl.LIZLLL.get(displayTagSettingLJJIJIL.getChoose()) == null) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupMemberTagFullUpdateDBChain tagItem is null, displayTag:");
                sb.append(displayTagSettingLJJIJIL);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MEMBER_TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GroupMemberTagFullUpdateDBChain, displayTag:");
            sb2.append(displayTagSettingLJJIJIL);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            InterfaceC20446414sl interfaceC20446414slLJIIIZ = C20446214sj.LIZLLL().LJIIIZ();
            String conversationId = groupMemberTagRequestParams.LIZIZ;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(GroupMemberTagColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            C1754270vdu.LIZJ().delete("GROUP_MEMBER_TAG_INFO", StringBuilderCache.release(sb3), new String[]{conversationId});
            boolean zLIZLLL = C1748920vVH.LIZLLL(groupMemberTagRequestParams.LIZIZ, c1749220vVl.LIZJ);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("GroupMemberTagFullUpdateDBChain insertOrUpdate result:");
            sb4.append(zLIZLLL);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
            if (zLIZLLL) {
                LocalGroupMemberTagInfo localGroupMemberTagInfo = new LocalGroupMemberTagInfo(null, new HashMap(), 0L, 0L);
                localGroupMemberTagInfo.setDisplayTagSettingStr(strLJJIJLIJ);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(c1749220vVl.LIZLLL);
                localGroupMemberTagInfo.setTagItemMap(linkedHashMap);
                localGroupMemberTagInfo.setRequestTime(GroupMemberTagHelper.LIZIZ() * 1000);
                Conversation conversation = groupMemberTagRequestParams.LIZLLL;
                if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                    owner = coreInfo.getOwner();
                } else {
                    owner = 0;
                }
                localGroupMemberTagInfo.setGroupOwnerId(Boxing.boxLong(owner));
                Lazy lazy = GroupMemberTagManager.LIZ;
                String conversationId2 = groupMemberTagRequestParams.LIZIZ;
                Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                ((ConcurrentHashMap) GroupMemberTagManager.LIZ.getValue()).put(conversationId2, localGroupMemberTagInfo);
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setLocalGroupMemberTagInfo(conversationId2, localGroupMemberTagInfo);
            }
            C20446214sj.LIZLLL().getClass();
            C20446214sj.LIZIZ(interfaceC20446414slLJIIIZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
