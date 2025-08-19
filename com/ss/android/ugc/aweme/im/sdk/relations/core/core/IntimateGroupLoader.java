package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C1740710vI2;
import X.C1754050vdY;
import X.C1839710xri;
import X.C1842020xvR;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;

/* loaded from: classes31.dex */
public final class IntimateGroupLoader extends Loader<Object, IMContact> {
    public final List<C1842020xvR> LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJII() {
        throw new UnsupportedOperationException("Mixed not support load more");
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<Object, IMContact> LJ() {
        return AFLambdaS394S0000000_36.get$arr$(134);
    }

    public IntimateGroupLoader() {
        IMChatShareHelper.LIZ.getClass();
        List<C1842020xvR> listLJJI = C1754050vdY.LJ().LJJI();
        this.LJIIIIZZ = listLJJI == null ? CollectionsKt__CollectionsKt.emptyList() : listLJJI;
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJI() {
        boolean zIsMainProcess = ToolUtils.isMainProcess(C1740710vI2.LIZJ());
        List<C1842020xvR> list = this.LJIIIIZZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String strLIZ = ((C1842020xvR) it.next()).LIZ();
            IMContact iMContactLIZLLL = C1839710xri.LIZ.LIZLLL(null, 0, zIsMainProcess, new ArrayList(), strLIZ);
            if (iMContactLIZLLL != null) {
                arrayList.add(iMContactLIZLLL);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
