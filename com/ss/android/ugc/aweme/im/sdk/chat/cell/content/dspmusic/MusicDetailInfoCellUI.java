package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import X.C0MFH;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicDetailInfoCellUI extends AbsCellUI<MusicDetailInfoCellState> {
    public LinearLayout detainInfoContainer;
    public DuxTextView musicDescTv;
    public DuxTextView musicNameTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.rr4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Function0<Unit> reportAttachCallback;
        super.onAttachedToWindow();
        MusicDetailInfoCellState mState = getMState();
        if (mState != null && (reportAttachCallback = mState.getReportAttachCallback()) != null) {
            reportAttachCallback.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rth);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.musicNameTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rq6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.musicDescTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d171c, itemView, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewLIZIZ;
        this.detainInfoContainer = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detainInfoContainer");
            return null;
        }
        return linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MusicDetailInfoCellState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.widget.LinearLayout] */
    public void onBindState(MusicDetailInfoCellState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DuxTextView duxTextView = null;
        if (state.getShow()) {
            LinearLayout linearLayout = this.detainInfoContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detainInfoContainer");
                linearLayout = null;
            }
            ViewExtensionKt.LJI(linearLayout);
            String musicName = state.getMusicName();
            if (musicName != null) {
                DuxTextView duxTextView2 = this.musicNameTv;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicNameTv");
                    duxTextView2 = null;
                }
                duxTextView2.setText(musicName);
            }
            String musicDesc = state.getMusicDesc();
            if (musicDesc != null) {
                DuxTextView duxTextView3 = this.musicDescTv;
                if (duxTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicDescTv");
                } else {
                    duxTextView = duxTextView3;
                }
                duxTextView.setText(musicDesc);
            }
        } else {
            ?? r0 = this.detainInfoContainer;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("detainInfoContainer");
            } else {
                duxTextView = r0;
            }
            ViewExtensionKt.LJFF(duxTextView);
        }
        C0MFH contentClickListener = state.getContentClickListener();
        if (contentClickListener != null) {
            getMHolderContext().LIZLLL(contentClickListener);
        }
    }
}
