package com.ss.android.ugc.aweme.sharer.ui;

import X.AbstractC20673315oG;
import X.C20673115oE;
import X.C580390Mio;
import X.InterfaceC1094210eTI;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SharePackage implements Parcelable {
    public final Builder builder;
    public final String description;
    public String distanceKm;
    public final ArrayList<String> eventTrackSourceList;
    public final Bundle extras;
    public final String identifier;
    public final boolean isFeedLiveShare;
    public String isLocal;
    public final String itemType;
    public final String title;
    public final String url;
    public final String urlV2;
    public final String urlV2Version;
    public static final C580390Mio Companion = new Object() { // from class: X.0Mio
    };
    public static final String[] miniProgramDesArr = {"microGameScreenshot", "hamlet_world"};
    public static final Parcelable.Creator<SharePackage> CREATOR = new Parcelable.Creator<SharePackage>() { // from class: X.0y63
        @Override // android.os.Parcelable.Creator
        public final SharePackage[] newArray(int i) {
            return new SharePackage[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SharePackage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.LIZ = parcel.readString();
            builder.LIZIZ = parcel.readString();
            builder.LIZJ = parcel.readString();
            builder.LIZLLL = parcel.readString();
            builder.LJ = parcel.readString();
            builder.LJFF = parcel.readString();
            builder.LJI = parcel.readString();
            try {
                builder.LJIIJ.putAll(parcel.readBundle(SharePackage.Builder.class.getClassLoader()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha10.ui.sha188", "papar3", "java/lang/Throwable", ProfileManager.VERSION);
            }
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            builder.LJIIJJI = z;
            builder.LJII = parcel.readString();
            builder.LJIIIIZZ = parcel.readString();
            parcel.readStringList(builder.LJIIIZ);
            return new SharePackage(builder);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean intercept(InterfaceC1094210eTI channel, Context context) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public boolean interceptSheetAction(SheetAction action, Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    public final String getDescription() {
        return this.description;
    }

    public String getDistanceKm() {
        return this.distanceKm;
    }

    public final ArrayList<String> getEventTrackSourceList() {
        return this.eventTrackSourceList;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlV2() {
        return this.urlV2;
    }

    public final String getUrlV2Version() {
        return this.urlV2Version;
    }

    public final boolean isFeedLiveShare() {
        return this.isFeedLiveShare;
    }

    public String isLocal() {
        return this.isLocal;
    }

    public final HashMap<String, String> getMobMap() {
        Serializable serializable = this.extras.getSerializable("extra_mob_map");
        if (serializable instanceof HashMap) {
            return (HashMap) serializable;
        }
        return null;
    }

    public static class Builder {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public String LJI;
        public String LJII = "";
        public String LJIIIIZZ = "";
        public final ArrayList<String> LJIIIZ = new ArrayList<>();
        public final Bundle LJIIJ = new Bundle();
        public boolean LJIIJJI;

        public final void LJ(String str) {
            this.LIZIZ = str;
        }

        public final void LJFF(boolean z) {
            this.LJIIJJI = z;
        }

        public final void LIZ(String desc) {
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.LIZLLL = desc;
        }

        public final void LJI(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.LIZJ = title;
        }

        public final void LJII(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.LJ = url;
        }

        public final Builder itemType(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.LIZ = type;
            return this;
        }

        public final void LIZIZ(String key, Serializable value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.LJIIJ.putSerializable(key, value);
        }

        public final void LIZJ(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.LJIIJ.putString(key, value);
        }

        public final void LIZLLL(String key, boolean z) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.LJIIJ.putBoolean(key, z);
        }
    }

    public void setDistanceKm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distanceKm = str;
    }

    public void setLocal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isLocal = str;
    }

    public final String getMobParam(String key) {
        HashMap map;
        Intrinsics.checkNotNullParameter(key, "key");
        Serializable serializable = this.extras.getSerializable("extra_mob_map");
        if (!(serializable instanceof HashMap) || (map = (HashMap) serializable) == null) {
            return null;
        }
        return (String) map.get(key);
    }

    public AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String str = null;
        return new C20673115oE(this.url, this.urlV2, this.urlV2Version, str, str, 24);
    }

    public SharePackage(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        Bundle bundle = new Bundle();
        this.extras = bundle;
        this.isLocal = "";
        this.distanceKm = "";
        String str = builder.LIZ;
        Intrinsics.checkNotNull(str);
        this.itemType = str;
        String str2 = builder.LIZIZ;
        this.identifier = str2 == null ? "" : str2;
        String str3 = builder.LIZJ;
        this.title = str3 == null ? "" : str3;
        String str4 = builder.LIZLLL;
        this.description = str4 == null ? "" : str4;
        String str5 = builder.LJ;
        this.url = str5 == null ? "" : str5;
        String str6 = builder.LJFF;
        this.urlV2 = str6 == null ? "" : str6;
        String str7 = builder.LJI;
        this.urlV2Version = str7 == null ? "" : str7;
        bundle.putAll(builder.LJIIJ);
        this.isFeedLiveShare = builder.LJIIJJI;
        String str8 = builder.LJII;
        setLocal(str8 == null ? "" : str8);
        String str9 = builder.LJIIIIZZ;
        setDistanceKm(str9 != null ? str9 : "");
        this.eventTrackSourceList = new ArrayList<>();
    }

    public final boolean intercept(DefaultChannel channel, Context context) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (channel.getOldAction() != null) {
            return false;
        }
        InterfaceC1094210eTI oldChannel = channel.getOldChannel();
        if (oldChannel != null) {
            return intercept(oldChannel, context);
        }
        return true;
    }

    public final void addMobParam(String key, String str) {
        HashMap map;
        Intrinsics.checkNotNullParameter(key, "key");
        Serializable serializable = this.extras.getSerializable("extra_mob_map");
        if (!(serializable instanceof HashMap) || (map = (HashMap) serializable) == null) {
            map = new HashMap();
            this.extras.putSerializable("extra_mob_map", map);
        }
        if (str == null) {
            str = "";
        }
        map.put(key, str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.itemType);
        dest.writeString(this.identifier);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.url);
        dest.writeString(this.urlV2);
        dest.writeString(this.urlV2Version);
        dest.writeBundle(this.extras);
        dest.writeInt(this.isFeedLiveShare ? 1 : 0);
        dest.writeString(isLocal());
        dest.writeString(getDistanceKm());
        dest.writeStringList(this.eventTrackSourceList);
    }
}
