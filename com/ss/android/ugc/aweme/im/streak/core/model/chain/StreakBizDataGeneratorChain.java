package com.ss.android.ugc.aweme.im.streak.core.model.chain;

import X.C15N7;
import X.C15NA;
import Y.AComparatorS72S0000000_19;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.streak.constant.StreakDataSource;
import com.ss.android.ugc.aweme.im.streak.core.model.chain.StreakBizDataGeneratorChain;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes38.dex */
public final class StreakBizDataGeneratorChain {
    public final ConcurrentHashSet<C15N7> LIZ = new ConcurrentHashSet<>();
    public final ImThreadPoolExecutor LIZIZ = ImThreadManager.LJI();

    public final void LIZIZ(final String conversationId, final C15NA callback, final boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.submit(new Runnable() { // from class: X.15N9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final List<? extends C15N7> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.a.LIZ, new AComparatorS72S0000000_19(48));
                int size = listSortedWith.size() - 1;
                int i = 0;
                while (i < size) {
                    C15N7 c15n7 = listSortedWith.get(i);
                    i++;
                    c15n7.LIZIZ(listSortedWith.get(i));
                }
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sortedSources sortedSources==");
                sb.append(listSortedWith);
                C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), conversationId, 4);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                if (conversationLJII == null) {
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    final String str = conversationId;
                    final StreakBizDataGeneratorChain streakBizDataGeneratorChain = this.a;
                    final C15NA c15na = callback;
                    final boolean z2 = z;
                    c20433414qfLIZ.LJIIIZ(str, true, new IRequestListener<Conversation>() { // from class: X.15N8
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            C1748600vUl.LJFF(C1748600vUl.LIZ, "generate getConversationAsync onFailure", str, 4);
                            StreakBizDataGeneratorChain streakBizDataGeneratorChain2 = streakBizDataGeneratorChain;
                            C15NA c15na2 = c15na;
                            C15N6 c15n6 = new C15N6((C15NB) null, 0L, 0L, (StreakDataSource) null, 31);
                            boolean z3 = z2;
                            streakBizDataGeneratorChain2.getClass();
                            if (!z3) {
                                c15na2.LIZ(c15n6);
                            } else {
                                ThreadExtensionKt.LIZ(new ALambdaS567S0200000_42(c15na2, c15n6, 29));
                            }
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            Conversation conversation2 = conversation;
                            if (conversation2 == null) {
                                C1748600vUl.LJFF(C1748600vUl.LIZ, "generate getConversationAsync onSuccess but is null", str, 4);
                                StreakBizDataGeneratorChain streakBizDataGeneratorChain2 = streakBizDataGeneratorChain;
                                C15NA c15na2 = c15na;
                                C15N6 c15n6 = new C15N6((C15NB) null, 0L, 0L, (StreakDataSource) null, 31);
                                boolean z3 = z2;
                                streakBizDataGeneratorChain2.getClass();
                                if (!z3) {
                                    c15na2.LIZ(c15n6);
                                    return;
                                } else {
                                    ThreadExtensionKt.LIZ(new ALambdaS567S0200000_42(c15na2, c15n6, 29));
                                    return;
                                }
                            }
                            streakBizDataGeneratorChain.LIZ(listSortedWith, conversation2, c15na, z2);
                        }
                    });
                    return;
                }
                this.a.LIZ(listSortedWith, conversationLJII, callback, z);
            }
        });
    }

    public final void LIZ(List<? extends C15N7> list, Conversation conversation, C15NA c15na, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ExecutorsKt.from((ExecutorService) this.LIZIZ).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))), null, null, new StreakBizDataGeneratorChain$coroutineLaunch$1(new StreakBizDataGeneratorChain$buildDataAndCallback$1(list, conversation, this, c15na, z, null), null), 3, null);
    }
}
