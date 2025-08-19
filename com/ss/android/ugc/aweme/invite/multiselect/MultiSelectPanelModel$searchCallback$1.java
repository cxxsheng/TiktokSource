package com.ss.android.ugc.aweme.invite.multiselect;

import X.C20529915Ew;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MultiSelectPanelModel$searchCallback$1 implements IImContactService.ILoadCallback {
    public final Queue<String> LIZ = new LinkedList();
    public final Queue<Long> LIZIZ = new LinkedList();
    public final /* synthetic */ MultiSelectPanelModel LIZJ;

    public MultiSelectPanelModel$searchCallback$1(MultiSelectPanelModel multiSelectPanelModel) {
        this.LIZJ = multiSelectPanelModel;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        ((LinkedList) this.LIZ).poll();
        ((LinkedList) this.LIZIZ).poll();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
    public final void onLoadSuccess(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Long l = (Long) ((LinkedList) this.LIZIZ).poll();
        String str = (String) ((LinkedList) this.LIZ).poll();
        if (l != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search for ");
            sb.append(str);
            sb.append(" cost ");
            sb.append(jCurrentTimeMillis);
            sb.append(" ms. size=");
            sb.append(list.size());
            C20529915Ew.LIZ(StringBuilderCache.release(sb));
        }
        MultiSelectPanelModel multiSelectPanelModel = this.LIZJ;
        multiSelectPanelModel.LIZ(list, new ALambdaS926S0100000_42(multiSelectPanelModel, 305));
    }
}
