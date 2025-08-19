package com.bytedance.android.shopping.utils.gallery;

import X.C0B5X;
import X.C287060B6v;
import X.C334750Cxa;
import X.C334840Cxj;
import X.C334910Cxq;
import X.InterfaceC333440CvT;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS3S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class HybridViewerDialog extends GalleryViewer {
    public final C334840Cxj bannerIndicator;
    public final Context ctx;
    public int currentIndex;
    public final C334750Cxa hybridAdapter;
    public final C287060B6v mediaTabIndicator;
    public List<String> titles;

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Context getCtx() {
        return this.ctx;
    }

    public final C334750Cxa getHybridAdapter() {
        return this.hybridAdapter;
    }

    public final void setVideoProvider(InterfaceC333440CvT interfaceC333440CvT) {
        this.hybridAdapter.g = interfaceC333440CvT;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        this.currentIndex = i;
        if (this.hybridAdapter.LLLLLIL()) {
            if (i == 0) {
                this.mediaTabIndicator.LIZLLL();
            } else {
                this.mediaTabIndicator.LIZJ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setBanners(List<String> titles) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("");
        Iterator<T> it = titles.iterator();
        while (it.hasNext()) {
            listMutableListOf.add(it.next());
        }
        listMutableListOf.add("");
        this.titles = listMutableListOf;
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C334910Cxq c334910Cxq;
        List<String> list;
        View view;
        super.onTransitionEnd(i);
        if (i == 0) {
            if (this.hybridAdapter.LLLLLIL()) {
                this.mediaTabIndicator.LIZ(getRootContainer());
            }
            final C334840Cxj c334840Cxj = this.bannerIndicator;
            FrameLayout root = getRootContainer();
            List<String> titles = this.titles;
            c334840Cxj.getClass();
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(titles, "titles");
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0ce8, null, false);
            c334840Cxj.LIZIZ = viewInflate;
            RecyclerView.Adapter adapter = null;
            if (viewInflate != null) {
                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lqy);
            } else {
                recyclerView = null;
            }
            c334840Cxj.LIZJ = recyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(root.getContext());
                linearLayoutManager.setOrientation(0);
                recyclerView.setLayoutManager(linearLayoutManager);
                Context context2 = root.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                recyclerView.setAdapter(new C334910Cxq(context2, titles, c334840Cxj.LJI));
                final int i2 = c334840Cxj.LJII;
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(i2) { // from class: X.05TM
                    public final int a;

                    {
                        this.a = i2;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        int itemCount;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view2);
                        RecyclerView.Adapter adapter2 = parent.getAdapter();
                        if (adapter2 != null) {
                            itemCount = adapter2.getItemCount();
                        } else {
                            itemCount = 0;
                        }
                        if (childAdapterPosition == 0) {
                            outRect.left = 0;
                            outRect.right = this.a / 2;
                        } else if (childAdapterPosition == itemCount - 1) {
                            outRect.left = this.a / 2;
                            outRect.right = 0;
                        } else {
                            int i3 = this.a;
                            outRect.left = i3 / 2;
                            outRect.right = i3 / 2;
                        }
                    }
                });
            }
            View view2 = c334840Cxj.LIZIZ;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lqz);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            c334840Cxj.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view3 = c334840Cxj.LIZIZ;
            if (view3 != null) {
                TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0Cxi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        C334840Cxj c334840Cxj2 = c334840Cxj;
                        View view4 = c334840Cxj2.LIZIZ;
                        if (view4 != null) {
                            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                Context context3 = c334840Cxj2.LIZ;
                                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                                marginLayoutParams.topMargin = ((ScreenUtils.getWindowContentHeight((Activity) context3) + c334840Cxj2.LJIIIIZZ) / 2) + C357840Dtj.LIZIZ(36);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                            }
                        }
                    }
                });
            }
            View view4 = c334840Cxj.LIZIZ;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 1;
            root.addView(view4, layoutParams);
            RecyclerView recyclerView2 = c334840Cxj.LIZJ;
            if (recyclerView2 != null) {
                adapter = recyclerView2.getAdapter();
            }
            if ((adapter instanceof C334910Cxq) && (c334910Cxq = (C334910Cxq) adapter) != null && (list = c334910Cxq.b) != null && list.size() > 0 && (view = c334840Cxj.LIZIZ) != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Cxk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C334910Cxq c334910Cxq2;
                        c334840Cxj.getClass();
                        C334840Cxj c334840Cxj2 = c334840Cxj;
                        int i3 = 0 + (c334840Cxj2.LJI / 2);
                        c334840Cxj2.LJFF += i3;
                        RecyclerView recyclerView3 = c334840Cxj2.LIZJ;
                        if (recyclerView3 != null) {
                            recyclerView3.scrollBy(i3, 0);
                        }
                        RecyclerView recyclerView4 = c334840Cxj.LIZJ;
                        RecyclerView.Adapter adapter2 = null;
                        if (recyclerView4 != null) {
                            adapter2 = recyclerView4.getAdapter();
                        }
                        if ((adapter2 instanceof C334910Cxq) && (c334910Cxq2 = (C334910Cxq) adapter2) != null) {
                            c334910Cxq2.LLLLIL(c334840Cxj.LJFF);
                        }
                        RecyclerView recyclerView5 = c334840Cxj.LIZJ;
                        if (recyclerView5 != null) {
                            recyclerView5.setVisibility(0);
                        }
                        View view5 = c334840Cxj.LIZLLL;
                        if (view5 != null) {
                            view5.setVisibility(0);
                        }
                    }
                }, 200L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridViewerDialog(Context ctx, C334750Cxa hybridAdapter) {
        super(ctx, new C334750Cxa());
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(hybridAdapter, "hybridAdapter");
        this.ctx = ctx;
        this.hybridAdapter = hybridAdapter;
        C287060B6v c287060B6v = new C287060B6v();
        this.mediaTabIndicator = c287060B6v;
        this.bannerIndicator = new C334840Cxj(ctx);
        this.titles = CollectionsKt__CollectionsKt.emptyList();
        c287060B6v.LIZLLL = new C0B5X() { // from class: X.0Cxn
            @Override // X.C0B5X
            public final void onSelected(int i) {
                this.LIZ.getPager().smoothScrollToPosition(i);
            }
        };
        c287060B6v.LJ = new ACListenerS40S0100000_2(this, 931);
        getPager().addOnScrollListener(new ASListenerS3S0100000_7(this, 37));
    }
}
