package com.bytedance.timon.protobuf;

import X.C1249540iVp;
import X.C1250370iXA;
import X.C1HXA;
import X.C1HXB;
import X.InterfaceC1249600iVv;
import com.bytedance.timon.log.model.TimonLog;
import com.bytedance.timon.protobuf.model.LogPackage;
import com.bytedance.timon.protobuf.model.TimonLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ProtobufFormatter implements InterfaceC1249600iVv {
    public static final ProtobufFormatter INSTANCE = new ProtobufFormatter();

    @Override // X.InterfaceC1249600iVv
    public String name() {
        return "protobuf";
    }

    @Override // X.InterfaceC1249600iVv
    public String format(C1249540iVp c1249540iVp) {
        C1250370iXA c1250370iXA = C1250370iXA.LJI;
        byte[] byteArray = mapTo(c1249540iVp).toByteArray();
        int iLIZIZ = c1250370iXA.LIZIZ(byteArray.length);
        byte[] bArrCopyOf = new byte[iLIZIZ];
        int iLIZ = c1250370iXA.LIZ(byteArray, 0, byteArray.length, bArrCopyOf);
        if (iLIZ != iLIZIZ) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, iLIZ);
        }
        return new String(bArrCopyOf, 0, 0, bArrCopyOf.length);
    }

    public final LogPackage mapTo(C1249540iVp c1249540iVp) {
        List<TimonLog> list = c1249540iVp.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (TimonLog timonLog : list) {
            C1HXB c1hxbNewBuilder = com.bytedance.timon.protobuf.model.TimonLog.newBuilder();
            c1hxbNewBuilder.setType(TimonLog.LogType.forNumber(timonLog.LIZJ.ordinal()));
            c1hxbNewBuilder.addAllTimestamps(timonLog.LIZJ());
            c1hxbNewBuilder.setApiId(timonLog.LJ);
            c1hxbNewBuilder.setIsDowngrade(timonLog.LJI);
            c1hxbNewBuilder.putAllParams(timonLog.LJII);
            c1hxbNewBuilder.setCount(timonLog.LJIIIIZZ);
            c1hxbNewBuilder.setAction(TimonLog.Action.forNumber(timonLog.LJIIIZ.ordinal()));
            c1hxbNewBuilder.setAppMode(timonLog.LJIIJJI);
            c1hxbNewBuilder.setHashToken(timonLog.LJIIL);
            String str = timonLog.LJIIJ;
            if (str != null) {
                c1hxbNewBuilder.setTopPage(str);
            }
            String str2 = timonLog.LJFF;
            if (str2 != null) {
                c1hxbNewBuilder.setBpeaToken(str2);
            }
            arrayList.add(c1hxbNewBuilder.build());
        }
        List<Integer> list2 = c1249540iVp.LIZJ;
        C1HXA c1hxaNewBuilder = LogPackage.newBuilder();
        c1hxaNewBuilder.addAllLogs(arrayList);
        c1hxaNewBuilder.addAllStackTree(list2);
        LogPackage logPackageBuild = c1hxaNewBuilder.build();
        Intrinsics.checkExpressionValueIsNotNull(logPackageBuild, "com.bytedance.timon.prot…ckTree(stackTree).build()");
        return logPackageBuild;
    }
}
