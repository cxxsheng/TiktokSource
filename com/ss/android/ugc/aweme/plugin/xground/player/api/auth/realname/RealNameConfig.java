package com.ss.android.ugc.aweme.plugin.xground.player.api.auth.realname;

import com.ss.android.ugc.aweme.plugin.xground.player.api.auth.AuthSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class RealNameConfig {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public AuthSource LIZLLL;
    public String LJ;
    public final String LJFF;
    public String LJI;
    public final String LJII;

    public RealNameConfig() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public final AuthSource getAuthSource() {
        return this.LIZLLL;
    }

    public final String getClientKey() {
        return this.LIZ;
    }

    public final String getMessage() {
        return this.LJFF;
    }

    public final String getNegativeButtonText() {
        return this.LJI;
    }

    public final String getPositiveButtonText() {
        return this.LJII;
    }

    public final String getRealNameAgreementText() {
        return this.LIZIZ;
    }

    public final String getRealNameAgreementUrl() {
        return this.LIZJ;
    }

    public final String getTitle() {
        return this.LJ;
    }

    public final void setNegativeButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public RealNameConfig(String clientKey, String realNameAgreementText, String realNameAgreementUrl, AuthSource authSource, String title, String message, String negativeButtonText, String positiveButtonText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        clientKey = (i & 1) != 0 ? "" : clientKey;
        realNameAgreementText = (i & 2) != 0 ? "" : realNameAgreementText;
        realNameAgreementUrl = (i & 4) != 0 ? "" : realNameAgreementUrl;
        authSource = (i & 8) != 0 ? AuthSource.DEFAULT : authSource;
        title = (i & 16) != 0 ? "" : title;
        message = (i & 32) != 0 ? "" : message;
        negativeButtonText = (i & 64) != 0 ? "" : negativeButtonText;
        positiveButtonText = (i & 128) != 0 ? "" : positiveButtonText;
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(realNameAgreementText, "realNameAgreementText");
        Intrinsics.checkNotNullParameter(realNameAgreementUrl, "realNameAgreementUrl");
        Intrinsics.checkNotNullParameter(authSource, "authSource");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(negativeButtonText, "negativeButtonText");
        Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
        this.LIZ = clientKey;
        this.LIZIZ = realNameAgreementText;
        this.LIZJ = realNameAgreementUrl;
        this.LIZLLL = authSource;
        this.LJ = title;
        this.LJFF = message;
        this.LJI = negativeButtonText;
        this.LJII = positiveButtonText;
    }
}
