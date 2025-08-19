package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import X.C0ZHL;
import X.C1214790hbm;
import X.C874120YAt;
import X.C898510Z6o;
import X.C899190Z9e;
import X.InterfaceC1208950hSM;
import X.InterfaceC1215020hc9;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC898080Z4x;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardInsertManagerModule;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public final class TopOneCardInsertManagerModule extends BaseModule {
    public String d;
    public boolean e;
    public RecyclerView f;
    public FeedStructModel g;
    public InterfaceC891850Ys0<C898510Z6o> h;
    public final ConcurrentLinkedQueue<FeedStructModel> i = new ConcurrentLinkedQueue<>();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
    public final C899190Z9e k = new InterfaceC1215020hc9() { // from class: X.0Z9e
        @Override // X.InterfaceC1215020hc9
        public final void onPause() {
        }

        @Override // X.InterfaceC1215020hc9
        public final void onResume() {
        }

        @Override // X.InterfaceC1215020hc9
        public final void LIZ() {
            int iHashCode;
            RecyclerView recyclerView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onExpand isHasGeneralTopOneNode:");
            sb.append(this.LIZ.e);
            sb.append(" rootFeedModel.hasceode:");
            C898510Z6o c898510Z6oJ0 = this.LIZ.J0();
            if (c898510Z6oJ0 != null) {
                iHashCode = c898510Z6oJ0.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            StringBuilderCache.release(sb);
            TopOneCardInsertManagerModule topOneCardInsertManagerModule = this.LIZ;
            if (topOneCardInsertManagerModule.e && topOneCardInsertManagerModule.i.size() > 0) {
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = topOneCardInsertManagerModule.i.size();
                FeedStructModel feedStructModel = topOneCardInsertManagerModule.g;
                if (feedStructModel != null && (recyclerView = topOneCardInsertManagerModule.f) != null) {
                    new C0BID(recyclerView, new ALambdaS244S0300000_21(topOneCardInsertManagerModule, feedStructModel, intRef, 7)).run();
                }
            }
        }

        @Override // X.InterfaceC1215020hc9
        public final void LIZJ(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // X.InterfaceC1215020hc9
        public final void LIZLLL(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // X.InterfaceC1215020hc9
        public final void LIZIZ(int i, boolean z) {
            int iHashCode;
            RecyclerView recyclerView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInsertCard isInsertCard:");
            sb.append(z);
            sb.append(" leaveHeight:");
            sb.append(i);
            sb.append(" isHasGeneralTopOneNode:");
            sb.append(this.LIZ.e);
            sb.append(" rootFeedModel.hasceode:");
            C898510Z6o c898510Z6oJ0 = this.LIZ.J0();
            if (c898510Z6oJ0 != null) {
                iHashCode = c898510Z6oJ0.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            StringBuilderCache.release(sb);
            TopOneCardInsertManagerModule topOneCardInsertManagerModule = this.LIZ;
            if (topOneCardInsertManagerModule.e && z && topOneCardInsertManagerModule.i.size() > 0) {
                FeedStructModel feedStructModelPoll = topOneCardInsertManagerModule.i.poll();
                FeedStructModel feedStructModel = topOneCardInsertManagerModule.g;
                if (feedStructModel != null && (recyclerView = topOneCardInsertManagerModule.f) != null) {
                    new C0BID(recyclerView, new ALambdaS244S0300000_21(topOneCardInsertManagerModule, feedStructModel, feedStructModelPoll, 8)).run();
                }
            }
        }
    };

    public final C898510Z6o J0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb == null) {
            return null;
        }
        return interfaceC887880Ylb.h();
    }

    public final InterfaceC1208950hSM K0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1208950hSM) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1208950hSM) {
            obj = next;
        }
        return (InterfaceC1208950hSM) obj;
    }

    public static FlatFeedModelToListHelper I0(C898510Z6o c898510Z6o) {
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        InterfaceC898080Z4x flatListHelper = c898510Z6o.getFlatListHelper();
        Intrinsics.checkNotNull(flatListHelper, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper");
        return (FlatFeedModelToListHelper) flatListHelper;
    }

    public final void L0(C898510Z6o c898510Z6o) {
        FeedStructModel struct = c898510Z6o.getStruct();
        if (struct != null) {
            struct.traverseNew(new ALambdaS905S0100000_21(this, 110));
        }
    }

    public final void M0(C898510Z6o c898510Z6o) {
        InterfaceC1208950hSM interfaceC1208950hSMK0;
        InterfaceC1208950hSM interfaceC1208950hSMK02;
        C1214790hbm.LIZ.getClass();
        String strLIZLLL = C1214790hbm.LIZLLL(c898510Z6o);
        if (!Intrinsics.areEqual(strLIZLLL, this.d) && !TextUtils.isEmpty(strLIZLLL)) {
            String str = this.d;
            if (str != null && (interfaceC1208950hSMK02 = K0()) != null) {
                interfaceC1208950hSMK02.LJLLI(str, this.k);
            }
            this.d = strLIZLLL;
            if (strLIZLLL != null && (interfaceC1208950hSMK0 = K0()) != null) {
                interfaceC1208950hSMK0.LLILZ(strLIZLLL, this.k);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLZIL(X.C0ZHL r5) {
        /*
            r4 = this;
            java.lang.String r0 = "moduleContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.LLLLLLLZIL(r5)
            X.0YAt r0 = r5.LIZLLL
            r3 = 0
            if (r0 == 0) goto L77
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L15:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L15
        L23:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L28
            r1 = r3
        L28:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
        L2a:
            r4.h = r1
            kotlin.Lazy r0 = r4.j
            java.lang.Object r2 = r0.getValue()
            X.0Z4H r2 = (X.C0Z4H) r2
            if (r2 == 0) goto L40
            androidx.fragment.app.Fragment r1 = r5.LIZIZ
            X.0Z9d r0 = new X.0Z9d
            r0.<init>()
            r2.LJJJJJ(r1, r0)
        L40:
            X.0YAt r0 = r5.LIZLLL
            if (r0 == 0) goto L73
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L4c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L4c
        L5a:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L5f
            r1 = r3
        L5f:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto L73
            android.view.View r1 = r1.LJJIJL()
        L67:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L6e
            r3 = r1
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
        L6e:
            r4.f = r3
            return
        L71:
            r1 = r3
            goto L5a
        L73:
            r1 = r3
            goto L67
        L75:
            r1 = r3
            goto L23
        L77:
            r1 = r3
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardInsertManagerModule.LLLLLLLZIL(X.0ZHL):void");
    }
}
