package com.ss.android.ugc.aweme.hamlet.impl.publisher;

import java.io.Serializable;

/* loaded from: classes5.dex */
public final class HamletPublishTask implements Serializable {
    public final IHamletPublishCallback callback;
    public FinishModel finishModel;
    public ProgressModel progressModel;
    public StageUpdateModel stageUpdateModel;
    public StartModel startModel;

    public final IHamletPublishCallback getCallback() {
        return this.callback;
    }

    public final FinishModel getFinishModel() {
        return this.finishModel;
    }

    public final ProgressModel getProgressModel() {
        return this.progressModel;
    }

    public final StageUpdateModel getStageUpdateModel() {
        return this.stageUpdateModel;
    }

    public final StartModel getStartModel() {
        return this.startModel;
    }

    public HamletPublishTask(IHamletPublishCallback iHamletPublishCallback) {
        this.callback = iHamletPublishCallback;
    }

    public final void setFinishModel(FinishModel finishModel) {
        if (finishModel == null) {
            return;
        }
        IHamletPublishCallback iHamletPublishCallback = this.callback;
        if (iHamletPublishCallback != null) {
            iHamletPublishCallback.onFinish(finishModel.getResult());
        }
        this.finishModel = finishModel;
    }

    public final void setProgressModel(ProgressModel progressModel) {
        if (progressModel == null) {
            return;
        }
        IHamletPublishCallback iHamletPublishCallback = this.callback;
        if (iHamletPublishCallback != null) {
            iHamletPublishCallback.onProgress(progressModel.getProgress());
        }
        this.progressModel = progressModel;
    }

    public final void setStageUpdateModel(StageUpdateModel stageUpdateModel) {
        if (stageUpdateModel == null) {
            return;
        }
        IHamletPublishCallback iHamletPublishCallback = this.callback;
        if (iHamletPublishCallback != null) {
            iHamletPublishCallback.onStageUpdate(stageUpdateModel.getStage(), stageUpdateModel.getState());
        }
        this.stageUpdateModel = stageUpdateModel;
    }

    public final void setStartModel(StartModel startModel) {
        if (startModel == null) {
            return;
        }
        IHamletPublishCallback iHamletPublishCallback = this.callback;
        if (iHamletPublishCallback != null) {
            iHamletPublishCallback.onStart(startModel.getCreationId());
        }
        this.startModel = startModel;
    }
}
