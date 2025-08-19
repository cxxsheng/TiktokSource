package kotlin.jvm.internal;

import com.bytedance.jedi.arch.JediIntEvent;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectState;
import com.ss.android.ugc.gamora.editor.music.EditMusicState;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class ALambdaS61S0001000_53 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0001000_53(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS61S0001000_53 aLambdaS61S0001000_53, Object obj) {
        EditEffectState setStateImmediate = (EditEffectState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.ui, new JediIntEvent(aLambdaS61S0001000_53.i0), setStateImmediate.regenerateReverseVideo, setStateImmediate.enableTimeEffect, setStateImmediate.refreshCorerView, setStateImmediate.effectPointModelStack, setStateImmediate.afterVideoPlay);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS61S0001000_53 aLambdaS61S0001000_53, Object obj) {
        EditMusicState setState = (EditMusicState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enableCutMusic, new JediIntEvent(aLambdaS61S0001000_53.i0), setState.mvMusicDetail, setState.transitionListener, setState.selectMusic, setState.cleanSelectedMusic, setState.clickChangeVolume, setState.hideLyricIcon, setState.needMob, setState.startSelectMusic, setState.enableChangeVoice, setState.clearSelectedMusicForce, setState.applyWholeMusic, setState.selectMusicWithChallenge, setState.showEditMusicTip, setState.isAdvancedEditDraft, setState.musicEditMobParams, setState.preloadMusicEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S0001000_53 aLambdaS61S0001000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, aLambdaS61S0001000_53.i0, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S0001000_53 aLambdaS61S0001000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, Integer.valueOf(aLambdaS61S0001000_53.i0), setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, setState.postFirstViewVisibility, setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS61S0001000_53 aLambdaS61S0001000_53, Object obj) {
        ProfileState setState = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.uid, setState.suid, setState.user, setState.sourceAweme, setState.loadAvatar, setState.avatarClickCount, setState.curTabType, setState.userVisibleHint, setState.needUpdateAvatarUrl, setState.livePreviousPage, setState.from, setState.enterFrom, setState.isPostGuideShow, setState.isPostAwemeEmpty, setState.isPostAwemeEmptyWhenPrivateShow, setState.needShowProfileCollectionGuide, setState.isAvatarClicked, setState.isBackgroundCoverClicked, setState.currentDownloadSetting, setState.onHiddenChanged, setState.fromSearch, setState.postGuideTasks, setState.jumpToLocalAlbumTab, setState.switchToFavoriteTab, Integer.valueOf(aLambdaS61S0001000_53.i0), setState.postAwemeReady, setState.postEmptyProfileGuideViewVisibility, setState.localAlbumOnOffChangeCount, setState.hasDraftBox, setState.hasEntered);
    }
}
