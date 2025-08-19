package com.bytedance.im.core.internal.manager;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;

/* loaded from: classes37.dex */
public class MsgMultiTableOptManager extends MultiInstanceBaseObject implements IMsgMultiTableOptManager {
    public static boolean b;
    public static boolean c;
    public boolean a;

    @Override // com.bytedance.im.core.internal.manager.IMsgMultiTableOptManager
    public final boolean canUpdateMsgTableFlag() {
        if (b && !c) {
            return true;
        }
        return false;
    }

    public MsgMultiTableOptManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }
}
