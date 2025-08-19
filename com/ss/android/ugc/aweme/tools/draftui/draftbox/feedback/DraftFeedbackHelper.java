package com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback;

import O.O;
import X.C0MDO;
import X.C0TV9;
import X.C1883160yzn;
import X.C1DRD;
import X.C427520Gip;
import X.C427530Giq;
import X.C765500Tth;
import X.InterfaceC679930Qey;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS535S0100000_6;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class DraftFeedbackHelper {
    public static final String LIZ;
    public static Job LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    public static final class NetworkNotAvailableException extends RuntimeException {
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(C765500Tth.LIZ());
        sb.append("://feedback_input");
        LIZ = StringBuilderCache.release(sb);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(696));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(695));
    }

    public static final class PackageException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageException(Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    public static void LIZ(Throwable th) {
        int i;
        String strLIZ;
        int i2;
        String str;
        String strC = null;
        if (th != null) {
            DraftMonitorLog.LIZIZ(O.C("[Feedback] error! ", C0TV9.LIZ(th)));
            if (th instanceof TimeoutException) {
                str = "timeout";
                i = -1;
            } else if (th instanceof CancellationException) {
                str = "canceled";
                i = -2;
            } else if (th instanceof NetworkNotAvailableException) {
                str = "no network";
                i = -3;
            } else {
                if (th instanceof PackageException) {
                    String strC2 = O.C("package failed: ", th.getMessage());
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        strC = C0TV9.LIZ(cause);
                    }
                    i = -4;
                    strLIZ = strC;
                    strC = strC2;
                } else {
                    strC = O.C("upload failed: ", th.getMessage());
                    strLIZ = C0TV9.LIZ(th);
                    i = -5;
                }
                i2 = 1;
            }
            strLIZ = null;
            strC = str;
            i2 = 1;
        } else {
            i = 0;
            strLIZ = null;
            i2 = 0;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i);
            jSONObject.put("errorDesc", strC);
            jSONObject.put("errorDomain", strLIZ);
            TerminalMonitor.monitorStatusRate("upload_draft", i2, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dra.dra4.fee2.dra69", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @JvmStatic
    public static final void LIZJ(FragmentActivity fragmentActivity, Set<? extends BriefAwemeDraft> drafts) {
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        HashSet hashSet = (HashSet) drafts;
        CreativeMonitorExperiment.LJII("click_draft_feedback", new ALambdaS24S0001000_9(hashSet.size(), 8));
        if (!hashSet.isEmpty() && fragmentActivity != null) {
            int size = hashSet.size();
            SettingsManager settingsManager = SettingsManager.getInstance();
            C427530Giq c427530Giq = C427520Gip.LIZ;
            C427530Giq c427530Giq2 = (C427530Giq) settingsManager.getValueSafely("creative_enable_drafts_feedback", C427530Giq.class, c427530Giq);
            if (c427530Giq2 == null) {
                c427530Giq2 = new C427530Giq();
            }
            if (size > c427530Giq2.LIZ()) {
                Object[] objArr = new Object[1];
                C427530Giq c427530Giq3 = (C427530Giq) SettingsManager.getInstance().getValueSafely("creative_enable_drafts_feedback", C427530Giq.class, c427530Giq);
                if (c427530Giq3 == null) {
                    c427530Giq3 = new C427530Giq();
                }
                objArr[0] = Integer.valueOf(c427530Giq3.LIZ());
                CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11202f, objArr));
                return;
            }
            CreativeMonitorExperiment.LJII("draft_feedback_popup_show", new ALambdaS24S0001000_9(hashSet.size(), 9));
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = fragmentActivity.getString(R.string.__res_0x7f118bbc);
            c1drd.LIZ.LIZ = fragmentActivity.getString(R.string.__res_0x7f112031);
            c1drd.LIZ(fragmentActivity.getString(R.string.__res_0x7f110cca), new ACListenerS535S0100000_6(hashSet, 85));
            c1drd.LIZIZ(fragmentActivity.getString(R.string.__res_0x7f110390), new ACListenerS242S0200000_6(fragmentActivity, hashSet, 31));
            CreativeStyleDialogFactory.LIZ(fragmentActivity, 1503, c1drd).show();
        }
    }

    public static void LIZIZ(FragmentActivity activity, Set drafts, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(atomicBoolean, 4211);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LJII = aCListenerS40S0100000_2;
        c1883160yzn.LIZIZ = true;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1007, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        Lifecycle lifecycle = activity.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        LifecycleCoroutineScope coroutineScope = LifecycleKt.getCoroutineScope(lifecycle);
        Job job = LIZIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LIZIZ = BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDO.LIZ, null, new DraftFeedbackHelper$realUpload$1(activity, new Ref.ObjectRef(), drafts, interfaceC679930QeyLIZ, atomicBoolean, function1, null), 2, null);
    }
}
