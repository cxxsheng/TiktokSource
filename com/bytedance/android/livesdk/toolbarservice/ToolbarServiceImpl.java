package com.bytedance.android.livesdk.toolbarservice;

import X.AbstractC1621970sCW;
import X.AbstractC1622330sD6;
import X.C04YF;
import X.C1621880sCN;
import X.C1621960sCV;
import X.C1621980sCX;
import X.C1622070sCg;
import X.C1622120sCl;
import X.C1622190sCs;
import X.C1622230sCw;
import X.C1622240sCx;
import X.C1622250sCy;
import X.C1627510sLS;
import X.InterfaceC1577440r2h;
import X.InterfaceC1616940s4P;
import X.InterfaceC1617180s4n;
import X.InterfaceC1621890sCO;
import X.InterfaceC1621920sCR;
import X.InterfaceC1621930sCS;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622060sCf;
import X.InterfaceC1623120sEN;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.container.AbsTbContainer;
import com.bytedance.android.livesdk.arch.container.TbCompContentHelper;
import com.bytedance.android.livesdk.arch.context.TbContext;
import com.bytedance.android.livesdk.arch.data.TbDataProcessService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.BottomToolbarViewModel;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ToolbarServiceImpl implements IToolbarService {
    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public InterfaceC1621890sCO tbMonitor() {
        return C1622250sCy.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public InterfaceC1577440r2h toolbarUtil() {
        return new InterfaceC1577440r2h() { // from class: X.0sE6
            /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
            @Override // X.InterfaceC1577440r2h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int LIZ(com.bytedance.ies.sdk.widgets.DataCenter r4, boolean r5) {
                /*
                    r3 = this;
                    X.0rPs r0 = X.C1622960sE7.LIZIZ(r4)
                    if (r0 == 0) goto L17
                    X.04Zt r0 = r0.getRoom()
                    if (r0 == 0) goto L17
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                    if (r0 == 0) goto L17
                    r0.getToolbarData()
                L17:
                    r2 = 4
                    if (r5 == 0) goto L61
                    X.0rPs r0 = X.C1622960sE7.LIZIZ(r4)
                    if (r0 == 0) goto L5f
                    X.04Zt r0 = r0.getRoom()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                    if (r0 == 0) goto L5f
                    com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r0 = r0.getToolbarData()
                    if (r0 == 0) goto L5f
                    java.lang.Integer r0 = r0.getMaxCount()
                    if (r0 == 0) goto L5f
                    int r1 = r0.intValue()
                L3e:
                    if (r1 != 0) goto L59
                    X.0sE8 r0 = X.C1622970sE8.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L59
                    java.lang.String r1 = "ToolbarUtil"
                    java.lang.String r0 = "max slot size is 0."
                    com.bytedance.android.live.core.log.ALogger.i(r1, r0)
                    if (r5 != 0) goto L58
                    r2 = 5
                L58:
                    r1 = r2
                L59:
                    r0 = 0
                    int r0 = java.lang.Math.max(r1, r0)
                    return r0
                L5f:
                    r1 = 4
                    goto L59
                L61:
                    X.0rPs r0 = X.C1622960sE7.LIZIZ(r4)
                    if (r0 == 0) goto L80
                    X.04Zt r0 = r0.getRoom()
                    if (r0 == 0) goto L80
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                    if (r0 == 0) goto L80
                    com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r0 = r0.getToolbarData()
                    if (r0 == 0) goto L80
                    int r1 = r0.getMaxCountLandscape()
                    goto L3e
                L80:
                    r1 = 5
                    goto L59
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1622950sE6.LIZ(com.bytedance.ies.sdk.widgets.DataCenter, boolean):int");
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
            @Override // X.InterfaceC1577440r2h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter r10, boolean r11) {
                /*
                    r9 = this;
                    r2 = 2147483647(0x7fffffff, float:NaN)
                    if (r10 != 0) goto L6
                    return r2
                L6:
                    java.lang.String r0 = "data_room"
                    r4 = 0
                    java.lang.Object r1 = r10.get(r0, r4)
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r1
                    if (r1 != 0) goto L12
                    return r2
                L12:
                    com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r0 = r1.getToolbarData()
                    if (r0 == 0) goto L20
                    com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r0 = r1.getToolbarData()
                    java.util.List r4 = r0.getToolbarDataList()
                L20:
                    java.lang.String r5 = "ToolbarUtil"
                    if (r4 != 0) goto L2a
                    java.lang.String r0 = "getLoadIconCount toolbarComponentDataList is null"
                    com.bytedance.android.live.core.log.ALogger.e(r5, r0)
                    return r2
                L2a:
                    int r3 = r4.size()
                    r2 = 0
                    r8 = 0
                L30:
                    if (r2 >= r3) goto Lb1
                    java.lang.Object r7 = r4.get(r2)
                    com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r7 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r7
                    if (r7 == 0) goto L7d
                    java.lang.String r6 = ", id: "
                    r1 = 3
                    if (r11 == 0) goto L80
                    int r0 = r7.getShowType()
                    if (r0 == r1) goto L5a
                    int r1 = r7.getShowType()
                    r0 = 1
                    if (r1 == r0) goto L5a
                    int r1 = r7.getId()
                    boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJIIL()
                    if (r0 == 0) goto L7d
                    r0 = 38
                    if (r1 != r0) goto L7d
                L5a:
                    int r8 = r8 + 1
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getLoadIconCount isPortrait, showType: "
                    r1.append(r0)
                    int r0 = r7.getShowType()
                    r1.append(r0)
                    r1.append(r6)
                    int r0 = r7.getId()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.bytedance.android.live.core.log.ALogger.i(r5, r0)
                L7d:
                    int r2 = r2 + 1
                    goto L30
                L80:
                    int r0 = r7.getShowType()
                    if (r0 == r1) goto L8d
                    int r1 = r7.getShowType()
                    r0 = 2
                    if (r1 != r0) goto L7d
                L8d:
                    int r8 = r8 + 1
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getLoadIconCount isLandscape, showType: "
                    r1.append(r0)
                    int r0 = r7.getShowType()
                    r1.append(r0)
                    r1.append(r6)
                    int r0 = r7.getId()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.bytedance.android.live.core.log.ALogger.i(r5, r0)
                    goto L7d
                Lb1:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1622950sE6.LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter, boolean):int");
            }
        };
    }

    public ToolbarServiceImpl() {
        ServiceManager.registerService(IToolbarService.class, this);
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public InterfaceC1617180s4n getTbPreloadInPlayFragmentManager(DataCenter dataCenter) {
        ViewModel value;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epZm1;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ != null && (interfaceC1702406epZm1 = middlewareRoomContextLIZ.zm1()) != null) {
            value = interfaceC1702406epZm1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1617180s4n)) {
            return null;
        }
        return (InterfaceC1617180s4n) value;
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public InterfaceC1616940s4P createDataProcessService(MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter) {
        return new TbDataProcessService(middlewareRoomContext, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public InterfaceC1623120sEN createBottomToolbarViewModelImpl(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new BottomToolbarViewModel(dataCenter);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC1622060sCf getTbContext(com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r6, com.bytedance.ies.sdk.widgets.DataCenter r7) {
        /*
            r5 = this;
            r3 = 95
            java.lang.String r2 = "TbContext"
            r4 = 0
            if (r6 == 0) goto L72
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r3)
            int r0 = r6.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0sLS r0 = X.C183P.LJFF(r0)
            if (r0 != 0) goto L2c
            X.06ep r0 = r6.Wm1()
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.ViewModel r0 = (androidx.lifecycle.ViewModel) r0
        L2c:
            boolean r1 = r0 instanceof com.bytedance.android.livesdk.arch.context.TbContext
            if (r1 == 0) goto L34
            com.bytedance.android.livesdk.arch.context.TbContext r0 = (com.bytedance.android.livesdk.arch.context.TbContext) r0
            if (r0 != 0) goto L74
        L34:
            if (r7 == 0) goto L70
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r3)
            int r0 = r7.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0sLS r1 = X.C183P.LJFF(r0)
            if (r1 != 0) goto L68
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r7, r1, r0)
            if (r0 == 0) goto L70
            X.06ep r0 = r0.Wm1()
            if (r0 == 0) goto L70
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.ViewModel r1 = (androidx.lifecycle.ViewModel) r1
        L68:
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.arch.context.TbContext
            if (r0 == 0) goto L6f
            r4 = r1
            com.bytedance.android.livesdk.arch.context.TbContext r4 = (com.bytedance.android.livesdk.arch.context.TbContext) r4
        L6f:
            return r4
        L70:
            r1 = r4
            goto L68
        L72:
            r0 = r4
            goto L2c
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.toolbarservice.ToolbarServiceImpl.getTbContext(com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext, com.bytedance.ies.sdk.widgets.DataCenter):X.0sCf");
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public C1627510sLS initTbContext(Context context, MiddlewareRoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new TbContext(context, roomContext, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public InterfaceC1621950sCU<AbstractC1622330sD6> createTbContainer(AbstractC1621970sCW type, InterfaceC1622060sCf tbContext, final InterfaceC1621920sCR interfaceC1621920sCR, final ViewGroup container) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tbContext, "tbContext");
        Intrinsics.checkNotNullParameter(container, "container");
        if (Intrinsics.areEqual(type, C1621980sCX.LIZJ)) {
            return new AbsTbContainer(interfaceC1621920sCR) { // from class: X.0sCn
                public final C1621980sCX LJI = C1621980sCX.LIZJ;

                @Override // X.InterfaceC1621950sCU
                public final AbstractC1621970sCW getType() {
                    return this.LJI;
                }

                @Override // com.bytedance.android.livesdk.arch.container.AbsTbContainer
                public final InterfaceC1622170sCq LJI() {
                    return new InterfaceC1622170sCq() { // from class: X.0sCo
                        @Override // X.InterfaceC1622170sCq
                        public final void LIZ(C1622160sCp c1622160sCp) {
                        }

                        @Override // X.InterfaceC1622170sCq
                        public final void onDestroy() {
                        }

                        @Override // X.InterfaceC1622170sCq
                        public final void LIZIZ(AbstractC1622330sD6 comp, ViewGroup viewGroup) {
                            Intrinsics.checkNotNullParameter(comp, "comp");
                            ALogger.i("LiveTbMorePanelContainer", "loadComp");
                        }
                    };
                }
            };
        }
        if (Intrinsics.areEqual(type, C1621960sCV.LIZJ)) {
            return new AbsTbContainer(interfaceC1621920sCR, container) { // from class: X.0sCm
                public final C1621960sCV LJI = C1621960sCV.LIZJ;

                @Override // X.InterfaceC1621950sCU
                public final AbstractC1621970sCW getType() {
                    return this.LJI;
                }

                @Override // com.bytedance.android.livesdk.arch.container.AbsTbContainer
                public final InterfaceC1622170sCq LJI() {
                    InterfaceC1621920sCR interfaceC1621920sCR2 = this.LIZ;
                    C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
                    MiddlewareRoomContext middlewareRoomContext = this.LIZLLL;
                    DataCenter dataCenter = this.LIZJ;
                    c1817706xQ.getClass();
                    return new TbCompContentHelper(interfaceC1621920sCR2, C1817706xQ.LIZ(middlewareRoomContext, dataCenter), this.LIZIZ);
                }
            };
        }
        throw new IllegalArgumentException("type unknown");
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0sCj] */
    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarService
    public AbstractC1622330sD6 createTbComp(Context context, MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter, C1622190sCs tbDataSource) {
        Intrinsics.checkNotNullParameter(tbDataSource, "tbDataSource");
        C1622120sCl c1622120sCl = new C1622120sCl(context, middlewareRoomContext, dataCenter, tbDataSource);
        String strLIZIZ = null;
        if (c1622120sCl.LIZ == null || c1622120sCl.LIZIZ == null || c1622120sCl.LIZJ == null) {
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ != null) {
                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("context", String.valueOf(c1622120sCl.LIZ)), TuplesKt.to("roomContext", String.valueOf(c1622120sCl.LIZIZ)), TuplesKt.to("dataCenter", String.valueOf(c1622120sCl.LIZJ)));
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("RoomTbCompFactory create comp");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("RoomTbCompFactory create comp");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
            }
        }
        C1622070sCg c1622070sCg = new C1622070sCg(new InterfaceC1621930sCS(c1622120sCl.LIZ, c1622120sCl.LIZIZ, c1622120sCl.LIZJ) { // from class: X.0sCj
            public final Context LIZ;
            public final MiddlewareRoomContext LIZIZ;
            public final DataCenter LIZJ;

            @Override // X.InterfaceC1621930sCS
            public final MiddlewareRoomContext LIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1621930sCS
            public final Context getContext() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1621930sCS
            public final DataCenter getDataCenter() {
                return this.LIZJ;
            }

            {
                this.LIZ = context;
                this.LIZIZ = middlewareRoomContext;
                this.LIZJ = dataCenter;
            }
        }, c1622120sCl.LIZLLL.LIZ);
        if (c1622070sCg.LIZJ() == null) {
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ2 = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ2 != null) {
                ToolbarMatchInterface toolbarMatchInterface = c1622070sCg.LJI;
                if (toolbarMatchInterface != null) {
                    strLIZIZ = toolbarMatchInterface.LIZIZ();
                }
                Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comp", String.valueOf(strLIZIZ)));
                SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder2.LIZJ("RoomTbCompFactory create comp, config is null,biz has not register");
                if (mapMapOf2 != null && (!mapMapOf2.isEmpty())) {
                    for (Map.Entry entry3 : mapMapOf2.entrySet()) {
                        simpleAlogArgsBuilder2.LIZ(String.valueOf(entry3.getValue()), (String) entry3.getKey());
                    }
                }
                interfaceC1621890sCOLIZ2.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                C1622230sCw c1622230sCw2 = new C1622230sCw("RoomTbCompFactory create comp, config is null,biz has not register");
                if (mapMapOf2 != null && (true ^ mapMapOf2.isEmpty())) {
                    for (Map.Entry entry4 : mapMapOf2.entrySet()) {
                        c1622230sCw2.LIZ(String.valueOf(entry4.getValue()), (String) entry4.getKey());
                    }
                }
                interfaceC1621890sCOLIZ2.LIZJ(new C1622240sCx(c1622230sCw2));
            }
        }
        return c1622070sCg;
    }
}
