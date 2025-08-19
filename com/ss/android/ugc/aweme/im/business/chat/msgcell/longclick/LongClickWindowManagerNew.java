package com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick;

import X.C0LRC;
import X.C1712150uXy;
import X.C1712190uY2;
import X.C1712200uY3;
import X.C1712250uY8;
import X.C1712320uYF;
import X.C1736950vBy;
import X.C1740710vI2;
import X.C579310Mh4;
import X.InterfaceC1702370uIC;
import X.InterfaceC1709500uTh;
import X.InterfaceC1714660uc1;
import X.InterfaceC579400MhD;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMLongPressPanelAnimOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class LongClickWindowManagerNew implements InterfaceC1702370uIC, ByteXGenericLifecycleObserver {
    public static final int n;
    public static final int o;
    public final Context a;
    public final InterfaceC579400MhD b;
    public final SessionInfo c;
    public final Lazy d;
    public boolean e;
    public Message f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final ListLogicApi j;
    public final ChatPadServiceLogic k;
    public final Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final C1712190uY2 f10496m;

    @Override // X.InterfaceC1702370uIC
    public final void LIZ(InterfaceC1709500uTh longClickConfig, Message message) {
        Intrinsics.checkNotNullParameter(longClickConfig, "longClickConfig");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        dismiss();
    }

    public final C1712150uXy LJ() {
        return (C1712150uXy) this.g.getValue();
    }

    public final PopupWindow LJFF() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PopupWindow) value;
    }

    static {
        int i = HadesEmojiWindowManager.LJIJ;
        n = C1712200uY3.LIZ();
        o = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f070682);
    }

    @Override // X.InterfaceC1702370uIC
    public final void LIZIZ() {
        SelectableTextViewModel.Companion companion = SelectableTextViewModel.Companion;
        View contentView = LJFF().getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        SelectableTextViewModel fromView = companion.getFromView(contentView);
        if (fromView != null) {
            fromView.hideSelection();
        }
    }

    @Override // X.InterfaceC1702370uIC
    public final List<View> LIZJ() {
        if (!LJFF().isShowing()) {
            return null;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{((C1712320uYF) this.h.getValue()).LIZIZ, LJ().LIZ});
    }

    @Override // X.InterfaceC1702370uIC
    public final void dismiss() {
        Activity activity;
        Lifecycle lifecycle;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(LJFF());
        if (!IMLongPressPanelAnimOpt.LIZ()) {
            EventBusWrapper.unregister(this);
            Context context = this.a;
            if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                C579310Mh4.LIZJ().getClass();
                LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity);
                if (lifecycleOwnerLIZLLL != null && (lifecycle = lifecycleOwnerLIZLLL.getLifecycle()) != null) {
                    lifecycle.removeObserver(this);
                }
            }
            ListLogicApi listLogicApi = this.j;
            if (listLogicApi != null) {
                listLogicApi.unregisterMessageListener(this.f10496m);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Activity activity;
        Lifecycle lifecycle;
        EventBusWrapper.unregister(this);
        Context context = this.a;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
            C579310Mh4.LIZJ().getClass();
            LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity);
            if (lifecycleOwnerLIZLLL != null && (lifecycle = lifecycleOwnerLIZLLL.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInPadModeBackPress(C1712250uY8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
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
            dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0uY2] */
    public LongClickWindowManagerNew(Context context, InterfaceC579400MhD handlerProvider, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handlerProvider, "handlerProvider");
        this.a = context;
        this.b = handlerProvider;
        this.c = sessionInfo;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 508));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 507));
        RipsScene ripsScene = RipsScene.ChatRoom;
        this.j = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
        this.k = (ChatPadServiceLogic) RipsDslKt.getRipsService(context, ChatPadServiceLogic.class, ripsScene);
        this.l = new ALambdaS865S0100000_34(this, 509);
        this.f10496m = new InterfaceC1714660uc1() { // from class: X.0uY2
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
                if (this.a.LJFF().isShowing()) {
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
                            this.a.dismiss();
                        }
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Type inference failed for: r2v45, types: [com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v52, types: [android.view.View, java.lang.Object] */
    @Override // X.InterfaceC1702370uIC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.View r32, X.InterfaceC1709500uTh r33, com.bytedance.im.core.model.Message r34, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r35, X.AbstractC1707130uPs r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, X.C0MZQ r38) {
        /*
            Method dump skipped, instructions count: 1487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickWindowManagerNew.LIZLLL(android.view.View, X.0uTh, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, X.0uPs, kotlin.jvm.functions.Function0, X.0MZQ):void");
    }
}
