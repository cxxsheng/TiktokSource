package com.ss.android.ugc.aweme.feed.ui.colouring;

import X.C2226908hE;
import android.graphics.Bitmap;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public final class BitmapFetcher {
    public static final FetchColorApi LIZ = (FetchColorApi) RetrofitUtils.createSsRetrofit("https://p3-dy-d.byteimg.com/", null, null).create(FetchColorApi.class);

    public interface FetchColorApi {
        @GET
        Call<BitmapColoring> fetchColor(@Url String str);
    }

    public static C2226908hE LIZ(UrlModel urlModel) {
        if (urlModel == null) {
            return new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
        }
        return new C2226908hE(urlModel.getUri(), urlModel.getUrlList());
    }

    public static void LIZIZ(Object obj, final Function1 function1) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(obj);
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.callerId("VideoColouring");
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.LJJ = true;
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08ZV
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    function1.invoke(bitmap);
                }
            }
        });
    }
}
