package com.tt.miniapp.reader.model.custom_view.page;

import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface PageElement {
    int getConditionId();

    Type getContentType();

    String getElementId();

    int getPaddingBottom();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingTop();

    int getPriority();

    String getRaw();

    JSONObject getViewParam();

    public enum Type {
        FLOW_AD("flowAd"),
        DIAGNOSIS("diagnosis"),
        LYNX_VIEW("lynxView");

        public final String key;

        public final String getKey() {
            return this.key;
        }

        Type(String str) {
            this.key = str;
        }
    }
}
