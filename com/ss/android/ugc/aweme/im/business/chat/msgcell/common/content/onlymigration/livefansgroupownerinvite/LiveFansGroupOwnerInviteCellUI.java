package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livefansgroupownerinvite;

import X.C05I4;
import X.C1720800ulv;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1749930vWu;
import X.C1754270vdu;
import X.C1835800xlP;
import X.C1837440xo3;
import X.C1866710yZG;
import X.C20433414qf;
import Y.ACListenerS23S1300000_8;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS58S1200000_8;
import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveFansGroupOwnerInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LiveFansGroupOwnerInviteCellUI extends AbsCellUI<LiveFansGroupOwnerInviteState> {
    public static final C1837440xo3 Companion = new Object() { // from class: X.0xo3
    };
    public LiveFansGroupOwnerInviteContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public AvatarImageView mAvatarView;
    public ImageView mCloseIv;
    public String mConversationId;
    public AppCompatCheckBox mGiftTwentyCb;
    public DmtTextView mInviteTxt;
    public AppCompatCheckBox mLevelTwentyCb;
    public Message mMessage;
    public AppCompatCheckBox mRoomManagerCb;
    public int mSelectCbCount;
    public AppCompatCheckBox mTimeTwentyCb;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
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
        C1866710yZG.onEventV3("livesdk_fansgroup_anchorinvitecard_show");
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(LiveFansGroupOwnerInviteCellLogic.class);
        }
        return null;
    }

    private final void initListener() {
        DmtTextView dmtTextView = this.mInviteTxt;
        ImageView imageView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS73S0100000_36(this, 19));
        AppCompatCheckBox appCompatCheckBox = this.mRoomManagerCb;
        if (appCompatCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoomManagerCb");
            appCompatCheckBox = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xnv
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.handleCbCheckedChangeEvent(z);
            }
        });
        AppCompatCheckBox appCompatCheckBox2 = this.mGiftTwentyCb;
        if (appCompatCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGiftTwentyCb");
            appCompatCheckBox2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox2, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xnw
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.handleCbCheckedChangeEvent(z);
            }
        });
        AppCompatCheckBox appCompatCheckBox3 = this.mTimeTwentyCb;
        if (appCompatCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTimeTwentyCb");
            appCompatCheckBox3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox3, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xnx
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.handleCbCheckedChangeEvent(z);
            }
        });
        AppCompatCheckBox appCompatCheckBox4 = this.mLevelTwentyCb;
        if (appCompatCheckBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLevelTwentyCb");
            appCompatCheckBox4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox4, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xny
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.handleCbCheckedChangeEvent(z);
            }
        });
        ImageView imageView2 = this.mCloseIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseIv");
        } else {
            imageView = imageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2414));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doRealInviteCoreMember() {
        /*
            r9 = this;
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mRoomManagerCb
            java.lang.String r8 = "mRoomManagerCb"
            r7 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r7
        Lb:
            boolean r0 = r0.isChecked()
            r2 = 1
            java.lang.String r6 = "mLevelTwentyCb"
            java.lang.String r5 = "mTimeTwentyCb"
            java.lang.String r4 = "mGiftTwentyCb"
            r1 = 0
            if (r0 != 0) goto Ld7
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mGiftTwentyCb
            if (r0 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r7
        L21:
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto Ld7
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mTimeTwentyCb
            if (r0 != 0) goto L2f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r7
        L2f:
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto Ld7
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mLevelTwentyCb
            if (r0 != 0) goto L3d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r7
        L3d:
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto Ld7
            r0 = 1
        L44:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            if (r0 == 0) goto L50
            java.lang.String r0 = "0"
            r3.append(r0)
        L50:
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mRoomManagerCb
            if (r0 != 0) goto L58
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r7
        L58:
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L63
            java.lang.String r0 = ",1"
            r3.append(r0)
        L63:
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mGiftTwentyCb
            if (r0 != 0) goto L6b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r7
        L6b:
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L76
            java.lang.String r0 = ",2"
            r3.append(r0)
        L76:
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mTimeTwentyCb
            if (r0 != 0) goto L7e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r7
        L7e:
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L89
            java.lang.String r0 = ",3"
            r3.append(r0)
        L89:
            androidx.appcompat.widget.AppCompatCheckBox r0 = r9.mLevelTwentyCb
            if (r0 != 0) goto Ld5
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        L90:
            boolean r0 = r7.isChecked()
            if (r0 == 0) goto L9b
            java.lang.String r0 = ",4"
            r3.append(r0)
        L9b:
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            char r1 = r3.charAt(r1)
            r0 = 44
            if (r1 != r0) goto Lb9
            int r0 = r3.length()
            java.lang.String r3 = r3.substring(r2, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        Lb9:
            X.0y6u<TTaskResult, TContinuationResult> r2 = new bolts.Continuation() { // from class: X.0y6u
                static {
                    /*
                        X.0y6u r0 = new X.0y6u
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0y6u<TTaskResult, TContinuationResult>) X.0y6u.a X.0y6u
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1849130y6u.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1849130y6u.<init>():void");
                }

                @Override // bolts.Continuation
                public final java.lang.Object then(bolts.Task r5) {
                    /*
                        r4 = this;
                        boolean r0 = r5.isCompleted()
                        r3 = 0
                        java.lang.String r2 = "LiveFansGroupOwnerInviteViewHolder"
                        if (r0 == 0) goto L3d
                        java.lang.Object r0 = r5.getResult()
                        if (r0 == 0) goto L37
                        android.util.Pair r2 = new android.util.Pair
                        java.lang.Object r0 = r5.getResult()
                        com.ss.android.ugc.aweme.im.compatible.LiveFansGroupInviteResponse r0 = (com.ss.android.ugc.aweme.im.compatible.LiveFansGroupInviteResponse) r0
                        com.ss.android.ugc.aweme.im.compatible.LiveFansGroupInviteList r0 = r0.getData()
                        if (r0 == 0) goto L35
                        java.util.ArrayList r1 = r0.getFollowedUidList()
                    L21:
                        java.lang.Object r0 = r5.getResult()
                        com.ss.android.ugc.aweme.im.compatible.LiveFansGroupInviteResponse r0 = (com.ss.android.ugc.aweme.im.compatible.LiveFansGroupInviteResponse) r0
                        com.ss.android.ugc.aweme.im.compatible.LiveFansGroupInviteList r0 = r0.getData()
                        if (r0 == 0) goto L31
                        java.util.ArrayList r3 = r0.getFollowingUidList()
                    L31:
                        r2.<init>(r1, r3)
                        return r2
                    L35:
                        r1 = r3
                        goto L21
                    L37:
                        java.lang.String r0 = "doRealInviteCoreMember, bg task result is null"
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)
                        return r3
                    L3d:
                        boolean r0 = r5.isFaulted()
                        if (r0 == 0) goto L5b
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "doRealInviteCoreMember, bg task error: "
                        r1.append(r0)
                        java.lang.Exception r0 = r5.getError()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)
                        return r3
                    L5b:
                        java.lang.String r0 = "doRealInviteCoreMember, unKnown bg task error"
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1849130y6u.then(bolts.Task):java.lang.Object");
                }
            }
            com.ss.android.ugc.aweme.im.sdk.utils.LiveApi r0 = X.C1836630xmk.LIZ
            bolts.Task r1 = r0.fetchLiveFansGroupInviteList(r3)
            com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor r0 = com.ss.android.ugc.aweme.im.thread.ImThreadManager.LIZ()
            bolts.Task r2 = r1.continueWith(r2, r0)
            Y.AContinuationS681S0100000_36 r1 = new Y.AContinuationS681S0100000_36
            r0 = 2
            r1.<init>(r9, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
            return
        Ld5:
            r7 = r0
            goto L90
        Ld7:
            r0 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livefansgroupownerinvite.LiveFansGroupOwnerInviteCellUI.doRealInviteCoreMember():void");
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        initListener();
    }

    public final List<String> getUidList(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (IMContact iMContact : list) {
                if (iMContact instanceof IMUser) {
                    String uid = ((IMUser) iMContact).getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    arrayList.add(uid);
                }
            }
            return arrayList;
        }
        return null;
    }

    public final void handleCbCheckedChangeEvent(boolean z) {
        int i;
        boolean z2 = true;
        if (z) {
            i = this.mSelectCbCount + 1;
        } else {
            i = this.mSelectCbCount - 1;
        }
        this.mSelectCbCount = i;
        DmtTextView dmtTextView = this.mInviteTxt;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView = null;
        }
        if (this.mSelectCbCount <= 0) {
            z2 = false;
        }
        dmtTextView.setEnabled(z2);
        DmtTextView dmtTextView3 = this.mInviteTxt;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView3 = null;
        }
        if (dmtTextView3.isEnabled()) {
            DmtTextView dmtTextView4 = this.mInviteTxt;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
                dmtTextView4 = null;
            }
            dmtTextView4.setBackgroundResource(R.drawable.__res_0x7f080181);
            DmtTextView dmtTextView5 = this.mInviteTxt;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            } else {
                dmtTextView2 = dmtTextView5;
            }
            C1720800ulv.LIZIZ(dmtTextView2);
            return;
        }
        DmtTextView dmtTextView6 = this.mInviteTxt;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView6 = null;
        }
        int i2 = C1720800ulv.LIZ;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView6, null);
        }
        DmtTextView dmtTextView7 = this.mInviteTxt;
        if (dmtTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
        } else {
            dmtTextView2 = dmtTextView7;
        }
        dmtTextView2.setBackgroundResource(R.drawable.im_bg_radius_2_0fffffff_ripple);
    }

    private final void initViewRefs(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hzz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mAvatarView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_f_res_0x7f0a65d1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mRoomManagerCb = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j1__res_0x7f0a443c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mGiftTwentyCb = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jx_res_0x7f0aacf5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mTimeTwentyCb = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oq6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mLevelTwentyCb = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mInviteTxt = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l65);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mCloseIv = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        AvatarImageView avatarImageView = this.mAvatarView;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            avatarImageView = null;
        }
        avatarImageView.getHierarchy().setPlaceholderImage(R.drawable.im_ic_img_avatar_default);
        View viewBindView = bindView(R.id.container);
        if (viewBindView != null) {
            viewBindView.setBackgroundResource(R.drawable.im_bg_invite_password_round_opt);
        }
    }

    public final void checkAndShowInviteDialogIfNeed(IMError iMError) throws Resources.NotFoundException {
        String checkMsg;
        String string;
        DmtTextView dmtTextView = null;
        if (iMError != null) {
            checkMsg = iMError.getCheckMsg();
        } else {
            checkMsg = null;
        }
        CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, checkMsg);
        if (checkMsgInfo != null) {
            Integer statusCode = checkMsgInfo.getStatusCode();
            if (statusCode == null || statusCode.intValue() != 0) {
                C1835800xlP.LJFF(iMError, checkMsgInfo.getStatusCode());
                List<IMUser> invalidMembers = checkMsgInfo.getInvalidMembers();
                if (invalidMembers != null) {
                    StringBuilder sb = new StringBuilder();
                    for (IMContact iMContact : invalidMembers) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(iMContact.getDisplayName());
                        sb2.append((char) 12289);
                        sb.append(StringBuilderCache.release(sb2));
                    }
                    if (sb.length() > 0) {
                        sb.setLength(sb.length() - 1);
                    }
                    if (invalidMembers.size() > 1) {
                        string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb.toString(), Integer.valueOf(invalidMembers.size()));
                    } else {
                        string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
                    }
                    Intrinsics.checkNotNull(string);
                    DmtTextView dmtTextView2 = this.mInviteTxt;
                    if (dmtTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
                    } else {
                        dmtTextView = dmtTextView2;
                    }
                    Context context = dmtTextView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    List<IMUser> invalidMembers2 = checkMsgInfo.getInvalidMembers();
                    Intrinsics.checkNotNull(invalidMembers2);
                    showInvitationDialog(context, string, invalidMembers2, "group_agree");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d192e, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LiveFansGroupOwnerInviteState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LiveFansGroupOwnerInviteState state, int i, List<? extends Object> payloads) {
        String conversationId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        LiveFansGroupOwnerInviteContent liveFansGroupOwnerInviteContent = this.content;
        String str = "";
        if (liveFansGroupOwnerInviteContent == null || (conversationId = liveFansGroupOwnerInviteContent.getConversationId()) == null) {
            conversationId = "";
        }
        this.mConversationId = conversationId;
        this.mMessage = getCurrentMessage();
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String str2 = this.mConversationId;
        DmtTextView dmtTextView = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            str2 = null;
        }
        String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(c20433414qfLIZ.LJII(str2));
        AvatarImageView avatarImageView = this.mAvatarView;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            avatarImageView = null;
        }
        C1749930vWu.LIZ(avatarImageView, true);
        AvatarImageView avatarImageView2 = this.mAvatarView;
        if (avatarImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            avatarImageView2 = null;
        }
        if (strLJJIIJ != null) {
            str = strLJJIIJ;
        }
        ImFrescoHelper.LIZIZ(avatarImageView2, str, "LiveFansGroupOwnerInviteViewHolder");
        DmtTextView dmtTextView2 = this.mInviteTxt;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
        } else {
            dmtTextView = dmtTextView2;
        }
        dmtTextView.setEnabled(false);
    }

    private final void showInvitationDialog(Context context, String str, List<? extends IMContact> list, String str2) {
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setMessage(str);
        builder.setThemeRes(R.style.Theme_AppCompat_Light_Dialog_Alert);
        builder.setPositiveButton(R.string.__res_0x7f11433b, new ACListenerS23S1300000_8(this, list, context, str2, 0));
        builder.setNegativeButton(R.string.__res_0x7f113bee, new ACListenerS58S1200000_8(str2, list, this, 0));
        builder.create().showDefaultDialog();
    }
}
