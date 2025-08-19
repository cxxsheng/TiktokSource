package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.poirank;

import X.C05I4;
import X.C0MFH;
import X.C2234501CQz;
import X.C555440Ljf;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiRankContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiRankCellUI extends ShareBaseCellUI<PoiRankState> {
    public SharePoiRankContent currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MUx
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                try {
                    SharePoiRankContent sharePoiRankContent = this.a.currentContent;
                    if (sharePoiRankContent != null) {
                        String rankCode = sharePoiRankContent.getRankCode();
                        String cityCode = sharePoiRankContent.getCityCode();
                        String strValueOf = String.valueOf(sharePoiRankContent.getCanSwitch());
                        C15ZV c15zv = new C15ZV();
                        c15zv.LIZIZ = "poi/city/new/rank";
                        if (rankCode == null) {
                            rankCode = "";
                        }
                        c15zv.LIZ("rank_code", rankCode);
                        if (cityCode == null) {
                            cityCode = "";
                        }
                        c15zv.LIZ("city_code", cityCode);
                        c15zv.LIZ("can_switch", strValueOf);
                        c15zv.LIZ("enter_from", "chat");
                        c15zv.LIZ("previous_page", "chat");
                        c15zv.LIZ("enter_method", "click_poi_rank");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(c15zv.LIZIZ())));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharebase.poirank.PoiRankCellUI$onViewCreated$1", "onContentViewClick", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c4, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((PoiRankState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((PoiRankState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(PoiRankState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((PoiRankCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        SharePoiRankContent content = state.getContent();
        this.currentContent = content;
        if (content != null) {
            DmtTextView titleView = getTitleView();
            if (titleView != null) {
                titleView.setText(content.getTitle());
            }
            DmtTextView descView = getDescView();
            if (descView != null) {
                descView.setVisibility(0);
            }
            DmtTextView descView2 = getDescView();
            if (descView2 != null) {
                descView2.setText(content.getUpdateTime());
            }
            DmtTextView tagView = getTagView();
            if (tagView != null) {
                tagView.setText(R.string.__res_0x7f11465a);
            }
            if (content.getCover() == null) {
                C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
                c555440Ljf.LIZ.LJ = R.color.__res_0x7f060040;
                c555440Ljf.LIZ("cause_PoiRankCellHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                return;
            }
            C555440Ljf c555440Ljf2 = new C555440Ljf(getIconView());
            c555440Ljf2.LIZ.setUrlModel(content.getCover());
            c555440Ljf2.LIZ("cause_PoiRankCellHolder2");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        }
    }
}
