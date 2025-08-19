package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C1705190uMk;
import X.C1736770vBg;
import X.C1750870vYQ;
import X.C1849320y7D;
import X.C1855180yGf;
import X.C1855400yH1;
import X.C1855830yHi;
import X.C1IY0;
import X.C1IY2;
import X.C2384051IEe;
import X.C2396861IlV;
import X.InterfaceC1866720yZH;
import X.InterfaceC581950MlK;
import Y.ACListenerS48S0200000_36;
import Y.AObserverS279S0100000_53;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveCardSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveInviteCardStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class IncentiveChatGroupInviteCellUI extends BaseIncentiveInviteCellUI<IncentiveChatGroupInviteState> {
    public static final C1IY2 Companion = new Object() { // from class: X.1IY2
    };
    public IncentiveContent content;
    public Message currentMessage;
    public C1855830yHi currentRelationInfo;
    public Disposable disposable;
    public boolean isSelfMessage;
    public C1705190uMk itemData;
    public IncentiveInviteCardStatus currentCardStatus = IncentiveInviteCardStatus.DEFAULT;
    public String userPerspective = "";
    public final Lazy incentiveService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 43));
    public Observer<C1855830yHi> observer = new AObserverS279S0100000_53(this, 1);
    public final Lazy toUserId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 44));

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final IncentiveChatServiceLogic getIncentiveService() {
        return (IncentiveChatServiceLogic) this.incentiveService$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final String getToUserId() {
        return (String) this.toUserId$delegate.getValue();
    }

    private final void calcuPerspective() {
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (message.isSelf()) {
            this.userPerspective = "inviter";
        } else {
            this.userPerspective = "receiver";
        }
    }

    private final C1705190uMk getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupInviteData");
        return (C1705190uMk) c0mxr;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        super.unBind();
        IncentiveChatServiceLogic incentiveService = getIncentiveService();
        if (incentiveService != null && (mutableLiveData = incentiveService.f) != null) {
            mutableLiveData.removeObserver(this.observer);
        }
    }

    private final void updateNightMode() {
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            View validCardView = getValidCardView();
            if (validCardView != null) {
                validCardView.setBackgroundResource(R.drawable.im_close_friend_bg_msg_card);
                return;
            }
            return;
        }
        View validCardView2 = getValidCardView();
        if (validCardView2 == null) {
            return;
        }
        validCardView2.setBackgroundResource(R.drawable.im_bg_incentive_chat_card);
    }

    public final String getToUserIdIfSingleChat() {
        Conversation conversationLJJIJLIJ;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (conversationLJJIJLIJ = cellInteractLIZ.LJJIJLIJ()) != null) {
            long jLJJ = ConversationExtKt.LJJ(conversationLJJIJLIJ);
            if (jLJJ > 0) {
                return String.valueOf(jLJJ);
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindDefaultCard() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.DEFAULT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLIZJ = IMIncentiveCardSettings.LIZJ(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLIZJ.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLIZJ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLIZJ.LIZ());
        }
        setApplyEnable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindExitCard() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.EXIT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJ = IMIncentiveCardSettings.LJ(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJ.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJ.LIZ());
        }
        setApplyEnable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindFallback() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.FALLBACK;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIIZ = IMIncentiveCardSettings.LJIIIZ(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJIIIZ.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIIIZ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIIIZ.LIZ());
        }
        setApplyEnable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindGroupQuotaNotEnough() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.GROUP_NO_QUOTA;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJI = IMIncentiveCardSettings.LJI(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJI.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJI.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJI.LIZ());
        }
        setApplyEnable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindNoQuotaCard() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.SELF_NO_QUOTA;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIL = IMIncentiveCardSettings.LJIIL(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJIIL.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIIL.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIIL.LIZ());
        }
        setApplyEnable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindReceiveCard() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.ACCEPT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLIZ = IMIncentiveCardSettings.LIZ(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLIZ.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLIZ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLIZ.LIZ());
        }
        setApplyEnable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindTimeOut() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.TIME_OUT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIILL = IMIncentiveCardSettings.LJIILL(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJIILL.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIILL.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIILL.LIZ());
        }
        setApplyEnable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindTobeAccept() {
        boolean z;
        String string;
        String str;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.TO_BE_ACCEPT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId());
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent2 = this.content;
        if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
            groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIZILJ = IMIncentiveCardSettings.LJIIZILJ(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJIIZILJ.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIIZILJ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIIZILJ.LIZ());
        }
        setApplyEnable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean checkAndShowDefaultUI() {
        if (!IncentiveChatEntranceSetting.LIZLLL()) {
            DmtTextView invalidTv = getInvalidTv();
            if (invalidTv != null) {
                invalidTv.setVisibility(0);
            }
            View validCardView = getValidCardView();
            if (validCardView != null) {
                validCardView.setVisibility(8);
            }
            return true;
        }
        C1750870vYQ c1750870vYQ = (C1750870vYQ) C1855400yH1.LIZ.LJJIIJ.getValue();
        if (c1750870vYQ != null) {
            C1855180yGf c1855180yGf = c1750870vYQ.LJ;
            if (!c1750870vYQ.LIZIZ(true) && c1855180yGf != null && c1855180yGf.LJI() != 0) {
                DmtTextView invalidTv2 = getInvalidTv();
                if (invalidTv2 != null) {
                    invalidTv2.setVisibility(8);
                }
                updateNightMode();
                View validCardView2 = getValidCardView();
                if (validCardView2 != null) {
                    validCardView2.setVisibility(0);
                }
                return false;
            }
        }
        DmtTextView invalidTv3 = getInvalidTv();
        if (invalidTv3 != null) {
            invalidTv3.setVisibility(0);
        }
        View validCardView3 = getValidCardView();
        if (validCardView3 != null) {
            validCardView3.setVisibility(8);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void updateCardFinalStatus(String str) {
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        message.addLocalExt("card_final_status", str);
        C1736770vBg.LJJII(message);
    }

    private final void updateContentBg(Message message) {
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(R.drawable.im_close_friend_bg_msg_card);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public void handleFallback(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        super.handleFallback(status);
        bindFallback();
        updateCardFinalStatus("2147483647");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    private final void bindFinalStatus(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -359771092) {
            if (iHashCode != 50) {
                switch (iHashCode) {
                    case 52:
                        if (str.equals("4")) {
                            bindNoQuotaCard();
                            return;
                        }
                        break;
                    case 53:
                        if (str.equals("5")) {
                            bindDefaultCard();
                            return;
                        }
                        break;
                    case 54:
                        if (str.equals("6")) {
                            bindExitCard();
                            return;
                        }
                        break;
                }
            } else if (str.equals("2")) {
                bindTimeOut();
                return;
            }
        } else if (str.equals("2147483647")) {
            bindFallback();
            return;
        }
        bindTimeOut();
    }

    private final void setApplyEnable(boolean z) {
        if (z) {
            DuxTextView applyState = getApplyState();
            if (applyState != null) {
                applyState.setTextColor(-1);
            }
            DuxTextView applyState2 = getApplyState();
            if (applyState2 != null) {
                applyState2.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg);
            }
            DuxTextView applyState3 = getApplyState();
            if (applyState3 != null) {
                applyState3.setEnabled(true);
                return;
            }
            return;
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState5 = getApplyState();
        if (applyState5 != null) {
            applyState5.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState6 = getApplyState();
        if (applyState6 == null) {
            return;
        }
        applyState6.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        setTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2s));
        setSubTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2r));
        setApplyState((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2q));
        setValidCardView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3_w_res_0x7f0ac454));
        setInvalidTv((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.l6f));
        setRivSpringBg((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.v_4_res_0x7f0a9222));
    }

    public final void updateByRelationData(C1855830yHi c1855830yHi) {
        boolean z;
        int size;
        int size2;
        this.currentRelationInfo = c1855830yHi;
        if (checkAndShowDefaultUI()) {
            return;
        }
        Message message = this.currentMessage;
        String str = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null) {
            str = localExt.get("card_final_status");
        }
        if (str != null && str.length() > 0) {
            bindFinalStatus(str);
            return;
        }
        if (c1855830yHi != null) {
            if (c1855830yHi.LIZ != 1 && c1855830yHi.LIZ != 2) {
                if (c1855830yHi.LIZ == 3) {
                    updateCardFinalStatus("2");
                    bindTimeOut();
                    return;
                }
                if (c1855830yHi.LIZ == 0) {
                    if (this.isSelfMessage) {
                        List<RelationIdentity> list = c1855830yHi.LJIIIIZZ;
                        if (list != null) {
                            size2 = list.size();
                        } else {
                            size2 = 0;
                        }
                        int iMax = Math.max(size2 - 1, 0);
                        if (iMax > 0) {
                            bindPartAccept(iMax);
                            return;
                        } else {
                            bindTobeAccept();
                            return;
                        }
                    }
                    bindReceiveCard();
                    return;
                }
                if (c1855830yHi.LIZ == 5) {
                    updateCardFinalStatus("5");
                    bindDefaultCard();
                    return;
                } else if (c1855830yHi.LIZ == 4) {
                    updateCardFinalStatus("6");
                    bindExitCard();
                    return;
                }
            } else {
                List<RelationIdentity> list2 = c1855830yHi.LJIIIIZZ;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((RelationIdentity) next).getIdentityId(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                            if (next != null) {
                                z = true;
                            }
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                if (c1855830yHi.LJII) {
                    bindGroupQuotaNotEnough();
                    return;
                }
                if (!z && !this.isSelfMessage) {
                    if (!c1855830yHi.LJ) {
                        bindReceiveCard();
                        return;
                    } else {
                        bindNoQuotaCard();
                        return;
                    }
                }
                List<RelationIdentity> list3 = c1855830yHi.LJIIIIZZ;
                if (list3 != null) {
                    size = list3.size();
                } else {
                    size = 0;
                }
                int iMax2 = Math.max(size - 1, 0);
                if (iMax2 > 0) {
                    bindPartAccept(iMax2);
                    return;
                } else {
                    bindTobeAccept();
                    return;
                }
            }
        }
        bindDefaultCard();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindPartAccept(int i) {
        boolean z;
        Message message;
        DuxTextView applyState;
        String str;
        String string;
        String str2;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.PART_ACCEPT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.currentCardStatus = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            C1705190uMk c1705190uMk = this.itemData;
            if (c1705190uMk != null && (incentiveContent = (IncentiveContent) c1705190uMk.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str2 = c1855830yHi.LIZIZ;
            } else {
                str2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str2);
            Message message2 = this.currentMessage;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message2 = null;
            }
            logGroupIncentiveCardShow(zAreEqual, message2.getConversationId());
        }
        C1705190uMk c1705190uMk2 = this.itemData;
        if (c1705190uMk2 != null && (message = c1705190uMk2.LIZ) != null && message.isSelf()) {
            if (i > 0) {
                C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
                IncentiveContent incentiveContent2 = this.content;
                if ((incentiveContent2 instanceof IncentiveContent) && incentiveContent2 != null) {
                    groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
                }
                C2384051IEe c2384051IEeLJIJ = IMIncentiveCardSettings.LJIJ(groupIncentiveCardConfig);
                DuxTextView title = getTitle();
                if (title != null) {
                    title.setText(c2384051IEeLJIJ.LIZJ());
                }
                DuxTextView subTitle = getSubTitle();
                if (subTitle != null) {
                    subTitle.setText(c2384051IEeLJIJ.LIZIZ());
                }
                String strLIZ = c2384051IEeLJIJ.LIZ();
                if (strLIZ != null && (applyState = getApplyState()) != null) {
                    try {
                        str = String.format(strLIZ, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.celllogic.IncentiveChatGroupInviteCellUI", "bipar9acc3", "java/lang/Exception", ProfileManager.VERSION);
                        str = "已接受";
                    }
                    applyState.setText(str);
                }
            } else {
                C2396861IlV c2396861IlV2 = IMIncentiveCardSettings.LIZ;
                IncentiveContent incentiveContent3 = this.content;
                if ((incentiveContent3 instanceof IncentiveContent) && incentiveContent3 != null) {
                    groupIncentiveCardConfig = incentiveContent3.getGroupIncentiveCardConfig();
                }
                C2384051IEe c2384051IEeLJIIZILJ = IMIncentiveCardSettings.LJIIZILJ(groupIncentiveCardConfig);
                DuxTextView title2 = getTitle();
                if (title2 != null) {
                    title2.setText(c2384051IEeLJIIZILJ.LIZJ());
                }
                DuxTextView subTitle2 = getSubTitle();
                if (subTitle2 != null) {
                    subTitle2.setText(c2384051IEeLJIIZILJ.LIZIZ());
                }
                DuxTextView applyState2 = getApplyState();
                if (applyState2 != null) {
                    applyState2.setText(c2384051IEeLJIIZILJ.LIZ());
                }
            }
        } else {
            C2396861IlV c2396861IlV3 = IMIncentiveCardSettings.LIZ;
            IncentiveContent incentiveContent4 = this.content;
            if ((incentiveContent4 instanceof IncentiveContent) && incentiveContent4 != null) {
                groupIncentiveCardConfig = incentiveContent4.getGroupIncentiveCardConfig();
            }
            C2384051IEe c2384051IEeLJII = IMIncentiveCardSettings.LJII(groupIncentiveCardConfig);
            DuxTextView title3 = getTitle();
            if (title3 != null) {
                title3.setText(c2384051IEeLJII.LIZJ());
            }
            DuxTextView subTitle3 = getSubTitle();
            if (subTitle3 != null) {
                subTitle3.setText(c2384051IEeLJII.LIZIZ());
            }
            DuxTextView applyState3 = getApplyState();
            if (applyState3 != null) {
                applyState3.setText(c2384051IEeLJII.LIZ());
            }
        }
        setApplyEnable(false);
    }

    public final String checkRelationId(String str, IncentiveContent incentiveContent) {
        Long relationId;
        if (str == null || str.length() == 0) {
            if (incentiveContent != null && (relationId = incentiveContent.getRelationId()) != null) {
                return relationId.toString();
            }
            return null;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1968, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void logGroupIncentiveCardShow(boolean z, String str) {
        String str2;
        String str3;
        String str4;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        int[] iArr = C1IY0.LIZ;
        int i = iArr[incentiveInviteCardStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "invalid";
                } else {
                    str2 = "accepted";
                }
            } else {
                str2 = "to_be_accepted";
            }
        } else {
            str2 = "accept";
        }
        int i2 = iArr[this.currentCardStatus.ordinal()];
        if (i2 != 4) {
            if (i2 != 5) {
                if (i2 != 6) {
                    str3 = null;
                } else {
                    str3 = "num_limit";
                }
            } else {
                C1855830yHi c1855830yHi = this.currentRelationInfo;
                if (c1855830yHi != null && c1855830yHi.LJ) {
                    str3 = "no_quota";
                } else {
                    str3 = "group_num_limit";
                }
            }
        } else {
            str3 = "time_out";
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "group_chat");
        c1849320y7DLJI.LJJIFFI("conversation_id", str);
        c1849320y7DLJI.LJJIFFI("card_type", "invite");
        c1849320y7DLJI.LJJIFFI("card_status", str2);
        c1849320y7DLJI.LJJIFFI("invalid_reason", str3);
        c1849320y7DLJI.LJJIFFI("user_perspective", this.userPerspective);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_relation_exit", str4);
        mobEvent.onEventV3("invite_chat_group_card_show", c1849320y7DLJI.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public /* bridge */ /* synthetic */ void onBindState(BaseIncentiveInviteState baseIncentiveInviteState, int i, List list) {
        onBindState((IncentiveChatGroupInviteState) baseIncentiveInviteState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((IncentiveChatGroupInviteState) c05i4, i, (List<? extends Object>) list);
    }

    public final void logGroupIncentiveCardClick(boolean z, String str, String str2) {
        String str3;
        String str4;
        String str5;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.currentCardStatus;
        int[] iArr = C1IY0.LIZ;
        int i = iArr[incentiveInviteCardStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str3 = "invalid";
                } else {
                    str3 = "accepted";
                }
            } else {
                str3 = "to_be_accepted";
            }
        } else {
            str3 = "accept";
        }
        int i2 = iArr[this.currentCardStatus.ordinal()];
        if (i2 != 4) {
            if (i2 != 5) {
                if (i2 != 6) {
                    str4 = null;
                } else {
                    str4 = "num_limit";
                }
            } else {
                C1855830yHi c1855830yHi = this.currentRelationInfo;
                if (c1855830yHi != null && c1855830yHi.LJ) {
                    str4 = "no_quota";
                } else {
                    str4 = "group_num_limit";
                }
            }
        } else {
            str4 = "time_out";
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "group_chat");
        c1849320y7DLJI.LJJIFFI("conversation_id", str);
        c1849320y7DLJI.LJJIFFI("card_type", "invite");
        c1849320y7DLJI.LJJIFFI("card_status", str3);
        c1849320y7DLJI.LJJIFFI("click_location", str2);
        c1849320y7DLJI.LJJIFFI("user_perspective", this.userPerspective);
        c1849320y7DLJI.LJJIFFI("invalid_reason", str4);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_relation_exit", str5);
        mobEvent.onEventV3("invite_chat_group_card_click", c1849320y7DLJI.builder());
    }

    public void onBindState(IncentiveChatGroupInviteState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C1705190uMk c1705190uMk;
        MutableLiveData<C1855830yHi> mutableLiveData;
        IncentiveChatServiceLogic incentiveService;
        MutableLiveData<C1855830yHi> mutableLiveData2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((IncentiveChatGroupInviteCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C1855830yHi value = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C1705190uMk) {
            c1705190uMk = (C1705190uMk) c0mxr;
        } else {
            c1705190uMk = null;
        }
        this.itemData = c1705190uMk;
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        this.currentMessage = msg;
        this.content = state.getContent();
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        this.isSelfMessage = message.isSelf();
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        updateContentBg(message2);
        if (getItem().LIZIZ == 0) {
            return;
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context, LifecycleOwner.class, null, RipsScene.ChatRoom);
        if (lifecycleOwner != null && (incentiveService = getIncentiveService()) != null && (mutableLiveData2 = incentiveService.f) != null) {
            mutableLiveData2.observe(lifecycleOwner, this.observer);
        }
        calcuPerspective();
        IncentiveChatServiceLogic incentiveService2 = getIncentiveService();
        if (incentiveService2 != null && (mutableLiveData = incentiveService2.f) != null) {
            value = mutableLiveData.getValue();
        }
        updateByRelationData(value);
        bindSpringBg();
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(applyState, new ACListenerS48S0200000_36(applyState, this, 12));
        }
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        AFLambdaS447S0000000_34 aFLambdaS447S0000000_34 = AFLambdaS447S0000000_34.get$arr$(10);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aFLambdaS447S0000000_34));
    }
}
