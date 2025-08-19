package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MVStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<MVStruct> CREATOR = new C445510HSg(MVStruct.class);

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final Extra extra;

    @SerializedName("hint")
    public final String hint;

    @SerializedName("id")
    public final String id;

    @SerializedName("name")
    public final String name;
    public List<String> preFix;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.hint);
        parcel.writeParcelable(this.extra, i);
        parcel.writeString(this.effectId);
        parcel.writeStringList(this.preFix);
    }

    public static final class Extra implements Serializable, Parcelable {
        public static final Parcelable.Creator<Extra> CREATOR = new C445510HSg(Extra.class);

        @SerializedName("template_video_cover")
        public final String uri;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.uri);
        }

        public Extra() {
        }

        public final String getUri() {
            return this.uri;
        }

        public Extra(Parcel parcel) {
            this.uri = parcel.readString();
        }
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getPreFix() {
        return this.preFix;
    }

    public MVStruct() {
        this.id = "";
        this.name = "";
        this.hint = "";
        this.effectId = "";
        this.preFix = CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<String> urlList() {
        String uri;
        List<String> list = this.preFix;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            Extra extra = this.extra;
            if (extra != null) {
                uri = extra.getUri();
            } else {
                uri = null;
            }
            sb.append(uri);
            arrayList.add(StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public final void setPreFix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.preFix = list;
    }

    public MVStruct(Parcel parcel) {
        this.id = "";
        this.name = "";
        this.hint = "";
        this.effectId = "";
        this.preFix = CollectionsKt__CollectionsKt.emptyList();
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.hint = parcel.readString();
        this.extra = (Extra) parcel.readParcelable(Extra.class.getClassLoader());
        this.effectId = parcel.readString();
        this.preFix = parcel.createStringArrayList();
    }
}
