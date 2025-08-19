package com.bytedance.kmp.live.ug.livetab.util;

import X.C0EX3;
import X.C0FBA;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C387530F1g;
import X.C387590F1m;
import X.C388380F4n;
import X.C388950F6s;
import X.InterfaceC370990EZq;
import X.InterfaceC387190Ezy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ComposeGraphicsUtilsKt {
    public static final InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(interfaceC387190Ezy, "<this>");
        return C387590F1m.LIZIZ(C388950F6s.LIZIZ(interfaceC387190Ezy, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1, 65535), new Function1<InterfaceC370990EZq, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.util.ComposeGraphicsUtilsKt$fadingStartAndEndEdges$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC370990EZq interfaceC370990EZq) {
                int i3;
                InterfaceC370990EZq drawWithContent = interfaceC370990EZq;
                Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
                drawWithContent.LJJJJIZL();
                if (i > 0) {
                    i3 = 2;
                    C388380F4n.LJ(drawWithContent, C387530F1g.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C0FBA[]{new C0FBA(C0FBA.LJI), new C0FBA(C0FBA.LIZIZ(C0FBA.LIZIZ, 1.0f))}), 0.0f, drawWithContent.LJJLIIIJJIZ(i), 8), 0L, C386410Eyi.LIZ(drawWithContent.LJJLIIIJJIZ(i), C387000Ezf.LIZIZ(drawWithContent.LIZIZ())), 0.0f, null, 6, 58);
                } else {
                    i3 = 2;
                }
                if (i2 > 0) {
                    C0FBA[] c0fbaArr = new C0FBA[i3];
                    c0fbaArr[0] = new C0FBA(C0FBA.LIZIZ(C0FBA.LIZIZ, 1.0f));
                    c0fbaArr[1] = new C0FBA(C0FBA.LJI);
                    C388380F4n.LJ(drawWithContent, C387530F1g.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) c0fbaArr), C387000Ezf.LIZLLL(drawWithContent.LIZIZ()) - drawWithContent.LJJLIIIJJIZ(i2), C387000Ezf.LIZLLL(drawWithContent.LIZIZ()), 8), C0EX3.LIZ(C387000Ezf.LIZLLL(drawWithContent.LIZIZ()) - drawWithContent.LJJLIIIJJIZ(i2), 0.0f), C386410Eyi.LIZ(drawWithContent.LJJLIIIJJIZ(i2), C387000Ezf.LIZIZ(drawWithContent.LIZIZ())), 0.0f, null, 6, 56);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
