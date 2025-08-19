package com.ss.android.ugc.aweme.story.shootvideo;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.story.shootvideo.IMShootUtils$launchStoryRecordActivityNew$1$1;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShootUtils$launchStoryRecordActivityNew$1$1 extends SimpleServiceLoadCallback {
    public final /* synthetic */ IExternalService LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ Activity LIZJ;
    public final /* synthetic */ Creation LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ long LJFF;

    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onLoad(AsyncAVService service, long j) {
        Intrinsics.checkNotNullParameter(service, "service");
        IComposerService iComposerServiceComposerService = this.LIZ.composerService();
        final String str = this.LJ;
        iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0JgG
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                if (Intrinsics.areEqual(str, "im_album")) {
                    return "ImAlbumEditFlowControl.CallbackTAG";
                }
                return "ImShootFlowControlUIEditor.CallbackTAG";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(String str2, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                if (z && flowPage == FlowPage.EDITOR && (iFlowResult instanceof ImEditFlowResult)) {
                    IMShootUtils$launchStoryRecordActivityNew$1$1 iMShootUtils$launchStoryRecordActivityNew$1$1 = this;
                    iMShootUtils$launchStoryRecordActivityNew$1$1.getClass();
                    ImEditOutData imEditOutData = ((ImEditFlowResult) iFlowResult).getImEditOutData();
                    if (imEditOutData != null) {
                        long j2 = iMShootUtils$launchStoryRecordActivityNew$1$1.LJFF;
                        if (imEditOutData.getImFinishActivity()) {
                            EventBusWrapper.post(imEditOutData);
                        }
                        IMEditUtils.LIZJ(imEditOutData, j2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("im_media onEditResult imEditOutData ");
                        sb.append(imEditOutData);
                        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
                    }
                }
            }
        });
        if (this.LIZIZ) {
            Activity activity = this.LIZJ;
            AlbumComposer album = this.LIZLLL.getAlbum();
            if (album == null) {
                album = CreationDslKt.album(AFLambdaS365S0000000_12.get$arr$(825));
            }
            EditorComposer infiniEditor = this.LIZLLL.getInfiniEditor();
            if (infiniEditor == null) {
                infiniEditor = CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(826));
            }
            IComposerService.DefaultImpls.startAIGCAlbum$default(iComposerServiceComposerService, activity, null, album, infiniEditor, this.LIZLLL.getPublish(), this.LIZLLL.getBizData(), this.LIZLLL.getFeatureConfig(), this.LIZLLL.getFlowConfig(), this.LIZLLL.getCallback(), 2, null);
            return;
        }
        Activity activity2 = this.LIZJ;
        CameraComposer camera = this.LIZLLL.getCamera();
        if (camera == null) {
            camera = CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(827));
        }
        IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activity2, camera, this.LIZLLL.getInfiniEditor(), this.LIZLLL.getPublish(), this.LIZLLL.getBizData(), null, this.LIZLLL.getFeatureConfig(), this.LIZLLL.getFlowConfig(), this.LIZLLL.getAlbum(), this.LIZLLL.getCallback(), 32, null);
    }

    public IMShootUtils$launchStoryRecordActivityNew$1$1(IExternalService iExternalService, boolean z, Activity activity, Creation creation, String str, long j) {
        this.LIZ = iExternalService;
        this.LIZIZ = z;
        this.LIZJ = activity;
        this.LIZLLL = creation;
        this.LJ = str;
        this.LJFF = j;
    }
}
