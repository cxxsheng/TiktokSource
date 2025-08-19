package kotlin.jvm.internal;

import X.C873300Y7p;
import X.C873360Y7v;
import X.C893360YuR;
import X.C898510Z6o;
import X.InterfaceC872040Y2t;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.PreLoadResult;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.experiment.SearchEcommerceLynxCardExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchDslSimplify;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.discover.model.SubSearchMixFeed;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes15.dex */
public class AFLambdaS434S0000000_21 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(21);
    public final int $t;

    public static AFLambdaS434S0000000_21 get$arr$(int i) {
        AFLambdaS434S0000000_21 aFLambdaS434S0000000_21 = (AFLambdaS434S0000000_21) arr$.get(i);
        if (aFLambdaS434S0000000_21 != null) {
            return aFLambdaS434S0000000_21;
        }
        arr$.compareAndSet(i, null, new AFLambdaS434S0000000_21(i));
        return (AFLambdaS434S0000000_21) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS434S0000000_21(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        PreLoadResult code = (PreLoadResult) obj2;
        Intrinsics.checkNotNullParameter(code, "code");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return PhotosProgressService.INSTANCE.getNotesPhotosProgressBar(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return PhotosProgressService.INSTANCE.getNotesPhotosProgressBar(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        C898510Z6o c898510Z6o = (C898510Z6o) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        Intrinsics.checkNotNull(c898510Z6o);
        SearchBulletResourceLoaderTask.Companion.LIZJ(c898510Z6o, resolvedAction);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        InterfaceC872040Y2t core;
        SearchVideoView searchVideoView = (SearchVideoView) obj;
        C873300Y7p mPlayHelper = (C873300Y7p) obj2;
        Intrinsics.checkNotNullParameter(mPlayHelper, "mPlayHelper");
        if (searchVideoView != null) {
            core = searchVideoView.getCore();
        } else {
            core = null;
        }
        return new C873360Y7v(searchVideoView, core, mPlayHelper);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        InterfaceC872040Y2t core;
        SearchVideoView searchVideoView = (SearchVideoView) obj;
        C873300Y7p mPlayHelper = (C873300Y7p) obj2;
        Intrinsics.checkNotNullParameter(mPlayHelper, "mPlayHelper");
        if (searchVideoView != null) {
            core = searchVideoView.getCore();
        } else {
            core = null;
        }
        return new C873360Y7v(searchVideoView, core, mPlayHelper);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        InterfaceC872040Y2t core;
        SearchVideoView searchVideoView = (SearchVideoView) obj;
        C873300Y7p mPlayHelper = (C873300Y7p) obj2;
        Intrinsics.checkNotNullParameter(mPlayHelper, "mPlayHelper");
        if (searchVideoView != null) {
            core = searchVideoView.getCore();
        } else {
            core = null;
        }
        return new C873360Y7v(searchVideoView, core, mPlayHelper);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        C898510Z6o dataList = (C898510Z6o) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        SearchBulletResourceLoaderTask.Companion.LIZJ(dataList, resolvedAction);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        C898510Z6o dataList = (C898510Z6o) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        SearchBulletResourceLoaderTask.Companion.LIZJ(dataList, resolvedAction);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        C898510Z6o dataList = (C898510Z6o) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        SearchBulletResourceLoaderTask.Companion.LIZJ(dataList, resolvedAction);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        C898510Z6o dataList = (C898510Z6o) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        SearchBulletResourceLoaderTask.Companion.LIZJ(dataList, resolvedAction);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        C898510Z6o dataList = (C898510Z6o) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        SearchBulletResourceLoaderTask.Companion.LIZJ(dataList, resolvedAction);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        SearchMusicList dataList = (SearchMusicList) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        List<SearchMusic> listLJJLIIJ = dataList.LJJLIIJ();
        if (listLJJLIIJ != null) {
            Iterator<T> it = listLJJLIIJ.iterator();
            while (it.hasNext()) {
                SearchDynamicPatch searchDynamicPatch = ((SearchMusic) it.next()).dynamicPatch;
                if (searchDynamicPatch != null) {
                    resolvedAction.invoke(searchDynamicPatch);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        PageData pageDataLJJLIIIJLLLLLLLZ;
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        List<SearchAggregateCommodity> items;
        String schema;
        ECSearchCommodityResponse eCSearchCommodityResponse = (ECSearchCommodityResponse) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        if (eCSearchCommodityResponse != null && (pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ()) != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
            for (FeedSection feedSection : feedSections) {
                if (!Intrinsics.areEqual(feedSection.getSectionId(), "sort_and_filter_section") && (items = feedSection.getItems()) != null) {
                    Iterator<T> it = items.iterator();
                    while (it.hasNext()) {
                        SearchCommodityDynamicPatch dynamicPatch = ((SearchAggregateCommodity) it.next()).getDynamicPatch();
                        if (dynamicPatch != null && (schema = dynamicPatch.getSchema()) != null) {
                            DynamicPatch dynamicPatch2 = new DynamicPatch();
                            dynamicPatch2.setSchema(schema);
                            dynamicPatch2.setRawData("{}");
                            resolvedAction.invoke(dynamicPatch2);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        List<SubSearchMixFeed> subCard;
        SearchMixFeedList dataList = (SearchMixFeedList) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        List<SearchMixFeed> items = dataList.getItems();
        if (items != null) {
            for (SearchMixFeed searchMixFeed : items) {
                SearchDynamicPatch dynamicPatch = searchMixFeed.getDynamicPatch();
                if (dynamicPatch != null) {
                    resolvedAction.invoke(dynamicPatch);
                }
                if (!SearchDslSimplify.LIZ() && (subCard = searchMixFeed.getSubCard()) != null) {
                    Iterator<T> it = subCard.iterator();
                    while (it.hasNext()) {
                        SearchDynamicPatch dynamicPatch2 = ((SearchMixFeed) it.next()).getDynamicPatch();
                        if (dynamicPatch2 != null) {
                            resolvedAction.invoke(dynamicPatch2);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        List<RenderInfoItem> mutableList;
        String asString;
        JsonElement jsonElement;
        C898510Z6o dataList = (C898510Z6o) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        CopyOnWriteArrayList<RenderInfoItem> renderInfo = dataList.getRenderInfo();
        if (renderInfo != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) renderInfo)) != null) {
            for (RenderInfoItem renderInfoItem : mutableList) {
                if (Intrinsics.areEqual(renderInfoItem.LIZJ(), ProfileManager.VERSION)) {
                    JsonObject jsonObjectLIZ = renderInfoItem.LIZ();
                    if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("schema")) != null) {
                        asString = jsonElement.getAsString();
                    } else {
                        asString = null;
                    }
                    DynamicPatch dynamicPatch = new DynamicPatch();
                    dynamicPatch.setSchema(asString);
                    dynamicPatch.setRawData("{}");
                    resolvedAction.invoke(dynamicPatch);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        List<SearchAggregateCommodity> items;
        DynamicPatch dynamicPatch;
        SearchCommodityAggregateResponse dataList = (SearchCommodityAggregateResponse) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        KiwiStruct kiwiStructLJLIL = dataList.LJLIL();
        if (kiwiStructLJLIL != null && (dynamicPatch = kiwiStructLJLIL.getDynamicPatch()) != null) {
            resolvedAction.invoke(dynamicPatch);
        }
        Lazy lazy = SearchEcommerceLynxCardExperiment.LIZ;
        if (((Boolean) SearchEcommerceLynxCardExperiment.LIZ.getValue()).booleanValue() && (items = dataList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                SearchCommodityDynamicPatch dynamicPatch2 = ((SearchAggregateCommodity) it.next()).getDynamicPatch();
                if (dynamicPatch2 != null) {
                    resolvedAction.invoke(dynamicPatch2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        boolean z;
        FeedStructModel i1 = (FeedStructModel) obj;
        FeedStructModel i2 = (FeedStructModel) obj2;
        Intrinsics.checkNotNullParameter(i1, "i1");
        Intrinsics.checkNotNullParameter(i2, "i2");
        if (Intrinsics.areEqual(i1.getFp(), i2.getFp()) && Intrinsics.areEqual(i1.getDataId(), i2.getDataId()) && Intrinsics.areEqual(i1.getRenderId(), i2.getRenderId())) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        boolValueOf.booleanValue();
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS434S0000000_21 aFLambdaS434S0000000_21, Object obj, Object obj2) {
        List<RenderInfoItem> mutableList;
        JsonElement jsonElement;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement2;
        String asString;
        FeedModel dataList = (FeedModel) obj;
        Function1 resolvedAction = (Function1) obj2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        CopyOnWriteArrayList<RenderInfoItem> renderInfo = dataList.getRenderInfo();
        if (renderInfo != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) renderInfo)) != null) {
            for (RenderInfoItem renderInfoItem : mutableList) {
                String asString2 = null;
                boolean z = false;
                if (C893360YuR.LIZ() && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement2 = jsonObjectLIZ.get("template")) != null && (asString = jsonElement2.getAsString()) != null && asString.length() != 0) {
                    z = true;
                }
                if (Intrinsics.areEqual(renderInfoItem.LIZJ(), ProfileManager.VERSION) && z) {
                    JsonObject jsonObjectLIZ2 = renderInfoItem.LIZ();
                    if (jsonObjectLIZ2 != null && (jsonElement = jsonObjectLIZ2.get("schema")) != null) {
                        asString2 = jsonElement.getAsString();
                    }
                    DynamicPatch dynamicPatch = new DynamicPatch();
                    dynamicPatch.setSchema(asString2);
                    dynamicPatch.setRawData("{}");
                    resolvedAction.invoke(dynamicPatch);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
