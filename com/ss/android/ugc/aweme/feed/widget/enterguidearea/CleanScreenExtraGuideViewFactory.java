package com.ss.android.ugc.aweme.feed.widget.enterguidearea;

import X.C07VP;
import X.InterfaceC916530Zqi;
import X.InterfaceC920600ZxH;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewCleanScreenExp;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CleanScreenExtraGuideViewFactory implements InterfaceC916530Zqi {
    public final String LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC916530Zqi
    public final InterfaceC920600ZxH LIZIZ() {
        return (InterfaceC920600ZxH) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC916530Zqi
    public final boolean LIZ(Aweme aweme) {
        Room room;
        boolean z;
        IRoom liveRoom;
        IRoom liveRoom2;
        if (aweme == null || !LivePreviewCleanScreenExp.LIZ().LIZ() || !LiveOuterService.LLLLLLIL().LIZIZ()) {
            return false;
        }
        Function1<Aweme, Boolean> function1 = LiveFeedTypeConfigKt.LIZJ;
        if (function1.invoke(aweme).booleanValue()) {
            return false;
        }
        Set<Long> set = C07VP.LIZ;
        IRoom liveRoom3 = aweme.getLiveRoom();
        Room room2 = null;
        if (liveRoom3 != null) {
            room = AwemeUtilsKt.toRoom(liveRoom3);
        } else {
            room = null;
        }
        if (!C07VP.LIZJ(room)) {
            return false;
        }
        if (function1.invoke(aweme).booleanValue() || (((liveRoom = aweme.getLiveRoom()) != null && liveRoom.isPaidRoom()) || (((liveRoom2 = aweme.getLiveRoom()) != null && liveRoom2.isPaidSubscribeRoom()) || LiveFeedTypeConfigKt.LJ.invoke(aweme).booleanValue() || LiveFeedTypeConfigKt.LJFF.invoke(aweme).booleanValue()))) {
            z = false;
        } else {
            z = true;
        }
        IRoom liveRoom4 = aweme.getLiveRoom();
        if (liveRoom4 != null) {
            room2 = AwemeUtilsKt.toRoom(liveRoom4);
        }
        if (!z || room2 == null || room2.isMergeVSRoom()) {
            return false;
        }
        return true;
    }

    public CleanScreenExtraGuideViewFactory(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = str;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(context, this, 180));
    }
}
