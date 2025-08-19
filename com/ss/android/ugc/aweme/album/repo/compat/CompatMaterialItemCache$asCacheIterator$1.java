package com.ss.android.ugc.aweme.album.repo.compat;

import X.C567570M7s;
import X.C567650M8a;
import X.InterfaceC568000M9j;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public final /* synthetic */ class CompatMaterialItemCache$asCacheIterator$1 extends FunctionReferenceImpl implements Function0<List<? extends InterfaceC568000M9j>> {
    public CompatMaterialItemCache$asCacheIterator$1(Object obj) {
        super(0, obj, C567570M7s.class, FetchV3Method.METHOD_GET, "get()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends InterfaceC568000M9j> invoke() {
        List<InterfaceC568000M9j> list;
        synchronized (this.receiver) {
            list = C567570M7s.LIZJ;
            if (((ArrayList) list).isEmpty()) {
                List<InterfaceC568000M9j> listLIZJ = C567650M8a.LIZJ(C567570M7s.LIZIZ);
                ((ArrayList) list).addAll(listLIZJ);
                list = listLIZJ;
            }
        }
        return list;
    }
}
