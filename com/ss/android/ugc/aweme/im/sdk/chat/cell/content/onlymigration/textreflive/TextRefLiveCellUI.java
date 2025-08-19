package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textreflive;

import X.C05I4;
import X.C0FEA;
import X.C0MYQ;
import X.C14U3;
import X.C1722340uoP;
import X.C1754270vdu;
import X.C1776390wDa;
import X.C2234501CQz;
import X.C2249371CuC;
import X.C2249421CuH;
import X.C2249451CuK;
import X.C2249461CuL;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C579200Mgt;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC579400MhD;
import Y.ATListenerS652S0100000_48;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickWindowManagerNew;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textreflive.TextRefLiveCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TextRefLiveCellUI extends AbsCellUI<TextRefLiveState> implements C14U3, InterfaceC579400MhD {
    public static final C2249461CuL Companion = new Object() { // from class: X.1CuL
    };
    public Group groupLiveOff;
    public Group groupLiveOn;
    public SmartAvatarImageView ivAvatarLiveOff;
    public SmartAvatarImageView ivAvatarLiveOn;
    public SmartImageView ivCover;
    public DuxRadiusImageView ivLiveStatus;
    public C2249451CuK liveContainerStub;
    public ShareLiveStateController liveStateController;
    public Message message;
    public View refContainer;
    public RefLiveContent refLiveContent;
    public C0MYQ refViewManager;
    public HashMap<String, Room> roomMap;
    public SessionInfo sessionInfo;
    public IMMsgTextView textView;
    public View textWallpaperMaskView;
    public DuxTextView tvLiveStatus;
    public DuxTextView tvUsernameLiveOff;
    public DuxTextView tvUsernameLiveOn;
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 553));
    public final Lazy textDyDrawableBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 207));
    public final Lazy liveStateManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 849));
    public final Lazy gestureDetector$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 206));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // X.C14U3
    public String getShareTypeEcom() {
        return "";
    }

    @Override // X.C14U3
    public boolean isPkCard() {
        return false;
    }

    @Override // X.C14U3
    public void updateRoomLivePendant() {
    }

    @Override // X.C14U3
    public boolean useCache() {
        return true;
    }

    @Override // X.C14U3
    public void updateState() {
        bindRoomInfo();
    }

    private final C1722340uoP getTextDyDrawableBg() {
        return (C1722340uoP) this.textDyDrawableBg$delegate.getValue();
    }

    public String getCardRoomId() {
        RefLiveContent refLiveContent = this.refLiveContent;
        if (refLiveContent != null) {
            return refLiveContent.getRoomId();
        }
        return null;
    }

    public final View.OnTouchListener getGestureDetector() {
        Object value = this.gestureDetector$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View.OnTouchListener) value;
    }

    public final ChatRoomLiveStateManager getLiveStateManager() {
        return (ChatRoomLiveStateManager) this.liveStateManager$delegate.getValue();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    public String getRoomId() {
        RefLiveContent refLiveContent = this.refLiveContent;
        if (refLiveContent != null) {
            return refLiveContent.getRoomId();
        }
        return null;
    }

    @Override // X.C14U3
    public String getRoomOwnerId() {
        RefLiveContent refLiveContent = this.refLiveContent;
        if (refLiveContent != null) {
            return refLiveContent.getRoomOwnerUid();
        }
        return null;
    }

    @Override // X.C14U3
    public String getRoomSecOwnerId() {
        RefLiveContent refLiveContent = this.refLiveContent;
        if (refLiveContent != null) {
            return refLiveContent.getRoomOwnerSecUid();
        }
        return null;
    }

    @Override // X.C14U3
    public String getSecSender() {
        String secSender;
        Message message = this.message;
        if (message == null || (secSender = message.getSecSender()) == null) {
            return "";
        }
        return secSender;
    }

    private final String getAuthorDisplayName() {
        String roomOwnerName;
        String roomOwnerId = getRoomOwnerId();
        String roomSecOwnerId = getRoomSecOwnerId();
        RefLiveContent refLiveContent = this.refLiveContent;
        String conversationId = null;
        if (refLiveContent != null) {
            roomOwnerName = refLiveContent.getRoomOwnerName();
        } else {
            roomOwnerName = null;
        }
        Message message = this.message;
        if (message != null) {
            conversationId = message.getConversationId();
        }
        return C579200Mgt.LIZJ("message_card.author.live", roomOwnerId, roomSecOwnerId, roomOwnerName, conversationId, null, 32);
    }

    private final void bindRoomInfo() {
        Room room;
        String uri;
        List<String> urls;
        long id;
        UrlModel roomCover;
        C1776390wDa c1776390wDa;
        ImageModel cover;
        ImageModel cover2;
        HashMap<String, Room> map = this.roomMap;
        UrlModel roomOwnerAvatar = null;
        if (map != null) {
            room = map.get(getRoomOwnerId());
        } else {
            room = null;
        }
        UrlModel urlModel = new UrlModel();
        if (room != null && (cover2 = room.getCover()) != null) {
            uri = cover2.getUri();
        } else {
            uri = null;
        }
        urlModel.setUri(uri);
        if (room != null && (cover = room.getCover()) != null) {
            urls = cover.getUrls();
        } else {
            urls = null;
        }
        urlModel.setUrlList(urls);
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        if (id != 0) {
            Group group = this.groupLiveOn;
            if (group != null) {
                group.setVisibility(0);
            }
            Group group2 = this.groupLiveOff;
            if (group2 != null) {
                group2.setVisibility(8);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.ivCover);
            c555440Ljf.LIZ.setUrlModel(urlModel);
            c555440Ljf.LIZ("TextRefLiveViewHolder-cover-on");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            SmartAvatarImageView smartAvatarImageView = this.ivAvatarLiveOn;
            RefLiveContent refLiveContent = this.refLiveContent;
            if (refLiveContent != null) {
                roomOwnerAvatar = refLiveContent.getRoomOwnerAvatar();
            }
            ImFrescoHelper.LIZ(smartAvatarImageView, roomOwnerAvatar, "TextRefLiveViewHolder-avatar-on");
            DuxTextView duxTextView = this.tvUsernameLiveOn;
            if (duxTextView != null) {
                duxTextView.setText(getAuthorDisplayName());
            }
            DuxRadiusImageView duxRadiusImageView = this.ivLiveStatus;
            if (duxRadiusImageView != null) {
                duxRadiusImageView.setImageResource(R.drawable.im_ic_share_live_bottom_on);
            }
            DuxTextView duxTextView2 = this.tvLiveStatus;
            if (duxTextView2 != null) {
                duxTextView2.setText(R.string.__res_0x7f1143f0);
                return;
            }
            return;
        }
        Group group3 = this.groupLiveOn;
        if (group3 != null) {
            group3.setVisibility(8);
        }
        Group group4 = this.groupLiveOff;
        if (group4 != null) {
            group4.setVisibility(0);
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.ivCover);
        RefLiveContent refLiveContent2 = this.refLiveContent;
        if (refLiveContent2 != null) {
            roomCover = refLiveContent2.getRoomCover();
        } else {
            roomCover = null;
        }
        c555440Ljf2.LIZ.setUrlModel(roomCover);
        c555440Ljf2.LIZ("TextRefLiveViewHolder-cover-off");
        if (C1754270vdu.LIZ().getProxy().getLiveProxy() != null) {
            c1776390wDa = new C1776390wDa(3);
        } else {
            c1776390wDa = null;
        }
        c555440Ljf2.LIZ.setPostprocessor(c1776390wDa);
        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        SmartAvatarImageView smartAvatarImageView2 = this.ivAvatarLiveOff;
        RefLiveContent refLiveContent3 = this.refLiveContent;
        if (refLiveContent3 != null) {
            roomOwnerAvatar = refLiveContent3.getRoomOwnerAvatar();
        }
        ImFrescoHelper.LIZ(smartAvatarImageView2, roomOwnerAvatar, "TextRefLiveViewHolder-avatar-off");
        DuxTextView duxTextView3 = this.tvUsernameLiveOff;
        if (duxTextView3 != null) {
            duxTextView3.setText(getAuthorDisplayName());
        }
        DuxRadiusImageView duxRadiusImageView2 = this.ivLiveStatus;
        if (duxRadiusImageView2 != null) {
            duxRadiusImageView2.setImageResource(R.drawable.im_ic_share_live_bottom_off);
        }
        DuxTextView duxTextView4 = this.tvLiveStatus;
        if (duxTextView4 == null) {
            return;
        }
        duxTextView4.setText(R.string.__res_0x7f118029);
    }

    public void bindCountdownContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    private final void bindExtraMentionTips(String str) {
        MentionTipsCellLogic mentionTipsCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (mentionTipsCellLogic = (MentionTipsCellLogic) cellInteractLIZ.LJIJI(MentionTipsCellLogic.class)) != null) {
            mentionTipsCellLogic.bindExtraMentionTips(str, 11.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        ChatRoomLiveStateManager liveStateManager = getLiveStateManager();
        if (liveStateManager != null) {
            liveStateManager.LJFF(this);
        }
        ChatRoomLiveStateManager liveStateManager2 = getLiveStateManager();
        if (liveStateManager2 != null) {
            liveStateManager2.l = "im_ref_live";
        }
        getMHolderContext().setLongClickListener(new View.OnLongClickListener() { // from class: X.0MCP
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0MCP.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0MCP c0mcp, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0mcp.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.textreflive.TextRefLiveCellUI$onSetClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_cell_content_onlymigration_textreflive_TextRefLiveCellUI$onSetClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                TextRefLiveCellUI textRefLiveCellUI = c0mcp.a;
                IMMsgTextView iMMsgTextView = textRefLiveCellUI.textView;
                boolean z = false;
                if (iMMsgTextView != null) {
                    IMMsgTextViewKt.LJIIIZ(iMMsgTextView, textRefLiveCellUI.message, textRefLiveCellUI.refLiveContent, textRefLiveCellUI.getMHolderContext(), false);
                }
                CellInteract cellInteractLIZ = c0mcp.a.getMHolderContext().LIZ();
                if (cellInteractLIZ != null) {
                    Intrinsics.checkNotNull(view);
                    if (cellInteractLIZ.LJJJLL(view)) {
                        z = true;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            LongClickWindowManagerNew longClickWindowManagerNew = new LongClickWindowManagerNew(cellInteractLIZ.LJIILLIIL(), this, cellInteractLIZ.x);
            cellInteractLIZ.z = longClickWindowManagerNew;
            InterfaceC1709500uTh interfaceC1709500uThLJJIJIL = cellInteractLIZ.LJJIJIL();
            Message messageLJJIL = cellInteractLIZ.LJJIL();
            cellInteractLIZ.LJJIJL();
            longClickWindowManagerNew.LIZ(interfaceC1709500uThLJJIJIL, messageLJJIL);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        SmartImageView smartImageView;
        Group group;
        SmartAvatarImageView smartAvatarImageView;
        DuxTextView duxTextView;
        Group group2;
        SmartAvatarImageView smartAvatarImageView2;
        DuxTextView duxTextView2;
        DuxRadiusImageView duxRadiusImageView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.textView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.xe8);
        if (this.liveStateController == null) {
            ShareLiveStateController shareLiveStateController = new ShareLiveStateController(getItemView());
            this.liveStateController = shareLiveStateController;
            shareLiveStateController.j = "im_ref_live";
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.view_stub_ref_msg_content);
        DuxTextView duxTextView3 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C2249451CuK c2249451CuK = new C2249451CuK((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.y_3_res_0x7f0aa51a));
            this.liveContainerStub = c2249451CuK;
            c2249451CuK.tryInflate();
            this.refViewManager = new C0MYQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.refContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.j35);
        } else {
            smartImageView = null;
        }
        this.ivCover = smartImageView;
        View view = this.refContainer;
        if (view != null) {
            group = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_m);
        } else {
            group = null;
        }
        this.groupLiveOn = group;
        View view2 = this.refContainer;
        if (view2 != null) {
            smartAvatarImageView = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iv_avatar_live_on);
        } else {
            smartAvatarImageView = null;
        }
        this.ivAvatarLiveOn = smartAvatarImageView;
        View view3 = this.refContainer;
        if (view3 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.tv_username_live_on);
        } else {
            duxTextView = null;
        }
        this.tvUsernameLiveOn = duxTextView;
        View view4 = this.refContainer;
        if (view4 != null) {
            group2 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.j_l);
        } else {
            group2 = null;
        }
        this.groupLiveOff = group2;
        View view5 = this.refContainer;
        if (view5 != null) {
            smartAvatarImageView2 = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.iv_avatar_live_off);
        } else {
            smartAvatarImageView2 = null;
        }
        this.ivAvatarLiveOff = smartAvatarImageView2;
        View view6 = this.refContainer;
        if (view6 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.tv_username_live_off);
        } else {
            duxTextView2 = null;
        }
        this.tvUsernameLiveOff = duxTextView2;
        View view7 = this.refContainer;
        if (view7 != null) {
            duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.m9b);
        } else {
            duxRadiusImageView = null;
        }
        this.ivLiveStatus = duxRadiusImageView;
        View view8 = this.refContainer;
        if (view8 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._2l7_res_0x7f0ab9f6);
        }
        this.tvLiveStatus = duxTextView3;
        this.textWallpaperMaskView = bindView(R.id._0e4_res_0x7f0aac30);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19a3, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // X.InterfaceC579400MhD
    public InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = getItemView().getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0Mas
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ TextRefLiveCellUI LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                RefLiveContent refLiveContent = this.LJIIJ.refLiveContent;
                if (refLiveContent != null && (text = refLiveContent.getText()) != null && text.length() != 0) {
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                RefLiveContent refLiveContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context2 = this.LIZ;
                BaseContent baseContent2 = this.LJIIIZ;
                String text = null;
                if ((baseContent2 instanceof RefLiveContent) && (refLiveContent = (RefLiveContent) baseContent2) != null) {
                    text = refLiveContent.getText();
                }
                IMMsgTextViewKt.LIZ(context2, text, "bpea-im_ref_live_message_long_click_copy");
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextRefLiveState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TextRefLiveState state, int i, List<? extends Object> payloads) {
        boolean z;
        View cellView;
        int i2;
        View view;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.refLiveContent = state.getContent();
        Message message = state.getMessage();
        this.message = message;
        if (message == null) {
            return;
        }
        this.sessionInfo = state.getSessionInfo();
        RefLiveContent refLiveContent = this.refLiveContent;
        if (refLiveContent == null) {
            C559630LqQ.LJFF("content null!", false, false, true, 4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.c_b_res_0x7f0a1945).setVisibility(8);
            return;
        }
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            IMMsgTextViewKt.LIZLLL(iMMsgTextView, message, refLiveContent.getText(), false, null, false, false, false, message.isSelf(), null, null);
        }
        View contentView = getMHolderContext().getContentView();
        IMMsgTextView iMMsgTextView2 = this.textView;
        C1722340uoP textDyDrawableBg = getTextDyDrawableBg();
        boolean zIsSelf = message.isSelf();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
            z = true;
        } else {
            z = false;
        }
        AbsCellUI absCellUI = (AbsCellUI) getMHolderContext().LIZJ(WallpaperMaskCellUI.class);
        if (absCellUI != null) {
            cellView = absCellUI.getCellView();
        } else {
            cellView = null;
        }
        C2249421CuH.LIZ(contentView, iMMsgTextView2, textDyDrawableBg, true, zIsSelf, false, z, cellView, this.textWallpaperMaskView);
        if (message.isSelf()) {
            i2 = R.string.__res_0x7f114862;
        } else {
            i2 = R.string.__res_0x7f114865;
        }
        bindExtraMentionTips(C0FEA.LIZ(i2));
        C0MYQ c0myq = this.refViewManager;
        if (c0myq != null && (view = c0myq.LIZ) != null) {
            view.setEnabled(true);
        }
        C0MYQ c0myq2 = this.refViewManager;
        if (c0myq2 != null) {
            c0myq2.LIZIZ(message.getConversationId(), message.isSelf());
        }
        C0MYQ c0myq3 = this.refViewManager;
        if (c0myq3 != null) {
            C2249421CuH.LIZIZ(c0myq3, this.textView, message.isSelf());
        }
        ShareLiveStateController shareLiveStateController = this.liveStateController;
        if (shareLiveStateController != null) {
            shareLiveStateController.b = message;
            shareLiveStateController.c = refLiveContent;
            shareLiveStateController.e = this.sessionInfo;
        }
        View view2 = this.refContainer;
        if (view2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS652S0100000_48(this, 4));
        }
        UrlModel roomCover = refLiveContent.getRoomCover();
        if (roomCover != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.ivCover);
            c555440Ljf.LIZ.setUrlModel(roomCover);
            c555440Ljf.LIZ("TextRefLiveViewHolder-cover-default");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        } else {
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.ivCover);
            c555440Ljf2.LIZ.LJ = R.drawable.im_share_live_cover;
            c555440Ljf2.LIZ("TextRefLiveViewHolder-cover-default-res");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        }
        bindRoomInfo();
    }

    @Override // X.C14U3
    public void setRoomData(HashMap<String, Room> map, HashMap<String, List<IChatGroupExtendData>> map2, HashMap<String, Long> roomUpdateTimeMap, Set<Long> set, HashMap<String, C2249371CuC> map3, HashMap<String, Boolean> map4) {
        Intrinsics.checkNotNullParameter(roomUpdateTimeMap, "roomUpdateTimeMap");
        this.roomMap = map;
    }
}
