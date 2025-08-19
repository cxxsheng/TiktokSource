package com.bytedance.bdp.bdpbase.util;

import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes30.dex */
public class BdpActivityResultRequest {
    public static TransmitHandler LIZ;
    public Activity mActivity;

    public interface Callback {
        void onActivityResult(int i, int i2, Intent intent);
    }

    public BdpActivityResultRequest(Activity activity) {
        this.mActivity = activity;
    }

    public static class OnActivityResultFragment extends Fragment {
        public final AtomicBoolean a = new AtomicBoolean(false);
        public Intent b;
        public int c;
        public Callback d;

        public void com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
            com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResultForFragment(this, i, i2, intent);
        }

        @Override // android.app.Fragment
        public void onActivityResult(int i, int i2, Intent intent) {
            boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
            com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
            SceneContextTracker.pop(zPush);
        }

        @Override // android.app.Fragment
        public void onAttach(Activity activity) {
            boolean zPush = SceneContextTracker.push(this, "onAttach", "fragment");
            com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment_fork_by_sceneContext_onAttach(activity);
            SceneContextTracker.pop(zPush);
        }

        public void com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment_fork_by_sceneContext_onAttach(Activity activity) {
            super.onAttach(activity);
            Intent intent = this.b;
            if (intent != null) {
                try {
                    startActivityForResult(intent, this.c);
                    return;
                } catch (ActivityNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.bdp45", "com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment_fork_by_sceneContext_onAttach", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    Callback callback = this.d;
                    if (callback != null) {
                        callback.onActivityResult(this.c, Integer.MIN_VALUE, null);
                        return;
                    }
                    return;
                }
            }
            Activity activity2 = getActivity();
            if (activity2 != null) {
                activity2.getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
            }
        }

        public void com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment__onActivityResult$___twin___(int i, int i2, Intent intent) {
            Callback callback = this.d;
            if (callback != null) {
                callback.onActivityResult(i, i2, intent);
            }
            Activity activity = getActivity();
            if (activity != null) {
                activity.getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
            }
        }

        public static void com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResultForFragment(OnActivityResultFragment onActivityResultFragment, int i, int i2, Intent intent) {
            if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
                BackgroundStateDetectUtil.callOnActivityResult(onActivityResultFragment.getClass().getSimpleName());
            }
            onActivityResultFragment.com_bytedance_bdp_bdpbase_util_BdpActivityResultRequest$OnActivityResultFragment__onActivityResult$___twin___(i, i2, intent);
        }

        public void startForResult(Activity activity, Intent intent, int i, Callback callback) {
            if (this.a.getAndSet(true)) {
                return;
            }
            this.b = intent;
            this.c = i;
            this.d = callback;
            if (activity.isFinishing()) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, this.b, this.c);
                    return;
                } catch (ActivityNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.bdp45", "stfores", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    if (callback != null) {
                        callback.onActivityResult(i, Integer.MIN_VALUE, this.b);
                        return;
                    }
                    return;
                }
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity.getFragmentManager().beginTransaction(), 0, this).commitAllowingStateLoss();
        }
    }

    public void startForResult(Intent intent, Callback callback) {
        startForResult(intent, 32766, callback);
    }

    public void startForResult(final Intent intent, final int i, final Callback callback) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                new OnActivityResultFragment().startForResult(BdpActivityResultRequest.this.mActivity, intent, i, callback);
            }
        };
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            runnable.run();
            return;
        }
        synchronized (BdpActivityResultRequest.class) {
            if (LIZ == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BdpActivityResultRequest_startForResult_sUiThread");
                LIZ = transmitHandler;
            }
        }
        LIZ.post(runnable);
    }
}
