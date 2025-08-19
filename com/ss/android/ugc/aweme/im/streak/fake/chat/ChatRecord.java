package com.ss.android.ugc.aweme.im.streak.fake.chat;

import X.C020F;
import X.C396000FXv;
import X.C788520Upj;
import X.C792320Uvr;
import androidx.collection.RenamedLruCache;
import com.bytedance.im.core.model.Message;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore;
import com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeChatConfig;
import com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ChatRecord {
    public final C020F LIZ;
    public final C792320Uvr LIZIZ;
    public final RenamedLruCache<String, Map<String, Long>> LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Uvr] */
    public ChatRecord(FakeProcessor updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        this.LIZ = updateListener;
        this.LIZIZ = new CommonFakeStore<Map<String, ? extends C788520Upj>>() { // from class: X.0Uvr
            public final String LIZIZ = "im_consecutive_chat_fake_chat_record";
            public final C792290Uvo LIZJ = new TypeToken<Map<String, ? extends C788520Upj>>() { // from class: X.0Uvo
            };

            @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
            public final String LIZIZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
            public final TypeToken<Map<String, ? extends C788520Upj>> LIZJ() {
                return this.LIZJ;
            }
        };
        this.LIZJ = new RenamedLruCache<>(100);
    }

    public static boolean LIZJ(Message message) {
        for (Map.Entry<Integer, List<Integer>> entry : ((C396000FXv) ConsecutiveChatFakeChatConfig.LIZIZ.getValue()).LIZLLL().entrySet()) {
            if (entry.getKey().intValue() == message.getMsgType()) {
                if (entry.getValue().contains(-1)) {
                    return true;
                }
                BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(message, BaseContent.class, true);
                if (baseContent != null && Integer.valueOf(baseContent.getType()) != null && entry.getValue().contains(Integer.valueOf(baseContent.getType()))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0080 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.util.Map<java.lang.String, X.C788520Upj> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$resize$1
            if (r0 == 0) goto Lb7
            r6 = r11
            com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$resize$1 r6 = (com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$resize$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb7
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto Lb2
            if (r0 != r5) goto Lc1
            java.lang.Object r4 = r6.L$1
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r10 = r6.L$0
            java.util.Map r10 = (java.util.Map) r10
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            java.lang.Object r0 = r4.getKey()
            r10.remove(r0)
        L31:
            int r1 = r10.size()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeControl.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0Uwt r0 = (X.C792960Uwt) r0
            int r0 = r0.LIZ()
            if (r1 <= r0) goto Lbe
            java.util.Set r0 = r10.entrySet()
            java.util.Iterator r8 = r0.iterator()
            boolean r0 = r8.hasNext()
            if (r0 != 0) goto L83
            r4 = 0
        L52:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            if (r4 == 0) goto L31
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "conversationChatRecord removed: "
            r1.<init>(r0)
            java.lang.Object r0 = r4.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            r0 = 58
            r1.append(r0)
            java.lang.Object r0 = r4.getValue()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r6.L$0 = r10
            r6.L$1 = r4
            r6.label = r5
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r6)
            if (r0 != r7) goto L2a
            return r7
        L83:
            java.lang.Object r4 = r8.next()
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L52
            r0 = r4
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.String r3 = (java.lang.String) r3
        L96:
            java.lang.Object r2 = r8.next()
            r0 = r2
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r3.compareTo(r1)
            if (r0 <= 0) goto Lab
            r4 = r2
            r3 = r1
        Lab:
            boolean r0 = r8.hasNext()
            if (r0 != 0) goto L96
            goto L52
        Lb2:
            kotlin.ResultKt.throwOnFailure(r1)
            goto L31
        Lb7:
            com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$resize$1 r6 = new com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$resize$1
            r6.<init>(r9, r11)
            goto L12
        Lbe:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord.LJFF(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0110  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b4 -> B:36:0x00c8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.util.List<com.bytedance.im.core.model.Message> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord.LIZLLL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C788520Upj r7, java.lang.String r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$checkAchieve$1
            if (r0 == 0) goto L3e
            r5 = r9
            com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$checkAchieve$1 r5 = (com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$checkAchieve$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L30
            if (r0 != r3) goto L79
            java.lang.Object r7 = r5.L$0
            X.0Upj r7 = (X.C788520Upj) r7
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            com.bytedance.im.core.model.Conversation r4 = (com.bytedance.im.core.model.Conversation) r4
            r2 = 0
            if (r4 != 0) goto L44
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r4)
            r5.L$0 = r7
            r5.label = r3
            java.lang.Object r4 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZIZ(r8, r5)
            if (r4 != r1) goto L26
            return r1
        L3e:
            com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$checkAchieve$1 r5 = new com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$checkAchieve$1
            r5.<init>(r6, r9)
            goto L12
        L44:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeChatConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0FXv r0 = (X.C396000FXv) r0
            java.util.Map r1 = r0.LIZ()
            int r0 = r4.getConversationType()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L74
            int r1 = r0.intValue()
            java.util.Set r0 = r7.LIZ()
            int r0 = r0.size()
            if (r1 <= r0) goto L6f
            r3 = 0
        L6f:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L74:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord.LIZ(X.0Upj, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r7, java.util.Set r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$fillToAchieve$1
            if (r0 == 0) goto L43
            r5 = r9
            com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$fillToAchieve$1 r5 = (com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$fillToAchieve$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r3 = r5.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r0 = 1
            if (r1 == 0) goto L2f
            if (r1 != r0) goto L82
            java.lang.Object r4 = r5.L$1
            java.util.Set r4 = (java.util.Set) r4
            java.lang.Object r8 = r5.L$0
            java.util.Set r8 = (java.util.Set) r8
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            com.bytedance.im.core.model.Conversation r3 = (com.bytedance.im.core.model.Conversation) r3
            if (r3 != 0) goto L49
            return r8
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            java.util.Set r4 = kotlin.collections.CollectionsKt.toMutableSet(r8)
            r5.L$0 = r8
            r5.L$1 = r4
            r5.label = r0
            java.lang.Object r3 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZIZ(r7, r5)
            if (r3 != r2) goto L2a
            return r2
        L43:
            com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$fillToAchieve$1 r5 = new com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord$fillToAchieve$1
            r5.<init>(r6, r9)
            goto L12
        L49:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeChatConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0FXv r0 = (X.C396000FXv) r0
            java.util.Map r1 = r0.LIZ()
            int r0 = r3.getConversationType()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L81
            int r1 = r0.intValue()
            int r0 = r8.size()
            int r1 = r1 - r0
            r3 = 0
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)
        L73:
            if (r3 >= r2) goto L80
            long r0 = (long) r3
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r4.add(r0)
            int r3 = r3 + 1
            goto L73
        L80:
            return r4
        L81:
            return r8
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord.LIZIZ(java.lang.String, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:25:0x0075, B:27:0x007b], limit reached: 97 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x020d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0246 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02d7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0114 -> B:29:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0131 -> B:29:0x0085). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.util.List<com.bytedance.im.core.model.Message> r18, kotlin.jvm.functions.Function3<? super X.C788520Upj, ? super com.bytedance.im.core.model.Message, ? super kotlin.coroutines.Continuation<? super X.C788520Upj>, ? extends java.lang.Object> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord.LJ(java.util.List, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
