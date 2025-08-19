package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20408614mf;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMAttachmentDao;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Attachment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMAttachmentDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20408614mf {
    @Override // X.InterfaceC20408614mf
    public final int LJJIIJ() {
        int i;
        ICursor iCursorG3;
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            SplitDbIMAttachmentDao splitDbIMAttachmentDaoL3 = l3();
            splitDbIMAttachmentDaoL3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursor = null;
            try {
                iCursorG3 = splitDbIMAttachmentDaoL3.getIMMessageDBProxy().G3(iIntValue, "SELECT COUNT(*) FROM attachment", null);
            } finally {
                try {
                    i = 0;
                    splitDbIMAttachmentDaoL3.getIMMessageDBProxy().close(iCursor);
                    splitDbIMAttachmentDaoL3.getReportManager().reportDBCost("SplitDbIMAttachmentDao.getAttachmentCount(Int)", jCurrentTimeMillis);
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
            splitDbIMAttachmentDaoL3.getIMMessageDBProxy().close(iCursor);
            splitDbIMAttachmentDaoL3.getReportManager().reportDBCost("SplitDbIMAttachmentDao.getAttachmentCount(Int)", jCurrentTimeMillis);
            i2 += i;
        }
        return i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMAttachmentDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20408614mf
    public final List<String> LJJIL(List<String> convIdList) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        ArrayList arrayList = new ArrayList();
        for (String str : convIdList) {
            if (!l3().deleteConversation(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC20408614mf
    public final boolean LJLJLJ(String str, List<? extends Attachment> list) {
        return l3().C3(str, list);
    }
}
