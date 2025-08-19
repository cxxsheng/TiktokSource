package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20381214iF;
import android.util.Pair;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMsgKvDaoDelegate extends BaseDaoDelegate implements InterfaceC20381214iF {
    @Override // X.InterfaceC20381214iF
    public final int LJJJJL() {
        return t3().LJJJJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMsgKvDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20381214iF
    public final List L2(String str) {
        List<Pair<String, String>> list = t3().get(str);
        Intrinsics.checkNotNullExpressionValue(list, "get(...)");
        return list;
    }

    @Override // X.InterfaceC20381214iF
    public final boolean Z2(String str, String str2, String str3) {
        return t3().insertOrUpdate(str, str2, str3);
    }
}
