package com.ss.android.download.api.clean;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BaseCleanItem implements IJsonable, Parcelable {
    public static final Parcelable.Creator<BaseCleanItem> CREATOR = new Parcelable.Creator<BaseCleanItem>() { // from class: com.ss.android.download.api.clean.BaseCleanItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseCleanItem[] newArray(int i) {
            return new BaseCleanItem[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseCleanItem createFromParcel(Parcel parcel) {
            return new BaseCleanItem(parcel);
        }
    };
    public String absolutePath;
    public Drawable icon;
    public boolean isCheck;
    public String name;
    public long size;

    public int describeContents() {
        return 0;
    }

    public BaseCleanItem() {
    }

    public String getAbsolutePath() {
        return this.absolutePath;
    }

    public Drawable getIcon() {
        return this.icon;
    }

    public String getName() {
        return this.name;
    }

    public long getSize() {
        return this.size;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public String getSizeStr() {
        return getSizeStr(this.size);
    }

    @Override // com.ss.android.download.api.clean.IJsonable
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("absolute_path", this.absolutePath);
            jSONObject.putOpt("size", Long.valueOf(this.size));
            jSONObject.putOpt("name", this.name);
            jSONObject.putOpt("is_check", Boolean.valueOf(this.isCheck));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.cle.BaseCleanItem", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void setAbsolutePath(String str) {
        this.absolutePath = str;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public void setDrawable(Drawable drawable) {
        this.icon = drawable;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public BaseCleanItem(Parcel parcel) {
        this.absolutePath = parcel.readString();
        this.size = parcel.readLong();
        this.name = parcel.readString();
        this.isCheck = parcel.readInt() == 1;
    }

    @Override // com.ss.android.download.api.clean.IJsonable
    public void parse(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.absolutePath = jSONObject.optString("absolute_path");
            this.size = jSONObject.optLong("size");
            this.name = jSONObject.optString("name");
            this.isCheck = jSONObject.optBoolean("is_check");
        }
    }

    private String getSizeStr(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (j >= 1073741824) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(decimalFormat.format(j / 1.07374182E9f));
            sb.append("GB");
            return StringBuilderCache.release(sb);
        }
        if (j >= Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(decimalFormat.format(j / 1048576.0f));
            sb2.append("MB");
            return StringBuilderCache.release(sb2);
        }
        if (j >= 1024) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(decimalFormat.format(j / 1024.0f));
            sb3.append("KB");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(j);
        sb4.append("B");
        return StringBuilderCache.release(sb4);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.absolutePath);
        parcel.writeLong(this.size);
        parcel.writeString(this.name);
        parcel.writeInt(this.isCheck ? 1 : 0);
    }
}
