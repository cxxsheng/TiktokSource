package kotlin.jvm.internal;

import X.C1182980gmT;
import X.C1189180gwT;
import X.C1199820hDd;
import X.C877210YMq;
import com.ss.android.ugc.aweme.app.service.HubbleLongLinkClickImpl;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS53S0100100_26 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S0100100_26 aLambdaS53S0100100_26, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((HubbleLongLinkClickImpl) aLambdaS53S0100100_26.l0).mobLandingMonitor("get_did", System.currentTimeMillis() - aLambdaS53S0100100_26.j1);
        ((HubbleLongLinkClickImpl) aLambdaS53S0100100_26.l0).mobCodeStartRequestStart(it);
        ((HubbleLongLinkClickImpl) aLambdaS53S0100100_26.l0).fetchClodStart(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S0100100_26 aLambdaS53S0100100_26, Object obj) {
        String enterFrom;
        String enterMethod;
        String searchType;
        String searchChannel;
        String typeDetail;
        String enterMethod2;
        String enterFromSecond;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        SearchEnterParam searchEnterParamLJJJZ;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        PhotoEnterModel photoEnterModel7;
        PhotoEnterModel photoEnterModel8;
        byte[] bArr = (byte[]) obj;
        C1199820hDd.LJ = System.currentTimeMillis();
        C1189180gwT c1189180gwT = ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).o;
        String clientEngineExtra = null;
        if (c1189180gwT != null && (photoEnterModel8 = c1189180gwT.a) != null) {
            enterFrom = photoEnterModel8.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1199820hDd.LJJIIJZLJL = enterFrom;
        C1189180gwT c1189180gwT2 = ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT2 != null && (photoEnterModel7 = c1189180gwT2.a) != null) {
            enterMethod = photoEnterModel7.getEnterMethod();
        } else {
            enterMethod = null;
        }
        C1199820hDd.LJJIIZ = enterMethod;
        C1189180gwT c1189180gwT3 = ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT3 != null && (photoEnterModel6 = c1189180gwT3.a) != null) {
            searchType = photoEnterModel6.getSearchType();
        } else {
            searchType = null;
        }
        C1199820hDd.LJJIIZI = searchType;
        C1189180gwT c1189180gwT4 = ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT4 != null && (photoEnterModel5 = c1189180gwT4.a) != null) {
            searchChannel = photoEnterModel5.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1199820hDd.LJJIJ = searchChannel;
        C1189180gwT c1189180gwT5 = ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT5 != null && (photoEnterModel4 = c1189180gwT5.a) != null) {
            typeDetail = photoEnterModel4.getTypeDetail();
        } else {
            typeDetail = null;
        }
        C1199820hDd.LJJIJIIJI = typeDetail;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(((PhotoSearchFragment) aLambdaS53S0100100_26.l0).d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("image_bitmap_load_cost", Long.valueOf(System.currentTimeMillis() - aLambdaS53S0100100_26.j1));
        searchResultShowEventLJIIIZ.LJJIFFI(linkedHashMap);
        PhotoSearchFragment photoSearchFragment = (PhotoSearchFragment) aLambdaS53S0100100_26.l0;
        SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
        PhotoSearchFragment photoSearchFragment2 = (PhotoSearchFragment) aLambdaS53S0100100_26.l0;
        searchPhotoRequest.LIZ = bArr;
        searchPhotoRequest.LIZIZ = null;
        searchPhotoRequest.LIZLLL = null;
        searchPhotoRequest.LJ = null;
        C1189180gwT c1189180gwT6 = photoSearchFragment2.o;
        if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null) {
            enterMethod2 = photoEnterModel3.getEnterMethod();
        } else {
            enterMethod2 = null;
        }
        searchPhotoRequest.LJI = enterMethod2;
        searchPhotoRequest.LJFF = null;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(photoSearchFragment2.getContext())) != null) {
            enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchPhotoRequest.LJIIIZ = enterFromSecond;
        C1189180gwT c1189180gwT7 = photoSearchFragment2.o;
        if (c1189180gwT7 != null && (photoEnterModel2 = c1189180gwT7.a) != null) {
            clientEngineExtra = photoEnterModel2.getClientEngineExtra();
        }
        searchPhotoRequest.LJIILIIL = clientEngineExtra;
        photoSearchFragment.EV(searchPhotoRequest);
        if (Utils.LJIILLIIL(((PhotoSearchFragment) aLambdaS53S0100100_26.l0).o)) {
            ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).HV();
        } else {
            C1189180gwT c1189180gwT8 = ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).o;
            if (c1189180gwT8 != null && (photoEnterModel = c1189180gwT8.a) != null && photoEnterModel.getForbidBackgroundAnim()) {
                ((PhotoSearchFragment) aLambdaS53S0100100_26.l0).AV();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S0100100_26 aLambdaS53S0100100_26, Object obj) {
        String enterFrom;
        String enterMethod;
        String searchType;
        String searchChannel;
        String typeDetail;
        String enterMethod2;
        String enterFromSecond;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        SearchEnterParam searchEnterParamLJJJZ;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        PhotoEnterModel photoEnterModel7;
        PhotoEnterModel photoEnterModel8;
        byte[] bArr = (byte[]) obj;
        C1199820hDd.LJ = System.currentTimeMillis();
        C1189180gwT c1189180gwT = ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).o;
        String clientEngineExtra = null;
        if (c1189180gwT != null && (photoEnterModel8 = c1189180gwT.a) != null) {
            enterFrom = photoEnterModel8.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1199820hDd.LJJIIJZLJL = enterFrom;
        C1189180gwT c1189180gwT2 = ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT2 != null && (photoEnterModel7 = c1189180gwT2.a) != null) {
            enterMethod = photoEnterModel7.getEnterMethod();
        } else {
            enterMethod = null;
        }
        C1199820hDd.LJJIIZ = enterMethod;
        C1189180gwT c1189180gwT3 = ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT3 != null && (photoEnterModel6 = c1189180gwT3.a) != null) {
            searchType = photoEnterModel6.getSearchType();
        } else {
            searchType = null;
        }
        C1199820hDd.LJJIIZI = searchType;
        C1189180gwT c1189180gwT4 = ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT4 != null && (photoEnterModel5 = c1189180gwT4.a) != null) {
            searchChannel = photoEnterModel5.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1199820hDd.LJJIJ = searchChannel;
        C1189180gwT c1189180gwT5 = ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).o;
        if (c1189180gwT5 != null && (photoEnterModel4 = c1189180gwT5.a) != null) {
            typeDetail = photoEnterModel4.getTypeDetail();
        } else {
            typeDetail = null;
        }
        C1199820hDd.LJJIJIIJI = typeDetail;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("image_bitmap_load_cost", Long.valueOf(System.currentTimeMillis() - aLambdaS53S0100100_26.j1));
        searchResultShowEventLJIIIZ.LJJIFFI(linkedHashMap);
        PhotoSearchV1Fragment photoSearchV1Fragment = (PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0;
        SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
        PhotoSearchV1Fragment photoSearchV1Fragment2 = (PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0;
        searchPhotoRequest.LIZ = bArr;
        searchPhotoRequest.LIZIZ = null;
        searchPhotoRequest.LIZLLL = null;
        searchPhotoRequest.LJ = null;
        C1189180gwT c1189180gwT6 = photoSearchV1Fragment2.o;
        if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null) {
            enterMethod2 = photoEnterModel3.getEnterMethod();
        } else {
            enterMethod2 = null;
        }
        searchPhotoRequest.LJI = enterMethod2;
        searchPhotoRequest.LJFF = null;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(photoSearchV1Fragment2.getContext())) != null) {
            enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchPhotoRequest.LJIIIZ = enterFromSecond;
        C1189180gwT c1189180gwT7 = photoSearchV1Fragment2.o;
        if (c1189180gwT7 != null && (photoEnterModel2 = c1189180gwT7.a) != null) {
            clientEngineExtra = photoEnterModel2.getClientEngineExtra();
        }
        searchPhotoRequest.LJIILIIL = clientEngineExtra;
        photoSearchV1Fragment.EV(searchPhotoRequest);
        if (Utils.LJIILLIIL(((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).o)) {
            ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).HV();
        } else {
            C1189180gwT c1189180gwT8 = ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).o;
            if (c1189180gwT8 != null && (photoEnterModel = c1189180gwT8.a) != null && photoEnterModel.getForbidBackgroundAnim()) {
                ((PhotoSearchV1Fragment) aLambdaS53S0100100_26.l0).AV();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0100100_26(PhotoSearchV1Fragment photoSearchV1Fragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoSearchV1Fragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0100100_26(PhotoSearchFragment photoSearchFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoSearchFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0100100_26(HubbleLongLinkClickImpl hubbleLongLinkClickImpl, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = hubbleLongLinkClickImpl;
        this.j1 = j;
    }
}
