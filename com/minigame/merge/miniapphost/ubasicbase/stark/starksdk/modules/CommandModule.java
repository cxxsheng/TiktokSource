package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class CommandModule implements IBridgeModule {
    public final String LIZ = "CommandModule";

    public CommandModule(Activity activity) {
        UNBridge.registerEvent("onCommand");
    }

    public void doCommand(String str) {
        String str2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCommand ");
        sb.append(str);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        HashMap map = new HashMap(1);
        map.put("cmd", str);
        UNBridge.sendEvent("onCommand", map);
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length > 0) {
            str = strArrSplit[0];
        }
        ArrayList arrayList = new ArrayList(strArrSplit.length - 1);
        for (int i = 1; i < strArrSplit.length; i++) {
            arrayList.add(strArrSplit[i]);
        }
        String str3 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCommand ");
        sb2.append(str);
        sb2.append(", param:");
        sb2.append(arrayList);
        BdpLogger.i(str3, StringBuilderCache.release(sb2));
        str.getClass();
        if (str.equals("uc_version")) {
            BdpLogger.e(this.LIZ, "showUCVersion");
        }
    }
}
