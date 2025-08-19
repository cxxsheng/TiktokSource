package com.ss.android.ugc.aweme.im.format.tts;

import X.C1094900eUP;
import X.C1705330uMy;
import X.C1707690uQm;
import X.C1708980uSr;
import X.C1709400uTX;
import X.C1751090vYm;
import X.C1751100vYn;
import X.C1751660vZh;
import X.C1751680vZj;
import X.C1751690vZk;
import X.C1751720vZn;
import X.C1881450yx2;
import X.C470940ISb;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import X.InterfaceC1751700vZl;
import X.InterfaceC1751710vZm;
import X.InterfaceC1837770xoa;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.format.abtest.FixFormatAudioInterruptInMultiCase;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSwitchChatModeLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.tts.FormatDHSpeakServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatDHSpeakServiceLogic extends RipsServiceLogic implements InterfaceC1714660uc1 {
    public static final /* synthetic */ KProperty<Object>[] q;
    public C1751680vZj c;
    public final Lazy d;
    public final SessionInfo e;
    public final MutableLiveData<Pair<String, Boolean>> f;
    public final ReadOnlyProperty g;
    public String h;
    public String i;
    public boolean j;
    public String k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final IXrtcProxyService f10601m;
    public final Lazy n;
    public final C1751720vZn o;
    public boolean p;

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onDelMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoadOlderMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoading() {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onRecallMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void queryMessage(List list, String str) {
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        this.p = true;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        this.p = false;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onStop() {
        super.onStop();
        this.p = true;
    }

    public final FormatSwitchChatModeLogic LJIJ() {
        return (FormatSwitchChatModeLogic) this.g.getValue(this, q[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatDHSpeakServiceLogic.class, "formatSwitchChatModeLogic", "getFormatSwitchChatModeLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSwitchChatModeLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatDHSpeakServiceLogic.class, "chatListLogic", "getChatListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LJIILLIIL() {
        if (this.p) {
            IMLog.i("FormatReadServiceLogic", "onBackground, cant read");
            return;
        }
        C1751100vYn c1751100vYn = (C1751100vYn) this.n.getValue();
        if (c1751100vYn != null && c1751100vYn.LJI() > 0) {
            IMLog.i("FormatReadServiceLogic", "recording, cant read");
            LJIJJLI();
            return;
        }
        LJIJJ();
        C1751680vZj c1751680vZj = this.c;
        if (c1751680vZj != null) {
            String streamId = this.i;
            Intrinsics.checkNotNullParameter(streamId, "streamId");
            InterfaceC1751700vZl interfaceC1751700vZl = c1751680vZj.LIZ;
            if (interfaceC1751700vZl != null) {
                interfaceC1751700vZl.LIZLLL(streamId);
            }
        }
    }

    public final void LJIJJ() {
        C1751090vYm c1751090vYm;
        if (this.n.getValue() == null) {
            IMLog.i("FormatReadServiceLogic", "audioHelper is null");
            return;
        }
        if (!C470940ISb.LIZ()) {
            IMLog.i("not main thread");
            C470940ISb.LIZIZ(new Runnable() { // from class: X.0vZf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1751090vYm c1751090vYm2;
                    C1751100vYn c1751100vYn = (C1751100vYn) this.a.n.getValue();
                    if (c1751100vYn != null && (c1751090vYm2 = c1751100vYn.LJIILIIL) != null) {
                        c1751090vYm2.LJI("dh ready start speak", false);
                    }
                }
            });
            return;
        }
        C1751100vYn c1751100vYn = (C1751100vYn) this.n.getValue();
        if (c1751100vYn == null || (c1751090vYm = c1751100vYn.LJIILIIL) == null) {
            return;
        }
        c1751090vYm.LJI("dh ready start speak", false);
    }

    public final void LJIJJLI() {
        C1751660vZh second;
        InterfaceC1751700vZl interfaceC1751700vZl;
        this.i = "";
        C1751680vZj c1751680vZj = this.c;
        if (c1751680vZj != null && (interfaceC1751700vZl = c1751680vZj.LIZ) != null) {
            interfaceC1751700vZl.stopPlay();
        }
        Pair<String, C1751660vZh> pair = C1094900eUP.LIZ;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.LIZ();
            C1094900eUP.LIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        this.p = true;
        ((ListLogicApi) this.l.getValue(this, q[1])).unregisterMessageListener(this);
        C1094900eUP.LIZ = null;
        IMLog.i("FormatReadServiceLogic", "destory rtc engine");
        C1751680vZj c1751680vZj = this.c;
        if (c1751680vZj != null) {
            c1751680vZj.LIZLLL();
        }
        this.c = null;
        EventBusWrapper.unregister(this);
        this.f10601m.LJIILL(this.o);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ListLogicApi) this.l.getValue(this, q[1])).registerMessageListener(this, false);
        LJIJ().c.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881450yx2(new ALambdaS918S0100000_34(this, 745)));
        EventBusWrapper.register(this);
        this.f10601m.LJJ(this.o);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0vZn] */
    public FormatDHSpeakServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        this.e = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = new MutableLiveData<>();
        this.g = getInjectionAware().LJIIIZ(this, FormatSwitchChatModeLogic.class, null);
        this.h = "";
        this.i = "";
        this.k = "";
        this.l = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.f10601m = XrtcProxyServiceImpl.LJJIJ();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 767));
        this.o = new InterfaceC1837770xoa() { // from class: X.0vZn
            @Override // X.InterfaceC1837770xoa
            public final void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC1837770xoa
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC1837770xoa
            public final void onCallEnd() {
            }

            @Override // X.InterfaceC1837770xoa
            public final void LIZ() {
                this.LIZ.LJIJJLI();
            }
        };
        this.p = true;
    }

    public final void LJIJI(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlay ");
        sb.append(source);
        IMLog.i("FormatReadServiceLogic", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.i, "")) {
            IMLog.i("FormatReadServiceLogic", "has not receive audio Stream");
            this.j = true;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startPlay ");
        sb2.append(this.i);
        IMLog.i("FormatReadServiceLogic", StringBuilderCache.release(sb2));
        LJIILLIIL();
    }

    @Override // X.InterfaceC1714660uc1
    public final void onUpdateMessage(List<Message> list) {
        Object next;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(C1709400uTX.LJIIIZ((Message) next), this.k)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Message message = (Message) next;
            if (message != null && Intrinsics.areEqual(message.getExt().get("a:robot_review_status"), ProfileManager.VERSION)) {
                IMLog.i("FormatReadServiceLogic", "message is reviewed, stop audio play");
                LJIJJLI();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0vZg] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStartFetchAudioStream(C1707690uQm event) {
        String first;
        Integer value;
        Pair<String, C1751660vZh> pair;
        C1751660vZh second;
        Intrinsics.checkNotNullParameter(event, "event");
        String strLJIIIZ = C1709400uTX.LJIIIZ(event.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive StartFetchAudioStreamEvent: ");
        sb.append(strLJIIIZ);
        IMLog.i("FormatReadServiceLogic", StringBuilderCache.release(sb));
        if (strLJIIIZ.length() == 0) {
            IMLog.i("FormatReadServiceLogic", "invalid reqId");
            return;
        }
        ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
        if (iLiveHostOuterServiceLJ != null && iLiveHostOuterServiceLJ.LJJLI()) {
            IMLog.i("FormatReadServiceLogic", "cant start read: isInVoipCall");
            return;
        }
        if (!event.LIZIZ && LJIJ().c.getValue() != FormatChatMode.VOICE) {
            IMLog.i("FormatReadServiceLogic", "cant start read: not voice mode");
            return;
        }
        if (Intrinsics.areEqual(this.k, strLJIIIZ)) {
            IMLog.i("FormatReadServiceLogic", "cant start read: already start");
            return;
        }
        this.k = strLJIIIZ;
        LJIJJ();
        LJIJJLI();
        String convId = this.e.getConversationId();
        ?? r5 = new InterfaceC1751710vZm() { // from class: X.0vZg
            @Override // X.InterfaceC1751710vZm
            public final void onComplete() {
                FormatDHSpeakServiceLogic formatDHSpeakServiceLogic = this.LIZ;
                formatDHSpeakServiceLogic.LJIIZILJ(formatDHSpeakServiceLogic.i, true, null);
                C1094900eUP.LIZ = null;
                FormatDHSpeakServiceLogic formatDHSpeakServiceLogic2 = this.LIZ;
                formatDHSpeakServiceLogic2.getClass();
                formatDHSpeakServiceLogic2.h = "";
                if (!((Boolean) FixFormatAudioInterruptInMultiCase.LIZ.getValue()).booleanValue()) {
                    this.LIZ.k = "";
                }
            }

            @Override // X.InterfaceC1751710vZm
            public final void LIZ(C1751690vZk audioData) {
                Intrinsics.checkNotNullParameter(audioData, "audioData");
                FormatDHSpeakServiceLogic formatDHSpeakServiceLogic = this.LIZ;
                String str = audioData.LJ;
                formatDHSpeakServiceLogic.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                formatDHSpeakServiceLogic.h = str;
                FormatDHSpeakServiceLogic formatDHSpeakServiceLogic2 = this.LIZ;
                String str2 = audioData.LJ;
                formatDHSpeakServiceLogic2.i = str2;
                if (audioData.LIZLLL > 0 && audioData.LIZJ > 0) {
                    formatDHSpeakServiceLogic2.LJIIZILJ(str2, false, audioData);
                }
                FormatDHSpeakServiceLogic formatDHSpeakServiceLogic3 = this.LIZ;
                if (formatDHSpeakServiceLogic3.j) {
                    formatDHSpeakServiceLogic3.LJIILLIIL();
                    this.LIZ.j = false;
                }
            }

            @Override // X.InterfaceC1751710vZm
            public final void onError(Throwable th) {
                String message;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onError: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                IMLog.i("FormatReadServiceLogic", StringBuilderCache.release(sb2));
                this.LIZ.LJIJJLI();
                if (!((Boolean) FixFormatAudioInterruptInMultiCase.LIZ.getValue()).booleanValue()) {
                    this.LIZ.k = "";
                }
            }
        };
        Intrinsics.checkNotNullParameter(convId, "convId");
        String strLJIIIZ2 = C1709400uTX.LJIIIZ(event.LIZ);
        Pair<String, C1751660vZh> pair2 = C1094900eUP.LIZ;
        if (pair2 != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ2, first)) {
            IMLog.i("StreamFetcherBackend", "same reqId is requesting");
            return;
        }
        Pair<String, C1751660vZh> pair3 = C1094900eUP.LIZ;
        if (pair3 != null && (second = pair3.getSecond()) != null) {
            second.LIZ();
            C1094900eUP.LIZ = null;
        }
        if (event.LIZIZ) {
            C1751660vZh c1751660vZh = new C1751660vZh(convId, event.LIZ, r5);
            c1751660vZh.LIZIZ(event.LIZJ);
            pair = new Pair<>(strLJIIIZ2, c1751660vZh);
        } else {
            C1751660vZh c1751660vZh2 = new C1751660vZh(convId, event.LIZ, r5);
            synchronized (c1751660vZh2) {
                Integer value2 = c1751660vZh2.LIZLLL.getValue();
                if ((value2 == null || value2.intValue() != 1) && ((value = c1751660vZh2.LIZLLL.getValue()) == null || value.intValue() != 3)) {
                    c1751660vZh2.LIZLLL.onNext(1);
                    c1751660vZh2.LJII.LIZJ(c1751660vZh2.LJ);
                }
            }
            pair = new Pair<>(strLJIIIZ2, c1751660vZh2);
        }
        C1094900eUP.LIZ = pair;
    }

    @Override // X.InterfaceC1714660uc1
    public final void newMessageArrive(List<Message> list, int i) {
        if (list != null && (!list.isEmpty())) {
            Message message = list.get(0);
            if (C1705330uMy.LIZJ(message)) {
                FormatChatMode value = LJIJ().c.getValue();
                FormatChatMode formatChatMode = FormatChatMode.VOICE;
                if (value != formatChatMode) {
                    IMLog.i("FormatReadServiceLogic", "intercept realtime message early");
                    return;
                }
                boolean zLJIIJ = C1708980uSr.LJIIJ(message);
                boolean zAreEqual = Intrinsics.areEqual(message.getLocalExtValue("extra_has_quested_stream_audio"), ProfileManager.VERSION);
                if (!zLJIIJ || !zAreEqual) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isStreamNotFinished ");
                    sb.append(!zLJIIJ);
                    sb.append(" || hasNotRequestAudio ");
                    sb.append(!zAreEqual);
                    IMLog.i("FormatReadServiceLogic", StringBuilderCache.release(sb));
                    String strLJIIIZ = C1709400uTX.LJIIIZ(message);
                    if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                        message.addLocalExt("extra_has_quested_stream_audio", ProfileManager.VERSION);
                        if (C1709400uTX.LJIIJJI(message)) {
                            String strLJIIIZ2 = C1709400uTX.LJIIIZ(new C1707690uQm(message).LIZ);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("receive StartFetchAudioStreamEvent: ");
                            sb2.append(strLJIIIZ2);
                            IMLog.i("FormatReadServiceLogic", StringBuilderCache.release(sb2));
                            if (strLJIIIZ2.length() == 0) {
                                IMLog.i("FormatReadServiceLogic", "invalid reqId");
                            } else {
                                ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
                                if (iLiveHostOuterServiceLJ != null && iLiveHostOuterServiceLJ.LJJLI()) {
                                    IMLog.i("FormatReadServiceLogic", "cant start read: isInVoipCall");
                                } else if (LJIJ().c.getValue() != formatChatMode) {
                                    IMLog.i("FormatReadServiceLogic", "cant start read: not voice mode");
                                } else if (Intrinsics.areEqual(this.k, strLJIIIZ2)) {
                                    IMLog.i("FormatReadServiceLogic", "cant start read: already start");
                                } else {
                                    LJIJJ();
                                    LJIJJLI();
                                }
                            }
                        } else {
                            onStartFetchAudioStream(new C1707690uQm(message));
                        }
                        if (zLJIIJ) {
                            LJIJI("not stream");
                        }
                    }
                }
            }
        }
    }

    public final void LJIIZILJ(String str, boolean z, C1751690vZk c1751690vZk) {
        int i;
        int i2;
        String str2;
        Integer numValueOf;
        ByteBuffer byteBuffer = null;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed ");
            if (c1751690vZk != null) {
                str2 = c1751690vZk.LJ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(": ");
            if (c1751690vZk != null) {
                numValueOf = Integer.valueOf(c1751690vZk.LIZ);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
        }
        C1751680vZj c1751680vZj = this.c;
        if (c1751680vZj != null) {
            if (c1751690vZk != null) {
                byteBuffer = c1751690vZk.LIZIZ;
            }
            if (c1751690vZk != null) {
                i = c1751690vZk.LIZJ;
                i2 = c1751690vZk.LIZLLL;
            } else {
                i = 0;
                i2 = 0;
            }
            c1751680vZj.LIZ(str, z, byteBuffer, i, i2);
        }
    }
}
