package kotlin.jvm.internal;

import X.C1IWY;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class ALambdaS101S1000000_53 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1000000_53(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        C1IWY it = (C1IWY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoadFail(aLambdaS101S1000000_53.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        QuickPublishBtnConfig quickPublishConfig = (QuickPublishBtnConfig) obj;
        Intrinsics.checkNotNullParameter(quickPublishConfig, "$this$quickPublishConfig");
        quickPublishConfig.setText(aLambdaS101S1000000_53.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        EditUiConfig uiConfig = (EditUiConfig) obj;
        Intrinsics.checkNotNullParameter(uiConfig, "$this$uiConfig");
        uiConfig.quickPublishConfig(AFLambdaS413S0000000_53.get$arr$(305));
        uiConfig.setEnableMusicSelection(Intrinsics.areEqual(aLambdaS101S1000000_53.s0, "random"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        EditUiConfig uiConfig = (EditUiConfig) obj;
        Intrinsics.checkNotNullParameter(uiConfig, "$this$uiConfig");
        uiConfig.quickPublishConfig(new ALambdaS101S1000000_53(aLambdaS101S1000000_53.s0, 2));
        uiConfig.nextBtnConfig(AFLambdaS413S0000000_53.get$arr$(310));
        uiConfig.shareBtnConfig(AFLambdaS413S0000000_53.get$arr$(311));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, aLambdaS101S1000000_53.s0, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, aLambdaS101S1000000_53.s0, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, aLambdaS101S1000000_53.s0, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, aLambdaS101S1000000_53.s0, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, aLambdaS101S1000000_53.s0, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS101S1000000_53 aLambdaS101S1000000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, setState.imLivePhotoIcon, setState.imLivePhotoText, setState.hideMoreEvent, aLambdaS101S1000000_53.s0, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }
}
