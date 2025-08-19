package com.ss.android.ugc.aweme.im.sdk.relations.core;

import X.AbstractC1845140y0T;
import X.C1845160y0V;
import X.C789360Ur5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.selectpanel.FollowLoader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class SharePanelRelationModel$requireLoader$2 extends FunctionReferenceImpl implements Function1<C1845160y0V<IMContact>, Boolean> {
    public SharePanelRelationModel$requireLoader$2(Object obj) {
        super(1, obj, SharePanelRelationModel.class, "intercept", "intercept(Lcom/ss/android/ugc/aweme/im/sdk/relations/core/core/CombinedLoader$InterceptPayload;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(C1845160y0V<IMContact> p0) {
        FollowLoader followLoader;
        List<String> list;
        Intrinsics.checkNotNullParameter(p0, "p0");
        SharePanelRelationModel sharePanelRelationModel = (SharePanelRelationModel) this.receiver;
        sharePanelRelationModel.getClass();
        List<IMContact> list2 = p0.LIZIZ;
        if (!Intrinsics.areEqual(p0.LIZJ, sharePanelRelationModel.A) && !Intrinsics.areEqual(p0.LIZJ, sharePanelRelationModel.B)) {
            p0.LIZ.put(p0.LIZJ, list2);
        }
        if (sharePanelRelationModel.f == null) {
            sharePanelRelationModel.f = new ArrayList();
            List<String> list3 = sharePanelRelationModel.b.LJIILIIL;
            if (list3 != null) {
                List<String> list4 = sharePanelRelationModel.f;
                Intrinsics.checkNotNull(list4);
                list4.addAll(list3);
            }
        }
        if (p0.LIZJ == sharePanelRelationModel.p) {
            if (sharePanelRelationModel.q == null) {
                sharePanelRelationModel.q = new ArrayList();
            }
            List<String> list5 = sharePanelRelationModel.q;
            if (list5 != null) {
                ((ArrayList) list5).addAll(sharePanelRelationModel.LJIIJ(list2));
            }
        }
        if (Intrinsics.areEqual(p0.LIZJ, sharePanelRelationModel.A)) {
            sharePanelRelationModel.y = p0.LIZIZ;
        }
        if (Intrinsics.areEqual(p0.LIZJ, sharePanelRelationModel.B)) {
            sharePanelRelationModel.z = CollectionsKt___CollectionsKt.toMutableList((Collection) p0.LIZIZ);
        }
        if (!Intrinsics.areEqual(p0.LIZJ, sharePanelRelationModel.A) && !Intrinsics.areEqual(p0.LIZJ, sharePanelRelationModel.B) && (list = sharePanelRelationModel.f) != null) {
            list.addAll(sharePanelRelationModel.LJIIJ(list2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Share panel SharePanelRelationModel recentUidList");
        sb.append(sharePanelRelationModel.f);
        IMLog.i(StringBuilderCache.release(sb));
        LinkedHashMap<AbstractC1845140y0T<IMContact>, List<IMContact>> linkedHashMap = p0.LIZ;
        AbstractC1845140y0T<IMContact> abstractC1845140y0T = p0.LIZJ;
        List<IMContact> list6 = linkedHashMap.get(abstractC1845140y0T);
        boolean z = true;
        if (list6 != null && !list6.isEmpty()) {
            if (abstractC1845140y0T != sharePanelRelationModel.v && abstractC1845140y0T != (followLoader = sharePanelRelationModel.f10804t)) {
                if (abstractC1845140y0T == sharePanelRelationModel.u) {
                    List<IMContact> list7 = linkedHashMap.get(followLoader);
                    if (list7 != null && !list7.isEmpty()) {
                        Iterator<T> it = list6.iterator();
                        while (it.hasNext()) {
                            ((IMContact) it.next()).setType(24);
                        }
                    } else {
                        SharePanelRelationModel.LJIILJJIL(list6);
                    }
                }
            } else {
                SharePanelRelationModel.LJIILJJIL(list6);
            }
        }
        if (((ArrayList) C789360Ur5.LIZ(p0.LIZ)).size() >= sharePanelRelationModel.f10803m) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
