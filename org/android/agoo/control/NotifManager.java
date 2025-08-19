package org.android.agoo.control;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.umeng.ut.device.UTDevice;
import java.util.HashMap;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NotifManager {
    public Context mContext;

    public void init(Context context) {
        this.mContext = context;
    }

    private byte[] convertMsgToBytes(MsgDO msgDO) {
        HashMap map = new HashMap();
        map.put("api", "agooReport");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msgDO.msgIds);
        sb.append("@");
        sb.append(msgDO.messageSource);
        map.put("id", StringBuilderCache.release(sb));
        map.put("ext", msgDO.extData);
        map.put("status", msgDO.msgStatus);
        if (!TextUtils.isEmpty(msgDO.errorCode)) {
            map.put("ec", msgDO.errorCode);
        }
        if (!TextUtils.isEmpty(msgDO.type)) {
            map.put("type", msgDO.type);
        }
        if (!TextUtils.isEmpty(msgDO.fromPkg)) {
            map.put("fromPkg", msgDO.fromPkg);
        }
        if (!TextUtils.isEmpty(msgDO.fromAppkey)) {
            map.put("fromAppkey", msgDO.fromAppkey);
        }
        if (!TextUtils.isEmpty(msgDO.notifyEnable)) {
            map.put("notifyEnable", msgDO.notifyEnable);
        }
        if (!TextUtils.isEmpty(msgDO.extData)) {
            map.put("ext", msgDO.extData);
        }
        map.put("isStartProc", Boolean.toString(msgDO.isStartProc));
        map.put("appkey", Config.a(this.mContext));
        map.put("utdid", UTDevice.getUtdid(this.mContext));
        map.put("evokeAppStatus", String.valueOf(msgDO.evokeAppStatus));
        map.put("lastActiveTime", String.valueOf(msgDO.lastActiveTime));
        map.put("isGlobalClick", String.valueOf(msgDO.isGlobalClick));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)).getBytes("UTF-8");
    }

    public void report(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (!TextUtils.isEmpty(msgDO.reportStr)) {
            try {
                if (Integer.parseInt(msgDO.reportStr) >= -1) {
                    reportMethod(msgDO, extraInfo);
                }
            } catch (Throwable th) {
                ALog.e("NotifManager", "[report] is error", th, new Object[0]);
            }
        }
    }

    private void reportMethod(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (msgDO == null) {
                ALog.e("NotifManager", "reportMethod msg null", new Object[0]);
                return;
            }
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest("agooAck", convertMsgToBytes(msgDO), null, null, null, null);
            accsRequest.setTag(msgDO.msgIds);
            String strSendPushResponse = ACCSManager.getAccsInstance(this.mContext, Config.a()).sendPushResponse(this.mContext, accsRequest, extraInfo);
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e("NotifManager", "report", "dataId", strSendPushResponse, "status", msgDO.msgStatus, "errorcode", msgDO.errorCode);
            }
        } catch (Throwable unused) {
        }
    }

    public void handlerACKMessage(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (msgDO == null) {
            return;
        }
        if (TextUtils.isEmpty(msgDO.msgIds) && TextUtils.isEmpty(msgDO.removePacks) && TextUtils.isEmpty(msgDO.errorCode)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("api", "agooAck");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msgDO.msgIds);
            sb.append("@");
            sb.append(msgDO.messageSource);
            map.put("id", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(msgDO.removePacks)) {
                map.put("del_pack", msgDO.removePacks);
            }
            if (!TextUtils.isEmpty(msgDO.errorCode)) {
                map.put("ec", msgDO.errorCode);
            }
            if (!TextUtils.isEmpty(msgDO.type)) {
                map.put("type", msgDO.type);
            }
            if (!TextUtils.isEmpty(msgDO.extData)) {
                map.put("ext", msgDO.extData);
            }
            map.put("appkey", Config.a(this.mContext));
            map.put("utdid", UTDevice.getUtdid(this.mContext));
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest("agooAck", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)).getBytes("UTF-8"), null, null, null, null);
            accsRequest.setTag(msgDO.msgIds);
            String strSendPushResponse = ACCSManager.getAccsInstance(this.mContext, Config.a()).sendPushResponse(this.mContext, accsRequest, extraInfo);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handlerACKMessage,endRequest,dataId=");
            sb2.append(strSendPushResponse);
            ALog.i("NotifManager", StringBuilderCache.release(sb2), new Object[0]);
        } catch (Throwable th) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handlerACKMessage Throwable,msgIds=");
                sb3.append(msgDO.msgIds);
                sb3.append(",type=");
                sb3.append(msgDO.type);
                sb3.append(",e=");
                sb3.append(th.toString());
                ALog.e("NotifManager", StringBuilderCache.release(sb3), new Object[0]);
            }
        }
    }
}
