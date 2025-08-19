package com.tt.miniapp.view.webcore;

import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class WebViewStatus {
    public final Status htmlLoading = new Status(0, "loading page-frame.html");
    public final Status htmlReady = new Status(1, "page-frame.html ready");
    public final Status v8PipeSetting = new Status(2, "setting webId");
    public final Status v8PipeReady = new Status(3, "webId ready");
    public final Status industryLoading = new Status(4, "industry loading");
    public final Status industryReady = new Status(5, "industry ready");
    public final Status pageFrameLoading = new Status(6, "loading page_frame.js");
    public final Status pageFrameLoaded = new Status(7, "loaded page_frame.js");
    public final Status pageFrameReady = new Status(8, "page_frame.js ready");
    public final Status pathFrameLoading = new Status(9, "loading path_frame.js");
    public final Status pathFrameLoaded = new Status(10, "loaded path_frame.js");
    public final Status pathFrameReady = new Status(11, "path_frame.js ready");

    public static final class Status {
        public final int level;
        public final String name;
        public PuppetValue<ErrorCodeEvent> suspend;
        public long timestamp;

        public String toString() {
            return this.name;
        }

        public final int compareTo(Status other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.compare(this.level, other.level);
        }

        public Status(int i, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.level = i;
            this.name = name;
            this.timestamp = -1L;
        }
    }

    public final void reset() {
        this.htmlLoading.suspend = null;
        this.htmlReady.suspend = null;
        this.v8PipeSetting.suspend = null;
        this.v8PipeReady.suspend = null;
        this.pageFrameLoading.suspend = null;
        this.pageFrameReady.suspend = null;
        this.pathFrameLoading.suspend = null;
        this.pathFrameReady.suspend = null;
    }
}
