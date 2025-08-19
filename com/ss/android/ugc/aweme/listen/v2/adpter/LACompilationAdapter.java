package com.ss.android.ugc.aweme.listen.v2.adpter;

import X.AbstractC20197913tm;
import X.AnonymousClass0919;
import X.C091B;
import X.C097V;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.v2.adpter.LACompilationAdapter;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS24S0000100_19;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class LACompilationAdapter<T extends C097V> extends AbstractC20197913tm<T> {
    public final Fragment e;
    public List<? extends Object> f;
    public List<? extends Object> g;
    public final AnonymousClass0919 h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.g.size();
    }

    public final int LLLLIL(long j) {
        if (j < 1) {
            return -1;
        }
        return CollectionsKt__CollectionsKt.binarySearch$default(this.g, 0, 0, new ALambdaS24S0000100_19(j, 8), 3, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.g, i);
        if (orNull instanceof Aweme) {
            if (((Aweme) orNull).getAid() != null) {
                return r0.hashCode();
            }
            return 0L;
        }
        if (orNull == CoverPlaceHolder.FIRST) {
            return -1L;
        }
        if (orNull == CoverPlaceHolder.LAST) {
            return -2L;
        }
        return -3L;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0919] */
    public LACompilationAdapter(ListenFeedCompilationItem mixItem, Fragment fragment) {
        Intrinsics.checkNotNullParameter(mixItem, "mixItem");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = fragment;
        this.f = CollectionsKt__CollectionsKt.emptyList();
        this.g = CollectionsKt__CollectionsKt.emptyList();
        this.h = new DiffUtil.Callback(this) { // from class: X.0919
            public final /* synthetic */ LACompilationAdapter<T> a;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.g.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.f.size();
            }

            {
                this.a = this;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Long lValueOf;
                MixStatisStruct mixStatisStruct;
                MixStatisStruct mixStatisStruct2;
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a.f, i);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.a.g, i2);
                if ((orNull instanceof Aweme) && (orNull2 instanceof Aweme)) {
                    if (Intrinsics.areEqual(orNull, orNull2)) {
                        return true;
                    }
                    Aweme aweme = (Aweme) orNull;
                    String aid = aweme.getAid();
                    Long lValueOf2 = null;
                    if (aid == null) {
                        aid = null;
                    }
                    Aweme aweme2 = (Aweme) orNull2;
                    if (Intrinsics.areEqual(aid, aweme2.getAid())) {
                        MixStruct mixInfo = aweme.getMixInfo();
                        if (mixInfo != null && (mixStatisStruct2 = mixInfo.statis) != null) {
                            lValueOf = Long.valueOf(mixStatisStruct2.currentEpisode);
                        } else {
                            lValueOf = null;
                        }
                        MixStruct mixInfo2 = aweme2.getMixInfo();
                        if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null) {
                            lValueOf2 = Long.valueOf(mixStatisStruct.currentEpisode);
                        }
                        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        };
        CompilationFlow compilationFlow = mixItem.i;
        if (compilationFlow != null) {
            compilationFlow.ol1().observe(fragment, new C091B(new ALambdaS513S0200000_40((LACompilationAdapter) this, compilationFlow, (CompilationFlow) 31)));
        }
    }
}
