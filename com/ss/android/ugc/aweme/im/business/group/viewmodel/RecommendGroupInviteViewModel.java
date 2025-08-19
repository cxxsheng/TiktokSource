package com.ss.android.ugc.aweme.im.business.group.viewmodel;

import X.C0MTR;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1GP6;
import X.C1GP7;
import X.C20433414qf;
import X.C398500Fd7;
import X.InterfaceC1716320ueh;
import Y.ACallableS395S0100000_8;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.interestgroup.view.LoadingPopWindow;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS41S1300000_8;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class RecommendGroupInviteViewModel extends ViewModel implements InterfaceC1716320ueh {
    public static final /* synthetic */ int e = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(540));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(596));
    public C0MTR c;
    public SessionInfo d;

    @Override // X.InterfaceC1716320ueh
    public final void HT(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    public final MutableLiveData<Integer> Zk1() {
        return (MutableLiveData) this.a.getValue();
    }

    public final Map<String, Boolean> bl1() {
        return (Map) this.b.getValue();
    }

    public final void el1() {
        Zk1().setValue(2);
        C1GP6.LIZ(new C1GP7() { // from class: X.0FdA
            @Override // X.C1GP7
            public final void LIZLLL() {
            }

            @Override // X.C1GP7
            public final void LJ() {
            }

            @Override // X.C1GP7
            public final void onFail() {
            }

            @Override // X.C1GP7
            public final boolean show() {
                return true;
            }

            @Override // X.C1GP7
            public final TimeUnit LIZJ() {
                return TimeUnit.HOURS;
            }

            @Override // X.C1GP7
            public final Long LIZ() {
                return 24L;
            }

            @Override // X.C1GP7
            public final Long LIZIZ() {
                return Long.MAX_VALUE;
            }

            @Override // X.C1GP7
            public final String getKey() {
                String conversationId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RECOMMEND_INVITE_FREQUENCY_KEY_");
                SessionInfo sessionInfo = this.LIZ.d;
                if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                    conversationId = "";
                }
                sb.append(conversationId);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1GP7
            public final void LJFF(C1GPA storageModel) {
                Intrinsics.checkNotNullParameter(storageModel, "storageModel");
            }
        });
    }

    public final boolean Yk1() {
        String conversationId;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.d;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null || !ConversationExtKt.LLILZIL(conversationLJII) || !ConversationExtKt.LLILL(conversationLJII) || conversationLJII.getMemberCount() > 1) {
            return false;
        }
        return true;
    }

    public final List<String> al1() {
        Object key;
        Set<Map.Entry<String, Boolean>> setEntrySet = bl1().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((Boolean) entry.getValue()).booleanValue() && (key = entry.getKey()) != null) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public final int jl1() {
        Map<String, Boolean> mapBl1 = bl1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Boolean> entry : mapBl1.entrySet()) {
            if (entry.getValue().booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.size();
    }

    public static void cl1(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            Lazy<WeakHashMap<Activity, LoadingPopWindow>> lazy = LoadingPopWindow.c;
            C398500Fd7.LIZ(fragmentActivity);
        }
    }

    @Override // X.InterfaceC1716320ueh
    public final Map<String, String> da0(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("a:s_recommend_group_inivite_card_un_read", ProfileManager.VERSION);
        return linkedHashMap;
    }

    public final boolean gl1(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!bl1().containsKey(uid)) {
            bl1().put(uid, Boolean.TRUE);
        }
        return Intrinsics.areEqual(bl1().get(uid), Boolean.TRUE);
    }

    public final boolean il1(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        bl1().put(uid, Boolean.valueOf(!Intrinsics.areEqual(bl1().get(uid), Boolean.TRUE)));
        Integer value = Zk1().getValue();
        if (value == null || value.intValue() != 2) {
            Map<String, Boolean> mapBl1 = bl1();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Boolean> entry : mapBl1.entrySet()) {
                if (entry.getValue().booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                Zk1().setValue(3);
            } else {
                Zk1().setValue(1);
            }
        }
        return Intrinsics.areEqual(bl1().get(uid), Boolean.TRUE);
    }

    public final void hl1(int i, Integer num) {
        int iCoerceAtLeast;
        String conversationId;
        if (num != null) {
            iCoerceAtLeast = num.intValue();
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, jl1() - i);
        }
        String str = C1848800y6N.LIZ;
        SessionInfo sessionInfo = this.d;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        C1848800y6N.LIZ(iCoerceAtLeast, conversationId, ProfileManager.VERSION, "recommend_group_member", i, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dl1(Context context, SessionInfo sessionInfo) {
        C0MTR c0mtr;
        RecommendGroupInviteCardContent recommendGroupInviteCardContent;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers;
        FragmentActivity fragmentActivity;
        String userId;
        Long longOrNull;
        if (sessionInfo != null && context != null && (c0mtr = this.c) != null && (recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) c0mtr.LIZIZ) != null && (recommendUsers = recommendGroupInviteCardContent.getRecommendUsers()) != null) {
            String conversationId = sessionInfo.getConversationId();
            ArrayList arrayList = new ArrayList();
            for (RecommendGroupInviteCardContent.MentionUser mentionUser : recommendUsers) {
                if (Intrinsics.areEqual(bl1().get(mentionUser.getUserId()), Boolean.TRUE) && (userId = mentionUser.getUserId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userId)) != null) {
                    arrayList.add(longOrNull);
                }
            }
            if (arrayList.isEmpty()) {
                C1745020vOz.LJII(context, R.string.__res_0x7f114340, 0, 12);
                return;
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                Lazy<WeakHashMap<Activity, LoadingPopWindow>> lazy = LoadingPopWindow.c;
                C398500Fd7.LIZIZ(fragmentActivity);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : recommendUsers) {
                if (Intrinsics.areEqual(bl1().get(((RecommendGroupInviteCardContent.MentionUser) obj).getUserId()), Boolean.TRUE)) {
                    arrayList2.add(obj);
                }
            }
            final ALambdaS41S1300000_8 aLambdaS41S1300000_8 = new ALambdaS41S1300000_8((List) arrayList, (List<Long>) conversationId, (String) this, (RecommendGroupInviteViewModel) context, (Context) 1);
            ImTask.callInBackground("RecommendGroupInviteViewModel_fetchUsers", new ACallableS395S0100000_8(arrayList2, 1)).continueWith(new Continuation() { // from class: X.02e1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Function1<List<? extends IMUser>, Unit> function1 = aLambdaS41S1300000_8;
                    Object result = task.getResult();
                    if (result == null) {
                        result = CollectionsKt__CollectionsKt.emptyList();
                    }
                    function1.invoke(result);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR, null);
        }
    }

    public static void kl1(Context context, String str, Function1 function1) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(str);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11433b, new ALambdaS938S0100000_1(function1, (Function1<? super Integer, Unit>) 17));
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new ALambdaS938S0100000_1(function1, (Function1<? super Integer, Unit>) 18));
        duxAlertDialogBuilder.show();
    }

    public final boolean fl1(int i, int i2, Context context, List unfriends) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unfriends, "unfriends");
        String conversationId = null;
        if (i2 == 0) {
            hl1(unfriends.size(), null);
        } else {
            hl1(unfriends.size(), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(0, (jl1() - i2) - unfriends.size())));
        }
        el1();
        SessionInfo sessionInfo = this.d;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        }
        if (conversationId != null && conversationId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !unfriends.isEmpty()) {
            C1838840xqJ.LIZIZ.join().LJIIIZ(conversationId, unfriends, false, 0, null, null);
            C1745020vOz.LJII(context, i, 0, 12);
            return true;
        }
        C1745020vOz.LJII(context, i, 0, 12);
        return false;
    }
}
