package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketexchange;

import X.C05I4;
import X.C0FQE;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C1703830uKY;
import X.C1707420uQL;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C559630LqQ;
import X.C581710Mkw;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.ExchangeUserInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.RedPacketExchangeCmdModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.fund.redpacket.widget.AvatarListOverlapView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketExchangeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class RedPacketExchangeCellUI extends AbsCellUI<RedPacketExchangeState> {
    public static final C1707420uQL Companion = new Object() { // from class: X.0uQL
    };
    public RedPacketExchangeContent content;
    public CountDownTimer countDownTimer;
    public Message currentMessage;
    public int exchangeStatus;
    public boolean isSelfMessage;
    public C1703830uKY itemData;
    public RedPacketExchangeCmdModel model;
    public boolean notRequire;
    public final Lazy mask$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 845));
    public final Lazy statusTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 846));
    public final Lazy avatarListView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 840));
    public final Lazy imItemCover$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 843));
    public final Lazy exchangeIcon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 842));
    public final Lazy exchangeBottomIcon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 841));
    public final Lazy imItemMsgRedPacketBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 844));
    public String uid = "";

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    @JvmStatic
    public static final int getCmdStatusByDetail(int i) {
        Companion.getClass();
        return i != 1 ? 3 : 2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final AvatarListOverlapView getAvatarListView() {
        return (AvatarListOverlapView) this.avatarListView$delegate.getValue();
    }

    private final ImageView getExchangeBottomIcon() {
        return (ImageView) this.exchangeBottomIcon$delegate.getValue();
    }

    private final RemoteImageView getExchangeIcon() {
        return (RemoteImageView) this.exchangeIcon$delegate.getValue();
    }

    private final RemoteImageView getImItemCover() {
        return (RemoteImageView) this.imItemCover$delegate.getValue();
    }

    private final RoundCornerFrameLayout getImItemMsgRedPacketBg() {
        Object value = this.imItemMsgRedPacketBg$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RoundCornerFrameLayout) value;
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final View getMask() {
        return (View) this.mask$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final TextView getStatusTv() {
        return (TextView) this.statusTv$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    private final C1703830uKY getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fund.redpacket.card.RedPacketExchangeData");
        return (C1703830uKY) c0mxr;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(RedPacketExchangeCellLogic.class);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleStatusBackUp() {
        RedPacketExchangeContent redPacketExchangeContent;
        long jLongValue;
        Long endTime;
        C1703830uKY c1703830uKY = this.itemData;
        if (c1703830uKY != null) {
            redPacketExchangeContent = (RedPacketExchangeContent) c1703830uKY.LIZIZ;
        } else {
            redPacketExchangeContent = null;
        }
        if ((redPacketExchangeContent instanceof RedPacketExchangeContent) && redPacketExchangeContent != null && (endTime = redPacketExchangeContent.getEndTime()) != null) {
            jLongValue = endTime.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jLongValue * 1000;
        if (j > C581710Mkw.LIZ()) {
            CountDownTimer countDownTimer = this.countDownTimer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            final long jLIZ = j - C581710Mkw.LIZ();
            this.countDownTimer = new CountDownTimer(jLIZ) { // from class: X.0uQO
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.handleStatus(3, null);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    long j3 = j2 / 1000;
                    long j4 = 60;
                    String formatTime = this.LIZ.getFormatTime(j3 / j4);
                    String formatTime2 = this.LIZ.getFormatTime(j3 % j4);
                    TextView statusTv = this.LIZ.getStatusTv();
                    if (statusTv != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(formatTime);
                        sb.append(':');
                        sb.append(formatTime2);
                        sb.append(" 分钟后结束");
                        statusTv.setText(StringBuilderCache.release(sb));
                    }
                }
            };
            View mask = getMask();
            if (mask != null) {
                mask.setVisibility(8);
            }
            CountDownTimer countDownTimer2 = this.countDownTimer;
            if (countDownTimer2 != null) {
                android_os_CountDownTimer_fork_by_transmit_start(countDownTimer2);
                return;
            }
            return;
        }
        handleStatus(3, null);
    }

    private final int getMobStatus() {
        List<ExchangeUserInfo> listLIZJ;
        RedPacketExchangeCmdModel redPacketExchangeCmdModel;
        List<ExchangeUserInfo> listLIZJ2;
        int i = this.exchangeStatus;
        if (i != 1 && i != 2) {
            if ((i == 3 || i == 4) && (redPacketExchangeCmdModel = this.model) != null && (listLIZJ2 = redPacketExchangeCmdModel.LIZJ()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ2, 10));
                Iterator<T> it = listLIZJ2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ExchangeUserInfo) it.next()).LIZIZ());
                }
                if (arrayList.contains(Long.valueOf(Long.parseLong(C0FQE.LIZ())))) {
                    return 3;
                }
            }
            return 2;
        }
        RedPacketExchangeCmdModel redPacketExchangeCmdModel2 = this.model;
        if (redPacketExchangeCmdModel2 == null || (listLIZJ = redPacketExchangeCmdModel2.LIZJ()) == null) {
            return 0;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
        Iterator<T> it2 = listLIZJ.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ExchangeUserInfo) it2.next()).LIZIZ());
        }
        if (!arrayList2.contains(Long.valueOf(Long.parseLong(C0FQE.LIZ())))) {
            return 0;
        }
        return 1;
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

    public final String getFormatTime(long j) {
        if (j >= 10) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('0');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(38);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aFLambdaS426S0000000_13));
    }

    public final void loadItemCover(final RemoteImageView remoteImageView, final String str) {
        if (remoteImageView != null) {
            if (remoteImageView.getWidth() <= 0) {
                TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.0uQK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.loadItemCover(remoteImageView, str);
                    }
                });
            } else {
                loadImage(remoteImageView, str, -1, Bitmap.Config.ARGB_8888);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19a1, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void handleStatus(int i, final RedPacketExchangeCmdModel redPacketExchangeCmdModel) {
        long jLongValue;
        ArrayList arrayList;
        int size;
        List<ExchangeUserInfo> listLIZJ;
        String str;
        boolean z;
        List<ExchangeUserInfo> listLIZJ2;
        List<ExchangeUserInfo> listLIZJ3;
        Message message;
        Map<String, String> localExt;
        Long lLIZ;
        if (redPacketExchangeCmdModel != null && (lLIZ = redPacketExchangeCmdModel.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jLongValue * 1000;
        String strRelease = null;
        if (i != 1 && i != 2) {
            if (i == 3 || i == 4) {
                C1703830uKY c1703830uKY = this.itemData;
                if (c1703830uKY != null && (message = c1703830uKY.LIZ) != null && (localExt = message.getLocalExt()) != null) {
                    str = localExt.get("a:s_awe_red_packet_state");
                } else {
                    str = null;
                }
                if (redPacketExchangeCmdModel != null && (listLIZJ2 = redPacketExchangeCmdModel.LIZJ()) != null) {
                    Iterator<T> it = listLIZJ2.iterator();
                    z = false;
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(String.valueOf(((ExchangeUserInfo) it.next()).LIZIZ()), C0FQE.LIZ()) && (listLIZJ3 = redPacketExchangeCmdModel.LIZJ()) != null && listLIZJ3.size() > 1) {
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && z) {
                    View mask = getMask();
                    if (mask != null) {
                        mask.setVisibility(8);
                    }
                    CountDownTimer countDownTimer = this.countDownTimer;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    RemoteImageView exchangeIcon = getExchangeIcon();
                    if (exchangeIcon != null) {
                        exchangeIcon.setVisibility(0);
                    }
                    loadImage(getExchangeIcon(), "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/redpacket/exchange/im_msg_exchange_redpacket.png", -1, Bitmap.Config.ARGB_8888);
                    ImageView exchangeBottomIcon = getExchangeBottomIcon();
                    if (exchangeBottomIcon != null) {
                        exchangeBottomIcon.setImageDrawable(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_red_packet_spring_panel_bottom_bg));
                    }
                    TextView statusTv = getStatusTv();
                    if (statusTv != null) {
                        statusTv.setText(getItemView().getContext().getResources().getString(R.string.__res_0x7f112c55));
                    }
                } else {
                    View mask2 = getMask();
                    if (mask2 != null) {
                        mask2.setVisibility(0);
                    }
                    CountDownTimer countDownTimer2 = this.countDownTimer;
                    if (countDownTimer2 != null) {
                        countDownTimer2.cancel();
                    }
                    RemoteImageView exchangeIcon2 = getExchangeIcon();
                    if (exchangeIcon2 != null) {
                        exchangeIcon2.setVisibility(8);
                    }
                    ImageView exchangeBottomIcon2 = getExchangeBottomIcon();
                    if (exchangeBottomIcon2 != null) {
                        exchangeBottomIcon2.setImageDrawable(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_red_packet_spring_over_panel_bottom_bg));
                    }
                    TextView statusTv2 = getStatusTv();
                    if (statusTv2 != null) {
                        statusTv2.setText(getItemView().getContext().getResources().getString(R.string.__res_0x7f112c54));
                    }
                }
            }
        } else {
            if (C581710Mkw.LIZ() >= j) {
                this.exchangeStatus = 3;
                handleStatus(3, redPacketExchangeCmdModel);
                return;
            }
            RemoteImageView exchangeIcon3 = getExchangeIcon();
            if (exchangeIcon3 != null) {
                exchangeIcon3.setVisibility(0);
            }
            loadImage(getExchangeIcon(), "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/redpacket/exchange/im_msg_exchange_redpacket.png", -1, Bitmap.Config.ARGB_8888);
            ImageView exchangeBottomIcon3 = getExchangeBottomIcon();
            if (exchangeBottomIcon3 != null) {
                exchangeBottomIcon3.setImageDrawable(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_red_packet_spring_panel_bottom_bg));
            }
            View mask3 = getMask();
            if (mask3 != null) {
                mask3.setVisibility(8);
            }
            CountDownTimer countDownTimer3 = this.countDownTimer;
            if (countDownTimer3 != null) {
                countDownTimer3.cancel();
            }
            final long jLIZ = j - C581710Mkw.LIZ();
            CountDownTimer countDownTimer4 = new CountDownTimer(jLIZ) { // from class: X.0uQN
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.handleStatus(3, redPacketExchangeCmdModel);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    long j3 = j2 / 1000;
                    long j4 = 60;
                    String formatTime = this.LIZ.getFormatTime(j3 / j4);
                    String formatTime2 = this.LIZ.getFormatTime(j3 % j4);
                    TextView statusTv3 = this.LIZ.getStatusTv();
                    if (statusTv3 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(formatTime);
                        sb.append(':');
                        sb.append(formatTime2);
                        sb.append(" 分钟后结束");
                        statusTv3.setText(StringBuilderCache.release(sb));
                    }
                }
            };
            this.countDownTimer = countDownTimer4;
            android_os_CountDownTimer_fork_by_transmit_start(countDownTimer4);
        }
        if (redPacketExchangeCmdModel != null && (listLIZJ = redPacketExchangeCmdModel.LIZJ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            Iterator<T> it2 = listLIZJ.iterator();
            while (it2.hasNext()) {
                arrayList.add(AppImageUri.parse(((ExchangeUserInfo) it2.next()).LIZ()));
            }
        } else {
            arrayList = new ArrayList();
        }
        AvatarListOverlapView avatarListView = getAvatarListView();
        if (avatarListView != null) {
            if (arrayList.size() > 4) {
                size = 4;
            } else {
                size = arrayList.size();
            }
            avatarListView.setMaxAvatarNumber(size);
            avatarListView.setAvatarSize(32.0f);
            avatarListView.setZAlignment(1);
            if (arrayList.size() > 4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(arrayList.size() - 4);
                strRelease = StringBuilderCache.release(sb);
            }
            avatarListView.setLastTipLabel(strRelease);
        }
        AvatarListOverlapView avatarListView2 = getAvatarListView();
        if (avatarListView2 != null) {
            avatarListView2.LIZIZ(arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((RedPacketExchangeState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00eb -> B:37:0x00aa). Please report as a decompilation issue!!! */
    public void onBindState(RedPacketExchangeState state, int i, List<? extends Object> payloads) {
        Object obj;
        String localExtValue;
        int iIntValue;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C1703830uKY c1703830uKY = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C1703830uKY) {
            c1703830uKY = (C1703830uKY) obj;
        }
        this.itemData = c1703830uKY;
        Message msg$aweme_fund_impl_release = state.getMsg$aweme_fund_impl_release();
        Intrinsics.checkNotNull(msg$aweme_fund_impl_release);
        setCurrentMessage(msg$aweme_fund_impl_release);
        this.content = state.getContent$aweme_fund_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        long jCurrentTimeMillis = System.currentTimeMillis();
        loadItemCover(getImItemCover(), "https://sf3-cdn-tos.douyinstatic.com/obj/im-resource/im_exchange_red_packet_cover%403x.png");
        RemoteImageView imItemCover = getImItemCover();
        if (imItemCover != null && (hierarchy = imItemCover.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(12.0f, 12.0f, 0.0f, 0.0f));
        }
        int iDp2px = UnitUtils.dp2px(12.0d);
        RoundCornerFrameLayout imItemMsgRedPacketBg = getImItemMsgRedPacketBg();
        if (imItemMsgRedPacketBg != null) {
            imItemMsgRedPacketBg.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
        }
        Message message = getItem().LIZ;
        if (message.getExtValue("a:exchange_rp") != null) {
            this.notRequire = true;
            this.exchangeStatus = 3;
            localExtValue = message.getExtValue("a:exchange_rp");
        } else {
            this.notRequire = false;
            localExtValue = message.getLocalExtValue("a:exchange_update");
        }
        RedPacketExchangeCmdModel redPacketExchangeCmdModel = this.model;
        if (redPacketExchangeCmdModel != null && localExtValue == null) {
            Integer numLIZIZ = redPacketExchangeCmdModel.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = this.exchangeStatus;
            }
            handleStatus(iIntValue, this.model);
        } else {
            try {
                RedPacketExchangeCmdModel redPacketExchangeCmdModel2 = (RedPacketExchangeCmdModel) GsonUtil.LIZ(localExtValue, RedPacketExchangeCmdModel.class);
                this.model = redPacketExchangeCmdModel2;
                if (redPacketExchangeCmdModel2 != null) {
                    Integer numLIZIZ2 = redPacketExchangeCmdModel2.LIZIZ();
                    Intrinsics.checkNotNull(numLIZIZ2);
                    int iIntValue2 = numLIZIZ2.intValue();
                    this.exchangeStatus = iIntValue2;
                    handleStatus(iIntValue2, this.model);
                } else {
                    handleStatusBackUp();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.redpacketexchange.RedPacketExchangeCellUI", "obista1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "duration_bind");
        C1866710yZG.LJFF("exchange_red_packet_pef", c1849320y7D.builder());
    }

    private final void loadImage(RemoteImageView remoteImageView, String str, Integer num, Bitmap.Config config) {
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(str);
            frescoLoadParams.LIZLLL = str;
        }
        if (num != null && num.intValue() > 0) {
            frescoLoadParams.LJ = num.intValue();
        }
        frescoLoadParams.setConfig(config);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }
}
