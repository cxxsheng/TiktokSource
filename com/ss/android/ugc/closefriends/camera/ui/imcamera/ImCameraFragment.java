package com.ss.android.ugc.closefriends.camera.ui.imcamera;

import X.C0H56;
import X.C1404400mXb;
import X.C1771280w5L;
import X.C1771530w5k;
import X.C1771850w6G;
import X.C1772870w7u;
import X.C512690Jwu;
import X.InterfaceC1771070w50;
import X.InterfaceC1771180w5B;
import android.animation.Animator;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.publish.location.IMLocationConstraintLayout;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.TouchDelegateFrameLayout;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.closefriends.camera.MomentCameraFragment;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImCameraFragment extends MomentCameraFragment {
    public static final /* synthetic */ int y = 0;
    public IMomentCameraImCallback p;
    public boolean u;
    public boolean v;
    public Uri w;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 336));
    public int r = 1;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 338));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13782t = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 337));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 132));

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/closefriends/camera/ui/imcamera/ImCameraFragment";
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ImCameraFragment";
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.u = false;
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.u = true;
        if (this.v) {
            this.v = false;
            EV(this.w);
            this.w = null;
        }
    }

    public final void CV() {
        ImPublishView imPublishView;
        ImPublishView imPublishView2;
        MomentCameraFragment.AV(this, 3, 3, 2);
        InterfaceC1771070w50 interfaceC1771070w50 = this.l;
        ViewGroup viewGroup = null;
        if ((interfaceC1771070w50 instanceof ImPublishView) && (imPublishView2 = (ImPublishView) interfaceC1771070w50) != null) {
            imPublishView2.LJIJI();
        }
        IMomentCameraImCallback iMomentCameraImCallback = this.p;
        if (iMomentCameraImCallback != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
            InterfaceC1771070w50 interfaceC1771070w502 = this.l;
            if ((interfaceC1771070w502 instanceof ImPublishView) && (imPublishView = (ImPublishView) interfaceC1771070w502) != null) {
                viewGroup = imPublishView.s;
            }
            iMomentCameraImCallback.tryGetLocationData(activity, viewGroup, new ALambdaS919S0100000_35(this, 184), new ALambdaS843S0100000_12(this, 364));
        }
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment
    public final void zV() {
        int i;
        InterfaceC1771180w5B interfaceC1771180w5B;
        View rootContainerView;
        if (this.f13778m == null && 2 != (i = this.r) && 3 != i) {
            C1771850w6G.LJII("IMCameraFragment initShootMode");
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ImShootView imShootView = new ImShootView(contextRequireContext, this.p);
            imShootView.LJIILLIIL();
            imShootView.LJIILJJIL();
            this.f13778m = imShootView;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            InterfaceC1771180w5B interfaceC1771180w5B2 = this.f13778m;
            if (interfaceC1771180w5B2 != null) {
                interfaceC1771180w5B2.LIZIZ(this);
            }
            TouchDelegateFrameLayout touchDelegateFrameLayout = this.k;
            if (touchDelegateFrameLayout != null && (interfaceC1771180w5B = this.f13778m) != null && (rootContainerView = interfaceC1771180w5B.getRootContainerView()) != null) {
                touchDelegateFrameLayout.addView(rootContainerView, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final boolean dealBackPressed() {
        int i;
        ImPublishView imPublishView;
        ImPublishView imPublishView2;
        boolean z;
        IMLocationConstraintLayout iMLocationConstraintLayout;
        RandomAnimViewModel randomAnimViewModel;
        MutableLiveData<Integer> mutableLiveData;
        MomentPageStage momentPageStage;
        MomentCameraStageViewModel momentCameraStageViewModel = this.d;
        if (momentCameraStageViewModel != null && (momentPageStage = momentCameraStageViewModel.b) != null) {
            i = C1404400mXb.LIZ[momentPageStage.ordinal()];
        } else {
            i = -1;
        }
        if (i == 1 && (randomAnimViewModel = (RandomAnimViewModel) this.q.getValue()) != null && (mutableLiveData = randomAnimViewModel.g) != null) {
            mutableLiveData.setValue(0);
        }
        InterfaceC1771070w50 interfaceC1771070w50 = this.l;
        if (interfaceC1771070w50 instanceof ImPublishView) {
            imPublishView = (ImPublishView) interfaceC1771070w50;
        } else {
            imPublishView = null;
        }
        if (imPublishView != null) {
            if (this.r != 3) {
                z = true;
            } else {
                z = false;
            }
            RotateAnimation rotateAnimation = imPublishView.f13784O;
            if (rotateAnimation != null) {
                rotateAnimation.cancel();
            }
            if (imPublishView.getEnablePassiveSendLocation() && (iMLocationConstraintLayout = imPublishView.v) != null) {
                iMLocationConstraintLayout.setWillNotDraw(true);
                iMLocationConstraintLayout.a = false;
                iMLocationConstraintLayout.H1();
                iMLocationConstraintLayout.invalidate();
            }
            AlphaAnimation alphaAnimation = imPublishView.N;
            if (alphaAnimation != null) {
                alphaAnimation.cancel();
            }
            ImageView imageViewLIZJ = imPublishView.z.LIZJ();
            if (imageViewLIZJ != null) {
                imageViewLIZJ.setImageResource(R.drawable.__res_0x7f081d41);
            }
            ImageView imageViewLIZJ2 = imPublishView.z.LIZJ();
            if (imageViewLIZJ2 != null) {
                imageViewLIZJ2.setEnabled(true);
            }
            View viewLIZ = imPublishView.z.LIZ();
            if (viewLIZ != null) {
                viewLIZ.setEnabled(true);
            }
            View viewLIZIZ = imPublishView.z.LIZIZ();
            if (viewLIZIZ != null) {
                viewLIZIZ.setEnabled(true);
            }
            View viewLIZ2 = imPublishView.z.LIZ();
            if (viewLIZ2 != null) {
                viewLIZ2.setAlpha(1.0f);
            }
            View viewLIZIZ2 = imPublishView.z.LIZIZ();
            if (viewLIZIZ2 != null) {
                viewLIZIZ2.setAlpha(1.0f);
            }
            C1771530w5k c1771530w5k = imPublishView.P;
            if (c1771530w5k != null) {
                Animator animator = c1771530w5k.LIZ;
                if (animator != null) {
                    animator.cancel();
                }
                c1771530w5k.LIZ = null;
            }
            if (z) {
                imPublishView.LJIILL(false, true);
            }
        }
        if (((Boolean) this.f13782t.getValue()).booleanValue()) {
            IMomentCameraImCallback iMomentCameraImCallback = this.p;
            if (iMomentCameraImCallback != null) {
                iMomentCameraImCallback.destroyMap();
            }
            InterfaceC1771070w50 interfaceC1771070w502 = this.l;
            if ((interfaceC1771070w502 instanceof ImPublishView) && (imPublishView2 = (ImPublishView) interfaceC1771070w502) != null) {
                SimpleDraweeView simpleDraweeView = imPublishView2.w;
                if (simpleDraweeView != null) {
                    C1772870w7u.LIZJ(simpleDraweeView);
                }
                ViewGroup viewGroup = imPublishView2.y;
                if (viewGroup != null) {
                    C1772870w7u.LIZJ(viewGroup);
                }
                ViewGroup viewGroup2 = imPublishView2.s;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
            }
        }
        if (super.dealBackPressed() && this.r != 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r11 = this;
            super.onDestroy()
            kotlin.Lazy r0 = r11.x
            java.lang.Object r2 = r0.getValue()
            X.0H56 r2 = (X.C0H56) r2
            android.content.Context r0 = r2.LIZ
            if (r0 == 0) goto L53
            android.content.ContentResolver r7 = r0.getContentResolver()
            if (r7 == 0) goto L53
            r3 = 100601(0x188f9, float:1.40972E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L73
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L73
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/database/ContentObserver;)V"
            r10.<init>(r1, r0)
            r0 = 336720974(0x1411f44e, float:7.36881E-27)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 100601(0x188f9, float:1.40972E-40)
            java.lang.String r5 = "android/content/ContentResolver"
            java.lang.String r6 = "unregisterContentObserver"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L73
        L53:
            X.0w6N r0 = X.C1795780wir.LIZ()
            X.0w7B r0 = r0.LJIIIIZZ()
            boolean r0 = r0.LJJ()
            if (r0 == 0) goto L9c
            X.0w50 r1 = r11.l
            boolean r0 = r1 instanceof com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView
            r6 = 0
            if (r0 == 0) goto L9c
            com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView r1 = (com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView) r1
            if (r1 == 0) goto L9c
            com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager.LJ = r6
            X.0m9p r5 = r1.f13783J
            if (r5 == 0) goto L9c
            goto L77
        L73:
            r7.unregisterContentObserver(r2)
            goto L53
        L77:
            androidx.lifecycle.ProcessLifecycleOwner$Companion r0 = androidx.lifecycle.ProcessLifecycleOwner.Companion     // Catch: java.lang.RuntimeException -> L85
            androidx.lifecycle.LifecycleOwner r0 = r0.get()     // Catch: java.lang.RuntimeException -> L85
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()     // Catch: java.lang.RuntimeException -> L85
            r0.removeObserver(r5)     // Catch: java.lang.RuntimeException -> L85
            goto L98
        L85:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.clo.ru.lif.app48"
            java.lang.String r2 = "stoobs"
            java.lang.String r1 = "java/lang/RuntimeException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "AppBackgroundLifecycleObserver"
            java.lang.String r0 = "stop observe app lifecycle failed"
            X.C1771850w6G.LIZJ(r1, r0)
        L98:
            r5.b = r6
            r5.c = r6
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment.onDestroy():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        LifecycleOwner lifecycleOwner;
        RandomAnimViewModel randomAnimViewModel;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (randomAnimViewModel = (RandomAnimViewModel) this.q.getValue()) != null && (mutableLiveData = randomAnimViewModel.g) != null) {
            mutableLiveData.observe(lifecycleOwner, new C512690Jwu(new ALambdaS919S0100000_35(this, 186)));
        }
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ContentResolver contentResolver;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = 1;
        if (arguments != null) {
            i = arguments.getInt("entrance_mode", 1);
        }
        this.r = i;
        C0H56 c0h56 = (C0H56) this.x.getValue();
        c0h56.getClass();
        try {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Context context = c0h56.LIZ;
            if (context != null && (contentResolver = context.getContentResolver()) != null) {
                C0H56.LIZ(contentResolver, uri, c0h56);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.clo.cam1.ui.imc24.imc25", "reg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment
    public final void xV(int i) {
        InterfaceC1771070w50 interfaceC1771070w50;
        View rootContainerView;
        if (this.l != null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.l = new ImPublishView(contextRequireContext, this.p, i);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        InterfaceC1771070w50 interfaceC1771070w502 = this.l;
        if (interfaceC1771070w502 != null) {
            interfaceC1771070w502.LIZIZ(this);
        }
        TouchDelegateFrameLayout touchDelegateFrameLayout = this.k;
        if (touchDelegateFrameLayout != null && (interfaceC1771070w50 = this.l) != null && (rootContainerView = interfaceC1771070w50.getRootContainerView()) != null) {
            touchDelegateFrameLayout.addView(rootContainerView, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void EV(android.net.Uri r18) {
        /*
            r17 = this;
            r13 = 0
            r12 = r18
            if (r12 == 0) goto L97
            r0 = r17
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L97
            android.content.ContentResolver r11 = r1.getContentResolver()
            if (r11 == 0) goto L97
            r14 = r13
            r15 = r13
            r16 = r13
            android.database.Cursor r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r11, r12, r13, r14, r15, r16)
            if (r8 == 0) goto L97
            boolean r1 = r8.moveToFirst()
            if (r1 == 0) goto Lae
            r4 = 104503(0x19837, float:1.4644E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            java.lang.String r3 = "_data"
            if (r1 != 0) goto La9
            r1 = 1
            java.lang.Object[] r9 = new java.lang.Object[r1]
            r2 = 0
            r9[r2] = r3
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r1 != 0) goto La9
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "(Ljava/lang/String;)I"
            r11.<init>(r2, r1)
            r1 = -1613867533(0xffffffff9fce55f3, float:-8.7386585E-20)
            r11.setHashTokenValue(r1)
            r11.psm = r2
            r5 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r6 = "android/database/Cursor"
            java.lang.String r7 = "getColumnIndex"
            java.lang.String r10 = "int"
            com.bytedance.helios.statichook.api.Result r2 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L98
            java.lang.String r6 = "android/database/Cursor"
            java.lang.String r7 = "getColumnIndex"
            java.lang.Object r10 = r2.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r1 = r2.getReturnValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
        L77:
            if (r1 < 0) goto Lae
            java.lang.String r2 = r8.getString(r1)
        L7d:
            r8.close()
            if (r2 == 0) goto L97
            X.0w50 r1 = r0.l
            boolean r0 = r1 instanceof com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView
            if (r0 == 0) goto L97
            com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView r1 = (com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView) r1
            if (r1 == 0) goto L97
            java.lang.String r0 = r1.B
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L97
            r1.LJFF(r13, r2)
        L97:
            return
        L98:
            int r1 = r8.getColumnIndex(r3)
            java.lang.String r6 = "android/database/Cursor"
            java.lang.String r7 = "getColumnIndex"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L77
        La9:
            int r1 = r8.getColumnIndex(r3)
            goto L77
        Lae:
            r2 = r13
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment.EV(android.net.Uri):void");
    }

    @Override // com.ss.android.ugc.closefriends.camera.MomentCameraFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1771280w5L c1771280w5L;
        MutableLiveData<Integer> mutableLiveData;
        ImPublishView imPublishView;
        ImPublishView imPublishView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int i = this.r;
        if (2 == i) {
            MomentCameraFragment.AV(this, 3, 2, 2);
            InterfaceC1771070w50 interfaceC1771070w50 = this.l;
            if ((interfaceC1771070w50 instanceof ImPublishView) && (imPublishView2 = (ImPublishView) interfaceC1771070w50) != null) {
                imPublishView2.LJJ(false);
            }
            InterfaceC1771070w50 interfaceC1771070w502 = this.l;
            if ((interfaceC1771070w502 instanceof ImPublishView) && (imPublishView = (ImPublishView) interfaceC1771070w502) != null) {
                imPublishView.LJIILIIL();
            }
        } else if (3 == i) {
            CV();
        }
        if (((Boolean) this.f13782t.getValue()).booleanValue() && (c1771280w5L = (C1771280w5L) this.s.getValue()) != null && (mutableLiveData = c1771280w5L.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C512690Jwu(new ALambdaS919S0100000_35(this, 185)));
        }
    }
}
