package com.bytedance.android.shopping.anchorv4.voavhs.base.elements;

import X.C02YI;
import X.C0XNL;
import X.C15WM;
import X.C321010CbQ;
import X.C331150Crm;
import X.C337460D4r;
import X.C357840Dtj;
import X.InterfaceC318230CSs;
import X.InterfaceC319430CXi;
import X.ViewOnClickListenerC1225504k6;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.ab.ShoppingDetailPageOptimizeAB;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Border;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.LocalImage;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.shopping.widget.legacy.SquareImageView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class MediaBoxElementView extends FrameLayout implements PlayListener, ActionHubAccessor, InterfaceC318230CSs {
    public InterfaceC319430CXi a;
    public final Lazy b;
    public VideoHolder c;
    public final C337460D4r d;
    public final Lazy e;
    public final Lazy f;
    public MediaBoxElement g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaBoxElementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return this.g;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final VideoHolder getVideoHolder() {
        return this.c;
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onCallCompleted() {
        PlayListener.DefaultImpls.onCallCompleted(this);
    }

    private final View getMaskView() {
        return (View) this.e.getValue();
    }

    public final boolean getEnableOptimize() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final SquareImageView getImageView() {
        return (SquareImageView) this.b.getValue();
    }

    @Override // X.InterfaceC318230CSs
    public final void LIZ() {
        ImageModel imageModel;
        MediaBoxElement mediaBoxElement;
        ImageModel imageModel2;
        LocalImage local;
        ImageModel imageModel3;
        ImageModel imageModel4;
        ECUrlModel remote;
        if (getEnableOptimize()) {
            MediaBoxElement mediaBoxElement2 = this.g;
            if (mediaBoxElement2 != null && (imageModel3 = mediaBoxElement2.getImageModel()) != null && imageModel3.getRemote() != null) {
                MediaBoxElement mediaBoxElement3 = this.g;
                if (mediaBoxElement3 != null && (imageModel4 = mediaBoxElement3.getImageModel()) != null && (remote = imageModel4.getRemote()) != null) {
                    ImageExtensionsKt.LIZ(getImageView(), remote.getUri(), Integer.valueOf(remote.getHeight()), Integer.valueOf(remote.getWidth()));
                    return;
                }
                return;
            }
            MediaBoxElement mediaBoxElement4 = this.g;
            if (mediaBoxElement4 == null || (imageModel = mediaBoxElement4.getImageModel()) == null || imageModel.getLocal() == null || (mediaBoxElement = this.g) == null || (imageModel2 = mediaBoxElement.getImageModel()) == null || (local = imageModel2.getLocal()) == null) {
                return;
            }
            ImageExtensionsKt.LIZ(getImageView(), local.getName(), Integer.valueOf(local.getHeight()), Integer.valueOf(local.getWidth()));
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onBuffering(boolean z) {
        PlayListener.DefaultImpls.onBuffering(this, z);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompleted(String str) {
        PlayListener.DefaultImpls.onPlayCompleted(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompletedFirstTime(String str) {
        PlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayPrepare(String str) {
        PlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayProgressChange(float f) {
        PlayListener.DefaultImpls.onPlayProgressChange(this, f);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRenderFirstFrame(String str) {
        PlayListener.DefaultImpls.onRenderFirstFrame(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onResumePlay(String str) {
        PlayListener.DefaultImpls.onResumePlay(this, str);
    }

    public final void setVideoHolder(VideoHolder videoHolder) {
        this.c = videoHolder;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.d.LJ(canvas);
        super.draw(canvas);
        this.d.LIZLLL(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.ele.MediaBoxElementView", "com_bytedance_android_shopping_anchorv4_voavhs_base_elements_MediaBoxElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(boolean z) {
        ImageModel imageModel;
        ImageModel imageModel2;
        Border defaultInBorder = null;
        if (z) {
            SquareImageView imageView = getImageView();
            MediaBoxElement mediaBoxElement = this.g;
            if (mediaBoxElement != null) {
                imageModel2 = mediaBoxElement.getImageModel();
            } else {
                imageModel2 = null;
            }
            MediaBoxElement mediaBoxElement2 = this.g;
            if (mediaBoxElement2 != null) {
                defaultInBorder = mediaBoxElement2.getSelectInBorder();
            }
            ImageExtensionsKt.LJI(imageView, imageModel2, defaultInBorder);
            getMaskView().setVisibility(0);
            return;
        }
        getMaskView().setVisibility(4);
        SquareImageView imageView2 = getImageView();
        MediaBoxElement mediaBoxElement3 = this.g;
        if (mediaBoxElement3 != null) {
            imageModel = mediaBoxElement3.getImageModel();
        } else {
            imageModel = null;
        }
        MediaBoxElement mediaBoxElement4 = this.g;
        if (mediaBoxElement4 != null) {
            defaultInBorder = mediaBoxElement4.getDefaultInBorder();
        }
        ImageExtensionsKt.LJI(imageView2, imageModel, defaultInBorder);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPausePlay(String str, boolean z) {
        PlayListener.DefaultImpls.onPausePlay(this, str, z);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayFailed(String str, String str2) {
        PlayListener.DefaultImpls.onPlayFailed(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRetryOnError(String str, String str2) {
        PlayListener.DefaultImpls.onRetryOnError(this, str, str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaBoxElementView(final Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = null;
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<SquareImageView>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView$imageView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:59:0x00de  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ com.bytedance.android.shopping.widget.legacy.SquareImageView invoke() {
                /*
                    Method dump skipped, instructions count: 272
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView$imageView$2.invoke():java.lang.Object");
            }
        });
        this.d = new C337460D4r(this);
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView$maskView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                View view = new View(context);
                ViewCompat.setBackground(view, DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(this, 223)));
                view.setVisibility(4);
                return view;
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy((MediaBoxElementView$enableOptimize$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView$enableOptimize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (ShoppingDetailPageOptimizeAB.getENABLE_DETAIL_OPTIMIZE() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d.LIZJ(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [T, com.bytedance.android.ec.model.ECUrlModel] */
    /* JADX WARN: Type inference failed for: r2v50, types: [T, com.bytedance.android.ec.model.ECUrlModel] */
    public static void LIZIZ(final MediaBoxElementView mediaBoxElementView, MediaBoxElement mediaBoxElement, ViewGroup.LayoutParams layoutParams, boolean z, int i) {
        ViewGroup.LayoutParams marginLayoutParams;
        String name;
        Integer numLIZJ;
        String name2;
        ViewGroup.LayoutParams layoutParams2;
        String uri;
        ImageMonitorMeta imageMonitorMeta;
        VideoModel video;
        long jIntValue;
        String str;
        int iDip2Px;
        int i2;
        ECUrlModel remote;
        List<String> urlList;
        boolean z2 = z;
        ViewGroup.LayoutParams layoutParams3 = layoutParams;
        View viewLIZJ = null;
        if ((i & 2) != 0) {
            layoutParams3 = null;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        mediaBoxElementView.g = mediaBoxElement;
        if (mediaBoxElement == null) {
            mediaBoxElementView.setVisibility(8);
            return;
        }
        mediaBoxElementView.d.LJFF(mediaBoxElement.getRadius());
        if (layoutParams3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mediaBoxElementView, layoutParams3);
        }
        ExtensionsKt.LJIIIZ(mediaBoxElementView, mediaBoxElement.getBackground());
        int type = mediaBoxElement.getType();
        if (type != 0) {
            if (type != 1) {
                mediaBoxElementView.setVisibility(8);
            } else if (mediaBoxElementView.getChildCount() <= 0 && (video = mediaBoxElement.getVideo()) != null) {
                String mainUrl = video.getMainUrl();
                String backupUrl = video.getBackupUrl();
                String vid = video.getVid();
                long height = video.getHeight();
                long width = video.getWidth();
                Integer duration = video.getDuration();
                if (duration != null) {
                    jIntValue = duration.intValue();
                } else {
                    jIntValue = 0;
                }
                ImageModel posterImage = video.getPosterImage();
                if (posterImage != null && (remote = posterImage.getRemote()) != null && (urlList = remote.getUrlList()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str = null;
                }
                PlayInfo playInfo = new PlayInfo(mainUrl, backupUrl, vid, width, height, jIntValue, str, false, true, false, false, false, null, false, 0L, null, null);
                Context context = mediaBoxElementView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VideoHolder videoHolder = new VideoHolder(context, null, z2, false, 26);
                ECUrlModel eCUrlModel = new ECUrlModel();
                String posterUrl = playInfo.getPosterUrl();
                if (posterUrl == null) {
                    posterUrl = "";
                }
                eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(posterUrl));
                videoHolder.LJI(playInfo, eCUrlModel, new ALambdaS281S0300000_7(mediaBoxElement, mediaBoxElementView, videoHolder, 20));
                if (z2) {
                    videoHolder.p = new ALambdaS230S0300000_7(mediaBoxElement, mediaBoxElementView, videoHolder, 8);
                }
                mediaBoxElementView.c = videoHolder;
                ViewGroup.LayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -1);
                VideoHolder videoHolder2 = mediaBoxElementView.c;
                if (videoHolder2 != null) {
                    viewLIZJ = videoHolder2.LIZJ();
                }
                mediaBoxElementView.addView(viewLIZJ, marginLayoutParams2);
                VideoHolder videoHolder3 = mediaBoxElementView.c;
                if (videoHolder3 != null) {
                    PlayerBlock playerBlock = videoHolder3.l;
                    if (playerBlock != null) {
                        if (playerBlock.c) {
                            iDip2Px = C357840Dtj.LIZIZ(32);
                        } else {
                            iDip2Px = (int) UIUtils.dip2Px(playerBlock.getContext(), 23.53f);
                        }
                        if (playerBlock.c) {
                            i2 = R.drawable.__res_0x7f081cbb;
                        } else {
                            i2 = R.drawable.__res_0x7f0811c5;
                        }
                        playerBlock.h.setAlpha(1.0f);
                        playerBlock.h.setBackgroundResource(i2);
                        ImageView imageView = playerBlock.h;
                        ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                        layoutParams4.width = iDip2Px;
                        layoutParams4.height = iDip2Px;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams4);
                        playerBlock.h.setVisibility(0);
                    }
                    videoHolder3.LJIIIIZZ(false);
                    ProgressBar progressBar = videoHolder3.k;
                    if (progressBar != null) {
                        progressBar.setVisibility(8);
                    }
                }
                new C15WM(mediaBoxElementView, playInfo, AVScene.CONTENT_PRODUCT_DETAIL_MEDIA_BOX).addListener(mediaBoxElementView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaBoxElementView, ViewOnClickListenerC1225504k6.a);
            }
        } else if (mediaBoxElementView.getChildCount() <= 0) {
            ImageModel imageModel = mediaBoxElement.getImageModel();
            if (imageModel != null && imageModel.getRemote() != null) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = mediaBoxElement.getImageModel().getRemote();
                ImageModel imageModel2 = mediaBoxElement.getImageModel();
                ImageModel thumbnail = mediaBoxElement.getThumbnail();
                if (thumbnail != null && thumbnail.getRemote() != null) {
                    C02YI.LIZ.getClass();
                    if (C02YI.LIZ()) {
                        objectRef.element = mediaBoxElement.getThumbnail().getRemote();
                        imageModel2 = mediaBoxElement.getThumbnail();
                    }
                }
                if (layoutParams3 == null) {
                    ECUrlModel urlModel = (ECUrlModel) objectRef.element;
                    Intrinsics.checkNotNullParameter(urlModel, "urlModel");
                    if (urlModel.getWidth() > 0 && urlModel.getHeight() > 0) {
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(DimensUtilKt.getDp(Integer.valueOf(urlModel.getWidth())), DimensUtilKt.getDp(Integer.valueOf(urlModel.getHeight())));
                        layoutParams5.gravity = 17;
                        layoutParams2 = layoutParams5;
                    } else {
                        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams6.gravity = 17;
                        layoutParams2 = layoutParams6;
                    }
                } else {
                    layoutParams2 = layoutParams3;
                }
                if (imageModel2 != null && (imageMonitorMeta = imageModel2.getImageMonitorMeta()) != null) {
                    com.bytedance.android.ec.core.imagex.ImageExtensionsKt.LJJIIZ(mediaBoxElementView.getImageView(), C321010CbQ.LIZ(imageMonitorMeta));
                }
                if (!mediaBoxElementView.getEnableOptimize() || ((uri = ((ECUrlModel) objectRef.element).getUri()) != null && !uri.equals(mediaBoxElementView.getImageView().getTag(R.id.f0i)))) {
                    SquareImageView imageView2 = mediaBoxElementView.getImageView();
                    GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(mediaBoxElementView.getResources());
                    genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                    imageView2.setHierarchy(genericDraweeHierarchyBuilder.build());
                    if (layoutParams3 == null && ((ECUrlModel) objectRef.element).getWidth() > 0 && ((ECUrlModel) objectRef.element).getHeight() > 0) {
                        ECLiveImageUtils.bindImageToTargetSize((SimpleDraweeView) mediaBoxElementView.getImageView(), (ECUrlModel) objectRef.element, true);
                    } else {
                        SquareImageView imageView3 = mediaBoxElementView.getImageView();
                        ECUrlModel eCUrlModel2 = (ECUrlModel) objectRef.element;
                        ECFrescoHelper.bindImage(imageView3, eCUrlModel2, -1, -1, (Postprocessor) null, new C331150Crm((List) eCUrlModel2.getUrlList(), ImagePosition.COMMENT_PAGE.getValue(), (Function0) new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView$renderAsImageMode$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                this.this$0.getImageView().setTag(R.id.f0i, objectRef.element.getUri());
                                return Unit.INSTANCE;
                            }
                        }, false, 24));
                    }
                }
                Float.valueOf(imageModel2.getRoundCorner()).floatValue();
                ImageExtensionsKt.LJI(mediaBoxElementView.getImageView(), imageModel2, mediaBoxElement.getDefaultInBorder());
                mediaBoxElementView.addView(mediaBoxElementView.getImageView(), layoutParams2);
                Border outBorder = mediaBoxElement.getOutBorder();
                if (outBorder != null) {
                    int borderWidth = outBorder.getBorderWidth();
                    View maskView = mediaBoxElementView.getMaskView();
                    FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(layoutParams2.width + (C357840Dtj.LIZIZ(Integer.valueOf(borderWidth)) * 2), layoutParams2.height + (C357840Dtj.LIZIZ(Integer.valueOf(borderWidth)) * 2));
                    layoutParams7.gravity = 17;
                    mediaBoxElementView.addView(maskView, layoutParams7);
                }
            } else {
                ImageModel imageModel3 = mediaBoxElement.getImageModel();
                if (imageModel3 != null && imageModel3.getLocal() != null) {
                    LocalImage localModel = mediaBoxElement.getImageModel().getLocal();
                    Intrinsics.checkNotNullParameter(localModel, "localModel");
                    if (localModel.getWidth() > 0 && localModel.getHeight() > 0) {
                        marginLayoutParams = new ViewGroup.MarginLayoutParams(DimensUtilKt.getDp(Integer.valueOf(localModel.getWidth())), DimensUtilKt.getDp(Integer.valueOf(localModel.getHeight())));
                    } else {
                        marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                    }
                    if (!mediaBoxElementView.getEnableOptimize() || ((name2 = mediaBoxElement.getImageModel().getLocal().getName()) != null && !name2.equals(mediaBoxElementView.getImageView().getTag()))) {
                        SquareImageView imageView4 = mediaBoxElementView.getImageView();
                        LocalImage local = mediaBoxElement.getImageModel().getLocal();
                        Intrinsics.checkNotNullParameter(imageView4, "<this>");
                        if (local != null && (name = local.getName()) != null && (numLIZJ = ImageExtensionsKt.LIZJ(name)) != null) {
                            imageView4.setActualImageResource(numLIZJ.intValue());
                        }
                    }
                    mediaBoxElementView.addView(mediaBoxElementView.getImageView(), marginLayoutParams);
                }
            }
        }
        ActionHubAccessor.DefaultImpls.LIZ(mediaBoxElementView, mediaBoxElementView, mediaBoxElement.getAction());
    }
}
