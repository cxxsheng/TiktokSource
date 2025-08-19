package com.bytedance.ies.ugc.aweme.horizon.presenter;

import O.O;
import X.C03CW;
import X.C0BRW;
import X.C1259950imc;
import X.C1303190juM;
import X.C1657080t79;
import X.C1660830tDC;
import X.C1664200tId;
import X.C1664360tIt;
import X.C1664620tJJ;
import X.C1665080tK3;
import X.C1665090tK4;
import X.C21629519e6;
import X.C282350AvG;
import X.C997103oM;
import X.InterfaceC1661570tEO;
import X.InterfaceC1661810tEm;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchReportOpt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageGearedStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class HorizonMonitorPresenter extends BaseCommonHorizonPresenter implements HorizonImageLoadListener {
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7703m;
    public boolean n;
    public final C1660830tDC o;
    public final IPinchViewModel p;
    public final C1657080t79 q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onStarted(int i) {
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void reset() {
        super.reset();
        this.l = 0;
    }

    public final InterfaceC1661570tEO LJJIJIIJI() {
        return (InterfaceC1661570tEO) this.r.getValue();
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1661570tEOLJJIJIIJI != null) {
            interfaceC1661570tEOLJJIJIIJI.unbind();
        }
        this.f7703m = false;
        this.n = false;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onBlurHashCompleted(C1664360tIt params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (!getCommonHorizonItemViewModel().d) {
            this.l++;
        }
    }

    public static void LJJIJIIJIL(HorizonImageLoadParams horizonImageLoadParams) {
        if (!((Boolean) PhotoFirstLaunchReportOpt.LIZ.getValue()).booleanValue() || C1259950imc.LJJIIZI) {
            return;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJIIJ("photo_feed_total")) {
            return;
        }
        c1259950imc.LJ(horizonImageLoadParams.getDuration(), "photo_image_load_duration");
        c1259950imc.LIZIZ("photo_image_origin", Integer.valueOf(horizonImageLoadParams.LJIIIZ));
        c1259950imc.LJ(System.currentTimeMillis() - c1259950imc.LJIIIIZZ, "photo_feed_total");
        PhotosService.LIZIZ.LJJJJI();
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onFailed(HorizonImageLoadParams params) throws JSONException {
        int i;
        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ;
        C1664620tJJ c1664620tJJLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        LJJIJIIJIL(params);
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1661570tEOLJJIJIIJI != null && (interfaceC1661810tEmLIZIZ = interfaceC1661570tEOLJJIJIIJI.LIZIZ()) != null && (c1664620tJJLIZ = interfaceC1661810tEmLIZIZ.LIZ(params.LJ)) != null) {
            i = c1664620tJJLIZ.LIZLLL;
        } else {
            i = 1;
        }
        params.LJIIIIZZ = i;
        C1664200tId.LIZ(params, CollectionsKt__CollectionsJVMKt.listOf(new C03CW(getAweme(), getEventType())));
        JSONObject jSONObject = new JSONObject();
        params.LIZ(jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("image_play_fail", jSONObject, "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "reportLoadFailed", "(Lcom/ss/android/ugc/aweme/horizon/model/HorizonImageLoadParams;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonMonitorPresenter(CommonHorizonParams params) {
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            new StringBuilder();
            String name = C1660830tDC.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1660830tDC.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1660830tDC.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.hor12", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.o = (C1660830tDC) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(params, 64));
        this.q = C1303190juM.LIZ(params.getFeedItemFragment());
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        Fragment fragment2 = params.getFragment();
        this.p = feedPinchService.getPinchViewModel(fragment2 != null ? fragment2.getActivity() : null, params.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onCompleted(HorizonImageLoadParams params) throws JSONException {
        int i;
        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ;
        C1664620tJJ c1664620tJJLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        LJJIJIIJIL(params);
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1661570tEOLJJIJIIJI != null && (interfaceC1661810tEmLIZIZ = interfaceC1661570tEOLJJIJIIJI.LIZIZ()) != null && (c1664620tJJLIZ = interfaceC1661810tEmLIZIZ.LIZ(params.LJ)) != null) {
            i = c1664620tJJLIZ.LIZLLL;
        } else {
            i = 1;
        }
        params.LJIIIIZZ = i;
        C1664200tId.LIZ(params, CollectionsKt__CollectionsJVMKt.listOf(new C03CW(getAweme(), getEventType())));
        boolean z = !this.f7703m;
        if (params.LIZIZ == 0) {
            LruCache<String, C1665090tK4> lruCache = C1665080tK3.LIZ;
            C1665080tK3.LIZIZ((int) params.getDuration(), Integer.valueOf(params.LJIIIZ), params.getAid(), z);
        }
        if (!this.f7703m) {
            JSONObject jSONObject = new JSONObject();
            params.LIZ(jSONObject);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slides_first_image_load_finished", jSONObject, "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "reportFirstImageLoad", "(Lcom/ss/android/ugc/aweme/horizon/model/HorizonImageLoadParams;)V", "0");
            C1657080t79 c1657080t79 = this.q;
            if (c1657080t79 != null) {
                c1657080t79.Zk1(false);
            }
            IPinchViewModel iPinchViewModel = this.p;
            if (iPinchViewModel != null) {
                iPinchViewModel.FP();
            }
            this.f7703m = true;
        }
        if (getCommonHorizonItemViewModel().Zk1() && !this.n) {
            params.LJJIJ = this.l;
            this.l = 0;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skipped_cnt", params.LJJIJ);
            params.LIZ(jSONObject2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slides_first_frame_visible", jSONObject2, "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "reportFirstImageFrameVisible", "(Lcom/ss/android/ugc/aweme/horizon/model/HorizonImageLoadParams;)V", "0");
            this.n = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        String aid;
        String desc;
        Integer numValueOf;
        Integer numValueOf2;
        Aweme aweme;
        List<ImageGearedStruct> list;
        ImageGearedStruct imageGearedStruct;
        List<ImageUrlStruct> list2;
        Aweme aweme2;
        List<ImageUrlStruct> list3;
        Aweme aweme3;
        Aweme aweme4;
        List<ImageUrlStruct> list4;
        Intrinsics.checkNotNullParameter(model, "model");
        CommonHorizonParams params = getParams();
        Integer numValueOf3 = null;
        if (C21629519e6.LJJJJZI(params.getAweme())) {
            C1660830tDC c1660830tDC = this.o;
            if (c1660830tDC != null) {
                c1660830tDC.a = null;
            }
        } else {
            C1660830tDC c1660830tDC2 = this.o;
            if ((c1660830tDC2 == null || c1660830tDC2.a == null) && params.LJ != null && params.getCommonHorizonView() != null) {
                C1660830tDC c1660830tDC3 = this.o;
                if (c1660830tDC3 != null) {
                    c1660830tDC3.a = new ALambdaS864S0100000_33(this, 63);
                }
                ICommonHorizonView commonHorizonView = params.getCommonHorizonView();
                if (commonHorizonView != null) {
                    String uniqueKey = commonHorizonView.getUniqueKey();
                    InterfaceC1661570tEO playMob = LJJIJIIJI();
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    Intrinsics.checkNotNullParameter(playMob, "playMob");
                    C282350AvG.LIZ.put(uniqueKey, new WeakReference<>(playMob));
                    final LifecycleOwner lifecycleOwner = params.LIZ;
                    if (lifecycleOwner != null) {
                        final String uniqueKey2 = commonHorizonView.getUniqueKey();
                        new ByteXGenericLifecycleObserver(lifecycleOwner, uniqueKey2) { // from class: X.0AvF
                            public final LifecycleOwner a;
                            public final String b;

                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    onDestroy();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                            public final void onDestroy() {
                                String uniqueKey3 = this.b;
                                Intrinsics.checkNotNullParameter(uniqueKey3, "uniqueKey");
                                C282350AvG.LIZ.remove(uniqueKey3);
                                this.a.getLifecycle().removeObserver(this);
                            }

                            {
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                                Intrinsics.checkNotNullParameter(uniqueKey2, "uniqueKey");
                                this.a = lifecycleOwner;
                                this.b = uniqueKey2;
                                lifecycleOwner.getLifecycle().addObserver(this);
                            }
                        };
                    }
                }
            }
            LJJIJIIJI().bind(model);
        }
        this.l = 0;
        this.f7703m = false;
        this.n = false;
        Aweme aweme5 = getParams().getAweme();
        if (aweme5 != null && (list4 = aweme5.images) != null && model.LIZJ().size() == list4.size()) {
            return;
        }
        CommonHorizonParams params2 = getParams();
        List<HorizonStruct> listLIZJ = model.LIZJ();
        try {
            JSONObject jSONObject = new JSONObject();
            if (params2 != null && (aweme4 = params2.getAweme()) != null) {
                aid = aweme4.getAid();
            } else {
                aid = null;
            }
            jSONObject.put("aweme_id", aid);
            if (params2 != null && (aweme3 = params2.getAweme()) != null) {
                desc = aweme3.getDesc();
            } else {
                desc = null;
            }
            jSONObject.put("aweme_desc", desc);
            jSONObject.put("event_name", "bind");
            if (params2 != null && (aweme2 = params2.getAweme()) != null && (list3 = aweme2.images) != null) {
                numValueOf = Integer.valueOf(list3.size());
            } else {
                numValueOf = null;
            }
            jSONObject.put("images_size", numValueOf);
            if (params2 != null && (aweme = params2.getAweme()) != null && (list = aweme.imgBitrate) != null && (imageGearedStruct = (ImageGearedStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (list2 = imageGearedStruct.images) != null) {
                numValueOf2 = Integer.valueOf(list2.size());
            } else {
                numValueOf2 = null;
            }
            jSONObject.put("imgBitrate_size", numValueOf2);
            if (listLIZJ != null) {
                numValueOf3 = Integer.valueOf(listLIZJ.size());
            }
            jSONObject.put("photo_model_size", numValueOf3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slides_display_log", jSONObject, "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "reportPhotoSizeLog", "(Lcom/ss/android/ugc/aweme/horizon/model/CommonHorizonParams;Ljava/util/List;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.hor.hol.ima.ut.ima62", "rphsil", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter, com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final void setCurrentPosition(int i, boolean z, long j, boolean z2, boolean z3) {
        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ;
        if (j > 0) {
            View rootView = getParams().getRootView();
            if (rootView != null) {
                TimonTransmit.android_view_View_postDelayed(rootView, new Runnable() { // from class: X.0tEM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ2;
                        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIIJI = this.a.LJJIJIIJI();
                        if (interfaceC1661570tEOLJJIJIIJI != null && (interfaceC1661810tEmLIZIZ2 = interfaceC1661570tEOLJJIJIIJI.LIZIZ()) != null) {
                            interfaceC1661810tEmLIZIZ2.LIZIZ(this.a.getCommonHorizonItemViewModel().getCurrentPosition());
                        }
                    }
                }, j);
                return;
            }
            return;
        }
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1661570tEOLJJIJIIJI == null || (interfaceC1661810tEmLIZIZ = interfaceC1661570tEOLJJIJIIJI.LIZIZ()) == null) {
            return;
        }
        interfaceC1661810tEmLIZIZ.LIZIZ(getCommonHorizonItemViewModel().getCurrentPosition());
    }
}
