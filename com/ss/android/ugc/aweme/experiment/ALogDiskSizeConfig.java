package com.ss.android.ugc.aweme.experiment;

import X.AbstractC392601Xt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("alog_disk_size_config_mb")
/* loaded from: classes.dex */
public final class ALogDiskSizeConfig extends AbstractC392601Xt {
    public static final ALogDiskSizeConfig LIZ = new ALogDiskSizeConfig();

    @Group(isDefault = true, value = "默认")
    public static final int LIZIZ = -1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ALogDiskSizeConfig$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ALogDiskSizeConfig$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (ALogDiskSizeConfig.LIZ.getValue().intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "alog_disk_size_config_mb";
    }

    @Override // X.AbstractC392601Xt, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final /* bridge */ /* synthetic */ Integer getDefValue() {
        return getDefValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC392601Xt, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer getDefValue() {
        return Integer.valueOf(LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "alog_disk_size_config_mb", 31744, -1));
    }
}
