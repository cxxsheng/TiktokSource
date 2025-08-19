package com.ss.android.ugc.aweme.update.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("update_jump_install_toast_text_ab")
/* loaded from: classes.dex */
public final class UpdateJumpInstallSaveVideoToastTextAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String>() { // from class: com.ss.android.ugc.aweme.update.ab.UpdateJumpInstallSaveVideoToastTextAB$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "update_jump_install_toast_text_ab", 31744, "安装后打开抖音，继续播放当前视频");
            if (stringValue == null) {
                Lazy lazy = UpdateJumpInstallSaveVideoToastTextAB.LIZ;
                return "安装后打开抖音，继续播放当前视频";
            }
            return stringValue;
        }
    });
}
