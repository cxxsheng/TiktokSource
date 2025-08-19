package com.ss.android.ugc.aweme.chapter;

import X.C00CM;
import X.C0XNL;
import X.C0Y5P;
import X.C1181120gjT;
import X.C870700Xyz;
import X.C870720Xz1;
import X.C870730Xz2;
import X.C870750Xz4;
import X.C870780Xz7;
import X.C870840XzD;
import X.InterfaceC862900XmP;
import X.InterfaceC863310Xn4;
import X.InterfaceC873680Y9b;
import Y.AComparatorS58S0000000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.videochapter.VideoChapterDelegate;
import com.ss.android.ugc.aweme.search.videonotev2.VideoNoteV2Delegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChapterInfo;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchChapterView extends FrameLayout implements Observer {
    public InterfaceC862900XmP a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public Function0<Unit> h;

    public final InterfaceC862900XmP getChapterDelegate() {
        return this.a;
    }

    public final Function0<Unit> getEnterDetail() {
        return this.h;
    }

    public final C0Y5P getListView() {
        return getMRecyclerView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    private final C0Y5P getMRecyclerView() {
        return (C0Y5P) this.d.getValue();
    }

    public final LinearLayoutManager getLayoutManager() {
        return (LinearLayoutManager) this.c.getValue();
    }

    public final C870720Xz1 getMAdapter() {
        return (C870720Xz1) this.e.getValue();
    }

    public final SearchChapterRepository getRepository() {
        return (SearchChapterRepository) this.b.getValue();
    }

    public final void LIZIZ() {
        Lazy lazy = SearchTools.LIZ;
        getMRecyclerView().setPadding(SearchDensityTool.LIZ(16), 0, SearchDensityTool.LIZ(0), 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean z = C00CM.LIZ;
        if (C00CM.LIZ) {
            getRepository().LIZJ(0L);
        }
        EventBusWrapper.unregister(this);
    }

    public final void setEnterDetail(Function0<Unit> function0) {
        getMAdapter().b = function0;
        this.h = function0;
    }

    public final void LIZJ(IPlayerManager iPlayerManager) {
        if (!getRepository().LIZ().LIZ.isEmpty()) {
            SearchChapterRepository repository = getRepository();
            repository.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePlayer: ");
            sb.append(iPlayerManager);
            sb.append("; ");
            C1181120gjT.LIZLLL("SearchChapterRepository", StringBuilderCache.release(sb));
            repository.LIZ().LJ = iPlayerManager;
            repository.LIZJ = 0;
            repository.LIZLLL = 0;
        }
    }

    @Subscribe
    public final void onEvent(C870780Xz7 event) {
        InterfaceC863310Xn4 interfaceC863310Xn4LIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g) {
            InterfaceC862900XmP interfaceC862900XmP = this.a;
            if (interfaceC862900XmP != null && (interfaceC863310Xn4LIZ = interfaceC862900XmP.LIZ()) != null) {
                interfaceC863310Xn4LIZ.LIZJ(getRepository().LIZ());
            }
            this.g = true;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha3.SearchChapterView", "com_ss_android_ugc_aweme_chapter_SearchChapterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC863310Xn4 interfaceC863310Xn4LIZ;
        InterfaceC863310Xn4 interfaceC863310Xn4LIZ2;
        C870730Xz2 t2 = (C870730Xz2) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        final int i = t2.LJI;
        final int i2 = t2.LJFF;
        if (i == -1 && i2 == -1) {
            if (!this.f) {
                InterfaceC862900XmP interfaceC862900XmP = this.a;
                if (interfaceC862900XmP != null && (interfaceC863310Xn4LIZ2 = interfaceC862900XmP.LIZ()) != null) {
                    interfaceC863310Xn4LIZ2.LIZ(getRepository().LIZ(), "");
                }
                getMAdapter().notifyDataSetChanged();
                this.f = true;
                return;
            }
            return;
        }
        if (i == i2) {
            return;
        }
        if (i2 != -1) {
            if (t2.LJII > 0) {
                InterfaceC862900XmP interfaceC862900XmP2 = this.a;
                if (interfaceC862900XmP2 != null && (interfaceC863310Xn4LIZ = interfaceC862900XmP2.LIZ()) != null) {
                    interfaceC863310Xn4LIZ.LIZIZ(t2, "");
                }
            } else {
                getLayoutManager().scrollToPositionWithOffset(i2, 0);
            }
        }
        if (i == t2.LIZ.size() - 1 && i2 == 0) {
            TimonTransmit.android_view_View_post(getMRecyclerView(), new Runnable() { // from class: X.0Xz3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getMAdapter().notifyItemChanged(i2);
                    this.a.getMAdapter().notifyItemChanged(i);
                }
            });
            return;
        }
        if (i2 != -1) {
            getMAdapter().notifyItemChanged(i2);
        }
        if (i == -1) {
            return;
        }
        getMAdapter().notifyItemChanged(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchChapterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 136));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 134));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(context, this, 15));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 135));
        addView(getMRecyclerView(), -1, -1);
    }

    public final void LIZ(Aweme aweme, ItemMobParam itemMobParam, InterfaceC873680Y9b interfaceC873680Y9b) {
        InterfaceC862900XmP videoChapterDelegate;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        getMRecyclerView().setAdapter(getMAdapter());
        if (C870840XzD.LIZIZ(aweme)) {
            videoChapterDelegate = new VideoNoteV2Delegate();
        } else if (C870700Xyz.LJIILJJIL(aweme)) {
            videoChapterDelegate = new VideoChapterDelegate();
        } else {
            videoChapterDelegate = new InterfaceC862900XmP() { // from class: X.0Xn3
                @Override // X.InterfaceC862900XmP
                public final InterfaceC863310Xn4 LIZ() {
                    return null;
                }

                @Override // X.InterfaceC862900XmP
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC862900XmP
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC862900XmP
                public final List<ChapterInfo> LIZLLL(Aweme aweme2) {
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    return null;
                }
            };
        }
        this.a = videoChapterDelegate;
        List<ChapterInfo> listLIZLLL = videoChapterDelegate.LIZLLL(aweme);
        SearchChapterRepository repository = getRepository();
        InterfaceC862900XmP interfaceC862900XmP = this.a;
        repository.getClass();
        repository.LIZJ = 0;
        repository.LIZLLL = 0;
        C870730Xz2 c870730Xz2LIZ = repository.LIZ();
        c870730Xz2LIZ.LIZLLL = null;
        c870730Xz2LIZ.LIZ.clear();
        c870730Xz2LIZ.LIZJ = null;
        c870730Xz2LIZ.LIZIZ = null;
        c870730Xz2LIZ.LJ = null;
        c870730Xz2LIZ.LJFF = -1;
        c870730Xz2LIZ.LJI = -1;
        c870730Xz2LIZ.LJII = -1;
        c870730Xz2LIZ.LJIIIIZZ = null;
        repository.LIZ().LIZLLL = aweme;
        repository.LIZ().LIZJ = itemMobParam;
        repository.LIZ().LIZIZ = interfaceC873680Y9b;
        repository.LIZ().LJIIIIZZ = interfaceC862900XmP;
        if (listLIZLLL != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                if (AwemeRawAdExtensions.LJIIZILJ(((ChapterInfo) obj).searchDesc)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS58S0000000_4(1));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C870750Xz4((ChapterInfo) it.next()));
            }
            repository.LIZIZ().addAll(arrayList2);
            Observer<C870730Xz2> observer = repository.LIZIZ;
            if (observer != null) {
                observer.onChanged(repository.LIZ());
            }
        }
    }
}
