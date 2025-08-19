package kotlin.jvm.internal;

import X.C1020003s3;
import X.C21287218Cd;
import X.C2213691Bdk;
import X.C2213701Bdl;
import X.InterfaceC2213791Bdu;
import android.os.SystemClock;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.plugin.dy.source.ISourceController;
import com.ss.cast.source.MirrorController;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public class ALambdaS13S1500000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1500000_47 aLambdaS13S1500000_47, Object obj) {
        T tDetectIps;
        MirrorController mirrorController;
        MirrorController mirrorController2;
        C2213701Bdl c2213701Bdl = (C2213701Bdl) aLambdaS13S1500000_47.l5;
        c2213701Bdl.LJIIJ++;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1500000_47.l1;
        ISourceController iSourceController = c2213701Bdl.LIZIZ;
        if (iSourceController != null && (mirrorController2 = iSourceController.getMirrorController()) != null) {
            tDetectIps = mirrorController2.detectIps((List) ((Ref.ObjectRef) aLambdaS13S1500000_47.l2).element, ((ServiceInfo) aLambdaS13S1500000_47.l4).portMirror);
        } else {
            tDetectIps = 0;
        }
        objectRef.element = tDetectIps;
        ((C2213701Bdl) aLambdaS13S1500000_47.l5).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectIp:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS13S1500000_47.l1).element);
        ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb));
        if (C1020003s3.LIZIZ((String) ((Ref.ObjectRef) aLambdaS13S1500000_47.l1).element)) {
            C2213701Bdl c2213701Bdl2 = (C2213701Bdl) aLambdaS13S1500000_47.l5;
            c2213701Bdl2.LJI = false;
            InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213701Bdl2.LIZIZ();
            if (interfaceC2213791BduLIZIZ != null) {
                interfaceC2213791BduLIZIZ.LJ("error_different_network_browse");
            }
            if (((C2213701Bdl) aLambdaS13S1500000_47.l5).LJIIJ == 1) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((C2213701Bdl) aLambdaS13S1500000_47.l5).getClass();
                String strValueOf = String.valueOf(jElapsedRealtime - 0);
                ((C2213701Bdl) aLambdaS13S1500000_47.l5).getClass();
                C2213701Bdl.LIZLLL("browse", "browse_ondisconnect", "passive_disconnect_different_wifi_optimize", strValueOf);
            }
            ((C2213701Bdl) aLambdaS13S1500000_47.l5).LJIILL = "";
        } else {
            ((ServiceInfo) aLambdaS13S1500000_47.l4).ip = (String) ((Ref.ObjectRef) aLambdaS13S1500000_47.l1).element;
            C2213701Bdl c2213701Bdl3 = (C2213701Bdl) aLambdaS13S1500000_47.l5;
            c2213701Bdl3.LJIILL = aLambdaS13S1500000_47.s0;
            c2213701Bdl3.LJI = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ipList:");
            sb2.append(((Ref.ObjectRef) aLambdaS13S1500000_47.l2).element);
            sb2.append(", serverInfo.ip:");
            sb2.append(((ServiceInfo) aLambdaS13S1500000_47.l4).ip);
            sb2.append(", serverInfo.portMirror:");
            sb2.append(((ServiceInfo) aLambdaS13S1500000_47.l4).portMirror);
            ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb2));
            ((MirrorInfo) aLambdaS13S1500000_47.l3).setServiceInfo((ServiceInfo) aLambdaS13S1500000_47.l4);
            ISourceController iSourceController2 = ((C2213701Bdl) aLambdaS13S1500000_47.l5).LIZIZ;
            if (iSourceController2 != null && (mirrorController = iSourceController2.getMirrorController()) != null) {
                mirrorController.setMirrorInfo((MirrorInfo) aLambdaS13S1500000_47.l3);
            }
            ((C2213701Bdl) aLambdaS13S1500000_47.l5).getClass();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startWirelessBrowse mirrorInfo:");
            sb3.append((MirrorInfo) aLambdaS13S1500000_47.l3);
            ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb3));
            ((C2213701Bdl) aLambdaS13S1500000_47.l5).LJIIL = true;
            ALogger.i("BroadcastBrowseCast", "browse_readyToCast");
            C2213701Bdl c2213701Bdl4 = (C2213701Bdl) aLambdaS13S1500000_47.l5;
            c2213701Bdl4.getClass();
            if (C21287218Cd.LIZ.getValue().booleanValue()) {
                InterfaceC2213791Bdu interfaceC2213791BduLIZIZ2 = c2213701Bdl4.LIZIZ();
                if (interfaceC2213791BduLIZIZ2 != null) {
                    interfaceC2213791BduLIZIZ2.LIZJ(10013);
                }
            } else {
                InterfaceC2213791Bdu interfaceC2213791BduLIZIZ3 = c2213701Bdl4.LIZIZ();
                if (interfaceC2213791BduLIZIZ3 != null && !interfaceC2213791BduLIZIZ3.LJII()) {
                    InterfaceC2213791Bdu interfaceC2213791BduLIZIZ4 = c2213701Bdl4.LIZIZ();
                    if (interfaceC2213791BduLIZIZ4 != null) {
                        interfaceC2213791BduLIZIZ4.LIZIZ();
                    }
                } else {
                    InterfaceC2213791Bdu interfaceC2213791BduLIZIZ5 = c2213701Bdl4.LIZIZ();
                    if (interfaceC2213791BduLIZIZ5 != null) {
                        interfaceC2213791BduLIZIZ5.LIZ(10013, "com.bytedance.android.livesdk.bytecast.WireCastService");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1500000_47 aLambdaS13S1500000_47, Object obj) {
        T tDetectIps;
        MirrorController mirrorController;
        MirrorController mirrorController2;
        C2213691Bdk c2213691Bdk = (C2213691Bdk) aLambdaS13S1500000_47.l5;
        c2213691Bdk.LJIJJ++;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1500000_47.l1;
        ISourceController iSourceController = c2213691Bdk.LIZIZ;
        if (iSourceController != null && (mirrorController2 = iSourceController.getMirrorController()) != null) {
            tDetectIps = mirrorController2.detectIps((List) ((Ref.ObjectRef) aLambdaS13S1500000_47.l2).element, ((ServiceInfo) aLambdaS13S1500000_47.l4).portMirror);
        } else {
            tDetectIps = 0;
        }
        objectRef.element = tDetectIps;
        ((C2213691Bdk) aLambdaS13S1500000_47.l5).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectIp:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS13S1500000_47.l1).element);
        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb));
        if (C1020003s3.LIZIZ((String) ((Ref.ObjectRef) aLambdaS13S1500000_47.l1).element)) {
            C2213691Bdk c2213691Bdk2 = (C2213691Bdk) aLambdaS13S1500000_47.l5;
            c2213691Bdk2.LJIIL = false;
            InterfaceC2213791Bdu interfaceC2213791BduLIZJ = c2213691Bdk2.LIZJ();
            if (interfaceC2213791BduLIZJ != null) {
                interfaceC2213791BduLIZJ.LJ("error_different_network_browse");
            }
            if (((C2213691Bdk) aLambdaS13S1500000_47.l5).LJIJJ == 1) {
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - ((C2213691Bdk) aLambdaS13S1500000_47.l5).LJIILL);
                ((C2213691Bdk) aLambdaS13S1500000_47.l5).getClass();
                C2213691Bdk.LJII("browse", "browse_ondisconnect", "passive_disconnect_different_wifi_optimize", strValueOf);
            }
            ((C2213691Bdk) aLambdaS13S1500000_47.l5).LJJIFFI = "";
        } else {
            ((ServiceInfo) aLambdaS13S1500000_47.l4).ip = (String) ((Ref.ObjectRef) aLambdaS13S1500000_47.l1).element;
            C2213691Bdk c2213691Bdk3 = (C2213691Bdk) aLambdaS13S1500000_47.l5;
            c2213691Bdk3.LJJIFFI = aLambdaS13S1500000_47.s0;
            c2213691Bdk3.LJIIL = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ipList:");
            sb2.append(((Ref.ObjectRef) aLambdaS13S1500000_47.l2).element);
            sb2.append(", serverInfo.ip:");
            sb2.append(((ServiceInfo) aLambdaS13S1500000_47.l4).ip);
            sb2.append(", serverInfo.portMirror:");
            sb2.append(((ServiceInfo) aLambdaS13S1500000_47.l4).portMirror);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb2));
            ((MirrorInfo) aLambdaS13S1500000_47.l3).setServiceInfo((ServiceInfo) aLambdaS13S1500000_47.l4);
            ISourceController iSourceController2 = ((C2213691Bdk) aLambdaS13S1500000_47.l5).LIZIZ;
            if (iSourceController2 != null && (mirrorController = iSourceController2.getMirrorController()) != null) {
                mirrorController.setMirrorInfo((MirrorInfo) aLambdaS13S1500000_47.l3);
            }
            ((C2213691Bdk) aLambdaS13S1500000_47.l5).getClass();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startWirelessBrowse mirrorInfo:");
            sb3.append((MirrorInfo) aLambdaS13S1500000_47.l3);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
            ((C2213691Bdk) aLambdaS13S1500000_47.l5).LJIL = true;
            ALogger.i("BroadcastWirelessCast", "browse_readyToCast");
            C2213691Bdk c2213691Bdk4 = (C2213691Bdk) aLambdaS13S1500000_47.l5;
            c2213691Bdk4.getClass();
            c2213691Bdk4.LJFF(10013);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S1500000_47(C2213691Bdk c2213691Bdk, C2213691Bdk c2213691Bdk2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<ArrayList<String>> objectRef2, ServiceInfo serviceInfo, String str, MirrorInfo mirrorInfo) {
        super(1);
        this.$t = mirrorInfo;
        this.l5 = c2213691Bdk;
        this.l1 = c2213691Bdk2;
        this.l2 = objectRef;
        this.l4 = objectRef2;
        this.s0 = serviceInfo;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S1500000_47(C2213701Bdl c2213701Bdl, C2213701Bdl c2213701Bdl2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<ArrayList<String>> objectRef2, ServiceInfo serviceInfo, String str, MirrorInfo mirrorInfo) {
        super(1);
        this.$t = mirrorInfo;
        this.l5 = c2213701Bdl;
        this.l1 = c2213701Bdl2;
        this.l2 = objectRef;
        this.l4 = objectRef2;
        this.s0 = serviceInfo;
        this.l3 = str;
    }
}
