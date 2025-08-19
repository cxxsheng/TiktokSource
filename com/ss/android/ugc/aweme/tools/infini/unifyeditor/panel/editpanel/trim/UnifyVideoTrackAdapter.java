package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0OEG;
import X.C0SVR;
import X.C0SW1;
import X.C1473905j4;
import X.C1758390vkY;
import X.C1EK1;
import X.C1EK3;
import X.C1EK5;
import X.C1EK8;
import X.C1EK9;
import X.C1EKA;
import X.C1EKE;
import X.C1EKH;
import X.C1EKI;
import X.C1EKO;
import X.C548150LVa;
import X.C548350LVu;
import X.C724850SOq;
import X.InterfaceC741680SwN;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.track.maintrack.FrameItemView;
import com.ss.ugc.android.editor.track.maintrack.TrimTrackScrollerHelper;
import com.ss.ugc.android.editor.track.maintrack.data.FrameType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS23S0102000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class UnifyVideoTrackAdapter extends NLEVideoTrackAdapter implements C1EKO {
    public static final int Q = C0SW1.LIZ(12.0f);
    public static final int R = C0SW1.LIZ(19.0f);
    public static final int S = C0SW1.LIZ(72.0f);
    public boolean A;
    public boolean B;
    public C1EK3 C;
    public boolean D;
    public boolean E;
    public int F;
    public final C0OEG G;
    public final Lazy H;
    public Integer I;

    /* renamed from: J, reason: collision with root package name */
    public C1EK8 f13591J;
    public boolean K;
    public Function0<Unit> L;
    public final TrimTrackScrollerHelper M;
    public final ItemTouchHelper N;

    /* renamed from: O, reason: collision with root package name */
    public final String f13592O;
    public boolean P;
    public final Context n;
    public final boolean o;
    public final int p;
    public final float q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f13593t;
    public final int u;
    public final int v;
    public int w;
    public final int x;
    public int y;
    public boolean z;

    @Override // X.C1EKO
    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.I;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter, X.C0LVP
    public final String getTag() {
        return this.f13592O;
    }

    @Override // X.C1EKO
    public final void LJII() {
        C1EK8 c1ek8 = this.f13591J;
        if (c1ek8 != null) {
            c1ek8.LJII();
        }
    }

    @Override // X.C1EKO
    public final boolean LJLLI() {
        return !this.K;
    }

    @Override // X.C1EKO
    public final int LJLZ() {
        return this.u + this.w;
    }

    @Override // X.C1EKO
    public final void onClick() {
        C1EK8 c1ek8 = this.f13591J;
        if (c1ek8 != null) {
            c1ek8.onClick();
        }
    }

    @Override // X.C1EKO
    public final boolean LLILZIL(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter, X.C0LVP
    public final void LLJJJIL(C548150LVa key) {
        Intrinsics.checkNotNullParameter(key, "key");
        super.LLJJJIL(key);
        Function0<Unit> function0 = this.L;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LLLLLLJ(int i) {
        int i2;
        int i3 = (this.s * i) + (this.w * (i - 1)) + (this.x * 2);
        int i4 = this.p;
        if (i3 < i4) {
            i2 = (i4 - i3) / 2;
        } else {
            i2 = 0;
        }
        this.y = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!this.D || this.B || i != this.c - 1) {
            return 0;
        }
        return 1;
    }

    public final void LLLLLLLLL(Integer num) {
        int iIntValue;
        if (!Intrinsics.areEqual(this.I, num) && !this.A) {
            Integer num2 = this.I;
            this.I = num;
            int iIntValue2 = 0;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            notifyItemChanged(iIntValue, "border");
            this.G.a = num;
            if (num != null) {
                iIntValue2 = num.intValue();
            }
            notifyItemChanged(iIntValue2, "border");
        }
    }

    public final void LLLLLLLLLL(List<? extends InterfaceC741680SwN> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        List<C1EKA> listLLLLLJIL = LLLLLJIL(packs);
        this.w = Q;
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(listLLLLLJIL);
        LLLLLLJ(((ArrayList) this.a).size());
        notifyDataSetChanged();
        LLLLLIL();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addItemDecoration(this.G);
        recyclerView.addOnItemTouchListener(this.M);
        this.N.attachToRecyclerView(recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.n) { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter.onAttachedToRecyclerView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                int iIntValue;
                C1EK8 c1ek8;
                C1EK9 c1ek9;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                C1EK9 c1ek92;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2;
                C1EK9 c1ek93;
                C1EK1 c1ek1;
                super.onLayoutCompleted(state);
                RecyclerView recyclerView2 = recyclerView;
                Integer num = this.I;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition3 = recyclerView2.findViewHolderForAdapterPosition(iIntValue);
                final UnifyVideoTrackAdapter unifyVideoTrackAdapter = this;
                if (unifyVideoTrackAdapter.z) {
                    C1EK1 c1ek12 = null;
                    if ((viewHolderFindViewHolderForAdapterPosition3 instanceof C1EK9) && (c1ek9 = (C1EK9) viewHolderFindViewHolderForAdapterPosition3) != null) {
                        RecyclerView recyclerView3 = unifyVideoTrackAdapter.b;
                        if (recyclerView3 != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView3.findViewHolderForAdapterPosition(c1ek9.getAdapterPosition() - 1);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        if (viewHolderFindViewHolderForAdapterPosition instanceof C1EK9) {
                            c1ek92 = (C1EK9) viewHolderFindViewHolderForAdapterPosition;
                        } else {
                            c1ek92 = null;
                        }
                        RecyclerView recyclerView4 = unifyVideoTrackAdapter.b;
                        if (recyclerView4 != null) {
                            viewHolderFindViewHolderForAdapterPosition2 = recyclerView4.findViewHolderForAdapterPosition(c1ek9.getAdapterPosition() + 1);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition2 = null;
                        }
                        if (viewHolderFindViewHolderForAdapterPosition2 instanceof C1EK9) {
                            c1ek93 = (C1EK9) viewHolderFindViewHolderForAdapterPosition2;
                        } else {
                            c1ek93 = null;
                        }
                        C1EK5 c1ek5 = c1ek9.c;
                        float f = unifyVideoTrackAdapter.f13593t;
                        float x = c1ek9.itemView.getX();
                        float f2 = unifyVideoTrackAdapter.u;
                        float f3 = unifyVideoTrackAdapter.s;
                        C1EK1 c1ek13 = new C1EK1(c1ek5, f, x, f2, f3, 32);
                        if (c1ek92 != null) {
                            float f4 = 0.0f;
                            c1ek1 = new C1EK1(c1ek92.c, f4, f4, f2, f3, 38);
                        } else {
                            c1ek1 = null;
                        }
                        if (c1ek93 != null) {
                            float f5 = 0.0f;
                            c1ek12 = new C1EK1(c1ek93.c, f5, f5, f2, f3, 38);
                        }
                        C1EK3 c1ek3 = unifyVideoTrackAdapter.C;
                        if (c1ek3 != null) {
                            c1ek3.LIZ(c1ek1, c1ek13, c1ek12, new AnimatorListenerAdapter() { // from class: X.1EK7
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    RecyclerView recyclerView5 = unifyVideoTrackAdapter.b;
                                    if (recyclerView5 != null) {
                                        recyclerView5.setVisibility(4);
                                    }
                                    unifyVideoTrackAdapter.A = true;
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    RecyclerView recyclerView5 = unifyVideoTrackAdapter.b;
                                    int iIntValue2 = 0;
                                    if (recyclerView5 != null) {
                                        recyclerView5.setVisibility(0);
                                    }
                                    C1EK3 c1ek32 = unifyVideoTrackAdapter.C;
                                    if (c1ek32 != null) {
                                        c1ek32.LIZIZ();
                                    }
                                    UnifyVideoTrackAdapter unifyVideoTrackAdapter2 = unifyVideoTrackAdapter;
                                    unifyVideoTrackAdapter2.A = false;
                                    C0OEG c0oeg = unifyVideoTrackAdapter2.G;
                                    Integer num2 = unifyVideoTrackAdapter2.I;
                                    c0oeg.a = num2;
                                    if (num2 != null) {
                                        iIntValue2 = num2.intValue();
                                    }
                                    unifyVideoTrackAdapter2.notifyItemChanged(iIntValue2, "border");
                                }
                            });
                        }
                        C1EK8 c1ek82 = unifyVideoTrackAdapter.f13591J;
                        if (c1ek82 != null) {
                            c1ek82.LJI(c1ek13);
                        }
                    }
                    UnifyVideoTrackAdapter unifyVideoTrackAdapter2 = this;
                    if (!unifyVideoTrackAdapter2.D && (c1ek8 = unifyVideoTrackAdapter2.f13591J) != null) {
                        c1ek8.LIZLLL(0);
                    }
                    this.z = false;
                }
            }
        };
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    public final void LLLLLJLJLL(int i) {
        RecyclerView recyclerView;
        int iIntValue;
        C1EK8 c1ek8;
        if (!this.A && (recyclerView = this.b) != null && recyclerView.getScrollState() == 0) {
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                TrimTrackScrollerHelper trimTrackScrollerHelper = this.M;
                trimTrackScrollerHelper.getClass();
                if (recyclerView2.getScrollState() != 2) {
                    trimTrackScrollerHelper.l = 0;
                    trimTrackScrollerHelper.f14161m = true;
                    trimTrackScrollerHelper.LIZ(recyclerView2, i, ReportExperiment.MASK_REPORT);
                }
            }
            if (i == 1) {
                Integer num = this.I;
                if (num != null) {
                    iIntValue = num.intValue() + 1;
                } else {
                    return;
                }
            } else {
                Integer num2 = this.I;
                if (num2 == null) {
                    return;
                } else {
                    iIntValue = num2.intValue() - 1;
                }
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (numValueOf != null && CollectionsKt__CollectionsKt.getIndices(this.a).contains(numValueOf.intValue()) && (c1ek8 = this.f13591J) != null) {
                c1ek8.LJII();
            }
        }
    }

    public final List<C1EKA> LLLLLJIL(List<? extends InterfaceC741680SwN> list) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        C1EKI c1eki = new C1EKI(this.s, this.r, 1000.0f);
        Iterator<T> it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((InterfaceC741680SwN) it.next()).getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next = it2.next();
                Intrinsics.checkNotNull(next);
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast != null) {
                    String strLJ = nLESegmentVideoDynamicCast.getResource().LJ();
                    Intrinsics.checkNotNull(strLJ);
                    long jLIZIZ = C548350LVu.LIZIZ(strLJ);
                    if (nLESegmentVideoDynamicCast.getType() == NLEResType.IMAGE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    C1EKA c1eka = new C1EKA(0, 0, strLJ, jLIZIZ, z2, arrayList2, c1eki);
                    C1EK5 c1ek5 = new C1EK5(0, FrameType.COVER, c1eka);
                    if (this.o || !z2) {
                        c1ek5.LJFF = new C1758390vkY(false, C0SVR.LIZ(C724850SOq.LIZ(next.getDuration())));
                    }
                    arrayList2.add(c1ek5);
                    arrayList.add(c1eka);
                }
            }
        }
        int size = arrayList.size();
        if (size == 1) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        int i2 = (this.s * size) + (this.w * (size - 1)) + (this.x * 2);
        int i3 = this.p;
        int i4 = S;
        if (i2 > i3 - i4) {
            this.D = false;
            this.F = i4 + Q;
        } else if (this.E) {
            this.D = true;
            this.F = 0;
        }
        if (this.D) {
            C1EKA c1eka2 = new C1EKA(0, 0, "", 0L, false, CollectionsKt__CollectionsKt.emptyList(), new C1EKI(0, 0, 0.0f));
            List<C1EK5> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1EK5(0, FrameType.ADD, c1eka2));
            Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
            c1eka2.LJI = listListOf;
            arrayList.add(c1eka2);
            i = 4;
        }
        C1EK8 c1ek8 = this.f13591J;
        if (c1ek8 != null) {
            c1ek8.LIZLLL(i);
        }
        return arrayList;
    }

    public final void LLLLLL(RecyclerView recyclerView, boolean z) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.B = z;
        TrimTrackScrollerHelper trimTrackScrollerHelper = this.M;
        trimTrackScrollerHelper.getClass();
        trimTrackScrollerHelper.i = z;
        if (z) {
            recyclerView.addOnScrollListener(trimTrackScrollerHelper.n);
        } else {
            recyclerView.removeOnScrollListener(trimTrackScrollerHelper.n);
        }
    }

    public final void LLLLLLL(C1EK9 c1ek9, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1EK5 c1ek5;
        C1EKA c1eka;
        boolean z;
        int i2;
        List<C1EK5> list;
        ViewGroup.LayoutParams layoutParams = c1ek9.itemView.getLayoutParams();
        FrameType frameType = null;
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null || (c1ek5 = c1ek9.c) == null) {
            return;
        }
        C1EKE c1eke = c1ek5.LIZJ;
        if (c1eke instanceof C1EKA) {
            c1eka = (C1EKA) c1eke;
        } else {
            c1eka = null;
        }
        if (c1eka != null && (list = c1eka.LJI) != null && c1ek5.LIZ + 1 == list.size()) {
            z = true;
        } else {
            z = false;
        }
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        if (i == 0) {
            int i3 = this.y + this.x;
            marginLayoutParams.leftMargin = i3;
            if (this.B && i3 < (i2 = this.f13593t)) {
                marginLayoutParams.leftMargin = i2;
            }
        }
        if (i == this.c - 1) {
            marginLayoutParams.rightMargin = this.y + this.x;
            if (!this.D && this.E) {
                marginLayoutParams.rightMargin = this.F;
            }
            if (this.B) {
                int i4 = marginLayoutParams.rightMargin;
                int i5 = this.f13593t;
                if (i4 < i5) {
                    marginLayoutParams.rightMargin = i5;
                    return;
                }
                return;
            }
            return;
        }
        C1EK5 c1ek52 = c1ek9.c;
        if (c1ek52 != null) {
            frameType = c1ek52.LIZIZ;
        }
        if (frameType != FrameType.COVER && !z) {
            return;
        }
        marginLayoutParams.rightMargin = this.w;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        String string;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d440e, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.1EKH
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1EKK
                {
                    super(1000L);
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    C1EK8 c1ek8 = this.d.f13591J;
                    if (c1ek8 != null) {
                        c1ek8.LJ();
                    }
                }
            });
            View view = viewHolder.itemView;
            try {
                string = this.n.getResources().getString(R.string.__res_0x7f110821);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.uni35", "ocvhol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                string = "添加素材";
            }
            view.setContentDescription(string);
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1473905j4.LIZIZ(itemView);
            return viewHolder;
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
        C1EK9 c1ek9 = (C1EK9) viewHolderOnCreateViewHolder;
        TextView textView = new TextView(c1ek9.itemView.getContext());
        textView.setId(R.id._0bg_res_0x7f0aab9e);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter.decorateFrameItem()");
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setShadowLayer(C0SW1.LIZ(2.0f), 0.0f, C0SW1.LIZ(1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1ek9.itemView.getContext().getResources(), R.color.__res_0x7f061b4d));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C0SW1.LIZ(14.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = C0SW1.LIZ(7.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        c1ek9.a.addView(textView);
        return viewHolderOnCreateViewHolder;
    }

    public UnifyVideoTrackAdapter(Context context, CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.n = context;
        this.o = z;
        int iLIZJ = C0SW1.LIZJ(context);
        this.p = iLIZJ;
        this.q = C0SW1.LIZ(8.0f);
        TrimEditPanelScene.w.getClass();
        this.r = TrimEditPanelScene.z;
        this.s = TrimEditPanelScene.y;
        int iLIZ = C0SW1.LIZ(60.0f);
        this.f13593t = iLIZ;
        int i = iLIZJ - (iLIZ * 2);
        this.u = i;
        this.v = i / 8;
        this.x = C0SW1.LIZ(16.0f);
        this.E = true;
        this.G = new C0OEG();
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(183));
        TrimTrackScrollerHelper trimTrackScrollerHelper = new TrimTrackScrollerHelper(this);
        trimTrackScrollerHelper.d = iLIZJ / 4;
        trimTrackScrollerHelper.h = new ALambdaS933S0100000_49(this, 280);
        this.M = trimTrackScrollerHelper;
        this.N = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter$dragHelper$1
            public final DefaultItemAnimator LIZJ = new DefaultItemAnimator();
            public Integer LIZLLL;
            public Integer LJ;

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final float getMoveThreshold(RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return 0.5f;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i2) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            {
                new C0OEG();
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if (viewHolder instanceof C1EKH) {
                    return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
                }
                return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i2) {
                Integer numValueOf;
                super.onSelectedChanged(viewHolder, i2);
                int adapterPosition = 0;
                if (i2 != 0) {
                    if (i2 == 2) {
                        RecyclerView recyclerView = this.LJFF.b;
                        if (recyclerView != null) {
                            recyclerView.setItemAnimator(this.LIZJ);
                        }
                        if (viewHolder != null) {
                            numValueOf = Integer.valueOf(viewHolder.getAdapterPosition());
                        } else {
                            numValueOf = null;
                        }
                        this.LIZLLL = numValueOf;
                        this.LJ = numValueOf;
                        C1EK8 c1ek8 = this.LJFF.f13591J;
                        if (c1ek8 != null) {
                            if (viewHolder != null) {
                                adapterPosition = viewHolder.getAdapterPosition();
                            }
                            c1ek8.LIZ(adapterPosition);
                        }
                        this.LJFF.G.a = null;
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView2 = this.LJFF.b;
                if (recyclerView2 != null) {
                    recyclerView2.setItemAnimator(null);
                }
                Integer num = this.LIZLLL;
                if (num != null) {
                    UnifyVideoTrackAdapter unifyVideoTrackAdapter = this.LJFF;
                    int iIntValue = num.intValue();
                    Integer num2 = this.LJ;
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        unifyVideoTrackAdapter.G.a = Integer.valueOf(iIntValue2);
                        ALambdaS23S0102000_49 aLambdaS23S0102000_49 = new ALambdaS23S0102000_49(unifyVideoTrackAdapter, iIntValue2, iIntValue, 0);
                        RecyclerView recyclerView3 = unifyVideoTrackAdapter.b;
                        if (recyclerView3 != null && recyclerView3.isComputingLayout()) {
                            RecyclerView recyclerView4 = unifyVideoTrackAdapter.b;
                            if (recyclerView4 != null) {
                                TimonTransmit.android_view_View_post(recyclerView4, new Runnable(aLambdaS23S0102000_49) { // from class: X.1EKG
                                    public CallbackRunnable _d_p;
                                    public final /* synthetic */ Function0 a;

                                    {
                                        Intrinsics.checkNotNullParameter(aLambdaS23S0102000_49, "function");
                                        this.a = aLambdaS23S0102000_49;
                                    }

                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.a.invoke();
                                    }
                                });
                            }
                        } else {
                            aLambdaS23S0102000_49.invoke();
                        }
                    }
                }
                C1EK8 c1ek82 = this.LJFF.f13591J;
                if (c1ek82 == null) {
                    return;
                }
                c1ek82.LIZIZ();
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                if ((target instanceof C1EKH) || this.LJFF.K) {
                    return false;
                }
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                Collections.swap(this.LJFF.a, adapterPosition, adapterPosition2);
                this.LJFF.notifyItemMoved(adapterPosition, adapterPosition2);
                this.LJFF.notifyItemChanged(adapterPosition, "update_margin");
                this.LJFF.notifyItemChanged(adapterPosition2, "update_margin");
                this.LJ = Integer.valueOf(adapterPosition2);
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder selected, List<RecyclerView.ViewHolder> dropTargets, int i2, int i3) {
                Intrinsics.checkNotNullParameter(selected, "selected");
                Intrinsics.checkNotNullParameter(dropTargets, "dropTargets");
                return (RecyclerView.ViewHolder) CollectionsKt___CollectionsKt.getOrNull(dropTargets, 0);
            }
        });
        this.f13592O = "UnifyVideoTrackAdapter";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Object obj;
        C1758390vkY c1758390vkY;
        String str;
        C1758390vkY c1758390vkY2;
        String str2;
        Integer num;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if (holder instanceof C1EK9) {
            C1EK9 c1ek9 = (C1EK9) holder;
            FrameType frameType = null;
            if (payloads.isEmpty()) {
                LLLLLLL(c1ek9, i);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1ek9.a, R.id._0bg_res_0x7f0aab9e);
                textView.setVisibility(4);
                C1EK5 c1ek5 = c1ek9.c;
                if (c1ek5 != null) {
                    frameType = c1ek5.LIZIZ;
                }
                if (frameType == FrameType.COVER) {
                    if (c1ek5 != null && (num = c1ek5.LIZLLL) != null) {
                        c1ek9.b.getLayoutParams().width = num.intValue();
                    }
                    c1ek9.b.LIZIZ(this.q, FrameItemView.RoundCorner.FULL);
                    C1EK5 c1ek52 = c1ek9.c;
                    if (c1ek52 != null && (c1758390vkY2 = c1ek52.LJFF) != null && (str2 = c1758390vkY2.LIZIZ) != null) {
                        textView.setVisibility(0);
                        textView.setText(str2);
                        return;
                    } else {
                        textView.setVisibility(4);
                        return;
                    }
                }
                return;
            }
            Iterator<T> it = payloads.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                boolean z = next instanceof String;
                if (z) {
                    obj = next;
                } else {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "update_margin")) {
                    LLLLLLL(c1ek9, i);
                } else {
                    if (!z) {
                        next = null;
                    }
                    if (Intrinsics.areEqual(next, "update_time_tag")) {
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1ek9.a, R.id._0bg_res_0x7f0aab9e);
                        if (!this.B && !this.A) {
                            C1EK5 c1ek53 = c1ek9.c;
                            if (c1ek53 != null && (c1758390vkY = c1ek53.LJFF) != null && (str = c1758390vkY.LIZIZ) != null) {
                                textView2.setVisibility(0);
                                textView2.setText(str);
                            } else {
                                textView2.setVisibility(4);
                            }
                        } else {
                            textView2.setVisibility(4);
                        }
                    }
                }
            }
        }
    }
}
