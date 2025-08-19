package com.ss.android.ugc.aweme.kiwi.viewpager.internal;

import X.AbstractC2372409Bf;
import X.C09JT;
import X.C09JW;
import X.C2372309Be;
import X.InterfaceC1654450t2u;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class QViewPager2Adapter extends FragmentStateAdapter {
    public C09JW<QModel> a;
    public final SparseArray<Class<?>> b;
    public final C2372309Be c;
    public InterfaceC1654450t2u<?> d;
    public final Function1<? super QModel, ? extends AbstractC2372409Bf> e;
    public Function1<? super QUIManager, Unit> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.LJFF.size();
    }

    public final QModel LLLLIL(int i) {
        if (i >= 0 && i < getItemCount()) {
            return this.a.LJFF.get(i);
        }
        return null;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        long jHashCode;
        QModel qModelLLLLIL = LLLLIL(i);
        if (qModelLLLLIL != null) {
            jHashCode = qModelLLLLIL.hashCode();
        } else {
            jHashCode = 0;
        }
        Long lValueOf = Long.valueOf(jHashCode);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QViewPager2Adapter(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.a = new C09JW<>(this, new DiffUtil.ItemCallback<QModel>() { // from class: X.09JR
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(QModel oldItem, QModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(QModel oldItem, QModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        });
        this.b = new SparseArray<>();
        this.c = new C2372309Be(this);
        this.e = AFLambdaS356S0000000_4.get$arr$(392);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final boolean containsItem(long j) {
        long jHashCode;
        List<QModel> list = this.a.LJFF;
        Intrinsics.checkNotNullExpressionValue(list, "getCurrentList(...)");
        for (QModel qModel : list) {
            if (qModel != null) {
                jHashCode = qModel.hashCode();
            } else {
                jHashCode = 0;
            }
            Long lValueOf = Long.valueOf(jHashCode);
            if (lValueOf != null && lValueOf.longValue() == j) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) throws IllegalAccessException, InstantiationException {
        AbstractC2372409Bf abstractC2372409Bf;
        QModel qModelLLLLIL = LLLLIL(i);
        if (qModelLLLLIL != null) {
            AbstractC2372409Bf abstractC2372409BfInvoke = this.e.invoke(qModelLLLLIL);
            if (abstractC2372409BfInvoke == null) {
                QViewPager2Fragment qViewPager2Fragment = new QViewPager2Fragment();
                Class<?> cls = this.b.get(qModelLLLLIL.modelType());
                Intrinsics.checkNotNull(cls);
                Object objNewInstance = cls.newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.ui.QUIModule");
                QUIModule rootUIModule = (QUIModule) objNewInstance;
                Intrinsics.checkNotNullParameter(rootUIModule, "rootUIModule");
                qViewPager2Fragment.f = rootUIModule;
                qViewPager2Fragment.c = qModelLLLLIL;
                qViewPager2Fragment.g = this.f;
                abstractC2372409Bf = qViewPager2Fragment;
            } else {
                abstractC2372409BfInvoke.c = qModelLLLLIL;
                abstractC2372409Bf = abstractC2372409BfInvoke;
            }
            C2372309Be c2372309Be = this.c;
            c2372309Be.getClass();
            abstractC2372409Bf.getLifecycle().addObserver(c2372309Be);
            c2372309Be.b.put(qModelLLLLIL, new WeakReference<>(abstractC2372409Bf));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addFragment,total($");
            sb.append(c2372309Be.b.size());
            sb.append(')');
            c2372309Be.LIZ(abstractC2372409Bf, StringBuilderCache.release(sb));
            return abstractC2372409Bf;
        }
        return new QViewPager2Fragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void submitList(List<? extends QModel> items, Runnable runnable) {
        Intrinsics.checkNotNullParameter(items, "items");
        C09JW<QModel> c09jw = this.a;
        int i = c09jw.LJI + 1;
        c09jw.LJI = i;
        List<QModel> list = c09jw.LJ;
        if (items == list) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<QModel> list2 = c09jw.LJFF;
        if (list == null) {
            c09jw.LJ = items;
            c09jw.LJFF = Collections.unmodifiableList(items);
            c09jw.LIZ.onInserted(0, items.size());
            c09jw.LIZ(list2, runnable);
            return;
        }
        c09jw.LIZIZ.getBackgroundThreadExecutor().execute(new C09JT(c09jw, list, items, i, runnable));
    }
}
