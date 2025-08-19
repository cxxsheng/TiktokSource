package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C292380BRh;
import X.C292400BRj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.widget.ImageListView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ImageListView extends RecyclerView {
    public List<? extends UrlModel> a;
    public int b;
    public final C292400BRj c;
    public final C292380BRh d;

    public final List<UrlModel> getData() {
        return this.a;
    }

    public final int getGap() {
        return this.b;
    }

    public final void setData(List<? extends UrlModel> list) {
        this.a = list;
        notifyDataSetChanged();
    }

    public final void setGap(int i) {
        this.b = i;
        this.d.a = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.ImageListView", "com_ss_android_ugc_aweme_widget_ImageListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0BRj, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public ImageListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C292380BRh c292380BRh = new C292380BRh();
        this.d = c292380BRh;
        final RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, 0, 0);
        ?? r2 = new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.0BRj
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                List<UrlModel> data = this.getData();
                if (data != null) {
                    return data.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) {
                int i3;
                Intrinsics.checkNotNullParameter(parent, "parent");
                C292390BRi c292390BRi = new C292390BRi(parent);
                RecyclerView.LayoutManager.Properties properties2 = properties;
                View view = c292390BRi.itemView;
                int i4 = -2;
                if (properties2.orientation == 0) {
                    i3 = -2;
                    i4 = -1;
                } else {
                    i3 = -1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(i3, i4));
                return c292390BRi;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i2) {
                C292390BRi c292390BRi;
                UrlModel urlModel;
                ConstraintLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(holder, "holder");
                ViewGroup.LayoutParams layoutParams2 = null;
                if ((holder instanceof C292390BRi) && (c292390BRi = (C292390BRi) holder) != null) {
                    List<UrlModel> data = this.getData();
                    if (data != null && (urlModel = data.get(i2)) != null) {
                        c292390BRi.a.setVisibility(0);
                        SmartImageView smartImageView = c292390BRi.a;
                        ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                        if (layoutParams3 != null) {
                            if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                                float fIntValue = urlModel.getWidth().intValue();
                                Integer height = urlModel.getHeight();
                                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                                layoutParams.dimensionRatio = String.valueOf(fIntValue / height.floatValue());
                            }
                            layoutParams2 = layoutParams3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.callerId(ImageListView.class.getName());
                        lightenImageRequestBuilderLoad.into(c292390BRi.a);
                        lightenImageRequestBuilderLoad.display();
                        return;
                    }
                    c292390BRi.a.setVisibility(8);
                }
            }
        };
        this.c = r2;
        setLayoutManager(new LinearLayoutManager(context, properties.orientation, false));
        setAdapter(r2);
        addItemDecoration(c292380BRh);
    }
}
