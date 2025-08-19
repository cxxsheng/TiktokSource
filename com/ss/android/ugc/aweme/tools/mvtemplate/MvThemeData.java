package com.ss.android.ugc.aweme.tools.mvtemplate;

import X.C2317371Fga;
import X.C619602Nb;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class MvThemeData implements Parcelable {
    public static final Parcelable.Creator<MvThemeData> CREATOR = new Parcelable.Creator<MvThemeData>() { // from class: X.0RjJ
        @Override // android.os.Parcelable.Creator
        public final MvThemeData[] newArray(int i) {
            return new MvThemeData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MvThemeData createFromParcel(Parcel parcel) {
            return new MvThemeData(parcel);
        }
    };
    public boolean A;
    public Effect a;
    public List<String> b;
    public int c;
    public int d;
    public String e;
    public String f;
    public String g;
    public int h;
    public int i;
    public final boolean j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13617m;
    public String n;
    public String o;
    public List<String> p;
    public int q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13618t;
    public EffectSdkExtra u;
    public BirthdayBlessMvParam v;
    public Bundle w;
    public ArrayList<String> x;
    public String y;
    public String z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public MvThemeData() {
    }

    public final String LIZ() {
        Effect effect = this.a;
        if (effect != null) {
            return effect.getUnzipPath();
        }
        return null;
    }

    public final String LIZJ() {
        Effect effect = this.a;
        if (effect != null) {
            return effect.getEffectId();
        }
        return null;
    }

    public final List<String> LIZLLL() {
        Effect effect = this.a;
        if (effect != null) {
            return effect.getMusic();
        }
        return null;
    }

    public final String LJ() {
        Effect effect = this.a;
        if (effect == null || effect.getName() == null) {
            return "";
        }
        return this.a.getName();
    }

    public final String LIZIZ() {
        UrlModel fileUrl;
        Effect effect = this.a;
        if (effect != null && (fileUrl = effect.getFileUrl()) != null && !C619602Nb.LIZ(fileUrl.getUrlList())) {
            return fileUrl.getUrlList().get(0);
        }
        return null;
    }

    public MvThemeData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.a = (Effect) parcel.readParcelable(ApplicationHolder.getApplication().getClassLoader());
        this.b = parcel.createStringArrayList();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.k = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f13617m = z3;
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.f13618t = z4;
        this.v = (BirthdayBlessMvParam) parcel.readSerializable();
        if (this.x == null) {
            this.x = new ArrayList<>();
        }
        parcel.readStringList(this.x);
        this.y = parcel.readString();
        this.z = parcel.readString();
        this.A = parcel.readByte() != 0;
    }

    public final void LJFF(Effect effect) {
        this.a = effect;
        if (effect != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.a.getExtra());
                this.c = jSONObject.optInt("template_min_material", 0);
                this.d = jSONObject.optInt("template_max_material", 0);
                this.e = jSONObject.optString("template_video_cover", "");
                this.f = jSONObject.optString("template_picture_cover", "");
                this.g = jSONObject.optString("template_pic_fill_mode", "AspectFit");
                this.h = jSONObject.optInt("template_pic_input_width", OpenOptimizeTakePhotoMaxW.OPTION_W);
                this.i = jSONObject.optInt("template_pic_input_height", OpenOptimizeTakePhotoMaxH.OPTION_H);
                this.k = jSONObject.optInt("template_type", 0);
                this.n = jSONObject.optString("mv_algorithm_hint");
                this.o = jSONObject.optString("mv_auto_save_toast");
                this.s = jSONObject.optString("mv_resolution_limited_toast");
                this.q = jSONObject.optInt("mv_resolution_limited_width");
                this.r = jSONObject.optInt("mv_resolution_limited_height");
                this.p = (List) C2317371Fga.LIZIZ.fromJson(jSONObject.optString("mv_server_algorithm_result_save_keys"), new TypeToken<List<String>>() { // from class: X.08BG
                }.getType());
                this.f13618t = jSONObject.optBoolean("is_commerce_music", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.mvt1", "paex", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Effect effect2 = this.a;
        if (effect2 != null && !TextUtils.isEmpty(effect2.getSdkExtra())) {
            this.u = (EffectSdkExtra) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, this.a.getSdkExtra(), EffectSdkExtra.class);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeStringList(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.k);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13617m ? (byte) 1 : (byte) 0);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeStringList(this.p);
        parcel.writeByte(this.f13618t ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.v);
        parcel.writeStringList(this.x);
        parcel.writeString(this.y);
        parcel.writeString(this.z);
        parcel.writeByte(this.A ? (byte) 1 : (byte) 0);
    }
}
