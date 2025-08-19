package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic;

import X.C0TFJ;
import X.C1378960lsZ;
import X.C1379300lt7;
import X.C1379310lt8;
import X.C470550IQo;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1379290lt6;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379990luE;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS0S6121000_29;
import kotlin.jvm.internal.ALambdaS0S6211000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS15S1101000_9;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.ALambdaS1S0210100_9;
import kotlin.jvm.internal.ALambdaS1S2001000_9;
import kotlin.jvm.internal.ALambdaS1S2110000_9;
import kotlin.jvm.internal.ALambdaS3S1111000_9;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS8S3100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public final class StickerPanelMobComponent extends LogicComponent<InterfaceC1379990luE> implements InterfaceC1379990luE, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final StickerPanelMobComponent b;
    public final String c;
    public final C680150QfK d;
    public final Map<String, C1378960lsZ> e;
    public final Lazy f;
    public long g;
    public long h;
    public final C680150QfK i;
    public final Lazy j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC1379550ltW getDataProvider() {
        return (InterfaceC1379550ltW) this.j.getValue();
    }

    @Override // X.InterfaceC1379990luE
    public final void TH() {
        CreativeMonitorExperiment.LJII("enter_infosticker_search", new ALambdaS16S2200000_9(this, getDataProvider().getShortVideoContext(), "sticker", "", 9));
    }

    @Override // X.InterfaceC1379990luE
    public final void VV0() {
        CreativeMonitorExperiment.LJFF("click_diy_prop_entrance", C0TFJ.LIZ(getDataProvider()), new ALambdaS893S0100000_9(this, 994));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerPanelMobComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerPanelMobComponent.class, "dataApi", "getDataApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/logic/StickerPanelDataApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1379990luE
    public final void Kk() {
        String shootWay;
        EditReportModel editReportModel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.h > 300) {
            InterfaceC1379550ltW dataProvider = getDataProvider();
            if (dataProvider != null && (editReportModel = dataProvider.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            CreativeMonitorExperiment.LJII("prop_panel_slide", new ALambdaS1S2001000_9(shootWay, "我的", 0, 2));
            this.h = jCurrentTimeMillis;
        }
    }

    @Override // X.InterfaceC1379990luE
    public final void cN0(C1379310lt8 downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        C1379300lt7.LJ(downloadInfo);
    }

    @Override // X.InterfaceC1379990luE
    public final void MA0(String str) {
        CreativeMonitorExperiment.LJII("delete_edit_sticker", new ALambdaS8S3100000_9("我的", "导入的贴纸", this, str, 6));
    }

    @Override // X.InterfaceC1379990luE
    public final void Yd0(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJFF(getDataProvider().rf(), C0TFJ.LIZ(getDataProvider()), new ALambdaS154S1100000_29(this, enterMethod, 19));
    }

    @Override // X.InterfaceC1379990luE
    public final void Mq0(String sessionKey) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        C1378960lsZ c1378960lsZRemove = this.e.remove(sessionKey);
        if (c1378960lsZRemove == null) {
            return;
        }
        c1378960lsZRemove.LIZJ = System.currentTimeMillis() - c1378960lsZRemove.LIZJ;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StickerPanelMobComponent$onLoadPanelSuccess$1(c1378960lsZRemove, null), 3, null);
    }

    public StickerPanelMobComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "StickerPanelMobComponent";
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = new LinkedHashMap();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(890));
        this.i = C680170QfM.LIZ(diContainer, InterfaceC1379290lt6.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1070));
    }

    @Override // X.InterfaceC1379990luE
    public final void yg(int i, C470550IQo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((InterfaceC1379290lt6) this.i.getValue(this, k[1])).yg(i, data);
    }

    @Override // X.InterfaceC1379990luE
    public final void V21(int i, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.g < 300) {
            return;
        }
        this.g = jCurrentTimeMillis;
        CreativeMonitorExperiment.LJII("prop_panel_show", new ALambdaS15S1101000_9(this, tabName, i, 11));
    }

    @Override // X.InterfaceC1379990luE
    public final void Y30(int i, String str) {
        String shootWay;
        EditReportModel editReportModel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.h > 300) {
            InterfaceC1379550ltW dataProvider = getDataProvider();
            if (dataProvider != null && (editReportModel = dataProvider.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            if (str == null) {
                str = "表情";
            }
            CreativeMonitorExperiment.LJII("prop_panel_slide", new ALambdaS1S2001000_9(shootWay, str, i, 2));
            this.h = jCurrentTimeMillis;
        }
    }

    @Override // X.InterfaceC1379990luE
    public final void HV(IMStickerListResponse iMStickerListResponse, boolean z, long j) {
        CreativeMonitorExperiment.LJII("emoji_tab_data_statistical", new ALambdaS1S0210100_9(this, z, j, iMStickerListResponse, 0));
    }

    @Override // X.InterfaceC1379990luE
    public final void Po(CustomStickerList customStickerList, boolean z, long j) {
        CreativeMonitorExperiment.LJII("emoji_tab_data_statistical", new ALambdaS1S0210100_9(this, z, j, customStickerList, 1));
    }

    @Override // X.InterfaceC1379990luE
    public final void A81(String str, String type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("click_sticker_expand", new ALambdaS1S2110000_9(str, type, this, z, 1));
    }

    @Override // X.InterfaceC1379990luE
    public final void Yl(int i, String tabName, String closeMethod) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        CreativeMonitorExperiment.LJII("prop_panel_close", new ALambdaS4S2101000_9(this, tabName, i, closeMethod, 5));
    }

    @Override // X.InterfaceC1379990luE
    public final void lL(int i, String tabName, boolean z) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("click_infosticker_tab", new ALambdaS3S1111000_9(this, tabName, i, z, 1));
    }

    @Override // X.InterfaceC1379990luE
    public final void Ff1(int i, String id, String errorMsg) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1379310lt8 c1379310lt8Remove = C1379300lt7.LIZ.remove(id);
        if (c1379310lt8Remove != null) {
            c1379310lt8Remove.LIZLLL = false;
            c1379310lt8Remove.LJ = i;
            c1379310lt8Remove.LJFF = errorMsg;
        } else {
            c1379310lt8Remove = null;
        }
        CreativeMonitorExperiment.LJII("tool_performance_infosticker_apply", new ALambdaS913S0100000_29(c1379310lt8Remove, 1017));
    }

    @Override // X.InterfaceC1379990luE
    public final void vS(String sessionKey, InfoStickerListResponse infoStickerListResponse, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        C1378960lsZ c1378960lsZRemove = this.e.remove(sessionKey);
        if (c1378960lsZRemove == null) {
            return;
        }
        c1378960lsZRemove.LIZJ = System.currentTimeMillis() - c1378960lsZRemove.LIZJ;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StickerPanelMobComponent$onLoadPanelFail$1(c1378960lsZRemove, infoStickerListResponse, null), 3, null);
    }

    @Override // X.InterfaceC1379990luE
    public final String WI0(String tabName, String from, String keyWord) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1378960lsZ c1378960lsZ = new C1378960lsZ();
        String creationId = ((BaseShortVideoContext) this.d.getValue(this, k[0])).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LIZIZ = tabName;
        c1378960lsZ.LIZ = from;
        c1378960lsZ.LJII = keyWord;
        c1378960lsZ.LIZJ = jCurrentTimeMillis;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.e.put(string, c1378960lsZ);
        return string;
    }

    @Override // X.InterfaceC1379990luE
    public final void R20(int i, String tabName, String listId) {
        InterfaceC1379550ltW dataProvider;
        C470550IQo c470550IQoLJI;
        Long lValueOf;
        String creationId;
        boolean zLIZIZ;
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(listId, "listId");
        Object obj = ((HashMap) this.f.getValue()).get(listId);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool) && (dataProvider = getDataProvider()) != null && (c470550IQoLJI = dataProvider.LJI(i)) != null && (lValueOf = Long.valueOf(c470550IQoLJI.LIZ)) != null) {
            long jLongValue = lValueOf.longValue();
            ((HashMap) this.f.getValue()).put(listId, bool);
            C1378960lsZ c1378960lsZ = new C1378960lsZ();
            c1378960lsZ.LIZIZ = tabName;
            InterfaceC1379550ltW dataProvider2 = getDataProvider();
            if (dataProvider2 == null || (editContextModel = dataProvider2.getEditContextModel()) == null || (creationId = editContextModel.getCreationId()) == null) {
                creationId = "";
            }
            c1378960lsZ.LJI = creationId;
            c1378960lsZ.LIZ = "tab";
            c1378960lsZ.LIZJ = System.currentTimeMillis() - jLongValue;
            c1378960lsZ.LIZLLL = true;
            c1378960lsZ.LJIIIIZZ = true;
            InterfaceC1379550ltW dataProvider3 = getDataProvider();
            if (dataProvider3 != null) {
                zLIZIZ = dataProvider3.LIZIZ();
            } else {
                zLIZIZ = false;
            }
            c1378960lsZ.LJIIIZ = zLIZIZ;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StickerPanelMobComponent$mobInfoStickerListLoadImageSuccess$1$1(this, c1378960lsZ, null), 3, null);
        }
    }

    @Override // X.InterfaceC1379990luE
    public final void s51(long j, String tabName, boolean z, Function1 function1) {
        String creationId;
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1378960lsZ c1378960lsZ = new C1378960lsZ();
        c1378960lsZ.LIZIZ = tabName;
        InterfaceC1379550ltW dataProvider = getDataProvider();
        if (dataProvider == null || (editContextModel = dataProvider.getEditContextModel()) == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LIZJ = System.currentTimeMillis() - j;
        c1378960lsZ.LIZLLL = z;
        c1378960lsZ.LIZ = "tab";
        if (function1 != null) {
            function1.invoke(c1378960lsZ);
        }
        CreativeMonitorExperiment.LJII("sticker_panel_load_duration_new", new ALambdaS913S0100000_29(c1378960lsZ, 1018));
    }

    @Override // X.InterfaceC1379990luE
    public final void G00(String str, String type, String selectFrom, int i, boolean z, String str2, String str3, String str4, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectFrom, "selectFrom");
        CreativeMonitorExperiment.LJFF("prop_click", C0TFJ.LIZ(getDataProvider()), new ALambdaS0S6121000_29(this, str, type, selectFrom, str2, z, i, str4, str3, z2, 0));
    }

    @Override // X.InterfaceC1379990luE
    public final void bu0(String str, String type, String selectFrom, int i, boolean z, String str2, String str3, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectFrom, "selectFrom");
        CreativeMonitorExperiment.LJFF("prop_show", C0TFJ.LIZ(getDataProvider()), new ALambdaS0S6211000_29(this, str, type, selectFrom, str2, z, i, str4, str3, bool, 0));
    }
}
