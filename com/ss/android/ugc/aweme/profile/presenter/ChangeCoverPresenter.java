package com.ss.android.ugc.aweme.profile.presenter;

import X.C0L4L;
import X.C10M9;
import X.C10RI;
import X.C192374107t;
import X.C531730KmW;
import X.C681840Qi3;
import X.C818910Vxe;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.videocover.ProfileVideoCoverPreviewActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ChangeCoverPresenter {
    public final Fragment LIZ;
    public final boolean LIZIZ;
    public final Activity LIZJ;
    public File LIZLLL;
    public String LJ;
    public int LJFF = -1;

    public final Activity LIZIZ() {
        FragmentActivity activity;
        Fragment fragment = this.LIZ;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            return activity;
        }
        Activity activity2 = this.LIZJ;
        Intrinsics.checkNotNull(activity2);
        return activity2;
    }

    public final String LIZJ() {
        Intent intent;
        Activity activity = this.LIZJ;
        if (activity instanceof ProfileCoverPreviewActivity) {
            if (activity == null || (intent = activity.getIntent()) == null) {
                return null;
            }
            return intent.getStringExtra("enter_from");
        }
        if (activity instanceof ProfileVideoCoverPreviewActivity) {
            return "edit_profile_page";
        }
        if (this.LIZ instanceof MyPandaFragment) {
            return "personal_homepage";
        }
        if (activity == null) {
            return null;
        }
        return activity.getClass().getSimpleName();
    }

    public final void LIZ() {
        String string;
        String string2;
        FragmentManager supportFragmentManager;
        User curUser = AccountProxyService.userService().getCurUser();
        if (C10M9.LIZ(this.LIZJ, curUser, true)) {
            return;
        }
        if (curUser.getCanSetVideoCover() && !C192374107t.LIZJ(curUser)) {
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            Activity activity = this.LIZJ;
            if (activity != null) {
                string = activity.getString(R.string.__res_0x7f117a74);
            } else {
                string = null;
            }
            duxActionSheetBuilder.addAction(string, null, new ALambdaS949S0100000_12(this, 43));
            Activity activity2 = this.LIZJ;
            if (activity2 != null) {
                string2 = activity2.getString(R.string.__res_0x7f117a75);
            } else {
                string2 = null;
            }
            duxActionSheetBuilder.addAction(string2, null, new ALambdaS949S0100000_12(this, 44));
            DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
            Fragment fragment = this.LIZ;
            if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
                Activity activity3 = this.LIZJ;
                Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                supportFragmentManager = ((FragmentActivity) activity3).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            }
            duxActionSheetBuild.show(supportFragmentManager, (String) null);
        } else {
            if (!C10RI.LJIILIIL(this.LIZJ)) {
                LJI();
            }
            C818910Vxe.LIZ.LIZLLL().LIZLLL(Integer.valueOf(UserPublishActiveness.INVALID_VALUE), false);
            LIZLLL("sys_album");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_change_profile_cover", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter", "com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter", "changeCover", "()V", "0");
    }

    public final void LJI() {
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "change_cover_upload");
            this.LJ = UUID.randomUUID().toString();
            AlbumSelectState albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
            if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                LJII(eventMapBuilderNewBuilder, albumSelectState);
            } else {
                C681840Qi3 c681840Qi3 = new C681840Qi3(15);
                c681840Qi3.LIZIZ = this.LJ;
                c681840Qi3.LIZLLL = "change_cover_upload";
                c681840Qi3.LIZJ = "album_upload";
                c681840Qi3.LJJIIJ(albumSelectState);
                c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
                c681840Qi3.LJ(3);
                c681840Qi3.LJFF(0, 1);
                c681840Qi3.LJIIL(LIZIZ().getString(R.string.__res_0x7f116d7d, 1));
                c681840Qi3.LJIJJ(250, 250, LIZIZ().getString(R.string.__res_0x7f116727));
                Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
                eventMapBuilderNewBuilder.appendParam("type", "tools");
                eventMapBuilderNewBuilder.appendParam("creation_id", this.LJ);
                eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
                eventMapBuilderNewBuilder.appendParam("choose_num", 1);
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi.withDialog(LIZIZ());
                AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new ALambdaS63S0201000_9(this, bundleLIZLLL, 1, 3));
                asyncResultExecute.onSuccess(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, OpenOptimizeTakePhotoMaxW.OPTION_W));
                asyncResultExecute.onFailure(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 721));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre.cha39", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            Activity activity = this.LIZJ;
            Intrinsics.checkNotNull(activity);
            C531730KmW.LIZ(activity, this.LIZ, 1);
        }
        this.LJFF = 1;
    }

    public final void LJFF(Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString("profile_cover_file")) == null) {
            string = "";
        }
        if (string.length() == 0) {
            return;
        }
        this.LIZLLL = new File(string);
    }

    public final void LIZLLL(String str) {
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_method", "click_cover");
        eventMapBuilder.appendParam("enter_from", LIZJ());
        eventMapBuilder.appendParam("event_type", strLIZJ);
        eventMapBuilder.appendParam("cover_source", str);
        C0L4L.LIZ(eventMapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter", "com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter", "mobReplaceProfileInfo", "(Ljava/lang/String;)V", "0");
    }

    public final void LJII(EventMapBuilder eventMapBuilder, AlbumSelectState albumSelectState) {
        Creation creation = CreationDslKt.creation(new ALambdaS114S0101000_9(this, 1, 9));
        eventMapBuilder.appendParam("type", "tools");
        eventMapBuilder.appendParam("creation_id", this.LJ);
        eventMapBuilder.appendParam("select_state", albumSelectState.name());
        eventMapBuilder.appendParam("choose_num", 1);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(LIZIZ());
        AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(this, creation, 50));
        asyncResultExecute.onSuccess(new ALambdaS896S0100000_12(eventMapBuilder, 722));
        asyncResultExecute.onFailure(new ALambdaS896S0100000_12(eventMapBuilder, 723));
    }

    public ChangeCoverPresenter(Activity activity, Fragment fragment, boolean z) throws Resources.NotFoundException {
        this.LIZ = fragment;
        this.LIZIZ = z;
        if (activity == null && fragment == null) {
            throw new IllegalArgumentException("Must have a activity or a fragment");
        }
        this.LIZJ = activity;
        if (activity == null) {
            Intrinsics.checkNotNull(fragment);
            this.LIZJ = fragment.getActivity();
        }
        Activity activity2 = this.LIZJ;
        Intrinsics.checkNotNull(activity2);
        activity2.getResources().getStringArray(R.array.__res_0x7f030036);
        int i = 0;
        do {
            i++;
        } while (i < 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r14, int r15, android.content.Intent r16) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter.LJ(int, int, android.content.Intent):void");
    }
}
