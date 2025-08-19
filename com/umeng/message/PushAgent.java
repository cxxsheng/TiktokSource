package com.umeng.message;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.utl.ALog;
import com.taobao.agoo.ICallback;
import com.taobao.agoo.IRegister;
import com.taobao.agoo.TaobaoRegister;
import com.umeng.mc.g;
import com.umeng.mc.p.d;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.UPushDeviceConfig;
import com.umeng.message.common.UPushHelper;
import com.umeng.message.core.UPushSdk;
import com.xiaomi.mipush.sdk.Constants;
import org.android.spdy.SpdyAgent;

/* loaded from: classes3.dex */
public class PushAgent {
    public static volatile PushAgent sInstance;
    public IUmengCallback mCallback;
    public IUmengRegisterCallback mRegisterCallback;

    public IUmengCallback getCallback() {
        return this.mCallback;
    }

    public IUmengRegisterCallback getRegisterCallback() {
        return this.mRegisterCallback;
    }

    public void onAppStart() {
        b.a().b();
    }

    public String getMessageAppkey() {
        return a.a().c();
    }

    public String getMessageSecret() {
        return a.a().d();
    }

    public String getRegistrationId() {
        return a.a().f();
    }

    private void disable() {
        try {
            final Context context = UPushSdk.getContext();
            TaobaoRegister.unbindAgoo(context, new ICallback() { // from class: com.umeng.message.PushAgent.3
                @Override // com.taobao.agoo.ICallback
                public void onSuccess() {
                    UPLog.d("Agent", "disable success.");
                    Intent intent = new Intent("com.umeng.message.action");
                    intent.setPackage(context.getPackageName());
                    intent.putExtra("cmd", 3);
                    intent.putExtra("status", true);
                    d.enqueueWork(context, UmengMessageCallbackHandlerService.class, intent);
                }

                @Override // com.taobao.agoo.ICallback
                public void onFailure(String str, String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("disable failure! code:");
                    sb.append(str);
                    sb.append(", msg:");
                    sb.append(str2);
                    UPLog.e("Agent", StringBuilderCache.release(sb));
                    Intent intent = new Intent("com.umeng.message.action");
                    intent.setPackage(context.getPackageName());
                    intent.putExtra("cmd", 3);
                    intent.putExtra("status", false);
                    intent.putExtra("code", str);
                    intent.putExtra("msg", str2);
                    d.enqueueWork(context, UmengMessageCallbackHandlerService.class, intent);
                }
            });
        } catch (Exception e) {
            UPLog.e("Agent", e.getMessage());
        }
    }

    private void enable() {
        try {
            final Context context = UPushSdk.getContext();
            TaobaoRegister.bindAgoo(context, new ICallback() { // from class: com.umeng.message.PushAgent.2
                @Override // com.taobao.agoo.ICallback
                public void onSuccess() {
                    UPLog.d("Agent", "enable success.");
                    Intent intent = new Intent("com.umeng.message.action");
                    intent.setPackage(context.getPackageName());
                    intent.putExtra("cmd", 2);
                    intent.putExtra("status", true);
                    d.enqueueWork(context, UmengMessageCallbackHandlerService.class, intent);
                }

                @Override // com.taobao.agoo.ICallback
                public void onFailure(String str, String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enable failure! code:");
                    sb.append(str);
                    sb.append(", msg:");
                    sb.append(str2);
                    UPLog.d("Agent", StringBuilderCache.release(sb));
                    Intent intent = new Intent("com.umeng.message.action");
                    intent.setPackage(context.getPackageName());
                    intent.putExtra("cmd", 2);
                    intent.putExtra("code", str);
                    intent.putExtra("msg", str2);
                    intent.putExtra("status", false);
                    d.enqueueWork(context, UmengMessageCallbackHandlerService.class, intent);
                }
            });
        } catch (Exception e) {
            UPLog.e("Agent", e.getMessage());
        }
    }

    private void register() {
        boolean z;
        try {
            a aVarA = a.a();
            String strC = aVarA.c();
            final String strD = aVarA.d();
            if (!TextUtils.isEmpty(strC) && !TextUtils.isEmpty(strD)) {
                if (!aVarA.h()) {
                    z = true;
                } else {
                    z = false;
                }
                final Context context = UPushSdk.getContext();
                UPushHelper.enableService(context, UmengMessageCallbackHandlerService.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("umeng:");
                sb.append(strC);
                final String strRelease = StringBuilderCache.release(sb);
                AccsClientConfig.Builder builder = new AccsClientConfig.Builder();
                builder.setAppKey(strRelease);
                builder.setAppSecret(strD);
                builder.setInappHost("umengacs.m.taobao.com");
                builder.setInappPubKey(11);
                builder.setChannelHost("umengjmacs.m.taobao.com");
                builder.setChannelPubKey(11);
                builder.setDisableChannel(z);
                builder.setTag("default");
                ACCSClient.init(context, builder.build());
                if (UPushDeviceConfig.isPropEquals("ro.miui.ui.version.name", "V8")) {
                    TaobaoRegister.setAgooMsgReceiveService(XiaomiIntentService.class.getName());
                } else {
                    TaobaoRegister.setAgooMsgReceiveService(UmengIntentService.class.getName());
                }
                boolean zI = aVarA.i();
                GlobalConfig.setAlarmHeartbeatEnable(zI);
                GlobalConfig.setJobHeartbeatEnable(zI);
                if (g.a()) {
                    UPLog.f("channel disable:", Boolean.valueOf(z), " hb:", Boolean.valueOf(zI));
                }
                com.umeng.message.common.a.a(new Runnable() { // from class: com.umeng.message.PushAgent.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("appkey:");
                        sb2.append(strRelease);
                        sb2.append(", secret:");
                        sb2.append(strD);
                        UPLog.d("Agent", StringBuilderCache.release(sb2));
                        try {
                            TaobaoRegister.register(context, "default", strRelease, strD, "android@umeng", new IRegister() { // from class: com.umeng.message.PushAgent.1.1
                                @Override // com.taobao.agoo.IRegister
                                public void onSuccess(String str) {
                                    UPLog.d("Agent", "register success. deviceToken:", str);
                                    Intent intent = new Intent("com.umeng.message.action");
                                    intent.setPackage(context.getPackageName());
                                    intent.putExtra(Constants.EXTRA_KEY_REG_ID, str);
                                    intent.putExtra("cmd", 1);
                                    intent.putExtra("status", true);
                                    d.enqueueWork(context, UmengMessageCallbackHandlerService.class, intent);
                                }

                                @Override // com.taobao.agoo.IRegister, com.taobao.agoo.ICallback
                                public void onFailure(String str, String str2) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("register failure! code:");
                                    sb3.append(str);
                                    sb3.append(", msg:");
                                    sb3.append(str2);
                                    UPLog.e("Agent", StringBuilderCache.release(sb3));
                                    Intent intent = new Intent("com.umeng.message.action");
                                    intent.setPackage(context.getPackageName());
                                    intent.putExtra("cmd", 1);
                                    intent.putExtra("status", false);
                                    intent.putExtra("code", str);
                                    intent.putExtra("msg", str2);
                                    d.enqueueWork(context, UmengMessageCallbackHandlerService.class, intent);
                                }
                            });
                        } catch (Exception e) {
                            UPLog.e("Agent", "register failure! ", e.getMessage());
                        }
                    }
                });
                return;
            }
            UPLog.e("Agent", "appkey、message secret cannot be empty！");
        } catch (Exception e) {
            UPLog.e("Agent", e.getMessage());
        }
    }

    public void setCallback(IUmengCallback iUmengCallback) {
        this.mCallback = iUmengCallback;
    }

    public void setRegisterCallback(IUmengRegisterCallback iUmengRegisterCallback) {
        this.mRegisterCallback = iUmengRegisterCallback;
    }

    public void disable(IUmengCallback iUmengCallback) {
        setCallback(iUmengCallback);
        disable();
    }

    public void enable(IUmengCallback iUmengCallback) {
        setCallback(iUmengCallback);
        enable();
    }

    public void register(IUmengRegisterCallback iUmengRegisterCallback) {
        setRegisterCallback(iUmengRegisterCallback);
        register();
    }

    public void setChannelEnable(boolean z) {
        a.a().b(z);
    }

    public void setHeartbeatEnable(boolean z) {
        a.a().c(z);
    }

    public <U extends UmengMessageService> void setPushIntentServiceClass(Class<U> cls) {
        a.a().a(cls);
    }

    public static void setDebugMode(boolean z) {
        ALog.setPrintLog(z);
        anet.channel.util.ALog.setPrintLog(z);
        SpdyAgent.enableDebug = z;
        UPLog.setEnable(z);
    }

    public static PushAgent getInstance(Context context) {
        if (sInstance == null) {
            synchronized (PushAgent.class) {
                if (sInstance == null) {
                    UPushSdk.init(context);
                    sInstance = new PushAgent();
                }
            }
        }
        return sInstance;
    }
}
