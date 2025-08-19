package com.bytedance.locallife.poi.dito.mob;

import X.C1014760cP9;
import X.InterfaceC1903050zVs;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class DitoPoiApiMonitorHandler implements InterfaceC1903050zVs {
    public int LIZ;
    public DitoPageInfo LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC1903050zVs
    public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.HashMap] */
    @Override // X.InterfaceC1903050zVs
    public final void LIZ(final C1014760cP9 poiDurationMonitor, Request request, final SsResponse<Object> ssResponse) {
        Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
        final HashMap map = new HashMap();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = new HashMap();
        DitoPoiApi.LJI = new Function6<DitoPoiApi.DitoResponse, Boolean, Integer, Long, Long, String, Unit>() { // from class: com.bytedance.locallife.poi.dito.mob.DitoPoiApiMonitorHandler$handleExtraBeforeReport$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(6);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0048  */
            /* JADX WARN: Type inference failed for: r12v0, types: [T, com.bytedance.locallife.poi.dito.mob.PoiNetworkDetailTime] */
            @Override // kotlin.jvm.functions.Function6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.locallife.poi.dito.container.api.DitoPoiApi.DitoResponse r21, java.lang.Boolean r22, java.lang.Integer r23, java.lang.Long r24, java.lang.Long r25, java.lang.String r26) {
                /*
                    Method dump skipped, instructions count: 574
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.dito.mob.DitoPoiApiMonitorHandler$handleExtraBeforeReport$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
    }
}
