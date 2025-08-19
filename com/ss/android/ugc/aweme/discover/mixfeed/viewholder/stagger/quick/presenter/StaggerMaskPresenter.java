package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter;

import X.C0PHQ;
import X.C0YN2;
import X.C10838045p;
import X.C860140Xhx;
import X.C860660Xin;
import X.C860990XjK;
import X.C861150Xja;
import X.C861550XkE;
import X.C862390Xla;
import X.C863720Xnj;
import X.C865370XqO;
import X.C865800Xr5;
import X.C866110Xra;
import X.C866130Xrc;
import X.C866180Xrh;
import X.C868170Xuu;
import Y.AObjectS159S0100000_21;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerMaskPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp;
import com.ss.android.ugc.aweme.search.performance.SearchImageLoadDelayAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes15.dex */
public final class StaggerMaskPresenter extends SearchCardMaskPresenter {
    public C865800Xr5 r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9467t;
    public boolean u;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 487));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 486));
    public final AObjectS159S0100000_21 w = new AObjectS159S0100000_21(this, 221);
    public final AObjectS159S0100000_21 x = new AObjectS159S0100000_21(this, 220);
    public final AObjectS159S0100000_21 y = new AObjectS159S0100000_21(this, 225);
    public final AObjectS159S0100000_21 z = new AObjectS159S0100000_21(this, 224);
    public final AObjectS159S0100000_21 A = new AObjectS159S0100000_21(this, 222);
    public final AObjectS159S0100000_21 B = new AObjectS159S0100000_21(this, 227);
    public final AObjectS159S0100000_21 C = new AObjectS159S0100000_21(this, 223);
    public final AObjectS159S0100000_21 D = new AObjectS159S0100000_21(this, 226);
    public final AObjectS159S0100000_21 E = new AObjectS159S0100000_21(this, 219);
    public final AObjectS159S0100000_21 F = new AObjectS159S0100000_21(this, 218);
    public final AObjectS159S0100000_21 G = new AObjectS159S0100000_21(this, 217);

    public final C865370XqO r0() {
        return (C865370XqO) this.q.getValue();
    }

    public final boolean s0() {
        if (!SearchColumnDynamicAddViewExp.LIZ() || !this.f9467t) {
            return true;
        }
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter
    public final void m0() {
        if (!C866130Xrc.LIZ()) {
            Object value = this.n.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            View view = (View) value;
            if (view != null) {
                if (C860140Xhx.LIZ()) {
                    C0YN2.LJIIJ(view, (int) C866180Xrh.LIZ(), true, true, false, false);
                } else {
                    view.setOutlineProvider(new C10838045p(UnitUtils.dp2px(C866180Xrh.LIZ())));
                    view.setClipToOutline(true);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String nickname;
        Aweme aweme;
        User author;
        super.onUnBind();
        n0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qjv), f0());
        this.s = false;
        this.u = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind");
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null && (aweme = searchCardStaggerModel.f8617m) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
    }

    public final C865800Xr5 p0() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        C865800Xr5 c865800Xr5 = this.r;
        if (c865800Xr5 == null) {
            View view = getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qjz);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ConstraintLayout) || (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) == null) {
                return null;
            }
            C865800Xr5 c865800Xr52 = new C865800Xr5(viewGroup, null, null, null);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.startToStart = 0;
            layoutParams.topToTop = 0;
            c865800Xr52.LJ = layoutParams;
            this.r = c865800Xr52;
            return c865800Xr52;
        }
        return c865800Xr5;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u0() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r4.i
            r3 = 0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r0.LIZJ()
            if (r0 == 0) goto L37
            java.lang.String r1 = r0.LJII
        Ld:
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            if (r0 != 0) goto L35
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r4.i
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r0.LIZJ()
            if (r0 == 0) goto L22
            java.lang.String r3 = r0.LJII
        L22:
            java.lang.String r0 = "homepage_search_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L35
            r1 = 0
        L2b:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan.LIZ()
            if (r0 == 0) goto L34
            if (r1 == 0) goto L34
            r2 = 1
        L34:
            return r2
        L35:
            r1 = 1
            goto L2b
        L37:
            r1 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerMaskPresenter.u0():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable q0(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            boolean r0 = r7.u0()
            r6 = 0
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r7.getQContext()
            android.content.Context r1 = r0.context()
            r0 = 2131252225(0x7f085401, float:1.8121118E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            if (r0 == 0) goto L4c
            android.graphics.drawable.Drawable r5 = r0.mutate()
        L1c:
            boolean r0 = r5 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L4a
            android.graphics.drawable.GradientDrawable r5 = (android.graphics.drawable.GradientDrawable) r5
        L22:
            if (r5 == 0) goto L6d
            if (r8 == 0) goto L6c
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L3d
            com.ss.ugc.aweme.FallCardStruct r0 = r8.fallCardStruct
            if (r0 == 0) goto L48
            com.ss.ugc.aweme.FallCardCoverBgColor r0 = r0.coverBgColor
            if (r0 == 0) goto L48
            java.lang.String r1 = r0.forDark
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6c
            goto L4e
        L3d:
            com.ss.ugc.aweme.FallCardStruct r0 = r8.fallCardStruct
            if (r0 == 0) goto L48
            com.ss.ugc.aweme.FallCardCoverBgColor r0 = r0.coverBgColor
            if (r0 == 0) goto L48
            java.lang.String r1 = r0.forWhite
            goto L36
        L48:
            r1 = r6
            goto L36
        L4a:
            r5 = r6
            goto L22
        L4c:
            r5 = r6
            goto L1c
        L4e:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.IllegalArgumentException -> L57
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.IllegalArgumentException -> L57
            goto L63
        L57:
            r4 = move-exception
            java.lang.String r3 = "java/lang/IllegalArgumentException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.mix.vie.sta6.q.pre.StaggerMaskPresenter"
            java.lang.String r0 = "getPlaceholderDrawable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L63:
            if (r6 == 0) goto L6c
            int r0 = r6.intValue()
            r5.setColor(r0)
        L6c:
            return r5
        L6d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerMaskPresenter.q0(com.ss.android.ugc.aweme.feed.model.Aweme):android.graphics.drawable.Drawable");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void X(LifecycleOwner lifecycleOwner) {
        QLiveData<Unit> qLiveData;
        ConcurrentHashMap<String, QLiveData<Boolean>> concurrentHashMap;
        String str;
        C863720Xnj c863720Xnj;
        QLiveData<Aweme> qLiveData2;
        QLiveData<Unit> qLiveData3;
        QLiveData<C860990XjK> qLiveData4;
        QLiveData<Unit> qLiveData5;
        QLiveData<C861550XkE> qLiveData6;
        QLiveData<C860990XjK> qLiveData7;
        QLiveData<C868170Xuu> qLiveData8;
        QLiveData<C860990XjK> qLiveData9;
        QLiveData<Aweme> qLiveData10;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.X(lifecycleOwner);
        C861150Xja c861150Xja = (C861150Xja) this.e.getValue();
        if (c861150Xja != null && (qLiveData10 = c861150Xja.b) != null) {
            qLiveData10.observe(getQContext().lifecycleOwner(), this.G);
        }
        C865370XqO c865370XqOR0 = r0();
        if (c865370XqOR0 != null && (qLiveData9 = c865370XqOR0.d) != null) {
            qLiveData9.observe(getQContext().lifecycleOwner(), this.w);
        }
        C865370XqO c865370XqOR02 = r0();
        if (c865370XqOR02 != null && (qLiveData8 = c865370XqOR02.f) != null) {
            qLiveData8.observe(getQContext().lifecycleOwner(), this.y);
        }
        C865370XqO c865370XqOR03 = r0();
        if (c865370XqOR03 != null && (qLiveData7 = c865370XqOR03.e) != null) {
            qLiveData7.observe(getQContext().lifecycleOwner(), this.x);
        }
        C865370XqO c865370XqOR04 = r0();
        if (c865370XqOR04 != null && (qLiveData6 = c865370XqOR04.l) != null) {
            qLiveData6.observe(getQContext().lifecycleOwner(), this.A);
        }
        C865370XqO c865370XqOR05 = r0();
        if (c865370XqOR05 != null && (qLiveData5 = c865370XqOR05.v) != null) {
            qLiveData5.observe(getQContext().lifecycleOwner(), this.B);
        }
        C865370XqO c865370XqOR06 = r0();
        if (c865370XqOR06 != null && (qLiveData4 = c865370XqOR06.h) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.z);
        }
        C865370XqO c865370XqOR07 = r0();
        if (c865370XqOR07 != null && (qLiveData3 = c865370XqOR07.r) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.C);
        }
        C865370XqO c865370XqOR08 = r0();
        if (c865370XqOR08 != null && (qLiveData2 = c865370XqOR08.s) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.D);
        }
        C862390Xla c862390Xla = (C862390Xla) this.g.getValue();
        if (c862390Xla != null && (concurrentHashMap = c862390Xla.c) != null) {
            SearchCardStaggerModel searchCardStaggerModel = this.i;
            if (searchCardStaggerModel != null && (c863720Xnj = searchCardStaggerModel.V) != null) {
                str = c863720Xnj.LIZJ;
            } else {
                str = null;
            }
            QLiveData<Boolean> qLiveData11 = concurrentHashMap.get(str);
            if (qLiveData11 != null) {
                qLiveData11.observe(lifecycleOwner, this.E);
            }
        }
        C860660Xin c860660Xin = (C860660Xin) this.v.getValue();
        if (c860660Xin != null && (qLiveData = c860660Xin.i) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.F);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0131  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerMaskPresenter.Y(com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0153  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(com.ss.android.ugc.aweme.feed.model.Aweme r9, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r10) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerMaskPresenter.d0(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0(com.bytedance.lighten.loader.SmartImageView r10, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r11, com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            r9 = this;
            java.lang.String r0 = "item"
            r6 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = r10
            if (r5 != 0) goto La
            return
        La:
            r3 = r9
            boolean r0 = r3.e0(r6)
            if (r0 == 0) goto L12
            return
        L12:
            com.ss.android.ugc.aweme.feed.model.Video r1 = r6.getVideo()
            boolean r0 = r3.u0()
            if (r0 == 0) goto L77
            android.graphics.drawable.Drawable r0 = r3.q0(r6)
            r5.setPlaceholderImage(r0)
        L23:
            r8 = r11
            if (r1 == 0) goto L4a
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r1.getIntelligentCover()
            if (r4 != 0) goto L7b
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r1.getResetCover()
            if (r4 != 0) goto L7b
            if (r1 == 0) goto L4a
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r1.getCover()
            if (r4 != 0) goto L7b
            if (r1 == 0) goto L4a
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r1.getOriginCover()
            if (r4 != 0) goto L7b
            if (r1 == 0) goto L4a
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r1.getOriginCover()
            if (r4 != 0) goto L72
        L4a:
            java.util.List r0 = r6.getImageInfos()
            if (r0 == 0) goto L76
            java.util.List r0 = r6.getImageInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L76
            java.util.List r1 = r6.getImageInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r0.getLabelThumb()
            if (r4 == 0) goto L76
        L72:
            r7 = 1
            r3.v0(r4, r5, r6, r7, r8)
        L76:
            return
        L77:
            X.C870570Xym.LIZIZ(r5)
            goto L23
        L7b:
            boolean r2 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment.LIZJ
            if (r2 == 0) goto L94
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto La2
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r1
            if (r1 == 0) goto La2
            java.lang.String r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi.LJI(r6, r8)
            r1.dimensionRatio = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r1)
        L94:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment.LIZ
            if (r2 == 0) goto L9d
            r7 = 0
            r3.v0(r4, r5, r6, r7, r8)
            return
        L9d:
            r7 = 1
            r3.v0(r4, r5, r6, r7, r8)
            return
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerMaskPresenter.c0(com.bytedance.lighten.loader.SmartImageView, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void v0(final UrlModel urlModel, final SmartImageView smartImageView, final Aweme aweme, final boolean z, final SearchMixFeed searchMixFeed) {
        int i;
        if (i.LIZ(aweme)) {
            i = 7082624;
        } else if (i.LIZIZ(aweme)) {
            i = 2534528;
        } else {
            i = -1;
        }
        Lazy lazy = SearchImageLoadDelayAB.LIZIZ;
        List<Integer> listLIZ = ((C866110Xra) lazy.getValue()).LIZ();
        if (listLIZ != null && listLIZ.contains(Integer.valueOf(i)) && smartImageView != null) {
            smartImageView.setController(null);
        }
        Runnable runnable = new Runnable() { // from class: X.0XrZ
            public CallbackRunnable _d_p;
            public final /* synthetic */ String c = "StaggerMaskPresenter";

            @Override // java.lang.Runnable
            public final void run() {
                StaggerMaskPresenter staggerMaskPresenter = this.a;
                UrlModel urlModel2 = urlModel;
                String str = this.c;
                final SmartImageView smartImageView2 = smartImageView;
                final Aweme aweme2 = aweme;
                boolean z2 = z;
                final SearchMixFeed searchMixFeed2 = searchMixFeed;
                if (smartImageView2 == null) {
                    staggerMaskPresenter.getClass();
                    return;
                }
                Drawable drawableQ0 = staggerMaskPresenter.q0(aweme2);
                if (z2) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZ = C870570Xym.LIZ(smartImageView2, urlModel2, str, drawableQ0);
                    if (lightenImageRequestBuilderLIZ == null) {
                        return;
                    }
                    lightenImageRequestBuilderLIZ.display();
                    return;
                }
                Lazy lazy2 = DualColumnCoverStyleExperiment.LIZ;
                if (!MixMultiColumnExperiment.LIZJ) {
                    return;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLIZ2 = C870570Xym.LIZ(smartImageView2, urlModel2, str, drawableQ0);
                smartImageView2.setActualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLIZ2.display(new DummyImageDisplayListener() { // from class: X.0XyW
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Integer numValueOf;
                        String desc;
                        SearchMixFeed searchMixFeed3 = searchMixFeed2;
                        String strReplace$default = null;
                        if (searchMixFeed3 != null) {
                            numValueOf = Integer.valueOf(searchMixFeed3.getDoubleColumnLayoutType());
                        } else {
                            numValueOf = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[onComplete] doubleColumnLayoutType:");
                        sb.append(numValueOf);
                        sb.append(" aweme:");
                        Aweme aweme3 = aweme2;
                        if (aweme3 != null && (desc = aweme3.getDesc()) != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(desc, "\n", "", false, 4, (Object) null);
                        }
                        sb.append(strReplace$default);
                        StringBuilderCache.release(sb);
                        if (numValueOf != null && numValueOf.intValue() == 3) {
                            SmartImageView smartImageView3 = smartImageView2;
                            if (smartImageView3 != null) {
                                smartImageView3.setActualImageScaleType(ScaleType.CENTER_CROP);
                                return;
                            }
                            return;
                        }
                        if (imageInfo != null) {
                            Integer numValueOf2 = Integer.valueOf(imageInfo.getWidth());
                            Integer numValueOf3 = Integer.valueOf(imageInfo.getHeight());
                            if (numValueOf3 != null && numValueOf3.intValue() != 0 && C0G0D.LJI(numValueOf2) / C0G0D.LJI(numValueOf3) > 0.75f) {
                                SmartImageView smartImageView4 = smartImageView2;
                                if (smartImageView4 != null) {
                                    smartImageView4.setActualImageScaleType(ScaleType.FIT_CENTER);
                                    return;
                                }
                                return;
                            }
                        }
                        SmartImageView smartImageView5 = smartImageView2;
                        if (smartImageView5 == null) {
                            return;
                        }
                        smartImageView5.setActualImageScaleType(ScaleType.CENTER_CROP);
                    }
                });
                smartImageView2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
        };
        List<Integer> listLIZ2 = ((C866110Xra) lazy.getValue()).LIZ();
        if (listLIZ2 != null && listLIZ2.contains(Integer.valueOf(i))) {
            TransmitHandler transmitHandler = C0PHQ.LIZ;
            long jLIZJ = ((C866110Xra) lazy.getValue()).LIZJ();
            String strLIZIZ = ((C866110Xra) lazy.getValue()).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            C0PHQ.LIZ(jLIZJ, runnable, strLIZIZ);
            return;
        }
        runnable.run();
    }
}
