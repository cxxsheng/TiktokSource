package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ProviderEffect implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProviderEffect> CREATOR = new Creator();
    public String click_url;
    public String extra;
    public String id;
    public String path;
    public StickerBean sticker;
    public List<String> tags;
    public StickerBean thumbnail_sticker;
    public String title;
    public String user_name;

    public static final class Creator implements Parcelable.Creator<ProviderEffect> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProviderEffect createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProviderEffect(parcel.readString(), parcel.readString(), parcel.readString(), (StickerBean) parcel.readParcelable(ProviderEffect.class.getClassLoader()), (StickerBean) parcel.readParcelable(ProviderEffect.class.getClassLoader()), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProviderEffect[] newArray(int i) {
            return new ProviderEffect[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.id);
        out.writeString(this.title);
        out.writeString(this.user_name);
        out.writeParcelable(this.thumbnail_sticker, i);
        out.writeParcelable(this.sticker, i);
        out.writeStringList(this.tags);
        out.writeString(this.click_url);
        out.writeString(this.path);
        out.writeString(this.extra);
    }

    public static class StickerBean implements Serializable, Parcelable {
        public static final Parcelable.Creator<StickerBean> CREATOR = new Creator();
        public String height;
        public String size;
        public String url;
        public String width;

        public static final class Creator implements Parcelable.Creator<StickerBean> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StickerBean createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new StickerBean(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StickerBean[] newArray(int i) {
                return new StickerBean[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.url);
            out.writeString(this.width);
            out.writeString(this.height);
            out.writeString(this.size);
        }

        public String getHeight() {
            return this.height;
        }

        public String getSize() {
            return this.size;
        }

        public String getUrl() {
            return this.url;
        }

        public String getWidth() {
            return this.width;
        }

        public StickerBean() {
            this(null, null, null, null);
        }

        public void setHeight(String str) {
            this.height = str;
        }

        public void setSize(String str) {
            this.size = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setWidth(String str) {
            this.width = str;
        }

        public StickerBean(String str, String str2, String str3, String str4) {
            this.url = str;
            this.width = str2;
            this.height = str3;
            this.size = str4;
        }
    }

    public String getClick_url() {
        return this.click_url;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getId() {
        return this.id;
    }

    public String getPath() {
        return this.path;
    }

    public final StickerBean getSticker_info() {
        return this.sticker;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public StickerBean getThumbnail_sticker() {
        return this.thumbnail_sticker;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUser_name() {
        return this.user_name;
    }

    public String getClickUrl() {
        return getClick_url();
    }

    public StickerBean getSticker() {
        return getSticker_info();
    }

    public StickerBean getThumbnailSticker() {
        return getThumbnail_sticker();
    }

    public ProviderEffect() {
        this("", null, null, null, null, null, null, null, null);
    }

    public void setClickUrl(String str) {
        setClick_url(str);
    }

    public void setClick_url(String str) {
        this.click_url = str;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setSticker(StickerBean stickerBean) {
        setSticker_info(stickerBean);
    }

    public final void setSticker_info(StickerBean stickerBean) {
        this.sticker = stickerBean;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    public void setThumbnailSticker(StickerBean stickerBean) {
        setThumbnail_sticker(stickerBean);
    }

    public void setThumbnail_sticker(StickerBean stickerBean) {
        this.thumbnail_sticker = stickerBean;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUser_name(String str) {
        this.user_name = str;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProviderEffect(ProviderEffect origin) {
        this(origin.getId(), origin.getTitle(), origin.getUser_name(), origin.getThumbnail_sticker(), origin.sticker, origin.getTags(), origin.getClick_url(), origin.getPath(), origin.getExtra());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public ProviderEffect(String id, String str, String str2, StickerBean stickerBean, StickerBean stickerBean2, List<String> list, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.title = str;
        this.user_name = str2;
        this.thumbnail_sticker = stickerBean;
        this.sticker = stickerBean2;
        this.tags = list;
        this.click_url = str3;
        this.path = str4;
        this.extra = str5;
    }
}
