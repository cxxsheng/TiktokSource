package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MGX;
import X.C0MS6;
import X.C0MZ8;
import X.C0MZI;
import X.C1435805cv;
import X.C1703080uJL;
import X.C1707880uR5;
import X.C1722340uoP;
import X.C1732430v4g;
import X.C1740710vI2;
import X.C1745440vPf;
import X.C1754270vdu;
import X.C1900090zR6;
import X.C2143108La;
import X.C2234501CQz;
import X.InterfaceC558320LoJ;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryGroupPFPVideoCellUI extends AbsCellUI<StoryGroupPFPVideoState> {
    public AdapterController<Message> adapterController;
    public CircleOptions circleOptions;
    public Message currentMessage;
    public DmtTextView expireTimeId;
    public DmtTextView expireTimeTv;
    public boolean isChanged;
    public DuxTextView joinCountText;
    public AbstractC1714740uc9 messageModel;
    public View myWallPaperMask;
    public SmartImageView pictureIv;
    public FrameLayout pictureView;
    public View playIconView;
    public ExchangeVideoContent storyVideoContent;
    public C1722340uoP textDyDrawableBg;
    public C1703080uJL textReceiveInvalidViewHolder;
    public DmtTextView waitChangeText;
    public LinearLayout waitChangeView;
    public final int msgContentRoundedRadius = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
    public int currentMsgPosition = -1;
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    public final String getCallerId() {
        Message msg;
        StoryGroupPFPVideoState mState = getMState();
        if (mState != null && (msg = mState.getMsg()) != null && msg.isSelf()) {
            return "IMPictureSend";
        }
        return "IMPictureRecv";
    }

    private final void measureContentSize() {
        GenericDraweeHierarchy hierarchy;
        int i = this.msgContentRoundedRadius;
        RoundingParams roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(i, i, i, i);
        roundingParamsFromCornersRadii.setBorderWidth(UIUtils.dip2Px(C1740710vI2.LIZJ(), 0.5f));
        roundingParamsFromCornersRadii.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0600f2));
        SmartImageView smartImageView = this.pictureIv;
        if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(roundingParamsFromCornersRadii);
        }
    }

    private final boolean shouldShowReportWarningIcon() {
        Context context;
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        Message message = this.currentMessage;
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

    private final void updateWallpaperMask() {
        boolean z;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null && cellInteractLIZ2.isWallpaperFinalSet()) {
                z = true;
            } else {
                z = false;
            }
            if (cellInteractLIZ.LJII(z)) {
                View view = this.myWallPaperMask;
                if (view != null) {
                    C1707880uR5.LJFF(view);
                    return;
                }
                return;
            }
        }
        View view2 = this.myWallPaperMask;
        if (view2 == null) {
            return;
        }
        C1707880uR5.LIZLLL(view2);
    }

    public final void setOnClickListener() {
        this.alphaAnimTouchHandle.LJIIJ(this.pictureView);
        FrameLayout frameLayout = this.pictureView;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS43S0100000_6(this, 495));
        }
        FrameLayout frameLayout2 = this.pictureView;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout2, new View.OnLongClickListener() { // from class: X.0BDV
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C0BDV.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C0BDV c0bdv, View view) {
                    boolean zLJJJJJ;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c0bdv.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoCellUI$setOnClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_changevideo_storygrouppfpvideo_StoryGroupPFPVideoCellUI$setOnClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    CellInteract cellInteractLIZ = c0bdv.a.getMHolderContext().LIZ();
                    if (cellInteractLIZ != null) {
                        Intrinsics.checkNotNull(view);
                        zLJJJJJ = cellInteractLIZ.LJJJJJ(view);
                    } else {
                        zLJJJJJ = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zLJJJJJ);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    private final void bindChangePictureView() {
        int i = C0MZI.LIZ;
        Pair pairLIZIZ = C0MZI.LIZIZ(this.storyVideoContent);
        C0MZI.LJ(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), this.pictureView);
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        this.isChanged = GroupPFPHelper.LJIIIIZZ(this.currentMessage);
        LinearLayout linearLayout = this.waitChangeView;
        int i2 = 8;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        FrameLayout frameLayout = this.pictureView;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        DmtTextView dmtTextView = this.expireTimeTv;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.expireTimeId;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        StoryGroupPFPVideoState mState = getMState();
        if (mState != null && mState.isSender()) {
            if (!this.isChanged) {
                LinearLayout linearLayout2 = this.waitChangeView;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                DmtTextView dmtTextView3 = this.waitChangeText;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(getItemView().getContext().getString(R.string.__res_0x7f113c54));
                }
            }
            DuxTextView duxTextView = this.joinCountText;
            if (duxTextView != null) {
                C1707880uR5.LIZLLL(duxTextView);
            }
        } else if (!this.isChanged) {
            LinearLayout linearLayout3 = this.waitChangeView;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            DmtTextView dmtTextView4 = this.waitChangeText;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(getItemView().getContext().getString(R.string.__res_0x7f113c53));
            }
            int iLJI = GroupPFPHelper.LJI(this.currentMessage);
            if (iLJI >= 2) {
                DuxTextView duxTextView2 = this.joinCountText;
                if (duxTextView2 != null) {
                    duxTextView2.setText(CommonExtKt.LJIIL(R.string.__res_0x7f114629, Integer.valueOf(iLJI)));
                }
                DuxTextView duxTextView3 = this.joinCountText;
                if (duxTextView3 != null) {
                    C1707880uR5.LJFF(duxTextView3);
                }
            } else {
                DuxTextView duxTextView4 = this.joinCountText;
                if (duxTextView4 != null) {
                    C1707880uR5.LIZLLL(duxTextView4);
                }
            }
        } else {
            DuxTextView duxTextView5 = this.joinCountText;
            if (duxTextView5 != null) {
                C1707880uR5.LIZLLL(duxTextView5);
            }
        }
        View view = this.playIconView;
        if (view != null) {
            if (this.isChanged) {
                i2 = 0;
            }
            view.setVisibility(i2);
        }
    }

    private final void loadCracked() {
        GenericDraweeHierarchy hierarchy;
        boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
        boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
        Resources resources = C1740710vI2.LIZJ().getResources();
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(R.drawable.im_bg_story_cover_border_ui_opt);
        }
        SmartImageView smartImageView = this.pictureIv;
        if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setBackgroundImage(resources.getDrawable(R.color.BGInput));
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(resources.getDimensionPixelSize(R.dimen.__res_0x7f070641)));
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.pictureIv);
        frescoLoadParams.setUsePrivate(zUserFrescoImPrivateCache);
        frescoLoadParams.setUseEncrypt(zUserFrescoImEncryptCache);
        frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
        frescoLoadParams.LJI = (int) resources.getDimension(R.dimen.__res_0x7f070653);
        frescoLoadParams.LJFF = (int) resources.getDimension(R.dimen.__res_0x7f070654);
        frescoLoadParams.setCallerId(getCallerId());
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040));
        setupPictureRoundCorner(frescoLoadParams);
        frescoLoadParams.setAutoPlayAnimations(true);
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    private final void setupPictureRoundCorner(FrescoLoadParams frescoLoadParams) {
        C2143108La.LIZ(0.0f, this.pictureIv, false);
        frescoLoadParams.LJJ = this.circleOptions;
    }

    public final void goPFPDetail(View view) {
        String string;
        List<Message> listEmptyList;
        Message message = this.currentMessage;
        SessionInfo sessionInfo = null;
        if (message != null) {
            string = Long.valueOf(message.getMsgId()).toString();
        } else {
            string = null;
        }
        AbstractC1714740uc9 abstractC1714740uc9 = this.messageModel;
        StoryGroupPFPVideoState mState = getMState();
        if (mState != null) {
            sessionInfo = mState.getSessionInfo();
        }
        AdapterController<Message> adapterController = this.adapterController;
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1732430v4g.LJ(view, message, string, true, abstractC1714740uc9, sessionInfo, listEmptyList, null);
    }

    private final String getLocalPath(Message message) {
        StoryGroupPFPVideoState mState;
        String localPoster = null;
        if (message != null && (mState = getMState()) != null && mState.isSender()) {
            ExchangeVideoContent exchangeVideoContent = this.storyVideoContent;
            if (exchangeVideoContent != null) {
                localPoster = exchangeVideoContent.getLocalPoster();
            }
            List<Attachment> attachments = message.getAttachments();
            if (!CollectionUtils.isEmpty(attachments)) {
                String localPath = attachments.get(0).getLocalPath();
                if (C1900090zR6.LJIILL(localPath)) {
                    if (FileUtils.exists(localPath)) {
                        return localPath;
                    }
                } else if (!TextUtils.isEmpty(localPath) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(localPath))) {
                    return localPath;
                }
            }
        }
        return localPoster;
    }

    public final void loadPicture(UrlModel urlModel) {
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.pictureIv);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setCallerId(getCallerId());
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        Message message = this.currentMessage;
        if (message != null) {
            frescoLoadParams.setPostprocessor(C0MS6.LIZ(message, this.isChanged));
        }
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040));
        setupPictureRoundCorner(frescoLoadParams);
        frescoLoadParams.setAutoPlayAnimations(true);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        Intrinsics.checkNotNullExpressionValue(getItemView().getContext(), "getContext(...)");
        builderNewBuilder.LIZIZ = ZoomUtils.LJ(r3, 0.5d);
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0600f2);
        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070641));
        this.circleOptions = builderNewBuilder.build();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.d0e);
        if (frameLayout != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ZoomUtils.LJIIIZ(context)) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Context context2 = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.width = ZoomUtils.LJI(context2, 148);
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                Context context3 = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                layoutParams2.height = ZoomUtils.LJI(context3, 148);
                frameLayout.requestLayout();
            }
        } else {
            frameLayout = null;
        }
        this.pictureView = frameLayout;
        this.pictureIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.tc8);
        this.playIconView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.nl__res_0x7f0a5b6a);
        this.waitChangeView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._47t_res_0x7f0aca00);
        this.waitChangeText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._470_res_0x7f0aca07);
        this.expireTimeTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.h3g);
        this.expireTimeId = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.h3f);
        this.joinCountText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.nu6);
        this.myWallPaperMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._47__res_0x7f0aca14);
        View contentView = getMHolderContext().getContentView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片,");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(contentView, StringBuilderCache.release(sb));
        DmtTextView dmtTextView = this.waitChangeText;
        if (dmtTextView != null) {
            dmtTextView.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        this.messageModel = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "message_model");
        this.adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "DelegateAdapter");
        this.textDyDrawableBg = new C1722340uoP(getMHolderContext().getRecyclerView(), getItemView(), this.expireTimeId);
    }

    public final UrlModel createUrlModel(Message message, String str) {
        UrlModel displayPoster;
        ExchangeVideoContent exchangeVideoContent = this.storyVideoContent;
        if (exchangeVideoContent != null) {
            displayPoster = exchangeVideoContent.getDisplayPoster(str);
        } else {
            displayPoster = null;
        }
        return C0MGX.LJ(displayPoster, getLocalPath(message));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d199a, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBeforeBind(C05I4 c05i4, int i, List list) {
        onBeforeBind((StoryGroupPFPVideoState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StoryGroupPFPVideoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBeforeBind(StoryGroupPFPVideoState state, int i, List<? extends Object> payloads) {
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBeforeBind((StoryGroupPFPVideoCellUI) state, i, payloads);
        View contentView = getMHolderContext().getContentView();
        if ((contentView instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) contentView) != null) {
            fixWidthFrameLayout.setNoWidthLimit(true);
        }
    }

    public void onBindState(final StoryGroupPFPVideoState state, int i, List<? extends Object> payloads) {
        boolean z;
        final EncryptUrlModel poster;
        boolean z2;
        Map<String, String> localExt;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        CellInteract cellInteractLIZ;
        LikePanelCellLogic likePanelCellLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMsgPosition = i;
        this.currentMessage = state.getMsg();
        this.storyVideoContent = state.getContent();
        Message msg = state.getMsg();
        if (msg != null && CommonExtKt.LJJJLL(msg)) {
            z = true;
        } else {
            z = false;
        }
        setOnClickListener();
        updateWallpaperMask();
        bindChangePictureView();
        measureContentSize();
        if (z) {
            loadCracked();
        } else {
            SmartImageView smartImageView = this.pictureIv;
            String str = null;
            if (smartImageView != null && (hierarchy2 = smartImageView.getHierarchy()) != null) {
                hierarchy2.setOverlayImage(null);
            }
            SmartImageView smartImageView2 = this.pictureIv;
            if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
                hierarchy.setProgressBarImage((Drawable) null);
            }
            ExchangeVideoContent exchangeVideoContent = this.storyVideoContent;
            if (exchangeVideoContent != null) {
                poster = exchangeVideoContent.getPoster();
            } else {
                poster = null;
            }
            if (poster != null && poster.hasUrlList("medium")) {
                z2 = true;
            } else {
                z2 = false;
            }
            Message msg2 = state.getMsg();
            if ((msg2 == null || !C0MGX.LJI(msg2, null, false, 6)) && !z2) {
                if (poster != null) {
                    poster.fetchUrlList("medium", new InterfaceC558320LoJ() { // from class: X.0MSC
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StoryGroupPFPVideoCellUI storyGroupPFPVideoCellUI = this.LIZ;
                            ExchangeVideoContent exchangeVideoContent2 = storyGroupPFPVideoCellUI.storyVideoContent;
                            if (exchangeVideoContent2 != null) {
                                StoryGroupPFPVideoState storyGroupPFPVideoState = state;
                                storyGroupPFPVideoCellUI.loadPicture(storyGroupPFPVideoCellUI.createUrlModel(storyGroupPFPVideoState.getMsg(), "medium"));
                                Message msg3 = storyGroupPFPVideoState.getMsg();
                                if (msg3 != null) {
                                    msg3.updateContent(exchangeVideoContent2);
                                    Message msg4 = storyGroupPFPVideoState.getMsg();
                                    UpdateMessageParam.LJIIIIZZ.getClass();
                                    C1736770vBg.LJJIFFI(msg4, UpdateMessageParam.LJIIJ);
                                }
                            }
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Failed fetching url_list! oid = ");
                            sb.append(poster.getOid());
                            sb.append(", size = medium");
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                }
            } else {
                UrlModel urlModelCreateUrlModel = createUrlModel(state.getMsg(), "medium");
                if (!CollectionUtils.isEmpty(urlModelCreateUrlModel.getUrlList())) {
                    List<String> urlList = urlModelCreateUrlModel.getUrlList();
                    Intrinsics.checkNotNull(urlList);
                    if (Intrinsics.areEqual("error_picture_path", urlList.get(0))) {
                        String str2 = C1745440vPf.LIZ;
                        Message msg3 = state.getMsg();
                        if (msg3 != null && (localExt = msg3.getLocalExt()) != null) {
                            str = localExt.get("origin_video_poster_local_path");
                        }
                        if (!TextUtils.isEmpty(str)) {
                            List<String> urlList2 = urlModelCreateUrlModel.getUrlList();
                            Intrinsics.checkNotNull(urlList2);
                            urlList2.set(0, str);
                        }
                    }
                }
                loadPicture(urlModelCreateUrlModel);
            }
        }
        if (!state.isSender() && shouldShowReportWarningIcon() && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
            likePanelCellLogic.forceHide();
        }
    }
}
