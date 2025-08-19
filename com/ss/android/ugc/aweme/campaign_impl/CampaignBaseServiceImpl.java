package com.ss.android.ugc.aweme.campaign_impl;

import O.O;
import X.C0IJS;
import X.C0KVK;
import X.C1148330fsa;
import X.C1148350fsc;
import X.C1148370fse;
import X.C1148380fsf;
import X.C1149380fuH;
import X.C1149420fuL;
import X.C1149430fuM;
import X.C1149440fuN;
import X.C1149470fuQ;
import X.C1149500fuT;
import X.C1149520fuV;
import X.C1149540fuX;
import X.C1149550fuY;
import X.C1149640fuh;
import X.C1152310fz0;
import X.C1502710p6A;
import X.C1502740p6D;
import X.C1833610xhs;
import X.C521660KRd;
import X.C522360KTv;
import X.C522760KVj;
import X.C533000KoZ;
import X.C964703j8;
import X.InterfaceC964403j5;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService;
import com.ss.android.ugc.aweme.campaign_impl.audio.CampaignAudioManager;
import com.ss.android.ugc.aweme.campaign_impl.bridges.CampaignPostInteractionMessage;
import com.ss.android.ugc.aweme.campaign_impl.bridges.CampaignUploadImageMethod;
import com.ss.android.ugc.aweme.campaign_impl.concert.OrderConcertBottomModule;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.utils.MemoryMonitorManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CampaignBaseServiceImpl implements ICampaignBaseService {
    public static volatile CampaignBaseServiceImpl LIZ;

    public static CampaignBaseServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (CampaignBaseServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CampaignBaseServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService
    public final void LIZJ() {
        MemoryMonitorManager.INSTANCE.init();
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService
    public final QUIModule LJ() {
        return new OrderConcertBottomModule();
    }

    public static ICampaignBaseService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignBaseService.class, false);
        if (serviceFromMap != null) {
            return (ICampaignBaseService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService
    public final List<Class<? extends XBridgeMethod>> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1152310fz0.class);
        arrayList.add(C0KVK.class);
        arrayList.add(C1149440fuN.class);
        arrayList.add(C1149640fuh.class);
        arrayList.add(C1149540fuX.class);
        arrayList.add(C522360KTv.class);
        arrayList.add(C522760KVj.class);
        arrayList.add(C1148370fse.class);
        arrayList.add(C1149470fuQ.class);
        arrayList.add(C1149520fuV.class);
        arrayList.add(C1149550fuY.class);
        arrayList.add(C533000KoZ.class);
        arrayList.add(C1148380fsf.class);
        arrayList.add(C1148330fsa.class);
        arrayList.add(CampaignPostInteractionMessage.class);
        arrayList.add(C1149430fuM.class);
        arrayList.add(C1149380fuH.class);
        arrayList.add(C1148350fsc.class);
        arrayList.add(C1149500fuT.class);
        arrayList.add(C1149420fuL.class);
        arrayList.add(C0IJS.class);
        arrayList.add(CampaignUploadImageMethod.class);
        arrayList.add(C521660KRd.class);
        arrayList.add(C1502710p6A.class);
        arrayList.add(C1502740p6D.class);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService
    public final void LIZLLL(String str) {
        if (CampaignAudioManager.LIZ == null) {
            CampaignAudioManager.LIZ = new C1833610xhs(CampaignAudioManager.LIZIZ, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAudioSound path:");
        sb.append((String) null);
        ALog.i("CampaignAudioManager", StringBuilderCache.release(sb));
        ALog.i("CampaignAudioManager", "playAudioSound audioPath is empty");
        CampaignAudioManager.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService
    public final InterfaceC964403j5 LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            String queryParameter = uri.getQueryParameter("cross_diversion");
            if (queryParameter != null && queryParameter.length() != 0 && C964703j8.LIZ()) {
                ConcurrentHashMap<String, InterfaceC964403j5> concurrentHashMap = CrossDiversionManager.LJIIJ;
                InterfaceC964403j5 interfaceC964403j5 = concurrentHashMap.get(queryParameter);
                if (interfaceC964403j5 == null) {
                    CrossDiversionManager crossDiversionManager = new CrossDiversionManager();
                    concurrentHashMap.put(queryParameter, crossDiversionManager);
                    return crossDiversionManager;
                }
                return interfaceC964403j5;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.cro13", "gins1", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CrossDiversionManager", O.C("getInstance error: ", th.getMessage()));
        }
        return null;
    }
}
