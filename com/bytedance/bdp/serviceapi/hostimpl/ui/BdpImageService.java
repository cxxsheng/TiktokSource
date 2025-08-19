package com.bytedance.bdp.serviceapi.hostimpl.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public interface BdpImageService extends IBdpService {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* renamed from: com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static void getBitmapImpl(String str, GetBitmapListener getBitmapListener) {
            BdpImageService.Companion.getBitmapImpl(str, getBitmapListener);
        }
    }

    public interface FetchImageCallback {
        void onFail(String str);

        void onSuccess(File file);
    }

    public interface GetBitmapListener {
        void consume(String str, Bitmap bitmap);
    }

    /* loaded from: classes4.dex */
    public interface OnLongClickListener {
        void onLongClick(Activity activity, ImageView imageView, File file, String str, int i);
    }

    void getBitmap(String str, GetBitmapListener getBitmapListener);

    void loadImage(Context context, BdpLoadImageOptions bdpLoadImageOptions);

    void prefetchImage(Context context, BdpLoadImageOptions bdpLoadImageOptions);

    void preload(Context context);

    boolean startImagePreviewActivity(Activity activity, String str, List<Pair<String, BdpNetHeaders>> list, int i, OnLongClickListener onLongClickListener);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @JvmStatic
        public final void getBitmapImpl(String imgUrl, GetBitmapListener listener) {
            Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
            try {
                try {
                    byte[] image = ImageUtil.readImage(imgUrl);
                    if (image != null && image.length > 0) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(image, 0, image.length);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.ui.bdp112", "gbitimp", "java/lang/Exception", ProfileManager.VERSION);
                }
            } finally {
                listener.consume(imgUrl, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
            }
        }
    }
}
