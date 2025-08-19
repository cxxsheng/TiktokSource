package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single;

import X.C0FF8;
import X.C0FQE;
import X.C1354600lFH;
import X.C1719270ujS;
import X.C1853250yDY;
import X.C1854550yFe;
import X.C1856120yIB;
import X.C1856470yIk;
import X.C1866710yZG;
import X.C194975119u;
import X.C1AK7;
import X.C20437814rN;
import X.C558860LpB;
import X.C568800MCl;
import X.C928630aAE;
import X.InterfaceC1728110uxi;
import X.InterfaceC20352914dg;
import Y.ACallableS129S0200000_36;
import Y.AObjectS171S0100000_34;
import Y.AObjectS173S0100000_36;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.im.core.model.TraceStruct;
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
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class SingleUserInfoServiceLogic extends AbsUserInfoServiceLogic implements WeakHandler.IHandler, InterfaceC20352914dg {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10523m;
    public final SessionInfo c;
    public final SingleSessionInfo d;
    public final WeakHandler e;
    public long f;
    public final ReadOnlyProperty g;
    public final int h;
    public final MutableLiveData<IMUser> i;
    public final MutableLiveData<IMUser> j;
    public final C1AK7<IMUser> k;
    public final CoroutineScope l;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic
    public final MutableLiveData<IMUser> LJIILLIIL() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic
    public final MutableLiveData<IMUser> LJIIZILJ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic
    public final C1AK7<IMUser> LJIJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        C20437814rN.LJII();
        WsDependImpl.a.LJII(this);
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleUserInfoServiceLogic.class, "userLabel", "getUserLabel()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/SingleUserLabelServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        f10523m = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        boolean z;
        String uid;
        String secUid;
        String secUid2;
        super.onCreate();
        C20437814rN.LJII();
        WsDependImpl.a.LJFF(this);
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
            SingleChatUserInfoPreloader.LJIIL(conversationId, new ALambdaS920S0100000_36(this, 137));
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
        c0ff8.LIZ.LJ = "SingleUserInfoServiceLogic-onCreate-1";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS104S0110000_36(this, z, 2));
        IMUser fromUser3 = this.d.getFromUser();
        if (fromUser3 != null && (secUid2 = fromUser3.getSecUid()) != null && secUid2.length() > 0) {
            IMUserRepository.LJII(secUid2, "SingleChatPanel-refreshData2", null);
        }
        this.f = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeUser().LJI((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 107));
        platformAbility.getAwemeUser().LJIIIZ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 108));
        platformAbility.getAwemeUser().LJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS173S0100000_36(this, 18));
        platformAbility.getAwemeUser().LJIIJJI((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS173S0100000_36(this, 19));
        SingleUserLabelServiceLogic singleUserLabelServiceLogic = (SingleUserLabelServiceLogic) this.g.getValue(this, f10523m[0]);
        if (singleUserLabelServiceLogic != null) {
            singleUserLabelServiceLogic.LJIJI(new AObjectS173S0100000_36(this, 17));
        }
    }

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
    }

    public final void LJIJI(IMUser iMUser) {
        if (iMUser == null) {
            return;
        }
        this.i.setValue(iMUser);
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
    public SingleUserInfoServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.d = (SingleSessionInfo) sessionInfo;
        WeakHandler weakHandler = new WeakHandler(C558860LpB.LIZ(), this);
        QmiHandler.setName2(weakHandler, "SingleUserInfoServiceLogic_<init>_mWeakHandler");
        this.e = weakHandler;
        this.f = -1L;
        this.g = getInjectionAware().LJI(this, SingleUserLabelServiceLogic.class, null);
        this.h = 1;
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new C1AK7<>();
        this.l = (CoroutineScope) getInjectionAware().get(CoroutineScope.class, null);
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
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS920S0100000_36(this, 139));
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public final void onUserFollowEvent(C928630aAE c928630aAE) {
        Object obj;
        if (c928630aAE != null && (obj = c928630aAE.LIZIZ) != null && (obj instanceof User)) {
            String uid = ((User) obj).getUid();
            IMUser fromUser = this.d.getFromUser();
            String uid2 = null;
            if (fromUser != null) {
                uid2 = fromUser.getUid();
            }
            if (Intrinsics.areEqual(uid, uid2)) {
                IMUser fromUser2 = this.d.getFromUser();
                if (fromUser2 != null) {
                    fromUser2.setFollowStatus(c928630aAE.LIZ);
                }
                IMUser fromUser3 = this.d.getFromUser();
                if (fromUser3 != null) {
                    IMUser.Companion.getClass();
                    IMUser.Companion.LIZ(fromUser3);
                }
            }
        }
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
            IMUser value = this.i.getValue();
            if (value != null) {
                value.setFollowStatus(c1856120yIB.LIZ.getFollowStatus());
                value.setFollowerStatus(c1856120yIB.LIZ.getFollowerStatus());
                value.setBlock(c1856120yIB.LIZ.isBlock());
                this.i.postValue(value);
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
                ImTask.callInBackground("SingleUserInfoServiceLogic_handleMsg", new ACallableS129S0200000_36(this, iMUser2, 4));
                IMUser fromUser3 = this.d.getFromUser();
                if (fromUser3 != null && fromUser3.isEnterprise()) {
                    this.d.setChatType(2);
                }
                this.k.LJFF(this.d.getFromUser());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.sin.sin11", "hquse4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceStruct) {
        String uid;
        boolean z;
        String uid2;
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
        if (channelMsg.getService() == 1015 && channelMsg.getMethod() == 1) {
            if (!C568800MCl.LJ()) {
                IMLog.LIZJ("onReceivedMsg but not login");
                return;
            }
            String secUid = null;
            try {
                byte[] payload = channelMsg.getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                IMFollowWsPayload iMFollowWsPayload = (IMFollowWsPayload) GsonUtil.LJ(IMFollowWsPayload.class, new String(payload, Charsets.UTF_8));
                if (iMFollowWsPayload != null) {
                    String strLIZ = C0FQE.LIZ();
                    IMUser fromUser = this.d.getFromUser();
                    if (fromUser != null && (uid = fromUser.getUid()) != null) {
                        boolean z2 = false;
                        if (Intrinsics.areEqual(strLIZ, String.valueOf(iMFollowWsPayload.getFromUserId())) && Intrinsics.areEqual(uid, String.valueOf(iMFollowWsPayload.getToUserId()))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Intrinsics.areEqual(uid, String.valueOf(iMFollowWsPayload.getFromUserId())) && Intrinsics.areEqual(strLIZ, String.valueOf(iMFollowWsPayload.getToUserId()))) {
                            z2 = true;
                        }
                        if (!z && !z2) {
                            IMLog iMLog = IMLog.LIZ;
                            return;
                        }
                        IMLog.i("onReceivedMsg: " + iMFollowWsPayload.getAction());
                        if (iMFollowWsPayload.getAction() == this.h) {
                            C0FF8 c0ff8 = new C0FF8();
                            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                            c0ff8.LIZ.LJ = "SingleUserInfoServiceLogic-onReceivedFollowMsg";
                            IMUser fromUser2 = this.d.getFromUser();
                            if (fromUser2 != null) {
                                uid2 = fromUser2.getUid();
                            } else {
                                uid2 = null;
                            }
                            c0ff8.LIZ.LIZ = uid2;
                            IMUser fromUser3 = this.d.getFromUser();
                            if (fromUser3 != null) {
                                secUid = fromUser3.getSecUid();
                            }
                            c0ff8.LIZ.LIZIZ = secUid;
                            c0ff8.LIZ.LJII = !ImFetchUserCheckUidFixSettings.LIZ();
                            c0ff8.LIZ("wish_flag", ProfileManager.VERSION);
                            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS920S0100000_36(this, 140));
                            return;
                        }
                        IMLog.LIZJ("Unknown action: " + iMFollowWsPayload.getAction());
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.sin.sin11", "orec3ms", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(th);
            }
            IMLog.LIZJ("onReceivedMsg payload null");
        }
    }
}
