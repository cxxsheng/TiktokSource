package com.ss.android.ugc.closefriends.camera;

import X.C015Z;
import X.C1372560liF;
import X.C1770500w45;
import X.C1770760w4V;
import X.C1770930w4m;
import X.C1771010w4u;
import X.C1771120w55;
import X.C1771160w59;
import X.C1771850w6G;
import X.C1772470w7G;
import X.C1772690w7c;
import X.C1772870w7u;
import X.C1795780wir;
import X.C433780Gsv;
import X.C730390SeA;
import X.C967803jd;
import X.InterfaceC1770920w4l;
import X.InterfaceC1771070w50;
import X.InterfaceC1771180w5B;
import Y.ACallableS1S1002000_35;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.TouchDelegateFrameLayout;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.closefriends.editor.MomentEdit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class MomentCameraFragment extends Fragment implements IMomentCameraFragment, SceneInterface {
    public IMomentCameraFragment.OnStateChangeListener c;
    public MomentCameraStageViewModel d;
    public C1770930w4m e;
    public TouchDelegateFrameLayout k;
    public InterfaceC1771070w50 l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1771180w5B f13778m;
    public C1372560liF n;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 313));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 314));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 311));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 312));
    public int o = 1;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void attachTabHost(ViewGroup viewGroup) {
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final Fragment getFragment() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/closefriends/camera/MomentCameraFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MomentCameraFragment";
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void initPermissionLayout(ViewGroup viewGroup, ImageView imageView, Function0<Unit> onShow, Function1<? super Function0<Unit>, Unit> onReady) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
    }

    public void xV(int i) {
    }

    public void zV() {
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void nav2DefaultTab() {
        IMomentCameraFragment.DefaultImpls.nav2DefaultTab(this);
    }

    public final C1771120w55 uV() {
        return (C1771120w55) this.h.getValue();
    }

    public final MomentPublishViewModel vV() {
        return (MomentPublishViewModel) this.f.getValue();
    }

    public final MomentShootViewModel wV() {
        return (MomentShootViewModel) this.g.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        MomentPageStage momentPageStage;
        MomentPublishViewModel momentPublishViewModelVV;
        MomentEdit momentEdit;
        super.onPause();
        MomentCameraStageViewModel momentCameraStageViewModel = this.d;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.PUBLISH && (momentPublishViewModelVV = vV()) != null && (momentEdit = momentPublishViewModelVV.p) != null) {
            momentEdit.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public boolean dealBackPressed() {
        int i;
        MomentPageStage momentPageStage;
        MomentCameraStageViewModel momentCameraStageViewModel = this.d;
        if (momentCameraStageViewModel != null && (momentPageStage = momentCameraStageViewModel.b) != null) {
            i = C1771010w4u.LIZ[momentPageStage.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i == 2) {
                return true;
            }
        } else {
            MomentPublishViewModel momentPublishViewModelVV = vV();
            if (momentPublishViewModelVV != null) {
                C1770930w4m c1770930w4m = this.e;
                if (c1770930w4m != null && c1770930w4m.a) {
                    C1771850w6G.LJIIIZ("click back on publish page, translating");
                    return true;
                }
                momentPublishViewModelVV.delete();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        MomentPageStage momentPageStage;
        MomentPublishViewModel momentPublishViewModelVV;
        MomentEdit momentEdit;
        super.onDestroy();
        wV().onCleared();
        MomentCameraStageViewModel momentCameraStageViewModel = this.d;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.PUBLISH && (momentPublishViewModelVV = vV()) != null && (momentEdit = momentPublishViewModelVV.p) != null) {
            momentEdit.destroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        MomentPageStage momentPageStage;
        MomentEdit momentEdit;
        super.onResume();
        MomentCameraStageViewModel momentCameraStageViewModel = this.d;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.PUBLISH) {
            MomentPublishViewModel momentPublishViewModelVV = vV();
            if (momentPublishViewModelVV != null && (momentEdit = momentPublishViewModelVV.p) != null) {
                momentEdit.replay();
            }
        } else {
            String str = C1770500w45.LIZ;
            C1770500w45.LIZLLL = System.currentTimeMillis();
        }
        InterfaceC1771180w5B interfaceC1771180w5B = this.f13778m;
        if (interfaceC1771180w5B != null) {
            interfaceC1771180w5B.LJIIIIZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void updatePermissionStatusIfNeed() {
        InterfaceC1771070w50 interfaceC1771070w50;
        int iIntValue;
        MomentShootInfo momentShootInfo;
        Integer permissionType;
        if (C1795780wir.LIZ().LJIIIIZZ().LJIILL() && (interfaceC1771070w50 = this.l) != null) {
            MomentPublishViewModel momentPublishViewModelVV = vV();
            if (momentPublishViewModelVV != null && (momentShootInfo = momentPublishViewModelVV.d) != null && (permissionType = momentShootInfo.getPermissionType()) != null) {
                iIntValue = permissionType.intValue();
            } else {
                iIntValue = C1772470w7G.LJ;
            }
            interfaceC1771070w50.LJIIJ(iIntValue);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1771850w6G.LJIIIZ("camera page create");
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void setViewBackgroundColor(int i) {
        InterfaceC1771180w5B interfaceC1771180w5B;
        if (this.o == 1 && (interfaceC1771180w5B = this.f13778m) != null) {
            interfaceC1771180w5B.setViewBackgroundColor(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C1770930w4m c1770930w4m;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.d == null) {
            this.d = C1771160w59.LIZ(getActivity());
        }
        if (this.e == null) {
            if (getActivity() == null) {
                c1770930w4m = null;
            } else {
                c1770930w4m = (C1770930w4m) ViewModelProviders.of(this).get(C1770930w4m.class);
            }
            this.e = c1770930w4m;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void setCameraViewAlpha(float f) {
        InterfaceC1770920w4l interfaceC1770920w4l;
        int i = 0;
        if (this.o == 1) {
            interfaceC1770920w4l = this.f13778m;
        } else {
            interfaceC1770920w4l = this.l;
        }
        if (interfaceC1770920w4l != null) {
            interfaceC1770920w4l.getRootContainerView().setAlpha(f);
            View rootContainerView = interfaceC1770920w4l.getRootContainerView();
            if (f <= 0.0f) {
                i = 4;
            }
            rootContainerView.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void setCameraSwitch(boolean z) {
        MomentPageStage momentPageStage;
        MomentPageStage momentPageStage2;
        if (z) {
            if (this.o == 1) {
                momentPageStage = MomentPageStage.SHOOT;
            } else {
                momentPageStage = MomentPageStage.PUBLISH;
            }
        } else {
            momentPageStage = MomentPageStage.CONSUME;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set camera fragment visible:");
        sb.append(z);
        sb.append(", stage:");
        MomentCameraStageViewModel momentCameraStageViewModel = this.d;
        MomentPageStage momentPageStage3 = null;
        if (momentCameraStageViewModel != null) {
            momentPageStage2 = momentCameraStageViewModel.b;
        } else {
            momentPageStage2 = null;
        }
        sb.append(momentPageStage2);
        sb.append(" -> ");
        sb.append(momentPageStage);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        MomentCameraStageViewModel momentCameraStageViewModel2 = this.d;
        if (momentCameraStageViewModel2 != null) {
            momentPageStage3 = momentCameraStageViewModel2.b;
        }
        if (momentPageStage3 != momentPageStage && momentCameraStageViewModel2 != null) {
            momentCameraStageViewModel2.onStageChange(momentPageStage);
        }
        if (momentPageStage == MomentPageStage.SHOOT) {
            String str = C1770500w45.LIZ;
            C1770500w45.LIZLLL = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<MomentStageChangeEvent> mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!new C1770760w4V().LIZ() && C1772690w7c.LIZ()) {
            TouchDelegateFrameLayout touchDelegateFrameLayout = (TouchDelegateFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iw3);
            this.k = touchDelegateFrameLayout;
            if (touchDelegateFrameLayout != null) {
                touchDelegateFrameLayout.setOnInterceptTouchDelegate(new ALambdaS919S0100000_35(this, 167));
            }
            if (C015Z.LIZ() && this.n == null) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    C1372560liF c1372560liF = (C1372560liF) activity.findViewById(R.id._6n_res_0x7f0a056e);
                    if (c1372560liF != null) {
                        this.n = c1372560liF;
                    } else {
                        C1372560liF c1372560liF2 = new C1372560liF(activity);
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        c1372560liF2.setId(R.id._6n_res_0x7f0a056e);
                        SceneContextHookUtil.setViewInvokePoint(c1372560liF2, "com.ss.android.ugc.closefriends.camera.MomentCameraFragment.initEditTextStickerView()");
                        View view2 = c1372560liF2.getView();
                        if (view2 != null) {
                            view2.setPadding(0, UIUtils.getStatusBarHeight(getContext()), 0, 0);
                        }
                        ((ViewGroup) activity.findViewById(android.R.id.content)).addView(c1372560liF2, layoutParams);
                        this.n = c1372560liF2;
                    }
                }
                C1372560liF c1372560liF3 = this.n;
                if (c1372560liF3 != null) {
                    c1372560liF3.setListener(new MomentCameraFragment$initEditTextStickerView$2(this));
                }
            }
            AV(this, 1, 0, 6);
            MomentCameraStageViewModel momentCameraStageViewModel = this.d;
            if (momentCameraStageViewModel != null) {
                momentCameraStageViewModel.Yk1(this, new ALambdaS919S0100000_35(this, 162));
            }
            MomentCameraStageViewModel momentCameraStageViewModel2 = this.d;
            if (momentCameraStageViewModel2 != null) {
                momentCameraStageViewModel2.Zk1(this, new ALambdaS919S0100000_35(this, 163));
            }
            MomentCameraStageViewModel momentCameraStageViewModel3 = this.d;
            if (momentCameraStageViewModel3 != null && (mutableLiveData2 = momentCameraStageViewModel3.e) != null) {
                mutableLiveData2.observe(getViewLifecycleOwner(), new C433780Gsv(new ALambdaS919S0100000_35(this, 164)));
            }
            wV().i.observe(getViewLifecycleOwner(), new C433780Gsv(new ALambdaS919S0100000_35(this, 165)));
            MomentPublishViewModel momentPublishViewModelVV = vV();
            if (momentPublishViewModelVV != null && (mutableLiveData = momentPublishViewModelVV.i) != null) {
                mutableLiveData.observe(getViewLifecycleOwner(), new C433780Gsv(new ALambdaS919S0100000_35(this, 166)));
            }
            if (C015Z.LIZ()) {
                CanvasBgResManager canvasBgResManager = CanvasBgResManager.a;
                Context applicationContext = view.getContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                canvasBgResManager.LIZJ(applicationContext);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1064, viewGroup, false);
    }

    public final void BV(final MomentShootInfo momentShootInfo, String originPath, final Function1<? super MomentShootInfo, Unit> function1) {
        final int i;
        int i2 = C1771010w4u.LIZIZ[wV().bl1().ordinal()];
        final int i3 = 1080;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 1920;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 810;
            }
        } else {
            i = 1080;
        }
        final Function1<Bitmap, Unit> function12 = new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.MomentCameraFragment$updateCanvasBg$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                Bitmap it = bitmap;
                Intrinsics.checkNotNullParameter(it, "it");
                MomentShootInfo momentShootInfo2 = momentShootInfo;
                int i4 = i3;
                int i5 = i;
                momentShootInfo2.setVideoType(25);
                momentShootInfo2.setSourceType(PublishMediaType.CONTENT_TYPE_TEXT);
                momentShootInfo2.setPhotoBitmap(it);
                momentShootInfo2.setCanvasWidth(Integer.valueOf(i4));
                momentShootInfo2.setCanvasHeight(Integer.valueOf(i5));
                function1.invoke(momentShootInfo);
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Task.callInBackground(new ACallableS1S1002000_35(originPath, i, 0)).continueWith(new Continuation() { // from class: X.02hW
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Object result = task.getResult();
                Intrinsics.checkNotNull(result, "null cannot be cast to non-null type android.graphics.Bitmap");
                function12.invoke(result);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        ArrayList parcelableArrayListExtra;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 1026 && i2 == -1 && intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data")) != null && !parcelableArrayListExtra.isEmpty()) {
            AV(this, 3, 0, 6);
            String strConvertUriToPath = BdFileUtils.convertUriToPath(requireContext(), Uri.parse(((MediaModel) CollectionsKt___CollectionsKt.first((List) parcelableArrayListExtra)).getFileLocalUriPath()));
            InterfaceC1771070w50 interfaceC1771070w50 = this.l;
            if (interfaceC1771070w50 != null) {
                Intrinsics.checkNotNull(strConvertUriToPath);
                interfaceC1771070w50.LJFF(null, strConvertUriToPath);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    public static void AV(MomentCameraFragment momentCameraFragment, int i, int i2, int i3) {
        boolean z;
        MomentCameraStageViewModel momentCameraStageViewModel;
        View rootContainerView;
        NLEEditor nLEEditorZk1;
        NLEEditor nLEEditorZk12;
        NLEModel nLEModelLJIIIZ;
        NLEEditor nLEEditorZk13;
        NLEModel nLEModelLJIIIZ2;
        View rootContainerView2;
        MomentCameraStageViewModel momentCameraStageViewModel2;
        View rootContainerView3;
        if ((i3 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        momentCameraFragment.getClass();
        if (i != 1) {
            if (i == 3) {
                String str = C1770500w45.LIZ;
                C1770500w45.LJII = System.currentTimeMillis();
                C1770930w4m c1770930w4m = momentCameraFragment.e;
                if (c1770930w4m != null) {
                    c1770930w4m.a = true;
                }
                momentCameraFragment.xV(i2);
                InterfaceC1771070w50 interfaceC1771070w50 = momentCameraFragment.l;
                if (interfaceC1771070w50 != null) {
                    interfaceC1771070w50.LJII(momentCameraFragment.wV().bl1(), i2);
                }
                InterfaceC1771180w5B interfaceC1771180w5B = momentCameraFragment.f13778m;
                if (interfaceC1771180w5B != null) {
                    interfaceC1771180w5B.LIZ(false);
                }
                InterfaceC1771070w50 interfaceC1771070w502 = momentCameraFragment.l;
                if (interfaceC1771070w502 != null && (rootContainerView3 = interfaceC1771070w502.getRootContainerView()) != null) {
                    C1772870w7u.LJIIL(rootContainerView3);
                }
                InterfaceC1771070w50 interfaceC1771070w503 = momentCameraFragment.l;
                if (interfaceC1771070w503 != null) {
                    interfaceC1771070w503.LIZ(true);
                }
                TransmitHandler transmitHandler = C967803jd.LIZ;
                final ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(momentCameraFragment, 316);
                C967803jd.LIZ.postDelayed(new Runnable() { // from class: X.0JbV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS866S0100000_35.invoke();
                    }
                }, 250L);
                if (z && (momentCameraStageViewModel2 = momentCameraFragment.d) != null) {
                    momentCameraStageViewModel2.onStageChange(MomentPageStage.PUBLISH);
                }
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (momentCameraFragment.f13778m == null) {
                momentCameraFragment.zV();
            } else if (z && (momentCameraStageViewModel = momentCameraFragment.d) != null) {
                momentCameraStageViewModel.onStageChange(MomentPageStage.SHOOT);
            }
            InterfaceC1771180w5B interfaceC1771180w5B2 = momentCameraFragment.f13778m;
            if (interfaceC1771180w5B2 != null && (rootContainerView2 = interfaceC1771180w5B2.getRootContainerView()) != null) {
                C1772870w7u.LJIIL(rootContainerView2);
            }
            InterfaceC1771180w5B interfaceC1771180w5B3 = momentCameraFragment.f13778m;
            if (interfaceC1771180w5B3 != null) {
                interfaceC1771180w5B3.LJIIIZ();
            }
            if (momentCameraFragment.o == 3) {
                C1770500w45.LIZJ = jCurrentTimeMillis;
                C1770500w45.LIZ = "edit_page";
                C1770930w4m c1770930w4m2 = momentCameraFragment.e;
                if (c1770930w4m2 != null) {
                    c1770930w4m2.a = true;
                }
                InterfaceC1771180w5B interfaceC1771180w5B4 = momentCameraFragment.f13778m;
                if (interfaceC1771180w5B4 != null) {
                    interfaceC1771180w5B4.LIZ(true);
                }
                InterfaceC1771070w50 interfaceC1771070w504 = momentCameraFragment.l;
                if (interfaceC1771070w504 != null) {
                    interfaceC1771070w504.LIZ(false);
                }
                TransmitHandler transmitHandler2 = C967803jd.LIZ;
                final ALambdaS866S0100000_35 aLambdaS866S0100000_352 = new ALambdaS866S0100000_35(momentCameraFragment, 315);
                C967803jd.LIZ.postDelayed(new Runnable() { // from class: X.0JbV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS866S0100000_352.invoke();
                    }
                }, 250L);
            } else {
                InterfaceC1771070w50 interfaceC1771070w505 = momentCameraFragment.l;
                if (interfaceC1771070w505 != null && (rootContainerView = interfaceC1771070w505.getRootContainerView()) != null) {
                    C1772870w7u.LIZJ(rootContainerView);
                }
                String str2 = C1770500w45.LIZ;
                C1770500w45.LIZLLL = System.currentTimeMillis();
            }
            C1771850w6G.LJI("IMCameraFragment", "resetStickerData");
            C1771120w55 c1771120w55UV = momentCameraFragment.uV();
            if (c1771120w55UV != null) {
                c1771120w55UV.a = false;
            }
            C1771120w55 c1771120w55UV2 = momentCameraFragment.uV();
            if (c1771120w55UV2 != null) {
                c1771120w55UV2.Yk1();
            }
            momentCameraFragment.vV();
            MomentPublishViewModel momentPublishViewModelVV = momentCameraFragment.vV();
            if (momentPublishViewModelVV != null && (nLEEditorZk12 = momentPublishViewModelVV.Zk1()) != null && (nLEModelLJIIIZ = nLEEditorZk12.LJIIIZ()) != null) {
                Iterator it = ((ArrayList) C730390SeA.LJI(nLEModelLJIIIZ)).iterator();
                while (it.hasNext()) {
                    NLETrack nLETrack = (NLETrack) it.next();
                    MomentPublishViewModel momentPublishViewModelVV2 = momentCameraFragment.vV();
                    if (momentPublishViewModelVV2 != null && (nLEEditorZk13 = momentPublishViewModelVV2.Zk1()) != null && (nLEModelLJIIIZ2 = nLEEditorZk13.LJIIIZ()) != null) {
                        nLEModelLJIIIZ2.LJJLIIIJLLLLLLLZ(nLETrack);
                    }
                }
            }
            MomentPublishViewModel momentPublishViewModelVV3 = momentCameraFragment.vV();
            if (momentPublishViewModelVV3 != null && (nLEEditorZk1 = momentPublishViewModelVV3.Zk1()) != null) {
                nLEEditorZk1.LIZJ();
            }
            MomentPublishViewModel momentPublishViewModelVV4 = momentCameraFragment.vV();
            if (momentPublishViewModelVV4 != null) {
                C1771850w6G.LJI(MomentPublishViewModel.s, "resetSelectedCanvasColor");
                momentPublishViewModelVV4.f13779m = 0;
                momentPublishViewModelVV4.n = null;
            }
        }
        momentCameraFragment.o = i;
    }
}
