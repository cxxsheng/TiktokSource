package com.ss.android.ugc.aweme.shortvideo.adapter;

import X.AbstractC721320SBb;
import X.C02XT;
import Y.AConsumerS104S0100000_17;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoCoverAdapter extends AbstractC721320SBb {
    public final int b;
    public final int c;
    public final VideoCoverDataSource d;
    public final Disposable e;
    public final Pair<Integer, Bitmap>[] f;
    public boolean g;
    public int h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.LIZLLL;
    }

    @Override // X.AbstractC721320SBb
    public final void release() {
        this.e.dispose();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36ff, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.ImageView");
        final ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = this.c;
        layoutParams.width = this.b;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        return new RecyclerView.ViewHolder(imageView) { // from class: X.0SZi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(imageView);
                Intrinsics.checkNotNullParameter(imageView, "itemView");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a8  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.view.View r6 = r10.itemView
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.ImageView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            kotlin.Pair<java.lang.Integer, android.graphics.Bitmap>[] r2 = r9.f
            int r1 = r2.length
            r0 = 0
            if (r11 <= r1) goto L18
            r6.setImageBitmap(r0)
            return
        L18:
            r1 = r2[r11]
            r8 = 0
            if (r1 != 0) goto Lab
            r1 = r2[r8]
            if (r1 == 0) goto L27
            java.lang.Object r0 = r1.getSecond()
        L25:
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
        L27:
            r6.setImageBitmap(r0)
            r7 = 1
            r6.setFocusable(r7)
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            android.content.Context r2 = r6.getContext()
            java.lang.Object[] r1 = new java.lang.Object[r7]
            int r0 = r11 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r8] = r0
            r0 = 2131856460(0x7f118c4c, float:1.9346652E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r5.append(r0)
            android.content.Context r2 = r6.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r3 = r10.getAdapterPosition()
            int r4 = r9.h
            if (r4 == 0) goto La8
            com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource r0 = r9.d
            int r1 = r0.LIZLLL
            if (r1 == 0) goto La8
            float r3 = (float) r3
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 * r0
            float r0 = (float) r1
            float r3 = r3 / r0
            float r0 = (float) r4
            float r3 = r3 * r0
            r0 = 1000(0x3e8, float:1.401E-42)
            float r0 = (float) r0
            float r3 = r3 / r0
            r0 = 60
            float r1 = (float) r0
            float r0 = r3 / r1
            int r4 = (int) r0
            float r3 = r3 % r1
            int r3 = (int) r3
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r8] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1[r7] = r0
            r0 = 2131856461(0x7f118c4d, float:1.9346654E38)
            java.lang.String r0 = r2.getString(r0, r1)
        L8f:
            r5.append(r0)
            android.content.Context r1 = r6.getContext()
            r0 = 2131856459(0x7f118c4b, float:1.934665E38)
            java.lang.String r0 = r1.getString(r0)
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r6.setContentDescription(r0)
            return
        La8:
            java.lang.String r0 = ""
            goto L8f
        Lab:
            java.lang.Object r0 = r1.getSecond()
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.adapter.VideoCoverAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public VideoCoverAdapter(C02XT videoCoverGenerator, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoCoverGenerator, "videoCoverGenerator");
        this.b = i;
        this.c = i2;
        VideoCoverDataSource videoCoverDataSource = new VideoCoverDataSource(videoCoverGenerator, i, i2, videoCoverGenerator.LIZIZ());
        this.d = videoCoverDataSource;
        this.g = true;
        this.f = new Pair[videoCoverDataSource.LIZLLL];
        Disposable disposableSubscribe = videoCoverDataSource.LIZ().subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 114), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.e = disposableSubscribe;
    }
}
