package com.ss.android.ugc.aweme.hotspot.data;

import X.AbstractC1320420kM9;
import X.C1320120kLf;
import X.C1320410kM8;
import Y.AFunctionS461S0100000_28;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.hotspot.api.HotSearchApi;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotsFetcher extends AbstractC1320420kM9<C1320120kLf, HotSearchListResponse> {
    public final int LIZ;
    public String LIZIZ = "";

    public HotSpotsFetcher(int i) {
        this.LIZ = i;
    }

    public final Observable<HotSearchListResponse> LIZ(C1320120kLf req) {
        int mBoardType;
        String mBoardSubType;
        Intrinsics.checkNotNullParameter(req, "req");
        HotSearchApi.LIZ.getClass();
        HotSearchApi hotSearchApi = C1320410kM8.LIZIZ;
        Integer numValueOf = Integer.valueOf(this.LIZ);
        String str = req.LIZ;
        String str2 = this.LIZIZ;
        String str3 = req.LIZLLL;
        HotSpotBoardTabStruct hotSpotBoardTabStruct = req.LJ;
        if (hotSpotBoardTabStruct != null) {
            mBoardType = hotSpotBoardTabStruct.getMBoardType();
        } else {
            mBoardType = 0;
        }
        HotSpotBoardTabStruct hotSpotBoardTabStruct2 = req.LJ;
        if (hotSpotBoardTabStruct2 != null) {
            mBoardSubType = hotSpotBoardTabStruct2.getMBoardSubType();
        } else {
            mBoardSubType = null;
        }
        boolean z = req.LJFF;
        String str4 = req.LJII;
        String str5 = req.LIZJ;
        if (str5 == null) {
            str5 = "";
        }
        Observable<HotSearchListResponse> hotSearchList = hotSearchApi.getHotSearchList(1, numValueOf, str, str2, str3, mBoardType, mBoardSubType, z, str4, str5, req.LJIIIZ);
        String str6 = HotSpotUtils.LIZ;
        Observable<HotSearchListResponse> observableSubscribeOn = hotSearchList.retry(3L).map(new AFunctionS461S0100000_28(AFLambdaS383S0000000_25.get$arr$(396), 5)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
