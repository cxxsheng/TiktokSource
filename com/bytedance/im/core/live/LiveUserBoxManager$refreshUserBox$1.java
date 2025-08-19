package com.bytedance.im.core.live;

import X.InterfaceC1858580yM9;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LiveUserBoxManager$refreshUserBox$1 implements IRequestListener<LiveUserBox> {
    public final /* synthetic */ LiveUserBoxManager a;

    public LiveUserBoxManager$refreshUserBox$1(LiveUserBoxManager liveUserBoxManager) {
        this.a = liveUserBoxManager;
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        this.a.loge("getByMessage consult box failure");
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(LiveUserBox liveUserBox) {
        LiveUserBox liveUserBox2 = liveUserBox;
        CopyOnWriteArraySet<InterfaceC1858580yM9> copyOnWriteArraySet = this.a.k;
        Intrinsics.checkNotNull(copyOnWriteArraySet);
        Iterator<InterfaceC1858580yM9> it = copyOnWriteArraySet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ(liveUserBox2);
        }
        this.a.getUnReadCountHelper().o3("refreshUserBox");
    }
}
