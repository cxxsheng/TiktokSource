package com.ss.android.ugc.aweme.trends.tool;

import X.C1281390jLC;
import X.C1337940koP;
import X.C2252381Cz3;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS22S1100100_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TrendsDetailBottomController {
    public final FragmentActivity LIZ;
    public final TrendsDetailActivityPageData LIZIZ;
    public final ViewModelProvider LIZJ;
    public final TrendsDetailDownloadHelper LIZLLL;
    public long LJ;
    public String LJFF;
    public List<String> LJI;
    public Music LJII;
    public InteractStickerStruct LJIIIIZZ;
    public boolean LJIIIZ;
    public Boolean LJIIJ;
    public Map<String, String> LJIIJJI;

    public final TrendsDetail LIZLLL() {
        MutableLiveData<TrendsDetail> mutableLiveData;
        try {
            TrendsDetailViewModel trendsDetailViewModel = (TrendsDetailViewModel) this.LIZJ.get(TrendsDetailViewModel.class);
            if (trendsDetailViewModel != null && (mutableLiveData = trendsDetailViewModel.b) != null) {
                return mutableLiveData.getValue();
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.too1.tre6", "gtre1detvmod", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public final Effect LIZJ() {
        IEffectFetchService effectFetchService;
        Object next;
        List<? extends Effect> list = this.LIZLLL.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Effect) next).getEffectId(), this.LJFF)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Effect effect = (Effect) next;
            if (effect != null) {
                return effect;
            }
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (effectFetchService = orNull.getEffectFetchService()) == null) {
            return null;
        }
        return effectFetchService.getEffect(this.LJFF);
    }

    public final void LJFF() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            iExternalService.monitorService().providePerfStepMonitor().pathStart("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(494));
            IComposerService.DefaultImpls.startCamera$default(iExternalService.composerService(), this.LIZ, CreationDslKt.camera(AFLambdaS386S0000000_28.get$arr$(211)), CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(904)), null, CreationDslKt.bizData(new ALambdaS912S0100000_28(this, 621)), null, null, null, null, null, 808, null);
        }
    }

    public final boolean LIZ(String str) {
        String awemeId;
        if (!TrendsDetailUtils.LJI(str)) {
            return false;
        }
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = C2252381Cz3.LIZIZ.LJ();
        TrendsDetailActivityPageData trendsDetailActivityPageData = this.LIZIZ;
        if (trendsDetailActivityPageData != null) {
            awemeId = trendsDetailActivityPageData.getAwemeId();
        } else {
            awemeId = null;
        }
        return iSocialCameraFollowShootServiceLJ.LIZ(awemeId, str, ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL);
    }

    public final void LJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LJ < 1000) {
            return;
        }
        C1281390jLC c1281390jLC = new C1281390jLC("trends_detail_page", "shootSameWithNative", "玩法详情页");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS22S1100100_28(this, jCurrentTimeMillis, creationId, 3));
    }

    public final void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (LIZ(schema)) {
            C2252381Cz3.LIZIZ.LIZLLL().LJI(this.LIZ, schema, new SocialCameraConfig(SocialCameraCreationType.FOLLOW_SHOOT, SocialCameraFeatureType.FOLLOW_SHOOT, SocialCameraFlowType.FOLLOW_SHOOT));
            return;
        }
        ToolsLogUtil.d(C1337940koP.LIZIZ, "TrendsDetailBottomController:doSchemaAction");
        C1281390jLC c1281390jLC = new C1281390jLC("trends_detail_page", "doSchemaAction", "玩法详情页");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS153S1100000_28(this, schema, 22));
    }

    public TrendsDetailBottomController(FragmentActivity activity, TrendsDetailActivityPageData trendsDetailActivityPageData, ViewModelProvider viewModelProvider, TrendsDetailDownloadHelper downloadHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(downloadHelper, "downloadHelper");
        this.LIZ = activity;
        this.LIZIZ = trendsDetailActivityPageData;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = downloadHelper;
    }
}
