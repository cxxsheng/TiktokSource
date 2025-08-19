package com.ss.android.ugc.aweme.school.campus2023.utils;

import X.C1080620e7N;
import X.C19511611Ff;
import Y.AConsumerS116S0100000_29;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.school.api.GetSettingResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class CampusGuideDialogHelper {
    public static final CampusGuideDialogHelper LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static final C19511611Ff LJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CampusGuideDialogHelper.class, "hasShownDialogBefore", "getHasShownDialogBefore()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CampusGuideDialogHelper();
        LIZJ = "";
        LJ = new C19511611Ff(10, "has_shown_campus_card_guide_dialog", null, true);
    }

    public static void LIZIZ() {
        Observable<BaseResponse> observableObserveOn = C1080620e7N.LIZ.reportCampusCardGuideDialogShown("school_life_windows_showed", 1, 3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(170), 108), new AConsumerS116S0100000_29((Function1) AFLambdaS353S0000000_1.get$arr$(363), 108));
    }

    public static void LIZ(Function0 onSuccess, Function0 onFailed) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Observable<GetSettingResponse> observableObserveOn = C1080620e7N.LIZ.getCampusCardGuideDialogShownStatus("school_life_windows_showed", 3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(onFailed, (Function0<Unit>) onSuccess, (Function0<Unit>) 58), 108), new AConsumerS116S0100000_29((Function1) new ALambdaS885S0100000_1(onFailed, (Function0<Unit>) 257), 108));
    }
}
