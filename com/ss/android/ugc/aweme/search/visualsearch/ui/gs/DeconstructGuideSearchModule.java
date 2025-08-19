package com.ss.android.ugc.aweme.search.visualsearch.ui.gs;

import X.C03EV;
import X.C0ZHL;
import X.C1189990gxm;
import X.C1190080gxv;
import X.C850710XIs;
import X.C881040YaZ;
import X.InterfaceC1189960gxj;
import X.InterfaceC883580Yef;
import X.InterfaceC899590ZAs;
import android.graphics.Rect;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.model.ResultPageConfig;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DeconstructGuideSearchModule extends BaseModule implements InterfaceC883580Yef {
    public DuxTextView d;
    public C1189990gxm e;
    public RecyclerView f;
    public C1190080gxv g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1051));

    @Override // X.InterfaceC883580Yef
    public final void M(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final List<DeconstructEntity> I0() {
        return (List) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C1189990gxm c1189990gxm;
        VisualTextSearchEnterParams visualTextSearchEnterParams;
        ResultPageConfig resultPageConfig;
        Integer numValueOf;
        InterfaceC1189960gxj interfaceC1189960gxj;
        Object next;
        final FragmentActivity fragmentActivity;
        final DeconstructEntity deconstructEntityYk1;
        MutableLiveData<DeconstructEntity> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.e = C881040YaZ.LIZ(moduleContext.LIZJ);
        List<DeconstructEntity> listI0 = I0();
        if (listI0 != null && !listI0.isEmpty() && (c1189990gxm = this.e) != null && (visualTextSearchEnterParams = c1189990gxm.a) != null && (resultPageConfig = visualTextSearchEnterParams.getResultPageConfig()) != null && resultPageConfig.getShowGuideSearch()) {
            DuxTextView duxTextView = new DuxTextView(moduleContext.LIZ, null, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new LinearLayout.LayoutParams(-1, (int) C850710XIs.LIZIZ(30)));
            duxTextView.setTextSize(12.0f);
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(moduleContext.LIZ, R.color.__res_0x7f060198));
            int iLIZIZ = (int) C850710XIs.LIZIZ(16);
            duxTextView.setPadding(iLIZIZ, (int) C850710XIs.LIZIZ(12), iLIZIZ, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("解析到");
            List<DeconstructEntity> listI02 = I0();
            Object obj = null;
            if (listI02 != null) {
                numValueOf = Integer.valueOf(listI02.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append("类感兴趣的内容");
            duxTextView.setText(StringBuilderCache.release(sb));
            this.d = duxTextView;
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
                C1189990gxm c1189990gxm2 = this.e;
                if (c1189990gxm2 != null && (mutableLiveData = c1189990gxm2.f) != null) {
                    mutableLiveData.observe(fragmentActivity, new C03EV(new ALambdaS499S0200000_26(this, fragmentActivity, 98)));
                }
                RecyclerView recyclerView = new RecyclerView(fragmentActivity);
                recyclerView.setPadding(0, (int) C850710XIs.LIZIZ(12), 0, (int) C850710XIs.LIZIZ(12));
                this.f = recyclerView;
                recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity, 0, false));
                C1190080gxv c1190080gxv = new C1190080gxv();
                this.g = c1190080gxv;
                RecyclerView recyclerView2 = this.f;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(c1190080gxv);
                }
                RecyclerView recyclerView3 = this.f;
                if (recyclerView3 != null) {
                    final int iLIZIZ2 = (int) C850710XIs.LIZIZ(8);
                    final int iLIZIZ3 = (int) C850710XIs.LIZIZ(16);
                    recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ2, iLIZIZ3) { // from class: X.05Sx
                        public final int a;
                        public final int b;

                        {
                            this.a = iLIZIZ2;
                            this.b = iLIZIZ3;
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                            int itemCount;
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            super.getItemOffsets(outRect, view, parent, state);
                            int childAdapterPosition = parent.getChildAdapterPosition(view);
                            int i = this.a;
                            outRect.left = i / 2;
                            outRect.right = i / 2;
                            if (childAdapterPosition == 0) {
                                outRect.left = this.b;
                                return;
                            }
                            RecyclerView.Adapter adapter = parent.getAdapter();
                            if (adapter != null) {
                                itemCount = adapter.getItemCount();
                            } else {
                                itemCount = 0;
                            }
                            if (childAdapterPosition != itemCount - 1) {
                                return;
                            }
                            outRect.right = this.b;
                        }
                    });
                }
                List<DeconstructEntity> listI03 = I0();
                if (listI03 != null) {
                    C1190080gxv c1190080gxv2 = this.g;
                    if (c1190080gxv2 != null) {
                        ((ArrayList) c1190080gxv2.a).clear();
                        ((ArrayList) c1190080gxv2.a).addAll(listI03);
                        c1190080gxv2.notifyDataSetChanged();
                    }
                    C1189990gxm c1189990gxm3 = this.e;
                    if (c1189990gxm3 != null) {
                        deconstructEntityYk1 = c1189990gxm3.Yk1();
                        if (deconstructEntityYk1 != null) {
                            deconstructEntityYk1.setSelected(true);
                        }
                    } else {
                        deconstructEntityYk1 = null;
                    }
                    RecyclerView recyclerView4 = this.f;
                    if (recyclerView4 != null) {
                        TimonTransmit.android_view_View_post(recyclerView4, new Runnable() { // from class: X.0gxw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Fragment fragment;
                                List<DeconstructEntity> listI04;
                                C0ZHL c0zhlB02 = this.a.B0();
                                if (c0zhlB02 != null && (fragment = c0zhlB02.LIZIZ) != null && !fragment.isDetached() && !fragmentActivity.isFinishing() && (listI04 = this.a.I0()) != null) {
                                    int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends DeconstructEntity>) listI04, deconstructEntityYk1);
                                    RecyclerView recyclerView5 = this.a.f;
                                    if (recyclerView5 != null) {
                                        recyclerView5.smoothScrollToPosition(iIndexOf);
                                    }
                                }
                            }
                        });
                    }
                }
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                Iterator<T> it = c0zhlB02.LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC899590ZAs) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC899590ZAs) {
                    obj = next;
                }
                InterfaceC899590ZAs interfaceC899590ZAs = (InterfaceC899590ZAs) obj;
                if (interfaceC899590ZAs != null) {
                    DuxTextView duxTextView2 = this.d;
                    if (duxTextView2 != null) {
                        interfaceC899590ZAs.c0(duxTextView2, 21);
                    }
                    RecyclerView recyclerView5 = this.f;
                    if (recyclerView5 != null) {
                        interfaceC899590ZAs.c0(recyclerView5, 4);
                    }
                }
            }
            C1189990gxm c1189990gxm4 = this.e;
            if (c1189990gxm4 != null && (interfaceC1189960gxj = c1189990gxm4.g) != null) {
                interfaceC1189960gxj.LJI();
            }
        }
    }
}
