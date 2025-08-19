package com.ss.android.ugc.aweme.im.business.huolongguo.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_group_enter_group_config")
/* loaded from: classes31.dex */
public final class IMTaskEnterGroupSettings {

    @Group(isDefault = true)
    public static final HuolongguoTaskEnterGroupConfig LIZ = new HuolongguoTaskEnterGroupConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(336));

    public static HuolongguoTaskEnterGroupConfig LIZ() {
        return (HuolongguoTaskEnterGroupConfig) LIZIZ.getValue();
    }

    public static boolean LIZIZ(Long l) {
        Object next;
        if (l != null) {
            l.longValue();
            List<HuolongguoTaskGroupConfig> taskConfigs = LIZ().getTaskConfigs();
            if (taskConfigs != null) {
                Iterator<T> it = taskConfigs.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((HuolongguoTaskGroupConfig) next).getTaskType(), l.toString())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                HuolongguoTaskGroupConfig huolongguoTaskGroupConfig = (HuolongguoTaskGroupConfig) next;
                if (huolongguoTaskGroupConfig != null) {
                    return Intrinsics.areEqual(huolongguoTaskGroupConfig.getEnableEnterChatAnimator(), Boolean.TRUE);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig LIZJ(java.lang.Long r4) {
        /*
            com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskEnterGroupConfig r0 = LIZ()
            java.util.List r0 = r0.getTaskConfigs()
            if (r0 == 0) goto L36
            java.util.Iterator r3 = r0.iterator()
        Le:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupConfig r0 = (com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupConfig) r0
            java.lang.String r1 = r0.getTaskType()
            java.lang.String r0 = java.lang.String.valueOf(r4)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le
        L29:
            com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupConfig r2 = (com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupConfig) r2
            if (r2 == 0) goto L36
            com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig r0 = r2.getGroupPanelConfig()
            if (r0 == 0) goto L36
        L33:
            return r0
        L34:
            r2 = 0
            goto L29
        L36:
            com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskEnterGroupConfig r0 = LIZ()
            com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig r0 = r0.getDefaultGroupPanelConfig()
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig r0 = new com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings.LIZJ(java.lang.Long):com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig");
    }
}
