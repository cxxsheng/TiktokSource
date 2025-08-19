package com.bytedance.ies.bullet.lynx;

import X.C1528870pmM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxClientDelegateChain {
    public final IKitViewService LIZ;
    public final List<ILynxClientDelegate> LIZIZ;

    public LynxClientDelegateChain(ILynxKitViewService iLynxKitViewService, List delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.LIZ = iLynxKitViewService;
        this.LIZIZ = delegates;
    }

    public final void LIZ(final Iterator<? extends ILynxClientDelegate> it, final C1528870pmM c1528870pmM, final Function1<Object, Unit> function1, final Function1<? super Throwable, Unit> function12) {
        try {
            it.next().loadImage(this.LIZ, c1528870pmM.LIZ, c1528870pmM.LIZIZ, c1528870pmM.LIZJ, c1528870pmM.LIZLLL, c1528870pmM.LJ, c1528870pmM.LJFF, new Function2<Object, Throwable, Unit>() { // from class: com.bytedance.ies.bullet.lynx.LynxClientDelegateChain$doLoadImage$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Throwable th) {
                    Throwable illegalStateException = th;
                    if (obj != null) {
                        function1.invoke(obj);
                    } else {
                        LynxClientDelegateChain lynxClientDelegateChain = this.this$0;
                        Iterator<ILynxClientDelegate> it2 = it;
                        C1528870pmM c1528870pmM2 = c1528870pmM;
                        Function1<Object, Unit> function13 = function1;
                        Function1<Throwable, Unit> function14 = function12;
                        if (illegalStateException == null) {
                            illegalStateException = new IllegalStateException("loadImage failed, Bitmap is null");
                        }
                        lynxClientDelegateChain.getClass();
                        if (it2.hasNext()) {
                            lynxClientDelegateChain.LIZ(it2, c1528870pmM2, function13, function14);
                        } else {
                            function14.invoke(illegalStateException);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.lyn82", "doloim", "java/lang/Exception", ProfileManager.VERSION);
            if (it.hasNext()) {
                LIZ(it, c1528870pmM, function1, function12);
            } else {
                function12.invoke(e);
            }
        }
    }
}
