package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C1702850uIy;
import X.C1703070uJK;
import X.C1710010uUW;
import X.C1710020uUX;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.C561840Ltz;
import X.InterfaceC1710050uUa;
import X.InterfaceC1710060uUb;
import Y.ACListenerS71S0100000_34;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.ThreadInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.android.ugc.exview.ImImageView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadExternalInfoView extends ExViewStub {
    public ViewGroup a;
    public View b;
    public View c;
    public View d;
    public LinearLayout e;
    public ThreadInfoIconRedPointView f;
    public TextView g;
    public ImImageView h;
    public final List<C561840Ltz> i;
    public Message j;
    public String k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10663m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public C1703070uJK q;
    public boolean r;
    public final C1710010uUW s;

    /* renamed from: t, reason: collision with root package name */
    public final C1710020uUX f10664t;
    public final Lazy u;

    public final SessionInfo LIZLLL() {
        return (SessionInfo) this.l.getValue();
    }

    public final ThreadInfoServiceLogic LJ() {
        return (ThreadInfoServiceLogic) this.o.getValue();
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        if (ImThreadConfigsSetting.LIZ()) {
            return R.layout.__res_0x7f0d1baa;
        }
        return R.layout.__res_0x7f0d1ba9;
    }

    public final void LJFF() {
        this.r = true;
        if (!TextUtils.isEmpty(this.k)) {
            ThreadInfoServiceLogic threadInfoServiceLogicLJ = LJ();
            if (threadInfoServiceLogicLJ != null) {
                C1710020uUX o = this.f10664t;
                Intrinsics.checkNotNullParameter(o, "o");
                threadInfoServiceLogicLJ.h.add(o);
            }
            LJI();
        }
    }

    public final void LJII() {
        ThreadInfoServiceLogic threadInfoServiceLogicLJ;
        String str = this.k;
        if (str != null && (threadInfoServiceLogicLJ = LJ()) != null) {
            C1710010uUW iThreadInfoListener = this.s;
            Intrinsics.checkNotNullParameter(iThreadInfoListener, "iThreadInfoListener");
            Set<InterfaceC1710050uUa> set = threadInfoServiceLogicLJ.f.get(str);
            if (set != null) {
                set.remove(iThreadInfoListener);
            }
        }
        this.j = null;
        this.k = null;
    }

    public final void LJI() {
        Message message;
        ThreadInfoServiceLogic threadInfoServiceLogicLJ;
        int iIntValue;
        String str;
        if (getVisibility() == 0 && this.r) {
            ThreadInfoServiceLogic threadInfoServiceLogicLJ2 = LJ();
            int threadMessageCount = 0;
            if (threadInfoServiceLogicLJ2 != null && threadInfoServiceLogicLJ2.i && (message = this.j) != null && (threadInfoServiceLogicLJ = LJ()) != null) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getThreadId());
                if (conversationLJII != null) {
                    threadMessageCount = conversationLJII.getThreadMessageCount();
                }
                Integer num = threadInfoServiceLogicLJ.g.get(message.getThreadId());
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(threadInfoServiceLogicLJ.c.getConversationId());
                if (conversationLJII2 != null && conversationLJII != null && C1748690vUu.LIZ(message.getThreadId()) && threadMessageCount > iIntValue) {
                    IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("threadAttachedToWindow threadId:");
                    sb.append(message.getThreadId());
                    sb.append(", threadShortId:");
                    sb.append(conversationLJII.getConversationShortId());
                    sb.append(", UnreadBadgeCount:");
                    sb.append(conversationLJII.getThreadImportantUnreadBadgeCount());
                    sb.append(' ');
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    threadInfoServiceLogicLJ.g.put(message.getThreadId(), Integer.valueOf(threadMessageCount));
                    String conversationId = threadInfoServiceLogicLJ.c.getConversationId();
                    String groupCategory = ConversationExtKt.LJJJIL(conversationLJII2);
                    String groupCreateType = ConversationExtKt.LJJJJI(conversationLJII2);
                    String groupCreateTypeNew = ConversationExtKt.LJJLIIJ(conversationLJII2);
                    String conversationId2 = conversationLJII.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    String serverThreadId = String.valueOf(conversationLJII.getConversationShortId());
                    int threadImportantUnreadBadgeCount = conversationLJII.getThreadImportantUnreadBadgeCount();
                    String str2 = ProfileManager.VERSION;
                    if (threadImportantUnreadBadgeCount <= 0) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    if (!message.isSelf()) {
                        str2 = "0";
                    }
                    String str3 = C1848800y6N.LIZ;
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    Intrinsics.checkNotNullParameter(groupCategory, "groupCategory");
                    Intrinsics.checkNotNullParameter(groupCreateType, "groupCreateType");
                    Intrinsics.checkNotNullParameter(groupCreateTypeNew, "groupCreateTypeNew");
                    Intrinsics.checkNotNullParameter(serverThreadId, "serverThreadId");
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("enter_from", "chat");
                    c1849320y7D.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D.LJJIFFI("group_category", groupCategory);
                    c1849320y7D.LJJIFFI("group_create_type", groupCreateType);
                    c1849320y7D.LJJIFFI("group_create_type_new", groupCreateTypeNew);
                    c1849320y7D.LJJIFFI("client_thread_id", conversationId2);
                    c1849320y7D.LJJIFFI("server_thread_id", serverThreadId);
                    c1849320y7D.LJIL(threadMessageCount, "thread_cnt");
                    c1849320y7D.LJJIFFI("is_new_thread_dot", str);
                    c1849320y7D.LJJIFFI("is_root_message_user", str2);
                    C1866710yZG.LJFF("show_group_thread", c1849320y7D.builder());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.ThreadExternalInfoView.LJIIJ():void");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void setVisibility(int i) {
        getVisibility();
        super.setVisibility(i);
    }

    public final void LJIIJJI(Conversation conversation) {
        boolean z = false;
        if (conversation != null && conversation.getThreadImportantUnreadBadgeCount() > 0) {
            z = true;
        }
        ThreadInfoIconRedPointView threadInfoIconRedPointView = this.f;
        if (threadInfoIconRedPointView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msgCountIcon");
            threadInfoIconRedPointView = null;
        }
        threadInfoIconRedPointView.setNeedRedPoint(z);
        LJI();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0uUW] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0uUX] */
    public ThreadExternalInfoView(ViewStub viewStub) {
        super(viewStub);
        this.i = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(viewStub, 887));
        this.f10663m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(viewStub, 886));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(viewStub, 885));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(viewStub, 888));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 883));
        this.s = new InterfaceC1710050uUa() { // from class: X.0uUW
            @Override // X.InterfaceC1710050uUa
            public final void LIZIZ(String threadId) {
                Intrinsics.checkNotNullParameter(threadId, "threadId");
                IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ThreadExternalInfoView onUpdateLastMessage threadId: ");
                sb.append(threadId);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC1710050uUa
            public final void LIZ(Conversation conversation) {
                String conversationId;
                Integer numValueOf;
                Integer numValueOf2;
                IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ThreadExternalInfoView onUpdateThreadInfo threadId: ");
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                } else {
                    conversationId = null;
                }
                sb.append(conversationId);
                sb.append(", threadMessageCount:");
                if (conversation != null) {
                    numValueOf = Integer.valueOf(conversation.getThreadMessageCount());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", unreadBadgeCount:");
                if (conversation != null) {
                    numValueOf2 = Integer.valueOf(conversation.getThreadImportantUnreadBadgeCount());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (this.LIZ.getVisibility() == 0) {
                    this.LIZ.LJIIJJI(conversation);
                }
            }
        };
        this.f10664t = new InterfaceC1710060uUb() { // from class: X.0uUX
            @Override // X.InterfaceC1710060uUb
            public final void onPause() {
            }

            @Override // X.InterfaceC1710060uUb
            public final void onResume() {
                this.LIZ.LJI();
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(628));
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.wi__res_0x7f0a9390);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.z2n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.d0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._0hb_res_0x7f0aac8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.rl__res_0x7f0a7483);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (ThreadInfoIconRedPointView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._0ha_res_0x7f0aac8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.rl_), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.r0c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        ViewGroup viewGroup = this.a;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS71S0100000_34(this, 39));
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        viewGroup3.setHapticFeedbackEnabled(false);
        ViewGroup viewGroup4 = this.a;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup2 = viewGroup4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup2, new View.OnLongClickListener() { // from class: X.050x
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13264050x.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13264050x viewOnLongClickListenerC13264050x, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13264050x.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ThreadExternalInfoView$init$2", "com_ss_android_ugc_aweme_im_sdk_chat_view_ThreadExternalInfoView$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13264050x.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final void LIZJ(Message message, C1703070uJK config) {
        String conversationId;
        ThreadInfoServiceLogic threadInfoServiceLogicLJ;
        Intrinsics.checkNotNullParameter(config, "config");
        LJII();
        if (message == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "ThreadExternalInfoView msg is null");
            setVisibility(8);
            return;
        }
        this.j = message;
        this.q = config;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfoLIZLLL = LIZLLL();
        if (sessionInfoLIZLLL != null) {
            conversationId = sessionInfoLIZLLL.getConversationId();
        } else {
            conversationId = null;
        }
        if (!C1702850uIy.LIZ(c20433414qfLIZ.LJII(conversationId), message, LIZLLL())) {
            setVisibility(8);
            return;
        }
        this.k = message.getThreadId();
        LJIIJ();
        String str = this.k;
        if (str != null && (threadInfoServiceLogicLJ = LJ()) != null) {
            C1710010uUW i = this.s;
            Intrinsics.checkNotNullParameter(i, "i");
            Set<InterfaceC1710050uUa> hashSet = threadInfoServiceLogicLJ.f.get(str);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                threadInfoServiceLogicLJ.f.put(str, hashSet);
            }
            hashSet.add(i);
        }
    }
}
