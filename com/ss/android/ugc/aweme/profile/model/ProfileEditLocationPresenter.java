package com.ss.android.ugc.aweme.profile.model;

import X.C0WV9;
import X.C1323790kRa;
import X.C1323800kRb;
import X.C1327980kYL;
import X.C19427610sp;
import X.C400140Ffl;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.downloadlib.utils.WeakHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.LocationStruct;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class ProfileEditLocationPresenter implements WeakHandler.IHandler {
    public static final Companion Companion = new Companion();
    public Context context;
    public LocationResult currentLocation;
    public List<C400140Ffl> fullLocationTree;
    public final WeakHandler loadGeckoHandler;
    public final NextLiveData<String> locateCurrentState;
    public final NextLiveData<Integer> locationRegionState;
    public int locationTreeDepth;
    public Function0<Unit> onUploadLocation;
    public List<C1327980kYL> selectedLocation;
    public long startLoadGeckoTimestamp;

    public static final class Companion {
    }

    public final NextLiveData<String> LJFF() {
        return this.locateCurrentState;
    }

    public final NextLiveData<Integer> LJI() {
        return this.locationRegionState;
    }

    public final int LJII() {
        return this.locationTreeDepth;
    }

    public final List<C1327980kYL> LJIIIIZZ() {
        return this.selectedLocation;
    }

    public final void LJIIL() {
        this.selectedLocation.clear();
    }

    public final String LIZJ() {
        String province;
        String city;
        LocationResult locationResult = this.currentLocation;
        String district = null;
        if (locationResult == null) {
            return null;
        }
        String country = locationResult.getCountry();
        LocationResult locationResult2 = this.currentLocation;
        if (locationResult2 != null) {
            province = locationResult2.getProvince();
        } else {
            province = null;
        }
        LocationResult locationResult3 = this.currentLocation;
        if (locationResult3 != null) {
            city = locationResult3.getCity();
        } else {
            city = null;
        }
        LocationResult locationResult4 = this.currentLocation;
        if (locationResult4 != null) {
            district = locationResult4.getDistrict();
        }
        return C1323800kRb.LIZ(new LocationStruct(country, province, city, district), 2);
    }

    public final void LJIIIZ() {
        this.loadGeckoHandler.sendEmptyMessageDelayed(0, 20000L);
        this.startLoadGeckoTimestamp = SystemClock.elapsedRealtime();
        C19427610sp.LIZIZ(new TypeToken<List<? extends C400140Ffl>>() { // from class: com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter$initLocationDataV2$1
        }.getType(), C400140Ffl.class, new ProfileEditLocationPresenter$initLocationDataV2$2(this), new ProfileEditLocationPresenter$initLocationDataV2$3(this));
    }

    public final void LJIILLIIL() {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-profile_edit_location_tryToLocate"), new LocationCallback() { // from class: com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter$startLocation$1
                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationError(LocationException locationException) {
                    Intrinsics.checkNotNullParameter(locationException, "locationException");
                }

                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationSuccess(LocationResult locationResult) {
                    ProfileEditLocationPresenter profileEditLocationPresenter = this.this$0;
                    profileEditLocationPresenter.currentLocation = locationResult;
                    String strLIZJ = profileEditLocationPresenter.LIZJ();
                    if (this.this$0.currentLocation != null && !TextUtils.isEmpty(strLIZJ)) {
                        this.this$0.LJFF().postValue(strLIZJ);
                    } else {
                        this.this$0.LJFF().postValue(this.this$0.context.getString(R.string.__res_0x7f117001));
                    }
                }
            });
            this.locateCurrentState.postValue(this.context.getString(R.string.__res_0x7f117002));
        }
    }

    public final boolean LJIIJJI() {
        String country;
        String str;
        String country2;
        String province;
        String city;
        String city2;
        String city3;
        String province2;
        String city4;
        LocationResult locationResult;
        LocationResult locationResult2;
        String province3;
        String province4;
        if (this.currentLocation == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("current_location_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter", "com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter", "requestLocationPermission", "()V", "0");
            C1323790kRa.LIZ(C0WV9.LIZ(this.context), TokenCert.Companion.with("bpea-profile_edit_location_requestPermissions"), new ALambdaS859S0100000_28(this, 597));
            return false;
        }
        ArrayList arrayList = new ArrayList();
        LocationResult locationResult3 = this.currentLocation;
        String district = null;
        if (locationResult3 != null) {
            country = locationResult3.getCountry();
        } else {
            country = null;
        }
        if (TextUtils.equals(country, "中国")) {
            str = "CN";
        } else {
            str = "UNKNOWN";
        }
        LocationResult locationResult4 = this.currentLocation;
        if (locationResult4 != null) {
            country2 = locationResult4.getCountry();
        } else {
            country2 = null;
        }
        arrayList.add(new C1327980kYL(str, country2, "country"));
        LocationResult locationResult5 = this.currentLocation;
        if (locationResult5 != null) {
            province = locationResult5.getProvince();
        } else {
            province = null;
        }
        if (!TextUtils.isEmpty(province)) {
            LocationResult locationResult6 = this.currentLocation;
            if (locationResult6 != null) {
                province2 = locationResult6.getProvince();
            } else {
                province2 = null;
            }
            LocationResult locationResult7 = this.currentLocation;
            if (locationResult7 != null) {
                city4 = locationResult7.getCity();
            } else {
                city4 = null;
            }
            if (!TextUtils.equals(province2, city4) && (locationResult = this.currentLocation) != null && locationResult.getProvince() != null && (locationResult2 = this.currentLocation) != null && (province3 = locationResult2.getProvince()) != null && !StringsKt__StringsJVMKt.endsWith$default(province3, "市", false, 2, null)) {
                LocationResult locationResult8 = this.currentLocation;
                if (locationResult8 != null) {
                    province4 = locationResult8.getProvince();
                } else {
                    province4 = null;
                }
                arrayList.add(new C1327980kYL("", province4, "province"));
            }
        }
        LocationResult locationResult9 = this.currentLocation;
        if (locationResult9 != null) {
            city = locationResult9.getCity();
        } else {
            city = null;
        }
        if (!TextUtils.isEmpty(city)) {
            LocationResult locationResult10 = this.currentLocation;
            if (locationResult10 != null) {
                city3 = locationResult10.getCity();
            } else {
                city3 = null;
            }
            arrayList.add(new C1327980kYL("", city3, "city"));
        }
        LocationResult locationResult11 = this.currentLocation;
        if (locationResult11 != null) {
            city2 = locationResult11.getCity();
        } else {
            city2 = null;
        }
        if (!TextUtils.isEmpty(city2)) {
            LocationResult locationResult12 = this.currentLocation;
            if (locationResult12 != null) {
                district = locationResult12.getDistrict();
            }
            arrayList.add(new C1327980kYL("", district, "district"));
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(this.context);
        if (fragmentActivityTryAsFragmentActivity != null) {
            ((SelectedLocationViewModel) ViewModelProviders.of(fragmentActivityTryAsFragmentActivity).get(SelectedLocationViewModel.class)).al1(arrayList);
        }
        this.onUploadLocation.invoke();
        return true;
    }

    public final void LJIILL(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onUploadLocation = function0;
    }

    public final void LJIILIIL(Throwable th) {
        QmiHandler.removeMessages2(this.loadGeckoHandler, 0);
        CrashlyticsWrapper.logException(th);
        this.fullLocationTree = new ArrayList();
        this.locationRegionState.postValue(-1);
        LJIIJ(th);
    }

    public final void LJIILJJIL(List<C400140Ffl> list) {
        QmiHandler.removeMessages2(this.loadGeckoHandler, 0);
        LJIIJ(null);
        this.fullLocationTree = list;
        this.locationTreeDepth = Math.max(0, LIZ(0, list));
        this.locationRegionState.postValue(0);
    }

    @Override // com.ss.android.downloadlib.utils.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 0) {
            LJIILIIL(new Throwable("load out of time"));
        }
    }

    public final void LIZIZ(boolean z) {
        List<C1327980kYL> listEmptyList;
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(this.context);
        if (fragmentActivityTryAsFragmentActivity != null) {
            SelectedLocationViewModel selectedLocationViewModel = (SelectedLocationViewModel) ViewModelProviders.of(fragmentActivityTryAsFragmentActivity).get(SelectedLocationViewModel.class);
            if (z) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = this.selectedLocation;
            }
            selectedLocationViewModel.al1(listEmptyList);
        }
        this.onUploadLocation.invoke();
    }

    public final List<C400140Ffl> LIZLLL(int i) {
        if (i != 0 && this.selectedLocation.size() != 0) {
            List<C400140Ffl> listLIZ = this.selectedLocation.get(i - 1).LIZ();
            if (listLIZ == null) {
                return new ArrayList();
            }
            return listLIZ;
        }
        return this.fullLocationTree;
    }

    public ProfileEditLocationPresenter(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.locationRegionState = new NextLiveData<>();
        this.locateCurrentState = new NextLiveData<>();
        this.onUploadLocation = AFLambdaS326S0000000_28.get$arr$(476);
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ProfileEditLocationPresenter_<init>_loadGeckoHandler");
        this.loadGeckoHandler = weakHandler;
        this.locationTreeDepth = 3;
        this.fullLocationTree = CollectionsKt__CollectionsKt.emptyList();
        this.selectedLocation = new ArrayList();
    }

    public final void LJIIJ(Throwable th) {
        int i;
        String message;
        if (th == null) {
            i = 0;
        } else if (th instanceof JsonSyntaxException) {
            i = -1;
        } else {
            i = -10;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("load_duration", SystemClock.elapsedRealtime() - this.startLoadGeckoTimestamp);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        eventMapBuilderNewBuilder.appendParam("error_msg", message);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_edit_location_dynamic_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter", "com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter", "mobLoadGeckoEvent", "(Ljava/lang/Throwable;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LJ(int r7) {
        /*
            r6 = this;
            r4 = 10
            r3 = 0
            r1 = 1
            if (r7 != 0) goto L6a
            java.util.List<X.0Ffl> r1 = r6.fullLocationTree
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r1.next()
            X.0Ffl r0 = (X.C400140Ffl) r0
            java.lang.String r0 = r0.LIZIZ()
            if (r0 != 0) goto L29
            java.lang.String r0 = ""
        L29:
            r2.add(r0)
            goto L15
        L2d:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r2.iterator()
        L36:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r2 = r4.next()
            r1 = r2
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r1.length()
            if (r0 <= 0) goto L36
            char[] r1 = r1.toCharArray()
            java.lang.String r0 = "toCharArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            char r0 = kotlin.collections.ArraysKt.first(r1)
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            char r1 = r0.charValue()
            r0 = 65
            if (r0 > r1) goto L36
            r0 = 91
            if (r1 >= r0) goto L36
            r5.add(r2)
            goto L36
        L6a:
            java.util.List<X.0kYL> r0 = r6.selectedLocation
            int r7 = r7 - r1
            java.lang.Object r0 = r0.get(r7)
            X.0kYL r0 = (X.C1327980kYL) r0
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L9a
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L86:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r1.next()
            X.0Ffl r0 = (X.C400140Ffl) r0
            java.lang.String r0 = r0.LIZIZ()
            r2.add(r0)
            goto L86
        L9a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            goto Lac
        La0:
            java.util.List r5 = kotlin.collections.CollectionsKt.filterNotNull(r2)
            if (r5 == 0) goto L9a
        La6:
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r5)
            if (r1 == 0) goto L9a
        Lac:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lb9
            java.lang.String r0 = "▲"
            r1.add(r3, r0)
        Lb9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.model.ProfileEditLocationPresenter.LJ(int):java.util.List");
    }

    public static int LIZ(int i, List list) {
        Iterator it = list.iterator();
        int iMax = i;
        while (it.hasNext()) {
            List<C1327980kYL> listLIZ = ((C400140Ffl) it.next()).LIZ();
            if (listLIZ != null) {
                Iterator<T> it2 = listLIZ.iterator();
                while (it2.hasNext()) {
                    List<C400140Ffl> listLIZ2 = ((C1327980kYL) it2.next()).LIZ();
                    if (listLIZ2 == null) {
                        listLIZ2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    iMax = Math.max(LIZ(i + 1, listLIZ2), iMax);
                }
            }
        }
        return iMax;
    }
}
