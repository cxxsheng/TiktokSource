package com.ss.android.ugc.aweme.api;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public interface IRelatedVideoActivityCallBack {

    public static final class DefaultImpls {
        public static void onAwemeChanged(IRelatedVideoActivityCallBack iRelatedVideoActivityCallBack, Aweme aweme, Aweme aweme2, String enterAid, float f) {
            Intrinsics.checkNotNullParameter(enterAid, "enterAid");
        }
    }

    void onAwemeChanged(Aweme aweme, Aweme aweme2, String str, float f);
}
