package com.ss.android.ugc.aweme.im.sdk.chat.preload.realtimeupdate.handler;

import X.C1733160v5r;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.handler.ICheckHandlerService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CheckHandlerServiceImpl implements ICheckHandlerService {
    public static volatile CheckHandlerServiceImpl LIZ;

    public static CheckHandlerServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CheckHandlerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CheckHandlerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.handler.ICheckHandlerService
    public final List<C1733160v5r> LIZ(MsgCardCheckAndUpdateHelper manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C1733160v5r[]{new CompilationInfoCheckAndUpdateHandler(manager), new PlayletInfoCheckAndUpdateHandler(manager)});
    }
}
