package com.ss.android.ugc.aweme.feed.model.live;

import X.C09E0;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.LiveStringJsonAdapterFactory;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class RoomFeedCellStruct implements Serializable, Parcelable {

    @SerializedName("distance")
    public String distance;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("libfinsert_task_id")
    public String insertTaskId;

    @SerializedName("fans_struct")
    public FansStruct mFansStruct;
    public NewLiveRoomStruct mNewLiveRoomStruct;

    @SerializedName("preview_video_status")
    public int previewVideoStatus;

    @SerializedName("rawdata")
    @JsonAdapter(LiveStringJsonAdapterFactory.class)
    public IRoom rawRoom;

    @SerializedName("room")
    public LiveRoomStruct room;

    @SerializedName("tag")
    public String tag;

    @SerializedName("tag_id")
    public long tagId;

    @SerializedName("type")
    public int type;

    @SerializedName("vs_distribute_type")
    public int vsDistributeType;
    public static final Parcelable.Creator<RoomFeedCellStruct> CREATOR = new C445510HSg(RoomFeedCellStruct.class);
    public static final ProtoAdapter<RoomFeedCellStruct> ADAPTER = new ProtobufWebcastRoomFeedCellStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.room, i);
        parcel.writeString(this.tag);
        parcel.writeLong(this.tagId);
        parcel.writeString(this.distance);
        parcel.writeParcelable(this.icon, i);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.mFansStruct, i);
        parcel.writeInt(this.vsDistributeType);
        parcel.writeString(this.insertTaskId);
        parcel.writeInt(this.previewVideoStatus);
        parcel.writeParcelable(this.mNewLiveRoomStruct, i);
    }

    public RoomFeedCellStruct() {
    }

    public IRoom getRoom() {
        return this.rawRoom;
    }

    public LiveRoomStruct getNewLiveRoomData() {
        try {
            if (LiveRoomStruct.isValid(this.room)) {
                return this.room;
            }
            IRoom iRoom = this.rawRoom;
            if (iRoom != null) {
                LiveModelUtil.INSTANCE.getClass();
                LiveRoomStruct liveRoomStructLIZIZ = LiveModelUtil.LIZIZ(iRoom);
                this.room = liveRoomStructLIZIZ;
                return liveRoomStructLIZIZ;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.roo5", "gnelivrod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public NewLiveRoomStruct getNewRoomStruct() {
        try {
            NewLiveRoomStruct newLiveRoomStruct = this.mNewLiveRoomStruct;
            if (newLiveRoomStruct != null) {
                return newLiveRoomStruct;
            }
            IRoom iRoom = this.rawRoom;
            if (iRoom != null) {
                LiveModelUtil.INSTANCE.getClass();
                NewLiveRoomStruct newLiveRoomStructLIZJ = LiveModelUtil.LIZJ(iRoom);
                this.mNewLiveRoomStruct = newLiveRoomStructLIZJ;
                return newLiveRoomStructLIZJ;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.roo5", "gnerostr5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public void setNewLiveRoomStruct(NewLiveRoomStruct newLiveRoomStruct) {
        if (newLiveRoomStruct == null) {
            return;
        }
        try {
            this.rawRoom = (IRoom) C09E0.LIZ().fromJson(C09E0.LIZ().toJson(newLiveRoomStruct), IRoom.class);
            this.room = newLiveRoomStruct.roomStructConstructor();
            this.mNewLiveRoomStruct = newLiveRoomStruct;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.roo5", "senelivrostr5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setNewLiveRoomStructStr(String str) {
        try {
            IRoom iRoom = (IRoom) C09E0.LIZ().fromJson(str, IRoom.class);
            this.rawRoom = iRoom;
            LiveModelUtil.INSTANCE.getClass();
            this.room = LiveModelUtil.LIZIZ(iRoom);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.roo5", "senelivrostr5str2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RoomFeedCellStruct(Parcel parcel) {
        this.room = (LiveRoomStruct) parcel.readParcelable(LiveRoomStruct.class.getClassLoader());
        this.tag = parcel.readString();
        this.tagId = parcel.readLong();
        this.distance = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.type = parcel.readInt();
        this.mFansStruct = (FansStruct) parcel.readParcelable(FansStruct.class.getClassLoader());
        this.vsDistributeType = parcel.readInt();
        this.insertTaskId = parcel.readString();
        this.previewVideoStatus = parcel.readInt();
        this.mNewLiveRoomStruct = (NewLiveRoomStruct) parcel.readParcelable(NewLiveRoomStruct.class.getClassLoader());
    }
}
