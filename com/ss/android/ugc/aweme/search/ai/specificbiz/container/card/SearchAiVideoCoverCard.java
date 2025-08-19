package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.C10838045p;
import X.C1203410hJQ;
import X.C1206180hNt;
import X.C2227308hI;
import X.C942103fU;
import Y.ACListenerS27S0300000_26;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.ai.basecore.utils.AiImageHelper;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchAiVideoCoverCard extends AbstractCachalotCard<C1203410hJQ> {
    public final View e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        View rootView = this.e;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        return rootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiVideoCoverCard(CachalotContext cachalotContext) {
        super(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.e = LayoutInflater.from(getContext().LIZJ).inflate(R.layout.__res_0x7f0d2f20, (ViewGroup) null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 837));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 836));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        UrlModel urlModel;
        SizeF sizeF;
        int i;
        final C1203410hJQ c1203410hJQ = (C1203410hJQ) obj;
        if (c1203410hJQ != null && (urlModel = c1203410hJQ.b) != null) {
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.abe);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.abf);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), new ViewGroup.LayoutParams(-1, -2));
            ViewExtensionsKt.LJIIIIZZ(getView());
            if (smartImageView != null) {
                Integer width = urlModel.getWidth();
                Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                int iLIZ = DuxUnitExtensionKt.LIZ(width);
                Integer height = urlModel.getHeight();
                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                Size size = new Size(iLIZ, DuxUnitExtensionKt.LIZ(height));
                int width2 = size.getWidth();
                int height2 = size.getHeight();
                boolean z = C942103fU.LIZ;
                if (z) {
                    if (width2 > height2) {
                        sizeF = new SizeF(128.0f, 96.0f);
                    } else if (width2 < height2) {
                        sizeF = new SizeF(96.0f, 128.0f);
                    } else {
                        sizeF = new SizeF(96.0f, 96.0f);
                    }
                } else if (width2 > height2) {
                    sizeF = new SizeF(160.0f, 120.0f);
                } else if (width2 < height2) {
                    sizeF = new SizeF(120.0f, 160.0f);
                } else {
                    sizeF = new SizeF(120.0f, 120.0f);
                }
                Size size2 = new Size(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, sizeF.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, sizeF.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.width = size2.getWidth();
                        layoutParams2.height = size2.getHeight();
                        if (z) {
                            i = 8388611;
                        } else {
                            i = 8388613;
                        }
                        layoutParams2.gravity = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    }
                }
                C1206180hNt c1206180hNtLIZIZ = AiImageHelper.LIZIZ(new SizeF(size.getWidth(), size.getHeight()), sizeF, ScaleType.CENTER_CROP);
                if (c1206180hNtLIZIZ != null && (smartImageView.getLayoutParams() instanceof ViewGroup.LayoutParams)) {
                    ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = c1206180hNtLIZIZ.LIZIZ.getWidth();
                        layoutParams3.height = c1206180hNtLIZIZ.LIZIZ.getHeight();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                ScaleType scaleType = ScaleType.FIT_CENTER;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.callerId("SearchAiQueryCard");
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                Drawable drawable = (Drawable) this.f.getValue();
                ScaleType scaleType2 = ScaleType.CENTER_INSIDE;
                lightenImageRequestBuilderLoad.LJIIZILJ = drawable;
                lightenImageRequestBuilderLoad.LJIJ = scaleType2;
                lightenImageRequestBuilderLoad.LJIJJ = (Drawable) this.g.getValue();
                lightenImageRequestBuilderLoad.LJIJJLI = scaleType2;
                lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0hNj
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, null);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Integer numValueOf;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("image load success, origin: ");
                        if (imageInfo != null) {
                            numValueOf = Integer.valueOf(imageInfo.LIZJ);
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        StringBuilderCache.release(sb);
                        SmartImageView smartImageView2 = smartImageView;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS27S0300000_26(smartImageView2, this, c1203410hJQ, 14));
                    }
                });
            }
        }
    }
}
