package com.ss.android.ugc.effectmanager.effect.model.net;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class FetchFavoriteListResponse extends AbstractC2317351FgY<FetchFavoriteListResponse> implements Serializable, Parcelable {
    public static final Parcelable.Creator<FetchFavoriteListResponse> CREATOR = new Creator();
    public List<? extends Data> data;
    public String message;
    public int status_code;

    public static final class Creator implements Parcelable.Creator<FetchFavoriteListResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FetchFavoriteListResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(FetchFavoriteListResponse.class.getClassLoader()));
            }
            return new FetchFavoriteListResponse(arrayList, parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FetchFavoriteListResponse[] newArray(int i) {
            return new FetchFavoriteListResponse[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public FetchFavoriteListResponse getResponseData() {
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        List<? extends Data> list = this.data;
        out.writeInt(list.size());
        Iterator<? extends Data> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        out.writeString(this.message);
        out.writeInt(this.status_code);
    }

    public static class Data implements Serializable, Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new Creator();
        public List<? extends Effect> bind_effects;
        public List<? extends Effect> collection;
        public List<? extends Effect> effects;
        public String type;
        public List<String> url_prefix;

        public static final class Creator implements Parcelable.Creator<Data> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Data createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(Data.class.getClassLoader()));
                }
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(parcel.readParcelable(Data.class.getClassLoader()));
                }
                int i5 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList3.add(parcel.readParcelable(Data.class.getClassLoader()));
                }
                return new Data(string, arrayList, arrayList2, arrayList3, parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Data[] newArray(int i) {
                return new Data[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.type);
            List<? extends Effect> list = this.effects;
            out.writeInt(list.size());
            Iterator<? extends Effect> it = list.iterator();
            while (it.hasNext()) {
                out.writeParcelable(it.next(), i);
            }
            List<? extends Effect> list2 = this.collection;
            out.writeInt(list2.size());
            Iterator<? extends Effect> it2 = list2.iterator();
            while (it2.hasNext()) {
                out.writeParcelable(it2.next(), i);
            }
            List<? extends Effect> list3 = this.bind_effects;
            out.writeInt(list3.size());
            Iterator<? extends Effect> it3 = list3.iterator();
            while (it3.hasNext()) {
                out.writeParcelable(it3.next(), i);
            }
            out.writeStringList(this.url_prefix);
        }

        public List<Effect> getBind_effects() {
            return this.bind_effects;
        }

        public List<Effect> getCollection() {
            return this.collection;
        }

        public List<Effect> getEffects() {
            return this.effects;
        }

        public String getType() {
            return this.type;
        }

        public List<String> getUrl_prefix() {
            return this.url_prefix;
        }

        public Data() {
            this("", new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        }

        public void setBind_effects(List<? extends Effect> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.bind_effects = list;
        }

        public void setCollection(List<? extends Effect> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.collection = list;
        }

        public void setEffects(List<? extends Effect> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.effects = list;
        }

        public void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public void setUrl_prefix(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.url_prefix = list;
        }

        public Data(String type, List<? extends Effect> effects, List<? extends Effect> collection, List<? extends Effect> bind_effects, List<String> url_prefix) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(effects, "effects");
            Intrinsics.checkNotNullParameter(collection, "collection");
            Intrinsics.checkNotNullParameter(bind_effects, "bind_effects");
            Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
            this.type = type;
            this.effects = effects;
            this.collection = collection;
            this.bind_effects = bind_effects;
            this.url_prefix = url_prefix;
        }
    }

    public List<Data> getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ FetchFavoriteListResponse getResponseData() {
        getResponseData();
        return this;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return getMessage();
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return getStatus_code();
    }

    public FetchFavoriteListResponse() {
        this(new ArrayList(), null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        return !getData().isEmpty();
    }

    public final List<Effect> getCollection_effects() {
        return getData().get(0).getCollection();
    }

    public final List<Effect> getEffect_list() {
        return getData().get(0).getEffects();
    }

    public String getType() {
        if (getData().isEmpty()) {
            return "";
        }
        return getData().get(0).getType();
    }

    public List<String> getUrlPrefix() {
        if (getData().isEmpty()) {
            return new ArrayList();
        }
        return getData().get(0).getUrl_prefix();
    }

    public List<Effect> getBindEffects() {
        if (getData().isEmpty()) {
            return new ArrayList();
        }
        List<Effect> bind_effects = getData().get(0).getBind_effects();
        if (!bind_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(bind_effects);
        }
        return new ArrayList();
    }

    public List<Effect> getCollectEffects() {
        if (getData().isEmpty()) {
            return new ArrayList();
        }
        List<Effect> collection = getData().get(0).getCollection();
        if (!collection.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(collection);
        }
        return new ArrayList();
    }

    public List<Effect> getEffects() {
        if (getData().isEmpty()) {
            return new ArrayList();
        }
        List<Effect> effects = getData().get(0).getEffects();
        if (!effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(effects);
        }
        return new ArrayList();
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        for (Data data : getData()) {
            Iterator<T> it = data.getBind_effects().iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
            Iterator<T> it2 = data.getEffects().iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
            Iterator<T> it3 = data.getCollection().iterator();
            while (it3.hasNext()) {
                if (!((Effect) it3.next()).verifySign()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public void setData(List<? extends Data> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public void setEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (getData().isEmpty()) {
            return;
        }
        getData().get(0).setEffects(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FetchFavoriteListResponse(FetchFavoriteListResponse origin) {
        this(origin.getData(), origin.getMessage(), origin.getStatus_code());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public final void setCollection_effects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (getData().isEmpty()) {
            setData(CollectionsKt__CollectionsKt.arrayListOf(new Data("", new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList())));
        }
        getData().get(0).setCollection(value);
    }

    public final void setEffect_list(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (getData().isEmpty()) {
            setData(CollectionsKt__CollectionsKt.arrayListOf(new Data("", new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList())));
        }
        getData().get(0).setEffects(value);
    }

    public FetchFavoriteListResponse(List<? extends Data> data, String str, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.message = str;
        this.status_code = i;
    }
}
