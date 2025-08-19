package com.ss.android.ugc.aweme.discover.alading.video;

import X.AbstractC873540Y8n;
import X.C0Y11;
import X.C0Y8U;
import X.C0Y8Z;
import X.C21629419e5;
import X.C873440Y8d;
import X.C878160YQh;
import X.C885400Yhb;
import X.InterfaceC872300Y3t;
import X.InterfaceC873500Y8j;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public abstract class SearchMultiVideoAladdinCard extends AbstractC873540Y8n implements InterfaceC873500Y8j {
    public final InterfaceC872300Y3t d;
    public C0Y11 e;
    public List<? extends Aweme> f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public int j;
    public boolean k;

    @Override // X.AbstractC873540Y8n
    public final int LJIILIIL() {
        return 10;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    public void LJIIIIZZ() {
        LJIJ().LJIIIIZZ();
    }

    public void LJIIIZ() {
        LJIJ().LJIIIZ();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        LJIJ().LJJLI();
    }

    public void LJJLIIIJLJLI() {
        LJIJ().LJJLIIIJLJLI();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return LJIJ().a;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LJIJ().releaseMedia();
    }

    public final View LJIILL() {
        View itemView = this.a.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final RecyclerView.LayoutManager LJIILLIIL() {
        return (RecyclerView.LayoutManager) this.h.getValue();
    }

    public RecyclerView LJIIZILJ() {
        return (RecyclerView) this.g.getValue();
    }

    public SearchMultiVideoSubHolder LJIJ() {
        return (SearchMultiVideoSubHolder) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public final boolean LJJZZI() {
        return LJIJ().LJJZZI();
    }

    public final void LJIJI(List<? extends Aweme> list) {
        if (list != null && (!list.isEmpty())) {
            LJIJ().j = list.get(0);
        }
        this.f = list;
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        LinearLayoutManager linearLayoutManager3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (ViewCompat.isAttachedToWindow(this.a.itemView)) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(context);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            }
            if (event.LIZ == 21) {
                Object obj = event.LIZIZ;
                if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                    if (LJIILL() != null) {
                        C878160YQh.LIZ.LIZ(null);
                    }
                    if (TextUtils.equals(C0Y8Z.h, aweme.getAid())) {
                        return;
                    }
                    List<? extends Aweme> list = this.f;
                    Intrinsics.checkNotNull(list);
                    Iterator<? extends Aweme> it = list.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (LJIILJJIL(it.next(), aweme)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    C0Y8U c0y8u = LJIJ().k;
                    if ((c0y8u != null && c0y8u.Hl()) || i != -1) {
                        if (i == 10) {
                            RecyclerView.LayoutManager layoutManagerLJIILLIIL = LJIILLIIL();
                            if ((layoutManagerLJIILLIIL instanceof LinearLayoutManager) && (linearLayoutManager3 = (LinearLayoutManager) layoutManagerLJIILLIIL) != null) {
                                linearLayoutManager3.scrollToPositionWithOffset(0, 0);
                                return;
                            }
                            return;
                        }
                        if (i != -1) {
                            RecyclerView.LayoutManager layoutManagerLJIILLIIL2 = LJIILLIIL();
                            if ((layoutManagerLJIILLIIL2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManagerLJIILLIIL2) != null) {
                                linearLayoutManager2.scrollToPositionWithOffset(i, 0);
                                return;
                            }
                            return;
                        }
                        RecyclerView.LayoutManager layoutManagerLJIILLIIL3 = LJIILLIIL();
                        List<? extends Aweme> list2 = this.f;
                        Intrinsics.checkNotNull(list2);
                        int size = list2.size() - 1;
                        if ((layoutManagerLJIILLIIL3 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManagerLJIILLIIL3) != null) {
                            linearLayoutManager.scrollToPositionWithOffset(size, 0);
                        }
                    }
                }
            }
        }
    }

    public boolean LJIILJJIL(Aweme awemeInList, Aweme awemeScrollTo) {
        Intrinsics.checkNotNullParameter(awemeInList, "awemeInList");
        Intrinsics.checkNotNullParameter(awemeScrollTo, "awemeScrollTo");
        return TextUtils.equals(awemeInList.getAid(), awemeScrollTo.getAid());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMultiVideoAladdinCard(C885400Yhb viewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11) {
        super(viewHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.d = interfaceC872300Y3t;
        this.e = c0y11;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(viewHolder, 176));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(viewHolder, 175));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 177));
        viewHolder.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y8g
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                LinearLayoutManager linearLayoutManager;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchMultiVideoAladdinCard searchMultiVideoAladdinCard = this.a;
                if (!searchMultiVideoAladdinCard.k) {
                    RecyclerView.LayoutManager layoutManagerLJIILLIIL = searchMultiVideoAladdinCard.LJIILLIIL();
                    if ((layoutManagerLJIILLIIL instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManagerLJIILLIIL) != null) {
                        linearLayoutManager.scrollToPositionWithOffset(this.a.j, 0);
                    }
                }
                EventBusWrapper.register(this.a);
            }
        });
    }
}
