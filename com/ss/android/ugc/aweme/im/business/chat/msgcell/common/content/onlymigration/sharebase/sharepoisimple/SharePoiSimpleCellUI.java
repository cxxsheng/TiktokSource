package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharepoisimple;

import X.C05I4;
import X.C0MFH;
import X.C1705400uN5;
import X.C1705410uN6;
import X.C1HGM;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C570450MIu;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharepoisimple.SharePoiSimpleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePoiSimpleCellUI extends ShareBaseCellUI<SharePoiSimpleState> {
    public final C570450MIu contentClickListener = new C0MFH() { // from class: X.0MIu
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            String string;
            String str;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            SharePoiSimpleCellUI sharePoiSimpleCellUI = this.a;
            SharePoiContent sharePoiContent = sharePoiSimpleCellUI.currentContent;
            if (sharePoiContent != null) {
                String poiId = sharePoiContent.getPoiId();
                if (poiId == null) {
                    poiId = "";
                }
                Message currentMessage = sharePoiSimpleCellUI.getCurrentMessage();
                if (currentMessage == null || (string = Long.valueOf(currentMessage.getSender()).toString()) == null) {
                    string = "";
                }
                SharePoiContent.PoiTrackParams poiTrackParams = sharePoiContent.getPoiTrackParams();
                if (poiTrackParams != null) {
                    str = poiTrackParams.lifeShareExt;
                } else {
                    str = null;
                }
                C1865790yXm.LJIILLIIL(new AnonymousClass1677(poiId, null, null, null, null, "chat", string, str, 30), sessionInfo);
            }
        }
    };
    public SharePoiContent currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    public final void setOnClickListener() {
        getMHolderContext().LIZLLL(this.contentClickListener);
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
    }

    private final void bindIconIv(int i) {
        C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
        c555440Ljf.LIZ.LJ = i;
        c555440Ljf.LIZ("cause_SharePoiSimpleViewHolder");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(i);
        frescoLoadParams.LJJIIZ = ResUtilKt.getDrawable(i);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c7, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((SharePoiSimpleState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) throws Resources.NotFoundException {
        onBindState((SharePoiSimpleState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    public void onBindState(SharePoiSimpleState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        String subtitle;
        long userCount;
        String title;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((SharePoiSimpleCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        this.currentContent = state.getContent();
        DmtTextView titleView = getTitleView();
        String subtitle2 = null;
        if (titleView != null) {
            SharePoiContent sharePoiContent = this.currentContent;
            if (sharePoiContent != null) {
                title = sharePoiContent.getTitle();
            } else {
                title = null;
            }
            titleView.setText(title);
        }
        DmtTextView descView = getDescView();
        if (descView != null) {
            descView.setVisibility(0);
        }
        SharePoiContent sharePoiContent2 = this.currentContent;
        if (sharePoiContent2 != null) {
            subtitle = sharePoiContent2.getSubtitle();
        } else {
            subtitle = null;
        }
        if (TextUtils.isEmpty(subtitle)) {
            DmtTextView descView2 = getDescView();
            if (descView2 != null) {
                String string = getItemView().getContext().getResources().getString(R.string.__res_0x7f11465d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[1];
                SharePoiContent sharePoiContent3 = this.currentContent;
                if (sharePoiContent3 != null) {
                    userCount = sharePoiContent3.getUserCount();
                } else {
                    userCount = 0;
                }
                objArr[0] = C1HGM.LIZ(userCount);
                String str = String.format(string, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                descView2.setText(str);
            }
        } else {
            DmtTextView descView3 = getDescView();
            if (descView3 != null) {
                SharePoiContent sharePoiContent4 = this.currentContent;
                if (sharePoiContent4 != null) {
                    subtitle2 = sharePoiContent4.getSubtitle();
                }
                descView3.setText(subtitle2);
            }
        }
        DmtTextView tagView = getTagView();
        if (tagView != null) {
            tagView.setText(R.string.__res_0x7f114659);
        }
        bindIconIv(R.drawable.im_icon_poi_message_icon);
        setOnClickListener();
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            C1705410uN6.LIZ(new C1705400uN5(3, currentMessage, this.currentContent, state.getSessionInfo()));
        }
    }
}
