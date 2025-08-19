package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.taobao.accs.antibrush.AntiBrush;
import com.taobao.accs.data.Message;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.accs.net.k;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d {
    public int b;
    public AntiBrush d;
    public Context h;
    public final com.taobao.accs.net.a i;
    public String j;
    public final ConcurrentMap<Message.Id, Message> f = new ConcurrentHashMap();
    public ConcurrentMap<String, ScheduledFuture<?>> a = new ConcurrentHashMap();
    public boolean g = false;
    public String e = "";
    public final LinkedHashMap<String, String> k = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.data.MessageHandler$1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            if (size() > 50) {
                return true;
            }
            return false;
        }
    };
    public Map<String, a> l = new HashMap();
    public FlowControl c = new FlowControl();

    private boolean b(int i) {
        return i == -1 || i == -9 || i == -10 || i == -11;
    }

    public boolean c() {
        return this.g;
    }

    public void a(byte[] bArr, String str) throws IOException {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(this.j, "onMessage", "host", str);
        }
        com.taobao.accs.utl.h hVar = new com.taobao.accs.utl.h(bArr);
        try {
            int iA = hVar.a();
            int i = (iA & ReportExperiment.MASK_REPORT) >> 4;
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                String str2 = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("version:");
                sb.append(i);
                ALog.d(str2, StringBuilderCache.release(sb), new Object[0]);
            }
            int i2 = iA & 15;
            if (ALog.isPrintLog(level)) {
                String str3 = this.j;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("compress:");
                sb2.append(i2);
                ALog.d(str3, StringBuilderCache.release(sb2), new Object[0]);
            }
            hVar.a();
            int iB = hVar.b();
            if (ALog.isPrintLog(level)) {
                String str4 = this.j;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("totalLen:");
                sb3.append(iB);
                ALog.d(str4, StringBuilderCache.release(sb3), new Object[0]);
            }
            int i3 = 0;
            while (i3 < iB) {
                int iB2 = hVar.b();
                int i4 = i3 + 2;
                if (iB2 > 0) {
                    byte[] bArr2 = new byte[iB2];
                    hVar.read(bArr2);
                    if (ALog.isPrintLog(ALog.Level.D)) {
                        String str5 = this.j;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("buf len:");
                        sb4.append(iB2);
                        ALog.d(str5, StringBuilderCache.release(sb4), new Object[0]);
                    }
                    i3 = i4 + iB2;
                    a(i2, bArr2, str, i);
                } else {
                    throw new IOException("data format error");
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private Map<Integer, String> a(com.taobao.accs.utl.h hVar) {
        HashMap map = null;
        if (hVar == null) {
            return null;
        }
        try {
            int iB = hVar.b();
            if (ALog.isPrintLog(ALog.Level.D)) {
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("extHeaderLen:");
                sb.append(iB);
                ALog.d(str, StringBuilderCache.release(sb), new Object[0]);
            }
            int i = 0;
            while (i < iB) {
                int iB2 = hVar.b();
                int i2 = (64512 & iB2) >> 10;
                int i3 = iB2 & 1023;
                String strA = hVar.a(i3);
                i = i + 2 + i3;
                if (map == null) {
                    map = new HashMap();
                }
                map.put(Integer.valueOf(i2), strA);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.d(this.j, "", "extHeaderType", Integer.valueOf(i2), "value", strA);
                }
            }
        } catch (Exception e) {
            ALog.e(this.j, "parseExtHeader", e, new Object[0]);
        }
        return map;
    }

    public void a(Message message, int i, Message.ReqType reqType, byte[] bArr, Map<Integer, String> map) {
        if (message.command == null || message.getType() < 0 || message.getType() == 2) {
            ALog.d(this.j, "onError, skip ping/ack", new Object[0]);
            return;
        }
        String str = message.cunstomDataId;
        if (str != null) {
            this.a.remove(str);
        }
        Message.ReqType reqType2 = null;
        if (this.d.checkAntiBrush(message.host, map)) {
            i = 70022;
            reqType = null;
            bArr = null;
            map = null;
        }
        int iA = this.c.a(map, message.serviceId);
        if (iA != 0) {
            if (iA == 2) {
                i = 70021;
            } else {
                i = iA == 3 ? 70023 : 70020;
            }
            bArr = null;
            map = null;
        } else {
            reqType2 = reqType;
        }
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d(this.j, "onResult", MiPushCommandMessage.KEY_COMMAND, message.command, "erorcode", Integer.valueOf(i));
        }
        if (message.command.intValue() == 102) {
            return;
        }
        if (!message.isCancel) {
            if (b(i) && message.command.intValue() != 100 && message.retryTimes <= Message.CONTROL_MAX_RETRY_TIMES) {
                message.startSendTime = System.currentTimeMillis();
                int i2 = message.retryTimes + 1;
                message.retryTimes = i2;
                ALog.d(this.j, "onResult", "retryTimes", Integer.valueOf(i2));
                this.i.b(message, true);
                return;
            }
            Intent intentC = c(message);
            intentC.putExtra("errorCode", i);
            Message.ReqType reqTypeValueOf = Message.ReqType.valueOf((message.e >> 13) & 3);
            if (reqType2 == Message.ReqType.RES || reqTypeValueOf == Message.ReqType.REQ) {
                intentC.putExtra("send_type", "res");
            }
            if (i == 200) {
                intentC.putExtra("data", bArr);
            }
            intentC.putExtra("appKey", this.i.b);
            intentC.putExtra("configTag", this.i.f14190m);
            a(map, intentC);
            e.a().b(this.h, intentC);
            return;
        }
        ALog.e(this.j, "onResult message is cancel", MiPushCommandMessage.KEY_COMMAND, message.command);
    }

    public void a(Message message) {
        if (message.getType() == -1 || message.getType() == 2 || message.isAck) {
            return;
        }
        this.f.put(message.getMsgId(), message);
    }

    public void a(int i) {
        this.g = false;
        Message.Id[] idArr = (Message.Id[]) this.f.keySet().toArray(new Message.Id[0]);
        if (idArr.length > 0) {
            ALog.d(this.j, "onNetworkFail", new Object[0]);
            for (Message.Id id : idArr) {
                Message messageRemove = this.f.remove(id);
                if (messageRemove != null) {
                    a(messageRemove, i);
                }
            }
        }
    }

    private byte[] a(String str, Map<Integer, String> map, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    int i = Integer.parseInt(map.get(17));
                    int i2 = Integer.parseInt(map.get(16));
                    if (i2 <= 1) {
                        throw new RuntimeException("burstNums <= 1");
                    }
                    if (i < 0 || i >= i2) {
                        throw new RuntimeException(String.format("burstNums:%s burstIndex:%s", Integer.valueOf(i2), Integer.valueOf(i)));
                    }
                    String str2 = map.get(18);
                    long j = 0;
                    try {
                        String str3 = map.get(15);
                        if (!TextUtils.isEmpty(str3)) {
                            j = Long.parseLong(str3);
                        }
                    } catch (Throwable th) {
                        ALog.w(this.j, "putBurstMessage", th, new Object[0]);
                    }
                    a aVar = this.l.get(str);
                    if (aVar == null) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(this.j, "putBurstMessage", "dataId", str, "burstLength", Integer.valueOf(i2));
                        }
                        aVar = new a(str, i2, str2);
                        aVar.a(j);
                        this.l.put(str, aVar);
                    }
                    return aVar.a(i, i2, bArr);
                }
            } catch (Throwable th2) {
                ALog.w(this.j, "putBurstMessage", th2, new Object[0]);
                return null;
            }
        }
        throw new RuntimeException("burstLength == 0");
    }

    private void a(Intent intent, String str, String str2, short s) {
        if (intent != null) {
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("source", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra("target", str2);
            }
            intent.putExtra("flags", s);
        }
    }

    public Set<Message.Id> d() {
        return this.f.keySet();
    }

    public void b() {
        ALog.d(this.j, "onRcvPing", new Object[0]);
        synchronized (d.class) {
            this.g = false;
        }
    }

    private void e() throws IOException {
        try {
            File dir = this.h.getDir("accs", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("message");
            sb.append(this.i.i());
            File file = new File(dir, StringBuilderCache.release(sb));
            if (!file.exists()) {
                ALog.d(this.j, "message file not exist", new Object[0]);
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    this.k.put(line, line);
                } else {
                    bufferedReader.close();
                    return;
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void f() throws IOException {
        try {
            File dir = this.h.getDir("accs", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("message");
            sb.append(this.i.i());
            FileWriter fileWriter = new FileWriter(new File(dir, StringBuilderCache.release(sb)));
            fileWriter.write("");
            Iterator<String> it = this.k.keySet().iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) it.next()).append((CharSequence) "\r\n");
            }
            fileWriter.close();
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void a() {
        ALog.d(this.j, "onSendPing", new Object[0]);
        synchronized (d.class) {
            this.g = true;
        }
    }

    public void a(byte[] bArr) throws IOException {
        a(bArr, (String) null);
    }

    private boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.k.containsKey(str);
    }

    private void d(String str) throws IOException {
        if (!TextUtils.isEmpty(str) && !this.k.containsKey(str)) {
            this.k.put(str, str);
            f();
        }
    }

    private Intent c(Message message) {
        Intent intent = new Intent("com.taobao.accs.intent.action.RECEIVE");
        intent.setPackage(message.l);
        intent.putExtra(MiPushCommandMessage.KEY_COMMAND, message.command);
        intent.putExtra("serviceId", message.serviceId);
        Integer num = message.command;
        if (num != null && num.intValue() == 100) {
            intent.putExtra("dataId", message.cunstomDataId);
        }
        return intent;
    }

    public Message a(String str) {
        return this.f.get(new Message.Id(0, str));
    }

    public void b(Message message) {
        int iIntValue;
        if (this.f.keySet().size() > 0) {
            Iterator<Message.Id> it = this.f.keySet().iterator();
            while (it.hasNext()) {
                Message message2 = this.f.get(it.next());
                if (message2 != null) {
                    if (message2.command != null && message2.getPackageName().equals(message.getPackageName()) && (((iIntValue = message.command.intValue()) != 1 && iIntValue != 2) || message2.command.intValue() == 1 || message2.command.intValue() == 2)) {
                        message2.isCancel = true;
                    }
                    if (message2.isCancel) {
                        ALog.e(this.j, "cancelControlMessage", MiPushCommandMessage.KEY_COMMAND, message2.command);
                    }
                }
            }
        }
    }

    public Message b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.f.remove(new Message.Id(0, str));
        }
        return null;
    }

    private byte[] a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = gZIPInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                return byteArrayOutputStream.toByteArray();
            } catch (Exception e) {
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uncompress data error ");
                sb.append(e.toString());
                ALog.e(str, StringBuilderCache.release(sb), new Object[0]);
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
                return null;
            }
        } finally {
            try {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused2) {
            }
        }
    }

    public void a(Message message, int i) {
        a(message, i, null, null, null);
    }

    public d(Context context, com.taobao.accs.net.a aVar) throws IOException {
        String strRelease;
        this.j = "MsgRecv_";
        this.h = context;
        this.i = aVar;
        this.d = new AntiBrush(this.h);
        if (aVar == null) {
            strRelease = this.j;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.j);
            sb.append(aVar.f14190m);
            strRelease = StringBuilderCache.release(sb);
        }
        this.j = strRelease;
        e();
    }

    private void a(Map<Integer, String> map, Intent intent) {
        if (map != null && intent != null) {
            intent.putExtra("ext_header", (HashMap) map);
        }
    }

    private void a(Message message, byte[] bArr) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        int i = -8;
        try {
            jSONObject = new JSONObject(new String(bArr));
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(this.j, "handleControlMessage parse", "json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        } catch (Throwable th) {
            ALog.e(this.j, "handleControlMessage", th, new Object[0]);
        }
        if (message.command.intValue() == 100) {
            i = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i = JSONObjectProtectorUtils.getInt(jSONObject, "code");
            if (i == 200) {
            }
            a(message, i, null, bArr, null);
        }
        int iIntValue = message.command.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue == 100 && (this.i instanceof k) && "4|sal|accs-iot".equals(message.h)) {
                    ((k) this.i).a(jSONObject);
                }
            } else {
                this.i.j().b(message.l);
            }
        } else {
            UtilityImpl.c("ACCS_SDK", this.h);
            try {
                this.i.j().a(this.h.getPackageName());
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                this.e = com.taobao.accs.utl.f.a(jSONObject2, "accsToken", null);
                if (jSONObject2 != null && (jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "packageNames")) != null) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                        if (UtilityImpl.a(this.h, string)) {
                            this.i.j().a(message.l);
                        } else {
                            ALog.d(this.j, "unbind app", "pkg", string);
                            com.taobao.accs.net.a aVar = this.i;
                            aVar.b(Message.buildUnbindApp(aVar.g(), string), true);
                        }
                    }
                }
            } catch (Throwable th2) {
                ALog.i(this.j, "no token/invalid app", th2);
            }
        }
        a(message, i, null, bArr, null);
    }

    public void a(Message message, int i, Map<Integer, String> map) {
        a(message, i, null, null, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0120 A[Catch: Exception -> 0x04b6, TRY_ENTER, TryCatch #2 {Exception -> 0x04b6, blocks: (B:46:0x0120, B:48:0x0126, B:50:0x014d, B:54:0x0184, B:57:0x0195, B:63:0x01e3, B:65:0x01e7, B:67:0x01eb, B:60:0x019e, B:49:0x0143), top: B:178:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0143 A[Catch: Exception -> 0x04b6, TryCatch #2 {Exception -> 0x04b6, blocks: (B:46:0x0120, B:48:0x0126, B:50:0x014d, B:54:0x0184, B:57:0x0195, B:63:0x01e3, B:65:0x01e7, B:67:0x01eb, B:60:0x019e, B:49:0x0143), top: B:178:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019e A[Catch: Exception -> 0x04b6, TryCatch #2 {Exception -> 0x04b6, blocks: (B:46:0x0120, B:48:0x0126, B:50:0x014d, B:54:0x0184, B:57:0x0195, B:63:0x01e3, B:65:0x01e7, B:67:0x01eb, B:60:0x019e, B:49:0x0143), top: B:178:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025f A[Catch: Exception -> 0x04b4, TryCatch #5 {Exception -> 0x04b4, blocks: (B:81:0x0230, B:86:0x025f, B:88:0x0265, B:90:0x0275, B:92:0x0279, B:94:0x0290, B:98:0x02a9, B:101:0x02b1, B:103:0x02bc, B:105:0x02c6, B:107:0x02d1, B:109:0x02d9, B:110:0x02ef, B:112:0x02fa, B:114:0x02fe, B:115:0x0301, B:119:0x0310, B:121:0x0324, B:123:0x032c, B:127:0x033c, B:129:0x034b, B:82:0x0240, B:83:0x0247), top: B:184:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(int r33, byte[] r34, java.lang.String r35, int r36) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.data.d.a(int, byte[], java.lang.String, int):void");
    }
}
