package com.bytedance.sync.v4.notify;

import X.C0HKM;
import X.C14ZG;
import X.C14ZI;
import X.C14ZJ;
import X.C14ZM;
import X.C1756960viF;
import X.C20328414Zj;
import X.C20329214Zr;
import X.C20332614aP;
import X.C20333214aV;
import X.C20333714aa;
import X.C20334514ai;
import X.C966030b8Y;
import X.InterfaceC20315814Un;
import X.InterfaceC20333014aT;
import X.InterfaceC20333514aY;
import X.RunnableC20333614aZ;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.model.DataType;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.PacketCtrl;
import com.bytedance.sync.v4.utils.UtilKtKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class MsgNotifierV4 implements Handler.Callback {
    public static final /* synthetic */ int f = 0;
    public final Configuration a;
    public final C14ZJ b;
    public final String c;
    public final Lazy d;
    public final Lazy e;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final Handler LIZLLL() {
        return (Handler) this.e.getValue();
    }

    public final void LIZ(Message msg) throws NumberFormatException {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 102) {
            QmiHandler.removeMessages2(LIZLLL(), 102);
            LIZJ(null);
        }
        if (msg.what == 104) {
            Object obj = msg.obj;
            if (obj != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : (List) obj) {
                    Long lValueOf = Long.valueOf(((C20334514ai) obj2).LJI);
                    Object arrayList = linkedHashMap.get(lValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(lValueOf, arrayList);
                    }
                    ((List) arrayList).add(obj2);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    LIZIZ(((Number) entry.getKey()).longValue(), (List) entry.getValue());
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.bytedance.sync.v4.presistence.table.SyncLogV4>");
            }
        }
        if (msg.what == 103) {
            Object obj3 = msg.obj;
            if (obj3 != null) {
                long jLongValue = ((Long) obj3).longValue();
                int i = msg.arg1;
                QmiHandler.removeMessages2(LIZLLL(), 103, Long.valueOf(jLongValue));
                Intrinsics.checkNotNullExpressionValue(((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo(), "getService(IDeviceInfoGe…r::class.java).deviceInfo");
                List listLJJLIIIJJI = ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJJLIIIJJI(i, jLongValue, System.currentTimeMillis());
                if (listLJJLIIIJJI != null && !listLJJLIIIJJI.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.c);
                    sb.append("submit one by one finished, business = ");
                    sb.append(jLongValue);
                    C20332614aP.LIZJ(StringBuilderCache.release(sb));
                    return;
                }
                int iLIZIZ = LIZIZ(jLongValue, listLJJLIIIJJI);
                if (iLIZIZ < 0) {
                    return;
                }
                if (listLJJLIIIJJI.size() >= 50) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.c);
                    sb2.append("continue one by one, business = ");
                    sb2.append(jLongValue);
                    C20332614aP.LIZJ(StringBuilderCache.release(sb2));
                    LJI(listLJJLIIIJJI.size() - iLIZIZ, jLongValue, 0L);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.c);
                sb3.append("submit one by one finished, business = ");
                sb3.append(jLongValue);
                C20332614aP.LIZJ(StringBuilderCache.release(sb3));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
    }

    public final void LIZJ(C20334514ai c20334514ai) throws NumberFormatException {
        boolean z;
        Object[] listener;
        C20332614aP.LIZJ(Intrinsics.stringPlus(this.c, "doNotifySnapshots"));
        InterfaceC20333014aT interfaceC20333014aT = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
        ArrayList arrayList = new ArrayList();
        try {
            ExecutorService CALLBACK_EXECUTORS = (ExecutorService) UtilKtKt.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(CALLBACK_EXECUTORS, "CALLBACK_EXECUTORS");
            int size = 0;
            do {
                try {
                    List<C20333714aa> listLJJLIIIIJ = interfaceC20333014aT.LJJLIIIIJ(size);
                    if (listLJJLIIIIJ != null && !listLJJLIIIIJ.isEmpty()) {
                        size += listLJJLIIIIJ.size();
                        if (listLJJLIIIIJ.size() >= 50) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
                        Intrinsics.checkNotNullExpressionValue(deviceInfo, "getService(IDeviceInfoGe…r::class.java).deviceInfo");
                        InterfaceC20333514aY interfaceC20333514aY = (InterfaceC20333514aY) C0HKM.LIZ(InterfaceC20333514aY.class);
                        for (C20333714aa c20333714aa : listLJJLIIIIJ) {
                            C14ZI c14zi = (C14ZI) ((ConcurrentHashMap) this.b.b).get(Long.valueOf(c20333714aa.LIZIZ));
                            if (c14zi == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(this.c);
                                sb.append("business not register,ignore submit snapshot. business = ");
                                sb.append(c20333714aa.LIZIZ);
                                C20332614aP.LIZJ(StringBuilderCache.release(sb));
                            } else {
                                synchronized (c14zi.LIZJ) {
                                    if (((ArrayList) c14zi.LIZJ).size() > 0) {
                                        listener = ((ArrayList) c14zi.LIZJ).toArray();
                                    } else {
                                        listener = null;
                                    }
                                }
                                if (listener != null && listener.length != 0) {
                                    if (!TextUtils.equals(c20333714aa.LIZLLL, deviceInfo.LIZ)) {
                                        C20332614aP.LIZIZ(this.c + "did is error ,not notify. did = " + ((Object) c20333714aa.LIZLLL) + ", current = " + ((Object) deviceInfo.LIZ));
                                    } else if (c20333714aa.LJII == Bucket.User && !C966030b8Y.LIZ(c20333714aa.LIZJ, deviceInfo.LIZIZ)) {
                                        C20332614aP.LIZIZ(this.c + "uid is error ,not notify. uid = " + ((Object) c20333714aa.LIZJ) + ", current = " + ((Object) deviceInfo.LIZIZ));
                                    } else {
                                        ISyncClient.Data data = new ISyncClient.Data();
                                        if (c20333714aa.LJIIIIZZ == DataType.FILE_PATH) {
                                            String str = c20333714aa.LIZ;
                                            Intrinsics.checkNotNullExpressionValue(str, "it.syncId");
                                            Long.parseLong(str);
                                            byte[] bArr = c20333714aa.LJFF;
                                            Intrinsics.checkNotNullExpressionValue(bArr, "it.data");
                                            Charset charset = Charsets.UTF_8;
                                            String data2 = interfaceC20333514aY.readData(new String(bArr, charset));
                                            if (data2 == null) {
                                                String str2 = c20333714aa.LIZ;
                                                Intrinsics.checkNotNullExpressionValue(str2, "it.syncId");
                                                LJFF(Long.parseLong(str2), "deserialization failed when submit snapshots");
                                            } else {
                                                byte[] bytes = data2.getBytes(charset);
                                                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                                                data.data = bytes;
                                            }
                                        } else {
                                            data.data = c20333714aa.LJFF;
                                        }
                                        data.LIZ = c20333714aa.LIZLLL;
                                        data.LIZIZ = c20333714aa.LIZJ;
                                        data.LIZJ = c20333714aa.LJIIIZ;
                                        data.LIZLLL = c20333714aa.LJIIJ;
                                        long j = c20333714aa.LJ;
                                        data.LJ = j;
                                        c20333714aa.LJI = j;
                                        int i = c20333714aa.LJIIL;
                                        c20333714aa.LJIIL = 0;
                                        try {
                                            interfaceC20333014aT.LJIIIZ(c20333714aa);
                                            arrayList.add(c20333714aa);
                                            Intrinsics.checkNotNullExpressionValue(listener, "listener");
                                            CALLBACK_EXECUTORS.submit(new RunnableC20333614aZ(c20334514ai, this, data, i, listener));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.sy.v4.not2.MsgNotifierV4", "doNotifySnapshots", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            C20329214Zr.LIZJ().ensureNotReachHere(e, "execute sql failed when changeSnapshotToNotified.");
                                        }
                                    }
                                } else {
                                    C20332614aP.LIZIZ(this.c + "listener is null ,not notify.snapshot = " + c20333714aa + " business = " + c20333714aa.LIZIZ);
                                }
                            }
                        }
                    } else {
                        C20332614aP.LIZJ(Intrinsics.stringPlus(this.c, "snapshots is null ,not notify"));
                        return;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sy.v4.not2.MsgNotifierV4", "doNotifySnapshots", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    C20329214Zr.LIZJ().ensureNotReachHere(e2, "execute sql failed. notifySnapshots .");
                    return;
                }
            } while (z);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sy.v4.not2.MsgNotifierV4", "doNotifySnapshots", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            C20329214Zr.LIZJ().ensureNotReachHere(e3, null);
        }
    }

    public MsgNotifierV4(Configuration configuration, C14ZJ mBusinessManager) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(mBusinessManager, "mBusinessManager");
        this.a = configuration;
        this.b = mBusinessManager;
        this.c = "[MsgNotifierV4] ";
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(76));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 106));
    }

    public final void LJFF(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append("something is wrong when notify. syncId = ");
        sb.append(j);
        sb.append(", errMsg = ");
        sb.append(str);
        C20332614aP.LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LJ(int i, List list) {
        C20334514ai c20334514ai;
        Map<String, String> map;
        String str;
        String str2;
        String str3;
        String str4;
        try {
            if (list.isEmpty()) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext() && (c20334514ai = (C20334514ai) it.next()) != null && (map = c20334514ai.LJIIZILJ) != null && Intrinsics.areEqual(map.get("hit_sampling"), ProfileManager.VERSION)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                String str5 = map.get("msg_id");
                if (str5 == null) {
                    str5 = "";
                }
                C1756960viF.LIZJ("msg_id", str5, jSONObject);
                C1756960viF.LIZIZ(c20334514ai.LJI, "biz_id", jSONObject);
                C1756960viF.LIZJ("sync_id", c20334514ai.LIZ, jSONObject);
                C1756960viF.LIZIZ(c20334514ai.LIZLLL, "cursor", jSONObject);
                String str6 = c20334514ai.LJIIZILJ.get("channel");
                if (str6 != null && Integer.parseInt(str6) == 0) {
                    str = "frontier";
                } else {
                    str = "http";
                }
                C1756960viF.LIZJ("ev_channel", str, jSONObject);
                int i2 = C20333214aV.LIZ[c20334514ai.LJIILIIL.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            str2 = "global";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str2 = "custom";
                    }
                } else {
                    str2 = "spec";
                }
                C1756960viF.LIZJ("topic_type", str2, jSONObject);
                C1756960viF.LIZJ("step", "biz_recv", jSONObject);
                C1756960viF.LIZIZ(System.currentTimeMillis(), "start_ms", jSONObject);
                C1756960viF.LIZIZ(jCurrentTimeMillis - c20334514ai.LJIIIZ, "cost_ms", jSONObject);
                if (i == 0) {
                    str3 = "success";
                } else {
                    str3 = "failed";
                }
                C1756960viF.LIZJ("result", str3, jSONObject);
                if (i != 0) {
                    C1756960viF.LIZJ(MiPushCommandMessage.KEY_REASON, "err", jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    if (i != 1) {
                        str4 = "db_err";
                    } else {
                        str4 = "no_biz";
                    }
                    jSONObject2.put("err", str4);
                    C1756960viF.LIZJ(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), jSONObject);
                }
                C14ZG.onEvent("sync_sdk_event_biz", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.not2.MsgNotifierV4", "onEventSubmit", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append("onEventSubmit error: ");
            sb.append(Log.getStackTraceString(th));
            C20332614aP.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public final int LIZIZ(long j, List<? extends C20334514ai> syncLog) throws NumberFormatException {
        Object[] listener;
        String str;
        String str2;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(syncLog, "syncLog");
        try {
            ExecutorService CALLBACK_EXECUTORS = (ExecutorService) UtilKtKt.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(CALLBACK_EXECUTORS, "CALLBACK_EXECUTORS");
            C14ZI c14zi = (C14ZI) ((ConcurrentHashMap) this.b.b).get(Long.valueOf(j));
            int i = 1;
            if (c14zi == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append("business not register,ignore it. business = ");
                sb.append(j);
                C20332614aP.LIZJ(StringBuilderCache.release(sb));
                LJ(1, syncLog);
                return -1;
            }
            synchronized (c14zi.LIZJ) {
                if (((ArrayList) c14zi.LIZJ).size() > 0) {
                    listener = ((ArrayList) c14zi.LIZJ).toArray();
                } else {
                    listener = null;
                }
            }
            boolean z = false;
            if (listener != null && listener.length != 0) {
                ArrayList arrayList = new ArrayList();
                C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
                Intrinsics.checkNotNullExpressionValue(deviceInfo, "getService(IDeviceInfoGe…r::class.java).deviceInfo");
                Iterator<T> it = syncLog.iterator();
                while (true) {
                    if (it.hasNext()) {
                        C20334514ai c20334514ai = (C20334514ai) it.next();
                        if (!TextUtils.equals(c20334514ai.LIZIZ, deviceInfo.LIZ)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.c);
                            sb2.append("did is error ,not notify. did = ");
                            sb2.append((Object) c20334514ai.LIZIZ);
                            sb2.append(", current = ");
                            sb2.append((Object) deviceInfo.LIZ);
                            C20332614aP.LIZIZ(StringBuilderCache.release(sb2));
                        } else if (c20334514ai.LJIIJJI == Bucket.User && !C966030b8Y.LIZ(c20334514ai.LIZJ, deviceInfo.LIZIZ)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(this.c);
                            sb3.append("uid is error ,not notify. uid = ");
                            sb3.append((Object) c20334514ai.LIZJ);
                            sb3.append(", current = ");
                            sb3.append((Object) deviceInfo.LIZIZ);
                            C20332614aP.LIZIZ(StringBuilderCache.release(sb3));
                        } else {
                            ISyncClient.Data data = new ISyncClient.Data();
                            DataType dataType = c20334514ai.LJIIIIZZ;
                            DataType dataType2 = DataType.FILE_PATH;
                            if (dataType == dataType2) {
                                Object value = this.d.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "<get-mFileDataCache>(...)");
                                String str3 = c20334514ai.LIZ;
                                Intrinsics.checkNotNullExpressionValue(str3, "it.syncId");
                                Long.parseLong(str3);
                                byte[] bArr = c20334514ai.LJ;
                                Intrinsics.checkNotNullExpressionValue(bArr, "it.data");
                                byte[] bArrLJJJJI = ((InterfaceC20333514aY) value).LJJJJI(new String(bArr, Charsets.UTF_8));
                                if (bArrLJJJJI == null) {
                                    String str4 = c20334514ai.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(str4, "it.syncId");
                                    LJFF(Long.parseLong(str4), "deserialization failed when submit syncLog");
                                    break;
                                }
                                data.data = bArrLJJJJI;
                            } else {
                                data.data = c20334514ai.LJ;
                            }
                            data.LIZ = c20334514ai.LIZIZ;
                            data.LIZIZ = c20334514ai.LIZJ;
                            data.LIZLLL = c20334514ai.LJIIJ;
                            data.LIZJ = c20334514ai.LJIIIZ;
                            data.LJ = c20334514ai.LIZLLL;
                            String str5 = c20334514ai.LJIIL;
                            if (str5 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str5, new char[]{':'}, false, 0, 6, (Object) null)) != null) {
                                str = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
                            } else {
                                str = null;
                            }
                            data.LJFF = str;
                            Map<String, String> map = c20334514ai.LJIIZILJ;
                            if (map == null) {
                                str2 = null;
                            } else {
                                str2 = (String) ((HashMap) map).get("msg_id");
                            }
                            data.LJI = str2;
                            if (((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJIILLIIL(CollectionsKt__CollectionsKt.arrayListOf(c20334514ai))) {
                                if (c20334514ai.LJIIIIZZ == dataType2) {
                                    Object value2 = this.d.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value2, "<get-mFileDataCache>(...)");
                                    byte[] bArr2 = c20334514ai.LJ;
                                    Intrinsics.checkNotNullExpressionValue(bArr2, "obj.data");
                                    ((InterfaceC20333514aY) value2).deleteFile(new String(bArr2, Charsets.UTF_8));
                                }
                                Intrinsics.checkNotNullExpressionValue(listener, "listener");
                                CALLBACK_EXECUTORS.submit(new RunnableC20333614aZ(c20334514ai, this, data, i, listener));
                                if (c20334514ai.LJIILLIIL == PacketCtrl.NeedFin) {
                                    arrayList.add(c20334514ai);
                                }
                            } else {
                                C20332614aP.LIZIZ(this.c + "delete syncLog failed, not notify, syncId = " + c20334514ai.LIZ + ", cursor = " + c20334514ai.LIZLLL);
                                LJ(2, CollectionsKt__CollectionsJVMKt.listOf(c20334514ai));
                                break;
                            }
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                if (!arrayList.isEmpty()) {
                    ((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LJJJLZIJ(arrayList);
                }
                if (z) {
                    return arrayList.size();
                }
                return -1;
            }
            C20332614aP.LIZ(this.c + "listener is empty ,ignore it. business = " + j);
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.not2.MsgNotifierV4", "doNotifyOnce", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C20329214Zr.LIZJ().ensureNotReachHere(e, null);
            return -1;
        }
    }

    public final void LJI(int i, long j, long j2) {
        QmiHandler.removeMessages2(LIZLLL(), 103, Long.valueOf(j));
        Message messageObtainMessage = LIZLLL().obtainMessage(103, Long.valueOf(j));
        messageObtainMessage.arg1 = i;
        LIZLLL().sendMessageDelayed(messageObtainMessage, j2);
    }
}
