package com.example.ug.explore.api.widget.guide;

import X.AbstractC1116910f3u;
import X.C1116990f42;
import X.C1117040f47;
import X.C2226908hE;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class AppWidgetResourceManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List urlList, Function1 callback) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AppWidgetResourceManager$asyncDownloadBitmap$1(urlList, callback, null), 2, null);
    }

    public static void LIZIZ(String str, final Function2 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null && str.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.04Fa
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    callback.invoke(null, null);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    BitmapDrawable bitmapDrawable;
                    if (bitmap != null) {
                        bitmapDrawable = new BitmapDrawable(AppContextManager.INSTANCE.getApplicationContext().getResources(), bitmap);
                    } else {
                        bitmapDrawable = null;
                    }
                    callback.invoke(bitmap, bitmapDrawable);
                }
            });
            return;
        }
        callback.invoke(null, null);
    }

    public static void LIZJ(final ImageView imageView, final AbstractC1116910f3u resource, final C1117040f47 c1117040f47) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        String str = resource.LIZJ;
        if (str != null && str.length() != 0) {
            C1116990f42 c1116990f42 = C1116990f42.LJFF;
            if (!c1116990f42.LIZ(str)) {
                if (c1117040f47 != null) {
                    c1117040f47.LIZIZ("gecko_pic_not_exist");
                }
            } else {
                imageView.setImageBitmap(c1116990f42.LIZIZ(str));
                return;
            }
        }
        String str2 = resource.LIZLLL;
        if (str2 != null && str2.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(str2, CollectionsKt__CollectionsJVMKt.listOf(str2)));
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0f40
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    imageView.setImageBitmap(bitmap);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    C1117040f47 c1117040f472 = c1117040f47;
                    if (c1117040f472 != null) {
                        c1117040f472.LIZIZ("load_pic_from_url_failed");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("multi pic guide load url to bitmap failed, message: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    CrashlyticsWrapper.log(6, "AppWidgetResourceManager", StringBuilderCache.release(sb));
                    int i = resource.LIZ;
                    ImageView imageView2 = imageView;
                    C1117040f47 c1117040f473 = c1117040f47;
                    if (i <= 0) {
                        if (c1117040f473 != null) {
                            c1117040f473.LIZIZ("res_id_invalid");
                            return;
                        }
                        return;
                    }
                    imageView2.setImageResource(i);
                }
            });
            return;
        }
        Bitmap bitmap = resource.LIZIZ;
        if (bitmap == null) {
            int i = resource.LIZ;
            if (i <= 0) {
                if (c1117040f47 != null) {
                    c1117040f47.LIZIZ("res_id_invalid");
                    return;
                }
                return;
            }
            imageView.setImageResource(i);
            return;
        }
        imageView.setImageBitmap(bitmap);
    }
}
