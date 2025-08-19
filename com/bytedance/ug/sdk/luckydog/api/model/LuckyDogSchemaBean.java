package com.bytedance.ug.sdk.luckydog.api.model;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;

/* loaded from: classes37.dex */
public class LuckyDogSchemaBean {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public boolean LJFF;
    public String LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJJI;
    public SchemaAckType LJ = SchemaAckType.UNKNOWN;
    public String LJIIJ = "";

    public String getActivityId() {
        return this.LIZ;
    }

    public String getCrossToken() {
        return this.LIZLLL;
    }

    public String getTargetPage() {
        return this.LJI;
    }

    public int getTaskType() {
        return this.LJII;
    }

    public boolean isCrossReackInstall() {
        return this.LJFF;
    }

    public boolean isNeedAckAction() {
        return this.LJIIIIZZ;
    }

    public static boolean LIZ(String str) {
        LuckyDogLogger.i("LuckyDogSchemaBean", O.C("isLuckyDogUnionSchema() on call; schema = ", str));
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (uri == null || !"luckydog".equals(uri.getHost())) {
                    return false;
                }
                if (!"/union".equals(uri.getPath())) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.mo.LuckyDogSchemaBean", "isLuckyDogUnionSchema", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyDogSchemaBean", th.getMessage());
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:4:0x000d, B:6:0x0013, B:8:0x001f, B:9:0x0028, B:11:0x004a, B:20:0x0067, B:22:0x006f, B:23:0x0073, B:25:0x007b, B:26:0x0084, B:28:0x008c, B:29:0x008e, B:31:0x00b6, B:32:0x00bc, B:34:0x00c4, B:35:0x00ca, B:37:0x00d2, B:38:0x00d8, B:39:0x00ed, B:16:0x0057, B:18:0x005d, B:19:0x0062), top: B:44:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean parse(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean.parse(java.lang.String):com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean");
    }
}
