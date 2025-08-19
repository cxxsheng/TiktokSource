package com.ss.android.ugc.aweme.im.sdk.chat.location.poi;

import X.AnonymousClass1622;
import X.C0G0D;
import X.C162U;
import X.C162V;
import X.C162X;
import X.InterfaceC207513162a;
import Y.AComparatorS78S0000000_25;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMPoiStruct;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes38.dex */
public final class PoiViewModel extends ViewModel {
    public static final /* synthetic */ int u = 0;
    public final boolean a;
    public AnonymousClass1622 b;
    public int e;
    public double h;
    public double i;
    public Boolean j;
    public IMPoiStruct[] k;
    public int n;
    public boolean o;
    public PoiItem p;
    public C162U q;
    public C162V s;
    public final MutableLiveData<List<PoiItem>> c = new MutableLiveData<>();
    public final MutableLiveData<Integer> d = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public String g = "";
    public String l = "default";

    /* renamed from: m, reason: collision with root package name */
    public int f10654m = -1;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 334));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10655t = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 333));

    public final PoiItem bl1() {
        PoiItem poiItem = new PoiItem();
        poiItem.c = this.h;
        poiItem.d = this.i;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        poiItem.b = appContextManager.getApplicationContext().getString(R.string.__res_0x7f114401);
        poiItem.k = appContextManager.getApplicationContext().getString(R.string.__res_0x7f114400, Double.valueOf(poiItem.d), Double.valueOf(poiItem.c));
        return poiItem;
    }

    public final PoiItem cl1() {
        int iIntValue;
        Integer value = this.d.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = this.e;
        }
        List<PoiItem> value2 = this.c.getValue();
        if (value2 == null || iIntValue < 0 || iIntValue >= value2.size()) {
            return null;
        }
        return value2.get(iIntValue);
    }

    public final void reset() {
        List<PoiItem> value = this.c.getValue();
        if (value != null) {
            value.clear();
        }
        Integer value2 = this.d.getValue();
        int i = this.e;
        if (value2 == null || value2.intValue() != i) {
            this.d.setValue(Integer.valueOf(this.e));
        }
    }

    public PoiViewModel(boolean z) {
        this.a = z;
    }

    public final void fl1(final AnonymousClass1622 anonymousClass1622) {
        if (anonymousClass1622.LIZLLL == 0) {
            this.f.setValue(1);
        } else {
            this.f.setValue(2);
        }
        PlatformAbility.LIZIZ.getMap().LIZIZ("bpea-im_locate_search_poi_get_location", new InterfaceC207513162a() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel$trySendRequest$1
            @Override // X.InterfaceC207513162a
            public final void LIZ(C162X c162x) {
                PoiViewModel poiViewModel = this.LIZ;
                AnonymousClass1622 anonymousClass16222 = anonymousClass1622;
                ALambdaS316S0300000_42 aLambdaS316S0300000_42 = new ALambdaS316S0300000_42(poiViewModel, anonymousClass16222, c162x, 8);
                ALambdaS316S0300000_42 aLambdaS316S0300000_422 = new ALambdaS316S0300000_42(this.LIZ, anonymousClass1622, c162x, 9);
                poiViewModel.getClass();
                PoiViewModel.Zk1(anonymousClass16222, aLambdaS316S0300000_42, aLambdaS316S0300000_422);
            }
        });
    }

    public final Pair<Integer, IMPoiStruct> Yk1(PoiItem poi) {
        IMPoiStruct[] iMPoiStructArr;
        IntRange indices;
        String poiId;
        Intrinsics.checkNotNullParameter(poi, "poi");
        IMPoiStruct[] iMPoiStructArr2 = this.k;
        IMPoiStruct iMPoiStruct = null;
        if (iMPoiStructArr2 != null) {
            iMPoiStructArr = (IMPoiStruct[]) ArraysKt___ArraysKt.sortedArrayWith(iMPoiStructArr2, new AComparatorS78S0000000_25(63));
        } else {
            iMPoiStructArr = null;
        }
        int i = -1;
        if (iMPoiStructArr != null && (indices = ArraysKt___ArraysKt.getIndices(iMPoiStructArr)) != null) {
            Iterator<Integer> it = indices.iterator();
            IMPoiStruct iMPoiStruct2 = null;
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                IMPoiStruct iMPoiStruct3 = iMPoiStructArr[iNextInt];
                if (iMPoiStruct3 != null) {
                    poiId = iMPoiStruct3.getPoiId();
                } else {
                    poiId = null;
                }
                if (Intrinsics.areEqual(poiId, poi.a)) {
                    i = iNextInt;
                    iMPoiStruct2 = iMPoiStruct3;
                }
            }
            iMPoiStruct = iMPoiStruct2;
        }
        return TuplesKt.to(Integer.valueOf(i), iMPoiStruct);
    }

    public final List<PoiItem> al1(List<? extends PoiStruct> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (PoiStruct poiStruct : list) {
                PoiItem poiItem = new PoiItem();
                poiItem.b = poiStruct.poiName;
                poiItem.f8143m = poiStruct.distance;
                poiItem.k = poiStruct.getAddressStr();
                poiItem.a = poiStruct.poiId;
                if (this.a) {
                    poiItem.c = C0G0D.LJ(poiStruct.poiLatitudeGcj02);
                    poiItem.d = C0G0D.LJ(poiStruct.poiLongitudeGcj02);
                } else {
                    poiItem.c = C0G0D.LJ(poiStruct.poiLatitude);
                    poiItem.d = C0G0D.LJ(poiStruct.poiLongitude);
                }
                arrayList.add(poiItem);
            }
        }
        return arrayList;
    }

    public final void gl1(List<PoiItem> list) {
        PoiItem poiItem;
        if (Intrinsics.areEqual(this.g, "")) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        PoiItem poiItem2 = this.p;
        if (poiItem2 != null) {
            List<PoiItem> value = this.c.getValue();
            String str = null;
            if (value != null) {
                poiItem = (PoiItem) CollectionsKt___CollectionsKt.firstOrNull((List) value);
                if (poiItem != null) {
                    str = poiItem.a;
                }
            } else {
                poiItem = null;
            }
            if (!Intrinsics.areEqual(str, poiItem2.a)) {
                arrayList.add(0, poiItem2);
                IMLog.LIZIZ("im_share_location", "force insert to first item");
            } else if (poiItem != null) {
                arrayList.add(0, poiItem);
            }
            ArrayList arrayList2 = new ArrayList();
            for (PoiItem poiItem3 : list) {
                if (!Intrinsics.areEqual(poiItem3.a, poiItem2.a)) {
                    arrayList2.add(poiItem3);
                }
            }
            arrayList.addAll(arrayList2);
        } else {
            arrayList.addAll(list);
        }
        this.c.setValue(arrayList);
    }

    public static void Zk1(AnonymousClass1622 anonymousClass1622, Function0 function0, Function0 function02) {
        String str = anonymousClass1622.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "getKeywords(...)");
        if (str.length() > 0) {
            function0.invoke();
        } else {
            function02.invoke();
        }
    }

    public final void dl1(String str, double d, double d2, PoiItem poiItem) {
        double dDoubleValue = new BigDecimal(d2).setScale(6, 4).doubleValue();
        double dDoubleValue2 = new BigDecimal(d).setScale(6, 4).doubleValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(dDoubleValue);
        sb.append('_');
        sb.append(dDoubleValue2);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(strRelease, this.g)) {
            return;
        }
        reset();
        this.g = strRelease;
        this.p = poiItem;
        AnonymousClass1622 anonymousClass1622 = new AnonymousClass1622();
        if (str != null && str.length() != 0) {
            this.o = false;
        } else {
            this.h = d;
            this.i = d2;
            this.o = true;
        }
        anonymousClass1622.LIZ = dDoubleValue;
        anonymousClass1622.LIZIZ = dDoubleValue2;
        if (str == null) {
            str = "";
        }
        anonymousClass1622.LIZJ = str;
        anonymousClass1622.LIZLLL = 0L;
        this.b = anonymousClass1622;
        Zk1(anonymousClass1622, new ALambdaS873S0100000_42(this, 337), new ALambdaS873S0100000_42(this, 338));
        fl1(anonymousClass1622);
    }
}
