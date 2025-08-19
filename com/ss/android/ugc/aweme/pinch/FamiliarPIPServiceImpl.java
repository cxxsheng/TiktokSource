package com.ss.android.ugc.aweme.pinch;

import X.C1072610duS;
import X.C1655700t4v;
import X.C1659760tBT;
import X.C1664560tJD;
import X.C1668100tOv;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.IPIPService;
import com.ss.android.ugc.aweme.pinch.pip.experiment.FeedPIPFeatExp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarPIPServiceImpl implements IPIPService {
    public static final FamiliarPIPServiceImpl LIZ = new FamiliarPIPServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(676));

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final boolean isFeedPIPEnable() {
        return C1668100tOv.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final boolean isPIPFeatEnable() {
        return FeedPIPFeatExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final void tryPausePinchSoundPlay() {
        C1664560tJD.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final void tryPausePinchPiPPlay() {
        ((LiveData) LIZIZ.getValue()).postValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final boolean isInPIPMode(Activity activity) {
        List<Integer> list = C1659760tBT.g;
        return C1072610duS.LIZIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final String getPIPWindowEnterMethod(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            List<Integer> list = C1659760tBT.g;
            C1659760tBT c1659760tBTLIZ = C1072610duS.LIZ(fragmentActivity);
            if (c1659760tBTLIZ != null) {
                String value = c1659760tBTLIZ.e.getValue();
                if (value == null) {
                    return "";
                }
                return value;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final boolean isEnteringPIPMode(FragmentActivity fragmentActivity) {
        MutableLiveData<Boolean> mutableLiveData;
        if (fragmentActivity != null) {
            List<Integer> list = C1659760tBT.g;
            C1659760tBT c1659760tBTLIZ = C1072610duS.LIZ(fragmentActivity);
            if (c1659760tBTLIZ != null && (mutableLiveData = c1659760tBTLIZ.c) != null) {
                return Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final Boolean isSlidesPausedFromPIP(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            List<Integer> list = C1659760tBT.g;
            C1659760tBT c1659760tBTLIZ = C1072610duS.LIZ(fragmentActivity);
            if (c1659760tBTLIZ != null) {
                return Boolean.valueOf(c1659760tBTLIZ.b);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final void saveFeedPIPSwitch(boolean z) {
        Keva keva = C1668100tOv.LIZ;
        if (BgPIPPlayOptConfig.LIZ()) {
            C1668100tOv.LJ.storeBoolean("pip_key_switch", z);
        } else {
            C1668100tOv.LIZ.storeBoolean(C1668100tOv.LIZIZ, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final void setIsSlidesPausedFromPIP(FragmentActivity fragmentActivity, boolean z) {
        if (fragmentActivity != null) {
            List<Integer> list = C1659760tBT.g;
            C1659760tBT c1659760tBTLIZ = C1072610duS.LIZ(fragmentActivity);
            if (c1659760tBTLIZ != null) {
                c1659760tBTLIZ.b = z;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final void obsStoryEvent(Activity activity, Observer<C1655700t4v> obs) {
        FragmentActivity fragmentActivity;
        C1659760tBT c1659760tBTLIZ;
        Intrinsics.checkNotNullParameter(obs, "obs");
        List<Integer> list = C1659760tBT.g;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (c1659760tBTLIZ = C1072610duS.LIZ(fragmentActivity)) != null) {
            c1659760tBTLIZ.f.removeObserver(obs);
            c1659760tBTLIZ.f.observeForever(obs);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    public final void unObsStoryEvent(Activity activity, Observer<C1655700t4v> obs) {
        FragmentActivity fragmentActivity;
        C1659760tBT c1659760tBTLIZ;
        Intrinsics.checkNotNullParameter(obs, "obs");
        List<Integer> list = C1659760tBT.g;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (c1659760tBTLIZ = C1072610duS.LIZ(fragmentActivity)) != null) {
            c1659760tBTLIZ.f.removeObserver(obs);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPIPService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean shouldSkipMob(java.lang.String r2, androidx.fragment.app.FragmentActivity r3) {
        /*
            r1 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r3 == 0) goto L22
            java.util.List<java.lang.Integer> r0 = X.C1659760tBT.g
            X.0tBT r0 = X.C1072610duS.LIZ(r3)
            if (r0 == 0) goto L22
            boolean r0 = r0.al1(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L22
            boolean r0 = r0.booleanValue()
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L22:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.FamiliarPIPServiceImpl.shouldSkipMob(java.lang.String, androidx.fragment.app.FragmentActivity):java.lang.Boolean");
    }
}
