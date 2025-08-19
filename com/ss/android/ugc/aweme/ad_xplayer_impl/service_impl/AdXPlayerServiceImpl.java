package com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl;

import X.C1544500qBZ;
import X.C1881240ywh;
import X.C1881280ywl;
import X.C1881290ywm;
import X.C19766412Ff;
import X.InterfaceC1314020kBp;
import X.InterfaceC19767012Fl;
import android.app.Activity;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainerProvider;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AdXPlayerServiceImpl implements AdXPlayerService {
    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
    public void trackDownLoadInner() {
    }

    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
    public void clearXPlayerEventListener() {
        C1881240ywh.LIZ.LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
    public C19766412Ff getAdXPlayerModel() {
        return C1881280ywl.LIZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
    public InterfaceC19767012Fl getAdXPlayerContainer() {
        return AdXGroundContainerProvider.LIZJ.getValue().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
    public void setAdXPlayerEnterFrom(int i) {
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        if (c1881290ywm.LIZIZ == 3) {
            c1881290ywm.LIZIZ = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
    public void onReceiveXPlayerData(String str, String str2) {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str == null) {
                str = "0";
            }
            linkedHashMap.put("creative_id", str);
            if (str2 == null) {
                str2 = "0";
            }
            linkedHashMap.put("game_id", str2);
            iAppLogDepend.onEventV3Map("xplayer_receive", linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
    public InterfaceC1314020kBp provideAdXGroundEntrance(Activity activity, C19766412Ff adModel, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        return new XGroundAdEntrance(activity, adModel, z);
    }
}
