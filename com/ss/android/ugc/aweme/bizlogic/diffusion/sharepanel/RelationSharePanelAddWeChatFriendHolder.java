package com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel;

import X.C05AE;
import X.C1081040e83;
import X.C1081910e9S;
import X.C19326010cR;
import X.C20647315k4;
import X.C20647415k5;
import X.C970203k1;
import X.InterfaceC1081930e9U;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class RelationSharePanelAddWeChatFriendHolder extends RecyclerView.ViewHolder implements InterfaceC1081930e9U {
    public final C19326010cR a;

    @Override // X.InterfaceC1081930e9U
    public final void onViewAttachedToWindow() {
        RelationService.INSTANCE.sharePanelEntryService().LJ("share_token");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationSharePanelAddWeChatFriendHolder(View itemView, C19326010cR sharePanelParam) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sharePanelParam, "sharePanelParam");
        this.a = sharePanelParam;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ic_img);
        if (simpleDraweeView != null) {
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f0852a4);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.si5);
        if (textView != null) {
            textView.setText(SharePanelWeChatFriendConfigSettings.LIZ());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vo);
        if (textView2 != null) {
            String strLIZ = ((C1081040e83) SharePanelWeChatFriendConfigSettings.LIZIZ.getValue()).LIZ();
            if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                textView2.setVisibility(0);
                textView2.setText(strLIZ);
            }
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS908S0100000_24(this, 110));
        IMInternalProxy.get().getShareService().LJIIL().LIZ(0, new C1081910e9S(null, new C970203k1(itemView, CollectionsKt__CollectionsJVMKt.listOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ic_img))), null, null, 13), AFLambdaS322S0000000_24.get$arr$(515), null, null);
        C05AE.LIZ(itemView, SharePanelWeChatFriendConfigSettings.LIZ());
        if (sharePanelParam.LIZJ && C20647415k5.LIZIZ.enableElderMode()) {
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si5);
            if (textView3 != null) {
                C20647315k4.LIZJ(textView3, Float.valueOf(18.0f));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vxd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 134, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
            }
        }
    }
}
