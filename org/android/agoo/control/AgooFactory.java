package org.android.agoo.control;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.ut.device.UTDevice;
import com.xiaomi.mipush.sdk.Constants;
import javax.crypto.spec.SecretKeySpec;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.message.MessageService;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AgooFactory {
    public static Context mContext;
    public MessageService messageService;
    public NotifManager notifyManager;

    public void reportCacheMsg() {
        try {
            ThreadPoolExecutorFactory.execute(new c(this));
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportCacheMsg fail:");
            sb.append(th.toString());
            ALog.e("AgooFactory", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public void saveMsg(byte[] bArr) {
        saveMsg(bArr, null);
    }

    public static String parseEncryptedMsg(String str) {
        String utdid;
        byte[] bArrA;
        try {
            String strA = Config.a(mContext);
            String strB = Config.b(mContext);
            if (UtilityImpl.a("ACCS_SDK", mContext)) {
                utdid = UtilityImpl.d("ACCS_SDK", mContext);
            } else {
                utdid = UTDevice.getUtdid(mContext);
            }
            if (TextUtils.isEmpty(utdid)) {
                utdid = UTDevice.getUtdid(mContext);
            }
            if (!TextUtils.isEmpty(strB)) {
                byte[] bytes = strB.getBytes("utf-8");
                new StringBuilder();
                bArrA = org.android.agoo.common.a.a(bytes, O.C(strA, utdid).getBytes("utf-8"));
            } else {
                ALog.e("AgooFactory", "getAppsign secret null", new Object[0]);
                bArrA = null;
            }
            if (bArrA != null && bArrA.length > 0) {
                return new String(org.android.agoo.common.a.a(Base64.decode(str, 8), new SecretKeySpec(org.android.agoo.common.a.a(bArrA), "AES"), org.android.agoo.common.a.a(strA.getBytes("utf-8"))), "utf-8");
            }
            ALog.e("AgooFactory", "aesDecrypt key is null!", new Object[0]);
            return null;
        } catch (Throwable th) {
            ALog.e("AgooFactory", "parseEncryptedMsg failure: ", th, new Object[0]);
            return null;
        }
    }

    public static boolean checkPackage(Context context, String str) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 0) == null) {
            return false;
        }
        return true;
    }

    public void saveMsg(byte[] bArr, String str) {
        if (bArr != null && bArr.length > 0) {
            ThreadPoolExecutorFactory.execute(new a(this, bArr, str));
        }
    }

    public void updateMsg(byte[] bArr, boolean z) {
        ThreadPoolExecutorFactory.execute(new d(this, bArr, z));
    }

    public static Bundle getFlag(long j, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j).toCharArray();
            if (8 <= charArray.length) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(charArray[1]);
                sb2.append(charArray[2]);
                sb2.append(charArray[3]);
                sb2.append(charArray[4]);
                sb.append(Integer.parseInt(StringBuilderCache.release(sb2), 2));
                bundle.putString("encrypted", StringBuilderCache.release(sb));
                if (charArray[6] == '1') {
                    bundle.putString("report", ProfileManager.VERSION);
                    msgDO.reportStr = ProfileManager.VERSION;
                }
                if (charArray[7] == '1') {
                    bundle.putString("notify", ProfileManager.VERSION);
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString("has_test", ProfileManager.VERSION);
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString("duplicate", ProfileManager.VERSION);
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt("popup", 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    public void init(Context context, NotifManager notifManager, MessageService messageService) {
        mContext = context.getApplicationContext();
        this.notifyManager = notifManager;
        if (notifManager == null) {
            this.notifyManager = new NotifManager();
        }
        this.notifyManager.init(mContext);
        this.messageService = messageService;
        if (messageService == null) {
            this.messageService = new MessageService();
        }
        this.messageService.a(mContext);
    }

    public void msgRecevie(byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("into--[AgooFactory,msgRecevie]:messageSource=");
                sb.append(str);
                ALog.i("AgooFactory", StringBuilderCache.release(sb), new Object[0]);
            }
            ThreadPoolExecutorFactory.execute(new b(this, bArr, str, extraInfo));
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("serviceImpl init task fail:");
            sb2.append(th.toString());
            ALog.e("AgooFactory", StringBuilderCache.release(sb2), new Object[0]);
        }
    }

    public Bundle msgReceiverPreHandler(byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo, boolean z) {
        boolean z2;
        Bundle bundle = null;
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    String str2 = new String(bArr, "utf-8");
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("msgRecevie,message--->[");
                        sb.append(str2);
                        sb.append("],utdid=");
                        sb.append(UTDevice.getUtdid(mContext));
                        ALog.i("AgooFactory", StringBuilderCache.release(sb), new Object[0]);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleMessage message==null,utdid=");
                        sb2.append(UTDevice.getUtdid(mContext));
                        ALog.i("AgooFactory", StringBuilderCache.release(sb2), new Object[0]);
                        return null;
                    }
                    JSONArray jSONArray = new JSONArray(str2);
                    int length = jSONArray.length();
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    String string = null;
                    for (int i = 0; i < length; i++) {
                        bundle = new Bundle();
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        if (jSONObject != null) {
                            MsgDO msgDO = new MsgDO();
                            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "p");
                            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "i");
                            String string4 = JSONObjectProtectorUtils.getString(jSONObject, "b");
                            long j = JSONObjectProtectorUtils.getLong(jSONObject, "f");
                            if (!jSONObject.isNull("ext")) {
                                string = JSONObjectProtectorUtils.getString(jSONObject, "ext");
                            }
                            int i2 = length - 1;
                            msgDO.msgIds = string3;
                            msgDO.extData = string;
                            msgDO.removePacks = string2;
                            msgDO.messageSource = str;
                            if (TextUtils.isEmpty(string4)) {
                                msgDO.errorCode = "11";
                                this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                            } else if (TextUtils.isEmpty(string2)) {
                                msgDO.errorCode = "12";
                                this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                            } else if (j == -1) {
                                msgDO.errorCode = "13";
                                this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                            } else if (!checkPackage(mContext, string2)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("msgRecevie checkpackage is del,pack=");
                                sb5.append(string2);
                                ALog.d("AgooFactory", StringBuilderCache.release(sb5), new Object[0]);
                                sb4.append(string2);
                                sb3.append(string3);
                                if (i < i2) {
                                    sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                            } else {
                                Bundle flag = getFlag(j, msgDO);
                                String string5 = flag.getString("encrypted");
                                if (mContext.getPackageName().equals(string2)) {
                                    if (TextUtils.equals(string5, Integer.toString(4))) {
                                        z2 = false;
                                    } else {
                                        ALog.e("AgooFactory", "msgRecevie msg encrypted flag not exist, cannot prase!!!", new Object[0]);
                                        msgDO.errorCode = "24";
                                        this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                    }
                                } else {
                                    z2 = true;
                                }
                                bundle = bundle;
                                bundle.putAll(flag);
                                try {
                                    String string6 = JSONObjectProtectorUtils.getString(jSONObject, "t");
                                    if (!TextUtils.isEmpty(string6)) {
                                        bundle.putString("time", string6);
                                    }
                                } catch (Throwable unused) {
                                    if (ALog.isPrintLog(ALog.Level.I)) {
                                        ALog.i("AgooFactory", "agoo msg has no time", new Object[0]);
                                    }
                                }
                                bundle.putLong("trace", System.currentTimeMillis());
                                bundle.putString("id", string3);
                                bundle.putString("body", string4);
                                bundle.putString("source", string2);
                                bundle.putString("fromAppkey", Config.a(mContext));
                                bundle.putString("extData", string);
                                bundle.putString("oriData", str2);
                                if (z) {
                                    sendMsgToBussiness(mContext, string2, bundle, z2, str, extraInfo);
                                } else {
                                    bundle.putString("type", "common-push");
                                    bundle.putString("message_source", str);
                                }
                            }
                        }
                    }
                    if (sb4.length() > 0) {
                        MsgDO msgDO2 = new MsgDO();
                        msgDO2.msgIds = sb3.toString();
                        msgDO2.removePacks = sb4.toString();
                        msgDO2.errorCode = "10";
                        msgDO2.messageSource = str;
                        this.notifyManager.handlerACKMessage(msgDO2, extraInfo);
                    }
                    return bundle;
                }
            } catch (Throwable th) {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("msgRecevie is error,e=");
                    sb6.append(th);
                    ALog.e("AgooFactory", StringBuilderCache.release(sb6), new Object[0]);
                    return null;
                }
                return null;
            }
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("handleMessage data==null,utdid=");
        sb7.append(UTDevice.getUtdid(mContext));
        ALog.i("AgooFactory", StringBuilderCache.release(sb7), new Object[0]);
        return null;
    }

    private void sendMsgToBussiness(Context context, String str, Bundle bundle, boolean z, String str2, TaoBaseService.ExtraInfo extraInfo) {
        Intent intent = new Intent();
        intent.setAction("org.agoo.android.intent.action.RECEIVE");
        intent.setPackage(str);
        intent.putExtras(bundle);
        intent.putExtra("type", "common-push");
        intent.putExtra("message_source", str2);
        intent.addFlags(32);
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("accs_extra", extraInfo);
            intent.putExtra("msg_agoo_bundle", bundle2);
        } catch (Throwable th) {
            ALog.e("AgooFactory", "sendMsgToBussiness", th, new Object[0]);
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMsgToBussiness intent:");
            sb.append(bundle.toString());
            sb.append(",utdid=");
            sb.append(UTDevice.getUtdid(context));
            sb.append(",pack=");
            sb.append(str);
            sb.append(",agooFlag=");
            sb.append(z);
            ALog.i("AgooFactory", StringBuilderCache.release(sb), new Object[0]);
        }
        intent.setClassName(str, com.taobao.accs.client.a.a());
        com.taobao.accs.a.a.a(context, intent);
    }
}
