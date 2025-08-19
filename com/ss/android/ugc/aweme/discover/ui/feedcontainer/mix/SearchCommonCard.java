package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC887460Ykv;
import X.C0LNU;
import X.C0Y11;
import X.C0YIB;
import X.C0YN4;
import X.C0Z2H;
import X.C0ZHL;
import X.C1044620dBJ;
import X.C1181120gjT;
import X.C1192970h2a;
import X.C2122508Dc;
import X.C860140Xhx;
import X.C874120YAt;
import X.C886090Yii;
import X.C886980Yk9;
import X.C887370Ykm;
import X.C887400Ykp;
import X.C887410Ykq;
import X.C887420Ykr;
import X.C887520Yl1;
import X.C888250YmC;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC867480Xtn;
import X.InterfaceC871420Y0j;
import X.InterfaceC872300Y3t;
import X.InterfaceC886820Yjt;
import X.InterfaceC887030YkE;
import X.InterfaceC887430Yks;
import X.InterfaceC887440Ykt;
import X.InterfaceC887450Yku;
import X.InterfaceC887510Yl0;
import X.InterfaceC887870Yla;
import X.InterfaceC887880Ylb;
import X.InterfaceC889970Yoy;
import X.InterfaceC891850Ys0;
import X.InterfaceC897950Z4k;
import X.RunnableC888950YnK;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreloadAB;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.GlobalConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter.SearchGeneralCommonFeatureModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload.PreloadResourceModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedClientAiModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchMixOutFeedRankModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.video.VideoPreloadModule;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.settings.RelatedSearchEnableStyleOptSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchCancelPrefetchImageWhenOnWindowExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageOptExperiment;
import com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.ability.mix.FeedbackEntranceAbility;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.FeedbackData;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.settings.SearchMobCardHeightSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS165S0101000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class SearchCommonCard<T> extends AbstractC887460Ykv<T> implements InterfaceC886820Yjt {
    public static final /* synthetic */ int y = 0;
    public boolean e;
    public final List<View.OnAttachStateChangeListener> f;
    public final Lazy g;
    public final Lazy h;
    public final InterfaceC872300Y3t i;
    public final a0 j;
    public final C0Y11 k;
    public final MixItemInteractListener l;

    /* renamed from: m, reason: collision with root package name */
    public final SearchAmbientModule f9507m;
    public final CachalotFeedViewModule n;
    public final Lazy o;
    public final C887520Yl1 p;
    public ItemMobParam q;
    public T r;
    public final C887410Ykq s;

    /* renamed from: t, reason: collision with root package name */
    public final C887400Ykp f9508t;
    public final Lazy u;
    public final Lazy v;
    public TextView w;
    public Map<String, String> x;

    @Override // X.InterfaceC886820Yjt
    public final SearchCommonCard LJJJLIIL() {
        return this;
    }

    public abstract View LJJLIIJ();

    public boolean LJLI() {
        return this instanceof SearchLynxCardFactory.MixSearchCachalotCardImpl;
    }

    @Override // X.InterfaceC886820Yjt
    public final boolean LJJJLZIJ() {
        return this.e;
    }

    @Override // X.InterfaceC886820Yjt
    public final int LJIIZILJ() {
        return getBindPosition();
    }

    @Override // X.InterfaceC886820Yjt
    public final C887370Ykm LJJJLL() {
        return LJL();
    }

    public ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.q;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // X.InterfaceC886820Yjt
    public final InterfaceC887030YkE LJJJJZI() {
        InterfaceC887450Yku interfaceC887450YkuLJJLIL = LJJLIL();
        if (interfaceC887450YkuLJJLIL != null) {
            return interfaceC887450YkuLJJLIL.LJJJJZI();
        }
        return null;
    }

    public final C0ZHL LJJLJ() {
        Object objLIZLLL = getContext().LIZLLL(C0ZHL.class);
        Intrinsics.checkNotNull(objLIZLLL);
        return (C0ZHL) objLIZLLL;
    }

    public final C874120YAt LJJLL() {
        Object objLIZLLL = getContext().LIZLLL(C874120YAt.class);
        Intrinsics.checkNotNull(objLIZLLL);
        return (C874120YAt) objLIZLLL;
    }

    public final InterfaceC871420Y0j LJJZ() {
        return (InterfaceC871420Y0j) this.g.getValue();
    }

    public final C887370Ykm LJL() {
        return (C887370Ykm) this.v.getValue();
    }

    public final CardConfig LJJLIIIJLLLLLLLZ() {
        C0Z2H c0z2h;
        CardConfig cardConfig;
        C0ZHL c0zhlLJJLJ = LJJLJ();
        Intrinsics.checkNotNullParameter(c0zhlLJJLJ, "<this>");
        PageConfig pageConfig = c0zhlLJJLJ.LJ;
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (cardConfig = c0z2h.LJIIIIZZ) == null) {
            return new CardConfig();
        }
        return cardConfig;
    }

    public final InterfaceC887450Yku LJJLIL() {
        T next;
        Object container = getContainer();
        if (container instanceof InterfaceC887450Yku) {
            return (InterfaceC887450Yku) container;
        }
        Object obj = null;
        if (!(container instanceof InterfaceC889970Yoy)) {
            return null;
        }
        Iterator<T> it = ((InterfaceC889970Yoy) container).LJIIJJI().f12103m.LJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof FeedbackEntranceAbility) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof FeedbackEntranceAbility) {
            obj = next;
        }
        return (FeedbackEntranceAbility) obj;
    }

    public final C898510Z6o LJJZZI() {
        T next;
        Iterator<T> it = LJJLL().LIZIZ().iterator();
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
        if (interfaceC887880Ylb == null) {
            return null;
        }
        return interfaceC887880Ylb.h();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        if (!(!((List) this.u.getValue()).isEmpty()) && !LJJLIIIJLLLLLLLZ().getUseWrapContentLayout()) {
            return LJJLIIJ();
        }
        return LJL();
    }

    @Override // X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onViewRecycled() {
        super.onViewRecycled();
        if (LJJLIIIJLLLLLLLZ().getUiQualityUpgrade()) {
            View viewLJJLIIJ = LJJLIIJ();
            int i = SearchUiQualityUpgradeHelper.LIZ;
            if (C860140Xhx.LIZ() && viewLJJLIIJ != null) {
                SearchUiQualityUpgradeHelper.LJ(C0YN4.LIZIZ(viewLJJLIIJ));
                SearchUiQualityUpgradeHelper.LJ(viewLJJLIIJ);
            }
        }
    }

    public final boolean LJLIIIL() {
        C898510Z6o c898510Z6oH;
        T next;
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        while (true) {
            c898510Z6oH = null;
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
        if (interfaceC887880Ylb != null) {
            c898510Z6oH = interfaceC887880Ylb.h();
        }
        if ((c898510Z6oH instanceof C898510Z6o) && c898510Z6oH != null) {
            GlobalConfig globalConfig = c898510Z6oH.b;
            if (globalConfig != null) {
                if (globalConfig.getGuideSearchWordList() == null) {
                    if (c898510Z6oH == null) {
                        return true;
                    }
                } else {
                    return false;
                }
            }
            BusinessConfig businessConfig = c898510Z6oH.c;
            if (businessConfig == null || businessConfig.getQueryCorrectInfo() == null) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onAttachedToWindow() {
        Integer numValueOf;
        T next;
        T next2;
        T next3;
        T next4;
        Object objCreateFailure;
        Object data;
        Object data2;
        ISearchPrefetchResource iSearchPrefetchResource;
        BusinessDataItem businessDataItem;
        C887420Ykr c887420Ykr;
        C0LNU c0lnu;
        super.onAttachedToWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachedToWindow，");
        sb.append(getBindPosition());
        C1181120gjT.LIZ("SearchCommonCard", StringBuilderCache.release(sb));
        this.e = true;
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            ((View.OnAttachStateChangeListener) it.next()).onViewAttachedToWindow(getView());
        }
        Iterator<T> it2 = LJJLL().LIZIZ().iterator();
        while (true) {
            numValueOf = null;
            iSearchPrefetchResource = null;
            if (it2.hasNext()) {
                next = it2.next();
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
            interfaceC891850Ys0.I(this, getBindPosition());
        }
        Iterator<T> it3 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (next2 instanceof SearchMixOutFeedRankModule) {
                    break;
                }
            } else {
                next2 = (T) null;
                break;
            }
        }
        if (!(next2 instanceof SearchMixOutFeedRankModule)) {
            next2 = null;
        }
        SearchMixOutFeedRankModule searchMixOutFeedRankModule = next2;
        if (searchMixOutFeedRankModule != null && (c0lnu = searchMixOutFeedRankModule.d) != null) {
            c0lnu.LIZ(getBindPosition());
        }
        Iterator<T> it4 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next3 = it4.next();
                if (next3 instanceof SearchGeneralOutFeedClientAiModule) {
                    break;
                }
            } else {
                next3 = (T) null;
                break;
            }
        }
        if (!(next3 instanceof SearchGeneralOutFeedClientAiModule)) {
            next3 = null;
        }
        SearchGeneralOutFeedClientAiModule searchGeneralOutFeedClientAiModule = next3;
        if (searchGeneralOutFeedClientAiModule != null && (c887420Ykr = searchGeneralOutFeedClientAiModule.d) != null) {
            c887420Ykr.LIZIZ(getBindPosition());
        }
        Iterator<T> it5 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it5.hasNext()) {
                next4 = it5.next();
                if (next4 instanceof SearchGeneralCommonFeatureModule) {
                    break;
                }
            } else {
                next4 = (T) null;
                break;
            }
        }
        if (!(next4 instanceof SearchGeneralCommonFeatureModule)) {
            next4 = null;
        }
        SearchGeneralCommonFeatureModule searchGeneralCommonFeatureModule = next4;
        if (searchGeneralCommonFeatureModule != null) {
            searchGeneralCommonFeatureModule.d.LIZIZ(getBindPosition());
        }
        if (LJJLIIIJLLLLLLLZ().getReportSearchCardHeight() && ((Boolean) SearchMobCardHeightSettings.LIZ.getValue()).booleanValue()) {
            C1192970h2a.LIZ(getView(), new RunnableC888950YnK(getView(), this.r, getBindPosition(), this.q));
        }
        if (SearchPrefetchImageOptExperiment.LIZIZ()) {
            PreloadResourceModule preloadResourceModule = (PreloadResourceModule) this.o.getValue();
            if (preloadResourceModule != null) {
                PreloadResourceModule.M0(preloadResourceModule, getBindPosition(), null, 14);
                return;
            }
            return;
        }
        String strLJIIJ = C897930Z4i.LJIIJ(LJJLJ());
        if (!LJJLIIIJLLLLLLLZ().getEnableImagePreload()) {
            return;
        }
        try {
            objCreateFailure = getModel();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mix1.sea132", "oatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        FeedStructModel feedStructModel = (FeedStructModel) objCreateFailure;
        ConcurrentHashMap<String, WeakReference<DataSource<?>>> concurrentHashMap = C888250YmC.LIZ;
        int iLIZ = SearchPrefetchImageExperiment.LIZ();
        if (iLIZ > 0 && feedStructModel != null) {
            BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
            if (businessDataItem2 != null) {
                data = businessDataItem2.getData();
            } else {
                data = null;
            }
            if (!(data instanceof ISearchPrefetchResource)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[handlePreloadResource] return. NotISearchPrefetchResource ");
                sb2.append(C888250YmC.LIZLLL(feedStructModel));
                sb2.append(' ');
                C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb2));
                return;
            }
            List<FeedStructModel> flatList = feedStructModel.getFeedModel().getFlatList();
            FeedStructModel feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, flatList.indexOf(feedStructModel) + iLIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[handlePreloadResource] anchorModel:");
            sb3.append(C888250YmC.LIZLLL(feedStructModel));
            C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb3));
            if (feedStructModel2 != null && (businessDataItem = feedStructModel2.getBusinessDataItem()) != null) {
                data2 = businessDataItem.getData();
            } else {
                data2 = null;
            }
            if (data2 instanceof ISearchPrefetchResource) {
                iSearchPrefetchResource = (ISearchPrefetchResource) data2;
            }
            C888250YmC.LIZIZ(iSearchPrefetchResource, C888250YmC.LIZLLL(feedStructModel2), strLJIIJ, "next_page");
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[handlePreloadResource] return. model:");
        if (feedStructModel != null) {
            numValueOf = Integer.valueOf(feedStructModel.hashCode());
        }
        sb4.append(numValueOf);
        sb4.append(" exp:");
        sb4.append(iLIZ);
        C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb4));
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onDetachedFromWindow() {
        Integer numValueOf;
        T next;
        T next2;
        T next3;
        T next4;
        final PreloadResourceModule preloadResourceModule;
        final List listLJJIIZ;
        Object objCreateFailure;
        Object data;
        List<SearchPrefetchResource.PrefetchImageItem> prefetchImage;
        Integer numValueOf2;
        String str;
        Boolean boolValueOf;
        DataSource<?> dataSource;
        C887420Ykr c887420Ykr;
        C0LNU c0lnu;
        super.onDetachedFromWindow();
        C1181120gjT.LIZ("SearchCommonCard", "onDetachedFromWindow，" + getBindPosition());
        this.e = false;
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            ((View.OnAttachStateChangeListener) it.next()).onViewDetachedFromWindow(getView());
        }
        Iterator<T> it2 = LJJLL().LIZIZ().iterator();
        while (true) {
            numValueOf = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof SearchMixOutFeedRankModule) {
                    break;
                }
            } else {
                next = (T) null;
                break;
            }
        }
        if (!(next instanceof SearchMixOutFeedRankModule)) {
            next = null;
        }
        SearchMixOutFeedRankModule searchMixOutFeedRankModule = next;
        if (searchMixOutFeedRankModule != null && (c0lnu = searchMixOutFeedRankModule.d) != null) {
            int bindPosition = getBindPosition();
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && bindPosition >= 0) {
                while (true) {
                    double[] dArr = c0lnu.LIZ;
                    if (bindPosition < dArr.length) {
                        break;
                    }
                    double[] dArr2 = new double[dArr.length * 2];
                    System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
                    c0lnu.LIZ = dArr2;
                }
                double[] dArr3 = c0lnu.LIZ;
                dArr3[bindPosition] = Math.abs(dArr3[bindPosition]) * (-1);
            }
        }
        Iterator<T> it3 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (next2 instanceof SearchGeneralOutFeedClientAiModule) {
                    break;
                }
            } else {
                next2 = (T) null;
                break;
            }
        }
        if (!(next2 instanceof SearchGeneralOutFeedClientAiModule)) {
            next2 = null;
        }
        SearchGeneralOutFeedClientAiModule searchGeneralOutFeedClientAiModule = next2;
        if (searchGeneralOutFeedClientAiModule != null && (c887420Ykr = searchGeneralOutFeedClientAiModule.d) != null) {
            int bindPosition2 = getBindPosition();
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && c887420Ykr.LIZ(bindPosition2)) {
                long[] jArr = c887420Ykr.LIZ;
                jArr[bindPosition2] = Math.abs(jArr[bindPosition2]) * (-1);
            }
        }
        Iterator<T> it4 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next3 = it4.next();
                if (next3 instanceof SearchGeneralCommonFeatureModule) {
                    break;
                }
            } else {
                next3 = (T) null;
                break;
            }
        }
        if (!(next3 instanceof SearchGeneralCommonFeatureModule)) {
            next3 = null;
        }
        SearchGeneralCommonFeatureModule searchGeneralCommonFeatureModule = next3;
        if (searchGeneralCommonFeatureModule != null) {
            int bindPosition3 = getBindPosition();
            C887420Ykr c887420Ykr2 = searchGeneralCommonFeatureModule.d;
            c887420Ykr2.getClass();
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && c887420Ykr2.LIZ(bindPosition3)) {
                long[] jArr2 = c887420Ykr2.LIZ;
                jArr2[bindPosition3] = Math.abs(jArr2[bindPosition3]) * (-1);
            }
        }
        Iterator<T> it5 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it5.hasNext()) {
                next4 = it5.next();
                if (next4 instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (!(next4 instanceof InterfaceC891850Ys0)) {
            next4 = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next4;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.LLILL(this, getBindPosition());
        }
        if (!SearchPrefetchImageOptExperiment.LIZIZ()) {
            if (!LJJLIIIJLLLLLLLZ().getEnableImagePreload()) {
                return;
            }
            try {
                objCreateFailure = getModel();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mix1.sea132", "odet2fwi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            FeedStructModel feedStructModel = (FeedStructModel) objCreateFailure;
            ConcurrentHashMap<String, WeakReference<DataSource<?>>> concurrentHashMap = C888250YmC.LIZ;
            int iLIZ = SearchPrefetchImageExperiment.LIZ();
            if (iLIZ > 0 && feedStructModel != null) {
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (!(data instanceof ISearchPrefetchResource)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[cancel] return. NotISearchPrefetchResource ");
                    sb.append(C888250YmC.LIZLLL(feedStructModel));
                    sb.append(' ');
                    C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb));
                    return;
                }
                SearchPrefetchResource prefetchResource = ((ISearchPrefetchResource) data).getPrefetchResource();
                if (prefetchResource != null) {
                    prefetchImage = prefetchResource.getPrefetchImage();
                } else {
                    prefetchImage = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[cancel] prefetchImage:");
                if (prefetchImage != null) {
                    numValueOf2 = Integer.valueOf(prefetchImage.hashCode());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb2));
                if (prefetchImage != null) {
                    Iterator<T> it6 = prefetchImage.iterator();
                    while (it6.hasNext()) {
                        List<String> urlList = ((SearchPrefetchResource.PrefetchImageItem) it6.next()).getUrlList();
                        if (urlList != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null && str.length() != 0) {
                            WeakReference<DataSource<?>> weakReference = C888250YmC.LIZ.get(str);
                            C888250YmC.LIZIZ.remove(str);
                            if (weakReference != null && (dataSource = weakReference.get()) != null) {
                                boolValueOf = Boolean.valueOf(dataSource.close());
                            } else {
                                boolValueOf = null;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[cancel] close:");
                            sb3.append(boolValueOf);
                            sb3.append(' ');
                            sb3.append(C888250YmC.LIZLLL(feedStructModel));
                            C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb3));
                        }
                    }
                    return;
                }
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[cancel] return. model:");
            if (feedStructModel != null) {
                numValueOf = Integer.valueOf(feedStructModel.hashCode());
            }
            sb4.append(numValueOf);
            sb4.append(" exp:");
            sb4.append(iLIZ);
            C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb4));
            return;
        }
        if (((Boolean) SearchCancelPrefetchImageWhenOnWindowExperiment.LIZ.getValue()).booleanValue() && (preloadResourceModule = (PreloadResourceModule) this.o.getValue()) != null) {
            final int bindPosition4 = getBindPosition();
            InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) preloadResourceModule.i.getValue();
            if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null && bindPosition4 >= 0 && bindPosition4 < listLJJIIZ.size()) {
                TTExecutors.getIOThreadPool().submit(new Runnable() { // from class: X.0YgH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DataSource<?> dataSource2;
                        Object obj = listLJJIIZ.get(bindPosition4);
                        preloadResourceModule.getClass();
                        String strJ0 = PreloadResourceModule.J0(obj);
                        if (strJ0 != null) {
                            ConcurrentHashMap<String, WeakReference<DataSource<?>>> concurrentHashMap2 = C888250YmC.LIZ;
                            if (strJ0.length() != 0) {
                                C888250YmC.LIZIZ.remove(strJ0);
                                WeakReference<DataSource<?>> weakReference2 = C888250YmC.LIZ.get(strJ0);
                                Boolean boolValueOf2 = null;
                                if (weakReference2 != null && (dataSource2 = weakReference2.get()) != null) {
                                    boolValueOf2 = Boolean.valueOf(dataSource2.close());
                                }
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("[cancel] close:");
                                sb5.append(boolValueOf2);
                                sb5.append(" url: ");
                                sb5.append(strJ0);
                                C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb5));
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // X.AbstractC887460Ykv, X.InterfaceC869950Xxm
    public void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.q = param;
    }

    public final void LJJLIIIJJIZ(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        Intrinsics.checkNotNullParameter(onAttachStateChangeListener, "onAttachStateChangeListener");
        ((ArrayList) this.f).add(onAttachStateChangeListener);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindAfterPreBind(boolean z) {
        super.onBindAfterPreBind(z);
        if (z) {
            LJLJJI("prerender", ProfileManager.VERSION);
        } else {
            LJLJJI("prerender", "0");
        }
    }

    public final InterfaceC887440Ykt LJJZZIII(String viewTag) {
        T next;
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Iterator<T> it = ((List) this.u.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InterfaceC887440Ykt) next).getViewTag(), viewTag)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC887440Ykt) next;
    }

    public final void LJLIIL(int i) {
        Object data;
        T next;
        List<FeedStructModel> arrayList;
        Object data2;
        List<RelatedSearchWordItem> relatedWordList;
        boolean z;
        DynamicCardData dynamicCardData;
        SearchCardUiInfo uiInfo;
        BusinessDataItem businessDataItem;
        Object data3;
        boolean z2;
        Object data4;
        boolean z3;
        DynamicCardData dynamicCardData2;
        SearchCardUiInfo uiInfo2;
        BusinessDataItem businessDataItem2;
        boolean z4;
        List<RelatedSearchWordItem> relatedWordList2;
        SearchCardUiInfo uiInfo3;
        DynamicCardData dynamicCardData3;
        C898510Z6o c898510Z6oH;
        if (!C1044620dBJ.LJJJJJ(LJJLJ().LIZIZ)) {
            return;
        }
        SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) ViewModelProviders.of(LJJLJ().LIZIZ).get(SearchRecomWordModel.class);
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        while (true) {
            data = null;
            uiInfo3 = null;
            uiInfo3 = null;
            data = null;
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
        if (interfaceC887880Ylb == null || (c898510Z6oH = interfaceC887880Ylb.h()) == null || (arrayList = c898510Z6oH.getFlatList()) == null) {
            arrayList = new ArrayList<>();
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            BusinessDataItem businessDataItem3 = arrayList.get(i2).getBusinessDataItem();
            if (businessDataItem3 != null) {
                data2 = businessDataItem3.getData();
            } else {
                data2 = null;
            }
            boolean z5 = true;
            if (RelatedSearchEnableStyleOptSettings.INSTANCE.getEnabled()) {
                if (data2 instanceof DynamicPatch) {
                    DynamicPatch dynamicPatch = (DynamicPatch) data2;
                    boolean zLIZ = C886980Yk9.LIZ(dynamicPatch.getOriginType());
                    if (!(dynamicPatch instanceof DynamicCardData) || (dynamicCardData3 = (DynamicCardData) dynamicPatch) == null || (uiInfo3 = dynamicCardData3.getUiInfo()) == null || uiInfo3.isWaterfallLayout() != 1) {
                        z5 = false;
                    }
                    if (zLIZ) {
                        LJLIL(searchRecomWordModel, i2, z5);
                        CachalotFeedViewModule cachalotFeedViewModule = this.n;
                        C886090Yii c886090Yii = searchRecomWordModel.f9424m;
                        if (c886090Yii != null) {
                            c886090Yii.LIZJ = new WeakReference<>(cachalotFeedViewModule);
                        }
                        if (uiInfo3 != null) {
                            searchRecomWordModel.h = z5;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!(data2 instanceof SearchMixFeed)) {
                    return;
                }
                SearchMixFeed searchMixFeed = (SearchMixFeed) data2;
                boolean zLIZ2 = C886980Yk9.LIZ(searchMixFeed.getOriginFeedType());
                SearchCardUiInfo searchCardUiInfo = searchMixFeed.uiInfo;
                if (searchCardUiInfo != null && searchCardUiInfo.isWaterfallLayout() == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!zLIZ2 || (relatedWordList2 = searchMixFeed.getRelatedWordList()) == null || !(!relatedWordList2.isEmpty())) {
                    return;
                }
                LJLIL(searchRecomWordModel, i2, z4);
                CachalotFeedViewModule cachalotFeedViewModule2 = this.n;
                C886090Yii c886090Yii2 = searchRecomWordModel.f9424m;
                if (c886090Yii2 != null) {
                    c886090Yii2.LIZJ = new WeakReference<>(cachalotFeedViewModule2);
                }
                if (searchMixFeed.uiInfo == null) {
                    return;
                }
                searchRecomWordModel.h = z4;
                return;
            }
            if ((data2 instanceof DynamicPatch) && ((DynamicPatch) data2).getOriginType() == 6) {
                FeedStructModel feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                if (feedStructModel != null && (businessDataItem2 = feedStructModel.getBusinessDataItem()) != null) {
                    data3 = businessDataItem2.getData();
                } else {
                    data3 = null;
                }
                if ((data3 instanceof DynamicCardData) && (dynamicCardData2 = (DynamicCardData) data3) != null && (uiInfo2 = dynamicCardData2.getUiInfo()) != null && uiInfo2.isWaterfallLayout() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LJLIL(searchRecomWordModel, i2, z2);
                BusinessDataItem businessDataItem4 = arrayList.get(i2).getBusinessDataItem();
                if (businessDataItem4 != null) {
                    data4 = businessDataItem4.getData();
                } else {
                    data4 = null;
                }
                Intrinsics.checkNotNull(data4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData");
                SearchCardUiInfo uiInfo4 = ((DynamicCardData) data4).getUiInfo();
                if (uiInfo4 != null) {
                    if (uiInfo4.isWaterfallLayout() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
                    searchRecomWordModel.h = z3;
                }
            }
            if (!(data2 instanceof SearchMixFeed)) {
                return;
            }
            SearchMixFeed searchMixFeed2 = (SearchMixFeed) data2;
            if (searchMixFeed2.getOriginFeedType() != 6 || (relatedWordList = searchMixFeed2.getRelatedWordList()) == null || !(!relatedWordList.isEmpty())) {
                return;
            }
            FeedStructModel feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
            if (feedStructModel2 != null && (businessDataItem = feedStructModel2.getBusinessDataItem()) != null) {
                data = businessDataItem.getData();
            }
            if ((data instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data) != null && (uiInfo = dynamicCardData.getUiInfo()) != null && uiInfo.isWaterfallLayout() == 1) {
                z = true;
            } else {
                z = false;
            }
            LJLIL(searchRecomWordModel, i2, z);
            SearchCardUiInfo searchCardUiInfo2 = searchMixFeed2.uiInfo;
            if (searchCardUiInfo2 == null) {
                return;
            }
            Intrinsics.checkNotNull(searchCardUiInfo2);
            if (searchCardUiInfo2.isWaterfallLayout() != 1) {
                z5 = false;
            }
            Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
            searchRecomWordModel.h = z5;
            return;
        }
        searchRecomWordModel.j = new ALambdaS165S0101000_21(this, i, 0);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener
    public final void onEffectiveShowByHeight(float f, int i) {
        super.onEffectiveShowByHeight(f, i);
        List<IModule> listLIZIZ = LJJLL().LIZIZ();
        ArrayList arrayList = new ArrayList();
        for (T t2 : listLIZIZ) {
            if (t2 instanceof InterfaceC887510Yl0) {
                arrayList.add(t2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC887510Yl0 interfaceC887510Yl0 = (InterfaceC887510Yl0) it.next();
            getBindPosition();
            interfaceC887510Yl0.LIZ();
        }
    }

    public final void LJLJJI(String str, String str2) {
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ()) {
            if (this.x == null) {
                this.x = new LinkedHashMap();
            }
            Map<String, String> map = this.x;
            if (map != null) {
                map.put(str, str2);
            }
            StringBuilder sb = new StringBuilder();
            Map<String, String> map2 = this.x;
            if (map2 != null) {
                for (Map.Entry entry : ((LinkedHashMap) map2).entrySet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) entry.getKey());
                    sb2.append(" : ");
                    sb2.append((String) entry.getValue());
                    sb.append(StringBuilderCache.release(sb2));
                    sb.append(" || ");
                }
            }
            if (this.w == null) {
                this.w = new TextView(getContext().LIZJ);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(sb.toString());
            }
            C887370Ykm c887370YkmLJL = LJL();
            TextView textView2 = this.w;
            Intrinsics.checkNotNull(textView2);
            if (c887370YkmLJL.indexOfChild(textView2) == -1) {
                LJL().addView(this.w, 0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommonCard(ViewGroup parent, CachalotContext context) {
        T next;
        InterfaceC872300Y3t interfaceC872300Y3tLIZ;
        T next2;
        a0 scrollStateManager;
        T next3;
        C0Y11 c0y11LJJJ;
        T next4;
        MixItemInteractListener mixItemInteractListenerLLLLII;
        T next5;
        T next6;
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new ArrayList();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21((SearchCommonCard) this, 593));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21((SearchCommonCard) this, 594));
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887430Yks) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) (next instanceof InterfaceC887430Yks ? next : null);
        if (interfaceC887430Yks != null) {
            interfaceC872300Y3tLIZ = interfaceC887430Yks.LIZ();
        } else {
            interfaceC872300Y3tLIZ = null;
        }
        this.i = interfaceC872300Y3tLIZ;
        Iterator<T> it2 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC887430Yks) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        InterfaceC887430Yks interfaceC887430Yks2 = (InterfaceC887430Yks) (next2 instanceof InterfaceC887430Yks ? next2 : null);
        if (interfaceC887430Yks2 != null) {
            scrollStateManager = interfaceC887430Yks2.getScrollStateManager();
        } else {
            scrollStateManager = null;
        }
        this.j = scrollStateManager;
        Iterator<T> it3 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC887430Yks) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        InterfaceC887430Yks interfaceC887430Yks3 = (InterfaceC887430Yks) (next3 instanceof InterfaceC887430Yks ? next3 : null);
        if (interfaceC887430Yks3 != null) {
            c0y11LJJJ = interfaceC887430Yks3.LJJJ();
        } else {
            c0y11LJJJ = null;
        }
        this.k = c0y11LJJJ;
        Iterator<T> it4 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof InterfaceC867480Xtn) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        InterfaceC867480Xtn interfaceC867480Xtn = (InterfaceC867480Xtn) (next4 instanceof InterfaceC867480Xtn ? next4 : null);
        if (interfaceC867480Xtn != null) {
            mixItemInteractListenerLLLLII = interfaceC867480Xtn.LLLLII();
        } else {
            mixItemInteractListenerLLLLII = null;
        }
        this.l = mixItemInteractListenerLLLLII;
        Iterator<T> it5 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it5.hasNext()) {
                next5 = it5.next();
                if (next5 instanceof SearchAmbientModule) {
                    break;
                }
            } else {
                next5 = (T) null;
                break;
            }
        }
        this.f9507m = next5 instanceof SearchAmbientModule ? next5 : null;
        Iterator<T> it6 = LJJLL().LIZIZ().iterator();
        while (true) {
            if (it6.hasNext()) {
                next6 = it6.next();
                if (next6 instanceof CachalotFeedViewModule) {
                    break;
                }
            } else {
                next6 = null;
                break;
            }
        }
        this.n = (CachalotFeedViewModule) (next6 instanceof CachalotFeedViewModule ? next6 : null);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21((SearchCommonCard) this, 595));
        this.p = new C887520Yl1(new ALambdaS905S0100000_21((SearchCommonCard) this, 81));
        this.s = new C887410Ykq(this);
        this.f9508t = new C887400Ykp(this);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21((SearchCommonCard) this, 596));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21((SearchCommonCard) this, context, (CachalotContext) 56));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r3.dl1(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (r0.al1() == 2) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (((X.C897740Z3p) r0).LJI(r4) == 2) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJLIL(com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel r3, int r4, boolean r5) {
        /*
            r2 = this;
            java.lang.String r0 = "searchRecomWordModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1.LIZ()
            r1 = 2
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule r0 = r2.n
            if (r0 == 0) goto L39
            X.0YfX r0 = r0.LJJLIIIJJIZ()
            if (r0 == 0) goto L39
            X.0Z3p r0 = (X.C897740Z3p) r0
            int r0 = r0.LJI(r4)
            if (r0 != r1) goto L39
        L1e:
            r3.dl1(r4, r5)
            return
        L22:
            kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel.f9482m
            android.view.View r0 = r2.getView()
            android.content.Context r0 = r0.getContext()
            com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel r0 = X.C886210Yiu.LIZIZ(r0)
            if (r0 == 0) goto L39
            int r0 = r0.al1()
            if (r0 != r1) goto L39
            goto L1e
        L39:
            java.util.Set<java.lang.Integer> r1 = r3.e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.util.HashSet r1 = (java.util.HashSet) r1
            r1.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard.LJLIL(com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel, int, boolean):void");
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onBindStart(CachalotEvent cachalotEvent, FeedStructModel model, T t2) {
        T next;
        SearchResultParam searchResultParamLJJ;
        InterfaceC897950Z4k interfaceC897950Z4k;
        FeedbackData feedbackData;
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindStart(cachalotEvent, model, t2);
        if (((Boolean) CachalotCardForceLayout.LIZ.getValue()).booleanValue()) {
            int childCount = LJL().getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LJL(), i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.forceLayout();
                }
            }
        }
        Object obj = null;
        if (LJJLIIIJLLLLLLLZ().getEnableFeedback()) {
            InterfaceC887450Yku interfaceC887450YkuLJJLIL = LJJLIL();
            if (t2 instanceof FeedbackData) {
                feedbackData = (FeedbackData) t2;
            } else {
                feedbackData = null;
            }
            System.currentTimeMillis();
            if (interfaceC887450YkuLJJLIL != null) {
                IFeedbackEntrance iFeedbackEntranceLJLJI = interfaceC887450YkuLJJLIL.LJLJI();
                if (iFeedbackEntranceLJLJI != null) {
                    iFeedbackEntranceLJLJI.LIZLLL(feedbackData);
                }
                IFeedbackEntrance iFeedbackEntranceG = interfaceC887450YkuLJJLIL.g();
                if (iFeedbackEntranceG != null) {
                    iFeedbackEntranceG.LIZLLL(feedbackData);
                }
            }
            System.currentTimeMillis();
        }
        if (LJJLIIIJLLLLLLLZ().getShowSchemaToast()) {
            ActivityResultCaller activityResultCaller = LJJLJ().LIZIZ;
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                searchResultParamLJJ = interfaceC897950Z4k.LJJ();
            } else {
                searchResultParamLJJ = null;
            }
            C2122508Dc.LIZ(searchResultParamLJJ);
        }
        if (LJJLIIIJLLLLLLLZ().getEnablePopularCard()) {
            LJLIIL(getBindPosition());
        }
        if (((Boolean) GeneralSearchVideoPreloadAB.LJ.getValue()).booleanValue()) {
            Iterator<T> it = LJJLL().LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof VideoPreloadModule) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof VideoPreloadModule) {
                obj = next;
            }
            VideoPreloadModule videoPreloadModule = (VideoPreloadModule) obj;
            if (videoPreloadModule != null) {
                videoPreloadModule.O0(getBindPosition());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0217  */
    @Override // X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindFinish(com.ss.ugc.android.cachalot.core.monitor.CachalotEvent r18, com.ss.ugc.android.cachalot.core.model.FeedStructModel r19, T r20) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard.onBindFinish(com.ss.ugc.android.cachalot.core.monitor.CachalotEvent, com.ss.ugc.android.cachalot.core.model.FeedStructModel, java.lang.Object):void");
    }

    public static ItemMobParam LJLJI(SearchCommonCard searchCommonCard, SearchMixFeed searchMixFeed, int i, JSONObject jSONObject, int i2) {
        int i3;
        if ((i2 & 4) != 0) {
            jSONObject = null;
        }
        if ((i2 & 8) != 0) {
            i3 = 16;
        } else {
            i3 = 0;
        }
        searchCommonCard.getClass();
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        ItemMobParam itemMobParamLIZ = C0YIB.LIZ(searchMixFeed, i, i3, searchCommonCard.LJJLJ(), jSONObject);
        searchCommonCard.q = itemMobParamLIZ;
        Intrinsics.checkNotNull(itemMobParamLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.mob.ItemMobParam");
        return itemMobParamLIZ;
    }
}
