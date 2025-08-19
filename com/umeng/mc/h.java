package com.umeng.mc;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.umeng.message.common.UPLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class h {
    public static HandlerThread a;
    public static Handler b;
    public static c c;
    public static ReentrantLock d = new ReentrantLock();

    public h() {
        try {
            if (a == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("NetWorkSender");
                a = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                if (c == null) {
                    c = c.a();
                }
                if (b == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(a.getLooper()) { // from class: com.umeng.mc.h.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                com_umeng_mc_h$1_fork_by_async_handleMessage(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public void com_umeng_mc_h$1_fork_by_async_handleMessage(Message message) {
                            if (message.what == 273) {
                                try {
                                    h.d.tryLock(1L, TimeUnit.SECONDS);
                                    try {
                                        h.d();
                                    } catch (Throwable unused) {
                                    }
                                    h.d.unlock();
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "h_<init>_b");
                    b = (AnonymousClass1) transmitHandler;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a() {
        if (d.tryLock()) {
            try {
                a(273);
            } finally {
                d.unlock();
            }
        }
    }

    public static void d() {
        Context context = Util.a;
        if (!Util.c(context)) {
            return;
        }
        try {
            if (Util.a(context) > 0) {
                File fileB = Util.b(context);
                if (fileB != null) {
                    String path = fileB.getPath();
                    String name = fileB.getName();
                    if (g.a()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[Sender] send envelope file [ ");
                        sb.append(path);
                        sb.append("]. ");
                        UPLog.f("MC", StringBuilderCache.release(sb));
                    }
                    com.umeng.mc.p.b bVar = new com.umeng.mc.p.b();
                    try {
                        String str = "lite_logs";
                        String name2 = fileB.getName();
                        if (name2.startsWith("PR")) {
                            str = "lite_push_register";
                        } else if (name2.startsWith("PL")) {
                            str = "lite_push_launch";
                        }
                        byte[] bArrA = a(path);
                        HashMap map = new HashMap();
                        map.put("Msg-Type", "lite/json");
                        if (bArrA != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("https://ulogs.umeng.com/");
                            sb2.append(str);
                            Pair<Integer, byte[]> pairA = bVar.a(StringBuilderCache.release(sb2), map, bArrA);
                            if (pairA != null && 200 == ((Integer) pairA.first).intValue()) {
                                JSONObject jSONObject = new JSONObject(new String((byte[]) pairA.second));
                                if (jSONObject.optInt("resp_code") == 0) {
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("imp");
                                    if (jSONObjectOptJSONObject != null) {
                                        byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject).getBytes();
                                        com.umeng.mc.p.f.a(bytes, Util.b.getBytes());
                                        c.a(bytes);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileB);
                                } else {
                                    if (g.a()) {
                                        UPLog.f("MC", "[Sender] server response error, abandon and wait next trigger!");
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                if (g.a()) {
                                    UPLog.f("MC", "[Sender] Send envelope file failed, abandon and wait next trigger!");
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (!b(name)) {
                        b(273);
                        return;
                    }
                    return;
                }
                return;
            }
            if (g.a()) {
                UPLog.f("MC", "[Sender] The envelope file not exists, do nothing.");
            }
        } catch (Throwable unused2) {
        }
    }

    public static void b(int i) {
        Handler handler = b;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.what = i;
            b.sendMessage(messageObtainMessage);
        }
    }

    public static void a(int i) {
        Handler handler = b;
        if (handler != null && !QmiHandler.hasMessages2(handler, i)) {
            Message messageObtainMessage = b.obtainMessage();
            messageObtainMessage.what = i;
            b.sendMessage(messageObtainMessage);
        }
    }

    public static byte[] a(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable unused) {
            fileInputStream = null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            byteArrayOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                fileInputStream.close();
            } catch (Throwable unused2) {
            }
            return byteArray;
        } catch (Throwable unused3) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (Throwable unused4) {
                }
            }
            return null;
        }
    }

    public static boolean b(String str) {
        String[] list;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Util.a));
            sb.append(File.separator);
            sb.append(".mc_packet");
            File file = new File(StringBuilderCache.release(sb));
            if (!file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
                return false;
            }
            if (!Arrays.asList(list).contains(str)) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
