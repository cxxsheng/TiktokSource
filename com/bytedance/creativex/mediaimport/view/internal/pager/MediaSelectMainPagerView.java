package com.bytedance.creativex.mediaimport.view.internal.pager;

import X.C0M98;
import X.C0M99;
import X.C0M9E;
import X.C1363740lU1;
import X.C1369710lde;
import X.C1370340lef;
import X.C1374850llw;
import X.C2235351CUg;
import X.C568500MBh;
import X.InterfaceC1370350leg;
import X.InterfaceC744600T2p;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialPagerView;
import com.bytedance.creativex.mediaimport.view.internal.pager.MediaSelectMainPagerView;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class MediaSelectMainPagerView extends BaseMaterialPagerView<C0M99> {
    public final TabLayout LIZJ;
    public final Function1<List<? extends Pair<C568500MBh<C0M99>, ? extends Function1<? super Boolean, Unit>>>, PagerAdapter> LIZLLL;
    public final Function1<List<? extends Pair<C568500MBh<Object>, ? extends Function1<? super Boolean, Unit>>>, PagerAdapter> LJ;
    public final C1370340lef LJFF;
    public final Lazy LJI;
    public final List<C568500MBh<C0M99>> LJII;
    public final PublishSubject<Pair<C568500MBh<C0M99>, Integer>> LJIIIIZZ;

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialPagerView
    public final List<C568500MBh<C0M99>> LIZ() {
        return this.LJII;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialPagerView
    public final PagerAdapter LIZIZ() {
        return ((InterfaceC1370350leg) this.LJI.getValue()).LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(int i, List pages) {
        boolean z;
        Intrinsics.checkNotNullParameter(pages, "pages");
        ((ArrayList) this.LJII).clear();
        ((ArrayList) this.LJII).addAll(pages);
        if (((ArrayList) this.LJII).size() == 1 && this.LJFF.LJ) {
            this.LIZJ.setVisibility(8);
        } else {
            this.LIZJ.setVisibility(0);
        }
        C1363740lU1.LIZIZ(this.LIZJ, ((ArrayList) this.LJII).size());
        List<C568500MBh<C0M99>> list = this.LJII;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C568500MBh pageData = (C568500MBh) next;
            Intrinsics.checkNotNullParameter(pageData, "pageData");
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1369710lde c1369710lde = new C1369710lde(context, 0);
            c1369710lde.setText(pageData.LIZIZ);
            c1369710lde.LIZ(false);
            c1369710lde.setOnlyBoldOnSelection(this.LJFF.LIZLLL);
            c1369710lde.setSelectColor(this.LJFF.LIZIZ);
            c1369710lde.setUnSelectColor(this.LJFF.LIZJ);
            c1369710lde.setDotColor(this.LJFF.LIZ);
            Pair pair = TuplesKt.to(c1369710lde, new ALambdaS913S0100000_29(c1369710lde, 36));
            View view = (View) pair.getFirst();
            Object second = pair.getSecond();
            C1374850llw c1374850llwNewTab = this.LIZJ.newTab();
            c1374850llwNewTab.LJ = view;
            c1374850llwNewTab.LIZJ();
            if (i > 0) {
                TabLayout tabLayout = this.LIZJ;
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                tabLayout.addTab(c1374850llwNewTab, z);
            } else {
                this.LIZJ.addTab(c1374850llwNewTab);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS7S0101000_2(i2, this, 9));
            arrayList.add(second);
            i2 = i3;
        }
        if (((ArrayList) pages).size() == arrayList.size()) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : pages) {
                if (C0M9E.LIZJ((C0M99) ((C568500MBh) obj).LIZ)) {
                    arrayList2.add(obj);
                } else {
                    arrayList3.add(obj);
                }
            }
            List list2 = (List) new Pair(arrayList2, arrayList3).getFirst();
            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.creativex.mediaimport.view.internal.IMediaSelectPagerView.Page<com.bytedance.creativex.mediaimport.repository.api.MaterialCategory>>");
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list2) {
                if (hashSet.add(((C0M99) ((C568500MBh) obj2).LIZ).LIZ())) {
                    arrayList4.add(obj2);
                }
            }
            if (arrayList4.size() == list2.size()) {
                List<Pair> listZip = CollectionsKt___CollectionsKt.zip(pages, arrayList);
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                for (Pair pair2 : listZip) {
                    DATA data = ((C568500MBh) pair2.getFirst()).LIZ;
                    if (listCreateListBuilder.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(pair2);
                        listCreateListBuilder.add(TuplesKt.to(data, arrayList5));
                    } else {
                        Pair pair3 = (Pair) CollectionsKt___CollectionsKt.last(listCreateListBuilder);
                        Object first = pair3.getFirst();
                        Object second2 = pair3.getSecond();
                        if (data.getClass() == first.getClass()) {
                            ((List) second2).add(pair2);
                        } else {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(pair2);
                            listCreateListBuilder.add(TuplesKt.to(data, arrayList6));
                        }
                    }
                }
                List<Pair> listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                ArrayList arrayList7 = new ArrayList();
                for (Pair pair4 : listBuild) {
                    Object first2 = pair4.getFirst();
                    Object second3 = pair4.getSecond();
                    if (first2 instanceof C0M98) {
                        Function1<List<? extends Pair<C568500MBh<C0M99>, ? extends Function1<? super Boolean, Unit>>>, PagerAdapter> function1 = this.LIZLLL;
                        Intrinsics.checkNotNull(second3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Pair<com.bytedance.creativex.mediaimport.view.internal.IMediaSelectPagerView.Page<com.bytedance.creativex.mediaimport.repository.api.MaterialCategory>, kotlin.Function1<kotlin.Boolean, kotlin.Unit>>>");
                        Object objInvoke = function1.invoke(second3);
                        if (objInvoke != null) {
                            arrayList7.add(objInvoke);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                InterfaceC1370350leg interfaceC1370350leg = (InterfaceC1370350leg) this.LJI.getValue();
                Intrinsics.checkNotNull(interfaceC1370350leg, "null cannot be cast to non-null type com.bytedance.creativex.mediaimport.view.internal.pager.IConcatPagerAdapter<androidx.viewpager.widget.PagerAdapter>");
                interfaceC1370350leg.LJIILIIL(arrayList7);
                if (this.LIZ.getAdapter() != null) {
                    this.LIZ.setAdapter(null);
                }
                this.LIZ.setAdapter(((InterfaceC1370350leg) this.LJI.getValue()).LIZIZ());
                if (i > 0) {
                    this.LIZ.setCurrentItem(i);
                    return;
                }
                return;
            }
            StringBuilder sb = new StringBuilder("duplicated local media category types found in ");
            ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList8.add(((C0M99) ((C568500MBh) it2.next()).LIZ).LIZ());
            }
            sb.append(arrayList8);
            String string = sb.toString();
            string.toString();
            throw new IllegalArgumentException(string);
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaSelectMainPagerView(ViewPager innerViewPager, TabLayout innerTabLayout, Function1<? super List<? extends Pair<C568500MBh<C0M99>, ? extends Function1<? super Boolean, Unit>>>, ? extends PagerAdapter> localMediaAdapterCreator, Function1<? super List<? extends Pair<C568500MBh<Object>, ? extends Function1<? super Boolean, Unit>>>, ? extends PagerAdapter> extraAdapterCreator, Function1<? super C1370340lef, Unit> function1) {
        super(innerViewPager);
        Intrinsics.checkNotNullParameter(innerViewPager, "innerViewPager");
        Intrinsics.checkNotNullParameter(innerTabLayout, "innerTabLayout");
        Intrinsics.checkNotNullParameter(localMediaAdapterCreator, "localMediaAdapterCreator");
        Intrinsics.checkNotNullParameter(extraAdapterCreator, "extraAdapterCreator");
        this.LIZJ = innerTabLayout;
        this.LIZLLL = localMediaAdapterCreator;
        this.LJ = extraAdapterCreator;
        C1370340lef c1370340lef = new C1370340lef();
        this.LJFF = c1370340lef;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 59));
        this.LJII = new ArrayList();
        PublishSubject<Pair<C568500MBh<C0M99>, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIIIZZ = publishSubjectCreate;
        if (function1 != null) {
            function1.invoke(c1370340lef);
        }
        innerViewPager.addOnPageChangeListener(new C2235351CUg(this.LIZJ));
        innerTabLayout.addOnTabSelectedListener(new InterfaceC744600T2p() { // from class: X.0lee
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                int i = tab.LIZLLL;
                MediaSelectMainPagerView mediaSelectMainPagerView = this.LIZ;
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(mediaSelectMainPagerView.LJII, i);
                if (orNull != null) {
                    mediaSelectMainPagerView.LIZLLL(i, true);
                    mediaSelectMainPagerView.LJIIIIZZ.onNext(TuplesKt.to(orNull, Integer.valueOf(i)));
                }
            }
        });
    }
}
