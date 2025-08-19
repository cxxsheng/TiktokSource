package kotlin.jvm.internal;

import X.C1139170fdo;
import X.C18ED;
import X.C1AWW;
import X.C1AWX;
import X.C1B8D;
import X.C21642619gD;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.C2190661Ahh;
import X.C2194261AnV;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190901Ai5;
import android.app.Activity;
import android.util.LruCache;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishState;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.miniluna.idl.media.CollectMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.DeleteCollectedMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.model.LuckyCatRequestException;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ALambdaS96S1000000_46 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1000000_46(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        InterfaceC2190111Ago it = (InterfaceC2190111Ago) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.C81(aLambdaS96S1000000_46.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        InterfaceC2190901Ai5 it = (InterfaceC2190901Ai5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Wi0(aLambdaS96S1000000_46.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        C1B8D refreshConfig = (C1B8D) obj;
        Intrinsics.checkNotNullParameter(refreshConfig, "$this$refreshConfig");
        if (aLambdaS96S1000000_46.s0.length() > 0) {
            FirstFetchMode firstFetchMode = FirstFetchMode.ON_RESUMED;
            refreshConfig.getClass();
            Intrinsics.checkNotNullParameter(firstFetchMode, "<set-?>");
            refreshConfig.LIZIZ = firstFetchMode;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) throws JSONException {
        C2194261AnV c2194261AnV = C2194261AnV.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("music_id", aLambdaS96S1000000_46.s0);
        c2194261AnV.LIZIZ("RiskInfoUpdateService:preloadRiskInfo", jSONObject, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        MusicPlaylistDetailResponse it = (MusicPlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<MDMediaStruct> mediaList = it.getMediaList();
        if (mediaList != null) {
            String str = aLambdaS96S1000000_46.s0;
            Iterator<T> it2 = mediaList.iterator();
            while (it2.hasNext()) {
                ((MDMediaStruct) it2.next()).setSourceQueue(str);
            }
        }
        List<NetMediaResource> mediaResources = it.getMediaResources();
        if (mediaResources != null) {
            String str2 = aLambdaS96S1000000_46.s0;
            Iterator<T> it3 = mediaResources.iterator();
            while (it3.hasNext()) {
                C2190661Ahh.LIZIZ((NetMediaResource) it3.next(), str2);
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        MusicPlaylistDetailResponse it = (MusicPlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<MDMediaStruct> mediaList = it.getMediaList();
        if (mediaList != null) {
            String str = aLambdaS96S1000000_46.s0;
            Iterator<T> it2 = mediaList.iterator();
            while (it2.hasNext()) {
                ((MDMediaStruct) it2.next()).setSourceQueue(str);
            }
        }
        List<NetMediaResource> mediaResources = it.getMediaResources();
        if (mediaResources != null) {
            String str2 = aLambdaS96S1000000_46.s0;
            Iterator<T> it3 = mediaResources.iterator();
            while (it3.hasNext()) {
                C2190661Ahh.LIZIZ((NetMediaResource) it3.next(), str2);
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        List<NetMedia> listLJJLIIIJLJLI;
        String serverValue;
        CollectMediaResponse collectMediaResponse = (CollectMediaResponse) obj;
        if (collectMediaResponse.status_code == 0 && (listLJJLIIIJLJLI = collectMediaResponse.LJJLIIIJLJLI()) != null) {
            String str = aLambdaS96S1000000_46.s0;
            for (NetMedia netMedia : listLJJLIIIJLJLI) {
                String id = netMedia.getId();
                NetMediaType type = netMedia.getType();
                if (type != null) {
                    serverValue = type.getServerValue();
                } else {
                    serverValue = null;
                }
                EventBusWrapper.post(new C21642619gD(id, serverValue, 1, str));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        List<NetMedia> listLJJLIIIJLJLI;
        String serverValue;
        DeleteCollectedMediaResponse deleteCollectedMediaResponse = (DeleteCollectedMediaResponse) obj;
        if (deleteCollectedMediaResponse.status_code == 0 && (listLJJLIIIJLJLI = deleteCollectedMediaResponse.LJJLIIIJLJLI()) != null) {
            String str = aLambdaS96S1000000_46.s0;
            for (NetMedia netMedia : listLJJLIIIJLJLI) {
                String id = netMedia.getId();
                NetMediaType type = netMedia.getType();
                if (type != null) {
                    serverValue = type.getServerValue();
                } else {
                    serverValue = null;
                }
                EventBusWrapper.post(new C21642619gD(id, serverValue, 0, str));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        Activity currentActivity;
        Throwable th = (Throwable) obj;
        if (th instanceof LuckyCatRequestException) {
            LuckyCatRequestException luckyCatRequestException = (LuckyCatRequestException) th;
            int errorNumber = luckyCatRequestException.getErrorNumber();
            if (errorNumber == 100001) {
                LruCache<String, C1AWX> lruCache = C1AWW.LIZ;
                C1AWW.LIZIZ(aLambdaS96S1000000_46.s0);
            } else if (errorNumber == 10006) {
                C1AWW.LIZ();
            }
            String errorTips = luckyCatRequestException.getErrorTips();
            if (errorTips != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                C1139170fdo c1139170fdo = new C1139170fdo();
                c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
                c1139170fdo.LIZLLL = 0;
                c1139170fdo.LIZIZ = errorTips;
                c1139170fdo.LIZJ(currentActivity);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        String errorTips;
        Activity currentActivity;
        Throwable th = (Throwable) obj;
        if (th instanceof LuckyCatRequestException) {
            LuckyCatRequestException luckyCatRequestException = (LuckyCatRequestException) th;
            int errorNumber = luckyCatRequestException.getErrorNumber();
            if (errorNumber == 100001) {
                LruCache<String, C1AWX> lruCache = C1AWW.LIZ;
                C1AWW.LIZIZ(aLambdaS96S1000000_46.s0);
            } else if (errorNumber == 10006) {
                C1AWW.LIZ();
            }
            if (luckyCatRequestException.getErrorNumber() != 100005 && (errorTips = luckyCatRequestException.getErrorTips()) != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                C1139170fdo c1139170fdo = new C1139170fdo();
                c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
                c1139170fdo.LIZLLL = 0;
                c1139170fdo.LIZIZ = errorTips;
                c1139170fdo.LIZJ(currentActivity);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, aLambdaS96S1000000_46.s0, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviMultipleRolesState setStateImmediate = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.enterMultiRoles, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, setStateImmediate.enterFrom, setStateImmediate.enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, aLambdaS96S1000000_46.s0, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.isEditorFinish, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, setState.switchDefaultActionToast, aLambdaS96S1000000_46.s0, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, setState.switchDefaultActionToast, setState.exclusiveGroups, setState.mentions, aLambdaS96S1000000_46.s0, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, setState.switchDefaultActionToast, setState.exclusiveGroups, aLambdaS96S1000000_46.s0, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, aLambdaS96S1000000_46.s0, setState.exclusiveGroups, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviPublishState setStateImmediate = (ProfileNaviPublishState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(aLambdaS96S1000000_46.s0, setStateImmediate.bodyPicBitmap, setStateImmediate.videoPath, setStateImmediate.emotionIconUrl, setStateImmediate.emotionText, setStateImmediate.otherUserId, setStateImmediate.otherUserSecId, setStateImmediate.otherNickname, setStateImmediate.backgroundName, setStateImmediate.actionName, setStateImmediate.musicId, setStateImmediate.enterFrom, setStateImmediate.enterPublishPage, setStateImmediate.effectList, setStateImmediate.activityVideoType, setStateImmediate.landingFriendPageFlag, setStateImmediate.anchorInfo, setStateImmediate.actionPoseApplyKey, setStateImmediate.activityExtraJson, setStateImmediate.hidePublishToDaily, setStateImmediate.missionInfoJson, setStateImmediate.publishButtonTitle, setStateImmediate.dailyHint, setStateImmediate.checkDaily, setStateImmediate.autoSave, setStateImmediate.previewHint, setStateImmediate.enableDailyForce);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviPublishState setState = (ProfileNaviPublishState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.avatarPicLocalPath, setState.bodyPicBitmap, setState.videoPath, setState.emotionIconUrl, setState.emotionText, setState.otherUserId, setState.otherUserSecId, setState.otherNickname, setState.backgroundName, setState.actionName, aLambdaS96S1000000_46.s0, setState.enterFrom, setState.enterPublishPage, setState.effectList, setState.activityVideoType, setState.landingFriendPageFlag, setState.anchorInfo, setState.actionPoseApplyKey, setState.activityExtraJson, setState.hidePublishToDaily, setState.missionInfoJson, setState.publishButtonTitle, setState.dailyHint, setState.checkDaily, setState.autoSave, setState.previewHint, setState.enableDailyForce);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviPublishState setStateImmediate = (ProfileNaviPublishState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.avatarPicLocalPath, setStateImmediate.bodyPicBitmap, aLambdaS96S1000000_46.s0, setStateImmediate.emotionIconUrl, setStateImmediate.emotionText, setStateImmediate.otherUserId, setStateImmediate.otherUserSecId, setStateImmediate.otherNickname, setStateImmediate.backgroundName, setStateImmediate.actionName, setStateImmediate.musicId, setStateImmediate.enterFrom, setStateImmediate.enterPublishPage, setStateImmediate.effectList, setStateImmediate.activityVideoType, setStateImmediate.landingFriendPageFlag, setStateImmediate.anchorInfo, setStateImmediate.actionPoseApplyKey, setStateImmediate.activityExtraJson, setStateImmediate.hidePublishToDaily, setStateImmediate.missionInfoJson, setStateImmediate.publishButtonTitle, setStateImmediate.dailyHint, setStateImmediate.checkDaily, setStateImmediate.autoSave, setStateImmediate.previewHint, setStateImmediate.enableDailyForce);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        String str5 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, str, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        String str5 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, str, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZIZ = C2187151Ac2.LIZIZ(0, -1, -1);
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZIZ, str2, str3, list4, str4, str, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        String str5 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, str, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        String str5 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, str, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLIZIZ = C2187151Ac2.LIZIZ(0, -1, -1);
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZIZ, str2, str3, list4, str4, str, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str4, str, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setState = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setState.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setState.highTabList;
        int i = setState.curSecondTabIndex;
        int i2 = setState.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setState.parentCategoryList;
        C2187251AcC c2187251AcC = setState.currentMessage;
        String str2 = setState.headStickerPath;
        String str3 = setState.pluginPath;
        List<C18ED> list4 = setState.prePluginPaths;
        String str4 = setState.avatarPictureKey;
        String str5 = setState.bodyPictureKey;
        setState.getClass();
        return setState.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str4, str5, null, setState.userConfig, setState.naviDoneLoading, setState.animationStarted, setState.setUpConfigChanged, setState.isHeadEffectLoaded, setState.isEditorFinish, setState.isEmotionTab, setState.hasEdited, setState.hasEditedEmotion, setState.enterFrom, setState.isNightMode, setState.isVirtualRolePage, setState.loadFinish, setState.collections, setState.fontEndItemMap, setState.fontInspirationMap, setState.effectLoadingFinish, setState.enterEmotionKey, setState.isShowSummerActivityButton, setState.isDisableCompleteButton, setState.isForceToDisableCompleteButton, setState.curDownloadFinishEffectId, setState.isNaviModelReady, setState.isDownLoading, setState.updateCategoryKey, setState.landingFriendPageFlag, setState.curBusinessScene, setState.starterAvatarSelected, setState.editorFrom, str, setState.updateConfigTime, setState.editorPlaceHolderKey, setState.editorPlaceHolderWithEmotionKey, setState.publishPlaceHolderKey, setState.publishPlaceHolderWithEmotionKey, setState.isClosePageAfterDone, setState.ignoreHiddens, setState.necessaryEffects, setState.necessaryToast, setState.lastSelectedCollectionKey, setState.lastSelectedHeadKey, setState.lastSelectedMakeupKey, setState.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        String str5 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str3, list4, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, str, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.headStickerPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str2, str, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS96S1000000_46 aLambdaS96S1000000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String str = aLambdaS96S1000000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        C2187251AcC c2187251AcC = setStateImmediate.currentMessage;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }
}
