package kotlin.jvm.internal;

import X.C18ED;
import X.C1AGK;
import X.C1AGL;
import X.C1AGN;
import X.C1B6Z;
import X.C2187251AcC;
import X.C784070UiY;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ALambdaS49S0010000_46 extends Lambda implements Function1 {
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
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0010000_46(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.handlePageResume(aLambdaS49S0010000_46.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.handlePageStop(aLambdaS49S0010000_46.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        C1B6Z eachComponent = (C1B6Z) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.setUserVisibleHint(aLambdaS49S0010000_46.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoEditState setState = (CutVideoEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.updatePlayBoundaryEvent, setState.editEnable, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.refreshFrameMapEvent, setState.isEditVideoLength);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoEditState setState = (CutVideoEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.updatePlayBoundaryEvent, setState.editEnable, setState.changeStickPointSlideModeEvent, setState.refreshFrameMapEvent, Boolean.valueOf(aLambdaS49S0010000_46.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoEditState setState = (CutVideoEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.updatePlayBoundaryEvent, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.changeStickPointSlideModeEvent, setState.refreshFrameMapEvent, setState.isEditVideoLength);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoPreviewState setState = (CutVideoPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.restartProgress, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.resetSurfaceSizeEvent, setState.updateBottomMarginEvent, setState.updateVEDisplayEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoStickerPointMusicState setState = (CutVideoStickerPointMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.startMusicEvent, setState.showAnimateEvent, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.musicDialogVisibleEvent, setState.musicViewVisible);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoStickerPointMusicState setState = (CutVideoStickerPointMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.startMusicEvent, setState.showAnimateEvent, setState.dismissAnimateEvent, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.musicViewVisible);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoStickerPointMusicState setState = (CutVideoStickerPointMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.startMusicEvent, setState.showAnimateEvent, setState.dismissAnimateEvent, setState.musicDialogVisibleEvent, Boolean.valueOf(aLambdaS49S0010000_46.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoStickerPointMusicState setState = (CutVideoStickerPointMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.startMusicEvent, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.dismissAnimateEvent, setState.musicDialogVisibleEvent, setState.musicViewVisible);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        C1AGK registryAppendViewHolder = (C1AGK) obj;
        Intrinsics.checkNotNullParameter(registryAppendViewHolder, "$this$registryAppendViewHolder");
        C1AGL.LJ(registryAppendViewHolder, R.id.ek7);
        final boolean z = aLambdaS49S0010000_46.z0;
        registryAppendViewHolder.LIZLLL = new C784070UiY<>(R.id.pwe, 1, new Function2<C1AGN<Aweme>, View, Unit>() { // from class: com.bytedance.ies.ugc.aweme.hangout.feed.vh.provider.DefaultAppendVHProviderKt$defaultAppendVHProvider$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C1AGN<Aweme> c1agn, View view) {
                C1AGN<Aweme> empty = c1agn;
                View view2 = view;
                Intrinsics.checkNotNullParameter(empty, "$this$empty");
                Intrinsics.checkNotNullParameter(view2, "view");
                TextView textView = (TextView) view2;
                Integer numValueOf = Integer.valueOf(R.color.__res_0x7f060dc7);
                boolean z2 = z;
                Integer numValueOf2 = Integer.valueOf(R.color.__res_0x7f060dd4);
                if (z2) {
                    numValueOf = numValueOf2;
                }
                ViewUtilsKt.LJI(numValueOf.intValue(), textView);
                return Unit.INSTANCE;
            }
        });
        registryAppendViewHolder.LIZJ = new C784070UiY<>(R.id.pwf, 3, new ALambdaS73S0010000_2(aLambdaS49S0010000_46.z0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectTime, setState.speedVisible, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.rotateVisible, setState.deleteVisible, setState.rotateEnable, setState.speedEnable, setState.deleteEnable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectTime, setState.speedVisible, setState.speedChecked, setState.rotateVisible, setState.deleteVisible, setState.rotateEnable, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.deleteEnable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectTime, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.speedChecked, setState.rotateVisible, setState.deleteVisible, setState.rotateEnable, setState.speedEnable, setState.deleteEnable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, setState.saveEnable, setState.cancelEnable, setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, new JediBooleanEvent(aLambdaS49S0010000_46.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, setState.saveEnable, setState.cancelEnable, setState.showSegAnimateEvent, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, setState.saveEnable, setState.cancelEnable, setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, setState.saveEnable, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.cancelEnable, setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, setState.saveEnable, setState.cancelEnable, setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, setState.saveEnable, setState.cancelEnable, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, setState.updateSpeedCheckEvent, setState.saveEnable, setState.cancelEnable, setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoListState setState = (CutVideoListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.deleteSegEvent, new JediBooleanEvent(aLambdaS49S0010000_46.z0), setState.saveEnable, setState.cancelEnable, setState.showSegAnimateEvent, setState.dismissSegAnimateEvent, setState.showSingleAnimateEvent, setState.dismissSingleAnimateEvent, setState.singleVideoEditVisible, setState.animateRecyclerViewEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectTime, setState.speedVisible, setState.speedChecked, setState.rotateVisible, setState.deleteVisible, setState.rotateEnable, setState.speedEnable, Boolean.valueOf(aLambdaS49S0010000_46.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectTime, setState.speedVisible, setState.speedChecked, setState.rotateVisible, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.rotateEnable, setState.speedEnable, setState.deleteEnable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectTime, setState.speedVisible, setState.speedChecked, setState.rotateVisible, setState.deleteVisible, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.speedEnable, setState.deleteEnable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        CutVideoBottomBarState setState = (CutVideoBottomBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectTime, setState.speedVisible, setState.speedChecked, Boolean.valueOf(aLambdaS49S0010000_46.z0), setState.deleteVisible, setState.rotateEnable, setState.speedEnable, setState.deleteEnable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, aLambdaS49S0010000_46.z0, setState.switchDefaultActionToast, setState.exclusiveGroups, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, aLambdaS49S0010000_46.z0, setState.changeBackgroundVisible, setState.switchDefaultActionToast, setState.exclusiveGroups, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        boolean z = aLambdaS49S0010000_46.z0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, z, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        boolean z = aLambdaS49S0010000_46.z0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, z, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS49S0010000_46.z0;
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i = setState.curSecondTabIndex;
        int i2 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str = setState.headStickerPath;
        String str2 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str3 = setState.avatarPictureKey;
        String str4 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, z, setState.hasEditedEmotion, setState.enterFrom, setState.isNightMode, setState.isVirtualRolePage, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, setState.enterEmotionKey, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, setState.editorFrom, setState.customBgmId, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, setState.isClosePageAfterDone, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS49S0010000_46.z0;
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i = setState.curSecondTabIndex;
        int i2 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str = setState.headStickerPath;
        String str2 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str3 = setState.avatarPictureKey;
        String str4 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, setState.hasEdited, setState.hasEditedEmotion, setState.enterFrom, setState.isNightMode, setState.isVirtualRolePage, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, setState.enterEmotionKey, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, setState.editorFrom, setState.customBgmId, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, z, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS49S0010000_46.z0;
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i = setState.curSecondTabIndex;
        int i2 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str = setState.headStickerPath;
        String str2 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str3 = setState.avatarPictureKey;
        String str4 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, setState.hasEdited, setState.hasEditedEmotion, setState.enterFrom, z, setState.isVirtualRolePage, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, setState.enterEmotionKey, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, setState.editorFrom, setState.customBgmId, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, setState.isClosePageAfterDone, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS49S0010000_46 aLambdaS49S0010000_46, Object obj) {
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS49S0010000_46.z0;
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i = setState.curSecondTabIndex;
        int i2 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str = setState.headStickerPath;
        String str2 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str3 = setState.avatarPictureKey;
        String str4 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, setState.hasEdited, setState.hasEditedEmotion, setState.enterFrom, setState.isNightMode, z, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, setState.enterEmotionKey, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, setState.editorFrom, setState.customBgmId, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, setState.isClosePageAfterDone, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }
}
