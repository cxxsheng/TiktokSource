package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import X.C0MFH;
import X.C0MGX;
import X.C0MZ8;
import X.C0MZC;
import X.C0MZD;
import X.C0MZF;
import X.C0MZG;
import X.C0MZH;
import X.C1707880uR5;
import X.C1740710vI2;
import X.C1746200vQt;
import X.C1752400vat;
import X.C1754270vdu;
import X.C2234501CQz;
import X.C575410Mam;
import X.C576290McC;
import X.InterfaceC1893170zFw;
import X.InterfaceC581950MlK;
import Y.ATListenerS620S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.storyvideo.StoryVideoContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoCoverCellUI extends AbsCellUI<StoryVideoCoverState> {
    public FrameLayout coverContainerView;
    public SmartImageView coverImageView;
    public StoryVideoContent currentContent;
    public Message currentMessage;
    public UrlModel currentUrlModel;
    public ImageView playableView;
    public final String callerId = "IMVideoRecv";
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final C0MZD contentClickListener = new C0MFH() { // from class: X.0MZD
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            Function1<Triple<? extends View, ? extends View, ? extends SessionInfo>, Unit> clickListener;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            StoryVideoCoverCellUI storyVideoCoverCellUI = this.a;
            Message message = storyVideoCoverCellUI.currentMessage;
            if (message != null) {
                C515560K3r.LIZIZ(message, storyVideoCoverCellUI.currentUrlModel);
            }
            StoryVideoCoverState mState = this.a.getMState();
            if (mState != null && (clickListener = mState.getClickListener()) != null) {
                View contentView = this.a.getMHolderContext().getContentView();
                SmartImageView smartImageView = this.a.coverImageView;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                    smartImageView = null;
                }
                clickListener.invoke(new Triple<>(contentView, smartImageView, sessionInfo));
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.y9y;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final void removeDmLiveIfNeed() {
        Context context;
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        CellInteract cellInteractLIZ;
        LikePanelCellLogic likePanelCellLogic;
        Message message = this.currentMessage;
        if (message != null && (context = getItemView().getContext()) != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Boolean boolShowReportWarningIfShould = absSingleServiceCombineLogic.showReportWarningIfShould(context2, message, null);
            if (boolShowReportWarningIfShould != null && boolShowReportWarningIfShould.booleanValue() && !CommonExtKt.LJJJLL(message) && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
                likePanelCellLogic.forceHide();
            }
        }
    }

    private final void setTouchBg() {
        boolean z;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && !cellInteractLIZ.isWallpaperFinalSet()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StateHelper stateHelper = StateHelper.LIZ;
            InterfaceC581950MlK mHolderContext = getMHolderContext();
            stateHelper.getClass();
            C576290McC c576290McCLJII = StateHelper.LJII(mHolderContext);
            if (c576290McCLJII != null && c576290McCLJII.LJIIIIZZ) {
                getMHolderContext().LIZIZ(new ATListenerS620S0100000_13(this, 3));
                return;
            } else if (IMExperienceOpt.LIZ(2)) {
                getMHolderContext().LIZIZ(null);
                return;
            } else {
                getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
                return;
            }
        }
        getMHolderContext().LIZIZ(null);
        FrameLayout frameLayout = this.coverContainerView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverContainerView");
            frameLayout = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        C0MZC c0mzc;
        Context context;
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        StoryVideoCoverState mState;
        Function1<String, Unit> reportListener;
        super.onAttachedToWindow();
        if (this.currentContent != null && (mState = getMState()) != null && (reportListener = mState.getReportListener()) != null) {
            reportListener.invoke("chat_video_share_show");
        }
        synchronized (C0MZC.LIZIZ) {
            if (C0MZC.LIZJ == null) {
                C0MZC.LIZJ = new C0MZC();
            }
            c0mzc = C0MZC.LIZJ;
            Intrinsics.checkNotNull(c0mzc);
        }
        SmartImageView smartImageView = this.coverImageView;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView = null;
        }
        Context context2 = smartImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c0mzc.LIZ(context2);
        Message message = this.currentMessage;
        if (message != null && (context = getItemView().getContext()) != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context3 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            absSingleServiceCombineLogic.onStrangerViewHolderAttach(context3, message, message.isSelf());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0MZF] */
    private final C0MZF completeFrescoListener(final Message message) {
        return new BaseControllerListener<ImageInfo>() { // from class: X.0MZF
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                String uuid;
                super.onFinalImageSet(str, obj, animatable);
                View itemView = this.LIZ.getItemView();
                Message message2 = message;
                if (message2 == null || (uuid = message2.getUuid()) == null) {
                    uuid = "";
                }
                itemView.setTag(uuid);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0MZG] */
    private final C0MZG completeLightenListener(final Message message) {
        return new InterfaceC1893170zFw() { // from class: X.0MZG
            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, com.bytedance.lighten.core.ImageInfo imageInfo) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, com.bytedance.lighten.core.ImageInfo imageInfo, Animatable animatable) {
                String uuid;
                View itemView = this.LIZIZ.getItemView();
                Message message2 = message;
                if (message2 == null || (uuid = message2.getUuid()) == null) {
                    uuid = "";
                }
                itemView.setTag(uuid);
            }
        };
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    private final void showInlinePicture(StoryVideoContent storyVideoContent) {
        SmartImageView smartImageView = this.coverImageView;
        C0MZH sizeConfig = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView = null;
        }
        String inlinePic = storyVideoContent.getInlinePic();
        StoryVideoCoverState mState = getMState();
        if (mState != null) {
            sizeConfig = mState.getSizeConfig();
        }
        C1752400vat.LJIIIIZZ(smartImageView, inlinePic, UGCMonitor.TYPE_VIDEO, sizeConfig);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.nl7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.coverImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.nl__res_0x7f0a5b6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.playableView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    private final void showNoPlayView(StoryVideoCoverState storyVideoCoverState) {
        SmartImageView smartImageView = this.coverImageView;
        ImageView imageView = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView = null;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setCallerId(this.callerId);
        C1746200vQt preloadData = storyVideoCoverState.getPreloadData();
        if (preloadData != null) {
            SmartImageView smartImageView2 = this.coverImageView;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                smartImageView2 = null;
            }
            ImFrescoHelper.LJIIIZ(preloadData, smartImageView2, frescoLoadParams, null, null, true);
        } else {
            frescoLoadParams.setUrlModel(C0MGX.LJ(null, ""));
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        }
        ImageView imageView2 = this.playableView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playableView");
            imageView2 = null;
        }
        C1707880uR5.LJFF(imageView2);
        ImageView imageView3 = this.playableView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playableView");
        } else {
            imageView = imageView3;
        }
        imageView.setImageDrawable(storyVideoCoverState.getPlayableDrawable());
    }

    private final void loadCracked(StoryVideoCoverState storyVideoCoverState) {
        float dimensionPixelSize;
        View containerView;
        StoryVideoContainerUI storyVideoContainerUI = (StoryVideoContainerUI) getMHolderContext().LJFF(StoryVideoContainerUI.class);
        if (storyVideoContainerUI != null && (containerView = storyVideoContainerUI.getContainerView()) != null) {
            containerView.setBackgroundResource(R.drawable.im_bg_story_cover_border_ui_opt);
        }
        Resources resources = getMHolderContext().getContext().getResources();
        SmartImageView smartImageView = this.coverImageView;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView = null;
        }
        GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
        hierarchy.setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
        if (ABIMExperienceOptPart1.LJFF()) {
            dimensionPixelSize = ABIMExperienceOptPart1.LJIIL();
        } else {
            dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        }
        hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(dimensionPixelSize));
        SmartImageView smartImageView3 = this.coverImageView;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
        } else {
            smartImageView2 = smartImageView3;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView2);
        frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER;
        frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
        frescoLoadParams.LJI = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070655);
        frescoLoadParams.LJFF = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070656);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setCallerId(this.callerId);
        frescoLoadParams.setFrescoDisplayListener(completeFrescoListener(storyVideoCoverState.getMessage()));
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    private final void setContentSize(StoryVideoCoverState storyVideoCoverState) {
        Triple triple;
        ScalingUtils.ScaleType scaleType;
        FrameLayout frameLayout = null;
        if (storyVideoCoverState.getSizeConfig() != null) {
            triple = new Triple(Integer.valueOf(storyVideoCoverState.getSizeConfig().LIZ), Integer.valueOf(storyVideoCoverState.getSizeConfig().LIZIZ), storyVideoCoverState.getSizeConfig().LIZLLL);
        } else if (storyVideoCoverState.getContentSize() != null) {
            triple = new Triple(storyVideoCoverState.getContentSize().getFirst(), storyVideoCoverState.getContentSize().getSecond(), ScalingUtils.ScaleType.CENTER_CROP);
        } else {
            triple = null;
        }
        if (triple != null) {
            SmartImageView smartImageView = this.coverImageView;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                smartImageView = null;
            }
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = ((Number) triple.getFirst()).intValue();
            layoutParams2.height = ((Number) triple.getSecond()).intValue();
            SmartImageView smartImageView2 = this.coverImageView;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                smartImageView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
        }
        SmartImageView smartImageView3 = this.coverImageView;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView3 = null;
        }
        GenericDraweeHierarchy hierarchy = smartImageView3.getHierarchy();
        if (hierarchy != null) {
            if (triple == null || (scaleType = (ScalingUtils.ScaleType) triple.getThird()) == null) {
                scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            }
            hierarchy.setActualImageScaleType(scaleType);
        }
        FrameLayout frameLayout2 = this.coverContainerView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverContainerView");
        } else {
            frameLayout = frameLayout2;
        }
        IMViewExtKt.setTopMargin(frameLayout, storyVideoCoverState.getCoverTopMargin());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1720, itemView, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewLIZIZ;
        this.coverContainerView = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverContainerView");
            return null;
        }
        return frameLayout;
    }

    private final void loadPosterWithInlineIfNeed(StoryVideoContent storyVideoContent, String str) {
        int size;
        List<String> urlList;
        List<String> urlList2;
        SmartImageView smartImageView = this.coverImageView;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView = null;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setCallerId(this.callerId);
        frescoLoadParams.LJIIL = completeLightenListener(this.currentMessage);
        frescoLoadParams.setUrlModel(C0MGX.LJ(storyVideoContent.getDisplayPoster(str), storyVideoContent.getLocalPoster()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyVideo url size ");
        UrlModel urlModel = frescoLoadParams.LIZJ;
        if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
            size = urlList2.size();
        } else {
            size = 0;
        }
        sb.append(size);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        UrlModel urlModel2 = frescoLoadParams.LIZJ;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null) {
            for (String str2 : urlList) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("storyVideo url is ");
                sb2.append(str2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }
        }
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        this.currentUrlModel = frescoLoadParams.LIZJ;
        if (C1752400vat.LJII(frescoLoadParams)) {
            IMLog.i("inline/video loadPosterWithInlineIfNeed hit cache");
            ImFrescoHelper.loadFresco(frescoLoadParams);
        } else {
            IMLog.i("inline/video loadPosterWithInlineIfNeed miss cache");
            showInlinePicture(storyVideoContent);
            frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0MZE
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    SmartImageView smartImageView2 = this.LIZ.coverImageView;
                    if (smartImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                        smartImageView2 = null;
                    }
                    smartImageView2.getHierarchy().setPlaceholderImage((Drawable) null);
                }
            });
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    private final void loadPoster(StoryVideoCoverState storyVideoCoverState, String str) {
        String uuid;
        UrlModel displayPoster;
        List<String> urlList;
        List<String> urlList2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind ");
        Message message = this.currentMessage;
        String localPoster = null;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        IMLog.i(StringBuilderCache.release(sb));
        SmartImageView smartImageView = this.coverImageView;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView = null;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setCallerId(this.callerId);
        frescoLoadParams.LJIIL = completeLightenListener(this.currentMessage);
        C1746200vQt preloadData = storyVideoCoverState.getPreloadData();
        SmartImageView smartImageView2 = this.coverImageView;
        if (smartImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            smartImageView2 = null;
        }
        C575410Mam.LIZ(smartImageView2, frescoLoadParams, preloadData);
        int size = 0;
        if (Intrinsics.areEqual(storyVideoCoverState.getPreDataFromLocal(), Boolean.TRUE) && preloadData != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storyVideo url size ");
            List<String> urlList3 = preloadData.LIZ.getUrlList();
            if (urlList3 != null) {
                size = urlList3.size();
            }
            sb2.append(size);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            List<String> urlList4 = preloadData.LIZ.getUrlList();
            if (urlList4 != null) {
                for (String str2 : urlList4) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("storyVideo url is ");
                    sb3.append(str2);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
                }
            }
            this.currentUrlModel = preloadData.LIZ;
            SmartImageView smartImageView3 = this.coverImageView;
            if (smartImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                smartImageView3 = null;
            }
            ImFrescoHelper.LJIIIZ(preloadData, smartImageView3, frescoLoadParams, null, null, false);
            return;
        }
        StoryVideoContent storyVideoContent = this.currentContent;
        if (storyVideoContent != null) {
            displayPoster = storyVideoContent.getDisplayPoster(str);
        } else {
            displayPoster = null;
        }
        StoryVideoContent storyVideoContent2 = this.currentContent;
        if (storyVideoContent2 != null) {
            localPoster = storyVideoContent2.getLocalPoster();
        }
        frescoLoadParams.setUrlModel(C0MGX.LJ(displayPoster, localPoster));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("storyVideo url size ");
        UrlModel urlModel = frescoLoadParams.LIZJ;
        if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
            size = urlList2.size();
        }
        sb4.append(size);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
        UrlModel urlModel2 = frescoLoadParams.LIZJ;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null) {
            for (String str3 : urlList) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("storyVideo url is ");
                sb5.append(str3);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb5));
            }
        }
        this.currentUrlModel = frescoLoadParams.LIZJ;
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StoryVideoCoverState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverState r9, int r10, java.util.List<? extends java.lang.Object> r11) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverState, int, java.util.List):void");
    }
}
