package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C0FEA;
import X.C13332053n;
import X.C15IB;
import X.C15IC;
import X.C15ID;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_show_push_guide_setting_text_config")
/* loaded from: classes38.dex */
public final class IMShowPushGuideSetting {
    public static final IMShowPushGuideSetting LIZ = new IMShowPushGuideSetting();

    @Group(isDefault = true)
    public static final C15IB LIZIZ = new C15IB(new C15IC(false, new C15ID(C0FEA.LIZ(R.string.__res_0x7f114585), null, "暂不开启", "去开启"), new C15ID(C0FEA.LIZ(R.string.__res_0x7f114586), null, "暂不开启", "去开启")), new C13332053n("仅接受互关朋友的通知", "接受推送通知", "仅接受互关朋友的通知", "关闭推送通知"));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((IMShowPushGuideSetting$setting$2) new Function0<C15IB>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMShowPushGuideSetting$setting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C15IB invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C15IB c15ib = IMShowPushGuideSetting.LIZIZ;
            C15IB c15ib2 = (C15IB) settingsManager.getValueSafely("im_show_push_guide_setting_text_config", C15IB.class, c15ib);
            if (c15ib2 == null) {
                IMShowPushGuideSetting.LIZ.getClass();
                return c15ib;
            }
            return c15ib2;
        }
    });
}
