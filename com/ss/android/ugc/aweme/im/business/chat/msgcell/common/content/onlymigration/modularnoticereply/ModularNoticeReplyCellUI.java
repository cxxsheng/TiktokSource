package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.modularnoticereply;

import X.C05I4;
import X.C0MYQ;
import X.C0MYS;
import X.C1722340uoP;
import X.C1726060uuP;
import X.C1743720vMt;
import X.C2234501CQz;
import X.C2249421CuH;
import X.C572130MPg;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.modularnoticereply.ModularNoticeReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ModularNoticeReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ModularNoticeReplyCellUI extends AbsCellUI<ModularNoticeReplyState> {
    public Message currentMessage;
    public int maxWidth;
    public View refContainer;
    public ModularNoticeReplyContent replyContent;
    public TextContent textContent;
    public C572130MPg textOnceViewManager;
    public IMMsgTextView textView;
    public View textWallpaperMaskView;
    public final String TAG = "ModularNoticeReplyVH";
    public final Lazy textDyDrawableBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 352));
    public String itemId = "";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final C572130MPg getTextOnceViewManager() {
        return this.textOnceViewManager;
    }

    public final View getTextWallpaperMaskView() {
        return this.textWallpaperMaskView;
    }

    private final C1722340uoP getTextDyDrawableBg() {
        return (C1722340uoP) this.textDyDrawableBg$delegate.getValue();
    }

    public final void singleClick() {
        ModularNoticeReplyState mState;
        ModularNoticeReplyContent modularNoticeReplyContent;
        String schema;
        if (this.currentMessage != null && (mState = getMState()) != null && mState.isSender() && (modularNoticeReplyContent = this.replyContent) != null && (schema = modularNoticeReplyContent.getSchema()) != null) {
            try {
                if (schema.length() != 0) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getSocialNotice().LJJIJIIJIL();
                    String strLIZ = IMExtKt.LIZ(schema, "notice_enter_notification_enter_from", "chat");
                    platformAbility.getSocialNotice().LJLJJLL();
                    platformAbility.getSocialNotice().LJJLIIIJILLIZJL();
                    C1726060uuP.LIZIZ(IMExtKt.LIZ(strLIZ, "notice_enter_notification_enter_method", "old_enter_log"), "modular_notice_reply");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.modularnoticereply.ModularNoticeReplyCellUI", "sincl", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "jump failed";
                }
                IMLog.LIZJ(message);
            }
        }
    }

    private final void updateTextBackGround() {
        WallpaperMaskCellLogic wallpaperMaskCellLogic;
        boolean z;
        WallpaperMaskCellLogic wallpaperMaskCellLogic2;
        View contentView = getMHolderContext().getContentView();
        if (contentView != null && this.textView != null && getTextDyDrawableBg() != null) {
            View view = this.textWallpaperMaskView;
            if (view != null) {
                view.setVisibility(8);
            }
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
                CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
                if (cellInteractLIZ2 != null && (wallpaperMaskCellLogic2 = (WallpaperMaskCellLogic) cellInteractLIZ2.LJIJI(WallpaperMaskCellLogic.class)) != null) {
                    wallpaperMaskCellLogic2.setMaskViewVisiblity(true);
                }
            } else {
                CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
                if (cellInteractLIZ3 != null && (wallpaperMaskCellLogic = (WallpaperMaskCellLogic) cellInteractLIZ3.LJIJI(WallpaperMaskCellLogic.class)) != null) {
                    wallpaperMaskCellLogic.setMaskViewVisiblity(false);
                }
            }
            Message message = this.currentMessage;
            if (message != null && message.isSelf()) {
                z = true;
            } else {
                z = false;
            }
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
            IMMsgTextView iMMsgTextView = this.textView;
            if (iMMsgTextView != null) {
                iMMsgTextView.setTextBackgroundResource(0);
            }
            Message message2 = this.currentMessage;
            if (message2 != null && message2.isSelf()) {
                contentView.setBackground(getTextDyDrawableBg());
            } else {
                contentView.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
    }

    public final void setTextOnceViewManager(C572130MPg c572130MPg) {
        this.textOnceViewManager = c572130MPg;
    }

    public final void setTextWallpaperMaskView(View view) {
        this.textWallpaperMaskView = view;
    }

    public static final TextContent onBindState$convert2TextContent(ModularNoticeReplyContent modularNoticeReplyContent) {
        String text;
        TextContent textContent = new TextContent();
        if (modularNoticeReplyContent != null) {
            text = modularNoticeReplyContent.getText();
        } else {
            text = null;
        }
        textContent.setText(text);
        return textContent;
    }

    private final void updateTextContent(ModularNoticeReplyState modularNoticeReplyState) {
        Message message;
        IMMsgTextView iMMsgTextView;
        TextContent textContent = this.textContent;
        if (textContent != null && modularNoticeReplyState.getSessionInfo() != null && (message = this.currentMessage) != null && (iMMsgTextView = this.textView) != null) {
            boolean z = true;
            if (!message.isSelf()) {
                z = false;
            }
            IMMsgTextViewKt.LJII(iMMsgTextView, message, textContent, false, false, z, null, null, 96);
        }
    }

    public final void bindRefText(String str) {
        String conversationId;
        boolean z;
        String str2 = str;
        View view = this.refContainer;
        if (view != null) {
            C0MYQ c0myq = new C0MYQ(view);
            if (str2 == null) {
                str2 = "";
            }
            Message message = this.currentMessage;
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            Message message2 = this.currentMessage;
            if (message2 != null && message2.isSelf()) {
                z = true;
            } else {
                z = false;
            }
            c0myq.LIZ(this.maxWidth, conversationId, str2, z, false);
            C2249421CuH.LIZIZ(c0myq, this.textView, false);
            IMMsgTextView iMMsgTextView = this.textView;
            if (iMMsgTextView != null) {
                iMMsgTextView.setGravity(8388611);
            }
        }
        updateTextBackGround();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.maxWidth = C1743720vMt.LIZ(0, context, false);
        this.textView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.xe8);
        this.refContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.view_stub_ref_msg_content);
        this.textWallpaperMaskView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._0e4_res_0x7f0aac30);
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setMaxWidthPx(this.maxWidth);
        }
        this.textOnceViewManager = (C572130MPg) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "text_once_view_manager");
        View view = this.refContainer;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2415));
        }
        View view2 = this.refContainer;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, new View.OnLongClickListener() { // from class: X.0MCO
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view3) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view3);
                    }
                    OperateMonitor.onLongClick(view3, C0MCO.class.getName());
                    return LIZ(this, view3);
                }

                public static boolean LIZ(C0MCO c0mco, View view3) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c0mco.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.modularnoticereply.ModularNoticeReplyCellUI$onViewCreated$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_modularnoticereply_ModularNoticeReplyCellUI$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ModularNoticeReplyCellUI modularNoticeReplyCellUI = c0mco.a;
                    IMMsgTextView iMMsgTextView2 = modularNoticeReplyCellUI.textView;
                    boolean zLJJJJJ = false;
                    if (iMMsgTextView2 != null) {
                        IMMsgTextViewKt.LJIIIZ(iMMsgTextView2, modularNoticeReplyCellUI.currentMessage, modularNoticeReplyCellUI.textContent, modularNoticeReplyCellUI.getMHolderContext(), false);
                    }
                    CellInteract cellInteractLIZ = c0mco.a.getMHolderContext().LIZ();
                    if (cellInteractLIZ != null) {
                        View contentView = c0mco.a.getMHolderContext().getContentView();
                        if (contentView == null) {
                            contentView = c0mco.a.getItemView();
                        }
                        zLJJJJJ = cellInteractLIZ.LJJJJJ(contentView);
                    }
                    Boolean boolValueOf = Boolean.valueOf(zLJJJJJ);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19a3, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ModularNoticeReplyState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ModularNoticeReplyState state, int i, List<? extends Object> payloads) {
        MentionTipsCellLogic mentionTipsCellLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMessage();
        ModularNoticeReplyContent content = state.getContent();
        this.replyContent = content;
        this.textContent = onBindState$convert2TextContent(content);
        updateTextContent(state);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        String refText = null;
        if (cellInteractLIZ != null && (mentionTipsCellLogic = (MentionTipsCellLogic) cellInteractLIZ.LJIJI(MentionTipsCellLogic.class)) != null) {
            mentionTipsCellLogic.bindExtraMentionTips(null, 11.0f);
        }
        ModularNoticeReplyContent modularNoticeReplyContent = this.replyContent;
        if (modularNoticeReplyContent != null) {
            refText = modularNoticeReplyContent.getRefText();
        }
        bindRefText(refText);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            Message message = this.currentMessage;
            boolean z = false;
            if (message != null && !message.isRecalled()) {
                z = true;
            }
            contentView.setEnabled(z);
        }
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setFocusable(true);
        }
        IMMsgTextView iMMsgTextView2 = this.textView;
        if (iMMsgTextView2 != null) {
            iMMsgTextView2.setFocusableInTouchMode(true);
        }
    }
}
