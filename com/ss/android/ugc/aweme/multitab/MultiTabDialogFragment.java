package com.ss.android.ugc.aweme.multitab;

import O.O;
import X.C08GP;
import X.C08SF;
import X.C1334230kiQ;
import X.C445150HQw;
import X.C840850Wrw;
import X.InterfaceC1228270hxW;
import X.InterfaceC1334260kiT;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.multitab.container.MultiTabBottomSheetBehavior;
import com.ss.android.ugc.aweme.multitab.entity.MultiTabRouterParams;
import com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment;
import com.ss.android.ugc.aweme.multitab.view.MultiTabCoordinatorLayout;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public class MultiTabDialogFragment extends MultiTabInteractDialogFragment implements InterfaceC1334260kiT<View>, C08SF {
    public static final /* synthetic */ int x = 0;
    public MultiTabBottomSheetBehavior r;
    public MultiTabRouterParams u;
    public Function2<? super Boolean, ? super String, Unit> w;
    public final MutableLiveData<Integer> q = new MutableLiveData<>();
    public int s = 75;

    /* renamed from: t, reason: collision with root package name */
    public String f11364t = "00000080";
    public String v = "multi_tab_dialog";

    @Override // X.InterfaceC1334260kiT
    public final void LL() {
    }

    @Override // com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/multitab/MultiTabDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiTabDialogFragment";
    }

    @Override // X.C08SF
    public final String cT() {
        String str = this.v;
        if (str == null) {
            return "multi_tab_dialog";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.q.setValue(null);
        this.q.removeObservers(this);
        super.onDestroy();
    }

    @Override // X.C08SF
    public final void LLIL() {
        ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 431);
        if (PhotosScaleService.INSTANCE.LJI(PhotoScaleScene.POI, aLambdaS859S0100000_28)) {
            return;
        }
        aLambdaS859S0100000_28.invoke();
    }

    @Override // X.InterfaceC1334260kiT
    public final CoordinatorLayout.Behavior<View> LLIIJLIL() {
        String resizeVideo;
        MultiTabBottomSheetBehavior multiTabBottomSheetBehavior = this.r;
        if (multiTabBottomSheetBehavior != null) {
            return multiTabBottomSheetBehavior;
        }
        int iLIZIZ = (C840850Wrw.LIZIZ() * this.s) / 100;
        MultiTabBottomSheetBehavior multiTabBottomSheetBehavior2 = new MultiTabBottomSheetBehavior();
        this.r = multiTabBottomSheetBehavior2;
        MultiTabRouterParams multiTabRouterParams = this.u;
        if (multiTabRouterParams != null) {
            resizeVideo = multiTabRouterParams.getResizeVideo();
        } else {
            resizeVideo = null;
        }
        if (Intrinsics.areEqual(resizeVideo, ProfileManager.VERSION)) {
            final FragmentActivity activity = getActivity();
            final float f = iLIZIZ;
            multiTabBottomSheetBehavior2.w.add(new InterfaceC1228270hxW(activity, f) { // from class: X.19XW
                public final float LIZ;
                public final VideoItemParams LIZIZ;
                public final boolean LIZJ;
                public final int LIZLLL;
                public final VideoScalingParams LJ;
                public final C21588719Uc LJFF;

                /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
                {
                    /*
                        r7 = this;
                        r7.<init>()
                        r7.LIZ = r9
                        if (r8 == 0) goto L57
                        com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
                        java.lang.Object r2 = r0.tryGetCurVideoItemParams(r8)
                        boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
                        if (r0 == 0) goto L57
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r2
                    L15:
                        r7.LIZIZ = r2
                        r3 = 0
                        if (r2 == 0) goto L55
                        X.0tB6 r0 = r2.mFeedContext
                        if (r0 == 0) goto L55
                        com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r1 = r0.feedPlayerContext()
                        if (r1 == 0) goto L55
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
                        boolean r0 = r1.LJIJJLI(r0)
                    L2c:
                        r7.LIZJ = r0
                        if (r8 == 0) goto L34
                        int r3 = r8.hashCode()
                    L34:
                        r7.LIZLLL = r3
                        com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService r2 = com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService.INSTANCE
                        r1 = 1
                        com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene r0 = com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene.POI
                        r2.LJ(r1, r0, r3)
                        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams r1 = new com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams
                        r2 = 0
                        r4 = 0
                        r5 = 0
                        r6 = 96
                        r3 = r2
                        r1.<init>(r2, r3, r4, r5, r6)
                        r7.LJ = r1
                        X.19Uc r1 = new X.19Uc
                        com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType r0 = com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType.POI
                        r1.<init>(r2, r2, r0)
                        r7.LJFF = r1
                        return
                    L55:
                        r0 = 0
                        goto L2c
                    L57:
                        r2 = 0
                        goto L15
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19XW.<init>(androidx.fragment.app.FragmentActivity, float):void");
                }

                @Override // X.InterfaceC1228270hxW
                public final void LIZ(View bottomSheet, float f2) {
                    C1025120cfr c1025120cfr;
                    MutableLiveData<VideoScalingParams> mutableLiveData;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    float height = bottomSheet.getHeight() - f2;
                    VideoItemParams videoItemParams = this.LIZIZ;
                    if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || c1025120cfr.isDetached()) {
                        return;
                    }
                    if (GeneralVideoScalingSettings.LIZ()) {
                        this.LJFF.LIZ = RangesKt___RangesKt.coerceAtMost(height, this.LIZ);
                        C21588719Uc c21588719Uc = this.LJFF;
                        c21588719Uc.LIZIZ = this.LIZ;
                        c21588719Uc.LIZLLL = C14HE.LJIJ;
                        VideoScaleServiceImpl.LIZ().startScaleVideo(this.LIZIZ, this.LJFF);
                        return;
                    }
                    FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
                    if (feedItemFragmentVM == null || (mutableLiveData = feedItemFragmentVM.d5) == null) {
                        return;
                    }
                    VideoScalingParams videoScalingParams = this.LJ;
                    videoScalingParams.LIZ = RangesKt___RangesKt.coerceAtMost(height, this.LIZ);
                    videoScalingParams.LIZIZ = this.LIZ;
                    videoScalingParams.LIZJ = C14HE.LJIJ;
                    videoScalingParams.LJFF = false;
                    videoScalingParams.LJI = true;
                    videoScalingParams.LIZ(PhotoScaleScene.POI);
                    mutableLiveData.setValue(videoScalingParams);
                }

                @Override // X.InterfaceC1228270hxW
                public final void onStateChanged(View bottomSheet, int i) {
                    InterfaceC1659530tB6 interfaceC1659530tB6;
                    VideoItemParams videoItemParams;
                    InterfaceC1659530tB6 interfaceC1659530tB62;
                    InterfaceC1659530tB6 interfaceC1659530tB63;
                    FeedPlayerContext feedPlayerContext;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            if (i != 6) {
                                return;
                            }
                        } else {
                            if (i == 5) {
                                PhotosScaleService.INSTANCE.LJ(false, PhotoScaleScene.POI, this.LIZLLL);
                            }
                            if (!this.LIZJ) {
                                return;
                            }
                            VideoItemParams videoItemParams2 = this.LIZIZ;
                            if ((videoItemParams2 != null && (interfaceC1659530tB63 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB63.feedPlayerContext()) != null && feedPlayerContext.LJIJJLI(videoItemParams2.getAweme())) || (videoItemParams = this.LIZIZ) == null || (interfaceC1659530tB62 = videoItemParams.mFeedContext) == null) {
                                return;
                            }
                            FeedPlayerContext feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext();
                            if (feedPlayerContext2.LJIJI(videoItemParams.getAweme())) {
                                feedPlayerContext2.LJJIL(videoItemParams.getAweme());
                                return;
                            } else {
                                if (!feedPlayerContext2.LJIL(videoItemParams.getAweme())) {
                                    return;
                                }
                                feedPlayerContext2.LJJIJL(videoItemParams.getAweme(), true, null);
                                return;
                            }
                        }
                    }
                    VideoItemParams videoItemParams3 = this.LIZIZ;
                    if (videoItemParams3 == null || (interfaceC1659530tB6 = videoItemParams3.mFeedContext) == null || !interfaceC1659530tB6.feedPlayerContext().LJIJJLI(videoItemParams3.getAweme())) {
                        return;
                    }
                    interfaceC1659530tB6.feedPlayerContext().LJJIJIL(videoItemParams3.getAweme(), true);
                }
            });
        }
        multiTabBottomSheetBehavior2.setPeekHeight(iLIZIZ);
        if (!multiTabBottomSheetBehavior2.d) {
            multiTabBottomSheetBehavior2.d = true;
        }
        this.q.postValue(Integer.valueOf(multiTabBottomSheetBehavior2.a));
        multiTabBottomSheetBehavior2.w.add(new InterfaceC1228270hxW() { // from class: X.0kiU
            public final void LIZIZ() {
                Function2<? super Boolean, ? super String, Unit> function2 = this.LIZ.w;
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, null);
                }
                this.LIZ.w = null;
            }

            @Override // X.InterfaceC1228270hxW
            public final void LIZ(View bottomSheet, float f2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.InterfaceC1228270hxW
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        if (this.LIZ.isAdded()) {
                            this.LIZ.dismissInternal(true, false);
                        }
                        LIZIZ();
                    }
                } else {
                    LIZIZ();
                }
                this.LIZ.q.postValue(Integer.valueOf(i));
            }
        });
        return multiTabBottomSheetBehavior2;
    }

    @Override // X.C08SF
    public final void h(int i) {
        C1334230kiQ c1334230kiQ;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("multi_tab_fragment");
        if ((fragmentFindFragmentByTag instanceof C1334230kiQ) && (c1334230kiQ = (C1334230kiQ) fragmentFindFragmentByTag) != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            MultiTabCoordinatorLayout multiTabCoordinatorLayout = c1334230kiQ.g;
            if (multiTabCoordinatorLayout != null) {
                multiTabCoordinatorLayout.setHandleTouchEvent(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("multi_tab_fragment");
        Bundle bundle2 = null;
        if (!(fragmentFindFragmentByTag instanceof C1334230kiQ) || fragmentFindFragmentByTag == null) {
            C1334230kiQ c1334230kiQ = new C1334230kiQ();
            c1334230kiQ.o = this;
            c1334230kiQ.l = this;
            c1334230kiQ.e = this;
            Bundle bundle3 = new Bundle();
            Bundle arguments = getArguments();
            if (arguments != null) {
                bundle2 = arguments.getBundle("biz_arguments");
            }
            bundle3.putAll(bundle2);
            c1334230kiQ.setArguments(bundle3);
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.f3g, c1334230kiQ, "multi_tab_fragment");
            fragmentTransactionBeginTransaction.show(c1334230kiQ);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Object objCreateFailure;
        int iIntValue;
        String maskBgColor;
        C1334230kiQ c1334230kiQ;
        String heightPercent;
        super.onCreate(bundle);
        this.e = 0;
        this.f = R.style.__res_0x7f120a05;
        try {
            MultiTabRouterParams multiTabRouterParams = this.u;
            if (multiTabRouterParams != null && (heightPercent = multiTabRouterParams.getHeightPercent()) != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(heightPercent));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.mul56", "inarg1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.s;
        }
        this.s = iIntValue;
        MultiTabRouterParams multiTabRouterParams2 = this.u;
        if (multiTabRouterParams2 == null || (maskBgColor = multiTabRouterParams2.getMaskBgColor()) == null) {
            maskBgColor = this.f11364t;
        }
        this.f11364t = maskBgColor;
        this.v = C445150HQw.LIZ();
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("multi_tab_fragment");
        if ((fragmentFindFragmentByTag instanceof C1334230kiQ) && (c1334230kiQ = (C1334230kiQ) fragmentFindFragmentByTag) != null) {
            c1334230kiQ.o = this;
            c1334230kiQ.l = this;
            c1334230kiQ.e = this;
        }
    }

    @Override // X.C08SF
    public final void z2(int i, Function2<? super Boolean, ? super String, Unit> endCallBackOnce) {
        Intrinsics.checkNotNullParameter(endCallBackOnce, "endCallBackOnce");
        MultiTabBottomSheetBehavior multiTabBottomSheetBehavior = this.r;
        if ((multiTabBottomSheetBehavior instanceof MultiTabBottomSheetBehavior) && multiTabBottomSheetBehavior != null) {
            if (i != 0) {
                if (i != 1) {
                    endCallBackOnce.invoke(Boolean.FALSE, "invalid command");
                    return;
                } else if (multiTabBottomSheetBehavior.a != 3) {
                    this.w = endCallBackOnce;
                    multiTabBottomSheetBehavior.setState(3);
                    return;
                } else {
                    endCallBackOnce.invoke(Boolean.TRUE, null);
                    return;
                }
            }
            if (multiTabBottomSheetBehavior.a != 4) {
                this.w = endCallBackOnce;
                multiTabBottomSheetBehavior.setState(4);
            } else {
                endCallBackOnce.invoke(Boolean.TRUE, null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b91, viewGroup, false);
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(O.C("#", C08GP.LIZ(this.f11364t))));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.mul56", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000080");
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
