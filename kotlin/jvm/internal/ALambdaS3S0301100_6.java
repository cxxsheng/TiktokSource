package kotlin.jvm.internal;

import X.C0C58;
import X.C0CKT;
import X.C0CLT;
import X.C0CLU;
import X.C316360CLn;
import X.C316370CLo;
import X.C936650aNA;
import X.InterfaceC316280CLf;
import android.os.SystemClock;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livelink.multilink.media.LinkMediaManager;
import com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS3S0301100_6 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0301100_6 aLambdaS3S0301100_6) {
        String message;
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
        String message2;
        int i = aLambdaS3S0301100_6.i3;
        if (i != -2) {
            if (i == -1) {
                LinkPipelineManager linkPipelineManager = (LinkPipelineManager) aLambdaS3S0301100_6.l2;
                C316360CLn c316360CLn = C316360CLn.LIZJ;
                long j = aLambdaS3S0301100_6.j4;
                Exception exc = (Exception) aLambdaS3S0301100_6.l1;
                c316360CLn.LIZ = j;
                if (exc != null && (message2 = exc.getMessage()) != null && (!StringsKt__StringsKt.isBlank(message2))) {
                    c316360CLn.LIZIZ = message2;
                }
                linkPipelineManager.LJJIZ(c316360CLn);
            }
        } else {
            LinkPipelineManager linkPipelineManager2 = (LinkPipelineManager) aLambdaS3S0301100_6.l2;
            C316370CLo c316370CLo = C316370CLo.LIZJ;
            long j2 = aLambdaS3S0301100_6.j4;
            Exception exc2 = (Exception) aLambdaS3S0301100_6.l1;
            c316370CLo.LIZ = j2;
            if (exc2 != null && (message = exc2.getMessage()) != null && (!StringsKt__StringsKt.isBlank(message))) {
                c316370CLo.LIZIZ = message;
            }
            linkPipelineManager2.LJJIZ(c316370CLo);
        }
        MultiLinkConfig multiLinkConfig = ((LinkPipelineManager) aLambdaS3S0301100_6.l2).LJI;
        if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
            Client client = (Client) aLambdaS3S0301100_6.l0;
            int i2 = aLambdaS3S0301100_6.i3;
            long j3 = aLambdaS3S0301100_6.j4;
            Exception exc3 = (Exception) aLambdaS3S0301100_6.l1;
            Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZ.ue(client, i2, j3, exc3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0301100_6 aLambdaS3S0301100_6) {
        String message;
        String message2;
        String message3;
        String message4;
        int i = aLambdaS3S0301100_6.i3;
        String message5 = null;
        if (i != -4) {
            if (i != -3) {
                if (i != -2) {
                    if (i == -1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("errorCode ");
                        sb.append(aLambdaS3S0301100_6.j4);
                        sb.append(" ,errorMsg ");
                        Exception exc = (Exception) aLambdaS3S0301100_6.l1;
                        if (exc != null) {
                            message4 = exc.getMessage();
                        } else {
                            message4 = null;
                        }
                        sb.append(message4);
                        LinkMonitor.LIZ("LinkMediaM", "rtc start fail", StringBuilderCache.release(sb), null, null, false, 120);
                        int i2 = (int) aLambdaS3S0301100_6.j4;
                        Exception exc2 = (Exception) aLambdaS3S0301100_6.l1;
                        if (exc2 != null) {
                            message5 = exc2.getMessage();
                        }
                        InteractLinkFullLinkMonitor.LJJJLIIL(i2, message5);
                        ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZIZ("rtc start fail", false);
                        ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZJ = false;
                        Disposable disposable = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJFF;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errorCode ");
                    sb2.append(aLambdaS3S0301100_6.j4);
                    sb2.append(" ,errorMsg ");
                    Exception exc3 = (Exception) aLambdaS3S0301100_6.l1;
                    if (exc3 != null) {
                        message3 = exc3.getMessage();
                    } else {
                        message3 = null;
                    }
                    sb2.append(message3);
                    LinkMonitor.LIZ("LinkMediaM", "rtc end fail", StringBuilderCache.release(sb2), null, null, false, 120);
                    long j = aLambdaS3S0301100_6.j4;
                    Exception exc4 = (Exception) aLambdaS3S0301100_6.l1;
                    if (exc4 != null) {
                        message5 = exc4.getMessage();
                    }
                    InteractLinkFullLinkMonitor.LJJLI(j, message5);
                    ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZLLL = false;
                    Disposable disposable2 = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJI;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(aLambdaS3S0301100_6.j4);
                sb3.append(" exception ");
                Exception exc5 = (Exception) aLambdaS3S0301100_6.l1;
                if (exc5 != null) {
                    message2 = exc5.getMessage();
                } else {
                    message2 = null;
                }
                sb3.append(message2);
                LinkMonitor.LIZ("LinkMediaM", "rtc error code", StringBuilderCache.release(sb3), null, null, false, 120);
                int i3 = (int) aLambdaS3S0301100_6.j4;
                Exception exc6 = (Exception) aLambdaS3S0301100_6.l1;
                if (exc6 != null) {
                    message5 = exc6.getMessage();
                }
                InteractLinkFullLinkMonitor.LJJIZ(i3, message5);
                ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZ("rtc error code");
                Disposable disposable3 = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJFF;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                Disposable disposable4 = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJI;
                if (disposable4 != null) {
                    disposable4.dispose();
                }
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("errorCode ");
            sb4.append(aLambdaS3S0301100_6.j4);
            sb4.append(" ,errorMsg ");
            Exception exc7 = (Exception) aLambdaS3S0301100_6.l1;
            if (exc7 != null) {
                message = exc7.getMessage();
            } else {
                message = null;
            }
            sb4.append(message);
            LinkMonitor.LIZ("LinkMediaM", "RtcLeaveRoomError", StringBuilderCache.release(sb4), null, null, false, 120);
            int i4 = (int) aLambdaS3S0301100_6.j4;
            Exception exc8 = (Exception) aLambdaS3S0301100_6.l1;
            if (exc8 != null) {
                message5 = exc8.getMessage();
            }
            InteractLinkFullLinkMonitor.LJJIZ(i4, message5);
        }
        Iterator<InterfaceC316280CLf> it = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJII.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().ue((Client) aLambdaS3S0301100_6.l0, aLambdaS3S0301100_6.i3, aLambdaS3S0301100_6.j4, (Exception) aLambdaS3S0301100_6.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S0301100_6 aLambdaS3S0301100_6) throws JSONException {
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet2;
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet3;
        Object obj;
        int i = aLambdaS3S0301100_6.i3;
        if (i != 4) {
            if (i != 5) {
                if (i != 10) {
                    if (i == 11 && (obj = ((Object[]) aLambdaS3S0301100_6.l1)[0]) != null && Intrinsics.areEqual(obj, C0C58.LJIIL().LJ)) {
                        LinkMonitor.LIZ("PipeLineM", "onRtcInfo", "received anchor first remote video", null, null, true, 56);
                        LinkMonitor.LJI = SystemClock.elapsedRealtime();
                    }
                } else {
                    Object obj2 = ((Object[]) aLambdaS3S0301100_6.l1)[0];
                    if (obj2 != null && Intrinsics.areEqual(obj2, C0C58.LJIIL().LJ)) {
                        LinkMonitor.LIZ("PipeLineM", "onRtcInfo", "received anchor first remote audio", null, null, true, 56);
                    }
                }
            } else {
                MultiLinkConfig multiLinkConfig = ((LinkPipelineManager) aLambdaS3S0301100_6.l2).LJI;
                if (multiLinkConfig != null && (copyOnWriteArraySet3 = multiLinkConfig.LJIILIIL) != null) {
                    Iterator<C0CLU> it = copyOnWriteArraySet3.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.LJJJJ();
                    }
                }
                ((LinkPipelineManager) aLambdaS3S0301100_6.l2).LJJJI("rtc engine stop");
            }
        } else {
            boolean z = LinkMonitor.LJII;
            LinkMonitor.LJFF = SystemClock.elapsedRealtime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[duration] rtc start duration ");
            sb.append(LinkMonitor.LJFF - LinkMonitor.LIZLLL);
            LinkMonitor.LIZ("PipeLineM", "onRtcInfo", StringBuilderCache.release(sb), null, null, true, 56);
            InteractLinkFullLinkMonitor.LJJJLL(LinkMonitor.LJFF - LinkMonitor.LIZLLL);
            InteractLinkFullLinkMonitor.LJJI();
            if (((LinkPipelineManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LJ.get()) {
                LinkMonitor.LIZ("PipeLineM", "onRtcInfo", "join channel finished when rtc start success", null, null, true, 56);
                ((LinkPipelineManager) aLambdaS3S0301100_6.l2).LJJJ(LinkPipelineManager.LinkSuccessSource.ADVANCE_SERVER);
            } else {
                LinkMonitor.LIZ("PipeLineM", "onRtcInfo", "rtc start success, wait server join finish", null, null, true, 56);
                MultiLinkConfig multiLinkConfig2 = ((LinkPipelineManager) aLambdaS3S0301100_6.l2).LJI;
                if (multiLinkConfig2 != null && (copyOnWriteArraySet = multiLinkConfig2.LJIILIIL) != null) {
                    Iterator<C0CLU> it2 = copyOnWriteArraySet.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZ.B();
                    }
                }
                return Unit.INSTANCE;
            }
        }
        MultiLinkConfig multiLinkConfig3 = ((LinkPipelineManager) aLambdaS3S0301100_6.l2).LJI;
        if (multiLinkConfig3 != null && (copyOnWriteArraySet2 = multiLinkConfig3.LJIILIIL) != null) {
            Client client = (Client) aLambdaS3S0301100_6.l0;
            int i2 = aLambdaS3S0301100_6.i3;
            long j = aLambdaS3S0301100_6.j4;
            Object[] objArr = (Object[]) aLambdaS3S0301100_6.l1;
            Iterator<C0CLU> it3 = copyOnWriteArraySet2.iterator();
            while (it3.hasNext()) {
                it3.next().LIZ.L2(client, i2, j, Arrays.copyOf(objArr, objArr.length));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0301100_6 aLambdaS3S0301100_6) throws JSONException {
        Object[] objArr;
        String str;
        Object obj;
        Object obj2;
        int i = aLambdaS3S0301100_6.i3;
        int i2 = 0;
        if (i != 4) {
            String string = null;
            if (i != 5) {
                if (i != 6) {
                    if (i != 8) {
                        if (i != 11) {
                            if (i != 19) {
                                switch (i) {
                                    case 301:
                                        LinkMonitor.LIZ("LinkMediaM", "forward stream idle", String.valueOf((Object[]) aLambdaS3S0301100_6.l1), null, null, false, 120);
                                        ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().getClass();
                                        break;
                                    case 302:
                                        LinkMonitor.LIZ("LinkMediaM", "forward stream success", String.valueOf((Object[]) aLambdaS3S0301100_6.l1), null, null, false, 120);
                                        ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().getClass();
                                        Object[] objArr2 = (Object[]) aLambdaS3S0301100_6.l1;
                                        Object obj3 = objArr2[0];
                                        Object obj4 = objArr2[1];
                                        ((LinkMediaManager) aLambdaS3S0301100_6.l2).getClass();
                                        InteractLinkFullLinkMonitor.LJJJJZ(SystemClock.elapsedRealtime() - 0, obj3, obj4);
                                        break;
                                    case 303:
                                        ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().getClass();
                                        LinkMonitor.LIZ("LinkMediaM", "forward stream failure", String.valueOf((Object[]) aLambdaS3S0301100_6.l1), null, null, false, 120);
                                        InteractLinkFullLinkMonitor.LJJJJLL(String.valueOf(((Object[]) aLambdaS3S0301100_6.l1)[0]), String.valueOf(((Object[]) aLambdaS3S0301100_6.l1)[1]));
                                        break;
                                }
                            } else {
                                LinkMonitor.LIZ("LinkMediaM", "remote video size changed", null, null, null, false, 124);
                                Object orNull = ArraysKt___ArraysKt.getOrNull((Object[]) aLambdaS3S0301100_6.l1, 0);
                                if (orNull instanceof String) {
                                    string = (String) orNull;
                                }
                                Object[] objArr3 = (Object[]) aLambdaS3S0301100_6.l1;
                                if (1 < objArr3.length) {
                                    obj2 = objArr3[1];
                                } else {
                                    obj2 = 0;
                                }
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue = ((Integer) obj2).intValue();
                                Object[] objArr4 = (Object[]) aLambdaS3S0301100_6.l1;
                                if (2 < objArr4.length) {
                                    i2 = objArr4[2];
                                }
                                Intrinsics.checkNotNull(i2, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue2 = ((Integer) i2).intValue();
                                if (string != null && (!StringsKt__StringsKt.isBlank(string)) && iIntValue > 0 && iIntValue2 > 0) {
                                    C0CLT c0clt = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJIIJ.get(string);
                                    if (c0clt != null) {
                                        c0clt.LIZIZ = iIntValue;
                                    }
                                    C0CLT c0clt2 = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJIIJ.get(string);
                                    if (c0clt2 != null) {
                                        c0clt2.LIZJ = iIntValue2;
                                    }
                                }
                            }
                        } else {
                            Object[] objArr5 = (Object[]) aLambdaS3S0301100_6.l1;
                            if (objArr5 != null) {
                                LinkMediaManager linkMediaManager = (LinkMediaManager) aLambdaS3S0301100_6.l2;
                                LinkMonitor.LIZ("LinkMediaM", "first remote video", null, null, null, false, 92);
                                Object orNull2 = ArraysKt___ArraysKt.getOrNull(objArr5, 0);
                                if (orNull2 instanceof String) {
                                    string = (String) orNull2;
                                }
                                Object orNull3 = ArraysKt___ArraysKt.getOrNull(objArr5, 1);
                                if (3 < objArr5.length) {
                                    obj = objArr5[3];
                                } else {
                                    obj = 0;
                                }
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue3 = ((Integer) obj).intValue();
                                if (4 < objArr5.length) {
                                    i2 = objArr5[4];
                                }
                                Intrinsics.checkNotNull(i2, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue4 = ((Integer) i2).intValue();
                                if (string != null && orNull3 != null) {
                                    InteractLinkFullLinkMonitor.LJJIJLIJ(string);
                                    linkMediaManager.LJIIJ.put(string, new C0CLT(iIntValue3, iIntValue4, orNull3));
                                }
                            }
                        }
                    } else {
                        Object[] objArr6 = (Object[]) aLambdaS3S0301100_6.l1;
                        if (objArr6 != null) {
                            LinkMediaManager linkMediaManager2 = (LinkMediaManager) aLambdaS3S0301100_6.l2;
                            Object orNull4 = ArraysKt___ArraysKt.getOrNull(objArr6, 0);
                            if (orNull4 instanceof String) {
                                str = (String) orNull4;
                            } else {
                                str = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("user leave ");
                            sb.append(str);
                            LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, false, 92);
                            if (str != null && (true ^ StringsKt__StringsKt.isBlank(str))) {
                                linkMediaManager2.LJIIJ.remove(str);
                            }
                        }
                    }
                } else if (6 == aLambdaS3S0301100_6.j4 && (objArr = (Object[]) aLambdaS3S0301100_6.l1) != null && objArr.length > 0) {
                    Object obj5 = objArr[0];
                    if (obj5 != null) {
                        string = obj5.toString();
                    }
                    Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    C0CKT.LJIJJ(LinkMonitorData.RTCConnectionLost, jSONObject, 0, String.valueOf(string), false, 20);
                    C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.RtcLinkError, "rtc_connection_lost", 0, String.valueOf(string), jSONObject, 72);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("rtc connection lost ");
                    sb2.append(objArr[0]);
                    LinkMonitor.LIZ("LinkMediaM", "onInfo", StringBuilderCache.release(sb2), null, null, false, 120);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("duration ");
                sb3.append(SystemClock.elapsedRealtime() - ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJIILL);
                LinkMonitor.LIZ("LinkMediaM", "rtc end succeed", StringBuilderCache.release(sb3), null, null, false, 120);
                InteractLinkFullLinkMonitor.LJJLIIIIJ(SystemClock.elapsedRealtime() - ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJIILL);
                ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZIZ("rtc end succeed", false);
                ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZLLL = false;
                ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().getClass();
                Client client = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LIZLLL;
                if (client != null) {
                    client.LLJZ(null);
                }
                Disposable disposable = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJFF;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" duration ");
            sb4.append(SystemClock.elapsedRealtime() - ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJIILJJIL);
            LinkMonitor.LIZ("LinkMediaM", "rtc start succeed", StringBuilderCache.release(sb4), null, null, false, 120);
            ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZJ = false;
            Disposable disposable3 = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJFF;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            if (!((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZLLL && ((LinkMediaManager) aLambdaS3S0301100_6.l2).LIZLLL != null) {
                ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJJIJIIJI().LIZIZ("rtc start succeed", true);
            } else {
                LinkMonitor.LIZ("LinkMediaM", "rtc start succeed when engine is stopping or stopped,ignore!", null, null, null, false, 124);
                return Unit.INSTANCE;
            }
        }
        Iterator<InterfaceC316280CLf> it = ((LinkMediaManager) aLambdaS3S0301100_6.l2).LJII.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC316280CLf next = it.next();
            Client client2 = (Client) aLambdaS3S0301100_6.l0;
            int i3 = aLambdaS3S0301100_6.i3;
            long j = aLambdaS3S0301100_6.j4;
            Object[] objArr7 = (Object[]) aLambdaS3S0301100_6.l1;
            next.L2(client2, i3, j, Arrays.copyOf(objArr7, objArr7.length));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0301100_6(int i, long j, Object[] objArr, LinkMediaManager linkMediaManager, Client client, int i2) {
        super(0);
        this.$t = i2;
        this.i3 = i;
        this.j4 = j;
        this.l1 = objArr;
        this.l2 = linkMediaManager;
        this.l0 = client;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0301100_6(int i, LinkPipelineManager linkPipelineManager, long j, Exception exc, Client client, int i2) {
        super(0);
        this.$t = i2;
        this.i3 = i;
        this.l2 = linkPipelineManager;
        this.j4 = j;
        this.l1 = exc;
        this.l0 = client;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0301100_6(int i, LinkPipelineManager linkPipelineManager, Object[] objArr, Client client, long j, int i2) {
        super(0);
        this.$t = i2;
        this.i3 = i;
        this.l2 = linkPipelineManager;
        this.l1 = objArr;
        this.l0 = client;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0301100_6(int i, long j, Exception exc, LinkMediaManager linkMediaManager, Client client, int i2) {
        super(0);
        this.$t = i2;
        this.i3 = i;
        this.j4 = j;
        this.l1 = exc;
        this.l2 = linkMediaManager;
        this.l0 = client;
    }
}
