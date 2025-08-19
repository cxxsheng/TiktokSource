package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C965710b82;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_media_video_progress_config")
/* loaded from: classes17.dex */
public final class ImMediaVideoProgressSetting {

    @Group(isDefault = true)
    public static final C965710b82 LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(1000L, 10L);
        linkedHashMap.put(Long.valueOf(PageSessionHandleDelay.DEFAULT), 20L);
        linkedHashMap.put(7000L, 80L);
        linkedHashMap.put(Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT), 100L);
        LIZ = new C965710b82(linkedHashMap);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(690));
    }
}
