package kotlin.jvm.internal;

import X.C18ED;
import X.C1AI5;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.jedi.arch.JediIntEvent;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS57S0001000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0001000_46(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        C1AI5 setState = (C1AI5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1AI5.LIZ(setState, null, null, false, aLambdaS57S0001000_46.i0, 0, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        CutVideoPreviewState setState = (CutVideoPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.restartProgress, setState.surfaceEnable, setState.resetSurfaceSizeEvent, new JediIntEvent(aLambdaS57S0001000_46.i0), setState.updateVEDisplayEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        ProfileNaviOnboardingState setState = (ProfileNaviOnboardingState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.starterAvatarList, setState.getStarterAvatarList().get(aLambdaS57S0001000_46.i0), setState.shouldStartAutoCreation, setState.currGender, aLambdaS57S0001000_46.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(aLambdaS57S0001000_46.i0, 0, 66701, "");
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        Integer numValueOf = Integer.valueOf(aLambdaS57S0001000_46.i0);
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
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, numValueOf, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        int i = aLambdaS57S0001000_46.i0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i2 = setStateImmediate.curSecondTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i2, i, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS57S0001000_46.i0;
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i2 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str = setState.headStickerPath;
        String str2 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str3 = setState.avatarPictureKey;
        String str4 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, setState.hasEdited, setState.hasEditedEmotion, setState.enterFrom, setState.isNightMode, setState.isVirtualRolePage, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, setState.enterEmotionKey, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, setState.editorFrom, setState.customBgmId, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, setState.isClosePageAfterDone, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS57S0001000_46.i0;
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i2 = setState.curSecondTabIndex;
        int i3 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str = setState.headStickerPath;
        String str2 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str3 = setState.avatarPictureKey;
        String str4 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i2, i3, list3, c2187251AcC, str, str2, list4, str3, str4, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, setState.hasEdited, setState.hasEditedEmotion, setState.enterFrom, setState.isNightMode, setState.isVirtualRolePage, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, setState.enterEmotionKey, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, i, setState.customBgmId, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, setState.isClosePageAfterDone, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS57S0001000_46 aLambdaS57S0001000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        int i = aLambdaS57S0001000_46.i0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i2 = setStateImmediate.curSecondTabIndex;
        int i3 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i2, i3, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, i, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }
}
