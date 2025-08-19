package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C1403290mVo;
import X.C1403690mWS;
import X.C1403720mWV;
import X.C1405340mZ7;
import X.C508210Jpg;
import X.C982903m4;
import X.C983003m5;
import X.InterfaceC1403730mWW;
import X.InterfaceC1404020mWz;
import X.InterfaceC1404310mXS;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentFloorScrollViewV3;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorContainer;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageFloorComponent;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class MomentPageFloorComponent extends AbstractC1403370mVw implements InterfaceC1403730mWW {
    public MomentPageFloorViewModel e;
    public MomentFloorScrollViewV3 f;
    public C1403720mWV g;

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        C1403690mWS.LJIIIIZZ = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageFloorComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    public final float LLIFFJFJJ(float f) {
        return TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        MomentPageFloorViewModel momentPageFloorViewModel;
        C983003m5<MomentPageFloorFloorType> c983003m5;
        C983003m5<IMomentPageFloorViewModel.FLOOR> c983003m52;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ViewModelProvider viewModelProviderLJJJJLL = LIZLLL().LJJJJLL();
        C1403720mWV c1403720mWV = null;
        if (viewModelProviderLJJJJLL != null) {
            momentPageFloorViewModel = (MomentPageFloorViewModel) viewModelProviderLJJJJLL.get(MomentPageFloorViewModel.class);
        } else {
            momentPageFloorViewModel = null;
        }
        this.e = momentPageFloorViewModel;
        if (momentPageFloorViewModel != null && (c983003m52 = momentPageFloorViewModel.d) != null) {
            c983003m52.observe(lifecycleOwner(), new C508210Jpg(new ALambdaS913S0100000_29(this, 234)), true);
        }
        MomentPageFloorViewModel momentPageFloorViewModel2 = this.e;
        if (momentPageFloorViewModel2 != null && (c983003m5 = momentPageFloorViewModel2.i) != null) {
            c983003m5.observe(lifecycleOwner, new C508210Jpg(new ALambdaS912S0100000_28(this, 49)), true);
        }
        AppCompatActivity appCompatActivityActivity = activity();
        if (appCompatActivityActivity != null) {
            c1403720mWV = (C1403720mWV) ViewModelProviders.of(appCompatActivityActivity).get(C1403720mWV.class);
        }
        this.g = c1403720mWV;
        C1403690mWS.LJIIIIZZ = new InterfaceC1404020mWz() { // from class: X.0mWR
            @Override // X.InterfaceC1404020mWz
            public final void LIZ(String stage) {
                C1403720mWV c1403720mWV2;
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (Intrinsics.areEqual(stage, "state_image_load_complete") && (c1403720mWV2 = this.LIZ.g) != null && c1403720mWV2.a.getValue() == null) {
                    c1403720mWV2.a.setValue("first_fame_received");
                }
            }
        };
    }

    @Override // X.InterfaceC1403730mWW
    public final void onNewIntent(Intent intent) {
        Serializable serializableExtra;
        IMomentPageFloorViewModel.SelectedFloorReason selectedFloorReason = null;
        Serializable serializable = null;
        selectedFloorReason = null;
        if (intent != null && (serializableExtra = intent.getSerializableExtra("SelectedFloorReason")) != null) {
            if (serializableExtra instanceof IMomentPageFloorViewModel.SelectedFloorReason) {
                serializable = serializableExtra;
            }
            selectedFloorReason = (IMomentPageFloorViewModel.SelectedFloorReason) serializable;
        }
        if (Intrinsics.areEqual(this.c.LJIIJ().getEnterType(), "feed")) {
            MomentPageFloorViewModel momentPageFloorViewModel = this.e;
            if (momentPageFloorViewModel != null) {
                momentPageFloorViewModel.YU(selectedFloorReason);
            }
        } else {
            MomentPageFloorViewModel momentPageFloorViewModel2 = this.e;
            if (momentPageFloorViewModel2 != null) {
                momentPageFloorViewModel2.FL(selectedFloorReason);
            }
        }
        MomentFloorScrollViewV3 momentFloorScrollViewV3 = this.f;
        if (momentFloorScrollViewV3 != null) {
            TimonTransmit.android_view_View_postDelayed(momentFloorScrollViewV3, new Runnable() { // from class: X.0mWU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLI().Sh1().scrollToPosition(0);
                }
            }, 200L);
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        C983003m5<String> c983003m5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (MomentFloorScrollViewV3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zkp);
        new MomentPageFloorContainer(this.c, this.e);
        C1403290mVo c1403290mVo = new C1403290mVo(this.c);
        if (!CloseUtils.LJFF(this.c.LJIIJ().getEnterType())) {
            C1403290mVo c1403290mVo2 = new C1403290mVo(this.c);
            IMomentPageFloorViewModel.FLOOR floor = IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR;
            MomentPageFloorViewModel momentPageFloorViewModel = this.e;
            if (momentPageFloorViewModel != null) {
                momentPageFloorViewModel.sp(floor, c1403290mVo2.LIZ(floor), false);
            }
            C1403720mWV c1403720mWV = this.g;
            if (c1403720mWV != null && (c983003m5 = c1403720mWV.a) != null) {
                c983003m5.observe(LIZLLL().lifecycleOwner(), new C508210Jpg(new ALambdaS502S0200000_29(this, c1403290mVo2, 23)));
            }
        } else if (!FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
            for (IMomentPageFloorViewModel.FLOOR floor2 : IMomentPageFloorViewModel.FLOOR.values()) {
                MomentPageFloorViewModel momentPageFloorViewModel2 = this.e;
                if (momentPageFloorViewModel2 != null) {
                    momentPageFloorViewModel2.sp(floor2, c1403290mVo.LIZ(floor2), false);
                }
            }
        } else {
            IMomentPageFloorViewModel.FLOOR floor3 = IMomentPageFloorViewModel.FLOOR.PAGE_FIRST_FLOOR;
            MomentPageFloorViewModel momentPageFloorViewModel3 = this.e;
            if (momentPageFloorViewModel3 != null) {
                momentPageFloorViewModel3.sp(floor3, c1403290mVo.LIZ(floor3), false);
            }
        }
        MomentFloorScrollViewV3 momentFloorScrollViewV3 = this.f;
        if (momentFloorScrollViewV3 != null) {
            momentFloorScrollViewV3.setFloorContentInfoProvider(new InterfaceC1404310mXS() { // from class: X.0mWO
                @Override // X.InterfaceC1404310mXS
                public final Float LIZ() {
                    MomentPageFloorComponent momentPageFloorComponent;
                    float f;
                    if (MomentUtilsInnerKt.LJIIIIZZ()) {
                        momentPageFloorComponent = this.LIZ;
                        f = 83.0f;
                    } else {
                        momentPageFloorComponent = this.LIZ;
                        f = 72.0f;
                    }
                    return Float.valueOf(momentPageFloorComponent.LLIFFJFJJ(f));
                }

                @Override // X.InterfaceC1404310mXS
                public final float LIZIZ() {
                    Float value = this.LIZ.LJJLI().fa1().getValue();
                    if (value != null) {
                        return value.floatValue();
                    }
                    return this.LIZ.LLIFFJFJJ(22.0f);
                }

                @Override // X.InterfaceC1404310mXS
                public final int LIZJ() {
                    Integer value = this.LIZ.LJJLI().y61().getValue();
                    if (value != null) {
                        return value.intValue();
                    }
                    return 0;
                }
            });
        }
        C982903m4<Integer> c982903m4Y61 = LJJLI().y61();
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        c982903m4Y61.observe(fragment, new C508210Jpg(new ALambdaS913S0100000_29(this, 233)));
        if (CloseUtils.LJFF(this.c.LJIIJ().getEnterType())) {
            MomentPageFloorViewModel momentPageFloorViewModel4 = this.e;
            if (momentPageFloorViewModel4 != null) {
                momentPageFloorViewModel4.FL(null);
                return;
            }
            return;
        }
        MomentPageFloorViewModel momentPageFloorViewModel5 = this.e;
        if (momentPageFloorViewModel5 == null) {
            return;
        }
        momentPageFloorViewModel5.YU(null);
    }
}
