package com.bytedance.ug.sdk.luckydog.api.task;

import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseActionTaskExecutor {
    public ActionTaskModel LIZ;

    public void beforeOpenTargetPage(ActionTaskModel actionTaskModel) {
    }

    public abstract String getTaskType();

    public abstract boolean isUnique();

    public abstract boolean needPersistence();

    public void onClearExpiredCache(ActionTaskModel actionTaskModel, Integer num) {
    }

    public void onNewTaskIgnoredByIdConflict(ActionTaskModel actionTaskModel) {
    }

    public void onNewTaskIgnoredByUniqueConflict(ActionTaskModel actionTaskModel) {
    }

    public abstract void pause();

    public abstract void stop();

    public boolean stopOldWhenGlobalTaskIdConflict() {
        return false;
    }

    public boolean stopOldWhenUniqueConflict() {
        return true;
    }

    public final ActionTaskModel getSelfActionModel() {
        ActionTaskModel actionTaskModel = this.LIZ;
        if (actionTaskModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfActionModel");
        }
        return actionTaskModel;
    }

    public final void setSelfActionModel(ActionTaskModel actionTaskModel) {
        this.LIZ = actionTaskModel;
    }

    public void execute(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) {
        this.LIZ = actionTaskModel;
    }

    public void resume(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) {
        this.LIZ = actionTaskModel;
    }
}
