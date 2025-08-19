package com.ss.android.vesdk;

import X.AbstractC1757240vih;
import X.C1765120vvP;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.vesdk.VERecordData;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VERecordData implements Parcelable {
    public String concatAudio;
    public String concatVideo;
    public List<VERecordSegmentData> mSegmentDataList;
    public boolean mUseMusic;
    public static final Parcelable.Creator<VERecordData> CREATOR = new Parcelable.Creator<VERecordData>() { // from class: X.0viC
        @Override // android.os.Parcelable.Creator
        public final VERecordData[] newArray(int i) {
            return new VERecordData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VERecordData createFromParcel(Parcel parcel) {
            return new VERecordData(parcel);
        }
    };
    public static final String TAG = "VERecordData";
    public static final String[] DATAFIELD = {"counts", "audioLengths", "speeds", "musicStartTime", "encodeMode", "offset", "videoQuality", "random", "duatStartTime", "audioEffects", "newSync", "encodeMethod", "videoLengths"};
    public static final String[] suffixs = {"_frag_v", "_frag_a"};

    /* loaded from: classes5.dex */
    public enum FILETYPE {
        AUDIO,
        VIDEO
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static final class VERecordSegmentData implements Parcelable {
        public static final Parcelable.Creator<VERecordSegmentData> CREATOR = new Parcelable.Creator<VERecordSegmentData>() { // from class: X.0vgl
            @Override // android.os.Parcelable.Creator
            public final VERecordData.VERecordSegmentData[] newArray(int i) {
                return new VERecordData.VERecordSegmentData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VERecordData.VERecordSegmentData createFromParcel(Parcel parcel) {
                return new VERecordData.VERecordSegmentData(parcel);
            }
        };
        public String mAudio;
        public long mAudioLength;
        public long mCutTrimIn;
        public long mCutTrimOut;
        public boolean mEnable;
        public ROTATE_DEGREE mRotate;
        public float mSpeed;
        public long mTrimIn;
        public long mTrimOut;
        public String mVideo;
        public long mVideoLength;
        public float mVideoSpeed;
        public boolean mWithNoSpeedBoth;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public long getCutTrimIn() {
            return this.mCutTrimIn;
        }

        public long getCutTrimOut() {
            return this.mCutTrimOut;
        }

        public VERecordSegmentData(Parcel parcel) {
            boolean z;
            this.mVideoSpeed = 1.0f;
            this.mVideo = parcel.readString();
            this.mAudio = parcel.readString();
            this.mVideoLength = parcel.readLong();
            this.mAudioLength = parcel.readLong();
            this.mVideoSpeed = parcel.readFloat();
            this.mSpeed = parcel.readFloat();
            this.mRotate = (ROTATE_DEGREE) parcel.readParcelable(ROTATE_DEGREE.class.getClassLoader());
            this.mTrimIn = parcel.readLong();
            this.mTrimOut = parcel.readLong();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.mEnable = z;
            this.mCutTrimIn = parcel.readLong();
            this.mCutTrimOut = parcel.readLong();
            this.mWithNoSpeedBoth = parcel.readByte() != 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mVideo);
            parcel.writeString(this.mAudio);
            parcel.writeLong(this.mVideoLength);
            parcel.writeLong(this.mAudioLength);
            parcel.writeFloat(this.mVideoSpeed);
            parcel.writeFloat(this.mSpeed);
            parcel.writeParcelable(this.mRotate, i);
            parcel.writeLong(this.mTrimIn);
            parcel.writeLong(this.mTrimOut);
            parcel.writeByte(this.mEnable ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.mCutTrimIn);
            parcel.writeLong(this.mCutTrimOut);
            parcel.writeByte(this.mWithNoSpeedBoth ? (byte) 1 : (byte) 0);
        }

        public VERecordSegmentData(String str, long j, String str2, long j2, float f, long j3, long j4, boolean z) {
            this.mVideoSpeed = 1.0f;
            this.mVideo = str;
            this.mAudio = str2;
            this.mVideoLength = j;
            this.mAudioLength = j2;
            this.mSpeed = f;
            this.mTrimIn = j3;
            this.mCutTrimIn = j3;
            this.mTrimOut = j4;
            this.mCutTrimOut = j4;
            this.mEnable = z;
        }

        public VERecordSegmentData(String str, long j, String str2, long j2, float f, float f2, ROTATE_DEGREE rotate_degree, long j3, long j4, boolean z) {
            this.mVideo = str;
            this.mAudio = str2;
            this.mVideoLength = j;
            this.mAudioLength = j2;
            this.mVideoSpeed = f;
            this.mSpeed = f2;
            this.mRotate = rotate_degree;
            this.mTrimIn = j3;
            this.mCutTrimIn = j3;
            this.mTrimOut = j4;
            this.mCutTrimOut = j4;
            this.mEnable = z;
        }
    }

    public VERecordData() {
    }

    public List<VERecordSegmentData> getSegmentData() {
        return this.mSegmentDataList;
    }

    public boolean isUseMusic() {
        return this.mUseMusic;
    }

    public boolean isSegmentOriginLenth() {
        for (VERecordSegmentData vERecordSegmentData : this.mSegmentDataList) {
            long j = (vERecordSegmentData.mTrimOut - vERecordSegmentData.mTrimIn) / 1000;
            long j2 = (vERecordSegmentData.mCutTrimOut - vERecordSegmentData.mCutTrimIn) / 1000;
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("segmentData.mTrimOut: ");
            sb.append(vERecordSegmentData.mTrimOut);
            sb.append(" segmentData.mTrimIn: ");
            sb.append(vERecordSegmentData.mTrimIn);
            sb.append(" segmentData.mVideoLength: ");
            sb.append(vERecordSegmentData.mVideoLength);
            C1765120vvP.LIZ(str, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("segmentData.mCutTrimOut: ");
            sb2.append(vERecordSegmentData.mCutTrimOut);
            sb2.append(" segmentData.mCutTrimIn: ");
            sb2.append(vERecordSegmentData.mCutTrimIn);
            sb2.append(" segmentData.mAudioLength: ");
            sb2.append(vERecordSegmentData.mAudioLength);
            C1765120vvP.LIZ(str, StringBuilderCache.release(sb2));
            if (vERecordSegmentData.mEnable) {
                long j3 = vERecordSegmentData.mVideoLength;
                if (j < j3 / 1000 || j2 < j3 / 1000) {
                }
            }
            C1765120vvP.LIZJ(str, "is not Segment Origin Lenth");
            return false;
        }
        return true;
    }

    public VERecordData(Parcel parcel) {
        boolean z;
        this.mSegmentDataList = parcel.createTypedArrayList(VERecordSegmentData.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mUseMusic = z;
        this.concatVideo = parcel.readString();
        this.concatAudio = parcel.readString();
    }

    public VERecordSegmentData removeSegmentData(int i) {
        String str = TAG;
        C1765120vvP.LJI(str, "removeSegmentData...");
        if (i >= 0 && i < this.mSegmentDataList.size()) {
            return this.mSegmentDataList.remove(i);
        }
        C1765120vvP.LIZJ(str, "Parameter error");
        return null;
    }

    public VERecordData(List<VERecordSegmentData> list, boolean z) {
        this.mSegmentDataList = list;
        this.mUseMusic = z;
    }

    public int addSegmentData(int i, VERecordSegmentData vERecordSegmentData) {
        String str = TAG;
        C1765120vvP.LJI(str, "addSegmentData...");
        if (i >= 0 && i <= this.mSegmentDataList.size()) {
            this.mSegmentDataList.add(i, vERecordSegmentData);
            return 0;
        }
        C1765120vvP.LIZJ(str, "Parameter error");
        return -100;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.mSegmentDataList);
        parcel.writeByte(this.mUseMusic ? (byte) 1 : (byte) 0);
        parcel.writeString(this.concatVideo);
        parcel.writeString(this.concatAudio);
    }

    public VERecordSegmentData replaceSegmentData(int i, VERecordData vERecordData) {
        List<VERecordSegmentData> list;
        String str = TAG;
        C1765120vvP.LJI(str, "replaceSegmentData...");
        if (i >= 0 && i < this.mSegmentDataList.size() && (list = vERecordData.mSegmentDataList) != null && list.size() != 0) {
            VERecordSegmentData vERecordSegmentDataRemove = this.mSegmentDataList.remove(i);
            long j = vERecordSegmentDataRemove.mVideoLength;
            Iterator<VERecordSegmentData> it = vERecordData.mSegmentDataList.iterator();
            long j2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VERecordSegmentData next = it.next();
                if ((next.mVideoLength + j2) - j >= 0) {
                    long j3 = j - j2;
                    next.mAudioLength = j3;
                    next.mVideoLength = j3;
                    next.mCutTrimOut = j3;
                    next.mTrimOut = j3;
                    this.mSegmentDataList.add(i, next);
                    break;
                }
                this.mSegmentDataList.add(i, next);
                j2 += next.mVideoLength;
                i++;
            }
            return vERecordSegmentDataRemove;
        }
        C1765120vvP.LIZJ(str, "Parameter error");
        return null;
    }

    public int setTimeRange(long j, long j2) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTimeRange, start: ");
        sb.append(j);
        sb.append(" end: ");
        sb.append(j2);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        if (j2 <= j) {
            return -100;
        }
        long j3 = 0;
        for (VERecordSegmentData vERecordSegmentData : this.mSegmentDataList) {
            long j4 = vERecordSegmentData.mTrimOut;
            long j5 = vERecordSegmentData.mTrimIn;
            long j6 = j4 - j5;
            if (j3 < j || j3 + j6 > j2) {
                if (j3 + j6 > j && j3 < j2) {
                    long j7 = (j - j3) + j5;
                    long j8 = (j2 - j3) + j5;
                    if (j7 > j5) {
                        j5 = j7;
                    }
                    vERecordSegmentData.mCutTrimIn = j5;
                    if (j8 <= j4) {
                        j4 = j8;
                    }
                    vERecordSegmentData.mCutTrimOut = j4;
                } else {
                    vERecordSegmentData.mCutTrimIn = 0L;
                    vERecordSegmentData.mCutTrimOut = 0L;
                    vERecordSegmentData.mEnable = false;
                }
            }
            j3 += j6;
        }
        return 0;
    }

    public static int covertJsonToRecordData(String str, JSONObject jSONObject) throws IOException {
        if (TextUtils.isEmpty(str)) {
            C1765120vvP.LIZJ(TAG, "Segmented video path is empty.");
            return -100;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(File.separatorChar);
        sb.append("");
        if (!str.endsWith(StringBuilderCache.release(sb))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(File.separatorChar);
            str = StringBuilderCache.release(sb2);
        }
        try {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("data.txt");
            File file = new File(StringBuilderCache.release(sb3));
            file.createNewFile();
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            int i = 0;
            while (true) {
                String[] strArr = DATAFIELD;
                if (i < strArr.length) {
                    JSONArray jSONArray = (JSONArray) jSONObject.get(strArr[i]);
                    String strRelease = "";
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append(jSONArray.get(i2));
                        strRelease = StringBuilderCache.release(sb4);
                        if (i2 != jSONArray.length() - 1) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(strRelease);
                            sb5.append("\t");
                            strRelease = StringBuilderCache.release(sb5);
                        }
                    }
                    bufferedWriter.write(strRelease);
                    bufferedWriter.write("\n");
                    i++;
                } else {
                    bufferedWriter.close();
                    return 0;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecordData", "covertJsonToRecordData", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ(TAG, "Reading file contents error");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public static JSONObject covertRecordDataToJson(String str, boolean z) throws JSONException, IOException {
        if (TextUtils.isEmpty(str)) {
            C1765120vvP.LIZJ(TAG, "Segmented video path is empty.");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(File.separatorChar);
        sb.append("");
        if (!str.endsWith(StringBuilderCache.release(sb))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(File.separatorChar);
            str = StringBuilderCache.release(sb2);
        }
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("data.txt");
        String strRelease = StringBuilderCache.release(sb3);
        File file = new File(strRelease);
        if (!file.exists()) {
            String str2 = TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(" is not exist");
            C1765120vvP.LIZJ(str2, StringBuilderCache.release(sb4));
            return null;
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file));
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            for (String str3 : DATAFIELD) {
                String line = bufferedReader.readLine();
                if (TextUtils.isEmpty(line) && str3 != "offset") {
                    return null;
                }
                if (str3 == "counts") {
                    Integer.valueOf(line).intValue();
                }
                String[] strArrSplit = line.split("\t");
                JSONArray jSONArray = new JSONArray();
                for (String str4 : strArrSplit) {
                    jSONArray.put(str4);
                }
                jSONObject.put(str3, jSONArray);
            }
            bufferedReader.close();
            inputStreamReader.close();
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecordData", "covertRecordDataToJson", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ(TAG, "Reading file contents error");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static VERecordData create(AbstractC1757240vih abstractC1757240vih, boolean z) throws IOException {
        String strRelease;
        long jLongValue;
        long jLongValue2;
        String strLJ = abstractC1757240vih.LJ();
        if (TextUtils.isEmpty(strLJ)) {
            C1765120vvP.LIZJ(TAG, "Segmented video path is empty.");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(File.separatorChar);
        sb.append("");
        if (!strLJ.endsWith(StringBuilderCache.release(sb))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLJ);
            sb2.append(File.separatorChar);
            strLJ = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strLJ);
        sb3.append("data.txt");
        String strRelease2 = StringBuilderCache.release(sb3);
        File file = new File(strRelease2);
        String[] strArrSplit = new String[0];
        if (!file.exists()) {
            String str = TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(" is not exist");
            C1765120vvP.LIZJ(str, StringBuilderCache.release(sb4));
            return null;
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file));
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                C1765120vvP.LIZJ(TAG, "not found count");
                return null;
            }
            int iIntValue = Integer.valueOf(line).intValue();
            String line2 = bufferedReader.readLine();
            if (TextUtils.isEmpty(line2)) {
                C1765120vvP.LIZJ(TAG, "not found audioLength");
                return null;
            }
            String[] strArrSplit2 = line2.split("\t");
            String line3 = bufferedReader.readLine();
            if (TextUtils.isEmpty(line3)) {
                C1765120vvP.LIZJ(TAG, "not found speed");
                return null;
            }
            String[] strArrSplit3 = line3.split("\t");
            String line4 = bufferedReader.readLine();
            if (TextUtils.isEmpty(line4)) {
                C1765120vvP.LIZJ(TAG, "not found music start time");
                return null;
            }
            String[] strArrSplit4 = line4.split("\t");
            int i = 0;
            do {
                bufferedReader.readLine();
                i++;
            } while (i < 8);
            String line5 = bufferedReader.readLine();
            if (TextUtils.isEmpty(line5)) {
                C1765120vvP.LJI(TAG, "not found video length");
            } else {
                strArrSplit = line5.split("\t");
            }
            bufferedReader.close();
            inputStreamReader.close();
            if (iIntValue != 0 && iIntValue == strArrSplit2.length && iIntValue == strArrSplit3.length) {
                VERecordData vERecordData = new VERecordData();
                vERecordData.mSegmentDataList = new LinkedList();
                int i2 = 1;
                if (strArrSplit4.length == iIntValue && z) {
                    vERecordData.mUseMusic = true;
                } else {
                    vERecordData.mUseMusic = false;
                }
                do {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strLJ);
                    sb5.append(i2);
                    sb5.append("_frag_v");
                    String strRelease3 = StringBuilderCache.release(sb5);
                    if (vERecordData.mUseMusic) {
                        strRelease = "";
                    } else {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strLJ);
                        sb6.append(i2);
                        sb6.append("_frag_a");
                        strRelease = StringBuilderCache.release(sb6);
                    }
                    if (vERecordData.mUseMusic) {
                        if (strArrSplit4.length > i2) {
                            jLongValue2 = Long.valueOf(strArrSplit4[i2]).longValue() - Long.valueOf(strArrSplit4[i2 - 1]).longValue();
                        } else {
                            if (strArrSplit.length >= i2) {
                                jLongValue2 = Long.valueOf(strArrSplit[i2 - 1]).longValue();
                            }
                            int[] iArr = new int[10];
                            TEVideoUtils.getVideoFileInfo(strRelease3, iArr);
                            jLongValue = iArr[3] * 1000;
                            String str2 = TAG;
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("audioLength is 0, use file length: ");
                            sb7.append(jLongValue);
                            C1765120vvP.LJI(str2, StringBuilderCache.release(sb7));
                            vERecordData.mSegmentDataList.add(new VERecordSegmentData(strRelease3, jLongValue, strRelease, jLongValue, Float.valueOf(strArrSplit3[i2 - 1]).floatValue(), 0L, jLongValue, true));
                            i2++;
                        }
                        jLongValue = jLongValue2 * 1000;
                    } else {
                        jLongValue = Long.valueOf(strArrSplit2[i2 - 1]).longValue();
                    }
                    if (jLongValue <= 0) {
                        int[] iArr2 = new int[10];
                        TEVideoUtils.getVideoFileInfo(strRelease3, iArr2);
                        jLongValue = iArr2[3] * 1000;
                        String str22 = TAG;
                        StringBuilder sb72 = StringBuilderCache.get();
                        sb72.append("audioLength is 0, use file length: ");
                        sb72.append(jLongValue);
                        C1765120vvP.LJI(str22, StringBuilderCache.release(sb72));
                    }
                    vERecordData.mSegmentDataList.add(new VERecordSegmentData(strRelease3, jLongValue, strRelease, jLongValue, Float.valueOf(strArrSplit3[i2 - 1]).floatValue(), 0L, jLongValue, true));
                    i2++;
                } while (i2 <= iIntValue);
                return vERecordData;
            }
            C1765120vvP.LIZJ(TAG, "Read file contents error, segmented information mismatch!");
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecordData", "c", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ(TAG, "Reading file contents error");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String getVideoRecordFilePath(String str, int i, FILETYPE filetype) {
        String str2;
        if (filetype == FILETYPE.VIDEO) {
            str2 = "_frag_v";
        } else {
            str2 = "_frag_a";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
