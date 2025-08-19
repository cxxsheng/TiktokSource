package com.bytedance.ug.sdk.luckydog.api.window;

/* loaded from: classes37.dex */
public final class LuckyDialogConstants {
    public static final LuckyDialogConstants INSTANCE = new LuckyDialogConstants();

    public enum PopupStatus {
        RECEIVE("receive"),
        ENQUEUE("enqueue"),
        DEQUEUE("dequeue"),
        SHOW("show");

        public String status;

        public final String getStatus() {
            return this.status;
        }

        public final void setStatus(String str) {
            this.status = str;
        }

        PopupStatus(String str) {
            this.status = str;
        }
    }

    public enum PopupType {
        CLOD_POP("冷启动弹窗"),
        DYNAMIC_POP("机动弹窗"),
        POLLING_POP("全局弹窗"),
        LOW_POPS("低版本升级弹窗"),
        RETRY_POP("lynx弹窗展示失败重试"),
        FEEDBACK_POP("任务完成反馈弹窗"),
        RESOURCE_POP("承接弹窗"),
        REMOVE_POP("阻断弹窗");

        public String type;

        public final String getType() {
            return this.type;
        }

        public final void setType(String str) {
            this.type = str;
        }

        PopupType(String str) {
            this.type = str;
        }
    }
}
