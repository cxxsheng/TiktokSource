package com.tt.miniapp.debug.network;

/* loaded from: classes43.dex */
public class ResourceTypeHelper {
    public static final MimeMatcher<ResourceType> mMimeMatcher;

    public enum ResourceType {
        DOCUMENT("Document"),
        STYLESHEET("Stylesheet"),
        IMAGE("Image"),
        FONT("Font"),
        SCRIPT("Script"),
        XHR("XHR"),
        WEBSOCKET("WebSocket"),
        OTHER("Other");

        public final String mProtocolValue;

        public String getProtocolValue() {
            return this.mProtocolValue;
        }

        ResourceType(String str) {
            this.mProtocolValue = str;
        }
    }

    static {
        MimeMatcher<ResourceType> mimeMatcher = new MimeMatcher<>();
        mMimeMatcher = mimeMatcher;
        mimeMatcher.addRule("text/css", ResourceType.STYLESHEET);
        mimeMatcher.addRule("image/*", ResourceType.IMAGE);
        mimeMatcher.addRule("application/x-javascript", ResourceType.SCRIPT);
        ResourceType resourceType = ResourceType.XHR;
        mimeMatcher.addRule("text/javascript", resourceType);
        mimeMatcher.addRule("application/json", resourceType);
        mimeMatcher.addRule("text/*", ResourceType.DOCUMENT);
        mimeMatcher.addRule("*", ResourceType.OTHER);
    }

    public static String stripContentExtras(String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf >= 0) {
            return str.substring(0, iIndexOf);
        }
        return str;
    }

    public static ResourceType determineResourceType(String str) {
        if (str != null && !str.isEmpty()) {
            return mMimeMatcher.match(stripContentExtras(str));
        }
        return ResourceType.OTHER;
    }
}
