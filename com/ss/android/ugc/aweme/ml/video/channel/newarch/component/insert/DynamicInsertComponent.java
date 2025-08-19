package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import X.C0ME2;
import X.C0ME3;
import X.C13I1;
import X.C14IB;
import X.C14IC;
import X.C14IF;
import X.C19914812pD;
import X.C1B63;
import X.C1B8J;
import X.C547260LRp;
import Y.AObserverS249S0100000_19;
import Y.ASListenerS28S0100000_40;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.LocalInsertFailReason;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.IResumeForceInsertInterceptSource;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.IResumeForceInsertInterceptor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class DynamicInsertComponent extends C1B8J implements C14IF {
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    @Override // X.C1B8J
    public final void LJIJ() {
    }

    @Override // X.C14IF
    public final void LJ() {
        LJJIJL(DynamicInsertTriggerTiming.NEW_DATA_INSERT);
    }

    @Override // X.C1B8J
    public final void onResume() {
        LJJIJL(DynamicInsertTriggerTiming.PAGE_RESUME);
    }

    @Override // X.C1B8J
    public final void LJIL() {
        Intrinsics.checkNotNullParameter(this, "listener");
        ((ArrayList) C14IB.LIZIZ).remove(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ() {
        /*
            Method dump skipped, instructions count: 982
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent.LJJIJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIJZLJL(java.lang.String r2) {
        /*
            if (r2 == 0) goto L2e
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            if (r0 != 0) goto L2e
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType, X.14ID> r0 = X.C14IB.LIZ
            java.util.Set r1 = r0.keySet()
            java.lang.String r0 = "<get-keys>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r2 = r1.iterator()
        L17:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r2.next()
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType, X.14ID> r0 = X.C14IB.LIZ
            java.lang.Object r0 = r0.remove(r1)
            X.14ID r0 = (X.C14ID) r0
            boolean r0 = r0 instanceof X.C14IC
            if (r0 == 0) goto L17
            goto L17
        L2e:
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType, X.14ID> r0 = X.C14IB.LIZ
            r0.clear()
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent.LJJIIJZLJL(java.lang.String):void");
    }

    public final void LJJIJIIJI(Function0<Unit> function0) {
        RecyclerView recyclerView;
        if (!LJIILIIL().getFragment().isResumed()) {
            return;
        }
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null && recyclerView.getScrollState() == 0) {
            function0.invoke();
        } else {
            this.e = true;
        }
    }

    public static Pair LJJIIZI(RecyclerView recyclerView) {
        int iFindFirstCompletelyVisibleItemPosition;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int iFindLastCompletelyVisibleItemPosition = 0;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindFirstCompletelyVisibleItemPositions = staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstCompletelyVisibleItemPositions, "findFirstCompletelyVisibleItemPositions(...)");
            ArrayList arrayList = new ArrayList();
            for (int i : iArrFindFirstCompletelyVisibleItemPositions) {
                if (i != -1) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            Integer num = (Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) arrayList);
            if (num != null) {
                iFindFirstCompletelyVisibleItemPosition = num.intValue();
            } else {
                iFindFirstCompletelyVisibleItemPosition = 0;
            }
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastCompletelyVisibleItemPositions, "findLastCompletelyVisibleItemPositions(...)");
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastCompletelyVisibleItemPositions);
            if (numMaxOrNull != null) {
                iFindLastCompletelyVisibleItemPosition = numMaxOrNull.intValue();
            }
        } else if (layoutManager instanceof GridLayoutManager) {
            LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
            iFindFirstCompletelyVisibleItemPosition = linearLayoutManager3.findFirstCompletelyVisibleItemPosition();
            iFindLastCompletelyVisibleItemPosition = linearLayoutManager3.findLastCompletelyVisibleItemPosition();
        } else {
            boolean z = layoutManager instanceof LinearLayoutManager;
            if (z && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                iFindFirstCompletelyVisibleItemPosition = linearLayoutManager2.findFirstCompletelyVisibleItemPosition();
            } else {
                iFindFirstCompletelyVisibleItemPosition = 0;
            }
            if (z && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            }
        }
        return new Pair(Integer.valueOf(iFindFirstCompletelyVisibleItemPosition), Integer.valueOf(iFindLastCompletelyVisibleItemPosition));
    }

    public final void LJJIJL(DynamicInsertTriggerTiming dynamicInsertTriggerTiming) {
        RecyclerView recyclerView;
        if (!(!C14IB.LIZ.isEmpty())) {
            return;
        }
        switch (C19914812pD.LIZ[dynamicInsertTriggerTiming.ordinal()]) {
            case 1:
                C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
                if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.14IA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DynamicInsertComponent dynamicInsertComponent = this.a;
                            if (dynamicInsertComponent.g) {
                                C21331418Td.LIZIZ("interceptByQuestionnaire");
                                DynamicInsertComponent.LJJIIJZLJL(LocalInsertFailReason.QUESTIONNAIRE_CONFLICT.getReason());
                                return;
                            }
                            if (!dynamicInsertComponent.d) {
                                C21331418Td.LIZIZ("waitFor first refresh finish");
                                return;
                            }
                            Set services = ServiceManager.get().getServices(IResumeForceInsertInterceptor.class);
                            Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
                            Iterator it = CollectionsKt___CollectionsKt.toList(services).iterator();
                            boolean z = false;
                            while (it.hasNext()) {
                                Pair<Boolean, IResumeForceInsertInterceptSource> pairLJI = ((IResumeForceInsertInterceptor) it.next()).LJI();
                                if (pairLJI.getFirst().booleanValue()) {
                                    int i = C19914812pD.LIZIZ[pairLJI.getSecond().ordinal()];
                                    if (i != 1) {
                                        if (i == 2) {
                                            C21331418Td.LIZIZ("questionnaire conflict");
                                            DynamicInsertComponent.LJJIIJZLJL(LocalInsertFailReason.QUESTIONNAIRE_CONFLICT.getReason());
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        C21331418Td.LIZIZ("waitForRefreshFinish = true will refresh = true");
                                        dynamicInsertComponent.f = true;
                                    }
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            if (dynamicInsertComponent.LJIILIIL().y31().LJI) {
                                dynamicInsertComponent.f = true;
                            } else if (dynamicInsertComponent.LJIILIIL().getDataContext().isEmpty()) {
                                dynamicInsertComponent.c = true;
                            } else {
                                dynamicInsertComponent.LJJIJIIJI(new ALambdaS871S0100000_40(dynamicInsertComponent, 194));
                            }
                        }
                    });
                    return;
                }
                return;
            case 2:
                LJJIJIIJI(new ALambdaS871S0100000_40(this, 196));
                return;
            case 3:
                if (this.e) {
                    LJJIJIIJI(new ALambdaS871S0100000_40(this, 195));
                    this.e = false;
                    return;
                }
                return;
            case 4:
                LJJIJIIJI(new ALambdaS871S0100000_40(this, 191));
                return;
            case 5:
                if (this.f) {
                    LJJIJIIJI(new ALambdaS871S0100000_40(this, 193));
                    this.f = false;
                    return;
                }
                return;
            case 6:
                if (this.c) {
                    LJJIJIIJI(new ALambdaS871S0100000_40(this, 192));
                    this.c = false;
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(view, "view");
        C13I1.LIZ(LJIILIIL().getFragment()).b.observe(LJIILIIL().getFragment(), new AObserverS249S0100000_19(this, 40));
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView2 = c1b63.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS28S0100000_40(this, 6));
        }
        C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
        if (c1b632 != null && (recyclerView = c1b632.getRecyclerView()) != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.14Dl
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean z) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e.getAction() == 0) {
                        this.a.b = true;
                    } else if (e.getAction() == 1 || e.getAction() == 3) {
                        this.a.b = false;
                        return false;
                    }
                    return false;
                }
            });
        }
        ((ArrayList) C14IB.LIZIZ).add(this);
        LJIILIIL().y31().LJIIIZ(new ALambdaS924S0100000_40(this, 188));
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C547260LRp.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 187));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C0ME2.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 189));
    }

    public static void LJJIJIIJIL(C14IC c14ic, String str, Integer num, Integer num2, String str2) {
        String strJoinToString$default;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        List<Aweme> list = c14ic.LIZJ;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (DynamicInsertComponent$mobLocalForceInsertResult$1$1) new Function1<Aweme, CharSequence>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent$mobLocalForceInsertResult$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Aweme aweme) {
                    Aweme it = aweme;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return String.valueOf(it.getAid());
                }
            }, 30, null);
        } else {
            strJoinToString$default = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", strJoinToString$default);
        eventMapBuilderNewBuilder.appendParam("insert_biz_type", c14ic.LIZ.getType());
        eventMapBuilderNewBuilder.appendParam("stage", str);
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("expect_position", num.intValue());
            eventMapBuilderNewBuilder.appendParam("actual_position", num2);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("fail_reason", str2);
        }
        eventMapBuilderNewBuilder.appendParam(c14ic.LIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_local_force_insert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent", "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent", "mobLocalForceInsertResult", "(Lcom/ss/android/ugc/aweme/ml/video/channel/newarch/component/insert/LocalInsertModel;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
