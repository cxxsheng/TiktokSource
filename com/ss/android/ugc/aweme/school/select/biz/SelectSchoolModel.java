package com.ss.android.ugc.aweme.school.select.biz;

import X.C1016000cR9;
import X.C1080620e7N;
import X.C10W6;
import X.C16ND;
import X.C16NF;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolApi;
import com.ss.android.ugc.aweme.school.model.SchoolItemList;
import com.ss.android.ugc.aweme.school.report.ReportableObserver;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS74S1000000_23;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;

/* loaded from: classes38.dex */
public final class SelectSchoolModel {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public int LIZIZ = 1;
    public boolean LIZJ;
    public long LIZLLL;
    public Pair<Double, Double> LJ;
    public C16ND LJFF;
    public final Set<String> LJI;
    public final Keva LJII;
    public final String LJIIIIZZ;

    public SelectSchoolModel() {
        String uid;
        Double dValueOf = Double.valueOf(0.0d);
        this.LJ = new Pair<>(dValueOf, dValueOf);
        this.LJI = new LinkedHashSet();
        EventBusWrapper.register(this);
        this.LJII = Keva.getRepo("young_select_school");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select_history_");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null) {
            uid = userLIZJ.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        this.LJIIIIZZ = StringBuilderCache.release(sb);
    }

    @Subscribe
    public final void onSelectSchool(C16NF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str == null) {
            return;
        }
        String string = this.LJII.getString(this.LJIIIIZZ, "");
        Intrinsics.checkNotNull(string);
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        String str2 = event.LIZ;
        if (TextUtils.isEmpty(string)) {
            this.LJII.storeString(this.LJIIIIZZ, str2);
            return;
        }
        int i = 0;
        if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) str, false, 2, (Object) null)) {
            if (listSplit$default.size() < 3) {
                Keva keva = this.LJII;
                String str3 = this.LJIIIIZZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(str2);
                keva.storeString(str3, StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : listSplit$default) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str4 = (String) obj;
                if (i > 0) {
                    sb2.append(str4);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i = i2;
            }
            sb2.append(str2);
            this.LJII.storeString(this.LJIIIIZZ, sb2.toString());
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        for (String str5 : listSplit$default) {
            if (!StringsKt__StringsKt.contains$default((CharSequence) str5, (CharSequence) str, false, 2, (Object) null)) {
                sb3.append(str5);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb3.append(str2);
        this.LJII.storeString(this.LJIIIIZZ, sb3.toString());
    }

    public final void LIZIZ(String str) {
        Observable<SchoolItemList> observableObserveOn;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        String string = "";
        if (TextUtils.isEmpty(str)) {
            String string2 = this.LJII.getString(this.LJIIIIZZ, "");
            String schoolId = C10W6.LIZJ().getSchoolId();
            if ((string2 != null && string2.length() != 0) || (schoolId != null && schoolId.length() != 0)) {
                Intrinsics.checkNotNull(string2);
                List<String> listReversed = CollectionsKt___CollectionsKt.reversed(StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                JSONArray jSONArray = new JSONArray();
                if (StringUtilsKt.isNonNullOrEmpty(schoolId)) {
                    jSONArray.put(schoolId);
                }
                for (String str2 : listReversed) {
                    if (!TextUtils.equals(str2, schoolId) && !TextUtils.isEmpty(str2)) {
                        jSONArray.put(str2);
                    }
                }
                string = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            boolean zIsLocationServiceEnabled = SimpleLocationHelper.Companion.isLocationServiceEnabled();
            String latitude = String.valueOf(this.LJ.getFirst().doubleValue());
            String longitude = String.valueOf(this.LJ.getSecond().doubleValue());
            SchoolApi schoolApi = C1080620e7N.LIZ;
            Intrinsics.checkNotNullParameter(latitude, "latitude");
            Intrinsics.checkNotNullParameter(longitude, "longitude");
            observableObserveOn = C1080620e7N.LIZ.getSchoolList(0L, zIsLocationServiceEnabled, latitude, longitude, 1, 1, string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        } else {
            SchoolApi schoolApi2 = C1080620e7N.LIZ;
            if (str != null) {
                string = str;
            }
            observableObserveOn = C1080620e7N.LIZ.searchSchool(string, this.LIZLLL, 30, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        }
        final ALambdaS167S1100000_42 aLambdaS167S1100000_42 = new ALambdaS167S1100000_42(this, str, 20);
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 475);
        final ALambdaS74S1000000_23 aLambdaS74S1000000_23 = new ALambdaS74S1000000_23(str, 7);
        observableObserveOn.subscribe(new ReportableObserver<SchoolItemList>(aLambdaS167S1100000_42, aLambdaS926S0100000_42, aLambdaS74S1000000_23) { // from class: X.16NC
            @Override // com.ss.android.ugc.aweme.school.report.ReportableObserver, io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.d = SystemClock.elapsedRealtime();
                this.h.LIZ.add(d);
            }
        });
    }

    public final List LIZ(boolean z, List list, List list2, boolean z2) {
        boolean z3;
        if (!z2 && z) {
            z3 = false;
        } else {
            z3 = true;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            this.LJI.clear();
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1016000cR9 c1016000cR9 = (C1016000cR9) it.next();
                String strLIZIZ = c1016000cR9.LIZIZ();
                if (strLIZIZ != null) {
                    this.LJI.add(strLIZIZ);
                    arrayList.add(c1016000cR9);
                }
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C1016000cR9 c1016000cR92 = (C1016000cR9) it2.next();
                String strLIZIZ2 = c1016000cR92.LIZIZ();
                if (strLIZIZ2 != null && !this.LJI.contains(strLIZIZ2)) {
                    if (!z3) {
                        arrayList.add(new C1016000cR9("nearby_school_holder", null, null, 0.0d, 1));
                        z3 = true;
                    }
                    arrayList.add(c1016000cR92);
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }
}
