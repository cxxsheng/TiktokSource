package com.ss.android.ugc.aweme.local_test.services;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public interface UgDebugTextButtonViewProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public static final class DefaultImpls {
        public static String entry(UgDebugTextButtonViewProvider ugDebugTextButtonViewProvider) {
            return "";
        }
    }

    Function0<Unit> btnClickAction();

    String btnText();

    String debugTitle();

    String entry();

    String infoText();
}
