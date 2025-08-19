package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.C1056160dTv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.EvaluationContent;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EvaluationExtraConfig implements Serializable {
    public static final C1056160dTv Companion = new Object() { // from class: X.0dTv
    };
    public final int buttonStyle;
    public EvaluationContent evaluationContent;
    public final String textEmptyToast;

    public final EvaluationExtraConfig copy(String str, int i, EvaluationContent evaluationContent) {
        return new EvaluationExtraConfig(str, i, evaluationContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EvaluationExtraConfig)) {
            return false;
        }
        EvaluationExtraConfig evaluationExtraConfig = (EvaluationExtraConfig) obj;
        return Intrinsics.areEqual(this.textEmptyToast, evaluationExtraConfig.textEmptyToast) && this.buttonStyle == evaluationExtraConfig.buttonStyle && Intrinsics.areEqual(this.evaluationContent, evaluationExtraConfig.evaluationContent);
    }

    public int hashCode() {
        String str = this.textEmptyToast;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.buttonStyle) * 31;
        EvaluationContent evaluationContent = this.evaluationContent;
        return iHashCode + (evaluationContent != null ? evaluationContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluationExtraConfig(textEmptyToast=");
        sb.append(this.textEmptyToast);
        sb.append(", buttonStyle=");
        sb.append(this.buttonStyle);
        sb.append(", evaluationContent=");
        sb.append(this.evaluationContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getButtonStyle() {
        return this.buttonStyle;
    }

    public final EvaluationContent getEvaluationContent() {
        return this.evaluationContent;
    }

    public final String getTextEmptyToast() {
        return this.textEmptyToast;
    }

    public EvaluationExtraConfig() {
        this(null, 0, null);
    }

    public final void setEvaluationContent(EvaluationContent evaluationContent) {
        this.evaluationContent = evaluationContent;
    }

    public EvaluationExtraConfig(String str, int i, EvaluationContent evaluationContent) {
        this.textEmptyToast = str;
        this.buttonStyle = i;
        this.evaluationContent = evaluationContent;
    }
}
