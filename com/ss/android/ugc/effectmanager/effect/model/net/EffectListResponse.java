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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class EffectListResponse extends AbstractC2317351FgY<List<? extends Effect>> implements Serializable, Parcelable {
    public static final Parcelable.Creator<EffectListResponse> CREATOR = new Creator();
    public List<? extends Effect> bind_effects;
    public List<? extends Effect> collection;
    public List<? extends Effect> data;
    public String message;
    public int status_code;
    public List<String> url_prefix;

    public static final class Creator implements Parcelable.Creator<EffectListResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectListResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(EffectListResponse.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(EffectListResponse.class.getClassLoader()));
            }
            int i5 = parcel.readInt();
            String string = parcel.readString();
            int i6 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i6);
            for (int i7 = 0; i7 != i6; i7++) {
                arrayList3.add(parcel.readParcelable(EffectListResponse.class.getClassLoader()));
            }
            return new EffectListResponse(arrayListCreateStringArrayList, arrayList, arrayList2, i5, string, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectListResponse[] newArray(int i) {
            return new EffectListResponse[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeStringList(this.url_prefix);
        List<? extends Effect> list = this.bind_effects;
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
        out.writeInt(this.status_code);
        out.writeString(this.message);
        List<? extends Effect> list3 = this.data;
        out.writeInt(list3.size());
        Iterator<? extends Effect> it3 = list3.iterator();
        while (it3.hasNext()) {
            out.writeParcelable(it3.next(), i);
        }
    }

    public List<Effect> getBind_effects() {
        return this.bind_effects;
    }

    public final List<Effect> getCollection_list() {
        return this.collection;
    }

    public final List<Effect> getEffect_list() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    @Override // X.AbstractC2317351FgY
    public List<? extends Effect> getResponseData() {
        return getEffect_list();
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return getMessage();
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return getStatus_code();
    }

    public List<String> getUrlPrefix() {
        return getUrl_prefix();
    }

    public List<Effect> getBindEffects() {
        List<Effect> bind_effects = getBind_effects();
        if (!bind_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(bind_effects);
        }
        return new ArrayList();
    }

    public List<Effect> getCollection() {
        List<Effect> collection_list = getCollection_list();
        if (!collection_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(collection_list);
        }
        return new ArrayList();
    }

    public List<Effect> getData() {
        List<Effect> effect_list = getEffect_list();
        if (!effect_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(effect_list);
        }
        return new ArrayList();
    }

    public EffectListResponse() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), 0, null, new ArrayList());
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        Iterator<T> it = this.collection.iterator();
        while (it.hasNext()) {
            if (!((Effect) it.next()).verifySign()) {
                return false;
            }
        }
        Iterator<T> it2 = getBind_effects().iterator();
        while (it2.hasNext()) {
            if (!((Effect) it2.next()).verifySign()) {
                return false;
            }
        }
        Iterator<T> it3 = this.data.iterator();
        while (it3.hasNext()) {
            if (!((Effect) it3.next()).verifySign()) {
                return false;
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

    public void setBind_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bind_effects = list;
    }

    public final void setCollection_list(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.collection = value;
    }

    public final void setEffect_list(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.data = value;
    }

    public void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    public void setBindEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setBind_effects(value);
    }

    public void setCollection(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCollection_list(value);
    }

    public void setData(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEffect_list(value);
    }

    public void setUrlPrefix(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setUrl_prefix(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectListResponse(EffectListResponse origin) {
        this(origin.getUrl_prefix(), origin.getBind_effects(), origin.collection, origin.getStatus_code(), origin.getMessage(), origin.data);
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public EffectListResponse(List<String> url_prefix, List<? extends Effect> bind_effects, List<? extends Effect> collection, int i, String str, List<? extends Effect> data) {
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        Intrinsics.checkNotNullParameter(bind_effects, "bind_effects");
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(data, "data");
        this.url_prefix = url_prefix;
        this.bind_effects = bind_effects;
        this.collection = collection;
        this.status_code = i;
        this.message = str;
        this.data = data;
    }
}
