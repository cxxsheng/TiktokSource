package com.taobao.accs.data;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.f;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class Message implements Serializable {
    public static int CONTROL_MAX_RETRY_TIMES = 5;
    public static long a = 1;
    public String appSign;
    public byte b;
    public String bizId;
    public short c;
    public Integer command;
    public String cunstomDataId;
    public short d;
    public String dataId;
    public long delyTime;
    public short e;
    public byte f;
    public boolean force;
    public byte g;
    public String h;
    public URL host;
    public String i;
    public boolean isAck;
    public boolean isCancel;
    public Map<Integer, String> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f14188m;
    public Integer n;
    public String o;
    public String p;
    public String q;
    public Integer r;
    public int retryTimes;
    public String s;
    public String serviceId;
    public long startSendTime;

    /* renamed from: t, reason: collision with root package name */
    public String f14189t;
    public String u;
    public String userinfo;
    public byte[] v;
    public int w;
    public long x;
    public String y;
    public Id z;
    public int j = -1;
    public int timeout = 40000;

    public static class MsgResType implements Serializable {
        public static String name(int i) {
            return i != 0 ? i != 1 ? "INVALID" : "NEED_ACK" : "NO_ACK";
        }

        public static int valueOf(int i) {
            return i != 0 ? 1 : 0;
        }
    }

    public static class MsgType implements Serializable {
        public static String name(int i) {
            return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "INVALID" : "HANDSHAKE" : "PING" : "DATA" : "CONTROL";
        }

        public static int valueOf(int i) {
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        return 0;
                    }
                }
            }
            return i2;
        }
    }

    public static class Id implements Serializable {
        public int a;
        public String b;

        public String getDataId() {
            return this.b;
        }

        public int getId() {
            return this.a;
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Id id = (Id) obj;
            if (this.a == id.getId() || this.b.equals(id.getDataId())) {
                return true;
            }
            return false;
        }

        public Id(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    public String getDataId() {
        return this.dataId;
    }

    public long getDelyTime() {
        return this.delyTime;
    }

    public Id getMsgId() {
        return this.z;
    }

    public int getNode() {
        return this.w;
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public int getType() {
        return this.j;
    }

    public String getPackageName() {
        String str = this.l;
        if (str == null) {
            return "";
        }
        return str;
    }

    private String c() {
        return O.C("Msg_", this.y);
    }

    public boolean isControlFrame() {
        return "3|dm|".equals(this.h);
    }

    public Message() {
        synchronized (Message.class) {
            this.startSendTime = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.startSendTime);
            sb.append(".");
            sb.append(a);
            String strRelease = StringBuilderCache.release(sb);
            this.dataId = strRelease;
            long j = a;
            a = 1 + j;
            this.z = new Id((int) j, strRelease);
        }
    }

    public boolean isTimeOut() {
        if ((System.currentTimeMillis() - this.startSendTime) + this.delyTime >= this.timeout) {
            String strC = c();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delay time:");
            sb.append(this.delyTime);
            sb.append(" beforeSendTime:");
            sb.append(System.currentTimeMillis() - this.startSendTime);
            sb.append(" timeout");
            sb.append(this.timeout);
            ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
            return true;
        }
        return false;
    }

    public void b() throws JSONException {
        Integer num;
        Integer num2 = this.command;
        if (num2 != null && num2.intValue() != 100 && this.command.intValue() != 102) {
            f.a aVar = new f.a();
            if (this.command.intValue() == 100) {
                num = null;
            } else {
                num = this.command;
            }
            aVar.a(MiPushCommandMessage.KEY_COMMAND, num);
            aVar.a("appKey", this.f14188m);
            aVar.a("osType", this.n);
            aVar.a("sign", this.appSign);
            aVar.a("sdkVersion", this.r);
            aVar.a("appVersion", this.q);
            aVar.a("ttid", this.s);
            aVar.a("model", this.f14189t);
            aVar.a(Constants.PHONE_BRAND, this.u);
            aVar.a("os", this.o);
            aVar.a("exts", this.p);
            this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(aVar.a()).getBytes("utf-8");
        }
    }

    public void a() throws IOException {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            try {
            } catch (Exception unused) {
                return;
            }
        } catch (Throwable th) {
            th = th;
            gZIPOutputStream = null;
            byteArrayOutputStream = null;
        }
        if (this.v == null) {
            return;
        }
        byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(this.v);
                gZIPOutputStream.finish();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray != null && byteArray.length < this.v.length) {
                    this.v = byteArray;
                    this.b = (byte) 1;
                }
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                th = th2;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    return;
                } catch (Throwable th3) {
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused2) {
                            throw th3;
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            gZIPOutputStream = null;
        }
        byteArrayOutputStream.close();
    }

    public void setSendTime(long j) {
        this.x = j;
    }

    public enum ReqType {
        DATA,
        ACK,
        REQ,
        RES;

        public static ReqType valueOf(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return DATA;
                        }
                        return RES;
                    }
                    return REQ;
                }
                return ACK;
            }
            return DATA;
        }
    }

    public short a(Map<Integer, String> map) {
        short length = 0;
        if (map != null) {
            try {
                Iterator<Integer> it = map.keySet().iterator();
                while (it.hasNext()) {
                    String str = map.get(Integer.valueOf(it.next().intValue()));
                    if (!TextUtils.isEmpty(str)) {
                        length = (short) (length + ((short) (str.getBytes("utf-8").length & 1023)) + 2);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return length;
    }

    public static Message BuildPing(boolean z, int i) {
        Message message = new Message();
        message.j = 2;
        message.command = 201;
        message.force = z;
        message.delyTime = i;
        return message;
    }

    private void a(short s, boolean z) {
        this.j = 1;
        short s2 = (short) (((short) (((short) (((short) (s & (-16385))) | 8192)) & (-2049))) & (-65));
        this.e = s2;
        if (z) {
            this.e = (short) (s2 | 32);
        }
    }

    public static Message buildParameterError(String str, int i) {
        Message message = new Message();
        message.a(1, ReqType.ACK, 0);
        message.command = Integer.valueOf(i);
        message.l = str;
        return message;
    }

    public static Message buildUnbindApp(String str, String str2) {
        Message message = null;
        try {
            ALog.d("Msg", "buildUnbindApp", new Object[0]);
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            Message message2 = new Message();
            try {
                message2.w = 1;
                message2.a(1, ReqType.DATA, 1);
                message2.l = str2;
                message2.h = "3|dm|";
                message2.command = 2;
                message2.l = str2;
                message2.r = 221;
                message2.cunstomDataId = "ctrl_unbindapp";
                a(str, message2);
                return message2;
            } catch (Exception e) {
                e = e;
                message = message2;
                ALog.e("Msg", "buildUnbindApp", e.getMessage());
                return message;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public byte[] build(Context context, int i) throws IOException {
        String str;
        byte[] bytes;
        int length;
        try {
            b();
        } catch (UnsupportedEncodingException e) {
            ALog.e(c(), "build2", e, new Object[0]);
        } catch (JSONException e2) {
            ALog.e(c(), "build1", e2, new Object[0]);
        }
        byte[] bArr = this.v;
        if (bArr == null) {
            str = "";
        } else {
            str = new String(bArr);
        }
        a();
        if (!this.isAck) {
            StringBuilder sb = new StringBuilder();
            sb.append(UtilityImpl.g(context));
            sb.append("|");
            sb.append(this.l);
            sb.append("|");
            String str2 = this.serviceId;
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append("|");
            String str3 = this.userinfo;
            if (str3 == null) {
                str3 = "";
            }
            sb.append(str3);
            this.i = sb.toString();
        }
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.dataId);
            sb2.append("");
            bytes = StringBuilderCache.release(sb2).getBytes("utf-8");
            this.g = (byte) this.i.getBytes("utf-8").length;
            this.f = (byte) this.h.getBytes("utf-8").length;
        } catch (Exception e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            ALog.e(c(), "build3", e3, new Object[0]);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.dataId);
            sb3.append("");
            bytes = StringBuilderCache.release(sb3).getBytes();
            this.g = (byte) this.i.getBytes().length;
            this.f = (byte) this.h.getBytes().length;
        }
        short sA = a(this.k);
        int length2 = this.f + 3 + 1 + this.g + 1 + bytes.length;
        byte[] bArr2 = this.v;
        if (bArr2 == null) {
            length = 0;
        } else {
            length = bArr2.length;
        }
        short s = (short) (length2 + length + sA + 2);
        this.d = s;
        this.c = (short) (s + 2);
        com.taobao.accs.utl.g gVar = new com.taobao.accs.utl.g(this.c + 2 + 4);
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level)) {
            ALog.d(c(), "Build Message", "dataId", new String(bytes));
        }
        try {
            gVar.a((byte) (this.b | 32));
            if (ALog.isPrintLog(level)) {
                String strC = c();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("\tversion:2 compress:");
                sb4.append((int) this.b);
                ALog.d(strC, StringBuilderCache.release(sb4), new Object[0]);
            }
            if (i == 0) {
                gVar.a(Byte.MIN_VALUE);
                if (ALog.isPrintLog(level)) {
                    ALog.d(c(), "\tflag: 0x80", new Object[0]);
                }
            } else {
                gVar.a((byte) 64);
                if (ALog.isPrintLog(level)) {
                    ALog.d(c(), "\tflag: 0x40", new Object[0]);
                }
            }
            gVar.a(this.c);
            if (ALog.isPrintLog(level)) {
                String strC2 = c();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("\ttotalLength:");
                sb5.append((int) this.c);
                ALog.d(strC2, StringBuilderCache.release(sb5), new Object[0]);
            }
            gVar.a(this.d);
            if (ALog.isPrintLog(level)) {
                String strC3 = c();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("\tdataLength:");
                sb6.append((int) this.d);
                ALog.d(strC3, StringBuilderCache.release(sb6), new Object[0]);
            }
            gVar.a(this.e);
            if (ALog.isPrintLog(level)) {
                String strC4 = c();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("\tflags:");
                sb7.append(Integer.toHexString(this.e));
                ALog.d(strC4, StringBuilderCache.release(sb7), new Object[0]);
            }
            gVar.a(this.f);
            if (ALog.isPrintLog(level)) {
                String strC5 = c();
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("\ttargetLength:");
                sb8.append((int) this.f);
                ALog.d(strC5, StringBuilderCache.release(sb8), new Object[0]);
            }
            gVar.write(this.h.getBytes("utf-8"));
            if (ALog.isPrintLog(level)) {
                String strC6 = c();
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("\ttarget:");
                sb9.append(this.h);
                ALog.d(strC6, StringBuilderCache.release(sb9), new Object[0]);
            }
            gVar.a(this.g);
            if (ALog.isPrintLog(level)) {
                String strC7 = c();
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("\tsourceLength:");
                sb10.append((int) this.g);
                ALog.d(strC7, StringBuilderCache.release(sb10), new Object[0]);
            }
            gVar.write(this.i.getBytes("utf-8"));
            if (ALog.isPrintLog(level)) {
                String strC8 = c();
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("\tsource:");
                sb11.append(this.i);
                ALog.d(strC8, StringBuilderCache.release(sb11), new Object[0]);
            }
            gVar.a((byte) bytes.length);
            if (ALog.isPrintLog(level)) {
                String strC9 = c();
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("\tdataIdLength:");
                sb12.append(bytes.length);
                ALog.d(strC9, StringBuilderCache.release(sb12), new Object[0]);
            }
            gVar.write(bytes);
            if (ALog.isPrintLog(level)) {
                String strC10 = c();
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append("\tdataId:");
                sb13.append(new String(bytes));
                ALog.d(strC10, StringBuilderCache.release(sb13), new Object[0]);
            }
            gVar.a(sA);
            if (ALog.isPrintLog(level)) {
                String strC11 = c();
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append("\textHeader len:");
                sb14.append((int) sA);
                ALog.d(strC11, StringBuilderCache.release(sb14), new Object[0]);
            }
            Map<Integer, String> map = this.k;
            if (map != null) {
                Iterator<Integer> it = map.keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    String str4 = this.k.get(Integer.valueOf(iIntValue));
                    if (!TextUtils.isEmpty(str4)) {
                        gVar.a((short) ((((short) iIntValue) << 10) | ((short) (str4.getBytes("utf-8").length & 1023))));
                        gVar.write(str4.getBytes("utf-8"));
                        if (ALog.isPrintLog(ALog.Level.D)) {
                            String strC12 = c();
                            StringBuilder sb15 = StringBuilderCache.get();
                            sb15.append("\textHeader key:");
                            sb15.append(iIntValue);
                            sb15.append(" value:");
                            sb15.append(str4);
                            ALog.d(strC12, StringBuilderCache.release(sb15), new Object[0]);
                        }
                    }
                }
            }
            byte[] bArr3 = this.v;
            if (bArr3 != null) {
                gVar.write(bArr3);
            }
            if (ALog.isPrintLog(ALog.Level.D)) {
                String strC13 = c();
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append("\toriData:");
                sb16.append(str);
                ALog.d(strC13, StringBuilderCache.release(sb16), new Object[0]);
            }
            gVar.flush();
        } catch (IOException e4) {
            ALog.e(c(), "build4", e4, new Object[0]);
        }
        byte[] byteArray = gVar.toByteArray();
        try {
            gVar.close();
            return byteArray;
        } catch (IOException e5) {
            ALog.e(c(), "build5", e5, new Object[0]);
            return byteArray;
        }
    }

    public static void a(String str, Message message) {
        try {
            message.host = new URL(str);
        } catch (Exception e) {
            ALog.e("Msg", "setControlHost", e, new Object[0]);
        }
    }

    private void a(int i, ReqType reqType, int i2) {
        this.j = i;
        if (i != 2) {
            this.e = (short) (((((i & 1) << 4) | (reqType.ordinal() << 2)) | i2) << 11);
        }
    }

    public static void a(String str, Message message, ACCSManager.AccsRequest accsRequest) {
        URL url = accsRequest.host;
        if (url == null) {
            try {
                message.host = new URL(str);
                return;
            } catch (MalformedURLException e) {
                ALog.e("Msg", "setUnit", e, new Object[0]);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        message.host = url;
    }

    public static Message buildBindApp(String str, String str2, Context context, Intent intent) {
        Message messageBuildBindApp = null;
        try {
            messageBuildBindApp = buildBindApp(context, str2, intent.getStringExtra("appKey"), intent.getStringExtra("app_sercet"), intent.getStringExtra("packageName"), intent.getStringExtra("ttid"), intent.getStringExtra("appVersion"));
            a(str, messageBuildBindApp);
            return messageBuildBindApp;
        } catch (Exception e) {
            ALog.e("Msg", "buildBindApp", e.getMessage());
            return messageBuildBindApp;
        }
    }

    public static void a(Message message, String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4) || str2 != null) {
            message.k = new HashMap();
            if (str3 != null && UtilityImpl.a(str3) <= 1023) {
                message.k.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_BUSINESS.ordinal()), str3);
            }
            if (str4 != null && UtilityImpl.a(str4) <= 1023) {
                message.k.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_TAG.ordinal()), str4);
            }
            if (str2 != null && UtilityImpl.a(str2) <= 1023) {
                message.k.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_COOKIE.ordinal()), str2);
            }
            if (str != null && UtilityImpl.a(str) <= 1023) {
                message.k.put(19, str);
            }
        }
    }

    public static Message buildBindApp(Context context, String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.w = 1;
        message.a(1, ReqType.DATA, 1);
        message.n = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.VERSION.SDK_INT);
        sb.append("");
        message.o = StringBuilderCache.release(sb);
        message.l = str4;
        message.h = "3|dm|";
        message.command = 1;
        message.f14188m = str2;
        message.appSign = UtilityImpl.a(str2, str3, UtilityImpl.g(context));
        message.r = 221;
        message.q = str6;
        message.l = str4;
        message.s = str5;
        message.f14189t = Build.MODEL;
        message.u = Build.BRAND;
        message.cunstomDataId = "ctrl_bindapp";
        message.y = str;
        f.a aVar = new f.a();
        aVar.a("notifyEnable", UtilityImpl.i(context));
        aVar.a("romInfo", UtilityImpl.h());
        message.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(aVar.a());
        UtilityImpl.a(context, "ACCS_SDK", UtilityImpl.i(context));
        return message;
    }

    public static Message buildSendData(String str, String str2, String str3, Context context, String str4, ACCSManager.AccsRequest accsRequest, boolean z) {
        String str5;
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.w = 1;
        message.a(1, ReqType.DATA, 1);
        message.command = 100;
        message.l = str4;
        message.serviceId = accsRequest.serviceId;
        message.v = accsRequest.data;
        if (TextUtils.isEmpty(accsRequest.targetServiceName)) {
            str5 = accsRequest.serviceId;
        } else {
            str5 = accsRequest.targetServiceName;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("2|");
        sb.append(str5);
        sb.append("|");
        String str6 = accsRequest.target;
        if (str6 == null) {
            str6 = "";
        }
        sb.append(str6);
        message.h = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(accsRequest.dataId)) {
            accsRequest.dataId = message.getMsgId().getDataId();
        }
        message.cunstomDataId = accsRequest.dataId;
        message.bizId = accsRequest.businessId;
        int i = accsRequest.timeout;
        if (i > 0) {
            message.timeout = i;
        }
        if (z) {
            a(str, message, accsRequest);
        } else {
            message.host = accsRequest.host;
        }
        a(message, str3, null, accsRequest.businessId, accsRequest.tag);
        message.y = str2;
        return message;
    }

    public static Message buildRequest(Context context, String str, String str2, String str3, String str4, String str5, ACCSManager.AccsRequest accsRequest, boolean z) {
        String str6;
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.w = 1;
        message.a(1, ReqType.REQ, 1);
        message.command = 100;
        message.l = str4;
        message.serviceId = accsRequest.serviceId;
        message.v = accsRequest.data;
        if (TextUtils.isEmpty(accsRequest.targetServiceName)) {
            str6 = accsRequest.serviceId;
        } else {
            str6 = accsRequest.targetServiceName;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str5);
        sb.append(str6);
        sb.append("|");
        String str7 = accsRequest.target;
        if (str7 == null) {
            str7 = "";
        }
        sb.append(str7);
        message.h = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(accsRequest.dataId)) {
            accsRequest.dataId = message.getMsgId().getDataId();
        }
        message.cunstomDataId = accsRequest.dataId;
        message.bizId = accsRequest.businessId;
        message.y = str2;
        int i = accsRequest.timeout;
        if (i > 0) {
            message.timeout = i;
        }
        if (z) {
            a(str, message, accsRequest);
        } else {
            message.host = accsRequest.host;
        }
        a(message, str3, null, accsRequest.businessId, accsRequest.tag);
        message.y = str2;
        return message;
    }

    public static Message buildPushAck(String str, String str2, String str3, String str4, String str5, boolean z, short s, String str6, Map<Integer, String> map) {
        Message message = new Message();
        message.w = 1;
        message.a(s, z);
        message.i = str3;
        message.h = str4;
        message.dataId = str5;
        message.isAck = true;
        message.k = map;
        try {
            try {
                if (TextUtils.isEmpty(str6)) {
                    message.host = new URL(str);
                } else {
                    message.host = new URL(str6);
                }
                message.y = str2;
                if (message.host == null) {
                    message.host = new URL(str);
                    return message;
                }
            } catch (Throwable th) {
                try {
                    ALog.e("Msg", "buildPushAck", th, new Object[0]);
                    if (message.host == null) {
                        message.host = new URL(str);
                        return message;
                    }
                } catch (Throwable th2) {
                    if (message.host == null) {
                        try {
                            new URL(str);
                            throw th2;
                        } catch (MalformedURLException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (MalformedURLException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return message;
    }
}
