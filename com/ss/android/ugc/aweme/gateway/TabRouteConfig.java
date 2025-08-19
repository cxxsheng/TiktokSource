package com.ss.android.ugc.aweme.gateway;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TabRouteConfig implements Parcelable {
    public static final Parcelable.Creator<TabRouteConfig> CREATOR = new Parcelable.Creator<TabRouteConfig>() { // from class: X.1BKp
        @Override // android.os.Parcelable.Creator
        public final TabRouteConfig[] newArray(int i) {
            return new TabRouteConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TabRouteConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TabRouteConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readBundle(TabRouteConfig.class.getClassLoader()));
        }
    };
    public final String a;
    public final String b;
    public String c;
    public Bundle d;
    public String e;
    public Bundle f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabRouteConfig(String enterFrom, String enterMethod, String routeCid) {
        this(enterFrom, enterMethod, routeCid, 0);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(routeCid, "routeCid");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabRouteConfig)) {
            return false;
        }
        TabRouteConfig tabRouteConfig = (TabRouteConfig) obj;
        return Intrinsics.areEqual(this.a, tabRouteConfig.a) && Intrinsics.areEqual(this.b, tabRouteConfig.b) && Intrinsics.areEqual(this.c, tabRouteConfig.c) && Intrinsics.areEqual(this.d, tabRouteConfig.d);
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeBundle(this.d);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabRouteConfig(enterFrom='");
        sb.append(this.a);
        sb.append("', enterMethod='");
        sb.append(this.b);
        sb.append("', routeCid='");
        sb.append(this.c);
        sb.append("', bundleExtras=");
        sb.append(this.d);
        sb.append(", originalUri='");
        sb.append(this.e);
        sb.append("', intentExtras='");
        sb.append(this.f);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ TabRouteConfig(String str, String str2, String str3, int i) {
        this(str, str2, str3, new Bundle());
    }

    public TabRouteConfig(String enterFrom, String enterMethod, String routeCid, Bundle bundle) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(routeCid, "routeCid");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.a = enterFrom;
        this.b = enterMethod;
        this.c = routeCid;
        this.d = bundle;
        this.e = "";
        this.f = new Bundle();
    }
}
