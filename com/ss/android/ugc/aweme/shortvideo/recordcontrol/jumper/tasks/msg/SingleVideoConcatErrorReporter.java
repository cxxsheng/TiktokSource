package com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.msg;

import X.AbstractC745520T6d;
import X.C0T73;
import X.C694390R5m;
import X.C695060R8b;
import X.C745500T6b;
import X.InterfaceC687550QrG;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class SingleVideoConcatErrorReporter implements C0T73 {
    public final FragmentActivity LIZ;
    public final ViewModelProvider LIZIZ;
    public final Function0<InterfaceC687550QrG> LIZJ;
    public ShortVideoContext LIZLLL;

    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Object, java.lang.String] */
    @Override // X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        C695060R8b c695060R8b;
        ShortVideoContext shortVideoContext;
        boolean zExists;
        boolean zExists2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof C745500T6b)) {
            return;
        }
        Object obj = ((C745500T6b) event).LIZJ;
        if (!(obj instanceof C695060R8b) || (c695060R8b = (C695060R8b) obj) == null || (shortVideoContext = this.LIZLLL) == null) {
            return;
        }
        int i = c695060R8b.LIZ;
        String str = c695060R8b.LIZIZ;
        String str2 = c695060R8b.LIZJ;
        if (i >= 0) {
            try {
                TerminalMonitor.monitorStatusRate("aweme_concat_success_rate", 0, new JSONObject());
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.rec12.jum2.tas.ms.sin16", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (str != null) {
            zExists = new File(str).exists();
        } else {
            zExists = false;
        }
        if (str2 != null) {
            zExists2 = new File(str2).exists();
        } else {
            zExists2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shortVideoContext.b.j.cv());
        sb.append("1_frag_v");
        File file = new File(StringBuilderCache.release(sb));
        boolean zExists3 = file.exists();
        long length = file.length();
        int i2 = shortVideoContext.b.f;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i);
            jSONObject.put("videoPath", str);
            jSONObject.put("audioPath", str2);
            jSONObject.put("videoFileExists", String.valueOf(zExists));
            jSONObject.put("audioFileExists", String.valueOf(zExists2));
            jSONObject.put("firstSegmentPath", String.valueOf(zExists3));
            jSONObject.put("firstSegmentLength", String.valueOf(length));
            jSONObject.put("hardEncode", String.valueOf(i2));
            jSONObject.put("abParam", true);
            TerminalMonitor.monitorStatusRate("aweme_concat_success_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.rec12.jum2.tas.ms.sin16", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? string = this.LIZ.getString(R.string.__res_0x7f111e5d, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        objectRef.element = string;
        if (i == -10021 || i == -2000) {
            StorageManagerService.LIZ().showStorageFullDialog(this.LIZ);
            ?? string2 = this.LIZ.getString(R.string.__res_0x7f11253f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            objectRef.element = string2;
        }
        C694390R5m c694390R5m = (C694390R5m) this.LIZIZ.get(C694390R5m.class);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS541S0200000_16(this, (SingleVideoConcatErrorReporter) objectRef, (Ref.ObjectRef<String>) 62));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SingleVideoConcatErrorReporter#recordStatusError:");
        sb2.append(i);
        c694390R5m.Zk1(StringBuilderCache.release(sb2), false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("concat failed , ve result = ");
        sb3.append(i);
        RuntimeBehaviorManager.LJ("record_error", "2", StringBuilderCache.release(sb3), 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SingleVideoConcatErrorReporter(FragmentActivity activity, ViewModelProvider viewModelProvider, Function0<? extends InterfaceC687550QrG> cameraApi, AwemeRecordControlComponent awemeRecordControlComponent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        this.LIZ = activity;
        this.LIZIZ = viewModelProvider;
        this.LIZJ = cameraApi;
    }
}
