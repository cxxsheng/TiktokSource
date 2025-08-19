package com.ss.android.ugc.aweme.profile.tab3;

import X.AbstractC1328450kZ6;
import X.AnonymousClass0003;
import X.C012Y;
import X.C098S;
import X.C0G0D;
import X.C0LQG;
import X.C1296850jk8;
import X.C1695730u7U;
import X.C190400hX;
import X.C191700hk;
import X.C19269610Kd;
import X.C19290610Sf;
import X.C19294910Tw;
import X.C1DZN;
import X.C1DZV;
import X.C21635919f8;
import X.C2262191DZm;
import X.C2262431DaA;
import X.C2262481DaF;
import X.C411430Fxy;
import X.C788130Up6;
import X.InterfaceC1477705jg;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262731Dae;
import X.InterfaceC2262881Dat;
import X.InterfaceC2263071DbC;
import X.InterfaceC2263121DbH;
import X.InterfaceC2263141DbJ;
import X.InterfaceC2263211DbQ;
import X.InterfaceC561830Lty;
import X.InterfaceC869940Xxl;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetResTypeNotMatchException;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker;
import com.ss.android.ugc.aweme.profile.panda.network.UserDefineNotSuccessException;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.smart.ProfileTabDataPreloadHelper;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.component.FavGifMemoryCacheComponent;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.component.FavTabComponent;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.component.FavTabDynamicCoverComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.ProfilePostRunnableComponent;
import com.ss.android.ugc.aweme.profile.tab3.component.FavTabEventBusComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.tab3.core.FirefoxProfileDetailParam;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS623S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FireFoxFavoriteTabForAwemes implements InterfaceC2263121DbH, InterfaceC1477705jg, InterfaceC869940Xxl<RecyclerView.ViewHolder>, InterfaceC2263071DbC {
    public InterfaceC2262731Dae a;
    public int c;
    public int d;
    public int f;
    public int h;
    public int i;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(512));
    public String e = "";
    public String g = "";
    public final LinkedHashSet<String> j = new LinkedHashSet<>();
    public String k = "";

    @Override // X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // X.InterfaceC2263071DbC
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC2263071DbC
    public final void LJIILIIL(Aweme aweme, FirefoxProfileDetailParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC2262671DaY
    public final int LJJJ() {
        return 2;
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC2263121DbH
    public final String LIZIZ() {
        return this.e;
    }

    @Override // X.InterfaceC2263121DbH
    public final int LJII() {
        return this.c;
    }

    @Override // X.InterfaceC2263121DbH
    public final String LJIIJ() {
        return this.g;
    }

    @Override // X.InterfaceC2262671DaY
    public final InterfaceC2262731Dae LJJJJ() {
        return this.a;
    }

    @Override // X.InterfaceC2262671DaY
    public final String LJJJJLL() {
        return this.k;
    }

    @Override // X.InterfaceC2263121DbH
    public final List<String> LIZ() {
        return new ArrayList(this.j);
    }

    @Override // X.InterfaceC2263121DbH
    public final boolean LJI() {
        if (this.i > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2263121DbH
    public final boolean LJIIJJI() {
        if (this.d > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2263121DbH
    public final boolean LJIIL() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2262671DaY
    public final int LJJJIL() {
        return LJIIZILJ();
    }

    @Override // X.InterfaceC2262671DaY
    public final int LJJJJZ() {
        return LJIILL();
    }

    @Override // X.InterfaceC2262671DaY
    public final void LJJJJZI() {
        LJIILLIIL().LIZIZ = true;
    }

    @Override // X.InterfaceC2262671DaY
    public final void clearData() {
        this.k = "";
    }

    public final C0LQG LJIILLIIL() {
        return (C0LQG) this.b.getValue();
    }

    @Override // X.InterfaceC2262671DaY
    public final AbstractC1328450kZ6 getAdapter() {
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        if (interfaceC2262731Dae != null) {
            return interfaceC2262731Dae.getAdapter();
        }
        return null;
    }

    @Override // X.InterfaceC2262671DaY
    public final void onDestroy() {
        this.a = null;
        this.j.clear();
    }

    public final int LJIILL() {
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        if (interfaceC2262731Dae != null) {
            if (C098S.LIZIZ(Boolean.valueOf(interfaceC2262731Dae.isMyProfile()))) {
                return AnonymousClass0003.LIZLLL;
            }
            return AnonymousClass0003.LIZJ;
        }
        return 12;
    }

    public final int LJIIZILJ() {
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        if (interfaceC2262731Dae != null) {
            if (C098S.LIZIZ(Boolean.valueOf(interfaceC2262731Dae.isMyProfile()))) {
                return AnonymousClass0003.LIZIZ;
            }
            return AnonymousClass0003.LIZ;
        }
        return 20;
    }

    @Override // X.InterfaceC2262671DaY
    public final C0LQG LJJJJJL() {
        C0LQG c0lqgLJIILLIIL = LJIILLIIL();
        c0lqgLJIILLIIL.getClass();
        C0LQG c0lqg = new C0LQG();
        c0lqg.LIZ = c0lqgLJIILLIIL.LIZ;
        c0lqg.LIZIZ = c0lqgLJIILLIIL.LIZIZ;
        c0lqg.LIZJ = c0lqgLJIILLIIL.LIZJ;
        c0lqg.LIZLLL = c0lqgLJIILLIIL.LIZLLL;
        c0lqg.LJ = c0lqgLJIILLIIL.LJ;
        c0lqg.LJII = c0lqgLJIILLIIL.LJII;
        c0lqg.LJFF = c0lqgLJIILLIIL.LJFF;
        c0lqg.LJI = c0lqgLJIILLIIL.LJI;
        return c0lqg;
    }

    @Override // X.InterfaceC2262671DaY
    public final void showEmptyView() {
        InterfaceC561830Lty interfaceC561830Lty;
        InterfaceC561830Lty interfaceC561830Lty2;
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        if (interfaceC2262731Dae != null && (interfaceC561830Lty2 = (InterfaceC561830Lty) interfaceC2262731Dae.LIZ(InterfaceC561830Lty.class)) != null) {
            interfaceC561830Lty2.Rb0(FavoriteTabEmptyType.EMPTY.getType());
        }
        InterfaceC2262731Dae interfaceC2262731Dae2 = this.a;
        if (interfaceC2262731Dae2 != null && (interfaceC561830Lty = (InterfaceC561830Lty) interfaceC2262731Dae2.LIZ(InterfaceC561830Lty.class)) != null) {
            interfaceC561830Lty.Zk();
        }
    }

    @Override // X.InterfaceC2262671DaY
    public final void showErrorView() {
        InterfaceC561830Lty interfaceC561830Lty;
        InterfaceC561830Lty interfaceC561830Lty2;
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        if (interfaceC2262731Dae != null && (interfaceC561830Lty2 = (InterfaceC561830Lty) interfaceC2262731Dae.LIZ(InterfaceC561830Lty.class)) != null) {
            interfaceC561830Lty2.Rb0(FavoriteTabEmptyType.ERROR.getType());
        }
        InterfaceC2262731Dae interfaceC2262731Dae2 = this.a;
        if (interfaceC2262731Dae2 != null && (interfaceC561830Lty = (InterfaceC561830Lty) interfaceC2262731Dae2.LIZ(InterfaceC561830Lty.class)) != null) {
            interfaceC561830Lty.Zk();
        }
    }

    @Override // X.InterfaceC2262671DaY
    public final void showLoadMoreLoading() {
        InterfaceC2262541DaL interfaceC2262541DaL;
        InterfaceC2262541DaL interfaceC2262541DaL2;
        if (C098S.LIZIZ(Boolean.valueOf(LJIIJJI()))) {
            String str = this.e;
            InterfaceC2262731Dae interfaceC2262731Dae = this.a;
            if (interfaceC2262731Dae != null && (interfaceC2262541DaL2 = (InterfaceC2262541DaL) interfaceC2262731Dae.LIZ(InterfaceC2262541DaL.class)) != null) {
                interfaceC2262541DaL2.ov(str);
                return;
            }
            return;
        }
        InterfaceC2262731Dae interfaceC2262731Dae2 = this.a;
        if (interfaceC2262731Dae2 == null || (interfaceC2262541DaL = (InterfaceC2262541DaL) interfaceC2262731Dae2.LIZ(InterfaceC2262541DaL.class)) == null) {
            return;
        }
        interfaceC2262541DaL.showLoadMoreLoading();
    }

    @Override // X.InterfaceC2262671DaY
    public final void showLoading() {
        InterfaceC561830Lty interfaceC561830Lty;
        InterfaceC561830Lty interfaceC561830Lty2;
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        if (interfaceC2262731Dae != null && (interfaceC561830Lty2 = (InterfaceC561830Lty) interfaceC2262731Dae.LIZ(InterfaceC561830Lty.class)) != null) {
            interfaceC561830Lty2.Rb0(FavoriteTabEmptyType.LOADING.getType());
        }
        InterfaceC2262731Dae interfaceC2262731Dae2 = this.a;
        if (interfaceC2262731Dae2 != null && (interfaceC561830Lty = (InterfaceC561830Lty) interfaceC2262731Dae2.LIZ(InterfaceC561830Lty.class)) != null) {
            interfaceC561830Lty.Zk();
        }
    }

    @Override // X.InterfaceC2262671DaY
    public final Object LJJJJJ() {
        List<Aweme> items;
        boolean z;
        long maxCursor;
        boolean zIsHasMore;
        Boolean boolBoxBoolean;
        int i;
        Boolean boolBoxBoolean2;
        RecyclerView recyclerView;
        InterfaceC2262731Dae interfaceC2262731Dae;
        FireFoxAwemeListFragment fragment;
        InterfaceC2262881Dat interfaceC2262881Dat;
        InterfaceC2262731Dae interfaceC2262731Dae2;
        InterfaceC561830Lty interfaceC561830Lty;
        Function1 function1;
        Object objInvoke;
        Throwable userDefineNotSuccessException;
        if (LJIILLIIL().LIZ) {
            return null;
        }
        boolean z2 = true;
        LJIILLIIL().LIZ = true;
        LJIILLIIL().LJFF = 0L;
        LJIILLIIL().LJI = null;
        this.c = 0;
        C2262481DaF c2262481DaF = new C2262481DaF("fire_fox_fav_refresh");
        LJIILJJIL(c2262481DaF);
        c2262481DaF.LIZIZ.put("req_count", String.valueOf(LJIIZILJ()));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            String str = (String) ((LinkedHashMap) c2262481DaF.LIZIZ).get("user_id");
            Lazy lazy = ProfileTabDataPreloadHelper.LIZ;
            FeedItemList feedItemListLIZ = ProfileTabDataPreloadHelper.LIZ(PreloadType.FAV, str);
            if (feedItemListLIZ == null) {
                PandaNetApi pandaNetApi = PandaNetApi.FireFoxFavTab;
                PandaNetWithReqParam pandaNetWithReqParam = new PandaNetWithReqParam();
                pandaNetWithReqParam.LIZJ = AFLambdaS422S0000000_9.get$arr$(41);
                pandaNetWithReqParam.LJ = new ALambdaS623S0200000_48(booleanRef, this, 6);
                pandaNetWithReqParam.LIZ(AFLambdaS462S0000000_48.get$arr$(8));
                try {
                    Function2<C411430Fxy, IPandaNetUrl, Object> block = pandaNetApi.getBlock();
                    System.currentTimeMillis();
                    objInvoke = block.invoke(c2262481DaF, PandaNetworkRetrofitMaker.LIZIZ);
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab5.fir", "reftabli", "java/lang/Throwable", ProfileManager.VERSION);
                        Class<IPandaNetUrl> cls = PandaNetworkRetrofitMaker.LIZ;
                        PandaNetworkRetrofitMaker.LIZ("api " + pandaNetApi.name() + " requestErr msg= " + th.getMessage());
                        Function2<? super Req, ? super Throwable, Unit> function2 = pandaNetWithReqParam.LJ;
                        if (function2 != 0) {
                            function2.invoke(c2262481DaF, th);
                        }
                        CrashlyticsWrapper.catchException(new RuntimeException(th.getMessage(), th));
                        function1 = pandaNetWithReqParam.LJFF;
                        if (function1 != null) {
                        }
                    } finally {
                        Function1<? super Req, Unit> function12 = pandaNetWithReqParam.LJFF;
                        if (function12 != 0) {
                            function12.invoke(c2262481DaF);
                        }
                    }
                }
                if ((objInvoke instanceof FeedItemList) && pandaNetWithReqParam.LIZLLL.invoke(c2262481DaF, objInvoke).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(pandaNetApi.name());
                    sb.append(" request successful!");
                    PandaNetworkRetrofitMaker.LIZ(StringBuilderCache.release(sb));
                    Function2<? super Req, ? super Res, Unit> function22 = pandaNetWithReqParam.LIZJ;
                    if (function22 != 0) {
                        function22.invoke(c2262481DaF, objInvoke);
                    }
                    Function1<? super Req, Unit> function13 = pandaNetWithReqParam.LJFF;
                    if (function13 != 0) {
                        function13.invoke(c2262481DaF);
                    }
                    feedItemListLIZ = (FeedItemList) objInvoke;
                } else {
                    if (!(objInvoke instanceof FeedItemList)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("api ");
                        sb2.append(pandaNetApi.name());
                        sb2.append(" result is ");
                        sb2.append(objInvoke);
                        sb2.append(", not match ");
                        sb2.append(FeedItemList.class);
                        String strRelease = StringBuilderCache.release(sb2);
                        PandaNetworkRetrofitMaker.LIZ(strRelease);
                        userDefineNotSuccessException = new PandaNetResTypeNotMatchException(strRelease);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("api ");
                        sb3.append(pandaNetApi.name());
                        sb3.append(" isSuccess block return false");
                        String strRelease2 = StringBuilderCache.release(sb3);
                        PandaNetworkRetrofitMaker.LIZ(strRelease2);
                        userDefineNotSuccessException = new UserDefineNotSuccessException(strRelease2);
                    }
                    Function2<? super Req, ? super Throwable, Unit> function23 = pandaNetWithReqParam.LJ;
                    if (function23 != 0) {
                        function23.invoke(c2262481DaF, userDefineNotSuccessException);
                    }
                    function1 = pandaNetWithReqParam.LJFF;
                    if (function1 != null) {
                        function1.invoke(c2262481DaF);
                    }
                    PandaNetworkRetrofitMaker.LIZ("api " + pandaNetApi.name() + " runtimeErr please check your code");
                    objInvoke = null;
                    feedItemListLIZ = (FeedItemList) objInvoke;
                }
            }
            if (feedItemListLIZ != null) {
                items = feedItemListLIZ.getItems();
            } else {
                items = null;
            }
            if (items != null && !items.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (feedItemListLIZ == null || feedItemListLIZ.getHasMore() != 0) {
                    z2 = false;
                }
                if (z2 && (interfaceC2262731Dae2 = this.a) != null && (interfaceC561830Lty = (InterfaceC561830Lty) interfaceC2262731Dae2.LIZ(InterfaceC561830Lty.class)) != null) {
                    interfaceC561830Lty.Rb0(FavoriteTabEmptyType.EMPTY.getType());
                }
            }
            LJIILLIIL().LIZ = false;
            if (booleanRef.element) {
                LJIILLIIL().LIZLLL = false;
                return null;
            }
            C0LQG c0lqgLJIILLIIL = LJIILLIIL();
            if (feedItemListLIZ != null) {
                maxCursor = feedItemListLIZ.getMaxCursor();
            } else {
                maxCursor = LJIILLIIL().LJFF;
            }
            c0lqgLJIILLIIL.LJFF = maxCursor;
            C0LQG c0lqgLJIILLIIL2 = LJIILLIIL();
            if (feedItemListLIZ != null) {
                zIsHasMore = feedItemListLIZ.isHasMore();
            } else {
                zIsHasMore = LJIILLIIL().LIZLLL;
            }
            c0lqgLJIILLIIL2.LIZLLL = zIsHasMore;
            if (C012Y.LIZ) {
                InterfaceC2262731Dae interfaceC2262731Dae3 = this.a;
                if (interfaceC2262731Dae3 != null) {
                    boolBoxBoolean2 = Boxing.boxBoolean(interfaceC2262731Dae3.LIZIZ());
                } else {
                    boolBoxBoolean2 = null;
                }
                if (C098S.LIZIZ(boolBoxBoolean2)) {
                    int i2 = C190400hX.LIZ;
                    if (i2 <= 0) {
                        i2 = C191700hk.LIZ;
                    }
                    InterfaceC2262731Dae interfaceC2262731Dae4 = this.a;
                    if (interfaceC2262731Dae4 != null && (interfaceC2262881Dat = (InterfaceC2262881Dat) interfaceC2262731Dae4.LIZ(InterfaceC2262881Dat.class)) != null) {
                        interfaceC2262881Dat.Df1(i2);
                    }
                } else {
                    InterfaceC2262731Dae interfaceC2262731Dae5 = this.a;
                    if (interfaceC2262731Dae5 != null && (recyclerView = interfaceC2262731Dae5.getRecyclerView()) != null && (interfaceC2262731Dae = this.a) != null && (fragment = interfaceC2262731Dae.getFragment()) != null) {
                        int i3 = C190400hX.LIZ;
                        if (i3 <= 0) {
                            i3 = C191700hk.LIZ;
                        }
                        C21635919f8.LIZJ(recyclerView, fragment, i3);
                    }
                }
            }
            LJIJ(feedItemListLIZ);
            InterfaceC2262731Dae interfaceC2262731Dae6 = this.a;
            if (interfaceC2262731Dae6 != null) {
                boolBoxBoolean = Boxing.boxBoolean(interfaceC2262731Dae6.isMyProfile());
            } else {
                boolBoxBoolean = null;
            }
            if (C098S.LIZIZ(boolBoxBoolean)) {
                i = 1000;
            } else {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            C2262431DaA.LJJJJLI(feedItemListLIZ, false, 2, i);
            if (feedItemListLIZ == null) {
                return null;
            }
            return feedItemListLIZ.getItems();
        } finally {
            LJIILLIIL().LIZ = false;
        }
    }

    @Override // X.InterfaceC2262671DaY
    public final void LJJJJIZL(C2262191DZm fireFoxContext) {
        Intrinsics.checkNotNullParameter(fireFoxContext, "fireFoxContext");
        this.a = fireFoxContext;
    }

    @Override // X.InterfaceC2262671DaY
    public final Map<Integer, InterfaceC2263141DbJ> LJJJJL(AbsTabComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC2262671DaY
    public final Map<Integer, InterfaceC2263141DbJ> LJJJJI(AbsTabComponent component) throws IllegalAccessException, InstantiationException {
        Context context;
        Intrinsics.checkNotNullParameter(component, "component");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (FavoriteTabEmptyType favoriteTabEmptyType : FavoriteTabEmptyType.values()) {
            InterfaceC2263141DbJ interfaceC2263141DbJNewLabelInstance = favoriteTabEmptyType.newLabelInstance();
            InterfaceC2262731Dae interfaceC2262731Dae = this.a;
            if (interfaceC2262731Dae != null) {
                context = interfaceC2262731Dae.getContext();
            } else {
                context = null;
            }
            interfaceC2263141DbJNewLabelInstance.LIZIZ(component, context);
            interfaceC2263141DbJNewLabelInstance.setType(favoriteTabEmptyType.getType());
            linkedHashMap.put(Integer.valueOf(favoriteTabEmptyType.getType()), interfaceC2263141DbJNewLabelInstance);
        }
        return linkedHashMap;
    }

    public final void LJIJ(FeedItemList feedItemList) {
        if (feedItemList == null) {
            return;
        }
        this.c = feedItemList.getInvalidItemCount();
        this.d = feedItemList.getHidingInvalidItem();
        String invalidItemText = feedItemList.getInvalidItemText();
        String str = "";
        if (invalidItemText == null) {
            invalidItemText = "";
        }
        this.e = invalidItemText;
        this.f = feedItemList.getIsClearInvalidItem();
        String hotSoonText = feedItemList.getHotSoonText();
        if (hotSoonText == null) {
            hotSoonText = "";
        }
        this.g = hotSoonText;
        this.h = feedItemList.getHotsoonFilteredCount();
        this.i = feedItemList.getHotsoonHasMore();
        String uid = feedItemList.getUid();
        if (uid != null) {
            str = uid;
        }
        this.k = str;
        if (!CollectionUtils.isEmpty(feedItemList.getInvalidItemIdList())) {
            LinkedHashSet<String> linkedHashSet = this.j;
            List<String> invalidItemIdList = feedItemList.getInvalidItemIdList();
            Intrinsics.checkNotNull(invalidItemIdList);
            linkedHashSet.addAll(invalidItemIdList);
        }
    }

    @Override // X.InterfaceC2262671DaY
    public final List<AbsTabComponent> LJJJJLI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ArrayList arrayList = new ArrayList();
        FavTabComponent favTabComponent = new FavTabComponent();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2263211DbQ.class, favTabComponent, fragment);
        arrayList.add(favTabComponent);
        arrayList.add(new FavGifMemoryCacheComponent());
        FavTabDynamicCoverComponent favTabDynamicCoverComponent = new FavTabDynamicCoverComponent();
        c788130Up6.getClass();
        C788130Up6.LIZ(C1DZV.class, favTabDynamicCoverComponent, fragment);
        arrayList.add(favTabDynamicCoverComponent);
        arrayList.add(new ProfilePostRunnableComponent());
        arrayList.add(new FavTabEventBusComponent());
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0111 A[PHI: r4
      0x0111: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:51:0x010f, B:49:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115 A[PHI: r4
      0x0115: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:51:0x010f, B:53:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(X.C2262481DaF r11) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.FireFoxFavoriteTabForAwemes.LJIILJJIL(X.1DaF):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0165 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017c  */
    @Override // X.InterfaceC2262671DaY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJI(boolean r14) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.FireFoxFavoriteTabForAwemes.LJJJI(boolean):java.lang.Object");
    }

    @Override // X.InterfaceC2263071DbC
    public final void LJIIIIZZ(Aweme aweme, Map virtualProp) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(virtualProp, "virtualProp");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        if (interfaceC2262731Dae != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262731Dae.isMyProfile());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            virtualProp.put("is_guest", 1);
        }
    }

    @Override // X.InterfaceC2263071DbC
    public final void LIZJ(Aweme aweme, FirefoxProfileDetailParam param) {
        Boolean boolValueOf;
        InterfaceC2262731Dae interfaceC2262731Dae;
        User user;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        param.setFromPostList(false);
        param.setNeedScroll(false);
        if (aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.seekTsType == 1) {
            long jLJII = C0G0D.LJII(Long.valueOf(episodeInfoStructNew.seekTsMsec));
            if (jLJII < 0 || jLJII > C1695730u7U.LJJJ(aweme)) {
                jLJII = 0;
            }
            param.setVideoCurrentPosition(jLJII);
        }
        ProfileToFeedDetailParam profileToFeedDetailParam = new ProfileToFeedDetailParam();
        InterfaceC2262731Dae interfaceC2262731Dae2 = this.a;
        String strLJFF = null;
        if (interfaceC2262731Dae2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262731Dae2.isMyProfile());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf) && (interfaceC2262731Dae = this.a) != null && interfaceC2262731Dae.getUser() != null) {
            InterfaceC2262731Dae interfaceC2262731Dae3 = this.a;
            if (interfaceC2262731Dae3 != null && (user = interfaceC2262731Dae3.getUser()) != null) {
                strLJFF = C19294910Tw.LJFF(user);
            }
            profileToFeedDetailParam.setUserRecommendReasonRelation(strLJFF);
        }
        param.setProfileToFeedDetailParam(profileToFeedDetailParam);
    }

    @Override // X.InterfaceC2263071DbC
    public final void LJ(Bundle bundle, Aweme aweme) {
        String str;
        FireFoxAwemeListFragment fragment;
        Boolean boolValueOf;
        FireFoxAwemeListFragment fragment2;
        String str2;
        String str3;
        Object objCreateFailure;
        Boolean boolValueOf2;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        InterfaceC2263211DbQ interfaceC2263211DbQ;
        C1DZN c1dznJq;
        C1296850jk8 c1296850jk8Ld;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
        InterfaceC2262731Dae interfaceC2262731Dae = this.a;
        Boolean boolValueOf3 = null;
        if (interfaceC2262731Dae != null && (interfaceC2263211DbQ = (InterfaceC2263211DbQ) interfaceC2262731Dae.LIZ(InterfaceC2263211DbQ.class)) != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null && (c1296850jk8Ld = c1dznJq.Ld()) != null) {
            str = c1296850jk8Ld.a;
        } else {
            str = null;
        }
        bundle.putString(Scene.SCENE_SERVICE, str);
        if (aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.seekTsType == 1) {
            long jLJII = C0G0D.LJII(Long.valueOf(episodeInfoStructNew.seekTsMsec));
            if (jLJII < 0 || jLJII > C1695730u7U.LJJJ(aweme)) {
                jLJII = 0;
            }
            bundle.putLong("video_current_position", jLJII);
        }
        bundle.putString("life_enter_method", "click_like_video_label");
        InterfaceC2262731Dae interfaceC2262731Dae2 = this.a;
        if (interfaceC2262731Dae2 != null) {
            fragment = interfaceC2262731Dae2.getFragment();
        } else {
            fragment = null;
        }
        InterfaceC2262731Dae interfaceC2262731Dae3 = this.a;
        if (interfaceC2262731Dae3 != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262731Dae3.isMyProfile());
        } else {
            boolValueOf = null;
        }
        C19290610Sf c19290610SfLIZ = C19269610Kd.LIZ(fragment, C098S.LIZIZ(boolValueOf));
        if (c19290610SfLIZ != null && (str3 = c19290610SfLIZ.LJIIIZ) != null) {
            bundle.putString("previous_enter_from", str3);
            try {
                InterfaceC2262731Dae interfaceC2262731Dae4 = this.a;
                if (interfaceC2262731Dae4 != null) {
                    boolValueOf2 = Boolean.valueOf(interfaceC2262731Dae4.isMyProfile());
                } else {
                    boolValueOf2 = null;
                }
                if (!C098S.LIZIZ(boolValueOf2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("personal_enter_page", str3);
                    bundle.putString("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab5.fir", "apdetbun", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        InterfaceC2262731Dae interfaceC2262731Dae5 = this.a;
        if (interfaceC2262731Dae5 != null) {
            fragment2 = interfaceC2262731Dae5.getFragment();
        } else {
            fragment2 = null;
        }
        InterfaceC2262731Dae interfaceC2262731Dae6 = this.a;
        if (interfaceC2262731Dae6 != null) {
            boolValueOf3 = Boolean.valueOf(interfaceC2262731Dae6.isMyProfile());
        }
        C19290610Sf c19290610SfLIZ2 = C19269610Kd.LIZ(fragment2, C098S.LIZIZ(boolValueOf3));
        if (c19290610SfLIZ2 != null && (str2 = c19290610SfLIZ2.LJIIJ) != null) {
            bundle.putString("previous_enter_method", str2);
        }
    }

    @Override // X.InterfaceC2263071DbC
    public final void LIZLLL(FirefoxProfileDetailParam param, Bundle bundle, Map virtualProp, Aweme aweme) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(virtualProp, "virtualProp");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }
}
