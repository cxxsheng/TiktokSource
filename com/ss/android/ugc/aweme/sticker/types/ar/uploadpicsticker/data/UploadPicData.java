package com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data;

import X.C676810QZw;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.sticker.PlDataBean;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class UploadPicData {
    public String LIZ;
    public String LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public EffectSdkExtra LJFF;
    public final long LJI;
    public int LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public final boolean LJIIJJI;
    public String LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;

    public final String getAlgorithmHint() {
        return this.LJIIZILJ;
    }

    public final long getDuration() {
        return this.LJI;
    }

    public final EffectSdkExtra getEffectSdkExtra() {
        return this.LJFF;
    }

    public final int getFaceNum() {
        return this.LIZJ;
    }

    public final int getHeight() {
        return this.LJIILJJIL;
    }

    public final String getId() {
        return this.LIZ;
    }

    public final String getImgPath() {
        return this.LIZIZ;
    }

    public final String getMediaSource() {
        return this.LJIIIZ;
    }

    public final int getMediaType() {
        return this.LJII;
    }

    public final String getMimeType() {
        return this.LJIILLIIL;
    }

    public final int getSelectIndex() {
        return this.LJIIJ;
    }

    public final String getStickerId() {
        return this.LJ;
    }

    public final String getUnzipPath() {
        return this.LJIIL;
    }

    public final String getUserName() {
        return this.LJIIIIZZ;
    }

    public final boolean getValid() {
        return this.LIZLLL;
    }

    public final int getWidth() {
        return this.LJIILIIL;
    }

    public final boolean isSafeChecking() {
        return this.LJIIJJI;
    }

    public final String getAlgorithmImgK() {
        return this.LJFF.getPl().getImgK();
    }

    public final List<String> getAllAlgorithmList() {
        return this.LJFF.getPl().getAlg();
    }

    public final boolean isValid() {
        return !C676810QZw.LIZ(this.LJFF.getPl().getAlg());
    }

    public UploadPicData() {
        this.LJFF = new EffectSdkExtra(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
        this.LJII = 1;
        this.LJIIIZ = "unknown";
        this.LJIIJ = -1;
    }

    public final MediaModel toMediaModel() {
        MediaModel mediaModel = new MediaModel(-1L);
        mediaModel.setFileLocalUriPath(this.LIZIZ);
        mediaModel.setFileName(this.LJIILL);
        mediaModel.setWidth(this.LJIILIIL);
        mediaModel.setHeight(this.LJIILJJIL);
        mediaModel.setDuration(this.LJI);
        mediaModel.setMimeType(this.LJIILLIIL);
        return mediaModel;
    }

    public final void setFileName(String str) {
        this.LJIILL = str;
    }

    public final void setHeight(int i) {
        this.LJIILJJIL = i;
    }

    public final void setId(String str) {
        this.LIZ = str;
    }

    public final void setImgPath(String str) {
        this.LIZIZ = str;
    }

    public final void setMediaSource(String str) {
        this.LJIIIZ = str;
    }

    public final void setMediaType(int i) {
        this.LJII = i;
    }

    public final void setMimeType(String str) {
        this.LJIILLIIL = str;
    }

    public final void setSelectIndex(int i) {
        this.LJIIJ = i;
    }

    public final void setStickerId(String str) {
        this.LJ = str;
    }

    public final void setUserName(String str) {
        this.LJIIIIZZ = str;
    }

    public final void setValid(boolean z) {
        this.LIZLLL = z;
    }

    public final void setWidth(int i) {
        this.LJIILIIL = i;
    }

    public final void setEffectSdkExtra(EffectSdkExtra effectSdkExtra) {
        Intrinsics.checkNotNullParameter(effectSdkExtra, "<set-?>");
        this.LJFF = effectSdkExtra;
    }

    public final UploadPicData parseStickerExtra(String str) {
        if (str != null) {
            try {
                this.LJIIZILJ = new JSONObject(str).optString("effect_algorithm_hint");
                return this;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.upl9.dat.upl21", "pastiex", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this;
    }

    public UploadPicData(String imgPath) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        this.LJFF = new EffectSdkExtra(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
        this.LJII = 1;
        this.LJIIIZ = "unknown";
        this.LJIIJ = -1;
        this.LIZIZ = imgPath;
    }

    public final void parseAlgorithm(String sdkExtra, String str) {
        Intrinsics.checkNotNullParameter(sdkExtra, "sdkExtra");
        if (TextUtils.isEmpty(sdkExtra)) {
            return;
        }
        try {
            Object objFromJson = CukaieManifest.LJ().fromJson(sdkExtra, EffectSdkExtra.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            this.LJFF = (EffectSdkExtra) objFromJson;
            this.LJIIL = str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.upl9.dat.upl21", "paalg", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public UploadPicData(String imgPath, long j) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        this.LJFF = new EffectSdkExtra(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
        this.LJII = 1;
        this.LJIIIZ = "unknown";
        this.LJIIJ = -1;
        this.LIZIZ = imgPath;
        this.LJI = j;
    }

    public UploadPicData(String imgPath, boolean z) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        this.LJFF = new EffectSdkExtra(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
        this.LJII = 1;
        this.LJIIIZ = "unknown";
        this.LJIIJ = -1;
        this.LIZIZ = imgPath;
        this.LJIIJJI = z;
    }

    public UploadPicData(String imgPath, String algorithmName, boolean z) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(algorithmName, "algorithmName");
        this.LJFF = new EffectSdkExtra(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
        this.LJII = 1;
        this.LJIIIZ = "unknown";
        this.LJIIJ = -1;
        this.LIZIZ = imgPath;
    }

    public UploadPicData(String imgPath, String algorithmName, int i) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(algorithmName, "algorithmName");
        this.LJFF = new EffectSdkExtra(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
        this.LJII = 1;
        this.LJIIIZ = "unknown";
        this.LJIIJ = -1;
        this.LIZIZ = imgPath;
        this.LIZJ = i;
    }
}
