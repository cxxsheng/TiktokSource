package com.ss.android.ugc.aweme.profile.service;

import X.C1292900jdl;
import X.InterfaceC1017920cUF;
import X.InterfaceC2261831DYc;
import X.InterfaceC2264051Dcm;
import X.InterfaceC540780L2r;
import android.app.Activity;
import android.content.Context;
import android.text.style.ReplacementSpan;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.facebook.imagepipeline.postprocessors.BlurPostProcessor;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.profile.model.RankingInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ProfileDependentComponentServiceDefault implements IProfileDependentComponentService {
    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LIZJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJ(FragmentActivity fragmentActivity) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final String LJIIIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return "";
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIIJJI(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LJIIL(Context context, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIILL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LJIILLIIL(AwemeRawAd awemeRawAd) {
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Function1<Boolean, Unit> LIZ() {
        return new ProfileDependentComponentServiceDefault$notificationManagerHandleSystemCamera$1(this);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC2264051Dcm LIZIZ() {
        return new InterfaceC2264051Dcm() { // from class: X.19f5
            @Override // X.InterfaceC2264051Dcm
            public final boolean LIZ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LIZIZ(Context context, Aweme aweme, String str, String str2, String str3) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LIZJ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LIZLLL(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJ(FragmentActivity fragmentActivity, String str) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJFF(Aweme aweme) {
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJI(Activity activity, boolean z) {
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJII(Activity activity, String str, int i) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJIIIIZZ(FragmentActivity fragmentActivity, Aweme aweme) {
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIIIZ(AwemeRawAd awemeRawAd, String str) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIIJ(FragmentActivity fragmentActivity, String str, boolean z) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJIIJJI(Aweme aweme) {
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIIL(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIILIIL(Activity activity) {
                return false;
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJIILJJIL(ChatRoomEvent chatRoomEvent, AwemeRawAd awemeRawAd, String str, Activity activity) {
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJIILL(FragmentActivity fragmentActivity, Aweme aweme) {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC2261831DYc LJI() {
        return new InterfaceC2261831DYc() { // from class: X.19f6
            @Override // X.InterfaceC2261831DYc
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC2261831DYc
            public final void LIZIZ(Aweme data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Function5<Activity, Fragment, Integer, String, String, Unit> LJIILJJIL() {
        return new ProfileDependentComponentServiceDefault$startCameraActivity$1(this);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC540780L2r bridgeService() {
        return new InterfaceC540780L2r() { // from class: X.19f7
            @Override // X.InterfaceC540780L2r
            public final void LJFF() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Postprocessor LJIIZILJ(float f) {
        return new BlurPostProcessor(0, AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final ReplacementSpan LJIILIIL(RankingInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return new CenterImageSpan(AppContextManager.INSTANCE.getApplicationContext(), 0);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final RecyclerView LJIIIIZZ(RecyclerView recyclerView, InterfaceC1017920cUF onHasMoreListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        return new RecyclerView(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Object LJII(String url, Class cls, C1292900jdl headers, boolean z, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return cls.newInstance();
    }
}
