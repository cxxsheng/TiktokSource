package com.bytedance.bdp.app.miniapp.se.game;

import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MGBoxIPCFileUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(BdpAppContext bdpAppContext, JSONObject jSONObject) {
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
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.onLifecycleOnlyDestroy(bdpAppContext);
        chainCreate.join(new ALambdaS948S0100000_11(arrayList, (ArrayList<String>) 167)).map(new ALambdaS587S0200000_11(jSONObject, mGDataManager, 71)).start();
    }

    @JvmStatic
    public static final File LIZ(BdpAppContext bdpAppContext, String str) throws IOException {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BdpLogger.e("_MG_MGBoxFileIPCUtil", "appId can not empty");
        }
        File miniGameUserDir = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getMiniGameUserDir(bdpAppContext.getApplicationContext(), str);
        if (miniGameUserDir == null) {
            miniGameUserDir = PathUtil.getAppUserDir(bdpAppContext.getApplicationContext(), str);
        }
        File file = new File(miniGameUserDir, ".mg4i/");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ipc file:");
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
}
