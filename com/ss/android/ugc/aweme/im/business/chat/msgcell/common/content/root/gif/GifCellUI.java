package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import X.C1705320uMx;
import X.C1710880uVv;
import X.C1730850v28;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1746200vQt;
import X.C1752410vau;
import X.C2143108La;
import X.C2234501CQz;
import X.C522410KUa;
import X.C555440Ljf;
import X.InterfaceC1731210v2i;
import X.RunnableC1731000v2N;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS39S0500000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class GifCellUI extends AbsCellUI<GifState> {
    public EmojiContent content;
    public Message currentMessage;
    public boolean isAnimating;
    public C1730850v28 itemData;
    public RemoteImageView pictureIv;
    public InterfaceC1731210v2i scrollTask;
    public UrlModel urlModel;
    public final Lazy scrollService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 483));
    public final Lazy animatePauseObserver$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 481));
    public final RunnableC1731000v2N randomAnimateCallback = new RunnableC1731000v2N(this);

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public String getCellType() {
        return "gif_cell";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.tc_;
    }

    private final Observer<Boolean> getAnimatePauseObserver() {
        return (Observer) this.animatePauseObserver$delegate.getValue();
    }

    public final ChatRoomScrollTaskServiceLogic getScrollService() {
        return (ChatRoomScrollTaskServiceLogic) this.scrollService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Function0<Unit> onReportMob;
        GifState mState = getMState();
        if (mState != null && (onReportMob = mState.getOnReportMob()) != null) {
            onReportMob.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomScrollTaskServiceLogic scrollService = getScrollService();
        if (scrollService != null) {
            scrollService.LJIIZILJ(this.scrollTask);
        }
        this.scrollTask = null;
    }

    private final void bindExtraMentionTips() {
        MentionTipsCellLogic mentionTipsCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (mentionTipsCellLogic = (MentionTipsCellLogic) cellInteractLIZ.LJIJI(MentionTipsCellLogic.class)) != null) {
            GifState mState = getMState();
            String mentionTipsStr = null;
            if (mState != null) {
                mentionTipsStr = mState.getMentionTipsStr();
            }
            mentionTipsCellLogic.bindExtraMentionTips(mentionTipsStr, 11.0f);
        }
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(GifCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    private final void setBackgroundImage() {
        RemoteImageView remoteImageView = this.pictureIv;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView = null;
        }
        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setBackgroundImage(ContextCompat.getDrawable(getMMyView().getContext(), R.color.Transparent));
        }
    }

    public final boolean isClickSend() {
        Message message = this.currentMessage;
        Message message2 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (!message.isSelf()) {
            return false;
        }
        Message message3 = this.currentMessage;
        if (message3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        } else {
            message2 = message3;
        }
        String str = message2.getLocalExt().get("ext_emoji_send_time");
        if (str == null || System.currentTimeMillis() - C522410KUa.LJ(str) >= 2000) {
            return false;
        }
        return true;
    }

    private final void initView() {
        RemoteImageView remoteImageView = this.pictureIv;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView = null;
        }
        remoteImageView.setMaxWidth((int) UExKt.dp(150));
        RemoteImageView remoteImageView3 = this.pictureIv;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView3 = null;
        }
        remoteImageView3.setMaxHeight((int) UExKt.dp(150));
        RemoteImageView remoteImageView4 = this.pictureIv;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView4 = null;
        }
        remoteImageView4.setMinimumHeight((int) UExKt.dp(40));
        RemoteImageView remoteImageView5 = this.pictureIv;
        if (remoteImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
        } else {
            remoteImageView2 = remoteImageView5;
        }
        remoteImageView2.setMinimumWidth((int) UExKt.dp(40));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        EmojiContent emojiContent = this.content;
        boolean z = false;
        if (emojiContent != null && emojiContent.getSpecialResourceType() == 5) {
            z = true;
        }
        if (z) {
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            if (Intrinsics.areEqual(message.getLocalExt().get("animating_status"), "animating")) {
                Message message2 = this.currentMessage;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message2 = null;
                }
                Map<String, String> localExt = message2.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("animating_status", "resolved");
                Message message3 = this.currentMessage;
                if (message3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message3 = null;
                }
                C1736770vBg.LJJII(message3);
                RemoteImageView remoteImageView = this.pictureIv;
                if (remoteImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
                    remoteImageView = null;
                }
                TimonTransmit.android_view_View_removeCallbacks(remoteImageView, this.randomAnimateCallback);
                this.randomAnimateCallback.b = null;
            }
        }
        this.urlModel = null;
    }

    public final void preloadSolidEmoji() {
        Pair pair;
        EmojiContent emojiContent = this.content;
        if (emojiContent != null && emojiContent.getSpecialResourceType() == 5) {
            EmojiContent emojiContent2 = this.content;
            Intrinsics.checkNotNull(emojiContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent");
            if (this.itemData != null) {
                pair = C1730850v28.LJIIZILJ(emojiContent2);
            } else {
                pair = new Pair(-1, -1);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(null);
            c555440Ljf.LIZ.LJFF = ((Number) pair.getFirst()).intValue();
            c555440Ljf.LIZ.LJI = ((Number) pair.getSecond()).intValue();
            c555440Ljf.LIZ.setUrlModel(emojiContent2.getUrl());
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ("cause_GifViewHolder_preloadSolidEmoji");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIJIL = true;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    private final void setupPictureRoundCorner() {
        GifState mState = getMState();
        if (mState == null) {
            return;
        }
        float pictureRoundCornerRadius = mState.getPictureRoundCornerRadius();
        RemoteImageView remoteImageView = null;
        if (mState.getUseCropViewOutlineRoundCorner()) {
            RemoteImageView remoteImageView2 = this.pictureIv;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
                remoteImageView2 = null;
            }
            C2143108La.LIZ(pictureRoundCornerRadius, remoteImageView2, true);
            RemoteImageView remoteImageView3 = this.pictureIv;
            if (remoteImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
                remoteImageView3 = null;
            }
            GenericDraweeHierarchy hierarchy = remoteImageView3.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setRoundingParams(null);
            }
            RemoteImageView remoteImageView4 = this.pictureIv;
            if (remoteImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            } else {
                remoteImageView = remoteImageView4;
            }
            GenericDraweeHierarchy hierarchy2 = remoteImageView.getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                return;
            }
            return;
        }
        RemoteImageView remoteImageView5 = this.pictureIv;
        if (remoteImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView5 = null;
        }
        C2143108La.LIZ(0.0f, remoteImageView5, false);
        RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(pictureRoundCornerRadius);
        RemoteImageView remoteImageView6 = this.pictureIv;
        if (remoteImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView6 = null;
        }
        GenericDraweeHierarchy hierarchy3 = remoteImageView6.getHierarchy();
        if (hierarchy3 != null) {
            hierarchy3.setRoundingParams(roundingParamsFromCornersRadius);
        }
        RemoteImageView remoteImageView7 = this.pictureIv;
        if (remoteImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
        } else {
            remoteImageView = remoteImageView7;
        }
        GenericDraweeHierarchy hierarchy4 = remoteImageView.getHierarchy();
        if (hierarchy4 != null) {
            hierarchy4.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
    }

    public final void solidRandomResult() {
        C1746200vQt c1746200vQt;
        List<C1746200vQt> listLJIIJJI;
        EmojiContent emojiContent = this.content;
        if (emojiContent != null && emojiContent.getSpecialResourceType() == 5) {
            C1730850v28 c1730850v28 = this.itemData;
            Message message = null;
            if (c1730850v28 != null && (listLJIIJJI = c1730850v28.LJIIJJI()) != null) {
                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
            } else {
                c1746200vQt = null;
            }
            if (c1746200vQt != null && Intrinsics.areEqual(c1746200vQt.LJII, "resolved")) {
                updatePictureSize(emojiContent);
                bindEmojiByPreload(emojiContent, c1746200vQt, getPlaceHolderDrawable(this.content));
            } else {
                C1752410vau.LIZIZ("solidRandomResult", new ALambdaS257S0300000_34(this, (GifCellUI) updatePictureSize(emojiContent), (Pair<Integer, Integer>) emojiContent, (EmojiContent) 12));
            }
            Message message2 = this.currentMessage;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message2 = null;
            }
            if (!Intrinsics.areEqual(message2.getLocalExt().get("animating_status"), "resolved")) {
                Message message3 = this.currentMessage;
                if (message3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message3 = null;
                }
                Map<String, String> localExt = message3.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("animating_status", "resolved");
                this.isAnimating = false;
                Message message4 = this.currentMessage;
                if (message4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                } else {
                    message = message4;
                }
                C1736770vBg.LJJII(message);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        boolean z = C1705320uMx.LIZ;
        if (C1705320uMx.LIZIZ && (layoutParams = getMMyView().getLayoutParams()) != null) {
            layoutParams.height = -2;
            layoutParams.width = -2;
        }
    }

    public final Drawable getPlaceHolderDrawable(EmojiContent emojiContent) {
        if (emojiContent == null || emojiContent.getType() == 500 || emojiContent.getType() == 501 || emojiContent.getSpecialResourceType() == 5) {
            return null;
        }
        return getMMyView().getContext().getDrawable(R.drawable.im_placeholder_gif_search);
    }

    private final Pair<Integer, Integer> updatePictureSize(EmojiContent emojiContent) {
        if (this.itemData != null) {
            Pair pairLJIIZILJ = C1730850v28.LJIIZILJ(emojiContent);
            int iIntValue = ((Number) pairLJIIZILJ.getFirst()).intValue();
            int iIntValue2 = ((Number) pairLJIIZILJ.getSecond()).intValue();
            RemoteImageView remoteImageView = this.pictureIv;
            RemoteImageView remoteImageView2 = null;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
                remoteImageView = null;
            }
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
            }
            RemoteImageView remoteImageView3 = this.pictureIv;
            if (remoteImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            } else {
                remoteImageView2 = remoteImageView3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams);
            return new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return new Pair<>(-1, -1);
    }

    private final void bindInvalidView(EmojiContent emojiContent) throws Resources.NotFoundException {
        Function0<Unit> onInvalidViewBind;
        float dimension;
        Resources resources = C1740710vI2.LIZJ().getResources();
        RemoteImageView remoteImageView = this.pictureIv;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView = null;
        }
        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
            if (ABIMExperienceOptPart1.LIZLLL()) {
                dimension = ABIMExperienceOptPart1.LJ();
            } else if (ABIMExperienceOptPart1.LJFF()) {
                dimension = ABIMExperienceOptPart1.LJIIL();
            } else {
                dimension = resources.getDimension(R.dimen.__res_0x7f070641);
            }
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(dimension));
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
        }
        RemoteImageView remoteImageView3 = this.pictureIv;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView3 = null;
        }
        remoteImageView3.setImageURI(UriUtil.getUriForResourceId(R.drawable.im_ic_rip_media));
        RemoteImageView remoteImageView4 = this.pictureIv;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView4 = null;
        }
        ViewGroup.LayoutParams layoutParams = remoteImageView4.getLayoutParams();
        if (emojiContent != null) {
            Pair<Integer, Integer> pairLIZJ = MediaViewSizeHelper.LIZJ(emojiContent.getWidth(), emojiContent.getHeight());
            if (layoutParams != null) {
                layoutParams.height = pairLIZJ.getFirst().intValue();
                layoutParams.width = pairLIZJ.getSecond().intValue();
            }
        } else if (layoutParams != null) {
            layoutParams.height = resources.getDimensionPixelSize(R.dimen.__res_0x7f070650);
            layoutParams.width = resources.getDimensionPixelSize(R.dimen.__res_0x7f070651);
        }
        RemoteImageView remoteImageView5 = this.pictureIv;
        if (remoteImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
        } else {
            remoteImageView2 = remoteImageView5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams);
        GifState mState = getMState();
        if (mState != null && (onInvalidViewBind = mState.getOnInvalidViewBind()) != null) {
            onInvalidViewBind.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        boolean z = C1705320uMx.LIZ;
        if (C1705320uMx.LIZIZ) {
            return getConstaintEmojiContainergetPictureIv(context, itemView);
        }
        return getPictureIv(context, itemView);
    }

    private final View getConstaintEmojiContainergetPictureIv(Context context, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (C1710880uVv.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d198d, viewGroup, false, -1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d198d, viewGroup, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hl3);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
        this.pictureIv = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        initView();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final RemoteImageView getPictureIv(Context context, ViewGroup viewGroup) throws Throwable {
        RemoteImageView remoteImageView;
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d198c, viewGroup, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
            remoteImageView = (RemoteImageView) viewLIZIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d198c, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
            remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.pictureIv = remoteImageView;
        initView();
        RemoteImageView remoteImageView2 = this.pictureIv;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            return null;
        }
        return remoteImageView2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindAnimateImage(com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r16, com.bytedance.im.core.model.Message r17) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI.bindAnimateImage(com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent, com.bytedance.im.core.model.Message):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((GifState) c05i4, i, (List<? extends Object>) list);
    }

    private final void bindEmojiByPreload(EmojiContent emojiContent, C1746200vQt c1746200vQt, Drawable drawable) {
        if (Intrinsics.areEqual(this.urlModel, c1746200vQt.LIZ)) {
            return;
        }
        this.urlModel = c1746200vQt.LIZ;
        RemoteImageView remoteImageView = this.pictureIv;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView = null;
        }
        setBackgroundImage();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emojiCard_");
        sb.append(emojiContent.emojiType);
        C1752410vau.LIZ(StringBuilderCache.release(sb), new ALambdaS39S0500000_34(remoteImageView, emojiContent, c1746200vQt, drawable, this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifState r11, int r12, java.util.List<? extends java.lang.Object> r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifState, int, java.util.List):void");
    }

    private final void bindRandomResultAnimator(final RemoteImageView remoteImageView, int i, int i2, final UrlModel urlModel) {
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        if (remoteImageView == null) {
            return;
        }
        setBackgroundImage();
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ("cause_GifViewHolder");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJFF = i;
        frescoLoadParams.LJI = i2;
        EmojiContent emojiContent = this.content;
        if (!(emojiContent instanceof EmojiContent)) {
            emojiContent = null;
        }
        c555440Ljf.LIZ.LJJIIJ = getPlaceHolderDrawable(emojiContent);
        c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0v2F
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, final Animatable animatable) {
                Boolean boolValueOf;
                final ImageInfo imageInfo = (ImageInfo) obj;
                Intrinsics.checkNotNullParameter(id, "id");
                super.onFinalImageSet(id, imageInfo, animatable);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFinalImageSet, is Running: ");
                if (animatable != null) {
                    boolValueOf = Boolean.valueOf(animatable.isRunning());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                StringBuilderCache.release(sb);
                final AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                if (animatedDrawable2 != null) {
                    final long loopDurationMs = animatedDrawable2.getLoopDurationMs();
                    if (animatedDrawable2 != null) {
                        final RemoteImageView remoteImageView2 = remoteImageView;
                        final GifCellUI gifCellUI = this;
                        animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.0v2D
                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationFrame(AnimatedDrawable2 drawable, int i3) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationRepeat(AnimatedDrawable2 drawable) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationReset(AnimatedDrawable2 drawable) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStop(AnimatedDrawable2 drawable) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStart(AnimatedDrawable2 drawable) {
                                GenericDraweeHierarchy hierarchy;
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                TimonTransmit.android_view_View_removeCallbacks(remoteImageView2, gifCellUI.randomAnimateCallback);
                                GifCellUI gifCellUI2 = gifCellUI;
                                Boolean boolValueOf2 = null;
                                gifCellUI2.randomAnimateCallback.b = null;
                                gifCellUI2.preloadSolidEmoji();
                                RemoteImageView remoteImageView3 = remoteImageView2;
                                RunnableC1731000v2N runnableC1731000v2N = gifCellUI.randomAnimateCallback;
                                runnableC1731000v2N.b = (AnimatedDrawable2) animatable;
                                TimonTransmit.android_view_View_postDelayed(remoteImageView3, runnableC1731000v2N, loopDurationMs);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("hasPlaceHolder?:");
                                RemoteImageView remoteImageView4 = remoteImageView2;
                                if ((remoteImageView4 instanceof SimpleDraweeView) && remoteImageView4 != null && (hierarchy = remoteImageView4.getHierarchy()) != null) {
                                    boolValueOf2 = Boolean.valueOf(hierarchy.hasPlaceholderImage());
                                }
                                sb2.append(boolValueOf2);
                                StringBuilderCache.release(sb2);
                            }
                        });
                    }
                }
                if (ImChatFpsReportUseDropFrameExperiment.LIZ() && animatedDrawable2 != null) {
                    final UrlModel urlModel2 = urlModel;
                    animatedDrawable2.setDrawListener(new InterfaceC1891030zCU() { // from class: X.0v2K
                        @Override // X.InterfaceC1891030zCU
                        public final void LIZ(boolean z, long j, long j2, long j3) {
                            List<Long> list = ImDropMonitor.LIZ;
                            long j4 = 1000;
                            ImDropMonitor.LIZIZ(ActionType.ANIMATION_DRAW, j * j4 * j4, j4 * j2 * j4, new ALambdaS311S0300000_37(urlModel2, animatedDrawable2, imageInfo, 31));
                        }
                    });
                }
            }
        });
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        c555440Ljf.LIZ.setAutoPlayAnimations(true);
        C1730850v28 c1730850v28 = this.itemData;
        if (c1730850v28 != null && (listLJIIJJI = c1730850v28.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null && Intrinsics.areEqual(c1746200vQt.LJII, "random")) {
            RemoteImageView remoteImageView2 = this.pictureIv;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
                remoteImageView2 = null;
            }
            ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView2, c555440Ljf.LIZ, null, null, false);
            return;
        }
        LoadParams loadParamsLJJJJI = ImFrescoHelper.LJJJJI(c555440Ljf.LIZ);
        if (loadParamsLJJJJI == null) {
            return;
        }
        EmojiServiceProxy.get().LJIJI(loadParamsLJJJJI);
    }
}
