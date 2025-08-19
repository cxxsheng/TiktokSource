package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0ME3;
import X.C1B63;
import X.C1B8J;
import X.C1B9I;
import X.C1BBL;
import X.C507830Jp4;
import X.InterfaceC2203121B4h;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class DislikeComponent extends C1B8J {
    public CardConfig b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(38));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 231));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 230));
    public boolean f;

    @Override // X.C1B8J
    public final void LJIJ() {
        EventBusWrapper.register(this);
    }

    @Override // X.C1B8J
    public final void onResume() {
        LJJIIZI();
    }

    @Override // X.C1B8J
    public final void LJIL() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final void LJJIIZI() {
        RecyclerView recyclerView;
        if (this.f) {
            this.f = false;
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                new C1B9I(recyclerView);
            }
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c1b632.LJ();
            }
        }
    }

    @Override // X.C1B8J
    public final void LJIILJJIL(C2FeedArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.b = arguments.LIZIZ;
    }

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            LJJIIJZLJL(aid, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append('[');
        r1.append(com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r7));
        r1.append(']');
        r9.LIZ(com.bytedance.memoryx.StringBuilderCache.release(r1), "video_tag");
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013e  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleDislikeEvent(final X.C19UB r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.DislikeComponent.handleDislikeEvent(X.19UB):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLiveDislikeEvent(X.C923550a22 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.DislikeComponent.onLiveDislikeEvent(X.0a22):void");
    }

    public final void LJJIIJZLJL(String str, boolean z) {
        InterfaceC2203121B4h dataContext = LJIILIIL().getDataContext();
        int i = 0;
        int i2 = -1;
        for (Aweme aweme : dataContext) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(aweme.getAid(), str)) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 != -1) {
            dataContext.remove(i2);
            this.f = true;
            if (z) {
                LJJIIZI();
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((DislikeVM) this.d.getValue()).a.observe(LJIILIIL().getFragment(), new C507830Jp4(new ALambdaS518S0200000_46(this, view, 22)));
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1BBL.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 106));
    }
}
