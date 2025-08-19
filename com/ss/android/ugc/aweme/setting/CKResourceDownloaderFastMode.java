package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("ckresource_downloader_fast_mode")
/* loaded from: classes47.dex */
public final class CKResourceDownloaderFastMode {
    public static final CKResourceDownloaderFastMode INSTANCE = new CKResourceDownloaderFastMode();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final CKResourceDownloaderFastModeConfig f55default = new CKResourceDownloaderFastModeConfig();
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(442));

    public final CKResourceDownloaderFastModeConfig getDefault() {
        return f55default;
    }

    public final CKResourceDownloaderFastModeConfig getConfig() {
        return (CKResourceDownloaderFastModeConfig) config$delegate.getValue();
    }
}
