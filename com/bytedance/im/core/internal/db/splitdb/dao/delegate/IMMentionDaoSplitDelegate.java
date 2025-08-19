package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20384814ip;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMentionDao;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMentionDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20384814ip {
    @Override // X.InterfaceC20384814ip
    public final int LJIIL() {
        int i;
        ICursor iCursorG3;
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            SplitDbIMMentionDao splitDbIMMentionDaoR3 = r3();
            splitDbIMMentionDaoR3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursor = null;
            try {
                iCursorG3 = splitDbIMMentionDaoR3.getIMMessageDBProxy().G3(iIntValue, "SELECT COUNT(*) FROM mention", null);
            } finally {
                try {
                    i = 0;
                    splitDbIMMentionDaoR3.getIMMessageDBProxy().close(iCursor);
                    splitDbIMMentionDaoR3.getReportManager().reportDBCost("SplitDbIMMentionDao.getMentionCount(Int)", jCurrentTimeMillis);
                    i2 += i;
                } catch (Throwable th) {
                }
            }
            if (iCursorG3 != null) {
                if (iCursorG3.moveToFirst()) {
                    i = iCursorG3.getInt(0);
                } else {
                    i = 0;
                }
                iCursor = iCursorG3;
            } else {
                i = 0;
            }
            splitDbIMMentionDaoR3.getIMMessageDBProxy().close(iCursor);
            splitDbIMMentionDaoR3.getReportManager().reportDBCost("SplitDbIMMentionDao.getMentionCount(Int)", jCurrentTimeMillis);
            i2 += i;
        }
        return i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMentionDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20384814ip
    public final boolean deleteAll(String str) {
        return r3().deleteAll(str);
    }

    @Override // X.InterfaceC20384814ip
    public final boolean deleteAll(List<String> list) {
        return r3().deleteAll(list);
    }

    @Override // X.InterfaceC20384814ip
    public final boolean delete(String str, String str2) {
        return r3().delete(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0220  */
    @Override // X.InterfaceC20384814ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.im.core.model.Message> getUnreadSelfMentionedMsg(java.lang.String r23, long r24) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMentionDaoSplitDelegate.getUnreadSelfMentionedMsg(java.lang.String, long):java.util.List");
    }
}
