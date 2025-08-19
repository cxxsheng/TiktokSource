package com.ss.android.ugc.aweme.sidebar.component.collect.model;

import X.C0WY7;
import X.C0XF0;
import X.C1258404pP;
import X.C2227308hI;
import X.C831060Wc9;
import X.C849860XFl;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class MyCollectViewBinder extends C0XF0<C831060Wc9, ViewHolder> {
    public final InterfaceC829820Wa9 b;
    public SideBarCollectViewModel c;
    public C849860XFl d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 751));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 750));

    public MyCollectViewBinder(InterfaceC829820Wa9 interfaceC829820Wa9) {
        this.b = interfaceC829820Wa9;
    }

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final DuxTextView b;
        public final DuxImageView c;
        public final DuxTagNew d;
        public final DuxImageView e;
        public Aweme f;
        public final /* synthetic */ MyCollectViewBinder g;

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
        public ViewHolder(MyCollectViewBinder myCollectViewBinder, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.g = myCollectViewBinder;
            this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ygg);
            this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.glx);
            this.c = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k0i);
            this.d = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkr);
            this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_u_res_0x7f0a2c7c);
            C1258404pP.LIZJ(itemView, new ALambdaS243S0300000_20(this, myCollectViewBinder, itemView, 20));
        }
    }

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C831060Wc9 c831060Wc9) {
        LJII((ViewHolder) viewHolder, c831060Wc9);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15ab, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.width = ((Number) this.e.getValue()).intValue();
        layoutParams.height = ((Number) this.f.getValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static void LJII(final ViewHolder holder, C831060Wc9 myCollectDataBean) {
        String aid;
        UrlModel cover;
        String str;
        String strH2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(myCollectDataBean, "myCollectDataBean");
        Aweme awemeLIZ = myCollectDataBean.LIZ();
        if (awemeLIZ != null) {
            holder.getClass();
            holder.f = awemeLIZ;
            if (awemeLIZ.isAwemeInSystemSeeLaterCollects()) {
                DuxTagNew duxTagNew = holder.d;
                if (duxTagNew != null) {
                    duxTagNew.setText("稍后再看");
                }
                DuxTagNew duxTagNew2 = holder.d;
                if (duxTagNew2 != null) {
                    duxTagNew2.setVisibility(0);
                }
            } else {
                DuxTagNew duxTagNew3 = holder.d;
                if (duxTagNew3 != null) {
                    duxTagNew3.setVisibility(8);
                }
            }
            DuxTextView duxTextView = holder.b;
            String str2 = "";
            if (duxTextView != null) {
                AwemeStatistics statistics = awemeLIZ.getStatistics();
                if (statistics == null || (strH2 = holder.h2(statistics.getDiggCount())) == null) {
                    strH2 = "";
                }
                duxTextView.setText(strH2);
                ViewExtKt.setMarginStart(duxTextView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxImageView duxImageView = holder.c;
            if (duxImageView != null) {
                ViewExtensionsKt.LJIIIIZZ(duxImageView);
            }
            Video video = awemeLIZ.getVideo();
            if (video != null && (cover = video.getCover()) != null) {
                MyCollectViewBinder myCollectViewBinder = holder.g;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                C849860XFl c849860XFl = myCollectViewBinder.d;
                if (c849860XFl != null && (str = c849860XFl.LIZJ) != null) {
                    str2 = str;
                }
                C0WY7.LIZ(lightenImageRequestBuilderLoad, "MyCollectViewBinder", str2);
                lightenImageRequestBuilderLoad.intoImageView(holder.a);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0Wc7
                    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        DuxImageView duxImageView2 = holder.e;
                        if (duxImageView2 != null) {
                            duxImageView2.setVisibility(8);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        DuxImageView duxImageView2 = holder.e;
                        if (duxImageView2 != null) {
                            duxImageView2.setVisibility(0);
                        }
                    }
                });
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("enter_from", "homepage_line");
            Aweme aweme = holder.f;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            pairArr[1] = TuplesKt.to("group_id", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_collection_card_item_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.sidebar.component.collect.model.MyCollectViewBinder", "com.ss.android.ugc.aweme.sidebar.component.collect.model.MyCollectViewBinder$ViewHolder", "mobShow", "()V", "0");
        }
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Boolean bool;
        AwemeStatistics statistics;
        ViewHolder holder = (ViewHolder) viewHolder;
        C831060Wc9 item = (C831060Wc9) obj;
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
        Aweme awemeLIZ = item.LIZ();
        if (awemeLIZ == null || (statistics = awemeLIZ.getStatistics()) == null) {
            return;
        }
        holder.b.setText(holder.h2(statistics.getDiggCount()));
    }
}
