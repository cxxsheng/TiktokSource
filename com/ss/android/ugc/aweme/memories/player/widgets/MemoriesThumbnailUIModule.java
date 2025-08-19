package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C0USA;
import X.C1386960m5T;
import X.C1387700m6f;
import X.C2268221DjV;
import X.C736230Sna;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesHolder;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryBottomUIOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryWhiteSelectedBGEnable;
import com.ss.android.ugc.aweme.memories.ui.gallery.GalleryThumbnailView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class MemoriesThumbnailUIModule extends QUIModule {
    public final MemoriesHolder a;
    public final View b;
    public final VideoViewHolderProducerParams c;
    public GalleryThumbnailView d;
    public C1386960m5T e;
    public View f;
    public View g;
    public final int h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MemoriesThumbnailUIModule";
    }

    /* renamed from: com.ss.android.ugc.aweme.memories.player.widgets.MemoriesThumbnailUIModule$presenter$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, MemoriesThumbnailUIModule.class, "bind", "bind()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = this.receiver;
            obj.getClass();
            EventBusWrapper.register(obj);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.memories.player.widgets.MemoriesThumbnailUIModule$presenter$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, MemoriesThumbnailUIModule.class, "unbind", "unbind()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = this.receiver;
            obj.getClass();
            EventBusWrapper.unregister(obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public final C1386960m5T presenter() {
        if (this.e == null) {
            this.e = new C1386960m5T(this.a, this.c, new AnonymousClass1(this), new AnonymousClass2(this));
        }
        C1386960m5T c1386960m5T = this.e;
        Intrinsics.checkNotNull(c1386960m5T, "null cannot be cast to non-null type com.ss.android.ugc.aweme.memories.player.widgets.MemoriesThumbnailUIPresenter");
        return c1386960m5T;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        View view = getView();
        if (view != null) {
            return view.getVisibility();
        }
        return 0;
    }

    @Subscribe
    public final void onVideoEvent(C0USA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            View view = getView();
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(final View view) {
        TextView textView;
        Object parent;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        C1387700m6f.LIZ("memories MemoriesThumbnailUIModule:onViewCreated");
        C1386960m5T c1386960m5TPresenter = presenter();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GalleryThumbnailView galleryThumbnailView = this.d;
        View view3 = this.f;
        c1386960m5TPresenter.getClass();
        c1386960m5TPresenter.f3299m = context;
        c1386960m5TPresenter.e = galleryThumbnailView;
        c1386960m5TPresenter.i = view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3eo_res_0x7f0abf14);
        } else {
            textView = null;
        }
        c1386960m5TPresenter.j = textView;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3ep_res_0x7f0abf15);
        }
        if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
            if (galleryThumbnailView != null) {
                parent = galleryThumbnailView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0h1_res_0x7f0aaca9);
            }
            c1386960m5TPresenter.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        c1386960m5TPresenter.LIZIZ();
        C1386960m5T c1386960m5TPresenter2 = presenter();
        c1386960m5TPresenter2.getClass();
        C1387700m6f.LIZ("memories MemoriesThumbnailUIPresenter:loadData");
        IExternalService.Companion.asyncSpi(C2268221DjV.LIZIZ()).execute(new ALambdaS913S0100000_29(c1386960m5TPresenter2, 445));
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0487
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                float fDip2Px;
                view.removeOnLayoutChangeListener(this);
                int i9 = C14HE.LJIIL;
                if (!C920003bv.LIZ.LJIIIIZZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpp).setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpr).setVisibility(0);
                    fDip2Px = UIUtils.dip2Px(66.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(8.0f);
                }
                ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qps).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (int) fDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qps), marginLayoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qps).setVisibility(0);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d43f0, viewGroup, false);
        this.d = (GalleryThumbnailView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qpq);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qp_);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (PastMemoryBottomUIOptimize.LIZ() && (view = this.g) != null) {
            ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        }
        if (PastMemoryOptimize.LIZ()) {
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0gm_res_0x7f0aac6f);
        }
        if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qps);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = this.h;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
            GalleryThumbnailView galleryThumbnailView = this.d;
            if (galleryThumbnailView != null) {
                ViewGroup.LayoutParams layoutParams2 = galleryThumbnailView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.height = this.h;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(galleryThumbnailView, marginLayoutParams2);
            }
        }
        C1387700m6f.LIZ("memories MemoriesThumbnailUIModule:onCreateView");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThumbnailUIModule(MemoriesHolder memoriesHolder, View rootView, VideoViewHolderProducerParams params) {
        super(R.id.e08);
        Intrinsics.checkNotNullParameter(memoriesHolder, "memoriesHolder");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = memoriesHolder;
        this.b = rootView;
        this.c = params;
        UIUtils.dip2Px(58.0f);
        this.h = (int) C736230Sna.LIZ(55.0f);
    }
}
