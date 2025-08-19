package com.ss.android.ugc.aweme.tools.infini.erase;

import X.C0RZT;
import X.C0XNL;
import X.C1376000lnn;
import X.C1376040lnr;
import X.C1376050lns;
import X.C1376100lnx;
import X.C1376110lny;
import X.C1376130lo0;
import X.C1376170lo4;
import X.C1G59;
import X.C540660L2f;
import X.C556170Lkq;
import X.InterfaceC1376210lo8;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS635S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.gestureguide.GestureType;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseZoomView;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.CornerState;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.EraseLoadingDialog;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseKV;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.style.StyleSeekBar;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class EditEraseScene extends UIScene<C1376110lny, C1376130lo0> {
    public View a;
    public View b;
    public LinearLayout c;
    public LinearLayout d;
    public LinearLayout e;
    public View f;
    public View g;
    public StyleSeekBar h;
    public AIEraseTouchView i;
    public AIEraseZoomView j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 934));
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public AppCompatImageView f13327m;
    public AppCompatImageView n;
    public AppCompatImageView o;
    public View p;
    public DuxGuestureGuideLottieAnimationView q;
    public View r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f13328t;
    public TextView u;

    public final void LLJJIJIL(boolean z, boolean z2) {
        AppCompatImageView appCompatImageView;
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            ViewExtensionsKt.setEnable(frameLayout, z);
        }
        StyleSeekBar styleSeekBar = this.h;
        if (styleSeekBar != null) {
            styleSeekBar.setEnabled(z);
        }
        AppCompatImageView appCompatImageView2 = this.f13327m;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setEnabled(z);
        }
        if (!z2 && (appCompatImageView = this.o) != null) {
            appCompatImageView.setEnabled(z);
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            ViewExtensionsKt.setEnable(linearLayout, z);
        }
        LinearLayout linearLayout2 = this.d;
        if (linearLayout2 != null) {
            ViewExtensionsKt.setEnable(linearLayout2, z);
        }
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 != null) {
            ViewExtensionsKt.setEnable(linearLayout3, z);
        }
        View view = this.b;
        if (view != null) {
            view.setEnabled(z);
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.setEnabled(z);
        }
        AIEraseTouchView aIEraseTouchView = this.i;
        if (aIEraseTouchView != null) {
            aIEraseTouchView.setEnabled(z);
        }
    }

    public final Bitmap LLJJIJIIJIL(String str, Size size) {
        boolean z;
        AIEraseTouchView aIEraseTouchView = this.i;
        if (aIEraseTouchView != null) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && FileUtils.LIZJ(str)) {
                if (size != null) {
                    int width = size.getWidth();
                    int height = size.getHeight();
                    if (width > 0 && height > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Bitmap bitmapLIZIZ = C540660L2f.LIZIZ(str, new int[]{width, height}, Bitmap.Config.ARGB_8888);
                        if (bitmapLIZIZ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[getOutputBitmapWithMosaic] srcResolution: ");
                            sb.append(bitmapLIZIZ.getWidth());
                            sb.append('*');
                            sb.append(bitmapLIZIZ.getHeight());
                            sb.append(", outResolution: ");
                            sb.append(size);
                            C1376000lnn.LIZ(StringBuilderCache.release(sb));
                            Matrix matrix = new Matrix();
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            matrix.reset();
                            matrix.setScale(width / bitmapLIZIZ.getWidth(), height / bitmapLIZIZ.getHeight());
                            canvas.drawBitmap(bitmapLIZIZ, matrix, aIEraseTouchView.j);
                            Bitmap bitmap = aIEraseTouchView.g1.LIZ;
                            if (bitmap != null) {
                                canvas.save();
                                matrix.reset();
                                aIEraseTouchView.LJIIIZ(size).invert(matrix);
                                canvas.setMatrix(matrix);
                                for (C1376170lo4 c1376170lo4 : aIEraseTouchView.l.LJFF.LIZIZ) {
                                    canvas.save();
                                    Path path = new Path(c1376170lo4.LIZ);
                                    path.transform(c1376170lo4.LIZIZ);
                                    path.transform(aIEraseTouchView.V0.LIZIZ);
                                    canvas.clipPath(path);
                                    matrix.reset();
                                    matrix.set(aIEraseTouchView.g1.LIZ().getFirst());
                                    matrix.postConcat(aIEraseTouchView.V0.LIZIZ);
                                    canvas.drawBitmap(bitmap, matrix, aIEraseTouchView.j);
                                    canvas.restore();
                                }
                                canvas.restore();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[getOutputBitmapWithMosaic] totalCost: ");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            C1376000lnn.LIZ(StringBuilderCache.release(sb2));
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        }
                        return null;
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[getOutputBitmapWithMosaic] Invalid Resolution: ");
                sb3.append(size);
                String msg = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1G59.LJI(C1376040lnr.LIZIZ, msg);
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[getOutputBitmapWithMosaic] Invalid Path: ");
            sb4.append(str);
            String msg2 = StringBuilderCache.release(sb4);
            Intrinsics.checkNotNullParameter(msg2, "msg");
            C1G59.LJI(C1376040lnr.LIZIZ, msg2);
            return null;
        }
        return null;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        String autoEraseTabText;
        String manualEraseTabText;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StyleSeekBar styleSeekBar = (StyleSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.huz);
        styleSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0lo1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                StyleSeekBar styleSeekBar2 = this.a.h;
                if (styleSeekBar2 != null) {
                    styleSeekBar2.setShowText(true);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                int progress;
                StyleSeekBar styleSeekBar2 = this.a.h;
                if (styleSeekBar2 != null) {
                    styleSeekBar2.setShowText(false);
                }
                AIEraseTouchView aIEraseTouchView = this.a.i;
                if (aIEraseTouchView != null) {
                    aIEraseTouchView.LJII(100L, false);
                }
                Function1<Integer, Unit> function1 = this.a.getUiActions().LJIIIZ;
                if (seekBar != null) {
                    progress = seekBar.getProgress();
                } else {
                    progress = 30;
                }
                function1.invoke(Integer.valueOf(progress));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                AIEraseTouchView aIEraseTouchView;
                float fLIZ = C556170Lkq.LIZ(3 + ((i / 100) * 22));
                AIEraseTouchView aIEraseTouchView2 = this.a.i;
                if (aIEraseTouchView2 != null) {
                    aIEraseTouchView2.setCircleRadius(fLIZ);
                }
                if (i != EditEraseKV.LIZ().getInt("aigc_edit_erase_seekbar_progress", 20) && (aIEraseTouchView = this.a.i) != null) {
                    aIEraseTouchView.LJII(100L, true);
                }
            }
        });
        this.h = styleSeekBar;
        styleSeekBar.setShowText(false);
        this.l = (FrameLayout) findViewById(R.id.hu6);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.mx__res_0x7f0a5700);
        this.f13327m = appCompatImageView;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 4258));
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) findViewById(R.id.mx_);
        this.n = appCompatImageView2;
        if (appCompatImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView2, new ACListenerS40S0100000_2(this, 4259));
        }
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) findViewById(R.id.mx__res_0x7f0a56fe);
        this.o = appCompatImageView3;
        if (appCompatImageView3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(appCompatImageView3, new ATListenerS635S0100000_29(this, 15));
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LIZLLL;
            }
        }, null, new ALambdaS913S0100000_29(this, 789), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 798), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 799), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 800), 2, null);
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LIZJ;
            }
        }), new ALambdaS913S0100000_29(this, 777));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 778), 2, null);
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1376110lny) obj).LJIIIZ);
            }
        }), new ALambdaS913S0100000_29(this, 779));
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1376110lny) obj).LJIIJ);
            }
        }), new ALambdaS913S0100000_29(this, 780));
        observe(getUiStates().get(new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$17
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1376110lny) obj).LIZ);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C1376110lny) obj).LIZ = ((Number) obj2).intValue();
            }
        }), new ALambdaS913S0100000_29(this, 781));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIIJJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 782), 2, null);
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1376110lny) obj).LJIILLIIL);
            }
        }), new ALambdaS913S0100000_29(this, 783));
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1376110lny) obj).LJJ);
            }
        }), new ALambdaS913S0100000_29(this, 784));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIIZILJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 785), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 788), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIILIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 790), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$31
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIILL;
            }
        }, null, new ALambdaS890S0100000_6(this, 719), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$33
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIJJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 791), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$35
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIJJLI;
            }
        }, null, new ALambdaS913S0100000_29(this, 792), 2, null);
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$37
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LIZIZ;
            }
        }), new ALambdaS913S0100000_29(this, 793));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$39
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 794), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$41
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 795), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$43
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 796), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$initObservers$45
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1376110lny) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 797), 2, null);
        Integer numInvoke = getUiStates().getState().LJJII.invoke();
        if (numInvoke != null) {
            getUiStates().getState().LIZ = numInvoke.intValue();
        }
        LinearLayout linearLayout3 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.phe);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS40S0100000_2(this, 4260));
        this.c = linearLayout3;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.phf);
        if (!TextUtils.isEmpty(EditEraseSwitch.LIZ().getAutoEraseTabText())) {
            autoEraseTabText = EditEraseSwitch.LIZ().getAutoEraseTabText();
        } else {
            autoEraseTabText = "点选消除";
        }
        textView.setText(autoEraseTabText);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bap);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene$onViewCreated$7$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, EditEraseScene$onViewCreated$7$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(EditEraseScene$onViewCreated$7$1 editEraseScene$onViewCreated$7$1, View view2) {
                String autoMaskPath;
                String simpleName;
                Function4<Integer, String, Function1<? super Size, Bitmap>, Function1<? super Size, C1376100lnx>, Unit> function4 = editEraseScene$onViewCreated$7$1.a.getUiActions().LJFF;
                AIEraseTouchView aIEraseTouchView = editEraseScene$onViewCreated$7$1.a.i;
                if (aIEraseTouchView == null || (autoMaskPath = aIEraseTouchView.getAutoMaskPath()) == null) {
                    autoMaskPath = "";
                }
                function4.invoke(0, autoMaskPath, new ALambdaS900S0100000_16(editEraseScene$onViewCreated$7$1.a, 1016), new ALambdaS913S0100000_29(editEraseScene$onViewCreated$7$1.a, 801));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(editEraseScene$onViewCreated$7$1.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.era.EditEraseScene$onViewCreated$7$1", "com_ss_android_ugc_aweme_tools_infini_erase_EditEraseScene$onViewCreated$7$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0BeD
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver(), this);
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                    ((EraseLoadingDialog) this.k.getValue()).setTopMargin(iArr[1]);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        LinearLayout linearLayout4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.phh);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS40S0100000_2(this, 4261));
        this.d = linearLayout4;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.phi);
        if (!TextUtils.isEmpty(EditEraseSwitch.LIZ().getManualEraseTabText())) {
            manualEraseTabText = EditEraseSwitch.LIZ().getManualEraseTabText();
        } else {
            manualEraseTabText = "涂抹消除";
        }
        textView2.setText(manualEraseTabText);
        LinearLayout linearLayout5 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.phg);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout5, new ACListenerS40S0100000_2(this, 4255));
        this.e = linearLayout5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bex);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 4256));
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.be9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 4257));
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        AIEraseTouchView aIEraseTouchView = (AIEraseTouchView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._y);
        aIEraseTouchView.setConfigBmp(BitmapFactory.decodeResource(aIEraseTouchView.getResources(), R.drawable.__res_0x7f0817c7));
        aIEraseTouchView.setListener(new InterfaceC1376210lo8() { // from class: X.0lnz
            @Override // X.InterfaceC1376210lo8
            public final void LIZJ() {
                this.LIZ.getUiActions().LJIIL.invoke();
            }

            @Override // X.InterfaceC1376210lo8
            public final void LJFF() {
                this.LIZ.getUiActions().LJIIJJI.invoke();
            }

            @Override // X.InterfaceC1376210lo8
            public final boolean LIZLLL() {
                Function1<Context, Boolean> function1 = this.LIZ.getUiActions().LJIJ;
                Activity activityRequireActivity = this.LIZ.requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                return function1.invoke(activityRequireActivity).booleanValue();
            }

            @Override // X.InterfaceC1376210lo8
            public final String LJIIIIZZ(String uuid) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                return this.LIZ.getUiActions().LJIILIIL.invoke(uuid);
            }

            @Override // X.InterfaceC1376210lo8
            public final void LJ(Path newTouchPath, C1375960lnj newSelectRegion) {
                Intrinsics.checkNotNullParameter(newTouchPath, "newTouchPath");
                Intrinsics.checkNotNullParameter(newSelectRegion, "newSelectRegion");
                this.LIZ.getUiActions().LJIILLIIL.invoke(newTouchPath, newSelectRegion);
            }

            @Override // X.InterfaceC1376210lo8
            public final void LJI(Boolean bool, CornerState corner) {
                Intrinsics.checkNotNullParameter(corner, "corner");
                this.LIZ.getUiActions().LJIIJ.invoke(bool, corner);
            }

            @Override // X.InterfaceC1376210lo8
            public final void LJII(Path newTouchPath, C1375960lnj newSelectRegion) {
                Intrinsics.checkNotNullParameter(newTouchPath, "newTouchPath");
                Intrinsics.checkNotNullParameter(newSelectRegion, "newSelectRegion");
                this.LIZ.getUiActions().LJIIZILJ.invoke(newTouchPath, newSelectRegion);
            }

            @Override // X.InterfaceC1376210lo8
            public final void LIZ(C1375960lnj lastSelectRegion, C1375960lnj newSelectRegion, Path newTouchPath) {
                Intrinsics.checkNotNullParameter(lastSelectRegion, "lastSelectRegion");
                Intrinsics.checkNotNullParameter(newSelectRegion, "newSelectRegion");
                Intrinsics.checkNotNullParameter(newTouchPath, "newTouchPath");
                this.LIZ.getUiActions().LJIILL.invoke(lastSelectRegion, newSelectRegion, newTouchPath);
            }

            @Override // X.InterfaceC1376210lo8
            public final Pair<Boolean, Boolean> LIZIZ(List<C1376270loE> selectRegions, List<C1376270loE> supportRegions, Path newTouchPath) {
                Intrinsics.checkNotNullParameter(selectRegions, "selectRegions");
                Intrinsics.checkNotNullParameter(supportRegions, "supportRegions");
                Intrinsics.checkNotNullParameter(newTouchPath, "newTouchPath");
                return this.LIZ.getUiActions().LJIILJJIL.invoke(selectRegions, supportRegions, newTouchPath);
            }
        });
        this.i = aIEraseTouchView;
        AIEraseZoomView aIEraseZoomView = (AIEraseZoomView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._z);
        aIEraseZoomView.a = this.i;
        int iLIZ = (int) (C0RZT.LIZ(aIEraseZoomView.getContext()) + C556170Lkq.LIZIZ(8));
        AIEraseTouchView aIEraseTouchView2 = this.i;
        if (aIEraseTouchView2 != null) {
            aIEraseTouchView2.setZoomView(aIEraseZoomView);
        }
        AIEraseTouchView aIEraseTouchView3 = this.i;
        if (aIEraseTouchView3 != null) {
            aIEraseTouchView3.setZoomTopMargin(iLIZ);
        }
        Intrinsics.checkNotNull(aIEraseZoomView);
        C1376050lns.LIZIZ(iLIZ, aIEraseZoomView);
        this.j = aIEraseZoomView;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yue);
        if (EditEraseSwitch.LIZJ()) {
            this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hu0);
            this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_1_res_0x7f0abe59);
            this.f13328t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_6_res_0x7f0abe5e);
            this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._19t_res_0x7f0ab760);
            View view2 = this.r;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        if (getUiStates().getState().LJJI.invoke().booleanValue() && (linearLayout2 = this.d) != null) {
            linearLayout2.setVisibility(8);
        }
        if (getUiStates().getState().LJJIFFI.invoke().booleanValue() && (linearLayout = this.c) != null) {
            linearLayout.setVisibility(8);
        }
        if (getUiStates().getState().LJJI.invoke().booleanValue() && getUiStates().getState().LJJIFFI.invoke().booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yq_);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yq__res_0x7f0aa181);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.weight = 1.0f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.weight = 1.0f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, layoutParams4);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc1, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJJ(final ViewGroup viewGroup, GestureType gestureType, String str) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0f49, viewGroup, false);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View view = this.p;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.p;
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = null;
        if (view2 != null) {
            duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hu2);
        }
        this.q = duxGuestureGuideLottieAnimationView;
        View view3 = this.p;
        if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hsn)) != null) {
            textView.setText(str);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = this.q;
        if (duxGuestureGuideLottieAnimationView2 != null) {
            duxGuestureGuideLottieAnimationView2.LIZJ(gestureType, DuxGuestureGuideLottieAnimationView.FromMode.Code);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView3 = this.q;
        if (duxGuestureGuideLottieAnimationView3 != null) {
            duxGuestureGuideLottieAnimationView3.playAnimation();
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView4 = this.q;
        if (duxGuestureGuideLottieAnimationView4 != null) {
            duxGuestureGuideLottieAnimationView4.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0QeU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    EditEraseScene editEraseScene = this.a;
                    ViewGroup viewGroup2 = viewGroup;
                    View view4 = editEraseScene.p;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.hu2);
                    if (lottieAnimationView != null) {
                        lottieAnimationView.cancelAnimation();
                    }
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view4);
                }
            });
        }
        View view4 = this.p;
        if (view4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, new View.OnTouchListener() { // from class: X.0QeV
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view5, MotionEvent motionEvent) {
                    EditEraseScene editEraseScene = this.a;
                    ViewGroup viewGroup2 = viewGroup;
                    View view6 = editEraseScene.p;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.hu2);
                    if (lottieAnimationView != null) {
                        lottieAnimationView.cancelAnimation();
                    }
                    if (view6 != null) {
                        view6.setVisibility(8);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view6);
                    return false;
                }
            });
        }
    }
}
