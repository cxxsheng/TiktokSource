package com.ss.android.ugc.aweme.closefriends.runtime.publish;

import X.C1771850w6G;
import X.C1771900w6L;
import X.C1773360w8h;
import X.C1773380w8j;
import X.C1795780wir;
import X.C2007607mx;
import X.C942780aX3;
import X.InterfaceC1404450mXg;
import X.InterfaceC940690aTg;
import Y.ACallableS422S0100000_35;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentRunningTaskLimitSettings;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishEventType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishFinishParam;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class MomentPublishSerialQueue {
    public final int LIZ;
    public final Function1<IPublishStateChangeEvent, Unit> LIZIZ;
    public final ArrayDeque<IMomentPublishModel> LIZJ;
    public final List<C1773360w8h> LIZLLL;
    public boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, X.0w8h, java.lang.Object] */
    public final void LIZIZ() {
        if (this.LJ) {
            C1771850w6G.LJIIIIZZ("scheduleTask, but isPaused, skip");
            return;
        }
        if (((ArrayList) this.LIZLLL).size() >= this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scheduleTask, but running task count is ");
            sb.append(((ArrayList) this.LIZLLL).size());
            sb.append(" over limit, skip");
            C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
            return;
        }
        final IMomentPublishModel iMomentPublishModelPollFirst = this.LIZJ.pollFirst();
        if (iMomentPublishModelPollFirst == null) {
            C1771850w6G.LJIIIIZZ("scheduleTask, but queue empty, skip");
            return;
        }
        this.LIZIZ.invoke(new C1773380w8j(MomentPublishEventType.ACTIVE, iMomentPublishModelPollFirst));
        C2007607mx c2007607mx = new C2007607mx(3);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? c1773360w8h = new C1773360w8h(iMomentPublishModelPollFirst, c2007607mx);
        c1773360w8h.LJIIIZ = c1773360w8h.LIZ.getTaskCommitTime();
        c1773360w8h.LJIIJ = new Function4<Integer, InterfaceC1404450mXg, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishSerialQueue$scheduleTask$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC1404450mXg interfaceC1404450mXg, String str, String str2) {
                MomentPublishEventType momentPublishEventType;
                int iIntValue = num.intValue();
                InterfaceC1404450mXg interfaceC1404450mXg2 = interfaceC1404450mXg;
                String msg = str;
                String str3 = str2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1773360w8h c1773360w8h2 = objectRef.element;
                if (c1773360w8h2 != null) {
                    ((ArrayList) this.LIZLLL).remove(c1773360w8h2);
                }
                boolean z = true;
                if (iIntValue == 1 && interfaceC1404450mXg2 != null) {
                    Task.callInBackground(new ACallableS422S0100000_35(iMomentPublishModelPollFirst, 9));
                } else {
                    z = false;
                }
                MomentPublishFinishParam momentPublishFinishParam = new MomentPublishFinishParam(z, interfaceC1404450mXg2, msg, str3);
                if (z) {
                    momentPublishEventType = MomentPublishEventType.SUCCESS;
                } else {
                    momentPublishEventType = MomentPublishEventType.FAIL;
                }
                Function1<IPublishStateChangeEvent, Unit> function1 = this.LIZIZ;
                C1773380w8j c1773380w8j = new C1773380w8j(momentPublishEventType, iMomentPublishModelPollFirst);
                c1773380w8j.LIZJ = momentPublishFinishParam;
                function1.invoke(c1773380w8j);
                this.LIZIZ();
                return Unit.INSTANCE;
            }
        };
        objectRef.element = c1773360w8h;
        ((ArrayList) this.LIZLLL).add(c1773360w8h);
        C1773360w8h c1773360w8h2 = (C1773360w8h) objectRef.element;
        c1773360w8h2.LJ("publish task start");
        c1773360w8h2.LJIIIIZZ = SystemClock.elapsedRealtime();
        c1773360w8h2.LIZLLL();
    }

    public MomentPublishSerialQueue(Function1 callback) {
        int iIntValue;
        if (C1795780wir.LIZ().LJIIIIZZ().LJIIJJI()) {
            iIntValue = ((Number) MomentRunningTaskLimitSettings.LIZ.getValue()).intValue();
        } else {
            iIntValue = 1;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = iIntValue;
        this.LIZIZ = callback;
        this.LIZJ = new ArrayDeque<>();
        this.LIZLLL = new ArrayList();
    }

    public final void LIZ(IMomentPublishModel publishModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        publishModel.setTaskCommitTime(SystemClock.elapsedRealtime());
        this.LIZJ.addLast(publishModel);
        this.LIZIZ.invoke(new C1773380w8j(MomentPublishEventType.PENDING, publishModel));
        if (((ArrayList) this.LIZLLL).size() >= this.LIZ) {
            z = true;
        } else {
            z = false;
        }
        C942780aX3 c942780aX3 = new C942780aX3();
        c942780aX3.LJ("publish_id", publishModel.getPublishId(), InterfaceC940690aTg.LIZ);
        c942780aX3.LJFF("is_draft", publishModel.isDraft());
        c942780aX3.LJFF("pending", z);
        c942780aX3.LIZ(publishModel.getPermissionType(), "publish_permission");
        Map<String, String> map = c942780aX3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commit task, ");
        sb.append(map);
        sb.append(", pending -> ");
        sb.append(z);
        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
        C1771900w6L.LIZ("rd_moment_publish_task_commit", map);
        if (!z) {
            LIZIZ();
        }
    }
}
