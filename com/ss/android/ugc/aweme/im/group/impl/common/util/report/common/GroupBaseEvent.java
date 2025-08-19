package com.ss.android.ugc.aweme.im.group.impl.common.util.report.common;

import X.InterfaceC1727300uwP;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS118S1000000_23;
import kotlin.jvm.internal.ALambdaS129S1000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class GroupBaseEvent<T extends GroupBaseEvent<T>> extends IMMobEvent {
    public abstract T LJIIJJI();

    public final T LJII(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                LIZJ(entry.getKey(), entry.getValue());
            }
        }
        LJIIJJI();
        return this;
    }

    public final T LJI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ(key, str);
        LJIIJJI();
        return this;
    }

    public final T LJIIIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJIIIIZZ(key, str, new ALambdaS118S1000000_23(str, 1));
        return this;
    }

    public final T LJIIJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJIIIIZZ(key, str, new ALambdaS129S1000000_36(str, 4));
        return this;
    }

    public final T LJIIIIZZ(String key, String str, Function0<Boolean> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        if (block.invoke().booleanValue()) {
            LIZJ(key, str);
        }
        LJIIJJI();
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupBaseEvent(String eventName, final Conversation conversation, String enterFrom, String str) {
        super(eventName, enterFrom, str);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJ(new InterfaceC1727300uwP(conversation) { // from class: X.0uXN
            public final Conversation LIZ;

            @Override // X.InterfaceC1727300uwP
            public final List<InterfaceC1727360uwV> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1727340uwT(this.LIZ) { // from class: X.0uXM
                    public final Conversation LIZ;

                    @Override // X.AbstractC1727340uwT
                    public final boolean LIZIZ() {
                        return false;
                    }

                    {
                        this.LIZ = conversation;
                    }

                    @Override // X.AbstractC1727340uwT, X.InterfaceC1727360uwV
                    public final Map<String, String> LIZ(C1727330uwS engine, Map<String, String> params) {
                        Intrinsics.checkNotNullParameter(engine, "engine");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Map<String, String> mapLIZJ = LIZJ(engine, params);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : mapLIZJ.entrySet()) {
                            if (!params.containsKey(entry.getKey())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap;
                    }

                    @Override // X.AbstractC1727340uwT
                    public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                        Intrinsics.checkNotNullParameter(engine, "engine");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Conversation conversation2 = this.LIZ;
                        if (conversation2 == null) {
                            return MapsKt__MapsKt.emptyMap();
                        }
                        if (!conversation2.isGroupChat()) {
                            return MapsKt__MapsKt.mapOf(TuplesKt.to("chat_type", "single"), TuplesKt.to("conversation_id", this.LIZ.getConversationId()));
                        }
                        Pair[] pairArr = new Pair[5];
                        pairArr[0] = TuplesKt.to("chat_type", "group");
                        pairArr[1] = TuplesKt.to("conversation_id", this.LIZ.getConversationId());
                        String strLJJJI = ConversationExtKt.LJJJI(this.LIZ);
                        String str2 = "";
                        if (strLJJJI == null) {
                            strLJJJI = "";
                        }
                        pairArr[2] = TuplesKt.to("group_category", strLJJJI);
                        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(this.LIZ);
                        if (strLJJLIIIJLLLLLLLZ != null) {
                            str2 = strLJJLIIIJLLLLLLLZ;
                        }
                        pairArr[3] = TuplesKt.to("group_create_type_new", str2);
                        pairArr[4] = TuplesKt.to("group_user_cnt", String.valueOf(this.LIZ.getMemberCount()));
                        return MapsKt__MapsKt.mapOf(pairArr);
                    }
                });
            }

            @Override // X.InterfaceC1727300uwP
            public final List<String> LIZIZ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", "group_category", "group_create_type_new", "group_user_cnt"});
            }

            {
                this.LIZ = conversation;
            }
        });
    }
}
