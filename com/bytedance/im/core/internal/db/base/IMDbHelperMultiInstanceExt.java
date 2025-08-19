package com.bytedance.im.core.internal.db.base;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMDbHelperMultiInstanceExt extends SingleDaoProvider implements IIMDbHelperMultiInstanceExt {
    public static final String p;

    public static final class Companion {
    }

    static {
        new Companion();
        p = "IMDbHelperMultiInstanceExt";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDbHelperMultiInstanceExt(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt
    public final String getBinderContent(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 != i - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt
    public final void close(ICursor iCursor) {
        if (iCursor != null) {
            try {
                iCursor.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd6", "clo", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                loge(O.C(p, "close cursor"), e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt
    public final void close(ISQLiteStatement iSQLiteStatement) {
        if (iSQLiteStatement != null) {
            try {
                iSQLiteStatement.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd6", "clo", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                loge(O.C(p, "close sqLiteStatement"), e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
    }
}
