package kotlin.jvm.internal;

import X.C0UMR;
import X.C0W5I;
import X.C15NB;
import X.C1716190ueU;
import X.C1716210ueW;
import X.C1717130ug0;
import X.C1720120ukp;
import X.C1720970umC;
import X.C1726060uuP;
import X.C1729940v0f;
import X.C1730280v1D;
import X.C1730390v1O;
import X.C1735120v91;
import X.C1737120vCF;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754140vdh;
import X.C555440Ljf;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateV2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverState;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.InputMenuDataPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.SingleChatUserInfoPreloader;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.EntryLightInteractionListConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.model.EnterpriseEnterUserActionResponse2;
import com.ss.android.ugc.aweme.im.sdk.model.ActiveLevel;
import com.ss.android.ugc.aweme.im.sdk.model.ActiveLevelResponse;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.util.ChatRoomStreakDataCache;
import com.ss.android.ugc.aweme.im.utils.ExpResult;
import com.ss.android.ugc.aweme.im.utils.SenderExpResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public class ALambdaS85S1000000_34 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S1000000_34(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        InputMenuDataPreloader.LIZJ.put(aLambdaS85S1000000_34.s0, (ServiceComponentConf) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        AutoGreetingEmojiBarLogic.curLoadSecUid.postValue(aLambdaS85S1000000_34.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        C1720970umC setState = (C1720970umC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1720970umC(aLambdaS85S1000000_34.s0, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        C1720970umC setState = (C1720970umC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1720970umC(aLambdaS85S1000000_34.s0, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecommendQuestionCache.LIZIZ.put(aLambdaS85S1000000_34.s0, Boolean.FALSE);
        RecommendQuestionCache.LIZ.put(aLambdaS85S1000000_34.s0, it);
        RecommendQuestionCache.LIZJ(aLambdaS85S1000000_34.s0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        EntryLightInteractionListConf entryLightInteractionListConf;
        boolean z;
        IBusinessData iBusinessData = (IBusinessData) obj;
        C1735120v91 c1735120v91 = C1735120v91.LIZ;
        if (iBusinessData instanceof EntryLightInteractionListConf) {
            entryLightInteractionListConf = (EntryLightInteractionListConf) iBusinessData;
        } else {
            entryLightInteractionListConf = null;
        }
        if (c1735120v91.LIZ(entryLightInteractionListConf, aLambdaS85S1000000_34.s0) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        C15NB it = (C15NB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ChatRoomStreakDataCache.LIZ.put(aLambdaS85S1000000_34.s0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = aLambdaS85S1000000_34.s0;
        Intrinsics.checkNotNullParameter(uid, "uid");
        it.putOtherParams("key_im_digg_info", new C1737120vCF(IIMAwemeIdProvider.DiggScene.SHARE_FEED, "", "", uid));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, aLambdaS85S1000000_34.s0, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, aLambdaS85S1000000_34.s0, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, aLambdaS85S1000000_34.s0, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, false, null, false, false, false, false, 111);
        String str = aLambdaS85S1000000_34.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showActionBar_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c1720120ukpLIZ.i = strRelease;
        return c1720120ukpLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        CoverState setState = (CoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.reportCallback, setState.preloadData, setState.urlModel, setState.callerId, setState.hotSpotTag, setState.playIconVisibility, setState.pictureIconVisibility, setState.pictureIconDrawable, setState.placeHolderDrawable, aLambdaS85S1000000_34.s0, setState.typeForMob, setState.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        List<OfflineInfo> offlineInfoList;
        OfflineInfo offlineInfo;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && (offlineInfoList = iMUser.getOfflineInfoList()) != null && !offlineInfoList.isEmpty() && (offlineInfo = offlineInfoList.get(0)) != null) {
            if (Intrinsics.areEqual(aLambdaS85S1000000_34.s0, offlineInfo.getAction())) {
                C1726060uuP.LIZJ(aLambdaS85S1000000_34.s0, "enterprise_user_notice", "smart_router");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null) {
            SingleChatUserInfoPreloader.LIZIZ.getClass();
            SingleChatUserInfoPreloader.LJIIJ("net_user_null", false);
        } else {
            SingleChatUserInfoPreloader.LIZLLL.put(aLambdaS85S1000000_34.s0, iMUser);
            Function1<IMUser, Unit> function1Remove = SingleChatUserInfoPreloader.LJ.remove(aLambdaS85S1000000_34.s0);
            if (function1Remove != null) {
                function1Remove.invoke(iMUser);
            }
            SingleChatUserInfoPreloader singleChatUserInfoPreloader = SingleChatUserInfoPreloader.LIZIZ;
            singleChatUserInfoPreloader.getClass();
            SingleChatUserInfoPreloader.LJIIJ("", true);
            singleChatUserInfoPreloader.LJII(aLambdaS85S1000000_34.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        C0W5I c0w5i = (C0W5I) obj;
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cachePushSetting: ");
        sb.append(c0w5i);
        sb.append(", from: ");
        sb.append(aLambdaS85S1000000_34.s0);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        Intrinsics.checkNotNull(c0w5i);
        iMKevaConfigLIZ.setIMPushSetting(c0w5i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        C1717130ug0 it = (C1717130ug0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (it.LJ() == 0 && StringsKt__StringsJVMKt.equals$default(it.LIZIZ(), aLambdaS85S1000000_34.s0, false, 2, null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        int iIntValue;
        ActiveLevel activeLevel;
        Integer level;
        IMLog.i("cache data");
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Map<String, ActiveLevel> mapLJJLIIIJLJLI = ((ActiveLevelResponse) obj).LJJLIIIJLJLI();
        if (mapLJJLIIIJLJLI != null && (activeLevel = mapLJJLIIIJLJLI.get(aLambdaS85S1000000_34.s0)) != null && (level = activeLevel.getLevel()) != null) {
            iIntValue = level.intValue();
        } else {
            iIntValue = 0;
        }
        c1754050vdYLJ.LIZ.storeInt("key_user_active_level", iIntValue);
        C1754050vdY.LJ().LIZ.storeLong("key_active_level_query_time", System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre loadData error ");
        sb.append((Throwable) obj);
        IMLog.e("AutoGreetingEmojiBarLogic", StringBuilderCache.release(sb));
        C1716210ueW c1716210ueW = AutoGreetingEmojiBarLogic.Companion;
        AutoGreetingEmojiBarLogic.loadData = new C1716190ueU(aLambdaS85S1000000_34.s0, null);
        AutoGreetingEmojiBarLogic.curLoadSecUid.postValue("AutoGreetingEmojiBarLogic_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        EnterpriseEnterUserActionResponse2 enterpriseEnterUserActionResponse2 = (EnterpriseEnterUserActionResponse2) obj;
        Integer numLJJLIIIJLJLI = enterpriseEnterUserActionResponse2.LJJLIIIJLJLI();
        int value = UserActionType.ENTER_CONVERSATION.getValue();
        if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == value && C1748690vUu.LIZIZ(enterpriseEnterUserActionResponse2.getActions())) {
            List<C1730390v1O> actions = enterpriseEnterUserActionResponse2.getActions();
            Intrinsics.checkNotNull(actions);
            EventBusWrapper.post(new C1729940v0f(new C1730280v1D(actions.get(0).LIZ(), aLambdaS85S1000000_34.s0), true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        Map<String, ExpResult> expMap = ((SenderExpResponse) obj).getExpMap();
        if (expMap != null) {
            for (Map.Entry<String, ExpResult> entry : expMap.entrySet()) {
                C1754140vdh.LJ(entry);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReverseSenderExpHelper pullExpValueInternal value = ");
                sb.append(entry.getValue());
                sb.append(", key = ");
                sb.append(entry.getKey());
                IMLog.i(StringBuilderCache.release(sb));
            }
        }
        if (Intrinsics.areEqual(aLambdaS85S1000000_34.s0, "from_chatRoom")) {
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getMiscService().forceRefreshActionBar();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S1000000_34 aLambdaS85S1000000_34, Object obj) {
        Integer numValueOf;
        GreetEmojiList it = (GreetEmojiList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre loadData ");
        sb.append(it);
        sb.append(" from net");
        IMLog.i("AutoGreetingEmojiBarLogic", StringBuilderCache.release(sb));
        C1716210ueW c1716210ueW = AutoGreetingEmojiBarLogic.Companion;
        String str = aLambdaS85S1000000_34.s0;
        c1716210ueW.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pre loadData ");
        List<Emoji> emojiList = it.getEmojiList();
        if (emojiList != null) {
            numValueOf = Integer.valueOf(emojiList.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(" from ");
        sb2.append("net");
        IMLog.i("AutoGreetingEmojiBarLogic", StringBuilderCache.release(sb2));
        List<Emoji> emojiList2 = it.getEmojiList();
        if (emojiList2 != null) {
            int i = 0;
            for (Object obj2 : emojiList2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Emoji emoji = (Emoji) obj2;
                if (i < C0UMR.LIZ) {
                    UrlModel animateUrl = emoji.getAnimateUrl();
                    if (!CollectionUtils.isEmpty(animateUrl.getUrlList()) || !TextUtils.isEmpty(animateUrl.getUri())) {
                        C555440Ljf c555440Ljf = new C555440Ljf(null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cause_ViewUtil.preloadFresco");
                        sb3.append("AutoGreetingEmojiBarLogic");
                        c555440Ljf.LIZ(StringBuilderCache.release(sb3));
                        c555440Ljf.LIZ.setUrlModel(animateUrl);
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJFF = 0;
                        frescoLoadParams.LJI = 0;
                        frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                        frescoLoadParams2.LJJIII = true;
                        frescoLoadParams2.setAutoPlayAnimations(true);
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    }
                }
                i = i2;
            }
        }
        AutoGreetingEmojiBarLogic.curLoadSecUid.postValue(str);
        AutoGreetingEmojiBarLogic.loadData = new C1716190ueU(str, it);
        return Unit.INSTANCE;
    }
}
