package com.ss.android.ugc.aweme.closefriends;

import X.AnonymousClass1174;
import X.AnonymousClass1175;
import X.C0LZO;
import X.C117O;
import X.C194902116z;
import X.C194921117s;
import X.C2264311DdC;
import X.C381740ErB;
import X.C381760ErD;
import X.C382480EsN;
import X.C414950G8s;
import X.C414960G8t;
import X.C8284035j;
import X.InterfaceC19368610jJ;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsStatusResponse;
import com.ss.android.ugc.aweme.closefriends.relation.refactor.CloseFriendsRefactorCompactObserver;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes33.dex */
public final class CloseFriendsRelationService implements ICloseFriendsRelationService {
    public static volatile CloseFriendsRelationService LIZ;

    public static CloseFriendsRelationService LIZIZ() {
        if (LIZ == null) {
            synchronized (CloseFriendsRelationService.class) {
                if (LIZ == null) {
                    LIZ = new CloseFriendsRelationService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean t8() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final int LIZJ() {
        return CloseFriendsDataService.INSTANCE.getMyCfCount();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final long getOnboardingTimeStamp() {
        return OnboardingStatusManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final BaseComponent<ViewModel> m8() {
        return new MACloseFriendsComponent();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean LIZ() {
        if (OnboardingStatusManager.LIZ() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean getTwoWayCloseFriendEnable() {
        if (ABManager.getInstance().getIntValue(true, "sk2_use_double_close_friend", 31744, 2) == 2 && C8284035j.LIZ() && LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean needShowPublishObdBlockDialogV2() {
        com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService closeFriendsRelationService = com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ;
        if (!closeFriendsRelationService.LIZ() || closeFriendsRelationService.t8()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean n8() {
        if (!C8284035j.LIZ() || LIZ() || OnboardingStatusManager.LIZ != null) {
            return true;
        }
        Object value = OnboardingStatusManager.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_close_friends_onboarding_cache");
        sb.append(AccountProxyService.userService().getCurUserId());
        if (((Keva) value).contains(StringBuilderCache.release(sb))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final List<C382480EsN> v8() {
        Collection<CloseFriendModel> collectionValues = CloseFriendsDataService.INSTANCE.LJFF().values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(C381760ErD.LIZ((CloseFriendModel) it.next()));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean LIZLLL() {
        Boolean boolIsCompleteCfObd;
        SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
        if (socialFamiliarSettingData != null) {
            boolIsCompleteCfObd = socialFamiliarSettingData.isCompleteCfObd();
        } else {
            boolIsCompleteCfObd = null;
        }
        Lazy lazy = CFSingleObdUtils.LIZ;
        if (!C194921117s.LIZIZ.isExperimentOn()) {
            return false;
        }
        if (boolIsCompleteCfObd == null) {
            return ((Keva) CFSingleObdUtils.LIZ.getValue()).getBoolean(AccountProxyService.userService().getCurUserId(), false);
        }
        ((Keva) CFSingleObdUtils.LIZ.getValue()).storeBoolean(AccountProxyService.userService().getCurUserId(), boolIsCompleteCfObd.booleanValue());
        return boolIsCompleteCfObd.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final C382480EsN LJFF(String str) {
        CloseFriendModel closeFriendModelLIZLLL = CloseFriendsDataService.INSTANCE.LIZLLL(str);
        if (closeFriendModelLIZLLL != null) {
            return C381760ErD.LIZ(closeFriendModelLIZLLL);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final InterfaceC19368610jJ u8(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new CloseFriendsRefactorCompactObserver(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void r8(Function1 function1) {
        if (function1 != null) {
            Long l = OnboardingStatusManager.LIZ;
            OnboardingStatusManager.LIZJ.put("MomentPageLegacyComponent", function1);
        } else {
            Long l2 = OnboardingStatusManager.LIZ;
            OnboardingStatusManager.LIZJ.remove("MomentPageLegacyComponent");
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final String o8(String str) {
        Integer numValueOf;
        if (str == null) {
            return "";
        }
        C382480EsN c382480EsNLJFF = com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.LJFF(str);
        if (c382480EsNLJFF != null && (numValueOf = Integer.valueOf(c382480EsNLJFF.LIZJ)) != null) {
            if (numValueOf.intValue() == 1) {
                return "one_way_close_friends";
            }
            if (numValueOf.intValue() == 3) {
                return "both_way_close_friends";
            }
            return "only_friends";
        }
        return "only_friends";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final String q8(String uid) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C382480EsN c382480EsNLJFF = LJFF(uid);
        if (c382480EsNLJFF != null && (numValueOf = Integer.valueOf(c382480EsNLJFF.LIZJ)) != null) {
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                if (numValueOf.intValue() == 3) {
                    return "both_way_close_friends";
                }
                return "only_friends";
            }
            return "one_way_close_friends";
        }
        return "only_friends";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void p8(Long l) {
        int iLIZJ;
        if (l != null) {
            Long l2 = OnboardingStatusManager.LIZ;
            OnboardingStatusManager.LIZIZ(l.longValue());
            return;
        }
        RelationLog.i("cf_relation", "updateSettingData, sk2Onboard is null, retry");
        if (OnboardingStatusManager.LIZ() <= 0) {
            int i = OnboardingStatusManager.LIZIZ;
            C414960G8t c414960G8t = (C414960G8t) SettingsManager.getInstance().getValueSafely("obd_request_retry_config", C414960G8t.class, C414950G8s.LIZ);
            if (c414960G8t != null) {
                iLIZJ = c414960G8t.LIZJ();
            } else {
                iLIZJ = 3;
            }
            if (i < iLIZJ) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OnboardingStatusManager$triggerRetry$1(null), 2, null);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local timestamp: ");
        sb.append(OnboardingStatusManager.LIZ());
        sb.append(", triggerRetry retryTimes ");
        sb.append(OnboardingStatusManager.LIZIZ);
        RelationLog.i("OnboardingStatusManager", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void LJII(int i, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        CloseFriendsDataService.INSTANCE.LJIIJ("other", CollectionsKt__CollectionsJVMKt.listOf(new C381740ErB(uid, i)));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final DialogFragment showRebuildRelationDialog(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, Function0<Unit> function0) {
        String strLLLZZIL;
        Function0<Unit> successCallback;
        String cameraPreviousPage;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        C0LZO c0lzoLJJIJIIJI = MomentService.INSTANCE.LJJIJIIJI(ActivityStack.getTopActivity());
        String str = "";
        if (c0lzoLJJIJIIJI == null || (strLLLZZIL = c0lzoLJJIJIIJI.LLLZZIL()) == null) {
            strLLLZZIL = "";
        }
        C194902116z c194902116z = CloseFriendsInviteDialog.Companion;
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("new_journey_camera", strLLLZZIL);
        if (closeFriendsManageParams != null && (cameraPreviousPage = closeFriendsManageParams.getCameraPreviousPage()) != null) {
            str = cameraPreviousPage;
        }
        closeFriendsInviteDialogConfig.setCameraPreviousPage(str);
        if (closeFriendsManageParams != null) {
            successCallback = closeFriendsManageParams.getSuccessCallback();
        } else {
            successCallback = null;
        }
        return C194902116z.LIZ(c194902116z, fragmentManager, strLLLZZIL, closeFriendsInviteDialogConfig, function0, successCallback, null, 32);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final DialogFragment showCloseFriendRelationDialogWithPublication(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, Function0<Unit> function0, Function0<Unit> function02) {
        String enterFrom;
        String publishBtnText;
        String cameraPreviousPage;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        C194902116z c194902116z = CloseFriendsInviteDialog.Companion;
        String str = "";
        if (closeFriendsManageParams == null || (enterFrom = closeFriendsManageParams.getEnterFrom()) == null) {
            enterFrom = "";
        }
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("scene_relation_panel_with_publication_ability", enterFrom);
        if (closeFriendsManageParams != null && (cameraPreviousPage = closeFriendsManageParams.getCameraPreviousPage()) != null) {
            str = cameraPreviousPage;
        }
        closeFriendsInviteDialogConfig.setCameraPreviousPage(str);
        if (closeFriendsManageParams != null) {
            publishBtnText = closeFriendsManageParams.getPublishBtnText();
        } else {
            publishBtnText = null;
        }
        closeFriendsInviteDialogConfig.setPublishBtnText(publishBtnText);
        return C194902116z.LIZ(c194902116z, fragmentManager, "", closeFriendsInviteDialogConfig, function0, null, function02, 16);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final DialogFragment showCloseFriendManageDialog(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, boolean z, boolean z2, boolean z3, Function0<Unit> function0) {
        C0LZO c0lzoLJJIJIIJI;
        String strLLLZZIL;
        String cameraPreviousPage;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        String str = "";
        if (!z2 ? (c0lzoLJJIJIIJI = MomentService.INSTANCE.LJJIJIIJI(ActivityStack.getTopActivity())) == null || (strLLLZZIL = c0lzoLJJIJIIJI.LLLZZIL()) == null : closeFriendsManageParams == null || (strLLLZZIL = closeFriendsManageParams.getEnterFrom()) == null) {
            strLLLZZIL = "";
        }
        C194902116z c194902116z = CloseFriendsInviteDialog.Companion;
        String publishBtnText = null;
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("moment_popup", strLLLZZIL);
        closeFriendsInviteDialogConfig.setFromCamera(z);
        closeFriendsInviteDialogConfig.setClickTopIcon(z2);
        closeFriendsInviteDialogConfig.setNeedWidgetGuide(z3);
        if (closeFriendsManageParams != null && (cameraPreviousPage = closeFriendsManageParams.getCameraPreviousPage()) != null) {
            str = cameraPreviousPage;
        }
        closeFriendsInviteDialogConfig.setCameraPreviousPage(str);
        if (closeFriendsManageParams != null) {
            publishBtnText = closeFriendsManageParams.getPublishBtnText();
        }
        closeFriendsInviteDialogConfig.setPublishBtnText(publishBtnText);
        return C194902116z.LIZ(c194902116z, fragmentManager, strLLLZZIL, closeFriendsInviteDialogConfig, function0, null, null, 48);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1178] */
    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void s8(String uid, int i, final int i2, final String enterFrom, final String previousPage, final Function1<? super CloseFriendsStatusResponse, Unit> function1, final Function1<? super Throwable, Unit> function12, final Map<String, String> extraMob) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        int i3 = 1;
        if (i != 1) {
            i3 = 0;
        }
        Function1<AnonymousClass1174, Unit> function13 = new Function1<AnonymousClass1174, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.CloseFriendsRelationService$changeRelationForRefactor$config$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AnonymousClass1174 anonymousClass1174) {
                AnonymousClass1174 build = anonymousClass1174;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.LIZJ = i2;
                build.LIZLLL = enterFrom;
                build.LJ = previousPage;
                String str = extraMob.get("relation_tag");
                if (str != null) {
                    Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("relation_tag", str));
                    Intrinsics.checkNotNullParameter(mapMapOf, "<set-?>");
                    build.LJFF = mapMapOf;
                }
                return Unit.INSTANCE;
            }
        };
        AnonymousClass1174 anonymousClass1174 = new AnonymousClass1174();
        function13.invoke(anonymousClass1174);
        CloseFriendsDataService.INSTANCE.LJ(new AnonymousClass1175(uid, i3, anonymousClass1174), new C117O() { // from class: X.1178
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C117M
            public final void LIZIZ(C117N resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                Object closeFriendsStatusResponse = resp.LIZIZ;
                if ((closeFriendsStatusResponse instanceof CloseFriendsStatusResponse) && closeFriendsStatusResponse != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refactor -> oldService callSuccess, ");
                    sb.append(closeFriendsStatusResponse);
                    RelationLog.i("cf_relation", StringBuilderCache.release(sb));
                } else {
                    closeFriendsStatusResponse = new CloseFriendsStatusResponse(0, 0, null, resp.LIZ.LIZJ.getValue(), null);
                }
                Function1<CloseFriendsStatusResponse, Unit> function14 = function1;
                if (function14 != 0) {
                    function14.invoke(closeFriendsStatusResponse);
                }
            }

            @Override // X.C117M
            public final void LIZJ(C117K error) {
                String message;
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refactor -> oldService callFailed, ");
                Throwable th = error.LIZJ;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                RelationLog.i("cf_relation", StringBuilderCache.release(sb));
                Function1<Throwable, Unit> function14 = function12;
                if (function14 != null) {
                    Throwable runtimeException = error.LIZJ;
                    if (runtimeException == null) {
                        runtimeException = new RuntimeException(error.LIZ);
                    }
                    function14.invoke(runtimeException);
                }
            }
        });
    }
}
