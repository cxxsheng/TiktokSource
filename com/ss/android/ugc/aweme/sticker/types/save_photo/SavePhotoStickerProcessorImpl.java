package com.ss.android.ugc.aweme.sticker.types.save_photo;

import X.C420520GUd;
import X.C521180KPh;
import X.C522300KTp;
import X.InterfaceC687550QrG;
import X.InterfaceC699940RQv;
import Y.AObjectS150S0100000_12;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class SavePhotoStickerProcessorImpl implements InterfaceC699940RQv {
    public final IEffectController LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final ShortVideoContext LIZJ;
    public List<String> LIZLLL;
    public Effect LJ;
    public Context LJFF;

    @Override // X.InterfaceC699940RQv
    public final void LIZ(String str) {
        this.LIZIZ.zE(str);
    }

    @Override // X.InterfaceC699940RQv
    public final void LIZIZ(Context context, Effect effect) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (effect != null) {
            List<String> list = this.LIZLLL;
            if (list != null && !list.isEmpty()) {
                String str = C420520GUd.LIZ;
                String strLIZIZ = C420520GUd.LIZIZ(this.LIZJ.F, effect.getEffectId());
                List<String> list2 = this.LIZLLL;
                Intrinsics.checkNotNull(list2);
                C521180KPh.LIZ(context, strLIZIZ, effect, list2, AFLambdaS365S0000000_12.get$arr$(815));
                return;
            }
            this.LJFF = context;
            this.LJ = effect;
        }
    }

    @Override // X.InterfaceC699940RQv
    public final void LIZJ(String str, boolean z) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (FileUtils.LJIIIZ(new File(C420520GUd.LIZ)) >= 10) {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "getChildFileCountSafely", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String str3 = C420520GUd.LIZ;
        ShortVideoSegments shortVideoSegmentsLJI = this.LIZJ.LJI();
        if (shortVideoSegmentsLJI != null) {
            str2 = shortVideoSegmentsLJI.segmentBeginTime;
        } else {
            str2 = null;
        }
        String strLIZIZ = new C522300KTp(str3, str2, str).LIZIZ();
        this.LIZIZ.zn(new File(strLIZIZ).getParentFile().getPath(), strLIZIZ, z);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SavePhotoStickerProcessorImpl$saveCapturedPhoto$1(this, str, strLIZIZ, null), 2, null);
    }

    public SavePhotoStickerProcessorImpl(IEffectController effectProcessor, InterfaceC687550QrG cameraApi, ShortVideoContext shortVideoContext, LifecycleOwner lifecycleOwner, LiveData<List<String>> urlPrefixLiveData) {
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(urlPrefixLiveData, "urlPrefixLiveData");
        this.LIZ = effectProcessor;
        this.LIZIZ = cameraApi;
        this.LIZJ = shortVideoContext;
        urlPrefixLiveData.observe(lifecycleOwner, new AObjectS150S0100000_12(this, 8));
    }
}
