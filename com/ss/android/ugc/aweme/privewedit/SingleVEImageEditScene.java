package com.ss.android.ugc.aweme.privewedit;

import X.AbstractC2274651Dts;
import X.C0R1K;
import X.C0S5Q;
import X.C0S6L;
import X.C0S7I;
import X.C0SD1;
import X.C0SD9;
import X.C0SDB;
import X.C0SDR;
import X.C0SFO;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C620802Nn;
import X.C693630R2o;
import X.C721580SCb;
import X.C721630SCg;
import X.C721650SCi;
import X.C721660SCj;
import X.C721750SCs;
import X.C732490ShY;
import X.C733290Siq;
import X.C734120SkB;
import X.InterfaceC1777640wFb;
import X.InterfaceC1777660wFd;
import X.InterfaceC1777670wFe;
import X.InterfaceC680210QfQ;
import X.InterfaceC713140RrR;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import X.InterfaceC718980S2b;
import X.InterfaceC720500S7x;
import X.InterfaceC726790SWc;
import Y.ACallableS52S0300000_17;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import com.ss.android.ugc.aweme.images.HDRInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.performance.ImagesProcessMonitor;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class SingleVEImageEditScene extends AbstractC2274651Dts implements InterfaceC1777640wFb, InterfaceC680210QfQ, BaseJediView {
    public Function0<Unit> A;
    public float B;
    public float C;
    public final VideoPublishEditModel a;
    public final InterfaceC726790SWc b;
    public final ObjectContainer c;
    public final C0S7I d;
    public C0SD9 e;
    public SurfaceView f;
    public ViewGroup g;
    public ImageEditBean h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11786m;
    public boolean n;
    public int o;
    public boolean p;
    public RectF q;
    public FilterBean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final String f11787t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public volatile Function0<Unit> y;
    public boolean z;

    @Override // X.InterfaceC1777640wFb
    public final void LLIIIL() {
    }

    @Override // X.InterfaceC1777640wFb
    public final void onSurfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScaleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScaleType[] $VALUES;
        public static final ScaleType CENTER_CROP;
        public static final ScaleType FIT_CENTER;
        public static final ScaleType FIT_WIDTH;
        public static final ScaleType PHOTO_TEXT;

        public static EnumEntries<ScaleType> getEntries() {
            return $ENTRIES;
        }

        public static ScaleType[] values() {
            return (ScaleType[]) $VALUES.clone();
        }

        static {
            ScaleType scaleType = new ScaleType("FIT_CENTER", 0);
            FIT_CENTER = scaleType;
            ScaleType scaleType2 = new ScaleType("CENTER_CROP", 1);
            CENTER_CROP = scaleType2;
            ScaleType scaleType3 = new ScaleType("PHOTO_TEXT", 2);
            PHOTO_TEXT = scaleType3;
            ScaleType scaleType4 = new ScaleType("FIT_WIDTH", 3);
            FIT_WIDTH = scaleType4;
            ScaleType[] scaleTypeArr = {scaleType, scaleType2, scaleType3, scaleType4};
            $VALUES = scaleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scaleTypeArr);
        }

        public static ScaleType valueOf(String str) {
            return (ScaleType) Enum.valueOf(ScaleType.class, str);
        }

        public ScaleType(String str, int i) {
        }
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        C0SD9 c0sd9;
        super.onResume();
        if (this.s && (c0sd9 = this.e) != null) {
            c0sd9.LJJIJIIJI(null, false);
        }
        this.s = true;
    }

    public final ScaleRectF B6() {
        C721660SCj c721660SCjLLJJJ = LLJJJ();
        if (c721660SCjLLJJJ != null) {
            C721750SCs c721750SCs = c721660SCjLLJJJ.LIZ;
            float f = c721750SCs.LIZ;
            float f2 = c721750SCs.LIZIZ;
            C721750SCs c721750SCs2 = c721660SCjLLJJJ.LIZJ;
            return new ScaleRectF(f, f2, c721750SCs2.LIZ, c721750SCs2.LIZIZ, c721660SCjLLJJJ.LJIIIIZZ);
        }
        return new ScaleRectF(0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C0SD9 c0sd9 = this.e;
        if (c0sd9 != null) {
            c0sd9.releaseSurface();
            if (!this.p) {
                c0sd9.LJJJJL();
            }
            C0SD1.LIZIZ(c0sd9, this.f11787t);
        }
        SurfaceView surfaceView = this.f;
        SurfaceView surfaceView2 = null;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        ViewParent parent = surfaceView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        SurfaceView surfaceView3 = this.f;
        if (surfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
        } else {
            surfaceView2 = surfaceView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceView2);
    }

    public final C721660SCj LLJJJ() {
        C721660SCj c721660SCjLJJJJJL;
        C0SD9 c0sd9 = this.e;
        if (c0sd9 != null && (c721660SCjLJJJJJL = c0sd9.LJJJJJL(false, false)) != null) {
            float f = c721660SCjLJJJJJL.LJIIIIZZ;
            int i = (int) ((f / 90) % 4);
            if (i < 0) {
                i += 4;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C721750SCs c721750SCs = c721660SCjLJJJJJL.LIZ;
                        float f2 = c721660SCjLJJJJJL.LJII;
                        C721750SCs c721750SCs2 = c721660SCjLJJJJJL.LJFF;
                        float f3 = c721750SCs2.LIZ;
                        c721660SCjLJJJJJL.LIZ = c721660SCjLJJJJJL.LIZIZ;
                        c721660SCjLJJJJJL.LIZIZ = c721660SCjLJJJJJL.LIZJ;
                        c721660SCjLJJJJJL.LIZJ = c721660SCjLJJJJJL.LIZLLL;
                        c721660SCjLJJJJJL.LIZLLL = c721750SCs;
                        c721660SCjLJJJJJL.LJII = c721660SCjLJJJJJL.LJI;
                        c721660SCjLJJJJJL.LJI = f2;
                        c721750SCs2.LIZ = c721750SCs2.LIZIZ;
                        c721750SCs2.LIZIZ = f3;
                    }
                } else {
                    C721750SCs c721750SCs3 = c721660SCjLJJJJJL.LIZ;
                    C721750SCs c721750SCs4 = c721660SCjLJJJJJL.LIZIZ;
                    c721660SCjLJJJJJL.LIZ = c721660SCjLJJJJJL.LIZJ;
                    c721660SCjLJJJJJL.LIZJ = c721750SCs3;
                    c721660SCjLJJJJJL.LIZIZ = c721660SCjLJJJJJL.LIZLLL;
                    c721660SCjLJJJJJL.LIZLLL = c721750SCs4;
                }
            } else {
                C721750SCs c721750SCs5 = c721660SCjLJJJJJL.LIZ;
                float f4 = c721660SCjLJJJJJL.LJII;
                C721750SCs c721750SCs6 = c721660SCjLJJJJJL.LJFF;
                float f5 = c721750SCs6.LIZ;
                c721660SCjLJJJJJL.LIZ = c721660SCjLJJJJJL.LIZLLL;
                c721660SCjLJJJJJL.LIZLLL = c721660SCjLJJJJJL.LIZJ;
                c721660SCjLJJJJJL.LIZJ = c721660SCjLJJJJJL.LIZIZ;
                c721660SCjLJJJJJL.LIZIZ = c721750SCs5;
                c721660SCjLJJJJJL.LJII = c721660SCjLJJJJJL.LJI;
                c721660SCjLJJJJJL.LJI = f4;
                c721750SCs6.LIZ = c721750SCs6.LIZIZ;
                c721750SCs6.LIZIZ = f5;
            }
            C721750SCs c721750SCs7 = c721660SCjLJJJJJL.LIZ;
            float f6 = this.l;
            c721750SCs7.LIZIZ = f6 - c721750SCs7.LIZIZ;
            C721750SCs c721750SCs8 = c721660SCjLJJJJJL.LIZIZ;
            c721750SCs8.LIZIZ = f6 - c721750SCs8.LIZIZ;
            C721750SCs c721750SCs9 = c721660SCjLJJJJJL.LIZLLL;
            c721750SCs9.LIZIZ = f6 - c721750SCs9.LIZIZ;
            C721750SCs c721750SCs10 = c721660SCjLJJJJJL.LIZJ;
            c721750SCs10.LIZIZ = f6 - c721750SCs10.LIZIZ;
            C721750SCs c721750SCs11 = c721660SCjLJJJJJL.LJ;
            c721750SCs11.LIZIZ = f6 - c721750SCs11.LIZIZ;
            c721660SCjLJJJJJL.LJIIIIZZ = -f;
            return c721660SCjLJJJJJL;
        }
        return null;
    }

    public final void g8(boolean z) {
        ImageEditBean imageEditBean;
        C0SD9 c0sd9;
        if (this.i && (imageEditBean = this.h) != null) {
            Intrinsics.checkNotNull(imageEditBean);
            boolean enableHDRNet = imageEditBean.getHdrInfo().getEnableHDRNet();
            C0SD9 c0sd92 = this.e;
            if (c0sd92 != null) {
                c0sd92.LJJL(enableHDRNet);
            }
            if (z && (c0sd9 = this.e) != null) {
                c0sd9.LJJJI(null, false);
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.v.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.privewedit.SingleVEImageEditScene$registerObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ImageAdjustState) obj).getExportParams();
            }
        }, null, new ALambdaS954S0100000_17(this, 31), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.v.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.privewedit.SingleVEImageEditScene$registerObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ImageAdjustState) obj).getClearAllStickersEvent();
            }
        }, null, new ALambdaS954S0100000_17(this, 32), 2, null);
        selectNonNullSubscribe((JediViewModel) this.v.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.privewedit.SingleVEImageEditScene$registerObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ImageAdjustState) obj).getDispatchContainerLayoutParamsEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 33));
    }

    @Override // X.InterfaceC1777640wFb
    public final void onSurfaceChanged(int i, int i2) {
        this.k = i;
        this.l = i2;
        float f = C721580SCb.k;
        C721580SCb.l = i2;
        C721580SCb.k = i;
        VideoPublishEditModel videoPublishEditModel = this.a;
        videoPublishEditModel.mVideoCanvasWidth = i;
        videoPublishEditModel.mVideoCanvasHeight = i2;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLJJJIL(C0SFO c0sfo, int i) {
        c0sfo.LIZIZ.setIndex(i);
        C0SD9 c0sd9 = this.e;
        if (c0sd9 != null) {
            C733290Siq c733290Siq = c0sfo.LIZ;
            c0sd9.LJIL(i, c733290Siq.LIZ, c733290Siq.LIZIZ);
            c0sd9.LJJIIJ(c0sfo.LIZIZ.getIndex(), c0sfo.LIZ.LJIIIIZZ);
            c0sd9.LJ(c0sfo.LIZIZ.getIndex(), -c0sfo.LIZ.LJII);
            c0sd9.LIZIZ(c0sfo.LIZIZ.getIndex(), c0sfo.LIZ.LJIJ);
        }
    }

    public final void LLJJIJIIJIL(ImageEditBean imageEditBean, final Function0<Unit> function0) {
        final String imagePath = imageEditBean.getEditPath();
        this.o = BitmapUtils.readPictureDegree(imagePath);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        if (this.p) {
            this.p = false;
            VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            if (!VEImageBufferManager.LIZIZ.containsKey(imagePath)) {
                intRef.element = 0;
                C0SD9 c0sd9 = this.e;
                if (c0sd9 != null) {
                    c0sd9.LJIIIZ(imagePath, this.o, new InterfaceC1777660wFd() { // from class: X.0SCf
                        @Override // X.InterfaceC1777660wFd
                        public final void LJFF() {
                            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ImageAdjust: currentPosition");
                            sb.append(this.a.f11786m);
                            sb.append(",addNewLayer，imagePath:");
                            sb.append(imagePath);
                            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(function0, this.a.y)) {
                                this.a.LLJJIJIL(intRef.element, function0, longRef.element);
                            }
                        }
                    });
                }
            } else {
                intRef.element = 1;
                C0SDB c0sdbLIZJ = VEImageBufferManager.LIZJ(imagePath);
                String str = c0sdbLIZJ.LIZ;
                int i = c0sdbLIZJ.LIZIZ;
                int i2 = c0sdbLIZJ.LIZJ;
                C0SD9 c0sd92 = this.e;
                if (c0sd92 != null) {
                    c0sd92.LJJIIJZLJL(str, imagePath, i, i2, this.o, new C721630SCg(this, imagePath, function0, longRef, intRef));
                }
            }
        } else {
            VEImageBufferManager vEImageBufferManager2 = VEImageBufferManager.LIZ;
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            if (!VEImageBufferManager.LIZIZ.containsKey(imagePath)) {
                intRef.element = 2;
                C0SD9 c0sd93 = this.e;
                if (c0sd93 != null) {
                    c0sd93.LJJJLL(imageEditBean.getEditPath(), this.o, new InterfaceC1777670wFe() { // from class: X.0SCh
                        @Override // X.InterfaceC1777670wFe
                        public final void LJLJLLL() {
                            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ImageAdjust: currentPosition");
                            sb.append(this.a.f11786m);
                            sb.append(",replaceLayer，imagePath:");
                            sb.append(imagePath);
                            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(function0, this.a.y)) {
                                this.a.LLJJIJIL(intRef.element, function0, longRef.element);
                            }
                        }
                    });
                }
            } else {
                intRef.element = 3;
                C0SDB c0sdbLIZJ2 = VEImageBufferManager.LIZJ(imagePath);
                String str2 = c0sdbLIZJ2.LIZ;
                int i3 = c0sdbLIZJ2.LIZIZ;
                int i4 = c0sdbLIZJ2.LIZJ;
                C0SD9 c0sd94 = this.e;
                if (c0sd94 != null) {
                    intRef = intRef;
                    c0sd94.LIZLLL(str2, imagePath, i3, i4, this.o, new C721650SCi(this, imagePath, function0, longRef, intRef), true);
                }
            }
        }
        VEImageBufferManager vEImageBufferManager3 = VEImageBufferManager.LIZ;
        VEImageBufferManager.LJII(intRef.element);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    public final void Cu0(FilterBean filter, boolean z, float f) {
        boolean z2;
        FilterBean filterBean;
        C0SD9 c0sd9;
        Intrinsics.checkNotNullParameter(filter, "filter");
        FilterBean filterBean2 = this.r;
        if (filterBean2 != null && filterBean2.getId() == filter.getId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && (filterBean = this.r) != null && (c0sd9 = this.e) != null) {
            String filterFolder = filterBean.getFilterFolder();
            Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
            c0sd9.LJJIJIL(filterFolder);
        }
        this.r = filter;
        C0SD9 c0sd92 = this.e;
        if (c0sd92 != null) {
            String filterFolder2 = filter.getFilterFolder();
            Intrinsics.checkNotNullExpressionValue(filterFolder2, "getFilterFolder(...)");
            c0sd92.LJIJI(filterFolder2, f);
            if (z) {
                c0sd92.LJJJI(null, false);
            } else {
                c0sd92.LJJIZ();
            }
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1df4, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.g = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SurfaceView surfaceView = (SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = surfaceView;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        C0SD9 c0sd9LIZJ = C0SD1.LIZJ(this.f11787t);
        this.e = c0sd9LIZJ;
        c0sd9LIZJ.LJJJJI();
        C0SD9 c0sd9 = this.e;
        if (c0sd9 != null) {
            c0sd9.LJI(surfaceView, this, 0, 0, null);
            this.p = c0sd9.LJJJJZI();
        }
        if (this.z && (function0 = this.A) != null) {
            ImageEditBean imageEditBean = this.h;
            if (imageEditBean != null) {
                LLJJL(imageEditBean, this.f11786m, false, function0);
            }
            this.z = false;
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup2;
    }

    public final void LLJJIJIL(int i, Function0 function0, long j) {
        boolean z;
        HDRInfo hdrInfo;
        if (getActivity() == null) {
            return;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: currentPosition");
        sb.append(this.f11786m);
        sb.append(",onLayerReady");
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        if (getSceneContext() == null || !Intrinsics.areEqual(function0, this.y)) {
            return;
        }
        FilterBean filterBeanLJIILIIL = VideoPublishEditModelExtKt.LJIILIIL(this.a, C2268221DjV.LIZ().LJJZZI().LJI(), this.f11786m);
        if (filterBeanLJIILIIL != null) {
            T value = ((InterfaceC716520Rwt) this.u.getValue()).jU().getValue();
            Intrinsics.checkNotNull(value);
            T value2 = ((InterfaceC716520Rwt) this.u.getValue()).xa0().getValue();
            Intrinsics.checkNotNull(value2);
            Cu0(filterBeanLJIILIIL, false, C0S6L.LIZLLL(filterBeanLJIILIIL, (InterfaceC718980S2b) value, (InterfaceC713140RrR) value2));
            ((InterfaceC720500S7x) this.x.getValue()).IJ0(filterBeanLJIILIIL, true, false, true);
        }
        if (!Intrinsics.areEqual(function0, this.y)) {
            return;
        }
        C0SDR c0sdr = C0SDR.LIZ;
        String[] strArrLIZIZ = C0SDR.LIZIZ();
        if (strArrLIZIZ.length == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        this.i = z2;
        if (z2) {
            C0SD9 c0sd9 = this.e;
            if (c0sd9 != null) {
                c0sd9.LJJJJ(strArrLIZIZ, new int[0]);
            }
            ImageEditBean imageEditBean = this.h;
            if (imageEditBean != null && (hdrInfo = imageEditBean.getHdrInfo()) != null && hdrInfo.getEnableHDRNet()) {
                g8(false);
            }
        }
        if (!Intrinsics.areEqual(function0, this.y)) {
            return;
        }
        if (this.k != 0 && this.l != 0) {
            float f = 0;
            this.q = new RectF(f, f, this.k, this.l);
        }
        ScaleType scaleType = ScaleType.FIT_CENTER;
        if (!Intrinsics.areEqual(function0, this.y)) {
            return;
        }
        RectF rectF = this.q;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceVisibleRect");
            rectF = null;
        }
        if (this.k != 0 && this.l != 0) {
            ScaleRectF scaleRectFB6 = B6();
            this.B = scaleRectFB6.width();
            this.C = scaleRectFB6.height();
            if (Math.abs(0.0f) == 90.0f) {
                Matrix matrix = new Matrix();
                matrix.setRotate(0.0f, scaleRectFB6.centerX(), scaleRectFB6.centerY());
                matrix.mapRect(scaleRectFB6);
            }
            scaleRectFB6.width();
            scaleRectFB6.height();
            rectF.width();
            rectF.height();
            float fWidth = rectF.width() / scaleRectFB6.width();
            float fCenterX = scaleRectFB6.centerX();
            float fCenterY = scaleRectFB6.centerY();
            float fCenterX2 = rectF.centerX() - scaleRectFB6.centerX();
            float fCenterY2 = rectF.centerY() - scaleRectFB6.centerY();
            C0SD9 c0sd92 = this.e;
            if (c0sd92 != null) {
                c0sd92.LJII(fCenterX2, -fCenterY2);
            }
            float f2 = fCenterX2 + fCenterX;
            float f3 = fCenterY2 + fCenterY;
            C0SD9 c0sd93 = this.e;
            if (c0sd93 != null) {
                c0sd93.LJFF(-0.0f, f2, this.l - f3);
            }
            C0SD9 c0sd94 = this.e;
            if (c0sd94 != null) {
                c0sd94.LJIJJLI(fWidth, fWidth, f2, this.l - f3);
            }
            ImageEditBean imageEditBean2 = this.h;
            if (imageEditBean2 != null) {
                imageEditBean2.setWidth((int) B6().width());
            }
            ImageEditBean imageEditBean3 = this.h;
            if (imageEditBean3 != null) {
                imageEditBean3.setHeight((int) B6().height());
            }
            this.j = (int) (scaleRectFB6.height() * fWidth);
            if (!Intrinsics.areEqual(function0, this.y)) {
                return;
            }
            if (this.f11786m < this.a.getImageAlbumData().getImageAlbumItems().size()) {
                Iterator<ImageStickerItemModel> it = this.a.getImageAlbumData().getImageAlbumItems().get(this.f11786m).getStickerInfo().getStickers().iterator();
                while (it.hasNext()) {
                    ImageStickerItemModel next = it.next();
                    int type = next.getType();
                    int iLJIJ = -1;
                    if (type != 0) {
                        if (type != 11) {
                            if (type == 23) {
                                TextTemplateStickerModel textTemplateStickerModelLJII = C734120SkB.LJII(next);
                                C0SD9 c0sd95 = this.e;
                                if (c0sd95 != null && (iLJIJ = c0sd95.LJIJ(textTemplateStickerModelLJII.getPath(), textTemplateStickerModelLJII.getDependResJsonString())) >= 0) {
                                    textTemplateStickerModelLJII.setIndex(iLJIJ);
                                    TextTemplateParam textTemplateParam = textTemplateStickerModelLJII.toTextTemplateParam();
                                    C0SD9 c0sd96 = this.e;
                                    if (c0sd96 != null) {
                                        c0sd96.LJIIZILJ(iLJIJ, textTemplateParam.toJsonString());
                                    }
                                }
                                next.setVeIndex(iLJIJ);
                            }
                        } else {
                            C0SFO c0sfoLIZLLL = C734120SkB.LIZLLL(next, this.d.LIZ);
                            C0SD9 c0sd97 = this.e;
                            if (c0sd97 != null) {
                                String path = c0sfoLIZLLL.LIZIZ.getPath();
                                C733290Siq c733290Siq = c0sfoLIZLLL.LIZ;
                                Integer numAddImageSticker = c0sd97.addImageSticker(path, c733290Siq.LIZ, c733290Siq.LIZIZ, c733290Siq.LJ, c733290Siq.LJFF);
                                if (numAddImageSticker != null && (iLJIJ = numAddImageSticker.intValue()) >= 0) {
                                    LLJJJIL(c0sfoLIZLLL, iLJIJ);
                                }
                            }
                            next.setVeIndex(iLJIJ);
                        }
                    } else {
                        C0SFO c0sfoLIZLLL2 = C734120SkB.LIZLLL(next, this.d.LIZ);
                        C0SD9 c0sd98 = this.e;
                        if (c0sd98 != null) {
                            iLJIJ = c0sd98.LJJIII(c0sfoLIZLLL2.LIZIZ.getPath(), c0sfoLIZLLL2.LIZIZ.getExtras(), null);
                            LLJJJIL(c0sfoLIZLLL2, iLJIJ);
                        }
                        next.setVeIndex(iLJIJ);
                    }
                }
            }
            C0SD9 c0sd99 = this.e;
            if (c0sd99 != null) {
                c0sd99.LJJIZ();
            }
            if (!Intrinsics.areEqual(function0, this.y)) {
                return;
            }
            C620802Nn.LIZ(new ALambdaS542S0200000_17(function0, (Function0<Unit>) this, (SingleVEImageEditScene) 18));
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.B);
            sb2.append('*');
            sb2.append(this.C);
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.k);
            sb3.append(" * ");
            sb3.append(this.j);
            ImagesProcessMonitor.LIZJ("images_edit_process_ve_rendering", jCurrentTimeMillis, i, strRelease, StringBuilderCache.release(sb3), 8);
            return;
        }
        throw new RuntimeException("surface's width/height can not be 0");
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    public final void LLJJL(ImageEditBean newBean, int i, boolean z, Function0<Unit> function0) {
        Executor executor;
        Intrinsics.checkNotNullParameter(newBean, "newBean");
        this.h = newBean;
        this.f11786m = i;
        synchronized (this) {
            this.y = function0;
        }
        if (this.e == null) {
            this.z = true;
            this.A = function0;
            return;
        }
        ACallableS52S0300000_17 aCallableS52S0300000_17 = new ACallableS52S0300000_17(this, newBean, function0, 0);
        if (z) {
            executor = Task.UI_THREAD_EXECUTOR;
        } else {
            executor = Task.BACKGROUND_EXECUTOR;
        }
        Task.call(aCallableS52S0300000_17, executor);
    }

    public SingleVEImageEditScene(VideoPublishEditModel model, C732490ShY gestureService, ObjectContainer diContainer, C0S7I config) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = model;
        this.b = gestureService;
        this.c = diContainer;
        this.d = config;
        this.f11786m = -1;
        this.p = true;
        this.f11787t = config.LIZIZ;
        this.u = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.v = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 163));
        this.w = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
        this.x = GamoraAlsExtKt.LIZ(this, InterfaceC720500S7x.class);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
