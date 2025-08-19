package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C0X0R;
import X.C1369280lcx;
import X.C1369450ldE;
import X.C1373670lk2;
import X.InterfaceC1369470ldG;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterContentAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C1369280lcx> a;
    public final Function1<C1369280lcx, Unit> b;
    public final Lazy c;

    public FilterContentAdapter() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final class TemplateViewHolder extends RecyclerView.ViewHolder implements InterfaceC1369470ldG {
        public final View a;
        public final ImageView b;
        public final CircleDraweeView c;
        public final TextView d;
        public final View e;
        public C1369280lcx f;
        public final RotateAnimation g;

        public final void h2() {
            Animation animation;
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f080651);
            }
            ImageView imageView2 = this.b;
            if (imageView2 != null && (animation = imageView2.getAnimation()) != null) {
                animation.cancel();
            }
            ImageView imageView3 = this.b;
            if (imageView3 != null) {
                imageView3.clearAnimation();
            }
            ImageView imageView4 = this.b;
            if (imageView4 != null) {
                imageView4.setRotation(0.0f);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
        @Override // X.InterfaceC1369470ldG
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void g2(X.C1369280lcx r7) {
            /*
                r6 = this;
                java.lang.String r0 = "currentData"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                r6.f = r7
                android.widget.TextView r1 = r6.d
                if (r1 == 0) goto L12
                X.0lcv r0 = r7.LIZLLL
                java.lang.String r0 = r0.LIZJ
                r1.setText(r0)
            L12:
                X.0lcv r0 = r7.LIZLLL
                java.lang.String r2 = r0.LJIIJJI
                com.ss.android.ugc.aweme.views.CircleDraweeView r0 = r6.c
                r1 = 0
                if (r0 == 0) goto L2f
                java.lang.Object r0 = r0.getTag()
                if (r0 == 0) goto L2f
                com.ss.android.ugc.aweme.views.CircleDraweeView r0 = r6.c
                if (r0 == 0) goto L29
                java.lang.Object r1 = r0.getTag()
            L29:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r0 != 0) goto L3b
            L2f:
                com.ss.android.ugc.aweme.views.CircleDraweeView r0 = r6.c
                com.ss.android.ugc.tools.image.AVFrescoHelper.bindImage(r0, r2)
                com.ss.android.ugc.aweme.views.CircleDraweeView r0 = r6.c
                if (r0 == 0) goto L3b
                r0.setTag(r2)
            L3b:
                int r1 = r7.LIZIZ
                r0 = -1
                r3 = 0
                r5 = 1
                if (r1 == r0) goto Lca
                if (r1 == 0) goto Lca
                r0 = 2
                if (r1 == r0) goto Laf
                android.widget.ImageView r0 = r6.b
                if (r0 == 0) goto L4e
                X.C0U20.LIZIZ(r0, r3)
            L4e:
                r6.h2()
            L51:
                android.view.View r1 = r6.e
                if (r1 == 0) goto L5a
                boolean r0 = r7.LIZ
                X.C0U20.LIZIZ(r1, r0)
            L5a:
                android.widget.TextView r2 = r6.d
                if (r2 == 0) goto L76
                android.view.View r0 = r6.itemView
                android.content.Context r0 = r0.getContext()
                android.content.res.Resources r1 = r0.getResources()
                boolean r0 = r7.LIZ
                if (r0 == 0) goto Lab
                r0 = 2131107186(0x7f061d72, float:1.7826944E38)
            L6f:
                int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
                r2.setTextColor(r0)
            L76:
                android.view.View r4 = r6.a
                boolean r0 = r7.LIZ
                if (r0 == 0) goto L95
                android.view.View r0 = r6.itemView
                android.content.Context r2 = r0.getContext()
                java.lang.Object[] r1 = new java.lang.Object[r5]
                X.0lcv r0 = r7.LIZLLL
                java.lang.String r0 = r0.LIZJ
                r1[r3] = r0
                r0 = 2131832970(0x7f11308a, float:1.9299009E38)
                java.lang.String r0 = r2.getString(r0, r1)
            L91:
                r4.setContentDescription(r0)
                return
            L95:
                android.view.View r0 = r6.itemView
                android.content.Context r2 = r0.getContext()
                java.lang.Object[] r1 = new java.lang.Object[r5]
                X.0lcv r0 = r7.LIZLLL
                java.lang.String r0 = r0.LIZJ
                r1[r3] = r0
                r0 = 2131832971(0x7f11308b, float:1.929901E38)
                java.lang.String r0 = r2.getString(r0, r1)
                goto L91
            Lab:
                r0 = 2131104056(0x7f061138, float:1.7820596E38)
                goto L6f
            Laf:
                android.widget.ImageView r0 = r6.b
                if (r0 == 0) goto Lb6
                X.C0U20.LIZIZ(r0, r5)
            Lb6:
                android.widget.ImageView r1 = r6.b
                if (r1 == 0) goto Lc0
                r0 = 2131232340(0x7f080654, float:1.8080786E38)
                r1.setImageResource(r0)
            Lc0:
                android.widget.ImageView r1 = r6.b
                if (r1 == 0) goto L51
                android.view.animation.RotateAnimation r0 = r6.g
                r1.startAnimation(r0)
                goto L51
            Lca:
                android.widget.ImageView r0 = r6.b
                if (r0 == 0) goto Ld1
                X.C0U20.LIZIZ(r0, r5)
            Ld1:
                r6.h2()
                goto L51
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterContentAdapter.TemplateViewHolder.g2(X.0lcx):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TemplateViewHolder(FilterContentAdapter filterContentAdapter, View item) {
            super(item);
            Intrinsics.checkNotNullParameter(item, "item");
            this.a = item;
            this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.mxl);
            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id._3nl_res_0x7f0ac080);
            CircleDraweeView circleDraweeView = (CircleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.mzy);
            this.c = circleDraweeView;
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id._3_q_res_0x7f0ac425);
            if (circleDraweeView != null) {
                GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(circleDraweeView.getResources()).build();
                Drawable drawableLJ = C0X0R.LJ(circleDraweeView.getResources().getDrawable(R.drawable.__res_0x7f08065e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(circleDraweeView.getResources(), R.color.__res_0x7f061c27));
                genericDraweeHierarchyBuild.setPlaceholderImage(drawableLJ);
                genericDraweeHierarchyBuild.setFailureImage(drawableLJ);
                circleDraweeView.setHierarchy(genericDraweeHierarchyBuild);
                circleDraweeView.setClipToOutline(true);
                circleDraweeView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.04HD
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(8.0f));
                    }
                });
            }
            C1373670lk2.LJ(item, 300, new ALambdaS554S0200000_29(filterContentAdapter, this, 97));
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(800L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setRepeatMode(1);
            this.g = rotateAnimation;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.a.get(i).LJ) {
            return 2;
        }
        return 1;
    }

    public FilterContentAdapter(Function1 contentClick) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(contentClick, "contentClick");
        this.a = arrayList;
        this.b = contentClick;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 693));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((InterfaceC1369470ldG) holder).g2(this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d20bc, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1369450ldE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d20ba, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new TemplateViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
