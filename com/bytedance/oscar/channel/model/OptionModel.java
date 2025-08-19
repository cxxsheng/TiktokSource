package com.bytedance.oscar.channel.model;

/* loaded from: classes14.dex */
public final class OptionModel {
    public Data data;
    public int delay;
    public boolean isHistory;
    public String operationType = "";
    public double timestamp;

    public static final class Data {
        public int actionId;
        public boolean duplicate;
        public int id;
        public String resourceName;
        public String text;

        public final int getActionId() {
            return this.actionId;
        }

        public final boolean getDuplicate() {
            return this.duplicate;
        }

        public final int getId() {
            return this.id;
        }

        public final String getResourceName() {
            return this.resourceName;
        }

        public final String getText() {
            return this.text;
        }

        public final void setActionId(int i) {
            this.actionId = i;
        }

        public final void setDuplicate(boolean z) {
            this.duplicate = z;
        }

        public final void setId(int i) {
            this.id = i;
        }

        public final void setResourceName(String str) {
            this.resourceName = str;
        }

        public final void setText(String str) {
            this.text = str;
        }
    }

    public final Data getData() {
        return this.data;
    }

    public final int getDelay() {
        return this.delay;
    }

    public final String getOperationType() {
        return this.operationType;
    }

    public final double getTimestamp() {
        return this.timestamp;
    }

    public final boolean isHistory() {
        return this.isHistory;
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setDelay(int i) {
        this.delay = i;
    }

    public final void setHistory(boolean z) {
        this.isHistory = z;
    }

    public final void setOperationType(String str) {
        this.operationType = str;
    }

    public final void setTimestamp(double d) {
        this.timestamp = d;
    }
}
