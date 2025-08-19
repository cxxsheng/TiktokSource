package com.ss.android.ugc.aweme.social.camera.component;

import X.C0TQY;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C762700TpB;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryComponent;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBottomBarPublishQuickStoryComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public InfiniBottomBarPublishQuickStoryComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniBottomBarPublishQuickStoryComponent.class, "refreshQuickPublishIcon", "refreshQuickPublishIcon(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final View view) {
        List<String> urlList;
        final InfiniBottomBarPublishQuickStoryComponent infiniBottomBarPublishQuickStoryComponent = (InfiniBottomBarPublishQuickStoryComponent) this.receiver;
        infiniBottomBarPublishQuickStoryComponent.getClass();
        if (view instanceof ImageView) {
            if (CreativeLoginDSLKt.LJFF()) {
                Intrinsics.checkNotNullParameter(infiniBottomBarPublishQuickStoryComponent.getCreationData(), "<this>");
                if (!(!CreationReviewerExtKt.i0(r0))) {
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    if (!C0TQY.LIZLLL(infiniBottomBarPublishQuickStoryComponent.getCreationData()) && !CreationReviewerExtKt.i0(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
                        builderNewBuilder.LIZIZ = DuxUnitExtensionKt.LIZ(C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent), 1.5f);
                        builderNewBuilder.LIZJ = -1;
                    }
                    builderNewBuilder.roundAsCircle(true);
                    CircleOptions circleOptionsBuild = builderNewBuilder.build();
                    UrlModel avatarThumb = C2268221DjV.LIZ().getAccountService().getCurUser().getAvatarThumb();
                    if (avatarThumb != null) {
                        urlList = avatarThumb.getUrlList();
                    } else {
                        urlList = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                    lightenImageRequestBuilderLoad.circle(circleOptionsBuild);
                    lightenImageRequestBuilderLoad.intoImageView((ImageView) view);
                    lightenImageRequestBuilderLoad.LIZLLL = C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent);
                    lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                    lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0mKw
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view2, Throwable th) {
                            ((ImageView) view).setVisibility(8);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams != null) {
                                InfiniBottomBarPublishQuickStoryComponent infiniBottomBarPublishQuickStoryComponent2 = infiniBottomBarPublishQuickStoryComponent;
                                View view3 = view;
                                layoutParams.height = (int) DuxUnitExtensionKt.LIZ(C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent2), 24.0f);
                                layoutParams.width = (int) DuxUnitExtensionKt.LIZ(C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent2), 24.0f);
                                if (CreationReviewerExtKt.i0(infiniBottomBarPublishQuickStoryComponent2.getCreationData())) {
                                    layoutParams.height = (int) DuxUnitExtensionKt.LIZ(C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent2), 20.0f);
                                    layoutParams.width = (int) DuxUnitExtensionKt.LIZ(C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent2), 20.0f);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                            }
                        }
                    });
                    return;
                }
            }
            Intrinsics.checkNotNullParameter(infiniBottomBarPublishQuickStoryComponent.getCreationData(), "<this>");
            if (!CreationReviewerExtKt.i0(r0)) {
                if (C0TQY.LIZLLL(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
                    ((ImageView) view).setImageResource(R.drawable.__res_0x7f0830f1);
                    return;
                } else {
                    ((ImageView) view).setImageResource(R.drawable.__res_0x7f08309a);
                    return;
                }
            }
            if (C762700TpB.LIZ(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
                if (C0TQY.LIZLLL(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
                    ((ImageView) view).setImageResource(R.drawable.__res_0x7f0820a1);
                    return;
                } else {
                    ((ImageView) view).setImageResource(R.drawable.__res_0x7f0820a2);
                    return;
                }
            }
            if (C762700TpB.LIZIZ(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
                if (C0TQY.LIZLLL(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
                    ((ImageView) view).setImageResource(R.drawable.__res_0x7f0820a3);
                    return;
                } else {
                    ((ImageView) view).setImageResource(R.drawable.__res_0x7f0820a4);
                    return;
                }
            }
            if (C0TQY.LIZLLL(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
                ((ImageView) view).setImageResource(R.drawable.__res_0x7f0830f1);
            } else {
                ((ImageView) view).setImageResource(R.drawable.__res_0x7f08309a);
            }
        }
    }
}
