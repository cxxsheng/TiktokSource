package com.bytedance.ies.bullet.preloadv2.cache;

import X.C1528610plw;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.util.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class PreloadItem extends Observable {
    public final PreloadResourceType LIZ;
    public final String LIZIZ;
    public final PreloadResourceType LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public TaskConfig LJIIIZ;
    public TaskConfig LJIIJ;
    public ResourceInfo LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public final Lazy LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public PreloadErrorCode LJIJI;
    public String LJIJJ;

    public void LIZIZ() {
    }

    public PreloadResourceType LIZJ() {
        return this.LIZ;
    }

    public int LJ() {
        return ((Number) this.LJIILL.getValue()).intValue();
    }

    public final String LIZLLL() {
        String strLIZIZ = this.LJIILJJIL;
        if (strLIZIZ == null) {
            strLIZIZ = C1528610plw.LIZIZ(this.LJIIJ, this.LIZIZ);
            if (this.LJIIIZ != null && this.LJIIJJI != null) {
                this.LJIILJJIL = strLIZIZ;
            }
        }
        return strLIZIZ;
    }

    public final boolean LIZ() {
        if (LIZJ() != PreloadResourceType.Any && this.LIZJ != LIZJ()) {
            return false;
        }
        if (this.LJI > 0 && System.currentTimeMillis() < this.LJI) {
            return false;
        }
        if (this.LJII > 0 && System.currentTimeMillis() > this.LJII) {
            return false;
        }
        return true;
    }

    public final void setEnableMemory(boolean z) {
        this.LIZLLL = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008c A[PHI: r6
      0x008c: PHI (r6v1 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType) = 
      (r6v0 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType)
      (r6v2 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType)
      (r6v3 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType)
      (r6v4 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType)
      (r6v5 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType)
      (r6v6 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType)
      (r6v7 com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType)
     binds: [B:3:0x0042, B:5:0x004e, B:7:0x005a, B:9:0x0066, B:11:0x0072, B:13:0x007e, B:15:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreloadItem(org.json.JSONObject r8) {
        /*
            r7 = this;
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.<init>()
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r4 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.Any
            r7.LIZ = r4
            r3 = 1
            r7.LIZLLL = r3
            r1 = 600001(0x927c1, double:2.9644E-318)
            r7.LJFF = r1
            kotlin.jvm.internal.ALambdaS862S0100000_31 r5 = new kotlin.jvm.internal.ALambdaS862S0100000_31
            r0 = 187(0xbb, float:2.62E-43)
            r5.<init>(r7, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r5)
            r7.LJIILL = r0
            com.bytedance.ies.bullet.preloadv2.cache.PreloadErrorCode r0 = com.bytedance.ies.bullet.preloadv2.cache.PreloadErrorCode.None
            r7.LJIJI = r0
            java.lang.String r0 = "url"
            java.lang.String r5 = r8.optString(r0)
            java.lang.String r0 = "jsonObject.optString(\"url\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r7.LIZIZ = r5
            java.lang.String r0 = "type"
            java.lang.String r5 = r8.optString(r0)
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r6 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.Template
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L8c
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r6 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.Image
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L8c
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r6 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.Font
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L8c
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r6 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.ExternalJs
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L8c
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r6 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.DynamicComponent
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L8c
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r6 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.Lottie
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L8c
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r6 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.Video
            java.lang.String r0 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L8d
        L8c:
            r4 = r6
        L8d:
            r7.LIZJ = r4
            com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType r0 = com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType.Image
            r5 = 0
            if (r4 != r0) goto L95
            r3 = 0
        L95:
            java.lang.String r0 = "enableMemory"
            boolean r0 = r8.optBoolean(r0, r3)
            r7.LIZLLL = r0
            java.lang.String r0 = "highPriority"
            boolean r0 = r8.optBoolean(r0, r5)
            r7.LJ = r0
            java.lang.String r0 = "expire"
            long r0 = r8.optLong(r0, r1)
            r7.LJFF = r0
            java.lang.String r0 = "expire_start"
            r2 = 0
            long r0 = r8.optLong(r0, r2)
            r7.LJI = r0
            java.lang.String r0 = "expire_end"
            long r0 = r8.optLong(r0, r2)
            r7.LJII = r0
            java.lang.String r0 = "download_timeout"
            long r0 = r8.optLong(r0, r2)
            r7.LJIIIIZZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.preloadv2.cache.PreloadItem.<init>(org.json.JSONObject):void");
    }

    public final void LJFF(PreloadErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.LJIJI = errorCode;
        this.LJIJJ = str;
    }

    public PreloadItem(String url, PreloadResourceType type) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = PreloadResourceType.Any;
        this.LIZLLL = true;
        this.LJFF = 600001L;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 187));
        this.LJIJI = PreloadErrorCode.None;
        this.LIZIZ = url;
        this.LIZJ = type;
        this.LIZLLL = true;
        this.LJFF = 600001L;
    }
}
