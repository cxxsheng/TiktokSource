package com.ss.android.ugc.aweme.hamlet.impl.screenshot;

import X.C0JTW;
import X.C829440WYx;
import X.C840820Wrt;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.launch.register.DeviceIdChangedRegisterKt;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ShareScreenshotDialog extends NoLeakDialog {
    public static final C829440WYx Companion = new Object() { // from class: X.0WYx
    };
    public final String filePath;
    public final Function1<String, Unit> shareClickListener;
    public String shareId;
    public final Bitmap snapShot;

    private final void initView() {
        DuxRadiusImageView duxRadiusImageView = (DuxRadiusImageView) findViewById(R.id.x51);
        duxRadiusImageView.setRadius(C0JTW.LIZ(getContext(), 8.0f));
        Bitmap bitmap = this.snapShot;
        if (bitmap != null) {
            duxRadiusImageView.setImageBitmap(bitmap);
        } else if (this.filePath != null) {
            try {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(this.filePath));
                lightenImageRequestBuilderLoad.intoImageView(duxRadiusImageView);
                lightenImageRequestBuilderLoad.display();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.scr.ShareScreenshotDialog", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("ShareScreenshotDialog", "loadImage", th);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.x50), new ACListenerS40S0100000_2(this, 2297));
    }

    private final String generateScreenshotShareId() throws NoSuchAlgorithmException {
        String str = DeviceIdChangedRegisterKt.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        int iLIZIZ = C840820Wrt.LIZIZ();
        String strValueOf = String.valueOf(System.nanoTime());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(iLIZIZ);
        sb.append(strValueOf);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            byte[] bytes = StringBuilderCache.release(sb).getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i = 0;
            for (byte b : bArrDigest) {
                int i2 = i + 1;
                cArr2[i] = cArr[(b >>> 4) & 15];
                i = i2 + 1;
                cArr2[i2] = cArr[b & 15];
            }
            str2 = new String(cArr2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.ut.md54", "MD5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("genScreenshotShareId, shareId = ");
        sb2.append(str2);
        LogUtil.LIZLLL("ShareScreenshotDialog", StringBuilderCache.release(sb2));
        return str2;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        Window window;
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowManager.LayoutParams attributes;
        float f;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1506);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(R.style.__res_0x7f12083e);
        }
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            attributes.width = -2;
            attributes.height = -2;
            attributes.gravity = 8388659;
            attributes.x = C0JTW.LIZ(getContext(), 12.0f);
            Context context = getContext();
            if (z) {
                f = 88.0f;
            } else {
                f = 253.0f;
            }
            attributes.y = C0JTW.LIZ(context, f);
        }
        if (z && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0JTX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new int[2]);
                    View view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    float x = view.getX();
                    Context context2 = this.getContext();
                    if (context2 != null) {
                        try {
                            if (C0JTW.LIZ < 0 && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context2.getResources(), "status_bar_height", "dimen", "android")) > 0) {
                                C0JTW.LIZ = context2.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                            }
                            i = C0JTW.LIZ;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.DensityUtil", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else {
                        i = 0;
                    }
                    view.setX((x + i) - r7[0]);
                }
            });
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setDimAmount(0.0f);
        }
        setCanceledOnTouchOutside(true);
        this.shareId = generateScreenshotShareId();
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareScreenshotDialog(Context context, String str, Bitmap bitmap, Function1<? super String, Unit> shareClickListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareClickListener, "shareClickListener");
        this.filePath = str;
        this.snapShot = bitmap;
        this.shareClickListener = shareClickListener;
    }
}
