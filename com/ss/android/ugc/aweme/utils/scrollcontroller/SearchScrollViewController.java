package com.ss.android.ugc.aweme.utils.scrollcontroller;

import X.AbstractC887460Ykv;
import X.C0ZIG;
import X.C0ZIH;
import X.C0ZIK;
import X.C887630YlC;
import X.C897800Z3v;
import X.C901003Xh;
import X.InterfaceC1177850geC;
import X.InterfaceC871420Y0j;
import X.InterfaceC887440Ykt;
import X.InterfaceC901630ZIo;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.absettings.AmbientScrollDistanceFix;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchScrollViewController extends BaseScrollViewController<LinearLayoutManager, SearchCardUiInfo> {
    public static final /* synthetic */ int r = 0;

    /* renamed from: m, reason: collision with root package name */
    public C0ZIH f13668m;
    public int o;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(983));
    public final C0ZIG p = new C897800Z3v() { // from class: X.0ZIG
        @Override // X.C897800Z3v
        public final void LIZ() {
            int paddingTop;
            int iIntValue;
            SearchScrollViewController searchScrollViewController = this.LIZ;
            C0ZIH c0zih = searchScrollViewController.f13668m;
            if (c0zih != null) {
                c0zih.LJIIJJI(searchScrollViewController.il1());
            }
            if ((!this.LIZ.dl1().isEmpty()) || (!this.LIZ.bl1().isEmpty())) {
                SearchScrollViewController searchScrollViewController2 = this.LIZ;
                C0ZIH c0zih2 = searchScrollViewController2.f13668m;
                if (c0zih2 != null) {
                    int firstVisibleItemPosition = c0zih2.getFirstVisibleItemPosition();
                    searchScrollViewController2.d = 0;
                    int i = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < firstVisibleItemPosition; i3++) {
                        Integer num = searchScrollViewController2.il1().get(Integer.valueOf(i3));
                        int i4 = searchScrollViewController2.d;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            if (i == 0 && i3 != 0) {
                                i = i4 / i3;
                            }
                            i2++;
                            iIntValue = 0;
                        }
                        searchScrollViewController2.d = i4 + iIntValue;
                    }
                    if (firstVisibleItemPosition != 0 && searchScrollViewController2.d == 0 && i == 0) {
                        searchScrollViewController2.d = -c0zih2.computeVerticalScrollOffset();
                    } else {
                        int iLJIIIIZZ = c0zih2.LJIIIIZZ(firstVisibleItemPosition);
                        if (iLJIIIIZZ > 0 && (!SearchIterationCodeSettings.LIZIZ("fix_ambient_distance_calculate"))) {
                            iLJIIIIZZ = -iLJIIIIZZ;
                        }
                        searchScrollViewController2.d = -(searchScrollViewController2.d + ((i * i2) - iLJIIIIZZ));
                        if (!C860140Xhx.LIZ() && searchScrollViewController2.d > 0) {
                            searchScrollViewController2.d = 0;
                        }
                    }
                    if (C860140Xhx.LIZ()) {
                        int i5 = searchScrollViewController2.d;
                        View viewZW = searchScrollViewController2.zW();
                        if (viewZW != null) {
                            paddingTop = viewZW.getPaddingTop();
                        } else {
                            paddingTop = 0;
                        }
                        int i6 = i5 - paddingTop;
                        searchScrollViewController2.d = i6;
                        if (i6 > 0) {
                            searchScrollViewController2.d = 0;
                        }
                    }
                }
                this.LIZ.Va();
            }
        }
    };
    public final C0ZIK q = new AppBarLayout.OnOffsetChangedListener() { // from class: X.0ZIK
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            SearchScrollViewController searchScrollViewController = this.a;
            if (searchScrollViewController.e != i) {
                searchScrollViewController.e = i;
                if ((!searchScrollViewController.dl1().isEmpty()) || (!this.a.bl1().isEmpty())) {
                    SearchScrollViewController searchScrollViewController2 = this.a;
                    C0ZIH c0zih = searchScrollViewController2.f13668m;
                    if (c0zih != null) {
                        c0zih.LJIIJJI(searchScrollViewController2.il1());
                    }
                    this.a.Va();
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    public final void Yk1(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    public final void fl1(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // X.InterfaceC1177480gdb
    public final boolean z20() {
        return true;
    }

    @Override // X.C0ZIT, X.InterfaceC1177480gdb
    public final int mQ0() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.C0ZIT, X.InterfaceC1177480gdb
    public final int ra() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void reset() {
        il1().clear();
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final AppBarLayout Pa() {
        C0ZIH c0zih = this.f13668m;
        if (c0zih != null) {
            return c0zih.LJIILL();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final int Zf() {
        C0ZIH c0zih = this.f13668m;
        if (c0zih != null) {
            return c0zih.LJ();
        }
        return 0;
    }

    public final HashMap<Integer, Integer> il1() {
        return (HashMap) this.n.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ZIV] */
    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    public final void refresh() {
        reset();
        C0ZIH c0zih = this.f13668m;
        if (c0zih != 0) {
            c0zih.LJII(new View.OnLayoutChangeListener() { // from class: X.0ZIV
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    SearchScrollViewController searchScrollViewController = this.a;
                    C0ZIH c0zih2 = searchScrollViewController.f13668m;
                    if (c0zih2 != null) {
                        c0zih2.LJIIJJI(searchScrollViewController.il1());
                    }
                    this.a.Va();
                    C0ZIH c0zih3 = this.a.f13668m;
                    if (c0zih3 != null) {
                        c0zih3.LJI(this);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final DoubleBallSwipeRefreshLayout refreshLayout() {
        C0ZIH c0zih = this.f13668m;
        if (c0zih != null) {
            return c0zih.LJIIJ();
        }
        return null;
    }

    @Override // X.C0ZIT, X.InterfaceC1177480gdb
    public final void ZU0() {
        if (!dl1().isEmpty()) {
            gl1();
            Va();
        }
    }

    @Override // X.C0ZIT, X.InterfaceC1177480gdb
    public final void co0() {
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 1056);
        if (SearchAmbientOptimizeSettings.LJIIIIZZ) {
            aLambdaS852S0100000_21.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void Va() {
        C0ZIH c0zih;
        Integer numValueOf;
        float f = this.d + this.e;
        Iterator<T> it = dl1().iterator();
        while (it.hasNext()) {
            ((InterfaceC1177850geC) it.next()).LIZ(f);
        }
        Iterator<T> it2 = bl1().iterator();
        while (it2.hasNext()) {
            ((InterfaceC901630ZIo) it2.next()).Mq(-f);
        }
        if (((Boolean) AmbientScrollDistanceFix.LIZ.getValue()).booleanValue()) {
            C0ZIH c0zih2 = this.f13668m;
            if (c0zih2 != null && c0zih2.getFirstVisibleItemPosition() == 0 && (c0zih = this.f13668m) != null) {
                Integer numValueOf2 = Integer.valueOf(c0zih.LJIIIIZZ(0));
                C0ZIH c0zih3 = this.f13668m;
                if (c0zih3 != null) {
                    numValueOf = Integer.valueOf(c0zih3.LIZ());
                } else {
                    numValueOf = null;
                }
                if (numValueOf2.equals(numValueOf)) {
                    this.d = 0;
                    return;
                }
                return;
            }
            return;
        }
        C0ZIH c0zih4 = this.f13668m;
        if (c0zih4 == null || c0zih4.LIZIZ() != 0) {
            return;
        }
        this.d = 0;
    }

    @Override // X.C0ZIT, X.InterfaceC1177480gdb
    public final int CP(int i) {
        AbstractC887460Ykv abstractC887460YkvLIZJ;
        DividerCard dividerCard;
        C887630YlC value;
        SearchCommonCard searchCommonCard;
        C0ZIH c0zih = this.f13668m;
        if (c0zih != null && (abstractC887460YkvLIZJ = c0zih.LIZJ(i)) != null) {
            InterfaceC887440Ykt interfaceC887440YktLJJZZIII = null;
            if ((abstractC887460YkvLIZJ instanceof SearchCommonCard) && (searchCommonCard = (SearchCommonCard) abstractC887460YkvLIZJ) != null) {
                interfaceC887440YktLJJZZIII = searchCommonCard.LJJZZIII("card_divider");
            }
            if ((interfaceC887440YktLJJZZIII instanceof DividerCard) && (dividerCard = (DividerCard) interfaceC887440YktLJJZZIII) != null && dividerCard.LIZLLL.isInitialized() && (value = dividerCard.LIZLLL.getValue()) != null && value.getVisibility() == 0) {
                return value.getLayoutParams().height;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hl1(java.util.List<com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo> r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.OuterControlBgNumAB.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.OuterControlBgNumAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L18
            boolean r0 = r5.c
            if (r0 == 0) goto L18
            return
        L18:
            r0 = 0
            r5.a = r0
            int r4 = r6.size()
            r3 = 0
        L20:
            if (r3 >= r4) goto L45
            com.ss.android.ugc.aweme.discover.absettings.AmbientCalculateHeightOpt r0 = com.ss.android.ugc.aweme.discover.absettings.AmbientCalculateHeightOpt.INSTANCE
            boolean r0 = r0.getEnable()
            r2 = 1
            if (r0 == 0) goto L46
            java.lang.Object r1 = r6.get(r3)
            com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r1 = (com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo) r1
            if (r1 == 0) goto L67
            int r0 = r1.isInBackGround()
            if (r0 != r2) goto L3f
            int r0 = r3 + 1
            r5.a = r0
            if (r1 == 0) goto L67
        L3f:
            int r0 = r1.getActivityCardBottom()
            if (r0 != r2) goto L67
        L45:
            return
        L46:
            java.lang.Object r0 = r6.get(r3)
            com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r0 = (com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo) r0
            if (r0 == 0) goto L67
            int r0 = r0.getActivityCardBottom()
            if (r0 != r2) goto L67
            java.lang.Object r0 = r6.get(r3)
            com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r0 = (com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo) r0
            if (r0 == 0) goto L67
            int r0 = r0.isInBackGround()
            if (r0 != r2) goto L67
            int r0 = r3 + 1
            r5.a = r0
            return
        L67:
            int r3 = r3 + 1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController.hl1(java.util.List):void");
    }

    @Override // X.InterfaceC1177480gdb
    public final int oh(int i, int i2) {
        C0ZIH c0zih;
        AbstractC887460Ykv abstractC887460YkvLIZJ;
        SearchCommonCard searchCommonCard;
        InterfaceC871420Y0j interfaceC871420Y0jLJJZ;
        String viewTag;
        int iIntValue;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i < i2) {
            Integer num = il1().get(Integer.valueOf(i));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                if (i3 == 0 && i != 0) {
                    i3 = i5 / i;
                }
                i4++;
                iIntValue = 0;
            }
            i5 += iIntValue;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getItemRangeHeight] position:");
            sb.append(i);
            sb.append(" height:");
            sb.append(num);
            StringBuilderCache.release(sb);
            i++;
        }
        int i6 = i5 + (i3 * i4);
        if ((!SearchIterationCodeSettings.LIZIZ("fix_ambient_height")) && (c0zih = this.f13668m) != null && (abstractC887460YkvLIZJ = c0zih.LIZJ(i2 - 1)) != null && (interfaceC871420Y0jLJJZ = (searchCommonCard = (SearchCommonCard) abstractC887460YkvLIZJ).LJJZ()) != null && interfaceC871420Y0jLJJZ.isShowing()) {
            View view = searchCommonCard.getView();
            InterfaceC871420Y0j interfaceC871420Y0jLJJZ2 = searchCommonCard.LJJZ();
            if (interfaceC871420Y0jLJJZ2 != null) {
                viewTag = interfaceC871420Y0jLJJZ2.getViewTag();
            } else {
                viewTag = null;
            }
            int height = view.findViewWithTag(viewTag).getHeight();
            if (!SearchAmbientOptimizeSettings.LIZLLL) {
                height += (int) C901003Xh.LIZ(4.0f);
            }
            return i6 - height;
        }
        return i6;
    }
}
