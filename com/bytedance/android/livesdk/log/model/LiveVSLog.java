package com.bytedance.android.livesdk.log.model;

import X.C930870aDq;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveVSLog implements Parcelable {
    public static boolean q;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public final String f;
    public int g;
    public final int h;
    public int i;
    public String j;
    public String k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final String f6876m;
    public boolean n;
    public int o;
    public static final C930870aDq p = new C930870aDq();
    public static final Parcelable.Creator<LiveVSLog> CREATOR = new Parcelable.Creator<LiveVSLog>() { // from class: X.0aDr
        @Override // android.os.Parcelable.Creator
        public final LiveVSLog[] newArray(int i) {
            return new LiveVSLog[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveVSLog createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (string == null) {
                string = "";
            }
            String string2 = parcel.readString();
            if (string2 == null) {
                string2 = "";
            }
            String string3 = parcel.readString();
            if (string3 == null) {
                string3 = "";
            }
            String string4 = parcel.readString();
            if (string4 == null) {
                string4 = "";
            }
            String string5 = parcel.readString();
            if (string5 == null) {
                string5 = "";
            }
            String string6 = parcel.readString();
            if (string6 == null) {
                string6 = "";
            }
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string7 = parcel.readString();
            if (string7 == null) {
                string7 = "";
            }
            String string8 = parcel.readString();
            if (string8 == null) {
                string8 = "";
            }
            long j = parcel.readLong();
            String string9 = parcel.readString();
            if (string9 == null) {
                string9 = "";
            }
            LiveVSLog liveVSLog = new LiveVSLog(string, string2, string3, string4, string5, string6, i, i2, i3, string7, string8, j, string9);
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            liveVSLog.n = z;
            liveVSLog.o = parcel.readInt();
            return liveVSLog;
        }
    };
    public static final String[] r = {"vs_episode_id", "vs_ep_group_id", "vs_season_id", "vs_episode_stage", "vs_is_portraid_content", "vs_from_episode_id", "vs_is_chatroom", "is_vs", "vs_is_auto_play", "vs_from_others_homepage_uid", "vs_machine_id", "vs_episode_sub_type", "vs_machine_type", "from_vs_machine_id", "from_vs_machine_type"};

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveVSLog() {
        String str = null;
        this(str, str, str, str, 0, 8191);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Map<String, String> LIZ() {
        String str;
        String str2;
        Object obj;
        HashMap map = new HashMap();
        if (this.c.length() > 0) {
            map.put("vs_episode_id", this.c);
        }
        if (this.a.length() > 0) {
            map.put("vs_ep_group_id", this.a);
        }
        if (this.d.length() > 0) {
            map.put("vs_season_id", this.d);
        }
        int i = this.g;
        String str3 = "premiere";
        String str4 = "";
        if (i == 1) {
            str = "live";
        } else if (i == 3) {
            str = "record";
        } else if (i == 2) {
            str = "premiere";
        } else {
            str = "";
        }
        if (str.length() > 0) {
            int i2 = this.g;
            if (i2 == 1) {
                str3 = "live";
            } else if (i2 == 3) {
                str3 = "record";
            } else if (i2 != 2) {
                str3 = "";
            }
            map.put("vs_episode_stage", str3);
        }
        int i3 = this.i;
        if (i3 >= 0) {
            if (i3 != 2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("vs_is_portraid_content", obj);
        }
        if (this.f.length() > 0) {
            map.put("vs_from_episode_id", this.f);
        }
        if (this.e.length() > 0) {
            map.put("video_id", this.e);
        }
        if (this.j.length() > 0) {
            map.put("vs_from_others_homepage_uid", this.j);
        }
        if (this.k.length() > 0) {
            map.put("previous_page", this.k);
        }
        map.put("is_vs", ProfileManager.VERSION);
        map.put("vs_is_auto_play", "0");
        if (this.n) {
            map.put("vs_interact_config_exist", ProfileManager.VERSION);
        } else {
            map.put("vs_interact_config_exist", "0");
        }
        int i4 = this.o;
        if (i4 == 2) {
            str2 = "pilot_file";
        } else if (i4 == 1) {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        } else if (i4 != 0) {
            str2 = "";
        } else {
            str2 = "unknown";
        }
        if (str2.length() > 0) {
            int i5 = this.o;
            if (i5 == 2) {
                str4 = "pilot_file";
            } else if (i5 == 1) {
                str4 = LiveAudienceAvatarConfig.DEFAULT;
            } else if (i5 == 0) {
                str4 = "unknown";
            }
            map.put("vs_episode_sub_type", str4);
        }
        return map;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeLong(this.l);
        parcel.writeString(this.f6876m);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.o);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LiveVSLog(String str, String str2, String str3, String str4, int i, int i2) {
        String str5;
        String str6;
        int i3;
        String str7;
        String str8;
        int i4 = i;
        String str9 = str4;
        String str10 = str3;
        String str11 = str2;
        String str12 = (i2 & 1) != 0 ? "" : str;
        str11 = (i2 & 2) != 0 ? "" : str11;
        str10 = (i2 & 4) != 0 ? "" : str10;
        str9 = (i2 & 8) != 0 ? "" : str9;
        if ((i2 & 16) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        if ((i2 & 32) != 0) {
            str6 = "";
        } else {
            str6 = null;
        }
        i4 = (i2 & 64) != 0 ? -1 : i4;
        if ((i2 & 128) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        int i5 = (i2 & 256) != 0 ? -1 : 0;
        if ((i2 & 512) != 0) {
            str7 = "";
        } else {
            str7 = null;
        }
        if ((i2 & 1024) != 0) {
            str8 = "";
        } else {
            str8 = null;
        }
        this(str12, str11, str10, str9, str5, str6, i4, i3, i5, str7, str8, 0L, (i2 & 4096) == 0 ? null : "");
    }

    public LiveVSLog(String episodeGroupId, String roomId, String episodeId, String seasonId, String videoId, String fromEpisodeId, int i, int i2, int i3, String fromOtherHomepageUid, String previousPage, long j, String cameraType) {
        Intrinsics.checkNotNullParameter(episodeGroupId, "episodeGroupId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(seasonId, "seasonId");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(fromEpisodeId, "fromEpisodeId");
        Intrinsics.checkNotNullParameter(fromOtherHomepageUid, "fromOtherHomepageUid");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(cameraType, "cameraType");
        this.a = episodeGroupId;
        this.b = roomId;
        this.c = episodeId;
        this.d = seasonId;
        this.e = videoId;
        this.f = fromEpisodeId;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = fromOtherHomepageUid;
        this.k = previousPage;
        this.l = j;
        this.f6876m = cameraType;
        this.o = -1;
    }
}
