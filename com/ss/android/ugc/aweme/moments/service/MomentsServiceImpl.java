package com.ss.android.ugc.aweme.moments.service;

import X.C0GU1;
import X.C0RK2;
import X.C1339120kqJ;
import X.C1874990ymc;
import X.C1876470yp0;
import X.C1876530yp6;
import X.C1876650ypI;
import X.C1876860ypd;
import X.C1877350yqQ;
import X.C1G59;
import X.C2268221DjV;
import X.C2318591FiY;
import X.C500380Jd3;
import X.C674370QQm;
import X.InterfaceC1370090leG;
import X.InterfaceC1757270vik;
import X.InterfaceC1875480ynP;
import X.InterfaceC1876460yoz;
import X.InterfaceC1876480yp1;
import X.InterfaceC1876500yp3;
import X.InterfaceC1876540yp7;
import X.InterfaceC1876840ypb;
import X.InterfaceC765020Tsv;
import Y.ARunnableS373S0100000_37;
import android.app.Application;
import android.content.Context;
import cn.everphoto.onekey.dicomponent.OneKeyComponents;
import com.bef.effectsdk.BuildConfig;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.EffectSensitiveMemOpt;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.moments.MusicOneKeyEnterAlbumAction;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.moments.IMomentsService;
import com.ss.android.ugc.aweme.setting.SmartVideoEntrance;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MomentsServiceImpl implements IMomentsService {
    public static final Lazy<MomentsServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy((MomentsServiceImpl$Companion$INSTANCE$2) new Function0<MomentsServiceImpl>() { // from class: com.ss.android.ugc.aweme.moments.service.MomentsServiceImpl$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MomentsServiceImpl invoke() {
            return new MomentsServiceImpl();
        }
    });

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final void clean() {
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final boolean isSupportSmartVideo() {
        return SmartVideoEntrance.withSmartVideo();
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final void onRecordActivityOpen() {
        if (SmartVideoEntrance.withSmartVideo()) {
            initOneKeySDK();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final String getEffectSdkVersion() {
        InterfaceC1370090leG interfaceC1370090leGLJJZZIII;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (interfaceC1370090leGLJJZZIII = interfaceC765020TsvLIZ.LJJZZIII()) != null) {
            interfaceC1370090leGLJJZZIII.getEffectSDKVersion();
            return BuildConfig.VERSION_NAME;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final void initOneKeySDK() {
        if (C674370QQm.LIZIZ) {
            return;
        }
        Application context = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNull(context);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C1877350yqQ c1877350yqQ = new C1877350yqQ(EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null));
        C1876860ypd c1876860ypd = new C1876860ypd();
        c1876860ypd.LIZ = c1877350yqQ;
        c1876860ypd.LIZJ = c1877350yqQ;
        c1876860ypd.LIZIZ = c1877350yqQ;
        c1876860ypd.LIZLLL = c1877350yqQ;
        c1876860ypd.LJ = c1877350yqQ;
        c1876860ypd.LJFF = c1877350yqQ;
        c1876860ypd.LJI = c1877350yqQ;
        InterfaceC1875480ynP interfaceC1875480ynP = c1876860ypd.LIZ;
        Intrinsics.checkNotNull(interfaceC1875480ynP);
        InterfaceC1876460yoz interfaceC1876460yoz = c1876860ypd.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1876460yoz);
        InterfaceC1876540yp7 interfaceC1876540yp7 = c1876860ypd.LIZJ;
        InterfaceC1757270vik interfaceC1757270vik = c1876860ypd.LIZIZ;
        InterfaceC1876480yp1 interfaceC1876480yp1 = c1876860ypd.LJ;
        InterfaceC1876840ypb interfaceC1876840ypb = c1876860ypd.LJFF;
        Intrinsics.checkNotNull(interfaceC1876840ypb);
        InterfaceC1876500yp3 interfaceC1876500yp3 = c1876860ypd.LJI;
        Intrinsics.checkNotNull(interfaceC1876500yp3);
        C1876650ypI c1876650ypI = new C1876650ypI(interfaceC1875480ynP, interfaceC1876460yoz, interfaceC1876540yp7, interfaceC1757270vik, interfaceC1876480yp1, interfaceC1876840ypb, interfaceC1876500yp3);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C674370QQm.LIZIZ) {
            synchronized (C674370QQm.LIZ) {
                if (!C674370QQm.LIZIZ) {
                    if (interfaceC1876540yp7 != null) {
                        C1876530yp6.LIZ = interfaceC1876540yp7;
                    }
                    if (interfaceC1757270vik != null) {
                        C1876530yp6.LIZIZ = interfaceC1757270vik;
                    }
                    C1874990ymc.LIZ = context.getApplicationContext();
                    C1876470yp0.LIZ = interfaceC1876480yp1;
                    C1876650ypI c1876650ypI2 = OneKeyComponents.LIZ;
                    OneKeyComponents.LIZ = c1876650ypI;
                    Schedulers.io().scheduleDirect(new ARunnableS373S0100000_37(new Runnable() { // from class: X.0QQs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            OneKeyComponents.LIZ().LIZ().LIZ();
                        }
                    }, 13));
                    C674370QQm.LIZIZ = true;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final void preDownloadMomentsModel() {
        C0GU1 c0gu1LIZIZ;
        ArrayList arrayList = new ArrayList();
        if (SmartVideoEntrance.supportSmartVideo()) {
            arrayList.add("Intelligent_Template");
        }
        if (arrayList.size() <= 0) {
            return;
        }
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getSpringDowngradeService().getClass();
        if (AVServiceProxyImpl.lambda$getSpringDowngradeService$0("av_special_plus_prefetch")) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "Moments, preDownloadMomentsModel, downgrade mode, forbidden request.");
            return;
        }
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        if (StoryOptimizeSwitch.LJII()) {
            c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
        } else {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        }
        DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
        EffectManager effectManager = c0gu1LIZIZ.getEffectManager();
        Intrinsics.checkNotNull(effectManager);
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setName("Stub");
        effect.setRequirements(arrayList);
        if (!downloadableModelSupport.areRequirementsReady(effectManager, effect)) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "Moments, preDownloadMomentsModel start fetchResourcesNeed");
            if (DeviceInfo.getAvailableInternalStorageSize() / 1073741824 <= 5 || ((Boolean) EffectSensitiveMemOpt.LIZ.getValue()).booleanValue()) {
                return;
            }
            DownloadableModelSupport.getInstance().fetchResourcesNeededByRequirements(arrayList, new IFetchModelListener() { // from class: X.0yqR
                @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "Moments, preDownloadMomentsModel fetchResourcesNeed failed");
                }

                @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                public final void onSuccess(String[] requirements) {
                    Intrinsics.checkNotNullParameter(requirements, "requirements");
                    C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "Moments, preDownloadMomentsModel fetchResourcesNeed success");
                }
            });
            return;
        }
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "Moments, preDownloadMomentsModel moment's model is ready");
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final void openDebug(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "MomentsServiceImpl, openDebug method invoked");
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public final void toChoosePhoto(Context context, Music music, String musicPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        String strLIZ = C500380Jd3.LIZ();
        cameraComponentModel.I = strLIZ;
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        shortVideoContext.LJJJJZI(strLIZ);
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setShootWay("single_song");
        editReportModel.setEnterMethodAlbum("click_smart_mv");
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        shortVideoContext.f12357Y = editReportModel;
        MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
        musicModelConvertToMusicModel.setLocalPath(musicPath);
        C0RK2 c0rk2 = C0RK2.LIZ;
        Intrinsics.checkNotNull(musicModelConvertToMusicModel);
        MusicOneKeyEnterAlbumAction musicOneKeyEnterAlbumAction = new MusicOneKeyEnterAlbumAction(context, shortVideoContext, musicModelConvertToMusicModel);
        c0rk2.getClass();
        musicOneKeyEnterAlbumAction.LIZ();
    }
}
