package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C05I4;
import X.C1435805cv;
import X.C1740710vI2;
import X.C1865690yXc;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioPlayAccessibilityFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VoiceUnreadCellUI extends AbsCellUI<VoiceUnreadCellState> {
    public View unreadView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._40w_res_0x7f0ac8e3;
    }

    public final void updateAccessibility(VoiceUnreadCellState state) {
        long j;
        Intrinsics.checkNotNullParameter(state, "state");
        AudioContent content = state.getContent();
        if (content != null) {
            j = content.duration;
        } else {
            j = 0;
        }
        int i = (int) (j / 1000);
        if (state.getShow()) {
            View contentView = getMHolderContext().getContentView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("未播放过,");
            sb.append(i);
            sb.append(" 秒的语音消息,");
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(contentView, StringBuilderCache.release(sb));
            return;
        }
        View contentView2 = getMHolderContext().getContentView();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append(" 秒的语音消息,");
        sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(contentView2, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1cfa, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        this.unreadView = viewLIZIZ;
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((VoiceUnreadCellState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(VoiceUnreadCellState state, int i, List<? extends Object> payloads) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        View view = null;
        if (state.getShow()) {
            View view2 = this.unreadView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unreadView");
                view2 = null;
            }
            ViewExtensionKt.LJI(view2);
            if (ABIMAudioPlayAccessibilityFixSetting.LIZ()) {
                updateAccessibility(state);
            }
            if (ABIMExperienceOptPart1.LJFF()) {
                View view3 = this.unreadView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unreadView");
                    view3 = null;
                }
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    AhaUtil.Companion.getClass();
                    marginLayoutParams.setMargins(C1865690yXc.LIZ(2.0f), 0, 0, 0);
                    View view4 = this.unreadView;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("unreadView");
                    } else {
                        view = view4;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    return;
                }
                return;
            }
            return;
        }
        View view5 = this.unreadView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unreadView");
        } else {
            view = view5;
        }
        ViewExtensionKt.LJFF(view);
        if (!ABIMAudioPlayAccessibilityFixSetting.LIZ()) {
            return;
        }
        updateAccessibility(state);
    }
}
