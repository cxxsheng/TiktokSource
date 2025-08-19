package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B63;
import X.C1B8J;
import X.C550080Lb1;
import X.C901003Xh;
import X.InterfaceC1231840i3H;
import X.InterpolatorC2287511EYw;
import Y.ASListenerS6S0100000_13;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelRefreshStyleOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLTopEntranceSettings;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLTopEntranceResponse;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLTopEntranceComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class MLTopEntranceComponent extends C1B8J implements InterfaceC1231840i3H {
    public MLTopEntranceResponse c;
    public int e;
    public boolean g;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(371));
    public boolean d = true;
    public final float f = C901003Xh.LIZ(58.0f);

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    public final C550080Lb1 LJJIJ() {
        return (C550080Lb1) this.b.getValue();
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MLTopEntranceComponent$requestTopEntranceData$1(this, null), 2, null);
    }

    public final void LJJIIZI(String str) {
        if (((Number) MLTopEntranceSettings.LIZ.getValue()).intValue() == 2) {
            LJJIIJZLJL(str);
            View view = LJJIJ().LIZ;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        RecyclerView recyclerView;
        if (num != null) {
            if (num.intValue() == 3 || num.intValue() == 4) {
                View view = LJJIJ().LIZ;
                int iComputeVerticalScrollOffset = 0;
                if (view != null && view.getVisibility() == 0) {
                    C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
                    if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                        iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                    }
                    if (iComputeVerticalScrollOffset < this.f / 2) {
                        LJJIJ().LIZIZ("default");
                    }
                }
            }
        }
    }

    public final void LJJIIJZLJL(String actionType) {
        SmartRefreshLayout smartRefreshLayout;
        RecyclerView recyclerView;
        if (this.d) {
            this.d = false;
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                final int i = (int) this.f;
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(i) { // from class: X.0i1E
                    public final int a;
                    public int b = 1;

                    {
                        this.a = i;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        boolean z;
                        boolean z2;
                        int iLIZ;
                        StaggeredGridLayoutManager.LayoutParams layoutParams;
                        GridLayoutManager.LayoutParams layoutParams2;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        if (childAdapterPosition == 0) {
                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                            if ((layoutParams3 instanceof GridLayoutManager.LayoutParams) && (layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams3) != null && layoutParams2.getSpanSize() == 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                            if ((layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams4) != null && layoutParams.isFullSpan()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean zLIZ = PageLayoutSetting.LIZ();
                            if (!z && !z2 && !zLIZ) {
                                Lazy lazy = DCPadHelper.LIZ;
                                iLIZ = DCPadHelper.LIZ(parent.getContext());
                            } else {
                                iLIZ = 1;
                            }
                            this.b = iLIZ;
                        } else if (childAdapterPosition < 0) {
                            return;
                        }
                        if (childAdapterPosition < this.b) {
                            outRect.top = this.a;
                        }
                    }
                });
            }
            if (((Number) MLChannelRefreshStyleOpt.LIZIZ.getValue()).intValue() == 1 && (smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ) != null) {
                smartRefreshLayout.H1 = InterpolatorC2287511EYw.LIZJ(58.0f);
            }
            C550080Lb1 c550080Lb1LJJIJ = LJJIJ();
            c550080Lb1LJJIJ.getClass();
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            if (((Number) MLTopEntranceSettings.LIZ.getValue()).intValue() == 2) {
                c550080Lb1LJJIJ.LIZIZ(actionType);
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        View view2;
        final RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILIIL().y31().LJII(new ALambdaS897S0100000_13(this, 584));
        LJIILIIL().y31().LJIIIZ(new ALambdaS897S0100000_13(this, 585));
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0Le7
                public float a;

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
                    int action = e.getAction();
                    if (action != 0) {
                        if (action == 2 && e.getRawY() - this.a > 0.0f && recyclerView.computeVerticalScrollOffset() == 0) {
                            this.LJJIIZI("drag");
                        }
                    } else {
                        this.a = e.getRawY();
                    }
                    this.g = true;
                    return false;
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS6S0100000_13(this, 5));
        }
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        if (smartRefreshLayout != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = LJJIJ().LIZ;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
                C550080Lb1 c550080Lb1LJJIJ = LJJIJ();
                Context context = smartRefreshLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c550080Lb1LJJIJ.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d25c0, smartRefreshLayout, false);
                c550080Lb1LJJIJ.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            ViewParent parent = smartRefreshLayout.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && viewGroup.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) == -1) {
                ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Lazy lazy = MLTopEntranceSettings.LIZ;
                if (((Number) lazy.getValue()).intValue() == 1) {
                    LJJIIJZLJL("default");
                } else if (((Number) lazy.getValue()).intValue() == 2 && (view2 = LJJIJ().LIZ) != null) {
                    view2.setVisibility(8);
                }
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new Runnable() { // from class: X.0LSh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MLTopEntranceComponent mLTopEntranceComponent = this.a;
                        MLTopEntranceResponse mLTopEntranceResponse = mLTopEntranceComponent.c;
                        if (mLTopEntranceResponse != null) {
                            mLTopEntranceComponent.LJJIJ().LIZ(mLTopEntranceResponse);
                        }
                    }
                });
            }
        }
    }
}
