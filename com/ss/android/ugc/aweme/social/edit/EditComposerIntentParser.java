package com.ss.android.ugc.aweme.social.edit;

import O.O;
import X.C0MDO;
import X.C0RY3;
import X.C421710GYs;
import X.C542850LAq;
import X.C701690RXo;
import X.C701930RYm;
import X.C702560RaN;
import X.C708080RjH;
import X.C708550Rk2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.photo.PhotoMvEnable1080p;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumCompat;
import com.ss.android.ugc.aweme.services.composer.edit.PhotoMvCompat;
import com.ss.android.ugc.aweme.services.composer.publish.IntentCallback;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.social.infini.editor.InfiniEditComposerImageParser;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.images.ImageAlbum;
import com.ss.ugc.aweme.importmodel.Import;
import com.ss.ugc.aweme.importmodel.ImportModel;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.mv.PhotoMv;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class EditComposerIntentParser {
    public final Context LIZ;
    public final Workspace LIZIZ;
    public final CompositeDisposable LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Intent LJI;
    public final EditComposerCompat LJII;
    public final BizDataCompat LJIIIIZZ;
    public final DataConfig LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x09e4  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0a4a  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a4d  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0a54  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0a64  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0a6d  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0a70  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0bc7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0bc8  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0bde  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0bf7  */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super android.content.Intent> r80) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 3077
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJ(Intent intent) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String musicId;
        Float start;
        Boolean boolIsMute;
        Boolean boolIsEnable;
        Parcelable parcelableExtra = intent.getParcelableExtra("challenge_center");
        String musicId2 = null;
        if (parcelableExtra == null) {
            parcelableExtra = new ChallengeCenter(new ArrayList(), new HashMap());
            intent.putExtra("challenge_center", parcelableExtra);
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && aVMusic.challenge != null) {
            ((ChallengeCenter) parcelableExtra).offerChallenges(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.SHOOT, CollectionsKt__CollectionsJVMKt.listOf(aVMusic.challenge));
        }
        Music music = this.LJII.getMusic();
        if (music != null && (boolIsEnable = music.isEnable()) != null) {
            zBooleanValue = boolIsEnable.booleanValue();
        } else {
            zBooleanValue = true;
        }
        intent.putExtra("is_music_enable", zBooleanValue);
        Music music2 = this.LJII.getMusic();
        if (music2 != null && (boolIsMute = music2.isMute()) != null) {
            zBooleanValue2 = boolIsMute.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        intent.putExtra("is_music_muted", zBooleanValue2);
        Music music3 = this.LJII.getMusic();
        if (music3 != null && Intrinsics.areEqual(music3.isImageBeat(), Boolean.TRUE)) {
            intent.putExtra("is_image_beat", true);
        }
        Music music4 = this.LJII.getMusic();
        if (music4 != null && Intrinsics.areEqual(music4.getLoop(), Boolean.TRUE)) {
            EditMusicModel editMusicModelLJIIJJI = C702560RaN.LJIIJJI(intent);
            editMusicModelLJIIJJI.setEnableMusicLoop(true);
            C702560RaN.LJJIFFI(intent, editMusicModelLJIIJJI);
        }
        Music music5 = this.LJII.getMusic();
        if (music5 != null && (start = music5.getStart()) != null) {
            intent.putExtra("music_start", start.floatValue());
        }
        Music music6 = this.LJII.getMusic();
        if (music6 != null && Intrinsics.areEqual(music6.getPostDownload(), Boolean.TRUE)) {
            Music music7 = this.LJII.getMusic();
            if (music7 != null) {
                musicId = music7.getMusicId();
            } else {
                musicId = null;
            }
            if (!TextUtils.isEmpty(musicId)) {
                intent.putExtra("extra_async_load_music", true);
                Music music8 = this.LJII.getMusic();
                if (music8 != null) {
                    musicId2 = music8.getMusicId();
                }
                intent.putExtra("extra_async_load_music_id", musicId2);
            }
        }
    }

    public final void LJFF(Intent intent) {
        int i;
        int i2;
        if (!(this.LJII.getPhotoMv() instanceof PhotoMvCompat)) {
            return;
        }
        PhotoMv photoMv = this.LJII.getPhotoMv();
        Intrinsics.checkNotNull(photoMv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.edit.PhotoMvCompat");
        PhotoMvCompat photoMvCompat = (PhotoMvCompat) photoMv;
        if (!photoMvCompat.getSrcSelectMediaList().isEmpty() && photoMvCompat.getEffect() != null) {
            String strLIZ = C708550Rk2.LIZ("contact_video");
            MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
            new StringBuilder();
            mvCreateVideoData.contactVideoPath = O.C(strLIZ, File.separator, C542850LAq.LJII(".mp4"));
            mvCreateVideoData.srcSelectMediaList.addAll(photoMvCompat.getSrcSelectMediaList());
            mvCreateVideoData.selectMediaList.addAll(photoMvCompat.getSelectMediaList());
            mvCreateVideoData.sourceItemList.addAll(photoMvCompat.getSourceItemList());
            Effect effect = photoMvCompat.getEffect();
            Intrinsics.checkNotNull(effect);
            C708080RjH.LIZ(mvCreateVideoData, effect);
            mvCreateVideoData.resRatio = SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false) ? 1 : 0;
            mvCreateVideoData.isUseRGBAMode = true;
            if (photoMvCompat.getSrcSelectMediaList().size() > 1) {
                mvCreateVideoData.isSlideshowMode = true;
            }
            if (PhotoMvEnable1080p.LIZ() && Intrinsics.areEqual(photoMvCompat.getCanUseHighQuality(), Boolean.TRUE)) {
                i = 1080;
            } else {
                i = OpenOptimizeTakePhotoMaxW.OPTION_W;
            }
            if (PhotoMvEnable1080p.LIZ() && Intrinsics.areEqual(photoMvCompat.getCanUseHighQuality(), Boolean.TRUE)) {
                i2 = 1920;
            } else {
                i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
            Parcelable parcelableLIZ = new C701930RYm(i, i2).LIZ(mvCreateVideoData);
            Intrinsics.checkNotNull(parcelableLIZ, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("key_mv_theme_data", mvCreateVideoData);
            intent.putExtra("extra_photo_mv_mode_1080p", SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false));
            intent.putExtra("extra_edit_preview_info", parcelableLIZ);
            intent.putExtra("extra_photo_mv_mode", true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlinx.coroutines.Job] */
    public final Object LIZIZ(Intent intent, Continuation<? super Unit> continuation) {
        String str;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        EditComposerBasicInfo basicInfo = this.LJII.getBasicInfo();
        if (basicInfo == null || (str = basicInfo.getCreationId()) == null) {
            str = new String();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerIntentParser$parseImages$2$1$1(this, cancellableContinuationImpl, new C421710GYs(this.LJII.getImageAlbum(), str), intent, str, objectRef2, null), 3, null);
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS475S0200000_2(objectRef, (Ref.ObjectRef<Job>) objectRef2, (Ref.ObjectRef<Job>) 55));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlinx.coroutines.Job] */
    public final Object LIZLLL(Intent intent, Continuation<? super Unit> continuation) {
        String str;
        ImageAlbumCompat imageAlbumCompat;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        EditComposerBasicInfo basicInfo = this.LJII.getBasicInfo();
        if (basicInfo == null || (str = basicInfo.getCreationId()) == null) {
            str = new String();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ImageAlbum imageAlbum = this.LJII.getImageAlbum();
        if (imageAlbum instanceof ImageAlbumCompat) {
            imageAlbumCompat = (ImageAlbumCompat) imageAlbum;
        } else {
            imageAlbumCompat = null;
        }
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerIntentParser$parseInfiniImages$2$1$1(this, cancellableContinuationImpl, new InfiniEditComposerImageParser(imageAlbumCompat, str), intent, str, objectRef2, null), 3, null);
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS475S0200000_2(objectRef, (Ref.ObjectRef<Job>) objectRef2, (Ref.ObjectRef<Job>) 56));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }

    public final Object LIZJ(Intent intent, Continuation<? super Unit> continuation) {
        Import r0;
        List<ImportModel> contents;
        String str;
        if (this.LJII.getImport() != null && (r0 = this.LJII.getImport()) != null && (contents = r0.getContents()) != null && !contents.isEmpty()) {
            Import r2 = this.LJII.getImport();
            Intrinsics.checkNotNull(r2);
            EditComposerBasicInfo basicInfo = this.LJII.getBasicInfo();
            if (basicInfo == null || (str = basicInfo.getCreationId()) == null) {
                str = new String();
            }
            C0RY3 c0ry3 = new C0RY3(r2, str, this.LJ);
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDO.LIZ, null, new EditComposerImportParser$parseImport$2$1(c0ry3, (Activity) context, intent, safeContinuation, null), 2, null);
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                orThrow = Unit.INSTANCE;
            }
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return orThrow;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public EditComposerIntentParser(Context context, Creation creation, Workspace workspace, CompositeDisposable disposes, Pair<Integer, Integer> canvasSize, boolean z, boolean z2) {
        String callbackBusinessId;
        Intent intentDefaultIntent;
        IntentCallback intentCallback;
        BizDataCompat bizDataCompat;
        IntentCallback intentCallback2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(disposes, "disposes");
        Intrinsics.checkNotNullParameter(canvasSize, "canvasSize");
        this.LIZ = context;
        this.LIZIZ = workspace;
        this.LIZJ = disposes;
        this.LIZLLL = canvasSize;
        this.LJ = z;
        this.LJFF = z2;
        Callback callback = creation.getCallback();
        if (callback == null || (intentCallback2 = callback.getIntentCallback()) == null || (intentDefaultIntent = intentCallback2.defaultIntent()) == null) {
            ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
            BizData bizData = creation.getBizData();
            if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                callbackBusinessId = bizDataCompat.getCallbackBusinessId();
            } else {
                callbackBusinessId = null;
            }
            Callback callback2 = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
            if (callback2 != null && (intentCallback = callback2.getIntentCallback()) != null) {
                intentDefaultIntent = intentCallback.defaultIntent();
            } else {
                intentDefaultIntent = null;
            }
        }
        this.LJI = intentDefaultIntent;
        EditComposerCompat editor = creation.getEditor();
        Intrinsics.checkNotNull(editor);
        this.LJII = editor;
        BizData bizData2 = creation.getBizData();
        this.LJIIIIZZ = bizData2 instanceof BizDataCompat ? (BizDataCompat) bizData2 : null;
        this.LJIIIZ = creation.getDataConfig();
    }
}
