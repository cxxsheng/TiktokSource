package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C00CW;
import X.C1000490c28;
import X.C1000820c2f;
import X.C1002310c54;
import X.C1009660cGv;
import X.C1690660tzJ;
import X.C787880Uoh;
import X.C788130Up6;
import X.C973590bKk;
import X.C973980bLN;
import X.C975700bO9;
import X.C976290bP6;
import X.C978480bSd;
import X.C978570bSm;
import X.C979490bUG;
import X.C981220bX3;
import X.C983430bac;
import X.C983440bad;
import X.C983450bae;
import X.C983470bag;
import X.C983480bah;
import X.C983660baz;
import X.C983670bb0;
import X.C983680bb1;
import X.C984040bbb;
import X.C984530bcO;
import X.C984680bcd;
import X.C984700bcf;
import X.C990460blx;
import X.C990910bmg;
import X.C992170boi;
import X.C997000bwV;
import X.C998170byO;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC975440bNj;
import X.InterfaceC975880bOR;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import X.InterfaceC983120ba7;
import X.InterfaceC983250baK;
import X.InterfaceC983540ban;
import X.InterfaceC983560bap;
import X.InterfaceC983600bat;
import X.InterfaceC983740bb7;
import X.InterfaceC983900bbN;
import X.InterfaceC983930bbQ;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.aweme.groupon.basic.ui.AppCompatAppBarLayout;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GuessLikeInsertData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.vh.NearbyDualFeedViewModel;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2HorizontalViewPager;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2FeedComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.MultiTabFeedAbilityProxy;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyC2FeedComponent extends AbstractC981210bX2 implements InterfaceC975880bOR, InterfaceC973700bKv, InterfaceC983120ba7, InterfaceC983930bbQ, InterfaceC983540ban {
    public C983470bag A;
    public final C978480bSd B;
    public final C983480bah C;
    public final Disposable D;
    public NearbyC2HorizontalViewPager i;
    public FrameLayout j;
    public CustomTabLayout k;
    public AppBarLayout l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f7943m;
    public PagerAdapter n;
    public final C983440bad o;
    public final C983430bac p;
    public boolean q;
    public boolean r;
    public final C984680bcd s;

    /* renamed from: t, reason: collision with root package name */
    public final HashSet<Integer> f7944t;
    public final List<RecyclerView.OnScrollListener> u;
    public List<? extends NearbyC2CardData> v;
    public int w;
    public NearbyC2HomepageRequestViewModel x;
    public C984040bbb y;
    public int z;

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC983720bb5
    public final C983430bac getViewModel() {
        return this.p;
    }

    @Override // X.InterfaceC983930bbQ
    public final void LJIIIIZZ() {
        LJIJ("tab_scroll");
    }

    @Override // X.InterfaceC983720bb5
    public final List<FeedTabInfo> o7() {
        return this.p.LIZJ();
    }

    public final void LJIJJLI() {
        C979490bUG.LIZ(new C978570bSm("bubble", "element_guide_bubble", false), this.e);
    }

    @Override // X.InterfaceC983720bb5
    public final int re0() {
        return ((CopyOnWriteArrayList) this.p.LIZJ()).size();
    }

    @Override // X.InterfaceC983720bb5
    public final int HC0() {
        C983430bac c983430bac = this.p;
        c983430bac.getClass();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentTabId:");
        sb.append(c983430bac.LIZIZ);
        log.d("GrouponTabViewModel", StringBuilderCache.release(sb));
        return c983430bac.LIZIZ;
    }

    @Override // X.InterfaceC983720bb5
    public final List<Integer> IX0() {
        C983430bac c983430bac = this.p;
        if (c983430bac.LIZLLL) {
            List<FeedTabInfo> listLIZJ = c983430bac.LIZJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            Iterator<FeedTabInfo> it = listLIZJ.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getTabId()));
            }
            return arrayList;
        }
        return null;
    }

    @Override // X.InterfaceC983720bb5
    public final int J6() {
        Collection<WeakReference<Fragment>> collectionValues = this.o.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((Reference) obj).get() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @Override // X.InterfaceC983540ban
    public final void LJIIJ() {
        InterfaceC983250baK interfaceC983250baK;
        InterfaceC983740bb7 interfaceC983740bb7XR;
        WeakReference<Fragment> weakReference = this.o.LIZ.get(Integer.valueOf(HC0()));
        ActivityResultCaller activityResultCaller = null;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        }
        if ((activityResultCaller instanceof InterfaceC983250baK) && (interfaceC983250baK = (InterfaceC983250baK) activityResultCaller) != null && (interfaceC983740bb7XR = interfaceC983250baK.xR()) != null) {
            interfaceC983740bb7XR.LJIIJJI();
        }
    }

    @Override // X.InterfaceC983720bb5
    public final List<InterfaceC983900bbN> ha() {
        InterfaceC983600bat interfaceC983600batLIZ;
        ArrayList arrayList = new ArrayList();
        for (ActivityResultCaller activityResultCaller : this.o.LIZIZ()) {
            if ((activityResultCaller instanceof InterfaceC983250baK) && (interfaceC983600batLIZ = ((InterfaceC983560bap) activityResultCaller).uD().LIZ(InterfaceC983900bbN.class)) != null) {
                arrayList.add(interfaceC983600batLIZ);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        C997000bwV.LIZIZ.LIZIZ(this.a, this);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        MultiTabFeedAbilityProxy multiTabFeedAbilityProxy = new MultiTabFeedAbilityProxy(this.a);
        C990460blx lifecycleOwner = this.a.getLifecycleOwner();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC980900bWX.class, multiTabFeedAbilityProxy, lifecycleOwner);
        NearbyPageType pageType = this.e;
        C990460blx lifecycleOwner2 = this.a.getLifecycleOwner();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
        C787880Uoh.LIZ.put(pageType, new WeakReference<>(lifecycleOwner2));
    }

    @Override // X.InterfaceC983720bb5
    public final Map<String, String> Je() {
        String tabName;
        C983430bac c983430bac = this.p;
        if (c983430bac.LIZLLL) {
            Pair[] pairArr = new Pair[3];
            FeedTabInfo feedTabInfo = (FeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(c983430bac.LJ, c983430bac.LIZJ);
            if (feedTabInfo == null || (tabName = feedTabInfo.getTabName()) == null) {
                tabName = "推荐";
            }
            pairArr[0] = TuplesKt.to("homepage_life_tab_name", tabName);
            pairArr[1] = TuplesKt.to("homepage_life_tab_rank", String.valueOf(this.p.LIZJ + 1));
            pairArr[2] = TuplesKt.to("homepage_life_tab_id", String.valueOf(HC0()));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C998170byO.LIZ(mapMutableMapOf, "nearby_enter_id");
            C998170byO.LIZ(mapMutableMapOf, "nearby_homepage_track_param");
            return mapMutableMapOf;
        }
        return null;
    }

    public final void LJIL() {
        AppCompatAppBarLayout appCompatAppBarLayout;
        int height;
        Context contextLJIILIIL = LJIILIIL();
        if (contextLJIILIIL == null) {
            return;
        }
        AppBarLayout appBarLayout = this.l;
        if ((appBarLayout instanceof AppCompatAppBarLayout) && (appCompatAppBarLayout = (AppCompatAppBarLayout) appBarLayout) != null) {
            CustomTabLayout customTabLayout = this.k;
            if (customTabLayout != null && (height = customTabLayout.getHeight()) > 0) {
                appCompatAppBarLayout.setTabLayoutHeight(height);
            }
            if (C00CW.LIZ && this.r && this.p.LIZLLL) {
                if (!appCompatAppBarLayout.a) {
                    appCompatAppBarLayout.a = true;
                    appCompatAppBarLayout.invalidate();
                }
                NearbyC2HorizontalViewPager nearbyC2HorizontalViewPager = this.i;
                if (nearbyC2HorizontalViewPager != null) {
                    nearbyC2HorizontalViewPager.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJIILIIL, R.color.__res_0x7f0614b3)));
                    return;
                }
                return;
            }
            if (appCompatAppBarLayout.a) {
                appCompatAppBarLayout.a = false;
                appCompatAppBarLayout.invalidate();
            }
            NearbyC2HorizontalViewPager nearbyC2HorizontalViewPager2 = this.i;
            if (nearbyC2HorizontalViewPager2 == null) {
                return;
            }
            nearbyC2HorizontalViewPager2.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJIILIIL, R.color.transparent)));
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        C984680bcd c984680bcd = this.s;
        c984680bcd.getClass();
        EventBusWrapper.unregister(c984680bcd);
        this.o.LIZ.clear();
        ((ArrayList) this.u).clear();
        NearbyPageType pageType = this.e;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Reference reference = (Reference) ((LinkedHashMap) C787880Uoh.LIZ).get(pageType);
        if (reference != null) {
            reference.clear();
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LIZ(this.C);
        }
        C1009660cGv.LIZJ(this);
        C983470bag c983470bag = this.A;
        if (c983470bag != null) {
            c983470bag.LIZ();
        }
        this.A = null;
        if (!this.D.isDisposed()) {
            this.D.dispose();
        }
    }

    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2FeedComponent$onViewCreated$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<GuessLikeInsertData, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, NearbyC2FeedComponent.class, "insertFeedCard", "insertFeedCard(Lcom/bytedance/locallife/aweme/groupon/bizmodule/feed/task/GuessLikeInsertData;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GuessLikeInsertData guessLikeInsertData) {
            invoke2(guessLikeInsertData);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(GuessLikeInsertData p0) {
            C984530bcO c984530bcO;
            int iIntValue;
            GuessLikePageViewModel guessLikePageViewModel;
            String str;
            String strLJFF;
            Map<String, GuessLikeNode> mapLJ;
            GuessLikeNode guessLikeNode;
            C992170boi c992170boiLIZIZ;
            int iIndexOf;
            List<C992170boi> list;
            Intrinsics.checkNotNullParameter(p0, "p0");
            NearbyC2FeedComponent nearbyC2FeedComponent = (NearbyC2FeedComponent) this.receiver;
            nearbyC2FeedComponent.getClass();
            Integer tabId = p0.getTabId();
            if (tabId != null) {
                int iIntValue2 = tabId.intValue();
                final GuessLikeNode guessLikeNodeObtainFinalGuessLikeNode = p0.obtainFinalGuessLikeNode();
                if (guessLikeNodeObtainFinalGuessLikeNode != null) {
                    InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2FeedComponent.a);
                    if (interfaceC980900bWXLIZ != null) {
                        interfaceC980900bWXLIZ.j5(true);
                    }
                    nearbyC2FeedComponent.LJJ(Integer.valueOf(iIntValue2));
                    WeakReference<Fragment> weakReference = nearbyC2FeedComponent.o.LIZ.get(Integer.valueOf(iIntValue2));
                    Fragment fragment = null;
                    if (weakReference != null) {
                        fragment = weakReference.get();
                    }
                    if ((fragment instanceof C984530bcO) && (c984530bcO = (C984530bcO) fragment) != null) {
                        InterfaceC975440bNj interfaceC975440bNj = new InterfaceC975440bNj() { // from class: X.0bNi
                            @Override // X.InterfaceC975440bNj
                            public final RemoveType LIZ(C992170boi model) {
                                String string;
                                Object obj;
                                Intrinsics.checkNotNullParameter(model, "model");
                                String strLJJIFFI = model.LJJIFFI();
                                Map<String, Object> mapLIZIZ = guessLikeNodeObtainFinalGuessLikeNode.LIZIZ();
                                if (mapLIZIZ != null && (obj = mapLIZIZ.get("card_id")) != null) {
                                    string = obj.toString();
                                } else {
                                    string = null;
                                }
                                if (Intrinsics.areEqual(strLJJIFFI, string)) {
                                    return RemoveType.REMOVE_ALL;
                                }
                                return RemoveType.NOT_REMOVE;
                            }
                        };
                        GuessLikeContainer guessLikeContainer = c984530bcO.g;
                        if (guessLikeContainer != null) {
                            List<? extends InterfaceC975440bNj> removeCondition = CollectionsKt__CollectionsJVMKt.listOf(interfaceC975440bNj);
                            Intrinsics.checkNotNullParameter(removeCondition, "removeCondition");
                            if (!removeCondition.isEmpty()) {
                                guessLikeContainer.d.LLLLLIL(removeCondition);
                            }
                        }
                        Integer index = p0.getIndex();
                        int iIndexOf2 = 0;
                        if (index != null) {
                            iIntValue = index.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        GuessLikeContainer guessLikeContainer2 = c984530bcO.g;
                        if (guessLikeContainer2 != null && (guessLikePageViewModel = guessLikeContainer2.c.c) != null && (str = guessLikeNodeObtainFinalGuessLikeNode.LJIIIIZZ) != null && iIntValue >= 0) {
                            Map<String, GuessLikeNode> mapLJ2 = guessLikePageViewModel.LJ();
                            if ((mapLJ2 != null && mapLJ2.containsKey(str)) || (strLJFF = guessLikeNodeObtainFinalGuessLikeNode.LJFF()) == null || (mapLJ = guessLikePageViewModel.LJ()) == null || (guessLikeNode = mapLJ.get(strLJFF)) == null || (c992170boiLIZIZ = guessLikePageViewModel.b.b.LIZIZ(guessLikeNodeObtainFinalGuessLikeNode)) == null) {
                                return;
                            }
                            guessLikePageViewModel.d.put(str, c992170boiLIZIZ);
                            String strLJJIFFI = c992170boiLIZIZ.LJJIFFI();
                            if (strLJJIFFI != null) {
                                guessLikePageViewModel.e.add(strLJJIFFI);
                            }
                            Map<String, GuessLikeNode> mapLJ3 = guessLikePageViewModel.LJ();
                            if (mapLJ3 != null) {
                                mapLJ3.put(str, guessLikeNodeObtainFinalGuessLikeNode);
                            }
                            List<String> listLIZLLL = guessLikeNode.LIZLLL();
                            if (listLIZLLL == null) {
                                listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
                            }
                            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZLLL);
                            if (mutableList.size() > iIntValue) {
                                mutableList.add(iIntValue, str);
                                guessLikeNode.LJIILJJIL(mutableList);
                            } else {
                                mutableList.add(str);
                                guessLikeNode.LJIILJJIL(mutableList);
                            }
                            Map<String, List<String>> mapLIZLLL = guessLikePageViewModel.LIZLLL();
                            if (mapLIZLLL != null) {
                                mapLIZLLL.put(str, CollectionsKt__CollectionsKt.emptyList());
                            }
                            Map<String, List<String>> mapLIZLLL2 = guessLikePageViewModel.LIZLLL();
                            if (mapLIZLLL2 != null) {
                                mapLIZLLL2.put(strLJFF, mutableList);
                            }
                            List<String> listLIZIZ = guessLikePageViewModel.LIZIZ("body");
                            if (listLIZIZ == null || (iIndexOf = ((ArrayList) listLIZIZ).indexOf(str)) < 0) {
                                iIndexOf = 0;
                            }
                            if (iIndexOf > ((ArrayList) guessLikePageViewModel.f).size()) {
                                ((ArrayList) guessLikePageViewModel.f).add(c992170boiLIZIZ);
                            } else {
                                ((ArrayList) guessLikePageViewModel.f).add(iIndexOf, c992170boiLIZIZ);
                            }
                            GuessLikePageViewModel guessLikePageViewModel2 = guessLikeContainer2.c.c;
                            if (guessLikePageViewModel2 != null && (list = guessLikePageViewModel2.f) != null) {
                                iIndexOf2 = ((ArrayList) list).indexOf(c992170boiLIZIZ);
                            }
                            GuessLikeAdapter guessLikeAdapter = guessLikeContainer2.d;
                            guessLikeAdapter.getClass();
                            if (iIndexOf2 < 0) {
                                return;
                            }
                            synchronized (guessLikeAdapter.k) {
                                if (iIndexOf2 < guessLikeAdapter.c.size()) {
                                    guessLikeAdapter.c.add(iIndexOf2, c992170boiLIZIZ);
                                } else {
                                    guessLikeAdapter.c.add(c992170boiLIZIZ);
                                }
                                guessLikeAdapter.notifyDataSetChanged();
                                guessLikeAdapter.LLLLL();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC983720bb5
    public final void LJLZ(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.u).add(listener);
    }

    @Override // X.InterfaceC983720bb5
    public final void removeScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.u).remove(listener);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZIZ(params);
        NearbyPageLifecycleType nearbyPageLifecycleType = params.LIZ;
        if (nearbyPageLifecycleType == NearbyPageLifecycleType.TOP_TAB || nearbyPageLifecycleType == NearbyPageLifecycleType.BOTTOM_TAB) {
            C978480bSd c978480bSd = this.B;
            c978480bSd.getClass();
            c978480bSd.LIZ = System.currentTimeMillis();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(params);
        NearbyPageLifecycleType nearbyPageLifecycleType = params.LIZ;
        if (nearbyPageLifecycleType == NearbyPageLifecycleType.TOP_TAB || nearbyPageLifecycleType == NearbyPageLifecycleType.BOTTOM_TAB) {
            this.B.LIZ(params, this.e);
        }
    }

    public final void LJIJ(String str) {
        PopupWindow popupWindow;
        C984040bbb c984040bbb;
        C984040bbb c984040bbb2 = this.y;
        if (c984040bbb2 != null && (popupWindow = c984040bbb2.LIZJ) != null && popupWindow.isShowing() && (c984040bbb = this.y) != null) {
            c984040bbb.LIZLLL(str);
        }
    }

    @Override // X.InterfaceC983720bb5
    public final int Lw0(int i) {
        FeedTabInfo feedTabInfo = (FeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(this.p.LJ, i);
        if (feedTabInfo != null) {
            return feedTabInfo.getTabId();
        }
        return 0;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfigurationChanged(C1000820c2f event) {
        CustomTabLayout customTabLayout;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1000490c28.LIZJ() && (customTabLayout = this.k) != null) {
            customTabLayout.LJIIJ();
        }
    }

    public final void LJJ(Integer num) {
        int tabId;
        C983430bac c983430bac = this.p;
        if (!c983430bac.LIZLLL) {
            if (num != null) {
                tabId = num.intValue();
            } else {
                tabId = FeedTab.RECOMMEND.getTabId();
            }
            c983430bac.LJFF(tabId, 0, false);
            return;
        }
        if (num != null) {
            cu(num.intValue());
            return;
        }
        CustomTabLayout customTabLayout = this.k;
        if (customTabLayout == null) {
            return;
        }
        customTabLayout.LJIIIIZZ(0);
    }

    @Override // X.InterfaceC983720bb5
    public final void Ny(boolean z) {
        InterfaceC983250baK interfaceC983250baK;
        InterfaceC983740bb7 interfaceC983740bb7XR;
        WeakReference<Fragment> weakReference = this.o.LIZ.get(Integer.valueOf(HC0()));
        ActivityResultCaller activityResultCaller = null;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        }
        if ((activityResultCaller instanceof InterfaceC983250baK) && (interfaceC983250baK = (InterfaceC983250baK) activityResultCaller) != null && (interfaceC983740bb7XR = interfaceC983250baK.xR()) != null) {
            interfaceC983740bb7XR.j5(z);
        }
    }

    @Override // X.InterfaceC983720bb5
    public final void cu(int i) {
        CustomTabLayout customTabLayout;
        Iterator it = ((CopyOnWriteArrayList) this.p.LIZJ()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((FeedTabInfo) it.next()).getTabId() == i) {
                if (i2 >= 0 && i2 < re0() && (customTabLayout = this.k) != null) {
                    customTabLayout.LJIIIIZZ(i2);
                    return;
                }
                return;
            }
            i2++;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        C984040bbb c984040bbb = this.y;
        if (c984040bbb != null) {
            c984040bbb.LIZLLL("others");
        }
        C983430bac c983430bac = this.p;
        Iterator<FeedTabInfo> it = c983430bac.LJ.iterator();
        while (it.hasNext()) {
            FeedTabInfo next = it.next();
            C983450bae c983450bae = (C983450bae) ((LinkedHashMap) c983430bac.LJFF).get(Integer.valueOf(next.getTabId()));
            if (c983450bae != null) {
                c983450bae.LJIJI.setValue(c1690660tzJ);
            }
        }
    }

    @Override // X.InterfaceC983720bb5
    public final InterfaceC983250baK oe0(int i) {
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.o.LIZ.get(Integer.valueOf(i));
        if (weakReference != null) {
            fragment = weakReference.get();
        } else {
            fragment = null;
        }
        if (!(fragment instanceof InterfaceC983250baK)) {
            return null;
        }
        return (InterfaceC983250baK) fragment;
    }

    public final void LJIIZILJ(int i) {
        Boolean value;
        InterfaceC983740bb7 interfaceC983740bb7XR;
        MutableLiveData<Boolean> mutableLiveDataIsAppbarLayoutNotCollapsed;
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (mutableLiveDataIsAppbarLayoutNotCollapsed = nearbyContainerViewModelLJII.isAppbarLayoutNotCollapsed()) != null) {
            value = mutableLiveDataIsAppbarLayoutNotCollapsed.getValue();
        } else {
            value = null;
        }
        C983450bae c983450baeLIZLLL = this.p.LIZLLL(Lw0(i));
        if (c983450baeLIZLLL != null) {
            c983450baeLIZLLL.LIZLLL = System.currentTimeMillis();
        }
        C973980bLN c973980bLNLIZ = C976290bP6.LIZ(this.c);
        if (c973980bLNLIZ != null) {
            Integer numValueOf = Integer.valueOf(Lw0(i));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (numValueOf != null) {
                numValueOf.intValue();
                if (jCurrentTimeMillis > 0) {
                    c973980bLNLIZ.a.put(numValueOf, Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE) || (c983450baeLIZLLL != null && c983450baeLIZLLL.LIZ())) {
            AppBarLayout appBarLayout = this.l;
            if (appBarLayout != null) {
                appBarLayout.setExpanded(false);
            }
            InterfaceC983250baK interfaceC983250baKOe0 = oe0(Lw0(i));
            if (interfaceC983250baKOe0 != null && (interfaceC983740bb7XR = interfaceC983250baKOe0.xR()) != null) {
                interfaceC983740bb7XR.LJJIJL();
                return;
            }
            return;
        }
        AppBarLayout appBarLayout2 = this.l;
        if (appBarLayout2 == null) {
            return;
        }
        appBarLayout2.setExpanded(false);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        List<C990910bmg> visibleItem;
        C983660baz c983660baz;
        super.handleResumeP(c1690660tzJ);
        if (c1690660tzJ != null && (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4)) {
            this.f7944t.clear();
            CustomTabLayout customTabLayout = this.k;
            if (customTabLayout != null && (visibleItem = customTabLayout.getVisibleItem()) != null) {
                for (C990910bmg c990910bmg : visibleItem) {
                    if (c990910bmg != null && (c983660baz = c990910bmg.LIZIZ) != null) {
                        if (this.f7944t.add(Integer.valueOf(c983660baz.LIZJ))) {
                            C983660baz c983660baz2 = c990910bmg.LIZIZ;
                            C983670bb0 c983670bb0 = new C983670bb0(c983660baz2.LIZ, c983660baz2.LIZJ, c990910bmg.LIZLLL + 1, c983660baz2.LJ);
                            NearbyPageType pageType = this.e;
                            Intrinsics.checkNotNullParameter(pageType, "pageType");
                            C1002310c54.LIZJ("homepage_life_tab_show", C983680bb1.LIZIZ(c983670bb0, pageType));
                        }
                    }
                }
            }
        }
        C983430bac c983430bac = this.p;
        Iterator<FeedTabInfo> it = c983430bac.LJ.iterator();
        while (it.hasNext()) {
            C983450bae c983450bae = (C983450bae) ((LinkedHashMap) c983430bac.LJFF).get(Integer.valueOf(it.next().getTabId()));
            if (c983450bae != null) {
                c983450bae.LJIJ.setValue(c1690660tzJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x015a  */
    @Override // X.InterfaceC973700bKv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C973460bKX r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2FeedComponent.LJJII(X.0bKX):void");
    }

    @Override // X.InterfaceC983120ba7
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Iterator<RecyclerView.OnScrollListener> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().onScrollStateChanged(recyclerView, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bcd] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0bah] */
    public NearbyC2FeedComponent(final InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.o = new C983440bad();
        this.p = new C983430bac(this.e);
        this.q = true;
        this.s = new Object(nearbyC2Context) { // from class: X.0bcd
            public final InterfaceC973680bKt LIZ;

            {
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                this.LIZ = nearbyC2Context;
            }

            @Subscribe
            public final void onVideoEvent(C21629419e5 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Object obj = event.LIZIZ;
                if ((obj instanceof String) && obj != null && event.LIZ == 13) {
                    NearbyDualFeedViewModel nearbyDualFeedViewModel = (NearbyDualFeedViewModel) ViewModelProviders.of(this.LIZ.getFragment()).get(NearbyDualFeedViewModel.class);
                    NearbyPageType pageType = this.LIZ.getPageType();
                    nearbyDualFeedViewModel.getClass();
                    Intrinsics.checkNotNullParameter(pageType, "<set-?>");
                    nearbyDualFeedViewModel.c = pageType;
                    nearbyDualFeedViewModel.d.setValue(obj);
                }
            }
        };
        this.f7944t = new HashSet<>();
        this.u = new ArrayList();
        this.B = new C978480bSd();
        this.C = new AppBarStateChangeListener() { // from class: X.0bah
            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener, com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                super.onOffsetChanged(appBarLayout, i);
                NearbyC2FeedComponent nearbyC2FeedComponent = this.b;
                int i2 = i - nearbyC2FeedComponent.z;
                if (i2 >= 1 || i2 <= -1) {
                    nearbyC2FeedComponent.LJIJ("appbar_scroll");
                }
                this.b.z = i;
            }

            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
            public final void LIZ(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i) {
                RecyclerView recyclerView;
                Intrinsics.checkNotNullParameter(state, "state");
                if (NearbyC2MultiTabOptExperiment.LIZJ().LJ() && this.b.w != i) {
                    C984610bcW c984610bcWLIZ = C976310bP8.LIZ(nearbyC2Context.getFragment());
                    if (c984610bcWLIZ != null && (recyclerView = c984610bcWLIZ.d) != null) {
                        recyclerView.requestLayout();
                    }
                    this.b.w = i;
                }
            }
        };
        this.D = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 117), 11));
    }

    @Override // X.InterfaceC983720bb5
    public final void cg1(Integer num, List tabList) {
        int tabId;
        PagerAdapter adapter;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        this.q = true;
        C983430bac c983430bac = this.p;
        if (num != null) {
            tabId = num.intValue();
        } else {
            tabId = FeedTab.RECOMMEND.getTabId();
        }
        c983430bac.LJ(tabList, tabId, this.l, this.k, this);
        NearbyC2HorizontalViewPager nearbyC2HorizontalViewPager = this.i;
        if (nearbyC2HorizontalViewPager != null && (adapter = nearbyC2HorizontalViewPager.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.p.LIZJ();
        if (copyOnWriteArrayList.size() < 5) {
            FrameLayout frameLayout = this.j;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            this.p.LIZLLL = false;
            LJIL();
        } else {
            FrameLayout frameLayout2 = this.j;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            this.p.LIZLLL = true;
            LJIL();
            this.f7944t.clear();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                FeedTabInfo feedTabInfo = (FeedTabInfo) it.next();
                String tabName = feedTabInfo.getTabName();
                if (tabName == null) {
                    tabName = "";
                }
                arrayList.add(new C983660baz(tabName, feedTabInfo.getTabIcon(), feedTabInfo.getTabId(), feedTabInfo.isFixed(), feedTabInfo.getRedDot(), feedTabInfo.getBottomBar(), false));
            }
            CustomTabLayout customTabLayout = this.k;
            if (customTabLayout != null) {
                customTabLayout.LJIIIZ(arrayList, this, num);
            }
        }
        LJJ(num);
        this.q = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0244 A[PHI: r1
      0x0244: PHI (r1v23 java.util.List<com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo>) = 
      (r1v22 java.util.List<com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo>)
      (r1v25 java.util.List<com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo>)
     binds: [B:93:0x0226, B:35:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v54, types: [X.0bai, android.view.View$OnLayoutChangeListener] */
    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) throws java.lang.NoSuchMethodException, android.content.res.Resources.NotFoundException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2FeedComponent.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.InterfaceC983120ba7
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Iterator<RecyclerView.OnScrollListener> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().onScrolled(recyclerView, i, i2);
        }
    }
}
