package com.ss.android.ugc.aweme.teen.homepage.gray;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchOptExpV2;
import com.ss.android.ugc.aweme.teen.commonfeed.api.ITeenCommonFeedService;
import com.ss.android.ugc.aweme.teen.homepage.api.services.HomepageServiceProxy;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenHomepageServiceImpl implements ITeenHomepageService {
    public static volatile TeenHomepageServiceImpl LIZ;

    public static TeenHomepageServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (TeenHomepageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenHomepageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final boolean LJ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof TeenMainActivity) {
            return HomePageTabActivityVMKt.getRecommendTabIsSelected((HomePageTabActivityVM) ViewModelProviders.of((FragmentActivity) topActivity).get(HomePageTabActivityVM.class));
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final VideoUrlHook preCacheVideoHook() {
        IRecommendFeedService iRecommendFeedService = (IRecommendFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IRecommendFeedService.class));
        if (iRecommendFeedService != null) {
            return iRecommendFeedService.preCacheVideoHook();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final boolean LIZ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof TeenMainActivity) {
            return Intrinsics.areEqual(((HomePageTabActivityVM) ViewModelProviders.of((FragmentActivity) topActivity).get(HomePageTabActivityVM.class)).getMainTabSelectedEvent().getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final void addNitaView() {
        HomepageServiceProxy.INSTANCE.addNitaView();
        IRecommendFeedService iRecommendFeedService = (IRecommendFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IRecommendFeedService.class));
        if (iRecommendFeedService != null) {
            iRecommendFeedService.addNitaView();
        }
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.addNitaView();
        }
        ITeenCommonFeedService iTeenCommonFeedService = (ITeenCommonFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenCommonFeedService.class));
        if (iTeenCommonFeedService != null) {
            iTeenCommonFeedService.addNitaView();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final void preloadNitaView() {
        HomepageServiceProxy.INSTANCE.preloadNitaView();
        IRecommendFeedService iRecommendFeedService = (IRecommendFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IRecommendFeedService.class));
        if (iRecommendFeedService != null) {
            iRecommendFeedService.preloadNitaView();
        }
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.preloadNitaView();
        }
        ITeenCommonFeedService iTeenCommonFeedService = (ITeenCommonFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenCommonFeedService.class));
        if (iTeenCommonFeedService != null) {
            iTeenCommonFeedService.preloadNitaView();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final View LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LIZIZ(activity, R.layout.__res_0x7f0d3690, "HomepageNitaView");
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenHomepageService
    public final <T extends AbsGlobalNitaView> View LIZIZ(Activity activity, int i, String viewTag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        try {
            if (TeenColdLaunchOptExpV2.INSTANCE.getEnable()) {
                return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView(viewTag), i, activity, false, 4, null);
            }
            return activity.getLayoutInflater().inflate(i, (ViewGroup) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.gra2.tee79", "gniv", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "getNitaView failed");
            return null;
        }
    }
}
