package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534610KrA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CKTemplateServerFormatInfoHandler {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List<? extends com.bytedance.creationkit.jni.NPCustomSlotInfo> r20, kotlin.coroutines.Continuation<? super java.util.List<? extends com.bytedance.creationkit.jni.NPCustomInfoResource>> r21) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateServerFormatInfoHandler.LIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZIZ(final boolean z, final long j, final Integer num, final String str, final List list) {
        CreativeMonitorExperiment.LJII("info_sticker_server_format", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateServerFormatInfoHandler$mobFormatInput$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                if (z) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("status", str2);
                creativeMobEvent.appendParam("duration", System.currentTimeMillis() - j);
                creativeMobEvent.appendParam("error_code", num);
                creativeMobEvent.appendParam("error_msg", str);
                creativeMobEvent.appendParam("count", list.size());
                List<C534610KrA> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C534610KrA) it.next()).LIZ());
                }
                creativeMobEvent.appendParam("type", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                return Unit.INSTANCE;
            }
        });
    }
}
