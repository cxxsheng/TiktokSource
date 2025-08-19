package com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter;

import X.C2201771Azc;
import X.C2238608j7;
import Y.ACListenerS53S0100000_16;
import Y.AObjectS170S0100000_33;
import Y.AObjectS182S0100000_46;
import Y.ATListenerS650S0100000_46;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSwiper;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SearchPlayMusicCoverSwiperPresenter extends QPresenter {
    public SearchSwiper<UrlModel> b;
    public FrameLayout c;
    public FrameLayout d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 337));
    public final C2201771Azc e = new ViewPager2.OnPageChangeCallback() { // from class: X.1Azc
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
            if (i != 0) {
                if (i == 1) {
                    FrameLayout frameLayout = this.a.d;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    FrameLayout frameLayout2 = this.a.c;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            }
            FrameLayout frameLayout3 = this.a.d;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(4);
            }
            FrameLayout frameLayout4 = this.a.c;
            if (frameLayout4 == null) {
                return;
            }
            frameLayout4.setVisibility(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPageSelected(int r6) {
            /*
                r5 = this;
                super.onPageSelected(r6)
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                java.lang.Integer r0 = r0.T()
                if (r0 == 0) goto L11
                int r0 = r0.intValue()
                if (r6 == r0) goto L83
            L11:
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel r0 = r0.U()
                if (r0 == 0) goto L83
                com.bytedance.ies.sdk.widgets.NextLiveData<com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList> r0 = r0.b
                if (r0 == 0) goto L83
                java.lang.Object r0 = r0.getValue()
                com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList r0 = (com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList) r0
                if (r0 == 0) goto L83
                java.util.List r0 = r0.getMediaList()
                if (r0 == 0) goto L83
                int r4 = r0.size()
                r2 = 1
                int r4 = r4 - r2
                java.lang.String r3 = "click_pre"
                if (r6 != r4) goto L86
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                java.lang.Integer r0 = r0.T()
                if (r0 == 0) goto L86
                int r0 = r0.intValue()
                if (r0 != 0) goto L86
            L43:
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                r0.V(r3)
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r1 = r5.a
                java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                r1.getClass()
                if (r0 == 0) goto L62
                r0.intValue()
                com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel r1 = r1.U()
                if (r1 == 0) goto L62
                int r0 = r0.intValue()
                r1.g = r0
            L62:
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel r0 = r0.U()
                if (r0 == 0) goto L84
                boolean r0 = r0.k
                if (r0 != 0) goto L84
            L6e:
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel r1 = r0.U()
                if (r1 == 0) goto L83
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r0.getQContext()
                android.content.Context r0 = r0.context()
                r1.el1(r6, r0, r2)
            L83:
                return
            L84:
                r2 = 0
                goto L6e
            L86:
                java.lang.String r1 = "click_after"
                if (r6 != 0) goto L9a
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                java.lang.Integer r0 = r0.T()
                if (r0 == 0) goto L9a
                int r0 = r0.intValue()
                if (r0 != r4) goto L9a
            L98:
                r3 = r1
                goto L43
            L9a:
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicCoverSwiperPresenter r0 = r5.a
                java.lang.Integer r0 = r0.T()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r0 = r0.intValue()
                if (r6 <= r0) goto L43
                goto L98
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2201771Azc.onPageSelected(int):void");
        }
    };
    public final AObjectS182S0100000_46 f = new AObjectS182S0100000_46(this, 34);
    public final AObjectS170S0100000_33 g = new AObjectS170S0100000_33(this, 134);
    public final AObjectS182S0100000_46 h = new AObjectS182S0100000_46(this, 35);

    public final Integer T() {
        PlayListsViewModel playListsViewModelU = U();
        if (playListsViewModelU != null) {
            return Integer.valueOf(playListsViewModelU.g);
        }
        return null;
    }

    public final PlayListsViewModel U() {
        return (PlayListsViewModel) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData3;
        super.onUnBind();
        PlayListsViewModel playListsViewModelU = U();
        if (playListsViewModelU != null && (nextLiveData3 = playListsViewModelU.b) != null) {
            nextLiveData3.removeObserver(this.f);
        }
        PlayListsViewModel playListsViewModelU2 = U();
        if (playListsViewModelU2 != null && (nextLiveData2 = playListsViewModelU2.f) != null) {
            nextLiveData2.removeObserver(this.g);
        }
        PlayListsViewModel playListsViewModelU3 = U();
        if (playListsViewModelU3 != null && (nextLiveData = playListsViewModelU3.h) != null) {
            nextLiveData.removeObserver(this.h);
        }
    }

    public final void V(String str) {
        ItemMobParam itemMobParam;
        String id;
        String str2;
        String str3;
        String str4;
        String strInvoke;
        String str5;
        Function1<? super Aweme, String> function1;
        NextLiveData<MDMediaStruct> nextLiveData;
        MDMediaStruct value;
        PlayListsViewModel playListsViewModelU = U();
        Integer numValueOf = null;
        if (playListsViewModelU != null) {
            itemMobParam = playListsViewModelU.j;
        } else {
            itemMobParam = null;
        }
        PlayListsViewModel playListsViewModelU2 = U();
        if (playListsViewModelU2 != null && (nextLiveData = playListsViewModelU2.c) != null && (value = nextLiveData.getValue()) != null) {
            id = value.getId();
        } else {
            id = null;
        }
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParam);
        if (itemMobParam != null) {
            str2 = itemMobParam.LJIILLIIL;
        } else {
            str2 = null;
        }
        searchResultClickMobEvent.LJJLIIIJL(str2);
        if (itemMobParam != null) {
            str3 = itemMobParam.LJIILJJIL;
        } else {
            str3 = null;
        }
        searchResultClickMobEvent.LJJLIIIJ(str3);
        if (itemMobParam != null) {
            str4 = itemMobParam.LJIIL;
        } else {
            str4 = null;
        }
        searchResultClickMobEvent.LJJLL(str4);
        if (itemMobParam != null && (function1 = itemMobParam.LJIL) != null) {
            strInvoke = function1.invoke(null);
        } else {
            strInvoke = null;
        }
        searchResultClickMobEvent.LJLI(strInvoke);
        if (itemMobParam != null) {
            str5 = itemMobParam.LJFF;
        } else {
            str5 = null;
        }
        searchResultClickMobEvent.LJJZ(str5);
        searchResultClickMobEvent.LJLLILLLL(id);
        searchResultClickMobEvent.LJLLJ("music_player");
        searchResultClickMobEvent.LJJI("button_type", str);
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        }
        searchResultClickMobEvent.LJJLIIJ(numValueOf);
        searchResultClickMobEvent.LJJIJIIJI("general_search");
        searchResultClickMobEvent.LJLLI(ProfileManager.VERSION);
        searchResultClickMobEvent.LJZ("music_songlist");
        searchResultClickMobEvent.post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ?? EmptyList;
        int width;
        final int height;
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData3;
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData4;
        SearchMusicAladdinPlayList value;
        List<MDMediaStruct> mediaList;
        UrlModel coverLarge;
        this.b = (SearchSwiper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rq2);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tiu);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s5k);
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS650S0100000_46(this, 2));
        }
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS53S0100000_16(this, 48));
        }
        FrameLayout frameLayout3 = this.c;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout3, new ATListenerS650S0100000_46(this, 3));
        }
        FrameLayout frameLayout4 = this.c;
        if (frameLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout4, new ACListenerS53S0100000_16(this, 49));
        }
        C2238608j7 c2238608j7 = new C2238608j7();
        PlayListsViewModel playListsViewModelU = U();
        if (playListsViewModelU != null && (nextLiveData4 = playListsViewModelU.b) != null && (value = nextLiveData4.getValue()) != null && (mediaList = value.getMediaList()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mediaList, 10));
            Iterator it = mediaList.iterator();
            while (it.hasNext()) {
                MDMusic music = ((MDMediaStruct) it.next()).getMusic();
                if (music != null) {
                    coverLarge = music.getCoverLarge();
                } else {
                    coverLarge = null;
                }
                EmptyList.add(coverLarge);
            }
        } else {
            EmptyList = Collections.emptyList();
        }
        SearchSwiper<UrlModel> searchSwiper = this.b;
        if (searchSwiper != null) {
            width = searchSwiper.getWidth();
        } else {
            width = 0;
        }
        SearchSwiper<UrlModel> searchSwiper2 = this.b;
        if (searchSwiper2 != null) {
            height = searchSwiper2.getHeight();
        } else {
            height = 0;
        }
        final int i = (width - height) / 2;
        SearchSwiper<UrlModel> searchSwiper3 = this.b;
        if (searchSwiper3 != null) {
            searchSwiper3.b = c2238608j7;
            ViewPager2.PageTransformer pageTransformer = new ViewPager2.PageTransformer(height, i) { // from class: X.08Ie
                public final int LIZ;
                public final int LIZIZ;
                public final ArrayList<Float> LIZJ;
                public final int LIZLLL;
                public final ArrayList<Integer> LJ;
                public final float LJFF;

                {
                    ArrayList<Float> scales = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(1.0f), Float.valueOf(0.77f), Float.valueOf(0.73f), Float.valueOf(0.67f), Float.valueOf(0.6f), Float.valueOf(0.5f));
                    ArrayList<Integer> positionOffsetRatios = CollectionsKt__CollectionsKt.arrayListOf(19, 11, 5, 0, 0);
                    Intrinsics.checkNotNullParameter(scales, "scales");
                    Intrinsics.checkNotNullParameter(positionOffsetRatios, "positionOffsetRatios");
                    this.LIZ = height;
                    this.LIZIZ = i;
                    this.LIZJ = scales;
                    this.LIZLLL = 7;
                    this.LJ = positionOffsetRatios;
                    this.LJFF = 40.0f;
                }

                @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
                public final void transformPage(View page, float f) {
                    float f2;
                    Intrinsics.checkNotNullParameter(page, "page");
                    if (((int) Math.abs(f)) >= (this.LIZLLL / 2) + 1) {
                        page.setVisibility(8);
                        return;
                    }
                    page.setVisibility(0);
                    float fAbs = Math.abs(f);
                    int i2 = (int) fAbs;
                    Float f3 = this.LIZJ.get(i2);
                    Intrinsics.checkNotNullExpressionValue(f3, "get(...)");
                    float fFloatValue = f3.floatValue();
                    Float f4 = this.LIZJ.get(i2 + 1);
                    Intrinsics.checkNotNullExpressionValue(f4, "get(...)");
                    float fFloatValue2 = fFloatValue - ((fFloatValue - f4.floatValue()) * (fAbs - i2));
                    page.setScaleX(fFloatValue2);
                    page.setScaleY(fFloatValue2);
                    float fAbs2 = Math.abs(f);
                    if (0.0f <= fAbs2 && fAbs2 <= 1.0f) {
                        f2 = (-f) * this.LJFF;
                    } else if (f > 0.0f) {
                        f2 = -this.LJFF;
                    } else {
                        f2 = this.LJFF;
                    }
                    page.setRotationY(f2);
                    float fAbs3 = Math.abs(f);
                    int i3 = (int) fAbs3;
                    Float f5 = this.LIZJ.get(i3);
                    Intrinsics.checkNotNullExpressionValue(f5, "get(...)");
                    float fFloatValue3 = f5.floatValue();
                    Integer num = this.LJ.get(i3);
                    Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                    int iIntValue = num.intValue();
                    int i4 = this.LIZ;
                    float f6 = i3 * i4;
                    float f7 = i4;
                    float f8 = f7 - (fFloatValue3 * f7);
                    float f9 = 2;
                    float f10 = ((f6 - (f8 / f9)) - this.LIZIZ) + ((r1 * iIntValue) / 19);
                    int i5 = i3 + 1;
                    Float f11 = this.LIZJ.get(i5);
                    Intrinsics.checkNotNullExpressionValue(f11, "get(...)");
                    float fFloatValue4 = f11.floatValue();
                    Integer num2 = this.LJ.get(i5);
                    Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
                    int iIntValue2 = num2.intValue();
                    int i6 = this.LIZ;
                    float f12 = i5 * i6;
                    float f13 = i6;
                    float f14 = ((f12 - ((f13 - (fFloatValue4 * f13)) / f9)) - this.LIZIZ) + ((r1 * iIntValue2) / 19);
                    if (f > 0.0f) {
                        f10 = -f10;
                        f14 = -f14;
                    }
                    page.setTranslationX(f10 - ((f10 - f14) * (fAbs3 - i3)));
                    page.setTranslationZ(this.LIZLLL - Math.abs(f));
                    if (((int) Math.abs(f)) == this.LIZLLL / 2) {
                        page.setAlpha(1 - (Math.abs(f) - ((int) Math.abs(f))));
                    }
                }
            };
            ViewPager2 viewPager2 = searchSwiper3.a;
            if (viewPager2 != null) {
                viewPager2.setPageTransformer(pageTransformer);
            }
            C2201771Azc callBack = this.e;
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            searchSwiper3.c = callBack;
            searchSwiper3.e = true;
            searchSwiper3.f = 1;
            searchSwiper3.g = 3;
            int[] iArr = searchSwiper3.d;
            iArr[0] = i;
            iArr[1] = 0;
            iArr[2] = i;
            iArr[3] = 0;
            Intrinsics.checkNotNull(EmptyList);
            searchSwiper3.LIZ(EmptyList);
        }
        PlayListsViewModel playListsViewModelU2 = U();
        if (playListsViewModelU2 != null && (nextLiveData3 = playListsViewModelU2.b) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), this.f);
        }
        PlayListsViewModel playListsViewModelU3 = U();
        if (playListsViewModelU3 != null && (nextLiveData2 = playListsViewModelU3.f) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), this.g);
        }
        PlayListsViewModel playListsViewModelU4 = U();
        if (playListsViewModelU4 != null && (nextLiveData = playListsViewModelU4.h) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), this.h);
        }
    }
}
