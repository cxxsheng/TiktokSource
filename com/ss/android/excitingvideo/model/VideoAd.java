package com.ss.android.excitingvideo.model;

import X.AbstractC21485718w0;
import X.C21465018sf;
import X.C21470318tW;
import X.C21485518vy;
import android.text.TextUtils;
import com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask;
import com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask;
import com.bytedance.android.ad.rewarded.lynx.TemplateReadTaskFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class VideoAd extends BaseAd {
    public boolean disableNativeSendReward;
    public String drawPendantComponentUrl;
    public int duration;
    public List<String> effectPlayTrackUrl;
    public int effectivePlayTime;
    public int height;
    public int inspireTime;
    public boolean mLynxStageReward;
    public List<String> playOverTrackUrl;
    public List<String> playTrackUrl;
    public String quitText;
    public String rewardInfo;
    public ITemplateReadTask templateReadTask;
    public String videoGroupId;
    public String videoId;
    public String videoModel;
    public String videoType;
    public int width;

    public int getDuration() {
        return this.duration;
    }

    public List<String> getEffectPlayTrackUrl() {
        return this.effectPlayTrackUrl;
    }

    public int getEffectivePlayTime() {
        return this.effectivePlayTime;
    }

    public int getHeight() {
        return this.height;
    }

    public int getInspireTime() {
        return this.inspireTime;
    }

    public List<String> getPlayOverTrackUrl() {
        return this.playOverTrackUrl;
    }

    public List<String> getPlayTrackUrl() {
        return this.playTrackUrl;
    }

    public String getQuitText() {
        return this.quitText;
    }

    public String getRewardInfo() {
        return this.rewardInfo;
    }

    public String getVideoGroupId() {
        return this.videoGroupId;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoModel() {
        return this.videoModel;
    }

    public String getVideoType() {
        return this.videoType;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isDisableNativeSendReward() {
        return this.disableNativeSendReward;
    }

    public boolean isLynxStageReward() {
        return this.mLynxStageReward;
    }

    public boolean isStageRewardAd() {
        return this.mStageRewardAd;
    }

    public boolean isOptionalRewardType() {
        if (this.mSelectDisplayType > 0) {
            return true;
        }
        return false;
    }

    public void ensureInspireTimeUnderVideoDuration() {
        int i = this.duration;
        if (i > 0 && this.inspireTime > i) {
            this.inspireTime = i;
        }
    }

    public boolean isLandingPageOnlyType() {
        if (this.mInspireType == 5) {
            return true;
        }
        return false;
    }

    public boolean isMultiRewardType() {
        if (this.mInspireType == 4) {
            return true;
        }
        return false;
    }

    public void releaseTemplateReadTask() {
        ITemplateReadTask iTemplateReadTask = this.templateReadTask;
        if (iTemplateReadTask != null) {
            iTemplateReadTask.cancel();
            this.templateReadTask = null;
        }
    }

    public VideoAd() {
        this.playTrackUrl = new ArrayList();
        this.playOverTrackUrl = new ArrayList();
        this.effectPlayTrackUrl = new ArrayList();
        this.disableNativeSendReward = false;
    }

    public boolean isHorizonVideo() {
        int i;
        int i2 = this.width;
        if (i2 > 0 && (i = this.height) > 0 && (i2 * 1.0f) / i >= 1.0f) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.excitingvideo.model.BaseAd
    public boolean isImageValid() {
        if (getSdkAbTestParams() != null && getSdkAbTestParams().LIZ()) {
            return true;
        }
        return super.isImageValid();
    }

    @Override // com.ss.android.excitingvideo.model.BaseAd
    public boolean isWebValid() {
        if (getSdkAbTestParams() != null && getSdkAbTestParams().LIZIZ() && isDynamicAd()) {
            return true;
        }
        return super.isWebValid();
    }

    private boolean isVideoValid() {
        if (!isDynamicAd() && TextUtils.isEmpty(this.videoId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getId());
            sb.append("VideoAd is not dynamic and vid is empty.");
            RewardLogUtils.error(StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    @Override // com.ss.android.excitingvideo.model.BaseAd
    public boolean isValid() {
        if (isIdValid() && isWebValid() && isAppValid() && isImageValid() && isVideoValid()) {
            return true;
        }
        return false;
    }

    public ITemplateReadTask getTemplateReadTask() {
        StyleInfo styleInfo;
        SdkAbTestParams sdkAbTestParams;
        boolean z;
        C21465018sf c21465018sfLJJIIJ;
        if (this.templateReadTask == null) {
            TemplateReadTaskFactory.INSTANCE.getClass();
            AdMeta adMeta = getAdMeta();
            ITemplateReadTask c21470318tW = null;
            if (adMeta != null) {
                styleInfo = adMeta.getStyleInfo();
            } else {
                styleInfo = null;
            }
            ExcitingAdParamsModel adParamsModel = getAdParamsModel();
            if ((adParamsModel != null && adParamsModel.isDisableTemplateCache()) || ((sdkAbTestParams = getSdkAbTestParams()) != null && sdkAbTestParams.getDisableTemplateMemoryCache())) {
                z = true;
            } else {
                z = false;
            }
            if (styleInfo != null) {
                SdkAbTestParams sdkAbTestParams2 = getSdkAbTestParams();
                if (sdkAbTestParams2 != null && (c21465018sfLJJIIJ = sdkAbTestParams2.LJJIIJ()) != null && c21465018sfLJJIIJ.LIZJ()) {
                    c21470318tW = new ForestTemplateReadTask(this, styleInfo, z);
                } else {
                    c21470318tW = new C21470318tW(this, styleInfo, z);
                }
            }
            this.templateReadTask = c21470318tW;
        }
        return this.templateReadTask;
    }

    public void setDisableNativeSendReward(boolean z) {
        this.disableNativeSendReward = z;
    }

    public void setLynxStageReward(boolean z) {
        this.mLynxStageReward = z;
    }

    public VideoAd(JSONObject jSONObject) {
        super(jSONObject);
        this.playTrackUrl = new ArrayList();
        this.playOverTrackUrl = new ArrayList();
        this.effectPlayTrackUrl = new ArrayList();
        this.disableNativeSendReward = false;
        C21485518vy c21485518vy = this.adParser;
        if (c21485518vy != null) {
            c21485518vy.LIZ(new AbstractC21485718w0<VideoAd>(this) { // from class: X.18w5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "ad");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC21485718w0
                public final void LIZ(C21485818w1 model) {
                    C21486618w9 c21486618w9LIZ;
                    Intrinsics.checkNotNullParameter(model, "model");
                    C21487318wG c21487318wGLIZ = model.LIZ();
                    if (c21487318wGLIZ != null && (c21486618w9LIZ = c21487318wGLIZ.LIZ()) != null) {
                        C21486918wC c21486918wCLJJIL = c21486618w9LIZ.LJJIL();
                        if (c21486918wCLJJIL != null) {
                            ((BaseAd) this.LIZ).mInspireType = c21486918wCLJJIL.LIZIZ();
                            ((VideoAd) this.LIZ).quitText = c21486918wCLJJIL.LIZLLL();
                            ((VideoAd) this.LIZ).rewardInfo = c21486918wCLJJIL.LJFF();
                            ((VideoAd) this.LIZ).inspireTime = c21486918wCLJJIL.LIZ();
                        }
                        C21486418w7 c21486418w7LJJIIZI = c21486618w9LIZ.LJJIIZI();
                        if (c21486418w7LJJIIZI != null) {
                            ((VideoAd) this.LIZ).videoId = c21486418w7LJJIIZI.LJIIIZ();
                            ((VideoAd) this.LIZ).videoGroupId = c21486418w7LJJIIZI.LJIIIIZZ();
                            ((VideoAd) this.LIZ).videoModel = c21486418w7LJJIIZI.LJIIJ();
                            ((VideoAd) this.LIZ).effectivePlayTime = c21486418w7LJJIIZI.LIZLLL() / 1000;
                            ((VideoAd) this.LIZ).videoType = c21486418w7LJJIIZI.LJIIJJI();
                            ((VideoAd) this.LIZ).duration = c21486418w7LJJIIZI.LIZIZ() / 1000;
                            ((VideoAd) this.LIZ).width = c21486418w7LJJIIZI.LJIIL();
                            ((VideoAd) this.LIZ).height = c21486418w7LJJIIZI.LJ();
                            List<String> list = ((VideoAd) this.LIZ).playTrackUrl;
                            List<String> listLJII = c21486418w7LJJIIZI.LJII();
                            if (listLJII == null) {
                                listLJII = CollectionsKt__CollectionsKt.emptyList();
                            }
                            list.addAll(listLJII);
                            List<String> list2 = ((VideoAd) this.LIZ).playOverTrackUrl;
                            List<String> listLJI = c21486418w7LJJIIZI.LJI();
                            if (listLJI == null) {
                                listLJI = CollectionsKt__CollectionsKt.emptyList();
                            }
                            list2.addAll(listLJI);
                            List<String> list3 = ((VideoAd) this.LIZ).effectPlayTrackUrl;
                            List<String> listLIZJ = c21486418w7LJJIIZI.LIZJ();
                            if (listLIZJ == null) {
                                listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                            }
                            list3.addAll(listLIZJ);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC21485718w0
                public final void LIZJ(C21486718wA model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    ((VideoAd) this.LIZ).quitText = model.LJJJJJL();
                    C21486418w7 c21486418w7LJJIIZI = model.LJJIIZI();
                    if (c21486418w7LJJIIZI != null) {
                        ((VideoAd) this.LIZ).videoId = c21486418w7LJJIIZI.LJIIIZ();
                        ((VideoAd) this.LIZ).videoGroupId = c21486418w7LJJIIZI.LJIIIIZZ();
                        ((VideoAd) this.LIZ).videoModel = c21486418w7LJJIIZI.LJIIJ();
                        ((VideoAd) this.LIZ).effectivePlayTime = c21486418w7LJJIIZI.LIZLLL();
                        ((VideoAd) this.LIZ).videoType = c21486418w7LJJIIZI.LJIIJJI();
                        ((VideoAd) this.LIZ).duration = c21486418w7LJJIIZI.LIZIZ();
                        ((VideoAd) this.LIZ).width = c21486418w7LJJIIZI.LJIIL();
                        ((VideoAd) this.LIZ).height = c21486418w7LJJIIZI.LJ();
                        List<String> list = ((VideoAd) this.LIZ).playTrackUrl;
                        List<String> listLJII = c21486418w7LJJIIZI.LJII();
                        if (listLJII == null) {
                            listLJII = CollectionsKt__CollectionsKt.emptyList();
                        }
                        list.addAll(listLJII);
                        List<String> list2 = ((VideoAd) this.LIZ).playOverTrackUrl;
                        List<String> listLJI = c21486418w7LJJIIZI.LJI();
                        if (listLJI == null) {
                            listLJI = CollectionsKt__CollectionsKt.emptyList();
                        }
                        list2.addAll(listLJI);
                        List<String> list3 = ((VideoAd) this.LIZ).effectPlayTrackUrl;
                        List<String> listLIZJ = c21486418w7LJJIIZI.LIZJ();
                        if (listLIZJ == null) {
                            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                        }
                        list3.addAll(listLIZJ);
                        ((VideoAd) this.LIZ).inspireTime = c21486418w7LJJIIZI.LJFF();
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00cc A[PHI: r3
                  0x00cc: PHI (r3v5 X.18w7) = (r3v3 X.18w7), (r3v6 X.18w7) binds: [B:39:0x00ca, B:36:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractC21485718w0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(X.C21485918w2 r14) {
                    /*
                        Method dump skipped, instructions count: 609
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21486218w5.LIZIZ(X.18w2):void");
                }
            });
        }
    }
}
