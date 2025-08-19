package com.ss.android.ugc.nimbleworker.runtime;

import com.ss.android.ugc.aweme.application.AwemeBootFinishBootProvider;
import com.ss.android.ugc.nimbleworker.stage.IStage;

/* loaded from: classes21.dex */
public class RuntimeStageFactory {

    public static final class InstanceHolder {
        public static final RuntimeStageFactory instance = new RuntimeStageFactory();
    }

    public static RuntimeStageFactory getInstance() {
        return InstanceHolder.instance;
    }

    public RuntimeStageFactory() {
    }

    public IStage getStage(String str) {
        if ("BOOT_FINISH_FOR_PROCESS".equals(str)) {
            return new AwemeBootFinishBootProvider();
        }
        return null;
    }
}
