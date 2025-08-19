package com.ss.android.ugc.aweme.detail.model;

import X.AbstractC888680Ymt;
import X.C873200Y7f;
import com.ss.android.ugc.aweme.discover.api.SearchCityCardApi;
import com.ss.android.ugc.aweme.discover.model.AwemeList;
import com.ss.android.ugc.aweme.discover.model.CityCardAwemeList;
import com.ss.android.ugc.aweme.discover.model.CityCardCollection;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DetailCityCardModel extends AbstractC888680Ymt<CityCardAwemeList> {
    public boolean hasPreloadData;
    public final Lazy mApi$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(53));
    public final Lazy param$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(54));

    public final C873200Y7f LJJI() {
        return (C873200Y7f) this.param$delegate.getValue();
    }

    @Override // X.AbstractC888680Ymt, X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (!this.hasPreloadData && !super.isHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC888680Ymt
    public final Observable<CityCardAwemeList> LJIJJ() {
        return ((SearchCityCardApi) this.mApi$delegate.getValue()).getCityCardAwemeList(LJJI().LIZ, LJJI().LIZIZ, LJJI().LIZJ, LJJI().LIZLLL, LJJI().LJ, LJJI().LJFF, LJJI().LJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, com.ss.android.ugc.aweme.discover.model.AwemeList, com.ss.android.ugc.aweme.discover.model.CityCardAwemeList] */
    public final void LJJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        T t2 = this.mData;
        if (t2 == 0) {
            ?? cityCardAwemeList = new CityCardAwemeList();
            this.mData = cityCardAwemeList;
            cityCardAwemeList.setAwemeList(new ArrayList());
        } else {
            Intrinsics.checkNotNull(t2);
            if (((AwemeList) t2).getAwemeList() == null) {
                ((AwemeList) this.mData).setAwemeList(new ArrayList());
            }
        }
        List<Aweme> awemeList = ((AwemeList) this.mData).getAwemeList();
        Intrinsics.checkNotNull(awemeList);
        awemeList.add(aweme);
        ((AwemeList) this.mData).setHasMore(1);
        this.hasPreloadData = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC888680Ymt, X.C0G80
    /* renamed from: LJJII, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void handleData(CityCardAwemeList cityCardAwemeList) {
        String cityId;
        String collectionId;
        String cityId2;
        String collectionId2;
        List<Aweme> awemeList;
        String collectionName;
        String collectionName2;
        String cityId3;
        String tabId;
        String collectionId3;
        String tabId2 = null;
        if (cityCardAwemeList != null && (awemeList = cityCardAwemeList.getAwemeList()) != null) {
            if (this.hasPreloadData) {
                this.hasPreloadData = false;
                awemeList.remove(0);
            }
            for (Aweme aweme : awemeList) {
                CityCardCollection currInfo = cityCardAwemeList.getCurrInfo();
                if (currInfo != null) {
                    collectionName = currInfo.getCollectionName();
                } else {
                    collectionName = null;
                }
                aweme.setCurrCityCollectionName(collectionName);
                CityCardCollection nextInfo = cityCardAwemeList.getNextInfo();
                if (nextInfo != null) {
                    collectionName2 = nextInfo.getCollectionName();
                } else {
                    collectionName2 = null;
                }
                aweme.setNextCityCollectionName(collectionName2);
                CityCardCollection currInfo2 = cityCardAwemeList.getCurrInfo();
                if (currInfo2 != null) {
                    cityId3 = currInfo2.getCityId();
                } else {
                    cityId3 = null;
                }
                aweme.setCityId(cityId3);
                CityCardCollection currInfo3 = cityCardAwemeList.getCurrInfo();
                if (currInfo3 != null) {
                    tabId = currInfo3.getTabId();
                } else {
                    tabId = null;
                }
                aweme.setTabId(tabId);
                CityCardCollection currInfo4 = cityCardAwemeList.getCurrInfo();
                if (currInfo4 != null) {
                    collectionId3 = currInfo4.getCollectionId();
                } else {
                    collectionId3 = null;
                }
                aweme.setCollectionId(collectionId3);
                aweme.setCollectionType(true);
            }
            this.hasPreloadData = false;
        }
        super.handleData(cityCardAwemeList);
        CityCardAwemeList cityCardAwemeList2 = (CityCardAwemeList) this.mData;
        if (cityCardAwemeList2 != null) {
            LJJI().LIZ = cityCardAwemeList2.getAlaSrc();
            if (cityCardAwemeList2.getCursor() == 0) {
                C873200Y7f c873200Y7fLJJI = LJJI();
                CityCardCollection nextInfo2 = cityCardAwemeList2.getNextInfo();
                if (nextInfo2 != null) {
                    cityId2 = nextInfo2.getCityId();
                } else {
                    cityId2 = null;
                }
                c873200Y7fLJJI.LIZJ = cityId2;
                C873200Y7f c873200Y7fLJJI2 = LJJI();
                CityCardCollection nextInfo3 = cityCardAwemeList2.getNextInfo();
                if (nextInfo3 != null) {
                    collectionId2 = nextInfo3.getCollectionId();
                } else {
                    collectionId2 = null;
                }
                c873200Y7fLJJI2.LJ = collectionId2;
                C873200Y7f c873200Y7fLJJI3 = LJJI();
                CityCardCollection nextInfo4 = cityCardAwemeList2.getNextInfo();
                if (nextInfo4 != null) {
                    tabId2 = nextInfo4.getTabId();
                }
                c873200Y7fLJJI3.LIZLLL = tabId2;
                LJJI().LJFF = cityCardAwemeList2.getCursor();
                return;
            }
            C873200Y7f c873200Y7fLJJI4 = LJJI();
            CityCardCollection currInfo5 = cityCardAwemeList2.getCurrInfo();
            if (currInfo5 != null) {
                cityId = currInfo5.getCityId();
            } else {
                cityId = null;
            }
            c873200Y7fLJJI4.LIZJ = cityId;
            C873200Y7f c873200Y7fLJJI5 = LJJI();
            CityCardCollection currInfo6 = cityCardAwemeList2.getCurrInfo();
            if (currInfo6 != null) {
                collectionId = currInfo6.getCollectionId();
            } else {
                collectionId = null;
            }
            c873200Y7fLJJI5.LJ = collectionId;
            C873200Y7f c873200Y7fLJJI6 = LJJI();
            CityCardCollection currInfo7 = cityCardAwemeList2.getCurrInfo();
            if (currInfo7 != null) {
                tabId2 = currInfo7.getTabId();
            }
            c873200Y7fLJJI6.LIZLLL = tabId2;
            LJJI().LJFF = cityCardAwemeList2.getCursor();
        }
    }
}
