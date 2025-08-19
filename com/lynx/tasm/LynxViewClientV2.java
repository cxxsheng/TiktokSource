package com.lynx.tasm;

import com.lynx.tasm.performance.performanceobserver.PerformanceEntry;

/* loaded from: classes26.dex */
public class LynxViewClientV2 {

    /* loaded from: classes42.dex */
    public static class LynxPipelineInfo {
        public int pipelineOrigin;
        public final String url;

        public enum LynxPipelineOrigin {
            LYNX_FIRST_SCREEN(1),
            LYNX_RELOAD(2);

            public final int origin;

            public int getValue() {
                return this.origin;
            }

            LynxPipelineOrigin(int i) {
                this.origin = i;
            }
        }

        public String getUrl() {
            return this.url;
        }

        public boolean isFromFirstScreen() {
            if ((this.pipelineOrigin & LynxPipelineOrigin.LYNX_FIRST_SCREEN.getValue()) > 0) {
                return true;
            }
            return false;
        }

        public boolean isFromReload() {
            if ((this.pipelineOrigin & LynxPipelineOrigin.LYNX_RELOAD.getValue()) > 0) {
                return true;
            }
            return false;
        }

        public LynxPipelineInfo(String str) {
            this.url = str;
        }

        public void addPipelineOrigin(LynxPipelineOrigin lynxPipelineOrigin) {
            this.pipelineOrigin = lynxPipelineOrigin.getValue() | this.pipelineOrigin;
        }
    }

    public void onPageStarted(LynxView lynxView, LynxPipelineInfo lynxPipelineInfo) {
    }

    public void onPerformanceEvent(PerformanceEntry performanceEntry) {
    }
}
