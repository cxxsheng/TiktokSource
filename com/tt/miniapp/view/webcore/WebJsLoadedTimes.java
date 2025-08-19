package com.tt.miniapp.view.webcore;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.view.webcore.WebJsFileType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WebJsLoadedTimes {
    public final ConcurrentHashMap<WebJsFileType, WebJsFileResult> loadWebJsResult;

    public final long htmlFinish() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.Html.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getFinishTimeMillis();
        }
        return -1L;
    }

    public final long htmlLoaded() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.Html.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileLoadedTimeMillis;
        }
        return -1L;
    }

    public final long htmlStart() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.Html.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getTriggerTimeMillis();
        }
        return -1L;
    }

    public final long industrySdkEval() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.IndustrySdk.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileEvalTimeMillis;
        }
        return -1L;
    }

    public final long industrySdkFinish() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.IndustrySdk.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getFinishTimeMillis();
        }
        return -1L;
    }

    public final long industrySdkLoaded() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.IndustrySdk.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileLoadedTimeMillis;
        }
        return -1L;
    }

    public final long industrySdkRun() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.IndustrySdk.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.runJsTimeMillis;
        }
        return -1L;
    }

    public final long industrySdkStart() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.IndustrySdk.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getTriggerTimeMillis();
        }
        return -1L;
    }

    public final long msgPortFinish() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.MsgPort.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getFinishTimeMillis();
        }
        return -1L;
    }

    public final long msgPortLoaded() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.MsgPort.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileLoadedTimeMillis;
        }
        return -1L;
    }

    public final long msgPortStart() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.MsgPort.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getTriggerTimeMillis();
        }
        return -1L;
    }

    public final long pageFrameEval() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PageFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileEvalTimeMillis;
        }
        return -1L;
    }

    public final long pageFrameFinish() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PageFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getFinishTimeMillis();
        }
        return -1L;
    }

    public final long pageFrameLoaded() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PageFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileLoadedTimeMillis;
        }
        return -1L;
    }

    public final long pageFrameRun() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PageFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.runJsTimeMillis;
        }
        return -1L;
    }

    public final long pageFrameStart() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PageFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getTriggerTimeMillis();
        }
        return -1L;
    }

    public final long pathFrameEval() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PathFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileEvalTimeMillis;
        }
        return -1L;
    }

    public final long pathFrameFinish() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PathFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getFinishTimeMillis();
        }
        return -1L;
    }

    public final long pathFrameLoaded() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PathFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.fileLoadedTimeMillis;
        }
        return -1L;
    }

    public final long pathFrameRun() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PathFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.runJsTimeMillis;
        }
        return -1L;
    }

    public final long pathFrameStart() {
        WebJsFileResult webJsFileResult = this.loadWebJsResult.get(WebJsFileType.PathFrame.INSTANCE);
        if (webJsFileResult != null) {
            return webJsFileResult.getTriggerTimeMillis();
        }
        return -1L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("htmlStart:");
        sb.append(htmlStart());
        sb.append(",htmlLoaded:");
        sb.append(htmlLoaded());
        sb.append(",htmlFinish:");
        sb.append(htmlFinish());
        sb.append(",pageFrameStart:");
        sb.append(pageFrameStart());
        sb.append(",pageFrameLoaded:");
        sb.append(pageFrameLoaded());
        sb.append(",pageFrameFinish:");
        sb.append(pageFrameFinish());
        sb.append(",pathFrameStart:");
        sb.append(pathFrameStart());
        sb.append(",pathFrameLoaded:");
        sb.append(pathFrameLoaded());
        sb.append(",pathFrameFinish:");
        sb.append(pathFrameFinish());
        return StringBuilderCache.release(sb);
    }

    public WebJsLoadedTimes(ConcurrentHashMap<WebJsFileType, WebJsFileResult> loadWebJsResult) {
        Intrinsics.checkNotNullParameter(loadWebJsResult, "loadWebJsResult");
        this.loadWebJsResult = loadWebJsResult;
    }
}
