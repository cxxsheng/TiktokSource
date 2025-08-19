package com.ss.android.ugc.aweme.share.popview;

import X.C0LNW;
import X.C112J;
import X.C15IU;
import X.C16EX;
import X.C856600XcF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.SchoolLifePostResultStruct;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.legacy.IAvatarDecoHintManager;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PublishSuccessPopViewUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(411));

    @JvmStatic
    public static final C16EX LIZLLL() {
        PublishSuccessPopViewTrigger publishSuccessPopViewTrigger = PublishSuccessPopViewTrigger.LIZ;
        publishSuccessPopViewTrigger.getClass();
        return (C16EX) PopViewManager.LIZLLL(C0LNW.LIZ(publishSuccessPopViewTrigger));
    }

    @JvmStatic
    public static final IMainService LJFF() {
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iMainServiceCreateIMainServicebyMonsterPlugin, "getService(...)");
        return iMainServiceCreateIMainServicebyMonsterPlugin;
    }

    @JvmStatic
    public static final Aweme LIZJ(C16EX c16ex) {
        Object obj;
        if (c16ex != null) {
            obj = c16ex.LIZJ;
        } else {
            obj = null;
        }
        if (!(obj instanceof Aweme)) {
            return null;
        }
        return (Aweme) obj;
    }

    @JvmStatic
    public static final AbsActivity LIZIZ(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ instanceof AbsActivity) {
            return (AbsActivity) fragmentActivityLIZJ;
        }
        return null;
    }

    @JvmStatic
    public static final String LJ(C16EX c16ex) {
        CreateAwemeResponse createAwemeResponse;
        SchoolLifePostResultStruct schoolLifePostResultStruct;
        CreateBaseAwemeResponse createBaseAwemeResponse = c16ex.LJI;
        if (!(createBaseAwemeResponse instanceof CreateAwemeResponse) || (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) == null || (schoolLifePostResultStruct = createAwemeResponse.schoolLifeInfo) == null) {
            return null;
        }
        return schoolLifePostResultStruct.getToastText();
    }

    @JvmStatic
    public static final boolean LJII(Aweme aweme) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LIZ(aweme) && !privacyPermissionService.LJIIJJI(aweme)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(AbsActivity activity, String showFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(showFrom, "showFrom");
        return ((IAVCameraService) LIZ.getValue()).canAddCameraWidgetPop(activity, "homepage_familiar", showFrom, "publish");
    }

    @JvmStatic
    public static final void LJIIIIZZ(C856600XcF c856600XcF, int i) {
        Intrinsics.checkNotNullParameter(c856600XcF, "<this>");
        if (i != 1) {
            if (i == 2) {
                c856600XcF.LIZJ();
                return;
            }
            return;
        }
        c856600XcF.LIZIZ();
    }

    @JvmStatic
    public static final void LJI(IAvatarDecoHintManager avatarDecoHintManager, C16EX event, Aweme aweme) {
        boolean zIsAddAvatarDecoration;
        Intrinsics.checkNotNullParameter(avatarDecoHintManager, "avatarDecoHintManager");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        CreateBaseAwemeResponse createBaseAwemeResponse = event.LJI;
        if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
            CreateAwemeResponse createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse;
            if (createAwemeResponse != null) {
                zIsAddAvatarDecoration = createAwemeResponse.isAddAvatarDecoration();
            } else {
                zIsAddAvatarDecoration = false;
            }
            avatarDecoHintManager.setAvatarAchieved(zIsAddAvatarDecoration);
            avatarDecoHintManager.updateAwemeId(aweme.getAid());
        }
    }

    @JvmStatic
    public static final boolean LJIIJ(C112J context, boolean z, boolean z2) {
        Aweme awemeLIZJ;
        CreateAwemeResponse createAwemeResponse;
        Intrinsics.checkNotNullParameter(context, "context");
        C16EX c16exLIZLLL = LIZLLL();
        if (c16exLIZLLL == null || (awemeLIZJ = LIZJ(c16exLIZLLL)) == null) {
            return false;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (!(fragmentActivityLIZJ instanceof FragmentActivity) || fragmentActivityLIZJ == null) {
            return false;
        }
        if ((LJII(awemeLIZJ) && !z2) || LJ(c16exLIZLLL) != null) {
            return false;
        }
        int intValue = ABManager.getInstance().getIntValue(false, "push_open_guidance", 31744, 2);
        if (((intValue == 3 || intValue == 2) && C15IU.LJIIJJI(1)) || !(c16exLIZLLL.LJI instanceof CreateAwemeResponse) || LJFF().tryShowShareGuideWindow(c16exLIZLLL, fragmentActivityLIZJ)) {
            return false;
        }
        if (!LJFF().isGrootPage(c16exLIZLLL)) {
            IAvatarDecoHintManager iAvatarDecoHintManagerProvideAvatarDecoHintManager = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).legacyService().legacyMainService().provideAvatarDecoHintManager();
            iAvatarDecoHintManagerProvideAvatarDecoHintManager.reset();
            CreateBaseAwemeResponse createBaseAwemeResponse = c16exLIZLLL.LJI;
            if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null && !createAwemeResponse.checkArgs()) {
                return false;
            }
            LJI(iAvatarDecoHintManagerProvideAvatarDecoHintManager, c16exLIZLLL, awemeLIZJ);
            if (LJ(c16exLIZLLL) != null || RelationService.INSTANCE.rpService().LJIIZILJ(awemeLIZJ) || SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().LIZ(c16exLIZLLL.LJIILLIIL)) {
                return false;
            }
        }
        CreateBaseAwemeResponse createBaseAwemeResponse2 = c16exLIZLLL.LJI;
        Intrinsics.checkNotNullExpressionValue(createBaseAwemeResponse2, "getResponse(...)");
        LJFF().shareToInsIfNeed(createBaseAwemeResponse2, fragmentActivityLIZJ);
        return z;
    }

    @JvmStatic
    public static final boolean LJIIIZ(AbsActivity absActivity, C16EX event, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(absActivity, "absActivity");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return LJFF().shouldShowIMShareDialog(absActivity, event, aweme, z);
    }
}
