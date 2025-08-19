package com.ss.android.ugc.incentive_social.goldlike;

import X.C1139170fdo;
import X.C1139710feg;
import X.C1AWC;
import X.C1AWK;
import X.C1AWO;
import X.C1AWP;
import X.C1AWS;
import X.C1HGI;
import X.C300660Bjh;
import X.C779860Ubl;
import X.C846270X1q;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeGuidePopover;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendBottomDialog;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendDialog;
import com.ss.android.ugc.incentive_social.goldlike.module.GoldLikeFeedBottomModule;
import com.ss.android.ugc.incentive_social.goldlike.ui.GoldLikeInteractionFragment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GoldLikeInteractionService implements IGoldLikeInteraction {
    public static final C1AWP Companion = new Object() { // from class: X.1AWP
    };
    public boolean jumpToFamiliarFromTaskPage;
    public String lastUnderTaskId;
    public QLiveData<String> underTakeLiveData = new QLiveData<>();
    public QLiveData<String> goldLikeSuccessLiveData = new QLiveData<>();

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public QLiveData<String> getGoldLikeSuccessEvent() {
        return this.goldLikeSuccessLiveData;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public boolean getJumpToFamiliarFromTaskPage() {
        return this.jumpToFamiliarFromTaskPage;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public QLiveData<String> getUnderTakeEvent() {
        return this.underTakeLiveData;
    }

    public QUIModule provideGoldLikeBottomButton() {
        return new GoldLikeFeedBottomModule();
    }

    public void clearGoldLikeIntroductionLimit() {
        GoldLikeStorageUtils.LIZIZ().storeBoolean("list_introduction", false);
    }

    public void clearGoldLikeExitDaysLimit() {
        GoldLikeStorageUtils.LIZIZ().storeInt("show_days_without_click", 0);
        GoldLikeStorageUtils.LIZIZ = 0;
    }

    public void clearGoldLikeFirstGuidePopoverLimit() {
        Lazy<Keva> lazy = GoldLikeGuidePopover.b;
        Boolean bool = Boolean.TRUE;
        if (bool != null) {
            GoldLikeGuidePopover.c = bool;
            Keva value = GoldLikeGuidePopover.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            value.storeBoolean("should_show_first_guide_popover", true);
        }
    }

    public void clearGoldLikeSendDialogLimit() {
        C300660Bjh c300660Bjh = GoldLikeSendDialog.Companion;
        Boolean bool = Boolean.TRUE;
        c300660Bjh.getClass();
        if (bool != null && !Intrinsics.areEqual(bool, GoldLikeSendDialog.shouldShowSendDialog)) {
            GoldLikeSendDialog.shouldShowSendDialog = bool;
            C300660Bjh.LIZ().storeBoolean("should_show_dialog", true);
        }
    }

    public void clearGoldLikeShowTimesLimit() {
        Integer num = GoldLikeStorageUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_times_per_day_");
        sb.append(GoldLikeStorageUtils.LIZJ());
        GoldLikeStorageUtils.LIZIZ().storeInt(StringBuilderCache.release(sb), 0);
        GoldLikeStorageUtils.LIZ = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017 A[PHI: r1
      0x0017: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x0015, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<java.lang.String, java.lang.String> getGoldLikeClickLottieResource() {
        /*
            r4 = this;
            X.1AWA r0 = X.C1AWB.LIZ()
            X.0fuw r0 = r0.LJ()
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r2 = ""
            if (r0 == 0) goto L14
            java.lang.String r1 = r0.LIZIZ()
            if (r1 != 0) goto L17
        L14:
            r1 = r2
            if (r0 == 0) goto L1e
        L17:
            java.lang.String r0 = r0.LIZ()
            if (r0 == 0) goto L1e
            r2 = r0
        L1e:
            r3.<init>(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.incentive_social.goldlike.GoldLikeInteractionService.getGoldLikeClickLottieResource():kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public void setJumpToFamiliarFromTaskPage(boolean z) {
        this.jumpToFamiliarFromTaskPage = z;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public String getDisplayCount(Long l) {
        if (l != null) {
            l.longValue();
            String strLIZIZ = C1HGI.LIZIZ(l.longValue());
            if (strLIZIZ != null) {
                return strLIZIZ;
            }
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public void showNoItemToast(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
        c1139170fdo.LIZLLL = 1;
        c1139170fdo.LIZIZ = "没有朋友视频，暂时无法送出金币赞~";
        c1139170fdo.LIZJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public IGoldLikeInteraction.GoldLikeGiftType getCoinsLikeGiftType(Aweme aweme) {
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            int i = awemeLiteInteractionStruct.giftType;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_LOOK;
                    }
                } else {
                    return IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_FLOWER;
                }
            } else {
                return IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT;
            }
        }
        return IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public boolean shouldHideCollectFeedButton(Aweme aweme) {
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        if (!canShow(aweme) || aweme == null || (liteInfoV2 = aweme.getLiteInfoV2()) == null || (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) == null || awemeLiteInteractionStruct.entranceType != 2 || ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        return true;
    }

    public boolean shouldShowGoldLikeBottomButton(Aweme aweme) {
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        if (!canShow(aweme) || aweme == null || (liteInfoV2 = aweme.getLiteInfoV2()) == null || (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) == null || awemeLiteInteractionStruct.entranceType != 3 || ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public boolean shouldShowGoldLikeFeedButton(Aweme aweme) {
        AwemeLiteStruct liteInfoV2;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct2;
        if (!canShow(aweme) || aweme == null || ((((liteInfoV2 = aweme.getLiteInfoV2()) == null || (awemeLiteInteractionStruct2 = liteInfoV2.awemeLiteInteractionInfo) == null || awemeLiteInteractionStruct2.entranceType != 1) && ((liteInfoV22 = aweme.getLiteInfoV2()) == null || (awemeLiteInteractionStruct = liteInfoV22.awemeLiteInteractionInfo) == null || awemeLiteInteractionStruct.entranceType != 2)) || ComplianceServiceProvider.businessService().isGuestMode())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public boolean shouldShowGoldLikeInPanel(Aweme aweme) {
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct2;
        if (canShow(aweme) && aweme != null) {
            AwemeLiteStruct liteInfoV2 = aweme.getLiteInfoV2();
            if (liteInfoV2 != null && (awemeLiteInteractionStruct2 = liteInfoV2.awemeLiteInteractionInfo) != null && awemeLiteInteractionStruct2.entranceType == 3) {
                return true;
            }
            AwemeLiteStruct liteInfoV22 = aweme.getLiteInfoV2();
            if (liteInfoV22 != null && (awemeLiteInteractionStruct = liteInfoV22.awemeLiteInteractionInfo) != null && awemeLiteInteractionStruct.entranceType == 4) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
    private final boolean canShow(Aweme aweme) {
        boolean z;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ComplianceServiceProvider.businessService().isGuestMode();
        }
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
        if (iLJIIIZ != 0 && iLJIIIZ != 1) {
            z = false;
        } else {
            z = true;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && liteInfoV2.awemeLiteInteractionInfo != null && ((liteInfoV22 = aweme.getLiteInfoV2()) == null || (awemeLiteInteractionStruct = liteInfoV22.awemeLiteInteractionInfo) == null || awemeLiteInteractionStruct.entranceType != 0)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not show: ");
                sb.append(aweme.getAid());
                sb.append(" isDylitefalse aweme == null:");
                sb.append(false);
                sb.append(" adCategory:");
                sb.append(iLJIIIZ);
                sb.append(" notAd:");
                sb.append(z);
                C779860Ubl.LIZJ("gold_like_service", StringBuilderCache.release(sb));
            }
            callResult.value = Boolean.FALSE;
        }
        callScope.getCallResult();
        return true;
    }

    public AbsFragment provideGoldLikeInteractionFragment(Aweme aweme, VideoCommentPageParam videoCommentPageParam) {
        long j;
        String noticeAccountType;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        GoldLikeInteractionFragment goldLikeInteractionFragment = new GoldLikeInteractionFragment();
        Bundle bundle = new Bundle();
        goldLikeInteractionFragment.c = aweme;
        goldLikeInteractionFragment.d = videoCommentPageParam;
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            j = awemeLiteInteractionStruct.diggNum;
        } else {
            j = 0;
        }
        goldLikeInteractionFragment.l = j;
        if (videoCommentPageParam != null) {
            noticeAccountType = videoCommentPageParam.getNoticeAccountType();
        } else {
            noticeAccountType = null;
        }
        bundle.putString("account_type", noticeAccountType);
        return goldLikeInteractionFragment;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public void showGoldLikeUnderTake(FragmentActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGoldLikeUnderTake: aid: ");
        sb.append(aweme.getAid());
        sb.append(" lastUnderTaskId:");
        sb.append(this.lastUnderTaskId);
        C779860Ubl.LIZJ("gold_like_service", StringBuilderCache.release(sb));
        if (shouldShowGoldLikeFeedButton(aweme) || shouldShowGoldLikeBottomButton(aweme)) {
            String str = this.lastUnderTaskId;
            if (str == null || Intrinsics.areEqual(str, aweme.getAid())) {
                QLiveData<String> qLiveData = this.underTakeLiveData;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                qLiveData.postValue(aid);
                this.lastUnderTaskId = aweme.getAid();
            }
        }
    }

    public void showToastForLottie(Context context, Aweme aweme) {
        Long lValueOf;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
        c1139170fdo.LIZLLL = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("感谢对视频的喜欢和支持，已消耗");
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            lValueOf = Long.valueOf(awemeLiteInteractionStruct.onceDiggAmount);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("金币");
        c1139170fdo.LIZIZ = StringBuilderCache.release(sb);
        c1139170fdo.LIZJ(context);
    }

    public void tryShowGoldLikeFirstGuidePopover(FragmentActivity activity, Aweme aweme) throws Resources.NotFoundException {
        String aid;
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy<Keva> lazy = GoldLikeGuidePopover.b;
        if (GoldLikeGuidePopover.c == null) {
            Keva value = GoldLikeGuidePopover.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            GoldLikeGuidePopover.c = Boolean.valueOf(value.getBoolean("should_show_first_guide_popover", true));
        }
        if (Intrinsics.areEqual(GoldLikeGuidePopover.c, Boolean.TRUE)) {
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            if (GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(aweme) == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
                string = activity.getResources().getString(R.string.__res_0x7f11368c);
                Intrinsics.checkNotNull(string);
            } else {
                string = activity.getResources().getString(R.string.__res_0x7f11368d);
                Intrinsics.checkNotNull(string);
            }
            GoldLikeGuidePopover.Companion.LIZ(activity, aid, string, PageSessionHandleDelay.DEFAULT);
            Boolean bool = Boolean.FALSE;
            if (bool != null) {
                GoldLikeGuidePopover.c = bool;
                Keva value2 = GoldLikeGuidePopover.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                value2.storeBoolean("should_show_first_guide_popover", false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public void goldCoinsLikeClickEvent(String str, Aweme aweme, String str2) {
        C1AWC.LIZIZ(str, aweme, str2);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public void goldCoinsLikeShowEvent(String str, Aweme aweme, String str2) {
        C1AWC.LJ(str, aweme, str2);
    }

    public void tryShowGoldLikePopover(FragmentActivity activity, String aid, String popoverText, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(popoverText, "popoverText");
        Lazy<Keva> lazy = GoldLikeGuidePopover.b;
        GoldLikeGuidePopover.Companion.LIZ(activity, aid, popoverText, j);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public void showCommentGoldLikePanel(Activity activity, Aweme aweme, VideoCommentPageParam pageParam, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        pageParam.setLocatePageType(11);
        pageParam.getExtra().put("force_refresh_gold_like_tab", Boolean.TRUE);
        pageParam.setEnterFrom(enterFrom);
        FeedCommentDialogParam.LJI(aweme, pageParam);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJJJ(activity, aweme, pageParam);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public void sendGoldLike(final Aweme aweme, final String str, final int i, final Function1<? super Single<C1139710feg<C1AWK>>, Unit> function1, Function0<Unit> function0) {
        String str2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null && awemeLiteInteractionStruct.userDigged) {
            if (function1 != null) {
                GoldLikeRequest goldLikeRequest = C1AWS.LIZ;
                function1.invoke(C1AWS.LIZJ(i, aweme, str, false));
                return;
            }
            return;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        tryShowGoldLikeSendDialog(null, aweme, str2, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.incentive_social.goldlike.GoldLikeInteractionService.sendGoldLike.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Function1<Single<C1139710feg<C1AWK>>, Unit> function12 = function1;
                if (function12 != null) {
                    GoldLikeRequest goldLikeRequest2 = C1AWS.LIZ;
                    function12.invoke(C1AWS.LIZJ(i, aweme, str, zBooleanValue));
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS877S0100000_46(function0, (Function0<Unit>) 1012));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.14Q1] */
    public void tryShowGoldLikeSendDialog(Context context, final Aweme aweme, final String showLocation, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0) {
        String aid;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        final boolean zBooleanValue;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct2;
        Context currentActivity = context;
        Intrinsics.checkNotNullParameter(showLocation, "showLocation");
        int i = 10;
        final boolean zBooleanValue2 = false;
        if (getCoinsLikeGiftType(aweme) == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
            C300660Bjh c300660Bjh = GoldLikeSendDialog.Companion;
            final ?? r6 = new C1AWO() { // from class: X.14Q1
                @Override // X.C1AWO
                public final void onCancel() {
                }

                @Override // X.C1AWO
                public final void onShow() {
                }

                @Override // X.C1AWO
                public final void onDismiss() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // X.C1AWO
                public final void onConfirm() {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                }
            };
            c300660Bjh.getClass();
            if (currentActivity == null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
                r6.onConfirm();
                return;
            }
            if (GoldLikeSendDialog.hasShowSendDialog == null) {
                GoldLikeSendDialog.hasShowSendDialog = Boolean.valueOf(C300660Bjh.LIZ().getBoolean("has_show_dialog", false));
            }
            Boolean bool = GoldLikeSendDialog.hasShowSendDialog;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            final GoldLikeSendDialog goldLikeSendDialog = new GoldLikeSendDialog(currentActivity);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowGoldLikeSendDialog, shouldShow=");
            sb.append(C300660Bjh.LIZIZ());
            C779860Ubl.LIZJ("gold_like_send_dialog", StringBuilderCache.release(sb));
            if (aweme != null && (liteInfoV22 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct2 = liteInfoV22.awemeLiteInteractionInfo) != null) {
                i = (int) awemeLiteInteractionStruct2.onceDiggAmount;
            }
            goldLikeSendDialog.setGoldLikeAmount(i);
            goldLikeSendDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1AWM
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    String authorUid;
                    C779860Ubl.LIZJ("gold_like_send_dialog", "send dialog onShow");
                    Aweme aweme2 = aweme;
                    if (aweme2 != null) {
                        authorUid = aweme2.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    C1AWC.LIZLLL(authorUid, !zBooleanValue ? 1 : 0, aweme, showLocation);
                    C1AWO c1awo = r6;
                    if (c1awo != null) {
                        c1awo.onShow();
                    }
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(goldLikeSendDialog, new DialogInterface.OnDismissListener() { // from class: X.1AWL
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("send dialog onDismiss, isConfirmed=");
                    sb2.append(goldLikeSendDialog.isConfirmed());
                    C779860Ubl.LIZJ("gold_like_send_dialog", StringBuilderCache.release(sb2));
                    C1AWO c1awo = r6;
                    if (c1awo != null) {
                        c1awo.onDismiss();
                    }
                    String authorUid = null;
                    if (goldLikeSendDialog.isConfirmed()) {
                        Aweme aweme2 = aweme;
                        if (aweme2 != null) {
                            authorUid = aweme2.getAuthorUid();
                        }
                        Aweme aweme3 = aweme;
                        int i2 = !zBooleanValue ? 1 : 0;
                        GoldLikeSendDialog.Companion.getClass();
                        C1AWC.LIZJ(i2, authorUid, "confirm", aweme3, !Intrinsics.areEqual(C300660Bjh.LIZIZ(), Boolean.TRUE) ? 1 : 0, showLocation);
                        C1AWO c1awo2 = r6;
                        if (c1awo2 != null) {
                            c1awo2.onConfirm();
                            return;
                        }
                        return;
                    }
                    Aweme aweme4 = aweme;
                    if (aweme4 != null) {
                        authorUid = aweme4.getAuthorUid();
                    }
                    Aweme aweme5 = aweme;
                    int i3 = !zBooleanValue ? 1 : 0;
                    GoldLikeSendDialog.Companion.getClass();
                    C1AWC.LIZJ(i3, authorUid, "cancel", aweme5, !Intrinsics.areEqual(C300660Bjh.LIZIZ(), Boolean.TRUE) ? 1 : 0, showLocation);
                    C1AWO c1awo3 = r6;
                    if (c1awo3 == null) {
                        return;
                    }
                    c1awo3.onCancel();
                }
            });
            if (Intrinsics.areEqual(C300660Bjh.LIZIZ(), Boolean.TRUE)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(goldLikeSendDialog);
                return;
            } else {
                r6.onConfirm();
                return;
            }
        }
        GoldLikeSendBottomDialog.Companion.getClass();
        if (!Intrinsics.areEqual(C846270X1q.LIZIZ(), Boolean.TRUE)) {
            if (function1 == null) {
                return;
            }
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (currentActivity == null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            if (function1 == null) {
                return;
            }
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (GoldLikeSendBottomDialog.hasShowSendDialog == null) {
            GoldLikeSendBottomDialog.hasShowSendDialog = Boolean.valueOf(C846270X1q.LIZ().getBoolean("has_show_dialog", false));
        }
        Boolean bool2 = GoldLikeSendBottomDialog.hasShowSendDialog;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        final GoldLikeSendBottomDialog goldLikeSendBottomDialog = new GoldLikeSendBottomDialog(aid, currentActivity, function1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryShowGoldLikeSendBottomDialog, shouldShow=");
        sb2.append(C846270X1q.LIZIZ());
        C779860Ubl.LIZJ("gold_like_send_bottom_dialog", StringBuilderCache.release(sb2));
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            i = (int) awemeLiteInteractionStruct.onceDiggAmount;
        }
        goldLikeSendBottomDialog.setGoldLikeAmount(i);
        goldLikeSendBottomDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1AWN
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                String authorUid;
                C779860Ubl.LIZJ("gold_like_send_bottom_dialog", "send dialog onShow");
                Aweme aweme2 = aweme;
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                } else {
                    authorUid = null;
                }
                C1AWC.LIZLLL(authorUid, !zBooleanValue2 ? 1 : 0, aweme, showLocation);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(goldLikeSendBottomDialog, new DialogInterface.OnDismissListener() { // from class: X.0X1w
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("send dialog onDismiss, isConfirmed=");
                sb3.append(goldLikeSendBottomDialog.isConfirmed());
                C779860Ubl.LIZJ("gold_like_send_bottom_dialog", StringBuilderCache.release(sb3));
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                String authorUid = null;
                if (goldLikeSendBottomDialog.isConfirmed()) {
                    Aweme aweme2 = aweme;
                    if (aweme2 != null) {
                        authorUid = aweme2.getAuthorUid();
                    }
                    Aweme aweme3 = aweme;
                    int i2 = !zBooleanValue2 ? 1 : 0;
                    GoldLikeSendBottomDialog.Companion.getClass();
                    C1AWC.LIZJ(i2, authorUid, "confirm", aweme3, !Intrinsics.areEqual(C846270X1q.LIZIZ(), Boolean.TRUE) ? 1 : 0, showLocation);
                    return;
                }
                Aweme aweme4 = aweme;
                if (aweme4 != null) {
                    authorUid = aweme4.getAuthorUid();
                }
                Aweme aweme5 = aweme;
                int i3 = !zBooleanValue2 ? 1 : 0;
                GoldLikeSendBottomDialog.Companion.getClass();
                C1AWC.LIZJ(i3, authorUid, "cancel", aweme5, !Intrinsics.areEqual(C846270X1q.LIZIZ(), Boolean.TRUE) ? 1 : 0, showLocation);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(goldLikeSendBottomDialog);
    }
}
