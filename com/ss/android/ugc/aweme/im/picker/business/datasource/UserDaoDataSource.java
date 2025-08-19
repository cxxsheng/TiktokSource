package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C0FS5;
import X.C1841200xu7;
import X.C194974119t;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class UserDaoDataSource extends SupportPageDataSource<IMUser> {
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 399));

    public abstract List<ContactFollowCondition> LJIIL();

    public abstract String LJIILIIL();

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return item;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource
    public final Object LJIIJJI(int i, int i2, Continuation<? super List<? extends IMUser>> continuation) {
        List listLIZ;
        List<String> list;
        List<String> list2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMContactAdaptDataLayer.LIZ.getClass();
        boolean zContains = false;
        if (!IMContactAdaptDataLayer.LJIIJ()) {
            C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
            List list3 = (List) this.LJ.getValue();
            int i3 = i + 5;
            String strLJIILIIL = LJIILIIL();
            C1841200xu7 c1841200xu7 = this.LIZIZ;
            if (c1841200xu7 != null && (list2 = c1841200xu7.LIZLLL) != null) {
                zContains = list2.contains("user_db_sort_weight");
            }
            c194974119tLJIILLIIL.getClass();
            listLIZ = C194974119t.LJI(i3, "UserDaoDataSource-getOriginPageList", strLJIILIIL, zContains, i2, list3);
        } else {
            C0FS5 c0fs5 = C0FS5.LIZ;
            List<ContactFollowCondition> listLJIIL = LJIIL();
            List list4 = (List) this.LJ.getValue();
            int i4 = i + 5;
            C1841200xu7 c1841200xu72 = this.LIZIZ;
            if (c1841200xu72 != null && (list = c1841200xu72.LIZLLL) != null) {
                zContains = list.contains("user_db_sort_weight");
            }
            c0fs5.getClass();
            listLIZ = C0FS5.LIZ(i4, i2, "UserDaoDataSource-getOriginPageList", listLJIIL, zContains, list4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("数据库加载耗时：");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" 个数：");
        sb.append(i);
        sb.append(" 偏移：");
        sb.append(i2);
        IMLog.i(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(listLIZ);
        return listLIZ;
    }
}
