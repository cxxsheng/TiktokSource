package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ConfigDataLikeEgg;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableVideoServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_playable_video_preload_task_add {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qrD
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "playable_video_preload_task_add";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Aweme awemeLIZIZ;
                Map<String, String> videoModelMap;
                Aweme awemeLIZIZ2;
                List<CommerceConfigData> commerceConfigDataList;
                FeedAdPreloadData feedAdPreloadData;
                FeedAdPreloadData feedAdPreloadData2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                    if (c1569040qp9 != null) {
                        awemeLIZIZ = c1569040qp9.LIZIZ();
                    } else {
                        awemeLIZIZ = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
                    if (awemeRawAdLIZIZ != null && (feedAdPreloadData2 = awemeRawAdLIZIZ.getFeedAdPreloadData()) != null) {
                        videoModelMap = feedAdPreloadData2.getVideoModelMap();
                        if (videoModelMap == null || videoModelMap.isEmpty()) {
                        }
                        PlayableVideoServiceImpl.LJ().LIZIZ(videoModelMap, params);
                        iReturn.onSuccess("success");
                    }
                    videoModelMap = null;
                    if (c1569040qp9 != null && (awemeLIZIZ2 = c1569040qp9.LIZIZ()) != null && (commerceConfigDataList = awemeLIZIZ2.getCommerceConfigDataList()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : commerceConfigDataList) {
                            if (((CommerceConfigData) obj).getType() == 25) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String data = ((CommerceConfigData) it.next()).getData();
                            if (data != null) {
                                ConfigDataLikeEgg configDataLikeEgg = (ConfigDataLikeEgg) GsonUtil.fromJson(data, ConfigDataLikeEgg.class);
                                if (configDataLikeEgg != null && (feedAdPreloadData = configDataLikeEgg.getFeedAdPreloadData()) != null) {
                                    videoModelMap = feedAdPreloadData.getVideoModelMap();
                                } else {
                                    videoModelMap = null;
                                }
                            }
                        }
                    }
                    PlayableVideoServiceImpl.LJ().LIZIZ(videoModelMap, params);
                    iReturn.onSuccess("success");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.xbr2.xbr3.VideoPreloadStartMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
