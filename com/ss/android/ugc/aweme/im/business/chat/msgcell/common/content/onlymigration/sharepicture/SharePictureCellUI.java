package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0FF8;
import X.C0FQE;
import X.C0MFG;
import X.C0MFH;
import X.C0MKE;
import X.C0MXR;
import X.C0MZ8;
import X.C0XNL;
import X.C1707020uPh;
import X.C1729600v07;
import X.C1732430v4g;
import X.C1732510v4o;
import X.C1732790v5G;
import X.C1754270vdu;
import X.C332801At;
import X.C555440Ljf;
import X.InterfaceC581950MlK;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.utils.SystemContentExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class SharePictureCellUI extends AbsCellUI<SharePictureState> implements View.OnClickListener {
    public SharePictureContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MKE itemData;
    public View mBubbleLayout;
    public RemoteImageView mContentAvatarIv;
    public TextView mContentFollowTv;
    public TextView mContentLiveTv;
    public TextView mContentNameTv;
    public ImageView mContentPhotoIv;
    public TextView mContentTitleTv;
    public ImageView mContentVideoIv;
    public SmartImageView mCoverIv;
    public C1732510v4o mInvalidHolder;
    public String callerId = "IMSharePicRecv";
    public final String TAG = "ShareAwemeReceiveViewHolder";
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 376));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 375));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final View.OnLongClickListener longClickListener = new View.OnLongClickListener() { // from class: X.0BDc
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288690BDc.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(ViewOnLongClickListenerC288690BDc viewOnLongClickListenerC288690BDc, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(viewOnLongClickListenerC288690BDc.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharepicture.SharePictureCellUI$longClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            CellInteract cellInteractLIZ = viewOnLongClickListenerC288690BDc.a.getMHolderContext().LIZ();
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final SharePictureContent getContent() {
        return this.content;
    }

    public final C0MKE getItemData() {
        return this.itemData;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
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

    public final C0MKE getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share.SharePictureData");
        return (C0MKE) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(SharePictureCellLogic.class);
        }
        return null;
    }

    public final void setContent(SharePictureContent sharePictureContent) {
        this.content = sharePictureContent;
    }

    public final void setItemData(C0MKE c0mke) {
        this.itemData = c0mke;
    }

    public final void setSelfMessage(boolean z) {
        this.isSelfMessage = z;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void setAutoMirror(View view) {
        Drawable background;
        if (view != null && (background = view.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        C1732510v4o c1732510v4o;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        if (C1707020uPh.LIZ() && (c1732510v4o = this.mInvalidHolder) != null) {
            C1732510v4o.LIZLLL(c1732510v4o, getItemView(), this.longClickListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        initViewRefs(parent);
        if (this.isSelfMessage) {
            this.callerId = "IMSharePicSend";
        }
    }

    public void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI__onClick$___twin___(View v) throws JSONException {
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, this.mContentNameTv) || Intrinsics.areEqual(v, this.mContentAvatarIv)) {
            SharePictureContent sharePictureContent = this.content;
            if ((sharePictureContent instanceof ShareAwemeContent) && sharePictureContent != null) {
                C1732430v4g.LIZIZ(sharePictureContent);
            }
        }
    }

    private final void initViewRefs(View view) {
        this.mBubbleLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.crj);
        this.mContentAvatarIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3o);
        this.mContentNameTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4__res_0x7f0a254e);
        this.mContentFollowTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4g);
        this.mCoverIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e33);
        this.mContentLiveTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e41);
        this.mContentPhotoIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5d);
        this.mContentVideoIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e6e);
        this.mContentTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e51);
        setAutoMirror(this.mBubbleLayout);
        this.mInvalidHolder = new C1732510v4o();
        this.alphaAnimTouchHandle.LJIIJ(this.mContentFollowTv, this.mContentAvatarIv, this.mContentNameTv);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 43);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        TextView textView = this.mContentFollowTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS26S0200000_13(this, view, 34));
        }
        TextView textView2 = this.mContentNameTv;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        RemoteImageView remoteImageView = this.mContentAvatarIv;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, this);
        }
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SharePictureCellUI sharePictureCellUI, View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(sharePictureCellUI, view);
        } else {
            OperateMonitor.onClick(view, sharePictureCellUI.getClass().getName());
            com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(sharePictureCellUI, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19cc, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void setContentFollowVisibility(IMUser iMUser, ShareAwemeContent shareAwemeContent) {
        int followStatus;
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = 0;
        }
        boolean zEquals = TextUtils.equals(shareAwemeContent.getUser(), C0FQE.LIZ());
        if (followStatus == 0 && !zEquals && C1754270vdu.LIZ().LIZ().needAwemeMsgShowFollow()) {
            TextView textView = this.mContentFollowTv;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.mContentFollowTv;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SharePictureCellUI sharePictureCellUI, View view) throws JSONException {
        String simpleName;
        sharePictureCellUI.com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(sharePictureCellUI.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharepicture.SharePictureCellUI", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharepicture_SharePictureCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SharePictureState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SharePictureState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MKE c0mke;
        TextView textView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MKE) {
            c0mke = (C0MKE) c0mxr;
        } else {
            c0mke = null;
        }
        this.itemData = c0mke;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        SharePictureContent sharePictureContent = this.content;
        if ((sharePictureContent instanceof SharePictureContent) && sharePictureContent != null) {
            int awemeType = sharePictureContent.getAwemeType();
            if (awemeType != 0 && awemeType != 23) {
                ImageView imageView = this.mContentVideoIv;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ImageView imageView2 = this.mContentPhotoIv;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                TextView textView2 = this.mContentFollowTv;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            } else {
                ImageView imageView3 = this.mContentVideoIv;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                ImageView imageView4 = this.mContentPhotoIv;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                TextView textView3 = this.mContentFollowTv;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                if (awemeType == 23 && (textView = this.mContentLiveTv) != null) {
                    textView.setVisibility(0);
                }
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.mCoverIv);
            frescoLoadParams.setUrlModel(sharePictureContent.getCoverUrl());
            frescoLoadParams.setCallerId(this.callerId);
            frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            C555440Ljf c555440Ljf = new C555440Ljf(this.mContentAvatarIv);
            c555440Ljf.LIZ.setUrlModel(sharePictureContent.getContentThumb());
            c555440Ljf.LIZ("cause_SharePictureViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            TextView textView4 = this.mContentNameTv;
            if (textView4 != null) {
                textView4.setText(sharePictureContent.getContentName());
            }
            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
            Message currentMessage = getCurrentMessage();
            c1732790v5G.getClass();
            String strLJ = C1732790v5G.LJ(currentMessage);
            if (strLJ == null) {
                strLJ = sharePictureContent.getTitle();
            }
            if (!TextUtils.isEmpty(strLJ)) {
                TextView textView5 = this.mContentTitleTv;
                if (textView5 != null) {
                    textView5.setText(strLJ);
                }
                TextView textView6 = this.mContentTitleTv;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
            } else {
                TextView textView7 = this.mContentTitleTv;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
            }
            if (awemeType != 0 && awemeType != 2) {
                TextView textView8 = this.mContentFollowTv;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
            } else {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = sharePictureContent.getUser();
                c0ff8.LIZ.LIZIZ = sharePictureContent.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "ShareAwemeReceiveViewHolder-bind";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, sharePictureContent, 59));
            }
            C1732510v4o c1732510v4o = this.mInvalidHolder;
            if (c1732510v4o != null) {
                c1732510v4o.LIZ(getItemView(), getItem().LIZ, sharePictureContent, payloads);
            }
        }
        if (C1729600v07.LJJIFFI(getCurrentMessage()) && !C332801At.LIZ().LIZLLL) {
            SystemContentExtKt.LIZ(getCurrentMessage());
        }
    }
}
