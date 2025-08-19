package com.bytedance.bdinstall.ticket;

import X.C0I9L;
import X.C0I9O;
import X.C0I9Q;
import X.C0JY0;
import X.C0VZP;
import X.C0VZV;
import X.C466050I9g;
import X.C812730Vng;
import X.C812780Vnl;
import X.C812810Vno;
import X.C813140VoL;
import X.C813190VoQ;
import X.InterfaceC812560VnP;
import X.InterfaceC812920Vnz;
import X.InterfaceC812960Vo3;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.bdinstall.ticket.TicketGuardAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class TicketGuardAdapter implements C0I9L {
    public static InterfaceC812920Vnz ticketGuardInitParam;
    public final C466050I9g mOptions;
    public final Map<String, Long> timestamp = new HashMap();
    public final Map<String, C813140VoL> providerRequestContentMap = new ConcurrentHashMap();

    @Override // X.C0I9L
    public Map<String, Long> getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: com.bytedance.bdinstall.ticket.TicketGuardAdapter$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC812920Vnz {
        @Override // X.InterfaceC812920Vnz
        public final InterfaceC812560VnP LIZ() {
            return new InterfaceC812560VnP() { // from class: X.0VnR
                @Override // X.InterfaceC812560VnP
                public final C805850Vca LIZ(String str, List list, Map map) {
                    return null;
                }
            };
        }

        @Override // X.InterfaceC812920Vnz
        public final Context getApplicationContext() {
            return TicketGuardAdapter.this.mOptions.LIZJ;
        }

        @Override // X.InterfaceC812920Vnz
        public final C0JY0 getLogger() {
            return new C0JY0() { // from class: X.0Vnf
                @Override // X.C0JY0
                public final void log(String str, String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str2);
                    C0I9Q.LIZ(StringBuilderCache.release(sb));
                }
            };
        }

        @Override // X.InterfaceC812920Vnz
        public final InterfaceC812960Vo3 getMonitor() {
            return new InterfaceC812960Vo3() { // from class: X.0Vne
                @Override // X.InterfaceC812960Vo3
                public void onEvent(String str, JSONObject jSONObject) {
                    C0I9G c0i9g = TicketGuardAdapter.this.mOptions.LJJIIZ;
                    if (c0i9g != null) {
                        c0i9g.onEvent(str, jSONObject);
                    }
                }
            };
        }

        public AnonymousClass1() {
        }
    }

    public static void setTicketGuardInitParam(InterfaceC812920Vnz interfaceC812920Vnz) {
        ticketGuardInitParam = interfaceC812920Vnz;
        if (interfaceC812920Vnz != null) {
            C0I9Q.LIZIZ("TicketGuard# ticketInit has init");
        }
    }

    @Override // X.C0I9L
    public void init(C0I9O c0i9o) {
        C812780Vnl.LIZJ(ticketGuardInitParam, new C812730Vng(this, c0i9o, System.currentTimeMillis()));
    }

    public TicketGuardAdapter(C466050I9g c466050I9g) {
        this.mOptions = c466050I9g;
        if (ticketGuardInitParam == null) {
            C0I9Q.LIZ("TicketGuard# ticketGuardInitParam is null, set default instance");
            ticketGuardInitParam = new AnonymousClass1();
        }
    }

    private List<Map<String, String>> TicketDataToJSON(List<C0VZV> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            try {
                C0VZV c0vzv = list.get(i);
                HashMap map = new HashMap();
                map.put("type", c0vzv.LJ());
                map.put("ticket", c0vzv.LIZJ());
                map.put("ts_sign", c0vzv.LIZLLL());
                map.put("cert", c0vzv.LIZ());
                arrayList.add(map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.ticket.TicketGuardAdapter", "TicketDataToJSON", "java/lang/Exception", ProfileManager.VERSION);
                C0I9Q.LIZJ("TicketGuard# ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C0I9Q.LIZ("TicketGuard# ticket data " + arrayList);
        return arrayList;
    }

    @Override // X.C0I9L
    public byte[] decryptTicket(byte[] bArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null) {
            try {
                byte[] bArrDecrypt = ticketGuardManager.decrypt(bArr);
                this.timestamp.put("ticket_decrypt", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TicketGuard# [decrypt] result ");
                sb.append(Arrays.toString(bArrDecrypt));
                C0I9Q.LIZ(StringBuilderCache.release(sb));
                return bArrDecrypt;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.ticket.TicketGuardAdapter", "decryptTicket", "java/lang/Exception", ProfileManager.VERSION);
                C0I9Q.LIZJ("TicketGuard# [decrypt] error ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return new byte[0];
    }

    @Override // X.C0I9L
    public List<Pair<String, String>> consumerTicketData(String str, String str2, String str3, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null) {
            Uri uri = Uri.parse(str);
            List<Pair<String, String>> list = ticketGuardManager.LIZ(new C0VZP(str2, str3, uri.getHost(), uri.getPath(), "dr_verify_result", z, true, !z, true, 0L, false)).LIZIZ;
            this.timestamp.put("consumer_ticket", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            C0I9Q.LIZ(String.format("TicketGuard# [before verify] url %s, ts_sign %s, target %s \n consumer ticket header is %s", str, str2, str3, list));
            return list;
        }
        return new ArrayList();
    }

    @Override // X.C0I9L
    public List<Pair<String, String>> providerTicketHeader(String str, boolean z, boolean z2, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null) {
            Uri uri = Uri.parse(str);
            C813140VoL c813140VoLLJIIIZ = ticketGuardManager.LJIIIZ(new C813190VoQ(uri.getHost(), uri.getPath(), z, z2, false));
            List<Pair<String, String>> list = c813140VoLLJIIIZ.LIZIZ;
            this.providerRequestContentMap.put(str2, c813140VoLLJIIIZ);
            this.timestamp.put("get_ticket", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            C0I9Q.LIZ(String.format("TicketGuard# [before register] url: %s, get ticket header: %s", uri, list));
            return list;
        }
        return new ArrayList();
    }

    @Override // X.C0I9L
    public List<Map<String, String>> handleProviderResponse(long j, String str, String str2, boolean z, List<Pair<String, String>> list, String str3) throws JSONException {
        C813140VoL c813140VoLRemove = this.providerRequestContentMap.remove(str3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null && c813140VoLRemove != null) {
            List<C0VZV> listLJ = ticketGuardManager.LJ(new C812810Vno(str, z, c813140VoLRemove, list));
            List<Map<String, String>> listTicketDataToJSON = TicketDataToJSON(listLJ);
            this.timestamp.put("ticket_handle_response", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TicketGuard# [after register] parse ticket data: ");
            sb.append(listLJ);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
            return listTicketDataToJSON;
        }
        return new ArrayList();
    }
}
