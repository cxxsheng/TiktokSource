package com.ss.android.ugc.aweme.search.videonotes.customdatahandler;

import X.C10747042c;
import X.C812660VnZ;
import X.C812680Vnb;
import X.C812690Vnc;
import X.C850660XIn;
import android.content.Context;
import android.graphics.Rect;
import android.text.Spanned;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class HorizontalImagesWidget implements ICustomDataWidget {
    public final FrameLayout a;
    public final Lazy b;

    public static final class ImageListStruct implements Serializable {

        @SerializedName("images")
        public final List<ImageStruct> images;

        public final List<ImageStruct> getImages() {
            return this.images;
        }
    }

    public static final class ImageStruct implements Serializable {

        @SerializedName("height")
        public final Integer height;

        @SerializedName("url")
        public final String url;

        @SerializedName("width")
        public final Integer width;

        public final Integer getHeight() {
            return this.height;
        }

        public final String getUrl() {
            return this.url;
        }

        public final Integer getWidth() {
            return this.width;
        }
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final void onRecycle() {
        ICustomDataWidget.DefaultImpls.onRecycle(this);
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final View asView() {
        View view = (View) this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-view>(...)");
        return view;
    }

    public HorizontalImagesWidget(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 673));
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final Size onReuse(TextView textView, ICustomDataSpan iCustomDataSpan, Map<String, ? extends Object> map) {
        return ICustomDataWidget.DefaultImpls.onReuse(this, textView, iCustomDataSpan, map);
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final Size bindData(TextView textView, Spanned text, ICustomDataSpan span, int i, Map<String, ? extends Object> map) {
        List<ImageStruct> images;
        ImageOrientation imageOrientation;
        Pair pair;
        Integer width;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HorizontalImagesWidget bindData]: value:");
        sb.append(span.getDataValue());
        C10747042c.LIZ(StringBuilderCache.release(sb));
        SearchJson searchJson = SearchJson.LIZ;
        String dataValue = span.getDataValue();
        searchJson.getClass();
        ImageListStruct imageListStruct = (ImageListStruct) SearchJson.LIZJ(dataValue, ImageListStruct.class);
        if (imageListStruct != null) {
            images = imageListStruct.getImages();
        } else {
            images = null;
        }
        if (images != null) {
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) this.b.getValue(), R.id.woa);
            if (recyclerView == null) {
                return new Size(0, 0);
            }
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(C812660VnZ.LIZ(context));
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            this.a.setClipChildren(false);
            this.a.setClipToPadding(false);
            final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iRoundToInt) { // from class: X.05TQ
                public final int a;
                public final boolean b = false;

                {
                    this.a = iRoundToInt;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getAdapter() != null && parent.getChildAdapterPosition(view) != r0.getItemCount() - 1) {
                        if (this.b) {
                            outRect.bottom = this.a;
                        } else {
                            outRect.right = this.a;
                        }
                    }
                }
            });
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            FragmentActivity fragmentActivityLIZ = C812660VnZ.LIZ(context2);
            if (fragmentActivityLIZ != null) {
                C812690Vnc c812690Vnc = new C812690Vnc(fragmentActivityLIZ);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = images.iterator();
                while (it.hasNext()) {
                    String url = ((ImageStruct) it.next()).getUrl();
                    if (url != null) {
                        arrayList.add(url);
                    }
                }
                c812690Vnc.b = arrayList;
                ImageStruct imageStruct = (ImageStruct) CollectionsKt___CollectionsKt.firstOrNull((List) images);
                if (imageStruct != null && (width = imageStruct.getWidth()) != null && C812680Vnb.LIZ(width, imageStruct.getHeight())) {
                    imageOrientation = ImageOrientation.HORIZONTAL;
                } else {
                    imageOrientation = ImageOrientation.VERTICAL;
                }
                Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
                int i2 = C850660XIn.LIZ[imageOrientation.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        pair = TuplesKt.to(Integer.valueOf((ScreenUtils.getScreenWidth(c812690Vnc.a) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 225, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    pair = TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 220, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 125, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[setImageOrientation] width: ");
                sb2.append(((Number) pair.getFirst()).intValue());
                sb2.append(" height: ");
                sb2.append(((Number) pair.getSecond()).intValue());
                C10747042c.LIZ(StringBuilderCache.release(sb2));
                c812690Vnc.c = ((Number) pair.getFirst()).intValue();
                c812690Vnc.d = ((Number) pair.getSecond()).intValue();
                c812690Vnc.notifyDataSetChanged();
                recyclerView.setAdapter(c812690Vnc);
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                Context context3 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                return new Size(ScreenUtils.getScreenWidth(C812660VnZ.LIZ(context3)), c812690Vnc.d + iRoundToInt2);
            }
            return new Size(0, 0);
        }
        return new Size(0, 0);
    }
}
