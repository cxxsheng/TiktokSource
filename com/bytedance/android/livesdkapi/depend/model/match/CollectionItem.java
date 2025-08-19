package com.bytedance.android.livesdkapi.depend.model.match;

import X.C0A1F;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class CollectionItem implements Parcelable, InterfaceC2508409lX {
    public static final InterfaceC21248117ym<CollectionItem> META;
    public static final InterfaceC21252217zR meta_collection_id;
    public static final InterfaceC21252217zR meta_collection_source;
    public static final InterfaceC21252217zR meta_collection_tag;
    public static final InterfaceC21252217zR meta_collection_timing;
    public static final InterfaceC21252217zR meta_collection_type;
    public static final InterfaceC21252217zR meta_cover_img;
    public static final InterfaceC21252217zR meta_episode_id;
    public static final InterfaceC21252217zR meta_original_vid;
    public static final InterfaceC21252217zR meta_original_vid_url;
    public static final InterfaceC21252217zR meta_reflow_tag_list;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_share_info;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_tmpl_vid;
    public static final InterfaceC21252217zR meta_ug_share_info;
    public static final InterfaceC21252217zR meta_video_duration;

    @SerializedName("collection_id")
    public String _collectionId;

    @SerializedName("collection_source")
    public int _collectionSource;

    @SerializedName("collection_tag")
    public int _collectionTag;

    @SerializedName("collection_timing")
    public String _collectionTiming;

    @SerializedName("collection_type")
    public int _collectionType;

    @SerializedName("cover_img")
    public IImageModel _coverImage;

    @SerializedName("episode_id")
    public String _episodeId;

    @SerializedName("original_vid")
    public String _originalVid;

    @SerializedName("original_vid_url")
    public String _originalVidUrl;

    @SerializedName("reflow_tag_list")
    public List<Integer> _reflowTagList;

    @SerializedName("room_id")
    public String _roomId;

    @SerializedName("share_info")
    public String _shareInfo;

    @SerializedName("status")
    public int _status;

    @SerializedName("tmpl_vid")
    public String _templateVid;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String _title;

    @SerializedName("ug_share_info")
    public String _ugShareInfo;

    @SerializedName("video_duration")
    public String _videoDuration;
    public transient FlexDataNode dataNode;
    public String localImagePath;
    public Bitmap localImagePreviewBitmap;
    public String localPreviewTopTitle;
    public String localVideoPath;
    public static final C0A1F Companion = new C0A1F();
    public static final Parcelable.Creator<CollectionItem> CREATOR = new Parcelable.Creator<CollectionItem>() { // from class: X.0s5p
        @Override // android.os.Parcelable.Creator
        public final CollectionItem[] newArray(int i) {
            return new CollectionItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CollectionItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CollectionItem();
        }
    };

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getCollectionId() {
        return this._collectionId;
    }

    public final int getCollectionSource() {
        return this._collectionSource;
    }

    public final int getCollectionTag() {
        return this._collectionTag;
    }

    public final String getCollectionTiming() {
        return this._collectionTiming;
    }

    public final int getCollectionType() {
        return this._collectionType;
    }

    public final IImageModel getCoverImage() {
        return this._coverImage;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getEpisodeId() {
        return this._episodeId;
    }

    public final String getOriginalVid() {
        return this._originalVid;
    }

    public final String getOriginalVidUrl() {
        return this._originalVidUrl;
    }

    public final List<Integer> getReflowTagList() {
        return this._reflowTagList;
    }

    public final String getRoomId() {
        return this._roomId;
    }

    public final String getShareInfo() {
        return this._shareInfo;
    }

    public final int getStatus() {
        return this._status;
    }

    public final String getTemplateVid() {
        return this._templateVid;
    }

    public final String getTitle() {
        return this._title;
    }

    public final String getUgShareInfo() {
        return this._ugShareInfo;
    }

    public final String getVideoDuration() {
        return this._videoDuration;
    }

    public final String get_collectionId() {
        return this._collectionId;
    }

    public final int get_collectionSource() {
        return this._collectionSource;
    }

    public final int get_collectionTag() {
        return this._collectionTag;
    }

    public final String get_collectionTiming() {
        return this._collectionTiming;
    }

    public final int get_collectionType() {
        return this._collectionType;
    }

    public final IImageModel get_coverImage() {
        return this._coverImage;
    }

    public final String get_episodeId() {
        return this._episodeId;
    }

    public final String get_originalVid() {
        return this._originalVid;
    }

    public final String get_originalVidUrl() {
        return this._originalVidUrl;
    }

    public final List<Integer> get_reflowTagList() {
        return this._reflowTagList;
    }

    public final String get_roomId() {
        return this._roomId;
    }

    public final String get_shareInfo() {
        return this._shareInfo;
    }

    public final int get_status() {
        return this._status;
    }

    public final String get_templateVid() {
        return this._templateVid;
    }

    public final String get_title() {
        return this._title;
    }

    public final String get_ugShareInfo() {
        return this._ugShareInfo;
    }

    public final String get_videoDuration() {
        return this._videoDuration;
    }

    public final void setCollectionId(String str) {
        this._collectionId = str;
    }

    public final void setCollectionSource(int i) {
        this._collectionSource = i;
    }

    public final void setCollectionTag(int i) {
        this._collectionTag = i;
    }

    public final void setCollectionTiming(String str) {
        this._collectionTiming = str;
    }

    public final void setCollectionType(int i) {
        this._collectionType = i;
    }

    public final void setCoverImage(IImageModel iImageModel) {
        this._coverImage = iImageModel;
    }

    public final void setEpisodeId(String str) {
        this._episodeId = str;
    }

    public final void setOriginalVid(String str) {
        this._originalVid = str;
    }

    public final void setOriginalVidUrl(String str) {
        this._originalVidUrl = str;
    }

    public final void setReflowTagList(List<Integer> list) {
        this._reflowTagList = list;
    }

    public final void setRoomId(String str) {
        this._roomId = str;
    }

    public final void setShareInfo(String str) {
        this._shareInfo = str;
    }

    public final void setStatus(int i) {
        this._status = i;
    }

    public final void setTemplateVid(String str) {
        this._templateVid = str;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void setUgShareInfo(String str) {
        this._ugShareInfo = str;
    }

    public final void setVideoDuration(String str) {
        this._videoDuration = str;
    }

    public final void set_collectionId(String str) {
        this._collectionId = str;
    }

    public final void set_collectionSource(int i) {
        this._collectionSource = i;
    }

    public final void set_collectionTag(int i) {
        this._collectionTag = i;
    }

    public final void set_collectionTiming(String str) {
        this._collectionTiming = str;
    }

    public final void set_collectionType(int i) {
        this._collectionType = i;
    }

    public final void set_coverImage(IImageModel iImageModel) {
        this._coverImage = iImageModel;
    }

    public final void set_episodeId(String str) {
        this._episodeId = str;
    }

    public final void set_originalVid(String str) {
        this._originalVid = str;
    }

    public final void set_originalVidUrl(String str) {
        this._originalVidUrl = str;
    }

    public final void set_reflowTagList(List<Integer> list) {
        this._reflowTagList = list;
    }

    public final void set_roomId(String str) {
        this._roomId = str;
    }

    public final void set_shareInfo(String str) {
        this._shareInfo = str;
    }

    public final void set_status(int i) {
        this._status = i;
    }

    public final void set_templateVid(String str) {
        this._templateVid = str;
    }

    public final void set_title(String str) {
        this._title = str;
    }

    public final void set_ugShareInfo(String str) {
        this._ugShareInfo = str;
    }

    public final void set_videoDuration(String str) {
        this._videoDuration = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getLocalImagePath() {
        return this.localImagePath;
    }

    public final Bitmap getLocalImagePreviewBitmap() {
        return this.localImagePreviewBitmap;
    }

    public final String getLocalPreviewTopTitle() {
        return this.localPreviewTopTitle;
    }

    public final String getLocalVideoPath() {
        return this.localVideoPath;
    }

    public CollectionItem() {
        this.localVideoPath = "";
        this.localImagePath = "";
        this.localPreviewTopTitle = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._collectionId = "";
        this._title = "";
        this._originalVid = "";
        this._videoDuration = "";
        this._collectionTiming = "";
        this._templateVid = "";
        this._roomId = "";
        this._originalVidUrl = "";
        this._episodeId = "";
        this._shareInfo = "";
        this._ugShareInfo = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("collection_id", 1, c260390A2g, null);
        meta_collection_id = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("collection_type", 2, c260330A2a, null);
        meta_collection_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("cover_img", 4, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(429));
        meta_cover_img = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("original_vid", 5, c260390A2g, null);
        meta_original_vid = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("video_duration", 6, c260390A2g, null);
        meta_video_duration = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("collection_timing", 7, c260390A2g, null);
        meta_collection_timing = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("tmpl_vid", 8, c260390A2g, null);
        meta_tmpl_vid = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("reflow_tag_list", 10, new C1607280rop(c260330A2a), null);
        meta_reflow_tag_list = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room_id", 11, c260390A2g, null);
        meta_room_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("collection_source", 12, c260330A2a, null);
        meta_collection_source = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("original_vid_url", 13, c260390A2g, null);
        meta_original_vid_url = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("collection_tag", 14, c260330A2a, null);
        meta_collection_tag = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("episode_id", 15, c260390A2g, null);
        meta_episode_id = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("share_info", 16, c260390A2g, null);
        meta_share_info = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("status", 18, c260330A2a, null);
        meta_status = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("ug_share_info", 19, c260390A2g, null);
        meta_ug_share_info = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk6, c21247917yk9, c21247917yk15, c21247917yk7, c21247917yk8, c21247917yk3, c21247917yk2, c21247917yk, c21247917yk12, c21247917yk14, c21247917yk5, c21247917yk13, c21247917yk11, c21247917yk17, c21247917yk4, c21247917yk16};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CollectionItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CollectionItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        META = new C21247717yi(CollectionItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setLocalImagePath(String str) {
        this.localImagePath = str;
    }

    public final void setLocalImagePreviewBitmap(Bitmap bitmap) {
        this.localImagePreviewBitmap = bitmap;
    }

    public final void setLocalPreviewTopTitle(String str) {
        this.localPreviewTopTitle = str;
    }

    public final void setLocalVideoPath(String str) {
        this.localVideoPath = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.localVideoPath = "";
        this.localImagePath = "";
        this.localPreviewTopTitle = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._collectionId = "";
        this._title = "";
        this._originalVid = "";
        this._videoDuration = "";
        this._collectionTiming = "";
        this._templateVid = "";
        this._roomId = "";
        this._originalVidUrl = "";
        this._episodeId = "";
        this._shareInfo = "";
        this._ugShareInfo = "";
        getDataNode().initWith(reader, META);
        if (this._reflowTagList == null) {
            this._reflowTagList = new ArrayList();
        }
    }
}
