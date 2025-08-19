package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C1730050v0q;
import X.C20433714qi;
import X.C445510HSg;
import X.InterfaceC1735810vA8;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.FeedLiveSpringSetting;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public final class ActionbarShowInfo implements InterfaceC1735810vA8<ActionbarShowInfo>, Parcelable {
    public static final Parcelable.Creator<ActionbarShowInfo> CREATOR = new C445510HSg(ActionbarShowInfo.class);

    @SerializedName("index_local")
    public Integer a;

    @SerializedName("id")
    public String b;

    @SerializedName("operation")
    public Integer c;

    @SerializedName("resource")
    public String d;

    @SerializedName("resource_dark")
    public String e;

    @SerializedName("resource_configs")
    public Map<String, String> f;

    @SerializedName("resource_config_list")
    public List<ActionbarResourceConfigs> g;

    @SerializedName("display")
    public String h;

    @SerializedName("title_color")
    public String i;

    @SerializedName("title_color_dark")
    public String j;

    @SerializedName("background_color")
    public String k;

    @SerializedName("background_color_dark")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("title_color_with_background_image")
    public String f10845m;

    @SerializedName("background_color_with_background_image")
    public String n;

    @SerializedName("title_color_dark_with_background_image")
    public String o;

    @SerializedName("background_color_dark_with_background_image")
    public String p;

    @SerializedName("display_mode")
    public Integer q;

    @SerializedName("exp_mode")
    public Integer r;

    @SerializedName("start_time")
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("end_time")
    public Integer f10846t;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeString(this.b);
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.c.intValue());
        }
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeMap(this.f);
        parcel.writeTypedList(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.f10845m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        if (this.q == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.q.intValue());
        }
        if (this.r == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.r.intValue());
        }
        if (this.s == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.s.intValue());
        }
        if (this.f10846t == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.f10846t.intValue());
        }
    }

    public ActionbarShowInfo() {
    }

    public final String LIZJ() {
        return this.k;
    }

    public final String LIZLLL() {
        return this.l;
    }

    public final String LJ() {
        return this.p;
    }

    public final String LJFF() {
        return this.n;
    }

    public final String LJI() {
        return this.h;
    }

    public final Integer LJII() {
        return this.q;
    }

    public final Integer LJIIIIZZ() {
        return this.r;
    }

    public final Integer LJIIIZ() {
        return this.a;
    }

    public final Integer LJIIJ() {
        return this.c;
    }

    public final String LJIIJJI() {
        return this.d;
    }

    public final Map<String, String> LJIIL() {
        return this.f;
    }

    public final List<ActionbarResourceConfigs> LJIILIIL() {
        return this.g;
    }

    public final String LJIILJJIL() {
        return this.e;
    }

    public final String LJIILL() {
        return this.i;
    }

    public final String LJIILLIIL() {
        return this.j;
    }

    public final String LJIIZILJ() {
        return this.o;
    }

    public final String LJIJ() {
        return this.f10845m;
    }

    public final String getId() {
        return this.b;
    }

    @Override // X.InterfaceC1735810vA8
    public final String buildIndex() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append('_');
        sb.append(this.h);
        sb.append('_');
        sb.append(GsonUtil.LJIIJJI(this.f));
        sb.append('_');
        sb.append(GsonUtil.LJIIJJI(this.g));
        sb.append('_');
        sb.append(this.c);
        sb.append('_');
        String str = this.d;
        String path = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                path = new URL(str).getPath();
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.res2.act47", "extpatfur", "java/net/MalformedURLException", ProfileManager.VERSION);
            }
        }
        sb.append(path);
        return StringBuilderCache.release(sb);
    }

    public final boolean LJIJI() {
        int iIntValue;
        int iIntValue2;
        long jLongValue;
        long serverTime;
        Integer num = this.s;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = this.f10846t;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (iIntValue <= 0 && iIntValue2 <= 0) {
            return true;
        }
        FeedLiveSpringSetting.INSTANCE.getClass();
        if ((((Number) FeedLiveSpringSetting.LIZ.getValue()).intValue() & 4) > 0) {
            serverTime = PlatformAbility.LIZIZ.getSpecAct().getServerTime() * 1000;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            serverTime = jCurrentTimeMillis + jLongValue;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(serverTime);
        int i = (calendar.get(11) * 60 * 60) + (calendar.get(12) * 60) + calendar.get(13);
        if (iIntValue <= iIntValue2) {
            if (iIntValue > i || i > iIntValue2) {
                return false;
            }
            return true;
        }
        if (iIntValue <= i) {
            if (i > 86400) {
            }
            return true;
        }
        if (i < 0) {
            return false;
        }
        if (i > iIntValue2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1735810vA8
    public final void clearWithIndex(int i) {
        LIZIZ(this, null);
        this.a = Integer.valueOf(i);
    }

    @Override // X.InterfaceC1735810vA8
    public final ActionbarShowInfo buildIndexNode(int i) {
        ActionbarShowInfo actionbarShowInfo = (ActionbarShowInfo) GsonUtil.LJII(ActionbarShowInfo.class, GsonUtil.LJIIJJI(this));
        if (actionbarShowInfo == null) {
            actionbarShowInfo = new ActionbarShowInfo();
            LIZIZ(actionbarShowInfo, this);
        }
        actionbarShowInfo.a = Integer.valueOf(i);
        return actionbarShowInfo;
    }

    public ActionbarShowInfo(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Integer.valueOf(parcel.readInt());
        }
        this.b = parcel.readString();
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Integer.valueOf(parcel.readInt());
        }
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readHashMap(ActionbarShowInfo.class.getClassLoader());
        this.g = parcel.createTypedArrayList(ActionbarResourceConfigs.CREATOR);
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.f10845m = parcel.readString();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.readString();
        if (parcel.readByte() == 0) {
            this.q = null;
        } else {
            this.q = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.r = null;
        } else {
            this.r = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.s = null;
        } else {
            this.s = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.f10846t = null;
        } else {
            this.f10846t = Integer.valueOf(parcel.readInt());
        }
    }

    public final void LIZ(ActionbarShowInfo actionbarShowInfo) {
        String str = actionbarShowInfo.d;
        if (str != null) {
            this.d = str;
        }
        String str2 = actionbarShowInfo.e;
        if (str2 != null) {
            this.e = str2;
        }
        String str3 = actionbarShowInfo.h;
        if (str3 != null) {
            this.h = str3;
        }
        Integer num = actionbarShowInfo.q;
        if (num != null) {
            this.q = Integer.valueOf(num.intValue());
        }
        String str4 = actionbarShowInfo.i;
        if (str4 != null) {
            this.i = str4;
        }
        String str5 = actionbarShowInfo.j;
        if (str5 != null) {
            this.j = str5;
        }
        String str6 = actionbarShowInfo.k;
        if (str6 != null) {
            this.k = str6;
        }
        String str7 = actionbarShowInfo.l;
        if (str7 != null) {
            this.l = str7;
        }
        String str8 = actionbarShowInfo.f10845m;
        if (str8 != null) {
            this.f10845m = str8;
        }
        String str9 = actionbarShowInfo.o;
        if (str9 != null) {
            this.o = str9;
        }
        String str10 = actionbarShowInfo.n;
        if (str10 != null) {
            this.n = str10;
        }
        String str11 = actionbarShowInfo.p;
        if (str11 != null) {
            this.p = str11;
        }
        Integer num2 = actionbarShowInfo.r;
        if (num2 != null) {
            this.r = Integer.valueOf(num2.intValue());
        }
        Integer num3 = actionbarShowInfo.s;
        if (num3 != null) {
            this.s = Integer.valueOf(num3.intValue());
        }
        Integer num4 = actionbarShowInfo.f10846t;
        if (num4 != null) {
            this.f10846t = Integer.valueOf(num4.intValue());
        }
        List<ActionbarResourceConfigs> list = actionbarShowInfo.g;
        if (list != null) {
            this.g = list;
        }
        Map<String, String> map = actionbarShowInfo.f;
        if (map != null) {
            this.f = map;
        }
    }

    public static void LIZIZ(ActionbarShowInfo actionbarShowInfo, ActionbarShowInfo actionbarShowInfo2) {
        Integer num;
        String str;
        Integer num2;
        String str2;
        String str3;
        Map<String, String> map;
        List<ActionbarResourceConfigs> list;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6 = null;
        if (actionbarShowInfo2 != null) {
            num = actionbarShowInfo2.a;
        } else {
            num = null;
        }
        actionbarShowInfo.a = num;
        if (actionbarShowInfo2 != null) {
            str = actionbarShowInfo2.b;
        } else {
            str = null;
        }
        actionbarShowInfo.b = str;
        if (actionbarShowInfo2 != null) {
            num2 = actionbarShowInfo2.c;
        } else {
            num2 = null;
        }
        actionbarShowInfo.c = num2;
        if (actionbarShowInfo2 != null) {
            str2 = actionbarShowInfo2.d;
        } else {
            str2 = null;
        }
        actionbarShowInfo.d = str2;
        if (actionbarShowInfo2 != null) {
            str3 = actionbarShowInfo2.e;
        } else {
            str3 = null;
        }
        actionbarShowInfo.e = str3;
        if (actionbarShowInfo2 != null) {
            map = actionbarShowInfo2.f;
        } else {
            map = null;
        }
        actionbarShowInfo.f = map;
        if (actionbarShowInfo2 != null) {
            list = actionbarShowInfo2.g;
        } else {
            list = null;
        }
        actionbarShowInfo.g = list;
        if (actionbarShowInfo2 != null) {
            str4 = actionbarShowInfo2.h;
        } else {
            str4 = null;
        }
        actionbarShowInfo.h = str4;
        if (actionbarShowInfo2 != null) {
            str5 = actionbarShowInfo2.i;
        } else {
            str5 = null;
        }
        actionbarShowInfo.i = str5;
        if (actionbarShowInfo2 != null) {
            str6 = actionbarShowInfo2.j;
        } else {
            str6 = null;
        }
        actionbarShowInfo.j = str6;
        if (actionbarShowInfo2 != null) {
            str7 = actionbarShowInfo2.k;
        } else {
            str7 = null;
        }
        actionbarShowInfo.k = str7;
        if (actionbarShowInfo2 != null) {
            str8 = actionbarShowInfo2.l;
        } else {
            str8 = null;
        }
        actionbarShowInfo.l = str8;
        if (actionbarShowInfo2 != null) {
            str9 = actionbarShowInfo2.f10845m;
        } else {
            str9 = null;
        }
        actionbarShowInfo.f10845m = str9;
        if (actionbarShowInfo2 != null) {
            str10 = actionbarShowInfo2.n;
        } else {
            str10 = null;
        }
        actionbarShowInfo.n = str10;
        if (actionbarShowInfo2 != null) {
            str11 = actionbarShowInfo2.o;
        } else {
            str11 = null;
        }
        actionbarShowInfo.o = str11;
        if (actionbarShowInfo2 != null) {
            str12 = actionbarShowInfo2.p;
        } else {
            str12 = null;
        }
        actionbarShowInfo.p = str12;
        if (actionbarShowInfo2 != null) {
            num3 = actionbarShowInfo2.q;
        } else {
            num3 = null;
        }
        actionbarShowInfo.q = num3;
        if (actionbarShowInfo2 != null) {
            num4 = actionbarShowInfo2.r;
        } else {
            num4 = null;
        }
        actionbarShowInfo.r = num4;
        if (actionbarShowInfo2 != null) {
            num5 = actionbarShowInfo2.s;
        } else {
            num5 = null;
        }
        actionbarShowInfo.s = num5;
        if (actionbarShowInfo2 != null) {
            num6 = actionbarShowInfo2.f10846t;
        }
        actionbarShowInfo.f10846t = num6;
    }
}
