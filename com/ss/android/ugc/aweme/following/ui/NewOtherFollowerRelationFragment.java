package com.ss.android.ugc.aweme.following.ui;

import X.AbstractC19459410xx;
import X.C10W6;
import X.C1226890hvI;
import X.C1289380jY5;
import X.C19454010x5;
import X.C19454110x6;
import X.C19454510xA;
import X.C19459210xv;
import X.C19459310xw;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.experiment.ActiveFansPageConfigExp;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class NewOtherFollowerRelationFragment extends AbstractC19459410xx {
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public BulletContainerView f10232m;
    public C1226890hvI n;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 300));
    public final int o = R.string.__res_0x7f112f10;
    public final int p = R.string.__res_0x7f113272;
    public final int q = R.string.__res_0x7f113273;

    @Override // X.AbstractC19459410xx
    public final int AV() {
        return R.string.__res_0x7f1170d7;
    }

    @Override // X.AbstractC19459410xx
    public final int BV() {
        return R.string.__res_0x7f116bb9;
    }

    @Override // X.AbstractC19459410xx, X.InterfaceC19394510nU
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC19459410xx, X.InterfaceC19394510nU
    public final boolean LJJJZ() {
        return false;
    }

    @Override // X.AbstractC19459410xx, X.InterfaceC19394510nU
    public final void Mw(boolean z) {
    }

    @Override // X.AbstractC19459410xx
    public final String getEnterFrom() {
        return "other_fans";
    }

    @Override // X.AbstractC19459410xx
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2ab9;
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/NewOtherFollowerRelationFragment";
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewOtherFollowerRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return false;
    }

    @Override // X.AbstractC19459410xx
    public final int vV() {
        return this.q;
    }

    @Override // X.AbstractC19459410xx
    public final int wV() {
        return this.p;
    }

    @Override // X.AbstractC19459410xx
    public final int xV() {
        return this.o;
    }

    @Override // X.AbstractC19459410xx
    public final boolean uV() {
        return C10W6.LJIJI(this.d);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        C1289380jY5.LJFF(1, "fans", "fans_list", C19459310xw.LIZ("other_fans"));
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BulletContainerView bulletContainerView = this.f10232m;
        if (bulletContainerView != null) {
            bulletContainerView.removeLifeCycleListener(this.n);
        }
        this.n = null;
        BulletContainerView bulletContainerView2 = this.f10232m;
        if (bulletContainerView2 != null) {
            bulletContainerView2.release();
        }
        this.f10232m = null;
        C19459310xw.LIZJ("fans_list", CV());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        FragmentActivity activity;
        Integer numValueOf;
        super.onResume();
        if (getUserVisibleHint() && (activity = getActivity()) != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            boolean zCV = CV();
            String str = this.c;
            User user = this.d;
            if (user != null) {
                numValueOf = Integer.valueOf(user.getFollowerCount());
            } else {
                numValueOf = null;
            }
            c19454110x6.LIZ(numValueOf, false, str, zCV);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            C19454510xA c19454510xALIZIZ = c19454110x6.LIZIZ(c19454110x6.LIZJ);
            c19454510xALIZIZ.LJI = 0;
            c19454510xALIZIZ.LJII = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0hvI] */
    public final void KV() {
        String strLIZ;
        String secUid;
        BulletContainerView bulletContainerView;
        final DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            if (HV(dmtStatusView)) {
                BulletContainerView bulletContainerView2 = this.f10232m;
                if (bulletContainerView2 != null) {
                    bulletContainerView2.setVisibility(8);
                    return;
                }
                return;
            }
            BulletContainerView bulletContainerView3 = this.f10232m;
            if (bulletContainerView3 != null) {
                bulletContainerView3.setVisibility(0);
            }
            C19459210xv c19459210xv = (C19459210xv) ActiveFansPageConfigExp.LIZIZ.getValue();
            if (c19459210xv == null || (strLIZ = c19459210xv.LIZ()) == null || strLIZ.length() == 0) {
                strLIZ = "aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fdouyin_creator%2Fgecko%2Fresource%2Factive-fans%2Fvisitor%2Ftemplate.js&hide_nav_bar=1&should_full_screen=0&trans_status_bar=1&hybrid_sdk_version=bullet&use_bdx=1&awe_falcon=sh&enable_canvas=1&enable_canvas_optimize=1";
            }
            User user = this.d;
            if (user != null) {
                secUid = user.getSecUid();
            } else {
                secUid = null;
            }
            Uri uriLIZ = ActiveFansPageConfigExp.LIZ(strLIZ, secUid, this.e);
            C1226890hvI c1226890hvI = this.n;
            if (c1226890hvI != null && (bulletContainerView = this.f10232m) != null) {
                bulletContainerView.removeLifeCycleListener(c1226890hvI);
            }
            if (this.n == null) {
                this.n = new IBulletLifeCycle.Base() { // from class: X.0hvI
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onLoadUriSuccess(uri, iKitViewService);
                        dmtStatusView.reset();
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri, e);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadFail, e: ");
                        sb.append(Log.getStackTraceString(e));
                        ALog.i("NewOtherFollowerRelationFragment", StringBuilderCache.release(sb));
                        BulletContainerView bulletContainerView4 = this.f10232m;
                        if (bulletContainerView4 != null) {
                            bulletContainerView4.setVisibility(8);
                        }
                        dmtStatusView.showError();
                    }
                };
            }
            BulletContainerView bulletContainerView4 = this.f10232m;
            if (bulletContainerView4 == null) {
                return;
            }
            bulletContainerView4.loadUri(uriLIZ, null, null, this.n);
        }
    }

    @Override // X.AbstractC19459410xx
    public final void FV(int i) {
        KV();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        FragmentActivity activity;
        Integer numValueOf;
        IUserActiveViewModel iUserActiveViewModel;
        super.setUserVisibleHint(z);
        if (isAdded() && (iUserActiveViewModel = (IUserActiveViewModel) this.k.getValue()) != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
        if (z && (activity = getActivity()) != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            boolean zCV = CV();
            String str = this.c;
            User user = this.d;
            if (user != null) {
                numValueOf = Integer.valueOf(user.getFollowerCount());
            } else {
                numValueOf = null;
            }
            c19454110x6.LIZ(numValueOf, false, str, zCV);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.l = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.f10232m = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.srs);
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            initStatusView(dmtStatusView);
        }
        KV();
    }

    @Override // X.AbstractC19459410xx, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
