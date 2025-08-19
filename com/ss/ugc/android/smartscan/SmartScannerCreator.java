package com.ss.ugc.android.smartscan;

import android.content.Context;
import com.ss.ugc.android.smartscan.jni.SmartScanner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public final class SmartScannerCreator {
    public static final Companion Companion = new Companion();

    static {
        SmartScanLibraryLoader.INSTANCE.loadLibrary();
    }

    public static final class Companion {
        public final SmartScanner create(SmartScannerBuilder smartScannerBuilder) {
            return smartScannerBuilder.build();
        }

        public final SmartScanner create(Context context, Function1<? super SmartScannerBuilder, Unit> function1) {
            SmartScannerBuilder smartScannerBuilder = new SmartScannerBuilder(context);
            function1.invoke(smartScannerBuilder);
            return smartScannerBuilder.build();
        }
    }
}
