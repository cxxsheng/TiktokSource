package com.ss.android.ugc.aweme.shortvideo.callback;

import X.C502410JgK;
import X.C520050KKy;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes11.dex */
public final class MobPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "MobPublishCallback";
    }

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.callback.MobPublishCallback$mobForRetry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends Lambda implements Function1<EventMapBuilder, Unit> {
        public final /* synthetic */ String $creationId;
        public final /* synthetic */ boolean $isSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, String str) {
            super(1);
            this.$isSuccess = z;
            this.$creationId = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
            EventMapBuilder creativeMobEvent = eventMapBuilder;
            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
            creativeMobEvent.appendParam("is_success", this.$isSuccess ? 1 : 0);
            String str = this.$creationId;
            if (str == null) {
                str = "";
            }
            creativeMobEvent.appendParam("creation_id", str);
            return Unit.INSTANCE;
        }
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
    public void onFinish(EndResult result, PublishModel publishModel) {
        LiveModel liveModel;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        PublishCallback.DefaultImpls.onFinish(this, result, publishModel);
        BaseShortVideoContext editModel = publishModel.getEditModel();
        if (result instanceof C502410JgK) {
            mobForRetry(publishModel.getPublishType(), editModel, publishModel.getShootWay(), publishModel.isRetry());
            if (editModel instanceof VideoPublishEditModel) {
                liveModel = ((VideoPublishEditModel) editModel).livePublishModel;
            } else if (!(editModel instanceof CreationData)) {
                return;
            } else {
                liveModel = ((CreationData) editModel).getLiveModel();
            }
            if (liveModel != null && liveModel.getPublishChannel() == 2) {
                AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getBridgeService().getClass();
                LiveOuterService.LLLLLLIL().LJIILL();
                return;
            }
            return;
        }
        if (!(result instanceof C520050KKy) || publishModel.getPublishType() != 0) {
            return;
        }
        String creationId = editModel.getEditContextModel().getCreationId();
        if (!publishModel.isRetry()) {
            return;
        }
        CreativeMonitorExperiment.LJII("publish_retry_status", new AnonymousClass1(false, creationId));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }

    public final void mobForRetry(int i, Object mArgs, String mShootWay, boolean z) {
        Intrinsics.checkNotNullParameter(mArgs, "mArgs");
        Intrinsics.checkNotNullParameter(mShootWay, "mShootWay");
        if (i == 0) {
            if (mArgs instanceof VideoPublishEditModel) {
                String creationId = ((BaseShortVideoContext) mArgs).getEditContextModel().getCreationId();
                if (z) {
                    CreativeMonitorExperiment.LJII("publish_retry_status", new AnonymousClass1(true, creationId));
                    return;
                }
                return;
            }
            if (!(mArgs instanceof CreationData)) {
                return;
            }
            String creationId2 = ((BaseShortVideoContext) mArgs).getEditContextModel().getCreationId();
            if (!z) {
                return;
            }
            CreativeMonitorExperiment.LJII("publish_retry_status", new AnonymousClass1(true, creationId2));
        }
    }
}
