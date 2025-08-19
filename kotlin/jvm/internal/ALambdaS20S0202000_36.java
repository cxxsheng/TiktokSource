package kotlin.jvm.internal;

import X.C0FEA;
import X.C0FTY;
import X.C0FX1;
import X.C1243704n2;
import X.C1754270vdu;
import X.C1842930xwu;
import X.C503710JiQ;
import X.C555440Ljf;
import X.C783600Uhn;
import X.InterfaceC1857730yKm;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.EnterpriseRecommendEmptySetting;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ALambdaS20S0202000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0202000_36 aLambdaS20S0202000_36) {
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.TAB_BIND_HOLDER, new ALambdaS20S0202000_36((RipsSessionListAdapter) aLambdaS20S0202000_36.l1, (RecyclerView.ViewHolder) aLambdaS20S0202000_36.l0, aLambdaS20S0202000_36.i2, aLambdaS20S0202000_36.i3, 0), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S0202000_36 aLambdaS20S0202000_36) {
        ((C1842930xwu) aLambdaS20S0202000_36.l1).LLZ(aLambdaS20S0202000_36.i3, aLambdaS20S0202000_36.i2, (View) aLambdaS20S0202000_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S0202000_36 aLambdaS20S0202000_36) {
        Function3<Integer, Integer, View, Unit> function3LLLZLZ = ((SearchShareListAdapter) aLambdaS20S0202000_36.l1).LLLZLZ();
        if (function3LLLZLZ != null) {
            int i = aLambdaS20S0202000_36.i3;
            int i2 = aLambdaS20S0202000_36.i2;
            function3LLLZLZ.invoke(Integer.valueOf(i), Integer.valueOf(i2), (View) aLambdaS20S0202000_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0202000_36 aLambdaS20S0202000_36) {
        C0FTY c0fty;
        C503710JiQ c503710JiQ;
        C0FTY c0fty2;
        String nickname;
        UrlModel avatarThumb;
        User user;
        User user2;
        String recommendReason;
        User user3;
        BaseSessionViewHolder baseSessionViewHolder;
        final RipsSessionListAdapter ripsSessionListAdapter = (RipsSessionListAdapter) aLambdaS20S0202000_36.l1;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS20S0202000_36.l0;
        final int i = aLambdaS20S0202000_36.i2;
        int i2 = aLambdaS20S0202000_36.i3;
        ripsSessionListAdapter.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zAreEqual = false;
        Integer numValueOf = null;
        switch (i2) {
            case 10105:
                List<T> mItems = ripsSessionListAdapter.mItems;
                Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(mItems, i);
                if (orNull instanceof C0FTY) {
                    c0fty2 = (C0FTY) orNull;
                } else {
                    c0fty2 = null;
                }
                if (viewHolder instanceof C0FX1) {
                    C0FX1 c0fx1 = (C0FX1) viewHolder;
                    c0fx1.d = c0fty2;
                    DuxTextView duxTextView = c0fx1.b;
                    String str = "";
                    if (c0fty2 == null || (user3 = c0fty2.LIZIZ) == null || (nickname = user3.getNickname()) == null) {
                        nickname = "";
                    }
                    duxTextView.setText(nickname);
                    DuxTextView duxTextView2 = c0fx1.c;
                    if (c0fty2 != null && (user2 = c0fty2.LIZIZ) != null && (recommendReason = user2.getRecommendReason()) != null) {
                        str = recommendReason;
                    }
                    duxTextView2.setText(str);
                    C555440Ljf c555440Ljf = new C555440Ljf(c0fx1.a);
                    c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(c0fx1.itemView.getContext(), R.drawable.__res_0x7f082894);
                    c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(c0fx1.itemView.getContext(), R.drawable.__res_0x7f082894);
                    c555440Ljf.LIZ("cause_RecommendDataViewHolder");
                    c555440Ljf.LIZ.LJJI = true;
                    if (c0fty2 != null && (user = c0fty2.LIZIZ) != null) {
                        avatarThumb = user.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                    c555440Ljf.LIZ.setUrlModel(avatarThumb);
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    break;
                }
                break;
            case 10106:
                List<T> mItems2 = ripsSessionListAdapter.mItems;
                Intrinsics.checkNotNullExpressionValue(mItems2, "mItems");
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(mItems2, i);
                if (orNull2 instanceof C503710JiQ) {
                    c503710JiQ = (C503710JiQ) orNull2;
                } else {
                    c503710JiQ = null;
                }
                if (viewHolder instanceof C1243704n2) {
                    C1243704n2 c1243704n2 = (C1243704n2) viewHolder;
                    if (c503710JiQ != null) {
                        c1243704n2.getClass();
                        zAreEqual = Intrinsics.areEqual(c503710JiQ.LIZ, Boolean.TRUE);
                    }
                    c1243704n2.h2(zAreEqual);
                    break;
                }
                break;
            case 10107:
                List<T> mItems3 = ripsSessionListAdapter.mItems;
                Intrinsics.checkNotNullExpressionValue(mItems3, "mItems");
                Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(mItems3, i);
                if (orNull3 instanceof C0FTY) {
                    c0fty = (C0FTY) orNull3;
                } else {
                    c0fty = null;
                }
                if (viewHolder instanceof C783600Uhn) {
                    C783600Uhn c783600Uhn = (C783600Uhn) viewHolder;
                    c783600Uhn.getClass();
                    if (c0fty != null) {
                        Integer num = c0fty.LIZ;
                        if (num != null && num.intValue() == 3) {
                            c783600Uhn.a.setText(C0FEA.LIZ(R.string.__res_0x7f114263));
                            c783600Uhn.b.setText(C0FEA.LIZ(R.string.__res_0x7f114264));
                            break;
                        } else {
                            Integer num2 = c0fty.LIZ;
                            if (num2 != null && num2.intValue() == 4) {
                                c783600Uhn.a.setText(C0FEA.LIZ(R.string.__res_0x7f113ee6));
                                c783600Uhn.b.setText((String) EnterpriseRecommendEmptySetting.LIZ.getValue());
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if ((viewHolder instanceof BaseSessionViewHolder) && (baseSessionViewHolder = (BaseSessionViewHolder) viewHolder) != null) {
                    Object obj = ripsSessionListAdapter.mItems.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.rips.CommonSessionItemState");
                    baseSessionViewHolder.h2((InterfaceC1857730yKm) obj, i);
                    break;
                }
                break;
        }
        IMLog.LIZIZ("ImLog_Perf", "yyyyyyyyyyyyy_ bind type=" + i2 + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " post = " + i + '}');
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        SessionListLogicApi sessionListLogicApiLLLLZLLIL = ripsSessionListAdapter.LLLLZLLIL();
        if (sessionListLogicApiLLLLZLLIL != null) {
            numValueOf = Integer.valueOf(sessionListLogicApiLLLLZLLIL.getTag());
        }
        if (MessageListPerfMonitor.LJFF(numValueOf)) {
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            MessageListPerfMonitor.LJII(viewHolder.hashCode(), i2, (int) (jCurrentTimeMillis2 - jCurrentTimeMillis), i);
            ripsSessionListAdapter.K.post(new Runnable() { // from class: X.0yQ8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Integer numValueOf2;
                    int i3;
                    Integer numValueOf3;
                    Integer numValueOf4;
                    MessageListPerfMonitor messageListPerfMonitor2 = MessageListPerfMonitor.LIZ;
                    SessionListLogicApi sessionListLogicApiLLLLZLLIL2 = ripsSessionListAdapter.LLLLZLLIL();
                    RecyclerView recyclerView = null;
                    if (sessionListLogicApiLLLLZLLIL2 != null) {
                        numValueOf2 = Integer.valueOf(sessionListLogicApiLLLLZLLIL2.getTag());
                    } else {
                        numValueOf2 = null;
                    }
                    if (MessageListPerfMonitor.LJFF(numValueOf2)) {
                        RecyclerView recyclerView2 = ripsSessionListAdapter.E;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView2 = null;
                        }
                        if (recyclerView2.getLayoutManager() instanceof LinearLayoutManager) {
                            RecyclerView recyclerView3 = ripsSessionListAdapter.E;
                            if (recyclerView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                                recyclerView3 = null;
                            }
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView3.getLayoutManager();
                            if (ripsSessionListAdapter.mShowFooter) {
                                i3 = i + 1;
                            } else {
                                i3 = i;
                            }
                            if (linearLayoutManager != null && (numValueOf3 = Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition())) != null && numValueOf3.intValue() == i3) {
                                C1857940yL7 c1857940yL7 = C1857940yL7.LJ;
                                int initialPrefetchItemCount = i + linearLayoutManager.getInitialPrefetchItemCount();
                                c1857940yL7.getClass();
                                C1857940yL7.LJFF = initialPrefetchItemCount;
                                int itemCount = ripsSessionListAdapter.getItemCount();
                                long j = jCurrentTimeMillis2;
                                int i4 = i;
                                SessionListLogicApi sessionListLogicApiLLLLZLLIL3 = ripsSessionListAdapter.LLLLZLLIL();
                                if (sessionListLogicApiLLLLZLLIL3 != null) {
                                    numValueOf4 = Integer.valueOf(sessionListLogicApiLLLLZLLIL3.getTag());
                                } else {
                                    numValueOf4 = null;
                                }
                                MessageListPerfMonitor.LJ(itemCount, j, i4, numValueOf4, ripsSessionListAdapter.z);
                                RecyclerView recyclerView4 = ripsSessionListAdapter.E;
                                if (recyclerView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                                } else {
                                    recyclerView = recyclerView4;
                                }
                                final RipsSessionListAdapter ripsSessionListAdapter2 = ripsSessionListAdapter;
                                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0yRc
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i5;
                                        Collection collection = ripsSessionListAdapter2.mItems;
                                        Intrinsics.checkNotNullExpressionValue(collection, "access$getMItems$p$s-891359083(...)");
                                        if ((collection instanceof Collection) && collection.isEmpty()) {
                                            i5 = 0;
                                        } else {
                                            Iterator it = collection.iterator();
                                            i5 = 0;
                                            while (it.hasNext()) {
                                                if ((it.next() instanceof C1857660yKf) && (i5 = i5 + 1) < 0) {
                                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                        if (ImMemoryMonitor.LIZJ <= 0) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("memoryBeforeEnterSessionList=");
                                            sb.append(ImMemoryMonitor.LIZJ);
                                            IMLog.i(StringBuilderCache.release(sb));
                                            return;
                                        }
                                        long jCurrentTimeMillis3 = (System.currentTimeMillis() - PlatformAbility.LIZIZ.getBootLog().LIZIZ()) / 1000;
                                        long jLIZIZ = ImMemoryMonitor.LIZIZ();
                                        long j2 = jLIZIZ - ImMemoryMonitor.LIZJ;
                                        ImMemoryMonitor.LIZJ = 0L;
                                        int i6 = ImMemoryMonitor.LIZ + 1;
                                        ImMemoryMonitor.LIZ = i6;
                                        C1866710yZG.LJFF("im_memory_stat", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "enter_session_list"), TuplesKt.to("app_uptime_sec", String.valueOf(jCurrentTimeMillis3)), TuplesKt.to("used_memory", String.valueOf(jLIZIZ)), TuplesKt.to("delta_memory", String.valueOf(j2)), TuplesKt.to("count", String.valueOf(i6)), TuplesKt.to("conv_count", String.valueOf(i5))));
                                    }
                                });
                            }
                        }
                    }
                }
            });
        }
        if (ripsSessionListAdapter.N) {
            ripsSessionListAdapter.K.post(new Runnable() { // from class: X.0yQ9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i3;
                    RipsSessionListAdapter ripsSessionListAdapter2 = ripsSessionListAdapter;
                    if (ripsSessionListAdapter2.N) {
                        RecyclerView recyclerView = ripsSessionListAdapter2.E;
                        RecyclerView recyclerView2 = null;
                        if (recyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView = null;
                        }
                        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                            RecyclerView recyclerView3 = ripsSessionListAdapter.E;
                            if (recyclerView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            } else {
                                recyclerView2 = recyclerView3;
                            }
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
                            if (ripsSessionListAdapter.mShowFooter) {
                                i3 = i + 1;
                            } else {
                                i3 = i;
                            }
                            if (linearLayoutManager != null && linearLayoutManager.findLastVisibleItemPosition() == i3) {
                                SessionListLogicApi sessionListLogicApiLLLLZLLIL2 = ripsSessionListAdapter.LLLLZLLIL();
                                if (sessionListLogicApiLLLLZLLIL2 != null) {
                                    sessionListLogicApiLLLLZLLIL2.onFirstFrameComplete();
                                }
                                ripsSessionListAdapter.N = false;
                            }
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0202000_36(RipsSessionListAdapter ripsSessionListAdapter, RecyclerView.ViewHolder viewHolder, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = ripsSessionListAdapter;
        this.l0 = viewHolder;
        this.i2 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0202000_36(SearchShareListAdapter searchShareListAdapter, int i, int i2, View view, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = searchShareListAdapter;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0202000_36(C1842930xwu c1842930xwu, int i, int i2, View view, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = c1842930xwu;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = view;
    }
}
