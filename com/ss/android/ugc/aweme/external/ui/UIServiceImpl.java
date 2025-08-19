package com.ss.android.ugc.aweme.external.ui;

import X.C545450LKq;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.external.IUIService;
import com.ss.android.ugc.aweme.services.external.ui.IAVDraftBoxService;
import com.ss.android.ugc.aweme.services.external.ui.IEditService;
import com.ss.android.ugc.aweme.services.external.ui.IPublishPageService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.IScanService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.ITestActivityService;
import com.ss.android.ugc.aweme.services.external.ui.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxActivity;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class UIServiceImpl implements IUIService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(135));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(136));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(112));

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final IAVDraftBoxService draftBoxService() {
        return new IAVDraftBoxService() { // from class: X.0Tqx
            @Override // com.ss.android.ugc.aweme.services.external.ui.IAVDraftBoxService
            public final void enterDraftBoxPage(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                DraftBoxActivity.W3(context, bundle);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.IAVDraftBoxService
            public final void enterEditDraftPage(Context context, AwemeDraft draft) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(draft, "draft");
                C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
                Application application = C2317371Fga.LIZ;
                Intrinsics.checkNotNullExpressionValue(application, "application");
                c1766590vxm.LIZ(application).LIZ();
                C0TQ4.LIZ.LIZIZ(context, draft, null, null, null);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.IAVDraftBoxService
            public final void enterEditDraftPage(Context context, AwemeDraft draft, Integer num) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(draft, "draft");
                C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
                Application application = C2317371Fga.LIZ;
                Intrinsics.checkNotNullExpressionValue(application, "application");
                c1766590vxm.LIZ(application).LIZ();
                C0TQ4 c0tq4 = C0TQ4.LIZ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                c0tq4.LIZIZ(context, draft, new DraftLoadFrom(iIntValue, true), null, null);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.IAVDraftBoxService
            public final void enterEditDraftPage(Context context, AwemeDraft draft, Integer num, VideoComposer videoComposer) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(draft, "draft");
                C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
                Application application = C2317371Fga.LIZ;
                Intrinsics.checkNotNullExpressionValue(application, "application");
                c1766590vxm.LIZ(application).LIZ();
                C0TQ4 c0tq4 = C0TQ4.LIZ;
                draft.LJIIJ = videoComposer;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                c0tq4.LIZIZ(context, draft, new DraftLoadFrom(iIntValue, true), null, null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final IEditService editService() {
        return new EditServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final IPublishPageService publishService() {
        return new IPublishPageService() { // from class: X.0l6O
            @Override // com.ss.android.ugc.aweme.services.external.ui.IPublishPageService
            public final void startPublish(final Activity activity, PublishConfig publishConfig) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(publishConfig, "publishConfig");
                ((C0SYG) this.LIZ.LIZJ.getValue()).refreshData();
                final Intent intent = new Intent();
                intent.setClass(activity, VideoPublishActivity.class);
                intent.putExtra("shoot_way", publishConfig.getShootway());
                intent.putExtra("creation_id", publishConfig.getCreationId());
                String musicId = publishConfig.getMusicId();
                if (musicId != null) {
                    intent.putExtra("id", musicId);
                }
                String videoPath = publishConfig.getVideoPath();
                if (videoPath != null) {
                    intent.putExtra("video_path", videoPath);
                }
                if (TextUtils.isEmpty(publishConfig.getChallenge())) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                    activity.finish();
                } else {
                    C2317371Fga.LIZLLL.LJFF(publishConfig.getChallenge(), new Consumer() { // from class: X.05KD
                        @Override // androidx.core.util.Consumer
                        public final void accept(Object obj) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(obj);
                            intent.putExtra("challenge", arrayList);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                            activity.finish();
                        }
                    });
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final IRecordService recordService() {
        return new RecordServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final IScanService scanService() {
        return new C545450LKq();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final ITestActivityService schemaTestService() {
        return new ITestActivityService() { // from class: X.0l6P
            @Override // com.ss.android.ugc.aweme.services.external.ui.ITestActivityService
            public final void startSchemaTest(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final IComposerService composerService() {
        return (ComposerServiceImpl) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IUIService
    public final IStoryService storyService() {
        return (StoryServiceImpl) this.LIZIZ.getValue();
    }
}
