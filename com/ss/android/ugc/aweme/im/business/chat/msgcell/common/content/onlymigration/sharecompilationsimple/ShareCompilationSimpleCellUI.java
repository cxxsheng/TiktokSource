package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilationsimple;

import X.C05I4;
import X.C0MFH;
import X.C0MN5;
import X.C0MYS;
import X.C0MZ8;
import X.C1746200vQt;
import X.C1HGM;
import X.C2234501CQz;
import X.C555440Ljf;
import android.content.Context;
import android.content.res.Resources;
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
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCompilationSimpleCellUI extends AbsCellUI<ShareCompilationSimpleState> {
    public static final C0MN5 Companion = new Object() { // from class: X.0MN5
    };
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ShareCompilationContent currentContent;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public DmtTextView tagView;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void updateContentBg() {
        Message message = this.currentMessage;
        boolean z = false;
        if (message != null && message.isSelf()) {
            z = true;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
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
            DmtTextView dmtTextView6 = this.tagView;
            if (dmtTextView6 != null) {
                dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView6.getContext(), c0mysLIZ.LJIILIIL));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.iconView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.titleView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.fw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.descView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.tagView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.vj3);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MN3
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareCompilationContent shareCompilationContent = this.a.currentContent;
                if (shareCompilationContent != null) {
                    C16ET c16etLIZ = C1726060uuP.LIZ("aweme://mix/detail", "share_compilation_simple");
                    c16etLIZ.LIZJ.putExtra("mix_id", shareCompilationContent.getCompilationId());
                    c16etLIZ.LIZJ.putExtra("event_type", "chat");
                    c16etLIZ.LIZIZ();
                    new C1854550yFe();
                    C1854550yFe.LJIIJJI(shareCompilationContent.getCompilationId(), shareCompilationContent.getAuthorId());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c9, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035 A[PHI: r6
      0x0035: PHI (r6v6 java.lang.Long) = (r6v0 java.lang.Long), (r6v7 java.lang.Long) binds: [B:60:0x00f5, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f0 A[PHI: r4 r6
      0x00f0: PHI (r4v0 java.lang.String) = (r4v5 java.lang.String), (r4v6 java.lang.String) binds: [B:19:0x0037, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r6v1 java.lang.Long) = (r6v6 java.lang.Long), (r6v7 java.lang.Long) binds: [B:19:0x0037, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean tryUpdateMixInfo(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent r18, X.C1746200vQt r19) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilationsimple.ShareCompilationSimpleCellUI.tryUpdateMixInfo(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent, X.0vQt):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareCompilationSimpleState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareCompilationSimpleState state, int i, List<? extends Object> payloads) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMessage();
        this.currentContent = state.getContent();
        updateContentBg();
        ShareCompilationContent shareCompilationContent = this.currentContent;
        UrlModel cover = null;
        if (shareCompilationContent != null) {
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView = null;
            }
            dmtTextView.setText(shareCompilationContent.getTitle());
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
            Long viewCount = shareCompilationContent.getViewCount();
            if (viewCount != null) {
                jLongValue = viewCount.longValue();
            } else {
                jLongValue = 0;
            }
            objArr[0] = C1HGM.LIZ(jLongValue);
            dmtTextView3.setText(resources.getString(R.string.__res_0x7f111d9e, objArr));
            DmtTextView dmtTextView4 = this.tagView;
            if (dmtTextView4 != null) {
                String simpleTagText = shareCompilationContent.getSimpleTagText();
                if (simpleTagText == null) {
                    simpleTagText = "";
                }
                dmtTextView4.setText(simpleTagText);
            }
        }
        if (tryUpdateMixInfo(this.currentContent, state.getPreloadPicData())) {
            RemoteImageView remoteImageView = this.iconView;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                remoteImageView = null;
            }
            ShareCompilationContent shareCompilationContent2 = this.currentContent;
            if (shareCompilationContent2 != null) {
                cover = shareCompilationContent2.getCover();
            }
            loadCover(remoteImageView, cover, R.drawable.im_share_compilation_cover_opt, R.drawable.im_share_compilation_cover_opt, true, state.getPreloadPicData());
        }
    }

    private final void loadCover(RemoteImageView remoteImageView, UrlModel urlModel, int i, int i2, boolean z, C1746200vQt c1746200vQt) {
        if (remoteImageView == null) {
            return;
        }
        if (z && c1746200vQt != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(getItemView().getContext(), i2);
            c555440Ljf.LIZ("cause_ShareCompilationSimpleCellHolder1");
            ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, c555440Ljf.LIZ, null, null, false);
            return;
        }
        if (urlModel != null) {
            C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
            c555440Ljf2.LIZ.setUrlModel(urlModel);
            c555440Ljf2.LIZ.LJJIIZ = ContextCompat.getDrawable(getItemView().getContext(), i2);
            c555440Ljf2.LIZ("cause_ShareCompilationSimpleCellHolder");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            return;
        }
        C555440Ljf c555440Ljf3 = new C555440Ljf(remoteImageView);
        c555440Ljf3.LIZ.LJ = i;
        c555440Ljf3.LIZ("cause_ShareCompilationSimpleCellHolder");
        ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
    }
}
