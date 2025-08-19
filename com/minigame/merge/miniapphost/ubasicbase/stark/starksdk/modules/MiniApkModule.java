package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C1798460wnB;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class MiniApkModule implements IBridgeModule {
    public final Activity LIZ;
    public final List<C1798460wnB> LIZIZ = new ArrayList();
    public int LIZJ = 0;

    public MiniApkModule(Activity activity) {
        this.LIZ = activity;
    }

    public boolean handleActivityResult(int i, int i2, Intent intent) throws JSONException {
        if (i != 1001 || i2 != 1001) {
            return false;
        }
        int intExtra = intent.getIntExtra("event_id", 0);
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        C1798460wnB c1798460wnB = null;
        while (it.hasNext()) {
            C1798460wnB c1798460wnB2 = (C1798460wnB) it.next();
            if (c1798460wnB2.LIZ == intExtra) {
                c1798460wnB = c1798460wnB2;
            }
        }
        if (c1798460wnB != null) {
            ((ArrayList) this.LIZIZ).remove(c1798460wnB);
        }
        if (c1798460wnB != null) {
            if (intent.hasExtra("miniapk_result")) {
                String stringExtra = intent.getStringExtra("miniapk_result");
                HashMap map = new HashMap();
                map.put("state", "success");
                map.put("miniapk_result", stringExtra);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Result:");
                sb.append(stringExtra);
                BdpLogger.d("MiniApkModule", StringBuilderCache.release(sb));
                c1798460wnB.LIZIZ.callBackResult(map);
                return true;
            }
            BdpLogger.d("MiniApkModule", "No Result");
            c1798460wnB.LIZIZ.callBackFailed(-1, "not have result");
            return true;
        }
        BdpLogger.e("MiniApkModule", "don't have event callback but receive a new msg");
        return true;
    }

    @UNBridgeMethod
    public void onMiniApkEvent(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("funcName") String str, @UNBridgeParam("params") String str2, @UNBridgeParam("packageName") String str3, @UNBridgeParam("className") String str4) {
        BdpLogger.d("MiniApkModule", String.format("have result value : {%s}, {%s}, {%s}, {%s}", str, str2, str3, str4));
        C1798460wnB c1798460wnB = new C1798460wnB();
        int i = this.LIZJ + 1;
        this.LIZJ = i;
        c1798460wnB.LIZ = i;
        c1798460wnB.LIZIZ = uNBridgeContext;
        boolean zAdd = ((ArrayList) this.LIZIZ).add(c1798460wnB);
        if (!zAdd) {
            BdpLogger.e("MiniApkModule", "add context error");
        }
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(str3, str4));
            intent.putExtra("funcName", str);
            intent.putExtra("params", str2);
            intent.putExtra("event_id", c1798460wnB.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.LIZ, intent, 1001);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.min160", "omiapke", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            if (zAdd) {
                ((ArrayList) this.LIZIZ).remove(c1798460wnB);
            }
            BdpLogger.e("MiniApkModule", e.getMessage());
            uNBridgeContext.callBackFailed(-1, "not such activity");
        }
    }
}
