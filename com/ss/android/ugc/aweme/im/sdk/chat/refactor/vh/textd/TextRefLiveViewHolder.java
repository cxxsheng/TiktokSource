package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd;

import X.C0FEA;
import X.C0MYQ;
import X.C14U3;
import X.C1703800uKV;
import X.C1722340uoP;
import X.C1754270vdu;
import X.C1776390wDa;
import X.C2249371CuC;
import X.C2249421CuH;
import X.C2249451CuK;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C575070MaE;
import X.C579200Mgt;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC1745750vQA;
import X.ViewOnTouchListenerC1745780vQD;
import Y.ATListenerS640S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.TextRefLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TextRefLiveViewHolder extends BasicViewHolder<C1703800uKV> implements C14U3 {
    public final RecyclerView M4;
    public final IMMsgTextView N4;
    public final Lazy O4;
    public C0MYQ P4;
    public View Q4;
    public SmartImageView R4;
    public Group S4;
    public SmartAvatarImageView T4;
    public DuxTextView U4;
    public Group V4;
    public SmartAvatarImageView W4;
    public DuxTextView X4;
    public DuxRadiusImageView Y4;
    public DuxTextView Z4;
    public final ChatRoomLiveStateManager a5;
    public ShareLiveStateController b5;
    public HashMap<String, Room> c5;
    public RefLiveContent d5;
    public final ViewOnTouchListenerC1745780vQD e5;

    @Override // X.C14U3
    public final String getShareTypeEcom() {
        return "";
    }

    @Override // X.C14U3
    public final boolean isPkCard() {
        return false;
    }

    @Override // X.C14U3
    public final void updateRoomLivePendant() {
    }

    @Override // X.C14U3
    public final boolean useCache() {
        return true;
    }

    @Override // X.C14U3
    public final void updateState() {
        o4();
    }

    @Override // X.C14U3
    public final String getSecSender() {
        String secSender = Z2().getSecSender();
        Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
        return secSender;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C14U3
    public final String getRoomOwnerId() {
        RefLiveContent refLiveContent;
        T t2 = this.v2;
        if (t2 != 0 && (refLiveContent = (RefLiveContent) t2.LIZIZ) != null) {
            return refLiveContent.getRoomOwnerUid();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C14U3
    public final String getRoomSecOwnerId() {
        RefLiveContent refLiveContent;
        T t2 = this.v2;
        if (t2 != 0 && (refLiveContent = (RefLiveContent) t2.LIZIZ) != null) {
            return refLiveContent.getRoomOwnerSecUid();
        }
        return null;
    }

    public final String p4() {
        String roomOwnerName;
        String roomOwnerId = getRoomOwnerId();
        String roomSecOwnerId = getRoomSecOwnerId();
        RefLiveContent refLiveContent = this.d5;
        if (refLiveContent != null) {
            roomOwnerName = refLiveContent.getRoomOwnerName();
        } else {
            roomOwnerName = null;
        }
        return C579200Mgt.LIZJ("message_card.author.live", roomOwnerId, roomSecOwnerId, roomOwnerName, W2(), null, 32);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        SmartImageView smartImageView;
        Group group;
        SmartAvatarImageView smartAvatarImageView;
        DuxTextView duxTextView;
        Group group2;
        SmartAvatarImageView smartAvatarImageView2;
        DuxTextView duxTextView2;
        DuxRadiusImageView duxRadiusImageView;
        super.s3();
        if (this.b5 == null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ShareLiveStateController shareLiveStateController = new ShareLiveStateController(itemView);
            this.b5 = shareLiveStateController;
            shareLiveStateController.j = "im_ref_live";
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.view_stub_ref_msg_content);
        DuxTextView duxTextView3 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            new C2249451CuK((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.y_3_res_0x7f0aa51a)).tryInflate();
            this.P4 = new C0MYQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.Q4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.j35);
        } else {
            smartImageView = null;
        }
        this.R4 = smartImageView;
        View view = this.Q4;
        if (view != null) {
            group = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_m);
        } else {
            group = null;
        }
        this.S4 = group;
        View view2 = this.Q4;
        if (view2 != null) {
            smartAvatarImageView = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iv_avatar_live_on);
        } else {
            smartAvatarImageView = null;
        }
        this.T4 = smartAvatarImageView;
        View view3 = this.Q4;
        if (view3 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.tv_username_live_on);
        } else {
            duxTextView = null;
        }
        this.U4 = duxTextView;
        View view4 = this.Q4;
        if (view4 != null) {
            group2 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.j_l);
        } else {
            group2 = null;
        }
        this.V4 = group2;
        View view5 = this.Q4;
        if (view5 != null) {
            smartAvatarImageView2 = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.iv_avatar_live_off);
        } else {
            smartAvatarImageView2 = null;
        }
        this.W4 = smartAvatarImageView2;
        View view6 = this.Q4;
        if (view6 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.tv_username_live_off);
        } else {
            duxTextView2 = null;
        }
        this.X4 = duxTextView2;
        View view7 = this.Q4;
        if (view7 != null) {
            duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.m9b);
        } else {
            duxRadiusImageView = null;
        }
        this.Y4 = duxRadiusImageView;
        View view8 = this.Q4;
        if (view8 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._2l7_res_0x7f0ab9f6);
        }
        this.Z4 = duxTextView3;
    }

    public final void o4() {
        Room room;
        String uri;
        List<String> urls;
        long id;
        UrlModel roomCover;
        C1776390wDa c1776390wDa;
        ImageModel cover;
        ImageModel cover2;
        HashMap<String, Room> map = this.c5;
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
            Group group = this.S4;
            if (group != null) {
                group.setVisibility(0);
            }
            Group group2 = this.V4;
            if (group2 != null) {
                group2.setVisibility(8);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.R4);
            c555440Ljf.LIZ.setUrlModel(urlModel);
            c555440Ljf.LIZ("TextRefLiveViewHolder-cover-on");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            SmartAvatarImageView smartAvatarImageView = this.T4;
            RefLiveContent refLiveContent = this.d5;
            if (refLiveContent != null) {
                roomOwnerAvatar = refLiveContent.getRoomOwnerAvatar();
            }
            ImFrescoHelper.LIZ(smartAvatarImageView, roomOwnerAvatar, "TextRefLiveViewHolder-avatar-on");
            DuxTextView duxTextView = this.U4;
            if (duxTextView != null) {
                duxTextView.setText(p4());
            }
            DuxRadiusImageView duxRadiusImageView = this.Y4;
            if (duxRadiusImageView != null) {
                duxRadiusImageView.setImageResource(R.drawable.im_ic_share_live_bottom_on);
            }
            DuxTextView duxTextView2 = this.Z4;
            if (duxTextView2 != null) {
                duxTextView2.setText(R.string.__res_0x7f1143f0);
                return;
            }
            return;
        }
        Group group3 = this.S4;
        if (group3 != null) {
            group3.setVisibility(8);
        }
        Group group4 = this.V4;
        if (group4 != null) {
            group4.setVisibility(0);
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.R4);
        RefLiveContent refLiveContent2 = this.d5;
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
        SmartAvatarImageView smartAvatarImageView2 = this.W4;
        RefLiveContent refLiveContent3 = this.d5;
        if (refLiveContent3 != null) {
            roomOwnerAvatar = refLiveContent3.getRoomOwnerAvatar();
        }
        ImFrescoHelper.LIZ(smartAvatarImageView2, roomOwnerAvatar, "TextRefLiveViewHolder-avatar-off");
        DuxTextView duxTextView3 = this.X4;
        if (duxTextView3 != null) {
            duxTextView3.setText(p4());
        }
        DuxRadiusImageView duxRadiusImageView2 = this.Y4;
        if (duxRadiusImageView2 != null) {
            duxRadiusImageView2.setImageResource(R.drawable.im_ic_share_live_bottom_off);
        }
        DuxTextView duxTextView4 = this.Z4;
        if (duxTextView4 == null) {
            return;
        }
        duxTextView4.setText(R.string.__res_0x7f118029);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        IMMsgTextView iMMsgTextView = this.N4;
        if (iMMsgTextView != null) {
            IMMsgTextViewKt.LJIIIIZZ(iMMsgTextView, Z2(), this.C1, this);
        }
        return e4(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextRefLiveViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.N4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xe8);
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(itemView, this, 34));
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ChatRoomLiveStateManager chatRoomLiveStateManager = (ChatRoomLiveStateManager) InjectionViewModelKt.LIZIZ(context, "live_state_manager");
        this.a5 = chatRoomLiveStateManager;
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        this.e5 = new ViewOnTouchListenerC1745780vQD((Activity) context2, new InterfaceC1745750vQA() { // from class: X.1CuJ
            @Override // X.InterfaceC1745750vQA
            public void onDeliverEvent(MotionEvent motionEvent) {
                this.LIZ.onDeliverEvent(motionEvent);
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZ(MotionEvent motionEvent) {
                View view;
                TextRefLiveViewHolder textRefLiveViewHolder = this.LIZ;
                ContentViewContainer contentViewContainer = textRefLiveViewHolder.x;
                if (contentViewContainer != null && (view = contentViewContainer.LIZ) != null) {
                    textRefLiveViewHolder.handleContentLongClick(view);
                }
            }

            @Override // X.InterfaceC1745750vQA
            public final void onDoubleClick(MotionEvent currentDownEvent) {
                Intrinsics.checkNotNullParameter(currentDownEvent, "currentDownEvent");
                this.LIZ.doubleTap(currentDownEvent);
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZIZ(MotionEvent event) {
                Room room;
                String conversationId;
                Intrinsics.checkNotNullParameter(event, "event");
                TextRefLiveViewHolder textRefLiveViewHolder = this.LIZ;
                ChatRoomLiveStateManager chatRoomLiveStateManager2 = textRefLiveViewHolder.a5;
                if (chatRoomLiveStateManager2 != null) {
                    chatRoomLiveStateManager2.LJI(textRefLiveViewHolder.getRoomOwnerId());
                }
                TextRefLiveViewHolder textRefLiveViewHolder2 = this.LIZ;
                ShareLiveStateController shareLiveStateController = textRefLiveViewHolder2.b5;
                if (shareLiveStateController != null) {
                    HashMap<String, Room> map = textRefLiveViewHolder2.c5;
                    if (map != null) {
                        room = map.get(textRefLiveViewHolder2.getRoomOwnerId());
                    } else {
                        room = null;
                    }
                    SessionInfo sessionInfo = this.LIZ.n4;
                    if (sessionInfo != null) {
                        conversationId = sessionInfo.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    shareLiveStateController.LIZJ(room, null, conversationId, false);
                }
            }
        });
        if (chatRoomLiveStateManager != null) {
            chatRoomLiveStateManager.LJFF(this);
            chatRoomLiveStateManager.l = "im_ref_live";
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIh
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0Mat
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ TextRefLiveViewHolder LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                RefLiveContent refLiveContent = this.LJIIJ.d5;
                if (refLiveContent != null && (text = refLiveContent.getText()) != null && text.length() != 0) {
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                RefLiveContent refLiveContent;
                Intrinsics.checkNotNullParameter(v, "v");
                IMMsgTextView iMMsgTextView = this.LJIIJ.N4;
                if (iMMsgTextView != null) {
                    BaseContent baseContent2 = this.LJIIIZ;
                    String text = null;
                    if ((baseContent2 instanceof RefLiveContent) && (refLiveContent = (RefLiveContent) baseContent2) != null) {
                        text = refLiveContent.getText();
                    }
                    IMMsgTextViewKt.LIZJ(iMMsgTextView, text, "bpea-im_ref_live_message_long_click_copy");
                }
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        View view;
        int i2;
        View view2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        RefLiveContent refLiveContent = (RefLiveContent) item.LIZIZ;
        this.d5 = refLiveContent;
        if (refLiveContent == null) {
            C559630LqQ.LJFF("content null!", false, false, true, 4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content).setVisibility(8);
            return;
        }
        IMMsgTextView iMMsgTextView = this.N4;
        if (iMMsgTextView != null) {
            IMMsgTextViewKt.LIZLLL(iMMsgTextView, Z2(), refLiveContent.getText(), false, null, false, false, false, this.u2, null, null);
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            view = contentViewContainer.LIZ;
        } else {
            view = null;
        }
        C2249421CuH.LIZ(view, this.N4, (C1722340uoP) this.O4.getValue(), true, Z2().isSelf(), this.p2, isWallpaperFinalSet(), this.v, this.w);
        if (Z2().isSelf()) {
            i2 = R.string.__res_0x7f114862;
        } else {
            i2 = R.string.__res_0x7f114865;
        }
        bindExtraMentionTips(C0FEA.LIZ(i2), 11.0f);
        C0MYQ c0myq = this.P4;
        if (c0myq != null && (view2 = c0myq.LIZ) != null) {
            view2.setEnabled(true);
        }
        C0MYQ c0myq2 = this.P4;
        if (c0myq2 != null) {
            c0myq2.LIZIZ(Z2().getConversationId(), Z2().isSelf());
        }
        C0MYQ c0myq3 = this.P4;
        if (c0myq3 != null) {
            C2249421CuH.LIZIZ(c0myq3, this.N4, Z2().isSelf());
        }
        ShareLiveStateController shareLiveStateController = this.b5;
        if (shareLiveStateController != null) {
            shareLiveStateController.b = Z2();
            shareLiveStateController.c = refLiveContent;
        }
        ShareLiveStateController shareLiveStateController2 = this.b5;
        if (shareLiveStateController2 != null) {
            shareLiveStateController2.e = this.n4;
        }
        View view3 = this.Q4;
        if (view3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS640S0100000_34(this, 22));
        }
        UrlModel roomCover = refLiveContent.getRoomCover();
        if (roomCover != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.R4);
            c555440Ljf.LIZ.setUrlModel(roomCover);
            c555440Ljf.LIZ("TextRefLiveViewHolder-cover-default");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        } else {
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.R4);
            c555440Ljf2.LIZ.LJ = R.drawable.im_share_live_cover;
            c555440Ljf2.LIZ("TextRefLiveViewHolder-cover-default-res");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        }
        o4();
    }

    @Override // X.C14U3
    public final void setRoomData(HashMap<String, Room> map, HashMap<String, List<IChatGroupExtendData>> map2, HashMap<String, Long> roomUpdateTimeMap, Set<Long> set, HashMap<String, C2249371CuC> map3, HashMap<String, Boolean> map4) {
        Intrinsics.checkNotNullParameter(roomUpdateTimeMap, "roomUpdateTimeMap");
        this.c5 = map;
    }
}
