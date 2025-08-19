package com.bytedance.minigame.merge.cpapi.impl.handler.loading;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.load.WebGLLoadStateService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UpdateLoadingProgressHandler extends AbsGameAsyncApiHandler {
    public final String TAG;

    public static final class ParamParser {
        public boolean completed;
        public int progress;
        public String text;

        public final boolean getCompleted() {
            return this.completed;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final String getText() {
            return this.text;
        }

        public final void setCompleted(boolean z) {
            this.completed = z;
        }

        public final void setProgress(int i) {
            this.progress = i;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            Object param = apiInvokeInfo.getParam("text", String.class);
            if (param instanceof String) {
                this.text = (String) param;
            } else {
                this.text = null;
            }
            Object param2 = apiInvokeInfo.getParam("progress", Integer.TYPE);
            if (param2 instanceof Integer) {
                this.progress = ((Number) param2).intValue();
            } else {
                this.progress = 0;
            }
            Object param3 = apiInvokeInfo.getParam("completed", Boolean.TYPE);
            if (param3 instanceof Boolean) {
                this.completed = ((Boolean) param3).booleanValue();
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApi ");
        sb.append(apiInvokeInfo.getApiName());
        sb.append(", text: ");
        sb.append(paramParser.getText());
        sb.append(", progress: ");
        sb.append(paramParser.getProgress());
        sb.append(", completed: ");
        sb.append(paramParser.getCompleted());
        BdpLogger.d(str, StringBuilderCache.release(sb));
        WebGLLoadStateService webGLLoadStateService = (WebGLLoadStateService) getContext().getService(WebGLLoadStateService.class);
        if (paramParser.getCompleted()) {
            webGLLoadStateService.onGameLoadCompleted();
        } else {
            webGLLoadStateService.loadProgress(paramParser.getProgress());
        }
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateLoadingProgressHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "UpdateLoadingProgressHandler";
    }
}
