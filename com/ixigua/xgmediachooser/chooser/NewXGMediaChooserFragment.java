package com.ixigua.xgmediachooser.chooser;

import X.AbstractC1778210wGW;
import X.AbstractViewOnClickListenerC680810QgO;
import X.C1774500wAX;
import X.C1775630wCM;
import X.C1775640wCN;
import X.C1775650wCO;
import X.C1775660wCP;
import X.C1775720wCV;
import X.C383210EtY;
import X.InterfaceC1775750wCY;
import X.InterfaceC680780QgL;
import Y.AObjectS172S0100000_35;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.xgmediachooser.chooser.NewXGMediaChooserFragment;
import com.ixigua.xgmediachooser.chooser.view.buckets.MediaChooserBucketTitleView;
import com.ixigua.xgmediachooser.chooser.view.buckets.MediaChooserBucketsRecyclerView;
import com.ixigua.xgmediachooser.chooser.view.permission.MediaChooserPermissionController;
import com.ixigua.xgmediachooser.chooser.view.permission.XGMediaChooserPermissionView;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NewXGMediaChooserFragment extends AbstractC1778210wGW implements InterfaceC1775750wCY, InterfaceC680780QgL {
    public C1775630wCM j;
    public MediaChooserBucketTitleView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public View f8213m;
    public boolean n;
    public ViewGroup o;
    public MediaChooserBucketsRecyclerView p;
    public XGMediaChooserPermissionView q;
    public MediaChooserPermissionController r;
    public GalleryRequest s = new GalleryRequest();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8214t = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(77));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(76));
    public final C1775660wCP v = new AbstractViewOnClickListenerC680810QgO() { // from class: X.0wCP
        @Override // X.AbstractViewOnClickListenerC680810QgO
        public final void LIZ(View v) throws Resources.NotFoundException {
            List<C1775640wCN> value;
            MutableLiveData<List<C1775640wCN>> mutableLiveData;
            Intrinsics.checkNotNullParameter(v, "v");
            NewXGMediaChooserFragment newXGMediaChooserFragment = this.e;
            newXGMediaChooserFragment.getClass();
            int id = v.getId();
            MediaChooserBucketTitleView mediaChooserBucketTitleView = newXGMediaChooserFragment.k;
            if (mediaChooserBucketTitleView != null && id == mediaChooserBucketTitleView.getId()) {
                if (!newXGMediaChooserFragment.vV().isHidden()) {
                    MediaChooserBucketsRecyclerView mediaChooserBucketsRecyclerView = newXGMediaChooserFragment.p;
                    if (mediaChooserBucketsRecyclerView != null && mediaChooserBucketsRecyclerView.getVisibility() == 0) {
                        MediaChooserBucketsRecyclerView mediaChooserBucketsRecyclerView2 = newXGMediaChooserFragment.p;
                        if (mediaChooserBucketsRecyclerView2 != null) {
                            mediaChooserBucketsRecyclerView2.LJIJJLI();
                        }
                        MediaChooserBucketTitleView mediaChooserBucketTitleView2 = newXGMediaChooserFragment.k;
                        if (mediaChooserBucketTitleView2 != null) {
                            mediaChooserBucketTitleView2.LIZ();
                            return;
                        }
                        return;
                    }
                    MediaChooserBucketsRecyclerView mediaChooserBucketsRecyclerView3 = newXGMediaChooserFragment.p;
                    if (mediaChooserBucketsRecyclerView3 != null) {
                        C1775630wCM c1775630wCM = newXGMediaChooserFragment.j;
                        if (c1775630wCM != null && (mutableLiveData = c1775630wCM.c) != null) {
                            value = mutableLiveData.getValue();
                        } else {
                            value = null;
                        }
                        mediaChooserBucketsRecyclerView3.setBuckInfoList(value);
                    }
                    MediaChooserBucketsRecyclerView mediaChooserBucketsRecyclerView4 = newXGMediaChooserFragment.p;
                    if (mediaChooserBucketsRecyclerView4 != null) {
                        mediaChooserBucketsRecyclerView4.setVisibility(0);
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(mediaChooserBucketsRecyclerView4.getContext(), R.anim.__res_0x7f010394);
                        animationLoadAnimation.setInterpolator(new PathInterpolator(0.14f, 1.0f, 0.34f, 1.0f));
                        mediaChooserBucketsRecyclerView4.startAnimation(animationLoadAnimation);
                    }
                    MediaChooserBucketTitleView mediaChooserBucketTitleView3 = newXGMediaChooserFragment.k;
                    if (mediaChooserBucketTitleView3 == null) {
                        return;
                    }
                    mediaChooserBucketTitleView3.LIZ();
                    return;
                }
                if (newXGMediaChooserFragment.vV().isAdded()) {
                    return;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = newXGMediaChooserFragment.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.ivb, newXGMediaChooserFragment.vV());
                fragmentTransactionBeginTransaction.commit();
                return;
            }
            View view = newXGMediaChooserFragment.f8213m;
            if (view == null || id != view.getId()) {
                return;
            }
            newXGMediaChooserFragment.finishActivity();
        }
    };

    @Override // X.InterfaceC680780QgL
    public final void gE() {
        finishActivity();
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.n = true;
    }

    public final C1775650wCO vV() {
        return (C1775650wCO) this.u.getValue();
    }

    @Override // X.InterfaceC680780QgL
    public final void Lh() {
        C1775630wCM c1775630wCM = this.j;
        if (c1775630wCM != null && !c1775630wCM.f3742m) {
            c1775630wCM.f3742m = true;
            c1775630wCM.f.observeForever(new C383210EtY(new ALambdaS919S0100000_35(c1775630wCM, 118)));
            BuildersKt__Builders_commonKt.launch$default(c1775630wCM, null, null, new NewXGMediaChooserViewModel$initAlbum$1(c1775630wCM, null), 3, null);
        }
        wV(false);
    }

    public final void wV(boolean z) {
        if (z) {
            XGMediaChooserPermissionView xGMediaChooserPermissionView = this.q;
            if (xGMediaChooserPermissionView != null) {
                xGMediaChooserPermissionView.setVisibility(0);
                return;
            }
            return;
        }
        XGMediaChooserPermissionView xGMediaChooserPermissionView2 = this.q;
        if (xGMediaChooserPermissionView2 == null) {
            return;
        }
        xGMediaChooserPermissionView2.setVisibility(8);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1775630wCM c1775630wCM;
        super.onCreate(bundle);
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        if (viewModelProviderOf != null) {
            c1775630wCM = (C1775630wCM) viewModelProviderOf.get(C1775630wCM.class);
        } else {
            c1775630wCM = null;
        }
        this.j = c1775630wCM;
        if (c1775630wCM != null) {
            c1775630wCM.b = this;
            getLifecycle().addObserver(c1775630wCM);
        }
    }

    @Override // X.InterfaceC1775750wCY
    public final void NU(C1775640wCN bucketInfo, boolean z) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(bucketInfo, "bucketInfo");
        if (z) {
            C1775630wCM c1775630wCM = this.j;
            if (c1775630wCM != null) {
                c1775630wCM.Zk1(bucketInfo);
            }
            MediaChooserBucketTitleView mediaChooserBucketTitleView = this.k;
            if (mediaChooserBucketTitleView != null) {
                mediaChooserBucketTitleView.setText(bucketInfo.LIZ);
            }
        }
        MediaChooserBucketsRecyclerView mediaChooserBucketsRecyclerView = this.p;
        if (mediaChooserBucketsRecyclerView != null) {
            mediaChooserBucketsRecyclerView.LJIJJLI();
        }
        MediaChooserBucketTitleView mediaChooserBucketTitleView2 = this.k;
        if (mediaChooserBucketTitleView2 != null) {
            mediaChooserBucketTitleView2.LIZ();
        }
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<List<C1775640wCN>> mutableLiveData;
        MutableLiveData<List<AlbumInfoSet$MediaInfo>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            C1775630wCM c1775630wCM = this.j;
            if (c1775630wCM != null) {
                getArguments();
                GalleryRequest galleryRequest = C1774500wAX.LIZ;
                C1774500wAX.LIZ = null;
                if (galleryRequest == null) {
                    NewXGMediaChooserFragment newXGMediaChooserFragment = c1775630wCM.b;
                    if (newXGMediaChooserFragment != null) {
                        newXGMediaChooserFragment.finishActivity();
                    }
                } else {
                    c1775630wCM.n = galleryRequest;
                    NewXGMediaChooserFragment newXGMediaChooserFragment2 = c1775630wCM.b;
                    if (newXGMediaChooserFragment2 != null) {
                        newXGMediaChooserFragment2.s = galleryRequest;
                    }
                    c1775630wCM.j.setValue(c1775630wCM.n);
                }
            }
            arguments.getBoolean("selected_material_page", false);
        }
        this.k = (MediaChooserBucketTitleView) findViewById(R.id._5bn_res_0x7f0acb3d);
        this.l = (ViewGroup) findViewById(R.id.ivb);
        this.o = (ViewGroup) findViewById(R.id.qo8);
        this.q = (XGMediaChooserPermissionView) findViewById(R.id.qo7);
        this.f8213m = findViewById(R.id.qo6);
        this.p = (MediaChooserBucketsRecyclerView) findViewById(R.id._5bm_res_0x7f0acb3c);
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0wCR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NewXGMediaChooserFragment newXGMediaChooserFragment3 = this.a;
                    MediaChooserBucketsRecyclerView mediaChooserBucketsRecyclerView = newXGMediaChooserFragment3.p;
                    if (mediaChooserBucketsRecyclerView != null) {
                        mediaChooserBucketsRecyclerView.setBucketUpdatedListener(newXGMediaChooserFragment3);
                    }
                }
            });
        }
        MediaChooserBucketTitleView mediaChooserBucketTitleView = this.k;
        if (mediaChooserBucketTitleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooserBucketTitleView, this.v);
        }
        View view3 = this.f8213m;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, this.v);
        }
        C1775630wCM c1775630wCM2 = this.j;
        if (c1775630wCM2 != null && (mutableLiveData2 = c1775630wCM2.i) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS172S0100000_35(this, 0));
        }
        C1775630wCM c1775630wCM3 = this.j;
        if (c1775630wCM3 != null && (mutableLiveData = c1775630wCM3.c) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS172S0100000_35(this, 1));
        }
        vV().j = this.j;
        vV().p = (C1775720wCV) this.f8214t.getValue();
        vV().k = this.s;
        vV().setArguments(getArguments());
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.ivb, vV());
        fragmentTransactionBeginTransaction.commit();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.r = new MediaChooserPermissionController(activity, this.q, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d4510, (ViewGroup) null);
    }
}
