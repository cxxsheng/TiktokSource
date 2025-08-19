package com.tencent.connect.auth;

import X.C0IFT;
import X.C0IG9;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C1483540obF;
import X.C467600IFf;
import X.C467830IGc;
import X.C818860VxZ;
import X.C823070WAk;
import X.C823090WAm;
import X.C823210WAy;
import X.C824430WFq;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC467770IFw;
import Y.ACListenerS47S0100000_10;
import Y.ATListenerS252S0000000_20;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tencent.connect.auth.a;
import com.tencent.connect.auth.b;
import com.tencent.open.b;
import com.tencent.open.utils.HttpUtils;
import com.tencent.open.web.security.JniInterface;
import defpackage.v2;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class a extends Dialog {
    public String a;
    public C467830IGc b;
    public InterfaceC467770IFw c;
    public Handler d;
    public FrameLayout e;
    public LinearLayout f;
    public FrameLayout g;
    public ProgressBar h;
    public String i;
    public C823070WAk j;
    public Context k;
    public C824430WFq l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14193m;
    public int n;
    public String o;
    public String p;
    public long q;
    public long r;
    public HashMap<String, Runnable> s;

    public void com_tencent_connect_auth_a__hide$___twin___() {
        super.hide();
    }

    public void com_tencent_connect_auth_a__onStart$___twin___() {
        INVOKESPECIAL_com_tencent_connect_auth_a_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // android.app.Dialog
    public void hide() {
        com_tencent_connect_auth_a_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_tencent_connect_auth_a_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_tencent_connect_auth_a_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_tencent_connect_auth_a__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (!this.f14193m) {
            this.b.onCancel();
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.s.clear();
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
        try {
            Context context = this.k;
            if ((context instanceof Activity) && !((Activity) context).isFinishing() && isShowing()) {
                super.dismiss();
                C0IFT.LJFF("openSDK_LOG.AuthDialog", "-->dismiss dialog");
            }
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.AuthDialog", "-->dismiss dialog exception:", e);
        }
        C823070WAk c823070WAk = this.j;
        if (c823070WAk != null) {
            c823070WAk.destroy();
            this.j = null;
        }
    }

    private void b() {
        try {
            c();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            C823070WAk c823070WAk = new C823070WAk(this.k);
            this.j = c823070WAk;
            c823070WAk.setLayerType(1, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams);
            layoutParams.gravity = 17;
            C1483540obF c1483540obF = new C1483540obF(this.k);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1483540obF, layoutParams);
            c1483540obF.addView(this.j);
            FrameLayout frameLayout = new FrameLayout(this.k);
            this.e = frameLayout;
            frameLayout.addView(c1483540obF);
            this.e.setBackgroundColor(-1);
            this.e.addView(this.g);
            String string = C467600IFf.LJIIL(this.a).getString("style");
            if (string != null && "qr".equals(string)) {
                a(this.e);
            }
            setContentView(this.e);
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.AuthDialog", "onCreateView exception", th);
            com.tencent.open.a.LIZ(this, this.d);
        }
    }

    private void c() {
        TextView textView;
        this.h = new ProgressBar(this.k);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, new LinearLayout.LayoutParams(-2, -2));
        this.f = new LinearLayout(this.k);
        if (this.i.equals("action_login")) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            layoutParams.leftMargin = 5;
            textView = new TextView(this.k);
            if (Locale.getDefault().getLanguage().equals("zh")) {
                textView.setText("登录中...");
            } else {
                textView.setText("Logging in...");
            }
            textView.setTextColor(Color.rgb(255, 255, 255));
            textView.setTextSize(18.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        } else {
            textView = null;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams2);
        this.f.addView(this.h);
        if (textView != null) {
            this.f.addView(textView);
        }
        this.g = new FrameLayout(this.k);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams3);
        this.g.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3000000"));
        this.g.addView(this.f);
    }

    private void d() throws JSONException {
        C823070WAk c823070WAk = this.j;
        if (c823070WAk != null) {
            c823070WAk.setVerticalScrollBarEnabled(false);
            this.j.setHorizontalScrollBarEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.j, new C823210WAy(this));
            this.j.setWebChromeClient(new WebChromeClient());
            this.j.clearFormData();
            this.j.clearSslPreferences();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.j, new View.OnLongClickListener() { // from class: X.0515
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, AnonymousClass0515.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(AnonymousClass0515 anonymousClass0515, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(anonymousClass0515.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                        }
                    } catch (Exception unused) {
                    }
                    anonymousClass0515.getClass();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, new ATListenerS252S0000000_20(4));
            WebSettings settings = this.j.getSettings();
            C823090WAm.LIZ(this.j);
            settings.setSaveFormData(false);
            settings.setCacheMode(-1);
            settings.setNeedInitialFocus(false);
            settings.setBuiltInZoomControls(true);
            settings.setSupportZoom(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setDatabaseEnabled(true);
            settings.setDatabasePath(this.k.getDir("databases", 0).getPath());
            settings.setDomStorageEnabled(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-->mUrl : ");
            sb.append(this.a);
            C0IFT.LJII("openSDK_LOG.AuthDialog", StringBuilderCache.release(sb));
            this.o = this.a;
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.j, this.a);
            this.j.setVisibility(4);
            C824430WFq c824430WFq = this.l;
            c824430WFq.LIZ.put("SecureJsInterface", new b.C0414b() { // from class: X.0WFm
            });
            INVOKESPECIAL_com_tencent_connect_auth_a_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.0IGR
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    try {
                        if (JniInterface.LIZ) {
                            JniInterface.clearAllPWD();
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        if (b.LIZJ == null) {
            b.LIZJ = new b();
        }
        b bVar = b.LIZJ;
        bVar.getClass();
        int iCeil = (int) Math.ceil((Math.random() * 20.0d) + 3.0d);
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        int length = charArray.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < iCeil; i++) {
            stringBuffer.append(charArray[(int) (Math.random() * length)]);
        }
        String string = stringBuffer.toString();
        b.a aVar = new b.a();
        aVar.LIZ = this.c;
        int i2 = b.LIZIZ + 1;
        b.LIZIZ = i2;
        try {
            HashMap<String, b.a> map = bVar.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i2);
            map.put(StringBuilderCache.release(sb), aVar);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        String str = "" + i2;
        String str2 = this.a;
        String strSubstring = str2.substring(0, str2.indexOf("?"));
        Bundle bundleLJIIL = C467600IFf.LJIIL(this.a);
        bundleLJIIL.putString("token_key", string);
        bundleLJIIL.putString("serial", str);
        bundleLJIIL.putString("browser", ProfileManager.VERSION);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strSubstring);
        sb2.append("?");
        sb2.append(HttpUtils.LIZJ(bundleLJIIL));
        String strRelease = StringBuilderCache.release(sb2);
        this.a = strRelease;
        return C467600IFf.LJIIIZ(this.k, strRelease);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a() {
        String str = this.a;
        String strSubstring = str.substring(str.indexOf("?") + 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://imgcache.qq.com/ptlogin/static/qzsjump.html?");
        sb.append(strSubstring);
        String strRelease = StringBuilderCache.release(sb);
        C0IFT.LJFF("openSDK_LOG.AuthDialog", "-->generateDownloadUrl, url: https://imgcache.qq.com/ptlogin/static/qzsjump.html?");
        return strRelease;
    }

    public static /* synthetic */ int m(a aVar) {
        int i = aVar.n;
        aVar.n = i + 1;
        return i;
    }

    public static void INVOKESPECIAL_com_tencent_connect_auth_a_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_tencent_connect_auth_a_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(a aVar) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aVar, false);
        }
        aVar.com_tencent_connect_auth_a__hide$___twin___();
    }

    public static void com_tencent_connect_auth_a_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(a aVar) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aVar, true);
        }
        aVar.com_tencent_connect_auth_a__onStart$___twin___();
    }

    public static void com_tencent_connect_auth_a_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(a aVar) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aVar, false);
        }
        aVar.com_tencent_connect_auth_a__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        requestWindowFeature(1);
        super.onCreate(bundle);
        com.tencent.open.a.LIZIZ(getWindow());
        b();
        d();
        this.s = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isEmpty(this.p) && this.p.length() >= 4) {
            String str2 = this.p;
            String strSubstring = str2.substring(str2.length() - 4);
            sb.append("_u_");
            sb.append(strSubstring);
        }
        return sb.toString();
    }

    private void a(ViewGroup viewGroup) throws Throwable {
        InputStream inputStreamOpen;
        ImageView imageView = new ImageView(this.k);
        int i = (int) ((15.6f * this.k.getResources().getDisplayMetrics().density) + 0.5f);
        int i2 = (int) ((25.2f * this.k.getResources().getDisplayMetrics().density) + 0.5f);
        int i3 = (int) ((10.0f * this.k.getResources().getDisplayMetrics().density) + 0.5f);
        int i4 = i3 * 2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i + i4, i2 + i4);
        layoutParams.leftMargin = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setPadding(i3, i3, i3, i3);
        Context context = this.k;
        InputStream inputStream = null;
        drawableCreateFromStream = null;
        drawableCreateFromStream = null;
        Drawable drawableCreateFromStream = null;
        if (context == null) {
            C0IFT.LIZJ("openSDK_LOG.Util", "context null!");
        } else {
            try {
                inputStreamOpen = context.getAssets().open("h5_qr_back.png");
                try {
                    try {
                        drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, "h5_qr_back.png");
                    } catch (IOException e) {
                        e = e;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getDrawable exception: ");
                        sb.append(e.getMessage());
                        C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb));
                        inputStreamOpen.close();
                        imageView.setImageDrawable(drawableCreateFromStream);
                        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS47S0100000_10(this, 6));
                        viewGroup.addView(imageView);
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpen;
                    try {
                        inputStream.close();
                        throw th;
                    } catch (Exception e2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inputStream close exception: ");
                        sb2.append(e2.getMessage());
                        C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb2));
                        throw th;
                    }
                }
            } catch (IOException e3) {
                e = e3;
                inputStreamOpen = null;
            } catch (Throwable th2) {
                th = th2;
                inputStream.close();
                throw th;
            }
            try {
                inputStreamOpen.close();
            } catch (Exception e4) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inputStream close exception: ");
                sb3.append(e4.getMessage());
                C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb3));
            }
        }
        imageView.setImageDrawable(drawableCreateFromStream);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS47S0100000_10(this, 6));
        viewGroup.addView(imageView);
    }

    public static void INVOKESPECIAL_com_tencent_connect_auth_a_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    public static void b(Context context, String str) {
        try {
            JSONObject jSONObjectLJIJI = C467600IFf.LJIJI(str);
            int i = JSONObjectProtectorUtils.getInt(jSONObjectLJIJI, "type");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context.getApplicationContext(), JSONObjectProtectorUtils.getString(jSONObjectLJIJI, "msg"), i));
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void a(String str, String str2) {
        if (this.j != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:");
            sb.append(str);
            sb.append("(");
            sb.append(str2);
            sb.append(");void(");
            sb.append(System.currentTimeMillis());
            sb.append(");");
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.j, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0WFq] */
    public a(Context context, String str, String str2, InterfaceC467770IFw interfaceC467770IFw, C0IG9 c0ig9) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.r = 30000L;
        this.k = context;
        this.a = str2;
        this.b = new C467830IGc(this, str, str2, interfaceC467770IFw);
        final C467830IGc c467830IGc = this.b;
        final Looper mainLooper = context.getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(c467830IGc, mainLooper) { // from class: X.0IGe
            public final C467830IGc r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        a.b(this.s.k, (String) message.obj);
                        return;
                    }
                    this.r.onCancel();
                    return;
                }
                C467830IGc c467830IGc2 = this.r;
                String str3 = (String) message.obj;
                c467830IGc2.getClass();
                try {
                    c467830IGc2.onComplete(C467600IFf.LJIJI(str3));
                } catch (JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    c467830IGc2.LIZIZ(new C467840IGd(-4, "服务器返回数据格式有误!", str3));
                }
            }

            {
                super(mainLooper);
                this.r = c467830IGc;
            }
        };
        QmiHandler.setName2(transmitHandler, "a_<init>_d");
        this.d = transmitHandler;
        this.c = interfaceC467770IFw;
        this.i = str;
        this.l = new com.tencent.open.b() { // from class: X.0WFq
            @Override // com.tencent.open.b
            public final boolean LIZIZ(C823080WAl c823080WAl, String str3) throws SecurityException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("-->canHandleUrl---url = ");
                sb.append(str3);
                C0IFT.LJFF("openSDK_LOG.SecureJsBridge", StringBuilderCache.release(sb));
                if (str3 == null || !Uri.parse(str3).getScheme().equals("jsbridge")) {
                    return false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str3);
                sb2.append("/#");
                ArrayList arrayList = new ArrayList(Arrays.asList(StringBuilderCache.release(sb2).split("/")));
                if (arrayList.size() < 7) {
                    return false;
                }
                String str4 = (String) arrayList.get(2);
                String str5 = (String) arrayList.get(3);
                String str6 = (String) arrayList.get(4);
                String str7 = (String) arrayList.get(5);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("-->canHandleUrl, objectName: ");
                sb3.append(str4);
                sb3.append(" | methodName: ");
                sb3.append(str5);
                sb3.append(" | snStr: ");
                sb3.append(str6);
                C0IFT.LJFF("openSDK_LOG.SecureJsBridge", StringBuilderCache.release(sb3));
                if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                    return false;
                }
                try {
                    LIZ(str4, str5, arrayList.subList(6, arrayList.size() - 1), new b.a(c823080WAl, Long.parseLong(str6), str7) { // from class: X.0WFp
                        public final String LIZJ;

                        @Override // com.tencent.open.b.a
                        public final void LIZJ() {
                            C0IFT.LIZIZ("openSDK_LOG.SecureJsListener", "-->onNoMatchMethod...");
                        }

                        @Override // com.tencent.open.b.a
                        public final void LIZ() {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("-->onComplete, result: ");
                            sb4.append((Object) null);
                            C0IFT.LJII("openSDK_LOG.SecureJsListener", StringBuilderCache.release(sb4));
                        }

                        @Override // com.tencent.open.b.a
                        public final void LIZIZ(String str8) throws JSONException {
                            int i;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("-->onCustomCallback, js: ");
                            sb4.append(str8);
                            C0IFT.LJII("openSDK_LOG.SecureJsListener", StringBuilderCache.release(sb4));
                            JSONObject jSONObject = new JSONObject();
                            if (!C823070WAk.a) {
                                i = -4;
                            } else {
                                i = 0;
                            }
                            try {
                                jSONObject.put("result", i);
                                jSONObject.put("sn", this.LIZIZ);
                                jSONObject.put("data", str8);
                            } catch (JSONException e) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            WebView webView = this.LIZ.get();
                            if (webView != null) {
                                StringBuffer stringBuffer = new StringBuffer("javascript:if(!!");
                                stringBuffer.append(this.LIZJ);
                                stringBuffer.append("){");
                                stringBuffer.append(this.LIZJ);
                                stringBuffer.append("(");
                                stringBuffer.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                stringBuffer.append(")}");
                                String string = stringBuffer.toString();
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("-->callback, callback: ");
                                sb5.append(string);
                                C0IFT.LJII("openSDK_LOG.SecureJsListener", StringBuilderCache.release(sb5));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, string);
                            }
                        }

                        {
                            this.LIZJ = str7;
                        }
                    });
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }

            @Override // com.tencent.open.b
            public final void LIZ(String str3, String str4, List<String> list, b.a aVar) throws SecurityException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("-->getResult, objectName: ");
                sb.append(str3);
                sb.append(" | methodName: ");
                sb.append(str4);
                C0IFT.LJII("openSDK_LOG.SecureJsBridge", StringBuilderCache.release(sb));
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    try {
                        list.set(i, URLDecoder.decode(list.get(i), "UTF-8"));
                    } catch (UnsupportedEncodingException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                b.C0414b c0414b = this.LIZ.get(str3);
                if (c0414b != null) {
                    C0IFT.LIZIZ("openSDK_LOG.SecureJsBridge", "-->handler != null");
                    c0414b.LIZ(str4, list, aVar);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("-->handler == null objName: ");
                sb2.append(str3);
                C0IFT.LIZJ("openSDK_LOG.SecureJsBridge", StringBuilderCache.release(sb2));
                aVar.LIZJ();
            }
        };
        getWindow().setSoftInputMode(32);
    }
}
