package kotlin.jvm.internal;

import X.C1243490iM4;
import X.C840920Ws3;
import X.C855930XbA;
import X.C855940XbB;
import X.InterfaceC841300Wsf;
import android.app.PendingIntent;
import android.content.ClipboardManager;
import android.location.LocationManager;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.ime.ImeServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDKV2;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.tt.miniapp.business.ime.KeyboardDialog;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ALambdaS149S1200000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate((LocationManager) aLambdaS149S1200000_20.l2, aLambdaS149S1200000_20.s0, (PendingIntent) aLambdaS149S1200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        ClipboardManager clipboardManager = (ClipboardManager) aLambdaS149S1200000_20.l1;
        if (clipboardManager != null) {
            ClipboardEntry.Companion.setText(clipboardManager, (CharSequence) aLambdaS149S1200000_20.l2, (Cert) TokenCert.Companion.with(aLambdaS149S1200000_20.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        C1243490iM4.LIZIZ().monitorThrowable((Throwable) aLambdaS149S1200000_20.l2, aLambdaS149S1200000_20.s0, (Map) aLambdaS149S1200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        KeyboardDialog keyboardDialog = ((ImeServiceImpl) aLambdaS149S1200000_20.l2).getKeyboardDialog();
        String value = aLambdaS149S1200000_20.s0;
        final ResultCallback resultCallback = (ResultCallback) aLambdaS149S1200000_20.l1;
        InterfaceC841300Wsf interfaceC841300Wsf = new InterfaceC841300Wsf() { // from class: X.0Wsk
            @Override // X.InterfaceC841300Wsf
            public final void onSucceed() {
                resultCallback.onSucceed();
            }

            @Override // X.InterfaceC841300Wsf
            public final void onFailure(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                resultCallback.onFailed(msg);
            }
        };
        keyboardDialog.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        C840920Ws3 c840920Ws3 = keyboardDialog.LIZLLL;
        if (c840920Ws3.a != null && c840920Ws3.b != null) {
            BdpPool.runOnMain(new ALambdaS149S1200000_20(keyboardDialog, interfaceC841300Wsf, value, 1));
        } else {
            interfaceC841300Wsf.onFailure("KeyboardInputView is invalid.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        if (DialogMonitorSDK.LIZJ != null) {
            Window window = (Window) aLambdaS149S1200000_20.l2;
            View rootView = (View) aLambdaS149S1200000_20.l1;
            String pageName = aLambdaS149S1200000_20.s0;
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            C855930XbA c855930XbALIZJ = DialogMonitorDataManager.LIZJ(rootView);
            if (c855930XbALIZJ != null) {
                C855940XbB.LIZIZ(c855930XbALIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        if (DialogMonitorSDKV2.LIZJ != null) {
            Window window = (Window) aLambdaS149S1200000_20.l2;
            View rootView = (View) aLambdaS149S1200000_20.l1;
            String pageName = aLambdaS149S1200000_20.s0;
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            C855930XbA c855930XbALIZJ = DialogMonitorDataManager.LIZJ(rootView);
            if (c855930XbALIZJ != null) {
                C855940XbB.LIZIZ(c855930XbALIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        EditText editText = ((KeyboardDialog) aLambdaS149S1200000_20.l2).LIZLLL.getEditText();
        if (editText == null) {
            InterfaceC841300Wsf interfaceC841300Wsf = (InterfaceC841300Wsf) aLambdaS149S1200000_20.l1;
            if (interfaceC841300Wsf != null) {
                interfaceC841300Wsf.onFailure("Failed to update value.");
            }
        } else {
            try {
                editText.setText(aLambdaS149S1200000_20.s0);
                CharSequence text = editText.getText();
                if (text == null) {
                    text = "";
                }
                editText.setSelection(text.length());
                InterfaceC841300Wsf interfaceC841300Wsf2 = (InterfaceC841300Wsf) aLambdaS149S1200000_20.l1;
                if (interfaceC841300Wsf2 != null) {
                    interfaceC841300Wsf2.onSucceed();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ime1.KeyboardDialog$updateKeyboardValue$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC841300Wsf interfaceC841300Wsf3 = (InterfaceC841300Wsf) aLambdaS149S1200000_20.l1;
                if (interfaceC841300Wsf3 != null) {
                    interfaceC841300Wsf3.onFailure("Failed to update value, msg=" + e.getMessage() + '.');
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS149S1200000_20 aLambdaS149S1200000_20) {
        EditText editText = ((com.tt.miniapp.business.ime.KeyboardDialog) aLambdaS149S1200000_20.l2).keyboardInputView.getEditText();
        if (editText == null) {
            KeyboardDialog.ActionCallback actionCallback = (KeyboardDialog.ActionCallback) aLambdaS149S1200000_20.l1;
            if (actionCallback != null) {
                actionCallback.onFailure("Failed to update value.");
            }
        } else {
            try {
                editText.setText(aLambdaS149S1200000_20.s0);
                CharSequence text = editText.getText();
                if (text == null) {
                    text = "";
                }
                editText.setSelection(text.length());
                KeyboardDialog.ActionCallback actionCallback2 = (KeyboardDialog.ActionCallback) aLambdaS149S1200000_20.l1;
                if (actionCallback2 != null) {
                    actionCallback2.onSucceed();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.ime1.KeyboardDialog$updateKeyboardValue$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                KeyboardDialog.ActionCallback actionCallback3 = (KeyboardDialog.ActionCallback) aLambdaS149S1200000_20.l1;
                if (actionCallback3 != null) {
                    actionCallback3.onFailure("Failed to update value, msg=" + e.getMessage() + '.');
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1200000_20(ImeServiceImpl imeServiceImpl, String str, ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = imeServiceImpl;
        this.s0 = str;
        this.l1 = resultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1200000_20(Window window, View view, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = window;
        this.l1 = view;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1200000_20(LocationManager locationManager, String str, PendingIntent pendingIntent, int i) {
        super(0);
        this.$t = i;
        this.l2 = locationManager;
        this.s0 = str;
        this.l1 = pendingIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1200000_20(com.tt.miniapp.business.ime.KeyboardDialog keyboardDialog, KeyboardDialog.ActionCallback actionCallback, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = keyboardDialog;
        this.l1 = actionCallback;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1200000_20(com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog keyboardDialog, InterfaceC841300Wsf interfaceC841300Wsf, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = keyboardDialog;
        this.l1 = interfaceC841300Wsf;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS149S1200000_20(Throwable th, Throwable th2, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = th;
        this.s0 = th2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1200000_20(ClipboardManager clipboardManager, CharSequence charSequence, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = clipboardManager;
        this.l2 = charSequence;
        this.s0 = str;
    }
}
