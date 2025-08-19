package com.ss.android.ugc.aweme.closefriends;

import X.C09E0;
import X.C0G0B;
import X.C102H;
import X.C103Y;
import X.C113G;
import X.C1407020mbp;
import X.C194902116z;
import X.C2318031Fhe;
import X.C2319041FjH;
import X.C382230Ery;
import X.C387380F0r;
import X.C855730Xaq;
import X.InterfaceC19383210lf;
import X.InterfaceC371120Ea3;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModel;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsFeatureExperiment;
import com.ss.android.ugc.aweme.closefriends.relation.CfUidInfo;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS80S1000000_29;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes33.dex */
public final class CloseFriendsService implements ICloseFriendsService {
    public static volatile CloseFriendsService LIZ;

    public static CloseFriendsService LJIJI() {
        if (LIZ == null) {
            synchronized (CloseFriendsService.class) {
                if (LIZ == null) {
                    LIZ = new CloseFriendsService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final String LIZJ() {
        return "notification_notice";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final int LIZIZ() {
        return CloseFriendsDataService.INSTANCE.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIJ() {
        return CloseFriendsFeatureExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean isExperimentOn() {
        return CloseFriendsFeatureExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    @Deprecated(message = "use observeCloseFriendsCompact")
    public final LiveData<List<String>> LIZ() {
        return CloseFriendsDataService.INSTANCE.LJI().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIIJ() {
        if (!CloseFriendsFeatureExperiment.LIZ()) {
            return false;
        }
        if (C855730Xaq.LIZJ.LIZ(0, "close_friends_moment") != 0 && !MomentService.INSTANCE.LJJJJIZL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIIJJI() {
        ((Keva) CloseFriendsRelationKeva.LIZ.getValue()).storeBoolean(CloseFriendsRelationKeva.LIZ("key_widget_guide_status"), false);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIILJJIL() {
        ((Keva) CloseFriendsRelationKeva.LIZ.getValue()).storeBoolean(CloseFriendsRelationKeva.LIZ("key_im_close_friends_guide"), true);
        EventBusWrapper.post(new C1407020mbp(4, null));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final String LJ() {
        long jLongValue;
        Map<String, Long> mapLIZLLL = FamiliarCloseFriendsServiceImpl.LJIJ().LIZLLL();
        ArrayList arrayList = new ArrayList(mapLIZLLL.size());
        for (Map.Entry<String, Long> entry : mapLIZLLL.entrySet()) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(entry.getKey());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            arrayList.add(new CfUidInfo(jLongValue, entry.getValue().longValue()));
        }
        try {
            String json = C09E0.LIZ().toJson(arrayList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.clo77", "gcfuidinf1", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strValueOf = String.valueOf(e.getMessage());
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("CloseFriendsService", strValueOf);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIIIZ(User user) {
        String uid;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCloseFriendsMarkNoticeUser, ");
        Pair<String, ? extends User> pair = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        C103Y.LIZ(StringBuilderCache.release(sb));
        if (user != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (user.getIsCloseFriend() == 1) {
                i = 3;
            } else {
                i = 2;
            }
            user.setCloseFriendType(i);
            pair = TuplesKt.to(curUserId, user);
        }
        C102H.LJII = pair;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIIL(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        CloseFriendsInviteDialog.Companion.getClass();
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(CloseFriendsInviteDialog.INVITE_FRAGMENT_TAG);
        Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag("CloseFriendsSelectDialog");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded() || !fragmentFindFragmentByTag.isResumed()) {
            if (fragmentFindFragmentByTag2 != null && fragmentFindFragmentByTag2.isAdded() && fragmentFindFragmentByTag2.isResumed()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIIZILJ(FragmentManager fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        if (com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.LIZ()) {
            CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("moment_popup", "friends_list");
            closeFriendsInviteDialogConfig.setMomentPreviousPage("friends_list");
            LJIILLIIL(fm, "friends_list", closeFriendsInviteDialogConfig, null);
        } else {
            CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig2 = new CloseFriendsInviteDialogConfig("scene_friends_list_advanced", "friends_list");
            closeFriendsInviteDialogConfig2.setMomentPreviousPage("friends_list");
            LJIILLIIL(fm, "friends_list", closeFriendsInviteDialogConfig2, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJI(LifecycleOwner lifecycleOwner, final Function1<? super List<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CloseFriendsDataService closeFriendsDataService = CloseFriendsDataService.INSTANCE;
        final List<String> listLJIIIIZZ = closeFriendsDataService.LJIIIIZZ();
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.01UD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                callback.invoke(listLJIIIIZZ);
            }
        });
        closeFriendsDataService.LIZJ(C382230Ery.LIZ(new ALambdaS922S0100000_38(lifecycleOwner, 165)), new ALambdaS892S0100000_8(callback, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 133));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final Observable LJII(int i, int i2, long j) {
        return C0G0B.LIZ(((ICloseFriendsOperationApi) CloseFriendsOperation.LIZ.getValue()).changeCloseFriendsStatus(j, i, i2, ""));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final InterfaceC19383210lf LIZLLL(Fragment fragment, final int i, final C113G config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        final RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = (RawFamiliarFriendsViewModel) ViewModelProviders.of(fragment).get(RawFamiliarFriendsViewModel.class);
        return (InterfaceC19383210lf) ViewModelProviders.of(fragment, new ViewModelProvider.Factory(i, rawFamiliarFriendsViewModel, config) { // from class: X.113A
            public final int a;
            public final RawFamiliarFriendsViewModel b;
            public final C113G c;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(CloseFriendsManageViewModel.class)) {
                    return new CloseFriendsManageViewModel(this.a, this.b, this.c);
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }

            {
                Intrinsics.checkNotNullParameter(rawFamiliarFriendsViewModel, "familiarFriendsVM");
                this.a = i;
                this.b = rawFamiliarFriendsViewModel;
                this.c = config;
            }
        }).get(CloseFriendsManageViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJFF(final String str, final Function0 function0, final boolean z) {
        C0G0B.LIZ(((ICloseFriendsOperationApi) CloseFriendsOperation.LIZ.getValue()).switchCloseFriends("close_friend_moment", !z ? 1 : 0)).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.CloseFriendsOperation$switchCloseFriend$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                String str2;
                C855730Xaq.LIZJ.LIZLLL(!z ? 1 : 0, "close_friends_moment");
                if (z) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_status", str2);
                String str3 = str;
                if (str3 != null) {
                    eventMapBuilderNewBuilder.appendParam("enter_from", str3);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsOperation", "com.ss.android.ugc.aweme.closefriends.CloseFriendsOperation$switchCloseFriend$1", "invoke", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                EventBusWrapper.postSticky(new C1407020mbp(z ? 1 : 0, null));
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                return Unit.INSTANCE;
            }
        }, 25), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(270), 25));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final DialogFragment LJIILLIIL(FragmentManager fragmentManager, String enterFrom, CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig, Function0<Unit> function0) {
        String highLightUid;
        String insertUid;
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig2 = closeFriendsInviteDialogConfig;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInviteDialog, highLightUid=");
        if (closeFriendsInviteDialogConfig2 != null) {
            highLightUid = closeFriendsInviteDialogConfig2.getHighLightUid();
        } else {
            highLightUid = null;
        }
        sb.append(highLightUid);
        sb.append(", insertUid=");
        if (closeFriendsInviteDialogConfig2 != null) {
            insertUid = closeFriendsInviteDialogConfig2.getInsertUid();
        } else {
            insertUid = null;
        }
        sb.append(insertUid);
        C103Y.LIZ(StringBuilderCache.release(sb));
        C194902116z c194902116z = CloseFriendsInviteDialog.Companion;
        if (closeFriendsInviteDialogConfig2 == null) {
            closeFriendsInviteDialogConfig2 = new CloseFriendsInviteDialogConfig("moment_popup", "close_friends_moment_popup");
        }
        return C194902116z.LIZ(c194902116z, fragmentManager, enterFrom, closeFriendsInviteDialogConfig2, function0, null, null, 48);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final DialogFragment LJIIIIZZ(FragmentManager fragmentManager, String enterFrom, String str, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C194902116z c194902116z = CloseFriendsInviteDialog.Companion;
        if (str == null) {
            str = "moment_popup";
        }
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig(str, enterFrom);
        closeFriendsInviteDialogConfig.setFromCamera(true);
        return C194902116z.LIZ(c194902116z, fragmentManager, enterFrom, closeFriendsInviteDialogConfig, function02, function0, null, 32);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIILL(Context context, final String str, final String str2, final String str3, final String str4, final boolean z) {
        final boolean z2;
        final String str5 = null;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.equals(str2, "notice_digg") && !TextUtils.equals(str2, "notice_digg_comment")) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (str == null) {
            ((Keva) CloseFriendsRelationKeva.LIZ.getValue()).storeBoolean(CloseFriendsRelationKeva.LIZ("key_im_close_friends_guide"), true);
            EventBusWrapper.post(new C1407020mbp(2, null));
            IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(C2319041FjH.LIZIZ, context, new MomentPageEnterParamsBuilder(new ALambdaS80S1000000_29(str3, 1)), null, null, 12, null);
            return;
        }
        IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(C2319041FjH.LIZIZ, context, new MomentPageEnterParamsBuilder(new Function1<MomentPageEnterParamsBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.CloseFriendsService$enterMomentPageByIM$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MomentPageEnterParamsBuilder momentPageEnterParamsBuilder) {
                String str6;
                boolean z3;
                MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = momentPageEnterParamsBuilder;
                Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
                String str7 = str3;
                if (str7 == null) {
                    str7 = "notification_notice";
                }
                MomentPageEnterParamsBuilder.setEnterFrom(str7);
                MomentPageEnterParamsBuilder.setInsertedAwemeId(str);
                MomentPageEnterParamsBuilder.setEnterType("feed");
                MomentPageEnterParamsBuilder.setCid(str5);
                if (!TextUtils.equals(str2, "notice_at") && !TextUtils.equals(str2, "comment_count")) {
                    if (TextUtils.equals(str2, "notice_digg")) {
                        str6 = "like";
                    } else {
                        str6 = null;
                    }
                } else {
                    str6 = UGCMonitor.EVENT_COMMENT;
                }
                MomentPageEnterParamsBuilder.setCommentTab(str6);
                MomentPageEnterParamsBuilder.setPreviousPage("notification_notice");
                MomentPageEnterParamsBuilder.setInsertUidForVisitorPanel(str4);
                if (z2 && !z) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                MomentPageEnterParamsBuilder.setShouldOpenVisitorPanel(z3);
                MomentPageEnterParamsBuilder.setFromDiggNotice(z2);
                return Unit.INSTANCE;
            }
        }), null, null, 12, null);
    }
}
