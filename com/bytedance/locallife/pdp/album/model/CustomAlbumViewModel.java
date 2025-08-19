package com.bytedance.locallife.pdp.album.model;

import X.C16H8;
import X.C16HX;
import X.C20789016Gn;
import Y.AConsumerS123S1100000_42;
import Y.AConsumerS129S0100000_42;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.album.AlbumPageInfo;
import com.bytedance.locallife.model.album.PhotoData;
import com.bytedance.locallife.model.album.PoiAlbumParams;
import com.bytedance.locallife.model.album.TabInfo;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class CustomAlbumViewModel extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public PoiAlbumParams f8023m;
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
    public final MutableLiveData<C20789016Gn> n = new MutableLiveData<>();
    public final MutableLiveData<C20789016Gn> o = new MutableLiveData<>();
    public String p = "";
    public String q = "";

    public interface PoiAlbumPageApi {
        public static final C16HX LIZ = C16HX.LIZ;

        @GET("/data/v1/life/trip/product_hotel_album")
        Observable<C16H8> getAlbumDetail(@Query("limit") int i, @Query("poi_id") String str, @Query("product_id") String str2, @Query("tab_id") String str3, @Query("page_index") int i2, @Query("poi_backend_type") String str4);
    }

    public enum RequestStatus {
        FAIL(0),
        SUCCESS(1),
        LOADING(2);

        public final int status;

        public final int getStatus() {
            return this.status;
        }

        RequestStatus(int i) {
            this.status = i;
        }
    }

    public final void Zk1() {
        PoiAlbumPageApi.LIZ.getClass();
        ((PoiAlbumPageApi) HostServiceUtilsKt.LJJIJLIJ().create(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), PoiAlbumPageApi.class)).getAlbumDetail(20, this.b, this.c, "00", 1, this.d).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42(this, 29), new AConsumerS129S0100000_42(this, 30));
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
        PoiAlbumPageApi poiAlbumPageApi = (PoiAlbumPageApi) HostServiceUtilsKt.LJJIJLIJ().create(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), PoiAlbumPageApi.class);
        String str = this.b;
        String str2 = this.c;
        AlbumPageInfo albumPageInfo = this.h.get(tabId);
        if (albumPageInfo != null && (nextOffset = albumPageInfo.getNextOffset()) != null) {
            iIntValue = nextOffset.intValue();
        } else {
            iIntValue = 1;
        }
        poiAlbumPageApi.getAlbumDetail(20, str, str2, tabId, iIntValue, this.d).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.16H9
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                List<String> photoDataForLynx;
                List<PhotoData> photoData;
                AlbumPageInfo albumPageInfoLIZ = ((C16H8) obj2).LIZ();
                if (albumPageInfoLIZ != null) {
                    int i2 = i;
                    CustomAlbumViewModel customAlbumViewModel = this;
                    String str3 = tabId;
                    if (i2 != 1) {
                        if (i2 == 4) {
                            List<PhotoData> photoData2 = albumPageInfoLIZ.getPhotoData();
                            if (photoData2 != null) {
                                for (T t2 : photoData2) {
                                    AlbumPageInfo albumPageInfo2 = customAlbumViewModel.h.get(str3);
                                    if (albumPageInfo2 != null && (photoData = albumPageInfo2.getPhotoData()) != null) {
                                        photoData.add(t2);
                                    }
                                }
                            }
                            List<String> photoDataForLynx2 = albumPageInfoLIZ.getPhotoDataForLynx();
                            if (photoDataForLynx2 != null) {
                                for (T t3 : photoDataForLynx2) {
                                    AlbumPageInfo albumPageInfo3 = customAlbumViewModel.h.get(str3);
                                    if (albumPageInfo3 != null && (photoDataForLynx = albumPageInfo3.getPhotoDataForLynx()) != null) {
                                        photoDataForLynx.add(t3);
                                    }
                                }
                            }
                            AlbumPageInfo albumPageInfo4 = customAlbumViewModel.h.get(str3);
                            if (albumPageInfo4 != null) {
                                albumPageInfo4.setHasMore(albumPageInfoLIZ.getHasMore());
                            }
                            AlbumPageInfo albumPageInfo5 = customAlbumViewModel.h.get(str3);
                            if (albumPageInfo5 != null) {
                                albumPageInfo5.setNextOffset(albumPageInfoLIZ.getNextOffset());
                            }
                        }
                    } else {
                        customAlbumViewModel.h.put(str3, albumPageInfoLIZ);
                    }
                    customAlbumViewModel.k.put(str3, CustomAlbumViewModel.RequestStatus.SUCCESS);
                    customAlbumViewModel.j.setValue(str3);
                }
                this.i.put(tabId, Boolean.FALSE);
            }
        }, new AConsumerS123S1100000_42(this, tabId, 0));
    }
}
