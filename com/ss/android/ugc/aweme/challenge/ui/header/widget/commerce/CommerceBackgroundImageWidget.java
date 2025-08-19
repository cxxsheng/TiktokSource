package com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce;

import X.C08SH;
import X.C1329700kb7;
import X.InterfaceC1329770kbE;
import Y.AObjectS131S0300000_28;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverRoomData;
import com.ss.android.ugc.aweme.discover.model.CommerceCoverLinkConfig;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public final class CommerceBackgroundImageWidget extends CommonWidget implements InterfaceC1329770kbE {
    public final MutableLiveData<C1329700kb7> l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8876m;
    public final int n;

    @Override // X.InterfaceC1329770kbE
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1329770kbE
    public final void LJIIL() {
    }

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0660;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1329770kbE
    public final void LIZIZ() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1329770kbE
    public final void LIZLLL() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public CommerceBackgroundImageWidget() {
        super(0);
        this.l = new MutableLiveData<>();
        int iLIZ = C08SH.LIZ(40);
        this.f8876m = iLIZ;
        this.n = C08SH.LIZ(100) - iLIZ;
    }

    @Override // X.InterfaceC1329770kbE
    public final void LJFF() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.c;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19b9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1329770kbE
    public final void LJIILJJIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.c;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19b9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Transformations.switchMap(LJIJI().j, new ALambdaS912S0100000_28(this, 25)).observe(getLifecycleOwner(), new AObjectS131S0300000_28((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19b8), this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19b9), 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1329770kbE
    public final void LJIIIIZZ(int i) {
        int iLIZ;
        Challenge challengeSafe;
        CommerceCoverLinkConfig coverLinkConfig;
        Integer coverLinkType;
        ChallengeCoverRoomData roomData;
        View view = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19b8)) != null) {
            iLIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            iLIZ = C08SH.LIZ(BuildConfig.VERSION_CODE);
        }
        float f = 1;
        float f2 = i;
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f - (f2 / iLIZ), 1.0f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPivotY(0.0f);
            if (!Float.isNaN(fCoerceAtLeast) && !Float.isInfinite(fCoerceAtLeast)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(fCoerceAtLeast);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(fCoerceAtLeast);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(1.0f);
            }
        }
        ChallengeDetail challengeDetail = (ChallengeDetail) LJIJI().j.getValue();
        if (challengeDetail != null && (challengeSafe = challengeDetail.getChallengeSafe()) != null && (coverLinkConfig = challengeSafe.getCoverLinkConfig()) != null && (coverLinkType = coverLinkConfig.getCoverLinkType()) != null && coverLinkType.intValue() == 3 && (roomData = coverLinkConfig.getRoomData()) != null && roomData.isValid()) {
            float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(f + ((f2 + this.f8876m) / this.n), 1.0f), 0.0f);
            View view2 = this.c;
            if (view2 != null) {
                view2.setAlpha(fCoerceAtLeast2);
            }
        }
    }
}
