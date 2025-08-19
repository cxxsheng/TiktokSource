package com.bytedance.creativex.mediaimport.repository.internal.cache;

import X.C0M7H;
import X.InterfaceC568000M9j;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public final /* synthetic */ class MaterialItemCache$asCacheIterator$1 extends FunctionReferenceImpl implements Function0<List<? extends InterfaceC568000M9j>> {
    public MaterialItemCache$asCacheIterator$1(Object obj) {
        super(0, obj, C0M7H.class, FetchV3Method.METHOD_GET, "get()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends InterfaceC568000M9j> invoke() {
        List<InterfaceC568000M9j> listEmptyList;
        synchronized (this.receiver) {
            listEmptyList = C0M7H.LIZIZ;
            if (((ArrayList) listEmptyList).isEmpty()) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return listEmptyList;
    }
}
