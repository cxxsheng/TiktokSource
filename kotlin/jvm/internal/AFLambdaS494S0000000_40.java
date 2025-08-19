package kotlin.jvm.internal;

import X.AnonymousClass0223;
import X.C0ME3;
import X.C14MW;
import X.C20292414Ln;
import X.InterfaceC2205021BBp;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.simkit.LaunchMdlCacheHook;
import java.io.File;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes36.dex */
public class AFLambdaS494S0000000_40 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(3);
    public final int $t;

    public static AFLambdaS494S0000000_40 get$arr$(int i) {
        AFLambdaS494S0000000_40 aFLambdaS494S0000000_40 = (AFLambdaS494S0000000_40) arr$.get(i);
        if (aFLambdaS494S0000000_40 != null) {
            return aFLambdaS494S0000000_40;
        }
        arr$.compareAndSet(i, null, new AFLambdaS494S0000000_40(i));
        return (AFLambdaS494S0000000_40) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS494S0000000_40(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS494S0000000_40 aFLambdaS494S0000000_40, Object obj, Object obj2, Object obj3) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS494S0000000_40 aFLambdaS494S0000000_40, Object obj, Object obj2, Object obj3) {
        boolean z;
        String urlKey = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        String from = (String) obj3;
        Intrinsics.checkNotNullParameter(urlKey, "urlKey");
        Intrinsics.checkNotNullParameter(from, "from");
        LaunchMdlCacheHook launchMdlCacheHook = LaunchMdlCacheHook.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(IVideoPreloadManager.Type.MediaLoader.getCacheDirName());
        sb.append(str);
        sb.append(urlKey);
        sb.append(".mdl");
        String strRelease = StringBuilderCache.release(sb);
        if (new File(strRelease).length() == jLongValue) {
            LaunchMdlCacheHook.c = strRelease;
            AnonymousClass0223.LIZ(new ALambdaS109S1000000_11(urlKey, 7));
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS494S0000000_40 aFLambdaS494S0000000_40, Object obj, Object obj2, Object obj3) {
        Object objCreateFailure;
        Object objCreateFailure2;
        C2FeedArguments.Builder assembleC2FeedForHomeTab = (C2FeedArguments.Builder) obj;
        C0ME3 context = (C0ME3) obj2;
        Intrinsics.checkNotNullParameter(assembleC2FeedForHomeTab, "$this$assembleC2FeedForHomeTab");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((InterfaceC2205021BBp) obj3, "<unused var>");
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(context, 11);
        assembleC2FeedForHomeTab.getClass();
        assembleC2FeedForHomeTab.LIZ = aLambdaS930S0100000_46;
        assembleC2FeedForHomeTab.LIZIZ = new ALambdaS930S0100000_46(context, 12);
        try {
            objCreateFailure = (StaggeredFeedRequestVM) CommonUtilsKt.LJJIJIIJI(StaggeredFeedRequestVM.class, context.getFragment());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.f.c2.C2FeedForHangoutFragmentKt$C2FeedForHangoutFragment$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj4 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        StaggeredFeedRequestVM staggeredFeedRequestVM = (StaggeredFeedRequestVM) objCreateFailure;
        if (staggeredFeedRequestVM == null) {
            staggeredFeedRequestVM = new StaggeredFeedRequestVM();
        }
        try {
            objCreateFailure2 = (C20292414Ln) CommonUtilsKt.LJJIJIIJI(C20292414Ln.class, context.getFragment());
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.han.f.c2.C2FeedForHangoutFragmentKt$C2FeedForHangoutFragment$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj4 = objCreateFailure2;
        }
        C20292414Ln c20292414Ln = (C20292414Ln) obj4;
        if (c20292414Ln == null) {
            c20292414Ln = new C20292414Ln();
        }
        c20292414Ln.Xl1(staggeredFeedRequestVM, context.getFragment());
        assembleC2FeedForHomeTab.LJ = c20292414Ln;
        assembleC2FeedForHomeTab.LIZJ = new C14MW();
        return Unit.INSTANCE;
    }
}
