package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class EffectPanelModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<EffectPanelModel> CREATOR = new Creator();
    public String extra;
    public UrlModel icon;
    public String id;
    public List<String> tags;
    public String tags_updated_at;
    public String text;

    public static final class Creator implements Parcelable.Creator<EffectPanelModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectPanelModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EffectPanelModel(parcel.readString(), parcel.readString(), (UrlModel) parcel.readParcelable(EffectPanelModel.class.getClassLoader()), parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectPanelModel[] newArray(int i) {
            return new EffectPanelModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.text);
        out.writeString(this.id);
        out.writeParcelable(this.icon, i);
        out.writeStringList(this.tags);
        out.writeString(this.tags_updated_at);
        out.writeString(this.extra);
    }

    public String getExtra() {
        return this.extra;
    }

    public UrlModel getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public String getTags_updated_at() {
        return this.tags_updated_at;
    }

    public String getText() {
        return this.text;
    }

    public final boolean checkValued() {
        if (getIcon() == null) {
            setIcon(new UrlModel(new ArrayList(), null, null, null));
            return true;
        }
        return true;
    }

    public EffectPanelModel() {
        this(null, null, new UrlModel(new ArrayList(), null, null, null), new ArrayList(), null, null);
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setTags_updated_at(String str) {
        this.tags_updated_at = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTags(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tags = list;
    }

    public EffectPanelModel(String str, String str2, UrlModel urlModel, List<String> tags, String str3, String str4) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.text = str;
        this.id = str2;
        this.icon = urlModel;
        this.tags = tags;
        this.tags_updated_at = str3;
        this.extra = str4;
    }
}
