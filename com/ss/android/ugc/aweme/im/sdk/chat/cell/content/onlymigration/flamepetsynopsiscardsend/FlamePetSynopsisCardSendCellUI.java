package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0XNL;
import X.C1703850uKa;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747640vTD;
import X.C1747740vTN;
import X.C1747770vTQ;
import X.C1747790vTS;
import X.C1748100vTx;
import X.C20433414qf;
import X.C577040MdP;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardArgeeViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS6S0201100_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FlamePetSynopsisCardSendCellUI extends BaseFlamePetSynopsisCardCellUI<FlamePetSynopsisCardSendState> {
    public static final C1747790vTS Companion = new Object() { // from class: X.0vTS
    };
    public boolean isCanClick = true;
    public int status;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String cardType() {
        return "invite";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean isCanClick() {
        return this.isCanClick;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public void setActionBarClick() {
        DuxTextView actionTv = getActionTv();
        if (actionTv != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(actionTv, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendCellUI.setActionBarClick.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String conversationId;
                    String string;
                    String string2;
                    int petId;
                    String conversationId2;
                    anonymousClass1.getClass();
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    SessionInfo mSessionInfo = FlamePetSynopsisCardSendCellUI.this.getMSessionInfo();
                    String simpleName = null;
                    if (mSessionInfo != null) {
                        conversationId = mSessionInfo.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                    if (!FlamePetSynopsisCardSendCellUI.this.isCanClick()) {
                        IMLog.i("zyh ttt isCanclick actionTv false");
                    } else if (!NoDoubleClickUtils.isDoubleClick(view) && FlamePetSynopsisCardSendCellUI.this.getStatus() != 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("valid ");
                        sb.append(FlamePetSynopsisCardSendCellUI.this.isInvalidForInvite(conversationLJII));
                        String strRelease = StringBuilderCache.release(sb);
                        if (conversationLJII != null) {
                            string2 = Long.valueOf(conversationLJII.getConversationShortId()).toString();
                        } else {
                            string2 = null;
                        }
                        IMLog.i(C1748100vTx.LIZ(strRelease, "invite_card", string2, String.valueOf(FlamePetSynopsisCardSendCellUI.this.getCurrentMessage().getMsgId()), "FlamePetSynopsisCardViewHolder.kt", "didClick", "邀请卡片点击", 2));
                        String str = "";
                        if (FlamePetSynopsisCardSendCellUI.this.isInvalidForInvite(conversationLJII)) {
                            DuxToast.showToast(C1740710vI2.LIZJ(), "该功能暂不支持使用", (Drawable) null);
                        } else {
                            FlamePetSynopsisCardSendCellUI.this.setCanClick(false);
                            FlamePetSynopsisContent content = FlamePetSynopsisCardSendCellUI.this.getContent();
                            if ((content instanceof FlamePetSynopsisContent) && content != null) {
                                petId = content.getPetId();
                            } else {
                                petId = 0;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                            SessionInfo mSessionInfo2 = FlamePetSynopsisCardSendCellUI.this.getMSessionInfo();
                            if (mSessionInfo2 != null && (conversationId2 = mSessionInfo2.getConversationId()) != null) {
                                str = conversationId2;
                            }
                            ALambdaS6S0201100_34 aLambdaS6S0201100_34 = new ALambdaS6S0201100_34(FlamePetSynopsisCardSendCellUI.this, conversationLJII, petId, jCurrentTimeMillis, 1);
                            streakDataFinder.getClass();
                            StreakDataFinder.LIZLLL(str, aLambdaS6S0201100_34, false);
                            str = "to_accept_directly";
                        }
                        FlamePetSynopsisCardSendCellUI.this.mobClick(str);
                    } else {
                        if (conversationLJII != null) {
                            string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
                        } else {
                            string = null;
                        }
                        IMLog.i(C1748100vTx.LIZ("按钮点击 双击无效拦截", "invite_card", string, String.valueOf(FlamePetSynopsisCardSendCellUI.this.getCurrentMessage().getMsgId()), "FlamePetSynopsisCardViewHolder.kt", "didClick", "邀请卡片点击", 2));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass1.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendCellUI$setActionBarClick$1", "com_ss_android_ugc_aweme_im_sdk_chat_cell_content_onlymigration_flamepetsynopsiscardsend_FlamePetSynopsisCardSendCellUI$setActionBarClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String showType() {
        if (isSelfMessage()) {
            return "inviter";
        }
        return "invitee";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public void setContentViewClick() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS971S0100000_34 aLambdaS971S0100000_34 = new ALambdaS971S0100000_34(this, 43);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS971S0100000_34));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String status() {
        int i = this.status;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                return "invalid";
            }
            return "accepted";
        }
        return "to_be_accepted";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public void refreshStatus() {
        String conversationId;
        String conversationId2;
        int i;
        String str = getCurrentMessage().getExt().get("a:pet_elf_invite_accept");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo mSessionInfo = getMSessionInfo();
        String string = null;
        if (mSessionInfo != null) {
            conversationId = mSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        boolean zIsInvalidForInvite = isInvalidForInvite(conversationLJII);
        SessionInfo mSessionInfo2 = getMSessionInfo();
        if (mSessionInfo2 != null) {
            conversationId2 = mSessionInfo2.getConversationId();
        } else {
            conversationId2 = null;
        }
        boolean zIsAcceptedInvaild = isAcceptedInvaild(conversationId2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgPetElfInviteAccept");
        sb.append(str);
        sb.append(" isInvalid");
        sb.append(zIsInvalidForInvite);
        sb.append(" isAcceptedInvalid");
        sb.append(zIsAcceptedInvaild);
        String strRelease = StringBuilderCache.release(sb);
        if (conversationLJII != null) {
            string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
        }
        IMLog.i(C1748100vTx.LIZ(strRelease, "invite_card", string, String.valueOf(getCurrentMessage().getMsgId()), "FlamePetSynopsisCardViewHolder.kt", "didShow", "邀请卡片展示", 2));
        if (zIsInvalidForInvite || Intrinsics.areEqual(str, "2") || (Intrinsics.areEqual(str, ProfileManager.VERSION) && zIsAcceptedInvaild)) {
            i = 2;
        } else if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            i = 1;
        } else {
            i = 0;
        }
        this.status = i;
    }

    public final void setCanClick(boolean z) {
        this.isCanClick = z;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final boolean isInvalidForInvite(Conversation conversation) {
        return C1747740vTN.LIZLLL(conversation, 1);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public String getButtonText(FlamePetSynopsisContent flamePetSynopsisContent) {
        DuxImageView rightArrow = getRightArrow();
        if (rightArrow != null) {
            rightArrow.setVisibility(0);
        }
        int i = this.status;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                setActionButtonColor(false);
                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114620);
                Intrinsics.checkNotNull(string);
                return string;
            }
            setActionButtonColor(false);
            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11461f);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (isSelfMessage()) {
            setActionButtonColor(false);
            String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114623);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        setActionButtonColor(true);
        String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114621);
        Intrinsics.checkNotNull(string4);
        return string4;
    }

    public final boolean isAcceptedInvaild(String str) {
        List<String> listLIZ;
        Object objValueOf;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && (listLIZ = C1747740vTN.LIZ(conversationLJII)) != null) {
            FlamePetSynopsisContent content = getContent();
            if (!(content instanceof FlamePetSynopsisContent)) {
                content = null;
            }
            if (content == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(content.getPetId());
            }
            String strLIZ = C1747640vTD.LIZ(conversationLJII);
            if (strLIZ == null) {
                strLIZ = "";
            }
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FlamePetSynopsisCardSendViewHolder isAcceptedInvaild growUpPetElfList");
            sb.append(listLIZ);
            sb.append(" cardPetId");
            sb.append(objValueOf);
            sb.append(" curGrowPetId");
            sb.append(strLIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(objValueOf, "") && !Intrinsics.areEqual(strLIZ, "") && !Intrinsics.areEqual(objValueOf, strLIZ) && CollectionsKt___CollectionsKt.contains(listLIZ, objValueOf)) {
                return true;
            }
            int i = FlamePetSynopsisCardArgeeViewHolder.U4;
            if (!C1747770vTQ.LIZ(getCurrentMessage())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void contentViewClick(X.C970260bFN r21) {
        /*
            r20 = this;
            r14 = r21
            com.bytedance.im.core.model.Conversation r2 = r14.LIZ
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "valid "
            r3.append(r0)
            r0 = r20
            boolean r1 = r0.isInvalidForInvite(r2)
            r3.append(r1)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r6 = "invite_card"
            r13 = 0
            if (r2 == 0) goto Lf0
            long r3 = r2.getConversationShortId()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r7 = r1.toString()
        L2b:
            com.bytedance.im.core.model.Message r1 = r0.getCurrentMessage()
            long r3 = r1.getMsgId()
            java.lang.String r8 = java.lang.String.valueOf(r3)
            java.lang.String r9 = "FlamePetSynopsisCardViewHolder.kt"
            java.lang.String r10 = "didClick"
            java.lang.String r11 = "邀请卡片点击"
            r12 = 2
            java.lang.String r1 = X.C1748100vTx.LIZ(r5, r6, r7, r8, r9, r10, r11, r12)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r1)
            boolean r1 = r0.isInvalidForInvite(r2)
            if (r1 == 0) goto L5a
            android.content.Context r2 = X.C1740710vI2.LIZJ()
            java.lang.String r1 = "该功能暂不支持使用"
            com.bytedance.dux.toast.DuxToast.showToast(r2, r1, r13)
            java.lang.String r1 = ""
        L56:
            r0.mobClick(r1)
            return
        L5a:
            X.0vTU r4 = X.C1747740vTN.LIZJ(r2)
            if (r2 == 0) goto Lc1
            java.lang.String r1 = X.C1747740vTN.LIZIZ(r2)
        L64:
            java.lang.String r3 = "getContext(...)"
            if (r1 == 0) goto Lc3
            if (r4 == 0) goto Lbf
            java.lang.String r2 = r4.LIZIZ()
        L6e:
            java.lang.String r1 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto Lc3
            if (r4 == 0) goto Lbd
            java.lang.String r4 = r4.LIZIZ()
        L7c:
            com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent r2 = r0.getContent()
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent
            if (r1 == 0) goto Lbb
            if (r2 == 0) goto Lbb
            int r1 = r2.getPetId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r1 = r1.toString()
        L92:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r1 == 0) goto Lc3
            java.lang.String r1 = "zyh ttt 完成合养 去成就页"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r1)
            android.view.View r1 = r0.getItemView()
            android.content.Context r2 = r1.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            com.bytedance.im.core.model.Conversation r1 = r14.LIZ
            com.bytedance.im.core.model.Message r4 = r0.getCurrentMessage()
            java.lang.String r5 = "streak_monster_card"
            r8 = 48
            r3 = r1
            r6 = r13
            r7 = r13
            X.C1747460vSv.LIZJ(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "to_achievement_detail"
            goto L56
        Lbb:
            r1 = r13
            goto L92
        Lbd:
            r4 = r13
            goto L7c
        Lbf:
            r2 = r13
            goto L6e
        Lc1:
            r1 = r13
            goto L64
        Lc3:
            java.lang.String r1 = "zyh ttt 去邀请页"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r1)
            android.view.View r1 = r0.getItemView()
            android.content.Context r12 = r1.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r0.getMSessionInfo()
            if (r1 == 0) goto Ldd
            com.ss.android.ugc.aweme.im.service.model.IMUser r13 = r1.getSingleChatFromUser()
        Ldd:
            com.bytedance.im.core.model.Message r15 = r0.getCurrentMessage()
            r19 = 0
            java.lang.String r18 = "streak_monster_card"
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            java.lang.Boolean r17 = java.lang.Boolean.FALSE
            X.C1747680vTH.LIZLLL(r12, r13, r14, r15, r16, r17, r18, r19)
            java.lang.String r1 = "to_invite_popup_show"
            goto L56
        Lf0:
            r7 = r13
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendCellUI.contentViewClick(X.0bFN):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1997, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI
    public /* bridge */ /* synthetic */ void onBindState(BaseFlamePetSynopsisCardState baseFlamePetSynopsisCardState, int i, List list) {
        onBindState((FlamePetSynopsisCardSendState) baseFlamePetSynopsisCardState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FlamePetSynopsisCardSendState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FlamePetSynopsisCardSendState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((FlamePetSynopsisCardSendCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C577040MdP<? extends FlamePetSynopsisContent> c577040MdP = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C1703850uKa) {
            c577040MdP = (C577040MdP) obj;
        }
        setItemData(c577040MdP);
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        setCurrentMessage(msg);
        setContent(state.getContent());
        setSelfMessage(getCurrentMessage().isSelf());
    }
}
