package com.ss.android.ugc.aweme.imgtemplate;

import X.C0U52;
import X.C0U5X;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public interface TemplateListCallback {
    void LIZ(boolean z);

    void LIZIZ(C0U52 c0u52, C0U5X c0u5x);

    void LIZJ(Function1<? super TemplateResult, Unit> function1);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TemplateResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TemplateResult[] $VALUES;
        public static final TemplateResult FAILED;
        public static final TemplateResult SUCCESS;
        public static final TemplateResult USER_CANCEL;

        public static EnumEntries<TemplateResult> getEntries() {
            return $ENTRIES;
        }

        public static TemplateResult[] values() {
            return (TemplateResult[]) $VALUES.clone();
        }

        static {
            TemplateResult templateResult = new TemplateResult("SUCCESS", 0);
            SUCCESS = templateResult;
            TemplateResult templateResult2 = new TemplateResult("FAILED", 1);
            FAILED = templateResult2;
            TemplateResult templateResult3 = new TemplateResult("USER_CANCEL", 2);
            USER_CANCEL = templateResult3;
            TemplateResult[] templateResultArr = {templateResult, templateResult2, templateResult3};
            $VALUES = templateResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(templateResultArr);
        }

        public static TemplateResult valueOf(String str) {
            return (TemplateResult) Enum.valueOf(TemplateResult.class, str);
        }

        public TemplateResult(String str, int i) {
        }
    }
}
