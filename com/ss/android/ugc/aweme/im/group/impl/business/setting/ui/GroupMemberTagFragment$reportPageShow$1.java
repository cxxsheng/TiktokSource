package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FDY;
import X.C1723450uqC;
import X.C1748790vV4;
import X.C1749290vVs;
import X.C1749330vVw;
import X.C1866710yZG;
import X.C375840Ehf;
import X.C568800MCl;
import com.bd.im.model.group.tag.DisplayTagCategory;
import com.bd.im.model.group.tag.TagAuthStatus;
import com.bd.im.model.group.tag.TagAuthType;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment$reportPageShow$1", f = "GroupMemberTagFragment.kt", i = {}, l = {667}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupMemberTagFragment$reportPageShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GroupMemberTagFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagFragment$reportPageShow$1(GroupMemberTagFragment groupMemberTagFragment, Continuation<? super GroupMemberTagFragment$reportPageShow$1> continuation) {
        super(2, continuation);
        this.this$0 = groupMemberTagFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberTagFragment$reportPageShow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TagItem tagItem;
        String tagKey;
        Map<String, UserTagModel> tagModelMap;
        UserTagModel userTagModel;
        UserTagLevel userTagLevel;
        Object next;
        Object obj2;
        String str;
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
            Lazy lazy = GroupMemberTagManager.LIZ;
            C1749290vVs c1749290vVs = new C1749290vVs();
            c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.CACHE_DB);
            c1749290vVs.LIZ(this.this$0.p);
            long jLIZLLL = C568800MCl.LIZLLL();
            String strLIZJ = C568800MCl.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getSecUid(...)");
            List<C1749330vVw> list = CollectionsKt__CollectionsJVMKt.listOf(new C1749330vVw(jLIZLLL, strLIZJ));
            Intrinsics.checkNotNullParameter(list, "list");
            c1749290vVs.LIZ.LJFF = list;
            c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.MEMBER);
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
            this.label = 1;
            obj = GroupMemberTagManager.LIZIZ(groupMemberTagRequestParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IMMember iMMember = (IMMember) CollectionsKt___CollectionsKt.firstOrNull((List) ((C375840Ehf) obj).LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(ConversationExtKt.LJJJJLI(this.this$0.q));
        linkedHashMap.put("enter_from", this.this$0.r);
        boolean zLLILL = ConversationExtKt.LLILL(this.this$0.q);
        String str2 = ProfileManager.VERSION;
        List<String> levelKeys = null;
        if (zLLILL) {
            C0FDY c0fdy = this.this$0.l;
            if (c0fdy == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
                c0fdy = null;
            }
            if (!Intrinsics.areEqual(c0fdy.LJIILLIIL().LIZ("tag_switch"), Boxing.boxBoolean(true))) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_show_tag", obj2);
            List<TagItem> list2 = this.this$0.n;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next2 = it.next();
                    if (Intrinsics.areEqual(((TagItem) next2).getTagCategory(), DisplayTagCategory.CUSTOMIZED_ITEM.getCategory())) {
                        if (next2 != null) {
                            str = "to_modify";
                        }
                    }
                }
                str = "to_add";
                linkedHashMap.put("add_tag_bar_status", str);
            } else {
                str = "to_add";
                linkedHashMap.put("add_tag_bar_status", str);
            }
        }
        C0FDY c0fdy2 = this.this$0.l;
        if (c0fdy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy2 = null;
        }
        String strLJ = c0fdy2.LJIILLIIL().LJ("tag_choose");
        List<TagItem> list3 = this.this$0.n;
        if (list3 != null) {
            Iterator<T> it2 = list3.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((TagItem) next).getTagKey(), strLJ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            tagItem = (TagItem) next;
        } else {
            tagItem = null;
        }
        Conversation conversation = this.this$0.q;
        if (tagItem != null) {
            tagKey = tagItem.getTagKey();
        } else {
            tagKey = null;
        }
        if (iMMember != null && (tagModelMap = iMMember.getTagModelMap()) != null && (userTagModel = tagModelMap.get(strLJ)) != null && (userTagLevel = userTagModel.getUserTagLevel()) != null) {
            levelKeys = userTagLevel.getLevelKeys();
        }
        linkedHashMap.putAll(C1748790vV4.LIZIZ(conversation, tagKey, String.valueOf(levelKeys), tagItem));
        if (tagItem != null) {
            Integer authType = tagItem.getAuthType();
            int type = TagAuthType.NEED_AUTH.getType();
            if (authType != null && authType.intValue() == type) {
                Integer authStatus = tagItem.getAuthStatus();
                int status = TagAuthStatus.NO_AUTH.getStatus();
                if (authStatus != null && authStatus.intValue() == status) {
                    str2 = "0";
                }
                linkedHashMap.put("is_authorized", str2);
            }
        }
        String conversationId = this.this$0.p;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        linkedHashMap.putAll(ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId)));
        C1866710yZG.LJFF("group_tag_page_show", linkedHashMap);
        return Unit.INSTANCE;
    }
}
