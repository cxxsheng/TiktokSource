package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.AbstractC1705730uNc;
import X.AbstractC1705740uNd;
import X.AbstractC1707130uPs;
import X.C0MFH;
import X.C0MWX;
import X.C0MXR;
import X.C0MYW;
import X.C0MZQ;
import X.C1704980uMP;
import X.C1708170uRY;
import X.C1715820udt;
import X.C1719030uj4;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1731290v2q;
import X.C1838840xqJ;
import X.C20433414qf;
import X.C570540MJd;
import X.C570660MJp;
import X.C572130MPg;
import X.C575070MaE;
import X.C576370McK;
import X.C576390McM;
import X.C579230Mgw;
import X.C579250Mgy;
import X.C581270MkE;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC2380009Ed;
import X.InterfaceC579400MhD;
import X.InterfaceC581890MlE;
import X.InterfaceC581920MlH;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgGuidanceCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgLikeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgSugLoadingCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgGuidanceCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgGuidanceState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgLikeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgLikeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgSugLoadingCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgSugLoadingState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickWindowManagerNew;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatWallpaperServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.MessageAdvTipsViewModel;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.ThreadInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public abstract class CellInteract extends BasicCellInteract implements InterfaceC579400MhD, InterfaceC581890MlE, InterfaceC2380009Ed, C0MFH {
    public static final /* synthetic */ KProperty<Object>[] N;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final ReadOnlyProperty D;
    public View.OnLongClickListener E;
    public View.OnTouchListener F;
    public InterfaceC581920MlH G;
    public C0MFH H;
    public final C579230Mgw I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10487J;
    public boolean K;
    public final int L;
    public final float M;
    public final CellInteract r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final ReadOnlyProperty f10488t;
    public final ReadOnlyProperty u;
    public final ReadOnlyProperty v;
    public final Lazy w;
    public final SessionInfo x;
    public final IMUser y;
    public LongClickWindowManagerNew z;

    @Override // X.C0MFH
    public final void LJI(View view, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }

    public boolean LJII(boolean z) {
        return z;
    }

    public boolean LJIIIZ() {
        return this instanceof C570540MJd;
    }

    public boolean LJJII() {
        return !(this instanceof C0MYW);
    }

    public boolean LJJIJ() {
        return !(this instanceof C570660MJp);
    }

    public int LJJIJIIJI() {
        return -1;
    }

    public int LJJJIL() {
        return 0;
    }

    public int LJJJJ() {
        return 0;
    }

    public boolean LJJJJZ() {
        return this instanceof C570540MJd;
    }

    public void LJJJLIIL() {
    }

    public boolean LJJLI() {
        return false;
    }

    @Override // X.InterfaceC1706810uPM
    public final CellInteract LIZ() {
        return this.r;
    }

    public Integer LIZJ() {
        return Integer.valueOf(R.drawable.im_bg_msg_card_no_wallpaper_mask);
    }

    @Override // X.InterfaceC581890MlE
    public final Message LIZLLL() {
        return LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt();
    }

    public boolean LJJIIJZLJL() {
        return LJJIIJ();
    }

    @Override // X.InterfaceC581890MlE
    public final BaseContent content() {
        return LJJIJL();
    }

    public final ChatListStillServiceLogic LJJIJIIJIL() {
        return (ChatListStillServiceLogic) this.u.getValue(this, N[1]);
    }

    public final BaseContent LJJIJL() {
        return (BaseContent) this.B.getValue();
    }

    public final Conversation LJJIJLIJ() {
        return C1723450uqC.LIZ().LJII(this.x.getConversationId());
    }

    public final Message LJJIL() {
        return (Message) this.A.getValue();
    }

    public final ChatRoomStateServiceLogic LJJJJI() {
        return (ChatRoomStateServiceLogic) this.v.getValue(this, N[2]);
    }

    public final boolean LJJJJJL() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // X.InterfaceC581890MlE
    public final C581270MkE styleConfigOverlay() {
        return (C581270MkE) this.a.LIZ(C581270MkE.class, null);
    }

    @Override // X.InterfaceC581890MlE
    public final boolean LIZIZ() {
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = this.x;
        Message messageLJJIL = LJJIL();
        boolean zIsSelf = LJJIL().isSelf();
        stateHelper.getClass();
        return StateHelper.LJIILJJIL(messageLJJIL, zIsSelf, sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public void LJJ() {
        LongClickWindowManagerNew longClickWindowManagerNew = new LongClickWindowManagerNew(LJIILLIIL(), this, this.x);
        this.z = longClickWindowManagerNew;
        InterfaceC1709500uTh interfaceC1709500uThLJJIJIL = LJJIJIL();
        Message messageLJJIL = LJJIL();
        LJJIJL();
        longClickWindowManagerNew.LIZ(interfaceC1709500uThLJJIJIL, messageLJJIL);
        LJJJLIIL();
    }

    public final void LJJIIZ() {
        LongClickWindowManagerNew longClickWindowManagerNew = this.z;
        if (longClickWindowManagerNew == null) {
            Intrinsics.throwUninitializedPropertyAccessException("longClickWindowManager");
            longClickWindowManagerNew = null;
        }
        longClickWindowManagerNew.dismiss();
        IMLog2.LJIIJ(IMModuleTag.CELL_LONG_CLICK, "CellInteract disMissToolPopWindow", null);
    }

    public final InterfaceC1709500uTh LJJIJIL() {
        return C1708170uRY.LIZ(LJIILLIIL(), this.x, LJJIL(), LJJIJL(), LJJJJZI(LJJIL(), LJJIJL()));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public AbstractC1705740uNd LJIIJ() {
        final C1704980uMP<C0MXR<? extends BaseContent>> param = LJIJ();
        Intrinsics.checkNotNullParameter(param, "param");
        AbstractC1705740uNd abstractC1705740uNd = new AbstractC1705740uNd() { // from class: X.0Mjo
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:25:0x01b5  */
            @Override // X.AbstractC1705740uNd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    Method dump skipped, instructions count: 831
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C581010Mjo.LIZ():void");
            }
        };
        if (LJJII()) {
            final C1704980uMP<C0MXR<? extends BaseContent>> param2 = LJIJ();
            Intrinsics.checkNotNullParameter(param2, "param");
            return abstractC1705740uNd.LIZJ(new AbstractC1705740uNd() { // from class: X.0uOL
                @Override // X.AbstractC1705740uNd
                public final void LIZ() {
                    AIMsgSugLoadingCellLogic aIMsgSugLoadingCellLogic = new AIMsgSugLoadingCellLogic(param2);
                    aIMsgSugLoadingCellLogic.setClass(AiMsgSugLoadingState.class, AiMsgSugLoadingCellUI.class);
                    ((ArrayList) this.LIZ).add(aIMsgSugLoadingCellLogic);
                    AIMsgLikeCellLogic aIMsgLikeCellLogic = new AIMsgLikeCellLogic(param2);
                    aIMsgLikeCellLogic.setClass(AiMsgLikeState.class, AiMsgLikeCellUI.class);
                    ((ArrayList) this.LIZ).add(aIMsgLikeCellLogic);
                    AIMsgGuidanceCellLogic aIMsgGuidanceCellLogic = new AIMsgGuidanceCellLogic(param2);
                    aIMsgGuidanceCellLogic.setClass(AiMsgGuidanceState.class, AiMsgGuidanceCellUI.class);
                    ((ArrayList) this.LIZ).add(aIMsgGuidanceCellLogic);
                    AIMsgErrorRetryCellLogic aIMsgErrorRetryCellLogic = new AIMsgErrorRetryCellLogic(param2);
                    aIMsgErrorRetryCellLogic.setClass(AIMsgErrorRetryState.class, AIMsgErrorRetryCellUI.class);
                    ((ArrayList) this.LIZ).add(aIMsgErrorRetryCellLogic);
                }
            });
        }
        return abstractC1705740uNd;
    }

    public final boolean LJJJJLI() {
        C579250Mgy c579250Mgy;
        C581270MkE c581270MkEStyleConfigOverlay = styleConfigOverlay();
        if (c581270MkEStyleConfigOverlay != null && (c579250Mgy = c581270MkEStyleConfigOverlay.LIZ) != null && c579250Mgy.LIZ) {
            return true;
        }
        if (!C1722330uoO.LIZ(Boolean.valueOf(this.x.getFromHalfScreen()), this.x.getConversationId()) || !C1722330uoO.LIZ) {
            return false;
        }
        return true;
    }

    public final int LJJLIIIIJ() {
        Boolean boolValueOf;
        if (IMExperienceOpt.LIZ(9)) {
            TimeCellLogic timeCellLogic = (TimeCellLogic) this.r.LJIJI(TimeCellLogic.class);
            if (timeCellLogic != null) {
                boolValueOf = Boolean.valueOf(timeCellLogic.isShow());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return (int) DuxUnitExtensionKt.LJ(2);
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC581890MlE
    public final boolean isWallpaperFinalSet() {
        C581270MkE c581270MkEStyleConfigOverlay = styleConfigOverlay();
        if (c581270MkEStyleConfigOverlay != null && c581270MkEStyleConfigOverlay.LIZ != null) {
            return true;
        }
        ChatWallpaperServiceLogic chatWallpaperServiceLogic = (ChatWallpaperServiceLogic) this.D.getValue(this, N[3]);
        if (chatWallpaperServiceLogic != null) {
            this.x.getConversationId();
            ChatWallpaperHelper chatWallpaperHelper = chatWallpaperServiceLogic.c;
            if (chatWallpaperHelper != null && chatWallpaperHelper.LIZLLL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CellInteract.class, "threadInfoServiceLogic", "getThreadInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/ThreadInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CellInteract.class, "chatStillServiceLogic", "getChatStillServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatListStillServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CellInteract.class, "roomStateServiceLogic", "getRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CellInteract.class, "wallpaperServiceLogic", "getWallpaperServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatWallpaperServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        N = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC581890MlE
    public final boolean LJFF() {
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = LJJIL();
        C572130MPg c572130MPg = (C572130MPg) this.s.getValue();
        stateHelper.getClass();
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        RefMsgHint refMsgHintLJIJI = StateHelper.LJIJI(currentMessage, c572130MPg);
        if (refMsgHintLJIJI != null) {
            switch (C576370McK.LIZIZ[C576390McM.LIZ(refMsgHintLJIJI).produce(refMsgHintLJIJI).ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }

    public boolean LJJIIJ() {
        ThreadSessionInfo threadSessionInfo;
        Conversation conversationLJJIJLIJ;
        if (LJJIL().isRecalled()) {
            return false;
        }
        String attachedConversationId = null;
        if (LJ(null).isThreadRoot() || this.x.isAuthorSupporterChat()) {
            return false;
        }
        if (this.x.isGroupChat() && (conversationLJJIJLIJ = LJJIJLIJ()) != null && conversationLJJIJLIJ.isDissolved() && C1838840xqJ.LIZIZ.LIZJ().LJ(LJJIJLIJ())) {
            return false;
        }
        if (this.x.isThreadChat()) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo = this.x;
            if ((sessionInfo instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo) != null) {
                attachedConversationId = threadSessionInfo.getAttachedConversationId();
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(attachedConversationId);
            if (conversationLJII != null && conversationLJII.isDissolved() && C1838840xqJ.LIZIZ.LIZJ().LJ(conversationLJII)) {
                return false;
            }
        }
        if (LJJIJL() == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2380009Ed
    public final SessionInfo LJ(String str) {
        return ((InterfaceC2380009Ed) this.f10487J.getValue()).LJ(str);
    }

    public int LJJJ(CellInteract cellInteract) {
        if (cellInteract != null) {
            return LJJIZ(1);
        }
        return LJJIZ(3);
    }

    public final boolean LJJJLL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return LJJJLZIJ(v, null);
    }

    public boolean LJJL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return message.getLocalExt().containsKey("show_unread_message_tips");
    }

    public final int LJJIZ(int i) {
        if (!IMExperienceOpt.LIZ(9)) {
            return this.L * i;
        }
        return (int) (this.M * i);
    }

    public final <T extends AbsCellLogic<?, ?>> SessionInfo LJJJJIZL(Class<T> cellClass) {
        String strCellName;
        Intrinsics.checkNotNullParameter(cellClass, "cellClass");
        AbsCellLogic absCellLogic = (AbsCellLogic) LJIJI(cellClass);
        if (absCellLogic != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        return ((InterfaceC2380009Ed) this.f10487J.getValue()).LJ(strCellName);
    }

    public boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        IMLog2.LJIIJ(IMModuleTag.CELL_LONG_CLICK, "CellInteract handleContentLongClick invoked", null);
        return LJJJLL(v);
    }

    public final boolean LJJIIZI(MotionEvent e) {
        InterfaceC1709500uTh interfaceC1709500uThLJJIJIL;
        LikePanelCellLogic likePanelCellLogic;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!LJJIJ()) {
            return true;
        }
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = this.x;
        stateHelper.getClass();
        if (!StateHelper.LJIILL(sessionInfo) && (interfaceC1709500uThLJJIJIL = LJJIJIL()) != null && interfaceC1709500uThLJJIJIL.LJFF() && !C1719030uj4.LIZ(LJJIJLIJ()) && !CommonExtKt.LJJJLL(LJJIL()) && !C1731290v2q.LJIIL(LJJIL()) && (likePanelCellLogic = (LikePanelCellLogic) LJIJI(LikePanelCellLogic.class)) != null) {
            likePanelCellLogic.handleDoubleClick(Float.valueOf(e.getRawX()), Float.valueOf(e.getRawY()));
        }
        return true;
    }

    public boolean LJJJJL(Message message) {
        if (message == null) {
            return false;
        }
        int msgType = message.getMsgType();
        ChatRoomStateServiceLogic chatRoomStateServiceLogicLJJJJI = LJJJJI();
        if (chatRoomStateServiceLogicLJJJJI == null || !chatRoomStateServiceLogicLJJJJI.LJIJI(ChatRoomState.MULTI_CHOOSE)) {
            return true;
        }
        if (!LJJIJIL().LJJ()) {
            return false;
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogicLJJJJI2 = LJJJJI();
        if (chatRoomStateServiceLogicLJJJJI2 != null && chatRoomStateServiceLogicLJJJJI2.LJIJJ(LJJIL())) {
            return false;
        }
        String[] strArr = C0MWX.LIZ;
        if (strArr == null || strArr.length == 0) {
            return true;
        }
        return !ArraysKt___ArraysKt.contains(strArr, String.valueOf(msgType));
    }

    public InterfaceC1709710uU2 provideHandler(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new DefaultLongClickHandler(LJIILLIIL(), message, baseContent);
    }

    public InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C575070MaE(LJIILLIIL(), message, baseContent, message.isSelf());
    }

    public boolean LJJIII(Message curMsg, boolean z) {
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        if (!C1729600v07.LJJIJIIJIL(curMsg) || curMsg.isRecalled() || curMsg.isDeleted()) {
            return false;
        }
        if (z && curMsg.getMsgStatus() == 3) {
            return false;
        }
        Object value = this.w.getValue();
        SessionInfo sessionInfo = this.x;
        value.getClass();
        if (MessageAdvTipsViewModel.Yk1(curMsg, sessionInfo)) {
            return false;
        }
        return true;
    }

    public int LJJJI(Message message, boolean z) {
        int iIntValue;
        int iLJJIZ;
        Integer num;
        if (message != null) {
            if (LJJJJLL(message, z)) {
                iLJJIZ = LJJIZ(1);
            } else {
                iLJJIZ = LJJIZ(7);
            }
        } else {
            int iLJJIZ2 = LJJIZ(8);
            ChatListStillServiceLogic chatListStillServiceLogicLJJIJIIJIL = LJJIJIIJIL();
            if (chatListStillServiceLogicLJJIJIIJIL != null && (num = chatListStillServiceLogicLJJIJIIJIL.d) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            iLJJIZ = iLJJIZ2 + iIntValue;
        }
        return iLJJIZ - LJJLIIIIJ();
    }

    public final boolean LJJJJLL(Message message, boolean z) {
        if (z) {
            ReadOnlyProperty readOnlyProperty = this.f10488t;
            KProperty<?>[] kPropertyArr = N;
            ThreadInfoServiceLogic threadInfoServiceLogic = (ThreadInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0]);
            if (threadInfoServiceLogic == null || !threadInfoServiceLogic.LJIILLIIL(LJJIL())) {
                ThreadInfoServiceLogic threadInfoServiceLogic2 = (ThreadInfoServiceLogic) this.f10488t.getValue(this, kPropertyArr[0]);
                if (threadInfoServiceLogic2 != null && threadInfoServiceLogic2.LJIILLIIL(message)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean LJJJLZIJ(View v, C0MZQ c0mzq) {
        AbstractC1707130uPs hadesRoom;
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC1709500uTh interfaceC1709500uThLJJIJIL = LJJIJIL();
        boolean z = false;
        if (interfaceC1709500uThLJJIJIL == null) {
            return false;
        }
        if (LJJIIJ()) {
            LikePanelCellLogic likePanelCellLogic = (LikePanelCellLogic) LJIJI(LikePanelCellLogic.class);
            if (likePanelCellLogic != null) {
                hadesRoom = likePanelCellLogic.getHadesRoom();
            } else {
                hadesRoom = null;
            }
            ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(this, 306);
            LongClickWindowManagerNew longClickWindowManagerNew = this.z;
            if (longClickWindowManagerNew == null) {
                Intrinsics.throwUninitializedPropertyAccessException("longClickWindowManager");
                longClickWindowManagerNew = null;
            }
            longClickWindowManagerNew.LIZLLL(v, interfaceC1709500uThLJJIJIL, LJJIL(), LJJIJL(), hadesRoom, aLambdaS844S0100000_13, c0mzq);
            z = true;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CELL_LONG_CLICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CellInteract showToolPopWindow: ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellInteract(InjectionAware injectionAware, C0MXR<?> splitData) {
        super(injectionAware, splitData);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(splitData, "splitData");
        this.r = this;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 309));
        this.a.get(SessionInfo.class, null);
        this.f10488t = this.a.LJI(this, ThreadInfoServiceLogic.class, null);
        this.u = this.a.LJI(this, ChatListStillServiceLogic.class, null);
        this.v = this.a.LJI(this, ChatRoomStateServiceLogic.class, null);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 308));
        this.x = (SessionInfo) this.a.get(SessionInfo.class, null);
        this.y = (IMUser) this.a.get(IMUser.class, "mine");
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(splitData, (C0MXR<?>) 304));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(splitData, (C0MXR<?>) 302));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 305));
        this.D = this.a.LJI(this, ChatWallpaperServiceLogic.class, null);
        this.I = new C579230Mgw(this);
        this.f10487J = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 303));
        UIUtils.dip2Px(LJIILLIIL(), 3.0f);
        UIUtils.dip2Px(LJIILLIIL(), 8.0f);
        this.L = (int) UIUtils.dip2Px(LJIILLIIL(), 2.0f);
        this.M = DuxUnitExtensionKt.LJ(2);
    }

    public static void LJJJZ(CellInteract cellInteract, View v, InterfaceC1709500uTh config) {
        AbstractC1707130uPs hadesRoom;
        cellInteract.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(config, "config");
        if (cellInteract.LJJIIJ()) {
            LikePanelCellLogic likePanelCellLogic = (LikePanelCellLogic) cellInteract.LJIJI(LikePanelCellLogic.class);
            if (likePanelCellLogic != null) {
                hadesRoom = likePanelCellLogic.getHadesRoom();
            } else {
                hadesRoom = null;
            }
            ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13((Function0) null, (Function0<Unit>) 307);
            LongClickWindowManagerNew longClickWindowManagerNew = cellInteract.z;
            if (longClickWindowManagerNew == null) {
                Intrinsics.throwUninitializedPropertyAccessException("longClickWindowManager");
                longClickWindowManagerNew = null;
            }
            longClickWindowManagerNew.LIZLLL(v, config, cellInteract.LJJIL(), cellInteract.LJJIJL(), hadesRoom, aLambdaS844S0100000_13, null);
        }
    }
}
