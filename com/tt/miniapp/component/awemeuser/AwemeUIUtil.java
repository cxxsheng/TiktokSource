package com.tt.miniapp.component.awemeuser;

import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AwemeUIUtil {
    public static final AwemeUIUtil INSTANCE = new AwemeUIUtil();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AwemeUserInfoModel.VerifyType.values().length];
            try {
                iArr[AwemeUserInfoModel.VerifyType.PERSONAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.awemeuser.AwemeUIUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AwemeUserInfoModel.VerifyType.ORGANIZATION.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.awemeuser.AwemeUIUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AwemeUserInfoModel.VerifyType.MERCHANT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.awemeuser.AwemeUIUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int getVerifyIconResId(AwemeUserInfoModel.VerifyType verifyType) {
        Intrinsics.checkNotNullParameter(verifyType, "verifyType");
        int i = WhenMappings.$EnumSwitchMapping$0[verifyType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return R.drawable.__res_0x7f084675;
                }
                return R.drawable.__res_0x7f084671;
            }
            return R.drawable.__res_0x7f084676;
        }
        return R.drawable.__res_0x7f084677;
    }
}
