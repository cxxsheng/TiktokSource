package com.ss.ugc.aweme.creation.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.album.AlbumConfig;
import com.ss.ugc.aweme.creation.album.AlbumCustomCellType;
import com.ss.ugc.aweme.creation.album.CustomCellConfig;
import com.ss.ugc.aweme.creation.album.SearchTabConfig;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AlbumComposer implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumComposer> CREATOR = new Parcelable.Creator<AlbumComposer>() { // from class: X.0KgS
        @Override // android.os.Parcelable.Creator
        public final AlbumComposer[] newArray(int i) {
            return new AlbumComposer[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumComposer createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf2;
            Integer numValueOf3;
            AlbumCustomCellType albumCustomCellTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AlbumConfig albumConfig = (AlbumConfig) parcel.readParcelable(AlbumComposer.class.getClassLoader());
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            boolean z3 = true;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                albumCustomCellTypeValueOf = null;
            } else {
                albumCustomCellTypeValueOf = AlbumCustomCellType.valueOf(parcel.readString());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            return new AlbumComposer(albumConfig, numValueOf, string, boolValueOf, boolValueOf2, numValueOf2, numValueOf3, string2, albumCustomCellTypeValueOf, string3, boolValueOf3, (CustomCellConfig) parcel.readParcelable(AlbumComposer.class.getClassLoader()), (SearchTabConfig) parcel.readParcelable(AlbumComposer.class.getClassLoader()), (SearchTagConfig) parcel.readParcelable(AlbumComposer.class.getClassLoader()), parcel.readString());
        }
    };

    @SerializedName("choose_scene")
    public Integer chooseScene;

    @SerializedName("column_count")
    public Integer columnCount;

    @SerializedName("config")
    public AlbumConfig config;

    @SerializedName("custom_cell_config")
    public CustomCellConfig customCellConfig;

    @SerializedName("custom_cell_schema")
    public String customCellSchema;

    @SerializedName("custom_cell_type")
    public AlbumCustomCellType customCellType;

    @SerializedName("enter_method_album")
    public String enterMethodAlbum;

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("is_draft")
    public Boolean isDraft;

    @SerializedName("is_full_screen_show")
    public Boolean isFullScreenShow;

    @SerializedName("is_sync_page")
    public Boolean isSyncPage;

    @SerializedName("search_tab_config")
    public SearchTabConfig searchTabConfig;

    @SerializedName("search_tag_config")
    public SearchTagConfig searchTagConfig;

    @SerializedName("select_state")
    public Integer selectState;

    @SerializedName("vid_features")
    public String vidFeatures;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.config, i);
        Integer num = this.selectState;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.enterMethodAlbum);
        Boolean bool = this.isSyncPage;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isDraft;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.chooseScene;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.columnCount;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.hintText);
        AlbumCustomCellType albumCustomCellType = this.customCellType;
        if (albumCustomCellType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(albumCustomCellType.name());
        }
        dest.writeString(this.customCellSchema);
        Boolean bool3 = this.isFullScreenShow;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.customCellConfig, i);
        dest.writeParcelable(this.searchTabConfig, i);
        dest.writeParcelable(this.searchTagConfig, i);
        dest.writeString(this.vidFeatures);
    }

    public final Integer getChooseScene() {
        return this.chooseScene;
    }

    public final Integer getColumnCount() {
        return this.columnCount;
    }

    public final AlbumConfig getConfig() {
        return this.config;
    }

    public final CustomCellConfig getCustomCellConfig() {
        return this.customCellConfig;
    }

    public final String getCustomCellSchema() {
        return this.customCellSchema;
    }

    public final AlbumCustomCellType getCustomCellType() {
        return this.customCellType;
    }

    public final String getEnterMethodAlbum() {
        return this.enterMethodAlbum;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final SearchTabConfig getSearchTabConfig() {
        return this.searchTabConfig;
    }

    public final SearchTagConfig getSearchTagConfig() {
        return this.searchTagConfig;
    }

    public final Integer getSelectState() {
        return this.selectState;
    }

    public final String getVidFeatures() {
        return this.vidFeatures;
    }

    public final Boolean isDraft() {
        return this.isDraft;
    }

    public final Boolean isFullScreenShow() {
        return this.isFullScreenShow;
    }

    public final Boolean isSyncPage() {
        return this.isSyncPage;
    }

    public AlbumComposer() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setChooseScene(Integer num) {
        this.chooseScene = num;
    }

    public final void setColumnCount(Integer num) {
        this.columnCount = num;
    }

    public final void setConfig(AlbumConfig albumConfig) {
        this.config = albumConfig;
    }

    public final void setCustomCellConfig(CustomCellConfig customCellConfig) {
        this.customCellConfig = customCellConfig;
    }

    public final void setCustomCellSchema(String str) {
        this.customCellSchema = str;
    }

    public final void setCustomCellType(AlbumCustomCellType albumCustomCellType) {
        this.customCellType = albumCustomCellType;
    }

    public final void setDraft(Boolean bool) {
        this.isDraft = bool;
    }

    public final void setEnterMethodAlbum(String str) {
        this.enterMethodAlbum = str;
    }

    public final void setFullScreenShow(Boolean bool) {
        this.isFullScreenShow = bool;
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setSearchTabConfig(SearchTabConfig searchTabConfig) {
        this.searchTabConfig = searchTabConfig;
    }

    public final void setSearchTagConfig(SearchTagConfig searchTagConfig) {
        this.searchTagConfig = searchTagConfig;
    }

    public final void setSelectState(Integer num) {
        this.selectState = num;
    }

    public final void setSyncPage(Boolean bool) {
        this.isSyncPage = bool;
    }

    public final void setVidFeatures(String str) {
        this.vidFeatures = str;
    }

    public AlbumComposer(AlbumConfig albumConfig, Integer num, String str, Boolean bool, Boolean bool2, Integer num2, Integer num3, String str2, AlbumCustomCellType albumCustomCellType, String str3, Boolean bool3, CustomCellConfig customCellConfig, SearchTabConfig searchTabConfig, SearchTagConfig searchTagConfig, String str4) {
        this.config = albumConfig;
        this.selectState = num;
        this.enterMethodAlbum = str;
        this.isSyncPage = bool;
        this.isDraft = bool2;
        this.chooseScene = num2;
        this.columnCount = num3;
        this.hintText = str2;
        this.customCellType = albumCustomCellType;
        this.customCellSchema = str3;
        this.isFullScreenShow = bool3;
        this.customCellConfig = customCellConfig;
        this.searchTabConfig = searchTabConfig;
        this.searchTagConfig = searchTagConfig;
        this.vidFeatures = str4;
    }
}
