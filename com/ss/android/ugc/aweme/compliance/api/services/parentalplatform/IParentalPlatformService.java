package com.ss.android.ugc.aweme.compliance.api.services.parentalplatform;

import X.C1315910kEs;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.api.interfaces.ParentalPlatformInfoCallback;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public interface IParentalPlatformService {
    void applyToParent(Context context, String str);

    boolean canApplyToParent();

    void checkBeforeShareByIM(C1315910kEs c1315910kEs, Function0<Unit> function0);

    List<LegoTask> createAppLaunchLegoTask();

    void enterDigitalWellbeing(Activity activity, C1315910kEs c1315910kEs);

    Role getRole();

    Role getRole(ComplianceSetting complianceSetting);

    boolean interceptQRCode(String str);

    boolean isParentalQRCode(String str);

    boolean isTeenageModeQRCode(String str);

    ListenableFuture<BaseResponse> modifySetting(String str, String str2, Map<String, String> map);

    IInterceptor provideChatSetInterceptor();

    Object provideChatSetRouter();

    IInterceptor provideParentalPlatformInterceptor();

    Object provideParentalPlatformManager();

    Object provideParentalPlatformRouter();

    void registerMiniAppMethod(Context context);

    void setComplianceParental(ComplianceSetting complianceSetting);

    void setParentalData(ParentalPlatformInfoCallback parentalPlatformInfoCallback, ComplianceSetting complianceSetting, ComplianceSetting complianceSetting2);

    boolean showChatLockEntrance();

    void syncComplianceParentSettings(C1315910kEs c1315910kEs, ParentalPlatformInfoCallback parentalPlatformInfoCallback);

    List<Class<? extends IDLXBridgeMethod>> teenagerProtectionToolsPoiModuleXBridgeList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Role {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Role[] $VALUES;
        public static final Role CHILD;
        public static final Role CLOSE;
        public static final Role NONE;
        public static final Role PARENT;
        public static final Role UNLINK_LOCKED;

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }

        public static Role[] values() {
            return (Role[]) $VALUES.clone();
        }

        static {
            Role role = new Role("UNLINK_LOCKED", 0);
            UNLINK_LOCKED = role;
            Role role2 = new Role("PARENT", 1);
            PARENT = role2;
            Role role3 = new Role("CHILD", 2);
            CHILD = role3;
            Role role4 = new Role("NONE", 3);
            NONE = role4;
            Role role5 = new Role("CLOSE", 4);
            CLOSE = role5;
            Role[] roleArr = {role, role2, role3, role4, role5};
            $VALUES = roleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roleArr);
        }

        public static Role valueOf(String str) {
            return (Role) Enum.valueOf(Role.class, str);
        }

        public Role(String str, int i) {
        }
    }
}
