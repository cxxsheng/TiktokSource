package com.bytedance.im.core.live;

import X.InterfaceC1858570yM8;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LiveConsultBoxManager$refreshConsultBox$1 implements IRequestListener<LiveConsultBox> {
    public final /* synthetic */ LiveConsultBoxManager a;

    public LiveConsultBoxManager$refreshConsultBox$1(LiveConsultBoxManager liveConsultBoxManager) {
        this.a = liveConsultBoxManager;
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        this.a.loge("getByMessage consult box failure");
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(LiveConsultBox liveConsultBox) {
        LiveConsultBox liveConsultBox2 = liveConsultBox;
        CopyOnWriteArraySet<InterfaceC1858570yM8> copyOnWriteArraySet = this.a.k;
        Intrinsics.checkNotNull(copyOnWriteArraySet);
        Iterator<InterfaceC1858570yM8> it = copyOnWriteArraySet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ(liveConsultBox2);
        }
        this.a.getUnReadCountHelper().o3("refreshConsultBox");
    }
}
