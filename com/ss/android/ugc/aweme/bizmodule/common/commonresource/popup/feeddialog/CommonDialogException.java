package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import X.C781310Ue6;
import java.util.Map;

/* loaded from: classes17.dex */
public final class CommonDialogException extends Throwable {
    public String errorCode;
    public String errorMessage;
    public Map<String, String> extra;
    public C781310Ue6 nearbyPopupInfo;

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final C781310Ue6 getNearbyPopupInfo() {
        return this.nearbyPopupInfo;
    }

    public final void setErrorCode(String str) {
        this.errorCode = str;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setNearbyPopupInfo(C781310Ue6 c781310Ue6) {
        this.nearbyPopupInfo = c781310Ue6;
    }

    public CommonDialogException(String str, String str2, C781310Ue6 c781310Ue6, Map<String, String> map) {
        super(str2);
        this.errorCode = str;
        this.errorMessage = str2;
        this.nearbyPopupInfo = c781310Ue6;
        this.extra = map;
    }
}
