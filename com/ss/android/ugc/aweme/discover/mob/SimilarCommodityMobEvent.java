package com.ss.android.ugc.aweme.discover.mob;

import X.AnonymousClass0147;
import X.C8398039t;
import X.InterfaceC1992507kW;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SimilarCommodityMobEvent {
    public static final /* synthetic */ int LIZ = 0;

    public static final class AuthorGuideDialogClick extends EcSearchBaseMobEvent<AuthorGuideDialogClick> {
        public AuthorGuideDialogClick() {
            super("search_similar_product_notice_click");
        }
    }

    public static final class AuthorGuideDialogShow extends EcSearchBaseMobEvent<AuthorGuideDialogShow> {
        public AuthorGuideDialogShow() {
            super("search_similar_product_notice_show");
        }
    }

    public static void LIZ(String buttonFor) {
        String str;
        Intrinsics.checkNotNullParameter(buttonFor, "buttonFor");
        AuthorGuideDialogClick authorGuideDialogClick = new AuthorGuideDialogClick();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        authorGuideDialogClick.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", c8398039t);
        if (AnonymousClass0147.LIZ()) {
            str = "open";
        } else {
            str = "close";
        }
        authorGuideDialogClick.LJ("status", str, c8398039t);
        authorGuideDialogClick.LJ("button_for", buttonFor, c8398039t);
        authorGuideDialogClick.post();
    }
}
