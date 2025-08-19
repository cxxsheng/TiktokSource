package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import X.C1907340zcn;
import X.C1908520zeh;
import X.C412020Fyv;
import X.C600502Fs;
import X.InterfaceC1913920znP;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.PerformerBox;
import com.ss.android.ugc.aweme.poi.mob.PoiDynamicParamsConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS141S1000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes32.dex */
public final class PoiBusinessCommonMobPlugin extends PoiDetailBizContainerPlugin {
    public final C412020Fyv d = new C412020Fyv();

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIII(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJZLJL(data.LIZIZ);
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIIJ(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJZLJL(data.LIZIZ);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null && (str = poiBundleLJIJJLI.sessionId) != null) {
            C412020Fyv.LJ.remove(str);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        HashMap<String, String> map;
        String str;
        C1907340zcn c1907340zcnLIZIZ;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1913920znP interfaceC1913920znPLJIJI = LJIJI();
        if (interfaceC1913920znPLJIJI != null && (c1907340zcnLIZIZ = interfaceC1913920znPLJIJI.LIZIZ()) != null) {
            c1907340zcnLIZIZ.LJ(this.d);
        }
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null && (str = poiBundleLJIJJLI.sessionId) != null) {
            C412020Fyv manager = this.d;
            Intrinsics.checkNotNullParameter(manager, "manager");
            C412020Fyv.LJ.put(str, manager);
        }
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 != null && (map = poiBundleLJIJJLI2.extraSessionParams) != null) {
            this.d.LIZLLL(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJZLJL(DitoPage ditoPage) {
        List<String> listLIZIZ;
        Map<String, DitoNode> nodes;
        DitoNode ditoNode;
        Map<String, Object> trackParams;
        Object objCreateFailure;
        Object obj;
        String string;
        String str;
        DitoPageInfo pageInfo;
        Map<String, String> globalTrackParamsStrMap;
        String str2;
        if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (globalTrackParamsStrMap = pageInfo.getGlobalTrackParamsStrMap()) != null && (!globalTrackParamsStrMap.isEmpty())) {
            this.d.LIZLLL(globalTrackParamsStrMap);
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            if (poiBundleLJIJJLI != null && (str2 = poiBundleLJIJJLI.sessionId) != null) {
                HostServiceUtilsKt.LJJJJL().LJI(str2, new HashMap<>(globalTrackParamsStrMap), new ALambdaS141S1000000_9(str2, 0));
            }
        }
        PoiDynamicParamsConfig poiDynamicParamsConfig = this.d.LIZLLL;
        if (poiDynamicParamsConfig != null && (listLIZIZ = poiDynamicParamsConfig.LIZIZ()) != null) {
            for (Object obj2 : listLIZIZ) {
                if (ditoPage == null || (nodes = ditoPage.getNodes()) == null || (ditoNode = nodes.get(obj2)) == null) {
                    trackParams = null;
                } else {
                    trackParams = ditoNode.getTrackParams();
                }
                HashMap map = new HashMap();
                if (trackParams == null || (obj = trackParams.get("ditoTrackType")) == null) {
                    string = null;
                } else {
                    string = obj.toString();
                }
                if (TextUtils.equals(string, "global") && trackParams != null) {
                    try {
                        Set<Map.Entry<String, Object>> setEntrySet = trackParams.entrySet();
                        if (setEntrySet != null) {
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                if (!StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), PerformerBox.TYPE, false, 2, null) && !TextUtils.equals((CharSequence) entry.getKey(), "ditoTrackType")) {
                                    Object value = entry.getValue();
                                    if (!(value instanceof Number) && !(value instanceof String)) {
                                        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
                                    } else {
                                        String string2 = value.toString();
                                        C412020Fyv c412020Fyv = this.d;
                                        String key = (String) entry.getKey();
                                        c412020Fyv.getClass();
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        PoiDynamicParamsConfig poiDynamicParamsConfig2 = c412020Fyv.LIZLLL;
                                        if (poiDynamicParamsConfig2 == null || !poiDynamicParamsConfig2.LIZ()) {
                                            c412020Fyv.LIZJ(key, string2);
                                        }
                                        map.put(entry.getKey(), string2);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.plu.bu.poi207", "hcompinpag", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
                if (poiBundleLJIJJLI2 != null && (str = poiBundleLJIJJLI2.sessionId) != null) {
                    HostServiceUtilsKt.LJJJJL().LJI(str, map, new ALambdaS141S1000000_9(str, 1));
                }
                LJ().LJJJJZI(1, "session_update").setValue(C600502Fs.LIZLLL(map));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl);
                }
            }
        }
    }
}
