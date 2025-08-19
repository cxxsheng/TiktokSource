package com.ss.android.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class CleanFile extends BaseCleanItem {
    public static final Parcelable.Creator<CleanFile> CREATOR = new Parcelable.Creator<CleanFile>() { // from class: com.ss.android.download.api.clean.CleanFile.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CleanFile[] newArray(int i) {
            return new CleanFile[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CleanFile createFromParcel(Parcel parcel) {
            return new CleanFile(parcel);
        }
    };
    public String classifyType;
    public String folderName;
    public boolean isEmptyFolder;
    public String parentFolderPath;

    @Override // com.ss.android.download.api.clean.BaseCleanItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClassifyType() {
        return this.classifyType;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public String getParentFolderPath() {
        return this.parentFolderPath;
    }

    public boolean isEmptyFolder() {
        return this.isEmptyFolder;
    }

    public CleanFile() {
        this.classifyType = "clean_file";
    }

    @Override // com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public JSONObject toJson() throws JSONException {
        JSONObject json = super.toJson();
        try {
            json.putOpt("parent_folder_path", this.parentFolderPath);
            json.putOpt("folder_name", this.folderName);
            json.putOpt("is_empty_folder", Boolean.valueOf(this.isEmptyFolder));
            json.putOpt("classify_type", getClassifyType());
            return json;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.cle.CleanFile", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return json;
        }
    }

    public void setEmptyFolder(boolean z) {
        this.isEmptyFolder = z;
    }

    public void setFolderName(String str) {
        this.folderName = str;
    }

    public void setParentFolderPath(String str) {
        this.parentFolderPath = str;
    }

    public CleanFile(Parcel parcel) {
        this.classifyType = "clean_file";
        this.parentFolderPath = parcel.readString();
        this.folderName = parcel.readString();
        this.isEmptyFolder = parcel.readInt() == 1;
        this.classifyType = parcel.readString();
    }

    @Override // com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public void parse(JSONObject jSONObject) {
        super.parse(jSONObject);
        this.parentFolderPath = jSONObject.optString("parent_folder_path");
        this.folderName = jSONObject.optString("folder_name");
        this.isEmptyFolder = jSONObject.optBoolean("is_empty_folder");
        this.classifyType = jSONObject.optString("classify_type");
    }

    @Override // com.ss.android.download.api.clean.BaseCleanItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.parentFolderPath);
        parcel.writeString(this.folderName);
        parcel.writeInt(this.isEmptyFolder ? 1 : 0);
        parcel.writeString(this.classifyType);
    }
}
