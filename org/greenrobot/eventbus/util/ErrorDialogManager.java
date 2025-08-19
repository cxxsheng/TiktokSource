package org.greenrobot.eventbus.util;

import android.app.Activity;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes38.dex */
public class ErrorDialogManager {
    public static ErrorDialogFragmentFactory<?> factory;

    public static class HoneycombManagerFragment extends Fragment {
        public Bundle argumentsForErrorDialog;
        public EventBus eventBus;
        public Object executionScope;
        public boolean finishAfterDialog;

        @Override // android.app.Fragment
        public void onPause() {
            boolean zPush = SceneContextTracker.push(this, "onPause", "fragment");
            org_greenrobot_eventbus_util_ErrorDialogManager$HoneycombManagerFragment_fork_by_sceneContext_onPause();
            SceneContextTracker.pop(zPush);
        }

        @Override // android.app.Fragment
        public void onResume() {
            boolean zPush = SceneContextTracker.push(this, "onResume", "fragment");
            org_greenrobot_eventbus_util_ErrorDialogManager$HoneycombManagerFragment_fork_by_sceneContext_onResume();
            SceneContextTracker.pop(zPush);
        }

        public void org_greenrobot_eventbus_util_ErrorDialogManager$HoneycombManagerFragment_fork_by_sceneContext_onPause() {
            this.eventBus.unregister(this);
            super.onPause();
        }

        public void org_greenrobot_eventbus_util_ErrorDialogManager$HoneycombManagerFragment_fork_by_sceneContext_onResume() {
            super.onResume();
            EventBus eventBus = ErrorDialogManager.factory.config.getEventBus();
            this.eventBus = eventBus;
            eventBus.register(this);
        }

        public void onEventMainThread(ThrowableFailureEvent throwableFailureEvent) {
            if (!ErrorDialogManager.isInExecutionScope(this.executionScope, throwableFailureEvent)) {
                return;
            }
            ErrorDialogManager.checkLogException(throwableFailureEvent);
            FragmentManager fragmentManager = getFragmentManager();
            fragmentManager.executePendingTransactions();
            DialogFragment dialogFragment = (DialogFragment) fragmentManager.findFragmentByTag("de.greenrobot.eventbus.error_dialog");
            if (dialogFragment != null) {
                dialogFragment.dismiss();
            }
            DialogFragment dialogFragment2 = (DialogFragment) ErrorDialogManager.factory.prepareErrorFragment(throwableFailureEvent, this.finishAfterDialog, this.argumentsForErrorDialog);
            if (dialogFragment2 != null) {
                dialogFragment2.show(fragmentManager, "de.greenrobot.eventbus.error_dialog");
            }
        }

        public static void attachTo(Activity activity, Object obj, boolean z, Bundle bundle) {
            FragmentManager fragmentManager = activity.getFragmentManager();
            HoneycombManagerFragment honeycombManagerFragment = (HoneycombManagerFragment) fragmentManager.findFragmentByTag("de.greenrobot.eventbus.error_dialog_manager");
            if (honeycombManagerFragment == null) {
                honeycombManagerFragment = new HoneycombManagerFragment();
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), honeycombManagerFragment, "de.greenrobot.eventbus.error_dialog_manager").commit();
                fragmentManager.executePendingTransactions();
            }
            honeycombManagerFragment.finishAfterDialog = z;
            honeycombManagerFragment.argumentsForErrorDialog = bundle;
            honeycombManagerFragment.executionScope = obj;
        }
    }

    public static class SupportManagerFragment extends androidx.fragment.app.Fragment {
        public Bundle argumentsForErrorDialog;
        public EventBus eventBus;
        public Object executionScope;
        public boolean finishAfterDialog;
        public boolean skipRegisterOnNextResume;

        @Override // androidx.fragment.app.Fragment
        public void onPause() throws NoSuchMethodException, SecurityException {
            this.eventBus.unregister(this);
            super.onPause();
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() throws NoSuchMethodException, SecurityException {
            super.onResume();
            if (this.skipRegisterOnNextResume) {
                this.skipRegisterOnNextResume = false;
                return;
            }
            EventBus eventBus = ErrorDialogManager.factory.config.getEventBus();
            this.eventBus = eventBus;
            eventBus.register(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            EventBus eventBus = ErrorDialogManager.factory.config.getEventBus();
            this.eventBus = eventBus;
            eventBus.register(this);
            this.skipRegisterOnNextResume = true;
        }

        public void onEventMainThread(ThrowableFailureEvent throwableFailureEvent) {
            if (!ErrorDialogManager.isInExecutionScope(this.executionScope, throwableFailureEvent)) {
                return;
            }
            ErrorDialogManager.checkLogException(throwableFailureEvent);
            androidx.fragment.app.FragmentManager fragmentManager = getFragmentManager();
            fragmentManager.executePendingTransactions();
            androidx.fragment.app.DialogFragment dialogFragment = (androidx.fragment.app.DialogFragment) fragmentManager.findFragmentByTag("de.greenrobot.eventbus.error_dialog");
            if (dialogFragment != null) {
                dialogFragment.dismiss();
            }
            androidx.fragment.app.DialogFragment dialogFragment2 = (androidx.fragment.app.DialogFragment) ErrorDialogManager.factory.prepareErrorFragment(throwableFailureEvent, this.finishAfterDialog, this.argumentsForErrorDialog);
            if (dialogFragment2 != null) {
                dialogFragment2.show(fragmentManager, "de.greenrobot.eventbus.error_dialog");
            }
        }

        public static void attachTo(Activity activity, Object obj, boolean z, Bundle bundle) {
            androidx.fragment.app.FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            SupportManagerFragment supportManagerFragment = (SupportManagerFragment) supportFragmentManager.findFragmentByTag("de.greenrobot.eventbus.error_dialog_manager");
            if (supportManagerFragment == null) {
                supportManagerFragment = new SupportManagerFragment();
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(supportManagerFragment, "de.greenrobot.eventbus.error_dialog_manager");
                fragmentTransactionBeginTransaction.commit();
                supportFragmentManager.executePendingTransactions();
            }
            supportManagerFragment.finishAfterDialog = z;
            supportManagerFragment.argumentsForErrorDialog = bundle;
            supportManagerFragment.executionScope = obj;
        }
    }

    public static void attachTo(Activity activity) {
        attachTo(activity, false, null);
    }

    public static void checkLogException(ThrowableFailureEvent throwableFailureEvent) {
        ErrorDialogConfig errorDialogConfig = factory.config;
        if (errorDialogConfig.logExceptions && errorDialogConfig.tagForLoggingExceptions == null) {
            String str = EventBus.TAG;
        }
    }

    public static boolean isSupportActivity(Activity activity) {
        String name;
        Class<?> superclass = activity.getClass();
        do {
            superclass = superclass.getSuperclass();
            if (superclass != null) {
                name = superclass.getName();
                if (name.equals("androidx.fragment.app.FragmentActivity")) {
                    return true;
                }
                if (name.startsWith("com.actionbarsherlock.app") && (name.endsWith(".SherlockActivity") || name.endsWith(".SherlockListActivity") || name.endsWith(".SherlockPreferenceActivity"))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Please use SherlockFragmentActivity. Illegal activity: ");
                    sb.append(name);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Illegal activity type: ");
                sb2.append(activity.getClass());
                throw new RuntimeException(StringBuilderCache.release(sb2));
            }
        } while (!name.equals("android.app.Activity"));
        return false;
    }

    public static boolean isInExecutionScope(Object obj, ThrowableFailureEvent throwableFailureEvent) {
        Object executionScope;
        if (throwableFailureEvent != null && (executionScope = throwableFailureEvent.getExecutionScope()) != null && !executionScope.equals(obj)) {
            return false;
        }
        return true;
    }

    public static void attachTo(Activity activity, boolean z) {
        attachTo(activity, z, null);
    }

    public static void attachTo(Activity activity, boolean z, Bundle bundle) {
        attachTo(activity, activity.getClass(), z, bundle);
    }

    public static void attachTo(Activity activity, Object obj, boolean z, Bundle bundle) {
        if (factory != null) {
            if (isSupportActivity(activity)) {
                SupportManagerFragment.attachTo(activity, obj, z, bundle);
                return;
            } else {
                HoneycombManagerFragment.attachTo(activity, obj, z, bundle);
                return;
            }
        }
        throw new RuntimeException("You must set the static factory field to configure error dialogs for your app.");
    }
}
