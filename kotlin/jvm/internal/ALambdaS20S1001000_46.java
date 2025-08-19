package kotlin.jvm.internal;

import X.C18ED;
import X.C1AI5;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS20S1001000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1001000_46 aLambdaS20S1001000_46, Object obj) {
        C1AI5 setState = (C1AI5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1AI5.LIZ(setState, AIGCPhotoPreviewScene.PreviewMode.RETAKE_CONFIRMATION, CollectionsKt__CollectionsJVMKt.listOf(aLambdaS20S1001000_46.s0), false, 0, aLambdaS20S1001000_46.i1, 12);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1001000_46 aLambdaS20S1001000_46, Object obj) {
        SongListInfo songListInfo;
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
            String str = aLambdaS20S1001000_46.s0;
            int i = aLambdaS20S1001000_46.i1;
            if (Intrinsics.areEqual(str, MusicPlaylistDetailDataSource.LIZIZ)) {
                ArrayList arrayList = (ArrayList) MusicPlaylistDetailDataSource.LIZ;
                boolean z = true;
                if (!arrayList.isEmpty()) {
                    Object data = ((MusicPlaylistWrapper) arrayList.get(0)).getData();
                    if ((data instanceof SongListInfo) && (songListInfo = (SongListInfo) data) != null) {
                        if (i == CollectStatus.COLLECTED.getStatusValue()) {
                            z = false;
                        }
                        songListInfo.setCollected(z);
                    }
                }
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S1001000_46 aLambdaS20S1001000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLJ = C2187151Ac2.LJ(aLambdaS20S1001000_46.i1, aLambdaS20S1001000_46.s0);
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
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1001000_46(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
