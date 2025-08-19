package com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview;

import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0R1K;
import X.C0R3T;
import X.C0R3U;
import X.C2274291DtI;
import X.C410370FwG;
import X.C693630R2o;
import Y.ACListenerS543S0100000_16;
import Y.AObjectS154S0100000_16;
import Y.ASListenerS9S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.als.dsl.AlsDSLKt;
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
import com.bytedance.keva.Keva;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewScene;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.widgets.DraftReShootBarView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public final class DraftPreviewScene extends AbstractC2274651Dts implements BaseJediView {
    public int a;
    public ArrayList<AwemeDraft> b;
    public final Lazy c;
    public RecyclerView d;
    public View e;
    public C0R3T f;
    public DraftReShootBarView g;
    public boolean h;
    public float i;
    public float j;
    public Scene k;
    public final C0R3U l;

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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final boolean LLJJIJIIJIL() {
        int i;
        if (C410370FwG.LIZ(this.b) || (i = this.a) < 0) {
            return false;
        }
        ArrayList<AwemeDraft> arrayList = this.b;
        Intrinsics.checkNotNull(arrayList);
        if (i >= arrayList.size()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        int i;
        final RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        super.onResume();
        if (this.h) {
            ArrayList<AwemeDraft> arrayList = this.b;
            if (arrayList != null && this.a <= arrayList.size() - 1 && (i = this.a) >= 0) {
                AwemeDraft awemeDraft = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(awemeDraft, "get(...)");
                long jCurrentTimeMillis = System.currentTimeMillis();
                AwemeDraft awemeDraftLJIJI = DraftServiceOld.LIZ.LJIJI(awemeDraft.LJJIJIIJI());
                if (awemeDraftLJIJI != null) {
                    CreativeMonitorExperiment.LJII("draft_feed_load_draft", new ALambdaS38S0100100_9(jCurrentTimeMillis, awemeDraftLJIJI, 8));
                    ArrayList<AwemeDraft> arrayList2 = this.b;
                    Intrinsics.checkNotNull(arrayList2);
                    arrayList2.set(this.a, awemeDraftLJIJI);
                    RecyclerView recyclerView = this.d;
                    if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(this.a)) != null) {
                        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0R3S
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DraftPreviewScene draftPreviewScene;
                                C0R3T c0r3t;
                                AwemeDraft awemeDraft2;
                                AwemeDraft awemeDraft3;
                                RecyclerView.ViewHolder viewHolder = viewHolderFindViewHolderForAdapterPosition;
                                if ((viewHolder instanceof AbsPreviewViewHolder) && (c0r3t = (draftPreviewScene = this).f) != null) {
                                    int i2 = draftPreviewScene.a;
                                    ArrayList<AwemeDraft> arrayList3 = draftPreviewScene.b;
                                    AbsPreviewViewHolder viewHolder2 = (AbsPreviewViewHolder) viewHolder;
                                    Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                                    if (!C410370FwG.LIZ(arrayList3) && c0r3t.LLLLJI(i2)) {
                                        c0r3t.d.clear();
                                        c0r3t.c = arrayList3;
                                        c0r3t.f = true;
                                        AwemeDraft awemeDraft4 = null;
                                        if (arrayList3 != null && (awemeDraft3 = arrayList3.get(i2)) != null) {
                                            VideoPublishEditModel videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(awemeDraft3, null, "DraftInternalService");
                                            videoPublishEditModelLJJJI.setFromDraft(true);
                                            c0r3t.d.put(awemeDraft3.LJJIJIIJI(), videoPublishEditModelLJJJI);
                                            c0r3t.e.remove(awemeDraft3.LJJIJIIJI());
                                        }
                                        if (c0r3t.LLLLJI(i2)) {
                                            VideoPublishEditModel videoPublishEditModelLLLLIL = c0r3t.LLLLIL(i2);
                                            ArrayList<AwemeDraft> arrayList4 = c0r3t.c;
                                            if (arrayList4 != null && (awemeDraft2 = arrayList4.get(i2)) != null) {
                                                c0r3t.a.Yk1(awemeDraft2);
                                            }
                                            if (videoPublishEditModelLLLLIL != null) {
                                                c0r3t.a.Zk1(videoPublishEditModelLLLLIL);
                                            }
                                        }
                                        VideoPublishEditModel videoPublishEditModelLLLLIL2 = c0r3t.LLLLIL(i2);
                                        if (arrayList3 != null) {
                                            awemeDraft4 = arrayList3.get(i2);
                                        }
                                        viewHolder2.o2(awemeDraft4, videoPublishEditModelLLLLIL2);
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.h = true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0R3T c0r3t;
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerView.RecycledViewPool recycledViewPool2;
        RecyclerView.ItemAnimator itemAnimator;
        super.onActivityCreated(bundle);
        C2274291DtI.LIZIZ(this, false, AFLambdaS371S0000000_16.get$arr$(415), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 987));
        this.g = (DraftReShootBarView) findViewById(R.id.vga);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.vfr);
        this.d = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
        C0R3T c0r3t2 = new C0R3T((DraftPreviewViewModel) this.c.getValue(), AlsDSLKt.LJIIIIZZ(this));
        this.f = c0r3t2;
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c0r3t2);
        }
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            recyclerView3.scrollToPosition(this.a);
        }
        this.i = UIUtils.getScreenHeight(getSceneContext());
        RecyclerView recyclerView4 = this.d;
        if (recyclerView4 != null) {
            recyclerView4.setHasFixedSize(true);
        }
        RecyclerView recyclerView5 = this.d;
        if (recyclerView5 != null && (itemAnimator = recyclerView5.getItemAnimator()) != null) {
            itemAnimator.setChangeDuration(0L);
        }
        RecyclerView recyclerView6 = this.d;
        if (recyclerView6 != null) {
            recyclerView6.setItemViewCacheSize(2);
        }
        RecyclerView recyclerView7 = this.d;
        if (recyclerView7 != null && (recycledViewPool2 = recyclerView7.getRecycledViewPool()) != null) {
            recycledViewPool2.setMaxRecycledViews(10001, 3);
        }
        RecyclerView recyclerView8 = this.d;
        if (recyclerView8 != null && (recycledViewPool = recyclerView8.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(BuildConfig.VERSION_CODE, 2);
        }
        new PagerSnapHelper().attachToRecyclerView(this.d);
        RecyclerView recyclerView9 = this.d;
        if (recyclerView9 != null) {
            recyclerView9.addOnScrollListener(new ASListenerS9S0100000_16(this, 6));
        }
        ArrayList<AwemeDraft> arrayList = this.b;
        if (arrayList != null && (!arrayList.isEmpty()) && (c0r3t = this.f) != null && !C410370FwG.LIZ(arrayList)) {
            c0r3t.d.clear();
            c0r3t.c = arrayList;
            c0r3t.f = true;
            c0r3t.notifyDataSetChanged();
        }
        View viewFindViewById = findViewById(R.id.ghz);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this.l);
        }
        View viewFindViewById2 = findViewById(R.id.anp);
        this.e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, this.l);
        }
        if (!Keva.getRepo("repo_draft_preview").getBoolean("key_draft_preview_guide", false)) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.kef);
            if (viewStub != null) {
                viewStub.setVisibility(0);
            }
            Keva.getRepo("repo_draft_preview").storeBoolean("key_draft_preview_guide", true);
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.c.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftPreviewState) obj).getDraftList();
            }
        }, null, new ALambdaS953S0100000_16(this, 72), 2, null);
        ((DraftPreviewViewModel) this.c.getValue()).d.observe(this, new AObjectS154S0100000_16(this, 24));
        ((DraftPreviewViewModel) this.c.getValue()).e.observe(this, new AObjectS154S0100000_16(this, 25));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0R3U] */
    public DraftPreviewScene(int i, ArrayList<AwemeDraft> arrayList) {
        this.a = i;
        this.b = arrayList;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DraftPreviewViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 35));
        this.l = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0R3U
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                Integer numValueOf;
                Activity activity;
                String string;
                String string2;
                AwemeDraft awemeDraft;
                EditPreviewInfo editPreviewInfoLJIIIZ;
                List<EditVideoSegment> videoList;
                String string3 = null;
                if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
                    if (numValueOf.intValue() == R.id.ghz) {
                        final DraftPreviewScene draftPreviewScene = this.d;
                        if (draftPreviewScene.LLJJIJIIJIL()) {
                            ArrayList<AwemeDraft> arrayList2 = draftPreviewScene.b;
                            if (arrayList2 != null) {
                                awemeDraft = arrayList2.get(draftPreviewScene.a);
                            } else {
                                awemeDraft = null;
                            }
                            Ref.IntRef intRef = new Ref.IntRef();
                            if (awemeDraft != null && (editPreviewInfoLJIIIZ = AwemeDraftExtension.LJIIIZ(awemeDraft)) != null && (videoList = editPreviewInfoLJIIIZ.getVideoList()) != null && videoList.size() > 1) {
                                intRef.element = 1;
                            }
                            CreativeMonitorExperiment.LJII("click_delete", new ALambdaS482S0200000_9(awemeDraft, intRef, 169));
                        }
                        Context sceneContext = draftPreviewScene.getSceneContext();
                        if (sceneContext != null) {
                            C1DRD c1drd = new C1DRD();
                            Context sceneContext2 = draftPreviewScene.getSceneContext();
                            if (sceneContext2 != null) {
                                string = sceneContext2.getString(R.string.__res_0x7f1138c8);
                            } else {
                                string = null;
                            }
                            c1drd.LIZ.LIZ = string;
                            Context sceneContext3 = draftPreviewScene.getSceneContext();
                            if (sceneContext3 != null) {
                                string2 = sceneContext3.getString(R.string.__res_0x7f112664);
                            } else {
                                string2 = null;
                            }
                            c1drd.LIZ(string2, new ACListenerS543S0100000_16(draftPreviewScene, 12));
                            Context sceneContext4 = draftPreviewScene.getSceneContext();
                            if (sceneContext4 != null) {
                                string3 = sceneContext4.getString(R.string.__res_0x7f112663);
                            }
                            c1drd.LIZIZ(string3, new ACListenerS543S0100000_16(draftPreviewScene, 13));
                            c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0R3V
                                @Override // android.content.DialogInterface.OnCancelListener
                                public final void onCancel(DialogInterface dialogInterface) {
                                    draftPreviewScene.getClass();
                                }
                            };
                            CreativeStyleDialogFactory.LIZ(sceneContext, 1504, c1drd).show();
                            return;
                        }
                        return;
                    }
                    if (numValueOf.intValue() != R.id.anp || (activity = this.d.getActivity()) == null) {
                        return;
                    }
                    activity.finish();
                }
            }
        };
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2da9, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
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
