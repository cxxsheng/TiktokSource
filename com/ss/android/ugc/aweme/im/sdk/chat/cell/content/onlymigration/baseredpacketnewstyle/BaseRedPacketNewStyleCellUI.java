package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle;

import X.C05I2;
import X.C05I4;
import X.C08WG;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MZ8;
import X.C1734040v7H;
import X.C1734080v7L;
import X.C1734100v7N;
import X.C1734130v7Q;
import X.C1746200vQt;
import X.C1754270vdu;
import X.C1AYN;
import X.C1AYX;
import X.C2185431AYg;
import X.C2185541AYr;
import X.C23435090c;
import X.C559630LqQ;
import X.C577040MdP;
import X.InterfaceC1702290uI4;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.PromotionStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public class BaseRedPacketNewStyleCellUI<S extends BaseRedPacketNewStyleState> extends AbsCellUI<S> {
    public static final C1734100v7N Companion = new Object() { // from class: X.0v7N
    };
    public BaseRedPacketContent content;
    public RedPacketCoverManageViewModel coverManageViewModel;
    public Message currentMessage;
    public String geckoChannelPath;
    public boolean hasInitCover;
    public RemoteImageView iconIv;
    public ImageView imBgItemCover;
    public RemoteImageView imItemCover;
    public RoundCornerFrameLayout imItemMsgRedPacketBg;
    public boolean isSelfMessage;
    public C577040MdP<? extends BaseRedPacketContent> itemData;
    public String lastRedPacketState;
    public DmtTextView redPacketStatusTv;
    public DmtTextView subTitleTv;
    public DmtTextView titleTv;
    public VideoPlayHelper videoPlayHelper;
    public KeepSurfaceTextureView videoTextureView;
    public final Lazy messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 829));
    public final String TAG = "RedPacketNewStyleViewHolder";
    public final String updatePromotionRPMessage = "updatePromotionRPMessage";
    public final C1734040v7H updateMsgSubscriber = new JsEventSubscriber(this) { // from class: X.0v7H
        public final /* synthetic */ BaseRedPacketNewStyleCellUI<S> a;

        {
            this.a = this;
        }

        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String jSONString;
            String strOptString;
            String str;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            String str2 = this.a.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive updatePromotionRPMessage：");
            XReadableMap params = jsEvent.getParams();
            Integer numValueOf = null;
            if (params != null) {
                jSONString = FormatExtensionKtKt.toJSONString(params);
            } else {
                jSONString = null;
            }
            sb.append(jSONString);
            C0MRZ.LIZJ(str2, StringBuilderCache.release(sb));
            try {
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    strOptString = XCollectionsKt.optString(params2, "message_id", "");
                } else {
                    strOptString = null;
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null) {
                    XCollectionsKt.optString(params3, "conversation_id", "");
                }
                XReadableMap params4 = jsEvent.getParams();
                if (params4 != null) {
                    numValueOf = Integer.valueOf(XCollectionsKt.optInt(params4, "promotion_status", 0));
                }
                if (TextUtils.equals(strOptString, String.valueOf(this.a.getCurrentMessage().getMsgId()))) {
                    Map<String, String> localExt = this.a.getCurrentMessage().getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    int value = PromotionStatus.PROMOTION_ALREADY.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value) {
                        str = "opened";
                    } else {
                        int value2 = PromotionStatus.PROMOTION_DUE.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value2) {
                            str = "expired";
                        } else {
                            str = "unopened";
                        }
                    }
                    localExt.put("a:s_awe_red_packet_state", str);
                    MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                    Message currentMessage = this.a.getCurrentMessage();
                    final BaseRedPacketNewStyleCellUI<S> baseRedPacketNewStyleCellUI = this.a;
                    IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0v7J
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            String statusMsg;
                            String str3 = baseRedPacketNewStyleCellUI.TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("updateShareRPtMessage failed: ");
                            if (iMError != null) {
                                statusMsg = iMError.getStatusMsg();
                            } else {
                                statusMsg = null;
                            }
                            sb2.append(statusMsg);
                            C0MRZ.LIZIZ(str3, StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Message message) throws Resources.NotFoundException {
                            BaseRedPacketNewStyleCellUI<S> baseRedPacketNewStyleCellUI2 = baseRedPacketNewStyleCellUI;
                            BaseRedPacketContent baseRedPacketContent = baseRedPacketNewStyleCellUI2.content;
                            if ((baseRedPacketContent instanceof BaseRedPacketContent) && baseRedPacketContent != null) {
                                baseRedPacketNewStyleCellUI2.updateRedPacket(baseRedPacketNewStyleCellUI2.getCurrentMessage(), baseRedPacketContent);
                            }
                        }
                    };
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                    builder.LIZLLL = true;
                    messageOperatorImplLIZ.LJIILIIL(currentMessage, iRequestListener, builder.LIZ());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI$updateMsgSubscriber$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                String str3 = this.a.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("JsonSyntaxException: ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                sb2.append(Unit.INSTANCE);
                C0MRZ.LIZIZ(str3, StringBuilderCache.release(sb2));
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    };
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    public void clickRedPakcetNoRecive(BaseRedPacketContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    public void froceDetailWordText() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public int openRedPacketNormalIcon() {
        return R.drawable.im_msg_red_packet_open_spring;
    }

    public int openRedPacketWordIcon() {
        return R.drawable.im_msg_red_packet_password_spring;
    }

    public int openRedPacketWordText() {
        return R.string.__res_0x7f1147de;
    }

    public final DmtTextView getRedPacketStatusTv() {
        return this.redPacketStatusTv;
    }

    public final DmtTextView getSubTitleTv() {
        return this.subTitleTv;
    }

    public final DmtTextView getTitleTv() {
        return this.titleTv;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void registerSubscriber() {
        EventCenter.registerJsEventSubscriber(this.updatePromotionRPMessage, this.updateMsgSubscriber);
    }

    public final void unRegisterSubscriber() {
        EventCenter.unregisterJsEventSubscriber(this.updatePromotionRPMessage, this.updateMsgSubscriber);
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        unRegisterSubscriber();
        releaseVideoCover();
        this.hasInitCover = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(BaseRedPacketNewStyleCellLogic.class);
        }
        return null;
    }

    private final void loadDefaultCover() {
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.imItemCover);
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        frescoLoadParams.LJ = R.drawable.im_red_packet_card_bg;
        frescoLoadParams.setCallerId("cause_RedPacketNewStyleViewHolder");
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        unRegisterSubscriber();
        VideoPlayHelper videoPlayHelper = this.videoPlayHelper;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJI(true);
        }
        VideoPlayHelper videoPlayHelper2 = this.videoPlayHelper;
        if (videoPlayHelper2 != null) {
            videoPlayHelper2.LIZ().LJJII();
        }
    }

    public final void releaseVideoCover() {
        KeepSurfaceTextureView keepSurfaceTextureView = this.videoTextureView;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setVisibility(8);
        }
        VideoPlayHelper videoPlayHelper = this.videoPlayHelper;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String groupType;
        GroupSessionInfo groupSessionInfo;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        if (!SystemNoticeMobHelper.LIZIZ(getCurrentMessage())) {
            BaseRedPacketContent baseRedPacketContent = this.content;
            if ((baseRedPacketContent instanceof BaseRedPacketContent) && baseRedPacketContent != null) {
                SessionInfo mSessionInfo = getMSessionInfo();
                if (!(mSessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) mSessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                    groupType = "";
                }
                C1AYN.LJIILL(getCurrentMessage(), baseRedPacketContent, false, groupType);
            }
        }
        VideoPlayHelper videoPlayHelper = this.videoPlayHelper;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJI(true);
        }
        VideoPlayHelper videoPlayHelper2 = this.videoPlayHelper;
        if (videoPlayHelper2 != null) {
            videoPlayHelper2.LJ();
        }
    }

    public final void setRedPacketStatusTv(DmtTextView dmtTextView) {
        this.redPacketStatusTv = dmtTextView;
    }

    public final void setSubTitleTv(DmtTextView dmtTextView) {
        this.subTitleTv = dmtTextView;
    }

    public final void setTitleTv(DmtTextView dmtTextView) {
        this.titleTv = dmtTextView;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    public final boolean isGroupChat(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    private final void setCoverSubTitle(BaseRedPacketContent baseRedPacketContent) {
        String coverSubTitle;
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.oal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (baseRedPacketContent != null) {
            baseRedPacketContent.getCoverType();
            coverSubTitle = baseRedPacketContent.getCoverSubTitle();
        } else {
            coverSubTitle = null;
        }
        new C08WG(context, viewGroup, coverSubTitle, true);
    }

    @Subscribe
    public final void onRedPacketMsgUpdate(C1734130v7Q event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, getCurrentMessage().getUuid())) {
            BaseRedPacketContent baseRedPacketContent = this.content;
            if ((baseRedPacketContent instanceof BaseRedPacketContent) && baseRedPacketContent != null) {
                updateRedPacket(getCurrentMessage(), baseRedPacketContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        View itemView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            itemView = getItemView();
        } else {
            itemView = contentView;
        }
        initViewRefs(itemView);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS610S0200000_34 aLambdaS610S0200000_34 = new ALambdaS610S0200000_34(contentView, (View) this, 27);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS610S0200000_34));
    }

    private final void initViewRefs(View view) {
        this.titleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.subTitleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uqu);
        this.iconIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.redPacketStatusTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vth);
        this.imItemMsgRedPacketBg = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_4_res_0x7f0a5330);
        this.imItemCover = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fca);
        this.imBgItemCover = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxi);
        this.videoTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zbt);
    }

    private final void loadImageCover(BaseRedPacketContent baseRedPacketContent) {
        C1746200vQt c1746200vQt;
        List<C1746200vQt> listLJIIJJI;
        if (this.hasInitCover) {
            return;
        }
        this.hasInitCover = true;
        C577040MdP<? extends BaseRedPacketContent> c577040MdP = this.itemData;
        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        } else {
            c1746200vQt = null;
        }
        if (c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.imItemCover, null, ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_red_packet_card_bg), null, false);
            return;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.imItemCover);
        frescoLoadParams.LIZLLL = baseRedPacketContent.getCoverUrl();
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_red_packet_card_bg);
        frescoLoadParams.setCallerId("cause_RedPacketNewStyleViewHolder");
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        String strLJII = RedPacketUtils.LJII(baseRedPacketContent.getPicturePath(getCurrentMessage()));
        if (TextUtils.isEmpty(strLJII)) {
            return;
        }
        frescoLoadParams.setLowUrl(strLJII);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    public final void initVideoPlayer(String str) {
        String uuid;
        RedPacketUtils.LIZ.getClass();
        int audienceDeviceLevel = DeviceScoreHelper.getAudienceDeviceLevel();
        Integer num = DeviceScoreHelper.LIZLLL;
        if (num != null && audienceDeviceLevel == num.intValue()) {
            return;
        }
        IMRedPacketCommonConfig.LIZ.getClass();
        if (IMRedPacketCommonConfig.LIZ().isVideoCoverDowngrade()) {
            return;
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.videoTextureView;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setVisibility(0);
        }
        Message currentMessage = getCurrentMessage();
        if (currentMessage == null || (uuid = currentMessage.getUuid()) == null) {
            uuid = "";
        }
        VideoPlayHelper videoPlayHelper = new VideoPlayHelper(uuid);
        videoPlayHelper.LIZIZ(this.videoTextureView, str);
        videoPlayHelper.LJI(true);
        this.videoPlayHelper = videoPlayHelper;
    }

    private final void loadCoverBg(BaseRedPacketContent baseRedPacketContent) {
        int iDp2px;
        boolean z;
        FragmentActivity fragmentActivity;
        if (ABIMExperienceOptPart1.LJFF()) {
            iDp2px = MathKt__MathJVMKt.roundToInt(ABIMExperienceOptPart1.LJIIL());
        } else {
            iDp2px = UnitUtils.dp2px(12.0d);
        }
        RoundCornerFrameLayout roundCornerFrameLayout = this.imItemMsgRedPacketBg;
        if (roundCornerFrameLayout != null) {
            roundCornerFrameLayout.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
        }
        String coverId = baseRedPacketContent.getCoverId();
        if (coverId == null) {
            coverId = "";
        }
        String coverUrl = baseRedPacketContent.getCoverUrl();
        if (coverUrl != null && !StringsKt__StringsKt.isBlank(coverUrl)) {
            z = false;
        } else {
            z = true;
        }
        RedPacketCoverManageViewModel redPacketCoverManageViewModelLIZ = null;
        if (z && StringUtilKt.isNotNullOrEmpty(coverId)) {
            releaseVideoCover();
            C2185541AYr.LJI(this.imItemCover, coverId, "im_red_packet_cover.png", 12.0f, null);
            return;
        }
        if (StringUtilKt.isNotNullOrEmpty(baseRedPacketContent.getCoverUrl())) {
            loadImageCover(baseRedPacketContent);
            String strLIZ = C2185431AYg.LIZ().LIZ(coverId);
            if (StringUtilKt.isNotNullOrEmpty(strLIZ)) {
                initVideoPlayer(strLIZ);
                return;
            }
            Context context = getItemView().getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                Lazy<LruCache<String, RedPacketCoverManageResponse>> lazy = RedPacketCoverManageViewModel.d;
                redPacketCoverManageViewModelLIZ = C1734080v7L.LIZ(fragmentActivity);
            }
            this.coverManageViewModel = redPacketCoverManageViewModelLIZ;
            if (redPacketCoverManageViewModelLIZ == null) {
                return;
            }
            redPacketCoverManageViewModelLIZ.al1(coverId, new ALambdaS159S1100000_34(coverId, (String) this, 9));
            return;
        }
        releaseVideoCover();
        loadDefaultCover();
    }

    private final void loadImage(RemoteImageView remoteImageView, String str) {
        if (remoteImageView != null) {
            C2185541AYr c2185541AYr = C2185541AYr.LIZ;
            Context context = remoteImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c2185541AYr.LIZ(context, str, new ALambdaS918S0100000_34(remoteImageView, 772));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19a2, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public void setRedPacketStatusText(DmtTextView dmtTextView, int i) throws Resources.NotFoundException {
        if (dmtTextView != null) {
            try {
                Resources resources = dmtTextView.getResources();
                String string = null;
                if (resources != null) {
                    string = resources.getString(i);
                }
                BaseRedPacketContent baseRedPacketContent = this.content;
                if ((baseRedPacketContent instanceof BaseRedPacketContent) && baseRedPacketContent != null && Intrinsics.areEqual(baseRedPacketContent.isCommandType(), Boolean.TRUE)) {
                    String string2 = dmtTextView.getResources().getString(R.string.__res_0x7f11481d);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    dmtTextView.setText(str);
                    return;
                }
                dmtTextView.setText(string);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI", "seredpac2state", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getExclusiveTitle(com.bytedance.im.core.model.Message r14, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI.getExclusiveTitle(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent):java.lang.String");
    }

    public void updateRedPacket(Message message, BaseRedPacketContent content) throws Resources.NotFoundException {
        String str;
        String str2;
        String title;
        String groupType;
        GroupSessionInfo groupSessionInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(content, "content");
        Map<String, String> localExt = message.getLocalExt();
        if (!localExt.containsKey("a:s_awe_red_packet_state")) {
            str = "unopened";
        } else {
            str = localExt.get("a:s_awe_red_packet_state");
        }
        if (!TextUtils.isEmpty(this.lastRedPacketState) && !TextUtils.equals(this.lastRedPacketState, str)) {
            SessionInfo mSessionInfo = getMSessionInfo();
            if (!(mSessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) mSessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                groupType = "";
            }
            C1AYN.LJIILL(message, content, false, groupType);
        }
        this.lastRedPacketState = str;
        DmtTextView dmtTextView = this.titleTv;
        if (dmtTextView != null) {
            C1AYX c1ayx = RedPacketType.Companion;
            Integer numValueOf = Integer.valueOf(content.getRedPacketType());
            c1ayx.getClass();
            if (C1AYX.LIZ(numValueOf)) {
                RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                DmtTextView dmtTextView2 = this.titleTv;
                redPacketUtils.getClass();
                if (dmtTextView2 != null) {
                    dmtTextView2.setTypeface(Typeface.DEFAULT_BOLD);
                }
                title = getExclusiveTitle(message, content);
            } else {
                RedPacketUtils.LIZ.getClass();
                title = content.getTitle();
                if (title == null || title.length() == 0) {
                    title = C23435090c.LIZJ(R.string.__res_0x7f114820);
                }
            }
            dmtTextView.setText(title);
            if (message.getMsgType() == 140) {
                C05I2.LIZ(dmtTextView, 21.0f);
            }
        }
        String subTitle = content.getSubTitle();
        if (subTitle != null) {
            DmtTextView dmtTextView3 = this.subTitleTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(subTitle);
            }
            DmtTextView dmtTextView4 = this.subTitleTv;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(0);
            }
        }
        RoundCornerFrameLayout roundCornerFrameLayout = this.imItemMsgRedPacketBg;
        if (roundCornerFrameLayout != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                str2 = "#161616";
            } else {
                str2 = "#FFFFFF";
            }
            roundCornerFrameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        }
        if (Intrinsics.areEqual("unopened", str)) {
            RemoteImageView remoteImageView = this.iconIv;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            DmtTextView dmtTextView5 = this.titleTv;
            if (dmtTextView5 != null) {
                dmtTextView5.setMaxLines(2);
            }
            DmtTextView dmtTextView6 = this.titleTv;
            if (dmtTextView6 != null) {
                dmtTextView6.setEllipsize(TextUtils.TruncateAt.END);
            }
            DmtTextView dmtTextView7 = this.redPacketStatusTv;
            if (dmtTextView7 != null) {
                dmtTextView7.setVisibility(0);
            }
            Boolean boolIsCommandType = content.isCommandType();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolIsCommandType, bool)) {
                RemoteImageView remoteImageView2 = this.iconIv;
                if (remoteImageView2 != null) {
                    remoteImageView2.setImageResource(openRedPacketWordIcon());
                }
                DmtTextView dmtTextView8 = this.redPacketStatusTv;
                if (dmtTextView8 != null) {
                    dmtTextView8.setText(openRedPacketWordText());
                }
            } else if (Intrinsics.areEqual(content.isAudioType(), bool)) {
                loadImage(this.iconIv, "/icon/im_msg_red_packet_audio.png");
                DmtTextView dmtTextView9 = this.redPacketStatusTv;
                if (dmtTextView9 != null) {
                    dmtTextView9.setText(R.string.__res_0x7f1147e0);
                }
            } else if (Intrinsics.areEqual(content.isShootType(), bool)) {
                loadImage(this.iconIv, "/icon/im_msg_red_packet_shoot.png");
                DmtTextView dmtTextView10 = this.redPacketStatusTv;
                if (dmtTextView10 != null) {
                    dmtTextView10.setText(R.string.__res_0x7f1147e0);
                }
            } else {
                RemoteImageView remoteImageView3 = this.iconIv;
                if (remoteImageView3 != null) {
                    remoteImageView3.setImageResource(openRedPacketNormalIcon());
                }
                DmtTextView dmtTextView11 = this.redPacketStatusTv;
                if (dmtTextView11 != null) {
                    dmtTextView11.setText(R.string.__res_0x7f1147e0);
                }
            }
            froceDetailWordText();
            RoundCornerFrameLayout roundCornerFrameLayout2 = this.imItemMsgRedPacketBg;
            if (roundCornerFrameLayout2 != null) {
                roundCornerFrameLayout2.setAlpha(1.0f);
            }
            RedPacketUtils redPacketUtils2 = RedPacketUtils.LIZ;
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 830);
            redPacketUtils2.getClass();
            aLambdaS865S0100000_34.invoke();
            return;
        }
        RemoteImageView remoteImageView4 = this.iconIv;
        if (remoteImageView4 != null) {
            remoteImageView4.setVisibility(8);
        }
        RedPacketUtils redPacketUtils3 = RedPacketUtils.LIZ;
        ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(this, 831);
        redPacketUtils3.getClass();
        aLambdaS865S0100000_342.invoke();
        DmtTextView dmtTextView12 = this.titleTv;
        if (dmtTextView12 != null) {
            dmtTextView12.setMaxLines(2);
        }
        DmtTextView dmtTextView13 = this.titleTv;
        if (dmtTextView13 != null) {
            dmtTextView13.setEllipsize(TextUtils.TruncateAt.END);
        }
        DmtTextView dmtTextView14 = this.redPacketStatusTv;
        if (dmtTextView14 != null) {
            dmtTextView14.setVisibility(0);
        }
        RoundCornerFrameLayout roundCornerFrameLayout3 = this.imItemMsgRedPacketBg;
        if (roundCornerFrameLayout3 != null) {
            roundCornerFrameLayout3.setAlpha(0.6f);
        }
        if (Intrinsics.areEqual("opened", str)) {
            setRedPacketStatusText(this.redPacketStatusTv, R.string.__res_0x7f11481a);
        } else if (Intrinsics.areEqual("none_left", str)) {
            setRedPacketStatusText(this.redPacketStatusTv, R.string.__res_0x7f11481c);
        } else {
            if (!Intrinsics.areEqual("expired", str)) {
                return;
            }
            setRedPacketStatusText(this.redPacketStatusTv, R.string.__res_0x7f11481b);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((BaseRedPacketNewStyleCellUI<S>) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(S state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        C0MXR<?> c0mxr;
        C577040MdP<? extends BaseRedPacketContent> c577040MdP;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C577040MdP) {
            c577040MdP = (C577040MdP) c0mxr;
        } else {
            c577040MdP = null;
        }
        this.itemData = c577040MdP;
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        setCurrentMessage(msg);
        this.content = state.getContent();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        this.lastRedPacketState = null;
        this.geckoChannelPath = C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_redpacket_bg_picture");
        BaseRedPacketContent baseRedPacketContent = this.content;
        if (baseRedPacketContent != null) {
            updateRedPacket(getCurrentMessage(), baseRedPacketContent);
            loadCoverBg(baseRedPacketContent);
            setCoverSubTitle(baseRedPacketContent);
        }
    }
}
