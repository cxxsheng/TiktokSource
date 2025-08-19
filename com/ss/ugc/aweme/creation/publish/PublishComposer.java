package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.base.Text;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.BindAweme;
import com.ss.ugc.aweme.creation.publish.Challenge;
import com.ss.ugc.aweme.creation.publish.Cover;
import com.ss.ugc.aweme.creation.publish.DualCamera;
import com.ss.ugc.aweme.creation.publish.Hotspot;
import com.ss.ugc.aweme.creation.publish.Mission;
import com.ss.ugc.aweme.creation.publish.Permission;
import com.ss.ugc.aweme.creation.publish.Preview;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creation.publish.PublishSettings;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class PublishComposer implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishComposer> CREATOR = new Parcelable.Creator<PublishComposer>() { // from class: X.0KgN
        @Override // android.os.Parcelable.Creator
        public final PublishComposer[] newArray(int i) {
            return new PublishComposer[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishComposer createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Text text = (Text) parcel.readParcelable(PublishComposer.class.getClassLoader());
            Anchor anchor = (Anchor) parcel.readParcelable(PublishComposer.class.getClassLoader());
            Permission permission = (Permission) parcel.readParcelable(PublishComposer.class.getClassLoader());
            LandingStrategy landingStrategy = (LandingStrategy) parcel.readParcelable(PublishComposer.class.getClassLoader());
            PublishSettings publishSettings = (PublishSettings) parcel.readParcelable(PublishComposer.class.getClassLoader());
            Hotspot hotspot = (Hotspot) parcel.readParcelable(PublishComposer.class.getClassLoader());
            DualCamera dualCamera = (DualCamera) parcel.readParcelable(PublishComposer.class.getClassLoader());
            Mission mission = (Mission) parcel.readParcelable(PublishComposer.class.getClassLoader());
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readParcelable(PublishComposer.class.getClassLoader()));
            }
            return new PublishComposer(text, anchor, permission, landingStrategy, publishSettings, hotspot, dualCamera, mission, linkedHashMap, (Challenge) parcel.readParcelable(PublishComposer.class.getClassLoader()), (BindAweme) parcel.readParcelable(PublishComposer.class.getClassLoader()), (Cover) parcel.readParcelable(PublishComposer.class.getClassLoader()), (Preview) parcel.readParcelable(PublishComposer.class.getClassLoader()));
        }
    };

    @SerializedName("anchor")
    public Anchor anchor;

    @SerializedName("bind_aweme")
    public BindAweme bindAweme;

    @SerializedName("challenge")
    public Challenge challenge;

    @SerializedName("customized_publish_mob")
    public Map<String, CustomizedPublishMob> customizedPublishMob;

    @SerializedName("dual_camera")
    public DualCamera dualCamera;

    @SerializedName("hotspot")
    public Hotspot hotspot;

    @SerializedName("landing_strategy")
    public LandingStrategy landingStrategy;

    @SerializedName("mission")
    public Mission mission;

    @SerializedName("permission")
    public Permission permission;

    @SerializedName("publishCover")
    public Cover publishcover;

    @SerializedName("publishPreview")
    public Preview publishpreview;

    @SerializedName("settings")
    public PublishSettings settings;

    @SerializedName("text")
    public Text text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.text, i);
        dest.writeParcelable(this.anchor, i);
        dest.writeParcelable(this.permission, i);
        dest.writeParcelable(this.landingStrategy, i);
        dest.writeParcelable(this.settings, i);
        dest.writeParcelable(this.hotspot, i);
        dest.writeParcelable(this.dualCamera, i);
        dest.writeParcelable(this.mission, i);
        Map<String, CustomizedPublishMob> map = this.customizedPublishMob;
        dest.writeInt(map.size());
        for (Map.Entry<String, CustomizedPublishMob> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeParcelable(entry.getValue(), i);
        }
        dest.writeParcelable(this.challenge, i);
        dest.writeParcelable(this.bindAweme, i);
        dest.writeParcelable(this.publishcover, i);
        dest.writeParcelable(this.publishpreview, i);
    }

    public final Anchor getAnchor() {
        return this.anchor;
    }

    public final BindAweme getBindAweme() {
        return this.bindAweme;
    }

    public final Challenge getChallenge() {
        return this.challenge;
    }

    public final Map<String, CustomizedPublishMob> getCustomizedPublishMob() {
        return this.customizedPublishMob;
    }

    public final DualCamera getDualCamera() {
        return this.dualCamera;
    }

    public final Hotspot getHotspot() {
        return this.hotspot;
    }

    public final LandingStrategy getLandingStrategy() {
        return this.landingStrategy;
    }

    public final Mission getMission() {
        return this.mission;
    }

    public final Permission getPermission() {
        return this.permission;
    }

    public final Cover getPublishcover() {
        return this.publishcover;
    }

    public final Preview getPublishpreview() {
        return this.publishpreview;
    }

    public final PublishSettings getSettings() {
        return this.settings;
    }

    public final Text getText() {
        return this.text;
    }

    public PublishComposer() {
        this(null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null);
    }

    public final void setAnchor(Anchor anchor) {
        this.anchor = anchor;
    }

    public final void setBindAweme(BindAweme bindAweme) {
        this.bindAweme = bindAweme;
    }

    public final void setChallenge(Challenge challenge) {
        this.challenge = challenge;
    }

    public final void setDualCamera(DualCamera dualCamera) {
        this.dualCamera = dualCamera;
    }

    public final void setHotspot(Hotspot hotspot) {
        this.hotspot = hotspot;
    }

    public final void setLandingStrategy(LandingStrategy landingStrategy) {
        this.landingStrategy = landingStrategy;
    }

    public final void setMission(Mission mission) {
        this.mission = mission;
    }

    public final void setPermission(Permission permission) {
        this.permission = permission;
    }

    public final void setPublishcover(Cover cover) {
        this.publishcover = cover;
    }

    public final void setPublishpreview(Preview preview) {
        this.publishpreview = preview;
    }

    public final void setSettings(PublishSettings publishSettings) {
        this.settings = publishSettings;
    }

    public final void setText(Text text) {
        this.text = text;
    }

    public final void setCustomizedPublishMob(Map<String, CustomizedPublishMob> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.customizedPublishMob = map;
    }

    public PublishComposer(Text text, Anchor anchor, Permission permission, LandingStrategy landingStrategy, PublishSettings publishSettings, Hotspot hotspot, DualCamera dualCamera, Mission mission, Map<String, CustomizedPublishMob> customizedPublishMob, Challenge challenge, BindAweme bindAweme, Cover cover, Preview preview) {
        Intrinsics.checkNotNullParameter(customizedPublishMob, "customizedPublishMob");
        this.text = text;
        this.anchor = anchor;
        this.permission = permission;
        this.landingStrategy = landingStrategy;
        this.settings = publishSettings;
        this.hotspot = hotspot;
        this.dualCamera = dualCamera;
        this.mission = mission;
        this.customizedPublishMob = customizedPublishMob;
        this.challenge = challenge;
        this.bindAweme = bindAweme;
        this.publishcover = cover;
        this.publishpreview = preview;
    }
}
