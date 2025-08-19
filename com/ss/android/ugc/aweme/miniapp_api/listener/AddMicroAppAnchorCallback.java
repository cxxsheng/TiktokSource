package com.ss.android.ugc.aweme.miniapp_api.listener;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface AddMicroAppAnchorCallback {
    void onFail(ErrorNo errorNo, JSONObject jSONObject);

    void onSuccess();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ErrorNo {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorNo[] $VALUES;
        public final int value;
        public static final ErrorNo USER_HAS_NO_PERMISSION = new ErrorNo("USER_HAS_NO_PERMISSION", 0, 12014);
        public static final ErrorNo OTHER = new ErrorNo("OTHER", 1, -1);

        public static final /* synthetic */ ErrorNo[] $values() {
            return new ErrorNo[]{USER_HAS_NO_PERMISSION, OTHER};
        }

        public static EnumEntries<ErrorNo> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ErrorNo[] values() {
            return (ErrorNo[]) $VALUES.clone();
        }

        static {
            ErrorNo[] errorNoArr$values = $values();
            $VALUES = errorNoArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(errorNoArr$values);
        }

        public static ErrorNo valueOf(String str) {
            return (ErrorNo) Enum.valueOf(ErrorNo.class, str);
        }

        public ErrorNo(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void onFail$default(AddMicroAppAnchorCallback addMicroAppAnchorCallback, ErrorNo errorNo, JSONObject jSONObject, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    errorNo = ErrorNo.OTHER;
                }
                if ((i & 2) != 0) {
                    jSONObject = null;
                }
                addMicroAppAnchorCallback.onFail(errorNo, jSONObject);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFail");
        }
    }
}
