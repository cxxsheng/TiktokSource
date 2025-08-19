package com.bytedance.gamecp.cloudgame_impl.dialog;

import X.C0X5B;
import X.C1261570ipE;
import X.C12BW;
import X.C19596811f1;
import X.C197347123a;
import X.C1EWE;
import X.C818860VxZ;
import X.C846990X4k;
import X.C847000X4l;
import X.C847020X4n;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.activity.CGMidShellActivity;
import com.bytedance.gamecp.cloudgame_impl.activity.CGMidShellCMD;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public abstract class CGBaseLifecycleDialog extends Dialog implements C12BW, ByteXGenericLifecycleObserver {
    public static final Companion Companion = new Companion();
    public final /* synthetic */ C0X5B $$delegate_0;
    public final Context ctx;

    @Override // X.C12BW
    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.autoDispose(disposable);
    }

    public void com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog__onStop$___twin___() {
        super.onStop();
    }

    public void dispose() {
        this.$$delegate_0.LIZ();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onPageResume() {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onPageResume();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Context getCtx() {
        return this.ctx;
    }

    private final void initDialog() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context = this.ctx;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context = this.ctx;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        dispose();
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.di.cgb1", "dis", "java/lang/Exception", ProfileManager.VERSION);
            C1EWE.LIZIZ(6, "error", String.valueOf(e.getMessage()));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CGBaseLifecycleDialog cGBaseLifecycleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cGBaseLifecycleDialog, false);
        }
        cGBaseLifecycleDialog.com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog__hide$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CGBaseLifecycleDialog cGBaseLifecycleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cGBaseLifecycleDialog, true);
        }
        cGBaseLifecycleDialog.com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog__onStart$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CGBaseLifecycleDialog cGBaseLifecycleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cGBaseLifecycleDialog, false);
        }
        cGBaseLifecycleDialog.com_bytedance_gamecp_cloudgame_impl_dialog_CGBaseLifecycleDialog__onStop$___twin___();
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        C0X5B c0x5b = this.$$delegate_0;
        c0x5b.getClass();
        c0x5b.a.remove(d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CGBaseLifecycleDialog(Context ctx, int i) {
        super(ctx, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.$$delegate_0 = new C0X5B();
        this.ctx = ctx;
        initDialog();
    }

    public static final class Companion {
        public static void LIZ(Context ctx, CGMidShellCMD cmd, Function1 block) {
            Pair pair;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(cmd, "cmd");
            Intrinsics.checkNotNullParameter(block, "block");
            Activity activityLIZIZ = C19596811f1.LIZIZ();
            if (activityLIZIZ != null && (activityLIZIZ instanceof CGMidShellActivity)) {
                block.invoke(activityLIZIZ);
                return;
            }
            String simpleName = Reflection.getOrCreateKotlinClass(ctx.getClass()).getSimpleName();
            C846990X4k c846990X4k = C846990X4k.LIZ;
            C847020X4n value = c846990X4k.getValue();
            List<String> listLIZJ = value.LIZJ();
            List<String> listLIZIZ = value.LIZIZ();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(simpleName);
            boolean zContains = CollectionsKt___CollectionsKt.contains(listLIZJ, simpleName);
            Activity activity = null;
            if (zContains) {
                pair = TuplesKt.to(ctx, Boolean.TRUE);
            } else if (CollectionsKt___CollectionsKt.contains(listLIZIZ, simpleName)) {
                Activity previousActivity = HostProxy.getHostService().getHostAppService().getPreviousActivity();
                if ((previousActivity instanceof Context) && previousActivity != null) {
                    listMutableListOf.add(Reflection.getOrCreateKotlinClass(previousActivity.getClass()).getSimpleName());
                    if (previousActivity.isFinishing() && previousActivity.isDestroyed()) {
                        pair = TuplesKt.to(previousActivity, Boolean.TRUE);
                    } else {
                        Iterator<T> it = c846990X4k.getValue().LIZLLL().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next(), listMutableListOf)) {
                                    pair = TuplesKt.to(previousActivity, Boolean.TRUE);
                                    break;
                                }
                            } else {
                                pair = TuplesKt.to(previousActivity, Boolean.FALSE);
                                break;
                            }
                        }
                    }
                } else {
                    pair = TuplesKt.to(ctx, Boolean.TRUE);
                }
            } else {
                pair = TuplesKt.to(ctx, Boolean.FALSE);
            }
            Context context = (Context) pair.getFirst();
            boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has session current ");
            sb.append(ctx.getClass().getSimpleName());
            sb.append(" final: ");
            sb.append(context.getClass().getSimpleName());
            sb.append(" 需要跳壳: ");
            sb.append(zBooleanValue);
            C197347123a.LIZJ(StringBuilderCache.release(sb));
            if (zBooleanValue || (activity != null && (activity.isFinishing() || activity.isDestroyed()))) {
                C847000X4l c847000X4l = CGMidShellActivity.c;
                ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(block, 87);
                final ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(cmd, 66);
                synchronized (c847000X4l) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(cmd);
                    sb2.append('_');
                    sb2.append(jCurrentTimeMillis);
                    final String strRelease = StringBuilderCache.release(sb2);
                    Runnable runnable = new Runnable() { // from class: X.0X4m
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CGMidShellActivity.e.remove(strRelease);
                            aLambdaS851S0100000_20.invoke();
                        }
                    };
                    CGMidShellActivity.e.put(strRelease, TuplesKt.to(aLambdaS888S0100000_4, runnable));
                    CGMidShellActivity.d.postDelayed(runnable, 1000L);
                    Intent intent = new Intent(ctx, (Class<?>) CGMidShellActivity.class);
                    intent.putExtra("key_cmd_seq", strRelease);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ctx, intent);
                }
                return;
            }
            block.invoke(context);
        }
    }
}
