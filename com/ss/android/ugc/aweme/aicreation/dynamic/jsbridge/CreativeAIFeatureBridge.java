package com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge;

import X.C1875400ynH;
import X.C1875410ynI;
import X.C1875420ynJ;
import X.InterfaceC1875020ymf;
import android.content.Context;
import com.bytedance.vmsdk.jsbridge.JSModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CreativeAIFeatureBridge extends JSModule {
    public static final C1875410ynI Companion = new Object() { // from class: X.0ynI
    };
    public static final String NAME = "CreativeAIEnhance";
    public InterfaceC1875020ymf algorithmListener;
    public final Lazy featureManager$delegate;
    public List<String> filePaths;
    public int minSide;
    public final Object param;

    public final Object getParam() {
        return this.param;
    }

    private final C1875420ynJ getFeatureManager() {
        return (C1875420ynJ) this.featureManager$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x017f  */
    @com.bytedance.vmsdk.jsbridge.JSMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runAlgorithms(com.bytedance.vmsdk.jsbridge.utils.ReadableArray r27) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeAIFeatureBridge.runAlgorithms(com.bytedance.vmsdk.jsbridge.utils.ReadableArray):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeAIFeatureBridge(Context context, Object param) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeAIFeatureBridge.Input");
        this.filePaths = ((C1875400ynH) param).LIZ;
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeAIFeatureBridge.Input");
        this.minSide = ((C1875400ynH) param).LIZIZ;
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeAIFeatureBridge.Input");
        this.algorithmListener = ((C1875400ynH) param).LIZJ;
        this.featureManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(410));
    }
}
