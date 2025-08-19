package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.vslive;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MY0;
import X.C0MY7;
import X.C0MZ8;
import X.C0XNL;
import X.C1746200vQt;
import X.C1748700vUv;
import X.C1854550yFe;
import X.C1854630yFm;
import X.C555440Ljf;
import X.InterfaceC581950MlK;
import X.RunnableC1856130yIC;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class VsLiveCellUI extends AbsCellUI<VsLiveState> implements View.OnClickListener {
    public static final C0MY7 Companion = new Object() { // from class: X.0MY7
    };
    public static final String TAG = "ShareLiveReceiveViewHolder";
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 403));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ShareVsLiveContent content;
    public Context context;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MY0 itemData;
    public RemoteImageView mBottomAvatarIv;
    public ViewGroup mBottomContainer;
    public TextView mBottomEpisodeDes;
    public TextView mBottomNameTv;
    public RemoteImageView mContentAvatarIv;
    public TextView mContentEpisodeTv;
    public TextView mContentFollowTv;
    public TextView mContentLiveTv;
    public TextView mContentNameTv;
    public ImageView mContentPhotoIv;
    public LinearLayout mContentTag;
    public TextView mContentTitleTv;
    public ImageView mContentVideoIv;
    public RemoteImageView mCoverIv;
    public LinearLayout mNameLayout;
    public ViewGroup mTopContainer;
    public TextView mVSContentTitleTV;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ShareVsLiveContent shareVsLiveContent = this.content;
        if (!(shareVsLiveContent instanceof ShareVsLiveContent)) {
            shareVsLiveContent = null;
        }
        C1854630yFm.LIZJ(shareVsLiveContent);
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(VsLiveCellLogic.class);
        }
        return null;
    }

    public final void jumpToProfile() {
        ShareVsLiveContent shareVsLiveContent = this.content;
        if ((shareVsLiveContent instanceof ShareVsLiveContent) && shareVsLiveContent != null) {
            C1748700vUv.LIZ.LIZIZ(null, shareVsLiveContent.getRoomOwnerId(), shareVsLiveContent.getRoomSecOwnerId());
            new C1854550yFe().LJIILIIL(shareVsLiveContent.getRoomOwnerId(), "chat", "click_head");
        }
    }

    public final String schema() {
        ShareVsLiveContent shareVsLiveContent = this.content;
        if ((shareVsLiveContent instanceof ShareVsLiveContent) && shareVsLiveContent != null) {
            Integer roomStageType = shareVsLiveContent.getRoomStageType();
            String str = "webcast_room";
            if (roomStageType != null) {
                if (roomStageType.intValue() == 2) {
                    if (!shareVsLiveContent.isMergeVS()) {
                        str = "webcast_vs_room";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sslocal://");
                    sb.append(str);
                    sb.append("?episode_stage=2&room_id=");
                    sb.append(shareVsLiveContent.getRoomId());
                    sb.append("&user_id=");
                    sb.append(shareVsLiveContent.getRoomOwnerId());
                    sb.append("&enter_from_merge=chat&enter_method=live_cover");
                    return StringBuilderCache.release(sb);
                }
                if (roomStageType.intValue() == 1) {
                    if (!shareVsLiveContent.isMergeVS()) {
                        str = "webcast_vs_room";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sslocal://");
                    sb2.append(str);
                    sb2.append("?episode_stage=1&room_id=");
                    sb2.append(shareVsLiveContent.getRoomId());
                    sb2.append("&user_id=");
                    sb2.append(shareVsLiveContent.getRoomOwnerId());
                    sb2.append("&enter_from_merge=chat&enter_method=live_cover");
                    return StringBuilderCache.release(sb2);
                }
                if (roomStageType.intValue() == 4) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sslocal://webcast_room?replay_id=");
                    sb3.append(shareVsLiveContent.getReplayId());
                    sb3.append("&multitab_select_tabid=");
                    sb3.append(shareVsLiveContent.getTabId());
                    sb3.append("&collection_id=");
                    sb3.append(shareVsLiveContent.getCollectionid());
                    sb3.append("&enter_from_merge=chat&enter_method=live_cover&content_type=replay&token_form=link");
                    return StringBuilderCache.release(sb3);
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void bindRoomInfo(ShareVsLiveContent shareVsLiveContent) {
        if (shareVsLiveContent != null && getCurrentMessage() != null) {
            ViewGroup viewGroup = this.mBottomContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            TextView textView = this.mContentLiveTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.mCoverIv);
            c555440Ljf.LIZ.setUrlModel(shareVsLiveContent.getRoomCover());
            RemoteImageView remoteImageView = this.mCoverIv;
            Intrinsics.checkNotNull(remoteImageView);
            c555440Ljf.LIZ.LJFF = remoteImageView.getWidth();
            c555440Ljf.LIZ("cause_VsLiveViewHolder3");
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLJ = ZoomUtils.LJ(context, 98.0d);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = iLJ;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    public void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, this.mContentAvatarIv) || Intrinsics.areEqual(v, this.mContentNameTv) || Intrinsics.areEqual(v, this.mBottomAvatarIv)) {
            ShareVsLiveContent shareVsLiveContent = this.content;
            if ((shareVsLiveContent instanceof ShareVsLiveContent) && shareVsLiveContent != null) {
                C1748700vUv.LIZ.LIZIZ(null, shareVsLiveContent.getRoomOwnerId(), shareVsLiveContent.getRoomSecOwnerId());
            }
        }
        if (Intrinsics.areEqual(v, this.mContentFollowTv)) {
            SessionInfo mSessionInfo = getMSessionInfo();
            AdapterController<Message> adapterController = getAdapterController();
            if (mSessionInfo != null && adapterController != null) {
                Message currentMessage = getCurrentMessage();
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Worker.postWorker(new RunnableC1856130yIC(currentMessage, mSessionInfo, adapterController, context));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindRoomTitle(ShareVsLiveContent shareVsLiveContent) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String roomTitle = shareVsLiveContent.getRoomTitle();
        String str = "";
        T t2 = roomTitle;
        if (roomTitle == null) {
            t2 = "";
        }
        objectRef.element = t2;
        Integer roomStageType = shareVsLiveContent.getRoomStageType();
        if (roomStageType != null && roomStageType.intValue() == 4) {
            TextView textView = this.mContentTitleTv;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.mVSContentTitleTV;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        Integer roomStageType2 = shareVsLiveContent.getRoomStageType();
        if (roomStageType2 != null && roomStageType2.intValue() == 3) {
            Integer episodeUpdateStatus = shareVsLiveContent.getEpisodeUpdateStatus();
            T tRelease = str;
            if (episodeUpdateStatus != null) {
                if (episodeUpdateStatus.intValue() == 3) {
                    TextView textView3 = this.mVSContentTitleTV;
                    if (textView3 != null) {
                        Context context = getItemView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        IMViewExtKt.LIZJ(textView3, ZoomUtils.LJ(context, 5.0d));
                    }
                    String episodePreviewText = shareVsLiveContent.getEpisodePreviewText();
                    tRelease = str;
                    if (episodePreviewText != null) {
                        tRelease = episodePreviewText;
                    }
                } else if (episodeUpdateStatus.intValue() == 1) {
                    String episodePreviewText2 = shareVsLiveContent.getEpisodePreviewText();
                    if (episodePreviewText2 != null && episodePreviewText2.length() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("更新中 · ");
                        sb.append(shareVsLiveContent.getEpisodePreviewText());
                        tRelease = StringBuilderCache.release(sb);
                    } else {
                        tRelease = "更新中";
                    }
                } else {
                    tRelease = str;
                    if (episodeUpdateStatus.intValue() == 2) {
                        tRelease = "已完结";
                    }
                }
            }
            objectRef.element = tRelease;
            TextView textView4 = this.mContentTitleTv;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.mVSContentTitleTV;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            TextView textView6 = this.mVSContentTitleTV;
            if (textView6 != null) {
                textView6.setTextSize(11.0f);
            }
            TextView textView7 = this.mVSContentTitleTV;
            if (textView7 != null) {
                textView7.setText((CharSequence) objectRef.element);
                return;
            }
            return;
        }
        final SpannableString spannableString = new SpannableString((CharSequence) objectRef.element);
        LinearLayout linearLayout = this.mContentTag;
        if (linearLayout != null) {
            TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0MY6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView8;
                    TextView textView9 = this.a.mContentLiveTv;
                    if ((textView9 != null && textView9.getVisibility() == 0) || ((textView8 = this.a.mContentEpisodeTv) != null && textView8.getVisibility() == 0)) {
                        LinearLayout linearLayout2 = this.a.mContentTag;
                        Intrinsics.checkNotNull(linearLayout2);
                        int width = linearLayout2.getWidth();
                        Context context2 = this.a.getItemView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new LeadingMarginSpan.Standard(width + ZoomUtils.LJ(context2, 5.0d), 0), 0, objectRef.element.length(), 17);
                    }
                    TextView textView10 = this.a.mContentTitleTv;
                    if (textView10 != null) {
                        textView10.setText(spannableString);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindRoomTag(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent r8) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.vslive.VsLiveCellUI.bindRoomTag(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.mNameLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.crj);
        this.mContentAvatarIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e3o);
        this.mContentNameTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e4__res_0x7f0a254e);
        this.mContentFollowTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e4g);
        this.mCoverIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e33);
        this.mContentLiveTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e41);
        this.mContentPhotoIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e5d);
        this.mContentVideoIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e6e);
        this.mBottomContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.a_x_res_0x7f0a0c61);
        this.mBottomAvatarIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.b4q);
        this.mBottomNameTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.b97);
        this.mContentEpisodeTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e4a);
        this.mContentTag = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e5v);
        this.mContentTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e50);
        this.mVSContentTitleTV = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._44v_res_0x7f0ac986);
        this.mBottomEpisodeDes = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.b7x);
        this.mTopContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.v4__res_0x7f0a90bb);
        TextView textView = this.mContentFollowTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        RemoteImageView remoteImageView = this.mContentAvatarIv;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, this);
        }
        TextView textView2 = this.mContentNameTv;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        RemoteImageView remoteImageView2 = this.mBottomAvatarIv;
        if (remoteImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, this);
        }
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 55);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        this.alphaAnimTouchHandle.LJIIJ(this.mContentFollowTv, this.mContentAvatarIv, this.mContentNameTv);
        this.context = getItemView().getContext();
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VsLiveCellUI vsLiveCellUI, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vsLiveCellUI, view);
        } else {
            OperateMonitor.onClick(view, vsLiveCellUI.getClass().getName());
            com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vsLiveCellUI, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19d2, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VsLiveCellUI vsLiveCellUI, View view) {
        String simpleName;
        vsLiveCellUI.com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(vsLiveCellUI.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.vslive.VsLiveCellUI", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_vslive_VsLiveCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((VsLiveState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(VsLiveState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MY0 c0my0;
        C1746200vQt c1746200vQt;
        Integer roomStageType;
        String strRelease;
        int i2;
        int i3;
        List<C1746200vQt> listLJIIJJI;
        List<C1746200vQt> listLJIIJJI2;
        Object next;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C1746200vQt c1746200vQt2 = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MY0) {
            c0my0 = (C0MY0) c0mxr;
        } else {
            c0my0 = null;
        }
        this.itemData = c0my0;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        Message currentMessage = getCurrentMessage();
        ShareVsLiveContent shareVsLiveContent = this.content;
        if (shareVsLiveContent != null) {
            TextView textView = this.mContentLiveTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.mContentFollowTv;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ImageView imageView = this.mContentPhotoIv;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            LinearLayout linearLayout = this.mNameLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView3 = this.mContentTitleTv;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.mVSContentTitleTV;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.mVSContentTitleTV;
            if (textView5 != null) {
                IMViewExtKt.LIZJ(textView5, 0);
            }
            TextView textView6 = this.mVSContentTitleTV;
            if (textView6 != null) {
                IMViewExtKt.setTopMargin(textView6, 0);
            }
            ViewGroup viewGroup = this.mBottomContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            C0MY0 c0my02 = this.itemData;
            if (c0my02 != null && (listLJIIJJI2 = c0my02.LJIIJJI()) != null) {
                Iterator<T> it = listLJIIJJI2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1746200vQt) next).LJII, "tag_cover")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c1746200vQt = (C1746200vQt) next;
            } else {
                c1746200vQt = null;
            }
            C0MY0 c0my03 = this.itemData;
            if (c0my03 != null && (listLJIIJJI = c0my03.LJIIJJI()) != null) {
                Iterator<T> it2 = listLJIIJJI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((C1746200vQt) next2).LJII, "tag_avatar")) {
                        c1746200vQt2 = next2;
                        break;
                    }
                }
                c1746200vQt2 = c1746200vQt2;
            }
            if (c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.mCoverIv, null, null, null, false);
            } else if (shareVsLiveContent.getRoomCover() != null) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.mCoverIv);
                c555440Ljf.LIZ.setUrlModel(shareVsLiveContent.getRoomCover());
                c555440Ljf.LIZ("cause_VsLiveViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            } else {
                C555440Ljf c555440Ljf2 = new C555440Ljf(this.mCoverIv);
                c555440Ljf2.LIZ.LJ = R.drawable.im_share_live_cover;
                c555440Ljf2.LIZ("cause_VsLiveViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            }
            if (c1746200vQt2 != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt2, this.mContentAvatarIv, null, null, null, false);
                ImFrescoHelper.LJIIIZ(c1746200vQt2, this.mBottomAvatarIv, null, null, null, false);
            } else {
                ImFrescoHelper.LIZ(this.mContentAvatarIv, shareVsLiveContent.getRoomOwnerAvatar(), "VsLiveViewHolder");
                ImFrescoHelper.LIZ(this.mBottomAvatarIv, shareVsLiveContent.getRoomOwnerAvatar(), "VsLiveViewHolder1");
            }
            TextView textView7 = this.mContentNameTv;
            if (textView7 != null) {
                textView7.setText(shareVsLiveContent.getRoomOwnerName());
            }
            TextView textView8 = this.mBottomNameTv;
            if (textView8 != null) {
                textView8.setText(shareVsLiveContent.getRoomOwnerName());
            }
            RemoteImageView remoteImageView = this.mContentAvatarIv;
            if (remoteImageView != null) {
                remoteImageView.setTag(50331648, 24);
            }
            RemoteImageView remoteImageView2 = this.mContentAvatarIv;
            if (remoteImageView2 != null) {
                remoteImageView2.setTag(100663296, shareVsLiveContent);
            }
            TextView textView9 = this.mContentNameTv;
            if (textView9 != null) {
                textView9.setTag(50331648, 24);
            }
            TextView textView10 = this.mContentNameTv;
            if (textView10 != null) {
                textView10.setTag(100663296, shareVsLiveContent);
            }
            TextView textView11 = this.mContentFollowTv;
            if (textView11 != null) {
                textView11.setTag(50331648, 5);
            }
            TextView textView12 = this.mContentFollowTv;
            if (textView12 != null) {
                textView12.setTag(67108864, currentMessage);
            }
            RemoteImageView remoteImageView3 = this.mBottomAvatarIv;
            if (remoteImageView3 != null) {
                remoteImageView3.setTag(50331648, 24);
            }
            RemoteImageView remoteImageView4 = this.mBottomAvatarIv;
            if (remoteImageView4 != null) {
                remoteImageView4.setTag(100663296, shareVsLiveContent);
            }
            LinearLayout linearLayout2 = this.mNameLayout;
            if (linearLayout2 != null) {
                Context context = getItemView().getContext();
                if (this.isSelfMessage) {
                    i3 = R.color.__res_0x7f0610c3;
                } else {
                    i3 = R.color.__res_0x7f0610bf;
                }
                linearLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
            }
            TextView textView13 = this.mContentNameTv;
            if (textView13 != null) {
                Context context2 = getItemView().getContext();
                if (this.isSelfMessage) {
                    i2 = R.color.__res_0x7f0610ea;
                } else {
                    i2 = R.color.__res_0x7f0610eb;
                }
                textView13.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2));
            }
            ImageView imageView2 = this.mContentVideoIv;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(R.drawable.im_bg_msg_vs_live_card_opt);
            }
            ViewGroup viewGroup2 = this.mBottomContainer;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundResource(R.drawable.im_bg_share_video_desc_opt);
            }
            bindRoomInfo(shareVsLiveContent);
            bindRoomTag(shareVsLiveContent);
            bindRoomTitle(shareVsLiveContent);
            Integer roomStageType2 = shareVsLiveContent.getRoomStageType();
            if ((roomStageType2 != null && roomStageType2.intValue() == 3) || ((roomStageType = shareVsLiveContent.getRoomStageType()) != null && roomStageType.intValue() == 4)) {
                String roomEpisode = shareVsLiveContent.getRoomEpisode();
                String str = "";
                if (roomEpisode == null) {
                    roomEpisode = "";
                }
                String roomTitle = shareVsLiveContent.getRoomTitle();
                if (roomTitle != null) {
                    str = roomTitle;
                }
                TextView textView14 = this.mBottomEpisodeDes;
                if (textView14 != null) {
                    if (roomEpisode.length() > 0 && str.length() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(roomEpisode);
                        sb.append((char) 65372);
                        sb.append(str);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(roomEpisode);
                        sb2.append(str);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    textView14.setText(strRelease);
                }
                RemoteImageView remoteImageView5 = this.mBottomAvatarIv;
                if (remoteImageView5 != null) {
                    Context context3 = getItemView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    int iLJI = ZoomUtils.LJI(context3, 20);
                    Context context4 = getItemView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    int iLJI2 = ZoomUtils.LJI(context4, 20);
                    ViewGroup.LayoutParams layoutParams = remoteImageView5.getLayoutParams();
                    if (layoutParams != null) {
                        if (iLJI >= 0) {
                            layoutParams.width = iLJI;
                        }
                        if (iLJI2 >= 0) {
                            layoutParams.height = iLJI2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView5, layoutParams);
                    }
                }
                TextView textView15 = this.mBottomNameTv;
                if (textView15 != null) {
                    Context context5 = getItemView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    IMViewExtKt.LIZJ(textView15, ZoomUtils.LJI(context5, 6));
                }
                ViewGroup viewGroup3 = this.mTopContainer;
                if (viewGroup3 != null) {
                    Context context6 = getItemView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    IMViewExtKt.setTopMargin(viewGroup3, ZoomUtils.LJI(context6, 8));
                }
            }
        }
    }
}
