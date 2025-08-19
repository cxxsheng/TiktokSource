package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B63;
import X.C1B8J;
import X.C2205101BBx;
import X.C2205191BCg;
import X.C507940JpF;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2DisableButtonFoldExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedScrollFixSettings;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class RecCardShownOptComponent extends C1B8J {
    public boolean c;
    public int d;
    public C2205191BCg e;
    public AnimType f;
    public View g;
    public View h;
    public ViewGroup i;
    public View j;
    public Rect k;
    public Rect o;
    public Runnable p;
    public final String b = "C2CardShownOpt";
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 143));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8847m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 320));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(199));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimType[] $VALUES;
        public static final AnimType LONG_ARTICLE;
        public static final AnimType PHOTOS;
        public static final AnimType VIDEO;

        public static EnumEntries<AnimType> getEntries() {
            return $ENTRIES;
        }

        public static AnimType[] values() {
            return (AnimType[]) $VALUES.clone();
        }

        static {
            AnimType animType = new AnimType("VIDEO", 0);
            VIDEO = animType;
            AnimType animType2 = new AnimType("PHOTOS", 1);
            PHOTOS = animType2;
            AnimType animType3 = new AnimType("LONG_ARTICLE", 2);
            LONG_ARTICLE = animType3;
            AnimType[] animTypeArr = {animType, animType2, animType3};
            $VALUES = animTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animTypeArr);
        }

        public static AnimType valueOf(String str) {
            return (AnimType) Enum.valueOf(AnimType.class, str);
        }

        public AnimType(String str, int i) {
        }
    }

    @Override // X.C1B8J
    public final void onResume() {
        Runnable runnable = this.p;
        if (runnable != null) {
            Intrinsics.checkNotNull(runnable);
            runnable.run();
            View view = this.h;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.p);
            }
            this.p = null;
        }
    }

    @Override // X.C1B8J
    public final void LJJII() {
        if (this.f == AnimType.VIDEO) {
            if (PhotosFlowPageOpenOpt3AB.LIZ.getCardShootOpt()) {
                Runnable runnable = new Runnable() { // from class: X.1BFA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIJ(true);
                        this.a.p = null;
                    }
                };
                this.p = runnable;
                View view = this.h;
                if (view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, runnable, 1500L);
                    return;
                }
                return;
            }
            LJJIJ(true);
        }
    }

    @Override // X.C1B8J
    public final void LJJ() {
        C1B63 c1b63;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        AnimType animType = this.f;
        if (animType == AnimType.PHOTOS) {
            if (PhotosFlowPageOpenOpt3AB.LIZ.getCardShootOpt()) {
                Runnable runnable = new Runnable() { // from class: X.1BF9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIJ(false);
                        this.a.p = null;
                    }
                };
                this.p = runnable;
                View view = this.h;
                if (view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, runnable, 1500L);
                    return;
                }
                return;
            }
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 == null || (recyclerView2 = c1b632.getRecyclerView()) == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(recyclerView2, new Runnable() { // from class: X.1BFB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIJ(false);
                }
            }, 200L);
            return;
        }
        if (animType != AnimType.LONG_ARTICLE || (c1b63 = LJIILIIL().getViewContext().LIZ) == null || (recyclerView = c1b63.getRecyclerView()) == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1BFC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIJ(false);
            }
        }, 200L);
    }

    public final Rect LJJIIJZLJL() {
        Rect rectLJJIIZI = null;
        viewGroup = null;
        ViewGroup viewGroup = null;
        rectLJJIIZI = null;
        if (((Boolean) C2FeedScrollFixSettings.LIZ.getValue()).booleanValue() && !C2RecommendFeedNewEntryExp.LJIIIIZZ()) {
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 != null && ViewExtensionsKt.isVisibile(viewGroup2)) {
                viewGroup = viewGroup2;
            }
            this.o = LJJIIZI(viewGroup);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selected pos: ");
            sb.append(this.o);
            StringBuilderCache.release(sb);
        } else if (C2RecommendFeedNewEntryExp.LIZ() || C2DisableButtonFoldExp.LIZ()) {
            View view = this.j;
            if (view == null || !ViewExtensionsKt.isVisibile(view)) {
                view = null;
            }
            ViewGroup viewGroup3 = this.i;
            if (viewGroup3 != null && Boolean.valueOf(ViewExtensionsKt.isVisibile(viewGroup3)).booleanValue()) {
                rectLJJIIZI = LJJIIZI(view);
            }
            this.o = rectLJJIIZI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("selected pos: ");
            sb2.append(this.o);
            StringBuilderCache.release(sb2);
        }
        return this.o;
    }

    public final Rect LJJIIZI(View view) {
        if (view == null) {
            return new Rect();
        }
        Rect rectLIZLLL = ViewUtils.LIZLLL(view);
        Intrinsics.checkNotNullExpressionValue(rectLIZLLL, "getViewLocationRectOnScreen(...)");
        return rectLIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(final boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 == 0) goto L4b
            int r2 = r6.d
            X.1BCg r5 = r6.e
            X.0ME3 r0 = r6.LJIILIIL()
            X.0Le9 r0 = r0.getViewContext()
            X.1B63 r0 = r0.LIZ
            r4 = 0
            r3 = 0
            if (r0 == 0) goto L43
            androidx.recyclerview.widget.RecyclerView r1 = r0.getRecyclerView()
            if (r1 == 0) goto L43
            boolean r0 = androidx.core.view.ViewCompat.isLaidOut(r1)
            if (r0 == 0) goto L5c
            boolean r0 = r1.isLayoutRequested()
            if (r0 != 0) goto L5c
            r1.scrollBy(r4, r2)
            if (r5 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.LIZ
        L2f:
            boolean r0 = com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp.LIZ()
            if (r0 == 0) goto L4c
            if (r5 == 0) goto L43
            android.view.View r1 = r5.LIZIZ
        L39:
            if (r1 == 0) goto L43
            com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.RecCardShownOptComponent$tryScrollRV$1$1$1 r0 = new com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.RecCardShownOptComponent$tryScrollRV$1$1$1
            r0.<init>(r7, r2, r1)
            t.TimonTransmit.android_view_View_post(r1, r0)
        L43:
            r6.d = r4
            r6.c = r4
            r6.e = r3
            r6.f = r3
        L4b:
            return
        L4c:
            if (r5 == 0) goto L43
            android.view.View r1 = r5.LIZIZ
            if (r1 == 0) goto L43
            r0 = 2131367736(0x7f0a1738, float:1.8355402E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            goto L39
        L5a:
            r2 = r3
            goto L2f
        L5c:
            X.1BF7 r0 = new X.1BF7
            r0.<init>(r6)
            r1.addOnLayoutChangeListener(r0)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.RecCardShownOptComponent.LJJIJ(boolean):void");
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = view;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy__res_0x7f0a178a);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy8);
        ((C2205101BBx) this.f8847m.getValue()).b.observe(LJIILIIL().getFragment(), new C507940JpF(new ALambdaS930S0100000_46(this, 167)));
    }
}
