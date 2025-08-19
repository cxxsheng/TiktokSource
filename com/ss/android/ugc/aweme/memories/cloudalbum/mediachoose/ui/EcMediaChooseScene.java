package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui;

import X.AbstractC2274651Dts;
import X.AbstractC567390M7a;
import X.C0GR4;
import X.C0GX3;
import X.C0MA7;
import X.C0MA8;
import X.C0MAT;
import X.C0MB1;
import X.C0MBJ;
import X.C0MBQ;
import X.C527640Kfv;
import X.C530420KkP;
import X.C547010LQq;
import X.C567970M9g;
import X.C568050M9o;
import X.C706770RhA;
import X.InterfaceC546900LQf;
import X.InterfaceC546940LQj;
import X.InterfaceC567600M7v;
import X.InterfaceC568000M9j;
import X.InterfaceC568410MAy;
import X.InterfaceC568420MAz;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.creativex.mediaimport.preview.internal.main.MaterialAndPreviewCombiner;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryFactory;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderAnimatorHandler;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.MediaSelectViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcMediaChooseUploadLimitManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class EcMediaChooseScene extends AbstractC2274651Dts implements C0GR4 {
    public final EcMediaChooseActivity a;
    public final Function1<List<? extends InterfaceC568000M9j>, Unit> b;
    public final Function1<Boolean, Unit> c;
    public final boolean d;
    public final CompositeDisposable e;
    public C568050M9o f;
    public C0MA7 g;
    public InterfaceC679930Qey h;
    public Job i;
    public Function0<Unit> j;

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    public final void LLJJIJIL() {
        Job job = this.i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        C530420KkP.LIZIZ(new Runnable() { // from class: X.0GCi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC679930Qey interfaceC679930Qey = this.a.h;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                this.a.h = null;
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        requireViewById(R.id.v31).setMinimumHeight(C706770RhA.LJIILIIL(requireSceneContext()));
        View viewRequireViewById = requireViewById(R.id.qor);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        final ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        final C568050M9o c568050M9o = this.f;
        final ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 171);
        MaterialSelectView materialSelectView = new MaterialSelectView(viewGroup, this, c568050M9o, aLambdaS934S0100000_50) { // from class: X.1FVs
            public final LifecycleOwner LJJI;
            public final InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> LJJIFFI;

            @Override // com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView
            public final ViewGroup LJII(ViewGroup root) throws Throwable {
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d1f59, root, true);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView
            public final C1FU5<InterfaceC568000M9j> LJIIIZ(ViewGroup content) {
                int i;
                C1FW1 c1fw1;
                Intrinsics.checkNotNullParameter(content, "content");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.xqo);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                LifecycleOwner lifecycleOwner = this.LJJI;
                InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t = this.LJJIFFI;
                InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ = null;
                if (interfaceC568100M9t != null) {
                    interfaceC568420MAzLIZ = interfaceC568100M9t.LIZ();
                }
                boolean zLIZIZ = this.LIZLLL.LJIILJJIL.LIZIZ();
                int iLIZ = this.LIZLLL.LJIILJJIL.LIZ();
                C2312211FVw c2312211FVw = this.LIZLLL.LJIILJJIL;
                if ((c2312211FVw instanceof C1FW1) && (c1fw1 = (C1FW1) c2312211FVw) != null) {
                    i = c1fw1.LJII;
                } else {
                    i = 0;
                }
                C1FU3<InterfaceC568000M9j> c1fu3 = new C1FU3<InterfaceC568000M9j>(viewGroup2, lifecycleOwner, interfaceC568420MAzLIZ, zLIZIZ, iLIZ, i) { // from class: X.1FTj
                    public final ViewGroup LJIIIZ;
                    public final int LJIIJ;
                    public C2311471FTa LJIIJJI;
                    public boolean LJIIL;

                    @Override // X.C1FU3
                    public final TextView LJII(ViewGroup content2) {
                        Intrinsics.checkNotNullParameter(content2, "content");
                        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.ew7);
                    }

                    @Override // X.C1FU3
                    public final void LJI(boolean z) {
                        if (z == this.LJIIL) {
                            return;
                        }
                        this.LJIIL = z;
                        if (z) {
                            C2311471FTa c2311471FTa = this.LJIIJJI;
                            if (c2311471FTa != null) {
                                c2311471FTa.startTransition(null);
                                return;
                            }
                            return;
                        }
                        C2311471FTa c2311471FTa2 = this.LJIIJJI;
                        if (c2311471FTa2 == null) {
                            return;
                        }
                        c2311471FTa2.endTransition(null);
                    }

                    @Override // X.C1FU3
                    public final ViewGroup LJIIIZ(ViewGroup root) throws Throwable {
                        Intrinsics.checkNotNullParameter(root, "root");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d1f5a, root, true);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }

                    @Override // X.C1FU3
                    public final View LJIIIIZZ(ViewGroup content2) {
                        ImageView imageView;
                        int i2;
                        Intrinsics.checkNotNullParameter(content2, "content");
                        final View viewLJIIIIZZ = super.LJIIIIZZ(content2);
                        if ((viewLJIIIIZZ instanceof ViewGroup) && viewLJIIIIZZ != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.ewy)) != null && (i2 = this.LJIIJ) != 0) {
                            imageView.setImageResource(i2);
                        }
                        if (viewLJIIIIZZ != null) {
                            C2311471FTa c2311471FTa = new C2311471FTa(viewLJIIIIZZ, 250L, 250L, 8);
                            c2311471FTa.LJ = new C0SKB() { // from class: X.1FTk
                                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                public final void LIZ() {
                                    viewLJIIIIZZ.setVisibility(8);
                                }

                                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                public final void LIZIZ() {
                                    viewLJIIIIZZ.setVisibility(0);
                                }
                            };
                            this.LJIIJJI = c2311471FTa;
                        }
                        return viewLJIIIIZZ;
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(viewGroup2, "root");
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        String string = viewGroup2.getContext().getResources().getString(iLIZ);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        super(viewGroup2, lifecycleOwner, interfaceC568420MAzLIZ, zLIZIZ, string);
                        this.LJIIIZ = viewGroup2;
                        this.LJIIJ = i;
                    }
                };
                c1fu3.LJ();
                return c1fu3;
            }

            @Override // com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView
            public final InterfaceC1360780lPF LJIIIIZZ(ViewGroup content, BuiltInMaterialType categoryType) {
                Function1<? super C1FVW<InterfaceC568000M9j>, Unit> function1Invoke;
                InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
                InterfaceC567960M9f<InterfaceC568000M9j> interfaceC567960M9fLIZIZ;
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                Function1<? super InterfaceC546960LQl, ? extends Function1<? super C1FVW<InterfaceC568000M9j>, Unit>> function1 = this.LIZLLL.LJIIJJI;
                InterfaceC568440MBb<C0M99> interfaceC568440MBbLJ = null;
                if (function1 != null) {
                    function1Invoke = function1.invoke(categoryType);
                } else {
                    function1Invoke = null;
                }
                Context context = content.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LifecycleOwner lifecycleOwner = this.LJJI;
                InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t = this.LJJIFFI;
                if (interfaceC568100M9t != null) {
                    interfaceC568420MAzLIZ = interfaceC568100M9t.LIZ();
                } else {
                    interfaceC568420MAzLIZ = null;
                }
                InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t2 = this.LJJIFFI;
                if (interfaceC568100M9t2 != null) {
                    interfaceC567960M9fLIZIZ = interfaceC568100M9t2.LIZIZ(categoryType);
                } else {
                    interfaceC567960M9fLIZIZ = null;
                }
                InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t3 = this.LJJIFFI;
                if (interfaceC568100M9t3 != null) {
                    interfaceC568440MBbLJ = interfaceC568100M9t3.LJ();
                }
                return new C1FVQ(context, lifecycleOwner, categoryType, interfaceC568420MAzLIZ, interfaceC567960M9fLIZIZ, interfaceC568440MBbLJ, function1Invoke) { // from class: X.1FVN
                    @Override // X.C1FVQ, com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView
                    public final MediaSelectViewHolder LJIJI(ViewGroup parent, int i, Function3 contentClickListener, Function3 selectorClickListener) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(contentClickListener, "contentClickListener");
                        Intrinsics.checkNotNullParameter(selectorClickListener, "selectorClickListener");
                        MediaSelectViewHolder mediaSelectViewHolderLJIJI = super.LJIJI(parent, i, contentClickListener, selectorClickListener);
                        C1FV7 c1fv7 = (C1FV7) mediaSelectViewHolderLJIJI.g.getValue();
                        if (c1fv7 != null) {
                            c1fv7.LIZJ(AFLambdaS410S0000000_50.get$arr$(74));
                            View itemView = mediaSelectViewHolderLJIJI.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            c1fv7.LIZIZ(new ViewHolderAnimatorHandler<InterfaceC568000M9j>(itemView) { // from class: X.1FVJ
                                public final /* synthetic */ C0LWV d;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(itemView);
                                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                                    this.d = InterfaceC547080LQx.LLLLIL;
                                }

                                @Override // X.InterfaceC547080LQx
                                public String R91(Object obj) {
                                    InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    return this.d.R91(data);
                                }

                                @Override // X.InterfaceC547080LQx
                                public Uri Nq0(Object obj) {
                                    InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    this.d.getClass();
                                    return data.getUri();
                                }

                                @Override // X.InterfaceC547080LQx
                                public String n71(Object obj) {
                                    InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    this.d.getClass();
                                    return data.getPath();
                                }

                                @Override // X.InterfaceC547080LQx
                                public boolean nz0(Object obj) {
                                    InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    this.d.getClass();
                                    return C0M9E.LIZLLL(data);
                                }

                                @Override // X.InterfaceC547080LQx
                                public C0GRD us0(Object obj) {
                                    InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    this.d.getClass();
                                    return data.getSourceType();
                                }

                                public final void LJFF(InterfaceC568000M9j data, C1FVM state) {
                                    float f;
                                    boolean z;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    float f2 = 1.0f;
                                    if (state.LIZLLL().isSelected()) {
                                        z = true;
                                        f = 1.0f;
                                    } else {
                                        if (!state.LJ()) {
                                            f2 = 0.5f;
                                        }
                                        f = 0.0f;
                                        z = false;
                                    }
                                    if (LIZLLL().getAlpha() != f2) {
                                        LIZLLL().setAlpha(f2);
                                    }
                                    if (state.LIZ()) {
                                        final View view = (View) this.c.getValue();
                                        if (view != null) {
                                            if (!z) {
                                                C0U20.LIZIZ(view, false);
                                            }
                                            ViewPropertyAnimator duration = view.animate().alpha(f).setDuration(300L);
                                            if (z) {
                                                duration.withStartAction(new Runnable() { // from class: X.1FU2
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C0U20.LIZIZ(view, true);
                                                    }
                                                });
                                            }
                                            duration.start();
                                            return;
                                        }
                                        return;
                                    }
                                    View view2 = (View) this.c.getValue();
                                    if (view2 == null) {
                                        return;
                                    }
                                    C0U20.LIZIZ(view2, z);
                                }

                                @Override // com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderAnimatorHandler
                                /* renamed from: LJ */
                                public final /* bridge */ /* synthetic */ void LIZ(InterfaceC568000M9j interfaceC568000M9j, int i2, C1FVM c1fvm) {
                                    LJFF(interfaceC568000M9j, c1fvm);
                                }

                                @Override // com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderAnimatorHandler, X.C1FV6
                                public final /* bridge */ /* synthetic */ void LIZ(int i2, InterfaceC568000M9j interfaceC568000M9j, Object obj) {
                                    LJFF(interfaceC568000M9j, (C1FVM) obj);
                                }
                            });
                        }
                        return mediaSelectViewHolderLJIJI;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, lifecycleOwner, categoryType, interfaceC568420MAzLIZ, interfaceC567960M9fLIZIZ, interfaceC568440MBbLJ, null, false, function1Invoke);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycle");
                        Intrinsics.checkNotNullParameter(categoryType, "category");
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewGroup, this, c568050M9o, new ALambdaS934S0100000_50(aLambdaS934S0100000_50, (Function1<? super ECPromotionListTopData, Unit>) 170));
                Intrinsics.checkNotNullParameter(viewGroup, "root");
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                this.LJJI = this;
                this.LJJIFFI = c568050M9o;
                C2312191FVu c2312191FVu = this.LIZLLL;
                c2312191FVu.LJIIIZ = false;
                c2312191FVu.LJIIIIZZ = true;
                c2312191FVu.LJI = false;
                C2312211FVw c2312211FVw = c2312191FVu.LJIILJJIL;
                c2312211FVw.LIZ = false;
                c2312211FVw.LIZIZ = false;
            }
        };
        Observable<C0MBJ> observableLIZ = materialSelectView.LIZ();
        AConsumerS100S0100000_13 aConsumerS100S0100000_13 = new AConsumerS100S0100000_13(this, 86);
        C0MAT c0mat = C567970M9g.LIZ;
        Disposable disposableSubscribe = observableLIZ.subscribe(aConsumerS100S0100000_13, c0mat);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.e.add(disposableSubscribe);
        Disposable disposableSubscribe2 = materialSelectView.LJI().subscribe(new AConsumerS100S0100000_13(this, 87), c0mat);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.e.add(disposableSubscribe2);
        MaterialAndPreviewCombiner materialAndPreviewCombiner = new MaterialAndPreviewCombiner(new ALambdaS844S0100000_13((C0MBQ) materialSelectView, 612), new ALambdaS844S0100000_13(this, 613), new ALambdaS538S0200000_13(this, viewGroup, 47), new C0MB1().LIZ(this.a));
        C568050M9o c568050M9o2 = this.f;
        Intrinsics.checkNotNull(c568050M9o2);
        InterfaceC568410MAy interfaceC568410MAy = c568050M9o2.LJ;
        if (interfaceC568410MAy != null) {
            interfaceC568410MAy.hg1();
        }
        materialAndPreviewCombiner.LIZ();
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DefaultMaterialRepositoryFactory defaultMaterialRepositoryFactory = new DefaultMaterialRepositoryFactory(this);
        defaultMaterialRepositoryFactory.LJI = AFLambdaS310S0000000_13.get$arr$(357);
        defaultMaterialRepositoryFactory.LJIILJJIL = new AbstractC567390M7a() { // from class: X.1FaT
            @Override // X.C0M9I
            public final void LIZIZ(boolean z, MediaType mediaType, C567770M8m range, int i) {
                Intrinsics.checkNotNullParameter(mediaType, "mediaType");
                Intrinsics.checkNotNullParameter(range, "range");
                if (z) {
                    MediaQueryBusinessManager.LIZIZ.getClass();
                    C677870Qbe.LIZ().LIZJ(11, mediaType.ordinal());
                }
            }
        };
        defaultMaterialRepositoryFactory.LJFF = new InterfaceC567600M7v<InterfaceC568000M9j>() { // from class: X.0MAx
            @Override // X.InterfaceC567600M7v
            public final boolean LIZ(InterfaceC568000M9j interfaceC568000M9j) {
                InterfaceC568000M9j data = interfaceC568000M9j;
                Intrinsics.checkNotNullParameter(data, "data");
                if ((data instanceof IMediaItem) && C019L.LIZ() && !new File(C568020M9l.LIZ((IMediaItem) data)).exists()) {
                    return !FileUtils.LIZJ(data.getPath());
                }
                return false;
            }
        };
        C568050M9o c568050M9o = new C568050M9o(this, defaultMaterialRepositoryFactory.LIZ(), AFLambdaS367S0000000_13.get$arr$(171), new C547010LQq(this), AFLambdaS367S0000000_13.get$arr$(172), 184);
        this.f = c568050M9o;
        Intrinsics.checkNotNull(c568050M9o);
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz = c568050M9o.LJI;
        if (interfaceC568420MAz != null) {
            Disposable disposableSubscribe = interfaceC568420MAz.Y31().subscribe(new AConsumerS100S0100000_13(this, 88), C567970M9g.LIZ);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.e.add(disposableSubscribe);
            EcMediaChooseUploadLimitManager ecMediaChooseUploadLimitManager = new EcMediaChooseUploadLimitManager(this.a, C527640Kfv.LIZ());
            interfaceC568420MAz.kl((InterfaceC546900LQf) ecMediaChooseUploadLimitManager.g.getValue());
            interfaceC568420MAz.kl((InterfaceC546900LQf) ecMediaChooseUploadLimitManager.j.getValue());
            interfaceC568420MAz.kl((InterfaceC546900LQf) ecMediaChooseUploadLimitManager.k.getValue());
            interfaceC568420MAz.kl((InterfaceC546900LQf) ecMediaChooseUploadLimitManager.h.getValue());
            interfaceC568420MAz.kl((InterfaceC546900LQf) ecMediaChooseUploadLimitManager.i.getValue());
            interfaceC568420MAz.Tu((InterfaceC546940LQj) ecMediaChooseUploadLimitManager.l.getValue());
        }
        C568050M9o c568050M9o2 = this.f;
        Intrinsics.checkNotNull(c568050M9o2);
        this.g = C0MA8.LIZ(c568050M9o2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    public static void LLJJIJIIJIL(EcMediaChooseScene ecMediaChooseScene, String str, ACListenerS40S0100000_2 aCListenerS40S0100000_2) {
        ecMediaChooseScene.getClass();
        ecMediaChooseScene.i = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new EcMediaChooseScene$delayShowLoading$1(500L, ecMediaChooseScene, str, aCListenerS40S0100000_2, null), 3, null);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2RequireActivity).LLIIZ(this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2db5, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EcMediaChooseScene(EcMediaChooseActivity mediaChooseActivity, Function1<? super List<? extends InterfaceC568000M9j>, Unit> onConfirm, Function1<? super Boolean, Unit> onTryToClose, boolean z) {
        Intrinsics.checkNotNullParameter(mediaChooseActivity, "mediaChooseActivity");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onTryToClose, "onTryToClose");
        this.a = mediaChooseActivity;
        this.b = onConfirm;
        this.c = onTryToClose;
        this.d = z;
        this.e = new CompositeDisposable();
    }
}
