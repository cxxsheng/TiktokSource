package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C0XIG;
import X.C0XIK;
import X.C2384121IEl;
import X.C850490XHw;
import X.C850500XHx;
import Y.AObjectS158S0100000_20;
import Y.AObserverS250S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.ugc.aweme.LanguageInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PanelPagerPresenter extends QFragmentPresenter {
    public final C0XIG a;
    public ViewPager b;
    public TabLayout c;
    public EpisodePanelEnterParams d;
    public final Lazy e;
    public final AObjectS158S0100000_20 f;

    public final int LLJJL() {
        double d;
        double d2;
        int iLIZIZ = LongVideoPanelExp.LIZIZ();
        boolean z = false;
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1 && iLIZIZ != 2) {
                Lazy lazy = UtilsKt.LIZ;
                return UnitUtils.dp2px(52);
            }
            EpisodePanelEnterParams episodePanelEnterParams = this.d;
            if (episodePanelEnterParams != null && episodePanelEnterParams.e) {
                z = true;
            }
            Lazy lazy2 = UtilsKt.LIZ;
            if (z) {
                d2 = 50;
            } else {
                d2 = 62;
            }
            return UnitUtils.dp2px(d2);
        }
        EpisodePanelEnterParams episodePanelEnterParams2 = this.d;
        if (episodePanelEnterParams2 != null && episodePanelEnterParams2.e) {
            z = true;
        }
        Lazy lazy3 = UtilsKt.LIZ;
        if (z) {
            d = 50;
        } else {
            d = 52;
        }
        return UnitUtils.dp2px(d);
    }

    public final void LLJL(final MetaInfo2 metaInfo2) {
        ViewPager viewPager;
        boolean z;
        final List<LanguageInfoStruct> list;
        View viewViewNullable;
        final EpisodePanelEnterParams episodePanelEnterParams = this.d;
        if (episodePanelEnterParams != null && (viewPager = this.b) != null) {
            int iLIZIZ = C850490XHw.LIZIZ(metaInfo2);
            EpisodePanelEnterParams episodePanelEnterParams2 = this.d;
            if (episodePanelEnterParams2 != null && episodePanelEnterParams2.e) {
                z = true;
            } else {
                z = false;
            }
            if (z && !LongVideoPanelExp.LIZ() && iLIZIZ >= 2) {
                TabLayout tabLayout = this.c;
                if (tabLayout != null) {
                    Lazy lazy = UtilsKt.LIZ;
                    C850490XHw.LJIILIIL(UnitUtils.dp2px(12), tabLayout);
                }
                Query queryFind = getQuery().find(R.id.line);
                if (queryFind != null && (viewViewNullable = queryFind.viewNullable()) != null) {
                    ViewGroup.LayoutParams layoutParams = viewViewNullable.getLayoutParams();
                    if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                        ((ConstraintLayout.LayoutParams) layoutParams).goneTopMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewViewNullable, layoutParams);
                    }
                }
            } else {
                TabLayout tabLayout2 = this.c;
                if (tabLayout2 != null) {
                    C850490XHw.LJIILIIL(LLJJL(), tabLayout2);
                }
                int iLLJJL = LLJJL();
                ViewGroup.LayoutParams layoutParams2 = viewPager.getLayoutParams();
                if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                    ((ConstraintLayout.LayoutParams) layoutParams2).goneTopMargin = iLLJJL;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager, layoutParams2);
                }
                if (iLIZIZ < 2) {
                    TabLayout tabLayout3 = this.c;
                    if (tabLayout3 != null) {
                        ViewExtensionsKt.makeGone(tabLayout3);
                    }
                }
                final C0XIG c0xig = this.a;
                final FragmentManager childFragmentManager = getFragment().getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                viewPager.setAdapter(new FragmentPagerAdapter(episodePanelEnterParams, metaInfo2, c0xig, childFragmentManager) { // from class: X.0XIE
                    public final EpisodePanelEnterParams a;
                    public final MetaInfo2 b;
                    public final C0XIG c;
                    public final List<LanguageInfoStruct> d;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        return C850490XHw.LIZIZ(this.b);
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i) {
                        String str;
                        LanguageInfoStruct languageInfoStruct;
                        StringBuilder sb = StringBuilderCache.get();
                        List<LanguageInfoStruct> list2 = this.d;
                        if (list2 == null || (languageInfoStruct = (LanguageInfoStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || (str = languageInfoStruct.language) == null) {
                            str = null;
                        }
                        sb.append(str);
                        sb.append((char) 29256);
                        return StringBuilderCache.release(sb);
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i) {
                        int size;
                        LanguageInfoStruct languageInfoStruct;
                        String str;
                        List<LanguageInfoStruct> list2 = this.d;
                        int i2 = 0;
                        if (list2 != null) {
                            size = list2.size();
                        } else {
                            size = 0;
                        }
                        List<LanguageInfoStruct> list3 = this.d;
                        String str2 = null;
                        if (list3 != null) {
                            languageInfoStruct = (LanguageInfoStruct) CollectionsKt___CollectionsKt.getOrNull(list3, i);
                        } else {
                            languageInfoStruct = null;
                        }
                        if (size > 1) {
                            String str3 = this.a.b;
                            if (languageInfoStruct != null) {
                                str2 = languageInfoStruct.albumId;
                            }
                            if (Intrinsics.areEqual(str3, str2)) {
                                i2 = this.a.d;
                            }
                        } else {
                            i2 = this.a.d;
                        }
                        Fragment fragmentCreate = this.c.create();
                        Bundle bundle = new Bundle();
                        EpisodePanelEnterParams episodePanelEnterParams3 = this.a;
                        String str4 = episodePanelEnterParams3.c;
                        if (languageInfoStruct == null || (str = languageInfoStruct.albumId) == null) {
                            str = episodePanelEnterParams3.b;
                        }
                        bundle.putParcelable("q_album_params", new AlbumQModel(i2, str4, str, episodePanelEnterParams3.e));
                        fragmentCreate.setArguments(bundle);
                        return fragmentCreate;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        List<LanguageInfoStruct> list2;
                        super(childFragmentManager, 1);
                        Intrinsics.checkNotNullParameter(episodePanelEnterParams, "enterParams");
                        Intrinsics.checkNotNullParameter(metaInfo2, "metaInfo");
                        Intrinsics.checkNotNullParameter(c0xig, "factory");
                        Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                        this.a = episodePanelEnterParams;
                        this.b = metaInfo2;
                        this.c = c0xig;
                        C2384121IEl albumInfo = metaInfo2.getAlbumInfo();
                        if (albumInfo != null) {
                            list2 = albumInfo.LJIILL;
                        } else {
                            list2 = null;
                        }
                        this.d = list2;
                    }
                });
            }
            C2384121IEl albumInfo = metaInfo2.getAlbumInfo();
            if (albumInfo != null && (list = albumInfo.LJIILL) != null) {
                Iterator<LanguageInfoStruct> it = list.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().albumId, episodePanelEnterParams.b)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() > -1) {
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue != 0) {
                        ArrayList arrayList = new ArrayList(list);
                        arrayList.add(0, arrayList.remove(iIntValue));
                        C2384121IEl albumInfo2 = metaInfo2.getAlbumInfo();
                        if (albumInfo2 != null) {
                            albumInfo2.LJIILL = arrayList;
                        }
                    }
                    viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0XIF
                        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i2) {
                            String str;
                            List<LanguageInfoStruct> list2;
                            LanguageInfoStruct languageInfoStruct;
                            String str2;
                            LanguageInfoStruct languageInfoStruct2 = (LanguageInfoStruct) CollectionsKt___CollectionsKt.getOrNull(list, i2);
                            if (languageInfoStruct2 != null) {
                                str = languageInfoStruct2.language;
                            } else {
                                str = null;
                            }
                            Map<String, String> extra = C850490XHw.LJII(this);
                            Intrinsics.checkNotNullParameter(extra, "extra");
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            if (str == null) {
                                str = "";
                            }
                            eventMapBuilder.appendParam("to_language", str);
                            eventMapBuilder.appendParam(extra);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_video_language", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "switchPanelLanguage", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                            C2384121IEl albumInfo3 = metaInfo2.getAlbumInfo();
                            if (albumInfo3 != null && (list2 = albumInfo3.LJIILL) != null && (languageInfoStruct = (LanguageInfoStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i2)) != null && (str2 = languageInfoStruct.albumId) != null) {
                                ((C850500XHx) this.e.getValue()).k.postValue(str2);
                            }
                        }
                    });
                }
            }
            final C0XIG c0xig2 = this.a;
            final FragmentManager childFragmentManager2 = getFragment().getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
            viewPager.setAdapter(new FragmentPagerAdapter(episodePanelEnterParams, metaInfo2, c0xig2, childFragmentManager2) { // from class: X.0XIE
                public final EpisodePanelEnterParams a;
                public final MetaInfo2 b;
                public final C0XIG c;
                public final List<LanguageInfoStruct> d;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return C850490XHw.LIZIZ(this.b);
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i2) {
                    String str;
                    LanguageInfoStruct languageInfoStruct;
                    StringBuilder sb = StringBuilderCache.get();
                    List<LanguageInfoStruct> list2 = this.d;
                    if (list2 == null || (languageInfoStruct = (LanguageInfoStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i2)) == null || (str = languageInfoStruct.language) == null) {
                        str = null;
                    }
                    sb.append(str);
                    sb.append((char) 29256);
                    return StringBuilderCache.release(sb);
                }

                @Override // androidx.fragment.app.FragmentPagerAdapter
                public final Fragment getItem(int i2) {
                    int size;
                    LanguageInfoStruct languageInfoStruct;
                    String str;
                    List<LanguageInfoStruct> list2 = this.d;
                    int i22 = 0;
                    if (list2 != null) {
                        size = list2.size();
                    } else {
                        size = 0;
                    }
                    List<LanguageInfoStruct> list3 = this.d;
                    String str2 = null;
                    if (list3 != null) {
                        languageInfoStruct = (LanguageInfoStruct) CollectionsKt___CollectionsKt.getOrNull(list3, i2);
                    } else {
                        languageInfoStruct = null;
                    }
                    if (size > 1) {
                        String str3 = this.a.b;
                        if (languageInfoStruct != null) {
                            str2 = languageInfoStruct.albumId;
                        }
                        if (Intrinsics.areEqual(str3, str2)) {
                            i22 = this.a.d;
                        }
                    } else {
                        i22 = this.a.d;
                    }
                    Fragment fragmentCreate = this.c.create();
                    Bundle bundle = new Bundle();
                    EpisodePanelEnterParams episodePanelEnterParams3 = this.a;
                    String str4 = episodePanelEnterParams3.c;
                    if (languageInfoStruct == null || (str = languageInfoStruct.albumId) == null) {
                        str = episodePanelEnterParams3.b;
                    }
                    bundle.putParcelable("q_album_params", new AlbumQModel(i22, str4, str, episodePanelEnterParams3.e));
                    fragmentCreate.setArguments(bundle);
                    return fragmentCreate;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    List<LanguageInfoStruct> list2;
                    super(childFragmentManager2, 1);
                    Intrinsics.checkNotNullParameter(episodePanelEnterParams, "enterParams");
                    Intrinsics.checkNotNullParameter(metaInfo2, "metaInfo");
                    Intrinsics.checkNotNullParameter(c0xig2, "factory");
                    Intrinsics.checkNotNullParameter(childFragmentManager2, "fm");
                    this.a = episodePanelEnterParams;
                    this.b = metaInfo2;
                    this.c = c0xig2;
                    C2384121IEl albumInfo3 = metaInfo2.getAlbumInfo();
                    if (albumInfo3 != null) {
                        list2 = albumInfo3.LJIILL;
                    } else {
                        list2 = null;
                    }
                    this.d = list2;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!hasBind() && (qModel instanceof EpisodePanelEnterParams)) {
            EpisodePanelEnterParams episodePanelEnterParams = (EpisodePanelEnterParams) qModel;
            this.d = episodePanelEnterParams;
            TabLayout tabLayout = (TabLayout) getQuery().find(R.id.wn6).viewNullable();
            if (tabLayout == null) {
                return;
            }
            this.c = tabLayout;
            ViewPager viewPager = (ViewPager) getQuery().find(R.id.viewpager).viewNullable();
            if (viewPager == null) {
                return;
            }
            this.b = viewPager;
            TabLayout tabLayout2 = this.c;
            if (tabLayout2 != null) {
                tabLayout2.setupWithViewPager(this.b);
            }
            MetaInfo2 metaInfo2HQ0 = C0XIK.LIZ(getQContext().activity()).HQ0(episodePanelEnterParams.b);
            if (metaInfo2HQ0 != null) {
                LLJL(metaInfo2HQ0);
            } else {
                ((C850500XHx) this.e.getValue()).e.observe(getQContext().lifecycleOwner(), this.f);
            }
            C850490XHw.LJIIIZ(this).h.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 30));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelPagerPresenter(Fragment fragment, C0XIG factory) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = factory;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 526));
        this.f = new AObjectS158S0100000_20(this, 66);
    }
}
