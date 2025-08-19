package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1451405fR;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.C373660Ee9;
import X.InterfaceC1722600uop;
import X.InterfaceC1728110uxi;
import X.InterfaceC373650Ee8;
import Y.AObjectS171S0100000_34;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.widget.GroupChatVideoCallDialog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S1110000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class GroupAVCallServiceLogic extends RipsServiceLogic implements InterfaceC373650Ee8 {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final SessionInfo c;
    public final GroupSessionInfo d;
    public final ReadOnlyProperty e;
    public final FragmentActivity f;
    public InterfaceC1722600uop g;
    public final ReadOnlyProperty h;
    public final boolean i;

    @Override // X.InterfaceC373650Ee8
    public final Object LJIILIIL(String str, GeneralFloatingBar generalFloatingBar, Continuation<? super Boolean> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        InterfaceC1722600uop interfaceC1722600uop = this.g;
        if (interfaceC1722600uop != null) {
            interfaceC1722600uop.LIZLLL();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAVCallServiceLogic.class, "conversationQueryServiceLogic", "getConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupAVCallServiceLogic.class, "chatStickApiServiceLogic", "getChatStickApiServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = (ChatStickTopBarServiceLogic) this.h.getValue(this, j[1]);
        if (chatStickTopBarServiceLogic != null) {
            chatStickTopBarServiceLogic.f10477m.remove(107);
        }
        InterfaceC1722600uop interfaceC1722600uop = this.g;
        if (interfaceC1722600uop != null) {
            interfaceC1722600uop.LIZIZ(this.d.getConversationId());
        }
    }

    public final void LJIILLIIL() {
        boolean z;
        boolean z2;
        if (this.c.getCheckAndJumpToCall() > 0) {
            int checkAndJumpToCall = this.c.getCheckAndJumpToCall() - 1;
            if (checkAndJumpToCall == 3) {
                z = true;
            } else {
                z = false;
                if (checkAndJumpToCall == 2) {
                    z2 = true;
                }
                LJIIZILJ("", checkAndJumpToCall, z, z2, null, this.c.getEnterFromForMob(), new XrMobParams(XrMobEnterFrom.UNKNOWN.getValue(), XrMobEnterMethod.UNKNOWN.getValue(), null, null));
                this.c.setCheckAndJumpToCall(0);
            }
            z2 = false;
            LJIIZILJ("", checkAndJumpToCall, z, z2, null, this.c.getEnterFromForMob(), new XrMobParams(XrMobEnterFrom.UNKNOWN.getValue(), XrMobEnterMethod.UNKNOWN.getValue(), null, null));
            this.c.setCheckAndJumpToCall(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ReadOnlyProperty readOnlyProperty = this.h;
        KProperty<?>[] kPropertyArr = j;
        ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = (ChatStickTopBarServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
        if (chatStickTopBarServiceLogic != null) {
            chatStickTopBarServiceLogic.LJIL(107, this);
        }
        this.g = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJIL(this.d.getConversationId(), this.f, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
        ((GroupConversationQueryServiceLogic) this.e.getValue(this, kPropertyArr[0])).LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 98));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAVCallServiceLogic(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.d = (GroupSessionInfo) sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, GroupConversationQueryServiceLogic.class, null);
        this.f = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        this.h = getInjectionAware().LJI(this, ChatStickTopBarServiceLogic.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "halfMode");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.i = zBooleanValue;
    }

    @Override // X.InterfaceC373650Ee8
    public final Object LJIIL(List<GeneralFloatingBarExtModel> list, Continuation<? super List<C373660Ee9>> continuation) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (GeneralFloatingBarExtModel generalFloatingBarExtModel : list) {
            arrayList.add(new C373660Ee9(null, generalFloatingBarExtModel.LIZIZ(), generalFloatingBarExtModel.LIZJ(), !this.i));
        }
        return arrayList;
    }

    public final void LJIIZILJ(final String clickFrom, final int i, final boolean z, boolean z2, final StartIMSingleCallParams.ApplyEffectParams applyEffectParams, final String str, final XrMobParams xrMobParams) {
        Long longOrNull;
        Map<String, String> ext;
        String str2;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.d.getConversationId());
        if (conversationLJII != null) {
            StartIMGroupFeedShareParams startIMGroupFeedShareParams = null;
            if (!conversationLJII.isMember()) {
                C1745020vOz.LJII((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f11488a, 0, 12);
                return;
            }
            if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII)) {
                C1745020vOz.LJII((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f1140b1, 0, 12);
                return;
            }
            if (conversationLJII.isDissolved()) {
                C1745020vOz.LJII((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f114133, 0, 12);
                return;
            }
            if (conversationLJII.getMemberCount() <= 1) {
                return;
            }
            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
            if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str2 = ext.get("a:voip_room_id")) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
            } else {
                longOrNull = null;
            }
            long conversationShortId = conversationLJII.getConversationShortId();
            if (z2) {
                PlatformAbility.LIZIZ.getFeedLiveShare().LJI();
                startIMGroupFeedShareParams = new StartIMGroupFeedShareParams("chat", clickFrom, "group_chat_input_panel", "group", xrMobParams);
            }
            PlatformAbility.LIZIZ.getXrtcAwemeService().LJJIIZI(longOrNull, conversationShortId, startIMGroupFeedShareParams, clickFrom, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic$checkAndJumpToAVCall$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    String str3;
                    boolean z3;
                    Integer num2 = num;
                    if (num2 != null) {
                        GroupAVCallServiceLogic groupAVCallServiceLogic = this.this$0;
                        int iIntValue = num2.intValue();
                        String str4 = str;
                        groupAVCallServiceLogic.getClass();
                        if (iIntValue == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        GroupChatVideoCallDialog groupChatVideoCallDialog = new GroupChatVideoCallDialog((Context) groupAVCallServiceLogic.getInjectionAware().get(Context.class, null));
                        groupChatVideoCallDialog.setText(Integer.valueOf(iIntValue));
                        groupChatVideoCallDialog.setConfirmListener(new ALambdaS32S1110000_34(str4, groupAVCallServiceLogic, z3, 2));
                        C1451405fR.LIZ(groupChatVideoCallDialog, 9, (LifecycleOwner) groupAVCallServiceLogic.getInjectionAware().LIZ(LifecycleOwner.class, null));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(groupChatVideoCallDialog);
                    } else {
                        GroupAVCallServiceLogic groupAVCallServiceLogic2 = this.this$0;
                        Conversation conversation = conversationLJII;
                        String str5 = clickFrom;
                        boolean z4 = z;
                        int i2 = i;
                        StartIMSingleCallParams.ApplyEffectParams applyEffectParams2 = applyEffectParams;
                        XrMobParams xrMobParams2 = xrMobParams;
                        groupAVCallServiceLogic2.getClass();
                        IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
                        Activity activity = (Activity) groupAVCallServiceLogic2.getInjectionAware().get(Activity.class, null);
                        String conversationId = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        iGroupServiceLIZLLL.LJJI(activity, conversationId, str5, z4, i2, applyEffectParams2, xrMobParams2);
                        if (i == 0) {
                            str3 = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str3 = "audio";
                        }
                        C1854550yFe.LLIIIZ(str3);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
