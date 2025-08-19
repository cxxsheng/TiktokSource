package com.bytedance.jedi.arch.ext.list.differ;

import X.C325830CjC;
import Y.ARunnableS9S0401000_7;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JediAsyncListDiffer<T> {
    public final JediDifferConfig<T> mConfig;
    public List<? extends T> mList;
    public final Executor mMainThreadExecutor;
    public int mMaxScheduledGeneration;
    public final JediListPrefetcher mPrefetcher;
    public final ListUpdateCallback mUpdateCallback;

    public final List<T> getCurrentList() {
        return this.mList;
    }

    public final int getItemCount() {
        return this.mList.size();
    }

    public final T getItem(int i, boolean z) {
        JediListPrefetcher jediListPrefetcher;
        List<? extends T> list = this.mList;
        if (i < list.size() && i >= 0) {
            if (z && (jediListPrefetcher = this.mPrefetcher) != null) {
                jediListPrefetcher.loadAround$ext_list_release(i);
            }
            return list.get(i);
        }
        return null;
    }

    public final void submitList(List<? extends T> newList, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        int i = this.mMaxScheduledGeneration + 1;
        this.mMaxScheduledGeneration = i;
        List<? extends T> list = this.mList;
        if (newList != list) {
            if (newList.isEmpty()) {
                int size = list.size();
                this.mList = CollectionsKt__CollectionsKt.emptyList();
                this.mUpdateCallback.onRemoved(0, size);
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            if (list.isEmpty()) {
                this.mList = newList;
                this.mUpdateCallback.onInserted(0, newList.size());
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            }
            this.mConfig.getBackgroundThreadExecutor$ext_list_release().execute(new ARunnableS9S0401000_7(this, i, list, newList, function0, 0));
        }
    }

    private final void latchList(List<? extends T> list, DiffUtil.DiffResult diffResult, Function0<Unit> function0) {
        this.mList = list;
        diffResult.dispatchUpdatesTo(this.mUpdateCallback);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public JediAsyncListDiffer(ListUpdateCallback mUpdateCallback, JediDifferConfig<T> mConfig, JediListPrefetcher jediListPrefetcher) {
        Intrinsics.checkNotNullParameter(mUpdateCallback, "mUpdateCallback");
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        this.mUpdateCallback = mUpdateCallback;
        this.mConfig = mConfig;
        this.mPrefetcher = jediListPrefetcher;
        Executor mainThreadExecutor$ext_list_release = mConfig.getMainThreadExecutor$ext_list_release();
        this.mMainThreadExecutor = mainThreadExecutor$ext_list_release == null ? new Executor() { // from class: X.07ob
            public final TransmitHandler a;

            {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MainThreadExecutor_<init>_handler");
                this.a = transmitHandler;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable command) {
                Intrinsics.checkNotNullParameter(command, "command");
                this.a.post(command);
            }
        } : mainThreadExecutor$ext_list_release;
        this.mList = CollectionsKt__CollectionsKt.emptyList();
    }

    public JediAsyncListDiffer(RecyclerView.Adapter<?> adapter, DiffUtil.ItemCallback<T> diffCallback, JediListPrefetcher.Fetcher fetcher) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        AdapterListUpdateCallback adapterListUpdateCallback = new AdapterListUpdateCallback(adapter);
        C325830CjC c325830CjC = new C325830CjC(diffCallback);
        this(adapterListUpdateCallback, new JediDifferConfig(c325830CjC.LIZ, c325830CjC.LIZIZ), fetcher != null ? JediListPrefetcherKt.asPrefetcher(fetcher, true, 10) : null);
    }

    public static final void submitList$lambda$1$lambda$0(JediAsyncListDiffer this$0, int i, List newList, DiffUtil.DiffResult result, Function0 function0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(newList, "$newList");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (this$0.mMaxScheduledGeneration == i) {
            this$0.latchList(newList, result, function0);
        }
    }

    public static final void submitList$lambda$1(final JediAsyncListDiffer this$0, final List oldList, final List newList, int i, Function0 function0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(oldList, "$oldList");
        Intrinsics.checkNotNullParameter(newList, "$newList");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0Cnf
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return oldList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i2, int i3) {
                Object obj = oldList.get(i2);
                Object obj2 = newList.get(i3);
                if (obj != null) {
                    if (obj2 != null) {
                        return this$0.mConfig.getDiffCallback$ext_list_release().areContentsTheSame(obj, obj2);
                    }
                } else if (obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i2, int i3) {
                Object obj = oldList.get(i2);
                Object obj2 = newList.get(i3);
                if (obj != null) {
                    if (obj2 != null) {
                        return this$0.mConfig.getDiffCallback$ext_list_release().areItemsTheSame(obj, obj2);
                    }
                    return false;
                }
                if (obj2 == null) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i2, int i3) {
                Object obj = oldList.get(i2);
                Object obj2 = newList.get(i3);
                if (obj != null && obj2 != null) {
                    return this$0.mConfig.getDiffCallback$ext_list_release().getChangePayload(obj, obj2);
                }
                throw new AssertionError();
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "fun submitList(newList: …        }\n        }\n    }");
        this$0.mMainThreadExecutor.execute(new ARunnableS9S0401000_7(this$0, i, newList, diffResultCalculateDiff, function0, 1));
    }
}
