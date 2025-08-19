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
public class SearchEffectResponse extends AbstractC2317351FgY<SearchEffectResponse> implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchEffectResponse> CREATOR = new Creator();
    public List<? extends Effect> bind_effects;
    public List<? extends Effect> collection;
    public int cursor;
    public List<? extends Effect> effects;
    public boolean has_more;
    public String message;
    public int status_code;

    public static final class Creator implements Parcelable.Creator<SearchEffectResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchEffectResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z = parcel.readInt() != 0;
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.readParcelable(SearchEffectResponse.class.getClassLoader()));
            }
            int i4 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList2.add(parcel.readParcelable(SearchEffectResponse.class.getClassLoader()));
            }
            int i6 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i6);
            for (int i7 = 0; i7 != i6; i7++) {
                arrayList3.add(parcel.readParcelable(SearchEffectResponse.class.getClassLoader()));
            }
            return new SearchEffectResponse(z, i, arrayList, arrayList2, arrayList3, parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchEffectResponse[] newArray(int i) {
            return new SearchEffectResponse[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public SearchEffectResponse getResponseData() {
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.has_more ? 1 : 0);
        out.writeInt(this.cursor);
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
        out.writeInt(this.status_code);
        out.writeString(this.message);
    }

    public List<Effect> getBind_effects() {
        return this.bind_effects;
    }

    public final List<Effect> getCollection_list() {
        return this.collection;
    }

    public int getCursor() {
        return this.cursor;
    }

    public final List<Effect> getEffect_list() {
        return this.effects;
    }

    public boolean getHas_more() {
        return this.has_more;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public List<Effect> getCollection() {
        return getCollection_list();
    }

    public List<Effect> getEffects() {
        return getEffect_list();
    }

    public boolean getHasMore() {
        return getHas_more();
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ SearchEffectResponse getResponseData() {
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

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        return !getEffect_list().isEmpty();
    }

    public SearchEffectResponse() {
        this(false, 0, new ArrayList(), new ArrayList(), new ArrayList(), 0, null);
    }

    public List<Effect> getBindEffects() {
        List<Effect> bind_effects = getBind_effects();
        if (!bind_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(bind_effects);
        }
        return new ArrayList();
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
        Iterator<T> it3 = this.effects.iterator();
        while (it3.hasNext()) {
            if (!((Effect) it3.next()).verifySign()) {
                return false;
            }
        }
        return true;
    }

    public void setCursor(int i) {
        this.cursor = i;
    }

    public void setHasMore(boolean z) {
        setHas_more(z);
    }

    public void setHas_more(boolean z) {
        this.has_more = z;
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
        this.effects = value;
    }

    public void setBindEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setBind_effects(value);
    }

    public void setCollection(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCollection_list(value);
    }

    public void setEffects(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        setEffect_list(effects);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchEffectResponse(SearchEffectResponse origin) {
        this(origin.getHas_more(), origin.getCursor(), origin.effects, origin.collection, origin.getBind_effects(), origin.getStatus_code(), origin.getMessage());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public SearchEffectResponse(boolean z, int i, List<? extends Effect> effects, List<? extends Effect> collection, List<? extends Effect> bind_effects, int i2, String str) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(bind_effects, "bind_effects");
        this.has_more = z;
        this.cursor = i;
        this.effects = effects;
        this.collection = collection;
        this.bind_effects = bind_effects;
        this.status_code = i2;
        this.message = str;
    }
}
