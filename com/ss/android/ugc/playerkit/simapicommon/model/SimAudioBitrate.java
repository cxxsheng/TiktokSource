package com.ss.android.ugc.playerkit.simapicommon.model;

import X.C13NO;
import X.C13RI;
import X.C13RK;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public class SimAudioBitrate implements C13NO {
    public String audioExtra;
    public C13RI audioMeta;
    public int quality;
    public SimVideoExtra simVideoExtra;
    public List<String> urlList;

    @Override // X.C13NO
    public /* bridge */ /* synthetic */ long getFps() {
        return -1L;
    }

    @Override // X.C13NO
    public int getHdrBit() {
        return 0;
    }

    @Override // X.C13NO
    public int getHdrType() {
        return 0;
    }

    @Override // X.C13NO
    public /* bridge */ /* synthetic */ int getVideoHeight() {
        return -1;
    }

    @Override // X.C13NO
    public /* bridge */ /* synthetic */ int getVideoWidth() {
        return -1;
    }

    @Override // X.C13NO
    public int isBytevc1() {
        return 0;
    }

    public String getAudioExtra() {
        return this.audioExtra;
    }

    public C13RI getAudioMeta() {
        return this.audioMeta;
    }

    @Override // X.C13NO
    public int getQualityType() {
        return this.quality;
    }

    @Override // X.C13NO
    public int getBitRate() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return (int) c13ri.LJIIJ;
        }
        return 0;
    }

    @Override // X.C13NO
    public String getChecksum() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return c13ri.LJIILL;
        }
        return "";
    }

    public String getCodecType() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return c13ri.LJIIJJI;
        }
        return "";
    }

    public String getFileHash() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return c13ri.LJIILL;
        }
        return "";
    }

    public String getFormat() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return c13ri.LJII;
        }
        return "";
    }

    @Override // X.C13NO
    public String getGearName() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return c13ri.LJI;
        }
        return "";
    }

    public SimVideoExtra getSimVideoExtra() {
        if (this.simVideoExtra == null) {
            this.simVideoExtra = SimVideoExtra.from(this.audioExtra);
        }
        return this.simVideoExtra;
    }

    @Override // X.C13NO
    public long getSize() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return c13ri.LJIIL;
        }
        return 0L;
    }

    @Override // X.C13NO
    public String getUrlKey() {
        C13RI c13ri = this.audioMeta;
        if (c13ri != null) {
            return c13ri.LJFF;
        }
        return "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimAudioBitrate{audioMeta=");
        sb.append(this.audioMeta);
        sb.append(", audioExtra='");
        sb.append(this.audioExtra);
        sb.append('\'');
        sb.append(", urlList=");
        sb.append(urlList());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C13NO
    public List<String> urlList() {
        C13RK c13rk;
        if (this.urlList == null) {
            ArrayList arrayList = new ArrayList();
            C13RI c13ri = this.audioMeta;
            if (c13ri != null && (c13rk = c13ri.LIZ) != null) {
                if (!TextUtils.isEmpty(c13rk.LIZ)) {
                    arrayList.add(this.audioMeta.LIZ.LIZ);
                }
                if (!TextUtils.isEmpty(this.audioMeta.LIZ.LIZIZ)) {
                    arrayList.add(this.audioMeta.LIZ.LIZIZ);
                }
                if (!TextUtils.isEmpty(this.audioMeta.LIZ.LIZJ)) {
                    arrayList.add(this.audioMeta.LIZ.LIZJ);
                }
            }
            this.urlList = arrayList;
        }
        return this.urlList;
    }

    public void setAudioExtra(String str) {
        this.audioExtra = str;
    }

    public void setAudioMeta(C13RI c13ri) {
        this.audioMeta = c13ri;
    }

    public void setQualityType(int i) {
        this.quality = i;
    }

    public void setUrlList(List<String> list) {
        String str;
        String str2;
        if (list != null) {
            this.urlList = list;
            C13RI c13ri = this.audioMeta;
            if (c13ri != null && c13ri.LIZ != null) {
                String str3 = "";
                if (list.size() <= 0) {
                    str = "";
                } else {
                    str = list.get(0);
                }
                this.audioMeta.LIZ.LIZ = str;
                if (list.size() <= 1) {
                    str2 = "";
                } else {
                    str2 = list.get(1);
                }
                this.audioMeta.LIZ.LIZIZ = str2;
                if (list.size() > 2) {
                    str3 = list.get(2);
                }
                this.audioMeta.LIZ.LIZJ = str3;
            }
        }
    }
}
