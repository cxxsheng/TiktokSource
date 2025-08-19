package com.bytedance.livesdk;

import X.AnonymousClass0690;
import X.AnonymousClass0699;
import X.C0UPZ;
import X.C1119560f8B;
import X.C1290220jZR;
import X.C14HE;
import X.C156400c3;
import X.C1570310qrC;
import X.C215700lc;
import X.C916290ZqK;
import X.C916650Zqu;
import X.C920120ZwV;
import X.C920130ZwW;
import X.C926010a60;
import X.C926020a61;
import X.C933600aIF;
import X.InterfaceC925580a5J;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.message.IPreviewMessageManager;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveVHEventOpt;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewWidgetPreloadExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlatformHostService implements InterfaceC925580a5J {
    public static final C926010a60 Companion = new Object() { // from class: X.0a60
    };
    public static final AnonymousClass0699 returnPreviewHostConfig = new AnonymousClass0699(C920130ZwW.LIZ, C916650Zqu.LIZ);
    public final String host = "webcast.amemv.com";

    public final String getHost() {
        return this.host;
    }

    @Override // X.InterfaceC925580a5J
    public AnonymousClass0699 getViewHolderHostAb() {
        return returnPreviewHostConfig;
    }

    @Override // X.InterfaceC925580a5J
    public C0UPZ fetchPlayerOptAB() {
        return new C0UPZ(C156400c3.LIZ);
    }

    public boolean fetchVHWidgetOptAB() {
        boolean z = C215700lc.LIZ;
        return C215700lc.LIZ;
    }

    @Override // X.InterfaceC925580a5J
    public int getDesiredTopSpaceHeight() {
        return C14HE.LJIIJJI();
    }

    @Override // X.InterfaceC925580a5J
    public boolean fetchPreloadAB() {
        return LivePreviewWidgetPreloadExp.LIZ().LJII();
    }

    @Override // X.InterfaceC925580a5J
    public C916290ZqK fetchVHEventOptAB() {
        return new C916290ZqK(((C926020a61) LiveVHEventOpt.LIZIZ.getValue()).LIZ());
    }

    @Override // X.InterfaceC925580a5J
    public IComponentsAlign getComponentsAlign(AnonymousClass0690 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
        if (liveService != null) {
            return liveService.getComponentsAlign(config);
        }
        return null;
    }

    @Override // X.InterfaceC925580a5J
    public boolean isWidgetInPreloadList(Class<?> cls) {
        Boolean boolIsWidgetInPreloadList = LiveOuterService.LLLLLLIL().isWidgetInPreloadList(cls);
        Intrinsics.checkNotNullExpressionValue(boolIsWidgetInPreloadList, "isWidgetInPreloadList(...)");
        return boolIsWidgetInPreloadList.booleanValue();
    }

    @Override // X.InterfaceC925580a5J
    public <T> T getRetrofitApi(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(this.host);
        return (T) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290220jZR(C1119560f8B.LIZ)).build().create(cls);
    }

    @Override // X.InterfaceC925580a5J
    public void sendEvent(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.bytedance.livesdk.LivePlatformHostService", "com.bytedance.livesdk.LivePlatformHostService", "sendEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // X.InterfaceC925580a5J
    public View createWidgetNitaView(Context context, VHWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if ((context instanceof Activity) && Nita.INSTANCE.hasNitaView(widget.Lh())) {
            return C933600aIF.LIZIZ((Activity) context, widget.getLayoutId(), widget.Lh());
        }
        return null;
    }

    @Override // X.InterfaceC925580a5J
    public void pakeageMessageCreate(HashMap<String, String> params, VHPreviewContext previewContext) {
        C920120ZwV c920120ZwV;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        if ((previewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) previewContext) != null && (aweme = c920120ZwV.x2) != null) {
            String liveReaSon = aweme.getLiveReaSon();
            String str = "";
            if (liveReaSon == null) {
                liveReaSon = "";
            }
            params.put("live_reason", liveReaSon);
            String str2 = aweme.libfinsertTaskId;
            if (str2 != null) {
                str = str2;
            }
            params.put("insert_task_id", str);
        }
    }

    @Override // X.InterfaceC925580a5J
    public void addAdParamsInBundle(Bundle bundle, VHPreviewContext previewContext) {
        boolean zIsAd;
        C920120ZwV c920120ZwV;
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        String string2;
        C920120ZwV c920120ZwV2;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        boolean z = previewContext instanceof C920120ZwV;
        if (z && (c920120ZwV2 = (C920120ZwV) previewContext) != null && (aweme3 = c920120ZwV2.x2) != null) {
            zIsAd = aweme3.isAd();
        } else {
            zIsAd = false;
        }
        FragmentBundleDataDelegateKt.put(bundle, "is_ad", Boolean.valueOf(zIsAd));
        if (z) {
            C920120ZwV c920120ZwV3 = (C920120ZwV) previewContext;
            if (c920120ZwV3 != null && (aweme2 = c920120ZwV3.x2) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                FragmentBundleDataDelegateKt.put(bundle, "raw_ad", awemeRawAdLIZIZ.getActionExtra());
                Long adId = awemeRawAdLIZIZ.getAdId();
                String str = "";
                if (adId == null || (string = adId.toString()) == null) {
                    string = "";
                }
                FragmentBundleDataDelegateKt.put(bundle, "adId", string);
                Long creativeId = awemeRawAdLIZIZ.getCreativeId();
                if (creativeId != null && (string2 = creativeId.toString()) != null) {
                    str = string2;
                }
                FragmentBundleDataDelegateKt.put(bundle, "creativeId", str);
            }
            if (z && (c920120ZwV = (C920120ZwV) previewContext) != null && (aweme = c920120ZwV.x2) != null) {
                FragmentBundleDataDelegateKt.put(bundle, "is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
            }
        }
    }

    @Override // X.InterfaceC925580a5J
    public IPreviewMessageManager createPreviewMessageManager(Context context, long j, Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
        if (liveService != null) {
            return liveService.createPreviewMessageManager(context, j, extraParams);
        }
        return null;
    }

    @Override // X.InterfaceC925580a5J
    public void sendAdEvent(String tag, String label, String creativeId, String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        C1570310qrC.LIZIZ.onAdEvent(tag, label, creativeId, str, str2, null, map, map2);
    }
}
