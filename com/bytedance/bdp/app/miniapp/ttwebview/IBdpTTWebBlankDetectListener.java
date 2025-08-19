package com.bytedance.bdp.app.miniapp.ttwebview;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public interface IBdpTTWebBlankDetectListener {
    void onDetectResult(TTWebViewBlankDetectResult tTWebViewBlankDetectResult);

    public static final class TTWebViewBlankDetectResult {
        public final boolean LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;
        public Integer LIZLLL;
        public String LJ = "";
        public long LJFF;
        public String LJI;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTWebViewBlankDetectResult(success=");
            sb.append(this.LIZ);
            sb.append(", isBlank=");
            sb.append(this.LIZIZ);
            sb.append(", isPureColor=");
            sb.append(this.LIZJ);
            sb.append(", pureColorArgb=");
            sb.append(this.LIZLLL);
            sb.append(", colorCounts='");
            sb.append(this.LJ);
            sb.append("', duration=");
            sb.append(this.LJFF);
            sb.append(", errMsg=");
            sb.append(this.LJI);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setDuration(long j) {
            this.LJFF = j;
        }

        public final void setErrMsg(String str) {
            this.LJI = str;
        }

        public final void setPureColorArgb(Integer num) {
            this.LIZLLL = num;
        }

        public final void setColorCounts(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LJ = str;
        }

        public TTWebViewBlankDetectResult(boolean z, boolean z2, boolean z3) {
            this.LIZ = z;
            this.LIZIZ = z2;
            this.LIZJ = z3;
        }
    }
}
