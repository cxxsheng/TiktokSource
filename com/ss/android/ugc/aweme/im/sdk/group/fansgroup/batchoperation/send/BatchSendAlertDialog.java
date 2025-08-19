package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send;

import X.C853520XTn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BatchSendAlertDialog extends BottomSheetDialog {
    public final String firstAvatarUrl;
    public final int groupCount;
    public Function0<Unit> onSendClickListener;

    public final Function0<Unit> getOnSendClickListener() {
        return this.onSendClickListener;
    }

    public final void setOnSendClickListener(Function0<Unit> function0) {
        this.onSendClickListener = function0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ImageView imageView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
        }
        setContentView(R.layout.__res_0x7f0d1774);
        View viewFindViewById = getDelegate().findViewById(R.id.ehu);
        if (!(viewFindViewById instanceof FrameLayout)) {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setState(3);
            }
            viewFindViewById.setBackgroundColor(0);
        }
        if (this.groupCount == 1) {
            ((ImageView) findViewById(R.id.iq7)).setVisibility(8);
            ((ImageView) findViewById(R.id.ri_)).setVisibility(8);
            findViewById(R.id.ri__res_0x7f0a740e).setVisibility(8);
            ((ImageView) findViewById(R.id.ydc)).setVisibility(0);
            imageView = (ImageView) findViewById(R.id.ydc);
        } else {
            ((ImageView) findViewById(R.id.iq7)).setVisibility(0);
            ((ImageView) findViewById(R.id.ri_)).setVisibility(0);
            findViewById(R.id.ri__res_0x7f0a740e).setVisibility(0);
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams((ImageView) findViewById(R.id.ri_));
            frescoLoadParams.setCallerId("cause_BatchSendAlertDialog1");
            frescoLoadParams.LJ = R.drawable.__res_0x7f082807;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            ((ImageView) findViewById(R.id.ydc)).setVisibility(8);
            imageView = (ImageView) findViewById(R.id.iq7);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.kyt), new ACListenerS40S0100000_2(this, 2746));
        FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(imageView);
        frescoLoadParams2.setCallerId("cause_BatchSendAlertDialog2");
        frescoLoadParams2.LIZLLL = this.firstAvatarUrl;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
        TextView textView = (TextView) findViewById(R.id._0mf_res_0x7f0aad5b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("群发消息给 ");
        sb.append(this.groupCount);
        sb.append(" 个公开群");
        textView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cdv), new ACListenerS40S0100000_2(this, 2747));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b96), new ACListenerS40S0100000_2(this, 2748));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchSendAlertDialog(Context context, int i, String firstAvatarUrl) {
        super(context, R.style.__res_0x7f120718);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(firstAvatarUrl, "firstAvatarUrl");
        this.groupCount = i;
        this.firstAvatarUrl = firstAvatarUrl;
    }
}
