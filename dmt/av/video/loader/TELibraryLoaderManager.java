package dmt.av.video.loader;

import X.C0SRH;
import X.C1766060vwv;
import X.C1766580vxl;
import X.C1766590vxm;
import X.InterfaceC1765970vwm;
import android.app.Application;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class TELibraryLoaderManager {
    public static final C1766590vxm LJFF = new C1766590vxm();
    public static volatile TELibraryLoaderManager LJI;
    public final Application LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final void LIZ() {
        if (!this.LIZJ) {
            if (this.LIZIZ) {
                NLE nle = NLE.LIZ;
                C1766580vxl c1766580vxl = new C0SRH() { // from class: X.0vxl
                    @Override // X.C0SRH
                    public final boolean LIZ(List<String> list) {
                        try {
                            C1766530vxg.LIZ.LIZ(list);
                            return true;
                        } catch (Throwable th) {
                            C0SR4 c0sr4 = C0SR4.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("NLEVEPublic: load so by DefaultNLELibraryLoader failed! ");
                            sb.append(th);
                            sb.append(" . try so fix");
                            C1G59.LJII(c0sr4, "SafeDefaultNLELibraryLoader", StringBuilderCache.release(sb));
                            throw th;
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(c1766580vxl, "<set-?>");
                NLE.LIZLLL = c1766580vxl;
            } else {
                NLE nle2 = NLE.LIZ;
                NLE.LIZLLL = new C1766060vwv((InterfaceC1765970vwm) this.LIZLLL.getValue());
            }
            TENativeLibsLoader.setLibraryLoad((InterfaceC1765970vwm) this.LIZLLL.getValue());
            DownloadableModelSupport.setLibraryLoader((DownloadableModelSupportLibraryLoader) this.LJ.getValue());
            this.LIZJ = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    public TELibraryLoaderManager(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.LIZ = application;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.LIZIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 441));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 440));
    }
}
