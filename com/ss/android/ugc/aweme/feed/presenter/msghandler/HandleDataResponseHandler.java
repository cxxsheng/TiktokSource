package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020670cYg;
import X.C1020710cYk;
import X.C1020720cYl;
import X.C1020740cYn;
import X.C1020750cYo;
import X.C1021230cZa;
import X.C1269800j2V;
import X.InterfaceC1020340cY9;
import android.os.Message;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.degrade.experiment.FeedModuleBindDelayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes17.dex */
public final class HandleDataResponseHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {
    public HandleDataResponseHandler() {
        super(true);
    }

    private final void resetCanLoadMore(C1020750cYo<FeedItemList> c1020750cYo, C1020630cYc c1020630cYc) {
        if (!C1020720cYl.LIZ(C1020740cYn.LIZ(c1020750cYo))) {
            c1020630cYc.g = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        boolean zLIZIZ;
        ArrayList arrayList;
        List<Aweme> items;
        boolean z;
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        C1020710cYk c1020710cYk = C1269800j2V.LIZJ;
        boolean z2 = false;
        if (c1020710cYk != null) {
            zLIZIZ = c1020710cYk.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        if (zLIZIZ) {
            C1020710cYk c1020710cYk2 = C1269800j2V.LIZJ;
            if (c1020710cYk2 != null && 2 == c1020710cYk2.LJII) {
                z = true;
            } else {
                z = false;
            }
            c1020630cYcLIZIZ.g = z;
        } else {
            resetCanLoadMore(c1020750cYoRequest, c1020630cYcLIZIZ);
        }
        if (c1020630cYcLIZIZ.e == 1) {
            SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.PULL_REFRESH);
        }
        C1021230cZa c1021230cZa = FeedModuleBindDelayExp.LIZ;
        if (c1020630cYcLIZIZ.e == 0) {
            z2 = true;
        }
        FeedModuleBindDelayExp.LIZJ = z2;
        C1020670cYg c1020670cYgLJJJJLL = c1020630cYcLIZIZ.LJJJJLL();
        Message messageLIZ = C1020740cYn.LIZ(c1020750cYoRequest);
        c1020670cYgLJJJJLL.getClass();
        if (C1020720cYl.LIZ(messageLIZ)) {
            Object obj = messageLIZ.obj;
            if (obj != null && (obj instanceof FeedItemList) && (items = ((FeedItemList) obj).getItems()) != null) {
                arrayList = new ArrayList();
                for (Aweme aweme : items) {
                    if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
                        if (!aweme.isAd()) {
                            arrayList.add(aweme.getAid());
                        } else if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                            arrayList.add(String.valueOf(AwemeRawAdExtensions.LIZIZ(aweme).getAdId()));
                        }
                    }
                }
            } else {
                arrayList = null;
            }
            c1020670cYgLJJJJLL.LIZ = arrayList;
        }
        return Unit.INSTANCE;
    }
}
