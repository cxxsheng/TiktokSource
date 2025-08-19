package com.bytedance.ug.sdk.luckydog.service.model;

import X.C151L;
import X.C20465714vs;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class PollSettingsModel {

    @SerializedName(MetaBox.TYPE)
    public C20465714vs LIZ;

    @SerializedName("activity")
    public List<StageConfig> LIZIZ;

    @SerializedName("dg")
    public C151L LIZJ;

    public class StageConfig {

        @SerializedName("an")
        public String LIZ;

        @SerializedName("cid")
        public int LIZIZ;

        @SerializedName("st")
        public long LIZJ;

        @SerializedName("et")
        public long LIZLLL;

        @SerializedName("st_pp")
        public long LJ;

        @SerializedName("et_pp")
        public long LJFF;

        @SerializedName("fp")
        public int LJI;

        @SerializedName("bk")
        public int LJII;

        @SerializedName("f2")
        public String LJIIIIZZ;

        @SerializedName("ext")
        public JSONObject LJIIIZ;

        public final String LIZ() {
            return this.LIZ;
        }

        public int getmBk() {
            return this.LJII;
        }

        public int getmCid() {
            return this.LIZIZ;
        }

        public long getmEndTime() {
            return this.LIZLLL;
        }

        public long getmEndTimePp() {
            return this.LJFF;
        }

        public JSONObject getmExt() {
            return this.LJIIIZ;
        }

        public long getmStartTime() {
            return this.LIZJ;
        }

        public long getmStartTimePp() {
            return this.LJ;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("an: ");
            sb.append(this.LIZ);
            sb.append(" cid: ");
            sb.append(this.LIZIZ);
            sb.append(" st: ");
            sb.append(this.LIZJ);
            sb.append(" et: ");
            sb.append(this.LIZLLL);
            sb.append(" st_pp: ");
            sb.append(this.LJ);
            sb.append(" et_pp: ");
            sb.append(this.LJFF);
            sb.append(" fp: ");
            sb.append(this.LJI);
            sb.append(" bk: ");
            sb.append(this.LJII);
            sb.append(" f2: ");
            sb.append(this.LJIIIIZZ);
            String strRelease = StringBuilderCache.release(sb);
            if (this.LJIIIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" ext: ");
                sb2.append(this.LJIIIZ);
                return StringBuilderCache.release(sb2);
            }
            return strRelease;
        }

        public StageConfig(PollSettingsModel pollSettingsModel) {
        }

        public final void LIZIZ(JSONObject jSONObject) {
            this.LJIIIZ = jSONObject;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x0159, code lost:
        
            if (r7.LJIIIZ != null) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0169, code lost:
        
            if (X.C1225520ht5.LIZJ(com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1), com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7.LJIIIZ)) != false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x016b, code lost:
        
            r1 = com.bytedance.memoryx.StringBuilderCache.get();
            r1.append("this.mExt = ");
            r1.append(r6.LJIIIZ);
            r1.append(",  s1.mExt = ");
            r1.append(r7.LJIIIZ);
            com.bytedance.memoryx.StringBuilderCache.release(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0186, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0189, code lost:
        
            if (r7.LJIIIZ != null) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x018b, code lost:
        
            r1 = com.bytedance.memoryx.StringBuilderCache.get();
            r1.append("this.mExt = null ");
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0196, code lost:
        
            if (r6.LJIIIZ != null) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0198, code lost:
        
            r0 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0199, code lost:
        
            r1.append(r0);
            r1.append(",  s1.mExt = null ");
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x01a3, code lost:
        
            if (r7.LJIIIZ == null) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x01a5, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x01a6, code lost:
        
            r1.append(r2);
            com.bytedance.memoryx.StringBuilderCache.release(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x01ac, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x01ad, code lost:
        
            r0 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x01af, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean equals(java.lang.Object r7) {
            /*
                Method dump skipped, instructions count: 432
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel.StageConfig.equals(java.lang.Object):boolean");
        }
    }

    public final List<StageConfig> LIZ() {
        return this.LIZIZ;
    }

    public final C151L LIZIZ() {
        return this.LIZJ;
    }

    public final List<StageConfig> LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(C151L c151l) {
        this.LIZJ = c151l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        if (r5 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel
            r7 = 0
            if (r0 != 0) goto L6
            return r7
        L6:
            com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel r9 = (com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel) r9
            if (r9 != 0) goto Lb
            return r7
        Lb:
            X.151L r1 = r8.LIZJ
            X.151L r0 = r9.LIZJ
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L28
            X.14vs r1 = r8.LIZ
            X.14vs r0 = r9.LIZ
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L28
            java.util.List<com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel$StageConfig> r6 = r8.LIZIZ
            java.util.List<com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel$StageConfig> r5 = r9.LIZIZ
            if (r6 != 0) goto L29
            if (r5 != 0) goto L58
        L27:
            r7 = 1
        L28:
            return r7
        L29:
            if (r5 == 0) goto L58
            int r1 = r6.size()
            int r0 = r5.size()
            if (r1 != r0) goto L28
            int r4 = r6.size()
            r3 = 0
        L3a:
            if (r3 >= r4) goto L27
            r2 = 0
        L3d:
            if (r2 >= r4) goto L28
            java.lang.Object r1 = r6.get(r3)
            com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel$StageConfig r1 = (com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel.StageConfig) r1
            java.lang.Object r0 = r5.get(r2)
            r1.getClass()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L55
            int r3 = r3 + 1
            goto L3a
        L55:
            int r2 = r2 + 1
            goto L3d
        L58:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "list1 is null = "
            r1.append(r0)
            if (r6 != 0) goto L78
            r0 = 1
        L64:
            r1.append(r0)
            java.lang.String r0 = ", list3 is null = "
            r1.append(r0)
            if (r5 != 0) goto L76
            r0 = 1
        L6f:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r7
        L76:
            r0 = 0
            goto L6f
        L78:
            r0 = 0
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel.equals(java.lang.Object):boolean");
    }
}
