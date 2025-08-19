package com.ss.android.ugc.aweme.im.internal;

import X.C0FQE;
import X.C1723450uqC;
import X.C1725970uuG;
import X.C1727770uxA;
import X.C1730040v0p;
import X.C1740710vI2;
import X.C1747030vSE;
import X.C1748700vUv;
import X.C1750140vXF;
import X.C1754790vek;
import X.C1836190xm2;
import X.C1857360yKB;
import X.C1858300yLh;
import X.C1858460yLx;
import X.C1859830yOA;
import X.C1860240yOp;
import X.C1865920yXz;
import X.C1866020yY9;
import X.C20433114qc;
import X.C20433614qh;
import X.C504990JkU;
import X.C530050Kjo;
import X.C532280KnP;
import X.CallableC1754180vdl;
import X.InterfaceC1733960v79;
import X.InterfaceC532250KnM;
import Y.ACallableS21S1100000_36;
import Y.ACallableS392S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.b2c.dialog.B2CMarkConversationDialog;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.consult.activity.IMConsultChatSettingActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupExitAddReportDialog;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.NotReadMultiDayExpiredHandler;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment5;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionExposureManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.PrivateMessageManagementActivity;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.im.service.experiment.IMPadLandScopeOptExp;
import com.ss.android.ugc.aweme.im.service.experiment.MessageTabPerfKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MessageListService implements IMessageListService {
    public static volatile MessageListService LIZ;

    public static MessageListService LJJIZ() {
        if (LIZ == null) {
            synchronized (MessageListService.class) {
                if (LIZ == null) {
                    LIZ = new MessageListService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final InterfaceC1733960v79 LJJII() {
        return IMConsultMsgManager.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJIIIIZZ() {
        return EnterpriseModeManager.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJJIJLIJ() {
        C530050Kjo.LIZ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean isSupportImEnterpriseMode() {
        return EnterpriseModeManager.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJII() {
        PlatformAbility.LIZIZ.getDonation().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJJIIZ() {
        PlatformAbility.LIZIZ.getDonation().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void forceRefresh() {
        C1859830yOA.LJIIIIZZ().g.LIZJ.sendEmptyMessage(1);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LIZ() {
        if (((Boolean) IMPadLandScopeOptExp.LIZIZ.getValue()).booleanValue() && PlatformAbility.LIZIZ.getPad().isPad()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJJIJIIJI() {
        if (LIZ() && PlatformAbility.LIZIZ.getPad().LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LIZIZ() {
        FragmentActivity fragmentActivity;
        Activity activityLJ = C1740710vI2.LJ();
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null) {
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(fragmentActivity, 144);
            if (MessageTabPerfKt.isMainThread()) {
                aLambdaS843S0100000_12.invoke();
            } else {
                Task.call(new ACallableS392S0100000_4(aLambdaS843S0100000_12, 34), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJIILJJIL() {
        boolean zLJIJJLI = C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds());
        if (!zLJIJJLI) {
            C1750140vXF c1750140vXF = C1750140vXF.LIZ;
            if ((!C1750140vXF.LJFF() || C1750140vXF.LIZIZ()) && !EnterpriseModeManager.LIZLLL()) {
                return false;
            }
            return true;
        }
        return zLJIJJLI;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIIIZ(boolean z) {
        SessionExposureManager.a.LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJIIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof C1865920yXz;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJIIZILJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof MessagesFragment5;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJIJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof MessagesFragment3;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof C1866020yY9;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LIZLLL(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1858300yLh c1858300yLh = NotReadMultiDayExpiredHandler.LIZ;
        C1858300yLh.LIZJ(cid);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final boolean LJIILLIIL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return SessionExpiredHelper.LJ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIL(EnterImSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1857360yKB.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJJIII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new B2CMarkConversationDialog(context));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final String LJJIIJZLJL(Conversation conversation) {
        C1754790vek c1754790vek = new C1754790vek("");
        C1860240yOp.LIZ(conversation, c1754790vek);
        String strLJLLL = C1754790vek.LJLLL(c1754790vek.E);
        Intrinsics.checkNotNullExpressionValue(strLJLLL, "getFirstTagInfo(...)");
        return strLJLLL;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final String LJJIIZI(Conversation conversation) {
        C1754790vek c1754790vek = new C1754790vek("");
        C1860240yOp.LIZ(conversation, c1754790vek);
        String strLJLLLL = C1754790vek.LJLLLL(c1754790vek);
        Intrinsics.checkNotNullExpressionValue(strLJLLLL, "getSecondTagInfo(...)");
        return strLJLLLL;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJJIJL(Context context) {
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PrivateMessageManagementActivity.class);
            intent.putExtra("enter_from", "message_tab");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIILL(FragmentActivity activity) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        SessionListUserActiveViewModel sessionListUserActiveViewModelLIZ = C504990JkU.LIZ(activity);
        NextLiveData<Integer> nextLiveDataZk1 = sessionListUserActiveViewModelLIZ.Zk1();
        Integer value = sessionListUserActiveViewModelLIZ.Zk1().getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        nextLiveDataZk1.setValue(Integer.valueOf(iIntValue + 1));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIIJJI(Long l) {
        C530050Kjo.LIZ().getClass();
        if (l != null && l.longValue() > 0) {
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(l);
            if (conversationLJI != null) {
                ConversationExtKt.LLLII(conversationLJI, "a:new_enter_group_count", String.valueOf(0L), true);
                ConversationExtKt.LLLII(conversationLJI, "a:new_enter_group_read", "0", true);
            }
            InterfaceC532250KnM.LIZ.getClass();
            C1730040v0p.LIZ.getClass();
            C532280KnP c532280KnP = C532280KnP.LIZIZ;
            if (l != null) {
                l.longValue();
                C20433614qh.LIZLLL().i1(l);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markReadAllAudit isNewEnterAudit conversationShortId ");
            sb.append(l);
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("markReadAllAudit !isNewEnterAudit conversationShortId ");
        sb2.append(l);
        IMLog.i(StringBuilderCache.release(sb2));
        C20433114qc.LIZ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIIJ(Long l, boolean z) {
        EnterpriseModeManager.LJ(l, z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final String LIZJ(Integer num, IMUser iMUser) {
        return C1725970uuG.LIZ(num, iMUser);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final String LJFF(Message message, BaseContent baseContent) {
        String strLJ = C1747030vSE.LJ(message, baseContent, true, true, false);
        Intrinsics.checkNotNullExpressionValue(strLJ, "wrapContentMsgHint(...)");
        return strLJ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xm2] */
    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final C1836190xm2 LJIILIIL(final LifecycleOwner lifecyclerOwner, final String str) {
        Intrinsics.checkNotNullParameter(lifecyclerOwner, "lifecyclerOwner");
        return new NewSessionListAdapter(lifecyclerOwner, str) { // from class: X.0xm2
            public final String F;

            @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
                RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
                IMViewExtKt.LIZIZ(viewHolderOnCreateFooterViewHolder.itemView, 0);
                return viewHolderOnCreateFooterViewHolder;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lifecyclerOwner);
                Intrinsics.checkNotNullParameter(lifecyclerOwner, "lifecyclerOwner");
                this.F = str;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onBindBasicViewHolder(holder, i);
                if ((holder instanceof C1859030yMs) && Intrinsics.areEqual(this.F, "card")) {
                    ((C1859020yMr) holder).f3828t.setVisibility(4);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                RecyclerView.ViewHolder viewHolderOnCreateBasicViewHolder = super.onCreateBasicViewHolder(parent, i);
                if (viewHolderOnCreateBasicViewHolder instanceof C1859030yMs) {
                    C1859030yMs c1859030yMs = (C1859030yMs) viewHolderOnCreateBasicViewHolder;
                    if (Intrinsics.areEqual(this.F, "card")) {
                        c1859030yMs.W = true;
                        c1859030yMs.f3832Y = true;
                        c1859030yMs.H2(UnitUtils.sp2px(36.0d));
                        c1859030yMs.f3828t.setVisibility(4);
                    }
                }
                return viewHolderOnCreateBasicViewHolder;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                super.onBindViewHolder(holder, i, payloads);
                MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("batch_operation_monitor_event");
                if (monitorDataLIZ != null) {
                    monitorDataLIZ.endInViewHolder(LLLLZLL(), i);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter, X.C0B7U
            public final void LLILII(int i, int i2, Context context, AbstractC1859050yMu session) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(session, "session");
                if (i2 != 1) {
                    return;
                }
                super.LLILII(i, i2, context, session);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIJ(String str, boolean z) {
        SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
        if (str != null) {
            ImTask.callInBackground("SessionExpiredHelper_releaseExpired", new CallableC1754180vdl(str, z));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJJIIJ(String str, boolean z) {
        NormalGroupRecommendManager.LIZ.getClass();
        NormalGroupRecommendManager.LJFF(str, z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJJIJ(String str, boolean z) {
        NormalGroupRecommendManager.LIZ.getClass();
        NormalGroupRecommendManager.LJ(str, z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final MessageReadStatusModel LJJIJIL(FragmentActivity activity, String conversationId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return RipsSessionListMsgReadStateViewModel.Yk1(activity).c.get(conversationId);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIJJ(String spUid, C1727770uxA callback) {
        Intrinsics.checkNotNullParameter(spUid, "spUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1858460yLx.LIZ().getClass();
        Conversation conversationW = C20433614qh.LJIILL().w(spUid);
        if (conversationW == null) {
            ImTask.callInBackground("IMConsultMsgManager_getConversationAsyncByUid", new ACallableS21S1100000_36(callback, spUid, 0));
        } else {
            callback.onSuccess(conversationW);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJIJJLI(FragmentManager fragmentManager, Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        GroupExitAddReportDialog.Companion.getClass();
        if (fragmentManager != null) {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("JoinGroupExitAddReportDialog");
            if (!(fragmentFindFragmentByTag instanceof GroupExitAddReportDialog) || fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new GroupExitAddReportDialog(conversation);
            }
            if (!fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "JoinGroupExitAddReportDialog");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final IMBaseSession LJJIJIIJIL(Conversation conversation, String str, boolean z) {
        return C1747030vSE.LIZJ(conversation, str, z, true);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final String LJJI(String str, BaseContent baseContent, Message message) {
        return C1747030vSE.LJI(str, baseContent, message, null, false, false);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJ(String conversationId, int i, IRequestListener callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            C1723450uqC.LIZ().LJIIIIZZ(conversationId, callback);
        } else {
            callback.onSuccess(conversationLJII);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final void LJJIFFI(Context context, Conversation conversation, HashMap<String, String> logMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        IMConsultChatSettingActivity.p.getClass();
        Intent intent = new Intent(context, (Class<?>) IMConsultChatSettingActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("key_conversation", conversation);
        intent.putExtra("key_log_map", logMap);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IMessageListService
    public final NextLiveData<Integer> LJJIL(FragmentActivity fragmentActivity, Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (z) {
            SessionListUserActiveViewModel sessionListUserActiveViewModel = (SessionListUserActiveViewModel) ViewModelProviders.of(fragment).get(SessionListUserActiveViewModel.class);
            sessionListUserActiveViewModel.e = true;
            return sessionListUserActiveViewModel.Zk1();
        }
        return C504990JkU.LIZ(fragmentActivity).Zk1();
    }
}
