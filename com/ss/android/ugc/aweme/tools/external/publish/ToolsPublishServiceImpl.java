package com.ss.android.ugc.aweme.tools.external.publish;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment;
import com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService;

/* loaded from: classes42.dex */
public final class ToolsPublishServiceImpl implements ToolsPublishService {
    public static volatile ToolsPublishServiceImpl LIZ;

    public static ToolsPublishServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ToolsPublishServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ToolsPublishServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ToolsPublishService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ToolsPublishService.class, false);
        if (serviceFromMap != null) {
            return (ToolsPublishService) serviceFromMap;
        }
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService
    public final void hidePublishView(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            ActivityResultCaller activityResultCallerFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("publish");
            if (activityResultCallerFindFragmentByTag instanceof IPublishDialogFragment) {
                ((IPublishDialogFragment) activityResultCallerFindFragmentByTag).hide();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService
    public final boolean needHidePublishViewOnFamiliarTab(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return false;
        }
        ActivityResultCaller activityResultCallerFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("publish");
        if (activityResultCallerFindFragmentByTag instanceof IPublishDialogFragment) {
            return ((IPublishDialogFragment) activityResultCallerFindFragmentByTag).needHidePublishViewOnFamiliarTab();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService
    public final void tryShowPublishViewIfNeed(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        ActivityResultCaller activityResultCallerFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("publish");
        if (activityResultCallerFindFragmentByTag instanceof IPublishDialogFragment) {
            ((IPublishDialogFragment) activityResultCallerFindFragmentByTag).tryShowIfNeed();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService
    public final void tryShowPublishView(FragmentActivity fragmentActivity) {
        boolean zIsPublishable = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishable();
        if (PublishLandingServiceImpl.LJI().LIZJ()) {
            zIsPublishable = !zIsPublishable;
        }
        if (zIsPublishable && fragmentActivity != null) {
            ActivityResultCaller activityResultCallerFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("publish");
            if (activityResultCallerFindFragmentByTag instanceof IPublishDialogFragment) {
                ((IPublishDialogFragment) activityResultCallerFindFragmentByTag).show();
            }
        }
    }
}
