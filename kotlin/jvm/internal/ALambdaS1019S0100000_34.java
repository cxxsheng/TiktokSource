package kotlin.jvm.internal;

import X.AbstractC397190Fb0;
import X.C1711170uWO;
import X.C1726060uuP;
import X.C1739100vFR;
import X.C1754270vdu;
import X.InterfaceC1703250uJc;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.InputFeaturePanelFragment;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadTitleLogical;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.CallingInviteFriendAdapterV2;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ALambdaS1019S0100000_34 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1019S0100000_34(GroupCreateContentCellLogic groupCreateContentCellLogic, int i) {
        super(3);
        this.$t = i;
        this.l0 = groupCreateContentCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1019S0100000_34(CallingInviteFriendAdapterV2 callingInviteFriendAdapterV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = callingInviteFriendAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1019S0100000_34(AudioEmojiCellLogic audioEmojiCellLogic, int i) {
        super(3);
        this.$t = i;
        this.l0 = audioEmojiCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1019S0100000_34(C1739100vFR c1739100vFR, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1739100vFR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1019S0100000_34(ThreadTitleLogical threadTitleLogical, int i) {
        super(3);
        this.$t = i;
        this.l0 = threadTitleLogical;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1019S0100000_34(GroupMemberTagComponent groupMemberTagComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = groupMemberTagComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1019S0100000_34(InputFeaturePanelFragment inputFeaturePanelFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = inputFeaturePanelFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1019S0100000_34 aLambdaS1019S0100000_34, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String enterMethod = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ((AudioEmojiCellLogic) aLambdaS1019S0100000_34.l0).tryPlay(zBooleanValue, enterMethod, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1019S0100000_34 aLambdaS1019S0100000_34, Object obj, Object obj2, Object obj3) {
        final String name = (String) obj;
        final String des = (String) obj2;
        final String suffix = (String) obj3;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        ((ThreadTitleLogical) aLambdaS1019S0100000_34.l0).postState(new Function1<C1711170uWO, C1711170uWO>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadTitleLogical$configByMessage$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1711170uWO invoke(C1711170uWO c1711170uWO) {
                C1711170uWO postState = c1711170uWO;
                Intrinsics.checkNotNullParameter(postState, "$this$postState");
                int length = suffix.length();
                String str = name;
                String str2 = des;
                postState.getClass();
                return new C1711170uWO(str, length, str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1019S0100000_34 aLambdaS1019S0100000_34, Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        boolean z3;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z4 = false;
        if (target instanceof RecyclerView) {
            if (fFloatValue < 0.0f && target.canScrollVertically(-1)) {
                z = true;
            } else {
                z = false;
            }
            if (fFloatValue > 0.0f && target.canScrollVertically(1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = ((InputFeaturePanelFragment) aLambdaS1019S0100000_34.l0).bottomState;
            if (i != 1 && i != 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((z || z2) && z3) {
                z4 = true;
            }
        }
        return Boolean.valueOf(z4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1019S0100000_34 aLambdaS1019S0100000_34, Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z5 = false;
        if (target instanceof RecyclerView) {
            if (fFloatValue < 0.0f && target.canScrollVertically(-1)) {
                z = true;
            } else {
                z = false;
            }
            if (fFloatValue > 0.0f && target.canScrollVertically(1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1739100vFR c1739100vFR = (C1739100vFR) aLambdaS1019S0100000_34.l0;
            if (c1739100vFR.LJIIIZ == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i = c1739100vFR.LJIIJ;
            if (i != 1 && i != 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((z || z2 || !z3) && z4) {
                z5 = true;
            }
        }
        return Boolean.valueOf(z5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1019S0100000_34 aLambdaS1019S0100000_34, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (ConversationExtKt.LJI(((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).getContext(), ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).getConversation())) {
            if (str != null) {
                if (num != null && num.intValue() == 0) {
                    GroupCreateContentCellLogic groupCreateContentCellLogic = (GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0;
                    if (!groupCreateContentCellLogic.interceptInviteMemberJump(groupCreateContentCellLogic.getConversation())) {
                        C1726060uuP.LIZIZ(str, "group_create_card");
                    }
                } else {
                    C1726060uuP.LIZIZ(str, "group_create_card");
                }
            } else if (num != null) {
                if (num.intValue() == 1) {
                    ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).defaultJumpToGroupShare();
                } else if (num.intValue() == 2) {
                    ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).enterAnnouncementEdit();
                } else if (num.intValue() == 3) {
                    ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).enterGroupAvatar();
                } else if (num.intValue() == 4) {
                    ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).defaultJumpToGroupIntroduce();
                } else if (num.intValue() == 0) {
                    ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).defaultJumpToInvite();
                } else if (num.intValue() == 6) {
                    ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).defaultOpenModifyGroupNameDialog();
                } else if (num.intValue() == 7) {
                    ((GroupCreateContentCellLogic) aLambdaS1019S0100000_34.l0).defaultGroupGreet();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1019S0100000_34 aLambdaS1019S0100000_34, Object obj, Object obj2, Object obj3) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        int sizeInAdapter;
        BasicViewHolder basicViewHolder;
        SessionInfo sessionInfo;
        int iSwitchPositionInAdapter;
        Context context;
        ListApi listApi;
        ListLogicApi listLogicApi;
        ListLogicApi listLogicApi2;
        Context context2;
        ListApi listApi2;
        Context context3;
        ListApi listApi3;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        GroupMemberTagComponent groupMemberTagComponent = (GroupMemberTagComponent) aLambdaS1019S0100000_34.l0;
        groupMemberTagComponent.v = false;
        groupMemberTagComponent.u = true;
        if (zBooleanValue) {
            GroupChatPanelApiAdapter groupChatPanelApiAdapter = groupMemberTagComponent.h;
            if (groupChatPanelApiAdapter != null && (context3 = groupChatPanelApiAdapter.LIZ) != null && (listApi3 = (ListApi) RipsDslKt.getRipsService(context3, ListApi.class, RipsScene.ChatRoom)) != null) {
                iFindFirstVisibleItemPosition = listApi3.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = 0;
            }
            GroupChatPanelApiAdapter groupChatPanelApiAdapter2 = groupMemberTagComponent.h;
            if (groupChatPanelApiAdapter2 != null && (context2 = groupChatPanelApiAdapter2.LIZ) != null && (listApi2 = (ListApi) RipsDslKt.getRipsService(context2, ListApi.class, RipsScene.ChatRoom)) != null) {
                iFindLastVisibleItemPosition = listApi2.findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = 0;
            }
            int iMax = Math.max(0, iFindFirstVisibleItemPosition - 2);
            GroupChatPanelApiAdapter groupChatPanelApiAdapter3 = groupMemberTagComponent.h;
            if (groupChatPanelApiAdapter3 != null) {
                Context context4 = groupChatPanelApiAdapter3.LIZ;
                if (context4 != null && (listLogicApi2 = (ListLogicApi) RipsDslKt.getRipsService(context4, ListLogicApi.class, RipsScene.ChatRoom)) != null) {
                    sizeInAdapter = listLogicApi2.getSizeInAdapter();
                } else {
                    sizeInAdapter = 0;
                }
            } else {
                sizeInAdapter = 1;
            }
            int iMin = Math.min(sizeInAdapter - 1, iFindLastVisibleItemPosition + 2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateChatRoomShowViewNew: first: ");
            sb.append(iMax);
            sb.append(", count : ");
            sb.append((iMin - iMax) + 1);
            IMLog.i(StringBuilderCache.release(sb));
            if (iMax <= iMin) {
                while (true) {
                    GroupChatPanelApiAdapter groupChatPanelApiAdapter4 = groupMemberTagComponent.h;
                    RecyclerView.ViewHolder viewHolderFindViewHolderByPosition = null;
                    if (groupChatPanelApiAdapter4 != null) {
                        Context context5 = groupChatPanelApiAdapter4.LIZ;
                        if (context5 != null && (listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context5, ListLogicApi.class, RipsScene.ChatRoom)) != null) {
                            iSwitchPositionInAdapter = listLogicApi.switchPositionInAdapter(iMax);
                        } else {
                            iSwitchPositionInAdapter = 0;
                        }
                        Integer numValueOf = Integer.valueOf(iSwitchPositionInAdapter);
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            GroupChatPanelApiAdapter groupChatPanelApiAdapter5 = groupMemberTagComponent.h;
                            if (groupChatPanelApiAdapter5 != null && (context = groupChatPanelApiAdapter5.LIZ) != null && (listApi = (ListApi) RipsDslKt.getRipsService(context, ListApi.class, RipsScene.ChatRoom)) != null) {
                                viewHolderFindViewHolderByPosition = listApi.findViewHolderByPosition(iIntValue);
                            }
                        }
                    }
                    if ((viewHolderFindViewHolderByPosition instanceof BasicViewHolder) && (basicViewHolder = (BasicViewHolder) viewHolderFindViewHolderByPosition) != null && (sessionInfo = basicViewHolder.n4) != null) {
                        Conversation conversationLJIJ = C1754270vdu.LIZLLL().LJIJ(sessionInfo.getConversationId());
                        String conversationId = sessionInfo.getConversationId();
                        long sender = basicViewHolder.Z2().getSender();
                        String secSender = basicViewHolder.Z2().getSecSender();
                        Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
                        basicViewHolder.f3(conversationId, false, sender, secSender, conversationLJIJ, null);
                    }
                    if (iMax == iMin) {
                        break;
                    }
                    iMax++;
                }
            }
            Iterator<InterfaceC1703250uJc> it = ((GroupMemberTagComponent) aLambdaS1019S0100000_34.l0).x.iterator();
            while (it.hasNext()) {
                it.next().onDataReady();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1019S0100000_34 aLambdaS1019S0100000_34, Object obj, Object obj2, Object obj3) {
        Integer numValueOf;
        Integer numValueOf2;
        CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2;
        int value;
        Long lSafeToLong;
        List<IMContact> list;
        List<IMContact> listPl1;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        String str = ((CallingInviteFriendAdapterV2) aLambdaS1019S0100000_34.l0).I;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((CallingInviteFriendAdapterV2) aLambdaS1019S0100000_34.l0).I);
        sb.append(" # mActionListener, position=");
        sb.append(iIntValue2);
        sb.append("selectMemberList.size=");
        AbstractC397190Fb0 abstractC397190Fb0 = (AbstractC397190Fb0) ((CallingInviteFriendAdapterV2) aLambdaS1019S0100000_34.l0).H.getValue();
        if (abstractC397190Fb0 != null && (listPl1 = abstractC397190Fb0.pl1()) != null) {
            numValueOf = Integer.valueOf(listPl1.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",voipRoomMemberList.size=");
        CallingInviteFriendViewModelV2 callingInviteFriendViewModelV22 = (CallingInviteFriendViewModelV2) ((CallingInviteFriendAdapterV2) aLambdaS1019S0100000_34.l0).H.getValue();
        if (callingInviteFriendViewModelV22 != null && (list = callingInviteFriendViewModelV22.A) != null) {
            numValueOf2 = Integer.valueOf(((ArrayList) list).size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        CallingInviteFriendAdapterV2 callingInviteFriendAdapterV2 = (CallingInviteFriendAdapterV2) aLambdaS1019S0100000_34.l0;
        if (callingInviteFriendAdapterV2.f10706J) {
            IMContact item = callingInviteFriendAdapterV2.getItem(iIntValue2);
            if (item != null) {
                CallingInviteFriendAdapterV2 callingInviteFriendAdapterV22 = (CallingInviteFriendAdapterV2) aLambdaS1019S0100000_34.l0;
                String strLLLZIL = callingInviteFriendAdapterV22.LLLZIL("enter_from");
                if (strLLLZIL == null) {
                    strLLLZIL = "flower";
                }
                IMUser iMUser = (IMUser) item;
                String strLLLZIL2 = callingInviteFriendAdapterV22.LLLZIL("campaign_task_type");
                if (strLLLZIL2 != null && (lSafeToLong = IMExtKt.safeToLong(strLLLZIL2)) != null) {
                    value = (int) lSafeToLong.longValue();
                } else {
                    value = IXrtcProxyService.TaskType.SUMMER.getValue();
                }
                RtcChatCallHelper.LJIIIZ(new StartIMSingleCallParams(iMUser, null, null, false, "video_chat", strLLLZIL, 0, null, null, false, new StartIMSingleCallParams.FlowerTaskParams(Integer.valueOf(value), strLLLZIL, callingInviteFriendAdapterV22.LLLZIL("campaign_task_token"), callingInviteFriendAdapterV22.LLLZIL("campaign_task_unique_id")), null, null, null, null, null, new XrMobParams(XrMobEnterFrom.OTHER.getValue(), XrMobEnterMethod.OTHER.getValue(), null, null)), null, null);
            }
        } else if ((iIntValue == 0 || iIntValue == 1 || iIntValue == 2) && (callingInviteFriendViewModelV2 = (CallingInviteFriendViewModelV2) callingInviteFriendAdapterV2.H.getValue()) != null) {
            CallingInviteFriendAdapterV2 callingInviteFriendAdapterV23 = (CallingInviteFriendAdapterV2) aLambdaS1019S0100000_34.l0;
            if (CollectionsKt___CollectionsKt.contains(callingInviteFriendViewModelV2.A, callingInviteFriendAdapterV23.getItem(iIntValue2))) {
                CrashlyticsWrapper.log(callingInviteFriendAdapterV23.I, "mActionListener, item in voipRoomMemberList, return @let ");
            } else if (callingInviteFriendViewModelV2.pl1().size() + ((ArrayList) callingInviteFriendViewModelV2.A).size() == callingInviteFriendAdapterV23.F && !CollectionsKt___CollectionsKt.contains(callingInviteFriendViewModelV2.pl1(), callingInviteFriendAdapterV23.getItem(iIntValue2))) {
                String string = view.getContext().getString(R.string.__res_0x7f11ba90, String.valueOf(callingInviteFriendAdapterV23.F + 1));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DmtToast.makeNeutralToast(ActivityStack.getTopActivity(), string).show();
            } else {
                IMContact item2 = callingInviteFriendAdapterV23.getItem(iIntValue2);
                if (item2 != null && callingInviteFriendAdapterV23.H.getValue() != null) {
                    callingInviteFriendViewModelV2.wl1(item2);
                    callingInviteFriendAdapterV23.notifyItemChanged(iIntValue2);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
