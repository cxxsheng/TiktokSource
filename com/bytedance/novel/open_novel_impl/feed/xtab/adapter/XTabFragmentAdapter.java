package com.bytedance.novel.open_novel_impl.feed.xtab.adapter;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bytedance.novel.open_novel_impl.feed.NovelBulletFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class XTabFragmentAdapter extends FragmentStateAdapter {
    public final XTabConfig a;
    public final Lazy b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.LIZIZ().size();
    }

    public final NovelBulletFragment LLLLIL(int i) {
        return ((NovelBulletFragment[]) this.b.getValue())[i];
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        return ((NovelBulletFragment[]) this.b.getValue())[i];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XTabFragmentAdapter(XTabConfig config, Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = config;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 101));
    }
}
