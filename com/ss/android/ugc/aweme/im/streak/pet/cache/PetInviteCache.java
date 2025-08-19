package com.ss.android.ugc.aweme.im.streak.pet.cache;

import X.C1501120p3b;
import X.C1723450uqC;
import X.C1748100vTx;
import X.C1748590vUk;
import X.C1748600vUl;
import X.C1748620vUn;
import X.C1750190vXK;
import X.C970260bFN;
import Y.ACallableS30S1200000_34;
import Y.AConsumerS118S0100000_31;
import android.util.LruCache;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMPetElfPreFetchSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.pet.net.PetElfAPi;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS26S1400000_31;
import kotlin.jvm.internal.ALambdaS27S1400000_34;
import kotlin.jvm.internal.ALambdaS57S0100100_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PetInviteCache {
    public static final LruCache<Long, C1501120p3b> LIZ = new LruCache<>(10);

    public static JsonObject LIZJ(long j) {
        IMKevaConfig.Companion.getClass();
        return (JsonObject) GsonUtil.LJII(JsonObject.class, C1750190vXK.LIZ().getPetElfInviteData(String.valueOf(j)));
    }

    public static void LJ(C970260bFN dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        LIZ(dataContext, LIZIZ(dataContext), "lynx ask to fetch", AFLambdaS392S0000000_34.get$arr$(267));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1501120p3b LIZIZ(X.C970260bFN r13) {
        /*
            com.bytedance.im.core.model.Conversation r0 = r13.LIZ
            long r0 = r0.getConversationShortId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            X.15NB r0 = r13.LIZIZ
            X.0vTV r0 = r0.i
            if (r0 == 0) goto L80
            java.lang.String r2 = r0.LIZIZ
            if (r2 == 0) goto L80
            X.0mso r0 = new X.0mso
            r0.<init>()
            java.lang.reflect.Type r0 = r0.getType()
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIIIZZ(r2, r0)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L80
        L25:
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            java.lang.String r8 = r0.getPetElfInviteWaterLine(r1)
            java.lang.String r0 = ","
            java.lang.String[] r9 = new java.lang.String[]{r0}
            r10 = 0
            r12 = 6
            r7 = 0
            r11 = r10
            r13 = r7
            java.util.List r4 = kotlin.text.StringsKt.split$default(r8, r9, r10, r11, r12, r13)
            int r3 = com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfGameSetting.LIZLLL
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            java.lang.String r0 = r0.getPetElfInviteData(r1)
            int r0 = r0.length()
            r2 = 1
            if (r0 == 0) goto L69
            boolean r0 = r5.containsAll(r4)
            if (r0 == 0) goto L7e
            boolean r0 = r4.containsAll(r5)
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            int r0 = r0.getPetElfInviteCardGameVersion(r1)
            if (r3 == r0) goto L7c
            r2 = 3
        L69:
            X.0p3b r1 = new X.0p3b
            java.lang.String r6 = ","
            r9 = 0
            r12 = 62
            r8 = r7
            r10 = r7
            r11 = r7
            r13 = r7
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1.<init>(r2, r3, r0)
            return r1
        L7c:
            r2 = 0
            goto L69
        L7e:
            r2 = 4
            goto L69
        L80:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache.LIZIZ(X.0bFN):X.0p3b");
    }

    public static void LIZLLL(long j, Function1 callback) {
        String conversationId;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j));
        if (conversationLJI != null && (conversationId = conversationLJI.getConversationId()) != null && conversationId.length() != 0) {
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            ALambdaS57S0100100_31 aLambdaS57S0100100_31 = new ALambdaS57S0100100_31(callback, (Function1<? super JsonObject, Unit>) j, 8);
            streakDataFinder.getClass();
            StreakDataFinder.LIZLLL(conversationId, aLambdaS57S0100100_31, false);
            return;
        }
        callback.invoke(null);
    }

    public static void LJI(C970260bFN dataContext, boolean z, Function1 callback) {
        boolean z2;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long conversationShortId = dataContext.LIZ.getConversationShortId();
        Conversation conversation = dataContext.LIZ;
        Lazy lazy = IMPetElfPreFetchSetting.LIZIZ;
        if ((((C1748620vUn) lazy.getValue()).LIZJ() && conversation.isGroupChat() && ConversationExtKt.LLIL(conversation)) || (((C1748620vUn) lazy.getValue()).LIZLLL() && conversation.isSingleChat())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "不允许预加载邀请数据", dataContext.LIZ.getConversationId(), 4);
            callback.invoke(Boolean.TRUE);
            return;
        }
        C1748600vUl.LJFF(C1748600vUl.LIZ, "尝试预加载邀请数据", dataContext.LIZ.getConversationId(), 4);
        C1501120p3b c1501120p3bLIZIZ = LIZIZ(dataContext);
        if (c1501120p3bLIZIZ.LIZ == 0) {
            callback.invoke(Boolean.TRUE);
            return;
        }
        LruCache<Long, C1501120p3b> lruCache = LIZ;
        if (Intrinsics.areEqual(lruCache.get(Long.valueOf(conversationShortId)), c1501120p3bLIZIZ) && !z) {
            callback.invoke(Boolean.TRUE);
            return;
        }
        lruCache.put(Long.valueOf(conversationShortId), c1501120p3bLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUpdatePetInviteCache reason: ");
        sb.append(c1501120p3bLIZIZ.LIZ);
        LIZ(dataContext, c1501120p3bLIZIZ, StringBuilderCache.release(sb), callback);
    }

    public static void LIZ(C970260bFN c970260bFN, C1501120p3b c1501120p3b, String str, Function1 function1) {
        C1748590vUk c1748590vUk = new C1748590vUk();
        c1748590vUk.LIZ = "invite";
        c1748590vUk.LIZJ = System.currentTimeMillis();
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invite newWaterLine");
        sb.append(c1501120p3b.LIZJ);
        sb.append(" source");
        sb.append(str);
        C1748600vUl.LJFF(c1748600vUl, C1748100vTx.LIZ(StringBuilderCache.release(sb), "dara_fetch", String.valueOf(c970260bFN.LIZ.getConversationShortId()), null, "PetInviteCache.kt", "fetchServerDataStart", "开始拉取服务端数据", 18), null, 6);
        PetElfAPi.LIZ.getClass();
        PetElfAPi.Companion.LIZIZ.getValue().getInviteCardInfo(c970260bFN.LIZ.getConversationShortId()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS27S1400000_34(c1748590vUk, (C1748590vUk) c970260bFN, (C970260bFN) str, (String) c1501120p3b, (C1501120p3b) function1, (Function1<? super Boolean, Unit>) 9), 23), new AConsumerS118S0100000_31((Function1) new ALambdaS26S1400000_31(c970260bFN, (C970260bFN) c1748590vUk, (C1748590vUk) str, (String) function1, (Function1<? super Boolean, Unit>) c1501120p3b, (C1501120p3b) 4), 23));
    }

    public static void LJFF(C970260bFN c970260bFN, C1748590vUk c1748590vUk, String str, JsonObject jsonObject, Throwable th) {
        JsonElement jsonElement;
        if (th != null) {
            c1748590vUk.LJIIIIZZ = -10087;
            c1748590vUk.LJIIIZ = th.getMessage();
        }
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invite fetch fail logId");
        if (jsonObject != null) {
            jsonElement = jsonObject.get("log_pb");
        } else {
            jsonElement = null;
        }
        sb.append(jsonElement);
        C1748600vUl.LJFF(c1748600vUl, C1748100vTx.LIZ(StringBuilderCache.release(sb), "dara_fetch", String.valueOf(c970260bFN.LIZ.getConversationShortId()), null, "PetElfContinueChatUtil.kt", "fetchServerDataComplete", "拉取数据完成", 18), null, 6);
        c1748590vUk.LIZIZ = 0;
        c1748590vUk.LIZLLL = System.currentTimeMillis();
        Task.callInBackground(new ACallableS30S1200000_34(c1748590vUk, c970260bFN, str, 9));
    }
}
