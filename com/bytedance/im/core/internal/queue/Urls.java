package com.bytedance.im.core.internal.queue;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.CmdHostConfig;
import com.bytedance.im.core.client.IMSdkOptionsHttpHostConfig;
import com.bytedance.im.core.dependency.ICmdToPathMapService;
import com.bytedance.im.core.internal.queue.optimize.UrlsOptHelper;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class Urls {
    public static String LIZ(Integer num, ArrayList<CmdHostConfig> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<CmdHostConfig> it = arrayList.iterator();
            while (it.hasNext()) {
                CmdHostConfig next = it.next();
                ArrayList<Integer> cmdList = next.getCmdList();
                if (cmdList != null && !cmdList.isEmpty() && cmdList.contains(num)) {
                    return next.getHttpHost();
                }
            }
            return null;
        }
        return null;
    }

    public static String LIZIZ(IMSdkContext context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        IMSdkOptionsHttpHostConfig iMSdkOptionsHttpHostConfig = new IMSdkOptionsHttpHostConfig();
        aBSettingsManager.getClass();
        IMSdkOptionsHttpHostConfig iMSdkOptionsHttpHostConfig2 = (IMSdkOptionsHttpHostConfig) ABSettingsManager.LIZLLL(context, "im_aweme_domain_switch_white_list", iMSdkOptionsHttpHostConfig, false);
        if (iMSdkOptionsHttpHostConfig2.getBlackEnable() != null && iMSdkOptionsHttpHostConfig2.getBlackEnable().booleanValue()) {
            String strLIZ = LIZ(num, iMSdkOptionsHttpHostConfig2.getBlackList());
            if (!TextUtils.isEmpty(strLIZ)) {
                return strLIZ;
            }
            if (!TextUtils.isEmpty(iMSdkOptionsHttpHostConfig2.getBlackHost())) {
                return iMSdkOptionsHttpHostConfig2.getBlackHost();
            }
        } else {
            String strLIZ2 = LIZ(num, iMSdkOptionsHttpHostConfig2.getWhiteList());
            if (!TextUtils.isEmpty(strLIZ2)) {
                return strLIZ2;
            }
        }
        return context.LJIIIZ.getOptions().httpHost;
    }

    public static String LIZJ(IMSdkContext iMSdkContext, int i) {
        String str;
        if (IMCMD.fromValue(i) != null) {
            if (iMSdkContext != null) {
                SparseArray<String> cmdToPathMap = ((ICmdToPathMapService) iMSdkContext.LJIIIIZZ.getValue()).getCmdToPathMap();
                Intrinsics.checkNotNullExpressionValue(cmdToPathMap, "getCmdToPathMap(...)");
                str = cmdToPathMap.get(i);
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = UrlsOptHelper.LIZ.get(i);
            }
            if (str != null) {
                return str;
            }
            throw new IllegalArgumentException("cmd not find!");
        }
        throw new NullPointerException("cmd is null");
    }
}
