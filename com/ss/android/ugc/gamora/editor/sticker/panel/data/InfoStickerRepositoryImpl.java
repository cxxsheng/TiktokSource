package com.ss.android.ugc.gamora.editor.sticker.panel.data;

import X.C0G1A;
import X.C0SHE;
import X.C1379050lsi;
import X.C2317371Fga;
import X.C418520GMl;
import X.C731250SfY;
import X.InterfaceC1379040lsh;
import X.InterfaceC1379250lt2;
import X.InterfaceC1379400ltH;
import X.InterfaceC1379410ltI;
import X.InterfaceC1379420ltJ;
import X.InterfaceC1380640lvH;
import X.InterfaceC1380650lvI;
import X.InterfaceC1382770lyi;
import Y.AOSubscribeS762S0100000_9;
import bolts.Task;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadStickerConfig;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.CustomStickerListResponse;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import com.ss.android.ugc.aweme.sticker.UploadStickerResponse;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.UploadCustomStickerApi;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import com.ss.bduploader.BDUploadUtil;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS157S1200000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes24.dex */
public final class InfoStickerRepositoryImpl implements InterfaceC1379250lt2 {
    public static final /* synthetic */ int LJI = 0;
    public String LIZJ;
    public IMStickerListResponse LIZLLL;
    public CustomStickerListResponse LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(757));
    public List<C1379050lsi> LIZIZ = new ArrayList();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(756));

    @Override // X.InterfaceC1379250lt2
    public final String LJJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1379250lt2
    public final List<C1379050lsi> w1() {
        return this.LIZIZ;
    }

    public final EffectManager LIZIZ() {
        return (EffectManager) this.LIZ.getValue();
    }

    public final Observable<IMStickerListResponse> LIZLLL() {
        IMStickerListResponse iMStickerListResponse = this.LIZLLL;
        if (iMStickerListResponse != null) {
            Observable<IMStickerListResponse> observableJust = Observable.just(iMStickerListResponse);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable<IMStickerListResponse> observableCreate = Observable.create(new AOSubscribeS762S0100000_9(this, 16));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final Observable<CustomStickerListResponse> LJ() {
        CustomStickerListResponse customStickerListResponse = this.LJ;
        if (customStickerListResponse != null) {
            Observable<CustomStickerListResponse> observableJust = Observable.just(customStickerListResponse);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable<CustomStickerListResponse> observableCreate = Observable.create(new AOSubscribeS762S0100000_9(this, 17));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final void LIZJ() {
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(C2317371Fga.LIZ);
        EffectConfiguration effectConfigurationBuild = iEffectPlatformFactoryLIZ.createEffectConfigurationBuilder(effectPlatformBuilder, true).build();
        EffectManager effectManagerLIZIZ = LIZIZ();
        Intrinsics.checkNotNull(effectConfigurationBuild);
        effectManagerLIZIZ.init(effectConfigurationBuild);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    @Override // X.InterfaceC1379250lt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            r7 = this;
            android.app.Application r0 = X.C2268221DjV.LIZIZ()
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 23
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIJJI(r0, r1)
            if (r0 == 0) goto L50
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "read_album_in_sticker_panel"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r3 = 1
            boolean r0 = r2.getBooleanValue(r3, r1, r0, r3)
            if (r0 == 0) goto L50
            X.0Qbe r0 = com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager.LIZIZ
            r0.getClass()
            com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager r1 = X.C677870Qbe.LIZ()
            android.app.Application r2 = X.C2268221DjV.LIZIZ()
            java.lang.String r0 = "getApplication(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r4 = 0
            r5 = 0
            r6 = 14
            java.util.List r0 = r1.LIZ(r2, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getFileLocalUriPath()
            android.net.Uri r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJII(r0)
            java.lang.String r0 = r0.toString()
        L4d:
            r7.LIZJ = r0
            return
        L50:
            r0 = 0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl.LJIILIIL():void");
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        LIZIZ().markEffectUsed(effect);
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIIZILJ(InterfaceC1379410ltI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(this, listener, 128));
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIJJ(InterfaceC1379420ltJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(this, listener, NitaOptAB.OPEN_ALL));
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIL(InterfaceC1379400ltH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(this, listener, 126));
    }

    public final void LJFF(PanelInfoModel panelInfoModel) {
        String str;
        long jLongValue;
        List<String> url_list;
        List<EffectCategoryModel> categoryList = panelInfoModel.getCategoryList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryList, 10));
        for (EffectCategoryModel effectCategoryModel : categoryList) {
            C1379050lsi c1379050lsi = new C1379050lsi(0);
            String name = effectCategoryModel.getName();
            Intrinsics.checkNotNullParameter(name, "<set-?>");
            c1379050lsi.LIZIZ = name;
            String key = effectCategoryModel.getKey();
            Intrinsics.checkNotNullParameter(key, "<set-?>");
            c1379050lsi.LIZJ = key;
            UrlModel icon_selected = effectCategoryModel.getIcon_selected();
            if (icon_selected == null || (url_list = icon_selected.getUrl_list()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list)) == null) {
                str = "";
            }
            c1379050lsi.LIZLLL = str;
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effectCategoryModel.getId());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = -1;
            }
            c1379050lsi.LIZ = jLongValue;
            c1379050lsi.LJ = Intrinsics.areEqual(effectCategoryModel.getName(), "热门");
            arrayList.add(c1379050lsi);
        }
        this.LIZIZ = arrayList;
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIJJLI(InterfaceC1379410ltI listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(this, listener, 125));
    }

    public final void LIZ(String str, final InterfaceC1380640lvH interfaceC1380640lvH) {
        ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRepository.kt, fetchPanelFromServer, sticker load, 从服务端获取贴纸Tab数据");
        LIZIZ().fetchPanelInfo(str, false, "", 0, 0, new IFetchPanelInfoListener() { // from class: X.0lvE
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(ExceptionResult exceptionResult) {
                InterfaceC1380640lvH interfaceC1380640lvH2 = interfaceC1380640lvH;
                if (interfaceC1380640lvH2 != null) {
                    interfaceC1380640lvH2.onFail();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                PanelInfoModel panelInfoModel2 = panelInfoModel;
                if (interfaceC1380640lvH != null) {
                    if (panelInfoModel2 != null && (!panelInfoModel2.getCategoryList().isEmpty())) {
                        this.LJFF(panelInfoModel2);
                        interfaceC1380640lvH.onSuccess(this.LIZIZ);
                    } else {
                        interfaceC1380640lvH.onFail();
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIILL(String stickerId, InterfaceC1380650lvI listener) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadExtensionKt.LIZIZ(new ALambdaS157S1200000_29(this, stickerId, listener, 2));
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIILLIIL(final String panel, final InterfaceC1380640lvH listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRepository.kt, fetchPanelInfo, sticker load, 获取贴纸面板数据");
        LIZIZ().checkPanelIsUpdate(panel, new ICheckChannelListener() { // from class: X.0lvG
            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelFailed(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelSuccess(boolean z) {
                if (z) {
                    this.LIZ(panel, listener);
                    return;
                }
                EffectManager effectManagerLIZIZ = this.LIZIZ();
                final String str = panel;
                final InfoStickerRepositoryImpl infoStickerRepositoryImpl = this;
                final InterfaceC1380640lvH interfaceC1380640lvH = listener;
                effectManagerLIZIZ.fetchPanelInfoFromCache(str, false, "", 0, 0, new IFetchPanelInfoListener() { // from class: X.0lvF
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        infoStickerRepositoryImpl.LIZ(str, interfaceC1380640lvH);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(PanelInfoModel panelInfoModel) {
                        PanelInfoModel panelInfoModel2 = panelInfoModel;
                        if (panelInfoModel2 != null && (!panelInfoModel2.getCategoryList().isEmpty())) {
                            infoStickerRepositoryImpl.LJFF(panelInfoModel2);
                            interfaceC1380640lvH.onSuccess(infoStickerRepositoryImpl.LIZIZ);
                        } else {
                            infoStickerRepositoryImpl.LIZ(str, interfaceC1380640lvH);
                        }
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC1379250lt2
    public final void li(String effectId, final IFetchEffectListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRepository.kt, fetchEffect, sticker load, 下载贴纸");
        LIZIZ().fetchEffect(effectId, new IFetchEffectListener() { // from class: X.0G3J
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                listener.onStart(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                listener.onSuccess(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                listener.onFail(effect, e);
            }
        });
    }

    @Override // X.InterfaceC1379250lt2
    public final void xc(InterfaceC1379040lsh listener, InfoStickerEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRepository.kt, fetchInfoStickerEffect, sticker load, 下载单个特效资源，将获取到的资源解压");
        EffectPlatform effectPlatform = LIZIZ().getEffectPlatform();
        if (effectPlatform != null) {
            effectPlatform.LIZLLL(listener, effect);
        }
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIILJJIL(int i, IEffectPlatformBaseListener<InfoStickerListResponse> iEffectPlatformBaseListener) {
        String str;
        C731250SfY uploadFrameResult = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().getUploadFrameResult(new C0SHE(null, null, null, null, 255));
        if (uploadFrameResult == null || (str = uploadFrameResult.LIZ) == null) {
            str = "";
        }
        EffectPlatform effectPlatform = LIZIZ().getEffectPlatform();
        if (effectPlatform != null) {
            effectPlatform.LJJI(2, "", str, null, Integer.valueOf(i), null, iEffectPlatformBaseListener);
        }
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIJ(String keyWord, int i, IEffectPlatformBaseListener<InfoStickerListResponse> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        EffectPlatform effectPlatform = LIZIZ().getEffectPlatform();
        if (effectPlatform != null) {
            effectPlatform.LJJII("", "", keyWord, null, Integer.valueOf(i), iEffectPlatformBaseListener);
        }
    }

    public final void LJI(final String imagePath, final int i, final int i2, final InterfaceC1382770lyi listener) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        UploaderService uploaderService = new UploaderService(1);
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("upload_sticker", "true");
        Futures.addCallback(uploaderService.LIZLLL(linkedHashMap), new FutureCallback<Object>() { // from class: X.0lyj
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                listener.onFail();
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(Object obj) {
                UploadStickerConfig uploadStickerConfig;
                if ((obj instanceof UploadAuthKeyConfig) && (uploadStickerConfig = ((UploadAuthKeyConfig) obj).e) != null) {
                    Intrinsics.checkNotNull(uploadStickerConfig);
                    BDUploadUtil.setEnableNativeLog(Boolean.FALSE);
                    int i3 = C1396410mKi.LIZ;
                    final BDImageUploader bDImageUploader = new BDImageUploader();
                    bDImageUploader.setTopAccessKey(uploadStickerConfig.b);
                    bDImageUploader.setTopSecretKey(uploadStickerConfig.c);
                    bDImageUploader.setTopSessionToken(uploadStickerConfig.a);
                    bDImageUploader.setSpaceName(uploadStickerConfig.f);
                    bDImageUploader.setUploadDomain(uploadStickerConfig.g);
                    bDImageUploader.setFileRetryCount(1);
                    bDImageUploader.setSliceThreshold(UserPublishActiveness.INVALID_VALUE);
                    C21442218oz.LIZ(bDImageUploader);
                    bDImageUploader.setFilePath(1, new String[]{imagePath});
                    final InfoStickerRepositoryImpl infoStickerRepositoryImpl = this;
                    final int i4 = i;
                    final int i5 = i2;
                    final InterfaceC1382770lyi interfaceC1382770lyi = listener;
                    bDImageUploader.setListener(new BDImageUploaderListener() { // from class: X.0lyf
                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final void onLog(int i6, int i7, String str) {
                        }

                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final int imageUploadCheckNetState(int i6, int i7) {
                            return DownloadUtils.isNetworkConnected(C765500Tth.LIZIZ()) ? 1 : 0;
                        }

                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final void onNotify(int i6, long j, BDImageInfo bDImageInfo) {
                            String str;
                            if (i6 != 0) {
                                if (i6 != 6) {
                                    if (i6 == 7) {
                                        interfaceC1382770lyi.onFail();
                                        return;
                                    }
                                    return;
                                }
                                bDImageUploader.close();
                                UploadCustomStickerApi uploadCustomStickerApi = (UploadCustomStickerApi) infoStickerRepositoryImpl.LJFF.getValue();
                                if (bDImageInfo == null || (str = bDImageInfo.mImageTosKey) == null) {
                                    str = "";
                                }
                                Observable<UploadStickerResponse> observableObserveOn = uploadCustomStickerApi.uploadCustomSticker(str, i4, i5).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                                final InterfaceC1382770lyi interfaceC1382770lyi2 = interfaceC1382770lyi;
                                observableObserveOn.subscribe(new Observer<UploadStickerResponse>() { // from class: X.0lyh
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        interfaceC1382770lyi2.onFail();
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(UploadStickerResponse uploadStickerResponse) {
                                        UploadStickerResponse sticker = uploadStickerResponse;
                                        Intrinsics.checkNotNullParameter(sticker, "sticker");
                                        interfaceC1382770lyi2.LIZ(sticker);
                                    }
                                });
                                return;
                            }
                            C1374160lkp.LIZJ();
                        }
                    });
                    bDImageUploader.start();
                }
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1379250lt2
    public final void LJIJI(final String panel, final String category, final int i, final int i2, String imageUri, String creationId, final C0G1A listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("image_uri", imageUri);
        linkedHashMap.put("creation_id", creationId);
        if (Intrinsics.areEqual(category, "hot")) {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRepository.kt, loadInfoStickers, fetch hot sticker");
            LIZIZ().fetchCategoryEffect(panel, category, 75, i, i2, "", linkedHashMap, new IFetchCategoryEffectListener() { // from class: X.0G4q
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                public final void onFail(ExceptionResult exceptionResult) {
                    int errorCode;
                    String msg;
                    C0G1A c0g1a = listener;
                    if (exceptionResult != null) {
                        errorCode = exceptionResult.getErrorCode();
                        msg = exceptionResult.getMsg();
                        if (msg == null) {
                        }
                        c0g1a.onFail(errorCode, msg);
                    }
                    errorCode = 0;
                    msg = "";
                    c0g1a.onFail(errorCode, msg);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r6v0, types: [X.0G1A] */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    int cursor;
                    boolean hasMore;
                    ?? EmptyList;
                    List<Effect> effects;
                    CategoryPageModel categoryPageModel2 = categoryPageModel;
                    if (categoryPageModel2 != null) {
                        ?? r6 = listener;
                        CategoryEffectModel categoryEffects = categoryPageModel2.getCategoryEffects();
                        int sortingPosition = 0;
                        if (categoryEffects != null) {
                            cursor = categoryEffects.getCursor();
                        } else {
                            cursor = 0;
                        }
                        CategoryEffectModel categoryEffects2 = categoryPageModel2.getCategoryEffects();
                        if (categoryEffects2 != null) {
                            sortingPosition = categoryEffects2.getSortingPosition();
                        }
                        CategoryEffectModel categoryEffects3 = categoryPageModel2.getCategoryEffects();
                        if (categoryEffects3 != null) {
                            hasMore = categoryEffects3.getHasMore();
                        } else {
                            hasMore = true;
                        }
                        CategoryEffectModel categoryEffects4 = categoryPageModel2.getCategoryEffects();
                        if (categoryEffects4 != null && (effects = categoryEffects4.getEffects()) != null) {
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects, 10));
                            Iterator it = effects.iterator();
                            while (it.hasNext()) {
                                EmptyList.add(C1379790ltu.LIZIZ((Effect) it.next()));
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        r6.LIZ(EmptyList, cursor, hasMore, sortingPosition);
                    }
                }
            });
        } else {
            if (Intrinsics.areEqual(category, "zaizai")) {
                ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRepository.kt, loadInfoStickers, fetch zaizai sticker");
                EffectPlatform effectPlatform = LIZIZ().getEffectPlatform();
                if (effectPlatform == null) {
                    return;
                }
                effectPlatform.LJJI(4, creationId, "", 75, Integer.valueOf(i), "zaizai", new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0G19
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
                        int iIntValue;
                        boolean zBooleanValue;
                        InfoStickerListResponse response = infoStickerListResponse;
                        Intrinsics.checkNotNullParameter(response, "response");
                        InfoStickerListModel data = response.getData();
                        if (data != null) {
                            C0G1A c0g1a = listener;
                            List<InfoStickerEffect> sticker_list = data.getSticker_list();
                            if (sticker_list == null) {
                                sticker_list = CollectionsKt__CollectionsKt.emptyList();
                            }
                            Integer cursor = data.getCursor();
                            if (cursor != null) {
                                iIntValue = cursor.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            Boolean has_more = data.getHas_more();
                            if (has_more != null) {
                                zBooleanValue = has_more.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            c0g1a.LIZ(sticker_list, iIntValue, zBooleanValue, 0);
                        }
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(InfoStickerListResponse infoStickerListResponse, com.ss.ugc.effectplatform.model.ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        C0G1A c0g1a = listener;
                        int i3 = exception.LIZ;
                        String str = exception.LIZIZ;
                        if (str == null) {
                            str = "";
                        }
                        c0g1a.onFail(i3, str);
                    }
                });
                return;
            }
            ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRepository.kt, loadInfoStickers, sticker load, 从缓存中获取分页的接口");
            LIZIZ().checkCategoryIsUpdate(panel, category, new ICheckChannelListener() { // from class: X.0G4t
                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z) {
                    if (z) {
                        InfoStickerRepositoryImpl infoStickerRepositoryImpl = this;
                        infoStickerRepositoryImpl.LIZIZ().fetchCategoryEffect(panel, category, 75, i, i2, "", linkedHashMap, new C413900G4r(listener));
                        return;
                    }
                    EffectManager effectManagerLIZIZ = this.LIZIZ();
                    final String str = panel;
                    final String str2 = category;
                    final int i3 = i;
                    final int i4 = i2;
                    final C0G1A c0g1a = listener;
                    final InfoStickerRepositoryImpl infoStickerRepositoryImpl2 = this;
                    final Map<String, String> map = linkedHashMap;
                    effectManagerLIZIZ.fetchCategoryEffectFromCache(str, str2, 75, i3, i4, "", new IFetchCategoryEffectListener() { // from class: X.0G4s
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            InfoStickerRepositoryImpl infoStickerRepositoryImpl3 = infoStickerRepositoryImpl2;
                            infoStickerRepositoryImpl3.LIZIZ().fetchCategoryEffect(str, str2, 75, i3, i4, "", map, new C413900G4r(c0g1a));
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(CategoryPageModel categoryPageModel) {
                            CategoryEffectModel categoryEffects;
                            CategoryPageModel categoryPageModel2 = categoryPageModel;
                            if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null) {
                                C0G1A c0g1a2 = c0g1a;
                                List<Effect> effects = categoryEffects.getEffects();
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects, 10));
                                Iterator<T> it = effects.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(C1379790ltu.LIZIZ((Effect) it.next()));
                                }
                                c0g1a2.LIZ(arrayList, categoryEffects.getCursor(), categoryEffects.getHasMore(), categoryEffects.getSortingPosition());
                            }
                        }
                    });
                }
            });
        }
    }
}
