package com.ss.android.ugc.effectmanager.effect.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class FetchHotEffectResponse extends AbstractC2317351FgY<FetchHotEffectResponse> implements Serializable, Parcelable {
    public static final Parcelable.Creator<FetchHotEffectResponse> CREATOR = new Creator();
    public Data data;
    public boolean isFromCache;
    public String message;
    public int status_code;

    public static final class Creator implements Parcelable.Creator<FetchHotEffectResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FetchHotEffectResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FetchHotEffectResponse((Data) parcel.readParcelable(FetchHotEffectResponse.class.getClassLoader()), parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FetchHotEffectResponse[] newArray(int i) {
            return new FetchHotEffectResponse[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public FetchHotEffectResponse getResponseData() {
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeParcelable(this.data, i);
        out.writeString(this.message);
        out.writeInt(this.status_code);
    }

    public static class Data implements Serializable, Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new Creator();
        public final CategoryEffectModel category_effects;
        public final Extra extra;
        public List<String> url_prefix;

        public static final class Creator implements Parcelable.Creator<Data> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Data createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Data((CategoryEffectModel) parcel.readParcelable(Data.class.getClassLoader()), (Extra) parcel.readParcelable(Data.class.getClassLoader()), parcel.createStringArrayList());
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
            out.writeParcelable(this.category_effects, i);
            out.writeParcelable(this.extra, i);
            out.writeStringList(this.url_prefix);
        }

        public List<String> getUrl_prefix() {
            return this.url_prefix;
        }

        public List<Effect> getCollection() {
            return this.category_effects.getCollection();
        }

        public List<Effect> getEffects() {
            return this.category_effects.getCategory_effects();
        }

        public String getRecId() {
            Extra extra = this.extra;
            if (extra == null) {
                return null;
            }
            return extra.getRec_id();
        }

        public Data() {
            this(new CategoryEffectModel("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList()), new Extra(null), new ArrayList());
        }

        public void setRecId(String str) {
            Extra extra = this.extra;
            if (extra != null) {
                extra.setRec_id(str);
            }
        }

        public void setUrl_prefix(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.url_prefix = list;
        }

        public void setCollection(List<? extends Effect> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.category_effects.setCollection(value);
        }

        public void setEffects(List<? extends Effect> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.category_effects.setCategory_effects(value);
        }

        public Data(CategoryEffectModel category_effects, Extra extra, List<String> url_prefix) {
            Intrinsics.checkNotNullParameter(category_effects, "category_effects");
            Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
            this.category_effects = category_effects;
            this.extra = extra;
            this.url_prefix = url_prefix;
        }
    }

    public static class Extra implements Serializable, Parcelable {
        public static final Parcelable.Creator<Extra> CREATOR = new Creator();
        public String rec_id;

        public static final class Creator implements Parcelable.Creator<Extra> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Extra createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Extra(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Extra[] newArray(int i) {
                return new Extra[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.rec_id);
        }

        public String getRec_id() {
            return this.rec_id;
        }

        public Extra() {
            this(null);
        }

        public void setRec_id(String str) {
            this.rec_id = str;
        }

        public Extra(String str) {
            this.rec_id = str;
        }
    }

    public Data getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public final boolean isFromCache() {
        return this.isFromCache;
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ FetchHotEffectResponse getResponseData() {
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

    public final List<Effect> getCollection_list() {
        return getData().getCollection();
    }

    public final List<Effect> getEffect_list() {
        return getData().getEffects();
    }

    public String getRecId() {
        return getData().getRecId();
    }

    public List<String> getUrlPrefix() {
        return getData().getUrl_prefix();
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        if (getEffect_list() != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    public List<Effect> getCollection() {
        List<Effect> collection_list = getCollection_list();
        if (!collection_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(collection_list);
        }
        return new ArrayList();
    }

    public List<Effect> getEffects() {
        List<Effect> effect_list = getEffect_list();
        if (!effect_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(effect_list);
        }
        return new ArrayList();
    }

    public FetchHotEffectResponse() {
        this(new Data(new CategoryEffectModel("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList()), new Extra(null), new ArrayList()), null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        Iterator<T> it = getData().getCollection().iterator();
        while (it.hasNext()) {
            if (!((Effect) it.next()).verifySign()) {
                return false;
            }
        }
        Iterator<T> it2 = getData().getEffects().iterator();
        while (it2.hasNext()) {
            if (!((Effect) it2.next()).verifySign()) {
                return false;
            }
        }
        return true;
    }

    public final void setFromCache(boolean z) {
        this.isFromCache = z;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public void setData(Data data) {
        Intrinsics.checkNotNullParameter(data, "<set-?>");
        this.data = data;
    }

    public void setRecId(String str) {
        getData().setRecId(str);
    }

    public final void setCollection_list(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getData().setCollection(value);
    }

    public final void setEffect_list(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getData().setEffects(value);
    }

    public void setEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEffect_list(value);
    }

    public void setUrlPrefix(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getData().setUrl_prefix(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FetchHotEffectResponse(FetchHotEffectResponse origin) {
        this(origin.getData(), origin.getMessage(), origin.getStatus_code());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public FetchHotEffectResponse(Data data, String str, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.message = str;
        this.status_code = i;
    }
}
