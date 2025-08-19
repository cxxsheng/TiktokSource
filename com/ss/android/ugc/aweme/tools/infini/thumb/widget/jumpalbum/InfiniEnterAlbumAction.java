package com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import X.C681940QiD;
import X.InterfaceC515450K3g;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.album.settings.AlbumSupportLivePhoto;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.PoiInfo;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.com.ss.android.ugc.aweme.mediachoose.helper.EditMediaModel;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final ArrayList<String> LIZIZ;
    public final ArrayList<EditMediaModel> LIZJ;
    public final CreationData LIZLLL;
    public final Pair<Integer, Integer> LJ;
    public final Pair<Integer, Integer> LJFF;
    public final Pair<Integer, Integer> LJI;
    public final int LJII;
    public final BuzScene LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Boolean LJIIJJI;
    public final Pair<Long, Long> LJIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BuzScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BuzScene[] $VALUES;
        public static final BuzScene NoLimit;
        public static final BuzScene Photos;

        public static EnumEntries<BuzScene> getEntries() {
            return $ENTRIES;
        }

        public static BuzScene[] values() {
            return (BuzScene[]) $VALUES.clone();
        }

        static {
            BuzScene buzScene = new BuzScene("NoLimit", 0);
            NoLimit = buzScene;
            BuzScene buzScene2 = new BuzScene("Photos", 1);
            Photos = buzScene2;
            BuzScene[] buzSceneArr = {buzScene, buzScene2};
            $VALUES = buzSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(buzSceneArr);
        }

        public static BuzScene valueOf(String str) {
            return (BuzScene) Enum.valueOf(BuzScene.class, str);
        }

        public BuzScene(String str, int i) {
        }
    }

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        Creation creation;
        C681840Qi3 c681840Qi3;
        boolean z;
        boolean z2;
        boolean z3;
        int i = 1;
        if (!EnableComposerMigrationAllAlbum.INSTANCE.enable() && !LIZIZ(this.LIZLLL, this.LJII)) {
            int i2 = C681940QiD.LIZ[this.LJIIIIZZ.ordinal()];
            String str = "infini_edit_page";
            if (i2 != 1) {
                if (i2 == 2) {
                    c681840Qi3 = new C681840Qi3(LIZLLL(this.LJIIIZ));
                    c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
                    c681840Qi3.LJFF(this.LJ.getFirst().intValue(), this.LJ.getSecond().intValue());
                    c681840Qi3.LJIILL(this.LJFF.getFirst().intValue(), this.LJFF.getSecond().intValue());
                    c681840Qi3.LJIIL(this.LIZ.getResources().getString(R.string.__res_0x7f112218));
                    c681840Qi3.LIZIZ = this.LIZLLL.getEditContextModel().getCreationId();
                    c681840Qi3.LJIIJJI(true);
                    if (this.LIZLLL.getEditReportModel().getDraftId() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c681840Qi3.LJII = z3;
                    c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
                    c681840Qi3.LJIJ(LIZJ(this.LJIIIZ));
                    String str2 = this.LJIIIZ;
                    if (str2 != null) {
                        str = str2;
                    }
                    c681840Qi3.LIZLLL = str;
                    c681840Qi3.LIZ.putString("key_enter_edit_type", this.LJIIJ);
                    c681840Qi3.LIZJ = this.LIZLLL.getEditReportModel().getShootWay();
                    c681840Qi3.LJJI(this.LIZIZ, true);
                    c681840Qi3.LJJ(this.LIZJ);
                    Boolean bool = this.LJIIJJI;
                    if (bool != null) {
                        c681840Qi3.LJIIJJI = Boolean.valueOf(bool.booleanValue());
                    }
                    c681840Qi3.LJJIIJZLJL(AlbumSupportLivePhoto.LIZ());
                    c681840Qi3.LIZ(false);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c681840Qi3 = new C681840Qi3(LIZLLL(this.LJIIIZ));
                c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
                c681840Qi3.LJFF(this.LJ.getFirst().intValue(), this.LJ.getSecond().intValue());
                c681840Qi3.LJIILL(this.LJFF.getFirst().intValue(), this.LJFF.getSecond().intValue());
                c681840Qi3.LJJIIZI(this.LJI.getFirst().intValue(), this.LJI.getSecond().intValue());
                c681840Qi3.LJII(this.LJIIL.getFirst().longValue(), this.LJIIL.getSecond().longValue());
                c681840Qi3.LJIIL(this.LIZ.getResources().getString(R.string.__res_0x7f112219));
                c681840Qi3.LIZIZ = this.LIZLLL.getEditContextModel().getCreationId();
                c681840Qi3.LJIIJJI(true);
                if (this.LIZLLL.getEditReportModel().getDraftId() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c681840Qi3.LJII = z;
                c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
                c681840Qi3.LJIJ(LIZJ(this.LJIIIZ));
                String str3 = this.LJIIIZ;
                if (str3 != null) {
                    str = str3;
                }
                c681840Qi3.LIZLLL = str;
                c681840Qi3.LIZ.putString("key_enter_edit_type", this.LJIIJ);
                c681840Qi3.LIZJ = this.LIZLLL.getEditReportModel().getShootWay();
                c681840Qi3.LJJI(this.LIZIZ, true);
                c681840Qi3.LJJ(this.LIZJ);
                Boolean bool2 = this.LJIIJJI;
                if (bool2 != null) {
                    c681840Qi3.LJIIJJI = Boolean.valueOf(bool2.booleanValue());
                }
                c681840Qi3.LJJIIJZLJL(AlbumSupportLivePhoto.LIZ());
                c681840Qi3.LIZ(AlbumSupportLivePhoto.LIZ());
            }
            InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ = C2268221DjV.LIZ().LJJLIIIIJ();
            Activity activity = this.LIZ;
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            FragmentBundleDataDelegateKt.put(bundleLIZLLL, "extra_perf_pre_page", "video_edit_page");
            if (!CreationReviewerExtKt.LLLLZLLIL(this.LIZLLL) && !CreationReviewerExtKt.LLLZ(this.LIZLLL)) {
                z2 = false;
            } else {
                z2 = true;
            }
            FragmentBundleDataDelegateKt.put(bundleLIZLLL, "extra_from_note", Boolean.valueOf(z2));
            if (!CreationReviewerExtKt.LLLLLLZZ(this.LIZLLL) && !CreationReviewerExtKt.LLLLLZIL(this.LIZLLL) && !StudioLivePhotoCompileSwitch.LIZIZ()) {
                i = 0;
            }
            bundleLIZLLL.putInt("live_composer_version", i);
            interfaceC515450K3gLJJLIIIIJ.startChooseMediaActivityForResult(activity, bundleLIZLLL, this.LJII);
            return;
        }
        int i3 = C681940QiD.LIZ[this.LJIIIIZZ.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                creation = CreationDslKt.creation(new ALambdaS896S0100000_12(this, 1077));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            creation = CreationDslKt.creation(new ALambdaS896S0100000_12(this, 1072));
        }
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        Activity activity2 = this.LIZ;
        AlbumComposer album = creation.getAlbum();
        Intrinsics.checkNotNull(album);
        iComposerServiceComposerService.startAlbum(activity2, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
    }

    public static String LIZJ(String str) {
        if (Intrinsics.areEqual(str, "video_post_page")) {
            return "multi_photo_post_add";
        }
        return "infini_edit_add";
    }

    public static int LIZLLL(String str) {
        if (Intrinsics.areEqual(str, "video_post_page")) {
            return 40;
        }
        return 39;
    }

    public static boolean LIZIZ(CreationData creationData, int i) {
        String albumWithCamera;
        Creation creation;
        BizData bizData;
        PoiInfo poi;
        if (creationData != null && (creation = creationData.getCreation()) != null && (bizData = creation.getBizData()) != null && (poi = bizData.getPoi()) != null) {
            albumWithCamera = poi.getAlbumWithCamera();
        } else {
            albumWithCamera = null;
        }
        if (Intrinsics.areEqual(albumWithCamera, ProfileManager.VERSION) && i == RequestToken.IMAGE_GROUP_ADD_MEDIAS.getUniqueCode()) {
            return true;
        }
        return false;
    }

    public InfiniEnterAlbumAction(Activity activity, ArrayList arrayList, ArrayList arrayList2, CreationData creationData, Pair countLimit, Pair imgCountLimit, Pair videoCountLimit, int i, BuzScene scene, String str, String str2, Boolean bool, int i2) {
        String str3 = str;
        Boolean bool2 = bool;
        String str4 = str2;
        arrayList = (i2 & 2) != 0 ? null : arrayList;
        arrayList2 = (i2 & 4) != 0 ? null : arrayList2;
        countLimit = (i2 & 16) != 0 ? new Pair(2, 35) : countLimit;
        imgCountLimit = (i2 & 32) != 0 ? new Pair(-1, -1) : imgCountLimit;
        videoCountLimit = (i2 & 64) != 0 ? new Pair(-1, -1) : videoCountLimit;
        str3 = (i2 & 512) != 0 ? null : str3;
        str4 = (i2 & 1024) != 0 ? null : str4;
        bool2 = (i2 & 2048) != 0 ? null : bool2;
        Pair<Long, Long> durationLimit = (i2 & 4096) != 0 ? new Pair<>(1000L, 1800000L) : null;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(countLimit, "countLimit");
        Intrinsics.checkNotNullParameter(imgCountLimit, "imgCountLimit");
        Intrinsics.checkNotNullParameter(videoCountLimit, "videoCountLimit");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(durationLimit, "durationLimit");
        this.LIZ = activity;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
        this.LIZLLL = creationData;
        this.LJ = countLimit;
        this.LJFF = imgCountLimit;
        this.LJI = videoCountLimit;
        this.LJII = i;
        this.LJIIIIZZ = scene;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = bool2;
        this.LJIIL = durationLimit;
    }
}
