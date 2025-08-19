package com.ss.android.ugc.aweme.player.ab.abs;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.JsonElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("dataloader_mdl_extension_opts")
/* loaded from: classes.dex */
public final class DataLoaderMdlExtensionOptsExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<JsonElement>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.DataLoaderMdlExtensionOptsExp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonElement invoke() {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = DataLoaderMdlExtensionOptsExp.LIZ;
            return (JsonElement) aBManager.getValueSafely(true, "dataloader_mdl_extension_opts", 31744, JsonElement.class, null);
        }
    });
}
