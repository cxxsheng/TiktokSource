package com.ss.android.ugc.aweme.im.business.readedpage.hades.guide;

import X.C0LRC;
import X.C1712200uY3;
import X.C1712230uY6;
import X.C1712250uY8;
import X.InterfaceC1714660uc1;
import android.content.Context;
import android.text.TextUtils;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class HadesGuideWindowManager implements ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final int f10552m;
    public final Context a;
    public final SessionInfo b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public Message f;
    public final ListLogicApi g;
    public final InputApi h;
    public final InputDrawerApi i;
    public final ChatPadServiceLogic j;
    public final Function0<Unit> k;
    public final C1712230uY6 l;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(LIZ());
    }

    static {
        int i = HadesEmojiWindowManager.LJIJ;
        f10552m = C1712200uY3.LIZ();
    }

    public final PopupWindow LIZ() {
        return (PopupWindow) this.c.getValue();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInPadModeBackPress(C1712250uY8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(LIZ());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageRecalled(C0LRC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Message message = this.f;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (Intrinsics.areEqual(str, message.getUuid())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(LIZ());
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0uY6] */
    public HadesGuideWindowManager(Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = sessionInfo;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 707));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 708));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 705));
        RipsScene ripsScene = RipsScene.ChatRoom;
        this.g = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
        this.h = (InputApi) RipsDslKt.getRipsService(context, InputApi.class, ripsScene);
        this.i = (InputDrawerApi) RipsDslKt.getRipsService(context, InputDrawerApi.class, ripsScene);
        this.j = (ChatPadServiceLogic) RipsDslKt.getRipsService(context, ChatPadServiceLogic.class, ripsScene);
        this.k = new ALambdaS865S0100000_34(this, 706);
        this.l = new InterfaceC1714660uc1() { // from class: X.0uY6
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void newMessageArrive(List list, int i) {
            }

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
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void queryMessage(List list, String str) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onRecallMessage(Message message) {
                if (this.a.LIZ().isShowing()) {
                    Message message2 = this.a.f;
                    String uuid = null;
                    if (message2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                        message2 = null;
                    }
                    if (message2.getUuid() != null) {
                        Message message3 = this.a.f;
                        if (message3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                            message3 = null;
                        }
                        String uuid2 = message3.getUuid();
                        if (message != null) {
                            uuid = message.getUuid();
                        }
                        if (TextUtils.equals(uuid2, uuid)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.a.LIZ());
                        }
                    }
                }
            }
        };
    }
}
