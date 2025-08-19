package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base;

import X.C0LVP;
import X.C0LVS;
import X.C0LVZ;
import X.C0SW1;
import X.C0U4Y;
import X.C1EK5;
import X.C1EK9;
import X.C1EKA;
import X.C1EKE;
import X.C1EKI;
import X.C1EKJ;
import X.C501510Jes;
import X.C548150LVa;
import X.C548350LVu;
import X.C724850SOq;
import X.C765440Ttb;
import X.InterfaceC675170QTo;
import Y.ACListenerS29S0200000_16;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import com.ss.ugc.android.editor.track.maintrack.FrameItemView;
import com.ss.ugc.android.editor.track.maintrack.data.FrameType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class NLEVideoTrackAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C0LVP {
    public RecyclerView b;
    public int c;
    public VideoFrameCache e;
    public InterfaceC675170QTo l;
    public final List<C1EKA> a = new ArrayList();
    public final float d = C0SW1.LIZ(8.0f);
    public final List<C1EK5> f = new ArrayList();
    public Set<C0LVS> g = SetsKt__SetsKt.emptySet();
    public final int h = 20;
    public final int i = 10;
    public final C0U4Y j = new RecyclerView.OnScrollListener() { // from class: X.0U4Y
        public int a;
        public int b;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            VideoFrameCache videoFrameCache;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (i == 0 && (videoFrameCache = this.c.e) != null) {
                videoFrameCache.LJI(false, RefreshFrom.UNKNOWN);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            int width = recyclerView.getWidth();
            int i3 = this.b + i;
            this.b = i3;
            if (Math.abs(i3 - this.a) > width) {
                VideoFrameCache videoFrameCache = this.c.e;
                if (videoFrameCache != null) {
                    videoFrameCache.LJI(true, RefreshFrom.UNKNOWN);
                }
                this.a = this.b;
            }
        }
    };
    public final C1EKJ k = new RecyclerView.AdapterDataObserver() { // from class: X.1EKJ
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            this.LIZ.LLLLLILLIL();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            this.LIZ.LLLLLILLIL();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            this.LIZ.LLLLLILLIL();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            this.LIZ.LLLLLILLIL();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            this.LIZ.LLLLLILLIL();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            this.LIZ.LLLLLILLIL();
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final String f13594m = "NLEVideoTrackAdapter";

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c;
    }

    public String getTag() {
        return this.f13594m;
    }

    public final void LLLLLIL() {
        C501510Jes.LIZ(0L, new ALambdaS849S0100000_18(this, 859));
    }

    public final void LLLLLILLIL() {
        Iterator<C1EKA> it = this.a.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().LJI.size();
        }
        this.c = size;
    }

    @Override // X.C0LVP
    public final C0LVZ LJIILL() {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        LinearLayoutManager linearLayoutManager2;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            return new C0LVZ(CollectionsKt___CollectionsKt.toList(this.g), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        int i = 0;
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
            iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first---last  ");
        sb.append(iFindFirstVisibleItemPosition);
        sb.append("---");
        sb.append(iFindLastVisibleItemPosition);
        C765440Ttb.LIZ(StringBuilderCache.release(sb));
        int i2 = this.i;
        if (iFindFirstVisibleItemPosition > i2) {
            i = iFindFirstVisibleItemPosition - i2;
        }
        int i3 = iFindLastVisibleItemPosition + i2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        if (i <= i3) {
            int i4 = i;
            while (true) {
                C1EK5 c1ek5LLLLL = LLLLL(i4);
                if (c1ek5LLLLL != null) {
                    String str = c1ek5LLLLL.LIZJ.LIZJ;
                    int iLLLLIL = LLLLIL(c1ek5LLLLL);
                    C1EKE c1eke = c1ek5LLLLL.LIZJ;
                    linkedHashSet4.add(new C0LVS(iLLLLIL, c1eke.LIZLLL, 3, str, c1eke.LJ));
                }
                if (i4 == i3) {
                    break;
                }
                i4++;
            }
        }
        linkedHashSet.addAll(SetsKt___SetsKt.minus((Set) this.g, (Iterable) linkedHashSet4));
        linkedHashSet2.addAll(SetsKt___SetsKt.minus((Set) linkedHashSet4, (Iterable) this.g));
        linkedHashSet3.addAll(linkedHashSet4);
        this.g = linkedHashSet3;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("first---last with extra:");
        sb2.append(this.i);
        sb2.append(' ');
        sb2.append(i);
        sb2.append("---");
        sb2.append(i3);
        C765440Ttb.LIZ(StringBuilderCache.release(sb2));
        return new C0LVZ(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet2), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.b = recyclerView;
        recyclerView.addOnScrollListener(this.j);
        registerAdapterDataObserver(this.k);
    }

    public static int LLLLIL(C1EK5 c1ek5) {
        Number numberValueOf;
        C1EKE c1eke = c1ek5.LIZJ;
        if (c1eke.LJ) {
            numberValueOf = 0;
        } else {
            numberValueOf = Float.valueOf(c1eke.LIZ + (c1eke.LJFF.LIZJ * c1ek5.LIZ));
        }
        return C548350LVu.LIZ(numberValueOf.intValue());
    }

    public final C1EK5 LLLLL(int i) {
        for (C1EKA c1eka : this.a) {
            if (c1eka.LJI.size() > i) {
                List<C1EK5> list = c1eka.LJI;
                if (list == null) {
                    return null;
                }
                return (C1EK5) CollectionsKt___CollectionsKt.getOrNull(list, i);
            }
            i -= c1eka.LJI.size();
        }
        return null;
    }

    public void LLJJJIL(C548150LVa key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator it = CollectionsKt___CollectionsKt.toList(this.f).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C1EK5 c1ek5 = (C1EK5) next;
            if (c1ek5 != null) {
                obj = c1ek5.LJ;
            }
            if (Intrinsics.areEqual(obj, Integer.valueOf(key.LIZIZ)) && Intrinsics.areEqual(c1ek5.LIZJ.LIZJ, key.LIZ)) {
                obj = next;
                break;
            }
        }
        C501510Jes.LIZ(0L, new ALambdaS574S0200000_49((C1EK5) obj, this, 26));
    }

    public static C1EKA LLLLJI(NLETrackSlot slot, C1EKI frameSize) {
        boolean z;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(frameSize, "frameSize");
        ArrayList arrayList = new ArrayList();
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast == null) {
            return null;
        }
        int iLIZ = C724850SOq.LIZ(nLESegmentVideoDynamicCast.getTimeClipStart());
        int iLIZ2 = C724850SOq.LIZ(nLESegmentVideoDynamicCast.getTimeClipEnd());
        String strLJ = nLESegmentVideoDynamicCast.getResource().LJ();
        int iCeil = ((int) Math.ceil(iLIZ2 / frameSize.LIZJ)) - ((int) Math.floor(iLIZ / frameSize.LIZJ));
        Intrinsics.checkNotNull(strLJ);
        long jLIZIZ = C548350LVu.LIZIZ(strLJ);
        if (nLESegmentVideoDynamicCast.getType() == NLEResType.IMAGE) {
            z = true;
        } else {
            z = false;
        }
        C1EKA c1eka = new C1EKA(iLIZ, iLIZ2, strLJ, jLIZIZ, z, arrayList, frameSize);
        for (int i = 0; i < iCeil; i++) {
            arrayList.add(new C1EK5(i, FrameType.NORMAL, c1eka));
        }
        return c1eka;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.MarginLayoutParams(-2, -1));
        FrameItemView frameItemView = new FrameItemView(parent.getContext(), null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameItemView, layoutParams);
        frameLayout.addView(frameItemView);
        C1EK9 c1ek9 = new C1EK9(frameLayout, frameItemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1ek9.itemView, new ACListenerS29S0200000_16(this, c1ek9, 66));
        return c1ek9;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C1EKA c1eka;
        List<C1EK5> list;
        Bitmap bitmapLJFF;
        C1EKA c1eka2;
        List<C1EK5> list2;
        Integer num;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1EK9) {
            C1EK9 c1ek9 = (C1EK9) holder;
            C1EK5 c1ek5LLLLL = LLLLL(i);
            if (c1ek5LLLLL != null) {
                C1EKI c1eki = c1ek5LLLLL.LIZJ.LJFF;
                FrameItemView frameItemView = c1ek9.b;
                frameItemView.getLayoutParams().width = c1eki.LIZ;
                frameItemView.getLayoutParams().height = c1eki.LIZIZ;
                int iIntValue = 0;
                if (c1ek5LLLLL.LIZIZ == FrameType.PLACEHOLDER) {
                    c1ek9.b.setFrameBitmap(null);
                    ViewGroup.LayoutParams layoutParams = c1ek9.b.getLayoutParams();
                    C1EK5 c1ek5 = c1ek9.c;
                    if (c1ek5 != null && (num = c1ek5.LIZLLL) != null) {
                        iIntValue = num.intValue();
                    }
                    layoutParams.width = iIntValue;
                    return;
                }
                int i2 = c1ek5LLLLL.LIZ;
                boolean z = true;
                if (i2 == 0) {
                    c1ek9.b.LIZIZ(this.d, FrameItemView.RoundCorner.LEFT);
                    C1EKI c1eki2 = c1ek5LLLLL.LIZJ.LJFF;
                    float f = r0.LIZ % c1eki2.LIZJ;
                    if (f != 0.0f) {
                        c1ek9.b.getLayoutParams().width = (int) (c1eki2.LIZ - (f * c1eki2.LIZLLL));
                    }
                } else {
                    C1EKE c1eke = c1ek5LLLLL.LIZJ;
                    if ((c1eke instanceof C1EKA) && (c1eka = (C1EKA) c1eke) != null && (list = c1eka.LJI) != null && i2 + 1 == list.size()) {
                        c1ek9.b.LIZIZ(this.d, FrameItemView.RoundCorner.RIGHT);
                        C1EKI c1eki3 = c1ek5LLLLL.LIZJ.LJFF;
                        if (Math.abs(r0.LIZIZ % c1eki3.LIZJ) > 1.0f) {
                            c1ek9.b.getLayoutParams().width = (int) ((c1ek5LLLLL.LIZJ.LIZIZ % c1eki3.LIZJ) * c1eki3.LIZLLL);
                        }
                    } else {
                        c1ek9.b.getLayoutParams().width = c1eki.LIZ;
                        c1ek9.b.LIZIZ(this.d, FrameItemView.RoundCorner.NONE);
                    }
                }
                FrameItemView frameItemView2 = c1ek9.b;
                int i3 = c1eki.LIZ;
                if (c1ek5LLLLL.LIZ != 0) {
                    z = false;
                }
                frameItemView2.j = z;
                frameItemView2.i = i3;
                frameItemView2.b = false;
                frameItemView2.c = 0;
                int iLLLLIL = LLLLIL(c1ek5LLLLL);
                C1EKE c1eke2 = c1ek5LLLLL.LIZJ;
                c1ek9.c = c1ek5LLLLL;
                VideoFrameCache videoFrameCache = this.e;
                if (videoFrameCache != null) {
                    Bitmap bitmapLJFF2 = videoFrameCache.LJFF(iLLLLIL, c1eke2.LIZLLL, c1eke2.LIZJ);
                    if (bitmapLJFF2 != null) {
                        c1ek9.b.setFrameBitmap(bitmapLJFF2);
                        c1ek5LLLLL.LJ = null;
                        ((ArrayList) this.f).remove(c1ek5LLLLL);
                        return;
                    }
                }
                int i4 = 10;
                C1EK5 c1ek52 = c1ek5LLLLL;
                while (i4 <= this.h) {
                    int iLLLLIL2 = LLLLIL(c1ek52);
                    C1EKE c1eke3 = c1ek52.LIZJ;
                    VideoFrameCache videoFrameCache2 = this.e;
                    if (videoFrameCache2 != null) {
                        bitmapLJFF = videoFrameCache2.LJFF(iLLLLIL2, c1eke3.LIZLLL, c1eke3.LIZJ);
                    } else {
                        bitmapLJFF = null;
                    }
                    if ((c1eke3 instanceof C1EKA) && (c1eka2 = (C1EKA) c1eke3) != null && (list2 = c1eka2.LJI) != null) {
                        c1ek52 = (C1EK5) CollectionsKt___CollectionsKt.getOrNull(list2, c1ek52.LIZ - 1);
                    } else {
                        c1ek52 = null;
                    }
                    i4++;
                    if (bitmapLJFF == null) {
                        if (c1ek52 == null) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                VideoFrameCache videoFrameCache3 = this.e;
                if (videoFrameCache3 != null) {
                    C1EKE c1eke4 = c1ek5LLLLL.LIZJ;
                    bitmapLJFF = videoFrameCache3.LJFF(0, c1eke4.LIZLLL, c1eke4.LIZJ);
                    if (bitmapLJFF != null) {
                        c1ek9.b.setFrameBitmap(bitmapLJFF);
                    }
                    c1ek5LLLLL.LJ = Integer.valueOf(iLLLLIL);
                    ((ArrayList) this.f).add(c1ek5LLLLL);
                }
                c1ek9.b.setFrameBitmap(null);
                c1ek5LLLLL.LJ = Integer.valueOf(iLLLLIL);
                ((ArrayList) this.f).add(c1ek5LLLLL);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        C1EK9 c1ek9;
        C1EK5 c1ek5;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "update_frame") && (holder instanceof C1EK9) && (c1ek9 = (C1EK9) holder) != null && (c1ek5 = c1ek9.c) != null) {
                int iLLLLIL = LLLLIL(c1ek5);
                VideoFrameCache videoFrameCache = this.e;
                if (videoFrameCache != null) {
                    C1EKE c1eke = c1ek5.LIZJ;
                    Bitmap bitmapLJFF = videoFrameCache.LJFF(iLLLLIL, c1eke.LIZLLL, c1eke.LIZJ);
                    if (bitmapLJFF != null) {
                        C1EK9 c1ek92 = (C1EK9) holder;
                        c1ek92.b.setFrameBitmap(bitmapLJFF);
                        c1ek5.LJ = null;
                        ((ArrayList) this.f).remove(c1ek5);
                        if (c1ek5.LIZIZ == FrameType.COVER) {
                            c1ek92.b.setAlpha(0.0f);
                            c1ek92.b.animate().alpha(1.0f).setDuration(200L).start();
                        }
                    }
                }
            }
        }
    }
}
