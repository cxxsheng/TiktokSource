package com.tt.miniapp.video.plugin.feature.darkwatermark;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class DarkWaterMarkLayout implements Handler.Callback {
    public static final Companion Companion = new Companion();
    public final Lazy handler$delegate;
    public List<String> imageUrlList;
    public ImageView imageView;
    public boolean playState;
    public int showingImageIndex;

    public static final class Companion {
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_tt_miniapp_video_plugin_feature_darkwatermark_DarkWaterMarkLayout_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final BdpHandler getHandler() {
        return (BdpHandler) this.handler$delegate.getValue();
    }

    public final boolean multiImage() {
        List<String> list = this.imageUrlList;
        if (list != null && list.size() > 1) {
            return true;
        }
        return false;
    }

    public final void pause() {
        this.playState = false;
        QmiHandler.removeMessages2(getHandler(), 1001);
    }

    public final String getNextUrl() {
        List<String> list = this.imageUrlList;
        if (list != null && !list.isEmpty()) {
            int i = this.showingImageIndex + 1;
            if (i >= list.size()) {
                i = 0;
            }
            this.showingImageIndex = i;
            return list.get(i);
        }
        return null;
    }

    public final void play() {
        this.playState = true;
        if (multiImage()) {
            QmiHandler.removeMessages2(getHandler(), 1001);
            getHandler().sendEmptyMessageDelayed(1001, 5000L);
        }
    }

    public final void removeImage() {
        ImageView imageView = this.imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            imageView = null;
        }
        UIUtils.setViewVisibility(imageView, 8);
        QmiHandler.removeMessages2(getHandler(), 1001);
    }

    public final void loadImage(List<String> imageUrlList) {
        Intrinsics.checkNotNullParameter(imageUrlList, "imageUrlList");
        BdpPool.runOnMain(new ALambdaS560S0200000_35(this, (DarkWaterMarkLayout) imageUrlList, (List<String>) 86));
    }

    public boolean com_tt_miniapp_video_plugin_feature_darkwatermark_DarkWaterMarkLayout_fork_by_async_handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1001) {
            BdpPool.runOnMain(new ALambdaS866S0100000_35(this, 434));
            return true;
        }
        return false;
    }

    public final void performLoadImage(String str) {
        int iIndexOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performLoadImage: ");
        sb.append(str);
        BdpLogger.i("DarkWaterMarkLayout", StringBuilderCache.release(sb));
        List<String> list = this.imageUrlList;
        if (list != null) {
            iIndexOf = list.indexOf(str);
        } else {
            iIndexOf = -1;
        }
        this.showingImageIndex = iIndexOf;
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(str));
        ImageView imageView = this.imageView;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            imageView = null;
        }
        bdpLoadImageOptions.into(imageView);
        bdpLoadImageOptions.centerCrop();
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkLayout$performLoadImage$options$1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onSuccess() {
                ImageView imageView3 = this.this$0.imageView;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageView");
                    imageView3 = null;
                }
                final DarkWaterMarkLayout darkWaterMarkLayout = this.this$0;
                TimonTransmit.android_view_View_postDelayed(imageView3, new Runnable() { // from class: com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkLayout$performLoadImage$options$1$onSuccess$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView4 = darkWaterMarkLayout.imageView;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageView");
                            imageView4 = null;
                        }
                        imageView4.setBackground(null);
                        ImageView imageView5 = darkWaterMarkLayout.imageView;
                        if (imageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageView");
                            imageView5 = null;
                        }
                        Drawable drawable = imageView5.getDrawable();
                        if (drawable != null) {
                            darkWaterMarkLayout.repeatImage(drawable);
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                        BdpLogger.e("DarkWaterMarkLayout", "performLoadImage: repeat fail");
                    }
                }, 1000L);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onFail(Exception exc) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("performLoadImage: onFail ");
                sb2.append(exc);
                BdpLogger.e("DarkWaterMarkLayout", StringBuilderCache.release(sb2));
            }
        });
        bdpLoadImageOptions.clearTag = true;
        BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        ImageView imageView3 = this.imageView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
        } else {
            imageView2 = imageView3;
        }
        bdpImageService.loadImage(imageView2.getContext(), bdpLoadImageOptions);
    }

    public final void repeatImage(Drawable drawable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repeatImage, ");
        sb.append(drawable.getIntrinsicWidth());
        sb.append(", ");
        sb.append(drawable.getIntrinsicHeight());
        BdpLogger.i("DarkWaterMarkLayout", StringBuilderCache.release(sb));
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(\n          …g.ARGB_8888\n            )");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            ImageView imageView = this.imageView;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                imageView = null;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(imageView.getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            ImageView imageView3 = this.imageView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                imageView3 = null;
            }
            imageView3.setImageDrawable(null);
            ImageView imageView4 = this.imageView;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
            } else {
                imageView2 = imageView4;
            }
            imageView2.setBackground(bitmapDrawable);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.vi.plu.fea.dar1.dar2", "rep7im", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("DarkWaterMarkLayout", "repeatImage error", Log.getStackTraceString(th));
        }
    }

    public DarkWaterMarkLayout(Context context, VideoGestureSupportViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 435));
        this.showingImageIndex = -1;
        initView(context, parent);
    }

    private final void initView(Context context, ViewGroup viewGroup) {
        this.imageView = new ImageView(context);
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        ImageView imageView = this.imageView;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            imageView = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.setMargins(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
        ImageView imageView3 = this.imageView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            imageView3 = null;
        }
        viewGroup.addView(imageView3);
        ImageView imageView4 = this.imageView;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
        } else {
            imageView2 = imageView4;
        }
        UIUtils.setViewVisibility(imageView2, 8);
    }
}
