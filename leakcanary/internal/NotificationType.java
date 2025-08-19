package leakcanary.internal;

/* loaded from: classes3.dex */
public enum NotificationType {
    LEAKCANARY_LOW("LeakCanary Low Priority", 2),
    LEAKCANARY_RESULT("LeakCanary Result", 3);

    public final int importance;
    public final String nameStr;

    public final int getImportance() {
        return this.importance;
    }

    public final String getNameStr() {
        return this.nameStr;
    }

    NotificationType(String str, int i) {
        this.nameStr = str;
        this.importance = i;
    }
}
