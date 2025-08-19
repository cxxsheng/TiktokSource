package com.ss.android.ugc.aweme.commerce.sdk.aiassistant;

import X.C1019010cW0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideFragment$initLogo$2", f = "ShoppingAIGuideFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class ShoppingAIGuideFragment$initLogo$2 extends SuspendLambda implements Function2<C1019010cW0, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ShoppingAIGuideFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingAIGuideFragment$initLogo$2(ShoppingAIGuideFragment shoppingAIGuideFragment, Continuation<? super ShoppingAIGuideFragment$initLogo$2> continuation) {
        super(2, continuation);
        this.this$0 = shoppingAIGuideFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShoppingAIGuideFragment$initLogo$2 shoppingAIGuideFragment$initLogo$2 = new ShoppingAIGuideFragment$initLogo$2(this.this$0, continuation);
        shoppingAIGuideFragment$initLogo$2.L$0 = obj;
        return shoppingAIGuideFragment$initLogo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1019010cW0 c1019010cW0, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1019010cW0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String iconImage;
        String packageName;
        String strRelease;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1019010cW0 c1019010cW0 = (C1019010cW0) this.L$0;
            String str = null;
            if (c1019010cW0 == null || (iconImage = c1019010cW0.LIZ) == null) {
                ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams = this.this$0.k;
                if (eCShoppingGuideFragmentParams != null) {
                    iconImage = eCShoppingGuideFragmentParams.getIconImage();
                } else {
                    iconImage = null;
                }
            }
            ECSmartImageView eCSmartImageView = this.this$0.u;
            if (iconImage != null && eCSmartImageView != null) {
                eCSmartImageView.setAdjustMode(33);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(iconImage)));
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.into(eCSmartImageView);
                lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0cVx
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        ECSmartImageView eCSmartImageView2;
                        if ((view instanceof ECSmartImageView) && (eCSmartImageView2 = (ECSmartImageView) view) != null && imageInfo != null) {
                            eCSmartImageView2.setImageInfo(imageInfo);
                            eCSmartImageView2.requestLayout();
                        }
                    }
                });
            }
            if (c1019010cW0 == null || (strRelease = c1019010cW0.LIZIZ) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("res://");
                Context context = this.this$0.getContext();
                if (context != null) {
                    packageName = context.getPackageName();
                } else {
                    packageName = null;
                }
                sb.append(packageName);
                sb.append('/');
                sb.append(R.drawable.__res_0x7f0811fe);
                strRelease = StringBuilderCache.release(sb);
            }
            ECSmartImageView eCSmartImageView2 = this.this$0.B;
            if (eCSmartImageView2 != null) {
                eCSmartImageView2.setAdjustMode(33);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(strRelease)));
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.into(eCSmartImageView2);
                lightenImageRequestBuilderLoad2.display(new ImageDisplayListener() { // from class: X.0cVy
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        ECSmartImageView eCSmartImageView3;
                        if ((view instanceof ECSmartImageView) && (eCSmartImageView3 = (ECSmartImageView) view) != null && imageInfo != null) {
                            eCSmartImageView3.setImageInfo(imageInfo);
                            eCSmartImageView3.requestLayout();
                        }
                    }
                });
            }
            if (c1019010cW0 != null) {
                str = c1019010cW0.LIZJ;
            }
            ECSmartImageView eCSmartImageView3 = this.this$0.C;
            if (eCSmartImageView3 != null) {
                if (str != null && str.length() != 0) {
                    eCSmartImageView3.setAdjustMode(33);
                    eCSmartImageView3.setVisibility(0);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(str)));
                    lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad3.into(eCSmartImageView3);
                    lightenImageRequestBuilderLoad3.display(new ImageDisplayListener() { // from class: X.0cVz
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri, View view) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            ECSmartImageView eCSmartImageView4;
                            if ((view instanceof ECSmartImageView) && (eCSmartImageView4 = (ECSmartImageView) view) != null && imageInfo != null) {
                                eCSmartImageView4.setImageInfo(imageInfo);
                                eCSmartImageView4.requestLayout();
                            }
                        }
                    });
                } else {
                    eCSmartImageView3.setVisibility(8);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
