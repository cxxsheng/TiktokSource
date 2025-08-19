package com.bytedance.jedi.arch.ext.list;

import com.bytedance.jedi.arch.ext.list.differ.JediAsyncListDiffer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface DiffableAdapter<T> {
    List<T> getCurrentList();

    T getItem(int i, boolean z);

    int getItemCount();

    JediAsyncListDiffer<T> getMDiffer();

    void submitList(List<? extends T> list);

    void submitList(List<? extends T> list, Function0<Unit> function0);

    public static final class DefaultImpls {
        public static <T> List<T> getCurrentList(DiffableAdapter<T> diffableAdapter) {
            return diffableAdapter.getMDiffer().getCurrentList();
        }

        public static <T> int getItemCount(DiffableAdapter<T> diffableAdapter) {
            return diffableAdapter.getMDiffer().getItemCount();
        }

        public static <T> void submitList(DiffableAdapter<T> diffableAdapter, List<? extends T> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            diffableAdapter.submitList(list, null);
        }

        public static <T> T getItem(DiffableAdapter<T> diffableAdapter, int i, boolean z) {
            return diffableAdapter.getMDiffer().getItem(i, z);
        }

        public static <T> void submitList(DiffableAdapter<T> diffableAdapter, List<? extends T> list, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(list, "list");
            diffableAdapter.getMDiffer().submitList(list, function0);
        }

        public static /* synthetic */ Object getItem$default(DiffableAdapter diffableAdapter, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    z = false;
                }
                return diffableAdapter.getItem(i, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItem");
        }
    }
}
