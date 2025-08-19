package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplayletsimple;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1HGM;
import X.C555440Ljf;
import X.C571420MMn;
import X.C571470MMs;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePlayletSimpleCellUI extends AbsCellUI<SharePlayletSimpleState> {
    public static final C571420MMn Companion = new Object() { // from class: X.0MMn
    };
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public SharePlayletContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C571470MMs itemData;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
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

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(SharePlayletSimpleCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 45);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void initViewRefs(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.iconView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.titleView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.descView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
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
        setOnClickListener();
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        if (c0mysLIZ != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.titleView;
            DmtTextView dmtTextView2 = null;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView = null;
            }
            DmtTextView dmtTextView3 = this.titleView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView3 = null;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
            DmtTextView dmtTextView4 = this.descView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView4 = null;
            }
            DmtTextView dmtTextView5 = this.descView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
            } else {
                dmtTextView2 = dmtTextView5;
            }
            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[PHI: r2
      0x002e: PHI (r2v4 java.lang.Long) = (r2v0 java.lang.Long), (r2v5 java.lang.Long) binds: [B:56:0x00dc, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7 A[PHI: r1 r2
      0x00d7: PHI (r1v0 java.lang.String) = (r1v6 java.lang.String), (r1v7 java.lang.String) binds: [B:18:0x0030, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r2v1 java.lang.Long) = (r2v4 java.lang.Long), (r2v5 java.lang.Long) binds: [B:18:0x0030, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean tryUpdateMixInfo(com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent r12) {
        /*
            r11 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting.LIZ()
            r9 = 1
            if (r0 != 0) goto L8
            return r9
        L8:
            if (r12 != 0) goto Lb
            return r9
        Lb:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil.LIZ
            java.lang.String r0 = r12.getSeriesId()
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil.LIZIZ(r0)
            boolean r0 = r5 instanceof com.ss.ugc.aweme.SeriesStructV2
            r3 = 0
            if (r0 == 0) goto Le0
            com.ss.ugc.aweme.SeriesStructV2 r5 = (com.ss.ugc.aweme.SeriesStructV2) r5
        L1c:
            kotlin.Triple r4 = new kotlin.Triple
            if (r5 == 0) goto Ldb
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r5.stats
            if (r0 == 0) goto Ldb
            long r0 = r0.playVv
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L2a:
            java.lang.String r1 = r5.seriesName
            if (r1 != 0) goto Ld7
        L2e:
            java.lang.String r1 = ""
            if (r5 != 0) goto Ld7
            r0 = r3
        L33:
            r4.<init>(r2, r1, r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r12.getCover()
            r10 = 0
            if (r0 == 0) goto Ld5
            java.lang.String r1 = r0.getUri()
            if (r1 == 0) goto Ld5
            java.lang.Object r0 = r4.getThird()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = (com.ss.android.ugc.aweme.base.model.UrlModel) r0
            if (r0 == 0) goto Ld2
            java.lang.String r0 = r0.getUri()
        L4f:
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Ld5
            java.lang.Object r0 = r4.getThird()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = (com.ss.android.ugc.aweme.base.model.UrlModel) r0
            r11.updateCardUI(r12, r0)
            r8 = 0
        L5f:
            java.lang.Long r1 = r12.getViewCount()
            java.lang.Object r0 = r4.getFirst()
            r6 = 0
            if (r0 != 0) goto L6f
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
        L6f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Laf
            com.bytedance.ies.dmt.ui.widget.DmtTextView r5 = r11.descView
            if (r5 != 0) goto L7f
            java.lang.String r0 = "descView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r3
        L7f:
            android.view.View r0 = r11.getItemView()
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r9]
            java.lang.Object r0 = r4.getFirst()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 != 0) goto L9b
            java.lang.Long r0 = r12.getViewCount()
            if (r0 == 0) goto L9f
        L9b:
            long r6 = r0.longValue()
        L9f:
            java.lang.String r0 = X.C1HGM.LIZ(r6)
            r1[r10] = r0
            r0 = 2131828126(0x7f111d9e, float:1.9289184E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r5.setText(r0)
        Laf:
            java.lang.String r1 = r12.getTitle()
            java.lang.Object r0 = r4.getSecond()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lcf
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r11.titleView
            if (r0 != 0) goto Ld0
            java.lang.String r0 = "titleView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        Lc6:
            java.lang.Object r0 = r4.getSecond()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r3.setText(r0)
        Lcf:
            return r8
        Ld0:
            r3 = r0
            goto Lc6
        Ld2:
            r0 = r3
            goto L4f
        Ld5:
            r8 = 1
            goto L5f
        Ld7:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.coverUrl
            goto L33
        Ldb:
            r2 = r3
            if (r5 == 0) goto L2e
            goto L2a
        Le0:
            r5 = r3
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplayletsimple.SharePlayletSimpleCellUI.tryUpdateMixInfo(com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19c9, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void updateCardUI(SharePlayletContent sharePlayletContent, UrlModel urlModel) {
        RemoteImageView remoteImageView = null;
        if (urlModel != null) {
            RemoteImageView remoteImageView2 = this.iconView;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
            } else {
                remoteImageView = remoteImageView2;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setUrlModel(urlModel);
            c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_playlet_icon_optimize);
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_playlet_icon_optimize);
            c555440Ljf.LIZ("cause_SharePlayletSimpleViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        RemoteImageView remoteImageView3 = this.iconView;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
        } else {
            remoteImageView = remoteImageView3;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
        c555440Ljf2.LIZ.LJ = R.drawable.im_ic_playlet_icon_optimize;
        c555440Ljf2.LIZ("cause_SharePlayletSimpleViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SharePlayletSimpleState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SharePlayletSimpleState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C571470MMs c571470MMs;
        SharePlayletContent sharePlayletContent;
        String title;
        long jLongValue;
        Long viewCount;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        UrlModel cover = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C571470MMs) {
            c571470MMs = (C571470MMs) c0mxr;
        } else {
            c571470MMs = null;
        }
        this.itemData = c571470MMs;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        if (this.content != null) {
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView = null;
            }
            SharePlayletContent sharePlayletContent2 = this.content;
            if (sharePlayletContent2 != null) {
                title = sharePlayletContent2.getTitle();
            } else {
                title = null;
            }
            dmtTextView.setText(title);
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView2 = null;
            }
            dmtTextView2.setVisibility(0);
            DmtTextView dmtTextView3 = this.descView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView3 = null;
            }
            Resources resources = getItemView().getContext().getResources();
            Object[] objArr = new Object[1];
            SharePlayletContent sharePlayletContent3 = this.content;
            if (sharePlayletContent3 != null && (viewCount = sharePlayletContent3.getViewCount()) != null) {
                jLongValue = viewCount.longValue();
            } else {
                jLongValue = 0;
            }
            objArr[0] = C1HGM.LIZ(jLongValue);
            dmtTextView3.setText(resources.getString(R.string.__res_0x7f111d9e, objArr));
        }
        SharePlayletContent sharePlayletContent4 = this.content;
        if (!(sharePlayletContent4 instanceof SharePlayletContent)) {
            sharePlayletContent4 = null;
        }
        if (tryUpdateMixInfo(sharePlayletContent4)) {
            SharePlayletContent sharePlayletContent5 = this.content;
            if (sharePlayletContent5 instanceof SharePlayletContent) {
                sharePlayletContent = sharePlayletContent5;
            } else {
                sharePlayletContent = null;
            }
            if (sharePlayletContent5 != null) {
                cover = sharePlayletContent5.getCover();
            }
            updateCardUI(sharePlayletContent, cover);
        }
    }
}
