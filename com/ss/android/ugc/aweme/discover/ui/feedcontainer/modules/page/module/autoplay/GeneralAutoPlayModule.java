package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.AnonymousClass0338;
import X.C0Y1F;
import X.C0YCP;
import X.C0YQR;
import X.C0ZHL;
import X.C1191840h0l;
import X.C1211300hW9;
import X.C867380Xtd;
import X.C867740XuD;
import X.C874120YAt;
import X.C880740Ya5;
import X.C880960YaR;
import X.C881230Yas;
import X.C883510YeY;
import X.C886210Yiu;
import X.C898510Z6o;
import X.InterfaceC880970YaS;
import X.InterfaceC880980YaT;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.DouleColumnCardRecomWordsExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.autoplay.AiAutoPlayHolder;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class GeneralAutoPlayModule extends AutoPlayModule {
    public final InterfaceC880980YaT f;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule
    public final void K0() {
        InterfaceC880980YaT interfaceC880980YaT = this.f;
        if (interfaceC880980YaT != null) {
            interfaceC880980YaT.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
    }

    public final int P0() {
        Context context;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            context = c0zhlB0.LIZ;
        } else {
            context = null;
        }
        MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(context);
        if (multiColumnViewModelLIZIZ != null && (nextLiveDataFl1 = multiColumnViewModelLIZIZ.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
            return value.LIZ;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        int iHashCode;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        if (B0() != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                iHashCode = c0zhlB0.hashCode();
            } else {
                iHashCode = 0;
            }
            C0YQR.LIZ = iHashCode;
        }
    }

    @Subscribe
    public final void onSearchEnterVideoDetailPageEvent(C0YCP event) {
        Fragment fragment;
        C867740XuD c867740XuDLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (c867740XuDLIZ = C867380Xtd.LIZ(fragment)) != null) {
            c867740XuDLIZ.a = event.LIZ;
        }
    }

    public GeneralAutoPlayModule(AnonymousClass0338 anonymousClass0338) {
        AiAutoPlayHolder aiAutoPlayHolderLJ;
        ISearchAiService iSearchAiServiceLIZ;
        if (anonymousClass0338 != null && anonymousClass0338.LIZ && (iSearchAiServiceLIZ = C1191840h0l.LIZ()) != null) {
            aiAutoPlayHolderLJ = iSearchAiServiceLIZ.LJ(new ALambdaS852S0100000_21(this, 650), new ALambdaS852S0100000_21(this, 651));
        } else {
            aiAutoPlayHolderLJ = null;
        }
        this.f = aiAutoPlayHolderLJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        TwoColumnPlayManager twoColumnPlayManager;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        P0();
        C880740Ya5 c880740Ya5 = this.d;
        if ((c880740Ya5 instanceof TwoColumnPlayManager) && (twoColumnPlayManager = (TwoColumnPlayManager) c880740Ya5) != null) {
            twoColumnPlayManager.w = new ALambdaS905S0100000_21(this, 90);
        }
        InterfaceC880980YaT interfaceC880980YaT = this.f;
        if (interfaceC880980YaT != null) {
            interfaceC880980YaT.LIZIZ(moduleContext);
        }
    }

    @Subscribe
    public final void onShowDetailVideoTransitionPageEvent(C881230Yas event) {
        Long lValueOf;
        C880740Ya5 c880740Ya5;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            lValueOf = Long.valueOf(((C880960YaR) ViewModelProviders.of(fragmentActivity).get(C880960YaR.class)).a);
        } else {
            lValueOf = null;
        }
        long j = event.LIZ;
        if (lValueOf != null && j == lValueOf.longValue() && (c880740Ya5 = this.d) != null) {
            c880740Ya5.LJIJ(false);
        }
    }

    public final void L0(int i) {
        if (C1211300hW9.LIZLLL() && SearchAutoMultiColumnExperiment.LIZ()) {
            M0(i);
            return;
        }
        SearchCardUiInfo uiInfo = null;
        if (SearchMultiColumnOptV1.LIZ()) {
            Object objO0 = O0(i);
            if (objO0 != null) {
                if (objO0 instanceof SearchMixFeed) {
                    uiInfo = ((SearchMixFeed) objO0).uiInfo;
                } else if (objO0 instanceof DynamicCardData) {
                    uiInfo = ((DynamicCardData) objO0).getUiInfo();
                }
            }
            if (!C0Y1F.LIZIZ(uiInfo)) {
                return;
            }
        } else {
            if (P0() != 2) {
                return;
            }
            Object objO02 = O0(i);
            if (objO02 != null) {
                if (objO02 instanceof SearchMixFeed) {
                    uiInfo = ((SearchMixFeed) objO02).uiInfo;
                } else if (objO02 instanceof DynamicCardData) {
                    uiInfo = ((DynamicCardData) objO02).getUiInfo();
                }
            }
            if (C0Y1F.LIZLLL(uiInfo)) {
                return;
            }
        }
        M0(i);
    }

    public final void M0(final int i) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        View feedView;
        Lazy lazy = DouleColumnCardRecomWordsExp.LIZ;
        if (((Boolean) DouleColumnCardRecomWordsExp.LIZ.getValue()).booleanValue()) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC891850Ys0) {
                    obj = next;
                }
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
                if (interfaceC891850Ys0 != null && (feedView = interfaceC891850Ys0.getFeedView()) != null) {
                    TimonTransmit.android_view_View_post(feedView, new Runnable() { // from class: X.0YaQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.N0(i);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        N0(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i) {
        Object data;
        InterfaceC880970YaS interfaceC880970YaS;
        InterfaceC880970YaS interfaceC880970YaS2;
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        List<CachalotCard<?>> listLLZZZZ = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null) {
                listLLZZZZ = interfaceC891850Ys0.LLZZZZ();
            }
        }
        Object objO0 = O0(i);
        if (listLLZZZZ != null) {
            Iterator<T> it2 = listLLZZZZ.iterator();
            while (it2.hasNext()) {
                CachalotCard cachalotCard = (CachalotCard) it2.next();
                BusinessDataItem businessDataItem = cachalotCard.getModel().getBusinessDataItem();
                if (businessDataItem != null && (data = businessDataItem.getData()) != null && Intrinsics.areEqual(objO0, data)) {
                    if ((objO0 instanceof DynamicCardData) && (cachalotCard instanceof InterfaceC880970YaS) && (interfaceC880970YaS2 = (InterfaceC880970YaS) cachalotCard) != null) {
                        interfaceC880970YaS2.LJIJ();
                    }
                    if ((cachalotCard instanceof InterfaceC880970YaS) && (interfaceC880970YaS = (InterfaceC880970YaS) cachalotCard) != null) {
                        interfaceC880970YaS.LIZJ(i);
                    }
                }
            }
        }
    }

    public final Object O0(int i) {
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        BusinessDataItem businessDataItem;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb == null || (c898510Z6oH = interfaceC887880Ylb.h()) == null || (flatList = c898510Z6oH.getFlatList()) == null || (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, i)) == null || (businessDataItem = feedStructModel.getBusinessDataItem()) == null) {
            return null;
        }
        return businessDataItem.getData();
    }
}
