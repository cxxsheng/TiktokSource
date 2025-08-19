package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0FF8;
import X.C0MGX;
import X.C0MS5;
import X.C0MS6;
import X.C0MZ8;
import X.C0MZI;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1722340uoP;
import X.C1732430v4g;
import X.C1740710vI2;
import X.C1746200vQt;
import X.C1754270vdu;
import X.C1776510wDm;
import X.C1892540zEv;
import X.C2143108La;
import X.C2234501CQz;
import X.C558560Loh;
import X.C581660Mkr;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImExchangeImageCameraAlbumTypeExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeRandomAlbumExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class StoryGroupPFPCellUI extends AbsCellUI<StoryGroupPFPState> {
    public AdapterController<Message> adapterController;
    public SimpleDraweeView authorAvatar;
    public CircleOptions circleOptions;
    public Message currentMessage;
    public DmtTextView expireTimeId;
    public DmtTextView expireTimeTv;
    public boolean isChanged;
    public boolean isMomentSpringSendMsg;
    public DuxTextView joinCountText;
    public ImageView locationArrow;
    public View locationContainerRoot;
    public ViewStub locationContainerViewStub;
    public AbstractC1714740uc9 messageModel;
    public DuxTextView momentAnchorText;
    public DuxImageView momentRedPacketLogo;
    public ViewGroup momentSpringAnchorContainer;
    public ViewStub momentSpringContainerViewStub;
    public View myWallPaperMask;
    public SmartImageView pictureIv;
    public FrameLayout pictureView;
    public DuxTextView poiJoinCountTV;
    public TextView poiName;
    public LinearLayout poiNameRoot;
    public DmtTextView poiWaitTV;
    public DmtTextView randomPictureIcon;
    public ExchangePictureContent storyPictureContent;
    public C1722340uoP textDyDrawableBg;
    public DmtTextView waitChangeText;
    public LinearLayout waitChangeView;
    public final int msgContentRoundedRadius = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
    public int currentMsgPosition = -1;
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void updateContentBg() {
        Object obj = C581660Mkr.LIZ;
    }

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    public final String getCallerId() {
        Message msg;
        StoryGroupPFPState mState = getMState();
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS43S0100000_6(this, 492));
        }
        ViewGroup viewGroup = this.momentSpringAnchorContainer;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS43S0100000_6(this, 493));
        }
        FrameLayout frameLayout2 = this.pictureView;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout2, new View.OnLongClickListener() { // from class: X.0BDZ
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C0BDZ.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C0BDZ c0bdz, View view) {
                    boolean zLJJJJJ;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c0bdz.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.changepicture.storygrouppfp.StoryGroupPFPCellUI$setOnClickListener$3", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_changepicture_storygrouppfp_StoryGroupPFPCellUI$setOnClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    CellInteract cellInteractLIZ = c0bdz.a.getMHolderContext().LIZ();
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

    private final CircleOptions getAdaptedCircleOptions() {
        ViewGroup viewGroup;
        int i = 0;
        if (!this.isMomentSpringSendMsg || (viewGroup = this.momentSpringAnchorContainer) == null || viewGroup.getVisibility() != 0) {
            i = this.msgContentRoundedRadius;
        }
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LIZIZ = UIUtils.dip2Px(C1740710vI2.LIZJ(), 0.5f);
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0600f2);
        int i2 = this.msgContentRoundedRadius;
        float f = i2;
        float f2 = i2;
        float f3 = i;
        builderNewBuilder.LJFF = new C1892540zEv(f, f2, f3, f3);
        CircleOptions circleOptionsBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(circleOptionsBuild, "build(...)");
        return circleOptionsBuild;
    }

    private final void initMomentSpringBottomAnchor() {
        DuxImageView duxImageView;
        KeyEvent.Callback callbackInflate;
        ViewGroup viewGroup = this.momentSpringAnchorContainer;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (!this.isMomentSpringSendMsg) {
            return;
        }
        ViewStub viewStub = this.momentSpringContainerViewStub;
        ViewGroup viewGroup2 = null;
        if (viewStub != null && viewStub.getParent() != null) {
            ViewStub viewStub2 = this.momentSpringContainerViewStub;
            if (viewStub2 != null && (callbackInflate = viewStub2.inflate()) != null) {
                this.momentSpringAnchorContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.wck);
                this.momentRedPacketLogo = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.gma);
                this.momentAnchorText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.mgc);
            } else {
                callbackInflate = null;
            }
            if (callbackInflate instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) callbackInflate;
            }
            this.momentSpringAnchorContainer = viewGroup2;
        }
        if (Build.VERSION.SDK_INT >= 24 && (duxImageView = this.momentRedPacketLogo) != null) {
            duxImageView.setBackground(ContextCompat.getDrawable(getMHolderContext().getContext(), R.drawable.im_icon_moment_spring_red_packet));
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
        frescoLoadParams.LJJ = this.circleOptions;
        frescoLoadParams.setAutoPlayAnimations(true);
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    private final void bindChangePictureView() {
        ExchangePictureContent exchangePictureContent;
        DmtTextView dmtTextView;
        ViewGroup viewGroup;
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        this.isChanged = GroupPFPHelper.LJIIIIZZ(this.currentMessage);
        LinearLayout linearLayout = this.waitChangeView;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.randomPictureIcon;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        FrameLayout frameLayout = this.pictureView;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (this.isMomentSpringSendMsg && (viewGroup = this.momentSpringAnchorContainer) != null) {
            viewGroup.setVisibility(0);
        }
        DmtTextView dmtTextView3 = this.expireTimeTv;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(8);
        }
        DmtTextView dmtTextView4 = this.expireTimeId;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(8);
        }
        int i = C0MZI.LIZ;
        Pair pairLIZIZ = C0MZI.LIZIZ(this.storyPictureContent);
        C0MZI.LJ(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), this.pictureView);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        changeMomentSpringAnchorWidth(((Number) C0MZI.LIZJ(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), context).getFirst()).intValue());
        if ((ImStoryChangeRandomAlbumExperiment.LIZ() || ImExchangeImageCameraAlbumTypeExp.LIZ()) && (exchangePictureContent = this.storyPictureContent) != null && exchangePictureContent.getCreateType() == 1 && (dmtTextView = this.randomPictureIcon) != null) {
            dmtTextView.setVisibility(0);
        }
        StoryGroupPFPState mState = getMState();
        if (mState != null && mState.isSender()) {
            if (!this.isChanged) {
                LinearLayout linearLayout2 = this.waitChangeView;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                DmtTextView dmtTextView5 = this.waitChangeText;
                if (dmtTextView5 != null) {
                    dmtTextView5.setText(getItemView().getContext().getString(R.string.__res_0x7f113c54));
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
            DmtTextView dmtTextView6 = this.waitChangeText;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(getItemView().getContext().getString(R.string.__res_0x7f113c53));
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
        if (ABIMExchangeLocationSetting.LIZ()) {
            bindLocationView();
        }
    }

    private final void bindLocationView() {
        Long lValueOf;
        View viewInflate;
        if (isLocationMsg(this.storyPictureContent)) {
            LinearLayout linearLayout = this.waitChangeView;
            if (linearLayout != null) {
                IMExtKt.LJI(linearLayout);
            }
            ViewStub viewStub = this.locationContainerViewStub;
            String secSender = null;
            if (viewStub != null && viewStub.getParent() != null) {
                ViewStub viewStub2 = this.locationContainerViewStub;
                if (viewStub2 != null && (viewInflate = viewStub2.inflate()) != null) {
                    this.authorAvatar = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a8z);
                    this.poiName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xz9);
                    this.poiNameRoot = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t66);
                    this.locationArrow = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m9s);
                    this.poiWaitTV = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uad);
                    this.poiJoinCountTV = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t44);
                } else {
                    viewInflate = null;
                }
                this.locationContainerRoot = viewInflate;
            }
            DuxTextView duxTextView = this.poiJoinCountTV;
            if (duxTextView != null) {
                C1707880uR5.LIZLLL(duxTextView);
            }
            DmtTextView dmtTextView = this.poiWaitTV;
            if (dmtTextView != null) {
                dmtTextView.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
            }
            C0FF8 c0ff8 = new C0FF8();
            Message message = this.currentMessage;
            if (message != null) {
                lValueOf = Long.valueOf(message.getSender());
            } else {
                lValueOf = null;
            }
            c0ff8.LIZ.LIZ = String.valueOf(lValueOf);
            Message message2 = this.currentMessage;
            if (message2 != null) {
                secSender = message2.getSecSender();
            }
            c0ff8.LIZ.LIZIZ = secSender;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "initLocationView-bindUser";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 243));
            StoryGroupPFPState mState = getMState();
            if (mState != null && mState.isSender()) {
                if (!this.isChanged) {
                    bindLocationView$showLocationWait(this, R.string.__res_0x7f113c3f);
                    return;
                } else {
                    bindLocationView$showLocationInfo(this);
                    return;
                }
            }
            if (!this.isChanged) {
                bindLocationView$showLocationWait(this, R.string.__res_0x7f113c54);
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                int iLJI = GroupPFPHelper.LJI(this.currentMessage);
                if (iLJI < 2) {
                    return;
                }
                DuxTextView duxTextView2 = this.poiJoinCountTV;
                if (duxTextView2 != null) {
                    duxTextView2.setText(CommonExtKt.LJIIL(R.string.__res_0x7f114629, Integer.valueOf(iLJI)));
                }
                DuxTextView duxTextView3 = this.poiJoinCountTV;
                if (duxTextView3 == null) {
                    return;
                }
                C1707880uR5.LJFF(duxTextView3);
                return;
            }
            bindLocationView$showLocationInfo(this);
            return;
        }
        View view = this.locationContainerRoot;
        if (view == null) {
            return;
        }
        IMExtKt.LJI(view);
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    private final void setupPictureRoundCorner(FrescoLoadParams frescoLoadParams) {
        C2143108La.LIZ(0.0f, this.pictureIv, false);
        frescoLoadParams.LJJ = getAdaptedCircleOptions();
    }

    public final boolean isLocationMsg(ExchangePictureContent exchangePictureContent) {
        if (exchangePictureContent == null || !exchangePictureContent.isExchangeLocation()) {
            return false;
        }
        return true;
    }

    private final void changeMomentSpringAnchorWidth(int i) {
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        if (i > 0 && this.isMomentSpringSendMsg && (viewGroup = this.momentSpringAnchorContainer) != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.width = i;
            ViewGroup viewGroup2 = this.momentSpringAnchorContainer;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
        }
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
        StoryGroupPFPState mState = getMState();
        if (mState != null) {
            sessionInfo = mState.getSessionInfo();
        }
        AdapterController<Message> adapterController = this.adapterController;
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1732430v4g.LJ(view, message, string, true, abstractC1714740uc9, sessionInfo, listEmptyList, null);
    }

    public static final void bindLocationView$showLocationInfo(StoryGroupPFPCellUI storyGroupPFPCellUI) {
        String poiName;
        ImageView imageView = storyGroupPFPCellUI.locationArrow;
        if (imageView != null) {
            IMExtKt.LJJ(imageView);
        }
        TextView textView = storyGroupPFPCellUI.poiName;
        if (textView != null) {
            IMExtKt.LJJ(textView);
        }
        LinearLayout linearLayout = storyGroupPFPCellUI.poiNameRoot;
        if (linearLayout != null) {
            linearLayout.setBackground(ContextCompat.getDrawable(storyGroupPFPCellUI.getItemView().getContext(), R.drawable.__res_0x7f0843e1));
        }
        LinearLayout linearLayout2 = storyGroupPFPCellUI.poiNameRoot;
        if (linearLayout2 != null) {
            IMViewExtKt.setTopMargin(linearLayout2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 5.23d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView2 = storyGroupPFPCellUI.poiName;
        if (textView2 != null) {
            ExchangePictureContent exchangePictureContent = storyGroupPFPCellUI.storyPictureContent;
            if (exchangePictureContent != null) {
                poiName = exchangePictureContent.getPoiName();
            } else {
                poiName = null;
            }
            textView2.setText(poiName);
        }
        DmtTextView dmtTextView = storyGroupPFPCellUI.poiWaitTV;
        if (dmtTextView != null) {
            IMExtKt.LJI(dmtTextView);
        }
        DuxTextView duxTextView = storyGroupPFPCellUI.poiJoinCountTV;
        if (duxTextView != null) {
            C1707880uR5.LIZLLL(duxTextView);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LIZIZ = UIUtils.dip2Px(C1740710vI2.LIZJ(), 0.5f);
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMHolderContext().getContext(), R.color.__res_0x7f0600f2);
        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070641));
        this.circleOptions = builderNewBuilder.build();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.d0e);
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ZoomUtils.LJIIIZ(context)) {
                frameLayout.getLayoutParams().width = ZoomUtils.LJI(getMHolderContext().getContext(), 148);
                frameLayout.getLayoutParams().height = ZoomUtils.LJI(getMHolderContext().getContext(), 148);
                changeMomentSpringAnchorWidth(ZoomUtils.LJI(getMHolderContext().getContext(), 148));
                frameLayout.requestLayout();
            }
        } else {
            frameLayout = null;
        }
        this.pictureView = frameLayout;
        this.pictureIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.tc8);
        this.waitChangeView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._47t_res_0x7f0aca00);
        this.waitChangeText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._470_res_0x7f0aca07);
        this.expireTimeTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.h3g);
        this.expireTimeId = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.h3f);
        this.myWallPaperMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._47__res_0x7f0aca14);
        this.randomPictureIcon = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.vcw);
        this.locationContainerViewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pz2);
        this.momentSpringContainerViewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.riq);
        View contentView = getMHolderContext().getContentView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片,");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(contentView, StringBuilderCache.release(sb));
        this.joinCountText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.nu6);
        DmtTextView dmtTextView = this.waitChangeText;
        if (dmtTextView != null) {
            dmtTextView.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        DmtTextView dmtTextView2 = this.randomPictureIcon;
        if (dmtTextView2 != null) {
            dmtTextView2.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        this.messageModel = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "message_model");
        this.adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "DelegateAdapter");
        this.textDyDrawableBg = new C1722340uoP(getMHolderContext().getRecyclerView(), getItemView(), this.expireTimeId);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d199a, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public static final void bindLocationView$showLocationWait(StoryGroupPFPCellUI storyGroupPFPCellUI, int i) {
        ImageView imageView = storyGroupPFPCellUI.locationArrow;
        if (imageView != null) {
            IMExtKt.LJI(imageView);
        }
        TextView textView = storyGroupPFPCellUI.poiName;
        if (textView != null) {
            IMExtKt.LJI(textView);
        }
        LinearLayout linearLayout = storyGroupPFPCellUI.poiNameRoot;
        if (linearLayout != null) {
            linearLayout.setBackground(null);
        }
        LinearLayout linearLayout2 = storyGroupPFPCellUI.poiNameRoot;
        if (linearLayout2 != null) {
            IMViewExtKt.setTopMargin(linearLayout2, 0);
        }
        DmtTextView dmtTextView = storyGroupPFPCellUI.poiWaitTV;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = storyGroupPFPCellUI.poiWaitTV;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(storyGroupPFPCellUI.getItemView().getContext().getString(i));
        }
    }

    public final UrlModel createUrlModel(String str, C0MS5 c0ms5) {
        UrlModel url;
        ExchangePictureContent exchangePictureContent = this.storyPictureContent;
        String strLJIILJJIL = null;
        if (exchangePictureContent != null) {
            url = exchangePictureContent.getUrl(str);
        } else {
            url = null;
        }
        if (C558560Loh.LIZ()) {
            Message message = this.currentMessage;
            if (message != null) {
                LruCache<String, String> lruCache = C0MGX.LIZ;
                strLJIILJJIL = C0MGX.LIZLLL(this.storyPictureContent, message, true);
            }
        } else if (c0ms5 != null) {
            strLJIILJJIL = c0ms5.LJIILJJIL(this.currentMessage);
        }
        return C0MGX.LJ(url, strLJIILJJIL);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBeforeBind(C05I4 c05i4, int i, List list) {
        onBeforeBind((StoryGroupPFPState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StoryGroupPFPState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBeforeBind(StoryGroupPFPState state, int i, List<? extends Object> payloads) {
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBeforeBind((StoryGroupPFPCellUI) state, i, payloads);
        View contentView = getMHolderContext().getContentView();
        if ((contentView instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) contentView) != null) {
            fixWidthFrameLayout.setNoWidthLimit(true);
        }
    }

    public final void loadPicture(UrlModel urlModel, boolean z, C0MS5 c0ms5) {
        C1776510wDm c1776510wDmLIZ;
        List<C1746200vQt> listLJIIJJI;
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.pictureIv);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setCallerId(getCallerId());
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        Message message = this.currentMessage;
        C1746200vQt c1746200vQt = null;
        if (message != null) {
            c1776510wDmLIZ = C0MS6.LIZ(message, this.isChanged);
        } else {
            c1776510wDmLIZ = null;
        }
        frescoLoadParams.setPostprocessor(c1776510wDmLIZ);
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040));
        setupPictureRoundCorner(frescoLoadParams);
        String str = LongPictureLoadUtil.LIZ;
        if (LongPictureLoadUtil.LJIIIZ(this.storyPictureContent)) {
            frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FOCUS_CROP;
        }
        frescoLoadParams.setAutoPlayAnimations(true);
        frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0MSr
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                View view;
                if (ABIMExchangeLocationSetting.LIZ()) {
                    StoryGroupPFPCellUI storyGroupPFPCellUI = this.LIZ;
                    if (storyGroupPFPCellUI.isLocationMsg(storyGroupPFPCellUI.storyPictureContent) && (view = this.LIZ.locationContainerRoot) != null) {
                        IMExtKt.LJJ(view);
                    }
                }
            }
        });
        if (c0ms5 != null && (listLJIIJJI = c0ms5.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        }
        if (z && c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.pictureIv, frescoLoadParams, null, null, false);
            return;
        }
        if (this.isMomentSpringSendMsg) {
            ImFrescoHelper.LJJJJ(this.pictureIv, frescoLoadParams.LJJ);
        }
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(final com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPState r8, int r9, java.util.List<? extends java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPState, int, java.util.List):void");
    }
}
