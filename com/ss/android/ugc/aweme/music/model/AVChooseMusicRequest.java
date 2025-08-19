package com.ss.android.ugc.aweme.music.model;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.commerce.Anchor;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AVChooseMusicRequest {
    public Bundle bundle;
    public String cancelToast;
    public String challengeId;
    public String contentSource;
    public String contentType;
    public String creationId;
    public int cutLimit;
    public String draftId;
    public String enterFrom;
    public boolean hitVolumeFadeOut;
    public int imageDurationCutDuration;
    public boolean isApplyWholeMusic;
    public boolean isAutoLoop;
    public boolean isBeatMusicSticker;
    public String isCommercial;
    public boolean isImageEditMode;
    public boolean isImagesEnableCut;
    public boolean isLoopSwitchOn;
    public int isMultiContent;
    public Boolean isPhotoMode;
    public boolean isPhotoMvMode;
    public String label;
    public String lastGroupId;
    public int musicChooseType;
    public Anchor nonCommerceAnchor;
    public String notCutMusicId;
    public Integer photographAlbumType;
    public String position;
    public String recommendMusicExtra;
    public String recommendMusicId;
    public String recommendMusicType;
    public AVMusic selectMusic;
    public int selectMusicStart;
    public int shootMode;
    public String shootWay;
    public boolean showTip;
    public Serializable style;
    public boolean supportApplyWholeMusic;
    public boolean supportManuallySetMusicLoop;
    public int veDuration;
    public boolean canCancel = true;
    public boolean canCut = true;
    public String title = "";
    public boolean isReleasePlayer = true;
    public boolean enableLocalAudio = true;
    public String zipUri = "";

    public final void LJJLI() {
        this.hitVolumeFadeOut = false;
    }

    public final void LJJLIIIJILLIZJL() {
        this.isImagesEnableCut = true;
    }

    public final void LJLI() {
        this.isReleasePlayer = false;
    }

    public final Bundle LIZ() {
        return this.bundle;
    }

    public final boolean LIZIZ() {
        return this.canCancel;
    }

    public final boolean LIZJ() {
        return this.canCut;
    }

    public final String LIZLLL() {
        return this.cancelToast;
    }

    public final String LJ() {
        return this.contentSource;
    }

    public final String LJFF() {
        return this.contentType;
    }

    public final String LJI() {
        return this.creationId;
    }

    public final int LJII() {
        return this.cutLimit;
    }

    public final String LJIIIIZZ() {
        return this.draftId;
    }

    public final boolean LJIIIZ() {
        return this.enableLocalAudio;
    }

    public final String LJIIJ() {
        return this.enterFrom;
    }

    public final boolean LJIIJJI() {
        return this.hitVolumeFadeOut;
    }

    public final int LJIIL() {
        return this.imageDurationCutDuration;
    }

    public final String LJIILIIL() {
        return this.label;
    }

    public final String LJIILJJIL() {
        return this.lastGroupId;
    }

    public final int LJIILL() {
        return this.musicChooseType;
    }

    public final Anchor LJIILLIIL() {
        return this.nonCommerceAnchor;
    }

    public final String LJIIZILJ() {
        return this.notCutMusicId;
    }

    public final Integer LJIJ() {
        return this.photographAlbumType;
    }

    public final String LJIJI() {
        return this.position;
    }

    public final String LJIJJ() {
        return this.recommendMusicExtra;
    }

    public final String LJIJJLI() {
        return this.recommendMusicId;
    }

    public final String LJIL() {
        return this.recommendMusicType;
    }

    public final AVMusic LJJ() {
        return this.selectMusic;
    }

    public final int LJJI() {
        return this.selectMusicStart;
    }

    public final int LJJIFFI() {
        return this.shootMode;
    }

    public final String LJJII() {
        return this.shootWay;
    }

    public final boolean LJJIII() {
        return this.showTip;
    }

    public final boolean LJJIIJ() {
        return this.supportApplyWholeMusic;
    }

    public final boolean LJJIIJZLJL() {
        return this.supportManuallySetMusicLoop;
    }

    public final String LJJIIZ() {
        return this.title;
    }

    public final int LJJIIZI() {
        return this.veDuration;
    }

    public final String LJJIJ() {
        return this.zipUri;
    }

    public final boolean LJJIJIIJI() {
        return this.isApplyWholeMusic;
    }

    public final boolean LJJIJIIJIL() {
        return this.isAutoLoop;
    }

    public final String LJJIJIL() {
        return this.isCommercial;
    }

    public final boolean LJJIJL() {
        return this.isImageEditMode;
    }

    public final boolean LJJIJLIJ() {
        return this.isImagesEnableCut;
    }

    public final boolean LJJIL() {
        return this.isLoopSwitchOn;
    }

    public final int LJJIZ() {
        return this.isMultiContent;
    }

    public final Boolean LJJJ() {
        return this.isPhotoMode;
    }

    public final boolean LJJJI() {
        return this.isPhotoMvMode;
    }

    public final boolean LJJJIL() {
        return this.isReleasePlayer;
    }

    public final void LJJJJLL() {
        this.isCommercial = ProfileManager.VERSION;
    }

    public final void LJJLIIIJJI() {
        this.label = "shoot_page";
    }

    public final void LJJZ() {
        this.position = "shoot_page";
    }

    public final void LJJJJ(boolean z) {
        this.isApplyWholeMusic = z;
    }

    public final void LJJJJI(boolean z) {
        this.isAutoLoop = z;
    }

    public final void LJJJJIZL(boolean z) {
        this.isBeatMusicSticker = z;
    }

    public final void LJJJJJ(Bundle bundle) {
        this.bundle = bundle;
    }

    public final void LJJJJJL(boolean z) {
        this.canCancel = z;
    }

    public final void LJJJJL(boolean z) {
        this.canCut = z;
    }

    public final void LJJJJLI(String str) {
        this.cancelToast = str;
    }

    public final void LJJJJZ(String str) {
        this.contentSource = str;
    }

    public final void LJJJJZI(String str) {
        this.contentType = str;
    }

    public final void LJJJLIIL(String str) {
        this.creationId = str;
    }

    public final void LJJJLL(int i) {
        this.cutLimit = i;
    }

    public final void LJJJLZIJ(String str) {
        this.draftId = str;
    }

    public final void LJJJZ(boolean z) {
        this.enableLocalAudio = z;
    }

    public final void LJJL(String str) {
        this.enterFrom = str;
    }

    public final void LJJLIIIIJ(int i) {
        this.imageDurationCutDuration = i;
    }

    public final void LJJLIIIJ(boolean z) {
        this.isImageEditMode = z;
    }

    public final void LJJLIIIJJIZ(String str) {
        this.lastGroupId = str;
    }

    public final void LJJLIIIJL(boolean z) {
        this.isLoopSwitchOn = z;
    }

    public final void LJJLIIIJLJLI(int i) {
        this.isMultiContent = i;
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        this.musicChooseType = i;
    }

    public final void LJJLIIJ(Anchor anchor) {
        this.nonCommerceAnchor = anchor;
    }

    public final void LJJLIL(String str) {
        this.notCutMusicId = str;
    }

    public final void LJJLJ(Boolean bool) {
        this.isPhotoMode = bool;
    }

    public final void LJJLJLI(boolean z) {
        this.isPhotoMvMode = z;
    }

    public final void LJJLL(Integer num) {
        this.photographAlbumType = num;
    }

    public final void LJJZZI(String str) {
        this.recommendMusicExtra = str;
    }

    public final void LJJZZIII(String str) {
        this.recommendMusicId = str;
    }

    public final void LJL(String str) {
        this.recommendMusicType = str;
    }

    public final void LJLIIIL(AVMusic aVMusic) {
        this.selectMusic = aVMusic;
    }

    public final void LJLIIL(int i) {
        this.selectMusicStart = i;
    }

    public final void LJLIL(int i) {
        this.shootMode = i;
    }

    public final void LJLILLLLZI(String str) {
        this.shootWay = str;
    }

    public final void LJLJI(boolean z) {
        this.showTip = z;
    }

    public final void LJLJJI(boolean z) {
        this.supportApplyWholeMusic = z;
    }

    public final void LJLJJL(boolean z) {
        this.supportManuallySetMusicLoop = z;
    }

    public final void LJLJL(int i) {
        this.veDuration = i;
    }

    public final void LJLJJLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void LJLJLJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zipUri = str;
    }
}
