package com.ss.android.ugc.aweme.feed.ui;

import X.C08VJ;
import X.C1273204rn;
import X.C1D8O;
import X.C2256591DDy;
import X.C540060Kzx;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedActionSheet extends BaseBottomShareDialog implements C1D8O {
    public final C540060Kzx builder;

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1052;
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C540060Kzx getBuilder() {
        return this.builder;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        findViewById(R.id.c2a).setVisibility(8);
        findViewById(R.id.b5b).setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog
    public void initView() throws Throwable {
        TextView textView;
        if (!TextUtils.isEmpty(this.builder.LIZJ)) {
            ((TextView) findViewById(R.id.title)).setText(this.builder.LIZJ);
        } else {
            findViewById(R.id.title).setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.builder.LIZLLL)) {
            ((TextView) findViewById(R.id.b5b)).setText(this.builder.LIZLLL);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS42S0100000_4(this, 287));
        for (C08VJ c08vj : this.builder.LJI) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getMContext()), R.layout.__res_0x7f0d1053, null, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iko)) != null) {
                textView.setText(c08vj.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS18S0200000_4(this, c08vj, 165));
            }
            ((ViewGroup) findViewById(R.id.mf__res_0x7f0a5427)).addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.08VI
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Function0<Unit> function0 = this.a.getBuilder().LJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedActionSheet(C540060Kzx builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Context context = builder.LIZ;
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        int i = builder.LIZIZ;
        super(context, iPadCustomViewServiceLIZIZ.LJIIIIZZ(i <= 0 ? R.style.__res_0x7f120777 : i, true));
        this.builder = builder;
    }
}
