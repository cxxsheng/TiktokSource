package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.C039G;
import X.C0O4K;
import X.C10Z4;
import X.InterfaceC2263331Dbc;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.experiment.ProfileGradientViewTranslationSetting;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes44.dex */
public final class PostTabRootContainerComponent extends AbsPostTabComponent implements InterfaceC2263331Dbc {
    public static final /* synthetic */ Collection g;
    public ViewGroup e;
    public ProfileSerialGradientView f;

    static {
        ArrayList arrayList = new ArrayList(1);
        g = arrayList;
        arrayList.add(new C0O4K(201, CameraPositionSearchWaitTime.DEFAULT, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabRootContainerComponent";
    }

    @Override // X.InterfaceC2263331Dbc
    public final ViewGroup OS0() {
        return this.e;
    }

    @Override // X.InterfaceC2263331Dbc
    public final void Sm(long j) {
        ProfileSerialGradientView profileSerialGradientView;
        int measuredHeight;
        float f;
        if (ProfileGradientViewTranslationSetting.LIZ() && (profileSerialGradientView = this.f) != null && profileSerialGradientView.getVisibility() == 0 && (measuredHeight = profileSerialGradientView.getMeasuredHeight()) > 0) {
            if (j > 0) {
                if (j < measuredHeight) {
                    f = -j;
                } else {
                    f = -measuredHeight;
                }
            } else {
                f = 0.0f;
            }
            profileSerialGradientView.setTranslationY(f);
        }
    }

    @Override // X.InterfaceC2263331Dbc
    public final void LJLJJL(int i, boolean z) {
        Context context = getContext();
        if (context != null) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
            }
            if (z) {
                ProfileSerialGradientView profileSerialGradientView = this.f;
                if (profileSerialGradientView != null) {
                    profileSerialGradientView.setVisibility(0);
                    return;
                }
                return;
            }
            ProfileSerialGradientView profileSerialGradientView2 = this.f;
            if (profileSerialGradientView2 == null) {
                return;
            }
            profileSerialGradientView2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C10Z4 c10z4;
        View view;
        if (i == 201 && (c039g instanceof C10Z4) && (c10z4 = (C10Z4) c039g) != null && (view = c10z4.LIZ) != null) {
            this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u0h);
            this.f = (ProfileSerialGradientView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u0g);
        }
    }
}
