package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.exp.DashBitrateCacheExp;
import com.ss.android.ugc.aweme.exp.DashBitrateFormatExp;
import com.ss.ugc.aweme.BitrateAudioStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class DashVideoInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<DashVideoInfo> CREATOR = new C445510HSg(DashVideoInfo.class);
    public List<BitrateAudioStruct> audioBitrates;
    public double duration;
    public String format;
    public Boolean hasDashBitrate;
    public String meta;
    public List<BitRate> videoBitrates;
    public String videoId;
    public String videoModelStr;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeString(this.videoModelStr);
        parcel.writeString(this.videoId);
        parcel.writeTypedList(this.videoBitrates);
        parcel.writeTypedList(this.audioBitrates);
        parcel.writeString(this.meta);
        parcel.writeDouble(this.duration);
        parcel.writeString(this.format);
        if (this.hasDashBitrate == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.hasDashBitrate.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
    }

    public List<BitrateAudioStruct> getAudioBitrates() {
        return this.audioBitrates;
    }

    public double getDuration() {
        return this.duration;
    }

    public String getFormat() {
        return this.format;
    }

    public String getMeta() {
        return this.meta;
    }

    public List<BitRate> getVideoBitrates() {
        return this.videoBitrates;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoModelStrDirectly() {
        return this.videoModelStr;
    }

    public static DashVideoInfo invalidInfo() {
        return new DashVideoInfo();
    }

    public DashVideoInfo() {
        this.videoModelStr = "";
        this.videoId = "";
        this.videoBitrates = new ArrayList();
        this.audioBitrates = new ArrayList();
        this.meta = "";
        this.format = "";
    }

    public boolean isValid() {
        if (TextUtils.isEmpty(this.videoModelStr) && !hasDashBitrate()) {
            return false;
        }
        return true;
    }

    public boolean hasDashBitrate() {
        Boolean bool;
        if (((Boolean) DashBitrateFormatExp.LIZ.getValue()).booleanValue()) {
            return TextUtils.equals("dash", this.format);
        }
        if (((Boolean) DashBitrateCacheExp.LIZ.getValue()).booleanValue() && (bool = this.hasDashBitrate) != null) {
            return bool.booleanValue();
        }
        calculateHasDashBitrate();
        return this.hasDashBitrate.booleanValue();
    }

    public void calculateHasDashBitrate() {
        if (((Boolean) DashBitrateFormatExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (!TextUtils.isEmpty(this.meta)) {
            try {
                if (TextUtils.equals(new JSONObject(this.meta).optString("format"), "dash")) {
                    this.hasDashBitrate = Boolean.TRUE;
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.das3", "cal2hadasbit1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.hasDashBitrate = Boolean.FALSE;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DashVideoInfo{videoModelStr='");
        sb.append(this.videoModelStr);
        sb.append('\'');
        sb.append(", videoId='");
        sb.append(this.videoId);
        sb.append('\'');
        sb.append(", videoBitrates=");
        sb.append(this.videoBitrates);
        sb.append(", audioBitrates=");
        sb.append(this.audioBitrates);
        sb.append(", meta='");
        sb.append(this.meta);
        sb.append('\'');
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", format='");
        sb.append(this.format);
        sb.append('\'');
        sb.append(", hasDashBitrate=");
        sb.append(this.hasDashBitrate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0261 A[Catch: all -> 0x0331, TryCatch #0 {all -> 0x0331, blocks: (B:116:0x0248, B:118:0x0254, B:119:0x0258, B:120:0x025b, B:122:0x0261, B:123:0x0263, B:125:0x026f, B:126:0x0275, B:128:0x027e, B:129:0x0284, B:131:0x028d, B:132:0x028f, B:134:0x029a, B:135:0x029c, B:137:0x02a7, B:138:0x02a9, B:140:0x02b2, B:142:0x02b6, B:143:0x02b8, B:145:0x02c3, B:147:0x02c7, B:148:0x02c9, B:150:0x02d4, B:152:0x02d8, B:153:0x02da, B:155:0x02e5, B:156:0x02e7, B:169:0x0309, B:171:0x031d, B:173:0x032b), top: B:185:0x0248 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026f A[Catch: all -> 0x0331, TryCatch #0 {all -> 0x0331, blocks: (B:116:0x0248, B:118:0x0254, B:119:0x0258, B:120:0x025b, B:122:0x0261, B:123:0x0263, B:125:0x026f, B:126:0x0275, B:128:0x027e, B:129:0x0284, B:131:0x028d, B:132:0x028f, B:134:0x029a, B:135:0x029c, B:137:0x02a7, B:138:0x02a9, B:140:0x02b2, B:142:0x02b6, B:143:0x02b8, B:145:0x02c3, B:147:0x02c7, B:148:0x02c9, B:150:0x02d4, B:152:0x02d8, B:153:0x02da, B:155:0x02e5, B:156:0x02e7, B:169:0x0309, B:171:0x031d, B:173:0x032b), top: B:185:0x0248 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027e A[Catch: all -> 0x0331, TryCatch #0 {all -> 0x0331, blocks: (B:116:0x0248, B:118:0x0254, B:119:0x0258, B:120:0x025b, B:122:0x0261, B:123:0x0263, B:125:0x026f, B:126:0x0275, B:128:0x027e, B:129:0x0284, B:131:0x028d, B:132:0x028f, B:134:0x029a, B:135:0x029c, B:137:0x02a7, B:138:0x02a9, B:140:0x02b2, B:142:0x02b6, B:143:0x02b8, B:145:0x02c3, B:147:0x02c7, B:148:0x02c9, B:150:0x02d4, B:152:0x02d8, B:153:0x02da, B:155:0x02e5, B:156:0x02e7, B:169:0x0309, B:171:0x031d, B:173:0x032b), top: B:185:0x0248 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028d A[Catch: all -> 0x0331, TryCatch #0 {all -> 0x0331, blocks: (B:116:0x0248, B:118:0x0254, B:119:0x0258, B:120:0x025b, B:122:0x0261, B:123:0x0263, B:125:0x026f, B:126:0x0275, B:128:0x027e, B:129:0x0284, B:131:0x028d, B:132:0x028f, B:134:0x029a, B:135:0x029c, B:137:0x02a7, B:138:0x02a9, B:140:0x02b2, B:142:0x02b6, B:143:0x02b8, B:145:0x02c3, B:147:0x02c7, B:148:0x02c9, B:150:0x02d4, B:152:0x02d8, B:153:0x02da, B:155:0x02e5, B:156:0x02e7, B:169:0x0309, B:171:0x031d, B:173:0x032b), top: B:185:0x0248 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029a A[Catch: all -> 0x0331, TryCatch #0 {all -> 0x0331, blocks: (B:116:0x0248, B:118:0x0254, B:119:0x0258, B:120:0x025b, B:122:0x0261, B:123:0x0263, B:125:0x026f, B:126:0x0275, B:128:0x027e, B:129:0x0284, B:131:0x028d, B:132:0x028f, B:134:0x029a, B:135:0x029c, B:137:0x02a7, B:138:0x02a9, B:140:0x02b2, B:142:0x02b6, B:143:0x02b8, B:145:0x02c3, B:147:0x02c7, B:148:0x02c9, B:150:0x02d4, B:152:0x02d8, B:153:0x02da, B:155:0x02e5, B:156:0x02e7, B:169:0x0309, B:171:0x031d, B:173:0x032b), top: B:185:0x0248 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a7 A[Catch: all -> 0x0331, TryCatch #0 {all -> 0x0331, blocks: (B:116:0x0248, B:118:0x0254, B:119:0x0258, B:120:0x025b, B:122:0x0261, B:123:0x0263, B:125:0x026f, B:126:0x0275, B:128:0x027e, B:129:0x0284, B:131:0x028d, B:132:0x028f, B:134:0x029a, B:135:0x029c, B:137:0x02a7, B:138:0x02a9, B:140:0x02b2, B:142:0x02b6, B:143:0x02b8, B:145:0x02c3, B:147:0x02c7, B:148:0x02c9, B:150:0x02d4, B:152:0x02d8, B:153:0x02da, B:155:0x02e5, B:156:0x02e7, B:169:0x0309, B:171:0x031d, B:173:0x032b), top: B:185:0x0248 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02e5 A[Catch: all -> 0x0331, TryCatch #0 {all -> 0x0331, blocks: (B:116:0x0248, B:118:0x0254, B:119:0x0258, B:120:0x025b, B:122:0x0261, B:123:0x0263, B:125:0x026f, B:126:0x0275, B:128:0x027e, B:129:0x0284, B:131:0x028d, B:132:0x028f, B:134:0x029a, B:135:0x029c, B:137:0x02a7, B:138:0x02a9, B:140:0x02b2, B:142:0x02b6, B:143:0x02b8, B:145:0x02c3, B:147:0x02c7, B:148:0x02c9, B:150:0x02d4, B:152:0x02d8, B:153:0x02da, B:155:0x02e5, B:156:0x02e7, B:169:0x0309, B:171:0x031d, B:173:0x032b), top: B:185:0x0248 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getVideoModelStr() {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.DashVideoInfo.getVideoModelStr():java.lang.String");
    }

    public void setVideoModelStrDirectly(String str) {
        this.videoModelStr = str;
    }

    public static DashVideoInfo fromStr(String str) {
        if (str == null) {
            return null;
        }
        DashVideoInfo dashVideoInfo = new DashVideoInfo();
        dashVideoInfo.videoModelStr = str;
        return dashVideoInfo;
    }

    public static DashVideoInfo fromVideoUrlModel(VideoUrlModel videoUrlModel) {
        if (videoUrlModel == null) {
            return null;
        }
        DashVideoInfo dashVideoInfo = new DashVideoInfo();
        dashVideoInfo.videoModelStr = videoUrlModel.getDashVideoModelStrDirectly();
        dashVideoInfo.videoId = videoUrlModel.getOriginUri();
        dashVideoInfo.videoBitrates = videoUrlModel.getRawBitRate();
        dashVideoInfo.audioBitrates = videoUrlModel.getAudioBitrate();
        dashVideoInfo.meta = videoUrlModel.getMeta();
        dashVideoInfo.duration = videoUrlModel.getDuration();
        dashVideoInfo.format = videoUrlModel.getBitrateFormat();
        return dashVideoInfo;
    }

    public DashVideoInfo(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.videoModelStr = "";
        this.videoId = "";
        this.videoBitrates = new ArrayList();
        this.audioBitrates = new ArrayList();
        this.meta = "";
        this.format = "";
        this.videoModelStr = parcel.readString();
        this.videoId = parcel.readString();
        this.videoBitrates = parcel.createTypedArrayList(BitRate.CREATOR);
        this.audioBitrates = parcel.createTypedArrayList(BitrateAudioStruct.CREATOR);
        this.meta = parcel.readString();
        this.duration = parcel.readDouble();
        this.format = parcel.readString();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.hasDashBitrate = boolValueOf;
    }

    public static DashVideoInfo fromVideo(String str, Video video) {
        if (video == null) {
            return null;
        }
        DashVideoInfo dashVideoInfo = new DashVideoInfo();
        dashVideoInfo.videoId = str;
        dashVideoInfo.videoModelStr = video.dVideoModel;
        dashVideoInfo.videoBitrates = video.bitRate;
        dashVideoInfo.audioBitrates = video.bitRateAudio;
        dashVideoInfo.meta = video.meta;
        dashVideoInfo.duration = video.videoLength;
        dashVideoInfo.format = video.format;
        return dashVideoInfo;
    }

    public DashVideoInfo(String str, String str2, List<BitRate> list, List<BitrateAudioStruct> list2, String str3, double d, String str4) {
        this.videoModelStr = "";
        this.videoId = "";
        this.videoBitrates = new ArrayList();
        new ArrayList();
        this.videoModelStr = str;
        this.videoId = str2;
        this.videoBitrates = list;
        this.audioBitrates = list2;
        this.meta = str3;
        this.duration = d;
        this.format = str4;
    }
}
