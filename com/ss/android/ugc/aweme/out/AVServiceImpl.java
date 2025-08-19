package com.ss.android.ugc.aweme.out;

import X.C0S6W;
import X.C0SYG;
import X.C0T36;
import X.C0TQ4;
import X.C1371380lgL;
import X.C1FEY;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2318591FiY;
import X.C385001Uv;
import X.C526550KeA;
import X.C681260Qh7;
import X.C699860RQn;
import X.C756220Tej;
import X.C760360TlP;
import X.C760390TlS;
import X.C765340TtR;
import X.C765350TtS;
import X.InterfaceC427000Ghz;
import X.InterfaceC526590KeE;
import X.InterfaceC751460TSz;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.librarian.Librarian;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.mediachoose.IVideoLegalCheckerAndToastServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.AVPublishServiceImpl;
import com.ss.android.ugc.aweme.services.AVSettingsServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.IInternalAVService;
import com.ss.android.ugc.aweme.services.ISDKService;
import com.ss.android.ugc.aweme.services.SDKServiceImpl;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.filter.IFilterService;
import com.ss.android.ugc.aweme.services.mediachoose.IVideoLegalCheckerAndToastService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.services.video.IVideoCoverService;
import com.ss.android.ugc.aweme.services.video.VideoCoverServiceImpl;
import com.ss.android.ugc.aweme.services.video.VideoExposureData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class AVServiceImpl implements IInternalAVService {
    public static volatile AVServiceImpl LIZLLL;
    public final C0SYG LIZ = new C0SYG();
    public SDKServiceImpl LIZIZ;
    public VideoCoverServiceImpl LIZJ;

    public static AVServiceImpl LIZJ() {
        if (LIZLLL == null) {
            synchronized (AVServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AVServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.IInternalAVService
    public final InterfaceC751460TSz draftBoxService() {
        return C0TQ4.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IInternalAVService
    public final InterfaceC427000Ghz draftService() {
        return DraftServiceOld.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final IFilterService getFilterService() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final String shortVideoDir() {
        return C1FEY.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final IAVSettingsService avSettingsService() {
        return AVSettingsServiceImpl.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final IEffectService effectService() {
        return EffectService.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final CreativeRecommendMobModel getCurRecommendMobModel() {
        return C2318591FiY.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IInternalAVService
    public final InterfaceC526590KeE saveLocalService() {
        return C526550KeA.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final ISDKService getSDKService() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new SDKServiceImpl();
        }
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final IVideoCoverService videoCoverService() {
        if (this.LIZJ == null) {
            this.LIZJ = new VideoCoverServiceImpl();
        }
        return this.LIZJ;
    }

    static {
        if (!C385001Uv.LJ("ab_repo_cold_boot").LIZ("douyin_avservice_init_opt_AB", "com/ss/android/ugc/aweme/optimize/AVServiceInitOptAB", "ExpGroup2", false)) {
            Keva keva = C765350TtS.LIZ;
            TENativeLibsLoader.setLibraryHooker(C765340TtR.LIZ);
        }
    }

    public static IFoundationAVService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFoundationAVService.class, false);
        if (serviceFromMap != null) {
            return (IFoundationAVService) serviceFromMap;
        }
        return LIZJ();
    }

    public static IInternalAVService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInternalAVService.class, false);
        if (serviceFromMap != null) {
            return (IInternalAVService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.IInternalAVService
    public final C0S6W shareMsgService() {
        C760390TlS c760390TlS = C760360TlP.LIZ;
        C760360TlP c760360TlP = C760360TlP.LIZIZ;
        if (c760360TlP == null) {
            synchronized (c760390TlS) {
                c760360TlP = C760360TlP.LIZIZ;
                if (c760360TlP == null) {
                    c760360TlP = new C760360TlP();
                    C760360TlP.LIZIZ = c760360TlP;
                }
            }
        }
        return c760360TlP;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final String getDefaultFontPath() throws Resources.NotFoundException {
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f112a77);
        c0t36LJIIIIZZ.getClass();
        C1371380lgL c1371380lgLLJ = C0T36.LJ(string);
        if (c1371380lgLLJ != null) {
            return c1371380lgLLJ.LJIIJJI;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final IVideoLegalCheckerAndToastService getVideoLegalCheckerAndToastService(Context context) {
        return new IVideoLegalCheckerAndToastServiceImpl(context);
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final boolean isPublishing(boolean z) {
        return PublishScheduler.isPublishing(null, z);
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final VideoExposureData convertToExposureData(Object obj) {
        if (obj instanceof VideoPublishEditModel) {
            return VideoPublishEditModel.convertToExposureData(obj);
        }
        if (obj instanceof CreationData) {
            return CreationReviewerExtKt.LJIIIZ((CreationData) obj);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final void setLastSticker(Effect effect) {
        if (effect != null) {
            C756220Tej.LIZ(21, String.valueOf(effect.getProvider()));
            C756220Tej.LIZ(35, C699860RQn.LJII(C699860RQn.LJII(effect.getSdkExtra(), "statistic"), "tool_vesrion"));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final void loadLibrary(String str, Application application) {
        C2317371Fga.LJJIIJ.getClass();
        Librarian.LJ(application, str);
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final void fetchResourcesNeededByRequirements(String[] strArr, final IFoundationAVService.IFetchResourcesListener iFetchResourcesListener) {
        C2317371Fga.LIZLLL(true);
        DownloadableModelSupport.getInstance().fetchResourcesNeededByRequirements(strArr, new IFetchModelListener() { // from class: X.0TtK
            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onFailed(Exception exc) {
                IFoundationAVService.IFetchResourcesListener iFetchResourcesListener2 = iFetchResourcesListener;
                if (iFetchResourcesListener2 != null) {
                    iFetchResourcesListener2.onFailed(exc);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onSuccess(String[] strArr2) {
                IFoundationAVService.IFetchResourcesListener iFetchResourcesListener2 = iFetchResourcesListener;
                if (iFetchResourcesListener2 != null) {
                    iFetchResourcesListener2.onSuccess(strArr2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final void setLastStickerId(String str, String str2, int i) {
        if (i != -1) {
            C756220Tej.LIZ(i, str);
        }
        C756220Tej.LIZ(7, str);
        C756220Tej.LIZ(6, str2);
        if (i != 19) {
            if (i != 31) {
                if (i == 33) {
                    C756220Tej.LIZ(34, str2);
                    return;
                }
                return;
            }
            C756220Tej.LIZ(32, str2);
            return;
        }
        C756220Tej.LIZ(20, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final void showChangeBanMusicPublishSuccessPopwindow(FragmentActivity fragmentActivity, String str, String str2, String str3) {
        AVPublishServiceImpl.getInstance().showChangeBanMusiPublishSuccessPopwindow(fragmentActivity, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final void generatePhotoMv(FragmentActivity fragmentActivity, ObjectContainer objectContainer, ArrayList<MediaModel> arrayList, int i, boolean z, ArrayList<String> arrayList2, Intent intent) {
        C681260Qh7.LIZ(fragmentActivity, objectContainer, arrayList, i, z, arrayList2, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService
    public final void showChangeBanMusicPublishFailedPopwindow(FragmentActivity fragmentActivity, String str, String str2, String str3, EditMusicStruct editMusicStruct, EditOriginalAudioStruct editOriginalAudioStruct, int i) {
        AVPublishServiceImpl.getInstance().showChangeBanMusicPublishFailedPopwindow(fragmentActivity, str, str2, str3, editMusicStruct, editOriginalAudioStruct, i);
    }
}
