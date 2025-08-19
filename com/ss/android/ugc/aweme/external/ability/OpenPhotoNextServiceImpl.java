package com.ss.android.ugc.aweme.external.ability;

import X.AbstractC524520Kat;
import X.C0QMF;
import X.C0QW3;
import X.C1FEZ;
import X.C2317371Fga;
import X.C2382801I9j;
import X.C429380Glp;
import X.C543000LBf;
import X.C683010Qjw;
import X.C701590RXe;
import X.C702680RaZ;
import X.C703580Rc1;
import X.C704590Rde;
import X.InterfaceC699050RNk;
import Y.AConsumerS99S0100000_12;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.external.ability.OpenPhotoNextServiceImpl;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.property.BeautyModel;
import com.ss.android.ugc.aweme.property.EnterInfiniSafeSwitch;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService;
import com.ss.android.ugc.aweme.services.external.ability.IPageToFinish;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.SocialAVETParameterManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class OpenPhotoNextServiceImpl implements IOpenPhotoNextService {
    public static int LIZ(InternalCheckErrResult internalCheckErrResult) {
        int i = C543000LBf.LIZ[internalCheckErrResult.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i != 3) {
            if (i != 4) {
                return 6;
            }
            return 5;
        }
        return 4;
    }

    public static List LIZJ(String str, List list) {
        String fileLocalUriPath;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (!C429380Glp.LIZIZ(C429380Glp.LIZ, str2) && C683010Qjw.LIZLLL(str2)) {
                MediaModel mediaModelLJI = C683010Qjw.LJI(str, str2);
                if (mediaModelLJI == null || (fileLocalUriPath = mediaModelLJI.getFileLocalUriPath()) == null) {
                    fileLocalUriPath = str2;
                }
                if (!TextUtils.isEmpty(str2)) {
                    mutableList.set(i, fileLocalUriPath);
                }
            }
            i = i2;
        }
        return mutableList;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService
    public final void gotoNextPage(final FragmentActivity context, final boolean z, final Bundle bundle, List<String> paths, final boolean z2, final IPageToFinish listener) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (paths.size() >= MediaImportLimitHelper.LIZLLL && paths.size() <= MediaImportLimitHelper.LIZJ) {
            final List listLIZJ = LIZJ(bundle.getString("creation_id"), paths);
            final OpenPhotoNextServiceImpl$gotoNextPage$checkResultListener$2 openPhotoNextServiceImpl$gotoNextPage$checkResultListener$2 = new OpenPhotoNextServiceImpl$gotoNextPage$checkResultListener$2(this);
            AbstractC524520Kat abstractC524520Kat = new AbstractC524520Kat(this, context, z, bundle, listLIZJ, z2, openPhotoNextServiceImpl$gotoNextPage$checkResultListener$2) { // from class: X.0Jf3
                public final /* synthetic */ OpenPhotoNextServiceImpl LIZLLL;
                public final /* synthetic */ FragmentActivity LJ;
                public final /* synthetic */ boolean LJFF;
                public final /* synthetic */ Bundle LJI;
                public final /* synthetic */ List<String> LJII;
                public final /* synthetic */ boolean LJIIIIZZ;

                @Override // X.AbstractC524520Kat
                public final void LIZIZ() {
                    OpenPhotoNextServiceImpl openPhotoNextServiceImpl = this.LIZLLL;
                    FragmentActivity fragmentActivity = this.LJ;
                    boolean z3 = this.LJFF;
                    Bundle bundle2 = this.LJI;
                    List<String> list = this.LJII;
                    boolean z4 = this.LJIIIIZZ;
                    IPageToFinish iPageToFinish = this.LIZJ;
                    openPhotoNextServiceImpl.getClass();
                    OpenPhotoNextServiceImpl.LIZIZ(fragmentActivity, z3, bundle2, list, z4, iPageToFinish);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this.LIZJ, openPhotoNextServiceImpl$gotoNextPage$checkResultListener$2);
                    this.LIZLLL = this;
                    this.LJ = context;
                    this.LJFF = z;
                    this.LJI = bundle;
                    this.LJII = listLIZJ;
                    this.LJIIIIZZ = z2;
                }
            };
            if (listLIZJ.size() == 1) {
                i = 1;
            } else {
                i = 3;
            }
            IPageToCheckKt.LIZ(false, context, listLIZJ, i, abstractC524520Kat, true, true);
            return;
        }
        listener.onFinish(3);
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, boolean z, Bundle bundle, List list, boolean z2, final IPageToFinish iPageToFinish) {
        boolean z3;
        MyMediaModel myMediaModel;
        int i;
        if (RecordMicrophoneOpt.LIZ()) {
            C701590RXe.LIZ = CreativePermissionManager.LIZLLL(59, AppContextManager.INSTANCE.getApplicationContext());
        }
        CameraComponentModel cameraComponentModel = new CameraComponentModel(0, new InterfaceC699050RNk() { // from class: X.0RXS
            @Override // X.InterfaceC699050RNk
            public final boolean LIZ() {
                if (RecordMicrophoneOpt.LIZ() && C701590RXe.LIZ) {
                    return true;
                }
                return false;
            }
        });
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        shortVideoContext.LJJJJZI(bundle.getString("creation_id"));
        EditReportModel editReportModelLIZJ = C702680RaZ.LIZJ(bundle);
        editReportModelLIZJ.setDraftId(0);
        shortVideoContext.f12357Y = editReportModelLIZJ;
        shortVideoContext.G = bundle.getInt("edit_page_button_style", 0);
        shortVideoContext.H = (CreationParamsConfig) bundle.getSerializable("creation_params_config");
        SocialAVETParameterManager socialAVETParameterManager = SocialAVETParameterManager.INSTANCE;
        int i2 = bundle.getInt("is_today_in_past", 0);
        socialAVETParameterManager.getClass();
        SocialAVETParameterManager.LIZIZ(i2);
        shortVideoContext.I = bundle.getString("im_entrance");
        shortVideoContext.f12354J = bundle.getBoolean("finish_activity", true);
        shortVideoContext.K = bundle.getBoolean("is_need_share_complete", false);
        shortVideoContext.L = bundle.getString("aid");
        shortVideoContext.M = bundle.getString("reply_user_uid");
        shortVideoContext.N = bundle.getString("reply_comment_id");
        bundle.getString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE");
        shortVideoContext.w4 = (UrlModel) bundle.getSerializable("send_to_user_head");
        shortVideoContext.u5 = bundle.getString("to_user_id");
        shortVideoContext.t5 = bundle.getString("conversation_id");
        shortVideoContext.v5 = bundle.getString("conversation_show_name");
        shortVideoContext.w5 = bundle.getString("red_packet_open_msg_id");
        shortVideoContext.f12355O = (ShareContext) bundle.getSerializable("open_platform_share_context");
        shortVideoContext.d5 = bundle.getString("extra_plus_icon_type");
        shortVideoContext.b.j = C1FEZ.LIZ();
        C2317371Fga.LJIILJJIL.LIZ();
        shortVideoContext.b.d = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        shortVideoContext.b.e = C2382801I9j.LIZIZ;
        ShortVideoSegments shortVideoSegments = new ShortVideoSegments();
        CameraComponentModel cameraComponentModel2 = shortVideoContext.b;
        cameraComponentModel2.g = shortVideoSegments;
        cameraComponentModel2.i = 0L;
        shortVideoContext.b.f = C704590Rde.LIZIZ() ? 1 : 0;
        if (BeautyModel.LIZ() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        shortVideoContext.b.G = z3;
        cameraComponentModel.I = shortVideoContext.F;
        shortVideoContext.m6 = bundle.getString("last_group_id");
        shortVideoContext.n6 = bundle.getString("last_gid_id");
        shortVideoContext.o6 = bundle.getString("original_group_id");
        shortVideoContext.p6 = bundle.getInt("original_gid_distance");
        bundle.getBoolean("use_sticker_in_collect", false);
        ShootScanConfig shootScanConfig = (ShootScanConfig) bundle.getSerializable("shoot_scan_config");
        if (shootScanConfig != null) {
            shortVideoContext.A = ScanParam.LIZ(shootScanConfig);
        }
        shortVideoContext.q6 = bundle.getString("answer_question_aweme_id");
        shortVideoContext.H4 = bundle.getBoolean("open_edit_thumbnail", false);
        shortVideoContext.LJIILJJIL().setStartTime(Long.valueOf(System.currentTimeMillis()));
        EditorMobHelper.LIZJ(shortVideoContext.F, shortVideoContext.getEditReportModel().getShootWay(), shortVideoContext.getEditReportModel().getContentType(), "share");
        if (C0QMF.LIZ() && ((EnterInfiniSafeSwitch.LIZ() & 4) != 0 || list.size() > 1)) {
            InfiniChosenResultImpl infiniChosenResultImpl = new InfiniChosenResultImpl(fragmentActivity, fragmentActivity);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                MediaModel mediaModelLIZLLL = C703580Rc1.LIZLLL(fragmentActivity, str);
                if (mediaModelLIZLLL != null) {
                    int i3 = MyMediaModel.B;
                    myMediaModel = C0QW3.LIZ(mediaModelLIZLLL);
                    if (myMediaModel.getType() != 4) {
                        i = 1;
                    } else {
                        i = 4;
                    }
                    myMediaModel.setType(i);
                } else {
                    TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(fragmentActivity.getContentResolver(), str);
                    myMediaModel = new MyMediaModel(0L);
                    myMediaModel.setType(1);
                    myMediaModel.setFileLocalUriPath(str);
                    myMediaModel.setRelativePath(str);
                    myMediaModel.setWidth(imageInfo.getWidth());
                    myMediaModel.setHeight(imageInfo.getHeight());
                }
                arrayList.add(myMediaModel);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!AlbumExtensionKt.LJIILJJIL((MediaModel) next, fragmentActivity, 0, 0, 0, 24)) {
                    arrayList2.add(next);
                }
            }
            if (((EnterInfiniSafeSwitch.LIZ() & 4) != 0 && arrayList2.isEmpty()) || ((EnterInfiniSafeSwitch.LIZ() & 4) == 0 && arrayList2.size() <= 1)) {
                String string = fragmentActivity.getString(R.string.__res_0x7f116735);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{0, 0}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                CreativeStyleToastFactory.LIZJ(fragmentActivity, str2);
                return;
            }
            Intent intent = new Intent();
            intent.putExtras(bundle);
            infiniChosenResultImpl.LJIIJ(arrayList2, shortVideoContext, intent, new ALambdaS847S0100000_16(iPageToFinish, 297), new ALambdaS896S0100000_12(iPageToFinish, 282));
            return;
        }
        PhotoMvGoNextImpl photoMvGoNextImpl = new PhotoMvGoNextImpl(fragmentActivity, fragmentActivity, z, false, z2, false, 88);
        photoMvGoNextImpl.LJIILL = bundle.getString("sticker_id_from_im");
        Intrinsics.checkNotNull(shortVideoContext);
        photoMvGoNextImpl.LJ(shortVideoContext, list, new PhotoMvGoNextImpl.PhotoMvGoNextListener() { // from class: X.0RXT
            @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
            public final void onFinish() {
                LIZ(-1, false);
            }

            @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
            public final void onFinish(int i4) {
                boolean z4;
                if (i4 != -1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                LIZ(i4, z4);
            }

            @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
            public final void LIZ(int i4, boolean z4) {
                if (z4) {
                    iPageToFinish.onFinish(0);
                } else {
                    iPageToFinish.onFinish(8);
                }
            }
        }, true, null, true, null, null, false, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService
    public final void gotoMusicShare(final FragmentActivity context, final Bundle bundle, final String musicId, final boolean z, final IPageToFinish listener, final Function1<? super VideoComposer, Unit> openPlatformAddStickers, final Function1<? super Creation, Unit> openPlatformAddStickers2) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(openPlatformAddStickers, "openPlatformAddStickers");
        Intrinsics.checkNotNullParameter(openPlatformAddStickers2, "openPlatformAddStickers2");
        final OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$2 openPhotoNextServiceImpl$gotoMusicShare$checkResultListener$2 = new OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$2(this);
        IPageToCheckKt.LIZ(false, context, new ArrayList(), 0, new AbstractC524520Kat(musicId, z, context, bundle, openPlatformAddStickers2, openPlatformAddStickers, openPhotoNextServiceImpl$gotoMusicShare$checkResultListener$2) { // from class: com.ss.android.ugc.aweme.external.ability.OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$1
            public final /* synthetic */ String LIZLLL;
            public final /* synthetic */ boolean LJ;
            public final /* synthetic */ FragmentActivity LJFF;
            public final /* synthetic */ Bundle LJI;
            public final /* synthetic */ Function1<Creation, Unit> LJII;
            public final /* synthetic */ Function1<VideoComposer, Unit> LJIIIIZZ;

            @Override // X.AbstractC524520Kat
            public final void LIZIZ() {
                Observable<Pair<MusicBuzModel, String>> observableObserveOn = new MusicServiceV2Impl().fetchMusicDetailWithDownload(this.LIZLLL, 0, false, null).observeOn(AndroidSchedulers.mainThread());
                final boolean z2 = this.LJ;
                final IPageToFinish iPageToFinish = this.LIZJ;
                final FragmentActivity fragmentActivity = this.LJFF;
                final Bundle bundle2 = this.LJI;
                final Function1<Creation, Unit> function1 = this.LJII;
                final Function1<VideoComposer, Unit> function12 = this.LJIIIIZZ;
                observableObserveOn.subscribe(new AConsumerS99S0100000_12((Function1) new Function1<Pair<? extends MusicBuzModel, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$1$onPassAllCheck$dis$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends MusicBuzModel, ? extends String> pair) {
                        Pair<? extends MusicBuzModel, ? extends String> pair2 = pair;
                        final MusicModel musicModelConvertToMusicModel = pair2.getFirst().getMusic().convertToMusicModel();
                        if ((z2 && !musicModelConvertToMusicModel.isPgc()) || pair2.getSecond().length() == 0) {
                            iPageToFinish.onFinish(9);
                        } else {
                            IExternalService.Companion companion = IExternalService.Companion;
                            final IExternalService orNull = companion.getOrNull();
                            if (orNull != null) {
                                final FragmentActivity fragmentActivity2 = fragmentActivity;
                                final Bundle bundle3 = bundle2;
                                final boolean z3 = z2;
                                final Function1<Creation, Unit> function13 = function1;
                                final Function1<VideoComposer, Unit> function14 = function12;
                                final IPageToFinish iPageToFinish2 = iPageToFinish;
                                AsyncService<IExternalService> asyncServiceAsyncSpi = companion.asyncSpi(null);
                                asyncServiceAsyncSpi.withDialog(fragmentActivity2);
                                asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$1$onPassAllCheck$dis$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                                        IExternalService execute = iExternalService;
                                        Intrinsics.checkNotNullParameter(execute, "$this$execute");
                                        IExternalService iExternalService2 = orNull;
                                        final FragmentActivity fragmentActivity3 = fragmentActivity2;
                                        final MusicModel musicModel = musicModelConvertToMusicModel;
                                        final Bundle bundle4 = bundle3;
                                        final boolean z4 = z3;
                                        final Function1<Creation, Unit> function15 = function13;
                                        final Function1<VideoComposer, Unit> function16 = function14;
                                        final IPageToFinish iPageToFinish3 = iPageToFinish2;
                                        iExternalService2.asyncService("MusicDetail", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.external.ability.OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$1$onPassAllCheck$dis$1$1$1.1
                                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                            public final void onLoad(AsyncAVService service, long j) {
                                                Intrinsics.checkNotNullParameter(service, "service");
                                                if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableComposerMigration()) {
                                                    IStoryService iStoryServiceStoryService = service.uiService().storyService();
                                                    FragmentActivity fragmentActivity4 = fragmentActivity3;
                                                    MusicModel musicModel2 = musicModel;
                                                    Intrinsics.checkNotNull(musicModel2);
                                                    iStoryServiceStoryService.startMusicStareComposeNew(fragmentActivity4, musicModel2, "", bundle4, z4, function15, new ALambdaS896S0100000_12(iPageToFinish3, 279));
                                                    return;
                                                }
                                                IStoryService iStoryServiceStoryService2 = service.uiService().storyService();
                                                FragmentActivity fragmentActivity5 = fragmentActivity3;
                                                MusicModel musicModel3 = musicModel;
                                                Intrinsics.checkNotNull(musicModel3);
                                                iStoryServiceStoryService2.startMusicStareCompose(fragmentActivity5, musicModel3, "", bundle4, z4, function16, new ALambdaS896S0100000_12(iPageToFinish3, 280));
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 32), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(this.LIZJ, 281), 32));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(this.LIZJ, openPhotoNextServiceImpl$gotoMusicShare$checkResultListener$2);
                this.LIZLLL = musicId;
                this.LJ = z;
                this.LJFF = context;
                this.LJI = bundle;
                this.LJII = openPlatformAddStickers2;
                this.LJIIIIZZ = openPlatformAddStickers;
            }
        }, false, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService
    public final void gotoNextPage(final FragmentActivity context, final boolean z, final Bundle bundle, List<String> paths, final boolean z2, boolean z3, boolean z4, final IPageToFinish listener) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z4 && (paths.size() < MediaImportLimitHelper.LIZLLL || paths.size() > MediaImportLimitHelper.LIZJ)) {
            listener.onFinish(3);
            return;
        }
        final List listLIZJ = LIZJ(bundle.getString("creation_id"), paths);
        final OpenPhotoNextServiceImpl$gotoNextPage$checkResultListener$4 openPhotoNextServiceImpl$gotoNextPage$checkResultListener$4 = new OpenPhotoNextServiceImpl$gotoNextPage$checkResultListener$4(this);
        AbstractC524520Kat abstractC524520Kat = new AbstractC524520Kat(this, context, z, bundle, listLIZJ, z2, openPhotoNextServiceImpl$gotoNextPage$checkResultListener$4) { // from class: X.0Jf4
            public final /* synthetic */ OpenPhotoNextServiceImpl LIZLLL;
            public final /* synthetic */ FragmentActivity LJ;
            public final /* synthetic */ boolean LJFF;
            public final /* synthetic */ Bundle LJI;
            public final /* synthetic */ List<String> LJII;
            public final /* synthetic */ boolean LJIIIIZZ;

            @Override // X.AbstractC524520Kat
            public final void LIZIZ() {
                OpenPhotoNextServiceImpl openPhotoNextServiceImpl = this.LIZLLL;
                FragmentActivity fragmentActivity = this.LJ;
                boolean z5 = this.LJFF;
                Bundle bundle2 = this.LJI;
                List<String> list = this.LJII;
                boolean z6 = this.LJIIIIZZ;
                IPageToFinish iPageToFinish = this.LIZJ;
                openPhotoNextServiceImpl.getClass();
                OpenPhotoNextServiceImpl.LIZIZ(fragmentActivity, z5, bundle2, list, z6, iPageToFinish);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZJ, openPhotoNextServiceImpl$gotoNextPage$checkResultListener$4);
                this.LIZLLL = this;
                this.LJ = context;
                this.LJFF = z;
                this.LJI = bundle;
                this.LJII = listLIZJ;
                this.LJIIIIZZ = z2;
            }
        };
        if (listLIZJ.size() == 1) {
            i = 1;
        } else {
            i = 3;
        }
        IPageToCheckKt.LIZ(false, context, listLIZJ, i, abstractC524520Kat, z3, z4);
    }
}
