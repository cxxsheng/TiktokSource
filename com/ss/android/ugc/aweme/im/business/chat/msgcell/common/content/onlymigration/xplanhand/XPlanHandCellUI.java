package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanhand;

import X.C05I4;
import X.C1736770vBg;
import X.C573640MVb;
import X.C574620MYv;
import X.C581640Mkp;
import X.C581880MlD;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanhand.XPlanHandCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.model.XPlanHandContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanHandCellUI extends AbsCellUI<XPlanHandState> {
    public XPlanHandContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C573640MVb itemData;
    public LottieAnimationView lottieAnimationView;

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

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(XPlanHandCellLogic.class);
        }
        return null;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void playLottieAnimationIfNeed(Message message) {
        C581640Mkp c581640MkpLIZ = C581880MlD.LIZ(this.isSelfMessage);
        if (c581640MkpLIZ == null) {
            LottieAnimationView lottieAnimationView = this.lottieAnimationView;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                lottieAnimationView = null;
            }
            lottieAnimationView.setImageResource(R.drawable.im_x_hand_self);
            return;
        }
        playLottieAnimation(c581640MkpLIZ, message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._5ax_res_0x7f0acb1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void playInternal(Message message) {
        if (System.currentTimeMillis() - message.getCreatedAt() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return;
        }
        String localExtValue = message.getExt().get("ext_animation_is_showing");
        if ((localExtValue == null || localExtValue.length() == 0) && ImAddOrUpdateMsgOptExperiment.LIZ()) {
            localExtValue = message.getLocalExtValue("ext_animation_is_showing");
        }
        if (!TextUtils.isEmpty(localExtValue) && Intrinsics.areEqual(localExtValue, "true")) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
            lottieAnimationView = null;
        }
        lottieAnimationView.playAnimation();
        if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
            message.addLocalExt("ext_animation_is_showing", "true");
        } else {
            Map<String, String> ext = message.getExt();
            Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
            ext.put("ext_animation_is_showing", "true");
        }
        UpdateMessageParam.LJIIIIZZ.getClass();
        C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19f4, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void playLottieAnimation(final C581640Mkp c581640Mkp, final Message message) {
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
            lottieAnimationView = null;
        }
        lottieAnimationView.cancelAnimation();
        LottieAnimationView lottieAnimationView3 = this.lottieAnimationView;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
            lottieAnimationView3 = null;
        }
        lottieAnimationView3.setProgress(0.0f);
        LottieAnimationView lottieAnimationView4 = this.lottieAnimationView;
        if (lottieAnimationView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
            lottieAnimationView4 = null;
        }
        lottieAnimationView4.setRepeatCount(0);
        if (!c581640Mkp.LIZ) {
            LottieCompositionFactory.fromJsonInputStream(new FileInputStream(c581640Mkp.LIZJ), String.valueOf(c581640Mkp.LIZJ.hashCode())).addListener(new LottieListener() { // from class: X.0MlN
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition = (LottieComposition) obj;
                    LottieAnimationView lottieAnimationView5 = this.LIZ.lottieAnimationView;
                    LottieAnimationView lottieAnimationView6 = null;
                    if (lottieAnimationView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                        lottieAnimationView5 = null;
                    }
                    lottieAnimationView5.setComposition(lottieComposition);
                    LottieAnimationView lottieAnimationView7 = this.LIZ.lottieAnimationView;
                    if (lottieAnimationView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                        lottieAnimationView7 = null;
                    }
                    lottieAnimationView7.setImageAssetsFolder(c581640Mkp.LIZIZ);
                    LottieAnimationView lottieAnimationView8 = this.LIZ.lottieAnimationView;
                    if (lottieAnimationView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                    } else {
                        lottieAnimationView6 = lottieAnimationView8;
                    }
                    final XPlanHandCellUI xPlanHandCellUI = this.LIZ;
                    final Message message2 = message;
                    lottieAnimationView6.setImageAssetDelegate(new ImageAssetDelegateOpt() { // from class: X.0MlP
                        @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                        public final boolean forbidBitmapCopy() {
                            return true;
                        }

                        @Override // com.airbnb.lottie.ImageAssetDelegate
                        public final Bitmap fetchBitmap(LottieImageAsset asset) {
                            Intrinsics.checkNotNullParameter(asset, "asset");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_x_interactive_animation"));
                            sb.append('/');
                            sb.append(asset.getDirName());
                            sb.append('/');
                            sb.append(asset.getFileName());
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(StringBuilderCache.release(sb));
                            xPlanHandCellUI.playInternal(message2);
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                        }
                    });
                }
            });
            return;
        }
        LottieAnimationView lottieAnimationView5 = this.lottieAnimationView;
        if (lottieAnimationView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
            lottieAnimationView5 = null;
        }
        lottieAnimationView5.setImageAssetsFolder(c581640Mkp.LIZIZ);
        LottieAnimationView lottieAnimationView6 = this.lottieAnimationView;
        if (lottieAnimationView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
        } else {
            lottieAnimationView2 = lottieAnimationView6;
        }
        lottieAnimationView2.setAnimation(c581640Mkp.LIZJ);
        playInternal(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((XPlanHandState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(XPlanHandState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C573640MVb c573640MVb = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C573640MVb) {
            c573640MVb = (C573640MVb) obj;
        }
        this.itemData = c573640MVb;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        playLottieAnimationIfNeed(getCurrentMessage());
        C574620MYv.LIZLLL("", "impression");
    }
}
