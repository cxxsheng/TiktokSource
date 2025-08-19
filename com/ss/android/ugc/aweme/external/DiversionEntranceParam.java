package com.ss.android.ugc.aweme.external;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DiversionEntranceParam implements Parcelable {
    public static final Parcelable.Creator<DiversionEntranceParam> CREATOR = new Parcelable.Creator<DiversionEntranceParam>() { // from class: X.12dD
        @Override // android.os.Parcelable.Creator
        public final DiversionEntranceParam[] newArray(int i) {
            return new DiversionEntranceParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DiversionEntranceParam createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarSceneValueOf = ShowFeedDiversionBottomBarScene.valueOf(parcel.readString());
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            String string3 = parcel.readString();
            int i = parcel.readInt();
            HashMap map = new HashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                map.put(parcel.readString(), parcel.readString());
            }
            int i3 = parcel.readInt();
            HashMap map2 = new HashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                map2.put(parcel.readString(), parcel.readString());
            }
            return new DiversionEntranceParam(string, arrayListCreateStringArrayList, z, showFeedDiversionBottomBarSceneValueOf, string2, z2, z3, z4, z5, string3, map, map2);
        }
    };
    public final String a;
    public final List<String> b;
    public final boolean c;
    public final ShowFeedDiversionBottomBarScene d;
    public final String e;
    public final boolean f;
    public boolean g;
    public boolean h;
    public final boolean i;
    public final String j;
    public final HashMap<String, String> k;
    public final HashMap<String, String> l;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public DiversionEntranceParam() {
        boolean z = false;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 4095);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeStringList(this.b);
        dest.writeInt(this.c ? 1 : 0);
        dest.writeString(this.d.name());
        dest.writeString(this.e);
        dest.writeInt(this.f ? 1 : 0);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeInt(this.h ? 1 : 0);
        dest.writeInt(this.i ? 1 : 0);
        dest.writeString(this.j);
        HashMap<String, String> map = this.k;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        HashMap<String, String> map2 = this.l;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
    }

    public final boolean LIZ() {
        if (this.f && this.g) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.i && !DisableMiniDiversion.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.h && !DisableMiniDiversion.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final String LIZJ(String trackId) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        if (Intrinsics.areEqual(trackId, this.a)) {
            return this.j;
        }
        return null;
    }

    public final void LIZIZ(String str, String str2) {
        if (str.length() != 0 && str2 != null) {
            this.l.put(str, str2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DiversionEntranceParam(String str, List list, ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene, String str2, boolean z, boolean z2, String str3, HashMap map, HashMap map2, int i) {
        boolean z3;
        boolean zIsMiniLunaDefaultPopupInterceptPlay;
        HashMap map3 = map2;
        HashMap map4 = map;
        boolean z4 = z2;
        String str4 = str2;
        boolean z5 = z;
        ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene2 = showFeedDiversionBottomBarScene;
        List list2 = list;
        String str5 = (i & 1) != 0 ? null : str;
        list2 = (i & 2) != 0 ? null : list2;
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        showFeedDiversionBottomBarScene2 = (i & 8) != 0 ? ShowFeedDiversionBottomBarScene.NORMAL : showFeedDiversionBottomBarScene2;
        str4 = (i & 16) != 0 ? "guide_use_default" : str4;
        z5 = (i & 32) != 0 ? false : z5;
        z4 = (i & 128) != 0 ? false : z4;
        if ((i & 256) != 0) {
            zIsMiniLunaDefaultPopupInterceptPlay = MusicABTest.createIMusicABTestbyMonsterPlugin(false).isMiniLunaDefaultPopupInterceptPlay();
        } else {
            zIsMiniLunaDefaultPopupInterceptPlay = false;
        }
        this(str5, list2, z3, showFeedDiversionBottomBarScene2, str4, z5, false, z4, zIsMiniLunaDefaultPopupInterceptPlay, (i & 512) == 0 ? str3 : null, (i & 1024) != 0 ? new HashMap() : map4, (i & 2048) != 0 ? new HashMap() : map3);
    }

    public DiversionEntranceParam(String str, List<String> list, boolean z, ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene, String showCoverLunaAnchorScene, boolean z2, boolean z3, boolean z4, boolean z5, String str2, HashMap<String, String> extra, HashMap<String, String> diversionEntranceLogExtra) {
        Intrinsics.checkNotNullParameter(showFeedDiversionBottomBarScene, "showFeedDiversionBottomBarScene");
        Intrinsics.checkNotNullParameter(showCoverLunaAnchorScene, "showCoverLunaAnchorScene");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(diversionEntranceLogExtra, "diversionEntranceLogExtra");
        this.a = str;
        this.b = list;
        this.c = z;
        this.d = showFeedDiversionBottomBarScene;
        this.e = showCoverLunaAnchorScene;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = str2;
        this.k = extra;
        this.l = diversionEntranceLogExtra;
    }
}
