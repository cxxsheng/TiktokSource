package com.ss.android.ugc.aweme.poi.album.model;

import X.C16HE;
import X.C16HY;
import Y.AConsumerS129S0100000_42;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.poi.album.model.CustomAlbumViewModel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumStruct;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class CustomAlbumViewModel extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public PoiAlbumParams f11658m;
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<RequestStatus> f = new MutableLiveData<>();
    public final MutableLiveData<List<TabInfo>> g = new MutableLiveData<>();
    public final HashMap<String, AlbumPageInfo> h = new HashMap<>();
    public final Map<String, Boolean> i = new LinkedHashMap();
    public final MutableLiveData<String> j = new MutableLiveData<>();
    public final HashMap<String, RequestStatus> k = new HashMap<>();
    public String l = "";
    public final MutableLiveData<C16HE> n = new MutableLiveData<>();
    public final MutableLiveData<C16HE> o = new MutableLiveData<>();
    public String p = "";
    public String q = "";

    public interface PoiAlbumPageApi {
        public static final C16HY LIZ = C16HY.LIZ;

        @GET("/data/v1/life/trip/product_hotel_album")
        Observable<AlbumStruct> getAlbumDetail(@Query("limit") int i, @Query("poi_id") String str, @Query("product_id") String str2, @Query("tab_id") String str3, @Query("page_index") int i2, @Query("poi_backend_type") String str4);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestStatus[] $VALUES;
        public static final RequestStatus FAIL;
        public static final RequestStatus LOADING;
        public static final RequestStatus SUCCESS;
        public final int status;

        public static EnumEntries<RequestStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static RequestStatus[] values() {
            return (RequestStatus[]) $VALUES.clone();
        }

        static {
            RequestStatus requestStatus = new RequestStatus("FAIL", 0, 0);
            FAIL = requestStatus;
            RequestStatus requestStatus2 = new RequestStatus("SUCCESS", 1, 1);
            SUCCESS = requestStatus2;
            RequestStatus requestStatus3 = new RequestStatus("LOADING", 2, 2);
            LOADING = requestStatus3;
            RequestStatus[] requestStatusArr = {requestStatus, requestStatus2, requestStatus3};
            $VALUES = requestStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestStatusArr);
        }

        public static RequestStatus valueOf(String str) {
            return (RequestStatus) Enum.valueOf(RequestStatus.class, str);
        }

        public RequestStatus(String str, int i, int i2) {
            this.status = i2;
        }
    }

    public final void Zk1() {
        PoiAlbumPageApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PoiAlbumPageApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiAlbumPageApi) objCreate).getAlbumDetail(20, this.b, this.c, "00", 1, this.d).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 386), 80), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 387), 80));
    }

    public final void Yk1(final int i, final String tabId) {
        int iIntValue;
        Integer nextOffset;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Object obj = ((LinkedHashMap) this.i).get(tabId);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        this.i.put(tabId, bool);
        PoiAlbumPageApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PoiAlbumPageApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        PoiAlbumPageApi poiAlbumPageApi = (PoiAlbumPageApi) objCreate;
        String str = this.b;
        String str2 = this.c;
        AlbumPageInfo albumPageInfo = this.h.get(tabId);
        if (albumPageInfo != null && (nextOffset = albumPageInfo.getNextOffset()) != null) {
            iIntValue = nextOffset.intValue();
        } else {
            iIntValue = 1;
        }
        poiAlbumPageApi.getAlbumDetail(20, str, str2, tabId, iIntValue, this.d).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<AlbumStruct, Unit>() { // from class: com.ss.android.ugc.aweme.poi.album.model.CustomAlbumViewModel$requestAlbumPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AlbumStruct albumStruct) {
                List<String> photoDataForLynx;
                List<PhotoData> photoData;
                AlbumStruct albumStruct2 = albumStruct;
                AlbumPageInfo albumPageInfoLJJLIIIJLJLI = albumStruct2.LJJLIIIJLJLI();
                if (albumPageInfoLJJLIIIJLJLI != null) {
                    int i2 = i;
                    CustomAlbumViewModel customAlbumViewModel = this.this$0;
                    String str3 = tabId;
                    if (i2 != 1) {
                        if (i2 == 4) {
                            List<PhotoData> photoData2 = albumPageInfoLJJLIIIJLJLI.getPhotoData();
                            if (photoData2 != null) {
                                for (Object obj2 : photoData2) {
                                    AlbumPageInfo albumPageInfo2 = customAlbumViewModel.h.get(str3);
                                    if (albumPageInfo2 != null && (photoData = albumPageInfo2.getPhotoData()) != 0) {
                                        photoData.add(obj2);
                                    }
                                }
                            }
                            List<String> photoDataForLynx2 = albumPageInfoLJJLIIIJLJLI.getPhotoDataForLynx();
                            if (photoDataForLynx2 != null) {
                                for (Object obj3 : photoDataForLynx2) {
                                    AlbumPageInfo albumPageInfo3 = customAlbumViewModel.h.get(str3);
                                    if (albumPageInfo3 != null && (photoDataForLynx = albumPageInfo3.getPhotoDataForLynx()) != 0) {
                                        photoDataForLynx.add(obj3);
                                    }
                                }
                            }
                            AlbumPageInfo albumPageInfo4 = customAlbumViewModel.h.get(str3);
                            if (albumPageInfo4 != null) {
                                albumPageInfo4.setHasMore(albumPageInfoLJJLIIIJLJLI.getHasMore());
                            }
                            AlbumPageInfo albumPageInfo5 = customAlbumViewModel.h.get(str3);
                            if (albumPageInfo5 != null) {
                                albumPageInfo5.setNextOffset(albumPageInfoLJJLIIIJLJLI.getNextOffset());
                            }
                        }
                    } else {
                        customAlbumViewModel.h.put(str3, albumStruct2.LJJLIIIJLJLI());
                    }
                    customAlbumViewModel.k.put(str3, CustomAlbumViewModel.RequestStatus.SUCCESS);
                    customAlbumViewModel.j.setValue(str3);
                }
                this.this$0.i.put(tabId, Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 80), new AConsumerS129S0100000_42((Function1) new ALambdaS167S1100000_42(this, tabId, 13), 80));
    }
}
