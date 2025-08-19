package com.ss.android.ugc.aweme.concatadapter;

import X.C20300914Ou;
import X.C2285281EQh;
import X.C2285291EQi;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ConcatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C2285281EQh a;

    /* loaded from: classes13.dex */
    public static final class Config {
        public static final Config LIZIZ = new Config(StableIdMode.NO_STABLE_IDS);
        public final StableIdMode LIZ;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class StableIdMode {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ StableIdMode[] $VALUES;
            public static final StableIdMode ISOLATED_STABLE_IDS;
            public static final StableIdMode NO_STABLE_IDS;
            public static final StableIdMode SHARED_STABLE_IDS;

            public static EnumEntries<StableIdMode> getEntries() {
                return $ENTRIES;
            }

            public static StableIdMode[] values() {
                return (StableIdMode[]) $VALUES.clone();
            }

            static {
                StableIdMode stableIdMode = new StableIdMode("NO_STABLE_IDS", 0);
                NO_STABLE_IDS = stableIdMode;
                StableIdMode stableIdMode2 = new StableIdMode("ISOLATED_STABLE_IDS", 1);
                ISOLATED_STABLE_IDS = stableIdMode2;
                StableIdMode stableIdMode3 = new StableIdMode("SHARED_STABLE_IDS", 2);
                SHARED_STABLE_IDS = stableIdMode3;
                StableIdMode[] stableIdModeArr = {stableIdMode, stableIdMode2, stableIdMode3};
                $VALUES = stableIdModeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(stableIdModeArr);
            }

            public static StableIdMode valueOf(String str) {
                return (StableIdMode) Enum.valueOf(StableIdMode.class, str);
            }

            public StableIdMode(String str, int i) {
            }
        }

        public Config(StableIdMode stableIdMode) {
            this.LIZ = stableIdMode;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        Iterator it = ((ArrayList) this.a.LIZIZ).iterator();
        int i = 0;
        while (it.hasNext()) {
            C2285291EQi c2285291EQi = (C2285291EQi) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getItemCount: adapter=");
            sb.append(c2285291EQi.LIZ.getClass().getName());
            sb.append(", wrapper.cachedItemCount=");
            sb.append(c2285291EQi.LIZJ);
            RelationLog.i("ConcatAdapterController", StringBuilderCache.release(sb));
            i += c2285291EQi.LIZJ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getItemCount: total=");
        sb2.append(i);
        RelationLog.i("ConcatAdapterController", StringBuilderCache.release(sb2));
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    public final void LLLLIL(RecyclerView.Adapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        c2285281EQh.LIZ(((ArrayList) c2285281EQh.LIZIZ).size(), adapter);
    }

    public final Pair<RecyclerView.Adapter<RecyclerView.ViewHolder>, Integer> LLLLJI(int i) {
        C20300914Ou c20300914OuLIZJ = this.a.LIZJ(i);
        return new Pair<>(c20300914OuLIZJ.LIZ.LIZ, Integer.valueOf(c20300914OuLIZJ.LIZIZ));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        C20300914Ou c20300914OuLIZJ = this.a.LIZJ(i);
        C2285291EQi c2285291EQi = c20300914OuLIZJ.LIZ;
        return c2285291EQi.LJ.LIZ(c2285291EQi.LIZ.getItemId(c20300914OuLIZJ.LIZIZ));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C20300914Ou c20300914OuLIZJ = this.a.LIZJ(i);
        C2285291EQi c2285291EQi = c20300914OuLIZJ.LIZ;
        return c2285291EQi.LIZLLL.LIZ(c2285291EQi.LIZ.getItemViewType(c20300914OuLIZJ.LIZIZ));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        c2285281EQh.LIZLLL(holder).LIZ.onViewAttachedToWindow(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        c2285281EQh.LIZLLL(holder).LIZ.onViewDetachedFromWindow(holder);
    }

    public final int LLLLL(RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        Iterator it = ((ArrayList) c2285281EQh.LIZIZ).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(((C2285291EQi) it.next()).LIZ, adapter)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        C2285291EQi c2285291EQi = c2285281EQh.LIZLLL.get(holder);
        if (c2285291EQi != null) {
            boolean zOnFailedToRecycleView = c2285291EQi.LIZ.onFailedToRecycleView(holder);
            c2285281EQh.LIZLLL.remove(holder);
            return zOnFailedToRecycleView;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find wrapper for ");
        sb.append(holder);
        sb.append(", seems like it is not bound by this adapter: ");
        sb.append(c2285281EQh);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        C2285291EQi c2285291EQi = c2285281EQh.LIZLLL.get(holder);
        if (c2285291EQi != null) {
            c2285291EQi.LIZ.onViewRecycled(holder);
            c2285281EQh.LIZLLL.remove(holder);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find wrapper for ");
        sb.append(holder);
        sb.append(", seems like it is not bound by this adapter: ");
        sb.append(c2285281EQh);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final boolean LLLLLIL(RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        int iLJ = c2285281EQh.LJ(adapter);
        if (iLJ == -1) {
            return false;
        }
        C2285291EQi c2285291EQi = (C2285291EQi) ((ArrayList) c2285281EQh.LIZIZ).get(iLJ);
        int iLIZIZ = c2285281EQh.LIZIZ(c2285291EQi);
        ((ArrayList) c2285281EQh.LIZIZ).remove(iLJ);
        c2285281EQh.LIZ.notifyItemRangeRemoved(iLIZIZ, c2285291EQi.LIZJ);
        Iterator it = ((ArrayList) c2285281EQh.LIZJ).iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = (RecyclerView) ((Reference) it.next()).get();
            if (recyclerView != null) {
                adapter.onDetachedFromRecyclerView(recyclerView);
            }
        }
        c2285291EQi.LIZ.unregisterAdapterDataObserver(c2285291EQi.LJFF);
        c2285291EQi.LIZLLL.dispose();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        Iterator it = ((ArrayList) c2285281EQh.LIZJ).iterator();
        while (it.hasNext()) {
            if (((Reference) it.next()).get() == recyclerView) {
                return;
            }
        }
        ((ArrayList) c2285281EQh.LIZJ).add(new WeakReference(recyclerView));
        Iterator it2 = ((ArrayList) c2285281EQh.LIZIZ).iterator();
        while (it2.hasNext()) {
            ((C2285291EQi) it2.next()).LIZ.onAttachedToRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        int size = ((ArrayList) c2285281EQh.LIZJ).size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                Reference reference = (Reference) ((ArrayList) c2285281EQh.LIZJ).get(size);
                if (reference.get() == null) {
                    ((ArrayList) c2285281EQh.LIZJ).remove(size);
                } else if (reference.get() == recyclerView) {
                    ((ArrayList) c2285281EQh.LIZJ).remove(size);
                    break;
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        Iterator it = ((ArrayList) c2285281EQh.LIZIZ).iterator();
        while (it.hasNext()) {
            ((C2285291EQi) it.next()).LIZ.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public ConcatAdapter(Config config, RecyclerView.Adapter<? extends RecyclerView.ViewHolder>... adapters) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adapters, "adapters");
        this.a = new C2285281EQh(this, config);
        for (RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter : adapters) {
            LLLLIL(adapter);
        }
        super.setHasStableIds(this.a.LJFF != Config.StableIdMode.NO_STABLE_IDS);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        C20300914Ou c20300914OuLIZJ = c2285281EQh.LIZJ(i);
        c2285281EQh.LIZLLL.put(holder, c20300914OuLIZJ.LIZ);
        C2285291EQi c2285291EQi = c20300914OuLIZJ.LIZ;
        int i2 = c20300914OuLIZJ.LIZIZ;
        c2285291EQi.getClass();
        c2285291EQi.LIZ.onBindViewHolder(holder, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        C2285291EQi c2285291EQiLIZ = c2285281EQh.LJ.LIZ(i);
        c2285291EQiLIZ.getClass();
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = c2285291EQiLIZ.LIZ.onCreateViewHolder(parent, c2285291EQiLIZ.LIZLLL.LIZIZ(i));
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
        return viewHolderOnCreateViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        C2285281EQh c2285281EQh = this.a;
        c2285281EQh.getClass();
        C20300914Ou c20300914OuLIZJ = c2285281EQh.LIZJ(i);
        c2285281EQh.LIZLLL.put(holder, c20300914OuLIZJ.LIZ);
        C2285291EQi c2285291EQi = c20300914OuLIZJ.LIZ;
        int i2 = c20300914OuLIZJ.LIZIZ;
        c2285291EQi.getClass();
        c2285291EQi.LIZ.onBindViewHolder(holder, i2, payloads);
    }
}
