package kotlin.jvm.internal;

import X.C0R30;
import X.C693630R2o;
import X.C693740R2z;
import androidx.core.view.MotionEventCompat;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.services.social.composer.slabs.QuickPublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectState;
import com.ss.android.ugc.gamora.editor.music.EditMusicState;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class ALambdaS52S0010000_53 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0010000_53(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        QuickPublishConfig quickPublishConfig = (QuickPublishConfig) obj;
        Intrinsics.checkNotNullParameter(quickPublishConfig, "$this$quickPublishConfig");
        if (aLambdaS52S0010000_53.z0) {
            quickPublishConfig.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        UiConfig uiConfig = (UiConfig) obj;
        Intrinsics.checkNotNullParameter(uiConfig, "$this$uiConfig");
        uiConfig.quickPublishConfig(new ALambdaS52S0010000_53(aLambdaS52S0010000_53.z0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditEffectState setStateImmediate = (EditEffectState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.ui, setStateImmediate.setVideoLength, setStateImmediate.regenerateReverseVideo, Boolean.valueOf(aLambdaS52S0010000_53.z0), setStateImmediate.refreshCorerView, setStateImmediate.effectPointModelStack, setStateImmediate.afterVideoPlay);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditMusicState setStateImmediate = (EditMusicState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enableCutMusic, setStateImmediate.cutMusic, setStateImmediate.mvMusicDetail, setStateImmediate.transitionListener, setStateImmediate.selectMusic, setStateImmediate.cleanSelectedMusic, setStateImmediate.clickChangeVolume, setStateImmediate.hideLyricIcon, setStateImmediate.needMob, setStateImmediate.startSelectMusic, new C693630R2o<>(Boolean.valueOf(aLambdaS52S0010000_53.z0)), setStateImmediate.clearSelectedMusicForce, setStateImmediate.applyWholeMusic, setStateImmediate.selectMusicWithChallenge, setStateImmediate.showEditMusicTip, setStateImmediate.isAdvancedEditDraft, setStateImmediate.musicEditMobParams, setStateImmediate.preloadMusicEvent, setStateImmediate.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditMusicState setState = (EditMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediBooleanEvent(aLambdaS52S0010000_53.z0), setState.cutMusic, setState.mvMusicDetail, setState.transitionListener, setState.selectMusic, setState.cleanSelectedMusic, setState.clickChangeVolume, setState.hideLyricIcon, setState.needMob, setState.startSelectMusic, setState.enableChangeVoice, setState.clearSelectedMusicForce, setState.applyWholeMusic, setState.selectMusicWithChallenge, setState.showEditMusicTip, setState.isAdvancedEditDraft, setState.musicEditMobParams, setState.preloadMusicEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditMusicState setState = (EditMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enableCutMusic, setState.cutMusic, setState.mvMusicDetail, setState.transitionListener, setState.selectMusic, setState.cleanSelectedMusic, setState.clickChangeVolume, setState.hideLyricIcon, setState.needMob, setState.startSelectMusic, setState.enableChangeVoice, setState.clearSelectedMusicForce, setState.applyWholeMusic, setState.selectMusicWithChallenge, setState.showEditMusicTip, new C693630R2o<>(Boolean.valueOf(aLambdaS52S0010000_53.z0)), setState.musicEditMobParams, setState.preloadMusicEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditMusicState setState = (EditMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enableCutMusic, setState.cutMusic, setState.mvMusicDetail, setState.transitionListener, setState.selectMusic, setState.cleanSelectedMusic, setState.clickChangeVolume, setState.hideLyricIcon, setState.needMob, setState.startSelectMusic, setState.enableChangeVoice, setState.clearSelectedMusicForce, new JediBooleanEvent(aLambdaS52S0010000_53.z0), setState.selectMusicWithChallenge, setState.showEditMusicTip, setState.isAdvancedEditDraft, setState.musicEditMobParams, setState.preloadMusicEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditMusicState setState = (EditMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enableCutMusic, setState.cutMusic, setState.mvMusicDetail, setState.transitionListener, setState.selectMusic, setState.cleanSelectedMusic, setState.clickChangeVolume, setState.hideLyricIcon, aLambdaS52S0010000_53.z0, setState.startSelectMusic, setState.enableChangeVoice, setState.clearSelectedMusicForce, setState.applyWholeMusic, setState.selectMusicWithChallenge, setState.showEditMusicTip, setState.isAdvancedEditDraft, setState.musicEditMobParams, setState.preloadMusicEvent, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, aLambdaS52S0010000_53.z0, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, aLambdaS52S0010000_53.z0, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, Boolean.valueOf(aLambdaS52S0010000_53.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, aLambdaS52S0010000_53.z0, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, aLambdaS52S0010000_53.z0, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, Boolean.valueOf(aLambdaS52S0010000_53.z0), setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS52S0010000_53 aLambdaS52S0010000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS52S0010000_53.z0) {
            return setState.copy(new C0R30(), setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
        }
        return setState.copy(new C693740R2z(), setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }
}
