package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C1033090csi;
import X.C1515510pQo;
import X.C1549510qJe;
import X.C1565860qk1;
import X.C19522411Jj;
import X.C364501My;
import X.InterfaceC1514920pPr;
import android.app.Application;
import android.content.Context;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.PropsUtilsKt;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.settings.RifleJsbListSettings;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadState;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.loki.LokiServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class FeedAdComponentLynxTemplatePreloadProvider implements IFeedAdComponentPreloadProvider {
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final Map<Integer, String> LIZLLL;
    public static final List<Integer> LJ;
    public static volatile FeedAdComponentLynxTemplatePreloadProvider LJFF;
    public final C364501My LIZ = (C364501My) FeedAdLynxTemplatePreloadAB.LIZIZ.getValue();
    public FeedAdComponentPreloadState LIZIZ = FeedAdComponentPreloadState.IDLE;

    public static FeedAdComponentLynxTemplatePreloadProvider LIZLLL() {
        if (LJFF == null) {
            synchronized (FeedAdComponentLynxTemplatePreloadProvider.class) {
                if (LJFF == null) {
                    LJFF = new FeedAdComponentLynxTemplatePreloadProvider();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void release(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final FeedAdComponentPreloadState state() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final long LIZJ() {
        return FeedAdComponentPreloadDelay.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final C19522411Jj condition() {
        return FeedAdComponentPreloadProviderAB.LIZ((((Number) FeedAdComponentPreloadProviderAB.LIZIZ.getValue()).intValue() >>> 8) & 15);
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(1, "light_feedback_v2");
        linkedHashMap.put(5, "lynx_card");
        linkedHashMap.put(13, "mix_card");
        LIZLLL = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852d7));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e3));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e1));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e2));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e6));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e5));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852ee));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852ec));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852ed));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852eb));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e9));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852ea));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e8));
        arrayList.add(Integer.valueOf(R.drawable.__res_0x7f0852e7));
        LJ = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZIZ(FeedAdComponentPreloadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ = state;
    }

    public static void LJ(String str, C1565860qk1 c1565860qk1) {
        if (c1565860qk1 == null) {
            return;
        }
        PreloadV2.LIZ.getClass();
        if (!PreloadV2.LIZIZ || !c1565860qk1.LIZJ()) {
            return;
        }
        String strLIZ = c1565860qk1.LIZ();
        if (strLIZ == null) {
            strLIZ = "default_bid";
        }
        PreloadV2.LJI(str, strLIZ, c1565860qk1.LIZIZ(), c1565860qk1.LIZLLL());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZ(Context context, Aweme aweme, boolean z) throws JSONException {
        boolean z2;
        AwemeRawAd awemeRawAdLIZIZ;
        Set<Map.Entry<String, ComponentData>> setEntrySet;
        Map<String, C1565860qk1> mapLIZ;
        C1565860qk1 c1565860qk1;
        Map<String, C1565860qk1> mapLIZ2;
        Unit unit;
        if (((Boolean) EnableWarmLynxClassConfigAB.LIZ.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1565860qk1 c1565860qk12 = null;
        if (z2 && LIZJ.compareAndSet(false, true)) {
            PreloadV2.LIZ.getClass();
            PreloadV2.LJIIIZ();
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            PreloadV2.LIZLLL(application);
            InterfaceC1514920pPr interfaceC1514920pPrLIZJ = C1515510pQo.LIZJ();
            if (interfaceC1514920pPrLIZJ != null) {
                interfaceC1514920pPrLIZJ.registerXBridge();
            }
            C1549510qJe c1549510qJe = C1033090csi.LIZ;
            c1549510qJe.LIZIZ();
            c1549510qJe.LIZ();
            c1549510qJe.LIZJ();
            PropsUtilsKt.getDeviceProps(KitType.LYNX, ApplicationHolder.getApplication(), null);
            RifleJsbListSettings.LIZIZ.getValue();
        }
        if (((Boolean) EnableRifleTitleBarResourcePreloadAB.LIZ.getValue()).booleanValue()) {
            if (context != null) {
                try {
                    Iterator it = ((ArrayList) LJ).iterator();
                    while (it.hasNext()) {
                        AppCompatResources.getDrawable(context, ((Number) it.next()).intValue());
                    }
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.pre1.fee337", "preriftitbardra1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            List<AdLynxContainerModel> adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
            if (adLynxContainerModel != null) {
                for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                    String templateUrl = adLynxContainerModel2.getTemplateUrl();
                    if (templateUrl != null) {
                        C364501My c364501My = this.LIZ;
                        if (c364501My != null && (mapLIZ2 = c364501My.LIZ()) != null) {
                            c1565860qk1 = mapLIZ2.get(((LinkedHashMap) LIZLLL).get(Integer.valueOf(adLynxContainerModel2.getLynxType())));
                        } else {
                            c1565860qk1 = null;
                        }
                        LJ(templateUrl, c1565860qk1);
                    }
                }
            }
            String lynxButtonUrl = awemeRawAdLIZIZ.getLynxButtonUrl();
            if (lynxButtonUrl != null) {
                C364501My c364501My2 = this.LIZ;
                if (c364501My2 != null && (mapLIZ = c364501My2.LIZ()) != null) {
                    c1565860qk12 = mapLIZ.get("lynx_button");
                }
                LJ(lynxButtonUrl, c1565860qk12);
            }
            List<String> lokiComponents = awemeRawAdLIZIZ.getLokiComponents();
            if (lokiComponents != null) {
                LokiServiceImpl.LIZJ().preload(lokiComponents);
            }
            StyleTemplate styleTemplate = awemeRawAdLIZIZ.styleTemplate;
            if (styleTemplate != null) {
                ArrayList arrayList = new ArrayList();
                Map<String, ComponentData> componentDataMap = styleTemplate.getComponentDataMap();
                if (componentDataMap != null && (setEntrySet = componentDataMap.entrySet()) != null) {
                    Iterator<T> it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (((ComponentData) entry.getValue()).getMannorEnable() && ((ComponentData) entry.getValue()).getRenderType() == 3) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("url", ((ComponentData) entry.getValue()).getUri());
                            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    LokiServiceImpl.LIZJ().preload(arrayList);
                }
            }
        }
    }
}
