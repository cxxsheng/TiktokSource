package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplaylet;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1HGM;
import X.C555440Ljf;
import X.C568800MCl;
import X.C571460MMr;
import X.C571480MMt;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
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
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePlayletCellUI extends AbsCellUI<SharePlayletState> {
    public static final C571460MMr Companion = new Object() { // from class: X.0MMr
    };
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public SharePlayletContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C571480MMt itemData;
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
            return cellInteractLIZ.LJJJJIZL(SharePlayletCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 44);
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dd A[PHI: r3 r4
      0x00dd: PHI (r3v1 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v5 java.lang.Integer) binds: [B:57:0x00d9, B:17:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r4v3 com.ss.ugc.aweme.SeriesStructV2) = (r4v2 com.ss.ugc.aweme.SeriesStructV2), (r4v7 com.ss.ugc.aweme.SeriesStructV2) binds: [B:57:0x00d9, B:17:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void tryUpdateMixInfo(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent r10) {
        /*
            r9 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting.LIZ()
            if (r0 != 0) goto L7
            return
        L7:
            if (r10 != 0) goto La
            return
        La:
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent
            r2 = 0
            if (r0 == 0) goto Le3
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil.LIZ
            r0 = r10
            com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent) r0
            java.lang.String r0 = r0.getSeriesId()
            java.lang.Object r4 = com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil.LIZIZ(r0)
            boolean r0 = r4 instanceof com.ss.ugc.aweme.SeriesStructV2
            if (r0 == 0) goto Ld7
            com.ss.ugc.aweme.SeriesStructV2 r4 = (com.ss.ugc.aweme.SeriesStructV2) r4
            if (r4 == 0) goto Ld8
            com.ss.ugc.aweme.SeriesStatusStruct r0 = r4.status
            if (r0 == 0) goto Ld8
            int r0 = r0.status
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L2e:
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.author
            if (r0 == 0) goto Ldd
            java.lang.String r1 = r0.getUid()
        L36:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.coverUrl
        L38:
            r9.canShowAwemeCoverAndTryHide(r3, r1, r0)
            kotlin.Pair r3 = new kotlin.Pair
            if (r4 == 0) goto Ld1
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r4.stats
            if (r0 == 0) goto Ld1
            long r0 = r0.playVv
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L49:
            java.lang.String r0 = r4.seriesName
        L4b:
            r3.<init>(r1, r0)
            java.lang.Long r1 = r10.getViewCount()
            java.lang.Object r0 = r3.getFirst()
            r7 = 0
            if (r0 != 0) goto L5e
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
        L5e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 1
            r6 = 0
            if (r0 != 0) goto La0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r5 = r9.descView
            if (r5 != 0) goto L70
            java.lang.String r0 = "descView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r2
        L70:
            android.view.View r0 = r9.getItemView()
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r4 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Object r0 = r3.getFirst()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 != 0) goto L8c
            java.lang.Long r0 = r10.getViewCount()
            if (r0 == 0) goto L90
        L8c:
            long r7 = r0.longValue()
        L90:
            java.lang.String r0 = X.C1HGM.LIZ(r7)
            r1[r6] = r0
            r0 = 2131828126(0x7f111d9e, float:1.9289184E38)
            java.lang.String r0 = r4.getString(r0, r1)
            r5.setText(r0)
        La0:
            java.lang.String r1 = r10.getTitle()
            java.lang.Object r0 = r3.getSecond()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lce
            java.lang.Object r0 = r3.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lce
            int r0 = r0.length()
            if (r0 == 0) goto Lce
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r9.titleView
            if (r0 != 0) goto Lcf
            java.lang.String r0 = "titleView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        Lc5:
            java.lang.Object r0 = r3.getSecond()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r2.setText(r0)
        Lce:
            return
        Lcf:
            r2 = r0
            goto Lc5
        Ld1:
            r1 = r2
            if (r4 != 0) goto L49
            r0 = r2
            goto L4b
        Ld7:
            r4 = r2
        Ld8:
            r3 = r2
            if (r4 == 0) goto Ldd
            goto L2e
        Ldd:
            r1 = r2
            if (r4 != 0) goto L36
            r0 = r2
            goto L38
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplaylet.SharePlayletCellUI.tryUpdateMixInfo(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19c9, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SharePlayletState) c05i4, i, (List<? extends Object>) list);
    }

    public final boolean canShowAwemeCoverAndTryHide(Integer num, String str, UrlModel urlModel) {
        boolean z = true;
        if (num != null) {
            num.intValue();
            if (!C568800MCl.LJII(str) ? num.intValue() != 2 : num.intValue() == 4) {
                z = false;
            }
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
                c555440Ljf.LIZ("cause_SharePlayletViewHolder2");
                Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_playlet_icon_optimize);
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LJJIIZ = drawable;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            } else {
                RemoteImageView remoteImageView3 = this.iconView;
                if (remoteImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iconView");
                } else {
                    remoteImageView = remoteImageView3;
                }
                C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                c555440Ljf2.LIZ.LJ = R.drawable.im_ic_playlet_icon_optimize;
                c555440Ljf2.LIZ("cause_SharePlayletViewHolder3");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                return z;
            }
        }
        return z;
    }

    public void onBindState(SharePlayletState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C571480MMt c571480MMt;
        long jLongValue;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        UrlModel cover = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C571480MMt) {
            c571480MMt = (C571480MMt) c0mxr;
        } else {
            c571480MMt = null;
        }
        this.itemData = c571480MMt;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        SharePlayletContent sharePlayletContent = this.content;
        if (sharePlayletContent != null) {
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView = null;
            }
            dmtTextView.setText(sharePlayletContent.getTitle());
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView2 = null;
            }
            Resources resources = getItemView().getContext().getResources();
            Object[] objArr = new Object[1];
            Long viewCount = sharePlayletContent.getViewCount();
            if (viewCount != null) {
                jLongValue = viewCount.longValue();
            } else {
                jLongValue = 0;
            }
            objArr[0] = C1HGM.LIZ(jLongValue);
            dmtTextView2.setText(resources.getString(R.string.__res_0x7f111d9e, objArr));
            DmtTextView dmtTextView3 = this.descView;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView3 = null;
            }
            dmtTextView3.setVisibility(0);
            RemoteImageView remoteImageView = this.iconView;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                remoteImageView = null;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            SharePlayletContent sharePlayletContent2 = this.content;
            if (sharePlayletContent2 != null) {
                cover = sharePlayletContent2.getCover();
            }
            c555440Ljf.LIZ.setUrlModel(cover);
            c555440Ljf.LIZ("cause_SharePlayletViewHolder");
            Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_playlet_icon_optimize);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
        tryUpdateMixInfo(this.content);
    }
}
