package com.minigame.merge.miniapp.game.health.util;

import X.C0IZ9;
import X.C0J9U;
import X.C473260IaP;
import X.C485620IuL;
import X.InterfaceC1797940wmL;
import android.graphics.drawable.ColorDrawable;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.reflect.Field;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class HealthUtil extends ContextService<BdpAppContext> {
    public boolean a;
    public boolean sGameExited;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void resetCertAskShow() {
        this.a = false;
    }

    public HealthUtil(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public static void tryCallback(InterfaceC1797940wmL interfaceC1797940wmL) {
        tryCallback(interfaceC1797940wmL, -1);
    }

    public static void checkIsInOtherProcessVerified(final BdpAppContext bdpAppContext) {
        C0J9U.LIZIZ(new Runnable() { // from class: X.0IfS
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0154 A[Catch: all -> 0x015a, TryCatch #12 {, blocks: (B:4:0x0005, B:6:0x001b, B:8:0x0021, B:10:0x0027, B:23:0x0077, B:26:0x0090, B:56:0x0111, B:55:0x00fd, B:25:0x007c, B:46:0x00c6, B:50:0x00e1, B:52:0x00e6, B:48:0x00cb, B:65:0x011e, B:69:0x0139, B:71:0x013e, B:73:0x0154, B:74:0x0157, B:67:0x0123), top: B:90:0x0005, inners: #2, #4, #5, #11, #13, #15 }] */
            /* JADX WARN: Removed duplicated region for block: B:84:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:88:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0139 A[EXC_TOP_SPLITTER, PHI: r5 r7 r8
              0x0139: PHI (r5v1 ??) = (r5v3 ??), (r5v6 ??) binds: [B:68:0x0137, B:37:0x00a1] A[DONT_GENERATE, DONT_INLINE]
              0x0139: PHI (r7v1 java.io.RandomAccessFile) = (r7v2 java.io.RandomAccessFile), (r7v4 java.io.RandomAccessFile) binds: [B:68:0x0137, B:37:0x00a1] A[DONT_GENERATE, DONT_INLINE]
              0x0139: PHI (r8v2 'th' java.lang.Throwable) = (r8v4 'th' java.lang.Throwable), (r8v6 'th' java.lang.Throwable) binds: [B:68:0x0137, B:37:0x00a1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v10, types: [java.util.Scanner] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Scanner] */
            /* JADX WARN: Type inference failed for: r5v3 */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v6 */
            /* JADX WARN: Type inference failed for: r5v7 */
            /* JADX WARN: Type inference failed for: r5v8 */
            /* JADX WARN: Type inference failed for: r5v9 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 349
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC476390IfS.run():void");
            }
        });
    }

    public void eventTeenMode(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("micro_game_id", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.uti.hea12", "eteemod1", "org/json/JSONException", ProfileManager.VERSION);
        }
        C485620IuL.LJII("teen_micro_game_intercept", jSONObject);
    }

    public void exitMiniGame(FragmentActivity fragmentActivity) {
        this.sGameExited = true;
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(202, ExitReason.POPUP, "exitMiniGame");
    }

    public static <T> T callOnUiThread(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        C0J9U.LIZLLL(futureTask, true);
        try {
            return (T) futureTask.get();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.hea.uti.hea12", "calouith", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("Anti-HealthUtil", "callOnUiThread Exception", th);
            return null;
        }
    }

    public void mpCertFillShow(String str) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cert_fill_show", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("start_type", str);
        c473260IaPLIZ.LIZ.kv("is_asked", Integer.valueOf(this.a ? 1 : 0));
        c473260IaPLIZ.LIZ();
    }

    public static void hideEditTextSelectView(EditText editText) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mEditor");
            declaredField.setAccessible(true);
            Class<?> type = declaredField.getType();
            Field declaredField2 = type.getDeclaredField("mSelectHandleLeft");
            declaredField2.setAccessible(true);
            Field declaredField3 = type.getDeclaredField("mSelectHandleRight");
            declaredField3.setAccessible(true);
            Field declaredField4 = type.getDeclaredField("mSelectHandleCenter");
            declaredField4.setAccessible(true);
            declaredField2.set(declaredField.get(editText), new ColorDrawable(0));
            declaredField3.set(declaredField.get(editText), new ColorDrawable(0));
            declaredField4.set(declaredField.get(editText), new ColorDrawable(0));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.hea.uti.hea12", "hiedteselv", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("Anti-HealthUtil", "hideEditTextSelectView exp", th);
        }
    }

    public static void tryCallback(InterfaceC1797940wmL interfaceC1797940wmL, int i) {
        tryCallback(interfaceC1797940wmL, i, null);
    }

    public void mpAdultDeal(String str, String str2) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_adult_deal", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("start_type", str);
        c473260IaPLIZ.LIZ.kv("duration_type", str2);
        c473260IaPLIZ.LIZ();
    }

    public void mpCertAskShow(boolean z, String str) {
        if (this.a) {
            return;
        }
        this.a = true;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cert_ask_show", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("is_login", Integer.valueOf(z ? 1 : 0));
        c473260IaPLIZ.LIZ.kv("start_type", str);
        c473260IaPLIZ.LIZ();
    }

    public void mpCertGuideClick(boolean z, String str) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cert_guide_click", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("is_login", Integer.valueOf(z ? 1 : 0));
        c473260IaPLIZ.LIZ.kv("start_type", str);
        c473260IaPLIZ.LIZ();
    }

    public void mpCertGuideShow(boolean z, String str) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cert_guide_show", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("is_login", Integer.valueOf(z ? 1 : 0));
        c473260IaPLIZ.LIZ.kv("start_type", str);
        c473260IaPLIZ.LIZ();
    }

    public void m(final String str, final int i, final JSONObject jSONObject) {
        C0J9U.LIZIZ(new Runnable() { // from class: X.0JHn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitor: ");
                sb.append(str);
                sb.append("(status:");
                sb.append(i);
                sb.append(")");
                AppBrandLogger.d("Anti-HealthUtil", StringBuilderCache.release(sb), jSONObject);
                C0JJ3 hostClientUserInfo = ((UserInfoManager) this.d.getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
                if (hostClientUserInfo.LJFF) {
                    try {
                        jSONObject.put("uid", hostClientUserInfo.LJI);
                        jSONObject.put("isVerified", hostClientUserInfo.LJIIIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.uti.HealthUtil$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                C486640Ivz.LIZJ(this.d.getAppContext(), null, null, str, i, jSONObject);
            }
        });
    }

    public static void tryCallback(InterfaceC1797940wmL interfaceC1797940wmL, int i, JSONObject jSONObject) {
        if (interfaceC1797940wmL == null) {
            return;
        }
        interfaceC1797940wmL.LIZ(i, jSONObject);
    }

    public void mpCertFillComplete(String str, int i, String str2) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_cert_fill_complete", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("start_type", str);
        c473260IaPLIZ.LIZ.kv("error_code", String.valueOf(i));
        c473260IaPLIZ.LIZ.kv("cert_result", str2);
        c473260IaPLIZ.LIZ.kv("is_asked", Integer.valueOf(this.a ? 1 : 0));
        c473260IaPLIZ.LIZ();
    }
}
