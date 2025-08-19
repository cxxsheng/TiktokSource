package com.ss.android.ugc.aweme.live.scene.activity.task.out;

import X.C0TS6;
import X.C1289400jY7;
import X.C997103oM;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Locale;

/* loaded from: classes22.dex */
public final class PublishSceneBusiness {
    public static void LIZ(String str) {
        C997103oM.LIZ.LJ = false;
        C1289400jY7.LIZ();
        EventBusWrapper.post(new C0TS6());
        if (ServiceManagerExt.getOrNull(IExternalService.class) != null) {
            ((IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.live.scene.activity.task.out.PublishSceneBusiness.1
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "LivePlayActivity";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult endResult, PublishModel publishModel) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdate(String str2, State state, PublishModel publishModel, Object obj) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str2, float f) {
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    if (Live.getService() != null) {
                        Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.PUBLISH_PROGRESS, i);
                    }
                }
            }, str);
        }
    }

    public static boolean LIZIZ(FragmentActivity fragmentActivity, Intent intent) {
        boolean zProcessPublish;
        boolean z;
        int i;
        int i2;
        boolean z2;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || !(zProcessPublish = iExternalService.publishService().processPublish(fragmentActivity, intent))) {
            return false;
        }
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "publish_bundle");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
            i = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("publish_private_state", 0);
            i2 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("publish_story_ttl", 0);
            z = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("publish_is_story", false);
        } else {
            z = false;
            i = 0;
            i2 = 0;
        }
        if (i == 0 && (!z || i2 <= 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        LiveHostOuterService.LJ().LJJJ(z2);
        boolean zHasExtra = intent.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT");
        if (!zHasExtra) {
            NotificationManager.LIZ().LJIILLIIL();
        } else {
            NotificationManager.LIZ().LJJIIZ();
        }
        ToolsLogUtil.LIZ(String.format(Locale.US, "Publish from Live ProcessPublish isPublishVideo:%b isSaveDraft:%b isOnCreate:%b", Boolean.valueOf(zProcessPublish), Boolean.valueOf(zHasExtra), Boolean.FALSE));
        return true;
    }
}
