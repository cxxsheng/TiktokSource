package com.ss.android.ugc.aweme.fund.redpacket.card;

import X.C08WG;
import X.C1734020v7F;
import X.C1734080v7L;
import X.C1734130v7Q;
import X.C1746200vQt;
import X.C1754270vdu;
import X.C1AYN;
import X.C2185431AYg;
import X.C2185541AYr;
import X.C559630LqQ;
import X.C575070MaE;
import X.C577040MdP;
import X.InterfaceC1702290uI4;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LruCache;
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
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.model.PromotionStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public abstract class BaseRedPacketNewStyleViewHolder<T extends C577040MdP<? extends BaseRedPacketContent>> extends BasicViewHolder<T> {
    public RoundCornerFrameLayout M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public RemoteImageView P4;
    public DmtTextView Q4;
    public String R4;
    public RemoteImageView S4;
    public ImageView T4;
    public KeepSurfaceTextureView U4;
    public final InterfaceC1702290uI4 V4;
    public final String W4;
    public VideoPlayHelper X4;
    public boolean Y4;
    public final String Z4;
    public final C1734020v7F a5;

    public void o4(BaseRedPacketContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    public void p4() {
    }

    public int r4() {
        return R.drawable.im_msg_red_packet_open_spring;
    }

    public int s4() {
        return R.drawable.im_msg_red_packet_password_spring;
    }

    public int t4() {
        return R.string.__res_0x7f1147de;
    }

    public final void u4() {
        KeepSurfaceTextureView keepSurfaceTextureView = this.U4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setVisibility(8);
        }
        VideoPlayHelper videoPlayHelper = this.X4;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        EventCenter.unregisterJsEventSubscriber(this.Z4, this.a5);
        u4();
        this.Y4 = false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber(this.Z4, this.a5);
        VideoPlayHelper videoPlayHelper = this.X4;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJI(true);
        }
        VideoPlayHelper videoPlayHelper2 = this.X4;
        if (videoPlayHelper2 != null) {
            videoPlayHelper2.LIZ().LJJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        String groupType;
        GroupSessionInfo groupSessionInfo;
        super.onAttachedToWindow();
        if (!SystemNoticeMobHelper.LIZIZ(Z2())) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof BaseRedPacketContent) && baseContent != null) {
                SessionInfo sessionInfo = this.n4;
                if (!(sessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) sessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                    groupType = "";
                }
                C1AYN.LJIILL(Z2(), baseContent, false, groupType);
            }
        }
        EventBusWrapper.register(this);
        VideoPlayHelper videoPlayHelper = this.X4;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJI(true);
        }
        VideoPlayHelper videoPlayHelper2 = this.X4;
        if (videoPlayHelper2 != null) {
            videoPlayHelper2.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View itemView;
        super.s3();
        final View view = this.y;
        if (view == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        } else {
            itemView = view;
        }
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uqu);
        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.Q4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vth);
        this.M4 = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_4_res_0x7f0a5330);
        this.S4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
        this.T4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bxi);
        this.U4 = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zbt);
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, BaseRedPacketNewStyleViewHolder$initView$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:87:0x0191  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder$initView$1 r11, android.view.View r12) {
                    /*
                        Method dump skipped, instructions count: 631
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder$initView$1.LIZ(com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder$initView$1, android.view.View):void");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0v7F] */
    public BaseRedPacketNewStyleViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.V4 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
        this.W4 = "RedPacketNewStyleViewHolder";
        this.Z4 = "updatePromotionRPMessage";
        this.a5 = new JsEventSubscriber(this) { // from class: X.0v7F
            public final /* synthetic */ BaseRedPacketNewStyleViewHolder<T> a;

            {
                this.a = this;
            }

            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String jSONString;
                String strOptString;
                String str;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String str2 = this.a.W4;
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
                    if (TextUtils.equals(strOptString, String.valueOf(this.a.Z2().getMsgId()))) {
                        Map<String, String> localExt = this.a.Z2().getLocalExt();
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
                        Message messageZ2 = this.a.Z2();
                        final BaseRedPacketNewStyleViewHolder<T> baseRedPacketNewStyleViewHolder = this.a;
                        IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0v7I
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String statusMsg;
                                String str3 = baseRedPacketNewStyleViewHolder.W4;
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
                                BaseRedPacketContent baseRedPacketContent;
                                BaseRedPacketNewStyleViewHolder<T> baseRedPacketNewStyleViewHolder2 = baseRedPacketNewStyleViewHolder;
                                BaseContent baseContent = baseRedPacketNewStyleViewHolder2.C1;
                                if ((baseContent instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) baseContent) != null) {
                                    baseRedPacketNewStyleViewHolder2.w4(baseRedPacketNewStyleViewHolder2.Z2(), baseRedPacketContent);
                                }
                            }
                        };
                        UpdateMessageParam.LJIIIIZZ.getClass();
                        UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                        builder.LIZLLL = true;
                        messageOperatorImplLIZ.LJIILIIL(messageZ2, iRequestListener, builder.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.BaseRedPacketNewStyleViewHolder$updateMsgSubscriber$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                    String str3 = this.a.W4;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("JsonSyntaxException: ");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    sb2.append(Unit.INSTANCE);
                    C0MRZ.LIZIZ(str3, StringBuilderCache.release(sb2));
                    C559630LqQ.LJI(e, false, false, 14);
                }
            }
        };
    }

    @Subscribe
    public final void onRedPacketMsgUpdate(C1734130v7Q event) throws Resources.NotFoundException {
        BaseRedPacketContent baseRedPacketContent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, Z2().getUuid())) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) baseContent) != null) {
                w4(Z2(), baseRedPacketContent);
            }
        }
    }

    public final void q4(String str) {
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
        KeepSurfaceTextureView keepSurfaceTextureView = this.U4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setVisibility(0);
        }
        Message messageZ2 = Z2();
        if (messageZ2 == null || (uuid = messageZ2.getUuid()) == null) {
            uuid = "";
        }
        VideoPlayHelper videoPlayHelper = new VideoPlayHelper(uuid);
        videoPlayHelper.LIZIZ(this.U4, str);
        videoPlayHelper.LJI(true);
        this.X4 = videoPlayHelper;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MIb
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (ImRefMsgUIOptExp.LIZ()) {
                    return true;
                }
                return this instanceof C0MFT;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public void v4(DmtTextView dmtTextView, int i) throws Resources.NotFoundException {
        BaseRedPacketContent baseRedPacketContent;
        if (dmtTextView != null) {
            try {
                Resources resources = dmtTextView.getResources();
                String string = null;
                if (resources != null) {
                    string = resources.getString(i);
                }
                BaseContent baseContent = this.C1;
                if ((baseContent instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) baseContent) != null && Intrinsics.areEqual(baseRedPacketContent.isCommandType(), Boolean.TRUE)) {
                    String string2 = dmtTextView.getResources().getString(R.string.__res_0x7f11481d);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    dmtTextView.setText(str);
                    return;
                }
                dmtTextView.setText(string);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.bas85", "seredpac2state", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w4(com.bytedance.im.core.model.Message r21, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder.w4(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        FragmentActivity fragmentActivity;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        this.R4 = null;
        C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_redpacket_bg_picture");
        BaseRedPacketContent baseRedPacketContent = (BaseRedPacketContent) item.LIZIZ;
        if (baseRedPacketContent != null) {
            w4(item.LIZ, baseRedPacketContent);
            int iDp2px = UnitUtils.dp2px(12.0d);
            RoundCornerFrameLayout roundCornerFrameLayout = this.M4;
            if (roundCornerFrameLayout != null) {
                roundCornerFrameLayout.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
            }
            String coverId = baseRedPacketContent.getCoverId();
            if (coverId == null) {
                coverId = "";
            }
            String coverUrl = baseRedPacketContent.getCoverUrl();
            if ((coverUrl == null || StringsKt__StringsKt.isBlank(coverUrl)) && StringUtilKt.isNotNullOrEmpty(coverId)) {
                u4();
                C2185541AYr.LJI(this.S4, coverId, "im_red_packet_cover.png", 12.0f, null);
            } else if (StringUtilKt.isNotNullOrEmpty(baseRedPacketContent.getCoverUrl())) {
                if (!this.Y4) {
                    this.Y4 = true;
                    C577040MdP c577040MdP = (C577040MdP) this.v2;
                    if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                        ImFrescoHelper.LJIIIZ(c1746200vQt, this.S4, null, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_red_packet_card_bg), null, false);
                    } else {
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.S4);
                        frescoLoadParams.LIZLLL = baseRedPacketContent.getCoverUrl();
                        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
                        frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_red_packet_card_bg);
                        frescoLoadParams.setCallerId("cause_RedPacketNewStyleViewHolder");
                        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
                        String strLJII = RedPacketUtils.LJII(baseRedPacketContent.getPicturePath(Z2()));
                        if (!TextUtils.isEmpty(strLJII)) {
                            frescoLoadParams.setLowUrl(strLJII);
                            ImFrescoHelper.loadFresco(frescoLoadParams);
                        }
                    }
                }
                String strLIZ = C2185431AYg.LIZ().LIZ(coverId);
                if (StringUtilKt.isNotNullOrEmpty(strLIZ)) {
                    q4(strLIZ);
                } else {
                    Context context = this.itemView.getContext();
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        Lazy<LruCache<String, RedPacketCoverManageResponse>> lazy = RedPacketCoverManageViewModel.d;
                        RedPacketCoverManageViewModel redPacketCoverManageViewModelLIZ = C1734080v7L.LIZ(fragmentActivity);
                        if (redPacketCoverManageViewModelLIZ != null) {
                            redPacketCoverManageViewModelLIZ.al1(coverId, new ALambdaS159S1100000_34(coverId, (String) this, (BaseRedPacketNewStyleViewHolder<C577040MdP<? extends BaseRedPacketContent>>) 0));
                        }
                    }
                }
            } else {
                u4();
                FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.S4);
                frescoLoadParams2.setConfig(Bitmap.Config.RGB_565);
                frescoLoadParams2.LJ = R.drawable.im_red_packet_card_bg;
                frescoLoadParams2.setCallerId("cause_RedPacketNewStyleViewHolder");
                ImFrescoHelper.loadFresco(frescoLoadParams2);
            }
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oal);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            baseRedPacketContent.getCoverType();
            new C08WG(context2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, baseRedPacketContent.getCoverSubTitle(), true);
        }
    }
}
