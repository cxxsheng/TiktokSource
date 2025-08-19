package com.ss.android.ugc.aweme.following.special;

import X.C19456710xW;
import X.C556160Lkp;
import X.C840820Wrt;
import X.C953303hI;
import Y.AConsumerS125S0100000_38;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.experiment.SpecialFollowFixExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SpecialFollowServiceImpl implements ISpecialFollowService {
    public static volatile SpecialFollowServiceImpl LIZIZ;
    public final Lazy LIZ;

    public static SpecialFollowServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (SpecialFollowServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SpecialFollowServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public SpecialFollowServiceImpl() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SpecialFollowServiceImpl_<init>_mainHandler");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(244));
    }

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZLLL(String toastString) {
        Intrinsics.checkNotNullParameter(toastString, "toastString");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("toast_detail", toastString);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("special_follow_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl", "com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl", "mobSpecialFollowToast", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZIZ(FragmentManager fragmentManager, String enterFrom, User user) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SpecialFollowTeachDialog.Companion.getClass();
        SpecialFollowTeachDialog specialFollowTeachDialog = new SpecialFollowTeachDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("user", user);
        bundle.putSerializable("enter_from", enterFrom);
        specialFollowTeachDialog.setArguments(bundle);
        specialFollowTeachDialog.show(fragmentManager, "SpecialFollowTeachDialog");
    }

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZ(String enterFrom, String entrancePosition, String str, String authorId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entrancePosition, "entrancePosition");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("entrance_position", entrancePosition);
        eventMapBuilderNewBuilder.appendParam("author_id", authorId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("special_follow_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl", "com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl", "mobSpecialFollowEntranceShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZJ(final String userId, String str, int i, final String enterFrom, String enterMethod, Map<String, String> map, final FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, final int i2, final Function1<? super Result<SpecialFollowCommitResponse>, Unit> function1) {
        String str2;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        RxExtKt.LIZ(((SpecialFollowApi) this.LIZ.getValue()).commitSpecialFollow(userId, str, i, enterFrom, enterMethod)).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<SpecialFollowCommitResponse, Unit>() { // from class: com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl$commitSpecialFollow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SpecialFollowCommitResponse specialFollowCommitResponse) {
                int iIntValue;
                SpecialFollowCommitResponse specialFollowCommitResponse2 = specialFollowCommitResponse;
                Function1<Result<SpecialFollowCommitResponse>, Unit> function12 = function1;
                if (function12 != null) {
                    Result.m1866constructorimpl(specialFollowCommitResponse2);
                    function12.invoke(Result.m1865boximpl(specialFollowCommitResponse2));
                }
                IUserService iUserService = C556160Lkp.LIZ;
                String str3 = userId;
                Integer followStatus = specialFollowCommitResponse2.getFollowStatus();
                if (followStatus != null) {
                    iIntValue = followStatus.intValue();
                } else {
                    iIntValue = 0;
                }
                iUserService.LJIIL(new C953303hI(str3, iIntValue, i2));
                Integer followStatus2 = specialFollowCommitResponse2.getFollowStatus();
                if (followStatus2 != null && followStatus2.intValue() == 1) {
                    if (SpecialFollowFixExperiment.LIZ()) {
                        DmtToast.makeNeutralToast(C840820Wrt.LIZJ(), R.string.__res_0x7f11326c).show();
                    } else {
                        FragmentManager fragmentManager2 = fragmentManager;
                        if (fragmentManager2 != null) {
                            SpecialFollowServiceImpl specialFollowServiceImpl = this;
                            String str4 = enterFrom;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("special_follow_keva_");
                            sb.append(AccountProxyService.userService().getCurUserId());
                            Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
                            if (!repo.getBoolean("animation_show", false)) {
                                SpecialFollowTeachDialog.Companion.getClass();
                                String strLIZ = C19456710xW.LIZ();
                                if ((strLIZ != null && strLIZ.length() != 0) || repo.getInt("dialog_show", 0) < 1) {
                                    specialFollowServiceImpl.LIZIZ(fragmentManager2, str4, null);
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 77), new AConsumerS125S0100000_38((Function1) new ALambdaS500S0200000_27(this, (SpecialFollowServiceImpl) function1, (Function1<? super Result<SpecialFollowCommitResponse>, Unit>) 24), 77));
        if (i == 1) {
            str2 = "special_follow";
        } else {
            str2 = "special_follow_cancel";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("entrance_position", enterMethod);
        eventMapBuilderNewBuilder.appendParam(map);
        eventMapBuilderNewBuilder.appendParam("author_id", userId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl", "com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl", "mobSpecialFollow", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
