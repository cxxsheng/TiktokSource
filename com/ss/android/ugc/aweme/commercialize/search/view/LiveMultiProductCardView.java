package com.ss.android.ugc.aweme.commercialize.search.view;

import X.C0XNL;
import X.C1357605Cx;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.LiveProductCard;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveMultiProductCardView extends FrameLayout {
    public RecyclerView a;
    public Function2<? super LiveProductCard, ? super Integer, Unit> b;
    public final C1357605Cx c;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wl5);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.LiveMultiProductCardView", "com_ss_android_ugc_aweme_commercialize_search_view_LiveMultiProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.05Cx] */
    public LiveMultiProductCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = AFLambdaS415S0000000_2.get$arr$(19);
        this.c = new BaseAdapter<LiveProductCard>() { // from class: X.05Cx
            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C058L.f;
                return C058M.LIZ(parent, this.x.b);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                final C058L c058l;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if ((viewHolder instanceof C058L) && (c058l = (C058L) viewHolder) != null) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    LiveProductCard liveProductCard = (LiveProductCard) obj;
                    Intrinsics.checkNotNullParameter(liveProductCard, "liveProductCard");
                    c058l.d = liveProductCard;
                    c058l.e = i;
                    if (StringUtilsKt.isNonNullOrEmpty(liveProductCard.getImageDesc())) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c058l.itemView, R.id.w_5_res_0x7f0a9872);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c058l.itemView, R.id.w_5_res_0x7f0a9872);
                        if (textView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("· ");
                            sb.append(liveProductCard.getImageDesc());
                            textView.setText(StringBuilderCache.release(sb));
                        }
                    } else {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c058l.itemView, R.id.w_5_res_0x7f0a9872);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        }
                    }
                    if (liveProductCard.getImageUrlList() != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(liveProductCard.getImageUrlList()));
                        lightenImageRequestBuilderLoad.callerId("SearchAdCommodityBrandGoodItemViewHolder");
                        lightenImageRequestBuilderLoad.into(c058l.b);
                        lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.05Cy
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onRelease(Uri uri) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onStart(Uri uri, View view) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                                C058L c058l2 = c058l;
                                c058l2.a.invoke(Integer.valueOf(c058l2.e));
                            }
                        });
                    }
                    if (liveProductCard.getPriceDesc() != null) {
                        c058l.c.setVisibility(0);
                        DmtTextView dmtTextView = c058l.c;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((char) 165);
                        sb2.append(liveProductCard.getPriceDesc());
                        dmtTextView.setText(StringBuilderCache.release(sb2));
                        return;
                    }
                    c058l.c.setVisibility(8);
                }
            }
        };
    }
}
