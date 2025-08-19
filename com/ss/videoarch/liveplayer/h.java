package com.ss.videoarch.liveplayer;

import X.C434240Gtf;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.videoarch.liveplayer.i;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class h implements i.a {
    public final Context LIZ;
    public final VideoLiveManager LIZIZ;
    public final int LIZLLL;
    public final C434240Gtf LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public int LJIIJJI;
    public int LJIIL;
    public PthreadHandlerThreadV2 LJJII;
    public b LJJIII;
    public PthreadHandlerThreadV2 LJJIIJZLJL;
    public TransmitHandler LJJIIZ;
    public d LJJIJIIJI;
    public int LJIIIIZZ = 3;
    public int LJIIIZ = 1000;
    public int LJIIJ = 5000;
    public int LJIILIIL = 3;
    public int LJIILJJIL = -1;
    public String LJIILL = "";
    public String LJIILLIIL = "";
    public int LJIIZILJ = 1;
    public int LJIJ = 1;
    public int LJIJI = 1;
    public int LJIJJ = 1;
    public final c LJIJJLI = new c();
    public final e LJIL = new e();
    public volatile boolean LJJ = false;
    public boolean LJJI = false;
    public final Object LJJIFFI = new Object();
    public final Object LJJIIJ = new Object();
    public final f LJJIIZI = new f();
    public boolean LJJIJ = false;
    public int LJJIJIIJIL = -999;
    public final AtomicBoolean LJJIJIL = new AtomicBoolean(false);
    public int LJJIJL = 0;
    public int LJJIJLIJ = 0;
    public int LJJIL = 0;
    public int LJJIZ = 0;
    public int LJJJ = 0;
    public final Object LJJJI = new Object();
    public final ArrayList<a> LJJJIL = new ArrayList<>();
    public final i LIZJ = new i(this);

    public static String LIZLLL(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(171502642);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public final int LJFF() {
        return this.LJJIJL;
    }

    public final int LJI() {
        return this.LJJIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJJIL;
    }

    public final int LJIIIZ() {
        return this.LJJIJLIJ;
    }

    public final int LJII() {
        return this.LJIJJLI.LIZJ();
    }

    public static class c {
        public final Object LIZ = new Object();
        public final ArrayList<d> LIZIZ = new ArrayList<>();

        public final void LIZ() {
            synchronized (this.LIZ) {
                this.LIZIZ.clear();
            }
        }

        public final int LIZJ() {
            int size;
            synchronized (this.LIZ) {
                size = this.LIZIZ.size();
            }
            return size;
        }

        public final void LIZIZ() {
            synchronized (this.LIZ) {
                if (this.LIZIZ.size() > 0) {
                    this.LIZIZ.remove(0);
                }
            }
        }
    }

    public static class e {
        public final Object LIZ = new Object();
        public final LinkedList<Integer> LIZIZ = new LinkedList<>();

        public final void LIZ() {
            synchronized (this.LIZ) {
                this.LIZIZ.clear();
            }
        }

        public final Integer LIZJ() {
            Integer numPeekLast;
            synchronized (this.LIZ) {
                numPeekLast = this.LIZIZ.peekLast();
            }
            return numPeekLast;
        }

        public final Integer LIZLLL() {
            Integer numPollFirst;
            synchronized (this.LIZ) {
                numPollFirst = this.LIZIZ.pollFirst();
            }
            return numPollFirst;
        }

        public final void LIZIZ(int i) {
            synchronized (this.LIZ) {
                this.LIZIZ.offer(Integer.valueOf(i));
            }
        }
    }

    public final void LJIIZILJ() {
        synchronized (this.LJJIFFI) {
            b bVar = this.LJJIII;
            if (bVar != null) {
                QmiHandler.removeCallbacksAndMessages2(bVar, null);
            }
        }
    }

    public final void LJIJI() {
        synchronized (this.LJJIIJ) {
            TransmitHandler transmitHandler = this.LJJIIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
        }
    }

    public class f implements Runnable {
        public CallbackRunnable _d_p;
        public long a = -1;

        public final void LIZIZ() {
            h hVar = h.this;
            if (hVar.LJJIII != null) {
                synchronized (hVar.LJJJI) {
                    if (h.this.LJJJIL.size() > 0) {
                        if (SystemClock.uptimeMillis() >= h.this.LJJJIL.get(0).a.longValue()) {
                            h.this.LJJIII.sendEmptyMessage(4);
                        }
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (h.this.LJJIIJ) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (h.this.LJJIJIL.get()) {
                    h.this.LJIL.LIZ();
                    h.this.LJJIJIL.set(false);
                }
                LIZIZ();
                long j = this.a;
                if (j == -1 || jUptimeMillis - j > h.this.LJIIIZ) {
                    this.a = jUptimeMillis;
                    if (LIZ()) {
                        b bVar = h.this.LJJIII;
                        if (bVar != null) {
                            bVar.sendEmptyMessage(0);
                        }
                    } else {
                        b bVar2 = h.this.LJJIII;
                        if (bVar2 != null) {
                            bVar2.sendEmptyMessage(1);
                        }
                    }
                }
                TransmitHandler transmitHandler = h.this.LJJIIZ;
                if (transmitHandler != null) {
                    transmitHandler.postAtTime(this, jUptimeMillis + 100);
                }
            }
        }

        public final boolean LIZ() {
            h hVar;
            int size;
            try {
                hVar = h.this;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.PreloadHelper$TimerTask", "checkPlayerState", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (hVar.LJIJ == 0 && !hVar.LIZIZ.haveFirstLiveFrame()) {
                return false;
            }
            h hVar2 = h.this;
            if (hVar2.LJIJI == 0) {
                if (!h.this.LJIILL.contains(hVar2.LIZIZ.getNetType())) {
                    return false;
                }
            }
            h hVar3 = h.this;
            if (hVar3.LJIJJ == 0) {
                if (!h.this.LJIILLIIL.contains(hVar3.LIZIZ.getNetConnectType())) {
                    return false;
                }
            }
            h hVar4 = h.this;
            if (hVar4.LJIIJ <= 0) {
                return true;
            }
            int bufferingStallCount = hVar4.LIZIZ.getBufferingStallCount();
            long videoBufferLength = h.this.LIZIZ.getVideoBufferLength();
            long audioBufferLength = h.this.LIZIZ.getAudioBufferLength();
            e eVar = h.this.LJIL;
            synchronized (eVar.LIZ) {
                size = eVar.LIZIZ.size();
            }
            h hVar5 = h.this;
            if (size < hVar5.LJIIJ / hVar5.LJIIIZ) {
                hVar5.LJIL.LIZIZ(bufferingStallCount);
                return false;
            }
            if (bufferingStallCount < hVar5.LJIL.LIZJ().intValue()) {
                h.this.LJIL.LIZ();
                return false;
            }
            int iIntValue = h.this.LJIL.LIZLLL().intValue();
            h.this.LJIL.LIZIZ(bufferingStallCount);
            int i = bufferingStallCount - iIntValue;
            if (i == 0) {
                long j = h.this.LJIIJJI;
                if (videoBufferLength >= j && audioBufferLength >= j) {
                    return true;
                }
            } else {
                h hVar6 = h.this;
                if (hVar6.LJIILIIL > i) {
                    long j2 = hVar6.LJIIL;
                    if (videoBufferLength >= j2 && audioBufferLength >= j2) {
                        return true;
                    }
                }
            }
            h.this.LJIL.LIZ();
            return false;
        }

        public f() {
        }
    }

    public final void LIZIZ() {
        i iVar = this.LIZJ;
        iVar.getClass();
        try {
            if (iVar.LIZ != null) {
                i.LJIIJJI.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(i.LJIIJJI, iVar.LIZ, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.PreloadProxy", "cancelAll", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static class d {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public int LJI;
        public int LJII;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreloadParam{url='");
            sb.append(this.LIZ);
            sb.append('\'');
            sb.append(", format='");
            sb.append(this.LIZIZ);
            sb.append('\'');
            sb.append(", protocol='");
            sb.append(this.LIZJ);
            sb.append('\'');
            sb.append(", resolution='");
            sb.append(this.LJFF);
            sb.append('\'');
            sb.append(", enableProbeStartupBitrate='");
            sb.append(this.LJI);
            sb.append('\'');
            sb.append(", probeStartupBitrate='");
            sb.append(this.LJII);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public class b extends TransmitHandler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LJI(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public final void LJII() {
            a aVar;
            h hVar = h.this;
            if (hVar.LJJIJ) {
                return;
            }
            synchronized (hVar.LJJJI) {
                aVar = null;
                if (h.this.LJJJIL.size() > 0) {
                    a aVar2 = h.this.LJJJIL.get(0);
                    if (aVar2.a.longValue() > SystemClock.uptimeMillis()) {
                        MyLog.w("tt_preload", "updating mpd failed, too early!");
                    } else {
                        h.this.LJJJIL.remove(0);
                        aVar = aVar2;
                    }
                }
            }
            if (aVar != null) {
                Bundle bundle = aVar.b;
                if (bundle == null) {
                    MyLog.w("tt_preload", "updating mpd failed, bundle is null!");
                    return;
                }
                int i = bundle.getInt("mpd_update_count", 0) + 1;
                String string = bundle.getString("url");
                String string2 = bundle.getString("sdkParams");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    bundle.putInt("mpd_updating", 1);
                    bundle.putInt("mpd_update_count", i);
                    h hVar2 = h.this;
                    hVar2.LJJIJ = true;
                    int iLIZ = hVar2.LIZJ.LIZ(hVar2.LIZLLL, string, string2, bundle);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invoke mpd updating preload : ");
                    sb.append(iLIZ);
                    sb.append(" count: ");
                    sb.append(i);
                    MyLog.d("tt_preload", StringBuilderCache.release(sb));
                    if (iLIZ != 0) {
                        h.this.LJJIJ = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("mpd updating preload failed, error: ");
                        sb2.append(iLIZ);
                        MyLog.w("tt_preload", StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("updating mpd failed, url: ");
                sb3.append(string);
                sb3.append(" sdkParams: ");
                sb3.append(string2);
                MyLog.w("tt_preload", StringBuilderCache.release(sb3));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x037b  */
        /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x011c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJI(android.os.Message r12) throws org.json.JSONException, java.lang.SecurityException {
            /*
                Method dump skipped, instructions count: 942
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.h.b.LJI(android.os.Message):void");
        }

        public b(Looper looper) {
            super(looper);
        }
    }

    public final void LIZJ() {
        if (!this.LJJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[playerID : ");
            sb.append(this.LIZLLL);
            sb.append("] cancelPreload: PreloadHelper initialize error: ");
            sb.append(this.LJJIJIIJIL);
            MyLog.w("tt_preload", StringBuilderCache.release(sb));
            return;
        }
        if (!this.LJJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[playerID : ");
            sb2.append(this.LIZLLL);
            sb2.append("] cancelPreload: PreloadHelper no running");
            MyLog.w("tt_preload", StringBuilderCache.release(sb2));
            return;
        }
        if (this.LJIIZILJ == 1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[playerID : ");
            sb3.append(this.LIZLLL);
            sb3.append("] cancelPreload: don't need cancel because ignore stall");
            MyLog.w("tt_preload", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[playerID : ");
        sb4.append(this.LIZLLL);
        sb4.append("] cancelPreload");
        MyLog.d("tt_preload", StringBuilderCache.release(sb4));
        this.LJJIJIL.set(true);
        synchronized (this.LJJIFFI) {
            b bVar = this.LJJIII;
            if (bVar != null) {
                bVar.sendEmptyMessage(1);
            }
        }
    }

    public final void LJIILLIIL() {
        if (!this.LJJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[playerID : ");
            sb.append(this.LIZLLL);
            sb.append("] startPreload: PreloadHelper initialize error: ");
            sb.append(this.LJJIJIIJIL);
            MyLog.w("tt_preload", StringBuilderCache.release(sb));
            return;
        }
        if (this.LJJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[playerID : ");
            sb2.append(this.LIZLLL);
            sb2.append("] startPreload: PreloadHelper have running");
            MyLog.w("tt_preload", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[playerID : ");
        sb3.append(this.LIZLLL);
        sb3.append("] startPreload");
        MyLog.d("tt_preload", StringBuilderCache.release(sb3));
        i iVar = this.LIZJ;
        int i = this.LIZLLL;
        iVar.getClass();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.PreloadListener");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName}, new i.b(iVar.LIZIZ));
                i.LJI.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(i.LJI, iVar.LIZ, new Object[]{Integer.valueOf(i), objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance});
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.PreloadProxy", "addListener", "java/lang/Exception", ProfileManager.VERSION);
        }
        TransmitHandler transmitHandler = this.LJJIIZ;
        if (transmitHandler != null) {
            transmitHandler.post(this.LJJIIZI);
        }
        this.LJJ = true;
    }

    public final void LJIJ() {
        if (!this.LJJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[playerID : ");
            sb.append(this.LIZLLL);
            sb.append("] stopPreload: PreloadHelper initialize error: ");
            sb.append(this.LJJIJIIJIL);
            MyLog.w("tt_preload", StringBuilderCache.release(sb));
            return;
        }
        if (!this.LJJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[playerID : ");
            sb2.append(this.LIZLLL);
            sb2.append("] stopPreload: PreloadHelper no running");
            MyLog.w("tt_preload", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[playerID : ");
        sb3.append(this.LIZLLL);
        sb3.append("] stopPreload");
        MyLog.d("tt_preload", StringBuilderCache.release(sb3));
        i iVar = this.LIZJ;
        int i = this.LIZLLL;
        iVar.getClass();
        try {
            if (iVar.LIZ != null) {
                i.LJII.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(i.LJII, iVar.LIZ, new Object[]{Integer.valueOf(i)});
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.PreloadProxy", "remlis", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LJJIII.sendEmptyMessage(1);
        LJIJI();
        LJIIZILJ();
        synchronized (this.LJJJI) {
            this.LJJJIL.clear();
        }
        this.LJIJJLI.LIZ();
        this.LJIL.LIZ();
        this.LJJIJL = 0;
        this.LJJIJLIJ = 0;
        this.LJJIL = 0;
        this.LJJIZ = 0;
        this.LJJJ = 0;
        this.LJJIJ = false;
        this.LJJ = false;
    }

    public class a implements Comparable {
        public final Long a;
        public final Bundle b;

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            a aVar = (a) obj;
            if (this.a.longValue() > aVar.a.longValue()) {
                return 1;
            }
            if (this.a.longValue() < aVar.a.longValue()) {
                return -1;
            }
            return 0;
        }

        public a(Long l, Bundle bundle) {
            this.a = l;
            this.b = bundle;
            bundle.getInt("mpd_update_count", 0);
        }
    }

    public final void LIZ(int i) {
        i iVar = this.LIZJ;
        iVar.getClass();
        try {
            if (iVar.LIZ != null) {
                i.LJ.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(i.LJ, iVar.LIZ, new Object[]{Integer.valueOf(i)});
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.PreloadProxy", "attachPlayer", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJ(int i) {
        i iVar = this.LIZJ;
        iVar.getClass();
        try {
            if (iVar.LIZ != null) {
                i.LJFF.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(i.LJFF, iVar.LIZ, new Object[]{Integer.valueOf(i)});
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.PreloadProxy", "detachPlayer", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final JSONObject LJIIJ(com.ss.videoarch.liveplayer.model.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("PLAY-BitrateList", aVar.LIZJ(21, "main", null));
            jSONObject2.put("stream_session_vv_id", this.LJ.s4);
            return (JSONObject) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 21, null, jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.PreloadHelper", "getStrategyResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return jSONObject;
        }
    }

    public static Bundle LJIIL(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        Bundle bundle = new Bundle();
        try {
            if (jSONObject.has("StrategyList")) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("StrategyList");
            } else {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i);
                    if (jSONObject2 != null && jSONObject2.has("Name")) {
                        String strOptString = jSONObject2.optString("Name");
                        if (!TextUtils.isEmpty(strOptString)) {
                            bundle.putInt(strOptString, jSONObject2.optInt("Enable"));
                            if (jSONObject2.has("Time")) {
                                bundle.putInt("smooth_switch_interval", jSONObject2.optInt("Time"));
                            }
                            if (jSONObject2.has("FallbackToPlayerAbr")) {
                                bundle.putInt("enable_strategy_fallback", jSONObject2.optInt("FallbackToPlayerAbr"));
                            }
                            if (jSONObject2.has("Repeat")) {
                                bundle.putInt("enable_repeat_strategy", jSONObject2.optInt("Repeat"));
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.PreloadHelper", "pastr3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIJJI(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.h.LJIIJJI(java.lang.String):int");
    }

    @Override // com.ss.videoarch.liveplayer.i.a
    public void onPreloadEvent(int i, Bundle bundle) throws JSONException {
        if (bundle.getInt("mode", 0) == 1) {
            Bundle bundle2 = bundle.getBundle("ext_info");
            if (bundle2 != null) {
                int i2 = bundle2.getInt("mpd_updating", 0);
                int i3 = bundle2.getInt("mpd_update_int", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                LJIILL(i, i2, bundle);
                if (i == 1) {
                    synchronized (this.LJJJI) {
                        this.LJJJIL.add(new a(Long.valueOf(SystemClock.uptimeMillis() + i3), bundle2));
                        Collections.sort(this.LJJJIL);
                    }
                    return;
                }
                return;
            }
            return;
        }
        LJIILL(i, 0, bundle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILIIL(java.lang.String r15, java.lang.String r16) {
        /*
            r14 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            r5 = -1
            if (r0 != 0) goto Lb6
            r4 = r16
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto Lb6
            int r0 = r4.hashCode()
            r3 = 5
            r2 = 4
            r1 = 2
            switch(r0) {
                case 3274: goto L47;
                case 101607: goto L51;
                case 114657: goto L5b;
                case 114939: goto L66;
                case 3482174: goto L71;
                case 107947511: goto L7c;
                default: goto L19;
            }
        L19:
            r0 = -1
        L1a:
            r7 = 80
            java.lang.String r6 = "httpq"
            java.lang.String r4 = "https"
            if (r0 == r1) goto L44
            if (r0 == r2) goto L42
            if (r0 == r3) goto L42
            r7 = 443(0x1bb, float:6.21E-43)
            r8 = r4
        L29:
            java.lang.String r1 = "httpx"
            boolean r0 = r15.startsWith(r1)
            if (r0 == 0) goto L40
            java.lang.String r1 = r15.replaceAll(r1, r4)
        L35:
            boolean r0 = r15.startsWith(r6)
            if (r0 == 0) goto L87
            java.lang.String r1 = r15.replaceAll(r6, r4)
            goto L87
        L40:
            r1 = r15
            goto L35
        L42:
            r8 = r6
            goto L29
        L44:
            java.lang.String r8 = "http"
            goto L29
        L47:
            java.lang.String r0 = "h2"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            r0 = 0
            goto L1a
        L51:
            java.lang.String r0 = "h2q"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            r0 = 1
            goto L1a
        L5b:
            java.lang.String r0 = "tcp"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            r0 = 2
            goto L1a
        L66:
            java.lang.String r0 = "tls"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            r0 = 3
            goto L1a
        L71:
            java.lang.String r0 = "quic"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L7c:
            java.lang.String r0 = "quicu"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
            r0 = 5
            goto L1a
        L87:
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Exception -> La6
            r0.<init>(r1)     // Catch: java.lang.Exception -> La6
            java.lang.String r10 = r0.getHost()     // Catch: java.lang.Exception -> La6
            java.lang.String r13 = r0.getPath()     // Catch: java.lang.Exception -> La6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La6
            r0.<init>()     // Catch: java.lang.Exception -> La6
            java.lang.String r9 = "://"
            java.lang.String r11 = ":"
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = O.O.C(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> La6
            goto Lb8
        La6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.vid8.liv16.PreloadHelper"
            java.lang.String r0 = "replaceProtocolPortAndRemoveQuery"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lb6:
            java.lang.String r1 = ""
        Lb8:
            int r0 = r14.LJIILJJIL
            if (r0 == r5) goto Lc4
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = com.ss.videoarch.liveplayer.j.LIZ(r1, r0)
        Lc4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.h.LJIILIIL(java.lang.String, java.lang.String):java.lang.String");
    }

    public final void LJIILJJIL(int i, Bundle bundle) throws JSONException {
        JSONObject jSONObjectLJIILL;
        C434240Gtf c434240Gtf = this.LJ;
        if (c434240Gtf != null && c434240Gtf.f != null && (jSONObjectLJIILL = c434240Gtf.LJIILL()) != null) {
            try {
                jSONObjectLJIILL.put("event_key", "live_preload").put("preload_event", i).put("preload_url", bundle.getString("preload_url", "")).put("preload_code", bundle.getInt("preload_code", 0)).put("preload_sub_code", bundle.getInt("preload_sub_code", 0)).put("preload_error", bundle.getString("preload_error", "")).put("preload_num", bundle.getInt("preload_num", 0)).put("video_cached_num", bundle.getInt("video_cached_num", 0)).put("audio_cached_num", bundle.getInt("audio_cached_num", 0)).put("video_init_section_cached", bundle.getInt("video_init_section_cached", 0)).put("audio_init_section_cached", bundle.getInt("audio_init_section_cached", 0)).put("io_read_Bytes", bundle.getLong("io_read_Bytes", 0L)).put("cache_write_bytes", bundle.getLong("cache_write_bytes", 0L)).put("cache_waste_bytes", bundle.getLong("cache_waste_bytes", 0L)).put("cache_mode", bundle.getInt("cache_mode", 0)).put("cache_frame_count", bundle.getInt("cache_frame_count", 0)).put("cache_duration", bundle.getLong("cache_duration", 0L)).put("cancel_cost_time", bundle.getLong("cancel_cost_time", 0L)).put("pull_data", bundle.getString("pull_data", "")).put("enable_probe_startup_bitrate", bundle.getInt("enable_probe_startup_bitrate", 0)).put("probe_startup_bitrate", bundle.getInt("probe_startup_bitrate", 0));
                c434240Gtf.LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = c434240Gtf.M4;
                if (j > 0) {
                    c434240Gtf.M4 = j + 1;
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.log.LiveLoggerService", "onPreload", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    public final void LJIILL(int i, int i2, Bundle bundle) throws JSONException {
        int i3;
        int i4;
        d dVar;
        if (i == 1 || i == 2) {
            synchronized (this.LJJIFFI) {
                b bVar = this.LJJIII;
                if (bVar != null) {
                    if (i2 == 0) {
                        if (i == 1) {
                            i4 = 2;
                        } else {
                            i4 = 3;
                        }
                        bVar.sendEmptyMessage(i4);
                    } else {
                        if (i == 1) {
                            i3 = 5;
                        } else {
                            i3 = 6;
                        }
                        bVar.sendEmptyMessage(i3);
                    }
                }
            }
        }
        if (i2 == 0 && (dVar = this.LJJIJIIJI) != null) {
            bundle.putInt("enable_probe_startup_bitrate", dVar.LJI);
            bundle.putInt("probe_startup_bitrate", this.LJJIJIIJI.LJII);
            if (i == 1 || i == 2) {
                bundle.putString("pull_data", this.LJJIJIIJI.LJ);
            }
            LJIILJJIL(i, bundle);
        }
    }

    public h(Context context, VideoLiveManager videoLiveManager, C434240Gtf c434240Gtf) {
        this.LIZ = context.getApplicationContext();
        this.LIZIZ = videoLiveManager;
        this.LIZLLL = videoLiveManager.hashCode();
        this.LJ = c434240Gtf;
    }
}
