package com.ss.android.ugc.aweme.filter.repository.internal.filterbox;

import X.AbstractC413570G3k;
import X.C0GDR;
import X.C1345060kzt;
import X.C1368820lcD;
import X.C1370010le8;
import X.C1370060leD;
import X.InterfaceC414080G5j;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import com.google.common.base.Supplier;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.SingleSubject;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EffectPlatformFilterBoxDataSource extends AbstractC413570G3k<C1368820lcD> implements InterfaceC414080G5j {
    public final Lazy<FilterBoxApi> LIZ;
    public final C1370010le8 LIZIZ;
    public final Supplier<C0GDR> LIZJ;

    public final void LJII() {
        C0GDR c0gdr = this.LIZJ.get();
        String str = this.LIZIZ.LJ.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        c0gdr.LJJJIL(C1370060leD.LIZ, str, false, false);
    }

    @Override // X.C0G4Y
    public final Observable<C1368820lcD> LJFF() {
        FilterBoxApi value = this.LIZ.getValue();
        String str = this.LIZIZ.LJII.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String str2 = this.LIZIZ.LJFF.get();
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        String str3 = this.LIZIZ.LIZLLL.get();
        Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
        String str4 = this.LIZIZ.LIZJ.get();
        Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
        String str5 = this.LIZIZ.LJ.get();
        Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
        Observable<C1368820lcD> observable = value.listFilterBox(str, str2, str3, str4, str5).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 342), 11)).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }

    @Override // X.InterfaceC414080G5j
    public final Single<Object> LIZIZ(Set<Integer> filterIdSet) throws Throwable {
        Intrinsics.checkNotNullParameter(filterIdSet, "filterIdSet");
        if (filterIdSet.isEmpty()) {
            Single<Object> singleFromObservable = Single.fromObservable(Observable.empty());
            Intrinsics.checkNotNull(singleFromObservable);
            return singleFromObservable;
        }
        SingleSubject singleSubject = new SingleSubject();
        this.LIZ.getValue().updateFilterBox(LJI(filterIdSet, UpdateFilterType.INSERT)).doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 340), 59)).map(new AFunctionS462S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(85), 11)).subscribeOn(Schedulers.io()).subscribe(singleSubject);
        Single<T> singleHide = singleSubject.hide();
        Intrinsics.checkNotNull(singleHide);
        return singleHide;
    }

    @Override // X.InterfaceC414080G5j
    public final Single<Object> LJ(Set<Integer> filterIdSet) throws Throwable {
        Intrinsics.checkNotNullParameter(filterIdSet, "filterIdSet");
        if (filterIdSet.isEmpty()) {
            Single<Object> singleFromObservable = Single.fromObservable(Observable.empty());
            Intrinsics.checkNotNull(singleFromObservable);
            return singleFromObservable;
        }
        SingleSubject singleSubject = new SingleSubject();
        this.LIZ.getValue().updateFilterBox(LJI(filterIdSet, UpdateFilterType.REMOVE)).doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 341), 59)).map(new AFunctionS462S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(86), 11)).subscribeOn(Schedulers.io()).subscribe(singleSubject);
        Single<T> singleHide = singleSubject.hide();
        Intrinsics.checkNotNull(singleHide);
        return singleHide;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kzt] */
    public final C1345060kzt LJI(Set<Integer> set, UpdateFilterType updateFilterType) {
        final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        final int value = updateFilterType.getValue();
        String str = this.LIZIZ.LIZ.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        final String str2 = str;
        String str3 = this.LIZIZ.LJ.get();
        Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
        final String str4 = str3;
        String str5 = this.LIZIZ.LJFF.get();
        Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
        final String str6 = str5;
        String str7 = this.LIZIZ.LJI.get();
        Intrinsics.checkNotNullExpressionValue(str7, "get(...)");
        final String str8 = str7;
        String str9 = this.LIZIZ.LIZJ.get();
        Intrinsics.checkNotNullExpressionValue(str9, "get(...)");
        final String str10 = str9;
        String str11 = this.LIZIZ.LJII.get();
        Intrinsics.checkNotNullExpressionValue(str11, "get(...)");
        final String str12 = str11;
        String str13 = this.LIZIZ.LIZLLL.get();
        Intrinsics.checkNotNullExpressionValue(str13, "get(...)");
        final String str14 = str13;
        return new Object(strJoinToString$default, value, str2, str4, str6, str8, str10, str12, str14) { // from class: X.0kzt

            @SerializedName("effect_ids")
            public final String LIZ;

            @SerializedName("type")
            public final int LIZIZ;

            @SerializedName("device_id")
            public final String LIZJ;

            @SerializedName("panel")
            public final String LIZLLL;

            @SerializedName("sdk_version")
            public final String LJ;

            @SerializedName("channel")
            public final String LJFF;

            @SerializedName("region")
            public final String LJI;

            @SerializedName("access_key")
            public final String LJII;

            @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
            public final String LJIIIIZZ;

            {
                Intrinsics.checkNotNullParameter(strJoinToString$default, "effectIds");
                Intrinsics.checkNotNullParameter(str2, "deviceId");
                Intrinsics.checkNotNullParameter(str4, "panel");
                Intrinsics.checkNotNullParameter(str6, "sdkVersion");
                Intrinsics.checkNotNullParameter(str8, "channel");
                Intrinsics.checkNotNullParameter(str10, "region");
                Intrinsics.checkNotNullParameter(str12, "accessKey");
                Intrinsics.checkNotNullParameter(str14, "appVersion");
                this.LIZ = strJoinToString$default;
                this.LIZIZ = value;
                this.LIZJ = str2;
                this.LIZLLL = str4;
                this.LJ = str6;
                this.LJFF = str8;
                this.LJI = str10;
                this.LJII = str12;
                this.LJIIIIZZ = str14;
            }
        };
    }

    public EffectPlatformFilterBoxDataSource(Lazy filterBoxApi, C1370010le8 effectParams, Supplier effectPlatform) {
        Intrinsics.checkNotNullParameter(filterBoxApi, "filterBoxApi");
        Intrinsics.checkNotNullParameter(effectParams, "effectParams");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = filterBoxApi;
        this.LIZIZ = effectParams;
        this.LIZJ = effectPlatform;
    }
}
