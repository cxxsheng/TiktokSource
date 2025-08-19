package com.ss.android.ugc.aweme.feed.adapter;

import X.C2287301EYb;
import X.InterfaceC20344614cL;
import android.content.Context;
import android.os.Trace;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewHolderBootPreloadExp;
import com.ss.android.ugc.aweme.preload.ChainStatus;
import com.ss.android.ugc.aweme.preload.ILoaderType;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseViewHolderContextAdapter implements InterfaceC20344614cL {
    public final AbstractFeedAdapter LIZ;
    public final Lazy LIZIZ;

    public abstract void LJI(Map<ILoaderType, Function1<Integer, ChainStatus>> map);

    @Override // X.InterfaceC20344614cL
    public final Context getViewContext() {
        Context mContext = this.LIZ.b;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        return mContext;
    }

    @Override // X.InterfaceC20344614cL
    public final View LIZJ(int i) {
        return this.LIZ.LJJLIIIJL().LJFF(i);
    }

    public BaseViewHolderContextAdapter(AbstractFeedAdapter feedAdapter) {
        Intrinsics.checkNotNullParameter(feedAdapter, "feedAdapter");
        this.LIZ = feedAdapter;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 163));
    }

    @Override // X.InterfaceC20344614cL
    public final View LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VHPreloader createItemView ");
        sb.append(i);
        Trace.beginSection(StringBuilderCache.release(sb));
        View viewPrefetchItemView = this.LIZ.prefetchItemView(i, new FrameLayout(getViewContext()), true);
        Trace.endSection();
        return viewPrefetchItemView;
    }

    @Override // X.InterfaceC20344614cL
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJJLIIIJL().LIZJ(i, view);
    }

    @Override // X.InterfaceC20346414cd
    public final ChainStatus LIZLLL(ILoaderType loadType, int i) {
        ChainStatus chainStatus;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (loadType == ILoaderType.UNDEFINE) {
            return ChainStatus.PASS;
        }
        Function1 function1 = (Function1) ((Map) this.LIZIZ.getValue()).get(loadType);
        if (function1 == null || (chainStatus = (ChainStatus) function1.invoke(Integer.valueOf(i))) == null) {
            return ChainStatus.PASS;
        }
        return chainStatus;
    }

    @Override // X.InterfaceC20344614cL
    public final boolean LJ(int i, View itemView) {
        boolean z;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VHPreloader createViewHolder ");
        sb.append(i);
        Trace.beginSection(StringBuilderCache.release(sb));
        AbstractFeedAdapter abstractFeedAdapter = this.LIZ;
        abstractFeedAdapter.getClass();
        if (abstractFeedAdapter.f9769m.isAdded() && itemView.getTag(R.id.iij) == null) {
            itemView.setTag(R.id.iij, abstractFeedAdapter.LJJJJ(abstractFeedAdapter.getTypeConfigByType(i), itemView, i));
            z = true;
        } else {
            z = false;
        }
        Trace.endSection();
        return z;
    }

    @Override // X.InterfaceC20344614cL
    public final void LJFF(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2287301EYb c2287301EYbLJJLIIIJL = this.LIZ.LJJLIIIJL();
        synchronized (c2287301EYbLJJLIIIJL) {
            List<View> linkedList = c2287301EYbLJJLIIIJL.LJIIJ.get(i);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                c2287301EYbLJJLIIIJL.LJIIJ.put(i, linkedList);
            }
            linkedList.add(view);
            if (ViewHolderBootPreloadExp.LIZIZ().LIZLLL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("------ viewStashSave ");
                sb.append(i);
                sb.append(" ");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(view.getClass().getSimpleName());
                sb2.append(" ");
                sb2.append(view.hashCode());
                sb.append(StringBuilderCache.release(sb2));
                StringBuilderCache.release(sb);
            }
        }
    }
}
