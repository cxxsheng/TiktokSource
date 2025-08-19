package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C869900Xxh;
import X.C878600YRz;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC887490Yky;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mob.helpers.MusicAladdinMobHelper;
import com.ss.android.ugc.aweme.discover.model.MusicList;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdin;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMusicAladdinViewHolder extends AbsSearchViewHolder implements InterfaceC887490Yky, InterfaceC887450Yku {
    public static final /* synthetic */ int k = 0;
    public final Lazy h;
    public final Lazy i;
    public final View j;

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    public static final class SearchMusicListFragmentPageAdapter extends FragmentPagerAdapter {
        public final List<MusicList> a;
        public final ItemMobParam b;
        public final SearchMusicAladdin c;
        public final Lazy d;

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            return this.a.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final CharSequence getPageTitle(int i) {
            return this.a.get(i).getName();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public final Fragment getItem(int i) {
            C878600YRz c878600YRz;
            C878600YRz c878600YRz2;
            if (((Fragment[]) this.d.getValue())[i] == null) {
                Object[] objArr = (Object[]) this.d.getValue();
                MusicList musicList = this.a.get(i);
                Intrinsics.checkNotNullParameter(musicList, "musicList");
                C878600YRz c878600YRz3 = new C878600YRz();
                Bundle bundle = new Bundle();
                bundle.putSerializable("search_music_list", musicList);
                c878600YRz3.setArguments(bundle);
                objArr[i] = c878600YRz3;
            }
            Fragment fragment = ((Fragment[]) this.d.getValue())[i];
            if ((fragment instanceof C878600YRz) && (c878600YRz2 = (C878600YRz) fragment) != null) {
                c878600YRz2.f = this.b;
            }
            Fragment fragment2 = ((Fragment[]) this.d.getValue())[i];
            if ((fragment2 instanceof C878600YRz) && (c878600YRz = (C878600YRz) fragment2) != null) {
                c878600YRz.g = this.c;
            }
            Fragment fragment3 = ((Fragment[]) this.d.getValue())[i];
            Intrinsics.checkNotNull(fragment3);
            return fragment3;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchMusicListFragmentPageAdapter(List<MusicList> mMusicLists, FragmentManager fragmentManager, ItemMobParam itemMobParam, SearchMusicAladdin searchMusicAladdin) {
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(mMusicLists, "mMusicLists");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
            Intrinsics.checkNotNullParameter(searchMusicAladdin, "searchMusicAladdin");
            this.a = mMusicLists;
            this.b = itemMobParam;
            this.c = searchMusicAladdin;
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 454));
        }
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.i.getValue();
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(this.j);
    }

    public final MusicAladdinMobHelper s2() {
        return (MusicAladdinMobHelper) this.h.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMusicAladdinViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 455));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 50));
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._31__res_0x7f0ac2d0);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_r_res_0x7f0a983b);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f085575);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_q_res_0x7f0a983a);
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f085577);
        }
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_s_res_0x7f0a983c);
        if (imageView3 != null) {
            imageView3.setImageResource(R.drawable.__res_0x7f085576);
        }
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mv3);
        if (imageView4 != null) {
            imageView4.setImageResource(R.drawable.__res_0x7f085588);
        }
        ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_p_res_0x7f0a97e9);
        if (imageView5 != null) {
            imageView5.setImageResource(R.drawable.__res_0x7f085591);
        }
    }
}
