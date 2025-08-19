package com.bytedance.android.shopping.anchorv4.voavhs.guess;

import X.C0CSA;
import X.C332620Cu9;
import X.C334360Cwx;
import X.C334390Cx0;
import X.C334460Cx7;
import X.InterfaceC337720D5r;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4GuessProductVH extends C334360Cwx implements InterfaceC337720D5r {
    public final ViewGroup g;
    public final CompositeDisposable h;
    public final RecyclerView.Adapter<?> i;
    public final RecyclerView j;
    public final LifecycleOwner k;
    public final GULShowManager l;

    /* renamed from: m, reason: collision with root package name */
    public final AnchorV4VM f7062m;
    public final int n;
    public final int o;

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC337720D5r
    public final int J() {
        return this.n;
    }

    @Override // X.InterfaceC337720D5r
    public final int LLLFZ() {
        return this.o;
    }

    @Override // X.C334360Cwx, X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final String k2() {
        int itemCount;
        int adapterPosition = getAdapterPosition();
        RecyclerView.Adapter adapter = this.j.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        int i = (adapterPosition - itemCount) + this.c.g1 + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b8094.c7615.d7024_i");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC337720D5r
    public final void LJJIIZI() {
        C334390Cx0 c334390Cx0;
        C334390Cx0 c334390Cx02;
        C332620Cu9 c332620Cu9;
        View view = this.itemView;
        if (view instanceof C334390Cx0) {
            c334390Cx0 = (C334390Cx0) view;
        } else {
            c334390Cx0 = null;
        }
        if (c334390Cx0 != null) {
            AnchorV3GuessULikeFeedbackView anchorV3GuessULikeFeedbackView = (AnchorV3GuessULikeFeedbackView) c334390Cx0.LIZ(R.id.apn);
            if (anchorV3GuessULikeFeedbackView.v) {
                RecyclerView recyclerView = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView != null) {
                    recyclerView.removeOnScrollListener(anchorV3GuessULikeFeedbackView.f7033t);
                }
                RecyclerView recyclerView2 = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView2 != null) {
                    recyclerView2.removeOnItemTouchListener(anchorV3GuessULikeFeedbackView.u);
                }
                anchorV3GuessULikeFeedbackView.v = false;
            }
        }
        if (((C332620Cu9) getItem()).LIZ() != null) {
            View view2 = this.itemView;
            if ((view2 instanceof C334390Cx0) && (c334390Cx02 = (C334390Cx0) view2) != null && c334390Cx02.i && (c332620Cu9 = c334390Cx02.c) != null && c332620Cu9.LIZ() != null) {
                c334390Cx02.i = false;
                c334390Cx02.h = true;
                C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
                C332620Cu9 c332620Cu92 = c334390Cx02.c;
                Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - c334390Cx02.g);
                c334460Cx7.getClass();
                C334460Cx7.LIZIZ("show_over", c332620Cu92, lValueOf, null);
            }
        }
    }

    @Override // X.InterfaceC337720D5r
    public final void onShow() {
        C334390Cx0 c334390Cx0;
        C334390Cx0 c334390Cx02;
        C332620Cu9 c332620Cu9;
        AdInfoStruct adInfoStructLIZ;
        View view = this.itemView;
        if (view instanceof C334390Cx0) {
            c334390Cx0 = (C334390Cx0) view;
        } else {
            c334390Cx0 = null;
        }
        if (c334390Cx0 != null) {
            AnchorV3GuessULikeFeedbackView anchorV3GuessULikeFeedbackView = (AnchorV3GuessULikeFeedbackView) c334390Cx0.LIZ(R.id.apn);
            if (!anchorV3GuessULikeFeedbackView.v) {
                RecyclerView recyclerView = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView != null) {
                    recyclerView.addOnScrollListener(anchorV3GuessULikeFeedbackView.f7033t);
                }
                RecyclerView recyclerView2 = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView2 != null) {
                    recyclerView2.addOnItemTouchListener(anchorV3GuessULikeFeedbackView.u);
                }
                anchorV3GuessULikeFeedbackView.v = true;
            }
        }
        if (((C332620Cu9) getItem()).LIZ() != null) {
            View view2 = this.itemView;
            if ((view2 instanceof C334390Cx0) && (c334390Cx02 = (C334390Cx0) view2) != null && c334390Cx02.h && (c332620Cu9 = c334390Cx02.c) != null && (adInfoStructLIZ = c332620Cu9.LIZ()) != null) {
                c334390Cx02.h = false;
                c334390Cx02.i = true;
                c334390Cx02.g = SystemClock.elapsedRealtime();
                C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
                C332620Cu9 c332620Cu92 = c334390Cx02.c;
                c334460Cx7.getClass();
                C334460Cx7.LIZIZ("show", c332620Cu92, null, null);
                C334460Cx7.LIZJ("show", adInfoStructLIZ);
            }
        }
    }

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C332620Cu9 c332620Cu9) {
        onBind(c332620Cu9);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c5  */
    @Override // X.C334360Cwx
    /* renamed from: i2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(X.C332620Cu9 r39) {
        /*
            Method dump skipped, instructions count: 1279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.guess.AnchorV4GuessProductVH.onBind(X.0Cu9):void");
    }

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C332620Cu9 c332620Cu9, int i, List list) {
        onBind(c332620Cu9, i, list);
    }

    @Override // X.C334360Cwx
    /* renamed from: j2 */
    public final void onBind(C332620Cu9 item, int i, List<Object> list) {
        C334390Cx0 c334390Cx0;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (list != null && list.contains("hide_feedback")) {
            View view = this.itemView;
            if ((view instanceof C334390Cx0) && (c334390Cx0 = (C334390Cx0) view) != null) {
                ((AnchorV3GuessULikeFeedbackView) c334390Cx0.LIZ(R.id.apn)).H1(c334390Cx0, "4", false);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnchorV4GuessProductVH(ViewGroup viewGroup, VisibleLogManager logManager, CompositeDisposable compositeDisposable, AnchorV4Adapter adapter, RecyclerView recyclerView, LifecycleOwner lifecycleOwner, GULShowManager gulShowManager, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(gulShowManager, "gulShowManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C0CSA c0csa = C334390Cx0.j;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c0csa.getClass();
        super(new C334390Cx0(context), logManager, recyclerView, viewModel);
        this.g = viewGroup;
        this.h = compositeDisposable;
        this.i = adapter;
        this.j = recyclerView;
        this.k = lifecycleOwner;
        this.l = gulShowManager;
        this.f7062m = viewModel;
        this.n = ((int) UIUtils.dip2Px(this.itemView.getContext(), 132.0f)) - ScreenUtils.getStatusBarHeightNew();
        this.o = (int) UIUtils.dip2Px(this.itemView.getContext(), 60.0f);
    }
}
