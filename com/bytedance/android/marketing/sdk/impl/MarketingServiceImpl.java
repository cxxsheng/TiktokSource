package com.bytedance.android.marketing.sdk.impl;

import X.C0O8P;
import X.InterfaceC618350O7a;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.marketing.sdk.api.IMarketingService;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MarketingServiceImpl implements IMarketingService {
    public static volatile MarketingServiceImpl LIZ;

    public static MarketingServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MarketingServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MarketingServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingService
    public final Integer getFoldStatus() {
        IECHostDeviceInfoService eCHostDeviceInfoService;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService == null || (eCHostDeviceInfoService = iECHostService.getECHostDeviceInfoService()) == null) {
            return null;
        }
        return eCHostDeviceInfoService.getFoldStatus();
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingService
    public final Integer getFoldType() {
        IECHostDeviceInfoService eCHostDeviceInfoService;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService == null || (eCHostDeviceInfoService = iECHostService.getECHostDeviceInfoService()) == null) {
            return null;
        }
        return eCHostDeviceInfoService.getFoldType();
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingService
    public final void changeComponentVisible(Context context, String rit, boolean z) {
        InterfaceC618350O7a interfaceC618350O7a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rit, "rit");
        try {
            HashMap<String, InterfaceC618350O7a> map = C0O8P.LIZ;
            FragmentActivity fragmentActivityLIZIZ = C0O8P.LIZIZ(context);
            if (fragmentActivityLIZIZ != null) {
                int iHashCode = fragmentActivityLIZIZ.hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iHashCode);
                sb.append('_');
                sb.append(rit);
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease != null && strRelease.length() != 0 && (interfaceC618350O7a = C0O8P.LIZ.get(strRelease)) != null) {
                    View hybridView = interfaceC618350O7a.getHybridView();
                    if (z) {
                        if (hybridView != null) {
                            hybridView.setVisibility(0);
                        }
                    } else if (hybridView != null) {
                        hybridView.setVisibility(8);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar3", "chacom2vis", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            new MarketingServiceImplV2().changeComponentVisible(context, null, z);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mar.sd.im.mar3", "chacom2vis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingService
    public final void addComponentWithBizParams(FrameLayout targetView, String rit, String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Function3<? super Integer, ? super String, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(rit, "rit");
        try {
            C0O8P.LIZ(targetView, rit, str, str2, map, map2, function3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar3", "acom2wbizp", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            MarketingServiceImplV2 marketingServiceImplV2 = new MarketingServiceImplV2();
            ServiceBuilder serviceBuilder = new ServiceBuilder(null, null, 2);
            serviceBuilder.setPageData(str);
            serviceBuilder.setPageContainer(targetView);
            serviceBuilder.setPageParams(map, map2);
            serviceBuilder.addRitLayoutInfo(rit, str2);
            marketingServiceImplV2.LIZ(serviceBuilder, System.currentTimeMillis(), null, null, null);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mar.sd.im.mar3", "acom2wbizp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingService
    public final void addComponentWithBizParams(Activity targetActivity, String rit, String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Function3<? super Integer, ? super String, ? super String, Unit> function3) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        Intrinsics.checkNotNullParameter(rit, "rit");
        try {
            HashMap<String, InterfaceC618350O7a> map3 = C0O8P.LIZ;
            FragmentActivity fragmentActivityLIZIZ = C0O8P.LIZIZ(targetActivity);
            if (fragmentActivityLIZIZ != null) {
                frameLayout = (FrameLayout) fragmentActivityLIZIZ.findViewById(R.id.content);
            } else {
                frameLayout = null;
            }
            C0O8P.LIZ(frameLayout, rit, str, str2, map, map2, function3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar3", "acom2wbizp", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            MarketingServiceImplV2 marketingServiceImplV2 = new MarketingServiceImplV2();
            ServiceBuilder serviceBuilder = new ServiceBuilder(null, null, 2);
            serviceBuilder.setPageData(str);
            serviceBuilder.setPageParams(map, map2);
            serviceBuilder.addRitLayoutInfo(rit, str2);
            marketingServiceImplV2.LIZ(serviceBuilder, System.currentTimeMillis(), null, null, null);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mar.sd.im.mar3", "acom2wbizp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
