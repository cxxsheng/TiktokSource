package com.ss.android.ugc.aweme.sidebar.component.recentlyhistory;

import X.C0WY7;
import X.C0XF0;
import X.C1258404pP;
import X.C2227308hI;
import X.C831100WcD;
import X.C831110WcE;
import X.InterfaceC829820Wa9;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryNewStyleUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class RecentlyHistoryViewBinder extends C0XF0<C831100WcD, ViewHolder> {
    public final InterfaceC829820Wa9 b;
    public final Function1<C831100WcD, Unit> c;

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final DuxTextView b;
        public final DuxImageView c;
        public final DuxTagNew d;
        public final DuxImageView e;
        public C831100WcD f;

        public final String h2(long j) {
            if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return String.valueOf(j);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j / 10000);
            sb.append('.');
            sb.append((j / 1000) % 10);
            sb.append('w');
            return StringBuilderCache.release(sb);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RecentlyHistoryViewBinder recentlyHistoryViewBinder, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_cover);
            this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_card_title);
            this.c = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k0i);
            this.d = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_tag);
            C1258404pP.LIZJ(itemView, new ALambdaS243S0300000_20(itemView, this, recentlyHistoryViewBinder, 23));
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_shadow);
            this.e = duxImageView;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
        }
    }

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C831100WcD c831100WcD) {
        LJII((ViewHolder) viewHolder, c831100WcD);
    }

    public RecentlyHistoryViewBinder(InterfaceC829820Wa9 interfaceC829820Wa9, Function1 onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.b = interfaceC829820Wa9;
        this.c = onClick;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15b7, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.width = ((Number) HistoryNewStyleUtils.LIZ.getValue()).intValue();
        layoutParams.height = ((Number) HistoryNewStyleUtils.LIZIZ.getValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static void LJII(final ViewHolder holder, C831100WcD appBean) {
        String strH2;
        UrlModel cover;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(appBean, "appBean");
        holder.getClass();
        holder.f = appBean;
        Object objLIZ = appBean.LIZ();
        if (objLIZ instanceof Aweme) {
            holder.d.setText("视频");
            DuxTextView duxTextView = holder.b;
            Aweme aweme = (Aweme) objLIZ;
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics == null || (strH2 = holder.h2(statistics.getDiggCount())) == null) {
                strH2 = "";
            }
            duxTextView.setText(strH2);
            ViewExtKt.setMarginStart(duxTextView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DuxImageView historyIcon = holder.c;
            Intrinsics.checkNotNullExpressionValue(historyIcon, "historyIcon");
            ViewExtensionsKt.LJIIIIZZ(historyIcon);
            Video video = aweme.getVideo();
            if (video != null && (cover = video.getCover()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                C0WY7.LIZ(lightenImageRequestBuilderLoad, "RecentlyHistoryViewBinder", "watch_history");
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.intoImageView(holder.a);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0WcA
                    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                        DuxImageView duxImageView = holder.e;
                        if (duxImageView != null) {
                            duxImageView.setVisibility(8);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        DuxImageView duxImageView = holder.e;
                        if (duxImageView != null) {
                            duxImageView.setVisibility(8);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        DuxImageView duxImageView = holder.e;
                        if (duxImageView != null) {
                            duxImageView.setVisibility(0);
                        }
                    }
                });
                return;
            }
            ALog.e("RecentlyHistoryViewBinder", "no cover data");
            return;
        }
        if (!(objLIZ instanceof C831110WcE)) {
            return;
        }
        holder.d.setText("影视综");
        DuxTextView duxTextView2 = holder.b;
        C831110WcE c831110WcE = (C831110WcE) objLIZ;
        duxTextView2.setText(c831110WcE.LIZJ());
        ViewExtKt.setMarginStart(duxTextView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        DuxImageView historyIcon2 = holder.c;
        Intrinsics.checkNotNullExpressionValue(historyIcon2, "historyIcon");
        ViewExtensionsKt.makeGone(historyIcon2);
        String strLIZ = c831110WcE.LIZ();
        if (strLIZ != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strLIZ);
            lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.RGB_565);
            CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
            builderNewBuilder2.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            lightenImageRequestBuilderLoad2.circle(builderNewBuilder2.build());
            lightenImageRequestBuilderLoad2.intoImageView(holder.a);
            lightenImageRequestBuilderLoad2.display(new DummyImageDisplayListener() { // from class: X.0WcB
                @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                    DuxImageView duxImageView = holder.e;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(8);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    DuxImageView duxImageView = holder.e;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(8);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    DuxImageView duxImageView = holder.e;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(0);
                    }
                }
            });
            return;
        }
        ALog.e("RecentlyHistoryViewBinder", "no cover data");
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Boolean bool;
        String strLIZJ;
        ViewHolder holder = (ViewHolder) viewHolder;
        C831100WcD item = (C831100WcD) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            LJII(holder, item);
            return;
        }
        Object obj2 = payloads.get(0);
        if (!(obj2 instanceof Boolean) || (bool = (Boolean) obj2) == null || !bool.booleanValue()) {
            return;
        }
        holder.getClass();
        Object objLIZ = item.LIZ();
        if (objLIZ instanceof Aweme) {
            AwemeStatistics statistics = ((Aweme) objLIZ).getStatistics();
            if (statistics == null) {
                return;
            }
            holder.b.setText(holder.h2(statistics.getDiggCount()));
            return;
        }
        if (!(objLIZ instanceof C831110WcE) || (strLIZJ = ((C831110WcE) objLIZ).LIZJ()) == null) {
            return;
        }
        holder.b.setText(strLIZJ);
    }
}
