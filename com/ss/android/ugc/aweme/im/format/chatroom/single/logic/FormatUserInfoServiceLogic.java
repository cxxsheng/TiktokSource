package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C0FF8;
import X.C1719270ujS;
import X.C1853250yDY;
import X.C1854550yFe;
import X.C1856120yIB;
import X.C1866710yZG;
import X.C194975119u;
import X.C1AK7;
import X.C558860LpB;
import X.InterfaceC1728110uxi;
import Y.ACallableS129S0200000_36;
import Y.AObjectS173S0100000_36;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SingleChatPanel$UserIdEmptyException;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.SingleChatUserInfoPreloader;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class FormatUserInfoServiceLogic extends AbsUserInfoServiceLogic implements WeakHandler.IHandler {
    public final SessionInfo c;
    public final SingleSessionInfo d;
    public final WeakHandler e;
    public long f;
    public final MutableLiveData<IMUser> g;
    public final MutableLiveData<IMUser> h;
    public final C1AK7<IMUser> i;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic
    public final MutableLiveData<IMUser> LJIILLIIL() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic
    public final MutableLiveData<IMUser> LJIIZILJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic
    public final C1AK7<IMUser> LJIJ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        boolean z;
        String uid;
        String secUid;
        String secUid2;
        super.onCreate();
        EventBusWrapper.register(this);
        String conversationId = this.c.getConversationId();
        if (ConvCellSmartPredictConfig.LIZIZ() && SingleChatUserInfoPreloader.LJIIIZ(conversationId)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasTriggeredPrefetch=");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (z) {
            SingleChatUserInfoPreloader.LJIIL(conversationId, new ALambdaS920S0100000_36(this, 162));
        }
        C0FF8 c0ff8 = new C0FF8();
        IMUser fromUser = this.d.getFromUser();
        if (fromUser != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        c0ff8.LIZ.LIZ = uid;
        IMUser fromUser2 = this.d.getFromUser();
        if (fromUser2 != null) {
            secUid = fromUser2.getSecUid();
        } else {
            secUid = null;
        }
        c0ff8.LIZ.LIZIZ = secUid;
        c0ff8.LIZ.LJ = "FormatUserInfoServiceLogic-onCreate-1";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS104S0110000_36(this, z, 3));
        IMUser fromUser3 = this.d.getFromUser();
        if (fromUser3 != null && (secUid2 = fromUser3.getSecUid()) != null && secUid2.length() > 0) {
            IMUserRepository.LJII(secUid2, "FormatChatPanel-refreshData2", null);
        }
        this.f = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeUser().LJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS173S0100000_36(this, 24));
        platformAbility.getAwemeUser().LJIIJJI((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS173S0100000_36(this, 25));
    }

    public final void LJIJI(IMUser iMUser) {
        if (iMUser == null) {
            return;
        }
        this.g.setValue(iMUser);
        if (this.d.getFromUser() != null) {
            IMUser fromUser = this.d.getFromUser();
            if (fromUser != null) {
                fromUser.copy(iMUser);
                return;
            }
            return;
        }
        this.d.setFromUser(iMUser);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        IMUser fromUser = this.d.getFromUser();
        if (fromUser != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(str, uid)) {
            LJIJI(event.LIZJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatUserInfoServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.d = (SingleSessionInfo) sessionInfo;
        WeakHandler weakHandler = new WeakHandler(C558860LpB.LIZ(), this);
        QmiHandler.setName2(weakHandler, "FormatUserInfoServiceLogic_<init>_mWeakHandler");
        this.e = weakHandler;
        this.f = -1L;
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new C1AK7<>();
    }

    @Subscribe
    public final void onEvent(C1719270ujS event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        c0ff8.LIZ.LJ = "SingleUserInfoServiceLogic-onEvent";
        IMUser fromUser = this.d.getFromUser();
        String secUid = null;
        if (fromUser != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        c0ff8.LIZ.LIZ = uid;
        IMUser fromUser2 = this.d.getFromUser();
        if (fromUser2 != null) {
            secUid = fromUser2.getSecUid();
        }
        c0ff8.LIZ.LIZIZ = secUid;
        c0ff8.LIZ.LJII = !ImFetchUserCheckUidFixSettings.LIZ();
        c0ff8.LIZ("wish_flag", ProfileManager.VERSION);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS920S0100000_36(this, 164));
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public final void onUserFollowEvent(C1856120yIB c1856120yIB) {
        if (c1856120yIB != null) {
            IMUser fromUser = this.d.getFromUser();
            if (fromUser != null) {
                fromUser.setFollowStatus(c1856120yIB.LIZ.getFollowStatus());
            }
            IMUser fromUser2 = this.d.getFromUser();
            if (fromUser2 != null) {
                fromUser2.setFollowerStatus(c1856120yIB.LIZ.getFollowerStatus());
            }
            IMUser fromUser3 = this.d.getFromUser();
            if (fromUser3 != null) {
                fromUser3.setBlock(c1856120yIB.LIZ.isBlock());
            }
            IMUser.Companion companion = IMUser.Companion;
            IMUser fromUser4 = this.d.getFromUser();
            companion.getClass();
            IMUser.Companion.LJFF(fromUser4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserFollowEvent mIMUser.followStatus ");
            sb.append(c1856120yIB.LIZ.getFollowStatus());
            sb.append(" ,  mIMUser.followerStatus ");
            sb.append(c1856120yIB.LIZ.getFollowerStatus());
            sb.append(' ');
            IMLog.i("IMFollowStatusTrace", StringBuilderCache.release(sb));
            IMUser value = this.g.getValue();
            if (value != null) {
                value.setFollowStatus(c1856120yIB.LIZ.getFollowStatus());
                value.setFollowerStatus(c1856120yIB.LIZ.getFollowerStatus());
                value.setBlock(c1856120yIB.LIZ.isBlock());
                this.g.postValue(value);
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Object obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        String uid = null;
        if (i != 1) {
            if (i != 7 || (obj = msg.obj) == null) {
                return;
            }
            if (obj instanceof ApiServerException) {
                if (((ApiException) obj).getErrorCode() == 2065) {
                    IMUser fromUser = this.d.getFromUser();
                    if (fromUser != null) {
                        uid = fromUser.getUid();
                    }
                    IMUserRepository.LIZLLL(uid);
                    return;
                }
                return;
            }
            if (obj instanceof IMUser) {
                IMUser iMUser = (IMUser) obj;
                C194975119u.LIZ(this.d.getFromUser(), iMUser);
                LJIJI(iMUser);
                return;
            }
            return;
        }
        IMLog.i("SingleChatUserInfo", "handling result");
        Object obj2 = msg.obj;
        if (obj2 != null) {
            if (obj2 instanceof ApiServerException) {
                if (((ApiException) obj2).getErrorCode() == 2065) {
                    IMUser fromUser2 = this.d.getFromUser();
                    if (fromUser2 != null) {
                        uid = fromUser2.getUid();
                    }
                    IMUserRepository.LIZLLL(uid);
                }
                C1854550yFe.LJLLLL(this.c.getEnterFrom(), obj2, this.c.getConversationId());
                return;
            }
            if (obj2 instanceof IMUser) {
                IMUser iMUser2 = (IMUser) obj2;
                if (TextUtils.isEmpty(iMUser2.getUid())) {
                    C1854550yFe.LJLLLL(this.c.getEnterFrom(), new SingleChatPanel$UserIdEmptyException(), this.c.getConversationId());
                    return;
                }
                if (this.f > 0) {
                    C1854550yFe.LJLLLLLL(this.c.getEnterFrom(), System.currentTimeMillis() - this.f, iMUser2.getUid(), this.c.getConversationId());
                } else {
                    C1854550yFe.LJLLLLLL(this.c.getEnterFrom(), -1L, iMUser2.getUid(), this.c.getConversationId());
                }
                C194975119u.LIZ(this.d.getFromUser(), iMUser2);
                LJIJI(iMUser2);
                ImTask.callInBackground("SingleUserInfoServiceLogic_handleMsg", new ACallableS129S0200000_36(this, iMUser2, 5));
                IMUser fromUser3 = this.d.getFromUser();
                if (fromUser3 != null && fromUser3.isEnterprise()) {
                    this.d.setChatType(2);
                }
                this.i.LJFF(this.d.getFromUser());
                return;
            }
            try {
                if (obj2 instanceof CronetIOException) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("WHAT_QUERY_USER: ");
                    sb.append(obj2);
                    IMLog.e("SingleUserInfoServiceLogic", StringBuilderCache.release(sb));
                    C1866710yZG.LJFF("single_chat_pannel_cronet_ioexception", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_start", String.valueOf(((CronetIOException) obj2).getRequestInfo().requestStart)), TuplesKt.to("request_end", String.valueOf(((CronetIOException) obj2).getRequestInfo().requestEnd)), TuplesKt.to("duration", String.valueOf(((CronetIOException) obj2).getRequestInfo().requestEnd - ((CronetIOException) obj2).getRequestInfo().requestStart)), TuplesKt.to("extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((CronetIOException) obj2).getRequestInfo().extraInfo))));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ch.sin.log1.FormatUserInfoServiceLogic", "hquse4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
