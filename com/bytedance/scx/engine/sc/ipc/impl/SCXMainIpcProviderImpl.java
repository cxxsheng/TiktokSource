package com.bytedance.scx.engine.sc.ipc.impl;

import X.C12S6;
import X.C12SD;
import X.C12SJ;
import X.C19802412Tb;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.constants.MsgBean;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXMgr;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider;
import com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider;
import com.bytedance.scx.engine.sc.unity.unity2021.SoftInputDialog;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class SCXMainIpcProviderImpl implements SCXMainIpcProvider {
    public final String LIZ = "SCXMainIpc";

    public static SCGameEngineProxy LIZ() {
        ISCXGameProxy iSCXGameProxyLIZIZ = SCXMgr.LIZ.LIZIZ("SC");
        if (iSCXGameProxyLIZIZ instanceof SCGameEngineProxy) {
            return (SCGameEngineProxy) iSCXGameProxyLIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider
    public void monitorTimeStatistics(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SCXMonitor.LIZJ(data);
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider
    public void monitorException(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C12SJ c12sj = SCXMonitor.LIZ;
        C12SJ c12sj2 = SCXMonitor.LIZ;
        if (c12sj2 != null) {
            c12sj2.LIZIZ(scene, str);
        }
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider
    public void onEventV3(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C12SJ c12sj = SCXMonitor.LIZ;
        if (((Boolean) SCXMonitor.LIZJ.getValue()).booleanValue()) {
            C12SJ c12sj2 = SCXMonitor.LIZ;
            if (c12sj2 != null) {
                c12sj2.LIZ(eventName, jSONObject);
                return;
            }
            return;
        }
        SCXMainIpcProvider sCXMainIpcProvider = (SCXMainIpcProvider) SCXMonitor.LIZIZ.getValue();
        if (sCXMainIpcProvider == null) {
            return;
        }
        sCXMainIpcProvider.onEventV3(eventName, jSONObject);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac A[PHI: r3
      0x00ac: PHI (r3v3 int) = (r3v1 int), (r3v5 int) binds: [B:30:0x00a0, B:32:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.scx.constants.MsgBean r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.scx.engine.sc.ipc.impl.SCXMainIpcProviderImpl.LIZIZ(com.bytedance.scx.constants.MsgBean, org.json.JSONObject):void");
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider
    public void dispatchMsg(MsgBean msg, JSONObject jSONObject, IpcBaseCallback<String> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            LIZIZ(msg, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.ip.im.SCXMainIpcProviderImpl", "dispatchMsg", "java/lang/Throwable", ProfileManager.VERSION);
            SCXMonitor.LIZIZ("handleMsgFromSubProcess", th);
        }
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(0, "", "");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider
    public Object invokeSoftMethod(String unionId, String methodName, String params) {
        C12SD c12sd;
        SCGameEngineProxy sCGameEngineProxyLIZ;
        C12SD c12sd2;
        SoftInputDialog softInputDialog;
        final C12SD c12sd3;
        final C12SD c12sd4;
        final C12SD c12sd5;
        final C12SD c12sd6;
        Intrinsics.checkNotNullParameter(unionId, "unionId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invokeSoftMethod, methodName-->");
        sb.append(methodName);
        sb.append(", params-->");
        sb.append(params);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        switch (methodName.hashCode()) {
            case -1843426658:
                if (methodName.equals("hideSoftInput")) {
                    SCGameEngineProxy sCGameEngineProxyLIZ2 = LIZ();
                    if (sCGameEngineProxyLIZ2 != null && (c12sd = sCGameEngineProxyLIZ2.LJI) != null) {
                        ScxPool.LIZIZ(new C12S6(c12sd));
                    }
                    return Unit.INSTANCE;
                }
                return null;
            case -1615110425:
                if (methodName.equals("getKeyboardLayout") && (sCGameEngineProxyLIZ = LIZ()) != null && (c12sd2 = sCGameEngineProxyLIZ.LJI) != null && (softInputDialog = c12sd2.LIZLLL) != null) {
                    return softInputDialog.getKeyboardLayout();
                }
                return null;
            case -892967148:
                if (methodName.equals("setCharacterLimit")) {
                    final int i = JSONObjectProtectorUtils.getInt(new JSONObject(params), "characterLimit");
                    SCGameEngineProxy sCGameEngineProxyLIZ3 = LIZ();
                    if (sCGameEngineProxyLIZ3 != null && (c12sd3 = sCGameEngineProxyLIZ3.LJI) != null) {
                        ScxPool.LIZIZ(new Runnable() { // from class: X.12SG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SoftInputDialog softInputDialog2 = c12sd3.LIZLLL;
                                if (softInputDialog2 != null) {
                                    softInputDialog2.setCharacterLimit(i);
                                }
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
                return null;
            case -736597196:
                if (methodName.equals("setHideInputField")) {
                    final boolean z = JSONObjectProtectorUtils.getBoolean(new JSONObject(params), "isInputFieldHidden");
                    SCGameEngineProxy sCGameEngineProxyLIZ4 = LIZ();
                    if (sCGameEngineProxyLIZ4 != null && (c12sd4 = sCGameEngineProxyLIZ4.LJI) != null) {
                        ScxPool.LIZIZ(new Runnable() { // from class: X.12SH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SoftInputDialog softInputDialog2 = c12sd4.LIZLLL;
                                if (softInputDialog2 != null) {
                                    softInputDialog2.setHideInputField(z);
                                }
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
                return null;
            case -176577718:
                if (methodName.equals("setSelection")) {
                    JSONObject jSONObject = new JSONObject(params);
                    final int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "start");
                    final int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "start");
                    SCGameEngineProxy sCGameEngineProxyLIZ5 = LIZ();
                    if (sCGameEngineProxyLIZ5 != null && (c12sd5 = sCGameEngineProxyLIZ5.LJI) != null) {
                        ScxPool.LIZIZ(new Runnable() { // from class: X.12SI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SoftInputDialog softInputDialog2 = c12sd5.LIZLLL;
                                if (softInputDialog2 != null) {
                                    softInputDialog2.setSelection(i2, i3);
                                }
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
                return null;
            case 1063288275:
                if (methodName.equals("setSoftInputStr")) {
                    final String string = JSONObjectProtectorUtils.getString(new JSONObject(params), "text");
                    SCGameEngineProxy sCGameEngineProxyLIZ6 = LIZ();
                    if (sCGameEngineProxyLIZ6 != null && (c12sd6 = sCGameEngineProxyLIZ6.LJI) != null) {
                        ScxPool.LIZIZ(new Runnable() { // from class: X.12SF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SoftInputDialog softInputDialog2 = c12sd6.LIZLLL;
                                if (softInputDialog2 != null && string != null) {
                                    Intrinsics.checkNotNull(softInputDialog2);
                                    softInputDialog2.setSoftInputStr(string);
                                }
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
                return null;
            case 1561120579:
                if (methodName.equals("showSoftInput")) {
                    JSONObject jSONObject2 = new JSONObject(params);
                    final String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "initialText");
                    final int i4 = JSONObjectProtectorUtils.getInt(jSONObject2, "type");
                    final boolean z2 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "correction");
                    final boolean z3 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "multiline");
                    final boolean z4 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "secure");
                    final boolean z5 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "alert");
                    final String strOptString = jSONObject2.optString("placeholder");
                    final int i5 = JSONObjectProtectorUtils.getInt(jSONObject2, "characterLimit");
                    final boolean z6 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "isInputFieldHidden");
                    final boolean z7 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "consumeOutsideTouches");
                    C19802412Tb.LIZ(this.LIZ, "showSoftInput");
                    ISCXGameProxy iSCXGameProxyLIZIZ = SCXMgr.LIZ.LIZIZ(unionId);
                    if (!(iSCXGameProxyLIZIZ instanceof SCGameEngineProxy)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("gameProxy:");
                        sb2.append(iSCXGameProxyLIZIZ);
                        sb2.append(" is not SCGameEngineProxy");
                        SCXMonitor.LIZ("showSoftInput", StringBuilderCache.release(sb2));
                    } else {
                        SCGameEngineProxy sCGameEngineProxy = (SCGameEngineProxy) iSCXGameProxyLIZIZ;
                        View viewLJI = sCGameEngineProxy.LJI(null);
                        if (viewLJI == null) {
                            SCXMonitor.LIZ("showSoftInput", "gameView null");
                        } else {
                            if (sCGameEngineProxy.LJI == null) {
                                Context context = viewLJI.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = sCGameEngineProxy.LJII;
                                Intrinsics.checkNotNull(sCXRenderProcessIpcProvider);
                                sCGameEngineProxy.LJI = new C12SD(context, viewLJI, sCXRenderProcessIpcProvider);
                            }
                            final C12SD c12sd7 = sCGameEngineProxy.LJI;
                            if (c12sd7 != null) {
                                ScxPool.LIZIZ(new Runnable() { // from class: X.12S7
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12SD c12sd8 = c12sd7;
                                        C12SD c12sd9 = c12sd7;
                                        c12sd8.LIZLLL = new SoftInputDialog(c12sd9.LIZ, c12sd9.LJ, string2, i4, z2, z3, z4, z5, strOptString, i5, z6, z7);
                                        final C12SD c12sd10 = c12sd7;
                                        SoftInputDialog softInputDialog2 = c12sd10.LIZLLL;
                                        if (softInputDialog2 != null) {
                                            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(softInputDialog2, new DialogInterface.OnCancelListener() { // from class: X.12SE
                                                @Override // android.content.DialogInterface.OnCancelListener
                                                public final void onCancel(DialogInterface dialogInterface) {
                                                    c12sd10.LIZJ.nativeSoftInputLostFocus();
                                                    c12sd10.LIZJ.reportSoftInputStr(null, 1, false);
                                                }
                                            });
                                        }
                                        SoftInputDialog softInputDialog3 = c12sd7.LIZLLL;
                                        if (softInputDialog3 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(softInputDialog3);
                                        }
                                        c12sd7.LIZJ.nativeReportKeyboardConfigChanged();
                                    }
                                });
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                return null;
            default:
                return null;
        }
    }
}
