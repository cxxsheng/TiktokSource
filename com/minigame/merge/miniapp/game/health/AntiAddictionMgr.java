package com.minigame.merge.miniapp.game.health;

import X.C0J35;
import X.C0J3Z;
import X.C0J9U;
import X.C1782830wNy;
import X.C1797280wlH;
import X.C1797860wmD;
import X.C1797990wmQ;
import X.C1798040wmV;
import X.C1798080wmZ;
import X.C1798100wmb;
import X.C1798110wmc;
import X.C1798200wml;
import X.C1798290wmu;
import X.C1798330wmy;
import X.C473650Ib2;
import X.C477550IhK;
import X.C482310Ip0;
import X.C485420Iu1;
import X.C496360JRv;
import X.InterfaceC1797330wlM;
import X.InterfaceC1797360wlP;
import X.InterfaceC1797370wlQ;
import X.InterfaceC1797940wmL;
import X.InterfaceC1798350wn0;
import X.InterfaceC1798360wn1;
import X.InterfaceC487070Iwg;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.AntiInterrupted;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService;
import com.bytedance.minigame.merge.appbase.auth.util.BdpAuthEventHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.ui.delegate.AntiRealNameAuthDelegate;
import com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.PromptDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AntiAddictionMgr extends GameHealthService {
    public volatile C1782830wNy a;
    public volatile C0J3Z b;
    public volatile C1798110wmc c;
    public volatile SparseArray<C1798040wmV> d;
    public long e;
    public volatile boolean f;
    public volatile C1798200wml mAntiConfig;
    public byte mDialogFlag;
    public volatile C1797990wmQ mDialogHelper;
    public long mGameCnt;
    public boolean mIsBackground;
    public volatile C1798100wmb mRequestHelper;
    public volatile C1798330wmy mTaskHelper;

    public C1782830wNy getAntiSpecialConfig() {
        return this.a;
    }

    @Override // com.minigame.merge.miniapp.game.health.GameHealthService
    public boolean isShipRealNameAuth() {
        return this.f;
    }

    public void clearShownLen() {
        this.mGameCnt = 0L;
        this.e = TimeMeter.currentMillis();
    }

    public C1798200wml getAntiConfig() {
        C1798200wml c1798200wml = this.mAntiConfig;
        if (c1798200wml == null) {
            return new C1798200wml(null);
        }
        return c1798200wml;
    }

    public FragmentActivity getCurrentActivity() {
        return (FragmentActivity) getAppContext().getCurrentActivity();
    }

    @Override // com.minigame.merge.miniapp.game.health.GameHealthService
    public Boolean getIsUserVerifiedFromCache() {
        if (this.mRequestHelper != null) {
            return this.mRequestHelper.LJFF();
        }
        return super.getIsUserVerifiedFromCache();
    }

    public boolean interceptResume() {
        if (invalid() || this.mDialogFlag == 0) {
            return false;
        }
        return true;
    }

    public boolean invalid() {
        if (this.mTaskHelper != null && this.mDialogHelper != null) {
            return false;
        }
        return true;
    }

    public void onAppHide() {
        this.mIsBackground = true;
        if (invalid()) {
            return;
        }
        LIZJ(false);
    }

    public long getShownLen() {
        if (0 == this.e) {
            this.e = TimeMeter.currentMillis();
        }
        return this.mGameCnt + TimeMeter.nowDiff(this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAppShow() {
        /*
            r4 = this;
            r0 = 0
            r4.mIsBackground = r0
            boolean r0 = r4.invalid()
            if (r0 == 0) goto La
            return
        La:
            byte r0 = r4.mDialogFlag
            r1 = 1
            if (r0 != 0) goto L19
            r4.LIZJ(r1)
            boolean r0 = r4.LIZ()
            r1 = r1 ^ r0
            if (r1 == 0) goto L20
        L19:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.getAppContext()
            com.minigame.merge.miniapp.game.health.util.HealthUtil.checkIsInOtherProcessVerified(r0)
        L20:
            com.byted.mgl.merge.base.api.internal.delegate.IDelegateIpc r0 = com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil.getIpcDelegate()
            com.bytedance.bdp.bdpbase.ipc.BdpIPC r1 = r0.getMainBdpIPC()
            java.lang.Class<com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider> r0 = com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider.class
            com.bytedance.bdp.bdpbase.ipc.IpcInterface r3 = r1.create(r0)
            com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider r3 = (com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider) r3
            com.bytedance.bdp.appbase.base.bdptask.BdpTask$TaskType r2 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.TaskType.IO
            Y.ARunnableS150S0200000_11 r1 = new Y.ARunnableS150S0200000_11
            r0 = 6
            r1.<init>(r4, r3, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.game.health.AntiAddictionMgr.onAppShow():void");
    }

    public final boolean LIZ() {
        if (invalid()) {
            return true;
        }
        if (this.d != null && this.d.size() >= 1) {
            try {
                C1798040wmV c1798040wmVValueAt = this.d.valueAt(0);
                this.d.removeAt(0);
                AppBrandLogger.i("Anti-Mgr", "checkPendingIntent: next intent");
                return !realDispatch(c1798040wmVValueAt);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant3", "chpen1int2", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        AppBrandLogger.d("Anti-Mgr", "checkPendingIntent: no pending intent");
        return true;
    }

    public void setupPolling() {
        long j = this.mAntiConfig.LIZ;
        long j2 = this.mAntiConfig.LIZJ;
        if (j > 0 && !invalid() && this.c != null) {
            long jRandom = (long) (Math.random() * j2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setupPolling: delay=");
            sb.append(jRandom);
            AppBrandLogger.d("Anti-Mgr", StringBuilderCache.release(sb));
            this.mTaskHelper.LIZ(this.c, jRandom, 1);
        }
    }

    public AntiAddictionMgr(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mRequestHelper = new C1798100wmb(bdpAppContext);
    }

    public void applyRealNameAuth(InterfaceC1797940wmL interfaceC1797940wmL) {
        LIZIZ(new C1798040wmV((byte) 6, new JSONObject(), interfaceC1797940wmL));
    }

    public final void LIZIZ(final C1798040wmV c1798040wmV) {
        if (invalid()) {
            HealthUtil.tryCallback(c1798040wmV.LIZJ);
        } else {
            C0J9U.LIZLLL(new Runnable() { // from class: X.0wmq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.realDispatch(c1798040wmV);
                }
            }, true);
        }
    }

    public void applyNoNetworkTip(CharSequence charSequence) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", String.valueOf(charSequence));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant3", "app1nonettip1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("Anti-Mgr", "put extra.msg exp");
        }
        LIZIZ(new C1798040wmV((byte) 5, jSONObject, null));
    }

    public void applyTeenTip(CharSequence charSequence) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", String.valueOf(charSequence));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant3", "app1teetip1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("Anti-Mgr", "put extra.msg exp");
        }
        LIZIZ(new C1798040wmV((byte) 7, jSONObject, null));
    }

    public void pollTiming(int i) {
        boolean z = true;
        if (!invalid() && this.c != null) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pollTiming: login?");
            if (i != 1) {
                z = false;
            }
            sb.append(z);
            objArr[0] = StringBuilderCache.release(sb);
            AppBrandLogger.d("Anti-Mgr", objArr);
            this.mTaskHelper.LIZ(this.c, 0L, i);
            return;
        }
        AppBrandLogger.w("Anti-Mgr", "pollTiming: invalid");
    }

    public void removeDialogFlag(byte b) {
        this.mDialogFlag = (byte) ((~b) & this.mDialogFlag);
        if (LIZ()) {
            C0J35 c0j35 = (C0J35) this.b;
            c0j35.LIZJ = ((GameInterruptService) c0j35.LIZ.getService(GameInterruptService.class)).remove(c0j35.LIZJ);
            LIZJ(true);
        }
    }

    public void addDialogFlag(byte b) {
        this.mDialogFlag = (byte) (this.mDialogFlag | b);
        C0J35 c0j35 = (C0J35) this.b;
        c0j35.getClass();
        c0j35.LIZJ = ((GameInterruptService) c0j35.LIZ.getService(GameInterruptService.class)).push(new AntiInterrupted(c0j35.LIZIZ, c0j35.LIZ), c0j35.LIZJ);
        int i = 0;
        LIZJ(false);
        if (b == 4) {
            i = 1;
        } else if (b == 2) {
            i = 2;
        }
        ((HealthUtil) getAppContext().getService(HealthUtil.class)).m("mp_anti_addiction_dialog", i, new JSONObject());
    }

    public void notifyOtherProcessVerified(long j) {
        byte b;
        if (!invalid() && (b = this.mDialogFlag) != 0 && 7 != b) {
            if (this.d != null && this.d.size() > 0) {
                final SparseArray sparseArray = new SparseArray();
                for (int i = 0; i < this.d.size(); i++) {
                    C1798040wmV c1798040wmVValueAt = this.d.valueAt(i);
                    if (c1798040wmVValueAt.LIZLLL <= j) {
                        sparseArray.put(c1798040wmVValueAt.LIZ, c1798040wmVValueAt);
                    }
                }
                if (sparseArray.size() > 0) {
                    for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                        this.d.remove(sparseArray.indexOfKey(i2));
                    }
                    C0J9U.LIZIZ(new Runnable() { // from class: X.0wmT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            while (sparseArray.size() > 0) {
                                C1798040wmV c1798040wmV = (C1798040wmV) sparseArray.valueAt(0);
                                sparseArray.removeAt(0);
                                if (c1798040wmV != null) {
                                    HealthUtil.tryCallback(c1798040wmV.LIZJ);
                                }
                            }
                        }
                    });
                }
            }
            if (this.mDialogHelper != null && this.mDialogHelper.LJIIIZ <= j) {
                this.mDialogHelper.LIZIZ();
                C1798100wmb c1798100wmb = this.mRequestHelper;
                synchronized (c1798100wmb) {
                    c1798100wmb.LIZIZ = Boolean.TRUE;
                }
            }
        }
    }

    public final void LIZJ(boolean z) {
        if (invalid()) {
            return;
        }
        boolean z2 = true;
        long j = 0;
        if (z) {
            if (!this.mIsBackground && this.mDialogFlag == 0) {
                this.e = TimeMeter.currentMillis();
                if (this.mGameCnt > 0) {
                    pollTiming(2);
                }
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateRender rendering submit?");
                if (this.mGameCnt <= 0) {
                    z2 = false;
                }
                sb.append(z2);
                objArr[0] = StringBuilderCache.release(sb);
                AppBrandLogger.d("Anti-Mgr", objArr);
                return;
            }
            return;
        }
        if (this.mIsBackground) {
            if (this.mDialogFlag != 0) {
                return;
            }
            long jNowDiff = TimeMeter.nowDiff(this.e);
            if (jNowDiff >= 0) {
                j = jNowDiff;
            }
            this.mGameCnt += j;
        } else if (this.mDialogFlag == 0) {
            return;
        } else {
            this.mGameCnt = 0L;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateRender paused gameCnt=");
        sb2.append(this.mGameCnt);
        AppBrandLogger.d("Anti-Mgr", StringBuilderCache.release(sb2));
    }

    public void queryVerifyInfo(final InterfaceC1797940wmL interfaceC1797940wmL) {
        if (invalid()) {
            if (interfaceC1797940wmL != null) {
                C0J9U.LIZLLL(new Runnable() { // from class: X.0wmp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1797940wmL.LIZ(-2, null);
                    }
                }, true);
                return;
            }
            return;
        }
        C1798100wmb c1798100wmb = this.mRequestHelper;
        c1798100wmb.getClass();
        int iLJ = C1798100wmb.LJ();
        String deviceId = HostAppInfoUtil.getInstance().getDeviceId();
        if (iLJ > 0 && !TextUtils.isEmpty(deviceId) && !"0".equalsIgnoreCase(deviceId) && !"null".equalsIgnoreCase(deviceId)) {
            StringBuilder sb = new StringBuilder("https://minigame.zijieapi.com/mgplatform/api/apps/realname/auth_host_cert_info?app_id=");
            sb.append(c1798100wmb.LIZLLL.getAppInfo().getAppId());
            sb.append("&aid=");
            sb.append(iLJ);
            sb.append("&device_id=");
            sb.append(deviceId);
            sb.append("&device_platform=");
            sb.append(HostAppInfoUtil.getInstance().getDevicePlatform());
            sb.append("&device_type=");
            sb.append(Build.MODEL);
            sb.append("&version_code=");
            sb.append(HostAppInfoUtil.getInstance().getVersionCode());
            sb.append("&os_version=");
            sb.append(HostAppInfoUtil.getInstance().getOsVersion());
            sb.append("&channel=");
            sb.append(HostAppInfoUtil.getInstance().getChannel());
            sb.append("&tma_jssdk_version=");
            sb.append(((JsRuntimeService) c1798100wmb.LIZLLL.getService(JsRuntimeService.class)).getBaseBundleVerString());
            sb.append("&sdk_version=16.0.2.1");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real name auth query params: ");
            sb2.append(sb.toString());
            BdpLogger.d("Anti-RequestHelper", StringBuilderCache.release(sb2));
            String str = ((UserInfoManager) c1798100wmb.LIZLLL.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
            HashMap map = new HashMap();
            map.put("x-tma-host-sessionid", str);
            String strStringBody = BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).postJson(c1798100wmb.LIZLLL, sb.toString(), BdpFromSource.merge, new JSONObject(), map).stringBody();
            if (TextUtils.isEmpty(strStringBody)) {
                interfaceC1797940wmL.LIZ(-2, null);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strStringBody);
                int iOptInt = jSONObject.optInt("errcode");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (iOptInt == 0 && jSONObjectOptJSONObject != null) {
                    interfaceC1797940wmL.LIZ(!jSONObjectOptJSONObject.optBoolean("is_verified", false) ? 1 : 0, null);
                    return;
                }
                BdpLogger.e("Anti-RequestHelper", "queryRealNameFromHost: error data");
                C482310Ip0.LJJI(c1798100wmb.LIZLLL, null, 1, null, null, null, true);
                interfaceC1797940wmL.LIZ(-2, null);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant4", "qrea1nafhos", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("queryRealNameFromHost: data not json");
                sb3.append(e);
                BdpLogger.e("Anti-RequestHelper", StringBuilderCache.release(sb3));
                C482310Ip0.LJJI(c1798100wmb.LIZLLL, null, 1, null, null, null, true);
                interfaceC1797940wmL.LIZ(-2, null);
                return;
            }
        }
        HealthUtil healthUtil = (HealthUtil) c1798100wmb.LIZLLL.getService(HealthUtil.class);
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("hostType", Integer.valueOf(iLJ));
        ((ArrayMap) c477550IhK.LIZIZ).put("did", deviceId);
        healthUtil.m("mp_anti_addiction_exception", 0, c477550IhK.LIZ());
        interfaceC1797940wmL.LIZ(-2, null);
    }

    public boolean realDispatch(final C1798040wmV c1798040wmV) {
        final FragmentActivity currentActivity = getCurrentActivity();
        if (currentActivity != null && !invalid()) {
            byte b = c1798040wmV.LIZ;
            byte b2 = this.mDialogFlag;
            if ((b & b2) != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realDispatch not idle: ");
                sb.append((int) this.mDialogFlag);
                AppBrandLogger.w("Anti-Mgr", StringBuilderCache.release(sb));
                HealthUtil.tryCallback(c1798040wmV.LIZJ, 4);
                return false;
            }
            if (!this.mIsBackground && b2 == 0) {
                if (1 != b || !this.mDialogHelper.LIZ.LIZIZ) {
                    ((HealthUtil) getAppContext().getService(HealthUtil.class)).resetCertAskShow();
                }
                byte b3 = c1798040wmV.LIZ;
                if (1 == b3) {
                    ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).fetchHostClientUserInfo(new InterfaceC487070Iwg() { // from class: X.0wmP
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:25:0x00cb  */
                        /* JADX WARN: Type inference failed for: r5v4, types: [X.0wlQ, X.0wmN] */
                        @Override // X.InterfaceC487070Iwg
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onFetched(final X.C0JJ3 r22) {
                            /*
                                Method dump skipped, instructions count: 339
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1797980wmP.onFetched(X.0JJ3):void");
                        }
                    });
                } else if (2 == b3) {
                    ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).fetchHostClientUserInfo(new InterfaceC487070Iwg() { // from class: X.0wmO
                        @Override // X.InterfaceC487070Iwg
                        public final void onFetched(final C0JJ3 c0jj3) {
                            CharSequence charSequenceLJIJJLI;
                            CharSequence charSequenceLJIJJLI2;
                            final CharSequence charSequenceLJIJJLI3;
                            if (this.LIZJ.invalid()) {
                                HealthUtil.tryCallback(c1798040wmV.LIZJ, 3);
                                return;
                            }
                            String strOptString = c1798040wmV.LIZIZ.optString("msg", "");
                            final boolean zOptBoolean = c1798040wmV.LIZIZ.optBoolean("g2v", false);
                            this.LIZJ.mDialogHelper.LJIIIZ = c1798040wmV.LIZLLL;
                            C1797990wmQ c1797990wmQ = this.LIZJ.mDialogHelper;
                            final FragmentActivity fragmentActivity = currentActivity;
                            final InterfaceC1797940wmL interfaceC1797940wmL = c1798040wmV.LIZJ;
                            final C1797930wmK c1797930wmK = c1797990wmQ.LIZLLL;
                            c1797930wmK.LIZ.LJIIJJI.addDialogFlag((byte) 2);
                            boolean z = true;
                            final boolean[] zArr = {false};
                            if (!c0jj3.LJFF || TextUtils.isEmpty(c0jj3.LJI)) {
                                z = false;
                            }
                            if (zOptBoolean) {
                                charSequenceLJIJJLI = C496360JRv.LJIJJLI(R.string.__res_0x7f11588e);
                                charSequenceLJIJJLI3 = C496360JRv.LJIJJLI(R.string.__res_0x7f11588c);
                                charSequenceLJIJJLI2 = C496360JRv.LJIJJLI(R.string.__res_0x7f115897);
                                ((HealthUtil) c1797930wmK.LIZ.LJIIJ.getService(HealthUtil.class)).mpCertGuideShow(z, "payment");
                            } else {
                                charSequenceLJIJJLI = C496360JRv.LJIJJLI(R.string.__res_0x7f11588f);
                                charSequenceLJIJJLI2 = C496360JRv.LJIJJLI(R.string.__res_0x7f11588d);
                                ((HealthUtil) c1797930wmK.LIZ.LJIIJ.getService(HealthUtil.class)).mpAdultDeal("payment", "");
                                charSequenceLJIJJLI3 = null;
                            }
                            final PromptDialog promptDialogNewInst = PromptDialog.newInst(charSequenceLJIJJLI, strOptString, charSequenceLJIJJLI3, charSequenceLJIJJLI2, (byte) 0);
                            promptDialogNewInst.clickLeft(new InterfaceC1797370wlQ() { // from class: X.0wmX
                                @Override // X.InterfaceC1797370wlQ
                                public final void LIZ(AbsDialog absDialog) {
                                    absDialog.dismissAllowingStateLoss();
                                }
                            });
                            promptDialogNewInst.clickRight(new InterfaceC1797370wlQ() { // from class: X.0wmM
                                @Override // X.InterfaceC1797370wlQ
                                public final void LIZ(AbsDialog absDialog) {
                                    if (!zOptBoolean) {
                                        absDialog.dismissAllowingStateLoss();
                                        return;
                                    }
                                    zArr[0] = true;
                                    ((HealthUtil) c1797930wmK.LIZ.LJIIJ.getService(HealthUtil.class)).mpCertGuideClick(c1797930wmK.LIZ.LIZ(absDialog, fragmentActivity, c0jj3, charSequenceLJIJJLI3, "payment", (byte) 2, interfaceC1797940wmL), "payment");
                                }
                            });
                            promptDialogNewInst.runOnDismiss(new InterfaceC1797360wlP() { // from class: X.0wmJ
                                @Override // X.InterfaceC1797360wlP
                                public final void onDismiss() {
                                    if (zArr[0]) {
                                        return;
                                    }
                                    try {
                                        HealthUtil.tryCallback(interfaceC1797940wmL);
                                    } finally {
                                        C1797990wmQ c1797990wmQ2 = c1797930wmK.LIZ;
                                        if (!c1797990wmQ2.LJIIL.sGameExited) {
                                            c1797990wmQ2.LJIIJJI.removeDialogFlag((byte) 2);
                                        }
                                    }
                                }
                            });
                            BdpPopupService bdpPopupService = (BdpPopupService) c1797930wmK.LIZ.LJIIJ.getService(BdpPopupService.class);
                            InterfaceC1797330wlM.LLLZZ.getClass();
                            bdpPopupService.submit(new C1797280wlH(promptDialogNewInst, fragmentActivity) { // from class: X.0wlU
                                @Override // X.C1797280wlH, X.InterfaceC1797330wlM
                                public final void onHide() {
                                    promptDialogNewInst.fadeOut();
                                }

                                @Override // X.C1797280wlH
                                public final void onDialogShow(boolean z2) {
                                    if (z2) {
                                        promptDialogNewInst.show(fragmentActivity);
                                    } else {
                                        promptDialogNewInst.fadeIn();
                                    }
                                }

                                {
                                    int i = C0JJS.LJ;
                                }
                            });
                            c1797990wmQ.LIZJ(promptDialogNewInst);
                        }
                    });
                } else if (5 == b3) {
                    String content = c1798040wmV.LIZIZ.optString("msg", "");
                    this.mDialogHelper.LJIIIZ = c1798040wmV.LIZLLL;
                    C1797990wmQ c1797990wmQ = this.mDialogHelper;
                    final C1798290wmu c1798290wmu = c1797990wmQ.LJI;
                    c1798290wmu.getClass();
                    Intrinsics.checkNotNullParameter(content, "content");
                    c1798290wmu.LIZ.LJIIJJI.addDialogFlag((byte) 5);
                    final PromptDialog promptDialogNewInst = PromptDialog.newInst("", content, C496360JRv.LJIJJLI(R.string.__res_0x7f115895), C496360JRv.LJIJJLI(R.string.__res_0x7f11580f), (byte) 0);
                    promptDialogNewInst.clickLeft(new InterfaceC1797370wlQ() { // from class: X.0wmG
                        @Override // X.InterfaceC1797370wlQ
                        public final void LIZ(AbsDialog absDialog) {
                            C1797990wmQ c1797990wmQ2 = c1798290wmu.LIZ;
                            c1797990wmQ2.LJIIL.exitMiniGame(c1797990wmQ2.LJIIJJI.getCurrentActivity());
                            absDialog.dismissAllowingStateLoss();
                        }
                    });
                    promptDialogNewInst.clickRight(new InterfaceC1797370wlQ() { // from class: X.0wmm
                        @Override // X.InterfaceC1797370wlQ
                        public final void LIZ(AbsDialog absDialog) {
                            if (NetUtil.isNetworkAvailable(c1798290wmu.LIZ.LJIIJ.getApplicationContext())) {
                                c1798290wmu.LIZ.LJIIJJI.pollTiming(1);
                                absDialog.dismissAllowingStateLoss();
                            }
                        }
                    });
                    promptDialogNewInst.runOnDismiss(new InterfaceC1797360wlP() { // from class: X.0wmH
                        @Override // X.InterfaceC1797360wlP
                        public final void onDismiss() {
                            C1797990wmQ c1797990wmQ2 = c1798290wmu.LIZ;
                            if (c1797990wmQ2.LJIIL.sGameExited) {
                                return;
                            }
                            c1797990wmQ2.LJIIJJI.removeDialogFlag((byte) 5);
                        }
                    });
                    BdpPopupService bdpPopupService = (BdpPopupService) c1798290wmu.LIZ.LJIIJ.getService(BdpPopupService.class);
                    InterfaceC1797330wlM.LLLZZ.getClass();
                    bdpPopupService.submit(new C1797280wlH(promptDialogNewInst, currentActivity) { // from class: X.0wlS
                        public final /* synthetic */ PromptDialog a;
                        public final /* synthetic */ FragmentActivity b;

                        @Override // X.C1797280wlH, X.InterfaceC1797330wlM
                        public final void onHide() {
                            this.a.fadeOut();
                        }

                        @Override // X.C1797280wlH
                        public final void onDialogShow(boolean z) {
                            if (z) {
                                this.a.show(this.b);
                            } else {
                                this.a.fadeIn();
                            }
                        }

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            int i = C0JJS.LJ;
                            this.a = promptDialogNewInst;
                            this.b = currentActivity;
                            Intrinsics.checkNotNullExpressionValue(promptDialogNewInst, "dialog");
                            super(promptDialogNewInst, currentActivity, i);
                        }
                    });
                    c1797990wmQ.LIZJ(promptDialogNewInst);
                } else if (6 == b3) {
                    C1797990wmQ c1797990wmQ2 = this.mDialogHelper;
                    final InterfaceC1797940wmL callback = c1798040wmV.LIZJ;
                    final AntiRealNameAuthDelegate antiRealNameAuthDelegate = c1797990wmQ2.LJII;
                    antiRealNameAuthDelegate.getClass();
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    PermissionInfoEntity.Builder builder = new PermissionInfoEntity.Builder();
                    builder.setPermissionKey("auth_real_name");
                    builder.setPermissionName(C496360JRv.LJIJJLI(R.string.__res_0x7f115879).toString());
                    builder.setPermissionSuffix(C496360JRv.LJIJJLI(R.string.__res_0x7f1157fc).toString());
                    AuthViewProperty authViewPropertyCreateAuthViewProperty$default = AuthorizeUIManager.createAuthViewProperty$default((AuthorizeUIManager) antiRealNameAuthDelegate.LIZIZ.getValue(), 9, CollectionsKt__CollectionsJVMKt.listOf(builder.build()), null, null, 12, null);
                    if (authViewPropertyCreateAuthViewProperty$default != null) {
                        authViewPropertyCreateAuthViewProperty$default.allowText = C496360JRv.LJIJJLI(R.string.__res_0x7f1157fb).toString();
                        antiRealNameAuthDelegate.LIZ.LJIIJJI.addDialogFlag((byte) 6);
                        BdpAuthEventHelper.INSTANCE.reportAuthAlertShow(antiRealNameAuthDelegate.LIZ.LJIIJ.getAppInfo(), "real_name");
                        ((AuthorizeUIManager) antiRealNameAuthDelegate.LIZIZ.getValue()).showAuthDialog(currentActivity, authViewPropertyCreateAuthViewProperty$default, new AppAuthResultListener() { // from class: com.minigame.merge.miniapp.game.health.ui.delegate.AntiRealNameAuthDelegate$showRealNameAuth$1$1
                            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                            public final void onError(String str) {
                                AppAuthResultListener.DefaultImpls.onError(this, str);
                            }

                            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                            public final void onDenied(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                                Intrinsics.checkNotNullParameter(resultList, "resultList");
                                callback.LIZ(2, null);
                                antiRealNameAuthDelegate.LIZ.LJIIJJI.removeDialogFlag((byte) 6);
                                BdpAuthEventHelper.INSTANCE.reportAuthFailResult(antiRealNameAuthDelegate.LIZ.LJIIJ.getAppInfo(), "real_name", "");
                            }

                            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                            public final void onGranted(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                                Intrinsics.checkNotNullParameter(resultList, "resultList");
                                BdpPool.runOnAsyncIfMain(new ALambdaS560S0200000_35(antiRealNameAuthDelegate, callback, 42));
                                antiRealNameAuthDelegate.LIZ.LJIIJJI.removeDialogFlag((byte) 6);
                                BdpAuthEventHelper.INSTANCE.reportAuthSuccessResult(antiRealNameAuthDelegate.LIZ.LJIIJ.getAppInfo(), "real_name");
                            }
                        });
                    }
                } else if (7 == b3) {
                    String content2 = c1798040wmV.LIZIZ.optString("msg", "");
                    this.mDialogHelper.LJIIIZ = c1798040wmV.LIZLLL;
                    C1797990wmQ c1797990wmQ3 = this.mDialogHelper;
                    final C1798080wmZ c1798080wmZ = c1797990wmQ3.LJIIIIZZ;
                    c1798080wmZ.getClass();
                    Intrinsics.checkNotNullParameter(content2, "content");
                    c1798080wmZ.LIZ.LJIIJJI.addDialogFlag((byte) 7);
                    final PromptDialog promptDialogNewInst2 = PromptDialog.newInst(C496360JRv.LJIJJLI(R.string.__res_0x7f115894), content2, null, C496360JRv.LJIJJLI(R.string.__res_0x7f115890), (byte) 0);
                    promptDialogNewInst2.clickRight(new InterfaceC1797370wlQ() { // from class: X.0wmE
                        @Override // X.InterfaceC1797370wlQ
                        public final void LIZ(AbsDialog absDialog) {
                            C1797990wmQ c1797990wmQ4 = c1798080wmZ.LIZ;
                            c1797990wmQ4.LJIIL.exitMiniGame(c1797990wmQ4.LJIIJJI.getCurrentActivity());
                            absDialog.dismissAllowingStateLoss();
                        }
                    });
                    promptDialogNewInst2.runOnDismiss(new InterfaceC1797360wlP() { // from class: X.0wmF
                        @Override // X.InterfaceC1797360wlP
                        public final void onDismiss() {
                            C1797990wmQ c1797990wmQ4 = c1798080wmZ.LIZ;
                            if (c1797990wmQ4.LJIIL.sGameExited) {
                                return;
                            }
                            c1797990wmQ4.LJIIJJI.removeDialogFlag((byte) 7);
                        }
                    });
                    BdpPopupService bdpPopupService2 = (BdpPopupService) c1798080wmZ.LIZ.LJIIJ.getService(BdpPopupService.class);
                    InterfaceC1797330wlM.LLLZZ.getClass();
                    bdpPopupService2.submit(new C1797280wlH(promptDialogNewInst2, currentActivity) { // from class: X.0wlR
                        public final /* synthetic */ AbsDialog a;
                        public final /* synthetic */ FragmentActivity b;

                        @Override // X.C1797280wlH, X.InterfaceC1797330wlM
                        public final void onHide() {
                            this.a.fadeOut();
                        }

                        @Override // X.C1797280wlH
                        public final void onDialogShow(boolean z) {
                            if (z) {
                                this.a.show(this.b);
                            } else {
                                this.a.fadeIn();
                            }
                        }

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            int i = C0JJS.LJIIIIZZ;
                            this.a = promptDialogNewInst2;
                            this.b = currentActivity;
                            super(promptDialogNewInst2, currentActivity, i);
                        }
                    });
                    ((HealthUtil) c1798080wmZ.LIZ.LJIIJ.getService(HealthUtil.class)).eventTeenMode(c1798080wmZ.LIZ.LJIIJ.getAppInfo().getAppId());
                    c1797990wmQ3.LIZJ(promptDialogNewInst2);
                } else {
                    String strOptString = c1798040wmV.LIZIZ.optString("msg", "");
                    String strOptString2 = c1798040wmV.LIZIZ.optString(MiPushCommandMessage.KEY_REASON, "");
                    this.mDialogHelper.LJIIIZ = c1798040wmV.LIZLLL;
                    C1797990wmQ c1797990wmQ4 = this.mDialogHelper;
                    final C1797860wmD c1797860wmD = c1797990wmQ4.LIZJ;
                    c1797860wmD.LIZ.LJIIJJI.addDialogFlag((byte) 4);
                    final PromptDialog promptDialogNewInst3 = PromptDialog.newInst(C496360JRv.LJIJJLI(R.string.__res_0x7f115894), strOptString, null, C496360JRv.LJIJJLI(R.string.__res_0x7f115890), (byte) 0);
                    promptDialogNewInst3.clickRight(new InterfaceC1797370wlQ() { // from class: X.0wmB
                        @Override // X.InterfaceC1797370wlQ
                        public final void LIZ(AbsDialog absDialog) {
                            C1797990wmQ c1797990wmQ5 = c1797860wmD.LIZ;
                            c1797990wmQ5.LJIIL.exitMiniGame(c1797990wmQ5.LJIIJJI.getCurrentActivity());
                            absDialog.dismissAllowingStateLoss();
                        }
                    });
                    promptDialogNewInst3.runOnDismiss(new InterfaceC1797360wlP() { // from class: X.0wmC
                        @Override // X.InterfaceC1797360wlP
                        public final void onDismiss() {
                            C1797990wmQ c1797990wmQ5 = c1797860wmD.LIZ;
                            if (c1797990wmQ5.LJIIL.sGameExited) {
                                return;
                            }
                            c1797990wmQ5.LJIIJJI.removeDialogFlag((byte) 4);
                        }
                    });
                    BdpPopupService bdpPopupService3 = (BdpPopupService) c1797860wmD.LIZ.LJIIJ.getService(BdpPopupService.class);
                    InterfaceC1797330wlM.LLLZZ.getClass();
                    bdpPopupService3.submit(new C1797280wlH(promptDialogNewInst3, currentActivity) { // from class: X.0wlV
                        @Override // X.C1797280wlH, X.InterfaceC1797330wlM
                        public final void onHide() {
                            promptDialogNewInst3.fadeOut();
                        }

                        @Override // X.C1797280wlH
                        public final void onDialogShow(boolean z) {
                            if (z) {
                                promptDialogNewInst3.show(currentActivity);
                            } else {
                                promptDialogNewInst3.fadeIn();
                            }
                        }

                        {
                            int i = C0JJS.LJ;
                        }
                    });
                    ((HealthUtil) c1797860wmD.LIZ.LJIIJ.getService(HealthUtil.class)).mpAdultDeal("duration", strOptString2);
                    c1797990wmQ4.LIZJ(promptDialogNewInst3);
                }
                AppBrandLogger.i("Anti-Mgr", "realDispatch: flag:" + ((int) c1798040wmV.LIZ) + ", extra:" + c1798040wmV.LIZIZ);
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("realDispatch pending: ");
            sb2.append((int) this.mDialogFlag);
            sb2.append(" , ");
            sb2.append(this.mIsBackground);
            AppBrandLogger.w("Anti-Mgr", StringBuilderCache.release(sb2));
            if (this.d != null) {
                this.d.put(c1798040wmV.LIZ, c1798040wmV);
            }
            return false;
        }
        AppBrandLogger.e("Anti-Mgr", "realDispatch: invalid");
        HealthUtil.tryCallback(c1798040wmV.LIZJ, 3);
        return false;
    }

    public void applyVerifyGuide(String str, InterfaceC1797940wmL interfaceC1797940wmL) {
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("from", str);
        LIZIZ(new C1798040wmV((byte) 1, c477550IhK.LIZ(), interfaceC1797940wmL));
    }

    public boolean onKeyboardChanged(boolean z, int i) {
        AbsCloseBtnDialog absCloseBtnDialog;
        if (invalid() || (absCloseBtnDialog = this.mDialogHelper.LIZIZ.LIZIZ) == null || !(absCloseBtnDialog instanceof VerifyInputDialog)) {
            return false;
        }
        return ((VerifyInputDialog) absCloseBtnDialog).onKeyboardChanged(z, i);
    }

    public void applyDeparture(CharSequence charSequence, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", String.valueOf(charSequence));
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant3", "app1dep4", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("Anti-Mgr", "put extra.msg exp");
        }
        LIZIZ(new C1798040wmV((byte) 4, jSONObject, null));
    }

    public void requestUserIdentityInfo(final String str, final InterfaceC1798350wn0 interfaceC1798350wn0) {
        if (this.mRequestHelper != null) {
            final C1798100wmb c1798100wmb = this.mRequestHelper;
            c1798100wmb.getClass();
            final int iLJ = C1798100wmb.LJ();
            if (!TextUtils.isEmpty(str) && iLJ > 0) {
                C0J9U.LJFF(new Runnable() { // from class: X.0wmd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SandboxJsonObject sandboxJsonObjectLIZIZ = c1798100wmb.LIZIZ();
                        sandboxJsonObjectLIZIZ.put("host_type", Integer.valueOf(iLJ));
                        sandboxJsonObjectLIZIZ.put("uid", str);
                        String strStringBody = BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).postJson(c1798100wmb.LIZLLL, "https://gms-api.bytedance.com/health/v2/get_identity_info_lite", BdpFromSource.merge, sandboxJsonObjectLIZIZ.toJson()).stringBody();
                        if (TextUtils.isEmpty(strStringBody)) {
                            AppBrandLogger.e("Anti-RequestHelper", "requestIdentifyInfo: empty response");
                            InterfaceC1798350wn0 interfaceC1798350wn02 = interfaceC1798350wn0;
                            if (interfaceC1798350wn02 != null) {
                                interfaceC1798350wn02.onResult(-1, null, null);
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject = new SandboxJsonObject(strStringBody).toJson().optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            AppBrandLogger.e("Anti-RequestHelper", "requestIdentifyInfo: empty data");
                            InterfaceC1798350wn0 interfaceC1798350wn03 = interfaceC1798350wn0;
                            if (interfaceC1798350wn03 != null) {
                                interfaceC1798350wn03.onResult(-1, null, null);
                                return;
                            }
                            return;
                        }
                        int iOptInt = jSONObjectOptJSONObject.optInt("certificate_code", -1);
                        String strOptString = jSONObjectOptJSONObject.optString("mask_name");
                        String strOptString2 = jSONObjectOptJSONObject.optString("mask_identity_number");
                        InterfaceC1798350wn0 interfaceC1798350wn04 = interfaceC1798350wn0;
                        if (interfaceC1798350wn04 != null) {
                            interfaceC1798350wn04.onResult(iOptInt, strOptString, strOptString2);
                        }
                    }
                }, ThreadPools.longIO(), true);
                return;
            } else {
                if (interfaceC1798350wn0 == null) {
                    return;
                }
                interfaceC1798350wn0.onResult(-1, null, null);
                return;
            }
        }
        if (interfaceC1798350wn0 != null) {
            interfaceC1798350wn0.onResult(-1, null, null);
        }
    }

    public void init(FragmentActivity fragmentActivity, C0J3Z c0j3z) {
        boolean z;
        if (!invalid()) {
            return;
        }
        getAppContext().getApplicationContext();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_ANTI_ADDICTION);
        getAppContext().getApplicationContext();
        this.a = new C1782830wNy(C485420Iu1.LIZLLL(GameSettings.BDP_ANTI_SPECIAL_CONFIG));
        this.mAntiConfig = new C1798200wml(jSONObjectLIZLLL);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("task_polling_period", this.mAntiConfig.LIZ / 1000);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant3", "in", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("Anti-Mgr", "get config error", e);
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder("init Period=");
        sb.append(this.mAntiConfig.LIZ);
        sb.append("ms, isCfg?");
        if (jSONObjectLIZLLL != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        objArr[0] = sb.toString();
        AppBrandLogger.i("Anti-Mgr", objArr);
        this.b = c0j3z;
        this.d = new SparseArray<>();
        this.mTaskHelper = new C1798330wmy();
        this.mDialogHelper = new C1797990wmQ(getAppContext());
        if (this.mAntiConfig.LIZ <= 0) {
            ((HealthUtil) getAppContext().getService(HealthUtil.class)).m("mp_anti_addiction_task", 0, jSONObject);
            return;
        }
        try {
            this.f = ((AwemeMainIpcProvider) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(AwemeMainIpcProvider.class)).skipRealNameAuth();
        } catch (IpcException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.gam.hea.ant3", "in", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("skipRealNameAuth ipc exception:");
            sb2.append(e2.getMessage());
            BdpLogger.e("Anti-Mgr", StringBuilderCache.release(sb2));
        }
        if (this.f) {
            return;
        }
        this.c = new C1798110wmc(this);
        this.mGameCnt = 0L;
        ((HealthUtil) getAppContext().getService(HealthUtil.class)).m("mp_anti_addiction_task", 1, jSONObject);
        BdpLogger.i("Anti-Mgr", "anti-addition started");
    }

    @Override // com.minigame.merge.miniapp.game.health.GameHealthService
    public JSONObject requestIsUserVerified(String str, String str2, String str3) {
        if (this.mRequestHelper != null) {
            return this.mRequestHelper.LJIIIIZZ(str, str2, str3, false);
        }
        return super.requestIsUserVerified(str, str2, str3);
    }

    @Override // com.minigame.merge.miniapp.game.health.GameHealthService
    public JSONObject requestIsUserVerifiedWithNameMask(String str, String str2, String str3) {
        if (this.mRequestHelper != null) {
            return this.mRequestHelper.LJIIIIZZ(str, str2, str3, true);
        }
        return super.requestIsUserVerifiedWithNameMask(str, str2, str3);
    }

    public void applyOverpayment(CharSequence charSequence, boolean z, InterfaceC1797940wmL interfaceC1797940wmL) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", String.valueOf(charSequence));
            jSONObject.put("g2v", z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant3", "app1ove5", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("Anti-Mgr", "put extra.msg & extra.g2v exp");
        }
        LIZIZ(new C1798040wmV((byte) 2, jSONObject, interfaceC1797940wmL));
    }

    public void submitGuardianConfirm(String str, String str2, String str3, String str4, final InterfaceC1798360wn1 interfaceC1798360wn1) {
        if (invalid()) {
            if (interfaceC1798360wn1 != null) {
                C0J9U.LIZLLL(new Runnable() { // from class: X.0wlv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C1797550wli) interfaceC1798360wn1).LIZ(3, null);
                    }
                }, true);
                return;
            }
            return;
        }
        C1798100wmb c1798100wmb = this.mRequestHelper;
        c1798100wmb.getClass();
        int iLJ = C1798100wmb.LJ();
        if (iLJ > 0 && !TextUtils.isEmpty(str)) {
            SandboxJsonObject sandboxJsonObjectLIZIZ = c1798100wmb.LIZIZ();
            String str5 = ((UserInfoManager) c1798100wmb.LIZLLL.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
            int iLJ2 = C1798100wmb.LJ();
            sandboxJsonObjectLIZIZ.put("session_id", str5);
            sandboxJsonObjectLIZIZ.put("aid", Integer.valueOf(iLJ2));
            String strStringBody = BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).postJson(c1798100wmb.LIZLLL, Uri.parse("https://minigame.zijieapi.com/mgplatform/api/apps/realname/guardianship").buildUpon().appendQueryParameter("triggerTNCEncode", ProfileManager.VERSION).build().toString(), BdpFromSource.merge, sandboxJsonObjectLIZIZ.toJson(), true).stringBody();
            if (TextUtils.isEmpty(strStringBody)) {
                c1798100wmb.LIZJ(-2, str4, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1158a2));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strStringBody);
                int iOptInt = jSONObject.optInt("errcode");
                if (iOptInt == 0) {
                    c1798100wmb.LIZLLL(jSONObject, str4, interfaceC1798360wn1);
                    C473650Ib2.LIZ(c1798100wmb.LIZLLL, str);
                    synchronized (c1798100wmb) {
                        c1798100wmb.LIZIZ = Boolean.TRUE;
                    }
                    return;
                }
                c1798100wmb.LJI(iOptInt, str4, interfaceC1798360wn1);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant4", "sub3gua2con13i", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("Anti-RequestHelper", "submitGuardianConfirmInfo: data not json", e);
                c1798100wmb.LIZJ(-1, str4, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1158a2));
                return;
            }
        }
        c1798100wmb.LIZJ(-3, str4, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1158a0));
        HealthUtil healthUtil = (HealthUtil) c1798100wmb.LIZLLL.getService(HealthUtil.class);
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("hostType", Integer.valueOf(iLJ));
        ((ArrayMap) c477550IhK.LIZIZ).put("uid", str);
        healthUtil.m("mp_anti_addiction_exception", 1, c477550IhK.LIZ());
    }

    public void submitVerifyInfo(String str, String str2, String str3, String str4, final InterfaceC1798360wn1 interfaceC1798360wn1, int i) {
        if (invalid()) {
            if (interfaceC1798360wn1 != null) {
                C0J9U.LIZLLL(new Runnable() { // from class: X.0wlu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C1797550wli) interfaceC1798360wn1).LIZ(3, null);
                    }
                }, true);
                return;
            }
            return;
        }
        C1798100wmb c1798100wmb = this.mRequestHelper;
        c1798100wmb.getClass();
        int iLJ = C1798100wmb.LJ();
        if (iLJ > 0 && !TextUtils.isEmpty(str)) {
            String str5 = ((UserInfoManager) c1798100wmb.LIZLLL.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
            SandboxJsonObject sandboxJsonObjectLIZIZ = c1798100wmb.LIZIZ();
            sandboxJsonObjectLIZIZ.put("aid", Integer.valueOf(iLJ));
            sandboxJsonObjectLIZIZ.put("type", Integer.valueOf(i));
            sandboxJsonObjectLIZIZ.put("session_id", str5);
            sandboxJsonObjectLIZIZ.put("identity_name", str2);
            sandboxJsonObjectLIZIZ.put("identity_code", str3);
            String strStringBody = BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).postJson(c1798100wmb.LIZLLL, Uri.parse("https://minigame.zijieapi.com/mgplatform/api/apps/realname/auth").buildUpon().appendQueryParameter("triggerTNCEncode", ProfileManager.VERSION).build().toString(), BdpFromSource.merge, sandboxJsonObjectLIZIZ.toJson(), true).stringBody();
            if (TextUtils.isEmpty(strStringBody)) {
                c1798100wmb.LIZJ(-2, str4, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1158a2));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strStringBody);
                int iOptInt = jSONObject.optInt("errcode");
                if (iOptInt == 0) {
                    c1798100wmb.LIZLLL(jSONObject, str4, interfaceC1798360wn1);
                    C473650Ib2.LIZ(c1798100wmb.LIZLLL, str);
                    synchronized (c1798100wmb) {
                        c1798100wmb.LIZIZ = Boolean.TRUE;
                    }
                    return;
                }
                c1798100wmb.LJI(iOptInt, str4, interfaceC1798360wn1);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant4", "sub3veri", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("Anti-RequestHelper", "submitVerifyInfo: data not json", e);
                c1798100wmb.LIZJ(-1, str4, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1158a2));
                return;
            }
        }
        c1798100wmb.LIZJ(-3, str4, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1158a0));
        HealthUtil healthUtil = (HealthUtil) c1798100wmb.LIZLLL.getService(HealthUtil.class);
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("hostType", Integer.valueOf(iLJ));
        ((ArrayMap) c477550IhK.LIZIZ).put("uid", str);
        healthUtil.m("mp_anti_addiction_exception", 1, c477550IhK.LIZ());
    }
}
