package com.ss.android.ugc.aweme.poi.ugc.component.feed_photos;

import X.C1071570dsm;
import X.C1071820dtB;
import Y.AFunctionS457S0100000_24;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosExtrasExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateApi;
import com.ss.ugc.aweme.SpecialImageStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.AsyncSubject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PoiRatePhotosExtrasExtension implements IFlowPhotosExtrasExtension {
    public static volatile PoiRatePhotosExtrasExtension LIZ;

    public static PoiRatePhotosExtrasExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (PoiRatePhotosExtrasExtension.class) {
                if (LIZ == null) {
                    LIZ = new PoiRatePhotosExtrasExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosExtrasExtension
    public final List<QUIModule> LIZ(C1071570dsm cardConfig) {
        boolean z;
        PoiStruct poiStruct;
        String str;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateStruct poiAwemeTagRateStruct;
        String str2;
        PoiBizStruct poiBizStruct2;
        PoiAwemeTagRateStruct poiAwemeTagRateStruct2;
        PoiTagRateGradeStruct poiTagRateGradeStruct;
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        Aweme aweme = cardConfig.LIZ.LIZIZ;
        SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
        if (specialImageStruct != null && specialImageStruct.imageType == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (poiStruct = aweme.getPoiStruct()) == null || (str = poiStruct.poiId) == null || (poiBizStruct = cardConfig.LIZ.LIZIZ.getPoiBizStruct()) == null || (poiAwemeTagRateStruct = poiBizStruct.getPoiAwemeTagRateStruct()) == null || (str2 = poiAwemeTagRateStruct.rateId) == null || (poiBizStruct2 = cardConfig.LIZ.LIZIZ.getPoiBizStruct()) == null || (poiAwemeTagRateStruct2 = poiBizStruct2.getPoiAwemeTagRateStruct()) == null || (poiTagRateGradeStruct = poiAwemeTagRateStruct2.rateGrade) == null) {
            return null;
        }
        int i = poiTagRateGradeStruct.type;
        AsyncSubject asyncSubject = new AsyncSubject();
        PoiRateApi.LIZ.getClass();
        C1071820dtB.LIZ().requestRate(str2, str, i, SimpleLocationHelper.Companion.isLocationEnabled()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new AFunctionS457S0100000_24(AFLambdaS381S0000000_23.get$arr$(251), 3)).subscribe(asyncSubject);
        Observable observableObserveOn = asyncSubject.hide().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new PoiRateScorePhotosExtrasTagsModule(observableObserveOn), new PoiRateScorePhotosExtrasRelatedInfoModule(observableObserveOn)});
    }
}
