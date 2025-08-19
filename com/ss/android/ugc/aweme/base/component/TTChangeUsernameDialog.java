package com.ss.android.ugc.aweme.base.component;

import X.C2227308hI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.ResizableDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class TTChangeUsernameDialog extends ResizableDialog {
    public final Lazy btnUpdate$delegate;
    public final Lazy dialogDate$delegate;
    public final Lazy ivAvatar$delegate;
    public final Lazy ivCancel$delegate;
    public final Lazy tvUsername$delegate;
    public final int type;
    public final User user;

    public final int getType() {
        return this.type;
    }

    public final User getUser() {
        return this.user;
    }

    private final DmtTextView getBtnUpdate() {
        return (DmtTextView) this.btnUpdate$delegate.getValue();
    }

    private final DmtTextView getDialogDate() {
        return (DmtTextView) this.dialogDate$delegate.getValue();
    }

    private final SmartImageView getIvAvatar() {
        return (SmartImageView) this.ivAvatar$delegate.getValue();
    }

    private final ImageView getIvCancel() {
        return (ImageView) this.ivCancel$delegate.getValue();
    }

    private final DmtTextView getTvUsername() {
        return (DmtTextView) this.tvUsername$delegate.getValue();
    }

    private final void autoSizeText(final TextView textView) {
        TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.05EJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fSp2px = UIUtils.sp2px(this.a.getContext(), 12.0f);
                float fSp2px2 = UIUtils.sp2px(this.a.getContext(), 1.0f);
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
                float textSize = textView.getTextSize();
                while (fMeasureText > width && textSize > fSp2px) {
                    textView.setTextSize(0, textSize - fSp2px2);
                    textSize = textView.getTextSize();
                    fMeasureText = textView.getPaint().measureText(textView.getText().toString());
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1fa2);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        bind(this.user);
    }

    public final void bind(User user) {
        UrlModel avatarMedium;
        if (user != null) {
            avatarMedium = user.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarMedium));
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.into(getIvAvatar());
        lightenImageRequestBuilderLoad.display();
        DmtTextView tvUsername = getTvUsername();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        String uniqueId = "";
        if (user != null) {
            if (TextUtils.isEmpty(user.getUniqueId())) {
                if (user.getShortId() != null) {
                    uniqueId = user.getShortId();
                }
            } else {
                uniqueId = user.getUniqueId();
            }
        }
        sb.append(uniqueId);
        tvUsername.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getIvCancel(), new ACListenerS40S0100000_2(this, 1473));
        autoSizeText(getBtnUpdate());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBtnUpdate(), new ACListenerS40S0100000_2(this, 1474));
        if (this.type == 1) {
            getDialogDate().setText(getContext().getString(R.string.__res_0x7f111130));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTChangeUsernameDialog(Context context, User user, int i) {
        super(context, R.style.__res_0x7f120323, true, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.user = user;
        this.type = i;
        this.ivAvatar$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 185));
        this.ivCancel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 186));
        this.tvUsername$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 187));
        this.btnUpdate$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 183));
        this.dialogDate$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 184));
    }
}
