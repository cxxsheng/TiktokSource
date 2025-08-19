package com.ss.android.ugc.aweme.shortvideo;

/* loaded from: classes11.dex */
public class SynthetiseException extends RuntimeException {
    public int errorCode;
    public SynthetiseResult result;

    public SynthetiseResult getResult() {
        return this.result;
    }

    public int getCode() {
        SynthetiseResult synthetiseResult = this.result;
        if (synthetiseResult != null) {
            return synthetiseResult.ret;
        }
        return this.errorCode;
    }

    public SynthetiseException(String str, int i) {
        super(str);
        this.errorCode = i;
    }

    public SynthetiseException(Throwable th, SynthetiseResult synthetiseResult) {
        super(th);
        this.errorCode = 10038;
        this.result = synthetiseResult;
    }

    public SynthetiseException(Exception exc, SynthetiseResult synthetiseResult) {
        super(exc);
        this.errorCode = 10038;
        this.result = synthetiseResult;
    }

    public SynthetiseException(String str, SynthetiseResult synthetiseResult) {
        super(str);
        this.errorCode = 10038;
        this.result = synthetiseResult;
    }
}
