package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C1754620veT;
import X.C1838840xqJ;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public /* synthetic */ class IMStickTopLoader$converter$1 extends FunctionReferenceImpl implements Function1<Conversation, IMContact> {
    public IMStickTopLoader$converter$1(Object obj) {
        super(1, obj, IMStickTopLoader.class, "convert", "convert(Lcom/bytedance/im/core/model/Conversation;)Lcom/ss/android/ugc/aweme/im/service/model/IMContact;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final IMContact invoke(Conversation p0) {
        List<String> listInvoke;
        IMUser iMUserLJIJJLI;
        List<String> listInvoke2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        IMStickTopLoader iMStickTopLoader = (IMStickTopLoader) this.receiver;
        iMStickTopLoader.getClass();
        if (p0.isSingleChat()) {
            long jLJ = C1754620veT.LJ(p0.getConversationId());
            long jMax = 0;
            if (jLJ > 0) {
                Function0<? extends List<String>> function0 = iMStickTopLoader.LJIIIZ;
                if ((function0 != null && (listInvoke2 = function0.invoke()) != null && listInvoke2.contains(String.valueOf(jLJ))) || (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(p0, iMStickTopLoader.LJIIIIZZ)) == null) {
                    return null;
                }
                iMUserLJIJJLI.setStickTop(p0.isStickTop());
                Message lastMessage = p0.getLastMessage();
                if (lastMessage != null) {
                    jMax = lastMessage.getCreatedAt();
                }
                if (p0.isStickTop()) {
                    jMax = Math.max(jMax, p0.getUpdatedTime());
                }
                iMUserLJIJJLI.setFriendRecTime(jMax);
                iMUserLJIJJLI.setRecentContact(1);
                return iMUserLJIJJLI;
            }
            return null;
        }
        Function0<? extends List<String>> function02 = iMStickTopLoader.LJIIIZ;
        if ((function02 != null && (listInvoke = function02.invoke()) != null && listInvoke.contains(p0.getConversationId())) || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(p0)) {
            return null;
        }
        return ConversationExtKt.LLLF(p0);
    }
}
