package com.bytedance.android.shopping.anchorv3.commentv2.taglist.singlerowtag;

import X.C0QT7;
import X.C11KZ;
import X.C15PC;
import X.C15PS;
import X.C15PZ;
import X.C15RA;
import X.C20557015Ph;
import X.C20557115Pi;
import X.C20557415Pl;
import X.C357840Dtj;
import X.InterfaceC20557315Pk;
import Y.AObjectS179S0100000_42;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.singlerowtag.SingleRowTagUI;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class SingleRowTagUI extends BaseCommentUI<C20557015Ph, C20557115Pi> implements C11KZ {
    public RecyclerView j;
    public int o;
    public boolean r;
    public final C20557415Pl k = new C20557415Pl(new C0QT7() { // from class: X.15Pm
        @Override // X.C0QT7
        public final void LIZ(StatTagItem statTagItem, int i) {
            C15Q7 c15q7LJIL;
            StatTagItem statTagItem2;
            StatTagItem statTagItem3;
            CommentViewModelV2 commentViewModelV2LJI;
            boolean z;
            String strLJJJJIZL;
            Map map;
            C15Q7 c15q7LJIL2;
            Map<String, String> map2;
            C15Q7 c15q7LJIL3;
            StatTagItem statTagItem4;
            StatTagItem statTagItem5 = statTagItem;
            if (statTagItem5 != null) {
                SingleRowTagUI singleRowTagUI = this.LIZ;
                CommentViewModelV2 commentViewModelV2 = singleRowTagUI.f;
                if (commentViewModelV2 == null || (c15q7LJIL3 = commentViewModelV2.LJIL()) == null || (statTagItem4 = c15q7LJIL3.LIZIZ) == null || statTagItem5.getId() != statTagItem4.getId()) {
                    C20557415Pl c20557415Pl = singleRowTagUI.k;
                    c20557415Pl.c = statTagItem5;
                    c20557415Pl.notifyDataSetChanged();
                }
                CommentViewModelV2 commentViewModelV22 = singleRowTagUI.f;
                if (commentViewModelV22 != null && (map2 = commentViewModelV22.q) != null && (!map2.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = singleRowTagUI.e;
                CommentViewModelV2 commentViewModelV23 = singleRowTagUI.f;
                if (commentViewModelV23 == null || (strLJJJJIZL = commentViewModelV23.LJJJJIZL()) == null) {
                    strLJJJJIZL = "";
                }
                CommentViewModelV2 commentViewModelV24 = singleRowTagUI.f;
                if (commentViewModelV24 == null || (c15q7LJIL2 = commentViewModelV24.LJIL()) == null || (map = c15q7LJIL2.LJII) == null) {
                    map = new HashMap();
                }
                C20557615Pn.LIZ(statTagItem5, i, context, z, "2", strLJJJJIZL, map);
            }
            BaseCommentLogic baseCommentLogic = this.LIZ.b;
            if (baseCommentLogic != null) {
                if (statTagItem5 == null) {
                    statTagItem5 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                }
                CommentViewModelV2 commentViewModelV2LJI2 = baseCommentLogic.LJI();
                if (commentViewModelV2LJI2 != null && (c15q7LJIL = commentViewModelV2LJI2.LJIL()) != null) {
                    StatTagItem statTagItem6 = c15q7LJIL.LIZIZ;
                    if (statTagItem6.getId() == statTagItem5.getId() && Intrinsics.areEqual(statTagItem6.getName(), statTagItem5.getName())) {
                        statTagItem2 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                        statTagItem2.setStat(false);
                    } else {
                        statTagItem2 = statTagItem5;
                    }
                    c15q7LJIL.LIZIZ = statTagItem2;
                    CommentViewModelV2 commentViewModelV2LJI3 = baseCommentLogic.LJI();
                    if (commentViewModelV2LJI3 != null) {
                        commentViewModelV2LJI3.LJJJJL(c15q7LJIL);
                    }
                    CommentViewModelV2 commentViewModelV2LJI4 = baseCommentLogic.LJI();
                    if (commentViewModelV2LJI4 != null && commentViewModelV2LJI4.f7013m && (commentViewModelV2LJI = baseCommentLogic.LJI()) != null) {
                        commentViewModelV2LJI.f7013m = false;
                    }
                    CommentViewModelV2 commentViewModelV2LJI5 = baseCommentLogic.LJI();
                    if (commentViewModelV2LJI5 != null) {
                        CommentViewModelV2 commentViewModelV2LJI6 = baseCommentLogic.LJI();
                        if (commentViewModelV2LJI6 == null || (statTagItem3 = commentViewModelV2LJI6.i) == null) {
                            statTagItem3 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                        }
                        CommentRefreshFrom commentRefreshFrom = CommentRefreshFrom.TAG_CHANGED;
                        CommentRefreshFrom.monitorInteractionStart$default(commentRefreshFrom, statTagItem5, false, 2, null);
                        commentViewModelV2LJI5.LJJIIZI(statTagItem3, statTagItem2, false, commentRefreshFrom, null);
                    }
                }
            }
        }
    });
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 45));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7019m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 44));
    public boolean n = true;
    public final int p = C357840Dtj.LIZIZ(817);
    public final boolean q = true;

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C20557015Ph(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.15Pj] */
    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        RecyclerView recyclerView;
        super.onCreate();
        View view = this.d;
        if (view instanceof RecyclerView) {
            recyclerView = (RecyclerView) view;
        } else {
            recyclerView = null;
        }
        this.j = recyclerView;
        Context context = this.e;
        if (context != null) {
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            }
            C20557415Pl c20557415Pl = this.k;
            RecyclerView recyclerView2 = this.j;
            CommentViewModelV2 commentViewModelV2 = this.f;
            c20557415Pl.d = recyclerView2;
            c20557415Pl.e = commentViewModelV2;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c20557415Pl);
            }
        }
        C15PZ c15pz = (C15PZ) this.l.getValue();
        if (c15pz != 0) {
            c15pz.LJIIIIZZ(new InterfaceC20557315Pk() { // from class: X.15Pj
                @Override // X.InterfaceC20557315Pk
                public final void LIZ(boolean z) {
                    SingleRowTagUI singleRowTagUI = this.LIZ;
                    if (!singleRowTagUI.n && z) {
                        singleRowTagUI.LJJLIIIIJ(false);
                    }
                    this.LIZ.n = z;
                }
            });
        }
        C15PS c15ps = (C15PS) this.f7019m.getValue();
        if (c15ps != null) {
            c15ps.LJJIFFI(new C15RA() { // from class: X.15Pf
                @Override // X.C15RA
                public final void LIZIZ(int i) {
                }

                @Override // X.C15RA
                public final void LIZ(int i) {
                    this.LIZ.o = i;
                }

                @Override // X.C15RA
                public final void LIZJ(boolean z) {
                    boolean z2;
                    RecyclerView recyclerView3 = this.LIZ.j;
                    if (recyclerView3 != null && recyclerView3.getVisibility() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (this.LIZ.k.LLLLIL().isEmpty()) {
                        this.LIZ.LJJLIIIIJ(false);
                        return;
                    }
                    if (z2) {
                        if (z) {
                            this.LIZ.LJJLIIIIJ(false);
                        }
                    } else if (!z) {
                        SingleRowTagUI singleRowTagUI = this.LIZ;
                        if (singleRowTagUI.o > singleRowTagUI.p) {
                            singleRowTagUI.LJJLIIIIJ(true);
                        }
                    }
                }
            });
        }
        LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.taglist.singlerowtag.SingleRowTagUI.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20557015Ph) obj).LIZ;
            }
        }).observe(this, new AObjectS179S0100000_42(this, 39));
    }

    public final void LJJLIIIIJ(final boolean z) {
        final RecyclerView recyclerView;
        float f;
        float f2;
        float f3;
        if (this.r) {
            return;
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null && recyclerView2.getVisibility() == 0 && z) {
            return;
        }
        RecyclerView recyclerView3 = this.j;
        if ((recyclerView3 != null && recyclerView3.getVisibility() == 8 && !z) || (recyclerView = this.j) == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        float f4 = 0.0f;
        if (z) {
            f = -UIUtils.dip2Px(this.e, 48.0f);
            f2 = 0.0f;
        } else {
            f = 0.0f;
            f2 = -UIUtils.dip2Px(this.e, 48.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, "translationY", f, f2);
        objectAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.15Pg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    recyclerView.setVisibility(8);
                }
                this.r = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                final LinearLayoutManager linearLayoutManager;
                CommentViewModelV2 commentViewModelV2;
                C15Q7 c15q7LJIL;
                StatTagItem statTagItem;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    recyclerView.setVisibility(0);
                    SingleRowTagUI singleRowTagUI = this;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (singleRowTagUI.q && (commentViewModelV2 = singleRowTagUI.f) != null && (c15q7LJIL = commentViewModelV2.LJIL()) != null && (statTagItem = c15q7LJIL.LIZIZ) != null) {
                        C20557415Pl c20557415Pl = this.k;
                        c20557415Pl.getClass();
                        c20557415Pl.c = statTagItem;
                        c20557415Pl.notifyDataSetChanged();
                    }
                    C20557415Pl c20557415Pl2 = this.k;
                    StatTagItem statTagItem2 = c20557415Pl2.c;
                    if (statTagItem2 != null && !statTagItem2.isStat() && statTagItem2.getId() != -1) {
                        Iterator<StatTagItem> it = c20557415Pl2.LLLLIL().iterator();
                        final int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                StatTagItem next = it.next();
                                if (!next.isStat() && next.getId() == statTagItem2.getId()) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if (i < c20557415Pl2.LLLLIL().size()) {
                            RecyclerView recyclerView4 = c20557415Pl2.d;
                            if (recyclerView4 != null) {
                                layoutManager = recyclerView4.getLayoutManager();
                            }
                            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                                if (i >= iFindFirstCompletelyVisibleItemPosition && i <= iFindLastCompletelyVisibleItemPosition) {
                                    RecyclerView recyclerView5 = c20557415Pl2.d;
                                    if (recyclerView5 != null) {
                                        TimonTransmit.android_view_View_post(recyclerView5, new Runnable() { // from class: X.0D22
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i);
                                                if (viewFindViewByPosition != null) {
                                                    int screenWidth = ScreenUtil.INSTANCE.getScreenWidth() / 2;
                                                    if (Math.abs((viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2)) - screenWidth) > C357840Dtj.LIZIZ(4)) {
                                                        linearLayoutManager.scrollToPositionWithOffset(i, screenWidth - (viewFindViewByPosition.getWidth() / 2));
                                                    }
                                                }
                                            }
                                        });
                                    }
                                } else {
                                    linearLayoutManager.scrollToPositionWithOffset(i, 0);
                                    RecyclerView recyclerView6 = c20557415Pl2.d;
                                    if (recyclerView6 != null) {
                                        TimonTransmit.android_view_View_post(recyclerView6, new Runnable() { // from class: X.0D22
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i);
                                                if (viewFindViewByPosition != null) {
                                                    int screenWidth = ScreenUtil.INSTANCE.getScreenWidth() / 2;
                                                    if (Math.abs((viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2)) - screenWidth) > C357840Dtj.LIZIZ(4)) {
                                                        linearLayoutManager.scrollToPositionWithOffset(i, screenWidth - (viewFindViewByPosition.getWidth() / 2));
                                                    }
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    }
                }
                this.r = true;
            }
        });
        if (z) {
            f3 = 0.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(recyclerView, "alpha", f3, f4);
        objectAnimatorOfFloat2.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
