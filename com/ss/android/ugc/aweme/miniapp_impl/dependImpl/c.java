package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes38.dex */
public final class c extends BaseBitmapDataSubscriber {
    public final /* synthetic */ BaseLibDependImpl LIZ;
    public final /* synthetic */ MpImageLoadCallback LIZIZ;

    public static final class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ MpImageLoadCallback a;

        public a(MpImageLoadCallback mpImageLoadCallback) {
            this.a = mpImageLoadCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onFail();
        }
    }

    public static final class b implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ MpImageLoadCallback a;

        public b(MpImageLoadCallback mpImageLoadCallback) {
            this.a = mpImageLoadCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onSuccess();
        }
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
        BaseLibDependImpl baseLibDependImpl = this.LIZ;
        a aVar = new a(this.LIZIZ);
        baseLibDependImpl.getClass();
        BaseLibDependImpl.LJIIIIZZ(aVar);
    }

    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
    public final void onNewResultImpl(Bitmap bitmap) {
        BaseLibDependImpl baseLibDependImpl = this.LIZ;
        b bVar = new b(this.LIZIZ);
        baseLibDependImpl.getClass();
        BaseLibDependImpl.LJIIIIZZ(bVar);
    }

    public c(BaseLibDependImpl baseLibDependImpl, BaseLibDependImpl.o oVar) {
        this.LIZ = baseLibDependImpl;
        this.LIZIZ = oVar;
    }
}
