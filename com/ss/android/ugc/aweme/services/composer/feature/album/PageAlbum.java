package com.ss.android.ugc.aweme.services.composer.feature.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class PageAlbum implements Parcelable, Serializable {
    public static final Parcelable.Creator<PageAlbum> CREATOR = new Creator();

    @SerializedName("basic")
    public BasicAlbum basic;
    public ComponentLoadMode componentLoadMode;
    public List<String> customPreviewTag;

    @SerializedName("feature")
    public FeatureAlbum feature;

    public static final class Creator implements Parcelable.Creator<PageAlbum> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageAlbum createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PageAlbum((BasicAlbum) parcel.readParcelable(PageAlbum.class.getClassLoader()), (FeatureAlbum) parcel.readParcelable(PageAlbum.class.getClassLoader()), parcel.readInt() == 0 ? null : ComponentLoadMode.valueOf(parcel.readString()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageAlbum[] newArray(int i) {
            return new PageAlbum[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeParcelable(this.feature, i);
        ComponentLoadMode componentLoadMode = this.componentLoadMode;
        if (componentLoadMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(componentLoadMode.name());
        }
        dest.writeStringList(this.customPreviewTag);
    }

    public final BasicAlbum getBasic() {
        return this.basic;
    }

    public final ComponentLoadMode getComponentLoadMode() {
        return this.componentLoadMode;
    }

    public final List<String> getCustomPreviewTag() {
        return this.customPreviewTag;
    }

    public final FeatureAlbum getFeature() {
        return this.feature;
    }

    public PageAlbum() {
        this(null, null, null, null);
    }

    public final void setBasic(BasicAlbum basicAlbum) {
        this.basic = basicAlbum;
    }

    public final void setComponentLoadMode(ComponentLoadMode componentLoadMode) {
        this.componentLoadMode = componentLoadMode;
    }

    public final void setCustomPreviewTag(List<String> list) {
        this.customPreviewTag = list;
    }

    public final void setFeature(FeatureAlbum featureAlbum) {
        this.feature = featureAlbum;
    }

    public PageAlbum(BasicAlbum basicAlbum, FeatureAlbum featureAlbum, ComponentLoadMode componentLoadMode, List<String> list) {
        this.basic = basicAlbum;
        this.feature = featureAlbum;
        this.componentLoadMode = componentLoadMode;
        this.customPreviewTag = list;
    }
}
