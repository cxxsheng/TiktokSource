package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("ckresource_enable_ttdownloader")
/* loaded from: classes37.dex */
public final class CKResourceEnableTTDownloader {

    @Group("don't use")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "use ck downloader")
    public static final boolean ENABLED = true;
    public static final CKResourceEnableTTDownloader INSTANCE = new CKResourceEnableTTDownloader();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(597));

    @JvmStatic
    public static final boolean isEnabled() {
        return INSTANCE.getEnable();
    }

    private final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
