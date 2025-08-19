package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C1733070v5i;
import X.InterfaceC1732500v4n;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LongVideoInfoCellUI extends StubCellUI<LongVideoInfoState> implements InterfaceC1732500v4n {
    public DuxTextView mEpisodeTv;
    public C1733070v5i mLongVideoInfoContainer;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.p4_;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d16c6;
    }

    @Override // X.InterfaceC1732500v4n
    public View getValidContent() {
        return getMMyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Function0<Unit> attachCallback;
        super.onAttachedToWindow();
        LongVideoInfoState longVideoInfoState = (LongVideoInfoState) getMState();
        if (longVideoInfoState != null && (attachCallback = longVideoInfoState.getAttachCallback()) != null) {
            attachCallback.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.mEpisodeTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._19s_res_0x7f0ab75f);
        this.mLongVideoInfoContainer = new C1733070v5i((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.lcj));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LongVideoInfoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LongVideoInfoState state, int i, List<? extends Object> payloads) {
        ShareAwemeContent.LongVideoInfo info;
        String strCellName;
        AbsCellLogic absCellLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getInfo() != null) {
            inflate();
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(LongVideoInfoCellLogic.class)) != null) {
                strCellName = absCellLogic.cellName();
            } else {
                strCellName = null;
            }
            C1733070v5i c1733070v5i = this.mLongVideoInfoContainer;
            if (c1733070v5i != null) {
                c1733070v5i.setVisibility(0);
            }
            C1733070v5i c1733070v5i2 = this.mLongVideoInfoContainer;
            if (c1733070v5i2 != null) {
                state.getMsg();
                ShareAwemeContent.LongVideoInfo info2 = state.getInfo();
                CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
                if (cellInteractLIZ2 != null) {
                    cellInteractLIZ2.LJ(strCellName);
                }
                c1733070v5i2.LIZJ(info2);
            }
        } else {
            C1733070v5i c1733070v5i3 = this.mLongVideoInfoContainer;
            if (c1733070v5i3 != null) {
                c1733070v5i3.setVisibility(8);
            }
        }
        if (IMExtensionsKt.isNonNullOrEmpty(state.getText())) {
            DuxTextView duxTextView = this.mEpisodeTv;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.mEpisodeTv;
            if (duxTextView2 != null) {
                duxTextView2.setText(state.getText());
            }
            ShareAwemeContent.LongVideoInfo info3 = state.getInfo();
            if ((info3 != null && info3.label == 2) || ((info = state.getInfo()) != null && info.label == 3)) {
                DuxTextView duxTextView3 = this.mEpisodeTv;
                if (duxTextView3 != null) {
                    duxTextView3.setBackgroundResource(R.drawable.im_bg_share_long_video_label_pay);
                }
                DuxTextView duxTextView4 = this.mEpisodeTv;
                if (duxTextView4 != null) {
                    duxTextView4.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f0610de));
                    return;
                }
                return;
            }
            ShareAwemeContent.LongVideoInfo info4 = state.getInfo();
            if (info4 != null && info4.label == 7) {
                DuxTextView duxTextView5 = this.mEpisodeTv;
                if (duxTextView5 != null) {
                    duxTextView5.setBackgroundResource(R.drawable.im_bg_share_long_video_vip_tag);
                }
                DuxTextView duxTextView6 = this.mEpisodeTv;
                if (duxTextView6 == null) {
                    return;
                }
                duxTextView6.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f0610df));
                return;
            }
            DuxTextView duxTextView7 = this.mEpisodeTv;
            if (duxTextView7 != null) {
                duxTextView7.setBackgroundResource(R.drawable.im_bg_badge_radius_2);
            }
            DuxTextView duxTextView8 = this.mEpisodeTv;
            if (duxTextView8 == null) {
                return;
            }
            duxTextView8.setTextColor(ImResUtilKt.getColor(R.color.ConstTextInverse));
            return;
        }
        DuxTextView duxTextView9 = this.mEpisodeTv;
        if (duxTextView9 == null) {
            return;
        }
        duxTextView9.setVisibility(8);
    }
}
