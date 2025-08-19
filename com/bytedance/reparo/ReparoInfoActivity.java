package com.bytedance.reparo;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1G72;
import X.C1G78;
import X.C1G7A;
import X.C1G7C;
import X.C1G7F;
import X.C21750419xb;
import X.InterfaceC21750219xZ;
import Y.ACListenerS258S0000000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes41.dex */
public class ReparoInfoActivity extends Activity implements InterfaceC21750219xZ {
    public C21750419xb a;
    public final ArrayList<C1G7F> b = new ArrayList<>();
    public final TransmitHandler c;

    @Override // X.InterfaceC21750219xZ
    public final void onChanged() {
        this.c.post(new Runnable() { // from class: X.19xW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<C1G7C, C1G7F> mapLIZLLL = C1G78.LIZIZ().LIZLLL();
                this.a.b.clear();
                this.a.b.addAll(((ConcurrentHashMap) mapLIZLLL).values());
                notifyDataSetChanged();
            }
        });
    }

    public ReparoInfoActivity() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ReparoInfoActivity_<init>_mHandler");
        this.c = transmitHandler;
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1G7A c1g7aLIZ = C1G7A.LIZ();
        if (c1g7aLIZ.LJFF && c1g7aLIZ.LIZIZ.f) {
            C1G78 c1g78LIZIZ = C1G78.LIZIZ();
            c1g78LIZIZ.LIZ();
            C1G72 c1g72 = c1g78LIZIZ.LIZLLL;
            List<InterfaceC21750219xZ> list = c1g72.LJI;
            if (list != null && ((ArrayList) list).contains(this)) {
                ((ArrayList) c1g72.LJI).remove(this);
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.reparo.ReparoInfoActivity", "com_bytedance_reparo_ReparoInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.reparo.ReparoInfoActivity", "com_bytedance_reparo_ReparoInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.19xb, android.widget.ListAdapter] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.ReparoInfoActivity", "INVOKESPECIAL_com_bytedance_reparo_ReparoInfoActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2cda);
        C1G7A c1g7aLIZ = C1G7A.LIZ();
        if (c1g7aLIZ.LJFF && c1g7aLIZ.LIZIZ.f) {
            Map<C1G7C, C1G7F> mapLIZLLL = C1G78.LIZIZ().LIZLLL();
            C1G78.LIZIZ().LJ(this);
            this.b.clear();
            this.b.addAll(((ConcurrentHashMap) mapLIZLLL).values());
            ListView listView = (ListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.vzw);
            ?? r0 = new BaseAdapter() { // from class: X.19xb
                @Override // android.widget.Adapter
                public final long getItemId(int i) {
                    return i;
                }

                @Override // android.widget.Adapter
                public final int getCount() {
                    return this.a.b.size();
                }

                @Override // android.widget.Adapter
                public final Object getItem(int i) {
                    return this.a.b.get(i);
                }

                @Override // android.widget.Adapter
                public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
                    C21750319xa c21750319xa;
                    String absolutePath;
                    if (view != null) {
                        c21750319xa = (C21750319xa) view.getTag();
                    } else {
                        view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a.getLayoutInflater(), R.layout.__res_0x7f0d2cdb, viewGroup, false);
                        c21750319xa = new C21750319xa();
                        view.setTag(c21750319xa);
                        c21750319xa.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vzx);
                        c21750319xa.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vzz);
                        c21750319xa.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vzy);
                    }
                    C1G7C c1g7c = this.a.b.get(i).LIZJ;
                    c21750319xa.LIZ.setText(c1g7c.LJIIIZ);
                    c21750319xa.LIZIZ.setText(c1g7c.LJIIIIZZ);
                    TextView textView = c21750319xa.LIZJ;
                    File file = c1g7c.LIZ;
                    if (file == null) {
                        absolutePath = "";
                    } else {
                        absolutePath = file.getAbsolutePath();
                    }
                    textView.setText(absolutePath);
                    return view;
                }
            };
            this.a = r0;
            listView.setAdapter((ListAdapter) r0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.vzu), new ACListenerS258S0000000_2(5));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.vzs), new View.OnClickListener() { // from class: X.19xX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC21750019xX.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC21750019xX viewOnClickListenerC21750019xX, View view) {
                    String simpleName;
                    viewOnClickListenerC21750019xX.getClass();
                    C1G73 c1g73 = C1G7A.LIZ().LIZIZ;
                    if (c1g73.f) {
                        C21750119xY c21750119xY = c1g73.c;
                        c21750119xY.getClass();
                        C0HT2.LIZJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c21750119xY.LIZ), "reparo-root"));
                        C1G78 c1g78LIZIZ = C1G78.LIZIZ();
                        if (c1g78LIZIZ.LIZJ) {
                            c1g78LIZIZ.LIZLLL.LIZ(true);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC21750019xX.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.reparo.ReparoInfoActivity$2", "com_bytedance_reparo_ReparoInfoActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.vzt).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.vzv).setVisibility(8);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
