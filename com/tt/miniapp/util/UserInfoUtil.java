package com.tt.miniapp.util;

import X.C476980IgP;
import X.C476990IgQ;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsUserIdRequester;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UserInfoUtil {

    public interface GetUidListener {
        void onFail(String str, int i, String str2);

        void onSuccess(String str, String str2);
    }

    public static boolean hasUid() {
        String userId = ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).getUserId();
        if (userId != null && userId.length() != 0 && !"0".equals(userId)) {
            return true;
        }
        return false;
    }

    public static String parse(TTCode tTCode, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strOptString = new JSONObject(str).optString("uid", "");
            if (!TextUtils.isEmpty(strOptString)) {
                String strAESDecrypt = SafetyUtil.AESDecrypt(tTCode.i, tTCode.v, strOptString);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("UserInfoUtil", "data = ", str);
                }
                if (!TextUtils.isEmpty(strAESDecrypt)) {
                    return strAESDecrypt;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.use96", "pa", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("e: ");
            sb.append(e.getMessage());
            BdpLogger.e("UserInfoUtil", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static void getUid(Context context, String str, final String str2, final GetUidListener getUidListener) {
        if (TextUtils.isEmpty(str2)) {
            getUidListener.onFail(str2, -1, "open id is empty");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            getUidListener.onFail(str2, -1, "app id is empty");
            return;
        }
        final TTCode code = TTCodeHolder.getCode(context);
        Chain<N> map = new AbsUserIdRequester().LIZ(new C476990IgQ(str, str2, code.code)).map((ICnCall<NetResult<C476980IgP>, N>) new ICnCall<NetResult<C476980IgP>, Object>() { // from class: com.tt.miniapp.util.UserInfoUtil.1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<C476980IgP> netResult, Flow flow) {
                C476980IgP c476980IgP = netResult.data;
                if (c476980IgP == null) {
                    GetUidListener getUidListener2 = getUidListener;
                    String str3 = str2;
                    ErrorInfo errorInfo = netResult.errInfo;
                    getUidListener2.onFail(str3, errorInfo.errCode, errorInfo.msg);
                    return null;
                }
                String str4 = UserInfoUtil.parse(code, c476980IgP.LIZ);
                if (str4 == null) {
                    getUidListener.onFail(str2, -2, "parse result is null");
                    return null;
                }
                getUidListener.onSuccess(str2, str4);
                return null;
            }
        });
        map.runOnMain();
        map.start();
    }
}
