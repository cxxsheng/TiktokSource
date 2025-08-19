package com.ss.android.ugc.aweme.teen.profile.editprofile.utils;

import X.C540380L1d;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UrlModelWrap implements Serializable {
    public static final C540380L1d Companion = new Object() { // from class: X.0L1d
    };
    public int position;
    public UrlModel urlModel;

    public final int getPosition() {
        return this.position;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public UrlModelWrap(int i, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.position = i;
        this.urlModel = urlModel;
    }
}
