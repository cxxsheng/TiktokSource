package com.ss.android.ugc.aweme.tools.mvtemplate.action;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.mv.CutSameMobForOffline;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class XiguaEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final ShortVideoContext LIZIZ;
    public final RecordConfig LIZJ;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        Object objCreateFailure;
        CharSequence charSequence;
        CharSequence charSequence2;
        String str = "";
        if (this.LIZ.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.LIZJ.getExtraInfo());
            objCreateFailure = new Triple(Integer.valueOf(jSONObject.optInt("incentive_user", -1)), jSONObject.optString("xigua_uid", ""), jSONObject.optString("douyin_uid", ""));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.act1.xig4", "talb", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            Triple triple = (Triple) objCreateFailure;
            if (((Number) triple.getFirst()).intValue() == -1 || (charSequence = (CharSequence) triple.getSecond()) == null || charSequence.length() == 0 || (charSequence2 = (CharSequence) triple.getThird()) == null || charSequence2.length() == 0) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110524, this.LIZ);
                return;
            }
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110524, this.LIZ);
            return;
        }
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 1015));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        } else {
            C681840Qi3 c681840Qi3 = new C681840Qi3(11);
            c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_VIDEO);
            c681840Qi3.LJIILLIIL(UGCMonitor.TYPE_VIDEO);
            c681840Qi3.LJFF(1, 1);
            c681840Qi3.LJIIIIZZ(false);
            c681840Qi3.LJIIIZ(true);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            String extraInfo = this.LIZJ.getExtraInfo();
            if (extraInfo == null) {
                extraInfo = "";
            }
            bundleLIZLLL.putString("key_extra_string_info", extraInfo);
            bundleLIZLLL.putParcelable("key_short_video_context", this.LIZIZ);
            String mvpTabName = this.LIZJ.getMvpTabName();
            if (mvpTabName == null) {
                mvpTabName = "";
            }
            bundleLIZLLL.putString("tab_name", mvpTabName);
            String enterFrom = this.LIZJ.getEnterFrom();
            if (enterFrom != null) {
                str = enterFrom;
            }
            bundleLIZLLL.putString("enter_from", str);
            C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(this.LIZ, bundleLIZLLL);
        }
        CreativeMonitorExperiment.LJI("micro_app_enter_video_select_page", this.LIZJ.getExtraInfo(), new ALambdaS893S0100000_9(this, 1012));
        CutSameMobForOffline.LIZ(new ALambdaS840S0100000_9(this, 497));
    }

    public XiguaEnterAlbumAction(Activity context, ShortVideoContext shortVideoContext, RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = config;
    }
}
