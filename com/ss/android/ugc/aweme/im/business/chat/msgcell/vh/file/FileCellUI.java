package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file;

import X.C05I4;
import X.C0L1D;
import X.C0MFH;
import X.C0MZ8;
import X.C2234501CQz;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file.FileCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.file.service.DefaultFileStrategyService;
import com.ss.android.ugc.aweme.im.sdk.chat.file.service.IFileStrategyService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.exview.ImImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FileCellUI extends AbsCellUI<FileState> implements InterfaceC1702450uIK {
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ImImageView fileIcon;
    public DmtTextView fileName;
    public DmtTextView fileTip;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.im2, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        GradientDrawable gradientDrawable;
        Drawable background;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.fileIcon = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.iyv);
        this.fileName = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.iyy);
        this.fileTip = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.im__res_0x7f0a3b9d);
        if (ABIMExperienceOptPart1.LJFF()) {
            ImImageView imImageView = this.fileIcon;
            Drawable drawableMutate = null;
            if (imImageView != null && (background = imImageView.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadii(new float[]{ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
                ImImageView imImageView2 = this.fileIcon;
                if (imImageView2 != null) {
                    imImageView2.setBackground(gradientDrawable);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d195a, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FileState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(final FileState state, int i, List<? extends Object> payloads) {
        long jLIZIZ;
        String name;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        FileContent content = state.getContent();
        Message message = state.getMessage();
        if (message != null) {
            jLIZIZ = C0L1D.LIZIZ(message);
        } else {
            jLIZIZ = 0;
        }
        Message message2 = state.getMessage();
        boolean z = false;
        if (message2 != null && C0L1D.LJI(message2)) {
            z = true;
        }
        ImImageView imImageView = this.fileIcon;
        if (imImageView != null) {
            imImageView.setImageResource(C0L1D.LIZJ(content));
        }
        DmtTextView dmtTextView = this.fileName;
        if (dmtTextView != null) {
            if (content == null || (name = content.getName()) == null) {
                name = "";
            }
            dmtTextView.setText(name);
        }
        DmtTextView dmtTextView2 = this.fileTip;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(C0L1D.LJ(content, jLIZIZ, z));
        }
        if (z) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setAlpha(0.6f);
            }
            getMHolderContext().LIZIZ(null);
        } else {
            View contentView2 = getMHolderContext().getContentView();
            if (contentView2 != null) {
                contentView2.setAlpha(1.0f);
            }
            getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        }
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0Lmf
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                IFileStrategyService iFileStrategyServiceLIZ;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Message message3 = state.getMessage();
                if (message3 != null) {
                    FileCellUI fileCellUI = this;
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFileStrategyService.class, false);
                    if (serviceFromMap != null) {
                        iFileStrategyServiceLIZ = (IFileStrategyService) serviceFromMap;
                    } else {
                        iFileStrategyServiceLIZ = DefaultFileStrategyService.LIZ();
                    }
                    if (iFileStrategyServiceLIZ.supportFileFuction()) {
                        Context context = fileCellUI.getItemView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C536190Kti.LIZ(null, context, message3);
                        C1724700usD.LJIIL(message3);
                        return;
                    }
                    C1745020vOz.LJII(fileCellUI.getItemView().getContext(), R.string.__res_0x7f1145f8, 0, 12);
                }
            }
        });
    }
}
