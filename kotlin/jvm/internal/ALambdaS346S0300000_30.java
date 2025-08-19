package kotlin.jvm.internal;

import X.AbstractC1465370o7w;
import X.C1455840nsZ;
import X.C1455850nsa;
import X.C1469650oEq;
import X.C1469690oEu;
import X.C1469970oFM;
import X.C268930AZc;
import X.InterfaceC1455860nsb;
import X.InterfaceC1456010nsq;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategyConfig;
import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS346S0300000_30 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS346S0300000_30 aLambdaS346S0300000_30, Object obj, Object obj2) {
        DataCenter dc = (DataCenter) obj;
        InterfaceC1455860nsb vm = (InterfaceC1455860nsb) obj2;
        Intrinsics.checkNotNullParameter(dc, "dc");
        Intrinsics.checkNotNullParameter(vm, "vm");
        AnchorStrategyConfig anchorStrategyConfig = (AnchorStrategyConfig) aLambdaS346S0300000_30.l2;
        final DataCenter dataCenter = (DataCenter) aLambdaS346S0300000_30.l0;
        final Function1 function1 = (Function1) aLambdaS346S0300000_30.l1;
        C1455850nsa c1455850nsa = new C1455850nsa(anchorStrategyConfig.LIZ);
        final Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.bytedance.android.live.room.discovery.stable.AnchorStableModeConfig$create$1$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                function1.invoke(Integer.valueOf(num.intValue()));
                return Unit.INSTANCE;
            }
        };
        c1455850nsa.LIZIZ.add(new InterfaceC1456010nsq(dataCenter, function12) { // from class: X.0nsY
            public final Function1<Integer, Unit> a;

            @Override // X.InterfaceC1456010nsq
            public final boolean enable() {
                return true;
            }

            @Override // X.InterfaceC1456010nsq
            public final void getPriority() {
            }

            @Override // X.InterfaceC1456010nsq
            public final boolean onlyOnce() {
                return false;
            }

            @Override // X.InterfaceC1456010nsq
            public final AbstractC1455930nsi LJJII() {
                return new AbstractC1455930nsi() { // from class: X.0nsf
                };
            }

            @Override // X.InterfaceC1456010nsq
            public final void h1() {
                this.a.invoke(0);
            }

            @Override // X.InterfaceC1456010nsq
            public final List<TaskLevel> getLevels() {
                Integer value = C06Q3.LIZ.getValue();
                if (value != null && value.intValue() == 2) {
                    TaskLevel.Companion.getClass();
                    return TaskLevel.aboveP2$delegate.getValue();
                }
                TaskLevel.Companion.getClass();
                return TaskLevel.aboveP1$delegate.getValue();
            }

            @Override // java.lang.Comparable
            public final int compareTo(InterfaceC1456010nsq interfaceC1456010nsq) {
                return C1455870nsc.LIZ(this, interfaceC1456010nsq);
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
            @Override // X.InterfaceC1456010nsq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void E1(com.bytedance.android.live.broadcast.api.stable.TaskLevel r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "newLevel"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    X.06Q3 r0 = X.C06Q3.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    r3 = 1
                    r4 = 2
                    if (r0 == 0) goto L51
                    int r0 = r0.intValue()
                    if (r0 != r4) goto L51
                    r0 = 1
                L18:
                    r2 = 3
                    if (r0 == 0) goto L3e
                    int[] r1 = X.C1455920nsh.LIZ
                    int r0 = r6.ordinal()
                    r0 = r1[r0]
                    if (r0 == r4) goto L4d
                    if (r0 == r2) goto L4f
                L27:
                    kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r5.a
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                    r1.invoke(r0)
                    X.0WAJ r1 = X.C1566205xx.LIZ
                    java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
                    java.lang.Object r0 = r1.LIZIZ(r0)
                    com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
                    r0.handleAnchorPerformanceLevel(r3)
                    return
                L3e:
                    int[] r1 = X.C1455920nsh.LIZ
                    int r0 = r6.ordinal()
                    r0 = r1[r0]
                    if (r0 == r3) goto L4f
                    if (r0 == r4) goto L4d
                    if (r0 == r2) goto L4d
                    goto L27
                L4d:
                    r3 = 4
                    goto L27
                L4f:
                    r3 = 3
                    goto L27
                L51:
                    r0 = 0
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1455830nsY.E1(com.bytedance.android.live.broadcast.api.stable.TaskLevel):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(function12, "onLevelChange");
                this.a = function12;
            }
        });
        c1455850nsa.LIZIZ.add(new InterfaceC1456010nsq(dataCenter) { // from class: X.0nsW
            public final DataCenter a;

            @Override // X.InterfaceC1456010nsq
            public final void getPriority() {
            }

            @Override // X.InterfaceC1456010nsq
            public final boolean onlyOnce() {
                return true;
            }

            @Override // X.InterfaceC1456010nsq
            public final AbstractC1455930nsi LJJII() {
                return new AbstractC1455930nsi() { // from class: X.0nsd
                };
            }

            @Override // X.InterfaceC1456010nsq
            public final List<TaskLevel> getLevels() {
                TaskLevel.Companion.getClass();
                return TaskLevel.aboveP1$delegate.getValue();
            }

            @Override // X.InterfaceC1456010nsq
            public final boolean enable() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
                if (C1455840nsZ.LIZ()) {
                    return true;
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null && interfaceC1162204ZtVn1.getValue().booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1456010nsq
            public final void h1() throws JSONException {
                InterfaceC639450Ovs pushLiveStream;
                LiveCore liveCore;
                IFilterManager videoFilterMgr;
                if (C1455840nsZ.LIZ()) {
                    IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
                    if (iPushStreamService != null && (pushLiveStream = iPushStreamService.getPushLiveStream()) != null && (liveCore = pushLiveStream.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("face_extra_model_name", "");
                        jSONObject.put("matting_model_name", "");
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        videoFilterMgr.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                    if (iHostBusiness != null) {
                        iHostBusiness.broadcastPerfDowngrade(true);
                    }
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        iPerformanceManager.onModuleStop("live_stable_mode");
                        return;
                    }
                    return;
                }
                ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).handleAnchorPerformanceLevel(0);
            }

            @Override // java.lang.Comparable
            public final int compareTo(InterfaceC1456010nsq interfaceC1456010nsq) {
                return C1455870nsc.LIZ(this, interfaceC1456010nsq);
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = dataCenter;
            }

            @Override // X.InterfaceC1456010nsq
            public final void E1(TaskLevel newLevel) throws JSONException {
                IHostBusiness iHostBusiness;
                IMIndustryServiceInfo imIndustryServiceInfo;
                InterfaceC639450Ovs pushLiveStream;
                Intrinsics.checkNotNullParameter(newLevel, "newLevel");
                IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
                Room currentRoom = null;
                if (iPushStreamService != null && (pushLiveStream = iPushStreamService.getPushLiveStream()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("face_extra_model_name", "tt_face_extra_multiguest");
                    jSONObject.put("matting_model_name", "tt_matting_multiguest");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    pushLiveStream.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                if (iLiveRoomService != null) {
                    currentRoom = iLiveRoomService.getCurrentRoom();
                }
                if ((currentRoom == null || (imIndustryServiceInfo = currentRoom.getImIndustryServiceInfo()) == null || !imIndustryServiceInfo.isEntranceOpen()) && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null) {
                    iHostBusiness.broadcastPerfDowngrade(false);
                }
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.onModuleStart("live_stable_mode", new LinkedHashMap());
                }
            }
        });
        if (C1455840nsZ.LIZ()) {
            c1455850nsa.LIZIZ.add(new InterfaceC1456010nsq(dataCenter) { // from class: X.0nsX
                public final DataCenter a;

                @Override // X.InterfaceC1456010nsq
                public final void getPriority() {
                }

                @Override // X.InterfaceC1456010nsq
                public final boolean onlyOnce() {
                    return true;
                }

                @Override // X.InterfaceC1456010nsq
                public final AbstractC1455930nsi LJJII() {
                    return new AbstractC1455930nsi() { // from class: X.0nse
                    };
                }

                @Override // X.InterfaceC1456010nsq
                public final List<TaskLevel> getLevels() {
                    TaskLevel.Companion.getClass();
                    return TaskLevel.aboveP2$delegate.getValue();
                }

                @Override // X.InterfaceC1456010nsq
                public final void h1() {
                    ToastUtil.centerToast(C1449000nhX.LIZ.getValue().LIZIZ());
                }

                @Override // X.InterfaceC1456010nsq
                public final boolean enable() {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
                    if (roomContextLIZLLL != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null && interfaceC1162204ZtVn1.getValue().booleanValue()) {
                        return true;
                    }
                    return false;
                }

                @Override // java.lang.Comparable
                public final int compareTo(InterfaceC1456010nsq interfaceC1456010nsq) {
                    return C1455870nsc.LIZ(this, interfaceC1456010nsq);
                }

                {
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    this.a = dataCenter;
                }

                @Override // X.InterfaceC1456010nsq
                public final void E1(TaskLevel newLevel) {
                    Intrinsics.checkNotNullParameter(newLevel, "newLevel");
                    ToastUtil.centerToast(C1449000nhX.LIZ.getValue().LIZ());
                }
            });
        }
        Iterator<InterfaceC1456010nsq> it = c1455850nsa.LIZIZ.iterator();
        while (it.hasNext()) {
            vm.MO0(c1455850nsa.LIZ, it.next());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS346S0300000_30 aLambdaS346S0300000_30, Object obj, Object obj2) throws JSONException {
        String strLJII;
        String str;
        String imageUrl = (String) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        C268930AZc.LIZJ("AnchorShelfContextService", "upload snapshot success");
        AbstractC1465370o7w abstractC1465370o7wLIZIZ = ((AnchorShelfContextService) aLambdaS346S0300000_30.l2).getOpenPlatformContext().LIZIZ(ExplainCardSettingContextService.class);
        JSONObject mountParams = (JSONObject) aLambdaS346S0300000_30.l1;
        GsonUtil gsonUtil = GsonUtil.LIZ;
        String string = ((Bundle) aLambdaS346S0300000_30.l0).getString("product_info");
        if (string == null) {
            string = "";
        }
        gsonUtil.getClass();
        ProductInfo productInfo = (ProductInfo) GsonUtil.LIZ(string, ProductInfo.class);
        Intrinsics.checkNotNullParameter(mountParams, "mountParams");
        String strOptString = mountParams.optString("schema");
        Intrinsics.checkNotNull(strOptString);
        String strLIZ = C1469650oEq.LIZ(strOptString);
        String strOptString2 = mountParams.optString("appName");
        ImageModel imageModel = new ImageModel(null, CollectionsKt__CollectionsJVMKt.listOf(mountParams.optString("appIcon")));
        C1469690oEu c1469690oEu = new C1469690oEu();
        c1469690oEu.LIZ(C1469650oEq.LIZ(strOptString));
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ != null) {
            strLJII = schemaInfoLIZJ.LJII();
        } else {
            strLJII = null;
        }
        ShelfMicroAppInfo shelfMicroAppInfo = new ShelfMicroAppInfo(strLIZ, strOptString2, imageModel, strLJII, abstractC1465370o7wLIZIZ.getOpenPlatformContext().LJ() ? 1 : 0, null);
        String strOptString3 = mountParams.optString("currentPage");
        String strOptString4 = mountParams.optString(MiPushMessage.KEY_TITLE);
        int value = ShelfCardInfo.Source.Phone.getValue();
        JSONObject jSONObject = new JSONObject();
        if (abstractC1465370o7wLIZIZ.getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        jSONObject.put("adding_page_live_status", str);
        ((AnchorShelfContextService) aLambdaS346S0300000_30.l2).saveCard(new ExplainCardSettingsInfo(shelfMicroAppInfo, new ShelfCardInfo(0L, C1469970oFM.LIZ.getAndIncrement(), strOptString, strOptString4, imageUrl, null, false, null, null, strOptString3, 0, false, true, 0L, null, value, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, 0, null, null, null, null, productInfo, 0, 0, 0, false, null, null, null, null, null, 0, 0), mountParams.optString("homePath"), true, false, ShelfInfo.MountType.UnsetMount.getValue(), null, null, -1), (JSONObject) aLambdaS346S0300000_30.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS346S0300000_30(AnchorShelfContextService anchorShelfContextService, JSONObject jSONObject, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l2 = anchorShelfContextService;
        this.l1 = jSONObject;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS346S0300000_30(AnchorStrategyConfig anchorStrategyConfig, AnchorStrategyConfig anchorStrategyConfig2, DataCenter dataCenter, Function1<? super Integer, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = anchorStrategyConfig;
        this.l0 = anchorStrategyConfig2;
        this.l1 = dataCenter;
    }
}
