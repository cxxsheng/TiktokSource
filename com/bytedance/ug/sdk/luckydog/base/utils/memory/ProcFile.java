package com.bytedance.ug.sdk.luckydog.base.utils.memory;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.base.utils.memory.ProcFile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes21.dex */
public class ProcFile extends File implements Parcelable {
    public static final Parcelable.Creator<ProcFile> CREATOR = new Parcelable.Creator<ProcFile>() { // from class: X.0imi
        @Override // android.os.Parcelable.Creator
        public final ProcFile[] newArray(int i) {
            return new ProcFile[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProcFile createFromParcel(Parcel parcel) {
            return new ProcFile(parcel);
        }
    };
    public final String content;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.io.File
    public long length() {
        return this.content.length();
    }

    public ProcFile(String str) {
        super(str);
        this.content = readFile(str);
    }

    public ProcFile(Parcel parcel) {
        super(parcel.readString());
        this.content = parcel.readString();
    }

    public static String readFile(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
            try {
                String str2 = "";
                for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                    sb.append(str2);
                    sb.append(line);
                    str2 = "\n";
                }
                String string = sb.toString();
                try {
                    bufferedReader2.close();
                    return string;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.ut.mem.ProcFile", "reafi", "java/io/IOException", ProfileManager.VERSION);
                    return string;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.ba.ut.mem.ProcFile", "reafi", "java/io/IOException", ProfileManager.VERSION);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getAbsolutePath());
        parcel.writeString(this.content);
    }
}
