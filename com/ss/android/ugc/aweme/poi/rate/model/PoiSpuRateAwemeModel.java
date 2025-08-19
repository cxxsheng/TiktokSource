package com.ss.android.ugc.aweme.poi.rate.model;

import X.AbstractC1023460cdB;
import X.C411310Fxm;
import Y.AConsumerS97S0100000_9;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import com.ss.android.ugc.aweme.poi.rate.api.PoiSpuRateAwemeApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiSpuRateAwemeModel extends AbstractC1023460cdB<Aweme, PoiRateAwemeResponse> {
    public final String a;
    public final int b;
    public final String c;
    public final int d;
    public long e;
    public int f;
    public final List<C411310Fxm> g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((PoiRateAwemeResponse) t2).getHasMore() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            C411310Fxm c411310Fxm = (C411310Fxm) it.next();
            Aweme awemeLIZ = c411310Fxm.LIZ();
            if (awemeLIZ != null) {
                AwemeService.LJIJI().LLIIIZ(awemeLIZ.m838clone());
                awemeLIZ.setRateScore(c411310Fxm.LIZLLL());
                arrayList.add(awemeLIZ);
            }
        }
        return arrayList;
    }

    public final void LJIILIIL() {
        PoiSpuRateAwemeApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiSpuRateAwemeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        SchedulerUtilKt.io2main(((PoiSpuRateAwemeApi) objCreate).requestPoiSpuRateAweme(this.a, this.e, this.b, this.c, this.f, this.d)).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 272), 41), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 273), 41));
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
        this.e = 0L;
        LJIILIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final void handleData(PoiRateAwemeResponse poiRateAwemeResponse) {
        boolean z;
        List<C411310Fxm> listEmptyList;
        if (poiRateAwemeResponse != 0 && !CollectionUtils.isEmpty(poiRateAwemeResponse.LJJLIIJ())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (this.mListQueryType == 1) {
                ((ArrayList) this.g).clear();
            }
            List<C411310Fxm> list = this.g;
            if (poiRateAwemeResponse == 0 || (listEmptyList = poiRateAwemeResponse.LJJLIIJ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list).addAll(listEmptyList);
            this.mData = poiRateAwemeResponse;
            return;
        }
        T t2 = this.mData;
        if (t2 == 0) {
            return;
        }
        ((PoiRateAwemeResponse) t2).setHasMore(0);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse] */
    public PoiSpuRateAwemeModel(String spuId, int i, String poiId, int i2) {
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        this.a = spuId;
        this.b = i;
        this.c = poiId;
        this.d = i2;
        this.mData = new PoiRateAwemeResponse(new ArrayList(), "0.0", 0L, 1, 0, 1);
        this.f = 1;
        this.g = new ArrayList();
    }
}
