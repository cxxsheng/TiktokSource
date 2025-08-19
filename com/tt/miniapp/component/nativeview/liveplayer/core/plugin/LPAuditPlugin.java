package com.tt.miniapp.component.nativeview.liveplayer.core.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LPAuditPlugin extends BaseLivePlayerPlugin {
    public TextView mTvAuditText;

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public int getPluginType() {
        return 19;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPAuditPlugin(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public View inflatePluginRootView(VideoGestureSupportViewGroup videoGestureSupportViewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24cb, videoGestureSupportViewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context)\n          …, pluginContainer, false)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public void initPluginView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getPluginRootView(), R.id.n_q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "getPluginRootView().find…yId(R.id.layer_mask_text)");
        this.mTvAuditText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public boolean handleLivePlayerEvent(ILivePlayerPluginEvent iLivePlayerPluginEvent) {
        String string;
        if (iLivePlayerPluginEvent == null) {
            return false;
        }
        int action = iLivePlayerPluginEvent.getAction();
        TextView textView = null;
        if (action != 201) {
            if (action != 202) {
                if (action == 702) {
                    Bundle args = iLivePlayerPluginEvent.getArgs();
                    if (args != null && (string = args.getString("AUDIT_TEXT")) != null && string.length() != 0) {
                        TextView textView2 = this.mTvAuditText;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mTvAuditText");
                        } else {
                            textView = textView2;
                        }
                        textView.setText(string);
                    }
                    notifyPluginVisibilityChanged(true);
                }
                return false;
            }
            TextView textView3 = this.mTvAuditText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvAuditText");
            } else {
                textView = textView3;
            }
            textView.setTextSize(20.0f);
            return false;
        }
        TextView textView4 = this.mTvAuditText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvAuditText");
        } else {
            textView = textView4;
        }
        textView.setTextSize(16.0f);
        return false;
    }
}
