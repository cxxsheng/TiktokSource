package com.ss.android.ugc.aweme.pixelplastic.config;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_aigc_video_template_error_toast_white_list")
/* loaded from: classes.dex */
public final class AigcVideoTemplateToastWhiteList {

    @Group(isDefault = true, value = "白名单")
    public static final String[] LIZ = {"生成失败，请稍后再试", "生成失败，请更换正面人脸", "生成失败，图片无法识别", "生成失败，宠物效果仅支持猫或狗"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AigcVideoTemplateToastWhiteList$value$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.pixelplastic.config.AigcVideoTemplateToastWhiteList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                String[] strArr = AigcVideoTemplateToastWhiteList.LIZ;
                String[] strArr2 = (String[]) aBManager.getValueSafely(true, "tools_aigc_video_template_error_toast_white_list", 31744, strArr);
                if (strArr2 != null) {
                    return strArr2;
                }
                return strArr;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pix.con1.AigcVideoTemplateToastWhiteList$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return AigcVideoTemplateToastWhiteList.LIZ;
            }
        }
    });
}
