package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0M6C;
import X.C0WJV;
import X.InterfaceC1728110uxi;
import Y.ACallableS110S0200000_13;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import bolts.Task;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AlbumPreloadViewServiceLogic extends RipsServiceLogic {
    public final InterfaceC1728110uxi c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        final Activity activityLJFF;
        int iLIZ;
        super.onCreate();
        if (ImAlbumRefactorExp.LIZIZ() && (activityLJFF = C0WJV.LJFF((Context) getInjectionAware().get(Context.class, null))) != null) {
            Lazy lazy = ExtentionsKt.LIZ;
            if (ImAlbumRefactorExp.LIZIZ() && (iLIZ = ImMediaDataSetting.LIZIZ().LIZ()) > 0) {
                final C0M6C c0m6c = new C0M6C(iLIZ);
                Nita.INSTANCE.addNitaView(c0m6c);
                Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0M6E
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        Task.call(new ACallableS110S0200000_13(activityLJFF, c0m6c, 5), ThreadPoolHelper.getIOExecutor());
                        return false;
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumPreloadViewServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = ripsContext;
    }
}
