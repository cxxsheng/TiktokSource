package com.ss.android.ugc.aweme.album.ui.fragment;

import X.C0QLV;
import X.C0QM5;
import X.C0QMV;
import X.C0QNH;
import X.C0QQO;
import X.C0QUI;
import X.C0QXV;
import X.C0XNL;
import X.C1AO0;
import X.C1G59;
import X.C418110GKw;
import X.C426210Ggi;
import X.C673240QMd;
import X.C674560QRf;
import X.C680400Qfj;
import X.C759160TjT;
import X.C776220UQf;
import X.InterfaceC675470QUs;
import X.InterfaceC676170QXk;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.api.DefaultAlbumFlavorService;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.ImageThumbnailMob;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified;
import com.ss.android.ugc.aweme.album.ui.ChooseLivePhotoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.v2.ChooseAlbumFragmentV2;
import com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentDurationCache;
import com.ss.android.ugc.aweme.services.composer.flow.result.DurationParam;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.widgetcompat.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creation.BizData;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public abstract class AVMediaChooseBaseFragment extends C426210Ggi {
    public MvImageChooseAdapter e;
    public long f;
    public View g;
    public RecyclerView h;
    public C674560QRf j;
    public TextView k;
    public ViewStub l;

    /* renamed from: m, reason: collision with root package name */
    public View f8585m;
    public View n;
    public boolean o;
    public boolean p;
    public boolean q;
    public Runnable s;

    /* renamed from: t, reason: collision with root package name */
    public Runnable f8586t;
    public Scene u;
    public InterfaceC675470QUs x;
    public final List<MyMediaModel> y;
    public final Lazy z;
    public boolean d = true;
    public final ArrayList<MyMediaModel> r = new ArrayList<>();
    public final int v = R.layout.__res_0x7f0d1d18;
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 216));

    public void CV() {
    }

    public abstract int FV();

    public abstract C0QXV JV();

    public boolean SV() {
        return this instanceof ChooseLivePhotoFragment;
    }

    @Override // X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/fragment/AVMediaChooseBaseFragment";
    }

    @Override // X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AVMediaChooseBaseFragment";
    }

    public final void AV() {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.LLLLZIL();
        }
    }

    public final void IV() {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.LLLLLZL();
        }
    }

    public final void GV() {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.notifyItemRangeChanged(0, mvImageChooseAdapter.getItemCount(), "payload_update_select_status");
        }
    }

    public final void HV() {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null && mvImageChooseAdapter.LLLLLLZZ()) {
            mvImageChooseAdapter.notifyItemChanged(0);
        }
    }

    public final View getRootView() {
        View view = this.g;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.z.clear();
        }
    }

    public final AvAlbumModel wV() {
        ChooseMediaViewModel chooseMediaViewModelXV = xV();
        if (chooseMediaViewModelXV != null) {
            return chooseMediaViewModelXV.x;
        }
        return null;
    }

    public final int zV() {
        return ((Number) this.w.getValue()).intValue();
    }

    public final void UV() {
        RecyclerView recyclerView = this.h;
        if (recyclerView instanceof FastScrollRecyclerView) {
            Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView");
            ((FastScrollRecyclerView) recyclerView).LJJ();
        }
    }

    public AVMediaChooseBaseFragment() {
        List<MyMediaModel> list;
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        this.y = (mvImageChooseAdapter == null || (list = mvImageChooseAdapter.y) == null) ? new ArrayList<>() : list;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 182));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C418110GKw tag = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append((String) this.z.getValue());
        sb.append("] onResume isVisible:");
        sb.append(this.o);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public final ChooseMediaViewModel xV() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        Scene scene = this.u;
        if (scene != null && (lifecycle = scene.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.CREATED)) {
            Scene scene2 = this.u;
            if (scene2 != null) {
                if (Intrinsics.areEqual("choose_media_view_model_lite", (Object) null)) {
                    return (ChooseMediaViewModel) C680400Qfj.LIZIZ(scene2, scene2, SceneExtensionsKt.LJ(scene2)).LIZIZ(ChooseMediaViewModel.class, "choose_media_view_model_lite");
                }
                return (ChooseMediaViewModel) C680400Qfj.LIZIZ(scene2, scene2, SceneExtensionsKt.LJ(scene2)).LIZ(ChooseMediaViewModel.class);
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        if (getActivity() == null) {
            return null;
        }
        if (Intrinsics.areEqual("choose_media_view_model_lite", (Object) null)) {
            return (ChooseMediaViewModel) C1AO0.LIZ(requireActivity()).LIZIZ(ChooseMediaViewModel.class, "choose_media_view_model_lite");
        }
        return (ChooseMediaViewModel) C1AO0.LIZ(requireActivity()).LIZ(ChooseMediaViewModel.class);
    }

    public final void EV() {
        MvImageChooseAdapter mvImageChooseAdapter;
        Boolean boolValueOf;
        BizData bizData;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        BizDataSchemaCompat bizDataSchemaCompat;
        ShortVideoContext shortVideoContext;
        Creation creation;
        this.q = true;
        C418110GKw tag = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append((String) this.z.getValue());
        sb.append("] trigger lazy loadOnce. from:");
        sb.append(Log.getStackTraceString(new RuntimeException("")));
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        AvAlbumModel avAlbumModelWV = wV();
        if (C0QM5.LIZIZ(getActivity(), avAlbumModelWV)) {
            ImageThumbnailMob.LIZ.getClass();
            ImageThumbnailMob.LJ = false;
            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 217);
            if (getActivity() != null) {
                ChooseMediaViewModel chooseMediaViewModelXV = xV();
                Map<String, String> map4 = null;
                if (chooseMediaViewModelXV != null) {
                    boolValueOf = Boolean.valueOf(chooseMediaViewModelXV.y);
                } else {
                    boolValueOf = null;
                }
                if (!C759160TjT.LIZLLL(boolValueOf)) {
                    ChooseMediaViewModel chooseMediaViewModelXV2 = xV();
                    if (chooseMediaViewModelXV2 != null) {
                        chooseMediaViewModelXV2.y = true;
                    }
                    AvAlbumModel avAlbumModelWV2 = wV();
                    if (avAlbumModelWV2 != null && (shortVideoContext = avAlbumModelWV2.b) != null && (creation = shortVideoContext.U6) != null) {
                        bizData = creation.getBizData();
                    } else {
                        bizData = null;
                    }
                    if ((bizData instanceof BizDataCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null) {
                        composerMob = bizDataSchemaCompat.getComposerMob();
                    } else {
                        composerMob = null;
                    }
                    if (TargetSdkAdaptKt.needAdaptToTarget34()) {
                        Lazy lazy = CreativePermissionMob.LIZ;
                        Boolean bool = Boolean.FALSE;
                        if (composerMob != null) {
                            map2 = composerMob.get("permission_toast_show");
                        } else {
                            map2 = null;
                        }
                        CreativePermissionMob.LJI("android.permission.READ_MEDIA_IMAGES", bool, map2);
                        if (composerMob != null) {
                            map3 = composerMob.get("permission_toast_show");
                        } else {
                            map3 = null;
                        }
                        CreativePermissionMob.LJI("android.permission.READ_MEDIA_VIDEO", bool, map3);
                        if (composerMob != null) {
                            map4 = composerMob.get("permission_toast_show");
                        }
                        CreativePermissionMob.LJI("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", bool, map4);
                    } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                        Lazy lazy2 = CreativePermissionMob.LIZ;
                        Boolean bool2 = Boolean.FALSE;
                        if (composerMob != null) {
                            map = composerMob.get("permission_toast_show");
                        } else {
                            map = null;
                        }
                        CreativePermissionMob.LJI("android.permission.READ_MEDIA_IMAGES", bool2, map);
                        if (composerMob != null) {
                            map4 = composerMob.get("permission_toast_show");
                        }
                        CreativePermissionMob.LJI("android.permission.READ_MEDIA_VIDEO", bool2, map4);
                    } else {
                        Lazy lazy3 = CreativePermissionMob.LIZ;
                        Boolean bool3 = Boolean.FALSE;
                        if (composerMob != null) {
                            map4 = composerMob.get("permission_toast_show");
                        }
                        CreativePermissionMob.LJI("android.permission.READ_EXTERNAL_STORAGE", bool3, map4);
                    }
                    DurationParam durationParam = CommentDurationCache.INSTANCE.getDurationParam();
                    if (durationParam != null) {
                        durationParam.setShowLimitPrompt(1);
                    }
                    String[] strArr = (String[]) ((ArrayList) C0QM5.LIZ(requireActivity(), avAlbumModelWV)).toArray(new String[0]);
                    if (C776220UQf.LIZ()) {
                        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("107843842", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
                    }
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    CreativePermissionManager.LJJII(fragmentActivityRequireActivity, strArr, 2, new ALambdaS239S0300000_16(this, (AVMediaChooseBaseFragment) composerMob, (Map<String, ? extends Map<String, String>>) aLambdaS847S0100000_16, (Function0<Unit>) 14), new ALambdaS94S0400000_16(strArr, (String[]) this, (AVMediaChooseBaseFragment) composerMob, (Map<String, ? extends Map<String, String>>) aLambdaS847S0100000_16, (Function0<Unit>) 2), new ALambdaS94S0400000_16(strArr, (String[]) this, (AVMediaChooseBaseFragment) composerMob, (Map<String, ? extends Map<String, String>>) aLambdaS847S0100000_16, (Function0<Unit>) 3));
                }
            }
            if (getActivity() != null && xV() != null) {
                ChooseMediaViewModel chooseMediaViewModelXV3 = xV();
                Intrinsics.checkNotNull(chooseMediaViewModelXV3);
                C0QM5.LIZLLL(chooseMediaViewModelXV3, this, new ALambdaS847S0100000_16(this, 218));
                return;
            }
            return;
        }
        List<String> list = C0QNH.LIZ;
        if (C0QNH.LIZJ(wV()) && wV() != null && (mvImageChooseAdapter = this.e) != null) {
            mvImageChooseAdapter.I = true;
        }
        CV();
    }

    public final void NV(boolean z) {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.B = z;
        }
    }

    public final void PV(AvAlbumModel avAlbumModel) {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.LLLLZLLIL(avAlbumModel);
        }
    }

    public final void VV(MyMediaModel myMediaModel) {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.LLLZ(myMediaModel);
        }
    }

    public final void OV(Runnable runnable) {
        this.f8586t = runnable;
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.N = runnable;
        }
    }

    public final void vV(boolean z) {
        this.d = z;
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.LLLLLILLIL(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (wV() != null) {
            outState.putParcelable("AvAlbumModel", wV());
        }
    }

    public MvImageChooseAdapter uV(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        return new MvImageChooseAdapter(getContext(), avAlbumModel.V2, FV(), this.d, this instanceof ChoosePhotoFragment, this.r, this.u);
    }

    public final void BV(MyMediaModel myMediaModel) {
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null && myMediaModel != null) {
            if (myMediaModel.b >= 0 || ((ArrayList) mvImageChooseAdapter.i).contains(myMediaModel)) {
                if (myMediaModel.b < 0) {
                    ArrayList arrayList = (ArrayList) mvImageChooseAdapter.i;
                    mvImageChooseAdapter.LLLZI((MyMediaModel) arrayList.get(arrayList.indexOf(myMediaModel)), -1);
                } else {
                    mvImageChooseAdapter.LLLZI(myMediaModel, -1);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.o = z;
        C418110GKw tag = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append((String) this.z.getValue());
        sb.append("] setUserVisibleHint:");
        sb.append(z);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.p && !this.q) {
            EV();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        MvImageChooseAdapter mvImageChooseAdapter = this.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.e = true;
            int screenWidth = UIUtils.getScreenWidth(getContext());
            AvAlbumModel avAlbumModelWV = wV();
            if (avAlbumModelWV != null) {
                i3 = avAlbumModelWV.V2;
            } else {
                i3 = 3;
            }
            int i4 = screenWidth / i3;
            mvImageChooseAdapter.j = i4;
            mvImageChooseAdapter.R = i4;
            mvImageChooseAdapter.S = i4;
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                RecyclerView recyclerView2 = this.h;
                RecyclerView.ViewHolder childViewHolder = null;
                if (recyclerView2 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, i5) != null) {
                    RecyclerView recyclerView3 = this.h;
                    if (recyclerView3 != null) {
                        Intrinsics.checkNotNull(recyclerView3);
                        childViewHolder = recyclerView3.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView3, i5));
                    }
                    Intrinsics.checkNotNull(childViewHolder, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
                    ViewGroup.LayoutParams layoutParams = childViewHolder.itemView.getLayoutParams();
                    MvImageChooseAdapter mvImageChooseAdapter2 = this.e;
                    if (mvImageChooseAdapter2 != null) {
                        i = mvImageChooseAdapter2.j;
                    } else {
                        i = 0;
                    }
                    layoutParams.width = i;
                    if (mvImageChooseAdapter2 != null) {
                        i2 = mvImageChooseAdapter2.j;
                    } else {
                        i2 = 0;
                    }
                    layoutParams.height = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childViewHolder.itemView, layoutParams);
                }
            }
        }
    }

    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "album_fragment_on_create", null, 4, null);
        if (bundle != null && getFragmentManager() != null) {
            List<Fragment> fragments = requireFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AVMediaChooseBaseFragment: onCreate fragment = ");
            sb.append(fragments.size());
            C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
            FragmentTransaction fragmentTransactionBeginTransaction = requireFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            if (Lists.notEmpty(fragments)) {
                for (Fragment fragment : fragments) {
                    if ((fragment instanceof ChooseAlbumFragmentV2) || (fragment instanceof ChooseAllFragment) || (fragment instanceof ChooseVideoFragment) || (fragment instanceof ChoosePhotoFragment)) {
                        fragmentTransactionBeginTransaction.remove(fragment);
                    }
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    public final void TV(final Function0<Unit> function0) {
        MvImageChooseAdapter mvImageChooseAdapter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (getActivity() == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        View rootView = getRootView();
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d023f, (ViewGroup) rootView, false);
        View rootView2 = getRootView();
        Intrinsics.checkNotNull(rootView2, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) rootView2).addView(this.n);
        View view = this.n;
        if (view != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_a) != null) {
            DefaultAlbumFlavorService.LJ().LIZLLL();
        }
        View view2 = this.n;
        if (view2 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s___res_0x7f0a7eb8) != null) {
            DefaultAlbumFlavorService.LJ().LIZJ();
        }
        View view3 = this.n;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v3x)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment$showPermissionGuide$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, AVMediaChooseBaseFragment$showPermissionGuide$3.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(AVMediaChooseBaseFragment$showPermissionGuide$3 aVMediaChooseBaseFragment$showPermissionGuide$3, View view4) {
                    String simpleName;
                    String[] strArr;
                    if (aVMediaChooseBaseFragment$showPermissionGuide$3.a.getActivity() != null) {
                        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
                            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
                        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
                        } else {
                            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
                        }
                        if (C776220UQf.LIZ()) {
                            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("107843842", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
                        }
                        FragmentActivity fragmentActivityRequireActivity = aVMediaChooseBaseFragment$showPermissionGuide$3.a.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        CreativePermissionManager.LJJII(fragmentActivityRequireActivity, strArr, 2, new ALambdaS900S0100000_16(function0, (Function0<Unit>) 162), AFLambdaS371S0000000_16.get$arr$(64), new ALambdaS900S0100000_16(aVMediaChooseBaseFragment$showPermissionGuide$3.a, 163));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(aVMediaChooseBaseFragment$showPermissionGuide$3.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.fra.AVMediaChooseBaseFragment$showPermissionGuide$3", "com_ss_android_ugc_aweme_album_ui_fragment_AVMediaChooseBaseFragment$showPermissionGuide$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        List<String> list = C0QNH.LIZ;
        if (C0QNH.LIZJ(wV()) && (mvImageChooseAdapter = this.e) != null) {
            mvImageChooseAdapter.I = false;
            mvImageChooseAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        boolean z;
        int i;
        MvImageChooseAdapter mvImageChooseAdapter;
        super.onActivityCreated(bundle);
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        IPerfStepMonitor.DefaultImpls.step$default(perfStepMonitor, "creative_tools_pref_path_album_first_frame", "album_on_activity_created", null, 4, null);
        final AvAlbumModel avAlbumModelWV = wV();
        if (avAlbumModelWV != null && getContext() != null) {
            MvImageChooseAdapter mvImageChooseAdapterUV = uV(avAlbumModelWV);
            this.e = mvImageChooseAdapterUV;
            if (mvImageChooseAdapterUV != null) {
                mvImageChooseAdapterUV.LLLLZLLIL(avAlbumModelWV);
            }
            MvImageChooseAdapter mvImageChooseAdapter2 = this.e;
            if (mvImageChooseAdapter2 != null) {
                mvImageChooseAdapter2.o = JV();
            }
            boolean zLJ = C0QNH.LJ(avAlbumModelWV);
            MvImageChooseAdapter mvImageChooseAdapter3 = this.e;
            if (mvImageChooseAdapter3 != null) {
                mvImageChooseAdapter3.H = zLJ;
            }
            if (C0QNH.LIZLLL(avAlbumModelWV) && !C0QNH.LIZJ(avAlbumModelWV)) {
                z = true;
            } else {
                z = false;
            }
            MvImageChooseAdapter mvImageChooseAdapter4 = this.e;
            if (mvImageChooseAdapter4 != null) {
                mvImageChooseAdapter4.I = z;
            }
            Runnable runnable = new Runnable() { // from class: X.0GeM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.a;
                    aVMediaChooseBaseFragment.getClass();
                    IExternalService iExternalServiceEnsureReady = IExternalService.Companion.ensureReady();
                    Context contextRequireContext = aVMediaChooseBaseFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    iExternalServiceEnsureReady.asyncServiceWithActivity(contextRequireContext, "direct_shoot", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment$gotoRecordActivity$1
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onDismiss() {
                            IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onFailed() {
                            IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onOK() {
                            IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:91:0x0190, code lost:
                        
                            if (kotlin.jvm.internal.Intrinsics.areEqual(r10, "single_song") == false) goto L70;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
                        /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
                        /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
                        /* JADX WARN: Removed duplicated region for block: B:60:0x00e5  */
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r73, long r74) {
                            /*
                                Method dump skipped, instructions count: 1778
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment$gotoRecordActivity$1.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
                        }
                    });
                }
            };
            this.s = runnable;
            if (mvImageChooseAdapter4 != null) {
                mvImageChooseAdapter4.f8587J = runnable;
            }
            OV(this.f8586t);
            MvImageChooseAdapter mvImageChooseAdapter5 = this.e;
            if (mvImageChooseAdapter5 != null) {
                C0QUI c0qui = new C0QUI() { // from class: X.0QMf
                    @Override // X.C0QUI
                    public final void LIZ(int i2, long j) {
                        C418110GKw c418110GKw = C418110GKw.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFirstScreenThumbnailLoadListener() called with: currentTime = ");
                        sb.append(j);
                        sb.append(", size = ");
                        sb.append(i2);
                        StringBuilderCache.release(sb);
                        C1G59.LJFF(c418110GKw, "deskid");
                        ChooseMediaViewModel chooseMediaViewModelXV = this.LIZ.xV();
                        if (chooseMediaViewModelXV != null) {
                            chooseMediaViewModelXV.yl1(false);
                        }
                    }
                };
                ((ArrayList) mvImageChooseAdapter5.V0).add(c0qui);
                if (mvImageChooseAdapter5.W) {
                    c0qui.LIZ(mvImageChooseAdapter5.V, System.currentTimeMillis());
                }
            }
            int i2 = C673240QMd.LIZ;
            MvImageChooseAdapter mvImageChooseAdapter6 = this.e;
            if (mvImageChooseAdapter6 != null) {
                i = mvImageChooseAdapter6.j;
            } else {
                i = 0;
            }
            C673240QMd.LIZ = i;
            C673240QMd.LIZIZ.storeInt("album_cell_width_key", i);
            WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(null, avAlbumModelWV.V2);
            RecyclerView recyclerView = this.h;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(wrapGridLayoutManager);
                recyclerView.setHasFixedSize(true);
                if (this.j == null) {
                    AvAlbumModel avAlbumModelWV2 = wV();
                    Intrinsics.checkNotNull(avAlbumModelWV2);
                    this.j = new C674560QRf(avAlbumModelWV2.V2, (int) UIUtils.dip2Px(getContext(), 1.0f), false);
                }
                AvAlbumModel avAlbumModelWV3 = wV();
                Intrinsics.checkNotNull(avAlbumModelWV3);
                if (C0QQO.LIZLLL(Integer.valueOf(avAlbumModelWV3.a))) {
                    C674560QRf c674560QRf = this.j;
                    Intrinsics.checkNotNull(c674560QRf);
                    c674560QRf.c = (int) UIUtils.dip2Px(getContext(), 12.0f);
                }
                C674560QRf c674560QRf2 = this.j;
                Intrinsics.checkNotNull(c674560QRf2);
                recyclerView.addItemDecoration(c674560QRf2);
                MvImageChooseAdapter mvImageChooseAdapter7 = this.e;
                if (mvImageChooseAdapter7 != null) {
                    mvImageChooseAdapter7.x = recyclerView;
                }
                recyclerView.setAdapter(mvImageChooseAdapter7);
            }
            MvImageChooseAdapter mvImageChooseAdapter8 = this.e;
            if (mvImageChooseAdapter8 != null) {
                mvImageChooseAdapter8.f8591m = new C0QMV() { // from class: X.0QMW
                    @Override // X.C0QMV
                    public final void LIZ(View view, MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                        C0QXV c0qxvJV = this.LIZ.JV();
                        if (myMediaModel != null && c0qxvJV != null) {
                            if (!this.LIZ.d && !avAlbumModelWV.Q4) {
                                c0qxvJV.LJIIJ(myMediaModel, vEVideoFileInfo);
                            } else {
                                c0qxvJV.LJIILLIIL(myMediaModel, view);
                            }
                        }
                    }
                };
            }
            if (MaterialFollowupAlbumAbilityUnified.LIZ() && (mvImageChooseAdapter = this.e) != null) {
                mvImageChooseAdapter.n = new InterfaceC676170QXk() { // from class: X.0QMc
                    @Override // X.InterfaceC676170QXk
                    public final void LIZ(View view, MyMediaModel myMediaModel) {
                        C0QXV c0qxvJV = this.LIZ.JV();
                        if (myMediaModel != null && c0qxvJV != null) {
                            c0qxvJV.LJIILLIIL(myMediaModel, view);
                        }
                    }
                };
            }
            ChooseMediaViewModel chooseMediaViewModelXV = xV();
            if (chooseMediaViewModelXV != null) {
                chooseMediaViewModelXV.Zk1(this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment$initData$6
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((ChooseMediaState) obj).getEditMediaModelState();
                    }
                }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 161));
            }
        }
        this.p = true;
        if (SV()) {
            if (this.o && !this.q) {
                EV();
            }
        } else if (!this.q) {
            EV();
        }
        IPerfStepMonitor.DefaultImpls.step$default(perfStepMonitor, "creative_tools_pref_path_album_first_frame", "album_on_activity_created_end", null, 4, null);
    }

    public static void RV(AVMediaChooseBaseFragment aVMediaChooseBaseFragment, boolean z) {
        MvImageChooseAdapter mvImageChooseAdapter = aVMediaChooseBaseFragment.e;
        if (mvImageChooseAdapter != null) {
            mvImageChooseAdapter.I = z;
        }
    }

    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = System.currentTimeMillis();
        super.onViewCreated(view, bundle);
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "album_on_view_created", null, 4, null);
    }

    public final void KV(MyMediaModel myMediaModel, boolean z) {
        if (myMediaModel == null) {
            return;
        }
        if (z) {
            if (!this.r.contains(myMediaModel)) {
                this.r.add(myMediaModel);
            }
            MvImageChooseAdapter mvImageChooseAdapter = this.e;
            if (mvImageChooseAdapter != null) {
                if (!((ArrayList) mvImageChooseAdapter.i).contains(myMediaModel)) {
                    ((ArrayList) mvImageChooseAdapter.i).add(myMediaModel);
                }
                mvImageChooseAdapter.LLLLLZL();
                return;
            }
            return;
        }
        this.r.remove(myMediaModel);
        MvImageChooseAdapter mvImageChooseAdapter2 = this.e;
        if (mvImageChooseAdapter2 == null) {
            return;
        }
        mvImageChooseAdapter2.LLLZ(myMediaModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void MV(java.util.List<com.ss.android.ugc.aweme.album.model.MyMediaModel> r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment.MV(java.util.List, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RecyclerView.RecycledViewPool recycledViewPool;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (requireActivity() instanceof C0QLV) {
            KeyEventDispatcher.Component componentRequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ((C0QLV) componentRequireActivity).getInflater().LIZ(this.v);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, this.v, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "<set-?>");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.lgo);
        this.h = recyclerView;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != null && (recycledViewPool = recyclerView2.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(0, 40);
        }
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.r_o);
        this.l = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.r_p);
        if ((this.h instanceof FastScrollRecyclerView) && wV() != null) {
            RecyclerView recyclerView3 = this.h;
            Intrinsics.checkNotNull(recyclerView3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView");
            AvAlbumModel avAlbumModelWV = wV();
            Intrinsics.checkNotNull(avAlbumModelWV);
            ((FastScrollRecyclerView) recyclerView3).setFastScrollEnabled(avAlbumModelWV.T2);
            RecyclerView recyclerView4 = this.h;
            Intrinsics.checkNotNull(recyclerView4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView");
            ((FastScrollRecyclerView) recyclerView4).setFastScrollListener(this.x);
        }
        return getRootView();
    }
}
