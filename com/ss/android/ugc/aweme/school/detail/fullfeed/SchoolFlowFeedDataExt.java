package com.ss.android.ugc.aweme.school.detail.fullfeed;

import X.C858850Xfs;
import X.InterfaceC850150XGo;
import com.ss.android.ugc.aweme.detail.extensions.data.EzListDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.school.detail.data.model.SchoolDetailFlowParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SchoolFlowFeedDataExt extends EzListDataExtension<SchoolDetailFlowParam, C858850Xfs, InterfaceC850150XGo<Long, C858850Xfs>> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.EzListDataExtension
    public List<Aweme> processorList(List<? extends C858850Xfs> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((C858850Xfs) it.next()).LIZ;
            if (aweme != null) {
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }
}
