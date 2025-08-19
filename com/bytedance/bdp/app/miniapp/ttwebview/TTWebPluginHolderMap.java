package com.bytedance.bdp.app.miniapp.ttwebview;

import X.C1CCE;
import X.C1CCF;
import X.C1CCH;
import X.C1CCJ;
import X.C1CCK;
import X.C1CCL;
import X.C1CCM;
import X.C967560bB1;
import X.InterfaceC1796710wkM;
import X.InterfaceC2230541CBt;
import X.SurfaceHolderC1761250vpA;
import Y.ATListenerS651S0100000_47;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.video.precreate.TTVideoPreCreateSurface;
import com.tt.miniapp.video.report.VideoReporter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TTWebPluginHolderMap {
    public final C1CCM LIZ;
    public final HashMap<String, PluginHolder> LIZIZ;

    public static final class PluginHolder implements C1CCL {
        public final String LIZ;
        public final C1CCM LIZIZ;
        public C1CCF LIZJ;
        public ViewGroup LIZLLL;
        public SurfaceTexture LJ;
        public SurfaceHolderC1761250vpA LJFF;
        public View LJI;
        public View LJII;
        public C1CCK LJIIIIZZ;
        public InterfaceC1796710wkM LJIIIZ;
        public Integer[] LJIIJ;
        public Integer[] LJIIJJI;
        public final C1CCH LJIIL;

        public final void LJ() {
            C1CCH c1cch = this.LJIIL;
            c1cch.b = false;
            c1cch.d = false;
            View view = this.LJI;
            ViewGroup viewGroup = this.LIZLLL;
            if (viewGroup != null && view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                }
                viewGroup.addView(view);
                C1CCH c1cch2 = this.LJIIL;
                c1cch2.b = true;
                BdpPool.cancelRunnable(c1cch2);
            }
        }

        public final void LJI() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unbind, id:");
            sb.append(this.LIZ);
            BdpLogger.i("TTWebPluginHolderMap", StringBuilderCache.release(sb));
            C1CCH c1cch = this.LJIIL;
            c1cch.c = true;
            BdpPool.cancelRunnable(c1cch);
            this.LJIIIZ = null;
            this.LJI = null;
        }

        @Override // X.C1CCL
        public final void onDestroy() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy, id:");
            sb.append(this.LIZ);
            BdpLogger.i("TTWebPluginHolderMap", StringBuilderCache.release(sb));
            C1CCH c1cch = this.LJIIL;
            c1cch.d = true;
            BdpPool.cancelRunnable(c1cch);
            C1CCK c1cck = this.LJIIIIZZ;
            if (c1cck != null) {
                c1cck.onSurfaceDestroyed();
            }
            SurfaceHolderC1761250vpA surfaceHolderC1761250vpA = this.LJFF;
            if (surfaceHolderC1761250vpA != null) {
                Iterator<SurfaceHolder.Callback> it = surfaceHolderC1761250vpA.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().surfaceDestroyed(surfaceHolderC1761250vpA);
                }
            }
        }

        @Override // X.C1CCL
        public final void LIZ(SurfaceTexture surfaceTexture) {
            String str;
            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceCreated, id:");
            sb.append(this.LIZ);
            BdpLogger.i("TTWebPluginHolderMap", StringBuilderCache.release(sb));
            this.LJ = surfaceTexture;
            this.LJFF = new SurfaceHolderC1761250vpA(new Surface(surfaceTexture));
            LJFF(false);
            C1CCH c1cch = this.LJIIL;
            String str2 = this.LIZ;
            C1CCF c1ccf = this.LIZJ;
            if (c1ccf == null || (str = c1ccf.LIZLLL) == null) {
                str = "";
            }
            c1cch.LIZ(str2, str);
        }

        @Override // X.C1CCL
        public final void LIZIZ(ViewGroup container) {
            String str;
            Intrinsics.checkNotNullParameter(container, "container");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onContainerReady, id:");
            sb.append(this.LIZ);
            BdpLogger.i("TTWebPluginHolderMap", StringBuilderCache.release(sb));
            this.LIZLLL = container;
            C1CCF c1ccf = this.LIZJ;
            if (c1ccf != null && c1ccf.LJIIJJI) {
                return;
            }
            LJ();
            C1CCH c1cch = this.LJIIL;
            String str2 = this.LIZ;
            C1CCF c1ccf2 = this.LIZJ;
            if (c1ccf2 == null || (str = c1ccf2.LIZLLL) == null) {
                str = "";
            }
            c1cch.LIZ(str2, str);
        }

        public final void LJFF(boolean z) {
            C1CCE c1cceLIZLLL;
            C1CCH c1cch = this.LJIIL;
            c1cch.b = false;
            c1cch.d = false;
            C1CCK c1cck = this.LJIIIIZZ;
            SurfaceTexture surfaceTexture = this.LJ;
            SurfaceHolderC1761250vpA surfaceHolderC1761250vpA = this.LJFF;
            if (surfaceTexture != null && c1cck != null && surfaceHolderC1761250vpA != null) {
                try {
                    if (c1cck instanceof InterfaceC2230541CBt) {
                        InterfaceC2230541CBt interfaceC2230541CBt = (InterfaceC2230541CBt) c1cck;
                        C1CCF c1ccf = this.LIZJ;
                        if (c1ccf != null) {
                            c1cceLIZLLL = c1ccf.LIZLLL();
                        } else {
                            c1cceLIZLLL = null;
                        }
                        interfaceC2230541CBt.onBindSurface(surfaceTexture, surfaceHolderC1761250vpA, c1cceLIZLLL);
                    } else {
                        c1cck.onBindSurface(surfaceTexture, surfaceHolderC1761250vpA);
                    }
                    if (z) {
                        Integer[] numArr = this.LJIIJJI;
                        if (numArr != null) {
                            c1cck.onSurfaceSizeChanged(numArr[0].intValue(), numArr[1].intValue(), numArr[2].intValue(), numArr[3].intValue());
                        }
                        this.LJIIJJI = null;
                    }
                    Integer[] numArr2 = this.LJIIJ;
                    if (numArr2 != null) {
                        c1cck.onSurfaceSizeChanged(numArr2[0].intValue(), numArr2[1].intValue(), numArr2[2].intValue(), numArr2[3].intValue());
                    }
                    this.LJIIJ = null;
                    ViewGroup viewGroup = this.LIZLLL;
                    if (viewGroup != null) {
                        View view = this.LJII;
                        if (view == null) {
                            view = new View(viewGroup.getContext());
                        }
                        view.setBackgroundColor(0);
                        if (this.LJII == null) {
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS651S0100000_47(c1cck, 0));
                        }
                        viewGroup.addView(view);
                    }
                    C1CCH c1cch2 = this.LJIIL;
                    c1cch2.b = true;
                    BdpPool.cancelRunnable(c1cch2);
                    VideoReporter.Companion.reportSurfaceStep("notifyVideoComponent", "", "", null);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ttw.ttw14", "trbisur", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("surface is invalid, ");
                    sb.append(e.getMessage());
                    BdpLogger.e("TTWebPluginHolderMap", StringBuilderCache.release(sb));
                    VideoReporter.Companion companion = VideoReporter.Companion;
                    String stackTraceString = Log.getStackTraceString(e);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(e)");
                    companion.reportSurfaceError(6, stackTraceString, null);
                }
            }
        }

        public PluginHolder(String id, C1CCM errorReporter) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
            this.LIZ = id;
            this.LIZIZ = errorReporter;
            this.LJIIL = new C1CCH(new ALambdaS931S0100000_47(this, 46));
        }

        @Override // X.C1CCL
        public final void onError(int i, String str) {
            String str2;
            String str3;
            String str4;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error, ");
            C1CCF c1ccf = this.LIZJ;
            String str5 = null;
            if (c1ccf != null) {
                str2 = c1ccf.LIZLLL;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(", ");
            C1CCF c1ccf2 = this.LIZJ;
            if (c1ccf2 != null) {
                str5 = c1ccf2.LIZIZ;
            }
            sb.append(str5);
            sb.append(", ");
            sb.append(i);
            sb.append(", ");
            sb.append(str);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e("TTWebPluginHolderMap", objArr);
            if (i != 100 && i != 101 && i != 200 && i != 300 && i != 202 && i != 203) {
                C1CCM c1ccm = this.LIZIZ;
                C1CCF c1ccf3 = this.LIZJ;
                if (c1ccf3 == null || (str4 = c1ccf3.LIZLLL) == null) {
                    str4 = "";
                }
                if (str == null) {
                    str = "";
                }
                c1ccm.onError(str4, i, str);
                return;
            }
            if (!this.LJIIL.b) {
                return;
            }
            C1CCM c1ccm2 = this.LIZIZ;
            C1CCF c1ccf4 = this.LIZJ;
            if (c1ccf4 == null || (str3 = c1ccf4.LIZLLL) == null) {
                str3 = "";
            }
            if (str == null) {
                str = "";
            }
            c1ccm2.onError(str3, i, str);
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0028 A[PHI: r3
          0x0028: PHI (r3v3 boolean) = (r3v1 boolean), (r3v0 boolean) binds: [B:12:0x0038, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZLLL(X.C1CCK r5, android.view.View r6, boolean r7) {
            /*
                r4 = this;
                java.lang.String r0 = "surfaceCallback"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                r3 = 1
                java.lang.Object[] r2 = new java.lang.Object[r3]
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "bindSurfaceView, id:"
                r1.append(r0)
                java.lang.String r0 = r4.LIZ
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r0 = 0
                r2[r0] = r1
                java.lang.String r0 = "TTWebPluginHolderMap"
                com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
                if (r7 == 0) goto L37
                X.1CCK r0 = r4.LJIIIIZZ
                if (r0 == 0) goto L37
            L28:
                X.1CCK r0 = r4.LJIIIIZZ
                if (r0 == 0) goto L2f
                r0.onSurfaceDestroyed()
            L2f:
                r4.LJIIIIZZ = r5
                r4.LJII = r6
                r4.LJFF(r3)
                return
            L37:
                r3 = 0
                if (r7 == 0) goto L2f
                goto L28
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.ttwebview.TTWebPluginHolderMap.PluginHolder.LIZLLL(X.1CCK, android.view.View, boolean):void");
        }

        @Override // X.C1CCL
        public final void LIZJ(int i, int i2, int i3, int i4) {
            C1CCK c1cck;
            InterfaceC1796710wkM interfaceC1796710wkM = this.LJIIIZ;
            if (interfaceC1796710wkM != null) {
                interfaceC1796710wkM.onLayoutChanged(i, i2, i3, i4);
            }
            this.LJIIJJI = new Integer[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)};
            if (this.LJ != null && (c1cck = this.LJIIIIZZ) != null && this.LJFF != null) {
                c1cck.onSurfaceSizeChanged(i, i2, i3, i4);
                SurfaceHolderC1761250vpA surfaceHolderC1761250vpA = this.LJFF;
                if (surfaceHolderC1761250vpA != null) {
                    surfaceHolderC1761250vpA.LIZJ.set(i, i2, i3, i4);
                    Iterator<SurfaceHolder.Callback> it = surfaceHolderC1761250vpA.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().surfaceChanged(surfaceHolderC1761250vpA, surfaceHolderC1761250vpA.LIZLLL, i3, i4);
                    }
                    return;
                }
                return;
            }
            this.LJIIJ = new Integer[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)};
        }
    }

    public TTWebPluginHolderMap(C1CCJ errorReporter) {
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        this.LIZ = errorReporter;
        this.LIZIZ = new HashMap<>();
    }

    public final PluginHolder LIZ(String id) {
        PluginHolder pluginHolder;
        PluginHolder pluginHolder2;
        Intrinsics.checkNotNullParameter(id, "id");
        TTVideoPreCreateSurface tTVideoPreCreateSurface = TTVideoPreCreateSurface.INSTANCE;
        if (tTVideoPreCreateSurface.isEnable()) {
            if (tTVideoPreCreateSurface.isPluginId(id)) {
                C967560bB1 c967560bB1 = BdpTTWebNativeComponentPluginManager.LJIIJ;
                ConcurrentHashMap<String, String> concurrentHashMap = BdpTTWebNativeComponentPluginManager.LJIILL;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), id)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                String str = (String) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.keySet());
                if (str != null && (pluginHolder2 = this.LIZIZ.get(str)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getOrCreate, use embed-id, old = ");
                    sb.append(id);
                    sb.append(", embed-id = ");
                    sb.append(str);
                    BdpLogger.d("TTWebPluginHolderMap", StringBuilderCache.release(sb));
                    return pluginHolder2;
                }
            } else {
                C967560bB1 c967560bB12 = BdpTTWebNativeComponentPluginManager.LJIIJ;
                if (BdpTTWebNativeComponentPluginManager.LJIILL.containsKey(id) && (pluginHolder = this.LIZIZ.get(id)) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getOrCreate, use embed-id, ");
                    sb2.append(id);
                    BdpLogger.d("TTWebPluginHolderMap", StringBuilderCache.release(sb2));
                    return pluginHolder;
                }
            }
            C967560bB1 c967560bB13 = BdpTTWebNativeComponentPluginManager.LJIIJ;
            String str2 = BdpTTWebNativeComponentPluginManager.LJIILL.get(id);
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getOrCreate, use new id, old = ");
                sb3.append(id);
                sb3.append(", new = ");
                sb3.append(str2);
                BdpLogger.d("TTWebPluginHolderMap", StringBuilderCache.release(sb3));
                PluginHolder pluginHolder3 = this.LIZIZ.get(str2);
                if (pluginHolder3 == null) {
                    PluginHolder pluginHolder4 = new PluginHolder(str2, this.LIZ);
                    this.LIZIZ.put(str2, pluginHolder4);
                    return pluginHolder4;
                }
                return pluginHolder3;
            }
        }
        PluginHolder pluginHolder5 = this.LIZIZ.get(id);
        if (pluginHolder5 == null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getOrCreate, default, ");
            sb4.append(id);
            BdpLogger.d("TTWebPluginHolderMap", StringBuilderCache.release(sb4));
            PluginHolder pluginHolder6 = new PluginHolder(id, this.LIZ);
            this.LIZIZ.put(id, pluginHolder6);
            return pluginHolder6;
        }
        return pluginHolder5;
    }
}
