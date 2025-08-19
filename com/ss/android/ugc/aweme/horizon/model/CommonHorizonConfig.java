package com.ss.android.ugc.aweme.horizon.model;

import X.C158600cP;
import X.C1659240tAd;
import X.C21629519e6;
import X.C3114012n;
import android.graphics.Bitmap;
import com.bytedance.android.horizon.base.model.HorizonConfig;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosBreakUpVHAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosBreakUpVHConfig;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosFpsOptAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosFpsOptConfig;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS46S0001000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonHorizonConfig extends HorizonConfig {
    public static final CommonHorizonConfig LJJL = new CommonHorizonConfig();
    public HorizonEnterFrom LJJJ;
    public boolean LJJJI;
    public boolean LJJJIL;
    public final Lazy LJJJJ;
    public boolean LJJJJI;
    public boolean LJJJJIZL;
    public Integer LJJJJJ;
    public PlayMobType LJJJJJL;
    public boolean LJJJJL;
    public C1659240tAd LJJJJLI;
    public boolean LJJJJLL;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public boolean LJJJLZIJ;
    public boolean LJJJZ;

    public static final class Builder {
        public final CommonHorizonConfig config = new CommonHorizonConfig();

        public final CommonHorizonConfig build() {
            appendCommonConfig();
            return this.config;
        }

        private final void appendCommonConfig() {
            boolean z = C3114012n.LIZ;
            optUserDrag(C3114012n.LIZ);
            this.config.LIZ(new ALambdaS917S0100000_33(this, 319));
            this.config.LIZIZ(new ALambdaS917S0100000_33(this, 320));
            PhotosFpsOptConfig photosFpsOptConfig = PhotosFpsOptAB.LIZ;
            long j = PhotosFpsOptAB.LJ;
            if (j > 0) {
                setScrollMinGapMS(j);
            }
            CommonHorizonConfig commonHorizonConfig = this.config;
            boolean z2 = C158600cP.LIZ;
            commonHorizonConfig.LJJIZ = C158600cP.LIZ;
        }

        public final Builder adapterBackGroundColorByBitmap(boolean z) {
            this.config.LJJJJL = z;
            return this;
        }

        public final Builder autoPlay(boolean z) {
            this.config.LJII = z;
            return this;
        }

        public final Builder clipPlayDuration(long j) {
            this.config.LJIIL = j;
            return this;
        }

        public final Builder closeImgPreload(boolean z) {
            this.config.LJJJLZIJ = z;
            return this;
        }

        public final Builder disableTouch(boolean z) {
            this.config.LJJII = z;
            return this;
        }

        public final Builder dragEnabled(boolean z) {
            this.config.LJIIIIZZ = z;
            return this;
        }

        public final Builder enableInnerPinch(boolean z) {
            this.config.LJJJLL = z;
            return this;
        }

        public final Builder enableLoopPlay(boolean z) {
            this.config.LJIJI = z;
            return this;
        }

        public final Builder enableProgressBarSwitch(boolean z) {
            this.config.LJJJJZ = z;
            return this;
        }

        public final Builder enterForceMobSlide(boolean z) {
            this.config.LJJJJIZL = z;
            return this;
        }

        public final Builder importantForAccessibility(int i) {
            this.config.LJIL = i;
            return this;
        }

        public final Builder initPosition(int i) {
            if (i >= 0) {
                this.config.LJIILL = i;
            }
            return this;
        }

        public final Builder isDarkMode(boolean z) {
            this.config.getClass();
            return this;
        }

        public final Builder musicBeatsDriveState(boolean z) {
            this.config.getClass();
            return this;
        }

        public final Builder muteVideo(boolean z) {
            this.config.LJJIII = z;
            return this;
        }

        public final Builder needOptAnim(boolean z) {
            this.config.getClass();
            return this;
        }

        public final Builder needPinchGallery(boolean z) {
            this.config.getClass();
            return this;
        }

        public final Builder needTransferPinchTouch(boolean z) {
            this.config.LJJJJLL = z;
            return this;
        }

        public final Builder observeForever(boolean z) {
            this.config.LJJ = z;
            return this;
        }

        public final Builder optUserDrag(boolean z) {
            this.config.LJJIIZ = z;
            return this;
        }

        public final Builder outDragEnabled(boolean z) {
            this.config.LJIIIZ = z;
            return this;
        }

        public final Builder pageType(Integer num) {
            this.config.LJJJJJ = num;
            return this;
        }

        public final Builder pinchEnabled(boolean z) {
            this.config.LJJJI = z;
            return this;
        }

        public final Builder progressInterval(long j) {
            this.config.LJIJ = j;
            return this;
        }

        public final Builder scaleFixOneStep(boolean z) {
            this.config.LJJJZ = z;
            return this;
        }

        public final Builder scrollAnimationDuration(long j) {
            this.config.LJIILIIL = j;
            return this;
        }

        public final Builder setBackground(Integer num) {
            this.config.LIZJ = num;
            return this;
        }

        public final Builder setScrollMinGapMS(long j) {
            this.config.LJJIIZI = j;
            return this;
        }

        public final Builder showInnerProgressBar(boolean z) {
            this.config.LJJI = z;
            return this;
        }

        public final Builder showStickerTag(boolean z) {
            this.config.LJJJIL = z;
            return this;
        }

        public final Builder stopByDrag(boolean z) {
            this.config.LJIJJ = z;
            return this;
        }

        public final Builder supportStableView(boolean z) {
            this.config.LJJJLIIL = z;
            return this;
        }

        public final Builder useMusicBeatsDriver(boolean z) {
            this.config.setUseMusicBeatsDriver(z);
            return this;
        }

        public final Builder videoInitialStartTimeMs(int i) {
            if (i >= 0) {
                this.config.LJIILLIIL = i;
            }
            return this;
        }

        public final Builder videoInitialWithPause(boolean z) {
            this.config.LJIIZILJ = z;
            return this;
        }

        public final Builder backgroundTransformer(C1659240tAd transformer) {
            Intrinsics.checkNotNullParameter(transformer, "transformer");
            this.config.LJJJJLI = transformer;
            return this;
        }

        public final Builder bitmap(Bitmap bitmap) {
            this.config.LIZ(new ALambdaS917S0100000_33(bitmap, 321));
            return this;
        }

        public final Builder firstImageFadeDuration(int i) {
            this.config.LIZ(new ALambdaS46S0001000_33(i, 2));
            return this;
        }

        public final Builder firstImagePlaceholder(Bitmap bitmap) {
            this.config.LIZ(new ALambdaS917S0100000_33(bitmap, 322));
            return this;
        }

        public final Builder playMobType(PlayMobType playMobType) {
            Intrinsics.checkNotNullParameter(playMobType, "playMobType");
            CommonHorizonConfig commonHorizonConfig = this.config;
            commonHorizonConfig.getClass();
            commonHorizonConfig.LJJJJJL = playMobType;
            return this;
        }

        public final Builder scaleType(HorizonScaleType scaleType) {
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            CommonHorizonConfig commonHorizonConfig = this.config;
            commonHorizonConfig.getClass();
            commonHorizonConfig.LJIILJJIL = scaleType;
            return this;
        }

        public final Builder setImageLoadLightenBuilderHook(Function2<? super LightenImageRequestBuilder, Object, Unit> hook) {
            Intrinsics.checkNotNullParameter(hook, "hook");
            this.config.LIZ(new ALambdaS917S0100000_33(hook, (Function2<? super LightenImageRequestBuilder, Object, Unit>) 323));
            return this;
        }

        public final boolean checkCanSR(HorizonStruct horizonStruct) {
            CommonHorizonStruct commonHorizonStruct;
            if (horizonStruct instanceof CommonHorizonStruct) {
                commonHorizonStruct = (CommonHorizonStruct) horizonStruct;
            } else {
                commonHorizonStruct = null;
            }
            if (commonHorizonStruct == null || C21629519e6.LJJIFFI(commonHorizonStruct.getAweme())) {
                return false;
            }
            CommonHorizonUtils.INSTANCE.getClass();
            return CommonHorizonUtils.LIZJ();
        }

        public final Builder enterFrom(HorizonEnterFrom enterFrom) {
            List<Integer> list;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            CommonHorizonConfig commonHorizonConfig = this.config;
            commonHorizonConfig.getClass();
            commonHorizonConfig.LJJJ = enterFrom;
            PhotosBreakUpVHConfig photosBreakUpVHConfig = PhotosBreakUpVHAB.LIZ;
            if (PhotosBreakUpVHAB.LIZJ && (list = PhotosBreakUpVHAB.LIZLLL) != null && list.contains(Integer.valueOf(this.config.LJJJ.ordinal()))) {
                CommonHorizonConfig commonHorizonConfig2 = this.config;
                commonHorizonConfig2.LJJIIJ = true;
                if (PhotosBreakUpVHAB.LJ) {
                    commonHorizonConfig2.LJJIIJZLJL = true;
                }
            }
            return this;
        }

        public final boolean checkCanSharp(HorizonStruct horizonStruct, boolean z) {
            CommonHorizonStruct commonHorizonStruct;
            if (horizonStruct instanceof CommonHorizonStruct) {
                commonHorizonStruct = (CommonHorizonStruct) horizonStruct;
            } else {
                commonHorizonStruct = null;
            }
            if (commonHorizonStruct == null) {
                return false;
            }
            CommonHorizonUtils commonHorizonUtils = CommonHorizonUtils.INSTANCE;
            ImageUrlStruct urlStruct = commonHorizonStruct.getUrlStruct();
            Aweme aweme = commonHorizonStruct.getAweme();
            commonHorizonUtils.getClass();
            if (CommonHorizonUtils.LJFF(urlStruct, CommonHorizonUtils.LJ(aweme), z) <= 0) {
                return false;
            }
            return true;
        }
    }

    public CommonHorizonConfig() {
        this.LIZJ = Integer.valueOf(R.color.ConstBGInverse);
        this.LJJJ = HorizonEnterFrom.DEFAULT;
        this.LJJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(LivePhotoEditExperiments.DEFAULT));
        this.LJJJJJL = PlayMobType.NONE;
        this.LJJJLIIL = true;
    }

    public final void setUseMusicBeatsDriver(boolean z) {
        this.LJJJJI = z;
    }
}
