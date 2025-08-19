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
public class QueryRewardEffectsResponse extends AbstractC2317351FgY<QueryRewardEffectsResponse> implements Serializable, Parcelable {
    public static final Parcelable.Creator<QueryRewardEffectsResponse> CREATOR = new Creator();
    public boolean has_more;
    public String message;
    public int next_cursor;
    public List<? extends Effect> rewardEffects;
    public List<? extends Effect> reward_effects;
    public int status_code;
    public List<String> url_prefix;

    public static final class Creator implements Parcelable.Creator<QueryRewardEffectsResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QueryRewardEffectsResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            String string = parcel.readString();
            boolean z = parcel.readInt() != 0;
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(parcel.readParcelable(QueryRewardEffectsResponse.class.getClassLoader()));
            }
            return new QueryRewardEffectsResponse(arrayListCreateStringArrayList, i, string, z, i2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QueryRewardEffectsResponse[] newArray(int i) {
            return new QueryRewardEffectsResponse[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public QueryRewardEffectsResponse getResponseData() {
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeStringList(this.url_prefix);
        out.writeInt(this.status_code);
        out.writeString(this.message);
        out.writeInt(this.has_more ? 1 : 0);
        out.writeInt(this.next_cursor);
        List<? extends Effect> list = this.reward_effects;
        out.writeInt(list.size());
        Iterator<? extends Effect> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
    }

    public boolean getHas_more() {
        return this.has_more;
    }

    public String getMessage() {
        return this.message;
    }

    public int getNext_cursor() {
        return this.next_cursor;
    }

    public List<Effect> getReward_effects() {
        return this.reward_effects;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ QueryRewardEffectsResponse getResponseData() {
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

    public QueryRewardEffectsResponse() {
        this(new ArrayList(), 0, null, false, 0, new ArrayList());
    }

    public List<Effect> getRewardEffects() {
        List<Effect> reward_effects = getReward_effects();
        if (!reward_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(reward_effects);
        }
        return new ArrayList();
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        Iterator<T> it = getReward_effects().iterator();
        while (it.hasNext()) {
            if (!((Effect) it.next()).verifySign()) {
                return false;
            }
        }
        return true;
    }

    public void setHas_more(boolean z) {
        this.has_more = z;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setNext_cursor(int i) {
        this.next_cursor = i;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public void setReward_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.reward_effects = list;
    }

    public void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    public void setRewardEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.rewardEffects = value;
        setReward_effects(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QueryRewardEffectsResponse(QueryRewardEffectsResponse origin) {
        this(origin.getUrl_prefix(), origin.getStatus_code(), origin.getMessage(), origin.getHas_more(), origin.getNext_cursor(), origin.getReward_effects());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public QueryRewardEffectsResponse(List<String> url_prefix, int i, String str, boolean z, int i2, List<? extends Effect> reward_effects) {
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        Intrinsics.checkNotNullParameter(reward_effects, "reward_effects");
        this.url_prefix = url_prefix;
        this.status_code = i;
        this.message = str;
        this.has_more = z;
        this.next_cursor = i2;
        this.reward_effects = reward_effects;
        this.rewardEffects = new ArrayList();
    }
}
