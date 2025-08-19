package kotlin.jvm.internal;

import X.C0FQE;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C559690LqW;
import X.C559700LqX;
import X.C559770Lqe;
import X.C580570Mj6;
import X.C817760Vvn;
import android.content.Context;
import androidx.core.util.Pair;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgDefaultTextConfigExperiment;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeReferenceSupportBlackExperiment;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeSupportWhiteMsgConfigExperiment;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes6.dex */
public class AFLambdaS475S0000000_13 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(11);
    public final int $t;

    public static AFLambdaS475S0000000_13 get$arr$(int i) {
        AFLambdaS475S0000000_13 aFLambdaS475S0000000_13 = (AFLambdaS475S0000000_13) arr$.get(i);
        if (aFLambdaS475S0000000_13 != null) {
            return aFLambdaS475S0000000_13;
        }
        arr$.compareAndSet(i, null, new AFLambdaS475S0000000_13(i));
        return (AFLambdaS475S0000000_13) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS475S0000000_13(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((SessionInfo) obj3, "<unused var>");
        return C817760Vvn.LJFF(R.string.__res_0x7f1149f7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((SessionInfo) obj3, "<unused var>");
        return C817760Vvn.LJFF(R.string.__res_0x7f1149f8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        LinkedHashSet userSet = (LinkedHashSet) obj2;
        List useKey = (List) obj3;
        Intrinsics.checkNotNullParameter(userSet, "userSet");
        Intrinsics.checkNotNullParameter(useKey, "useKey");
        return new C559770Lqe((Conversation) obj, userSet, useKey);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        IMContact it = (IMContact) obj;
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual((Boolean) obj2, Boolean.TRUE)) {
            Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            Intrinsics.checkNotNull(applicationContext);
            String strLJIJI = iLegacyServiceLJFF.LJIJI(applicationContext, it, str, null);
            if (strLJIJI != null) {
                return strLJIJI;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        IMContact it = (IMContact) obj;
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual((Boolean) obj2, Boolean.TRUE)) {
            Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            Intrinsics.checkNotNull(applicationContext);
            String strLJIJI = iLegacyServiceLJFF.LJIJI(applicationContext, it, str, null);
            if (strLJIJI != null) {
                return strLJIJI;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        IMContact it = (IMContact) obj;
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual((Boolean) obj2, Boolean.TRUE)) {
            Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            Intrinsics.checkNotNull(applicationContext);
            String strLJIJI = iLegacyServiceLJFF.LJIJI(applicationContext, it, str, null);
            if (strLJIJI != null) {
                return strLJIJI;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        List<Integer> list;
        List<Integer> list2;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter((RefMsgHint) obj, "<unused var>");
        C580570Mj6 c580570Mj6 = ShareMergeSupportWhiteMsgConfigExperiment.LIZ;
        boolean z = false;
        if ((!ShareMergeReferenceSupportBlackExperiment.LIZJ || (list2 = ((C580570Mj6) ShareMergeSupportWhiteMsgConfigExperiment.LIZIZ.getValue()).LIZ().get(String.valueOf(iIntValue))) == null || !list2.contains(Integer.valueOf(iIntValue2))) && (list = ((C580570Mj6) ShareMergeSupportWhiteMsgConfigExperiment.LIZIZ.getValue()).LIZJ().get(String.valueOf(iIntValue))) != null && (list.isEmpty() || list.contains(Integer.valueOf(iIntValue2)))) {
            z = true;
        }
        return TuplesKt.to(Boolean.valueOf(!z), ShareMergeMsgDefaultTextConfigExperiment.LIZ(iIntValue, iIntValue2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        String nickname;
        IMUser singleChatFromUser;
        String nickName;
        Context context = (Context) obj;
        List uids = (List) obj2;
        SessionInfo sessionInfo = (SessionInfo) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uids, "uids");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        String str = "";
        if (!CollectionsKt___CollectionsKt.contains(uids, C0FQE.LIZIZ().getUid()) || (nickname = C0FQE.LIZIZ().getNickname()) == null) {
            nickname = "";
        }
        if (CollectionsKt___CollectionsKt.contains(uids, sessionInfo.getSingleChatFromUserId()) && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && (nickName = singleChatFromUser.getNickName()) != null) {
            str = nickName;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str) && IMExtensionsKt.isNonNullOrEmpty(nickname)) {
            String string = context.getString(R.string.__res_0x7f1149fa, nickname, str);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(str) && !IMExtensionsKt.isNonNullOrEmpty(nickname)) {
            String string2 = context.getString(R.string.__res_0x7f1149f7);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nickname);
        sb.append(str);
        String string3 = context.getString(R.string.__res_0x7f1149f9, StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS475S0000000_13 aFLambdaS475S0000000_13, Object obj, Object obj2, Object obj3) {
        String conversationId;
        long jLJJLIIIIJ;
        Conversation conversation = (Conversation) obj;
        LinkedHashSet userSet = (LinkedHashSet) obj2;
        List useKey = (List) obj3;
        Intrinsics.checkNotNullParameter(userSet, "userSet");
        Intrinsics.checkNotNullParameter(useKey, "useKey");
        C559690LqW c559690LqW = new C559690LqW();
        ConversationCoreInfo coreInfo = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        c559690LqW.LIZJ = conversationId;
        if (conversation != null) {
            coreInfo = conversation.getCoreInfo();
        }
        c559690LqW.LIZLLL = coreInfo;
        c559690LqW.LJ = conversation;
        if (conversation != null) {
            jLJJLIIIIJ = ConversationExtKt.LJJLIIIIJ(conversation);
        } else {
            jLJJLIIIIJ = 0;
        }
        c559690LqW.LJFF = jLJJLIIIIJ;
        Iterator it = useKey.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                String str = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) next);
                sb.append(' ');
                sb.append(str);
                next = StringBuilderCache.release(sb);
            }
            c559690LqW.LJIIIZ = (String) next;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userSet, 10));
            Iterator it2 = userSet.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                S second = pair.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                int iIntValue = ((Number) second).intValue();
                F first = pair.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                arrayList.add(new C559700LqX(iIntValue, (IMUser) first));
            }
            c559690LqW.LJIIIIZZ = new LinkedHashSet<>(arrayList);
            return c559690LqW;
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }
}
