package com.ss.android.ugc.aweme.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ViewPagerOnPageChange2Config implements Parcelable {
    public static final Parcelable.Creator<ViewPagerOnPageChange2Config> CREATOR = new C445510HSg(ViewPagerOnPageChange2Config.class);

    @SerializedName("enable")
    public final int a;

    @SerializedName("scene_config")
    public final ViewPagerOnPageChange2SceneConfig b;

    @SerializedName("ad_config")
    public final ViewPagerOnPageChange2AdConfig c;

    @SerializedName("live_config")
    public final ViewPagerOnPageChange2LiveConfig d;

    @SerializedName("familiar_config")
    public final ViewPagerOnPageChange2FamiliarConfig e;

    @SerializedName("player_event_config")
    public final ViewPagerOnPageChange2PlayerEventConfig f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewPagerOnPageChange2Config)) {
            return false;
        }
        ViewPagerOnPageChange2Config viewPagerOnPageChange2Config = (ViewPagerOnPageChange2Config) obj;
        return this.a == viewPagerOnPageChange2Config.a && Intrinsics.areEqual(this.b, viewPagerOnPageChange2Config.b) && Intrinsics.areEqual(this.c, viewPagerOnPageChange2Config.c) && Intrinsics.areEqual(this.d, viewPagerOnPageChange2Config.d) && Intrinsics.areEqual(this.e, viewPagerOnPageChange2Config.e) && Intrinsics.areEqual(this.f, viewPagerOnPageChange2Config.f);
    }

    public final int hashCode() {
        int i = this.a * 31;
        ViewPagerOnPageChange2SceneConfig viewPagerOnPageChange2SceneConfig = this.b;
        int iHashCode = (i + (viewPagerOnPageChange2SceneConfig == null ? 0 : viewPagerOnPageChange2SceneConfig.hashCode())) * 31;
        ViewPagerOnPageChange2AdConfig viewPagerOnPageChange2AdConfig = this.c;
        int iHashCode2 = (iHashCode + (viewPagerOnPageChange2AdConfig == null ? 0 : viewPagerOnPageChange2AdConfig.hashCode())) * 31;
        ViewPagerOnPageChange2LiveConfig viewPagerOnPageChange2LiveConfig = this.d;
        int iHashCode3 = (iHashCode2 + (viewPagerOnPageChange2LiveConfig == null ? 0 : viewPagerOnPageChange2LiveConfig.hashCode())) * 31;
        ViewPagerOnPageChange2FamiliarConfig viewPagerOnPageChange2FamiliarConfig = this.e;
        int iHashCode4 = (iHashCode3 + (viewPagerOnPageChange2FamiliarConfig == null ? 0 : viewPagerOnPageChange2FamiliarConfig.hashCode())) * 31;
        ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfig = this.f;
        return iHashCode4 + (viewPagerOnPageChange2PlayerEventConfig != null ? viewPagerOnPageChange2PlayerEventConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewPagerOnPageChange2Config(enable=");
        sb.append(this.a);
        sb.append(", sceneConfig=");
        sb.append(this.b);
        sb.append(", adConfig=");
        sb.append(this.c);
        sb.append(", liveConfig=");
        sb.append(this.d);
        sb.append(", familiarConfig=");
        sb.append(this.e);
        sb.append(", playerEventConfig=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
        parcel.writeParcelable(this.d, i);
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f, i);
    }

    public final ViewPagerOnPageChange2AdConfig LIZ() {
        return this.c;
    }

    public final int LIZIZ() {
        return this.a;
    }

    public final ViewPagerOnPageChange2FamiliarConfig LIZJ() {
        return this.e;
    }

    public final ViewPagerOnPageChange2LiveConfig LIZLLL() {
        return this.d;
    }

    public final ViewPagerOnPageChange2PlayerEventConfig LJ() {
        return this.f;
    }

    public final ViewPagerOnPageChange2SceneConfig LJFF() {
        return this.b;
    }

    public ViewPagerOnPageChange2Config() {
        this(1, new ViewPagerOnPageChange2SceneConfig(1, new ArrayList()), new ViewPagerOnPageChange2AdConfig(1), new ViewPagerOnPageChange2LiveConfig(1), new ViewPagerOnPageChange2FamiliarConfig(1), new ViewPagerOnPageChange2PlayerEventConfig(1, -1.0f, 0.2f, 0, 17L, 1, 1300, 1));
    }

    public ViewPagerOnPageChange2Config(Parcel parcel) {
        this(1, new ViewPagerOnPageChange2SceneConfig(1, new ArrayList()), new ViewPagerOnPageChange2AdConfig(1), new ViewPagerOnPageChange2LiveConfig(1), new ViewPagerOnPageChange2FamiliarConfig(1), new ViewPagerOnPageChange2PlayerEventConfig(1, -1.0f, 0.2f, 0, 17L, 1, 1300, 1));
        this.a = parcel.readInt();
        this.b = (ViewPagerOnPageChange2SceneConfig) parcel.readParcelable(ViewPagerOnPageChange2SceneConfig.class.getClassLoader());
        this.c = (ViewPagerOnPageChange2AdConfig) parcel.readParcelable(ViewPagerOnPageChange2AdConfig.class.getClassLoader());
        this.d = (ViewPagerOnPageChange2LiveConfig) parcel.readParcelable(ViewPagerOnPageChange2LiveConfig.class.getClassLoader());
        this.e = (ViewPagerOnPageChange2FamiliarConfig) parcel.readParcelable(ViewPagerOnPageChange2FamiliarConfig.class.getClassLoader());
        this.f = (ViewPagerOnPageChange2PlayerEventConfig) parcel.readParcelable(ViewPagerOnPageChange2PlayerEventConfig.class.getClassLoader());
    }

    public ViewPagerOnPageChange2Config(int i, ViewPagerOnPageChange2SceneConfig viewPagerOnPageChange2SceneConfig, ViewPagerOnPageChange2AdConfig viewPagerOnPageChange2AdConfig, ViewPagerOnPageChange2LiveConfig viewPagerOnPageChange2LiveConfig, ViewPagerOnPageChange2FamiliarConfig viewPagerOnPageChange2FamiliarConfig, ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfig) {
        this.a = i;
        this.b = viewPagerOnPageChange2SceneConfig;
        this.c = viewPagerOnPageChange2AdConfig;
        this.d = viewPagerOnPageChange2LiveConfig;
        this.e = viewPagerOnPageChange2FamiliarConfig;
        this.f = viewPagerOnPageChange2PlayerEventConfig;
    }
}
