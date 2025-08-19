package com.ss.android.ugc.aweme.common.ui;

import X.C06R8;
import X.C19456810xX;
import X.C2256591DDy;
import X.InterfaceC20176913qO;
import X.InterfaceC2256481DDn;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ui.LittleBellGuideDialog;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class LittleBellGuideDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final C19456810xX Companion = new C19456810xX();
    public C06R8 callback;
    public String from = "";
    public final Lazy simPlayer$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(187));
    public FrameLayout surfaceVideoView;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final C06R8 getCallback() {
        return this.callback;
    }

    public final String getFrom() {
        return this.from;
    }

    public final FrameLayout getSurfaceVideoView() {
        return this.surfaceVideoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.callback = null;
    }

    public final ISimPlayer getSimPlayer() {
        return (ISimPlayer) this.simPlayer$delegate.getValue();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.BGReverse, true, null, null, false, false, false, false, false, false, 4092);
    }

    public final void setCallback(C06R8 c06r8) {
        this.callback = c06r8;
    }

    public final void setSurfaceVideoView(FrameLayout frameLayout) {
        this.surfaceVideoView = frameLayout;
    }

    public final void setFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.from = str;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) throws Exception {
        Context context = getContext();
        if (context != null) {
            return PadCustomViewServiceImpl.LIZIZ().LJIIJ(this, context, R.style.__res_0x7f120b14);
        }
        throw new Exception("context is null");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Drawable drawable;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zd1);
        this.surfaceVideoView = frameLayout;
        if (frameLayout == null) {
            return;
        }
        getSimPlayer().setLoop(true);
        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout, false);
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0ftT
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                this.a.getSimPlayer().setSurface(videoSurfaceHolderImplLJIIJ.getSurface());
                C19456810xX c19456810xX = LittleBellGuideDialog.Companion;
                String from = this.a.getFrom();
                c19456810xX.getClass();
                String strLIZ = C19456810xX.LIZ(from, false);
                if (strLIZ != null) {
                    LittleBellGuideDialog littleBellGuideDialog = this.a;
                    littleBellGuideDialog.getSimPlayer().prepare(new PrepareData(strLIZ));
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        });
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4cl_res_0x7f0ac512);
        C19456810xX c19456810xX = Companion;
        String str = this.from;
        c19456810xX.getClass();
        String strLIZ = C19456810xX.LIZ(str, true);
        if (strLIZ != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.fromFile(new File(strLIZ)));
            lightenImageRequestBuilderLIZJ.into(smartImageView);
            lightenImageRequestBuilderLIZJ.display();
        }
        Context context = getContext();
        if (context == null || (drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085c36)) == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        drawable.setBounds(0, 0, textView.getLineHeight(), textView.getLineHeight());
        if (TextUtils.equals(this.from, "follow_list")) {
            string = getResources().getString(R.string.__res_0x7f1184b8);
        } else {
            string = getResources().getString(R.string.__res_0x7f1184b7);
        }
        Intrinsics.checkNotNull(string);
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "[]", 0, false, 6, (Object) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawable, 2), iIndexOf$default, iIndexOf$default + 2, 33);
        textView.setText(spannableString);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn), new ACListenerS41S0100000_3(this, 303));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS41S0100000_3(this, 304));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b), new ACListenerS41S0100000_3(this, 305));
        C06R8 c06r8 = this.callback;
        if (c06r8 != null) {
            c06r8.LIZLLL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("from")) == null) {
            string = "";
        }
        this.from = string;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d355e, viewGroup, false);
    }
}
