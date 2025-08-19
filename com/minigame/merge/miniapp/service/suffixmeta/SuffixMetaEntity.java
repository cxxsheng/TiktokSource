package com.minigame.merge.miniapp.service.suffixmeta;

import android.os.Parcel;
import android.os.Parcelable;
import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SuffixMetaEntity implements Parcelable {
    public static final Parcelable.Creator<SuffixMetaEntity> CREATOR = new Parcelable.Creator<SuffixMetaEntity>() { // from class: X.0J1P
        @Override // android.os.Parcelable.Creator
        public final SuffixMetaEntity[] newArray(int i) {
            return new SuffixMetaEntity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SuffixMetaEntity createFromParcel(Parcel parcel) {
            return new SuffixMetaEntity(parcel);
        }
    };
    public boolean a;
    public String b;
    public List<String> c;
    public int d;
    public int e;
    public String f;
    public String g;
    public boolean h;
    public int i;
    public boolean j;
    public JSONObject k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f8313m;
    public LaunchSceneConfig n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static class LaunchSceneConfig implements Parcelable {
        public static final Parcelable.Creator<LaunchSceneConfig> CREATOR = new Parcelable.Creator<LaunchSceneConfig>() { // from class: X.0J1O
            @Override // android.os.Parcelable.Creator
            public final SuffixMetaEntity.LaunchSceneConfig[] newArray(int i) {
                return new SuffixMetaEntity.LaunchSceneConfig[i];
            }

            @Override // android.os.Parcelable.Creator
            public final SuffixMetaEntity.LaunchSceneConfig createFromParcel(Parcel parcel) {
                return new SuffixMetaEntity.LaunchSceneConfig(parcel);
            }
        };
        public List<String> a;
        public List<String> b;
        public List<String> c;
        public List<String> d;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public LaunchSceneConfig() {
        }

        public LaunchSceneConfig(Parcel parcel) {
            this.a = parcel.createStringArrayList();
            this.b = parcel.createStringArrayList();
            this.c = parcel.createStringArrayList();
            this.d = parcel.createStringArrayList();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeStringList(this.a);
            parcel.writeStringList(this.b);
            parcel.writeStringList(this.c);
            parcel.writeStringList(this.d);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PROPERTY {
        public static final /* synthetic */ PROPERTY[] $VALUES;
        public static final PROPERTY shieldPage;
        public String name = "shield_page";

        public String getName() {
            return this.name;
        }

        static {
            PROPERTY property = new PROPERTY();
            shieldPage = property;
            $VALUES = new PROPERTY[]{property};
        }

        public static PROPERTY[] values() {
            return (PROPERTY[]) $VALUES.clone();
        }

        public static PROPERTY valueOf(String str) {
            return (PROPERTY) Enum.valueOf(PROPERTY.class, str);
        }
    }

    public SuffixMetaEntity() {
        this.d = Integer.MIN_VALUE;
        this.i = Integer.MIN_VALUE;
        this.l = 1;
        this.f8313m = " ";
    }

    public SuffixMetaEntity(Parcel parcel) {
        this.d = Integer.MIN_VALUE;
        this.i = Integer.MIN_VALUE;
        this.l = 1;
        this.f8313m = " ";
        this.b = parcel.readString();
        this.c = parcel.createStringArrayList();
        this.d = parcel.readInt();
        this.i = parcel.readInt();
        this.n = (LaunchSceneConfig) parcel.readParcelable(ClassLoaderUtil.getApplicationClassLoader());
    }

    public final boolean LIZ(BdpShareBaseInfo bdpShareBaseInfo) {
        if (this.k == null) {
            return false;
        }
        if (Boolean.TRUE.equals(bdpShareBaseInfo.getExtraData("useTeamInvitationStyle"))) {
            return this.k.optBoolean("team", false);
        }
        return this.k.optBoolean(LiveAudienceAvatarConfig.DEFAULT, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeStringList(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.i);
        parcel.writeParcelable(this.n, 1);
    }
}
