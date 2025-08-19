package com.ss.android.ugc.aweme.wavepublish.infini.compile;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("tools_vq_compile_image_heif_saveLocal_blacklist")
/* loaded from: classes11.dex */
public final class ToolsCompileImageHeifSaveLocalBlacklist {

    @Group(isDefault = true, value = "名单")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("eccs_camera", "eccs_album");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(788));
}
