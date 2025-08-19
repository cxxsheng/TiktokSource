package com.ss.android.excitingvideo;

import X.C21433118nW;
import X.C21436118o0;
import X.C21436218o1;
import X.C21457218rP;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public abstract class IRewardCompleteListener {
    public static final C21436118o0 Companion = new C21436118o0();

    @JvmStatic
    public static final RewardCompleteParams buildNextRewardParams(int i, int i2, C21433118nW c21433118nW, int i3, VideoCacheModel videoCacheModel) {
        Companion.getClass();
        return C21436118o0.LIZ(i, i2, c21433118nW, videoCacheModel);
    }

    public void onClose() {
    }

    public void onDestroy() {
    }

    public void onError(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    public abstract void onRewardComplete(int i, RewardCompleteParams rewardCompleteParams);

    public void onShow(int i, int i2) {
    }

    public static final class RewardCompleteParams {
        public final int LIZ;
        public final int LIZIZ;
        public JSONObject LIZJ;
        public C21436218o1 LIZLLL;
        public C21457218rP LJ = new C21457218rP(LiveAudienceAvatarConfig.DEFAULT, null);
        public int LJFF = 1;

        public final int getInspireTime() {
            return this.LIZIZ;
        }

        public final int getWatchTime() {
            return this.LIZ;
        }

        public RewardCompleteParams(int i, int i2) {
            this.LIZ = i;
            this.LIZIZ = i2;
        }
    }

    @JvmStatic
    public static final RewardCompleteParams buildNextRewardParams(int i, int i2, C21433118nW c21433118nW, VideoCacheModel videoCacheModel) {
        Companion.getClass();
        return C21436118o0.LIZ(i, i2, c21433118nW, videoCacheModel);
    }
}
