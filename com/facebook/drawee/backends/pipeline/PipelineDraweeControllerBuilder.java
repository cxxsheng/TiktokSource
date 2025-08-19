package com.facebook.drawee.backends.pipeline;

import X.C1884760z2N;
import X.C1884870z2Y;
import X.C1884880z2Z;
import X.C2399681Iq3;
import X.InterfaceC1884980z2j;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableList;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.image.experiment.ABIgnoreCacheOnlyFirst;
import com.ss.android.ugc.aweme.lancet.image.IgnoreCacheOnlyFirstLancet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes32.dex */
public class PipelineDraweeControllerBuilder extends AbstractDraweeControllerBuilder<PipelineDraweeControllerBuilder, ImageRequest, CloseableReference<CloseableImage>, ImageInfo> {
    public ImmutableList<DrawableFactory> mCustomDrawableFactories;
    public ImageOriginListener mImageOriginListener;
    public InterfaceC1884980z2j mImagePerfDataListener;
    public final ImagePipeline mImagePipeline;
    public final PipelineDraweeControllerFactory mPipelineDraweeControllerFactory;

    @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder
    public PipelineDraweeController obtainController() {
        return com_facebook_drawee_backends_pipeline_PipelineDraweeControllerBuilder_com_ss_android_ugc_aweme_lancet_image_IgnoreCacheOnlyFirstLancet_obtainController(this);
    }

    private CacheKey getCacheKey() {
        ImageRequest imageRequest = getImageRequest();
        CacheKeyFactory cacheKeyFactory = this.mImagePipeline.getCacheKeyFactory();
        if (cacheKeyFactory != null && imageRequest != null) {
            if (imageRequest.getPostprocessor() != null) {
                return cacheKeyFactory.getPostprocessedBitmapCacheKey(imageRequest, getCallerContext());
            }
            return cacheKeyFactory.getBitmapCacheKey(imageRequest, getCallerContext());
        }
        return null;
    }

    public PipelineDraweeController com_facebook_drawee_backends_pipeline_PipelineDraweeControllerBuilder__obtainController$___twin___() {
        PipelineDraweeController pipelineDraweeControllerNewController;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            DraweeController oldController = getOldController();
            String strGenerateUniqueControllerId = AbstractDraweeControllerBuilder.generateUniqueControllerId();
            if (oldController instanceof PipelineDraweeController) {
                pipelineDraweeControllerNewController = (PipelineDraweeController) oldController;
            } else {
                pipelineDraweeControllerNewController = this.mPipelineDraweeControllerFactory.newController();
            }
            pipelineDraweeControllerNewController.setRetainPreviousImageOnFailure(getRetainPreviousImageOnFailure());
            pipelineDraweeControllerNewController.LIZLLL(obtainDataSourceSupplier(pipelineDraweeControllerNewController, strGenerateUniqueControllerId), strGenerateUniqueControllerId, getCacheKey(), getCallerContext(), this.mCustomDrawableFactories, this.mImageOriginListener, (ImageRequest) getImageRequest());
            pipelineDraweeControllerNewController.LJ(this.mImagePerfDataListener);
            return pipelineDraweeControllerNewController;
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public /* bridge */ /* synthetic */ SimpleDraweeControllerBuilder setUri(String str) {
        setUri(str);
        return this;
    }

    public RequestListener getRequestListener(DraweeController draweeController) {
        if (draweeController instanceof PipelineDraweeController) {
            return ((PipelineDraweeController) draweeController).LIZJ();
        }
        return null;
    }

    public PipelineDraweeControllerBuilder setCustomDrawableFactories(ImmutableList<DrawableFactory> immutableList) {
        this.mCustomDrawableFactories = immutableList;
        getThis();
        return this;
    }

    public PipelineDraweeControllerBuilder setImageOriginListener(ImageOriginListener imageOriginListener) {
        this.mImageOriginListener = imageOriginListener;
        getThis();
        return this;
    }

    public PipelineDraweeControllerBuilder setPerfDataListener(InterfaceC1884980z2j interfaceC1884980z2j) {
        this.mImagePerfDataListener = interfaceC1884980z2j;
        getThis();
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public /* bridge */ /* synthetic */ SimpleDraweeControllerBuilder setUri(Uri uri) {
        setUri(uri);
        return this;
    }

    public static PipelineDraweeController com_facebook_drawee_backends_pipeline_PipelineDraweeControllerBuilder_com_ss_android_ugc_aweme_lancet_image_IgnoreCacheOnlyFirstLancet_obtainController(PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder) {
        if (ABIgnoreCacheOnlyFirst.LIZ().LIZ() == 2) {
            try {
                IgnoreCacheOnlyFirstLancet.mTryCacheOnlyFirst.setBoolean(pipelineDraweeControllerBuilder, false);
            } catch (Throwable th) {
                ALog.e("IgnoreCacheOnlyFirstLancet", "obtainController error", th);
            }
        }
        return pipelineDraweeControllerBuilder.com_facebook_drawee_backends_pipeline_PipelineDraweeControllerBuilder__obtainController$___twin___();
    }

    public PipelineDraweeControllerBuilder setCustomDrawableFactories(DrawableFactory... drawableFactoryArr) {
        Preconditions.checkNotNull(drawableFactoryArr);
        setCustomDrawableFactories(ImmutableList.of((Object[]) drawableFactoryArr));
        return this;
    }

    public PipelineDraweeControllerBuilder setCustomDrawableFactory(DrawableFactory drawableFactory) {
        Preconditions.checkNotNull(drawableFactory);
        setCustomDrawableFactories(ImmutableList.of((Object[]) new DrawableFactory[]{drawableFactory}));
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public PipelineDraweeControllerBuilder setUri(String str) {
        if (str != null && !str.isEmpty()) {
            setUri(Uri.parse(str));
            return this;
        }
        super.setImageRequest(ImageRequest.fromUri(str));
        return this;
    }

    public static ImageRequest.RequestLevel convertCacheLevelToRequestLevel(AbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        int i = C1884760z2N.LIZ[cacheLevel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cache level");
                sb.append(cacheLevel);
                sb.append("is not supported. ");
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
            return ImageRequest.RequestLevel.DISK_CACHE;
        }
        return ImageRequest.RequestLevel.FULL_FETCH;
    }

    private boolean isXmlFormat(int i) throws Resources.NotFoundException {
        String string;
        TypedValue typedValue = new TypedValue();
        this.mContext.getResources().getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && (string = charSequence.toString()) != null) {
            return string.endsWith(".xml");
        }
        return false;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public PipelineDraweeControllerBuilder setUri(Uri uri) {
        if (uri == null) {
            super.setImageRequest(null);
            return this;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
        super.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public SimpleDraweeControllerBuilder setUris(List<Uri> list) {
        if (list != null && !list.isEmpty()) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(list.get(0));
            int size = list.size();
            if (size > 1) {
                imageRequestBuilderNewBuilderWithSource.setBackup(list.subList(1, size));
            }
            imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
            super.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            return this;
        }
        super.setImageRequest(null);
        return this;
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder
    public /* bridge */ /* synthetic */ AbstractDraweeControllerBuilder transMultiImageRequestsToImageRequest(ImageRequest[] imageRequestArr, boolean z) {
        transMultiImageRequestsToImageRequest2(imageRequestArr, z);
        return this;
    }

    /* renamed from: transMultiImageRequestsToImageRequest, reason: avoid collision after fix types in other method */
    public PipelineDraweeControllerBuilder transMultiImageRequestsToImageRequest2(ImageRequest[] imageRequestArr, boolean z) {
        ImageRequest imageRequestBuild = imageRequestArr[0];
        if (UriUtil.isNetworkUri(imageRequestBuild.getSourceUri())) {
            if (imageRequestArr.length > 1) {
                ImageRequestBuilder imageRequestBuilderFromRequest = ImageRequestBuilder.fromRequest(imageRequestBuild);
                ArrayList arrayList = new ArrayList();
                for (int i = 1; i < imageRequestArr.length; i++) {
                    arrayList.add(imageRequestArr[i].getSourceUri());
                }
                imageRequestBuilderFromRequest.setBackup(arrayList);
                imageRequestBuild = imageRequestBuilderFromRequest.build();
            }
            setImageRequest(imageRequestBuild);
            return this;
        }
        setImageRequests(imageRequestArr, z);
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public SimpleDraweeControllerBuilder setUri(Uri uri, String str, String str2) {
        if (uri == null) {
            super.setImageRequest(null);
            return this;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        imageRequestBuilderNewBuilderWithSource.setPublicKey(str);
        imageRequestBuilderNewBuilderWithSource.setUrlKey(str2);
        imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
        super.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        return this;
    }

    public PipelineDraweeControllerBuilder(Context context, PipelineDraweeControllerFactory pipelineDraweeControllerFactory, ImagePipeline imagePipeline, Set<ControllerListener> set) {
        super(context, set);
        this.mImagePipeline = imagePipeline;
        this.mPipelineDraweeControllerFactory = pipelineDraweeControllerFactory;
        setGlobalControllerListeners(pipelineDraweeControllerFactory.getGlobalControllerListeners());
    }

    @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder
    public DataSource<CloseableReference<CloseableImage>> getDataSourceForRequest(DraweeController draweeController, String str, ImageRequest imageRequest, Object obj, AbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        Uri sourceUri = imageRequest.getSourceUri();
        if (UriUtil.isLocalResourceUri(sourceUri) || UriUtil.isQualifiedResourceUri(sourceUri)) {
            try {
                int resourceIdFromUri = UriUtil.getResourceIdFromUri(this.mContext, sourceUri);
                if (isXmlFormat(resourceIdFromUri)) {
                    CloseableReference closeableReferenceOf = CloseableReference.of(new C1884870z2Y(AppCompatResources.getDrawable(this.mContext, resourceIdFromUri)));
                    C1884880z2Z c1884880z2Z = new C1884880z2Z();
                    Preconditions.checkNotNull(closeableReferenceOf);
                    c1884880z2Z.LIZLLL(closeableReferenceOf, true);
                    return c1884880z2Z;
                }
            } catch (Exception unused) {
            }
        }
        return this.mImagePipeline.fetchDecodedImage(imageRequest, obj, convertCacheLevelToRequestLevel(cacheLevel), getRequestListener(draweeController), Priority.getHigherPriority(Priority.HIGH, imageRequest.getPriority()));
    }
}
