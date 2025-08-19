package com.ss.android.excitingvideo.morereward;

import X.C1759260vlx;
import X.C18P7;
import X.C18PP;
import com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class INextRewardListener {
    public static final C18PP Companion = new Object() { // from class: X.18PP
    };

    public static abstract class IRequestNextInspireCallback {
        public int getNextInspireErrorAction() {
            return 0;
        }

        public abstract void onError(int i, String str);

        public void onSuccess(C1759260vlx requestNextSuccessParam) {
            Intrinsics.checkNotNullParameter(requestNextSuccessParam, "requestNextSuccessParam");
        }
    }

    public interface IRewardInfoCallback {
        void onError(String str, String str2);

        void onSuccess(ResultParams resultParams);
    }

    public abstract IRequestNextInspireCallback getNextInspireCallback(RequestParams requestParams);

    public C18P7 provideOneStageAbility() {
        return null;
    }

    public abstract void requestNextRewardInfo(RequestParams requestParams, IRewardInfoCallback iRewardInfoCallback);

    public static final class RequestParams {
        public final int LIZ;

        public final int getRewardedTimes() {
            return this.LIZ;
        }

        public RequestParams(int i) {
            this.LIZ = i;
        }
    }

    public static final class ResultParams {
        public boolean LIZ;
        public int LIZIZ = -1;
        public int LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public String LJI;
        public String LJII;
        public String LJIIIIZZ;
        public StandardNextRewardPanelInfo LJIIIZ;

        public final void setExtraRewardInfo(String str) {
            this.LJ = str;
        }

        public final void setHasNextReward(boolean z) {
            this.LIZ = z;
        }

        public final void setRewardedTimes(int i) {
            this.LIZIZ = i;
        }

        public final void setStandardNextRewardPanelInfo(StandardNextRewardPanelInfo standardNextRewardPanelInfo) {
            this.LJIIIZ = standardNextRewardPanelInfo;
        }

        public final void setTitle(String str) {
            this.LJI = str;
        }
    }
}
