package com.bytedance.android.monitorV2.hybridSetting.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.parcel.AbstractParcelableAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CheckFilter extends AbstractParcelableAdapter {
    public static final Parcelable.Creator<CheckFilter> CREATOR = new Parcelable.Creator<CheckFilter>() { // from class: X.0eer
        @Override // android.os.Parcelable.Creator
        public final CheckFilter[] newArray(int i) {
            return new CheckFilter[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CheckFilter createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new CheckFilter(source);
        }
    };
    public final Map<String, ? extends List<String>> a;
    public final List<String> b;
    public final String c;

    public CheckFilter() {
        this(0);
    }

    public /* synthetic */ CheckFilter(int i) {
        this(new HashMap(), new ArrayList(), "");
    }

    public CheckFilter(Parcel parcel) {
        HashMap linkedHashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i = parcel.readInt();
        if (i == 0) {
            linkedHashMap = new HashMap();
        } else {
            linkedHashMap = new LinkedHashMap();
            for (int i2 = 0; i2 < i; i2++) {
                String string = parcel.readString();
                Intrinsics.checkNotNull(string);
                int i3 = parcel.readInt();
                if (i3 == 0) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList();
                    for (int i4 = 0; i4 < i3; i4++) {
                        String string2 = parcel.readString();
                        Intrinsics.checkNotNull(string2);
                        arrayList.add(string2);
                    }
                }
                Pair pair = new Pair(string, arrayList);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        }
        this.a = linkedHashMap;
        int i5 = parcel.readInt();
        if (i5 == 0) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = new ArrayList();
            for (int i6 = 0; i6 < i5; i6++) {
                String string3 = parcel.readString();
                Intrinsics.checkNotNull(string3);
                arrayList2.add(string3);
            }
        }
        this.b = arrayList2;
        String string4 = parcel.readString();
        Intrinsics.checkNotNull(string4);
        this.c = string4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Map<String, ? extends List<String>> map = this.a;
        int size3 = 0;
        if (map != null) {
            size = map.size();
        } else {
            size = 0;
        }
        dest.writeInt(size);
        if (size > 0) {
            Intrinsics.checkNotNull(map);
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                dest.writeString((String) entry.getKey());
                List list = (List) entry.getValue();
                if (list != null) {
                    size2 = list.size();
                } else {
                    size2 = 0;
                }
                dest.writeInt(size2);
                if (size2 > 0) {
                    Intrinsics.checkNotNull(list);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        dest.writeString((String) it2.next());
                    }
                }
            }
        }
        List<String> list2 = this.b;
        if (list2 != null) {
            size3 = list2.size();
        }
        dest.writeInt(size3);
        if (size3 > 0) {
            Intrinsics.checkNotNull(list2);
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                dest.writeString((String) it3.next());
            }
        }
        dest.writeString(this.c);
    }

    public CheckFilter(Map<String, ? extends List<String>> filter, List<String> category, String id) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(id, "id");
        this.a = filter;
        this.b = category;
        this.c = id;
    }
}
