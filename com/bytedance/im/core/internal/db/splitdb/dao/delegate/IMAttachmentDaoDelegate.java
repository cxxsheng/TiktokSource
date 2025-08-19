package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20408614mf;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Attachment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMAttachmentDaoDelegate extends BaseDaoDelegate implements InterfaceC20408614mf {
    @Override // X.InterfaceC20408614mf
    public final int LJJIIJ() {
        return j3().LJJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMAttachmentDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20408614mf
    public final List<String> LJJIL(List<String> convIdList) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        return j3().LJJIL(convIdList);
    }

    @Override // X.InterfaceC20408614mf
    public final boolean LJLJLJ(String str, List<? extends Attachment> list) {
        return j3().updateAttachments(list);
    }
}
