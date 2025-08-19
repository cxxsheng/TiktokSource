package com.ss.android.ugc.aweme.teen.search.general.autoplay;

import X.C1309920k5D;
import X.C1309950k5G;
import X.C1310040k5P;
import X.C1310290k5o;
import X.InterfaceC1309980k5J;
import X.InterfaceC1310020k5N;
import X.InterfaceC1310030k5O;
import X.InterfaceC1310180k5d;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenVideoCard;
import com.ss.android.ugc.aweme.teen.search.general.ui.util.RecyclerViewExKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class GeneralSearchAutoPlayController {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final InterfaceC1310020k5N LIZ;
    public final RecyclerView LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public long LJFF;
    public List<InterfaceC1309980k5J> LJI;
    public List<InterfaceC1309980k5J> LJII;
    public final C1309920k5D LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;

    public final VideoAutoPlayHelper LIZIZ() {
        return (VideoAutoPlayHelper) this.LJIIJ.getValue();
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doAllVideoPause videoAutoPlayHelperList size: ");
        sb.append(this.LJI.size());
        C1310040k5P.LIZ("GeneralSearchAutoPlayController", StringBuilderCache.release(sb));
        C1309920k5D c1309920k5D = this.LJIIIIZZ;
        c1309920k5D.getClass();
        c1309920k5D.LIZJ = "";
        c1309920k5D.LIZ = -1;
        c1309920k5D.LIZIZ = -1;
        int i = 0;
        for (Object obj : this.LJI) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1309980k5J) obj).LLILL();
            i = i2;
        }
    }

    public final class VideoAutoPlayHelper extends RecyclerView.OnScrollListener implements View.OnLayoutChangeListener {
        public final C1310290k5o<Rect> a = new C1310290k5o<>(AFLambdaS326S0000000_28.get$arr$(638));
        public final C1310290k5o<C1309950k5G> b = new C1310290k5o<>(AFLambdaS326S0000000_28.get$arr$(639));

        public VideoAutoPlayHelper() {
        }

        public final void LLJJJIL(RecyclerView recyclerView) {
            InterfaceC1309980k5J interfaceC1309980k5JW;
            GeneralSearchAutoPlayController.this.LJII.clear();
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                Object objFindContainingViewHolder = recyclerView.findContainingViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i));
                if ((objFindContainingViewHolder instanceof InterfaceC1310180k5d) && (interfaceC1309980k5JW = ((InterfaceC1310180k5d) objFindContainingViewHolder).W()) != null) {
                    GeneralSearchAutoPlayController.this.LJII.add(interfaceC1309980k5JW);
                }
            }
        }

        public final List<C1309950k5G> LLJJIJIL(RecyclerView recyclerView) {
            View videoPlayerView;
            int i;
            ArrayList arrayList = new ArrayList();
            List<View> listLIZJ = RecyclerViewExKt.LIZJ(recyclerView);
            Rect rectLIZ = this.a.LIZ();
            recyclerView.getGlobalVisibleRect(rectLIZ);
            LLJJJIL(recyclerView);
            int i2 = 0;
            for (Object obj : listLIZJ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) obj;
                Object objFindContainingViewHolder = recyclerView.findContainingViewHolder(view);
                if ((objFindContainingViewHolder instanceof InterfaceC1310180k5d) && (videoPlayerView = ((InterfaceC1310180k5d) objFindContainingViewHolder).getVideoPlayerView()) != null) {
                    Rect rectLIZ2 = this.a.LIZ();
                    if (videoPlayerView.getGlobalVisibleRect(rectLIZ2)) {
                        int i4 = rectLIZ2.bottom;
                        int i5 = rectLIZ.top;
                        if (i4 > i5 && (i = rectLIZ2.top) < rectLIZ.bottom) {
                            int iMax = Math.max(i, i5);
                            int iMin = Math.min(rectLIZ2.bottom, rectLIZ.bottom);
                            C1309950k5G c1309950k5GLIZ = this.b.LIZ();
                            c1309950k5GLIZ.LIZ = recyclerView.getChildAdapterPosition(view);
                            c1309950k5GLIZ.LIZJ = iMin - iMax;
                            c1309950k5GLIZ.LIZLLL = videoPlayerView.getHeight();
                            arrayList.add(c1309950k5GLIZ);
                        }
                    }
                }
                i2 = i3;
            }
            return arrayList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            if (i2 == 0) {
                return;
            }
            GeneralSearchAutoPlayController.this.LJI(i2, LLJJIJIL(recyclerView));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoAutoPlayHelper: onScrolled ");
            sb.append(i2);
            C1310040k5P.LIZ("GeneralSearchAutoPlayController", StringBuilderCache.release(sb));
            this.a.LIZJ = 0;
            this.b.LIZJ = 0;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            RecyclerView recyclerView;
            if (!(view instanceof RecyclerView) || (recyclerView = (RecyclerView) view) == null || recyclerView.getScrollState() != 0) {
                return;
            }
            C1310040k5P.LIZ("GeneralSearchAutoPlayController", "VideoAutoPlayHelper: onLayoutChange");
            GeneralSearchAutoPlayController.this.LJI(0, LLJJIJIL(recyclerView));
            this.a.LIZJ = 0;
            this.b.LIZJ = 0;
        }
    }

    public static Aweme LIZJ(InterfaceC1310030k5O interfaceC1310030k5O) {
        Integer numValueOf;
        TeenVideoCard videoCard;
        if (interfaceC1310030k5O == null || (numValueOf = Integer.valueOf(interfaceC1310030k5O.getViewType())) == null) {
            return null;
        }
        if (numValueOf.intValue() == 4) {
            TeenAlbumCard albumCard = interfaceC1310030k5O.getData().getAlbumCard();
            if (albumCard == null) {
                return null;
            }
            return albumCard.getAwemeInfo();
        }
        if (numValueOf.intValue() != 3 || (videoCard = interfaceC1310030k5O.getData().getVideoCard()) == null) {
            return null;
        }
        return videoCard.getAwemeInfo();
    }

    public final void LIZLLL(C1309920k5D c1309920k5D) {
        if (!this.LJIIIZ && c1309920k5D.LIZLLL) {
            return;
        }
        C1310040k5P.LIZ("GeneralSearchAutoPlayController", String.valueOf(this.LJIIIIZZ));
        int i = 0;
        for (Object obj : this.LJI) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1309980k5J) obj).LJJLIL(c1309920k5D.LIZ, c1309920k5D.LIZIZ, c1309920k5D.LIZJ, c1309920k5D.LIZLLL);
            i = i2;
        }
    }

    public final void LJ(int i, Aweme aweme) {
        String aid;
        C1309920k5D c1309920k5D = this.LJIIIIZZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c1309920k5D.getClass();
        c1309920k5D.LIZJ = aid;
        c1309920k5D.LIZ = i;
        c1309920k5D.LIZLLL = false;
        LIZLLL(this.LJIIIIZZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(int r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.general.autoplay.GeneralSearchAutoPlayController.LJI(int, java.util.List):void");
    }

    public GeneralSearchAutoPlayController(InterfaceC1310020k5N feedDataProvider, NestedScrollingRecyclerView rv, int i) {
        Intrinsics.checkNotNullParameter(feedDataProvider, "feedDataProvider");
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.LIZ = feedDataProvider;
        this.LIZIZ = rv;
        this.LIZJ = i;
        this.LJI = new ArrayList();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new C1309920k5D(0);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 917));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("touchSlop: ");
        sb.append(i);
        C1310040k5P.LIZ("GeneralSearchAutoPlayController", StringBuilderCache.release(sb));
    }

    public final void LJFF(int i, int i2, Aweme aweme, boolean z) {
        String aid;
        String aid2;
        InterfaceC1310030k5O interfaceC1310030k5O = (InterfaceC1310030k5O) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.LIZ(), i);
        InterfaceC1310030k5O interfaceC1310030k5O2 = (InterfaceC1310030k5O) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.LIZ(), this.LJIIIIZZ.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlayVideo ");
        String aid3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" pos: ");
        sb.append(i);
        C1310040k5P.LIZ("GeneralSearchAutoPlayController", StringBuilderCache.release(sb));
        if (interfaceC1310030k5O2 != null && interfaceC1310030k5O2.getViewType() == 2 && interfaceC1310030k5O != null && interfaceC1310030k5O.getViewType() == 2 && i != this.LJIIIIZZ.LIZ) {
            return;
        }
        if (z) {
            VideoAutoPlayHelper videoAutoPlayHelperLIZIZ = LIZIZ();
            RecyclerView rv = this.LIZIZ;
            videoAutoPlayHelperLIZIZ.getClass();
            Intrinsics.checkNotNullParameter(rv, "rv");
            videoAutoPlayHelperLIZIZ.LLJJJIL(rv);
        }
        String str = this.LJIIIIZZ.LIZJ;
        if (aweme != null) {
            aid3 = aweme.getAid();
        }
        if (Intrinsics.areEqual(str, aid3)) {
            C1309920k5D c1309920k5D = this.LJIIIIZZ;
            if (c1309920k5D.LIZ == i && c1309920k5D.LIZIZ == i2 && c1309920k5D.LIZLLL) {
                return;
            }
        }
        C1309920k5D c1309920k5D2 = this.LJIIIIZZ;
        if (aweme == null || (aid2 = aweme.getAid()) == null) {
            aid2 = "";
        }
        c1309920k5D2.getClass();
        c1309920k5D2.LIZJ = aid2;
        c1309920k5D2.LIZ = i;
        c1309920k5D2.LIZIZ = i2;
        c1309920k5D2.LIZLLL = true;
        LIZLLL(this.LJIIIIZZ);
        if (z) {
            List<InterfaceC1309980k5J> list = this.LJI;
            this.LJI = this.LJII;
            this.LJII = list;
            list.clear();
            LIZLLL(this.LJIIIIZZ);
        }
    }
}
