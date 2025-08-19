package com.ss.android.ugc.aweme.im.sdk.service;

import X.AnonymousClass1463;
import X.C05ZV;
import X.C1746050vQe;
import X.C530200Kk3;
import Y.ACallableS421S0100000_34;
import Y.ACallableS4S1100000_8;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes29.dex */
public final class ImAwemeDetailService implements C05ZV {
    public static final ImAwemeDetailService LIZJ = new ImAwemeDetailService();
    public final IChatRoomExternalService LIZ = ChatRoomExternalServiceImpl.LIZIZ();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(263));

    public final C530200Kk3 LIZIZ() {
        return (C530200Kk3) this.LIZIZ.getValue();
    }

    public final void LIZ(Aweme aweme, String str) {
        if (aweme == null) {
            return;
        }
        if ((AppMonitor.INSTANCE.getCurrentActivity() instanceof AnonymousClass1463) && EventBus.getDefault().hasSubscriberForEvent(C1746050vQe.class)) {
            EventBus.getDefault().post(new C1746050vQe(aweme.getAid()));
        } else {
            Task.callInBackground(new ACallableS421S0100000_34(aweme, 45));
        }
        Task.callInBackground(new ACallableS4S1100000_8(aweme, str, 8));
    }
}
