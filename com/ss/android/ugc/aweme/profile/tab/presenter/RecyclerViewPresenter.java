package com.ss.android.ugc.aweme.profile.tab.presenter;

import X.AbstractC2261701DXp;
import X.C0XZ2;
import X.C19293210Tf;
import X.C19348110g0;
import X.C19361010i5;
import X.C19512111Fk;
import X.C2261911DYk;
import X.C511390Juo;
import X.InterfaceC1334200kiN;
import X.InterfaceC2262711Dac;
import X.InterfaceC2262901Dav;
import X.InterfaceC2263231DbS;
import X.InterfaceC869940Xxl;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.PostTabFoldSerialSettings;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPostTabLayoutStyleExp;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.adapter.AmeDecorationStaggered;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.presenter.RecyclerViewPresenter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class RecyclerViewPresenter implements InterfaceC2262901Dav {
    public boolean LIZ;
    public RecyclerView LIZIZ;
    public RecyclerView.LayoutManager LIZJ;
    public PostAwemeAdapter LIZLLL;
    public InterfaceC2262711Dac LJ;
    public InterfaceC2263231DbS LJFF;
    public boolean LJI;
    public RecyclerView.ItemDecoration LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public Observer<BreakPointUpdate> LJIIJJI;
    public Fragment LJIIL;
    public InterfaceC869940Xxl<RecyclerView.ViewHolder> LJIILL;
    public InterfaceC1334200kiN LJIILLIIL;
    public PostLayoutType LJIIJ = PostLayoutType.triplex;
    public int LJIILIIL = -1;
    public int LJIILJJIL = -1;
    public final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 455));
    public final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 457));
    public final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(507));
    public final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 456));
    public final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(836));

    @Override // X.InterfaceC2262901Dav
    public final PostLayoutType LJ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC2262901Dav
    public final RecyclerView.LayoutManager getLayoutManager() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2262901Dav
    public final boolean LIZIZ() {
        if (this.LIZJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2262901Dav
    public final boolean LIZLLL() {
        if (this.LJIIJ == PostLayoutType.waterfall) {
            return true;
        }
        return false;
    }

    public final PostAwemeAdapter LJI() {
        if (this.LIZ) {
            InterfaceC2263231DbS interfaceC2263231DbS = this.LJFF;
            if (interfaceC2263231DbS == null) {
                return null;
            }
            return interfaceC2263231DbS.getAwemeAdapter();
        }
        InterfaceC2262711Dac interfaceC2262711Dac = this.LJ;
        if (interfaceC2262711Dac == null) {
            return null;
        }
        return interfaceC2262711Dac.getAwemeAdapter();
    }

    public final void LJIIIZ() {
        if (this.LJI) {
            if (C19512111Fk.LIZIZ.getPostCacheSerialType() == PostSerialType.STAGGER_LAYOUT) {
                LJIIL(0);
                return;
            } else {
                LJIIIIZZ();
                return;
            }
        }
        LJIIIIZZ();
    }

    public final void LJIIJ() {
        int iLIZIZ = JxPostTabLayoutStyleExp.LIZIZ();
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                if (iLIZIZ != 3) {
                    LJIIIZ();
                    return;
                } else {
                    LJIIIIZZ();
                    return;
                }
            }
            LJIIL(0);
            return;
        }
        LJIIJJI();
    }

    @Override // X.InterfaceC2262901Dav
    public final void LLIFFJFJJ() {
        RecyclerView recyclerView;
        PostLayoutType postLayoutType = this.LJIIJ;
        if ((postLayoutType == PostLayoutType.waterfall || postLayoutType == PostLayoutType.single) && (recyclerView = this.LIZIZ) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1Db9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerViewPresenter recyclerViewPresenter = this.a;
                    if (recyclerViewPresenter.LIZ) {
                        InterfaceC2263231DbS interfaceC2263231DbS = recyclerViewPresenter.LJFF;
                        if (interfaceC2263231DbS != null) {
                            interfaceC2263231DbS.LLIFFJFJJ();
                            return;
                        }
                        return;
                    }
                    InterfaceC2262711Dac interfaceC2262711Dac = recyclerViewPresenter.LJ;
                    if (interfaceC2262711Dac == null) {
                        return;
                    }
                    interfaceC2262711Dac.LLIFFJFJJ();
                }
            });
        }
    }

    @Override // X.InterfaceC2262901Dav
    public final void LIZ() {
        ViewGroup.LayoutParams layoutParams;
        if (!LIZLLL()) {
            return;
        }
        ((StaggeredGridLayoutManager) this.LJIJ.getValue()).setGapStrategy(0);
        RecyclerView recyclerView = this.LIZIZ;
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (recyclerView != null) {
            layoutParams = recyclerView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.height = -1;
        }
        RecyclerView recyclerView2 = this.LIZIZ;
        if (recyclerView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams2);
        }
    }

    @Override // X.InterfaceC2262901Dav
    public final int findFirstVisibleItemPosition() {
        RecyclerView.LayoutManager layoutManager = this.LIZJ;
        if (layoutManager instanceof WrapGridLayoutManager) {
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapGridLayoutManager");
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if (layoutManager instanceof CustomStaggeredGridLayoutManager) {
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager");
            int[] iArr = new int[((StaggeredGridLayoutManager) layoutManager).getSpanCount()];
            RecyclerView.LayoutManager layoutManager2 = this.LIZJ;
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager");
            ((StaggeredGridLayoutManager) layoutManager2).findFirstVisibleItemPositions(iArr);
            Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArr);
            if (numMinOrNull != null) {
                return numMinOrNull.intValue();
            }
            return -1;
        }
        return 0;
    }

    @Override // X.InterfaceC2262901Dav
    public final int findLastVisibleItemPosition() {
        RecyclerView.LayoutManager layoutManager = this.LIZJ;
        if (layoutManager instanceof WrapGridLayoutManager) {
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapGridLayoutManager");
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (layoutManager instanceof CustomStaggeredGridLayoutManager) {
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager");
            int[] iArr = new int[((StaggeredGridLayoutManager) layoutManager).getSpanCount()];
            RecyclerView.LayoutManager layoutManager2 = this.LIZJ;
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager");
            ((StaggeredGridLayoutManager) layoutManager2).findLastVisibleItemPositions(iArr);
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArr);
            if (numMaxOrNull != null) {
                return numMaxOrNull.intValue();
            }
            return -1;
        }
        return 0;
    }

    @Override // X.InterfaceC2262901Dav
    public final int getSpanCount() {
        RecyclerView.LayoutManager layoutManager = this.LIZJ;
        if (layoutManager instanceof WrapGridLayoutManager) {
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapGridLayoutManager");
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        if (layoutManager instanceof CustomStaggeredGridLayoutManager) {
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager");
            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
        }
        return 3;
    }

    public final void LJIILJJIL() {
        PostAwemeAdapter awemeAdapter;
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.clear();
        }
        RecyclerView recyclerView2 = this.LIZIZ;
        if (recyclerView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(recyclerView2);
        }
        if (this.LIZ) {
            InterfaceC2263231DbS interfaceC2263231DbS = this.LJFF;
            if (interfaceC2263231DbS != null) {
                interfaceC2263231DbS.g2();
            }
            PostAwemeAdapter postAwemeAdapterLJI = LJI();
            if (postAwemeAdapterLJI != null) {
                postAwemeAdapterLJI.R = null;
            }
            InterfaceC2263231DbS interfaceC2263231DbS2 = this.LJFF;
            if (interfaceC2263231DbS2 != null) {
                interfaceC2263231DbS2.t1();
            }
        } else {
            InterfaceC2262711Dac interfaceC2262711Dac = this.LJ;
            if (interfaceC2262711Dac != null) {
                interfaceC2262711Dac.g2();
            }
            InterfaceC2262711Dac interfaceC2262711Dac2 = this.LJ;
            if (interfaceC2262711Dac2 != null && (awemeAdapter = interfaceC2262711Dac2.getAwemeAdapter()) != null) {
                awemeAdapter.R = null;
            }
            InterfaceC2262711Dac interfaceC2262711Dac3 = this.LJ;
            if (interfaceC2262711Dac3 != null) {
                interfaceC2262711Dac3.t1();
            }
        }
        AbstractC2261701DXp.LJII = 0;
    }

    public final void LJIIJJI() {
        RecyclerView recyclerView;
        if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
            LJIIIIZZ();
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.LIZJ;
        if ((layoutManager instanceof CustomStaggeredGridLayoutManager) && ((StaggeredGridLayoutManager) layoutManager).getSpanCount() == 1) {
            return;
        }
        if (this.LJIIIIZZ) {
            LJIILJJIL();
        }
        this.LJIIJ = PostLayoutType.single;
        PostAwemeAdapter postAwemeAdapterLJI = LJI();
        if (postAwemeAdapterLJI != null) {
            PostLayoutType postLayoutType = this.LJIIJ;
            Intrinsics.checkNotNullParameter(postLayoutType, "postLayoutType");
            postAwemeAdapterLJI.L1 = postLayoutType;
        }
        Fragment fragment = this.LJIIL;
        if (fragment != null) {
            C19293210Tf.LIZ(fragment, this.LJI).LIZIZ = false;
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.LJI);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LJI(false);
            }
        }
        RecyclerView recyclerView2 = this.LIZIZ;
        if (recyclerView2 != null) {
            LayoutParamExtensionsKt.setLayoutMarginLeft(recyclerView2, AmeDecorationStaggered.a.getValue().intValue());
        }
        RecyclerView recyclerView3 = this.LIZIZ;
        if (recyclerView3 != null) {
            LayoutParamExtensionsKt.LJFF(recyclerView3, AmeDecorationStaggered.a.getValue().intValue());
        }
        CustomStaggeredGridLayoutManager customStaggeredGridLayoutManager = new CustomStaggeredGridLayoutManager() { // from class: com.ss.android.ugc.aweme.profile.tab.presenter.RecyclerViewPresenter$initLinearLayoutManager$2
            {
                super(1);
            }

            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                RecyclerViewPresenter recyclerViewPresenter = this.a;
                if (recyclerViewPresenter.LIZ) {
                    InterfaceC2263231DbS interfaceC2263231DbS = recyclerViewPresenter.LJFF;
                    if (interfaceC2263231DbS != null) {
                        interfaceC2263231DbS.LLJILJILJ();
                        return;
                    }
                    return;
                }
                InterfaceC2262711Dac interfaceC2262711Dac = recyclerViewPresenter.LJ;
                if (interfaceC2262711Dac == null) {
                    return;
                }
                interfaceC2262711Dac.LLJILJILJ();
            }
        };
        this.LIZJ = customStaggeredGridLayoutManager;
        RecyclerView recyclerView4 = this.LIZIZ;
        if (recyclerView4 != null) {
            recyclerView4.setLayoutManager(customStaggeredGridLayoutManager);
        }
        RecyclerView.ItemDecoration itemDecoration = this.LJII;
        if (itemDecoration != null && (recyclerView = this.LIZIZ) != null) {
            recyclerView.removeItemDecoration(itemDecoration);
        }
        this.LJII = (RecyclerView.ItemDecoration) this.LJIJJLI.getValue();
        RecyclerView recyclerView5 = this.LIZIZ;
        if (recyclerView5 != null) {
            recyclerView5.addItemDecoration((RecyclerView.ItemDecoration) this.LJIJJLI.getValue());
        }
        if (this.LIZ) {
            InterfaceC2263231DbS interfaceC2263231DbS = this.LJFF;
            if (interfaceC2263231DbS != null) {
                interfaceC2263231DbS.T0(ProfileManager.VERSION);
            }
        } else {
            InterfaceC2262711Dac interfaceC2262711Dac = this.LJ;
            if (interfaceC2262711Dac != null) {
                interfaceC2262711Dac.T0(ProfileManager.VERSION);
            }
        }
        this.LJIIIIZZ = true;
    }

    public final void LJIIIIZZ() {
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView;
        FragmentActivity activity;
        LiveData<C0XZ2> liveDataLJJI;
        C0XZ2 value;
        RecyclerView recyclerView2;
        PandaLog.LIZLLL("PostTabFragment2TAG", "initGridLayoutManager() ");
        if (this.LIZJ instanceof WrapGridLayoutManager) {
            return;
        }
        if (this.LJIIIIZZ) {
            LJIILJJIL();
        }
        Fragment fragment = this.LJIIL;
        if (fragment != null) {
            C19293210Tf.LIZ(fragment, this.LJI).LIZIZ = false;
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.LJI);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LJI(false);
            }
        }
        this.LJIIIZ = false;
        this.LJIIJ = PostLayoutType.triplex;
        PostAwemeAdapter postAwemeAdapterLJI = LJI();
        if (postAwemeAdapterLJI != null) {
            PostLayoutType postLayoutType = this.LJIIJ;
            Intrinsics.checkNotNullParameter(postLayoutType, "postLayoutType");
            postAwemeAdapterLJI.L1 = postLayoutType;
        }
        RecyclerView recyclerView3 = this.LIZIZ;
        if (recyclerView3 != null) {
            LayoutParamExtensionsKt.setLayoutMarginLeft(recyclerView3, 0);
        }
        RecyclerView recyclerView4 = this.LIZIZ;
        if (recyclerView4 != null) {
            LayoutParamExtensionsKt.LJFF(recyclerView4, 0);
        }
        RecyclerView recyclerView5 = this.LIZIZ;
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (recyclerView5 != null) {
            layoutParams = recyclerView5.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.height = -2;
        }
        RecyclerView recyclerView6 = this.LIZIZ;
        if (recyclerView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView6, layoutParams2);
        }
        RecyclerView.LayoutManager layoutManager = (RecyclerView.LayoutManager) this.LJIIZILJ.getValue();
        this.LIZJ = layoutManager;
        RecyclerView recyclerView7 = this.LIZIZ;
        if (recyclerView7 != null) {
            recyclerView7.setLayoutManager(layoutManager);
        }
        PostAwemeAdapter postAwemeAdapterLJI2 = LJI();
        if (postAwemeAdapterLJI2 != null) {
            ((GridLayoutManager) this.LJIIZILJ.getValue()).setSpanSizeLookup(new C2261911DYk(postAwemeAdapterLJI2, (GridLayoutManager) this.LJIIZILJ.getValue()));
        }
        RecyclerView.ItemDecoration itemDecoration = this.LJII;
        if (itemDecoration != null && (recyclerView2 = this.LIZIZ) != null) {
            recyclerView2.removeItemDecoration(itemDecoration);
        }
        this.LJII = (RecyclerView.ItemDecoration) this.LJIJI.getValue();
        RecyclerView recyclerView8 = this.LIZIZ;
        if (recyclerView8 != null) {
            recyclerView8.addItemDecoration((RecyclerView.ItemDecoration) this.LJIJI.getValue());
        }
        if (this.LIZ) {
            InterfaceC2263231DbS interfaceC2263231DbS = this.LJFF;
            if (interfaceC2263231DbS != null) {
                interfaceC2263231DbS.T0("0");
            }
        } else {
            InterfaceC2262711Dac interfaceC2262711Dac = this.LJ;
            if (interfaceC2262711Dac != null) {
                interfaceC2262711Dac.T0("0");
            }
        }
        this.LJIIIIZZ = true;
        IPadUIService.Companion companion = IPadUIService.LIZ;
        if (companion.getInstance().LJIILJJIL()) {
            Fragment fragment2 = this.LJIIL;
            if (fragment2 != null && (activity = fragment2.getActivity()) != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity)) != null && (value = liveDataLJJI.getValue()) != null) {
                LJFF(value.LIZ, false);
            }
            if (this.LJIILJJIL <= 0 && (recyclerView = this.LIZIZ) != null) {
                companion.getInstance().LIZLLL(recyclerView, false);
            }
        }
    }

    @Override // X.InterfaceC2262901Dav
    public final void LIZJ(AbsPostAwemeModel awemeModel) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        PandaLog.LIZLLL("PostTabFragment2TAG", "initFromRefreshResult() start");
        int postSerialShowStyle = 0;
        if (JxPostTabLayoutStyleExp.LIZ()) {
            int iLIZIZ = JxPostTabLayoutStyleExp.LIZIZ();
            if (iLIZIZ != 1) {
                if (iLIZIZ != 2) {
                    if (iLIZIZ != 3) {
                        LJIIIIZZ();
                        return;
                    } else {
                        LJIIIIZZ();
                        return;
                    }
                }
                LJIIL(0);
                return;
            }
            LJIIJJI();
            return;
        }
        FeedItemList data = awemeModel.getData();
        if (data != null && data.getPostSerial() == PostSerialType.STAGGER_LAYOUT.getServerCode()) {
            PandaLog.LIZLLL("PostTabFragment2TAG", "initFromRefreshResult() isStaggered: true");
            FeedItemList data2 = awemeModel.getData();
            if (data2 != null) {
                postSerialShowStyle = data2.getPostSerialShowStyle();
            }
            LJIIL(postSerialShowStyle);
            return;
        }
        PandaLog.LIZLLL("PostTabFragment2TAG", "initFromRefreshResult() isStaggered: false");
        LJIIIIZZ();
    }

    public final void LJII(final PostTabFragment2 fragment) {
        LiveData<C0XZ2> liveDataLJJI;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJIIL = fragment;
        if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity)) != null) {
                liveDataLJJI.observe(fragment, new C511390Juo(new ALambdaS520S0200000_48(this, fragment, 101)));
            }
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragment);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1DaX
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    PrivateAwemeCountManager.LJII(true);
                    if (this.a.LJIILIIL != windowSizeWithPageSize.getHorizontalBreakPoint().LIZ && !IPadMultiScreenDelegate.INSTANCE.LJI(fragment)) {
                        this.a.LJIILIIL = windowSizeWithPageSize.getHorizontalBreakPoint().LIZ;
                        RecyclerViewPresenter recyclerViewPresenter = this.a;
                        RecyclerView recyclerView = recyclerViewPresenter.LIZIZ;
                        if (recyclerView != null) {
                            if (((Boolean) PostTabFoldSerialSettings.LIZ.getValue()).booleanValue() && recyclerViewPresenter.LJIIIZ) {
                                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                                if (adapter != null) {
                                    adapter.notifyDataSetChanged();
                                    return;
                                }
                                return;
                            }
                            IPadUIService.LIZ.getInstance().LIZLLL(recyclerView, true);
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.LJIIJJI = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
    }

    public final void LJIIL(int i) {
        RecyclerView recyclerView;
        if (!((Boolean) PostTabFoldSerialSettings.LIZ.getValue()).booleanValue() && IPadUIService.LIZ.getInstance().LJIILJJIL()) {
            LJIIIIZZ();
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.LIZJ;
        if (((layoutManager instanceof CustomStaggeredGridLayoutManager) && ((StaggeredGridLayoutManager) layoutManager).getSpanCount() == 2) || (this.LIZJ instanceof CustomStaggeredGridLayoutManager)) {
            return;
        }
        if (this.LJIIIIZZ) {
            LJIILJJIL();
        }
        this.LJIIJ = PostLayoutType.waterfall;
        PostAwemeAdapter postAwemeAdapterLJI = LJI();
        if (postAwemeAdapterLJI != null) {
            PostLayoutType postLayoutType = this.LJIIJ;
            Intrinsics.checkNotNullParameter(postLayoutType, "postLayoutType");
            postAwemeAdapterLJI.L1 = postLayoutType;
        }
        PostAwemeAdapter postAwemeAdapterLJI2 = LJI();
        if (postAwemeAdapterLJI2 != null) {
            postAwemeAdapterLJI2.P1 = i;
        }
        Fragment fragment = this.LJIIL;
        if (fragment != null) {
            C19293210Tf.LIZ(fragment, this.LJI).LIZIZ = true;
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.LJI);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LJI(true);
            }
        }
        this.LJIIIZ = true;
        RecyclerView.LayoutManager layoutManager2 = (RecyclerView.LayoutManager) this.LJIJ.getValue();
        this.LIZJ = layoutManager2;
        RecyclerView recyclerView2 = this.LIZIZ;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(layoutManager2);
        }
        RecyclerView.ItemDecoration itemDecoration = this.LJII;
        if (itemDecoration != null && (recyclerView = this.LIZIZ) != null) {
            recyclerView.removeItemDecoration(itemDecoration);
        }
        this.LJII = (RecyclerView.ItemDecoration) this.LJIJJ.getValue();
        RecyclerView recyclerView3 = this.LIZIZ;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration((RecyclerView.ItemDecoration) this.LJIJJ.getValue());
        }
        if (this.LIZ) {
            InterfaceC2263231DbS interfaceC2263231DbS = this.LJFF;
            if (interfaceC2263231DbS != null) {
                interfaceC2263231DbS.T0(ProfileManager.VERSION);
            }
        } else {
            InterfaceC2262711Dac interfaceC2262711Dac = this.LJ;
            if (interfaceC2262711Dac != null) {
                interfaceC2262711Dac.T0(ProfileManager.VERSION);
            }
        }
        this.LJIIIIZZ = true;
    }

    public final void LJIILIIL(boolean z) {
        if (TiktokSkinHelper.isNightMode()) {
            return;
        }
        PostLayoutType postLayoutType = this.LJIIJ;
        if (postLayoutType == PostLayoutType.waterfall) {
            if (!z) {
                if (this.LIZ) {
                    InterfaceC2263231DbS interfaceC2263231DbS = this.LJFF;
                    if (interfaceC2263231DbS != null) {
                        interfaceC2263231DbS.LJLJJL(R.color.__res_0x7f061629, true);
                        return;
                    }
                    return;
                }
                InterfaceC2262711Dac interfaceC2262711Dac = this.LJ;
                if (interfaceC2262711Dac == null) {
                    return;
                }
                interfaceC2262711Dac.LJLJJL(R.color.__res_0x7f061629, true);
                return;
            }
            if (this.LIZ) {
                InterfaceC2263231DbS interfaceC2263231DbS2 = this.LJFF;
                if (interfaceC2263231DbS2 == null) {
                    return;
                }
                interfaceC2263231DbS2.LJLJJL(R.color.white, false);
                return;
            }
            InterfaceC2262711Dac interfaceC2262711Dac2 = this.LJ;
            if (interfaceC2262711Dac2 == null) {
                return;
            }
            interfaceC2262711Dac2.LJLJJL(R.color.white, false);
            return;
        }
        if (postLayoutType == PostLayoutType.single) {
            if (this.LIZ) {
                InterfaceC2263231DbS interfaceC2263231DbS3 = this.LJFF;
                if (interfaceC2263231DbS3 == null) {
                    return;
                }
                interfaceC2263231DbS3.LJLJJL(R.color.__res_0x7f061628, false);
                return;
            }
            InterfaceC2262711Dac interfaceC2262711Dac3 = this.LJ;
            if (interfaceC2262711Dac3 == null) {
                return;
            }
            interfaceC2262711Dac3.LJLJJL(R.color.__res_0x7f061628, false);
            return;
        }
        if (!C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported() && JxPostTabLayoutStyleExp.LIZJ()) {
            return;
        }
        if (this.LIZ) {
            InterfaceC2263231DbS interfaceC2263231DbS4 = this.LJFF;
            if (interfaceC2263231DbS4 == null) {
                return;
            }
            interfaceC2263231DbS4.LJLJJL(R.color.white, false);
            return;
        }
        InterfaceC2262711Dac interfaceC2262711Dac4 = this.LJ;
        if (interfaceC2262711Dac4 == null) {
            return;
        }
        interfaceC2262711Dac4.LJLJJL(R.color.white, false);
    }

    public final void LJFF(int i, boolean z) {
        if (i > 0 && i != this.LJIILJJIL && IPadMultiScreenDelegate.INSTANCE.LJI(this.LJIIL)) {
            this.LJIILJJIL = i;
            this.LJIILIIL = UnitUtils.px2dp(i);
            IPadUIService.LIZ.getInstance().LJIJ(this.LIZIZ, z, Integer.valueOf(this.LJIILIIL));
        }
    }
}
