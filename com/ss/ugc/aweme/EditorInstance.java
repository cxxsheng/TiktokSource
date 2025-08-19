package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorCanvasConfig;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.filter.FilterConfig;
import com.ss.ugc.aweme.richtext.RichText;
import com.ss.ugc.aweme.sticker.StickersConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorInstance implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorInstance> CREATOR = new Parcelable.Creator<EditorInstance>() { // from class: X.0L80
        @Override // android.os.Parcelable.Creator
        public final EditorInstance[] newArray(int i) {
            return new EditorInstance[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorInstance createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditorInstance((EditorResource) parcel.readParcelable(EditorInstance.class.getClassLoader()), (FilterConfig) parcel.readParcelable(EditorInstance.class.getClassLoader()), (StickersConfig) parcel.readParcelable(EditorInstance.class.getClassLoader()), (RichText) parcel.readParcelable(EditorInstance.class.getClassLoader()), (EditorCanvasConfig) parcel.readParcelable(EditorInstance.class.getClassLoader()));
        }
    };

    @SerializedName("canvas_config")
    public EditorCanvasConfig canvasConfig;

    @SerializedName("filter_config")
    public FilterConfig filterConfig;

    @SerializedName("resource")
    public EditorResource resource;

    @SerializedName("rich_text")
    public RichText richText;

    @SerializedName("sticker_config")
    public StickersConfig stickerConfig;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.resource, i);
        dest.writeParcelable(this.filterConfig, i);
        dest.writeParcelable(this.stickerConfig, i);
        dest.writeParcelable(this.richText, i);
        dest.writeParcelable(this.canvasConfig, i);
    }

    public final EditorCanvasConfig getCanvasConfig() {
        return this.canvasConfig;
    }

    public final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public final EditorResource getResource() {
        return this.resource;
    }

    public final RichText getRichText() {
        return this.richText;
    }

    public final StickersConfig getStickerConfig() {
        return this.stickerConfig;
    }

    public EditorInstance() {
        this(null, null, null, null, null);
    }

    public final void setCanvasConfig(EditorCanvasConfig editorCanvasConfig) {
        this.canvasConfig = editorCanvasConfig;
    }

    public final void setFilterConfig(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
    }

    public final void setResource(EditorResource editorResource) {
        this.resource = editorResource;
    }

    public final void setRichText(RichText richText) {
        this.richText = richText;
    }

    public final void setStickerConfig(StickersConfig stickersConfig) {
        this.stickerConfig = stickersConfig;
    }

    public EditorInstance(EditorResource editorResource, FilterConfig filterConfig, StickersConfig stickersConfig, RichText richText, EditorCanvasConfig editorCanvasConfig) {
        this.resource = editorResource;
        this.filterConfig = filterConfig;
        this.stickerConfig = stickersConfig;
        this.richText = richText;
        this.canvasConfig = editorCanvasConfig;
    }
}
