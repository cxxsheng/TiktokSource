package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newsystem;

import X.C05I4;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1729600v07;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C20553215Nv;
import X.C2234501CQz;
import X.C571090MLg;
import X.C581730Mky;
import X.C581780Ml3;
import X.C581790Ml4;
import X.C581800Ml5;
import X.C581830Ml8;
import X.C581850MlA;
import X.InterfaceC581370MkO;
import X.InterfaceC581770Ml2;
import X.InterfaceC581950MlK;
import X.ViewOnTouchListenerC1212470hY2;
import Y.ACListenerS1S0400000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.ChatCallNotGetGuideNoticeComponent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.TextGuideNoticeComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class NewSystemCellUI extends AbsCellUI<NewSystemState> implements Observer<ChatRoomState> {
    public static final C581780Ml3 Companion = new Object() { // from class: X.0Ml3
    };
    public InterfaceC581770Ml2 component;
    public SystemContent content;
    public Conversation conversation;
    public RemoteImageView leftIconIv;
    public LinearLayout llContent;
    public Message message;
    public RemoteImageView rightIconIv;
    public SessionInfo sessionInfo;
    public TextView textView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final boolean isGroupChat() {
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null) {
            return sessionInfo.isGroupChat();
        }
        return false;
    }

    public final boolean canShowLongClickMenu() {
        InterfaceC581770Ml2 interfaceC581770Ml2 = this.component;
        if (interfaceC581770Ml2 != null) {
            Intrinsics.checkNotNull(interfaceC581770Ml2);
            if (!interfaceC581770Ml2.LJ()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setNoticeColorFixed() {
        /*
            r4 = this;
            android.widget.TextView r3 = r4.textView
            if (r3 != 0) goto La
            java.lang.String r0 = "textView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = 0
        La:
            X.0MlK r0 = r4.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
            r2 = 0
            if (r0 == 0) goto L2f
            boolean r0 = r0.isWallpaperFinalSet()
            r1 = 1
            if (r0 != r1) goto L2f
        L1c:
            android.view.View r0 = r4.getItemView()
            android.content.Context r0 = r0.getContext()
            com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIILL(r0, r3, r1)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.rightIconIv
            if (r0 == 0) goto L2e
            com.bytedance.im.sugar.input.IMViewExtKt.LJFF(r0, r2)
        L2e:
            return
        L2f:
            r1 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newsystem.NewSystemCellUI.setNoticeColorFixed():void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        SystemContent.Key[] template;
        SystemContent.Key key;
        Map<String, String> extra;
        String conversationId;
        Map<String, String> extra2;
        String conversationId2;
        String str;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        SystemContent systemContent = this.content;
        if (systemContent != null) {
            String str2 = null;
            if (systemContent.getScene() != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (systemContent.getType() == 164) {
                    linkedHashMap.put("activity_name", "incentive_chat");
                }
                if (systemContent.getType() == 152) {
                    Map<String, String> mobExt = systemContent.getMobExt();
                    if (mobExt == null || (str = mobExt.get("notice_text")) == null) {
                        str = "";
                    }
                    linkedHashMap.put("notice_text", str);
                }
                String scene = systemContent.getScene();
                Message message = this.message;
                if (message != null) {
                    conversationId2 = message.getConversationId();
                } else {
                    conversationId2 = null;
                }
                C1854550yFe.LJJJJJ(scene, conversationId2, this.sessionInfo, linkedHashMap);
            } else {
                SystemContent.Key[] template2 = systemContent.getTemplate();
                if (template2 != null && template2.length != 0 && (template = systemContent.getTemplate()) != null && (key = template[0]) != null && (extra = key.getExtra()) != null) {
                    String str3 = extra.get(Scene.SCENE_SERVICE);
                    Message message2 = this.message;
                    if (message2 != null) {
                        conversationId = message2.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    C1854550yFe.LJJJJJ(str3, conversationId, this.sessionInfo, null);
                }
            }
            if (systemContent.getTemplate() != null) {
                SystemContent.Key[] template3 = systemContent.getTemplate();
                Intrinsics.checkNotNull(template3);
                if (template3.length != 0) {
                    SystemContent.Key[] template4 = systemContent.getTemplate();
                    Intrinsics.checkNotNull(template4);
                    SystemContent.Key key2 = template4[0];
                    if (key2 != null && (extra2 = key2.getExtra()) != null) {
                        str2 = extra2.get("is_enterprise_user_notice");
                    }
                    if (TextUtils.equals(ProfileManager.VERSION, str2)) {
                        C571090MLg.LJ(this.message, "enterprise_show_company_message");
                    }
                }
            }
            if (C1854550yFe.LJJIL(this.message) || C1854550yFe.LJJIZ(this.message) || C1854550yFe.LJJIJLIJ(this.message)) {
                C1724700usD.LJIILIIL(this.message);
            }
            InterfaceC581770Ml2 interfaceC581770Ml2 = this.component;
            if (interfaceC581770Ml2 != null) {
                Message message3 = this.message;
                Intrinsics.checkNotNull(message3);
                interfaceC581770Ml2.LJII(message3, this.sessionInfo, systemContent);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        C1754270vdu.LJFF().LJJIIJ();
    }

    private final void bindLeftIcon(SystemContent systemContent) {
        InterfaceC581770Ml2 interfaceC581770Ml2;
        RemoteImageView remoteImageView = this.leftIconIv;
        if (remoteImageView != null && (interfaceC581770Ml2 = this.component) != null) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            boolean z = false;
            if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
                z = true;
            }
            interfaceC581770Ml2.LJFF(systemContent, remoteImageView, z);
        }
    }

    private final void bindRightIcon(SystemContent systemContent) {
        InterfaceC581770Ml2 interfaceC581770Ml2;
        RemoteImageView remoteImageView = this.rightIconIv;
        if (remoteImageView != null && (interfaceC581770Ml2 = this.component) != null) {
            TextView textView = this.textView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView = null;
            }
            interfaceC581770Ml2.LJIIIIZZ(systemContent, remoteImageView, textView.getCurrentTextColor());
        }
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchLinearLayout) && (interceptTouchLinearLayout = (InterceptTouchLinearLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMessageQueried(C581730Mky event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Message> list = event.LIZ;
        TextView textView = this.textView;
        Object obj = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        Message message = this.message;
        Intrinsics.checkNotNull(message);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!C1729600v07.LJJJJIZL((Message) next)) {
                obj = next;
                break;
            }
        }
        MessageViewHelper.LJIIJJI(textView, "msg", message);
        MessageViewHelper.LJIIJJI(textView, "last_non_system_msg", (Message) obj);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.llContent = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pfu);
        this.leftIconIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.v_1_res_0x7f0a921f);
        this.rightIconIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.v_c_res_0x7f0a91dc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final InterfaceC581770Ml2 queryComponents(SystemContent systemContent) {
        Integer numValueOf;
        InterfaceC581370MkO interfaceC581370MkOLJIIIZ = C20553215Nv.LIZIZ.LJIIIZ();
        Integer numValueOf2 = null;
        if (systemContent != null) {
            numValueOf2 = Integer.valueOf(systemContent.getType());
        }
        InterfaceC581770Ml2 interfaceC581770Ml2LIZ = interfaceC581370MkOLJIIIZ.LIZ(numValueOf2);
        if (!(interfaceC581770Ml2LIZ instanceof InterfaceC581770Ml2) || interfaceC581770Ml2LIZ == null) {
            if (systemContent != null && (numValueOf = Integer.valueOf(systemContent.getType())) != null) {
                if (numValueOf.intValue() == 152) {
                    return new C581850MlA();
                }
                if (numValueOf.intValue() != 196 && numValueOf.intValue() != 249) {
                    if (numValueOf.intValue() == 206) {
                        return new C581830Ml8();
                    }
                    if (numValueOf.intValue() == 133) {
                        return new ChatCallNotGetGuideNoticeComponent();
                    }
                    if (numValueOf.intValue() == 100) {
                        if (Intrinsics.areEqual(systemContent.getScene(), "text_notice")) {
                            return new TextGuideNoticeComponent();
                        }
                        return new C581800Ml5();
                    }
                } else {
                    return new C581790Ml4();
                }
            }
            return new C581800Ml5();
        }
        return interfaceC581770Ml2LIZ;
    }

    private final void bindComponent(Message message, SystemContent systemContent) {
        InterfaceC581770Ml2 interfaceC581770Ml2QueryComponents = queryComponents(systemContent);
        this.component = interfaceC581770Ml2QueryComponents;
        if (interfaceC581770Ml2QueryComponents != null) {
            interfaceC581770Ml2QueryComponents.LIZIZ(message, systemContent);
        }
        InterfaceC581770Ml2 interfaceC581770Ml2 = this.component;
        if (interfaceC581770Ml2 != null) {
            interfaceC581770Ml2.LIZLLL(getItemView());
        }
    }

    private final void bindTitle(Message message, SystemContent systemContent) {
        InterfaceC581770Ml2 interfaceC581770Ml2 = this.component;
        if (interfaceC581770Ml2 != null) {
            TextView textView = this.textView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView = null;
            }
            interfaceC581770Ml2.LIZJ(message, systemContent, textView, isGroupChat());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1990, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public final void onFullClick(Message message, SystemContent systemContent) {
        String strLIZ;
        InterfaceC581770Ml2 interfaceC581770Ml2;
        if (systemContent == null || (strLIZ = systemContent.getStyle()) == null) {
            InterfaceC581770Ml2 interfaceC581770Ml22 = this.component;
            if (interfaceC581770Ml22 != null) {
                strLIZ = interfaceC581770Ml22.LIZ();
            } else {
                strLIZ = null;
            }
        }
        if (Intrinsics.areEqual(strLIZ, SystemContent.StyleType.FULL_ACTION) && (interfaceC581770Ml2 = this.component) != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC581770Ml2.LJI(message, systemContent, context, this.sessionInfo);
        }
    }

    private final void bindFullClickListener(Message message, SystemContent systemContent) {
        LinearLayout linearLayout = this.llContent;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS1S0400000_2(linearLayout, message, systemContent, this, 21));
        }
        TextView textView = this.textView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        if (ViewOnTouchListenerC1212470hY2.a == null) {
            ViewOnTouchListenerC1212470hY2.a = new ViewOnTouchListenerC1212470hY2();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, ViewOnTouchListenerC1212470hY2.a);
        TextView textView3 = this.textView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
        } else {
            textView2 = textView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS1S0400000_2(textView2, message, systemContent, this, 22));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((NewSystemState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(NewSystemState state, int i, List<? extends Object> payloads) {
        boolean z;
        Integer numValueOf;
        SystemContent.Key[] template;
        String str;
        String string;
        Long lValueOf;
        Member member;
        Member member2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        this.message = message;
        if (message == null) {
            return;
        }
        this.content = state.getContent();
        this.sessionInfo = state.getSessionInfo();
        this.conversation = C1723450uqC.LIZ().LJII(message.getConversationId());
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        Context context = getItemView().getContext();
        LinearLayout linearLayout = this.llContent;
        TextView textView = this.textView;
        Integer numValueOf2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
            z = true;
        } else {
            z = false;
        }
        MessageViewHelper.LIZ(context, linearLayout, textView, z);
        setNoticeColorFixed();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content type = ");
        SystemContent systemContent = this.content;
        if (systemContent != null) {
            numValueOf = Integer.valueOf(systemContent.getType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.LIZ(StringBuilderCache.release(sb));
        SystemContent systemContent2 = this.content;
        if (systemContent2 != null && (template = systemContent2.getTemplate()) != null) {
            int length = template.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Map<String, String> extra = template[i2].getExtra();
                if (extra != null) {
                    str = extra.get(Scene.SCENE_SERVICE);
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "bad_user_clean")) {
                    String str2 = C1848800y6N.LIZ;
                    Conversation conversation = this.conversation;
                    if (conversation != null && (member2 = conversation.getMember()) != null) {
                        string = Long.valueOf(member2.getUid()).toString();
                    } else {
                        string = null;
                    }
                    Conversation conversation2 = this.conversation;
                    if (conversation2 != null) {
                        lValueOf = Long.valueOf(conversation2.getConversationShortId());
                    } else {
                        lValueOf = null;
                    }
                    Conversation conversation3 = this.conversation;
                    if (conversation3 != null && (member = conversation3.getMember()) != null) {
                        numValueOf2 = Integer.valueOf(member.getRole());
                    }
                    C1848800y6N.LJJLJ(numValueOf2, lValueOf, string);
                } else {
                    i2++;
                }
            }
        }
        bindComponent(message, this.content);
        bindLeftIcon(this.content);
        bindTitle(message, this.content);
        bindRightIcon(this.content);
        bindFullClickListener(message, this.content);
        StateHelper stateHelper = StateHelper.LIZ;
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        stateHelper.getClass();
        StateHelper.LJJ(mHolderContext, 16);
    }
}
