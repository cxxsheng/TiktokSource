package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1736950vBy;
import X.C558860LpB;
import X.C579310Mh4;
import X.InterfaceC1728110uxi;
import Y.AObjectS166S0100000_29;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupReplyAndCommentServiceLogic extends RipsServiceLogic {
    public final Lazy c;
    public final Lazy d;

    public final MutableLiveData<Message> LJIIZILJ() {
        return (MutableLiveData) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        Activity activity = (Activity) getInjectionAware().get(FragmentActivity.class, null);
        LJIIZILJ().setValue(null);
        C579310Mh4.LIZJ().getClass();
        LJIIZILJ().observe(C1736950vBy.LIZLLL(activity), new AObjectS166S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupReplyAndCommentServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(524));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(525));
    }

    public final void LJIILLIIL(FragmentActivity activity, final Observer observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C579310Mh4.LIZJ().getClass();
        final LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity);
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "GroupReplyAndCommentServiceLogic_attachObserver");
        transmitHandler.post(new Runnable() { // from class: X.0lFv
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean d = true;

            @Override // java.lang.Runnable
            public final void run() {
                ((NextLiveData) this.a.c.getValue()).observe(lifecycleOwnerLIZLLL, observer, this.d);
            }
        });
    }
}
