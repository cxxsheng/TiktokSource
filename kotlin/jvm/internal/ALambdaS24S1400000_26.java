package kotlin.jvm.internal;

import X.C0ZHL;
import X.C1172020gUn;
import X.C1196770h8i;
import X.C1197360h9f;
import X.C1200360hEV;
import X.C1201480hGJ;
import X.C874120YAt;
import X.InterfaceC1197140h9J;
import X.InterfaceC1197340h9d;
import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryLocalRepository;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryAppendInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SearchAiNetDelegateModule;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS24S1400000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S1400000_26 aLambdaS24S1400000_26, Object obj) {
        if (obj instanceof BaseControllerListener) {
            ((BaseControllerListener) obj).onFinalImageSet(aLambdaS24S1400000_26.s0, (ImageInfo) aLambdaS24S1400000_26.l3, (Animatable) aLambdaS24S1400000_26.l1, (ImageRequest) aLambdaS24S1400000_26.l4, (Map) aLambdaS24S1400000_26.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S1400000_26 aLambdaS24S1400000_26, Object obj) {
        List<String> list;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DynamicCardData dynamicCardData = (DynamicCardData) aLambdaS24S1400000_26.l1;
        if (dynamicCardData != null) {
            String str = aLambdaS24S1400000_26.s0;
            HashMap map = (HashMap) aLambdaS24S1400000_26.l2;
            SearchAiHistoryLocalRepository searchAiHistoryLocalRepository = (SearchAiHistoryLocalRepository) aLambdaS24S1400000_26.l4;
            FeedStructModel feedStructModel = (FeedStructModel) aLambdaS24S1400000_26.l3;
            if (str != null && map.get(str) == null) {
                Map<String, List<String>> mapLJIIZILJ = searchAiHistoryLocalRepository.LIZIZ.LJIIZILJ(str);
                Map<String, List<String>> map2 = mapLJIIZILJ;
                if (mapLJIIZILJ == null) {
                    List<String> listLIZ = searchAiHistoryLocalRepository.LIZIZ.LIZ(str);
                    map2 = mapLJIIZILJ;
                    if (listLIZ != null) {
                        map2 = mapLJIIZILJ;
                        if (feedStructModel.getId() != null) {
                            HashMap map3 = new HashMap();
                            String id = feedStructModel.getId();
                            Intrinsics.checkNotNull(id);
                            map3.put(id, listLIZ);
                            map2 = map3;
                        }
                    }
                }
                map.put(str, map2);
            }
            if (!dynamicCardData.getSkipBytesync()) {
                Map map4 = (Map) map.get(str);
                if (map4 != null) {
                    list = (List) map4.get(feedStructModel.getId());
                } else {
                    list = null;
                }
                dynamicCardData.setBytesyncData(list);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S1400000_26 aLambdaS24S1400000_26, Object obj) {
        C1200360hEV c1200360hEV;
        UrlModel urlModel;
        C874120YAt c874120YAt;
        Object next;
        List<UrlModel> listLIZ;
        UrlModel urlModel2;
        List<UrlModel> listLIZ2;
        C1201480hGJ c1201480hGJ = (C1201480hGJ) obj;
        C1197360h9f c1197360h9f = ((AiCardClientDataHolder) aLambdaS24S1400000_26.l1).b;
        C1200360hEV c1200360hEV2 = c1197360h9f.LJ;
        Object obj2 = null;
        if (c1200360hEV2 != null) {
            if (c1201480hGJ != null && (listLIZ2 = c1201480hGJ.LIZ()) != null) {
                urlModel2 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2);
            } else {
                urlModel2 = null;
            }
            c1200360hEV = new C1200360hEV(c1200360hEV2.LIZ, urlModel2);
        } else {
            c1200360hEV = null;
        }
        c1197360h9f.LJ = c1200360hEV;
        C1196770h8i<Pair<AiCardClientDataHolder, AiQueryAppendInfo>> c1196770h8i = ((SearchAiNetDelegateModule) aLambdaS24S1400000_26.l4).e;
        AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) aLambdaS24S1400000_26.l1;
        AiQueryAppendInfo aiQueryAppendInfo = new AiQueryAppendInfo();
        if (c1201480hGJ != null && (listLIZ = c1201480hGJ.LIZ()) != null) {
            urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
        } else {
            urlModel = null;
        }
        aiQueryAppendInfo.setUpdateImageInfo(urlModel);
        C1196770h8i.LJ(c1196770h8i, new Pair(aiCardClientDataHolder, aiQueryAppendInfo));
        C0ZHL c0zhlB0 = ((SearchAiNetDelegateModule) aLambdaS24S1400000_26.l4).B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1197140h9J) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1197140h9J) {
                obj2 = next;
            }
            InterfaceC1197340h9d interfaceC1197340h9d = (InterfaceC1197340h9d) obj2;
            if (interfaceC1197340h9d != null) {
                interfaceC1197340h9d.x0((AiCardClientDataHolder) aLambdaS24S1400000_26.l1, aLambdaS24S1400000_26.s0, (Map) aLambdaS24S1400000_26.l2, (C1172020gUn) aLambdaS24S1400000_26.l3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1400000_26(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = imageInfo;
        this.l1 = animatable;
        this.l4 = imageRequest;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S1400000_26(DynamicCardData dynamicCardData, DynamicCardData dynamicCardData2, String str, HashMap<String, Map<String, List<String>>> map, SearchAiHistoryLocalRepository searchAiHistoryLocalRepository, FeedStructModel feedStructModel) {
        super(1);
        this.$t = feedStructModel;
        this.l1 = dynamicCardData;
        this.s0 = dynamicCardData2;
        this.l2 = str;
        this.l4 = map;
        this.l3 = searchAiHistoryLocalRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S1400000_26(AiCardClientDataHolder aiCardClientDataHolder, AiCardClientDataHolder aiCardClientDataHolder2, SearchAiNetDelegateModule searchAiNetDelegateModule, String str, Map<String, Object> map, C1172020gUn c1172020gUn) {
        super(1);
        this.$t = c1172020gUn;
        this.l1 = aiCardClientDataHolder;
        this.l4 = aiCardClientDataHolder2;
        this.s0 = searchAiNetDelegateModule;
        this.l2 = str;
        this.l3 = map;
    }
}
