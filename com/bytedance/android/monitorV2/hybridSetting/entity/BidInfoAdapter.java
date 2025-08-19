package com.bytedance.android.monitorV2.hybridSetting.entity;

import X.C2338161GXr;
import X.C2338481GYx;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfoAdapter;
import com.bytedance.android.monitorV2.hybridSetting.entity.parcel.AbstractParcelableAdapter;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BidInfoAdapter extends AbstractParcelableAdapter {
    public static final Parcelable.Creator<BidInfoAdapter> CREATOR = new Parcelable.Creator<BidInfoAdapter>() { // from class: X.1GYJ
        @Override // android.os.Parcelable.Creator
        public final BidInfoAdapter[] newArray(int i) {
            return new BidInfoAdapter[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BidInfoAdapter createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new BidInfoAdapter(source);
        }
    };
    public final long a;
    public final BidConfigAdapter[] b;
    public final List<? extends C2338481GYx> c;

    public BidInfoAdapter() {
    }

    /* loaded from: classes19.dex */
    public static final class BidConfigAdapter extends AbstractParcelableAdapter {
        public static final Parcelable.Creator<BidConfigAdapter> CREATOR = new Parcelable.Creator<BidConfigAdapter>() { // from class: X.0ef3
            @Override // android.os.Parcelable.Creator
            public final BidInfoAdapter.BidConfigAdapter[] newArray(int i) {
                return new BidInfoAdapter.BidConfigAdapter[i];
            }

            @Override // android.os.Parcelable.Creator
            public final BidInfoAdapter.BidConfigAdapter createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new BidInfoAdapter.BidConfigAdapter(source);
            }
        };
        public final String a;
        public final long b;
        public final Map<String, Integer> c;

        public BidConfigAdapter() {
            String DEFAULT = BidInfo.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            this.a = DEFAULT;
        }

        public BidConfigAdapter(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            this();
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            this.a = string;
            this.b = parcel.readLong();
            int i = parcel.readInt();
            if (i == 0) {
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap();
                for (int i2 = 0; i2 < i; i2++) {
                    String string2 = parcel.readString();
                    Intrinsics.checkNotNull(string2);
                    Pair pair = new Pair(string2, Integer.valueOf(parcel.readInt()));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
            }
            this.c = linkedHashMap;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            int size;
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.a);
            dest.writeLong(this.b);
            Map<String, Integer> map = this.c;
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
                    dest.writeInt(((Number) entry.getValue()).intValue());
                }
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BidConfigAdapter(String bid, long j, Map<String, Integer> map) {
            this();
            Intrinsics.checkNotNullParameter(bid, "bid");
            this.a = bid;
            this.b = j;
            this.c = map;
        }
    }

    public final BidInfo LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BidConfigAdapter[] bidConfigAdapterArr = this.b;
        if (bidConfigAdapterArr != null) {
            for (BidConfigAdapter bidConfigAdapter : bidConfigAdapterArr) {
                long j = this.a;
                bidConfigAdapter.getClass();
                BidInfo.BidConfig bidConfig = new BidInfo.BidConfig();
                bidConfig.bid = bidConfigAdapter.a;
                bidConfig.settingId = j;
                long j2 = bidConfigAdapter.b;
                bidConfig.hitSample = j2;
                bidConfig.eventNameSample = bidConfigAdapter.c;
                ConvertUtil.convertSample(bidConfig, j2, 46);
                String str = bidConfig.bid;
                Intrinsics.checkNotNullExpressionValue(str, "bidConfig.bid");
                linkedHashMap.put(str, bidConfig);
            }
        }
        BidInfo bidInfo = new BidInfo();
        bidInfo.bidInfoMap = linkedHashMap;
        List list = this.c;
        if (list != null) {
            bidInfo.regexList = list;
        }
        return bidInfo;
    }

    public BidInfoAdapter(Parcel parcel) {
        BidConfigAdapter[] bidConfigAdapterArr;
        this();
        this.a = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = null;
        if (i == 0) {
            bidConfigAdapterArr = null;
        } else {
            bidConfigAdapterArr = new BidConfigAdapter[i];
            for (int i2 = 0; i2 < i; i2++) {
                BidConfigAdapter bidConfigAdapterCreateFromParcel = BidConfigAdapter.CREATOR.createFromParcel(parcel);
                Intrinsics.checkNotNullExpressionValue(bidConfigAdapterCreateFromParcel, "CREATOR.createFromParcel(src)");
                bidConfigAdapterArr[i2] = bidConfigAdapterCreateFromParcel;
            }
        }
        this.b = bidConfigAdapterArr;
        int i3 = parcel.readInt();
        if (i3 != 0) {
            arrayList = new ArrayList();
            for (int i4 = 0; i4 < i3; i4++) {
                String string = parcel.readString();
                Intrinsics.checkNotNull(string);
                String string2 = parcel.readString();
                Intrinsics.checkNotNull(string2);
                arrayList.add(new C2338161GXr(string, string2));
            }
        }
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int length;
        String string;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        BidConfigAdapter[] bidConfigAdapterArr = this.b;
        int size = 0;
        if (bidConfigAdapterArr != null) {
            length = bidConfigAdapterArr.length;
        } else {
            length = 0;
        }
        dest.writeInt(length);
        if (length > 0) {
            Intrinsics.checkNotNull(bidConfigAdapterArr);
            for (BidConfigAdapter bidConfigAdapter : bidConfigAdapterArr) {
                bidConfigAdapter.writeToParcel(dest, i);
            }
        }
        List<? extends C2338481GYx> list = this.c;
        if (list != null) {
            size = list.size();
        }
        dest.writeInt(size);
        if (size > 0) {
            Intrinsics.checkNotNull(list);
            for (C2338481GYx c2338481GYx : list) {
                dest.writeString(c2338481GYx.a);
                if (c2338481GYx instanceof C2338161GXr) {
                    string = ((C2338161GXr) c2338481GYx).e;
                } else {
                    string = c2338481GYx.LIZJ().toString();
                }
                dest.writeString(string);
            }
        }
    }

    public BidInfoAdapter(long j, BidConfigAdapter[] bidConfigAdapterArr, List<? extends C2338481GYx> list) {
        this();
        this.a = j;
        this.b = bidConfigAdapterArr;
        this.c = list;
    }
}
