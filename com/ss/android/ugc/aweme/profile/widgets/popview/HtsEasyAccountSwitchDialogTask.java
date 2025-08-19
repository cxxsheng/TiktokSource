package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC19824012aZ;
import X.C10WB;
import X.C112J;
import X.C19287610Rb;
import X.C19290810Sh;
import X.C549160LYx;
import X.C801500VPl;
import X.C806830VeA;
import X.C806850VeC;
import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.HtsAccountSwitchEntranceScene;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog;
import com.ss.android.ugc.aweme.profile.util.EasySwitchAccountHelper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class HtsEasyAccountSwitchDialogTask extends AbstractC19824012aZ<Dialog> {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(613));

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IHtsAccountSwitchService iHtsAccountSwitchService = (IHtsAccountSwitchService) this.e.getValue();
        if (iHtsAccountSwitchService != null && iHtsAccountSwitchService.canShowAccountSwitchEntrance(HtsAccountSwitchEntranceScene.POP_VIEW_DIALOG)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AccountProxyService.userService().allUidList().size() >= 2) {
            C549160LYx.LIZ(this, true);
        } else {
            new C806830VeA(new Function5<C806850VeC, List<? extends C806850VeC>, Set<? extends C801500VPl>, Map<String, ? extends Triple<? extends Long, ? extends Boolean, ? extends Integer>>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.profile.widgets.popview.HtsEasyAccountSwitchDialogTask.runAsyncTask.1
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(C806850VeC c806850VeC, List<? extends C806850VeC> list, Set<? extends C801500VPl> set, Map<String, ? extends Triple<? extends Long, ? extends Boolean, ? extends Integer>> map, Boolean bool) {
                    C806850VeC c806850VeC2 = c806850VeC;
                    List<? extends C806850VeC> others = list;
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(others, "others");
                    Intrinsics.checkNotNullParameter(map, "<unused var>");
                    if (c806850VeC2 == null) {
                        C549160LYx.LIZ(HtsEasyAccountSwitchDialogTask.this, false);
                        HtsEasyAccountSwitchDialogTask.this.getClass();
                    } else {
                        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c806850VeC2);
                        listMutableListOf.addAll(others);
                        if (zBooleanValue) {
                            if (listMutableListOf.size() >= 2) {
                                C549160LYx.LIZ(HtsEasyAccountSwitchDialogTask.this, true);
                            } else {
                                C549160LYx.LIZ(HtsEasyAccountSwitchDialogTask.this, false);
                            }
                            HtsEasyAccountSwitchDialogTask.this.getClass();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }).loadAsync();
        }
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        boolean zLJLJL;
        Map<String, Triple<Long, Boolean, Integer>> mapEmptyMap;
        PandaNickNameMy pandaNickNameMy;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            ALog.i("HtsEasyAccountSwitchDialogTask", "showPopView activity is null");
            return null;
        }
        MultiAccountNoticeViewModel multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) ViewModelProviders.of(fragmentActivityLIZJ).get(MultiAccountNoticeViewModel.class);
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(C10WB.LIZIZ(context));
        if (c19290810ShLIZIZ != null && (pandaNickNameMy = (PandaNickNameMy) c19290810ShLIZIZ.LIZIZ(PandaNickNameMy.class)) != null) {
            zLJLJL = pandaNickNameMy.LJLJL();
        } else {
            zLJLJL = false;
        }
        if (multiAccountNoticeViewModel == null || (mapEmptyMap = multiAccountNoticeViewModel.a) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        EasySwitchAccountDialog easySwitchAccountDialogLIZ = EasySwitchAccountHelper.LIZ(fragmentActivityLIZJ, "automatic", LiveAudienceAvatarConfig.DEFAULT, mapEmptyMap, zLJLJL, new ALambdaS511S0200000_38(context, this, NitaOptAB.OPEN_ALL), new ALambdaS922S0100000_38(this, 794));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(easySwitchAccountDialogLIZ);
        IHtsAccountSwitchService iHtsAccountSwitchService = (IHtsAccountSwitchService) this.e.getValue();
        if (iHtsAccountSwitchService == null) {
            return easySwitchAccountDialogLIZ;
        }
        iHtsAccountSwitchService.onTriggerEntranceShow(HtsAccountSwitchEntranceScene.POP_VIEW_DIALOG);
        return easySwitchAccountDialogLIZ;
    }
}
