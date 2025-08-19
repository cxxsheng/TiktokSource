package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.AbstractC693060R0j;
import X.C1382370ly4;
import X.C1382510lyI;
import X.C1382520lyJ;
import X.C1382530lyK;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS66S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransState;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStatus;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class DraftTransDoingScene extends AbstractC693060R0j {
    public ImageView b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public C1382520lyJ h;
    public boolean i;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f13110m;
    public float n;
    public ObjectAnimator o;
    public ObjectAnimator p;
    public AnimatorSet q;
    public ConstraintLayout r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ConstraintLayout f13111t;
    public TextView u;
    public TextView v;
    public TextView w;
    public boolean x;
    public final List<C1382370ly4> g = new ArrayList();
    public boolean j = true;

    public final void LLJJL() {
        ImageView imageView = this.c;
        AnimatorSet animatorSet = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
            imageView = null;
        }
        imageView.setVisibility(0);
        AnimatorSet animatorSet2 = this.q;
        if (animatorSet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrowAnimatorSet");
        } else {
            animatorSet = animatorSet2;
        }
        animatorSet.start();
    }

    @Override // X.AbstractC693060R0j
    public final void initListener() {
        TextView textView = this.s;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv2Box");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS53S0100000_16(this, BuildConfig.VERSION_CODE));
        TextView textView3 = this.v;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
            textView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS66S0100000_29(this, 56));
        TextView textView4 = this.w;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvIgnore");
        } else {
            textView2 = textView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS53S0100000_16(this, 122));
    }

    @Override // X.AbstractC693060R0j
    public final void LLJJJ() {
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL = LLJJIJIIJIL();
        DraftTransDoingScene$observeViewModel$1 draftTransDoingScene$observeViewModel$1 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$observeViewModel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getNotEnoughStorageSpace();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL, draftTransDoingScene$observeViewModel$1, subscriptionConfig, new ALambdaS953S0100000_16(this, 74));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL2 = LLJJIJIIJIL();
        DraftTransDoingScene$observeViewModel$4 draftTransDoingScene$observeViewModel$4 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$observeViewModel$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getTransStatus();
            }
        };
        SubscriptionConfig subscriptionConfig2 = new SubscriptionConfig();
        subscriptionConfig2.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL2, draftTransDoingScene$observeViewModel$4, subscriptionConfig2, new ALambdaS966S0100000_29(this, 46));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL3 = LLJJIJIIJIL();
        DraftTransDoingScene$observeViewModel$7 draftTransDoingScene$observeViewModel$7 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$observeViewModel$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getTransEnd();
            }
        };
        SubscriptionConfig subscriptionConfig3 = new SubscriptionConfig();
        subscriptionConfig3.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL3, draftTransDoingScene$observeViewModel$7, subscriptionConfig3, new ALambdaS966S0100000_29(this, 47));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL4 = LLJJIJIIJIL();
        DraftTransDoingScene$observeViewModel$10 draftTransDoingScene$observeViewModel$10 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$observeViewModel$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getRetryDraftTrans();
            }
        };
        SubscriptionConfig subscriptionConfig4 = new SubscriptionConfig();
        subscriptionConfig4.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL4, draftTransDoingScene$observeViewModel$10, subscriptionConfig4, new ALambdaS966S0100000_29(this, 45));
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [X.0lyJ] */
    @Override // X.AbstractC693060R0j
    public final void LLJJIJIL() {
        ObjectAnimator objectAnimatorOfFloat;
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        this.k = UIUtils.dip2Px(contextRequireSceneContext, 24.0f);
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        this.l = UIUtils.dip2Px(contextRequireSceneContext2, 14.0f);
        Context contextRequireSceneContext3 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext3, "requireSceneContext(...)");
        this.f13110m = UIUtils.dip2Px(contextRequireSceneContext3, 75.0f);
        Context contextRequireSceneContext4 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext4, "requireSceneContext(...)");
        this.n = UIUtils.dip2Px(contextRequireSceneContext4, 85.0f);
        C1382520lyJ c1382520lyJ = null;
        if (LLJJIJIIJIL().e) {
            ImageView imageView = this.c;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView = null;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", this.k, this.l);
        } else {
            ImageView imageView2 = this.c;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView2 = null;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "translationY", this.f13110m, this.n);
        }
        objectAnimatorOfFloat.setRepeatCount(-1);
        this.o = objectAnimatorOfFloat;
        ImageView imageView3 = this.c;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
            imageView3 = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView3, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.p = objectAnimatorOfFloat2;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(1000L);
        Animator[] animatorArr = new Animator[2];
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrowTranslationYAnimator");
            objectAnimator = null;
        }
        animatorArr[0] = objectAnimator;
        ObjectAnimator objectAnimator2 = this.p;
        if (objectAnimator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrowAlphaAnimator");
            objectAnimator2 = null;
        }
        animatorArr[1] = objectAnimator2;
        animatorSet.playTogether(animatorArr);
        this.q = animatorSet;
        ((ArrayList) this.g).clear();
        final List<C1382370ly4> list = this.g;
        final boolean z = LLJJIJIIJIL().e;
        this.h = new RecyclerView.Adapter<C1382530lyK>(list, z) { // from class: X.0lyJ
            public final List<C1382370ly4> a;
            public final boolean b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list, "dataList");
                this.a = list;
                this.b = z;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1df1, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1382530lyK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0171  */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) {
                /*
                    Method dump skipped, instructions count: 408
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1382520lyJ.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        RecyclerView recyclerView = this.f;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvList");
            recyclerView = null;
        }
        C1382520lyJ c1382520lyJ2 = this.h;
        if (c1382520lyJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c1382520lyJ = c1382520lyJ2;
        }
        recyclerView.setAdapter(c1382520lyJ);
        LLJJJIL();
        DraftTransViewModel.wl1(LLJJIJIIJIL());
        DraftTransManager.LIZ().LJIIIIZZ(((ArrayList) this.g).size(), LLJJIJIIJIL().il1(), "click_confirm_draft_transfer", LLJJIJIIJIL().c);
    }

    public final void LLJJJIL() {
        LLJJL();
        TextView textView = this.s;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv2Box");
            textView = null;
        }
        textView.setVisibility(8);
        ConstraintLayout constraintLayout = this.f13111t;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clFailedPrompt");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
            textView3 = null;
        }
        String string = requireSceneContext().getString(R.string.__res_0x7f112052);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(LLJJIJIIJIL().k.get()), Integer.valueOf(LLJJIJIIJIL().i)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView3.setText(str);
        if (LLJJIJIIJIL().e) {
            ImageView imageView = this.b;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.__res_0x7f082760);
            ImageView imageView2 = this.c;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f08275f);
            TextView textView4 = this.e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
            } else {
                textView2 = textView4;
            }
            String string2 = requireSceneContext().getString(R.string.__res_0x7f11206a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{LLJJIJIIJIL().h.LIZ()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        } else {
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
                imageView3 = null;
            }
            imageView3.setImageResource(R.drawable.__res_0x7f08275d);
            ImageView imageView4 = this.c;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView4 = null;
            }
            imageView4.setImageResource(R.drawable.__res_0x7f08275c);
            TextView textView5 = this.e;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
            } else {
                textView2 = textView5;
            }
            String string3 = requireSceneContext().getString(R.string.__res_0x7f11205d);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{LLJJIJIIJIL().h.LIZ()}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView2.setText(str3);
        }
        if (LLJJIJIIJIL().e) {
            List<C1382370ly4> list = this.g;
            CopyOnWriteArrayList<C1382510lyI> copyOnWriteArrayList = LLJJIJIIJIL().B;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
            Iterator<C1382510lyI> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1382510lyI next = it.next();
                Intrinsics.checkNotNull(next);
                arrayList.add(new C1382370ly4(next, DraftTransStatus.IDLE));
            }
            ((ArrayList) list).addAll(arrayList);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.mwg);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.b = (ImageView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.mwf);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.c = (ImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._17e_res_0x7f0ab701);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.d = (TextView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._17f_res_0x7f0ab702);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.e = (TextView) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.wm_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById5;
        this.f = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvList");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getSceneContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvList");
            recyclerView3 = null;
        }
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(requireSceneContext(), 1);
        Drawable drawable = ContextCompat.getDrawable(requireSceneContext(), R.drawable.__res_0x7f080b20);
        Intrinsics.checkNotNull(drawable);
        dividerItemDecoration.setDrawable(drawable);
        recyclerView3.addItemDecoration(dividerItemDecoration);
        RecyclerView recyclerView4 = this.f;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvList");
            recyclerView4 = null;
        }
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(200L);
        recyclerView4.setItemAnimator(defaultItemAnimator);
        RecyclerView recyclerView5 = this.f;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvList");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.addOnScrollListener(new ASListenerS19S0100000_29(this, 15));
        View viewRequireViewById6 = requireViewById(R.id.doo);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.r = (ConstraintLayout) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id._17j_res_0x7f0ab706);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.s = (TextView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.dop);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.f13111t = (ConstraintLayout) viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id._17g_res_0x7f0ab703);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.u = (TextView) viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id._17i_res_0x7f0ab705);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.v = (TextView) viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id._17h_res_0x7f0ab704);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.w = (TextView) viewRequireViewById11;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dad, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
