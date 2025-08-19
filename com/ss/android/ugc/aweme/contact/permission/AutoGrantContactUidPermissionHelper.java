package com.ss.android.ugc.aweme.contact.permission;

import X.C103E;
import X.C19354710h4;
import X.C19355210h9;
import X.C19356310hK;
import X.C19440210ur;
import X.C194855115e;
import com.bytedance.contactsKit.internal.AutoGrantUidPermissionHelper;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS69S0010000_38;

/* loaded from: classes33.dex */
public final class AutoGrantContactUidPermissionHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        boolean zLIZIZ = C103E.LIZIZ();
        boolean zLIZ = C103E.LIZ();
        if (!zLIZIZ) {
            if (AutoGrantUidPermissionHelper.LIZLLL(null)) {
                C19354710h4.LIZ("on_app_foreground", "normal_path_use_new_strategy");
            }
            C19440210ur.LIZJ(C19356310hK.LIZ());
        } else {
            C19355210h9 c19355210h9 = new C19355210h9(AFLambdaS396S0000000_38.get$arr$(151), new ALambdaS69S0010000_38(zLIZ, 0));
            C194855115e.LIZ("ContactsKit.onAppForeground");
            AutoGrantUidPermissionHelper.LIZIZ(c19355210h9);
        }
    }
}
