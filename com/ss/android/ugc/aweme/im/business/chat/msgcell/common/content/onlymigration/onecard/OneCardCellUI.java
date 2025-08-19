package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onecard;

import X.C05I4;
import X.C0MXR;
import X.C0MYS;
import X.C1719570ujw;
import X.C1730700v1t;
import X.C1730710v1u;
import X.C1740710vI2;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.onecard.card.BdpCard;
import com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback;
import com.bytedance.bdp.app.onecard.card.CallHostMethodHandler;
import com.bytedance.bdp.app.onecard.card.OneCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onecard.OneCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.ImOneCardCallHostMethod;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class OneCardCellUI extends AbsCellUI<OneCardState> {
    public static final C1730710v1u Companion = new Object() { // from class: X.0v1u
    };
    public ImOneCardViewContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public FrameLayout oneCardView;
    public FrameLayout oneCardViewContainer;
    public long startBusinessTime;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final long getStartBusinessTime() {
        return this.startBusinessTime;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(OneCardCellLogic.class);
        }
        return null;
    }

    public final void setStartBusinessTime(long j) {
        this.startBusinessTime = j;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        if (getMHolderContext().getContentView() != null) {
            View contentView = getMHolderContext().getContentView();
            Intrinsics.checkNotNull(contentView);
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.si9);
        } else {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.si9);
        }
        Intrinsics.checkNotNull(frameLayout);
        this.oneCardViewContainer = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneCardViewContainer");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout, new View.OnLongClickListener() { // from class: X.0BDS
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0BDS.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0BDS c0bds, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0bds.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.one1.OneCardCellUI$onViewCreated$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_onecard_OneCardCellUI$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                View contentView2 = c0bds.a.getMHolderContext().getContentView();
                if (contentView2 != null) {
                    contentView2.performLongClick();
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1918, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((OneCardState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(OneCardState state, int i, List<? extends Object> payloads) {
        AbsCellLogic absCellLogic;
        int iLJ;
        Integer intOrNull;
        ImOneCardCallHostMethod imOneCardCallHostMethod;
        ViewGroup viewGroup;
        Integer intOrNull2;
        CellInteract cellInteractLIZ;
        C0MXR<?> c0mxr;
        AbsCellLogic absCellLogic2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        final Message currentMessage = getCurrentMessage();
        this.startBusinessTime = System.currentTimeMillis();
        ImOneCardViewContent imOneCardViewContent = this.content;
        if (imOneCardViewContent != null) {
            InterfaceC581950MlK mHolderContext = getMHolderContext();
            int iIntValue = 0;
            if (mHolderContext != null && (cellInteractLIZ = mHolderContext.LIZ()) != null && (c0mxr = cellInteractLIZ.b) != null && c0mxr.LIZIZ()) {
                CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
                if (cellInteractLIZ2 != null && (absCellLogic2 = (AbsCellLogic) cellInteractLIZ2.LJIJI(AvatarCellLogic.class)) != null) {
                    absCellLogic2.setState(AFLambdaS392S0000000_34.get$arr$(161));
                }
            } else {
                CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
                if (cellInteractLIZ3 != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ3.LJIJI(AvatarCellLogic.class)) != null) {
                    absCellLogic.setState(AFLambdaS392S0000000_34.get$arr$(162));
                }
            }
            final String schema = imOneCardViewContent.getSchema();
            if (schema == null) {
                schema = "";
            }
            String localExtValue = currentMessage.getLocalExtValue("local_one_card_height");
            if (localExtValue != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(localExtValue)) != null) {
                iLJ = intOrNull2.intValue();
            } else {
                Context contextLIZJ = C1740710vI2.LIZJ();
                Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
                String height = imOneCardViewContent.getHeight();
                if (height != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(height)) != null) {
                    iIntValue = intOrNull.intValue();
                }
                iLJ = ZoomUtils.LJ(contextLIZJ, iIntValue);
            }
            FrameLayout frameLayout = null;
            if (iLJ != 0) {
                FrameLayout frameLayout2 = this.oneCardViewContainer;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oneCardViewContainer");
                    frameLayout2 = null;
                }
                IMViewExtKt.LIZIZ(frameLayout2, iLJ);
            }
            View viewLIZIZ = C1730700v1t.LIZIZ(currentMessage, schema);
            if (viewLIZIZ != null) {
                ViewParent parent = viewLIZIZ.getParent();
                if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZIZ);
                }
                FrameLayout frameLayout3 = this.oneCardViewContainer;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oneCardViewContainer");
                    frameLayout3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
                FrameLayout frameLayout4 = this.oneCardViewContainer;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oneCardViewContainer");
                } else {
                    frameLayout = frameLayout4;
                }
                frameLayout.addView(viewLIZIZ);
                return;
            }
            OneCard oneCard = OneCard.INSTANCE;
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BdpCard bdpCardCreateCard = oneCard.createCard(context);
            CallHostMethodHandler callHostMethodHandlerLIZ = C1730700v1t.LIZ(currentMessage, getMSessionInfo(), schema);
            if ((callHostMethodHandlerLIZ instanceof ImOneCardCallHostMethod) && (imOneCardCallHostMethod = (ImOneCardCallHostMethod) callHostMethodHandlerLIZ) != null) {
                imOneCardCallHostMethod.d = ((ImOneCardCallHostMethod) callHostMethodHandlerLIZ).d;
            }
            bdpCardCreateCard.setCallHostMethodHandler(callHostMethodHandlerLIZ);
            bdpCardCreateCard.load(schema, new BdpCardLoadCallback() { // from class: X.0v1y
                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onStageInfo(String stage, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    IMLog.i("GroupVoteBaseViewHolder", "bdpOneCard.onStageInfo()");
                }

                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onSuccess(BdpCard bdpCard, String str) {
                    Intrinsics.checkNotNullParameter(bdpCard, "bdpCard");
                    IMLog.i("GroupVoteBaseViewHolder", "bdpOneCard.onSuccess()");
                    OneCardCellUI oneCardCellUI = this.LIZ;
                    oneCardCellUI.oneCardView = bdpCard;
                    FrameLayout frameLayout5 = oneCardCellUI.oneCardViewContainer;
                    FrameLayout frameLayout6 = null;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("oneCardViewContainer");
                        frameLayout5 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout5);
                    FrameLayout frameLayout7 = this.LIZ.oneCardViewContainer;
                    if (frameLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("oneCardViewContainer");
                    } else {
                        frameLayout6 = frameLayout7;
                    }
                    frameLayout6.addView(this.LIZ.oneCardView);
                    String str2 = schema;
                    Message message = currentMessage;
                    FrameLayout frameLayout8 = this.LIZ.oneCardView;
                    Intrinsics.checkNotNull(frameLayout8, "null cannot be cast to non-null type android.view.View");
                    C1730700v1t.LIZJ(frameLayout8, str2, message);
                }

                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onFail(int i2, String str, Exception exc) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bdpOneCard.load() fail: code: ");
                    sb.append(i2);
                    sb.append(", msg: ");
                    sb.append(str);
                    sb.append(", e: ");
                    if (exc != null) {
                        message = exc.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    IMLog.e("GroupVoteBaseViewHolder", StringBuilderCache.release(sb));
                }
            });
            C1719570ujw c1719570ujw = (C1719570ujw) getComponent(C1719570ujw.class);
            if (c1719570ujw != null) {
                c1719570ujw.LJIJ(imOneCardViewContent);
            }
        }
    }
}
