package com.ss.android.ugc.aweme.qrcode.presenter;

import X.C1868110ybW;
import X.C1882980yzV;
import X.C2360451HLk;
import X.C960810b08;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.qrcode.experiment.ScanJsbRefactorSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.io.Serializable;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes32.dex */
public final class PerceptionScanProxyFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int j = 0;
    public IPerceptionScanCallback c;
    public PerceptionScanStartParam d;
    public final String e;
    public boolean f;
    public int g;
    public Job h;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/presenter/PerceptionScanProxyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PerceptionScanProxyFragment";
    }

    public PerceptionScanProxyFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.e = string;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.c = null;
        EventBusWrapper.unregister(this);
        C2360451HLk.LIZIZ.LIZJ("PerceptionScanProxyFragment onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C2360451HLk.LIZIZ.LIZJ("PerceptionScanProxyFragment onPause");
        Job job = this.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.h = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerceptionScanProxyFragment onResume,isScanResultDeal=");
        sb.append(this.f);
        c2360451HLk.LIZJ(StringBuilderCache.release(sb));
        if (!this.f && this.g > 0) {
            Job job = this.h;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.h = null;
            this.h = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
        }
        this.g++;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPerceptionScanResultEvent(C960810b08 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zAreEqual = Intrinsics.areEqual(event.LIZIZ, this.e);
        C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerceptionScanProxyFragment onScanResultEvent, ");
        sb.append(event);
        sb.append(", match=");
        sb.append(zAreEqual);
        c2360451HLk.LIZJ(StringBuilderCache.release(sb));
        if (zAreEqual) {
            uV(event.LIZ);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanProxyFragment$onResume$1", f = "PerceptionScanProxyFragment.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanProxyFragment$onResume$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PerceptionScanProxyFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                C1868110ybW c1868110ybW = (C1868110ybW) ScanJsbRefactorSettings.LIZ.getValue();
                if (c1868110ybW == null) {
                    c1868110ybW = (C1868110ybW) ScanJsbRefactorSettings.LIZIZ.getValue();
                }
                long j = c1868110ybW.LIZ;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!PerceptionScanProxyFragment.this.f) {
                C2360451HLk.LIZIZ.LIZJ("PerceptionScanProxyFragment scan超时移除");
                PerceptionScanProxyFragment.this.uV("");
            }
            return Unit.INSTANCE;
        }
    }

    public final void uV(String str) {
        FragmentManager supportFragmentManager;
        C2360451HLk.LIZIZ.LIZJ("PerceptionScanProxyFragment removeSelf");
        this.f = true;
        if (!StringUtilsKt.isNonNullOrEmpty(str)) {
            Object value = ScanJsbRefactorSettings.LIZ.getValue();
            if (value == null) {
                value = ScanJsbRefactorSettings.LIZIZ.getValue();
            }
            value.getClass();
        }
        PerceptionScanResult perceptionScanResult = new PerceptionScanResult(str);
        IPerceptionScanCallback iPerceptionScanCallback = this.c;
        if (iPerceptionScanCallback != null) {
            iPerceptionScanCallback.onScanFinish(perceptionScanResult);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        PerceptionScanStartParam perceptionScanStartParam;
        boolean z;
        super.onCreate(bundle);
        C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerceptionScanProxyFragment onCreate,perceptionId=");
        sb.append(this.e);
        c2360451HLk.LIZJ(StringBuilderCache.release(sb));
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        Integer numValueOf = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("perception_scan_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof PerceptionScanStartParam) {
            perceptionScanStartParam = (PerceptionScanStartParam) serializable;
        } else {
            perceptionScanStartParam = null;
        }
        this.d = perceptionScanStartParam;
        if (perceptionScanStartParam != null) {
            numValueOf = Integer.valueOf(perceptionScanStartParam.getPageFrom());
        }
        boolean zLIZ = C1882980yzV.LIZ(String.valueOf(numValueOf));
        PerceptionScanStartParam perceptionScanStartParam2 = this.d;
        if (perceptionScanStartParam2 != null && perceptionScanStartParam2.getPageFrom() == 11) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        PerceptionScanStartParam perceptionScanStartParam3 = this.d;
        if (perceptionScanStartParam3 != null) {
            if (zLIZ && z2) {
                FragmentActivity activity = getActivity();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme://studio/create?enter_scan=1&shoot_way=reality&enter_scan_from=");
                sb2.append(perceptionScanStartParam3.getPageFrom());
                sb2.append("&enable_album=");
                sb2.append(true ^ perceptionScanStartParam3.getCameraOnly());
                sb2.append("&disable_scan_auto_jump=");
                sb2.append(perceptionScanStartParam3.getDisableAutoJump());
                sb2.append("&perception_scan_id=");
                sb2.append(this.e);
                sb2.append("&enable_back_main=false&avoid_login=");
                sb2.append(perceptionScanStartParam3.getAvoidLogin());
                sb2.append("&enter_from=");
                sb2.append(perceptionScanStartParam3.getEnterFrom());
                sb2.append("&landing_tab=");
                sb2.append(perceptionScanStartParam3.getLandingTab());
                SmartRouter.buildRoute(activity, StringBuilderCache.release(sb2)).open();
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/scan");
            smartRouteBuildRoute.withParam("finishAfterScan", perceptionScanStartParam3.getFinishAfterScan());
            smartRouteBuildRoute.withParam("scan_page_from", perceptionScanStartParam3.getPageFrom());
            smartRouteBuildRoute.withParam("camera_only", perceptionScanStartParam3.getCameraOnly());
            smartRouteBuildRoute.withParam("disable_scan_auto_jump", perceptionScanStartParam3.getDisableAutoJump());
            smartRouteBuildRoute.withParam("perception_scan_id", this.e);
            smartRouteBuildRoute.open();
        }
    }
}
