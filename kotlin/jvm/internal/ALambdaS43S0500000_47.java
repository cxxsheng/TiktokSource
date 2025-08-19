package kotlin.jvm.internal;

import X.C1020003s3;
import X.C21287218Cd;
import X.C2213691Bdk;
import X.C2213711Bdm;
import X.InterfaceC2213791Bdu;
import android.os.SystemClock;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.plugin.dy.source.ISourceController;
import com.ss.cast.source.MirrorController;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public class ALambdaS43S0500000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0500000_47 aLambdaS43S0500000_47, Object obj) {
        T tDetectIps;
        MirrorController mirrorController;
        MirrorController mirrorController2;
        C2213711Bdm c2213711Bdm = (C2213711Bdm) aLambdaS43S0500000_47.l4;
        c2213711Bdm.LJIIJ++;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS43S0500000_47.l0;
        ISourceController iSourceController = c2213711Bdm.LIZIZ;
        if (iSourceController != null && (mirrorController2 = iSourceController.getMirrorController()) != null) {
            tDetectIps = mirrorController2.detectIps((List) ((Ref.ObjectRef) aLambdaS43S0500000_47.l1).element, ((ServiceInfo) aLambdaS43S0500000_47.l3).portMirror);
        } else {
            tDetectIps = 0;
        }
        objectRef.element = tDetectIps;
        ((C2213711Bdm) aLambdaS43S0500000_47.l4).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectIp:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS43S0500000_47.l0).element);
        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb));
        if (C1020003s3.LIZIZ((String) ((Ref.ObjectRef) aLambdaS43S0500000_47.l0).element)) {
            C2213711Bdm c2213711Bdm2 = (C2213711Bdm) aLambdaS43S0500000_47.l4;
            c2213711Bdm2.LJII = false;
            InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213711Bdm2.LIZIZ();
            if (interfaceC2213791BduLIZIZ != null) {
                interfaceC2213791BduLIZIZ.LJ("error_different_network");
            }
            if (((C2213711Bdm) aLambdaS43S0500000_47.l4).LJIIJ == 1) {
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - ((C2213711Bdm) aLambdaS43S0500000_47.l4).LJIIIZ);
                ((C2213711Bdm) aLambdaS43S0500000_47.l4).getClass();
                C2213711Bdm.LIZLLL("wireless", "wireless_ondisconnect", "passive_disconnect_different_wifi_optimize", strValueOf);
            }
        } else {
            ((ServiceInfo) aLambdaS43S0500000_47.l3).ip = (String) ((Ref.ObjectRef) aLambdaS43S0500000_47.l0).element;
            ((C2213711Bdm) aLambdaS43S0500000_47.l4).LJII = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ipList:");
            sb2.append(((Ref.ObjectRef) aLambdaS43S0500000_47.l1).element);
            sb2.append(", serverInfo.ip:");
            sb2.append(((ServiceInfo) aLambdaS43S0500000_47.l3).ip);
            sb2.append(", serverInfo.portMirror:");
            sb2.append(((ServiceInfo) aLambdaS43S0500000_47.l3).portMirror);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb2));
            ((MirrorInfo) aLambdaS43S0500000_47.l2).setServiceInfo((ServiceInfo) aLambdaS43S0500000_47.l3);
            ISourceController iSourceController2 = ((C2213711Bdm) aLambdaS43S0500000_47.l4).LIZIZ;
            if (iSourceController2 != null && (mirrorController = iSourceController2.getMirrorController()) != null) {
                mirrorController.setMirrorInfo((MirrorInfo) aLambdaS43S0500000_47.l2);
            }
            ((C2213711Bdm) aLambdaS43S0500000_47.l4).getClass();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startWirelessMirror mirrorInfo:");
            sb3.append((MirrorInfo) aLambdaS43S0500000_47.l2);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
            ((C2213711Bdm) aLambdaS43S0500000_47.l4).LJFF = true;
            ALogger.i("BroadcastWirelessCast", "readyToCast");
            C2213711Bdm c2213711Bdm3 = (C2213711Bdm) aLambdaS43S0500000_47.l4;
            c2213711Bdm3.getClass();
            if (C21287218Cd.LIZ.getValue().booleanValue()) {
                InterfaceC2213791Bdu interfaceC2213791BduLIZIZ2 = c2213711Bdm3.LIZIZ();
                if (interfaceC2213791BduLIZIZ2 != null) {
                    interfaceC2213791BduLIZIZ2.LIZJ(10012);
                }
            } else {
                InterfaceC2213791Bdu interfaceC2213791BduLIZIZ3 = c2213711Bdm3.LIZIZ();
                if (interfaceC2213791BduLIZIZ3 != null && !interfaceC2213791BduLIZIZ3.LJII()) {
                    InterfaceC2213791Bdu interfaceC2213791BduLIZIZ4 = c2213711Bdm3.LIZIZ();
                    if (interfaceC2213791BduLIZIZ4 != null) {
                        interfaceC2213791BduLIZIZ4.LIZIZ();
                    }
                } else {
                    InterfaceC2213791Bdu interfaceC2213791BduLIZIZ5 = c2213711Bdm3.LIZIZ();
                    if (interfaceC2213791BduLIZIZ5 != null) {
                        interfaceC2213791BduLIZIZ5.LIZ(10012, "com.bytedance.android.livesdk.bytecast.WireCastService");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0500000_47 aLambdaS43S0500000_47, Object obj) {
        T tDetectIps;
        MirrorController mirrorController;
        MirrorController mirrorController2;
        C2213691Bdk c2213691Bdk = (C2213691Bdk) aLambdaS43S0500000_47.l4;
        c2213691Bdk.LJIJI++;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS43S0500000_47.l0;
        ISourceController iSourceController = c2213691Bdk.LIZIZ;
        if (iSourceController != null && (mirrorController2 = iSourceController.getMirrorController()) != null) {
            tDetectIps = mirrorController2.detectIps((List) ((Ref.ObjectRef) aLambdaS43S0500000_47.l1).element, ((ServiceInfo) aLambdaS43S0500000_47.l3).portMirror);
        } else {
            tDetectIps = 0;
        }
        objectRef.element = tDetectIps;
        ((C2213691Bdk) aLambdaS43S0500000_47.l4).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectIp:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS43S0500000_47.l0).element);
        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb));
        if (C1020003s3.LIZIZ((String) ((Ref.ObjectRef) aLambdaS43S0500000_47.l0).element)) {
            C2213691Bdk c2213691Bdk2 = (C2213691Bdk) aLambdaS43S0500000_47.l4;
            c2213691Bdk2.LJIIJJI = false;
            InterfaceC2213791Bdu interfaceC2213791BduLIZJ = c2213691Bdk2.LIZJ();
            if (interfaceC2213791BduLIZJ != null) {
                interfaceC2213791BduLIZJ.LJ("error_different_network");
            }
            if (((C2213691Bdk) aLambdaS43S0500000_47.l4).LJIJI == 1) {
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - ((C2213691Bdk) aLambdaS43S0500000_47.l4).LJIILL);
                ((C2213691Bdk) aLambdaS43S0500000_47.l4).getClass();
                C2213691Bdk.LJII("wireless", "wireless_ondisconnect", "passive_disconnect_different_wifi_optimize", strValueOf);
            }
        } else {
            ((ServiceInfo) aLambdaS43S0500000_47.l3).ip = (String) ((Ref.ObjectRef) aLambdaS43S0500000_47.l0).element;
            ((C2213691Bdk) aLambdaS43S0500000_47.l4).LJIIJJI = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ipList:");
            sb2.append(((Ref.ObjectRef) aLambdaS43S0500000_47.l1).element);
            sb2.append(", serverInfo.ip:");
            sb2.append(((ServiceInfo) aLambdaS43S0500000_47.l3).ip);
            sb2.append(", serverInfo.portMirror:");
            sb2.append(((ServiceInfo) aLambdaS43S0500000_47.l3).portMirror);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb2));
            ((MirrorInfo) aLambdaS43S0500000_47.l2).setServiceInfo((ServiceInfo) aLambdaS43S0500000_47.l3);
            ISourceController iSourceController2 = ((C2213691Bdk) aLambdaS43S0500000_47.l4).LIZIZ;
            if (iSourceController2 != null && (mirrorController = iSourceController2.getMirrorController()) != null) {
                mirrorController.setMirrorInfo((MirrorInfo) aLambdaS43S0500000_47.l2);
            }
            ((C2213691Bdk) aLambdaS43S0500000_47.l4).getClass();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startWirelessMirror mirrorInfo:");
            sb3.append((MirrorInfo) aLambdaS43S0500000_47.l2);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
            ((C2213691Bdk) aLambdaS43S0500000_47.l4).LJIIIZ = true;
            ALogger.i("BroadcastWirelessCast", "readyToCast");
            C2213691Bdk c2213691Bdk3 = (C2213691Bdk) aLambdaS43S0500000_47.l4;
            c2213691Bdk3.getClass();
            c2213691Bdk3.LJFF(10012);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0500000_47(C2213691Bdk c2213691Bdk, C2213691Bdk c2213691Bdk2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<LinkedList<String>> objectRef2, ServiceInfo serviceInfo, MirrorInfo mirrorInfo) {
        super(1);
        this.$t = mirrorInfo;
        this.l4 = c2213691Bdk;
        this.l0 = c2213691Bdk2;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.l2 = serviceInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0500000_47(C2213711Bdm c2213711Bdm, C2213711Bdm c2213711Bdm2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<LinkedList<String>> objectRef2, ServiceInfo serviceInfo, MirrorInfo mirrorInfo) {
        super(1);
        this.$t = mirrorInfo;
        this.l4 = c2213711Bdm;
        this.l0 = c2213711Bdm2;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.l2 = serviceInfo;
    }
}
