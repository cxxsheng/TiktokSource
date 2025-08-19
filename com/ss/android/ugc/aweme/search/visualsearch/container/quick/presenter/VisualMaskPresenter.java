package com.ss.android.ugc.aweme.search.visualsearch.container.quick.presenter;

import X.C0YN2;
import X.C866130Xrc;
import X.C866180Xrh;
import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchUpgrade;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VisualMaskPresenter extends SearchCardMaskPresenter {
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 402));

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter
    public final void m0() {
        String str;
        if (!C866130Xrc.LIZ()) {
            Object value = this.n.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            View view = (View) value;
            if (view != null) {
                Lazy lazy = VisualSearchUpgrade.LIZ;
                SearchCardStaggerModel searchCardStaggerModel = this.i;
                if (searchCardStaggerModel != null) {
                    str = searchCardStaggerModel.P1;
                } else {
                    str = null;
                }
                if (VisualSearchUpgrade.LIZ(str)) {
                    C0YN2.LJIIJ(view, (int) C866180Xrh.LIZ(), true, true, false, false);
                } else {
                    super.m0();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(com.ss.android.ugc.aweme.feed.model.Aweme r6, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r7) {
        /*
            r5 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = X.C21629519e6.LJJLJ(r6)
            r3 = 0
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.feed.model.search.SearchSingleImage r0 = r6.singleImage
            if (r0 == 0) goto L9c
            java.lang.Integer r0 = r0.getWidth()
            if (r0 == 0) goto L9c
            int r1 = r0.intValue()
        L1a:
            com.ss.android.ugc.aweme.feed.model.search.SearchSingleImage r0 = r6.singleImage
            if (r0 == 0) goto L28
            java.lang.Integer r0 = r0.getHeight()
            if (r0 == 0) goto L28
            int r3 = r0.intValue()
        L28:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.<init>(r1, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            com.bytedance.lighten.loader.SmartImageView r0 = r5.f0()
            r2 = 0
            if (r0 == 0) goto L54
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
        L54:
            boolean r0 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto Lee
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r2
            if (r2 == 0) goto Lee
            if (r3 <= 0) goto L81
            float r1 = (float) r4
            float r0 = (float) r3
            float r1 = r1 / r0
            r0 = 1068149419(0x3faaaaab, float:1.3333334)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L76
            java.lang.String r0 = "H,4:3"
            r2.dimensionRatio = r0
        L6c:
            com.bytedance.lighten.loader.SmartImageView r0 = r5.f0()
            if (r0 == 0) goto L75
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        L75:
            return
        L76:
            r0 = 1061158912(0x3f400000, float:0.75)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L81
            java.lang.String r0 = "H,3:4"
            r2.dimensionRatio = r0
            goto L6c
        L81:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "H,"
            r1.append(r0)
            r1.append(r4)
            r0 = 58
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.dimensionRatio = r0
            goto L6c
        L9c:
            r1 = 0
            goto L1a
        L9f:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto Lbc
            int r1 = r0.getWidth()
        La9:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto Lba
            int r0 = r0.getHeight()
        Lb3:
            if (r1 == 0) goto Lbe
            if (r0 == 0) goto Lbe
            r3 = r0
            goto L28
        Lba:
            r0 = 0
            goto Lb3
        Lbc:
            r1 = 0
            goto La9
        Lbe:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto Lec
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto Lec
            java.lang.Integer r0 = r0.getWidth()
            if (r0 == 0) goto Lec
            int r1 = r0.intValue()
        Ld4:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L28
            java.lang.Integer r0 = r0.getHeight()
            if (r0 == 0) goto L28
            int r3 = r0.intValue()
            goto L28
        Lec:
            r1 = 0
            goto Ld4
        Lee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.container.quick.presenter.VisualMaskPresenter.d0(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0(com.bytedance.lighten.loader.SmartImageView r9, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r10, com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            r8 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            if (r9 != 0) goto L8
            return
        L8:
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r8.i
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L19
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f8617m
            if (r0 == 0) goto L19
            boolean r0 = r0.getSearchRecalled()
            if (r0 != r4) goto L19
            return
        L19:
            android.view.View r1 = r8.getView()
            r0 = 2131389089(0x7f0a6aa1, float:1.8398711E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r1 == 0) goto L2e
            X.0YHH r0 = new X.0YHH
            r0.<init>()
            r1.setAccessibilityDelegate(r0)
        L2e:
            com.ss.android.ugc.aweme.feed.model.Video r7 = r11.getVideo()
            boolean r0 = X.C21629519e6.LJJLJ(r11)
            r6 = 0
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r5.<init>()
            com.ss.android.ugc.aweme.feed.model.search.SearchSingleImage r0 = r11.singleImage
            java.lang.String r2 = ""
            if (r0 == 0) goto L4a
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L4b
        L4a:
            r0 = r2
        L4b:
            r5.setUri(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.ss.android.ugc.aweme.feed.model.search.SearchSingleImage r0 = r11.singleImage
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.getImageUrl()
            if (r0 == 0) goto L5e
            r2 = r0
        L5e:
            r1.add(r2)
            r5.setUrlList(r1)
        L64:
            r2 = 2131105700(0x7f0617a4, float:1.782393E38)
            java.lang.String r1 = "VisualMaskPresenter"
            if (r5 == 0) goto L9f
            X.08hE r0 = X.C2227308hI.LIZ(r5)
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r0)
            r0.callerId(r1)
            r0.placeholder(r2)
            r0.into(r9)
            r0.display()
            return
        L80:
            if (r7 == 0) goto L9d
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r7.getIntelligentCover()
            if (r5 != 0) goto L64
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r7.getResetCover()
            if (r5 != 0) goto L64
            if (r7 == 0) goto L9d
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r7.getCover()
            if (r5 != 0) goto L64
            if (r7 == 0) goto L9d
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r7.getOriginCover()
            goto L64
        L9d:
            r5 = r6
            goto L64
        L9f:
            if (r7 == 0) goto La7
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r7.getOriginCover()
            if (r6 != 0) goto Lcb
        La7:
            java.util.List r0 = r11.getImageInfos()
            if (r0 == 0) goto Lcb
            java.util.List r0 = r11.getImageInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= r4) goto Lcb
            java.util.List r0 = r11.getImageInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r0.getLabelThumb()
        Lcb:
            X.08hE r0 = X.C2227308hI.LIZ(r6)
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r0)
            r0.callerId(r1)
            r0.placeholder(r2)
            r0.into(r9)
            r0.display()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.container.quick.presenter.VisualMaskPresenter.c0(com.bytedance.lighten.loader.SmartImageView, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
