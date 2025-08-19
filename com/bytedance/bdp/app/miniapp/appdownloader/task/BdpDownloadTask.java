package com.bytedance.bdp.app.miniapp.appdownloader.task;

import X.C19778412Jv;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ParcelUtils;
import com.tt.miniapp.util.ProcessUtils;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BdpDownloadTask implements Parcelable {
    public static final Parcelable.Creator<BdpDownloadTask> CREATOR = new Parcelable.Creator<BdpDownloadTask>() { // from class: X.12Jr
        @Override // android.os.Parcelable.Creator
        public final BdpDownloadTask[] newArray(int i) {
            return new BdpDownloadTask[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BdpDownloadTask createFromParcel(Parcel parcel) {
            return new BdpDownloadTask(parcel);
        }
    };
    public Integer a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final JSONArray f;
    public final String g;
    public final JSONObject h;
    public final boolean i;
    public String j;
    public String k;
    public final JSONObject l;

    /* renamed from: m, reason: collision with root package name */
    public String f7415m;
    public String n;
    public String o;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.n, this.o);
    }

    public final int LIZ() {
        if (this.a == null && !TextUtils.isEmpty(this.c)) {
            this.a = Integer.valueOf(C19778412Jv.LIZIZ(this.c));
        }
        Integer num = this.a;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public BdpDownloadTask(DownloadModel downloadModel) {
        this.b = downloadModel.id;
        this.c = downloadModel.downloadUrl;
        this.d = downloadModel.appName;
        this.e = downloadModel.pkgName;
        this.f = downloadModel.backupUrls;
        this.g = downloadModel.icon;
        JSONObject jSONObject = downloadModel.extra;
        this.h = jSONObject;
        this.i = downloadModel.downloadInMainProcess;
        if (jSONObject != null) {
            this.j = jSONObject.optString("product_type");
        }
    }

    public final void LIZIZ(BdpAppContext bdpAppContext) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        this.k = appInfo.getBdpLog();
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (schemeInfo != null) {
            this.f7415m = schemeInfo.toSchema();
        }
        this.n = bdpAppContext.getUniqueId();
        this.o = ProcessUtils.getProcessIdentify();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BdpDownloadTask bdpDownloadTask = (BdpDownloadTask) obj;
        if (Objects.equals(this.a, bdpDownloadTask.a) && Objects.equals(this.n, bdpDownloadTask.n) && Objects.equals(this.o, bdpDownloadTask.o)) {
            return true;
        }
        return false;
    }

    public BdpDownloadTask(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Integer.valueOf(parcel.readInt());
        }
        this.b = parcel.readLong();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = ParcelUtils.readJSONArray(parcel);
        this.g = parcel.readString();
        this.h = ParcelUtils.readJSONObject(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = ParcelUtils.readJSONObject(parcel);
        this.f7415m = parcel.readString();
        this.n = parcel.readString();
        this.o = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeLong(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        ParcelUtils.writeJSONArray(parcel, this.f);
        parcel.writeString(this.g);
        ParcelUtils.writeJSONObject(parcel, this.h);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        ParcelUtils.writeJSONObject(parcel, this.l);
        parcel.writeString(this.f7415m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
    }
}
