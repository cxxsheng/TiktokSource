package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.C19527511Li;
import X.C19820912a4;
import X.C19821212a7;
import X.InterfaceC19819212Zn;
import X.InterfaceC19821612aB;
import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.debug.DebugData;
import com.bytedance.ies.popviewmanager.debug.DebugReceiver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$startTrigger$1", f = "PopViewManagerDelegate.kt", i = {}, l = {996}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class PopViewManagerDelegate$startTrigger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C112J $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopViewManagerDelegate$startTrigger$1(C112J c112j, Continuation<? super PopViewManagerDelegate$startTrigger$1> continuation) {
        super(2, continuation);
        this.$context = c112j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopViewManagerDelegate$startTrigger$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DebugData debugData;
        final String versionName;
        boolean z;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        Context context = this.$context.LIZ;
        popViewManagerDelegate.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            CopyOnWriteArrayList<C19820912a4> copyOnWriteArrayList = PopViewManagerDelegate.LIZJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
            Iterator<C19820912a4> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().LIZ);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(C19821212a7.LIZ((InterfaceC19821612aB) it2.next()));
            }
            debugData = new DebugData();
            debugData.setAppName(DebugReceiver.Companion.LIZ(context));
            try {
                str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.deb.DebugReceiver$Companion", AwarenessInBean.VERSION_NAME, "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                str = null;
            }
            debugData.setVersionName(str);
            debugData.setPopViewRegistryInfo(arrayList2);
            debugData.setHasInfo(!arrayList2.isEmpty());
            PopViewManagerDelegate.LIZ.getClass();
            debugData.setGenerateDynamicDuration(PopViewManagerDelegate.LJJIFFI);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.popviewmanager.deb.DebugReceiver$Companion", "getPopViewInfo", "java/lang/Exception", ProfileManager.VERSION);
            debugData = null;
        }
        if (debugData != null && (versionName = debugData.getVersionName()) != null) {
            final Set<String> stringSet = KevaSpAopHook.getSharedPreferences(context, "pop_view_report_repo", 0).getStringSet("reported_versions_key", null);
            if (stringSet != null && stringSet.contains(versionName)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                PopViewManager.LIZ.getClass();
                InterfaceC19819212Zn interfaceC19819212Zn = PopViewManager.LIZIZ().LJIIIIZZ;
                if (interfaceC19819212Zn != null) {
                    interfaceC19819212Zn.uploadVersionData(debugData);
                }
                C19527511Li.LIZ(new Function0<String>() { // from class: com.bytedance.ies.popviewmanager.PopViewManagerDelegate$reportData$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("The data from ");
                        sb.append(stringSet);
                        sb.append(" has uploaded. New version data (");
                        sb.append(versionName);
                        sb.append(") is uploading.");
                        return StringBuilderCache.release(sb);
                    }
                });
                Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(versionName);
                if (stringSet != null) {
                    Iterator<T> it3 = stringSet.iterator();
                    while (it3.hasNext()) {
                        setMutableSetOf.add(it3.next());
                    }
                }
                KevaSpAopHook.getSharedPreferences(context, "pop_view_report_repo", 0).edit().putStringSet("reported_versions_key", setMutableSetOf).apply();
            }
        }
        return Unit.INSTANCE;
    }
}
