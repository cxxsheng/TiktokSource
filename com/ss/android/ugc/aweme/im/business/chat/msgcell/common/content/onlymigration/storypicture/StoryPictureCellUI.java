package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0FEA;
import X.C0MFH;
import X.C0MGX;
import X.C0MKM;
import X.C0MP7;
import X.C0MXR;
import X.C0MZA;
import X.C0MZH;
import X.C0MZV;
import X.C0MZW;
import X.C0MZZ;
import X.C1435805cv;
import X.C1703080uJL;
import X.C1707880uR5;
import X.C1709040uSx;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1727060uw1;
import X.C1732430v4g;
import X.C1738940vFB;
import X.C1740710vI2;
import X.C1744800vOd;
import X.C1746200vQt;
import X.C1752400vat;
import X.C1752510vb4;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C2143108La;
import X.C2234501CQz;
import X.C405980FpB;
import X.C555440Ljf;
import X.C559050LpU;
import X.C559630LqQ;
import X.C562450Luy;
import X.C574620MYv;
import X.C575340Maf;
import X.C575350Mag;
import X.C575360Mah;
import X.C575410Mam;
import X.C575930Mbc;
import X.C576290McC;
import X.C577040MdP;
import X.C579630Mha;
import X.C580980Mjl;
import X.C782830UgY;
import X.InterfaceC1731210v2i;
import X.InterfaceC1893170zFw;
import X.InterfaceC558320LoJ;
import X.InterfaceC575390Mak;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS9S0400000_13;
import Y.ATListenerS620S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.richtext.SpanUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.common.utils.UExKt;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMHamletImageShareSetting;
import com.ss.android.ugc.aweme.im.abtest.StoryPictureViewHolderMobFrequencySetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.CoverSizeHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.WaitCollShootView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.ImPictureInlineResetExperiment;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IThirdShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressTextView;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public class StoryPictureCellUI extends AbsCellUI<StoryPictureState> {
    public final Lazy adapterController$delegate;
    public SmartImageView bottomIconIv;
    public LinearLayout bottomIconLayout;
    public DuxTextView bottomIconText;
    public StoryPictureContent content;
    public FrameLayout contentLayout;
    public C0MZH currentSizeConfig;
    public UrlModel currentUrlModel;
    public C0MZV effectLayout;
    public boolean hasResetPic;
    public View livePhotoIcon;
    public DmtTextView longPictureIcon;
    public Message message;
    public final Lazy messageModel$delegate;
    public TextView messageTipsTv;
    public C575360Mah mobInfo;
    public final int msgContentRoundedRadius;
    public View myWallPaperMask;
    public SmartImageView pictureIv;
    public C579630Mha progressIcon;
    public CircleProgressTextView progressIv;
    public final Lazy recyclerView$delegate;
    public int reuseCount;
    public final Lazy scrollService$delegate;
    public InterfaceC1731210v2i scrollTask;
    public SessionInfo sessionInfo;
    public View sharedAlbumIcon;
    public StoryPictureContent storyPictureContent;
    public ImageView storyUnPlayableImage;
    public C1703080uJL textReceiveInvalidViewHolder;
    public WaitCollShootView waitCollShootView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final StoryPictureContent getContent() {
        return this.content;
    }

    public final FrameLayout getContentLayout() {
        return this.contentLayout;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final View getMyWallPaperMask() {
        return this.myWallPaperMask;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final StoryPictureContent getStoryPictureContent() {
        return this.storyPictureContent;
    }

    public final C1703080uJL getTextReceiveInvalidViewHolder() {
        return this.textReceiveInvalidViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final void setClickListener() {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0Maa
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                String sDKClientKey;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Message message = this.a.getMessage();
                if (message == null) {
                    return;
                }
                if (this.a.getContent() != null) {
                    this.a.logPictureEvent("chat_picture_share_click");
                }
                if (CommonExtKt.LJJJLL(message)) {
                    return;
                }
                C515560K3r.LIZIZ(message, this.a.currentUrlModel);
                this.a.clickContent(view);
                if (this.a.getStoryPictureContent() instanceof IThirdShareContent) {
                    StoryPictureContent storyPictureContent = this.a.getStoryPictureContent();
                    if (storyPictureContent != null) {
                        sDKClientKey = storyPictureContent.getSDKClientKey();
                    } else {
                        sDKClientKey = null;
                    }
                    if (!TextUtils.isEmpty(sDKClientKey)) {
                        C1724700usD.LJIIJ(message);
                    }
                }
                EventBusWrapper.post(new C1707580uQb(message, "chat", null));
            }
        });
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    public final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    public final ChatRoomScrollTaskServiceLogic getScrollService() {
        return (ChatRoomScrollTaskServiceLogic) this.scrollService$delegate.getValue();
    }

    private final String generateCallerId() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LIZIZ()) {
            return "IMPictureSend";
        }
        return "IMPictureRecv";
    }

    private final void removeDmLikePanel() {
        LikePanelCellLogic likePanelCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
            likePanelCellLogic.forceHide();
        }
    }

    private final void setSharedAlbumIcon() {
        View view = this.sharedAlbumIcon;
        if (view != null) {
            C1838840xqJ.LIZIZ.LIZLLL().permission();
            ViewExtentionKt.LIZIZ(view, C559050LpU.LIZ.LJI(this.message));
        }
    }

    private final void bindInvalidView() {
        IMLog.i("storyPictureVh, bindInvalidView");
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.pictureIv);
        frescoLoadParams.setUrlModel(C0MGX.LJ(null, ""));
        frescoLoadParams.setCallerId(generateCallerId());
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        setClickListener();
        ImageView imageView = this.storyUnPlayableImage;
        if (imageView != null) {
            C1707880uR5.LJFF(imageView);
        }
    }

    private final void setLongCoverIconVisibility() {
        if (this.storyPictureContent == null) {
            return;
        }
        Lazy lazy = ImLongCoverRatioExperiment.LIZ;
        if (ImLongCoverRatioExperiment.LIZ(r2.getWidth(), r2.getHeight())) {
            DmtTextView dmtTextView = this.longPictureIcon;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.longPictureIcon;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setMessageTipLayoutParams() {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.messageTipsTv
            if (r0 == 0) goto L3c
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            if (r3 == 0) goto L3c
            boolean r0 = r3 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L2a
            X.0MlK r0 = r4.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
            r2 = 0
            if (r0 == 0) goto L3a
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L3a
        L20:
            r1 = -1
            if (r0 == 0) goto L32
            r0 = r3
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r0
            r0.rightToRight = r2
            r0.leftToLeft = r1
        L2a:
            android.widget.TextView r0 = r4.messageTipsTv
            if (r0 == 0) goto L31
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
        L31:
            return
        L32:
            r0 = r3
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r0
            r0.leftToLeft = r2
            r0.rightToRight = r1
            goto L2a
        L3a:
            r0 = 0
            goto L20
        L3c:
            r3 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI.setMessageTipLayoutParams():void");
    }

    private final boolean shouldShowReportWarningIcon() {
        Context context;
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        Message message = this.message;
        if (message == null || (context = getItemView().getContext()) == null || (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) == null) {
            return false;
        }
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Boolean boolShowReportWarningIfShould = absSingleServiceCombineLogic.showReportWarningIfShould(context2, message, null);
        if (boolShowReportWarningIfShould == null || !boolShowReportWarningIfShould.booleanValue() || CommonExtKt.LJJJLL(message)) {
            return false;
        }
        return true;
    }

    private final void showInlinePicture() {
        String inlinePic;
        IMLog.i("storyPictureVh, showInlinePicture");
        C575360Mah c575360Mah = this.mobInfo;
        if (c575360Mah != null) {
            c575360Mah.LJIIJJI = SystemClock.elapsedRealtimeNanos();
        }
        SmartImageView smartImageView = this.pictureIv;
        StoryPictureContent storyPictureContent = this.storyPictureContent;
        if (storyPictureContent != null) {
            inlinePic = storyPictureContent.getInlinePic();
        } else {
            inlinePic = null;
        }
        C1752400vat.LJIIIIZZ(smartImageView, inlinePic, UGCMonitor.TYPE_PHOTO, this.currentSizeConfig);
        C575360Mah c575360Mah2 = this.mobInfo;
        if (c575360Mah2 != null) {
            c575360Mah2.LJIIL = SystemClock.elapsedRealtimeNanos();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        C579630Mha c579630Mha = this.progressIcon;
        if (c579630Mha != null) {
            c579630Mha.LJ();
        }
        this.hasResetPic = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissTask onUnbind ");
        sb.append(this.scrollTask);
        sb.append(' ');
        sb.append(this);
        IMLog.LIZIZ("storyPictureVh", StringBuilderCache.release(sb));
        ChatRoomScrollTaskServiceLogic scrollService = getScrollService();
        if (scrollService != null) {
            scrollService.LJIIZILJ(this.scrollTask);
        }
        this.scrollTask = null;
    }

    public StoryPictureCellUI() throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (ABIMExperienceOptPart1.LJFF()) {
            AhaUtil.Companion.getClass();
            dimensionPixelSize = C1865690yXc.LIZ(ABIMExperienceOptPart1.LJIIJJI());
        } else {
            dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        }
        this.msgContentRoundedRadius = dimensionPixelSize;
        this.adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 387));
        this.recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 389));
        this.messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 388));
        this.scrollService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 390));
        this.reuseCount = -1;
    }

    private final void setTouchBg() {
        boolean z;
        C576290McC sireHolder;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            RefCellUI refCellUI = (RefCellUI) getMHolderContext().LIZJ(RefCellUI.class);
            if (refCellUI != null && (sireHolder = refCellUI.getSireHolder()) != null && sireHolder.LJIIIIZZ) {
                getMHolderContext().LIZIZ(new ATListenerS620S0100000_13(this, 2));
                return;
            } else {
                getMHolderContext().LIZIZ(null);
                return;
            }
        }
        getMHolderContext().LIZIZ(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r5.content
            if (r0 == 0) goto Lc
            java.lang.String r0 = "chat_picture_share_show"
            r5.logPictureEvent(r0)
        Lc:
            com.bytedance.im.core.model.Message r4 = r5.message
            if (r4 == 0) goto L47
            android.view.View r0 = r5.getItemView()
            android.content.Context r2 = r0.getContext()
            if (r2 == 0) goto L47
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r3 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic r3 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic) r3
            if (r3 == 0) goto L47
            android.view.View r0 = r5.getItemView()
            android.content.Context r2 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0MlK r0 = r5.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
            if (r0 == 0) goto L7c
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L7c
        L44:
            r3.onStrangerViewHolderAttach(r2, r4, r0)
        L47:
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r5)
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r5.content
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent$MicroGameData r2 = r0.getMicroGameData()
            if (r2 == 0) goto L7b
            java.lang.String r1 = r2.getAnchorType()
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6a
            X.0vQp r1 = new X.0vQp
            java.lang.String r0 = ""
            r1.<init>(r2, r0)
            r1.report()
        L6a:
            java.lang.String r1 = r2.getAnchorType()
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7b
            java.lang.String r0 = "mp_show"
            r5.mobMicroGame(r0)
        L7b:
            return
        L7c:
            r0 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI.onAttachedToWindow():void");
    }

    public final void resetPic() {
        SmartImageView smartImageView;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        SmartImageView smartImageView2 = this.pictureIv;
        if (smartImageView2 != null && (hierarchy2 = smartImageView2.getHierarchy()) != null) {
            hierarchy2.reset();
        }
        if (ImPictureInlineResetExperiment.LIZ() && (smartImageView = this.pictureIv) != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040)));
        }
        this.hasResetPic = true;
        ChatRoomScrollTaskServiceLogic scrollService = getScrollService();
        if (scrollService != null) {
            scrollService.LJIIZILJ(this.scrollTask);
        }
        this.scrollTask = null;
    }

    public final void setContent(StoryPictureContent storyPictureContent) {
        this.content = storyPictureContent;
    }

    public final void setContentLayout(FrameLayout frameLayout) {
        this.contentLayout = frameLayout;
    }

    public final void setMessage(Message message) {
        this.message = message;
    }

    public final void setMyWallPaperMask(View view) {
        this.myWallPaperMask = view;
    }

    public final void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    public final void setStoryPictureContent(StoryPictureContent storyPictureContent) {
        this.storyPictureContent = storyPictureContent;
    }

    public final void setTextReceiveInvalidViewHolder(C1703080uJL c1703080uJL) {
        this.textReceiveInvalidViewHolder = c1703080uJL;
    }

    private final void bindSender(Message message) {
        bindMessageTipsTv(true, message);
    }

    private final void bindReceiver(Message message) {
        if (shouldShowReportWarningIcon()) {
            removeDmLikePanel();
        }
        bindMessageTipsTv(false, message);
    }

    private final void bindSameStyleBtn(Message message) {
        C0MZV c0mzv = this.effectLayout;
        if (c0mzv != null) {
            c0mzv.LIZ(message, this.content);
        }
        C562450Luy.LIZIZ(message, this.sessionInfo, this.content);
    }

    private final void setRoundingParams(SmartImageView smartImageView) {
        if (smartImageView == null) {
            return;
        }
        int i = this.msgContentRoundedRadius;
        RoundingParams roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(i, i, i, i);
        GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setRoundingParams(roundingParamsFromCornersRadii);
        }
    }

    public void clickContent(View v) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(v, "v");
        Message message = this.message;
        AdapterController<Message> adapterController = getAdapterController();
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AbstractC1714740uc9 messageModel = getMessageModel();
        SessionInfo sessionInfo = this.sessionInfo;
        boolean z = getItemView().getContext() instanceof FragmentActivity;
        getAdapterController();
        C1732430v4g.LJIIIIZZ(message, v, false, listEmptyList, messageModel, sessionInfo);
    }

    private final void initSameStyleBtn(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0MZV c0mzv;
        View view2;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rma);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.effectLayout = new C0MZV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 628));
        }
        if (ABIMExperienceOptPart1.LJFF() && (c0mzv = this.effectLayout) != null && (view2 = c0mzv.LIZ) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LJIIIZ());
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
            view2.setBackground(gradientDrawable);
        }
    }

    public final void mobMicroGame(String str) {
        String paramForSpecial;
        String id;
        StoryPictureContent.MicroGameData microGameData;
        StoryPictureContent storyPictureContent = this.content;
        String title = null;
        if ((storyPictureContent instanceof StoryPictureContent) && storyPictureContent != null && (microGameData = storyPictureContent.getMicroGameData()) != null) {
            paramForSpecial = microGameData.getParamForSpecial();
            id = microGameData.getId();
            title = microGameData.getTitle();
        } else {
            paramForSpecial = null;
            id = null;
        }
        String microGameScene = PlatformAbility.LIZIZ.getShare().getMicroGameScene();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("_param_for_special", paramForSpecial);
        c1849320y7D.LJJIFFI("mp_id", id);
        c1849320y7D.LJJIFFI("mp_name", title);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, microGameScene);
        c1849320y7D.LJJIFFI("launch_from", "chat");
        c1849320y7D.LJJIFFI("location", "screenshot_card_anchor");
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    private final void setupPictureRoundCorner(boolean z) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        GenericDraweeHierarchy hierarchy;
        int dimensionPixelSize;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        GenericDraweeHierarchy hierarchy2;
        GenericDraweeHierarchy hierarchy3;
        if (z) {
            RoundingParams roundingParams = new RoundingParams();
            if (ABIMExperienceOptPart1.LJFF()) {
                AhaUtil.Companion.getClass();
                dimensionPixelSize = C1865690yXc.LIZ(ABIMExperienceOptPart1.LJIIJJI());
            } else {
                dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
            }
            float f = dimensionPixelSize;
            roundingParams.setCornersRadius(f);
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
                C2143108La.LIZ(f, this.pictureIv, true);
            } else {
                C2143108La.LIZ(0.0f, this.pictureIv, false);
                if (C1720520ulT.LIZJ) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C1720520ulT.LIZLLL;
                } else if (ABIMExperienceOptPart1.LJIILJJIL()) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ABIMExperienceOptPart1.LIZIZ();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.BGPrimary);
                }
                roundingParams.setOverlayColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            SmartImageView smartImageView = this.pictureIv;
            if (smartImageView != null && (hierarchy3 = smartImageView.getHierarchy()) != null) {
                hierarchy3.setRoundingParams(roundingParams);
            }
            SmartImageView smartImageView2 = this.pictureIv;
            if (smartImageView2 != null && (hierarchy2 = smartImageView2.getHierarchy()) != null) {
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                return;
            }
            return;
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            AhaUtil.Companion.getClass();
            dimensionPixelOffset = C1865690yXc.LIZ(ABIMExperienceOptPart1.LJIIJJI());
        } else {
            dimensionPixelOffset = C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070641);
        }
        float fDip2Px = UIUtils.dip2Px(C1740710vI2.LIZJ(), 0.5f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601e8);
        C2143108La.LIZ(0.0f, this.pictureIv, false);
        SmartImageView smartImageView3 = this.pictureIv;
        if (smartImageView3 == null || (hierarchy = smartImageView3.getHierarchy()) == null) {
            return;
        }
        RoundingParams roundingParams2 = new RoundingParams();
        roundingParams2.setCornersRadius(dimensionPixelOffset);
        roundingParams2.setBorderWidth(fDip2Px);
        roundingParams2.setBorderColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        hierarchy.setRoundingParams(roundingParams2);
    }

    private final void updateWallpaperMask(Message message) {
        StoryPictureContent storyPictureContent;
        Long createTimestampLong;
        C576290McC sireHolder;
        boolean z;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null && cellInteractLIZ2.isWallpaperFinalSet()) {
                z = true;
            } else {
                z = false;
            }
            if (cellInteractLIZ.LJII(z) && LightCameraInteractiveHelper.LJII(message)) {
                View view = this.myWallPaperMask;
                if (view != null) {
                    C1707880uR5.LJFF(view);
                    return;
                }
                return;
            }
        }
        StoryPictureContent storyPictureContent2 = this.storyPictureContent;
        if (storyPictureContent2 != null && storyPictureContent2.getType() == 2703) {
            View view2 = this.myWallPaperMask;
            if (view2 == null) {
                return;
            }
            C1707880uR5.LIZLLL(view2);
            return;
        }
        RefCellUI refCellUI = (RefCellUI) getMHolderContext().LIZJ(RefCellUI.class);
        if (refCellUI != null && (sireHolder = refCellUI.getSireHolder()) != null && sireHolder.LJIIIIZZ) {
            View view3 = this.myWallPaperMask;
            if (view3 == null) {
                return;
            }
            C1707880uR5.LJFF(view3);
            return;
        }
        if (C0MZA.LIZ() && (storyPictureContent = this.content) != null && (createTimestampLong = storyPictureContent.getCreateTimestampLong()) != null && createTimestampLong.longValue() > 0) {
            View view4 = this.myWallPaperMask;
            if (view4 != null) {
                C1707880uR5.LJFF(view4);
            }
            C1722330uoO.LJII(this.messageTipsTv, Boolean.valueOf(C1722330uoO.LIZ), null);
            return;
        }
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = this.sessionInfo;
        stateHelper.getClass();
        if (StateHelper.LJIIL(message, sessionInfo)) {
            View view5 = this.myWallPaperMask;
            if (view5 != null) {
                C1707880uR5.LJFF(view5);
            }
            C1722330uoO.LJII(this.messageTipsTv, Boolean.valueOf(C1722330uoO.LIZ), null);
            return;
        }
        View view6 = this.myWallPaperMask;
        if (view6 == null) {
            return;
        }
        C1707880uR5.LIZLLL(view6);
    }

    public final void logPictureEvent(String str) {
        String str2;
        Long lValueOf;
        String conversationId;
        String str3;
        String str4;
        String str5;
        String strLIZ;
        HashMap map = new HashMap();
        StateHelper stateHelper = StateHelper.LIZ;
        Message message = this.message;
        stateHelper.getClass();
        if (StateHelper.LJIILIIL(message)) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        map.put("chat_type", str2);
        map.put("group_owner_type", C1854550yFe.LJJII(this.sessionInfo));
        map.put("group_type", C1854550yFe.LJJIII(this.sessionInfo));
        Message message2 = this.message;
        if (message2 != null) {
            lValueOf = Long.valueOf(message2.getMsgId());
        } else {
            lValueOf = null;
        }
        map.put("server_message_id", String.valueOf(lValueOf));
        Message message3 = this.message;
        String str6 = "";
        if (message3 == null || (conversationId = message3.getConversationId()) == null) {
            conversationId = "";
        }
        map.put("conversation_id", conversationId);
        map.put("relation_tag", String.valueOf(C575930Mbc.LIZ(this.sessionInfo)));
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LIZIZ()) {
            str3 = "sender";
        } else {
            str3 = "receiver";
        }
        map.put("user_role", str3);
        Message message4 = this.message;
        if (message4 != null && C1709040uSx.LJI(message4)) {
            str4 = "ai_clone";
        } else {
            StoryPictureContent storyPictureContent = this.content;
            Intrinsics.checkNotNull(storyPictureContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent");
            if (storyPictureContent.getFromGallery() == 1) {
                str4 = "upload";
            } else {
                str4 = "shoot";
            }
        }
        map.put("picture_source", str4);
        Message message5 = this.message;
        if (message5 != null && (strLIZ = C1709040uSx.LIZ(message5)) != null) {
            str6 = strLIZ;
        }
        map.put("from_user_id", str6);
        Message message6 = this.message;
        if (message6 != null && C1709040uSx.LJII(message6)) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        map.put("is_from_group_ai", str5);
        C1866710yZG.LJFF(str, map);
    }

    private final void bindMicroGameBottomIcon(StoryPictureContent storyPictureContent) {
        StoryPictureContent.MicroGameData microGameData;
        Drawable drawableLIZIZ;
        SmartImageView smartImageView;
        DuxTextView duxTextView;
        if (!IMHamletImageShareSetting.LIZ()) {
            return;
        }
        Context context = null;
        if (storyPictureContent != null) {
            microGameData = storyPictureContent.getMicroGameData();
        } else {
            microGameData = null;
        }
        if (microGameData == null) {
            LinearLayout linearLayout = this.bottomIconLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (!microGameData.validAnchorType().booleanValue()) {
            LinearLayout linearLayout2 = this.bottomIconLayout;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                return;
            }
            return;
        }
        String anchorType = microGameData.getAnchorType();
        Intrinsics.checkNotNullExpressionValue(anchorType, "getAnchorType(...)");
        InterfaceC575390Mak interfaceC575390MakLIZ = C782830UgY.LIZ(anchorType);
        String realIconUrl = microGameData.getRealIconUrl();
        if (realIconUrl != null && realIconUrl.length() != 0) {
            drawableLIZIZ = null;
        } else {
            if (interfaceC575390MakLIZ != null) {
                Context context2 = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                drawableLIZIZ = interfaceC575390MakLIZ.LIZIZ(context2);
            } else {
                drawableLIZIZ = null;
            }
            LinearLayout linearLayout3 = this.bottomIconLayout;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
        }
        String title = microGameData.getTitle();
        LinearLayout linearLayout4 = this.bottomIconLayout;
        if (linearLayout4 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id.b8w);
        } else {
            smartImageView = null;
        }
        this.bottomIconIv = smartImageView;
        LinearLayout linearLayout5 = this.bottomIconLayout;
        if (linearLayout5 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id.b8y);
        } else {
            duxTextView = null;
        }
        this.bottomIconText = duxTextView;
        if (duxTextView != null) {
            context = duxTextView.getContext();
        }
        if (IMExtensionsKt.isNonNullOrEmpty(microGameData.getTitlePrefix()) && context != null) {
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_game_anchor_title_split_line_line);
            if (drawable != null) {
                SpanUtils spanUtilsWith = SpanUtils.with(this.bottomIconText);
                spanUtilsWith.append(microGameData.getTitlePrefix());
                int iLIZIZ = UExKt.LIZIZ(4);
                spanUtilsWith.LIZ();
                spanUtilsWith.LJJI = 2;
                spanUtilsWith.LJIJJ = iLIZIZ;
                spanUtilsWith.LJIJJLI = 0;
                spanUtilsWith.LIZ();
                spanUtilsWith.LJJI = 1;
                spanUtilsWith.LJIIZILJ = drawable;
                spanUtilsWith.LJIJI = 2;
                int iLIZIZ2 = UExKt.LIZIZ(4);
                spanUtilsWith.LIZ();
                spanUtilsWith.LJJI = 2;
                spanUtilsWith.LJIJJ = iLIZIZ2;
                spanUtilsWith.LJIJJLI = 0;
                spanUtilsWith.append(title);
                spanUtilsWith.create();
            }
        } else {
            DuxTextView duxTextView2 = this.bottomIconText;
            if (duxTextView2 != null) {
                duxTextView2.setText(title);
            }
        }
        LinearLayout linearLayout6 = this.bottomIconLayout;
        if (linearLayout6 != null) {
            linearLayout6.setVisibility(0);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.bottomIconIv);
        c555440Ljf.LIZ("cause_StoryPictureViewHolder_bindBottomIcon");
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UExKt.dp(4));
        CircleOptions circleOptionsBuild = builder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        frescoLoadParams.LJJIIJ = drawableLIZIZ;
        frescoLoadParams.LIZLLL = realIconUrl;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        LinearLayout linearLayout7 = this.bottomIconLayout;
        if (linearLayout7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout7, new ACListenerS9S0400000_13(linearLayout7, microGameData, context, this, 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        GradientDrawable gradientDrawable;
        Drawable background;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.progressIv = (CircleProgressTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.u2_);
        this.pictureIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.tc8);
        this.longPictureIcon = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.p2r);
        this.sharedAlbumIcon = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.x66);
        this.storyUnPlayableImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.y_y_res_0x7f0aa49b);
        this.messageTipsTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qs__res_0x7f0a6f5d);
        this.myWallPaperMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.tck);
        this.contentLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.content_layout);
        this.waitCollShootView = new WaitCollShootView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k_b));
        initSameStyleBtn(parent);
        this.livePhotoIcon = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.o9p);
        this.bottomIconLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b8x);
        View contentView = getMHolderContext().getContentView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片,");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(contentView, StringBuilderCache.release(sb));
        this.textReceiveInvalidViewHolder = new C1703080uJL();
        DmtTextView dmtTextView = this.longPictureIcon;
        if (dmtTextView != null) {
            dmtTextView.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        C1703080uJL c1703080uJL = this.textReceiveInvalidViewHolder;
        if (c1703080uJL != null) {
            c1703080uJL.LIZJ(parent);
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            LinearLayout linearLayout = this.bottomIconLayout;
            Drawable drawableMutate = null;
            if (linearLayout != null && (background = linearLayout.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
                LinearLayout linearLayout2 = this.bottomIconLayout;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(gradientDrawable);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0vb4] */
    private final C1752510vb4 completeFrescoListener(final Message message, final boolean z) {
        return new BaseControllerListener<ImageInfo>() { // from class: X.0vb4
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                final AnimatedDrawable2 animatedDrawable2;
                final ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                this.LIZ.getItemView().setTag(StoryPictureCellUI.getTag$default(this.LIZ, message, z, false, 4, null));
                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                    if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
                        final StoryPictureCellUI storyPictureCellUI = this.LIZ;
                        animatedDrawable2.setDrawListener(new InterfaceC1891030zCU() { // from class: X.0vb5
                            @Override // X.InterfaceC1891030zCU
                            public final void LIZ(boolean z2, long j, long j2, long j3) {
                                List<Long> list = ImDropMonitor.LIZ;
                                long j4 = 1000;
                                ImDropMonitor.LIZIZ(ActionType.ANIMATION_DRAW, j * j4 * j4, j4 * j2 * j4, new ALambdaS311S0300000_37(storyPictureCellUI, animatedDrawable2, imageInfo, 28));
                            }
                        });
                    }
                    if (ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dismissTask onSet1 ");
                        sb.append(this.LIZ.scrollTask);
                        sb.append(' ');
                        sb.append(this);
                        IMLog.i("storyPictureVh", StringBuilderCache.release(sb));
                        ChatRoomScrollTaskServiceLogic scrollService = this.LIZ.getScrollService();
                        if (scrollService != null) {
                            scrollService.LJIIZILJ(this.LIZ.scrollTask);
                        }
                        this.LIZ.scrollTask = C1752610vbE.LIZ(animatedDrawable2);
                        ChatRoomScrollTaskServiceLogic scrollService2 = this.LIZ.getScrollService();
                        if (scrollService2 != null) {
                            scrollService2.LJIILLIIL(this.LIZ.scrollTask);
                        }
                    }
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Maf] */
    private final C575340Maf completeLightenListener(final Message message, final boolean z) {
        return new InterfaceC1893170zFw() { // from class: X.0Maf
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
                this.LIZIZ.getItemView().setTag(StoryPictureCellUI.getTag$default(this.LIZIZ, message, z, false, 4, null));
            }
        };
    }

    private final Pair<Integer, Integer> getMeasureSize(Context context, boolean z) {
        StoryPictureContent storyPictureContent = this.storyPictureContent;
        Intrinsics.checkNotNull(storyPictureContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent");
        String str = LongPictureLoadUtil.LIZ;
        return C0MP7.LIZ(storyPictureContent, context, z, LongPictureLoadUtil.LJIIIIZZ(storyPictureContent));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1995, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.base.model.UrlModel createUrlModel(com.bytedance.im.core.model.Message r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r3.content
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LJIIIIZZ(r0)
            r2 = 1
            if (r0 == 0) goto L32
            android.util.LruCache<java.lang.String, java.lang.String> r0 = X.C0MGX.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r1 = r3.storyPictureContent
            r0 = 0
            java.lang.String r1 = X.C0MGX.LIZLLL(r1, r4, r0)
        L14:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1.LIZJ()
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r3.storyPictureContent
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getUrl(r5, r2)
        L22:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = X.C0MGX.LJ(r0, r1)
            return r0
        L27:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r3.storyPictureContent
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getUrl(r5)
            goto L22
        L30:
            r0 = 0
            goto L22
        L32:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = X.C0MGX.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r3.storyPictureContent
            java.lang.String r1 = X.C0MGX.LIZLLL(r0, r4, r2)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI.createUrlModel(com.bytedance.im.core.model.Message, java.lang.String):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    public final void enterShootPageFromSticker(View view, boolean z) {
        Message message = this.message;
        if (message == null) {
            return;
        }
        String strLIZ = C0MZW.LIZ(this.storyPictureContent, z);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1738940vFB.LIZ.LIZ(strLIZ, context, message, this.sessionInfo, this.storyPictureContent, null, "sticker_shoot");
    }

    private final void bindLivePhotoIcon(StoryPictureContent storyPictureContent, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhoto/picture, bindLivePhotoIcon content=");
        sb.append(storyPictureContent);
        sb.append(", needCracking=");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (storyPictureContent != null) {
            if (CommonExtKt.LJJJJJ(storyPictureContent)) {
                if (z) {
                    IMLog.i("livePhoto/picture, bindLivePhotoIcon2");
                    View view = this.livePhotoIcon;
                    if (view != null) {
                        C1707880uR5.LIZLLL(view);
                        return;
                    }
                    return;
                }
                IMLog.i("livePhoto/picture, bindLivePhotoIcon3");
                View view2 = this.livePhotoIcon;
                if (view2 == null) {
                    return;
                }
                C1707880uR5.LJFF(view2);
                return;
            }
            IMLog.i("livePhoto/picture, bindLivePhotoIcon4");
            View view3 = this.livePhotoIcon;
            if (view3 == null) {
                return;
            }
            C1707880uR5.LIZLLL(view3);
        }
    }

    private final void bindWaitCollShootView(Message message, Pair<Integer, Integer> pair) {
        float fDip2Px;
        View view;
        WaitCollShootView waitCollShootView = this.waitCollShootView;
        if (waitCollShootView != null) {
            int iIntValue = pair.getFirst().intValue();
            int iIntValue2 = pair.getSecond().intValue();
            C0MZV c0mzv = this.effectLayout;
            if (c0mzv != null && (view = c0mzv.LIZ) != null && IMExtKt.LJIIIIZZ(view)) {
                fDip2Px = UIUtils.dip2Px(C1740710vI2.LIZJ(), 40.0f);
            } else {
                LinearLayout linearLayout = this.bottomIconLayout;
                if (linearLayout != null && IMExtKt.LJIIIIZZ(linearLayout)) {
                    fDip2Px = UIUtils.dip2Px(C1740710vI2.LIZJ(), 26.0f);
                } else {
                    fDip2Px = 0.0f;
                }
            }
            waitCollShootView.LIZJ(iIntValue, iIntValue2, fDip2Px, message, this.content, true, new ALambdaS897S0100000_13(this, 335));
        }
    }

    private final void loadFrescoWithInlineIfNeed(final FrescoLoadParams frescoLoadParams, String str) {
        String str2;
        if (C1752400vat.LJII(frescoLoadParams)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storyPictureVh, loadFrescoWithInlineIfNeed ");
            sb.append(C405980FpB.LIZ(frescoLoadParams.LIZJ));
            IMLog.i(StringBuilderCache.release(sb));
            C575350Mag.LIZIZ(this.mobInfo, "inline_cache");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        if (str != null && StringsKt__StringsJVMKt.endsWith(str, LiveAudienceAvatarConfig.V1, true)) {
            C575350Mag.LIZIZ(this.mobInfo, "local");
        } else {
            C575360Mah c575360Mah = this.mobInfo;
            if (str == null) {
                str2 = "inline";
            } else {
                str2 = "inline_local";
            }
            C575350Mag.LIZIZ(c575360Mah, str2);
            showInlinePicture();
            frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0vb3
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    final AnimatedDrawable2 animatedDrawable22;
                    GenericDraweeHierarchy hierarchy;
                    final ImageInfo imageInfo = (ImageInfo) obj;
                    SmartImageView smartImageView = this.LIZ.pictureIv;
                    if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
                        hierarchy.setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getItemView().getContext(), R.color.__res_0x7f060040)));
                    }
                    boolean z = animatable instanceof AnimatedDrawable2;
                    if (z && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
                            if (z && (animatedDrawable22 = (AnimatedDrawable2) animatable) != null) {
                                final FrescoLoadParams frescoLoadParams2 = frescoLoadParams;
                                animatedDrawable22.setDrawListener(new InterfaceC1891030zCU() { // from class: X.0vb6
                                    @Override // X.InterfaceC1891030zCU
                                    public final void LIZ(boolean z2, long j, long j2, long j3) {
                                        List<Long> list = ImDropMonitor.LIZ;
                                        long j4 = 1000;
                                        ImDropMonitor.LIZIZ(ActionType.ANIMATION_DRAW, j * j4 * j4, j4 * j2 * j4, new ALambdaS311S0300000_37(frescoLoadParams2, animatedDrawable22, imageInfo, 29));
                                    }
                                });
                            } else {
                                return;
                            }
                        }
                        if (ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dismissTask onSet2 ");
                            sb2.append(this.LIZ.scrollTask);
                            IMLog.i("storyPictureVh", StringBuilderCache.release(sb2));
                            ChatRoomScrollTaskServiceLogic scrollService = this.LIZ.getScrollService();
                            if (scrollService != null) {
                                scrollService.LJIIZILJ(this.LIZ.scrollTask);
                            }
                            this.LIZ.scrollTask = C1752610vbE.LIZ(animatedDrawable2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("commit onSet2 ");
                            sb3.append(this.LIZ.scrollTask);
                            sb3.append(' ');
                            sb3.append(this);
                            IMLog.i("storyPictureVh", StringBuilderCache.release(sb3));
                            ChatRoomScrollTaskServiceLogic scrollService2 = this.LIZ.getScrollService();
                            if (scrollService2 != null) {
                                scrollService2.LJIILLIIL(this.LIZ.scrollTask);
                            }
                        }
                    }
                }
            });
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("storyPictureVh, loadFrescoWithInlineIfNeed2 ");
        sb2.append(C405980FpB.LIZ(frescoLoadParams.LIZJ));
        IMLog.i(StringBuilderCache.release(sb2));
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    private final void setContentSize(SmartImageView smartImageView, Pair<Integer, Integer> pair) {
        ViewGroup.LayoutParams layoutParams;
        if (smartImageView == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryPictureViewHolder, setContentSize width=");
        sb.append(pair.getFirst().intValue());
        sb.append(" height=");
        sb.append(pair.getSecond().intValue());
        IMLog.i(StringBuilderCache.release(sb));
        SmartImageView smartImageView2 = this.pictureIv;
        if (smartImageView2 != null && (layoutParams = smartImageView2.getLayoutParams()) != null) {
            layoutParams.width = pair.getFirst().intValue();
            layoutParams.height = pair.getSecond().intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        }
    }

    private final void updateTextViewColorByWallpaperBg(TextView textView, Function1<? super Integer, Unit> function1) {
        String conversationId;
        Boolean boolValueOf;
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        SessionInfo sessionInfo2 = this.sessionInfo;
        if (sessionInfo2 != null) {
            boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
        } else {
            boolValueOf = null;
        }
        if (C1722330uoO.LIZ(boolValueOf, conversationId)) {
            C1722330uoO.LJII(textView, Boolean.valueOf(C1722330uoO.LIZ), null);
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060198);
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
    }

    private final void bindCrackedView(Message message, long j) throws Resources.NotFoundException {
        GenericDraweeHierarchy hierarchy;
        float dimension;
        IMLog.i("storyPictureVh, bindCrackedView");
        Resources resources = C1740710vI2.LIZJ().getResources();
        SmartImageView smartImageView = this.pictureIv;
        if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
            if (ABIMExperienceOptPart1.LJFF()) {
                dimension = ABIMExperienceOptPart1.LJIIL();
            } else {
                dimension = resources.getDimension(R.dimen.__res_0x7f070641);
            }
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(dimension));
        }
        C575350Mag.LIZ(this.mobInfo, "cracked");
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.pictureIv);
        frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER;
        frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
        frescoLoadParams.LJI = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070653);
        frescoLoadParams.LJFF = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070654);
        frescoLoadParams.setCallerId(generateCallerId());
        boolean z = false;
        frescoLoadParams.setFrescoDisplayListener(completeFrescoListener(message, false));
        C575350Mag.LIZIZ(this.mobInfo, "");
        ImFrescoHelper.loadFresco(frescoLoadParams);
        setClickListener();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LIZIZ()) {
            z = true;
        }
        C1854550yFe.LJZ(j, "encrypted_image", z);
    }

    private final void bindMessageTipsTv(boolean z, Message message) {
        long jLongValue;
        String strLIZ;
        ViewGroup.LayoutParams layoutParams;
        Long createTimestampLong;
        StoryPictureContent storyPictureContent = this.content;
        if (storyPictureContent != null && (createTimestampLong = storyPictureContent.getCreateTimestampLong()) != null) {
            jLongValue = createTimestampLong.longValue();
        } else {
            jLongValue = -1;
        }
        int iLJII = 0;
        if (LightCameraInteractiveHelper.LJII(message)) {
            TextView textView = this.messageTipsTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
            setMessageTipLayoutParams();
            if (z) {
                TextView textView2 = this.messageTipsTv;
                if (textView2 != null) {
                    textView2.setText(C0FEA.LIZ(R.string.__res_0x7f11439b));
                }
            } else {
                TextView textView3 = this.messageTipsTv;
                if (textView3 != null) {
                    textView3.setText(C0FEA.LIZ(R.string.__res_0x7f11439a));
                }
            }
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
            updateTextViewColorByWallpaperBg$default(this, this.messageTipsTv, null, 2, null);
        } else if (C0MZA.LIZ() && jLongValue > 0) {
            TextView textView4 = this.messageTipsTv;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            setMessageTipLayoutParams();
            TextView textView5 = this.messageTipsTv;
            if (textView5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0FEA.LIZ(R.string.__res_0x7f11443b));
                sb.append(C0FEA.LIZIZ(R.string.__res_0x7f114d31, TimeUtils.getOnlyYear(jLongValue * 1000)));
                textView5.setText(StringBuilderCache.release(sb));
            }
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
            updateTextViewColorByWallpaperBg$default(this, this.messageTipsTv, null, 2, null);
        } else {
            StateHelper stateHelper = StateHelper.LIZ;
            Message message2 = this.message;
            SessionInfo sessionInfo = this.sessionInfo;
            stateHelper.getClass();
            if (StateHelper.LJIIL(message2, sessionInfo)) {
                TextView textView6 = this.messageTipsTv;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
                setMessageTipLayoutParams();
                TextView textView7 = this.messageTipsTv;
                if (textView7 != null) {
                    if (z) {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f114847);
                    } else {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f114848);
                    }
                    textView7.setText(strLIZ);
                }
                iLJII = DuxUnitExtensionKt.LJII(4.0f);
                updateTextViewColorByWallpaperBg$default(this, this.messageTipsTv, null, 2, null);
            } else {
                TextView textView8 = this.messageTipsTv;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
            }
        }
        FrameLayout frameLayout = this.contentLayout;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null && (layoutParams instanceof ConstraintLayout.LayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iLJII;
            FrameLayout frameLayout2 = this.contentLayout;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((StoryPictureState) c05i4, i, (List<? extends Object>) list);
    }

    private final void bindMergedXML(Message message, int i, List<? extends Object> list) {
        C579630Mha c579630Mha = this.progressIcon;
        if (c579630Mha != null) {
            c579630Mha.LIZ(message);
        }
        C1703080uJL c1703080uJL = this.textReceiveInvalidViewHolder;
        if (c1703080uJL != null) {
            c1703080uJL.LIZ(getItemView(), message, this.content, this.sessionInfo, true);
        }
    }

    private final String getTag(Message message, boolean z, boolean z2) {
        String str;
        String str2;
        StoryPictureContent storyPictureContent = this.storyPictureContent;
        boolean z3 = false;
        if (storyPictureContent != null && storyPictureContent.getType() == 2703) {
            z3 = true;
        }
        StringBuilder sb = new StringBuilder(message.getUuid());
        if (z2) {
            str = "_hasLocal=1";
        } else {
            str = "_hasLocal=0";
        }
        sb.append(str);
        if (z3) {
            if (z) {
                str2 = "_originGif=1";
            } else {
                str2 = "_originGif=0";
            }
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void mobReuseInfo(boolean z, boolean z2, boolean z3) {
        if (((Number) StoryPictureViewHolderMobFrequencySetting.LIZ.getValue()).intValue() > 0 && System.currentTimeMillis() % ((Number) r1.getValue()).intValue() == 0) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJI(Boolean.valueOf(z), "is_reused");
            c1849320y7D.LJI(Boolean.valueOf(z2), "is_skipped");
            c1849320y7D.LJI(Boolean.valueOf(z3), "is_reset");
            c1849320y7D.LJIL(this.reuseCount, "reused_count");
            C1866710yZG.LJFF("story_picture_view_holder_reuse_info", c1849320y7D.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(StoryPictureState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        Object objCreateFailure;
        Pair<Integer, Integer> measureSize;
        PointF pointF;
        SmartImageView smartImageView;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        ScalingUtils.ScaleType scaleType;
        GenericDraweeHierarchy hierarchy3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.message = state.getMessage();
        this.sessionInfo = state.getSessionInfo();
        this.content = state.getContent();
        Message message = this.message;
        if (message == null) {
            return;
        }
        this.mobInfo = C575350Mag.LIZLLL(true);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LIZIZ()) {
            z = true;
            bindSender(message);
        } else {
            z = false;
            bindReceiver(message);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyPictureVh, bindCommon, pos = ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        this.reuseCount++;
        CircleProgressTextView circleProgressTextView = this.progressIv;
        if (circleProgressTextView != null) {
            circleProgressTextView.setVisibility(8);
        }
        StoryPictureContent content = state.getContent();
        this.storyPictureContent = content;
        boolean z3 = !C580980Mjl.LIZ(message, content);
        if (!CommonExtKt.LJJJLL(message) && !z3) {
            z2 = false;
        } else {
            z2 = true;
            if (z3) {
                C580980Mjl.LIZLLL(message);
            }
        }
        Context context = getItemView().getContext();
        StoryPictureContent storyPictureContent = this.content;
        Object obj = null;
        try {
            if (storyPictureContent instanceof StoryPictureContent) {
                if (!C0MZZ.LIZLLL(message, storyPictureContent, false) && ABIMExperienceOptPart1.LJIIIIZZ()) {
                    objCreateFailure = CoverSizeHelper.LIZJ(context, message, storyPictureContent);
                } else {
                    objCreateFailure = CoverSizeHelper.LIZ(context, message, storyPictureContent);
                }
            } else if (storyPictureContent instanceof StoryVideoContent) {
                if (!C0MZZ.LIZLLL(message, storyPictureContent, false) && ABIMExperienceOptPart1.LJIIIIZZ()) {
                    objCreateFailure = CoverSizeHelper.LIZLLL(context, message, (StoryVideoContent) storyPictureContent);
                } else {
                    objCreateFailure = CoverSizeHelper.LIZIZ(context, message, (StoryVideoContent) storyPictureContent);
                }
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.storypicture.StoryPictureCellUI", "obista1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C0MZH c0mzh = (C0MZH) obj;
        this.currentSizeConfig = c0mzh;
        if (c0mzh != null) {
            measureSize = new Pair<>(Integer.valueOf(c0mzh.LIZ), Integer.valueOf(c0mzh.LIZIZ));
        } else {
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            measureSize = getMeasureSize(context2, z2);
        }
        setContentSize(this.pictureIv, measureSize);
        setRoundingParams(this.pictureIv);
        setLongCoverIconVisibility();
        setSharedAlbumIcon();
        SmartImageView smartImageView2 = this.pictureIv;
        if (smartImageView2 != null && (hierarchy2 = smartImageView2.getHierarchy()) != null) {
            if (c0mzh == null || (scaleType = c0mzh.LIZLLL) == null) {
                String str = LongPictureLoadUtil.LIZ;
                if (LongPictureLoadUtil.LJIIIZ(this.content)) {
                    if (LongPictureLoadUtil.LJIIIIZZ(this.content)) {
                        scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                    } else {
                        SmartImageView smartImageView3 = this.pictureIv;
                        if (smartImageView3 != null && (hierarchy3 = smartImageView3.getHierarchy()) != null) {
                            hierarchy3.setActualImageFocusPoint(new PointF(0.5f, 0.0f));
                        }
                        scaleType = ScalingUtils.ScaleType.FOCUS_CROP;
                    }
                } else {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                }
            }
            hierarchy2.setActualImageScaleType(scaleType);
        }
        if (c0mzh != null && (pointF = c0mzh.LJ) != null && (smartImageView = this.pictureIv) != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setActualImageFocusPoint(pointF);
        }
        updateWallpaperMask(message);
        ImageView imageView = this.storyUnPlayableImage;
        if (imageView != null) {
            C1707880uR5.LIZLLL(imageView);
        }
        boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
        boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
        C575360Mah c575360Mah = this.mobInfo;
        if (c575360Mah != null) {
            c575360Mah.LJI = SystemClock.elapsedRealtimeNanos();
            c575360Mah.LIZIZ = z;
        }
        if (z2) {
            bindCrackedView(message, message.getConversationShortId());
        } else if (!C574620MYv.LIZJ(message, false)) {
            bindInvalidView();
        } else {
            bindNormal(message, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache, c0mzh);
        }
        C575360Mah c575360Mah2 = this.mobInfo;
        if (c575360Mah2 != null) {
            c575360Mah2.LJIILIIL = SystemClock.elapsedRealtimeNanos();
        }
        setTouchBg();
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null && cellInteractLIZ2.LIZIZ()) {
            LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
            String uuid = message.getUuid();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
            C1744800vOd c1744800vOdLIZ = C1727060uw1.LIZ(uuid);
            if (c1744800vOdLIZ.LIZIZ == null) {
                c1744800vOdLIZ.LIZ(Long.valueOf(System.currentTimeMillis()));
            }
        }
        bindMergedXML(message, i, payloads);
        bindSameStyleBtn(message);
        bindLivePhotoIcon(this.content, z2);
        bindMicroGameBottomIcon(this.content);
        bindWaitCollShootView(message, measureSize);
        C575360Mah c575360Mah3 = this.mobInfo;
        if (c575360Mah3 != null) {
            c575360Mah3.LIZLLL = SystemClock.elapsedRealtimeNanos();
            NoticeSessionUtilsKt.LIZJ("StoryPicBindMob", new ALambdaS844S0100000_13(c575360Mah3, 386), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0073 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df A[PHI: r17
      0x00df: PHI (r17v1 boolean) = (r17v0 boolean), (r17v3 boolean) binds: [B:51:0x00db, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindNormal(com.bytedance.im.core.model.Message r30, boolean r31, boolean r32, X.C0MZH r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI.bindNormal(com.bytedance.im.core.model.Message, boolean, boolean, X.0MZH):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateTextViewColorByWallpaperBg$default(StoryPictureCellUI storyPictureCellUI, TextView textView, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            storyPictureCellUI.updateTextViewColorByWallpaperBg(textView, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateTextViewColorByWallpaperBg");
    }

    private final void setLazyGifClickListener(final Message message, final StoryPictureContent storyPictureContent, final EncryptUrlModel encryptUrlModel, final boolean z, final boolean z2, final boolean z3) {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MF0
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                C0MXR<?> c0mxr;
                String str;
                C577040MdP c577040MdP;
                List<C1746200vQt> listLJIIJJI;
                C1746200vQt c1746200vQt;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                CellInteract cellInteractLIZ = this.a.getMHolderContext().LIZ();
                UrlModel urlModel = null;
                if (cellInteractLIZ != null) {
                    c0mxr = cellInteractLIZ.b;
                } else {
                    c0mxr = null;
                }
                if ((c0mxr instanceof C0MKM) && (c577040MdP = (C577040MdP) c0mxr) != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                    urlModel = c1746200vQt.LIZ;
                }
                StoryPictureCellUI storyPictureCellUI = this.a;
                Message message2 = message;
                StoryPictureContent storyPictureContent2 = storyPictureContent;
                EncryptUrlModel encryptUrlModel2 = encryptUrlModel;
                boolean z4 = z;
                if (ImAbChatRoomScrollOptimizeV1.LIZJ()) {
                    str = "medium";
                } else {
                    str = "";
                }
                storyPictureCellUI.loadPicture(message2, storyPictureContent2, encryptUrlModel2, z4, str, true, ImFrescoHelper.LJJII(urlModel, z2, z3), null, new C04B0(), true);
                InterfaceC581950MlK mHolderContext = this.a.getMHolderContext();
                final StoryPictureCellUI storyPictureCellUI2 = this.a;
                mHolderContext.LIZLLL(new C0MFH() { // from class: X.0MF1
                    @Override // X.C0MFH
                    public final void LJI(View view2, SessionInfo sessionInfo2) {
                        List<Message> listEmptyList;
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
                        Message message3 = storyPictureCellUI2.getMessage();
                        if (message3 != null && CommonExtKt.LJJJLL(message3)) {
                            return;
                        }
                        storyPictureCellUI2.getStoryPictureContent();
                        Message message4 = storyPictureCellUI2.getMessage();
                        AdapterController<Message> adapterController = storyPictureCellUI2.getAdapterController();
                        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        AbstractC1714740uc9 messageModel = storyPictureCellUI2.getMessageModel();
                        boolean z5 = storyPictureCellUI2.getItemView().getContext() instanceof FragmentActivity;
                        storyPictureCellUI2.getAdapterController();
                        C1732430v4g.LJIIIIZZ(message4, view2, false, listEmptyList, messageModel, sessionInfo2);
                    }
                });
            }
        });
    }

    public static /* synthetic */ String getTag$default(StoryPictureCellUI storyPictureCellUI, Message message, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = C0MGX.LJI(message, null, false, 6);
            }
            return storyPictureCellUI.getTag(message, z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTag");
    }

    public final void loadPicture(final Message message, final StoryPictureContent storyPictureContent, final EncryptUrlModel encryptUrlModel, boolean z, final String str, final boolean z2, final String str2, Drawable drawable, Drawable drawable2, boolean z3) {
        C0MXR<?> c0mxr;
        C1746200vQt c1746200vQt;
        Bitmap.Config config;
        boolean z4;
        ScalingUtils.ScaleType scaleType;
        C577040MdP c577040MdP;
        List<C1746200vQt> listLJIIJJI;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        IMLog.i("storyPictureVh, loadPicture");
        if (!z) {
            IMLog.i("storyPictureVh, loadPicture1");
            if (encryptUrlModel == null) {
                IMLog.i("storyPictureVh, loadPicture2");
                IMLog.LIZJ("encryptUrlModel null");
                resetPic();
                return;
            } else {
                showInlinePicture();
                C575360Mah c575360Mah = this.mobInfo;
                if (c575360Mah != null) {
                    c575360Mah.LJFF = true;
                }
                encryptUrlModel.fetchUrlList(str, new InterfaceC558320LoJ() { // from class: X.0Mac
                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed fetching url_list! oid = ");
                        sb.append(encryptUrlModel.getOid());
                        sb.append(", size: ");
                        sb.append(str);
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        IMLog.i("storyPictureVh, loadPicture5");
                        final StoryPictureCellUI storyPictureCellUI = this;
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0Mai
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                storyPictureCellUI.resetPic();
                            }
                        });
                    }

                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IMLog.i("storyPictureVh, loadPicture3");
                        StoryPictureContent storyPictureContent2 = storyPictureContent;
                        if (storyPictureContent2 == null) {
                            IMLog.i("storyPictureVh, loadPicture4");
                            IMLog.LIZJ("content null");
                            this.resetPic();
                        } else {
                            StoryPictureCellUI.loadPicture$default(this, message, storyPictureContent2, encryptUrlModel, true, str, z2, str2, null, null, true, 384, null);
                            message.updateContent(storyPictureContent);
                            Message message2 = message;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            C1736770vBg.LJJIFFI(message2, UpdateMessageParam.LJIIJ);
                        }
                    }
                });
                IMLog.i("storyPictureVh, loadPicture6");
                return;
            }
        }
        C575350Mag.LIZJ(this.mobInfo, str);
        SmartImageView smartImageView = this.pictureIv;
        if (smartImageView != null && (hierarchy2 = smartImageView.getHierarchy()) != null) {
            hierarchy2.setOverlayImage(drawable);
        }
        SmartImageView smartImageView2 = this.pictureIv;
        if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
            hierarchy.setProgressBarImage(drawable2);
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.pictureIv);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setUrlModel(createUrlModel(message, str));
        this.currentUrlModel = frescoLoadParams.LIZJ;
        frescoLoadParams.setCallerId(generateCallerId());
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if ((c0mxr instanceof C0MKM) && (c577040MdP = (C577040MdP) c0mxr) != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        } else {
            c1746200vQt = null;
        }
        if (storyPictureContent != null && !ImLongCoverRatioExperiment.LIZ(storyPictureContent.getWidth(), storyPictureContent.getHeight())) {
            C575410Mam.LIZ(this.pictureIv, frescoLoadParams, c1746200vQt);
        }
        String str3 = LongPictureLoadUtil.LIZ;
        if (LongPictureLoadUtil.LJIIIZ(storyPictureContent)) {
            C0MZH c0mzh = this.currentSizeConfig;
            if (c0mzh == null || (scaleType = c0mzh.LIZLLL) == null) {
                if (LongPictureLoadUtil.LJIIIIZZ(storyPictureContent)) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else {
                    scaleType = ScalingUtils.ScaleType.FOCUS_CROP;
                }
            }
            frescoLoadParams.LJJIJIIJIL = scaleType;
            frescoLoadParams.LJII = 10240.0f;
            C575410Mam.LIZ(this.pictureIv, frescoLoadParams, c1746200vQt);
        }
        if (z2) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        frescoLoadParams.setConfig(config);
        if (z2 && !ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        frescoLoadParams.setAutoPlayAnimations(z4);
        frescoLoadParams.setFrescoDisplayListener(completeFrescoListener(message, z2));
        frescoLoadParams.LJIIL = completeLightenListener(message, z2);
        if (!TextUtils.isEmpty(str2)) {
            IMLog.i("storyPictureVh, loadPicture7");
            frescoLoadParams.setLowUrl(str2);
            if (!z3 && c1746200vQt != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("storyPictureVh, loadPicture8, ");
                sb.append(C405980FpB.LIZ(c1746200vQt.LIZ));
                IMLog.i(StringBuilderCache.release(sb));
                C575350Mag.LIZIZ(this.mobInfo, "lowUrl_preload");
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.pictureIv, frescoLoadParams, null, null, false);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storyPictureVh, loadPicture9, ");
            sb2.append(C405980FpB.LIZ(frescoLoadParams.LIZJ));
            sb2.append('}');
            IMLog.i(StringBuilderCache.release(sb2));
            C575350Mag.LIZIZ(this.mobInfo, "lowUrl");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        IMLog.i("storyPictureVh, loadPicture10");
        LruCache<String, String> lruCache = C0MGX.LIZ;
        String strLIZLLL = C0MGX.LIZLLL(storyPictureContent, message, true);
        String strLIZ = C0MGX.LIZ(strLIZLLL);
        if (!TextUtils.isEmpty(strLIZ)) {
            frescoLoadParams.setLowUrl(strLIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("storyPictureVh, loadPicture11 param.lowWidth ");
            sb3.append(frescoLoadParams.LJIILL);
            sb3.append(" param.lowHeight ");
            sb3.append(frescoLoadParams.LJIILLIIL);
            IMLog.i(StringBuilderCache.release(sb3));
            MediaHelper.INSTANCE.getClass();
            if (MediaHelper.LIZIZ > 0 && MediaHelper.LIZJ > 0) {
                frescoLoadParams.LJIILL = MediaHelper.LIZIZ;
                frescoLoadParams.LJIILLIIL = MediaHelper.LIZJ;
            }
            IMLog.i("storyPictureVh, loadPicture11");
            loadFrescoWithInlineIfNeed(frescoLoadParams, strLIZLLL);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("storyPictureVh, loadPicture14 param.lowWidth ");
        sb4.append(frescoLoadParams.LJIILL);
        sb4.append(" param.lowHeight ");
        sb4.append(frescoLoadParams.LJIILLIIL);
        IMLog.i(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("storyPictureVh, loadPicture14 lastWidth ");
        MediaHelper.INSTANCE.getClass();
        sb5.append(MediaHelper.LIZIZ);
        sb5.append(" lastHeight ");
        sb5.append(MediaHelper.LIZJ);
        IMLog.i(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("storyPictureVh, loadPicture14 param.width ");
        sb6.append(frescoLoadParams.LJFF);
        sb6.append(" height ");
        sb6.append(frescoLoadParams.LJI);
        IMLog.i(StringBuilderCache.release(sb6));
        IMLog.i("storyPictureVh, loadPicture14");
        loadFrescoWithInlineIfNeed(frescoLoadParams, null);
    }

    public static /* synthetic */ void loadPicture$default(StoryPictureCellUI storyPictureCellUI, Message message, StoryPictureContent storyPictureContent, EncryptUrlModel encryptUrlModel, boolean z, String str, boolean z2, String str2, Drawable drawable, Drawable drawable2, boolean z3, int i, Object obj) {
        boolean z4 = z3;
        Drawable drawable3 = drawable;
        if (obj == null) {
            Drawable drawable4 = null;
            if ((i & 128) != 0) {
                drawable3 = null;
            }
            if ((i & 256) == 0) {
                drawable4 = drawable2;
            }
            if ((i & 512) != 0) {
                z4 = false;
            }
            storyPictureCellUI.loadPicture(message, storyPictureContent, encryptUrlModel, z, str, z2, str2, drawable3, drawable4, z4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadPicture");
    }
}
