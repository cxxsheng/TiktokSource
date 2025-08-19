package com.minigame.merge.miniapp.game.more.v2.io;

import X.C472530IYe;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MGBoxIPCFileUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(BdpAppContext bdpAppContext, JSONObject jSONObject) {
        String strOptString;
        BdpLogger.i("_MG_MGBoxFileIPCUtil", "requestAppInfo start");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("targetList");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("appId", null)) != null) {
                arrayList.add(strOptString);
            }
        }
        MGDataManager mGDataManager = (MGDataManager) bdpAppContext.getService(MGDataManager.class);
        Chain<List<MetaInfo>> chainLIZIZ = C472530IYe.LIZIZ(arrayList);
        chainLIZIZ.runOnIO();
        chainLIZIZ.onLifecycleOnlyDestroy(bdpAppContext);
        chainLIZIZ.map(new ALambdaS587S0200000_11(jSONObject, mGDataManager, 163)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.bytedance.bdp.appbase.context.BdpAppContext r25, org.json.JSONObject r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.game.more.v2.io.MGBoxIPCFileUtil.LIZ(com.bytedance.bdp.appbase.context.BdpAppContext, org.json.JSONObject):java.lang.String");
    }

    @JvmStatic
    public static final File LIZIZ(BdpAppContext bdpAppContext, String str, boolean z) throws IOException {
        boolean z2;
        File appUserDir;
        if (str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            BdpLogger.e("_MG_MGBoxFileIPCUtil", "appId can not empty");
        }
        if (z) {
            appUserDir = ((PathService) bdpAppContext.getService(PathService.class)).getCurrentContextUserDir();
        } else {
            appUserDir = PathUtil.getAppUserDir(bdpAppContext.getApplicationContext(), str);
        }
        File file = new File(appUserDir, ".mg4i/");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ipc File=");
        sb.append(file.getAbsolutePath());
        BdpLogger.i("_MG_MGBoxFileIPCUtil", StringBuilderCache.release(sb));
        if (!file.exists() && !file.mkdirs()) {
            BdpLogger.e("_MG_MGBoxFileIPCUtil", "cannot create parent folder");
            return null;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.createNewFile();
        }
        if (!file2.exists()) {
            return null;
        }
        return file2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(final com.bytedance.bdp.appbase.context.BdpAppContext r14, java.lang.String r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.game.more.v2.io.MGBoxIPCFileUtil.LIZLLL(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String, java.lang.String):void");
    }
}
