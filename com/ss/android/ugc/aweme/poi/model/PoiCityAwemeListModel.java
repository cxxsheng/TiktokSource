package com.ss.android.ugc.aweme.poi.model;

import X.AbstractC1023460cdB;
import X.C410630Fwg;
import Y.AConsumerS97S0100000_9;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StreamUrlModel;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.follow.presenter.RoomStruct;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiCityAwemeListModel extends AbstractC1023460cdB<Aweme, PoiAwemeList> {
    public final String a;
    public int b;
    public final List<Aweme> c;
    public PoiStruct d;

    public interface PoiCityAwemeApi {
        public static final C410630Fwg LIZ = C410630Fwg.LIZ;

        @GET("/aweme/v1/poi/aweme/")
        Observable<PoiAwemeList> requestPoiCityAwemeList(@Query("location_permission") int i, @Query("poi_id") String str, @Query("count") int i2, @Query("cursor") int i3, @Query("aweme_type") int i4, @Query("aweme_tab_id") int i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((PoiAwemeList) t2).c == 1) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL() {
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiCityAwemeApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiCityAwemeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiCityAwemeApi) objCreate).requestPoiCityAwemeList(zIsLocationEnabled ? 1 : 0, this.a, 20, this.b, 3, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 269), 40), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 270), 40));
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (aweme.isLive()) {
                StreamUrlModel streamUrlModel = aweme.getStreamUrlModel();
                Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                boolean z = true;
                if (roomLIZ == null || roomLIZ.getId() <= 0 || roomLIZ.getOwner() == null) {
                    if (aweme.getRoom() != null && streamUrlModel != null && !TextUtils.isEmpty(streamUrlModel.id)) {
                        if (roomLIZ != null) {
                        }
                    }
                }
                if (roomLIZ.getId() <= 0 || roomLIZ.getOwner() == null) {
                    z = false;
                }
                if (Boolean.valueOf(z) != null) {
                    RoomFeedCellStruct roomFeedCellStruct = new RoomFeedCellStruct();
                    roomFeedCellStruct.room = RoomStruct.fromAweme(aweme);
                    aweme.setRoomFeedCellStruct(roomFeedCellStruct);
                }
            }
            AwemeService.LJIJI().LLIIIZ(aweme.m838clone());
        }
        return this.c;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILIIL();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = 0;
        LJIILIIL();
    }

    public PoiCityAwemeListModel(String poiId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        this.a = poiId;
        this.c = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final void handleData(PoiAwemeList poiAwemeList) {
        PoiStruct poiStruct;
        boolean z;
        List<Aweme> listEmptyList;
        if (poiAwemeList != 0) {
            poiStruct = poiAwemeList.f;
        } else {
            poiStruct = null;
        }
        this.d = poiStruct;
        if (poiAwemeList != 0 && !CollectionUtils.isEmpty(poiAwemeList.b)) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (this.mListQueryType == 1) {
                ((ArrayList) this.c).clear();
            }
            List<Aweme> list = this.c;
            if (poiAwemeList == 0 || (listEmptyList = poiAwemeList.b) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list).addAll(listEmptyList);
            this.mData = poiAwemeList;
            return;
        }
        T t2 = this.mData;
        if (t2 == 0) {
            return;
        }
        ((PoiAwemeList) t2).c = 0;
    }
}
