package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareclosefriend;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MFH;
import X.C0MZ8;
import X.C1707880uR5;
import X.C1732510v4o;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C575930Mbc;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCloseFriendCellUI extends AbsCellUI<ShareCloseFriendState> {
    public ShareCloseFriendContent content;
    public CircleImageView mAuthorAvatar;
    public View mAuthorLayout;
    public DmtTextView mAuthorName;
    public C1732510v4o mInvalidHolder;
    public DmtTextView mLabelView;
    public SmartImageView mStoryCoverImage;
    public ImageView mStoryPlayableImage;
    public Message message;
    public View myWallPaperMask;
    public SessionInfo sessionInfo;
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 362));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 361));
    public final Lazy refMediaMin$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 301));
    public final Lazy refMediaMax$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 300));
    public final View.OnLongClickListener longClickListener = new View.OnLongClickListener() { // from class: X.0BDa
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288670BDa.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(ViewOnLongClickListenerC288670BDa viewOnLongClickListenerC288670BDa, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(viewOnLongClickListenerC288670BDa.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.shareclosefriend.ShareCloseFriendCellUI$longClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_shareclosefriend_ShareCloseFriendCellUI$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            CellInteract cellInteractLIZ = viewOnLongClickListenerC288670BDa.a.getMHolderContext().LIZ();
            if (cellInteractLIZ != null) {
                Intrinsics.checkNotNull(view);
                cellInteractLIZ.LJJJJJ(view);
            }
            if (Boolean.TRUE != null) {
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final int getRefMediaMax() {
        return ((Number) this.refMediaMax$delegate.getValue()).intValue();
    }

    private final int getRefMediaMin() {
        return ((Number) this.refMediaMin$delegate.getValue()).intValue();
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    public final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1866710yZG.onEventV3("show_close_friends_moment_message");
    }

    private final String getToUserId() {
        String toUserIdIfSingleChat;
        StateHelper stateHelper = StateHelper.LIZ;
        Message message = this.message;
        stateHelper.getClass();
        if (StateHelper.LJIILIIL(message) || (toUserIdIfSingleChat = getToUserIdIfSingleChat()) == null) {
            return "";
        }
        return toUserIdIfSingleChat;
    }

    public final void setOnClickListener() {
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MSx
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                String itemId;
                String itemId2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareCloseFriendContent shareCloseFriendContent = this.a.content;
                String uid = null;
                if (shareCloseFriendContent != null && (itemId = shareCloseFriendContent.getItemId()) != null && itemId.length() != 0) {
                    Message message = this.a.message;
                    Intrinsics.checkNotNull(message);
                    C1731680v3T.LIZJ(message);
                    IIMChatRoomFlavorService iIMChatRoomFlavorServiceLIZLLL = DefaultChatRoomFlavorService.LIZLLL();
                    ShareCloseFriendContent shareCloseFriendContent2 = this.a.content;
                    if (shareCloseFriendContent2 != null) {
                        itemId2 = shareCloseFriendContent2.getItemId();
                    } else {
                        itemId2 = null;
                    }
                    ShareCloseFriendContent shareCloseFriendContent3 = this.a.content;
                    if (shareCloseFriendContent3 != null) {
                        shareCloseFriendContent3.getItemId();
                    }
                    this.a.getMessageModel();
                    AdapterController<Message> adapterController = this.a.getAdapterController();
                    if (adapterController == null || adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY) == null) {
                        CollectionsKt__CollectionsKt.emptyList();
                    }
                    ShareCloseFriendContent shareCloseFriendContent4 = this.a.content;
                    if (shareCloseFriendContent4 != null) {
                        uid = shareCloseFriendContent4.getUid();
                    }
                    iIMChatRoomFlavorServiceLIZLLL.LIZ(itemId2, uid);
                }
            }
        });
    }

    private final String getToUserIdIfSingleChat() {
        Conversation conversationLJJIJLIJ;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (conversationLJJIJLIJ = cellInteractLIZ.LJJIJLIJ()) != null) {
            long jLJJ = ConversationExtKt.LJJ(conversationLJJIJLIJ);
            if (jLJJ > 0) {
                return String.valueOf(jLJJ);
            }
            return "";
        }
        return "";
    }

    private final void tryModifyLabelVisibility(int i) {
        DmtTextView dmtTextView = this.mLabelView;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        C1732510v4o c1732510v4o = this.mInvalidHolder;
        if (c1732510v4o != null) {
            C1732510v4o.LIZLLL(c1732510v4o, getItemView(), this.longClickListener);
        }
        setOnClickListener();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        initBubbleView(getItemView());
        this.mInvalidHolder = new C1732510v4o();
    }

    private final void modifyCoverLayoutParams(ShareCloseFriendContent shareCloseFriendContent) {
        Pair<Integer, Integer> pairMeasureCloseRef = measureCloseRef(shareCloseFriendContent.getWidth(), shareCloseFriendContent.getHeight());
        SmartImageView smartImageView = this.mStoryCoverImage;
        if (smartImageView != null) {
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            layoutParams.width = pairMeasureCloseRef.getFirst().intValue();
            layoutParams.height = pairMeasureCloseRef.getSecond().intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        }
    }

    public final void initBubbleView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mStoryPlayableImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nl__res_0x7f0a5b6a);
        this.mStoryCoverImage = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nl7);
        this.myWallPaperMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4kr_res_0x7f0ac65a);
        this.mAuthorAvatar = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mlg);
        this.mAuthorName = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mlh);
        this.mAuthorLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pc2);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1x8_res_0x7f0ab58f);
        if (dmtTextView != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            dmtTextView.setText(platformAbility.getBrand().getString(R.string.__res_0x7f113d24, platformAbility.getBrand().getDefaultMapForMoment()));
        } else {
            dmtTextView = null;
        }
        this.mLabelView = dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19b1, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    private final Pair<Integer, Integer> measureCloseRef(float f, float f2) {
        float refMediaMin;
        float fMin;
        if (f > 0.0f && f2 > 0.0f) {
            float f3 = f / f2;
            if (f == f2) {
                refMediaMin = getRefMediaMin();
                fMin = getRefMediaMin();
            } else {
                refMediaMin = getRefMediaMin();
                fMin = Math.min(getRefMediaMax(), refMediaMin / f3);
            }
            return new Pair<>(Integer.valueOf((int) (refMediaMin + 0.5f)), Integer.valueOf((int) (fMin + 0.5f)));
        }
        return new Pair<>(Integer.valueOf(getRefMediaMin()), Integer.valueOf(getRefMediaMin()));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareCloseFriendState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareCloseFriendState state, int i, List<? extends Object> payloads) {
        Long lValueOf;
        LikePanelCellLogic likePanelCellLogic;
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ShareCloseFriendContent content = state.getContent();
        if (content == null) {
            return;
        }
        this.content = content;
        this.message = state.getMessage();
        this.sessionInfo = state.getSessionInfo();
        ShareCloseFriendContent content2 = state.getContent();
        View view = this.mAuthorLayout;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        ImageView imageView = this.mStoryPlayableImage;
        if (imageView != null) {
            if (content2.getType() == 10801) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        tryModifyLabelVisibility(8);
        C555440Ljf c555440Ljf = new C555440Ljf(this.mStoryCoverImage);
        c555440Ljf.LIZ.setUrlModel(content2.getCoverUrl());
        c555440Ljf.LIZ("cause_ShareCloseFriendViewHolder");
        Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_bg_cf_card_default);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        modifyCoverLayoutParams(content2);
        C1732510v4o c1732510v4o = this.mInvalidHolder;
        if (c1732510v4o != null && c1732510v4o.LIZ(getItemView(), state.getMessage(), content2, payloads)) {
            Integer numLIZ = C575930Mbc.LIZ(this.sessionInfo);
            String toUserId = getToUserId();
            Message message = this.message;
            if (message != null) {
                lValueOf = Long.valueOf(message.getSender());
            } else {
                lValueOf = null;
            }
            C1854550yFe.LIZLLL(numLIZ, "close_moment", toUserId, String.valueOf(lValueOf));
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
                likePanelCellLogic.forceHide();
            }
        }
    }
}
