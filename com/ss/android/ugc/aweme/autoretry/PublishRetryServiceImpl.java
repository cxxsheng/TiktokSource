package com.ss.android.ugc.aweme.autoretry;

import X.C03I7;
import android.app.Activity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.publish.IPublishRetryService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishRetryServiceImpl implements IPublishRetryService {
    public static volatile PublishRetryServiceImpl LIZIZ;
    public final Map<String, CancelPublishDialog> LIZ = new HashMap();

    public static PublishRetryServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (PublishRetryServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PublishRetryServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishRetryService
    public final boolean canShowCancelDialog(long j) {
        if (System.currentTimeMillis() - j < TimeUnit.SECONDS.toMillis(SettingsManager.getInstance().getIntValue("auto_retry_publish_min_cancel_second", 0))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishRetryService
    public final void dismiss(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        CancelPublishDialog cancelPublishDialog = (CancelPublishDialog) ((HashMap) this.LIZ).get(publishId);
        if (cancelPublishDialog != null) {
            cancelPublishDialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishRetryService
    public final boolean isShowing(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        CancelPublishDialog cancelPublishDialog = (CancelPublishDialog) ((HashMap) this.LIZ).get(publishId);
        if (cancelPublishDialog == null || !cancelPublishDialog.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishRetryService
    public final void reset(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        CancelPublishDialog cancelPublishDialog = (CancelPublishDialog) ((HashMap) this.LIZ).get(publishId);
        if (cancelPublishDialog != null) {
            cancelPublishDialog.dismiss();
        }
        ((HashMap) this.LIZ).remove(publishId);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishRetryService
    public final void showCancelDialog(Activity activity, String publishId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        if (((HashMap) this.LIZ).get(publishId) == null) {
            Map<String, CancelPublishDialog> map = this.LIZ;
            CancelPublishDialog.Companion.getClass();
            ((HashMap) map).put(publishId, new CancelPublishDialog(publishId));
        }
        final CancelPublishDialog cancelPublishDialog = (CancelPublishDialog) ((HashMap) this.LIZ).get(publishId);
        if (cancelPublishDialog != null) {
            cancelPublishDialog.show(activity);
        }
        PublishScheduler.addCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.autoretry.PublishRetryServiceImpl.showCancelDialog.1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "PublishRetryServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult endResult, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onFinish(this, endResult, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PublishRetryServiceImpl onStageUpdate stage: ");
                sb.append(stage);
                sb.append(" dialog: ");
                sb.append(cancelPublishDialog);
                C03I7.LIZ(StringBuilderCache.release(sb));
                CancelPublishDialog cancelPublishDialog2 = cancelPublishDialog;
                if (cancelPublishDialog2 != null) {
                    cancelPublishDialog2.onStageUpdate(stage, state, model, obj);
                }
            }
        }, publishId);
    }
}
