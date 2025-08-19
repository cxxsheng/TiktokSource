package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview;

import X.C0U1U;
import X.InterfaceC383470Ety;
import X.InterfaceC769530U0m;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public interface PreviewApiComponent extends InterfaceC383470Ety {
    MutableLiveData Bv0();

    void Fv0(Function1<? super Bitmap, Unit> function1);

    void MX(Bitmap bitmap);

    void O30(RectF rectF, boolean z);

    RectF PS();

    void Tq(Bitmap bitmap);

    void Uh0(String str, String str2, List list, Function1 function1, boolean z);

    MutableLiveData Yc();

    int Ym0();

    List<Float> Zr();

    void cc0();

    void gN(boolean z);

    void i00();

    MutableLiveData lN0();

    InterfaceC769530U0m lx();

    C0U1U pc1();

    void rA(int i, int i2);

    float[] xC();

    void xG();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExecuteTemplateResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExecuteTemplateResult[] $VALUES;
        public static final ExecuteTemplateResult FAILED;
        public static final ExecuteTemplateResult SUCCESS;
        public static final ExecuteTemplateResult SUCCESS_CACHE;
        public static final ExecuteTemplateResult USER_CANCEL;

        public static EnumEntries<ExecuteTemplateResult> getEntries() {
            return $ENTRIES;
        }

        public static ExecuteTemplateResult[] values() {
            return (ExecuteTemplateResult[]) $VALUES.clone();
        }

        static {
            ExecuteTemplateResult executeTemplateResult = new ExecuteTemplateResult("SUCCESS", 0);
            SUCCESS = executeTemplateResult;
            ExecuteTemplateResult executeTemplateResult2 = new ExecuteTemplateResult("SUCCESS_CACHE", 1);
            SUCCESS_CACHE = executeTemplateResult2;
            ExecuteTemplateResult executeTemplateResult3 = new ExecuteTemplateResult("FAILED", 2);
            FAILED = executeTemplateResult3;
            ExecuteTemplateResult executeTemplateResult4 = new ExecuteTemplateResult("USER_CANCEL", 3);
            USER_CANCEL = executeTemplateResult4;
            ExecuteTemplateResult[] executeTemplateResultArr = {executeTemplateResult, executeTemplateResult2, executeTemplateResult3, executeTemplateResult4};
            $VALUES = executeTemplateResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(executeTemplateResultArr);
        }

        public static ExecuteTemplateResult valueOf(String str) {
            return (ExecuteTemplateResult) Enum.valueOf(ExecuteTemplateResult.class, str);
        }

        public ExecuteTemplateResult(String str, int i) {
        }
    }
}
