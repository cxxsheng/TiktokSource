package com.ss.android.ugc.aweme.commercialize.service;

import X.C1544440qBT;
import X.C21495918xe;
import X.C929200aB9;
import X.InterfaceC1519340pWz;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.lynx.webview.TTWebSdk;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService;
import com.ss.android.ugc.aweme.commercialize.depend.LokiDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.exp.CleanBottomViewSwitch;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiDataServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.IMannorAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.preload.EnableAdSecManagerPreloadAB;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdBottomSearchBarOpt;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdComponentDataPreloadV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.loki.LokiServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class FeedAdComponentDependsServiceImpl implements IFeedAdComponentDependsService {
    public static volatile FeedAdComponentDependsServiceImpl LIZIZ;
    public final boolean LIZ;

    public static FeedAdComponentDependsServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FeedAdComponentDependsServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdComponentDependsServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public FeedAdComponentDependsServiceImpl() {
        new LinkedHashMap();
        this.LIZ = ((Number) EnableFeedAdComponentDataPreloadV2.LIZ.getValue()).intValue() == 1;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdComponentDependsService
    public final void LIZ(Context context, Aweme aweme) throws JSONException {
        IAdAtmService iAdAtmServiceLIZIZ;
        Object orNull;
        if (((Number) EnableAdSecManagerPreloadAB.LIZ.getValue()).intValue() == 1 && context != null && aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            C1544440qBT.LIZIZ(context);
        }
        if (((Number) EnableFeedAdBottomSearchBarOpt.LIZ.getValue()).intValue() == 1 && (orNull = ServiceManagerExt.getOrNull((KClass<Object>) Reflection.getOrCreateKotlinClass(IAdSuggestWordService.class))) != null) {
            String.valueOf(orNull);
        }
        if (aweme != null) {
            C929200aB9 c929200aB9 = new C929200aB9(aweme);
            IAdComponentShouldLoadService iAdComponentShouldLoadServiceLJJJJZI = AdComponentShouldLoadService.LJJJJZI();
            if (iAdComponentShouldLoadServiceLJJJJZI != null) {
                if (this.LIZ && iAdComponentShouldLoadServiceLJJJJZI.LJJIJL(c929200aB9)) {
                    LokiServiceImpl.LIZJ().LIZ();
                    Map<String, Class<? extends InterfaceC1519340pWz>> mapU1 = LokiDataServiceImpl.LIZIZ().u1();
                    if (mapU1 != null) {
                        String.valueOf(mapU1.size());
                    }
                    Map<String, Class<? extends InterfaceC1519340pWz>> mapLIZ = LokiDependImpl.LIZIZ().LIZ();
                    if (mapLIZ != null) {
                        String.valueOf(mapLIZ.size());
                    }
                    String.valueOf(C21495918xe.LIZ().size());
                }
                if (this.LIZ && iAdComponentShouldLoadServiceLJJJJZI.LJI(c929200aB9)) {
                    IMannorAdServiceImpl.LIZJ().LIZIZ();
                    String.valueOf(C21495918xe.LIZ().size());
                }
                if (this.LIZ) {
                    ((Boolean) CleanBottomViewSwitch.LIZ.getValue()).booleanValue();
                    TTWebSdk.isTTWebView();
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdAtmService.class, false);
                    if (serviceFromMap != null) {
                        iAdAtmServiceLIZIZ = (IAdAtmService) serviceFromMap;
                    } else {
                        iAdAtmServiceLIZIZ = AdAtmServiceImpl.LIZIZ();
                    }
                    iAdAtmServiceLIZIZ.LIZ();
                }
            }
        }
    }
}
