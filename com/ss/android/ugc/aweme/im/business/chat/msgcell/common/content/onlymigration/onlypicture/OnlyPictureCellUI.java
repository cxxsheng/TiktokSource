package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onlypicture;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MGX;
import X.C1740710vI2;
import X.C1754270vdu;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OnlyPictureCellUI extends AbsCellUI<OnlyPictureState> {
    public OnlyPictureContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public SmartImageView pictureIv;
    public String callerId = "IMOnlyPicture";
    public final int msgContentRoundedRadius = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070697);
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 354));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 353));
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 355));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(OnlyPictureCellLogic.class);
        }
        return null;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void measureContentSize(OnlyPictureContent onlyPictureContent) {
        ViewGroup.LayoutParams layoutParams;
        GenericDraweeHierarchy hierarchy;
        Pair<Integer, Integer> pairMeasureV1 = MediaViewSizeHelper.measureV1(onlyPictureContent.getWidth(), onlyPictureContent.getHeight());
        SmartImageView smartImageView = this.pictureIv;
        FrameLayout.LayoutParams layoutParams2 = null;
        if (smartImageView != null) {
            layoutParams = smartImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.width = pairMeasureV1.getFirst().intValue();
            layoutParams2.height = pairMeasureV1.getSecond().intValue();
        }
        SmartImageView smartImageView2 = this.pictureIv;
        if (smartImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
        }
        float f = this.msgContentRoundedRadius;
        RoundingParams roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(f, f, f, f);
        SmartImageView smartImageView3 = this.pictureIv;
        if (smartImageView3 != null && (hierarchy = smartImageView3.getHierarchy()) != null) {
            hierarchy.setRoundingParams(roundingParamsFromCornersRadii);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        if (getMHolderContext().getContentView() != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tc8);
            } else {
                smartImageView = null;
            }
        } else {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.tc8);
        }
        this.pictureIv = smartImageView;
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 33);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1993, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((OnlyPictureState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(OnlyPictureState state, int i, List<? extends Object> payloads) {
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        OnlyPictureContent onlyPictureContent = this.content;
        if (onlyPictureContent != null) {
            measureContentSize(onlyPictureContent);
            SmartImageView smartImageView = this.pictureIv;
            if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            UrlModel urlModelLJ = C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath());
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.pictureIv);
            frescoLoadParams.setCallerId(this.callerId);
            frescoLoadParams.setUrlModel(urlModelLJ);
            frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        }
    }
}
