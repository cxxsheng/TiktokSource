package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet;

import X.C010T;
import X.C1299040jnf;
import X.C1708670uSM;
import X.C1730500v1Z;
import X.C1732790v5G;
import X.C1736770vBg;
import X.C1736950vBy;
import X.C1740710vI2;
import X.C1745790vQE;
import X.C1745830vQI;
import X.C1745870vQM;
import X.C1849320y7D;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C2323301Fq9;
import X.C405650Foe;
import X.C518620KFl;
import X.C558280LoF;
import X.C559630LqQ;
import X.C575070MaE;
import X.C579310Mh4;
import X.C853520XTn;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC1745860vQL;
import X.InterfaceC1745940vQT;
import X.InterfaceC20453814tx;
import X.InterfaceC2323371FqG;
import Y.ACListenerS45S0100000_8;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ABBulletCardResetExp;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp;
import com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IContainerView;
import com.ss.android.ugc.aweme.im.bullet.bean.CardInfo;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo;
import com.ss.android.ugc.aweme.im.business.chat.feature.debug.BulletDebugApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletRoundedCardLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenu;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.widget.MsgTimeLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class BulletViewHolder extends BasicViewHolder<C1730500v1Z> implements InterfaceC20453814tx, IBulletLifeCycle {
    public FrameLayout M4;
    public InterfaceC1745860vQL N4;
    public BulletRoundedCardLayout O4;
    public C1745790vQE P4;
    public Fragment Q4;
    public final InterfaceC1745940vQT R4;
    public BulletMsgBlockStatusManager S4;
    public String T4;
    public String U4;
    public final IBulletService V4;
    public final C2323301Fq9 W4;
    public boolean X4;
    public final ChatListStillServiceLogic Y4;
    public ILynxClientDelegate Z4;
    public C1745870vQM a5;
    public final HashMap<String, String> b5;
    public boolean c5;

    @Override // X.InterfaceC20453814tx
    public final void destroy() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.Z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x02a3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3 != null ? r3.get("shop_coupon_card") : null, "0") != false) goto L138;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[PHI: r8
      0x0071: PHI (r8v13 com.bytedance.im.core.model.Conversation) = (r8v12 com.bytedance.im.core.model.Conversation), (r8v14 com.bytedance.im.core.model.Conversation) binds: [B:15:0x0055, B:19:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0a87  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0331 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0129  */
    /* JADX WARN: Type inference failed for: r11v10, types: [X.0vQL, com.ss.android.ugc.aweme.im.bullet.api.IContainerView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r41v0, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r4v99 */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r42, int r43, java.util.List r44) {
        /*
            Method dump skipped, instructions count: 2729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
        IMLog.i("onOpen");
    }

    @Override // X.InterfaceC20453814tx
    public final void stop() throws JSONException {
        u4(false);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        IMBulletService.LJIILIIL().LJIIL("onBulletViewCreate");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        Integer numValueOf;
        BaseContent baseContent = this.C1;
        if (baseContent != null) {
            numValueOf = Integer.valueOf(baseContent.getType());
        } else {
            numValueOf = null;
        }
        return MessageConfManager.LJIIJJI(110, numValueOf, MessageMenu.Like);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final boolean isMsgSender() {
        ImBulletViewContent imBulletViewContent;
        T t2 = this.v2;
        if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null && Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE)) {
            return false;
        }
        return super.isMsgSender();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702770uIq
    public final Map<String, String> mobExt() {
        String cacheFrom;
        InterfaceC1745860vQL interfaceC1745860vQL = this.N4;
        if (interfaceC1745860vQL != null) {
            cacheFrom = interfaceC1745860vQL.getCacheFrom();
        } else {
            cacheFrom = null;
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_from", String.valueOf(cacheFrom)));
    }

    @Override // X.InterfaceC20453814tx
    public final void play() throws JSONException {
        if (Z2().getMsgId() == 0) {
            this.c5 = true;
        } else {
            u4(true);
        }
    }

    @Override // X.InterfaceC20453814tx
    public final Rect getLocation() {
        View view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        Object obj = this.N4;
        if ((obj instanceof FrameLayout) && (view = (View) obj) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i = iArr[0];
            rect.set(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
        }
        return rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20453814tx
    public final String getRoomOwnerId() {
        String str;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        T t2 = this.v2;
        if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.card_key;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "msg_live")) {
            String uuid = Z2().getUuid();
            Intrinsics.checkNotNull(uuid);
            return uuid;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        String cardKey;
        String cardType;
        String str;
        InterfaceC1745940vQT interfaceC1745940vQT;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        String messageId;
        ClientData clientData;
        MessageInfo messageInfo;
        ClientData clientData2;
        CardInfo cardInfo;
        ClientData clientData3;
        CardInfo cardInfo2;
        super.onDetachedFromWindow();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("type", "hide");
        pairArr[1] = TuplesKt.to("from", "vh");
        C1745870vQM c1745870vQM = this.a5;
        if (c1745870vQM != null && (clientData3 = c1745870vQM.LIZIZ) != null && (cardInfo2 = clientData3.getCardInfo()) != null) {
            cardKey = cardInfo2.getCardKey();
        } else {
            cardKey = null;
        }
        pairArr[2] = TuplesKt.to("card_key", String.valueOf(cardKey));
        C1745870vQM c1745870vQM2 = this.a5;
        if (c1745870vQM2 != null && (clientData2 = c1745870vQM2.LIZIZ) != null && (cardInfo = clientData2.getCardInfo()) != null) {
            cardType = cardInfo.getCardType();
        } else {
            cardType = null;
        }
        pairArr[3] = TuplesKt.to("card_type", String.valueOf(cardType));
        C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr));
        IBulletService iBulletService = this.V4;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vh-onDetachedFromWindow:msgId:");
            C1745870vQM c1745870vQM3 = this.a5;
            if (c1745870vQM3 == null || (clientData = c1745870vQM3.LIZIZ) == null || (messageInfo = clientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
                messageId = "";
            }
            sb.append(messageId);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        T t2 = this.v2;
        if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.card_key;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "msg_live") && (interfaceC1745940vQT = this.R4) != null) {
            interfaceC1745940vQT.LIZIZ(this);
        }
        InterfaceC1745860vQL interfaceC1745860vQL = this.N4;
        if (interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setMBulletLifeCycle(null);
        }
        this.X4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        FrameLayout frameLayout;
        InterfaceC1745860vQL interfaceC1745860vQL;
        View view;
        BulletRoundedCardLayout bulletRoundedCardLayout;
        Object systemService;
        WindowManager windowManager;
        Activity activity;
        Display defaultDisplay;
        super.s3();
        View view2 = this.y;
        if (view2 == null || (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rl5)) == null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
        }
        this.M4 = frameLayout;
        View view3 = this.y;
        if (view3 != null) {
            Intrinsics.checkNotNull(view3);
            interfaceC1745860vQL = (InterfaceC1745860vQL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cr__res_0x7f0a166e);
        } else {
            interfaceC1745860vQL = (InterfaceC1745860vQL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cr__res_0x7f0a166e);
        }
        this.N4 = interfaceC1745860vQL;
        Fragment fragment = null;
        if (interfaceC1745860vQL instanceof FrameLayout) {
            view = (View) interfaceC1745860vQL;
        } else {
            view = null;
        }
        if (view != null) {
            view.setVisibility(0);
        }
        View view4 = this.y;
        if (view4 != null) {
            Intrinsics.checkNotNull(view4);
            bulletRoundedCardLayout = (BulletRoundedCardLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b_p_res_0x7f0a12b7);
        } else {
            bulletRoundedCardLayout = (BulletRoundedCardLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b_p_res_0x7f0a12b7);
        }
        this.O4 = bulletRoundedCardLayout;
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            systemService = activityLJ.getSystemService("window");
        } else {
            systemService = null;
        }
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        p4(this.N4, true);
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        c1736950vByLIZJ.getClass();
        Fragment fragmentLIZJ = C1736950vBy.LIZJ(activity);
        SessionInfo sessionInfo = this.n4;
        if ((sessionInfo != null && sessionInfo.getLoadingByFragmentInFullScreen()) || fragmentLIZJ != null) {
            fragment = fragmentLIZJ;
        } else {
            IBulletService iBulletService = this.V4;
            if (iBulletService != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lifecycleOwner是空, ");
                sb.append(fragmentLIZJ);
                iBulletService.LJIIL(StringBuilderCache.release(sb));
            }
        }
        this.Q4 = fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b_p_res_0x7f0a12b7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS45S0100000_8(this, 18));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnLongClickListener() { // from class: X.051i
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view5) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view5);
                    }
                    OperateMonitor.onLongClick(view5, ViewOnLongClickListenerC13275051i.class.getName());
                    return LIZ(this, view5);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13275051i viewOnLongClickListenerC13275051i, View view5) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(viewOnLongClickListenerC13275051i.toString());
                            sb2.append(',');
                            if (view5 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.bul.BulletViewHolder$initView$2$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_bullet_BulletViewHolder$initView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ContentViewContainer contentViewContainer = viewOnLongClickListenerC13275051i.a.x;
                    if (contentViewContainer != null) {
                        contentViewContainer.LIZ.performLongClick();
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        BulletRoundedCardLayout bulletRoundedCardLayout2 = this.O4;
        if (bulletRoundedCardLayout2 != null) {
            bulletRoundedCardLayout2.setOnDoubleTapListener(new ALambdaS918S0100000_34(this, 639));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        InterfaceC1745860vQL interfaceC1745860vQL;
        super.unbind();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cr__res_0x7f0a166e);
        BulletRoundedCardLayout bulletRoundedCardLayout = this.O4;
        Object obj = null;
        if ((bulletRoundedCardLayout instanceof ViewGroup) && bulletRoundedCardLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletRoundedCardLayout, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (ImFixLeakSetting.LIZ()) {
            IBulletService iBulletService = this.V4;
            if (iBulletService != null) {
                iBulletService.LJIIL("removeView and clear mBulletLifeCycle and mBusinessLoadLifecycle 3");
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1745860vQL) {
                interfaceC1745860vQL = (InterfaceC1745860vQL) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                interfaceC1745860vQL = null;
            }
            q4(interfaceC1745860vQL, "3");
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1745860vQL) {
            obj = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        if (obj != null) {
            ((IContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setCacheFrom("recycle");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.U4);
            sb.append('_');
            sb.append(this.T4);
            String strRelease = StringBuilderCache.release(sb);
            IBulletService iBulletService2 = this.V4;
            if (iBulletService2 != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.bullet.api.IIMContainerView");
                InterfaceC1745860vQL interfaceC1745860vQL2 = (InterfaceC1745860vQL) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                String strW2 = W2();
                if (strW2 == null) {
                    strW2 = "";
                }
                iBulletService2.LJIIIZ(context, strRelease, interfaceC1745860vQL2, strW2);
            }
        }
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        BulletDebugApi bulletDebugApi = (BulletDebugApi) RipsDslKt.getRipsService(context2, BulletDebugApi.class, RipsScene.ChatRoom);
        if (bulletDebugApi != null) {
            bulletDebugApi.refresh();
        }
        if (ABImAwemeReplyEmojiExp.LIZJ()) {
            C1708670uSM c1708670uSM = (C1708670uSM) this.z4.getValue();
            AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel = c1708670uSM.a;
            awemeReplyEmojiListViewModel.getClass();
            awemeReplyEmojiListViewModel.bl1().removeObserver(c1708670uSM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v4() {
        /*
            r7 = this;
            com.bytedance.im.core.model.Message r1 = r7.Z2()
            java.lang.String r0 = "a:width_px"
            java.lang.String r0 = r1.getLocalExtValue(r0)
            r4 = 1
            java.lang.String r5 = "getContext(...)"
            r3 = 0
            if (r0 == 0) goto L72
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L72
            int r6 = r0.intValue()
        L1a:
            r2 = -1
            if (r6 != 0) goto L1e
            r6 = -1
        L1e:
            com.bytedance.im.core.model.Message r1 = r7.Z2()
            java.lang.String r0 = "a:height_px"
            java.lang.String r0 = r1.getLocalExtValue(r0)
            if (r0 == 0) goto L3f
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L3f
            int r0 = r0.intValue()
        L34:
            if (r0 == 0) goto L37
            r2 = r0
        L37:
            X.0vQL r0 = r7.N4
            if (r0 == 0) goto L3e
            r0.setContainerSizeFlag(r6, r2)
        L3e:
            return
        L3f:
            T extends com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r0 = r7.v2
            if (r0 == 0) goto L51
            T r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r0
            if (r0 == 0) goto L51
            com.bytedance.im.core.proto.ImDynamicPatch r0 = r0.getImDynamicPatch()
            if (r0 == 0) goto L51
            java.lang.Integer r3 = r0.default_height
        L51:
            android.view.View r0 = r7.itemView
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZJ()
            if (r0 == 0) goto L70
            X.0y3O r0 = X.C1846950y3O.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt.LIZ()
            if (r0 == 0) goto L70
        L6b:
            int r0 = X.C1746230vQw.LIZ(r1, r3, r4)
            goto L34
        L70:
            r4 = 0
            goto L6b
        L72:
            T extends com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r0 = r7.v2
            if (r0 == 0) goto La7
            T r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r0
            if (r0 == 0) goto La7
            com.bytedance.im.core.proto.ImDynamicPatch r0 = r0.getImDynamicPatch()
            if (r0 == 0) goto La7
            java.lang.Integer r2 = r0.default_width
        L84:
            android.view.View r0 = r7.itemView
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZJ()
            if (r0 == 0) goto La5
            X.0y3O r0 = X.C1846950y3O.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt.LIZ()
            if (r0 == 0) goto La5
            r0 = 1
        L9f:
            int r6 = X.C1746230vQw.LIZ(r1, r2, r0)
            goto L1a
        La5:
            r0 = 0
            goto L9f
        La7:
            r2 = r3
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder.v4():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() throws JSONException {
        String str;
        String cardKey;
        String cardType;
        ClientData clientData;
        MessageInfo messageInfo;
        ClientData clientData2;
        CardInfo cardInfo;
        ClientData clientData3;
        CardInfo cardInfo2;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        String messageId;
        ClientData clientData4;
        MessageInfo messageInfo2;
        super.onAttachedToWindow();
        IBulletService iBulletService = this.V4;
        String str2 = "";
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vh-onAttachedToWindow:msgId:");
            C1745870vQM c1745870vQM = this.a5;
            if (c1745870vQM == null || (clientData4 = c1745870vQM.LIZIZ) == null || (messageInfo2 = clientData4.getMessageInfo()) == null || (messageId = messageInfo2.getMessageId()) == null) {
                messageId = "";
            }
            sb.append(messageId);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        IBulletService iBulletService2 = this.V4;
        if (iBulletService2 != null) {
            String str3 = this.T4;
            String str4 = this.U4;
            String strW2 = W2();
            if (strW2 != null) {
                str2 = strW2;
            }
            iBulletService2.LJIIIIZZ(str3, str4, str2);
            String strW22 = W2();
            if (strW22 != null) {
                iBulletService2.getBulletCacheData(strW22).getClass();
            }
        }
        T t2 = this.v2;
        String messageId2 = null;
        if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.card_key;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "msg_live")) {
            InterfaceC1745940vQT interfaceC1745940vQT = this.R4;
            if (interfaceC1745940vQT != null) {
                interfaceC1745940vQT.LJ();
            }
            InterfaceC1745940vQT interfaceC1745940vQT2 = this.R4;
            if (interfaceC1745940vQT2 != null) {
                interfaceC1745940vQT2.LIZJ(this);
            }
            u4(false);
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("type", "show");
        pairArr[1] = TuplesKt.to("from", "vh");
        C1745870vQM c1745870vQM2 = this.a5;
        if (c1745870vQM2 != null && (clientData3 = c1745870vQM2.LIZIZ) != null && (cardInfo2 = clientData3.getCardInfo()) != null) {
            cardKey = cardInfo2.getCardKey();
        } else {
            cardKey = null;
        }
        pairArr[2] = TuplesKt.to("card_key", String.valueOf(cardKey));
        C1745870vQM c1745870vQM3 = this.a5;
        if (c1745870vQM3 != null && (clientData2 = c1745870vQM3.LIZIZ) != null && (cardInfo = clientData2.getCardInfo()) != null) {
            cardType = cardInfo.getCardType();
        } else {
            cardType = null;
        }
        pairArr[3] = TuplesKt.to("card_type", String.valueOf(cardType));
        C1745870vQM c1745870vQM4 = this.a5;
        if (c1745870vQM4 != null && (clientData = c1745870vQM4.LIZIZ) != null && (messageInfo = clientData.getMessageInfo()) != null) {
            messageId2 = messageInfo.getMessageId();
        }
        pairArr[4] = TuplesKt.to("msgId", String.valueOf(messageId2));
        C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.Z4 = iLynxClientDelegate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        ImBulletViewContent imBulletViewContent;
        T t2 = this.v2;
        if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null && Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE)) {
            return false;
        }
        return z;
    }

    @Subscribe
    public final void onDeleteBullet(C405650Foe event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Z2().getMsgId() == event.LIZ) {
            C1736770vBg.LIZIZ(Z2());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean zAreEqual;
        ImBulletViewContent imBulletViewContent;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        T t2 = this.v2;
        if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null) {
            zAreEqual = Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        r4(zAreEqual);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Fq9] */
    public BulletViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.T4 = "";
        this.U4 = "";
        this.V4 = IMBulletService.LJIILIIL();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.Y4 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context, ChatListStillServiceLogic.class, RipsScene.ChatRoom);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.ex.imb3", "isena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (SettingsManager.getInstance().getBooleanValue("im_bullet_card_live_revert", true)) {
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.R4 = (InterfaceC1745940vQT) InjectionViewModelKt.LIZIZ(context2, "live_state_manager");
        }
        this.W4 = new InterfaceC2323371FqG() { // from class: X.1Fq9
            public HunterContext a;

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadBulletStart(String str) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th2) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
            }

            @Override // X.InterfaceC2323091Fpo
            public final HunterContext getHunterContext() {
                return this.a;
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadClientDataParseEnd() {
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadClientDataParseStart() {
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadLynxEnd() {
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadLynxStart() {
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadRawDataParseEnd() {
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadRawDataParseStart() {
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onPageUpdate() {
                IMLog iMLog = IMLog.LIZ;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return new C2323061Fpl(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return new C2323101Fpp();
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onFirstScreenCallBack() {
                View view;
                View view2;
                ViewGroup.LayoutParams layoutParams;
                Object obj = this.b.N4;
                if ((obj instanceof FrameLayout) && (view2 = (View) obj) != null && (layoutParams = view2.getLayoutParams()) != null) {
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                }
                Object obj2 = this.b.N4;
                if ((obj2 instanceof FrameLayout) && (view = (View) obj2) != null) {
                    view.requestLayout();
                }
            }

            public final void LIZ(HunterContext hunterContext) {
                this.a = hunterContext;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                LIZ(hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onContainerIdCallBack(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                C2323051Fpk.LJI(bundle);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LIZ(params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LIZIZ(this, params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LIZJ(params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LIZLLL(params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LJ(params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LJFF(this, params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LJII(params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C2323051Fpk.LJIIIIZZ(params);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri rawUri) {
                Intrinsics.checkNotNullParameter(rawUri, "rawUri");
                IHunterAbility.DefaultImpls.processRawSchema(this, rawUri);
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadBusinessStart(ImDynamicPatch imDynamicPatch) {
                if (!ABImBulletHunterRefactorExp.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadBusinessStart:");
                    sb.append(imDynamicPatch);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onTimingInfoBack(Map<String, Object> map) {
                Object obj;
                Object obj2;
                long jLongValue;
                Long longOrNull;
                Long longOrNull2;
                Map map2;
                Long l = null;
                if (map != null) {
                    obj = map.get("setup_timing");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                    obj2 = map2.get("draw_end");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Long) {
                    l = (Long) obj2;
                }
                long jLongValue2 = 0;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (Intrinsics.areEqual(this.b.b5.get("msg_id"), String.valueOf(this.b.Z2().getMsgId()))) {
                    String str = this.b.b5.get("bind_begin_ts");
                    if (str != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                        jLongValue2 = longOrNull2.longValue();
                    }
                    String str2 = this.b.b5.get("bind_end_ts");
                    if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                        longOrNull.longValue();
                    }
                    this.b.b5.put("duration_drawend", String.valueOf(jLongValue - jLongValue2));
                    C1866710yZG.LJFF("im_msg_card_bind", this.b.b5);
                }
            }

            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            public final void onLoadBulletStart(String str, Uri uri) {
                IMLog iMLog = IMLog.LIZ;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
            /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onMeasureUpdate(int r7, int r8) {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder r0 = r6.b
                    com.bytedance.im.core.model.Message r0 = r0.Z2()
                    java.lang.String r2 = "a:width_px"
                    java.lang.String r0 = r0.getLocalExtValue(r2)
                    r3 = 0
                    if (r0 == 0) goto La8
                    java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
                    if (r0 == 0) goto La8
                    int r5 = r0.intValue()
                L19:
                    if (r5 == r7) goto La6
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder r0 = r6.b
                    com.bytedance.im.core.model.Message r1 = r0.Z2()
                    java.lang.String r0 = java.lang.String.valueOf(r7)
                    r1.addLocalExt(r2, r0)
                    r1 = 1
                L29:
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder r0 = r6.b
                    com.bytedance.im.core.model.Message r0 = r0.Z2()
                    java.lang.String r2 = "a:height_px"
                    java.lang.String r0 = r0.getLocalExtValue(r2)
                    if (r0 == 0) goto La4
                    java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
                    if (r0 == 0) goto La4
                    int r4 = r0.intValue()
                L41:
                    if (r4 == r8) goto La1
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder r0 = r6.b
                    com.bytedance.im.core.model.Message r1 = r0.Z2()
                    java.lang.String r0 = java.lang.String.valueOf(r8)
                    r1.addLocalExt(r2, r0)
                L50:
                    com.bytedance.ies.im.core.client.MessageOperatorImpl r1 = X.C1745320vPT.LIZ()
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder r0 = r6.b
                    com.bytedance.im.core.model.Message r0 = r0.Z2()
                    r1.LJIIL(r0, r3)
                L5d:
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder r0 = r6.b
                    com.ss.android.ugc.aweme.im.bullet.api.IBulletService r3 = r0.V4
                    if (r3 == 0) goto La0
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onMeasureUpdate: msgId:"
                    r2.append(r0)
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder r0 = r6.b
                    com.bytedance.im.core.model.Message r0 = r0.Z2()
                    long r0 = r0.getMsgId()
                    r2.append(r0)
                    java.lang.String r0 = ",input_width:"
                    r2.append(r0)
                    r2.append(r7)
                    java.lang.String r0 = ",input_height:"
                    r2.append(r0)
                    r2.append(r8)
                    java.lang.String r0 = ", recordWidth:"
                    r2.append(r0)
                    r2.append(r5)
                    java.lang.String r0 = ", recordHeight:"
                    r2.append(r0)
                    r2.append(r4)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    r3.LJIIL(r0)
                La0:
                    return
                La1:
                    if (r1 == 0) goto L5d
                    goto L50
                La4:
                    r4 = 0
                    goto L41
                La6:
                    r1 = 0
                    goto L29
                La8:
                    r5 = 0
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2323301Fq9.onMeasureUpdate(int, int):void");
            }
        };
        this.b5 = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        boolean z;
        String str;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!ABImAwemeReplyEmojiExp.LIZJ()) {
            super.n4(msg);
        }
        if (!C558280LoF.LJFF(msg.getConversationId()) && !isWallpaperFinalSet()) {
            z = false;
        } else {
            z = true;
        }
        j4(msg);
        if (R2(z)) {
            ImBulletCardTransparentColorWhiteListSetting imBulletCardTransparentColorWhiteListSetting = ImBulletCardTransparentColorWhiteListSetting.LIZ;
            String str2 = this.U4;
            String str3 = this.T4;
            T t2 = this.v2;
            if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
                str = imDynamicPatch.card_type;
            } else {
                str = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateWallpaperMask");
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            imBulletCardTransparentColorWhiteListSetting.getClass();
            if (ImBulletCardTransparentColorWhiteListSetting.LIZ(str2, str3, str, strRelease)) {
                FrameLayout frameLayout = this.M4;
                if (frameLayout != null) {
                    frameLayout.setBackgroundResource(R.color.transparent);
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = this.M4;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
            return;
        }
        FrameLayout frameLayout3 = this.M4;
        if (frameLayout3 == null) {
            return;
        }
        frameLayout3.setBackgroundResource(R.color.transparent);
    }

    public final void u4(boolean z) throws JSONException {
        String str;
        IBulletService iBulletService = this.V4;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPlayEventToFe(), id = ");
            sb.append(getRoomOwnerId());
            sb.append(", isPlay = ");
            sb.append(z);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        if (z) {
            str = "play";
        } else {
            str = "stop";
        }
        InterfaceC1745860vQL interfaceC1745860vQL = this.N4;
        if (interfaceC1745860vQL != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.bul.bul9", "senpletfe", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
            interfaceC1745860vQL.LJIJJLI("cardPlayStatus", jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4(X.C1745870vQM r16) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder.o4(X.0vQM):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCardToKeyboardSafeDistance(C518620KFl event) {
        String messageId;
        ImDynamicPatch imDynamicPatch;
        String str;
        ClientData clientData;
        MessageInfo messageInfo;
        View view;
        String messageId2;
        ImDynamicPatch imDynamicPatch2;
        String str2;
        ClientData clientData2;
        MessageInfo messageInfo2;
        String messageId3;
        ImDynamicPatch imDynamicPatch3;
        String str3;
        ClientData clientData3;
        MessageInfo messageInfo3;
        Intrinsics.checkNotNullParameter(event, "event");
        String str4 = "";
        if (event.LIZ != Z2().getMsgId()) {
            IBulletService iBulletService = this.V4;
            if (iBulletService != null) {
                C1745870vQM c1745870vQM = this.a5;
                if (c1745870vQM == null || (clientData3 = c1745870vQM.LIZIZ) == null || (messageInfo3 = clientData3.getMessageInfo()) == null || (messageId3 = messageInfo3.getMessageId()) == null) {
                    messageId3 = "";
                }
                C1745870vQM c1745870vQM2 = this.a5;
                if (c1745870vQM2 != null && (imDynamicPatch3 = c1745870vQM2.LIZ) != null && (str3 = imDynamicPatch3.card_type) != null) {
                    str4 = str3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(",event.messageId != currentMessage.msgId:");
                sb.append(event.LIZ);
                sb.append(" != ");
                sb.append(Z2().getMsgId());
                iBulletService.LJI(messageId3, str4, "onCardToKeyboardSafeDistance", "msgId not same", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        Object obj = this.N4;
        if (obj == null) {
            IBulletService iBulletService2 = this.V4;
            if (iBulletService2 != null) {
                C1745870vQM c1745870vQM3 = this.a5;
                if (c1745870vQM3 == null || (clientData2 = c1745870vQM3.LIZIZ) == null || (messageInfo2 = clientData2.getMessageInfo()) == null || (messageId2 = messageInfo2.getMessageId()) == null) {
                    messageId2 = "";
                }
                C1745870vQM c1745870vQM4 = this.a5;
                if (c1745870vQM4 != null && (imDynamicPatch2 = c1745870vQM4.LIZ) != null && (str2 = imDynamicPatch2.card_type) != null) {
                    str4 = str2;
                }
                iBulletService2.LJI(messageId2, str4, "onCardToKeyboardSafeDistance", "bulletContainer is null", "onCardToKeyboardSafeDistance() :bulletContainer=null");
                return;
            }
            return;
        }
        int[] iArr = new int[2];
        if ((obj instanceof FrameLayout) && (view = (View) obj) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        int i = iArr[1];
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            IBulletService iBulletService3 = this.V4;
            if (iBulletService3 != null) {
                C1745870vQM c1745870vQM5 = this.a5;
                if (c1745870vQM5 == null || (clientData = c1745870vQM5.LIZIZ) == null || (messageInfo = clientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
                    messageId = "";
                }
                C1745870vQM c1745870vQM6 = this.a5;
                if (c1745870vQM6 != null && (imDynamicPatch = c1745870vQM6.LIZ) != null && (str = imDynamicPatch.card_type) != null) {
                    str4 = str;
                }
                iBulletService3.LJI(messageId, str4, "onCardToKeyboardSafeDistance", "activity is null", "activity=null");
                return;
            }
            return;
        }
        AhaUtil.Companion.getClass();
        int screenHeight = (UIUtils.getScreenHeight(activityLJ) + C853520XTn.LIZLLL(activityLJ)) - i;
        KeyboardHelper.Companion companion = KeyboardHelper.Companion;
        int keyboardHeight = screenHeight - companion.getKeyboardHeight();
        int iLIZ = C1865690yXc.LIZ(event.LIZIZ);
        IBulletService iBulletService4 = this.V4;
        if (iBulletService4 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCardToKeyboardSafeDistance():keyboardHeight=");
            sb2.append(companion.getKeyboardHeight());
            sb2.append(", currentDistance=");
            sb2.append(keyboardHeight);
            sb2.append(", targetDistance=");
            sb2.append(iLIZ);
            iBulletService4.LJIIL(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("keyboardHeight=");
        sb3.append(companion.getKeyboardHeight());
        sb3.append(", currentDistance=");
        sb3.append(keyboardHeight);
        sb3.append(", targetDistance=");
        sb3.append(iLIZ);
        IMLog.i("cardToKeyboardSafeDistance", StringBuilderCache.release(sb3));
        if (keyboardHeight < iLIZ) {
            EventBusWrapper.post(new C1299040jnf(iLIZ - keyboardHeight, Z2().getConversationId()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r4(boolean z) {
        String str;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        if (z) {
            FrameLayout frameLayout = this.V2;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.o3;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            MsgTimeLayout msgTimeLayout = this.u;
            if (msgTimeLayout != null) {
                msgTimeLayout.setVisibility(8);
            }
            ViewGroup viewGroup = this.j;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            FixWidthFrameLayout fixWidthFrameLayout = (FixWidthFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
            if (fixWidthFrameLayout != null) {
                fixWidthFrameLayout.setLimitChildMaxWith(false);
            }
            Integer numValueOf = Integer.valueOf((int) (k3() - UIUtils.dip2Px(this.itemView.getContext(), 24.0f)));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                layoutParams4.width = numValueOf.intValue();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b_p_res_0x7f0a12b7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams()) != null) {
                layoutParams3.width = numValueOf.intValue();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cr__res_0x7f0a166e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams()) != null) {
                layoutParams2.width = numValueOf.intValue();
                return;
            }
            return;
        }
        FixWidthFrameLayout fixWidthFrameLayout2 = (FixWidthFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        if (fixWidthFrameLayout2 != null) {
            fixWidthFrameLayout2.setLimitChildMaxWith(true);
        }
        if (((Boolean) ABBulletCardResetExp.LIZIZ.getValue()).booleanValue() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b_p_res_0x7f0a12b7)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.width = -2;
        }
        ImBulletCardTransparentColorWhiteListSetting imBulletCardTransparentColorWhiteListSetting = ImBulletCardTransparentColorWhiteListSetting.LIZ;
        String str2 = this.U4;
        String str3 = this.T4;
        T t2 = this.v2;
        if (t2 != 0 && (imBulletViewContent = (ImBulletViewContent) t2.LIZIZ) != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.card_type;
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideAvatarIfNeed");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        imBulletCardTransparentColorWhiteListSetting.getClass();
        if (ImBulletCardTransparentColorWhiteListSetting.LIZ(str2, str3, str, strRelease)) {
            BulletRoundedCardLayout bulletRoundedCardLayout = this.O4;
            if (bulletRoundedCardLayout == null) {
                return;
            }
            bulletRoundedCardLayout.setBackgroundResource(R.color.transparent);
            return;
        }
        BulletRoundedCardLayout bulletRoundedCardLayout2 = this.O4;
        if (bulletRoundedCardLayout2 == null) {
            return;
        }
        bulletRoundedCardLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060116));
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        C1745830vQI.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable th) {
        C1745830vQI.LIZJ(uri, th);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IMLog.i("onRuntimeReady");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Boolean boolDisableReply = message.disableReply();
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(baseContent, this, boolDisableReply, context, z) { // from class: X.0Mh9
            public final /* synthetic */ BaseContent LJIIJ;
            public final /* synthetic */ BulletViewHolder LJIIJJI;
            public final /* synthetic */ Boolean LJIIL;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Delete);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.MultiChoose);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                Integer numValueOf;
                if (!this.LJIIJJI.s4(this.LJIIIZ, this.LJIIJ) || !super.LIZIZ()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Top)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                Integer numValueOf;
                if (!this.LJIIJJI.s4(this.LJIIIZ, this.LJIIJ) || !super.LJFF()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Like)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIIIZZ() {
                Integer numValueOf;
                if (!this.LJIIJJI.s4(this.LJIIIZ, this.LJIIJ) || !super.LJIIIIZZ()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Top)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                Integer numValueOf;
                if (!this.LJIIJJI.s4(this.LJIIIZ, this.LJIIJ)) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Share);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                Integer numValueOf;
                if (this.LJIIL.booleanValue() || !this.LJIIJJI.s4(this.LJIIIZ, this.LJIIJ)) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Reply);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                Integer numValueOf;
                if (!this.LJIIIZ.isSelf()) {
                    int msgType = this.LJIIIZ.getMsgType();
                    BaseContent baseContent2 = this.LJIIJ;
                    if (baseContent2 != null) {
                        numValueOf = Integer.valueOf(baseContent2.getType());
                    } else {
                        numValueOf = null;
                    }
                    if (MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Report)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                Integer numValueOf;
                if (!this.LJIIJJI.s4(this.LJIIIZ, this.LJIIJ) || !super.LJIL()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Recall)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent, z);
                this.LJIIJ = baseContent;
                this.LJIIJJI = this;
                this.LJIIL = boolDisableReply;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final ImBulletViewContent imBulletViewContent = (ImBulletViewContent) GsonUtil.LJII(ImBulletViewContent.class, message.getContent());
        return new DefaultLongClickHandler(message, this, context, imBulletViewContent) { // from class: X.0MX5
            public final /* synthetic */ BulletViewHolder LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                ImBulletViewContent imBulletViewContent2;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ.C1;
                if ((baseContent2 instanceof ImBulletViewContent) && (imBulletViewContent2 = (ImBulletViewContent) baseContent2) != null) {
                    imBulletViewContent2.requestShopGuideId(new InterfaceC1745800vQF() { // from class: X.0MX1
                        @Override // X.InterfaceC1745800vQF
                        public final void LIZ(GetShopGuideInfoResponse getShopGuideInfoResponse, Integer num, Throwable th) {
                            String message2;
                            if (getShopGuideInfoResponse == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("shopGuideInfoResponse is null!statusCode:");
                                sb.append(num);
                                sb.append(", throwable: ");
                                if (th != null) {
                                    message2 = th.getMessage();
                                } else {
                                    message2 = null;
                                }
                                sb.append(message2);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            if (!Intrinsics.areEqual(getShopGuideInfoResponse.isShopGuide(), Boolean.TRUE)) {
                                return;
                            }
                            C1745020vOz.LJIIIIZZ(ApplicationUtil.INSTANCE.getApplication(), "你是导购员，分享将被记录", 0, 12);
                        }
                    });
                }
                super.LJIIJ(v);
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int c3(Message message, boolean z) {
        int iIntValue;
        Integer num;
        if (message != null) {
            if (F3(message, z)) {
                return d3(1);
            }
            if (message.getContentObj() != null && (message.getContentObj() instanceof OfficialIdentityInfoContent)) {
                return d3(3);
            }
            return d3(7);
        }
        int iD3 = d3(8);
        ChatListStillServiceLogic chatListStillServiceLogic = this.Y4;
        if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iD3 + iIntValue;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1745830vQI.LJ(uri);
        if (this.c5 && Z2().getMsgId() != 0) {
            this.c5 = false;
            u4(true);
        }
    }

    public final void p4(InterfaceC1745860vQL interfaceC1745860vQL, boolean z) {
        IBulletLifeCycle mBulletLifeCycle;
        if (z && interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setContainerSizeFlag(-1, -1);
        }
        BusinessLoadLifecycle mBusinessLoadLifecycle = null;
        if (interfaceC1745860vQL != null) {
            mBulletLifeCycle = interfaceC1745860vQL.getMBulletLifeCycle();
        } else {
            mBulletLifeCycle = null;
        }
        if (!Intrinsics.areEqual(mBulletLifeCycle, this)) {
            if (interfaceC1745860vQL != null) {
                interfaceC1745860vQL.setMBulletLifeCycle(this);
                mBusinessLoadLifecycle = interfaceC1745860vQL.getMBusinessLoadLifecycle();
            }
        } else if (interfaceC1745860vQL != null) {
            mBusinessLoadLifecycle = interfaceC1745860vQL.getMBusinessLoadLifecycle();
        }
        if (!Intrinsics.areEqual(mBusinessLoadLifecycle, this.W4) && interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setMBusinessLoadLifecycle(this.W4);
        }
    }

    public final void q4(InterfaceC1745860vQL interfaceC1745860vQL, String str) {
        IBulletService iBulletService = this.V4;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeView and clear mBulletLifeCycle and mBusinessLoadLifecycle ");
            sb.append(str);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        if (interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setMBulletLifeCycle(null);
            if (interfaceC1745860vQL != null) {
                interfaceC1745860vQL.setMBusinessLoadLifecycle(null);
            }
        }
    }

    public final boolean s4(Message message, BaseContent baseContent) {
        ImBulletViewContent imBulletViewContent;
        String itemId;
        if (baseContent instanceof ImBulletViewContent) {
            imBulletViewContent = (ImBulletViewContent) baseContent;
        } else {
            imBulletViewContent = null;
        }
        if (imBulletViewContent == null || (itemId = imBulletViewContent.getItemId()) == null || itemId.length() == 0 || !ArraysKt___ArraysKt.contains(C010T.LIZ(), imBulletViewContent.getType()) || C1732790v5G.LJIIIIZZ(message)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        C1745830vQI.LIZIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        C1745830vQI.LIZLLL(uri, schemaModelUnion);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void E3(boolean z, Message message, Message message2) {
        if (this.Q == null) {
            return;
        }
        Z3(z, message, message2);
    }

    public static void t4(long j, String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - j, "duration");
        c1849320y7D.LJJIFFI("channel", channel);
        c1849320y7D.LJJIFFI("bundle", bundle);
        C1866710yZG.LJFF("bullet_card_show", c1849320y7D.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702770uIq
    public final void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        String string;
        String string2;
        String cacheFrom;
        String str;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        String str2;
        Object objLJ;
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.b5.clear();
        this.b5.put("msg_id", String.valueOf(Z2().getMsgId()));
        this.b5.put(PushMessageHelper.MESSAGE_TYPE, "110");
        HashMap<String, String> map = this.b5;
        T t2 = this.v2;
        String str3 = "";
        if (t2 == 0 || (baseContent = (BaseContent) t2.LIZIZ) == null || (string = Integer.valueOf(baseContent.getType()).toString()) == null) {
            string = "";
        }
        map.put("awe_type", string);
        this.b5.put("duration_bind", String.valueOf(i));
        this.b5.put("duration_create", String.valueOf(i2));
        this.b5.put("channel", this.T4);
        this.b5.put("bundle", this.U4);
        HashMap<String, String> map2 = this.b5;
        InterfaceC1745860vQL interfaceC1745860vQL = this.N4;
        if (interfaceC1745860vQL == null || (objLJ = interfaceC1745860vQL.LJ()) == null || (string2 = objLJ.toString()) == null) {
            string2 = "";
        }
        map2.put("from_type", string2);
        HashMap<String, String> map3 = this.b5;
        InterfaceC1745860vQL interfaceC1745860vQL2 = this.N4;
        if (interfaceC1745860vQL2 == null || (cacheFrom = interfaceC1745860vQL2.getCacheFrom()) == null) {
            cacheFrom = "";
        }
        map3.put("cache_from", cacheFrom);
        HashMap<String, String> map4 = this.b5;
        T t3 = this.v2;
        if (t3 != 0 && (imBulletViewContent = (ImBulletViewContent) t3.LIZIZ) != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null && (str2 = imDynamicPatch.card_type) != null) {
            str3 = str2;
        }
        map4.put("card_type", str3);
        this.b5.put("bind_begin_ts", String.valueOf(j));
        this.b5.put("bind_end_ts", String.valueOf(j2));
        HashMap<String, String> map5 = this.b5;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map5.put("is_first_frame", str);
        this.b5.put("duration_drawend", String.valueOf(i));
    }
}
