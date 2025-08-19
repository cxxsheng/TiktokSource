package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C1227850hwq;
import X.C1I11;
import X.C866660XsT;
import X.C868200Xux;
import X.C870640Xyt;
import X.InterfaceC1297170jke;
import X.InterfaceC864550Xp4;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoContainerSizePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoContainerSizePresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final Lazy e;
    public Observer<C1I11> f;
    public final C870640Xyt g;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.f;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Xyt] */
    public VideoContainerSizePresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 349));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 348));
        this.g = new InterfaceC1297170jke(this) { // from class: X.0Xyt
            public final /* synthetic */ VideoContainerSizePresenter<S> LIZ;

            {
                this.LIZ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                VideoContainerSizePresenter<S> videoContainerSizePresenter = this.LIZ;
                C866660XsT c866660XsT = (C866660XsT) videoContainerSizePresenter.b;
                if (c866660XsT != null) {
                    videoContainerSizePresenter.V(c866660XsT, windowSizeUpdate.LIZIZ);
                }
            }
        };
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT c866660XsT) {
        View view;
        C866660XsT moduleModel = c866660XsT;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        Fragment fragment = QPresenterKt.getFragment(this);
        if (fragment != null) {
            view = fragment.getView();
        } else {
            view = null;
        }
        C1227850hwq c1227850hwq = new C1227850hwq(view);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        C870640Xyt c870640Xyt = this.g;
        duxWindowAdaptManager.getClass();
        this.f = DuxWindowAdaptManager.LJ(c1227850hwq, false, c870640Xyt);
        V(moduleModel, DuxWindowAdaptManager.LJI(null));
    }

    public final void V(C866660XsT c866660XsT, AvailableWindowSize availableWindowSize) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Aweme aweme = c866660XsT.a;
        if (aweme != null) {
            Size sizeLIZ = c866660XsT.h.LIZ(aweme, availableWindowSize);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updateVideoContainerSize] width=");
            sb.append(sizeLIZ.getWidth());
            sb.append(", height=");
            sb.append(sizeLIZ.getHeight());
            sb.append(' ');
            C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
            View view = (View) this.e.getValue();
            if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                layoutParams2.width = sizeLIZ.getWidth();
                layoutParams2.height = sizeLIZ.getHeight();
            }
            Size sizeLIZ2 = c866660XsT.h.LIZ(aweme, availableWindowSize);
            View view2 = (View) this.d.getValue();
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.width = sizeLIZ2.getWidth();
                layoutParams.height = sizeLIZ2.getHeight();
            }
        }
    }
}
