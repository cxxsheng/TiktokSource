package com.bytedance.android.xr.fusion.view;

import X.C1821510xOM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class XrFusionTexturePresenter$removeMemberTask$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ long $imUid;
    public final /* synthetic */ XrFusionTexturePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrFusionTexturePresenter$removeMemberTask$1(XrFusionTexturePresenter xrFusionTexturePresenter, long j) {
        super(0);
        this.this$0 = xrFusionTexturePresenter;
        this.$imUid = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        CopyOnWriteArrayList<C1821510xOM> copyOnWriteArrayList = this.this$0.LJ;
        long j = this.$imUid;
        ArrayList arrayList = new ArrayList();
        Iterator<C1821510xOM> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1821510xOM next = it.next();
            if (next.LIZ == j) {
                arrayList.add(next);
            }
        }
        this.this$0.LJ.removeAll(arrayList);
        this.this$0.LIZLLL();
        return Unit.INSTANCE;
    }
}
