package com.bytedance.android.livesdk.player.layout;

import X.C0ZP0;
import X.C903110ZOg;
import X.C903170ZOm;
import X.InterfaceC1530005s7;
import X.InterfaceC903180ZOn;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.layout.ExtraLayoutData;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RevenuePlayerLayoutManager implements ILivePlayerLayoutManager {
    public ILivePlayerPosition b;
    public final C903110ZOg a = new C903110ZOg();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 432));

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final String getLayoutName() {
        return "RevenuePlayerLayoutManager";
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void reset() {
        this.b = null;
        ((InterfaceC903180ZOn) this.c.getValue()).Oi();
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void init(ILivePlayerPosition playPosition) {
        Intrinsics.checkNotNullParameter(playPosition, "playPosition");
        this.b = playPosition;
        playPosition.setScaleType(1);
        ILivePlayerPosition iLivePlayerPosition = this.b;
        if (iLivePlayerPosition != null) {
            iLivePlayerPosition.setGravity(51);
        }
    }

    public final void LIZIZ(C903170ZOm c903170ZOm, String str) {
        ILivePlayerPosition iLivePlayerPosition = this.b;
        if (iLivePlayerPosition != null) {
            iLivePlayerPosition.setWidth(c903170ZOm.LIZ);
            iLivePlayerPosition.setHeight(c903170ZOm.LIZIZ);
            iLivePlayerPosition.setLeft(c903170ZOm.LIZJ);
            iLivePlayerPosition.setTop(c903170ZOm.LIZLLL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update playerPosition: ");
            sb.append(c903170ZOm);
            ALogger.i("RevenuePlayerLayoutManager", StringBuilderCache.release(sb));
            iLivePlayerPosition.requestLayout(str);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
        ExtraLayoutData extraLayoutDataInvoke;
        InterfaceC1530005s7 interfaceC1530005s7;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        if (str == null) {
            return false;
        }
        Function0<ExtraLayoutData> function0 = layoutContext.LJIJI;
        LivePlayScope livePlayScope = null;
        if (function0 != null) {
            extraLayoutDataInvoke = function0.invoke();
        } else {
            extraLayoutDataInvoke = null;
        }
        InterfaceC903180ZOn interfaceC903180ZOn = (InterfaceC903180ZOn) this.c.getValue();
        if (extraLayoutDataInvoke != null && (interfaceC1530005s7 = extraLayoutDataInvoke.LIZIZ) != null) {
            livePlayScope = (LivePlayScope) interfaceC1530005s7;
        }
        interfaceC903180ZOn.LJJIII(livePlayScope);
        InterfaceC903180ZOn interfaceC903180ZOn2 = (InterfaceC903180ZOn) this.c.getValue();
        C0ZP0 c0zp0LIZ = RevenuePlayerLayoutManagerKt.LIZ(layoutContext);
        C903110ZOg c903110ZOg = this.a;
        c903110ZOg.getClass();
        c903110ZOg.LIZIZ = layoutContext;
        c0zp0LIZ.LJIILIIL = c903110ZOg;
        return interfaceC903180ZOn2.LIZ(str, c0zp0LIZ);
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
        ExtraLayoutData extraLayoutDataInvoke;
        InterfaceC1530005s7 interfaceC1530005s7;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataCenter: ");
        sb.append(layoutContext.getDataCenter());
        sb.append(" from: ");
        sb.append(from);
        ALogger.i("RevenuePlayerLayoutManager", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        Function0<ExtraLayoutData> function0 = layoutContext.LJIJI;
        LivePlayScope livePlayScope = null;
        if (function0 != null) {
            extraLayoutDataInvoke = function0.invoke();
        } else {
            extraLayoutDataInvoke = null;
        }
        InterfaceC903180ZOn interfaceC903180ZOn = (InterfaceC903180ZOn) this.c.getValue();
        if (extraLayoutDataInvoke != null && (interfaceC1530005s7 = extraLayoutDataInvoke.LIZIZ) != null) {
            livePlayScope = (LivePlayScope) interfaceC1530005s7;
        }
        interfaceC903180ZOn.LJJIII(livePlayScope);
        ALogger.d("RevneueStreamContainerSize", String.valueOf(layoutContext.LJIL));
        InterfaceC903180ZOn interfaceC903180ZOn2 = (InterfaceC903180ZOn) this.c.getValue();
        C0ZP0 c0zp0LIZ = RevenuePlayerLayoutManagerKt.LIZ(layoutContext);
        C903110ZOg c903110ZOg = this.a;
        c903110ZOg.getClass();
        c903110ZOg.LIZIZ = layoutContext;
        c903110ZOg.LIZ = from;
        c0zp0LIZ.LJIILIIL = c903110ZOg;
        C903170ZOm c903170ZOmLIZIZ = interfaceC903180ZOn2.LIZIZ(str, c0zp0LIZ);
        if (c903170ZOmLIZIZ == null) {
            return;
        }
        LIZIZ(c903170ZOmLIZIZ, from);
    }
}
