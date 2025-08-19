package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C0FF8;
import X.C0X1W;
import X.C1709040uSx;
import X.C1722330uoO;
import X.C1729600v07;
import X.C1730310v1G;
import X.C1731240v2l;
import X.C1736770vBg;
import X.C1858710yMM;
import X.C1865790yXm;
import X.C226300nK;
import X.C576290McC;
import X.C576370McK;
import X.C577070MdS;
import X.C581130Mk0;
import X.C581230MkA;
import X.InterfaceC1702290uI4;
import X.InterfaceC1710670uVa;
import X.InterfaceC581950MlK;
import X.RunnableC1705560uNL;
import Y.ACListenerS541S0100000_13;
import android.app.Activity;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.abtest.ABMediaMessageFailureOpt;
import com.ss.android.ugc.aweme.im.abtest.ImCardMergeTimeIntervalConfig;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagCommonModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgGuidanceCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgLikeCellLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.IconScene;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class StateHelper {
    public static final StateHelper LIZ = new StateHelper();

    public static boolean LJIILIIL(Message message) {
        if (message != null && message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    public static boolean LJIILL(SessionInfo sessionInfo) {
        if (sessionInfo != null && sessionInfo.getChatType() == 6) {
            return true;
        }
        return false;
    }

    public static void LIZ(InterfaceC581950MlK holderContext) {
        AbsCellLogic absCellLogic;
        AbsCellLogic absCellLogic2;
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        CellInteract cellInteractLIZ = holderContext.LIZ();
        if (cellInteractLIZ != null && (absCellLogic2 = (AbsCellLogic) cellInteractLIZ.LJIJI(AIMsgLikeCellLogic.class)) != null) {
            absCellLogic2.asyncUpdateState();
        }
        CellInteract cellInteractLIZ2 = holderContext.LIZ();
        if (cellInteractLIZ2 != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ2.LJIJI(AIMsgGuidanceCellLogic.class)) != null) {
            absCellLogic.asyncUpdateState();
        }
    }

    public static IMUser LJFF(Message currentMessage) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        c0ff8.LIZ.LIZ = String.valueOf(currentMessage.getSender());
        c0ff8.LIZ.LIZIZ = currentMessage.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "BaseViewHolder-bindUser-one";
        return IMUserRepository.LJIILJJIL(userRequestParam, null);
    }

    public static C576290McC LJII(InterfaceC581950MlK hoderContext) {
        InterfaceC1710670uVa interfaceC1710670uVa;
        RefCellUI refCellUI;
        Intrinsics.checkNotNullParameter(hoderContext, "hoderContext");
        List<InterfaceC1710670uVa<? extends C05I4>> listLJ = hoderContext.LJ();
        if (listLJ != null) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                interfaceC1710670uVa = (InterfaceC1710670uVa) it.next();
                if (interfaceC1710670uVa instanceof RefCellUI) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        interfaceC1710670uVa = null;
        if (!(interfaceC1710670uVa instanceof RefCellUI) || (refCellUI = (RefCellUI) interfaceC1710670uVa) == null) {
            return null;
        }
        return refCellUI.getSireHolder();
    }

    public static boolean LJIIJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!BasicViewHolder.L4.contains(Integer.valueOf(msg.getMsgType()))) {
            if (!msg.isRecalled() || msg.isThreadRoot()) {
                if (!C1731240v2l.LIZJ(msg) || !C1729600v07.LJJIJIL(msg) || !C1736770vBg.LJIIJJI(msg)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZ().LJII().contains(java.lang.Integer.valueOf(r6.getMsgType())) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.bytedance.im.core.model.Message r6) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp.LIZ()
            r5 = 1
            r4 = 0
            if (r0 != 0) goto L43
            com.bytedance.im.core.proto.ReferenceInfo r0 = r6.getReferenceInfo()
            if (r0 == 0) goto L43
            java.lang.Long r0 = r0.ref_message_type
            if (r0 == 0) goto L43
            long r2 = r0.longValue()
            int r1 = (int) r2
            r0 = 150(0x96, float:2.1E-43)
            if (r1 != r0) goto L43
            X.0L1A r0 = com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZ
            int r0 = r6.getConversationType()
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZIZ(r0)
            if (r0 == 0) goto L42
            int r2 = r6.getMsgType()
            X.0L1A r0 = com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig.LIZ()
            java.util.List r1 = r0.LJII()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L43
        L42:
            return r4
        L43:
            com.bytedance.im.core.proto.ReferenceInfo r0 = r6.getReferenceInfo()
            r2 = 83
            if (r0 != 0) goto L6f
            int r0 = r6.getMsgType()
            if (r0 == r2) goto L6f
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = X.C576640Mcl.LIZ(r6)
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r1 = r0.getExternalRefInfo()
            if (r1 == 0) goto L6e
            X.0Md3 r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ExternalRefDowngradeConfig.LIZ
            int r0 = r1.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ExternalRefDowngradeConfig.LIZ(r0)
            r0 = r0 ^ 1
            return r0
        L6e:
            return r4
        L6f:
            int r0 = r6.getMsgType()
            if (r0 == r2) goto L84
            com.bytedance.im.core.proto.ReferenceInfo r0 = r6.getReferenceInfo()
            if (r0 == 0) goto L8c
            java.lang.Long r0 = r0.ref_message_type
            if (r0 == 0) goto L8c
            long r0 = r0.longValue()
            int r2 = (int) r0
        L84:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.SireDowngradeConfigExp.LIZ(r2, r6)
            if (r0 == 0) goto L8b
            return r4
        L8b:
            return r5
        L8c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZIZ(com.bytedance.im.core.model.Message):boolean");
    }

    public static boolean LJIIIZ(EmojiContent emojiContent, SessionInfo sessionInfo) {
        if (emojiContent != null && emojiContent.getType() == 514 && !LJIILL(sessionInfo)) {
            return true;
        }
        return false;
    }

    public static String LJIIZILJ(Conversation conversation, IMMember iMMember) {
        String activeTag;
        if (ConversationExtKt.LIZLLL(conversation)) {
            if (iMMember == null || (activeTag = iMMember.getActiveTag(conversation)) == null) {
                activeTag = "";
            }
            if (!TextUtils.isEmpty(activeTag)) {
                return activeTag;
            }
        }
        return null;
    }

    public static void LJIL(float f, View view) {
        ConstraintLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.horizontalBias = f;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    public static void LJJ(InterfaceC581950MlK holderContext, int i) {
        TimeCellLogic timeCellLogic;
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        CellInteract cellInteractLIZ = holderContext.LIZ();
        if (cellInteractLIZ != null && (timeCellLogic = (TimeCellLogic) cellInteractLIZ.LJIJI(TimeCellLogic.class)) != null) {
            timeCellLogic.setTimeTvMarginBottom(i);
        }
    }

    public static IMUser LJI(Message currentMessage, IMUser iMUser) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        String strValueOf = String.valueOf(currentMessage.getSender());
        if (iMUser != null && Intrinsics.areEqual(strValueOf, iMUser.getUid())) {
            return iMUser;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        c0ff8.LIZ.LIZ = strValueOf;
        c0ff8.LIZ.LIZIZ = currentMessage.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "getSingleUserInfo";
        return IMUserRepository.LJIILJJIL(userRequestParam, null);
    }

    public static boolean LJIIL(Message message, SessionInfo sessionInfo) {
        String str;
        Map<String, String> ext;
        if (C226300nK.LIZ != 1) {
            return false;
        }
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:pic_reply_moment");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) || sessionInfo == null || !sessionInfo.isSingleChat()) {
            return false;
        }
        return true;
    }

    public static TagCommonModel LJIJ(GroupMemberLabelStruct groupMemberLabelStruct, TagCommonModel.Type type) {
        String strLIZJ;
        Integer numValueOf;
        if (groupMemberLabelStruct == null) {
            return null;
        }
        float f = 14;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int i = C576370McK.LIZ[type.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(R.drawable.im_webcast_subscribe_size_14);
                }
            } else {
                numValueOf = Integer.valueOf(R.drawable.im_ecom_subscribe_size_14);
            }
            strLIZJ = null;
        } else {
            C1730310v1G iconConfig = groupMemberLabelStruct.getIconConfig(IconScene.CHAT, type.convertLabelType());
            if (iconConfig != null) {
                strLIZJ = iconConfig.LIZJ();
            } else {
                strLIZJ = null;
            }
            iRoundToInt2 = 0;
            if (iconConfig != null) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iconConfig.LIZLLL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iconConfig.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            numValueOf = null;
        }
        return new TagCommonModel(numValueOf, strLIZJ, null, iRoundToInt, iRoundToInt2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0119, code lost:
    
        if (r0 == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015f, code lost:
    
        if (r7 != null) goto L234;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint LJIJI(final com.bytedance.im.core.model.Message r13, X.C572130MPg r14) {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJIJI(com.bytedance.im.core.model.Message, X.0MPg):com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint");
    }

    public static boolean LJIIJJI(Boolean bool, Boolean bool2, String str) {
        if (C1722330uoO.LIZJ(bool, bool2, str)) {
            return C1722330uoO.LIZ;
        }
        return C1865790yXm.LJIILJJIL();
    }

    public static IMUser LJIIIIZZ(UserRequestParam.Scene scene, String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(scene);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "BaseViewHolder-bind-consult-User-one";
        return IMUserRepository.LJIILJJIL(userRequestParam2, null);
    }

    public static boolean LIZLLL(String conversationId, Message currentMessage, Function1 onGetUser) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(onGetUser, "onGetUser");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        long sender = currentMessage.getSender();
        currentMessage.getSecSender();
        GroupMemberManager.LJIILL(sender, new ALambdaS231S0300000_8(currentMessage, (Message) booleanRef, (Ref.BooleanRef) onGetUser, (Function1<? super IMMember, Unit>) 20), conversationId, "BasicViewHolder-bindGroupUserNew");
        return booleanRef.element;
    }

    public static boolean LJIILJJIL(Message currentMessage, boolean z, SessionInfo sessionInfo) {
        int consultRole;
        ImBulletViewContent imBulletViewContent;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (currentMessage.getMsgType() == 110) {
            Object contentObj = currentMessage.getContentObj();
            if ((contentObj instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) contentObj) != null && Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE)) {
                return false;
            }
        }
        if (!sessionInfo.isConsultChat() || !(sessionInfo instanceof IMConsultSessionInfo)) {
            return z;
        }
        IMConsultSessionInfo iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo;
        int i = C1858710yMM.LIZ;
        if (iMConsultSessionInfo != null) {
            consultRole = (int) iMConsultSessionInfo.getConsultRole();
        } else {
            consultRole = -1;
        }
        if (!C1858710yMM.LIZJ(consultRole) || !C1858710yMM.LIZLLL(C577070MdS.LIZJ(iMConsultSessionInfo, currentMessage))) {
            return z;
        }
        return true;
    }

    public static void LIZJ(SessionInfo sessionInfo, Message currentMessage, Function3 onGetUser) {
        IMConsultSessionInfo iMConsultSessionInfo;
        IMUser iMUserLJIIIIZZ;
        String spUid;
        String spUid2;
        IMConsultSessionInfo iMConsultSessionInfo2;
        IMConsultSessionInfo iMConsultSessionInfo3;
        IMConsultSessionInfo iMConsultSessionInfo4;
        WebcastSpInfo webcastSpInfo;
        String spUid3;
        String spSecUid;
        IMConsultSessionInfo iMConsultSessionInfo5;
        IMConsultSessionInfo iMConsultSessionInfo6;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(onGetUser, "onGetUser");
        boolean z = sessionInfo instanceof IMConsultSessionInfo;
        String spSecUid2 = null;
        if (z) {
            iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo;
        } else {
            iMConsultSessionInfo = null;
        }
        int iLIZJ = C577070MdS.LIZJ(iMConsultSessionInfo, currentMessage);
        if (C1858710yMM.LIZLLL(iLIZJ)) {
            UserRequestParam.Scene scene = UserRequestParam.Scene.CACHE;
            if (z && (iMConsultSessionInfo6 = (IMConsultSessionInfo) sessionInfo) != null) {
                spUid3 = iMConsultSessionInfo6.getSpUid();
            } else {
                spUid3 = null;
            }
            if (z && (iMConsultSessionInfo5 = (IMConsultSessionInfo) sessionInfo) != null) {
                spSecUid = iMConsultSessionInfo5.getSpSecUid();
            } else {
                spSecUid = null;
            }
            iMUserLJIIIIZZ = LJIIIIZZ(scene, spUid3, spSecUid);
        } else if (C1858710yMM.LIZ(iLIZJ)) {
            iMUserLJIIIIZZ = LJIIIIZZ(UserRequestParam.Scene.CACHE, String.valueOf(currentMessage.getSender()), currentMessage.getSecSender());
        } else {
            iMUserLJIIIIZZ = null;
        }
        if (C1858710yMM.LIZ(iLIZJ)) {
            if (iMUserLJIIIIZZ == null || iMUserLJIIIIZZ.getAvatarThumb() == null || iMUserLJIIIIZZ.getDisplayName() == null) {
                spSecUid2 = String.valueOf(currentMessage.getSender());
                LJIIIIZZ(UserRequestParam.Scene.CACHE_DB_NET, String.valueOf(currentMessage.getSender()), currentMessage.getSecSender());
            }
            onGetUser.invoke(iMUserLJIIIIZZ, Boolean.TRUE, spSecUid2);
            return;
        }
        if (!C1858710yMM.LIZLLL(iLIZJ)) {
            return;
        }
        if (iMUserLJIIIIZZ == null || iMUserLJIIIIZZ.getWebcastSpInfo() == null || ((webcastSpInfo = iMUserLJIIIIZZ.getWebcastSpInfo()) != null && !webcastSpInfo.isValid())) {
            if (z && (iMConsultSessionInfo4 = (IMConsultSessionInfo) sessionInfo) != null) {
                spUid = iMConsultSessionInfo4.getSpUid();
            } else {
                spUid = null;
            }
            UserRequestParam.Scene scene2 = UserRequestParam.Scene.NET;
            if (z && (iMConsultSessionInfo3 = (IMConsultSessionInfo) sessionInfo) != null) {
                spUid2 = iMConsultSessionInfo3.getSpUid();
            } else {
                spUid2 = null;
            }
            if (z && (iMConsultSessionInfo2 = (IMConsultSessionInfo) sessionInfo) != null) {
                spSecUid2 = iMConsultSessionInfo2.getSpSecUid();
            }
            LJIIIIZZ(scene2, spUid2, spSecUid2);
            spSecUid2 = spUid;
        }
        onGetUser.invoke(iMUserLJIIIIZZ, Boolean.FALSE, spSecUid2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(1:13)(1:7)|8|(5:10|(0)(1:27)|28|(1:30)(1:34)|(2:32|33)(1:(2:36|37)(4:38|(1:40)|41|42)))(1:14)|43|15|(1:23)(1:19)|20|(1:22)(1:24)|28|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.sta81", "gnoti", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C581130Mk0 LJ(com.bytedance.im.core.model.Message r9, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r10, boolean r11, boolean r12) {
        /*
            r8 = 0
            if (r9 != 0) goto L4
            return r8
        L4:
            if (r11 != 0) goto L16
            if (r10 == 0) goto L16
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r7 = r10.getExtContent()
        Lc:
            r6 = 0
            if (r7 == 0) goto L18
            X.0MkA r5 = com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIIIIZZ(r9, r7, r6)
            if (r12 == 0) goto L4e
            goto L19
        L16:
            r7 = r8
            goto Lc
        L18:
            r5 = r8
        L19:
            java.util.Map r1 = r9.getLocalExt()     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = "s:send_response_check_msg"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L42
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L42
            if (r1 == 0) goto L3e
            int r0 = r1.length()     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L3e
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage> r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> L42
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage) r0     // Catch: java.lang.Exception -> L42
        L35:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessageContent r4 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage.getContent(r0)     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L40
            int r3 = r0.status_code     // Catch: java.lang.Exception -> L42
            goto L50
        L3e:
            r0 = r8
            goto L35
        L40:
            r3 = 0
            goto L50
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.sta81"
            java.lang.String r2 = "gnoti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L4e:
            r3 = 0
            r4 = r8
        L50:
            java.util.Map r1 = r9.getRisksNeedToBeenDealtWith()
            java.lang.String r0 = "tips"
            java.lang.Object r2 = r1.get(r0)
            boolean r0 = r2 instanceof X.C1703240uJb
            if (r0 == 0) goto L68
            X.0uJb r2 = (X.C1703240uJb) r2
        L60:
            if (r7 == 0) goto L6a
            X.0Mk0 r1 = new X.0Mk0
            r1.<init>(r5, r4, r3)
            return r1
        L68:
            r2 = r8
            goto L60
        L6a:
            if (r4 == 0) goto L76
            X.0Mk0 r1 = new X.0Mk0
            X.0MkA r0 = com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIIIIZZ(r9, r4, r6)
            r1.<init>(r0, r4, r3)
            return r1
        L76:
            X.0Mk0 r1 = new X.0Mk0
            if (r2 == 0) goto L7e
            X.0MkJ r8 = r2.LIZLLL()
        L7e:
            X.0MkA r0 = X.C581280MkF.LIZIZ(r8)
            r1.<init>(r0, r4, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, boolean, boolean):X.0Mk0");
    }

    public static boolean LJIILLIIL(Message curMsg, Message message, boolean z, CharSequence charSequence) {
        boolean zBooleanValue;
        BaseContent baseContent;
        C581230MkA c581230MkA;
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        Boolean displayRootMsgAvatar = ImThreadConfigsSetting.LIZIZ().getDisplayRootMsgAvatar();
        if (displayRootMsgAvatar != null) {
            zBooleanValue = displayRootMsgAvatar.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if ((zBooleanValue && (curMsg.isThreadRoot() || (message != null && message.isThreadRoot()))) || !TextUtils.isEmpty(charSequence) || !LJIIJ(curMsg) || message == null) {
            return false;
        }
        if ((ImRefMsgUIOptExp.LIZ() && LIZIZ(curMsg)) || message.getSender() != curMsg.getSender() || C1709040uSx.LIZLLL(message) != C1709040uSx.LIZLLL(curMsg) || C1736770vBg.LJII(curMsg) - C1736770vBg.LJII(message) > ((Number) ImCardMergeTimeIntervalConfig.LIZ.getValue()).intValue() || !LJIIJ(message)) {
            return false;
        }
        Object contentObj = message.getContentObj();
        CharSequence charSequence2 = null;
        if (!(contentObj instanceof BaseContent) || (baseContent = (BaseContent) contentObj) == null) {
            baseContent = (BaseContent) CommonExtKt.LJJJZ(message, BaseContent.class, false);
        }
        C581130Mk0 c581130Mk0LJ = LJ(message, baseContent, z, false);
        if (c581130Mk0LJ != null && (c581230MkA = c581130Mk0LJ.LIZ) != null) {
            charSequence2 = c581230MkA.LIZ;
        }
        return TextUtils.isEmpty(charSequence2);
    }

    public static void LJIJJ(Message message, boolean z, SessionInfo sessionInfo, InterfaceC1702290uI4 interfaceC1702290uI4) {
        SingleSessionInfo singleSessionInfo;
        SingleSessionInfo singleSessionInfo2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (z && !LJIILL(sessionInfo)) {
            RunnableC1705560uNL runnableC1705560uNLLIZLLL = null;
            if (sessionInfo.getChatType() != 3 && sessionInfo.getChatType() != 5 && sessionInfo.getChatType() != 10) {
                IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
                if ((message.getMsgType() != 2 && !C1729600v07.LJJJIL(message)) || ((singleChatFromUser != null && singleChatFromUser.getFollowerStatus() == 1) || (((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && singleSessionInfo.getStrangerCanSendPic()) || IMUserExtKt.LJIIIIZZ(singleChatFromUser)))) {
                    if (C1729600v07.LJJJJ(message) && ((singleChatFromUser == null || singleChatFromUser.getFollowStatus() != 2) && ((!(sessionInfo instanceof SingleSessionInfo) || (singleSessionInfo2 = (SingleSessionInfo) sessionInfo) == null || !singleSessionInfo2.getStrangerCanSendPic()) && !IMUserExtKt.LJIIIIZZ(singleChatFromUser)))) {
                        UIUtils.displayToast(ActivityStack.getTopActivity(), R.string.__res_0x7f1145d7);
                        return;
                    }
                } else {
                    UIUtils.displayToast(ActivityStack.getTopActivity(), R.string.__res_0x7f1145d4);
                    return;
                }
            }
            ABMediaMessageFailureOpt.LIZ.getClass();
            if (ABMediaMessageFailureOpt.LJ(message)) {
                return;
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (interfaceC1702290uI4 != null) {
                runnableC1705560uNLLIZLLL = interfaceC1702290uI4.LIZLLL(message);
            }
            ACListenerS541S0100000_13 aCListenerS541S0100000_13 = new ACListenerS541S0100000_13(runnableC1705560uNLLIZLLL, 5);
            C0X1W.LIZLLL(topActivity, R.string.__res_0x7f11430a, R.string.__res_0x7f113bee, aCListenerS541S0100000_13, R.string.__res_0x7f1148a1, aCListenerS541S0100000_13);
        }
    }

    public static void LJIJJLI(InterfaceC581950MlK holderContext, String noticeText, String str, GroupNoticeContent content, int i, String str2, int i2) {
        NoticeCellLogic noticeCellLogic;
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        Intrinsics.checkNotNullParameter(noticeText, "noticeText");
        Intrinsics.checkNotNullParameter(content, "content");
        CellInteract cellInteractLIZ = holderContext.LIZ();
        if (cellInteractLIZ != null && (noticeCellLogic = (NoticeCellLogic) cellInteractLIZ.LJIJI(NoticeCellLogic.class)) != null) {
            noticeCellLogic.setGroupNotice(noticeText, str, content, i, str2, i2);
        }
    }
}
