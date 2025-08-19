package com.ss.ttvideoengine.model;

import X.C20050913Qq;
import X.C437410Gym;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class BareVideoInfo extends VideoInfo {
    public int LIZ;
    public int LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Resolution LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public List<String> LJIJJLI;
    public List<C20050913Qq> LJIL;
    public int LJJ;
    public String LJJI;
    public int LJJIFFI;
    public long LJJII;
    public String LJJIII;

    @Override // com.ss.ttvideoengine.model.VideoInfo, X.C0IM3
    public final C437410Gym getBitrateFitterInfo() {
        return null;
    }

    public enum GearType {
        Frame(0),
        TimeInSecond(1);

        public int gearType;

        public int getGearType() {
            return this.gearType;
        }

        public void setGearType(int i) {
            this.gearType = i;
        }

        GearType(int i) {
            this.gearType = i;
        }
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, X.C0IM3
    public final int getMediatype() {
        return this.LIZ;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, X.C0IM3
    public final Resolution getResolution() {
        return this.LJIILL;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final JSONObject toBashJsonObject() {
        return super.toBashJsonObject();
    }

    public BareVideoInfo() {
        super(null);
        this.LIZ = -1;
        this.LJII = -1L;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final VideoInfo copyInfo() {
        BareVideoInfo bareVideoInfo = new BareVideoInfo();
        bareVideoInfo.LJIJJLI = new ArrayList(this.LJIJJLI);
        bareVideoInfo.mMainUrl = this.mMainUrl;
        bareVideoInfo.mBackupUrl1 = this.mBackupUrl1;
        bareVideoInfo.mBackupUrl2 = this.mBackupUrl2;
        bareVideoInfo.mBackupUrl3 = this.mBackupUrl3;
        bareVideoInfo.LIZLLL = this.LIZLLL;
        bareVideoInfo.LJ = this.LJ;
        bareVideoInfo.mEncrypt = this.mEncrypt;
        bareVideoInfo.LJIJ = this.LJIJ;
        bareVideoInfo.mGbr = this.mGbr;
        bareVideoInfo.mStorePath = this.mStorePath;
        bareVideoInfo.mVType = this.mVType;
        bareVideoInfo.LJIIL = this.LJIIL;
        bareVideoInfo.mDefinition = this.mDefinition;
        bareVideoInfo.preloadSize = this.preloadSize;
        bareVideoInfo.playLoadMinStep = this.playLoadMinStep;
        bareVideoInfo.playLoadMaxStep = this.playLoadMaxStep;
        bareVideoInfo.LJI = this.LJI;
        bareVideoInfo.mVideoDuration = this.mVideoDuration;
        bareVideoInfo.preloadInterval = this.preloadInterval;
        bareVideoInfo.useVideoProxy = this.useVideoProxy;
        bareVideoInfo.isAutoDefinition = this.isAutoDefinition;
        bareVideoInfo.LJIILLIIL = this.LJIILLIIL;
        bareVideoInfo.LJIIIIZZ = this.LJIIIIZZ;
        bareVideoInfo.LJIILJJIL = this.LJIILJJIL;
        bareVideoInfo.LJIIJJI = this.LJIIJJI;
        bareVideoInfo.LIZ = this.LIZ;
        bareVideoInfo.mRealBitrate = this.mRealBitrate;
        bareVideoInfo.mInfoId = this.mInfoId;
        bareVideoInfo.LJFF = this.LJFF;
        bareVideoInfo.LJIJJ = this.LJIJJ;
        bareVideoInfo.LJJ = this.LJJ;
        bareVideoInfo.LIZIZ = this.LIZIZ;
        bareVideoInfo.LIZJ = this.LIZJ;
        bareVideoInfo.LJJI = this.LJJI;
        return bareVideoInfo;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final Map<String, Object> toMediaInfo() throws JSONException {
        String str;
        int index;
        HashMap map = new HashMap();
        map.put("file_id", getValueStr(28));
        if (this.LIZ == VideoRef.TYPE_VIDEO) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        map.put("media_type", str);
        map.put("file_size", Long.valueOf(getValueLong(12)));
        map.put("bitrate", Integer.valueOf(getValueInt(3)));
        map.put("quality", getValueStr(18));
        map.put("definition", getValueStr(7));
        Resolution resolution = this.LJIILL;
        if (resolution != null) {
            index = resolution.getIndex();
        } else {
            index = 0;
        }
        map.put("resolution", Integer.valueOf(index));
        map.put("width", Integer.valueOf(getValueInt(1)));
        map.put("height", Integer.valueOf(getValueInt(2)));
        map.put("codec", getValueStr(8));
        map.put("urls", getValueStrArr(16));
        map.put("file_hash", getValueStr(15));
        map.put("info_id", Integer.valueOf(getValueInt(42)));
        map.put("is_optional_gear", Boolean.valueOf(getValueBool(100)));
        if (getValueInt(51) > 0) {
            map.put("additional_flag", Integer.valueOf(getValueInt(51)));
        }
        map.put("segment_size_info", getValueStr(50));
        if (!TextUtils.isEmpty(this.LJJI)) {
            map.put("decode_complexity", this.LJJI);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            map.put("video_extra", this.LJJIII);
        }
        if (this.LJIL != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                Iterator it = ((ArrayList) this.LJIL).iterator();
                while (it.hasNext()) {
                    C20050913Qq c20050913Qq = (C20050913Qq) it.next();
                    GearType gearType = c20050913Qq.LIZ;
                    if (gearType == GearType.Frame) {
                        jSONObject.put("g_" + c20050913Qq.LIZIZ, c20050913Qq.LIZJ);
                    } else if (gearType == GearType.TimeInSecond) {
                        jSONObject.put("t_" + c20050913Qq.LIZIZ, c20050913Qq.LIZJ);
                    }
                }
                map.put("preload_gear_data", jSONObject);
                return map;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.mo.bar9", "tmedi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return map;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final Map<String, Object> toSelectMediaInfo() {
        String str;
        HashMap map = new HashMap();
        if (this.LIZ == VideoRef.TYPE_VIDEO) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        map.put("media_type", str);
        map.put("file_size", Long.valueOf(getValueLong(12)));
        map.put("bitrate", Integer.valueOf(getValueInt(3)));
        map.put("definition", getValueStr(7));
        map.put("file_hash", getValueStr(15));
        map.put("codec", getValueStr(8));
        if (getValueInt(51) > 0) {
            map.put("additional_flag", Integer.valueOf(getValueInt(51)));
        }
        if (getValueFloat(52) > 0.0f) {
            map.put("enhance_type", Float.valueOf(getValueFloat(52)));
        }
        if (!TextUtils.isEmpty(this.LJJI)) {
            map.put("decode_complexity", this.LJJI);
        }
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            map.put("bind_a_filehash", this.LJIIIZ);
        }
        long j = this.LJIIJ;
        if (j > 0) {
            map.put("bind_a_bitrate", Long.valueOf(j));
        }
        long j2 = this.LIZJ;
        if (j2 > 0) {
            map.put("start_offset", Long.valueOf(j2));
        }
        map.put("quality_type", Integer.valueOf(getValueInt(41)));
        map.put("gear_name", this.LJIIZILJ);
        map.put("fps", Long.valueOf(this.LJJII));
        map.put("hdr_type", Integer.valueOf(this.LJJIFFI));
        map.put("video_extra", this.LJJIII);
        map.put("width", Integer.valueOf(this.LIZLLL));
        map.put("height", Integer.valueOf(this.LJ));
        return map;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final boolean getValueBool(int i) {
        if (i != 100) {
            return false;
        }
        return this.isOptionalGear;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final float getValueFloat(int i) {
        if (i != 52) {
            return super.getValueFloat(i);
        }
        return this.LIZIZ;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final long getValueLong(int i) {
        if (i != 12) {
            if (i != 30) {
                return 0L;
            }
            return this.LJII;
        }
        return this.LJI;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final String[] getValueStrArr(int i) {
        if (i != 16) {
            return new String[0];
        }
        List<String> list = this.LJIJJLI;
        if (list != null) {
            return (String[]) list.toArray(new String[0]);
        }
        return new String[0];
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, X.C0IM3
    public final int getValueInt(int i) {
        long j;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 27) {
                        if (i != 51) {
                            if (i != 41) {
                                if (i != 42) {
                                    return 0;
                                }
                                return this.mInfoId;
                            }
                            return this.mQualityType;
                        }
                        return this.LJJ;
                    }
                    j = 0;
                } else {
                    j = this.LJFF;
                }
                return (int) j;
            }
            return this.LJ;
        }
        return this.LIZLLL;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, X.C0IM3
    public final String getValueStr(int i) {
        if (i != 5) {
            if (i != 6) {
                if (i != 7) {
                    if (i != 8) {
                        if (i != 15) {
                            if (i != 18) {
                                if (i != 28) {
                                    if (i != 50) {
                                        if (i != 53) {
                                            if (i != 31) {
                                                if (i != 32) {
                                                    return null;
                                                }
                                                return this.LJIJI;
                                            }
                                            return this.LJIILJJIL;
                                        }
                                    } else {
                                        return this.LJIJJ;
                                    }
                                }
                                return this.LJIIJJI;
                            }
                            return this.LJIILLIIL;
                        }
                        return this.LJIIIIZZ;
                    }
                    return this.LJIIL;
                }
                return this.LJIIZILJ;
            }
            return this.LJIILIIL;
        }
        return this.LJIJ;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final int fromMediaInfoJsonObject(JSONObject jSONObject) {
        int i;
        try {
            this.LJIIJJI = jSONObject.optString("file_id");
            if (jSONObject.optString("media_type").compareTo("audio") == 0) {
                i = VideoRef.TYPE_AUDIO;
            } else {
                i = VideoRef.TYPE_VIDEO;
            }
            this.LIZ = i;
            this.LJI = jSONObject.optLong("file_size");
            this.LJFF = jSONObject.optInt("bitrate");
            this.LJIILLIIL = jSONObject.optString("quality");
            this.mDefinition = jSONObject.optString("definition");
            this.LJIILL = Resolution.valueOf(jSONObject.optInt("resolution", 0));
            this.LIZLLL = jSONObject.optInt("width");
            this.LJ = jSONObject.optInt("height");
            this.LJIIL = jSONObject.optString("codec");
            this.mInfoId = jSONObject.optInt("info_id");
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "urls");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                if (!TextUtils.isEmpty(string)) {
                    if (this.LJIJJLI == null) {
                        this.LJIJJLI = new ArrayList();
                    }
                    this.LJIJJLI.add(string);
                }
            }
            this.LJIIIIZZ = jSONObject.optString("file_hash");
            this.LJIJJ = jSONObject.optString("segment_size_info");
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.bar9", "fmedijob", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine.BareVideoInfo", "[GearStrategy]fromMediaInfoJsonObject exception=" + e);
                return -1;
            }
            return -1;
        }
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public final void setValue(int i, String[] strArr) {
        if (i != 16) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.LJIJJLI = arrayList;
        Collections.addAll(arrayList, strArr);
    }
}
