package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecollects;

import X.C05I4;
import X.C0FEA;
import X.C0MC4;
import X.C0MC5;
import X.C0MFG;
import X.C0MFH;
import X.C0MKG;
import X.C0MXR;
import X.C0MZ8;
import X.C1732510v4o;
import X.C1743720vMt;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2423811Jns;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.util.LruCache;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCollectsCellUI extends AbsCellUI<ShareCollectsState> {
    public ShareCollectsContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MKG itemData;
    public TextView mCollectsContent;
    public ImageView mCollectsCover;
    public View mCollectsLayout;
    public TextView mCollectsTitle;
    public C1732510v4o mInvalidHolder;
    public Boolean oldInvalidState;
    public final Lazy messageCardRequestManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 363));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final View.OnLongClickListener longClickListener = new View.OnLongClickListener() { // from class: X.0BDX
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, C0BDX.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(C0BDX c0bdx, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(c0bdx.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharecollects.ShareCollectsCellUI$longClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharecollects_ShareCollectsCellUI$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            CellInteract cellInteractLIZ = c0bdx.a.getMHolderContext().LIZ();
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

    public final ShareCollectsContent getContent() {
        return this.content;
    }

    public final C0MKG getItemData() {
        return this.itemData;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.oldInvalidState = null;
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

    public final MessageCardRequestManager getMessageCardRequestManager() {
        return (MessageCardRequestManager) this.messageCardRequestManager$delegate.getValue();
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareCollectsCellLogic.class);
        }
        return null;
    }

    public final C0MKG getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.collect.ShareCollectsData");
        return (C0MKG) c0mxr;
    }

    private final void applyZoomUtils() {
        View view = this.mCollectsLayout;
        if (view != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ZoomUtils.LJIIIZ(context)) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i = view.getLayoutParams().width;
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.width = Math.min(i, C1743720vMt.LIZ(-1, context2, false));
                view.requestLayout();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
        boolean zLIZ = C0MC4.LIZ(getCurrentMessage(), this.content);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(zLIZ ? 1 : 0, "is_visible");
        C1866710yZG.LJFF("chat_favourite_folder_show", c1849320y7D.builder());
    }

    public final void setContent(ShareCollectsContent shareCollectsContent) {
        this.content = shareCollectsContent;
    }

    public final void setItemData(C0MKG c0mkg) {
        this.itemData = c0mkg;
    }

    public final void setSelfMessage(boolean z) {
        this.isSelfMessage = z;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        C1732510v4o c1732510v4o = this.mInvalidHolder;
        if (c1732510v4o != null) {
            C1732510v4o.LIZLLL(c1732510v4o, getItemView(), this.longClickListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.mCollectsContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.d71);
        this.mCollectsLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.content_layout);
        this.mCollectsTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.d73);
        this.mCollectsCover = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.d72);
        this.mInvalidHolder = new C1732510v4o();
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 36);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        applyZoomUtils();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19b6, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareCollectsState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareCollectsState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MKG c0mkg;
        CellInteract cellInteractLIZ;
        LikePanelCellLogic likePanelCellLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null) {
            c0mxr = cellInteractLIZ2.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MKG) {
            c0mkg = (C0MKG) c0mxr;
        } else {
            c0mkg = null;
        }
        this.itemData = c0mkg;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ShareCollectsContent shareCollectsContent = this.content;
        if ((shareCollectsContent instanceof ShareCollectsContent) && shareCollectsContent != null) {
            String strLIZ = C0FEA.LIZ(R.string.__res_0x7f114479);
            TextView textView = this.mCollectsTitle;
            if (textView != null) {
                String collectsName = shareCollectsContent.getCollectsName();
                if (collectsName != null) {
                    strLIZ = collectsName;
                }
                textView.setText(strLIZ);
            }
            TextView textView2 = this.mCollectsContent;
            if (textView2 != null) {
                String str = String.format(C0FEA.LIZ(R.string.__res_0x7f114478), Arrays.copyOf(new Object[]{Integer.valueOf(shareCollectsContent.getCollectsCount())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
            LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
            boolean zLIZ = C0MC4.LIZ(getItem().LIZ, shareCollectsContent);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(payloads);
            Boolean bool = this.oldInvalidState;
            if (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(zLIZ))) {
                arrayList.add(0, "payload_tag_aweme_invalid");
            }
            this.oldInvalidState = Boolean.valueOf(zLIZ);
            C1732510v4o c1732510v4o = this.mInvalidHolder;
            if (c1732510v4o != null) {
                c1732510v4o.LIZ(getItemView(), getItem().LIZ, shareCollectsContent, arrayList);
            }
            if (!zLIZ && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
                likePanelCellLogic.forceHide();
            }
        }
    }
}
