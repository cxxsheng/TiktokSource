package com.ss.android.ugc.aweme.local_test.services;

/* loaded from: classes50.dex */
public interface UgDebugTextInfoViewProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public static final class DefaultImpls {
        public static String entry(UgDebugTextInfoViewProvider ugDebugTextInfoViewProvider) {
            return "";
        }
    }

    String debugTitle();

    String entry();

    String infoText();
}
