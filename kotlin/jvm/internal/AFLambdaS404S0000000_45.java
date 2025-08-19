package kotlin.jvm.internal;

import X.AbstractC1633080sUR;
import X.AbstractC21678119lw;
import X.C02HD;
import X.C0H2B;
import X.C1105300elB;
import X.C1256280igh;
import X.C1258020ijV;
import X.C1565600qjb;
import X.C19889012l3;
import X.C1A36;
import X.C1A38;
import X.C21684019mt;
import X.C21684219mv;
import X.C21684319mw;
import X.C21685519n8;
import X.C21685619n9;
import X.C21685819nB;
import X.C2208601BPj;
import X.C235800or;
import X.C790930Utc;
import X.C815690VsS;
import X.InterfaceC21684819n1;
import X.RunnableC21658019ih;
import android.app.Activity;
import android.content.Context;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.snapshot.Snapshot;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;

/* loaded from: classes41.dex */
public class AFLambdaS404S0000000_45 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(7);
    public final int $t;

    public static AFLambdaS404S0000000_45 get$arr$(int i) {
        AFLambdaS404S0000000_45 aFLambdaS404S0000000_45 = (AFLambdaS404S0000000_45) arr$.get(i);
        if (aFLambdaS404S0000000_45 != null) {
            return aFLambdaS404S0000000_45;
        }
        arr$.compareAndSet(i, null, new AFLambdaS404S0000000_45(i));
        return (AFLambdaS404S0000000_45) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS404S0000000_45(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS404S0000000_45 aFLambdaS404S0000000_45, Object obj) {
        Snapshot it = (Snapshot) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS404S0000000_45 aFLambdaS404S0000000_45, Object obj) throws IOException {
        PemObject pemObject = new PemObject("CERTIFICATE", ((Certificate) obj).getEncoded());
        StringWriter stringWriter = new StringWriter();
        PemWriter pemWriter = new PemWriter(stringWriter);
        pemWriter.writeObject(pemObject);
        pemWriter.close();
        stringWriter.close();
        String string = stringWriter.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "stringWriter.toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS404S0000000_45 aFLambdaS404S0000000_45, Object obj) {
        C790930Utc sessionChangeEvent = (C790930Utc) obj;
        C21685619n9 c21685619n9 = C21685619n9.LIZ;
        Intrinsics.checkNotNull(sessionChangeEvent);
        c21685619n9.getClass();
        Intrinsics.checkNotNullParameter(sessionChangeEvent, "sessionChangeEvent");
        int i = C21685519n8.LIZ[sessionChangeEvent.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    AccountProxyService.loginService().LJJIJIIJI(false);
                }
            } else {
                MobClickCombiner.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "monitor", "terminate");
                C21685619n9.LIZIZ = false;
            }
        } else if (!C21685619n9.LIZIZ) {
            C21685619n9.LIZIZ = true;
            MobClickCombiner.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "monitor", "launch");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS404S0000000_45 aFLambdaS404S0000000_45, Object obj) {
        Boolean bool = (Boolean) obj;
        C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MAGrayOpComponent]: teen onTopTabChanged, recommendTabSelectedEvent:");
        sb.append(bool);
        c2208601BPj.LIZLLL("Gray", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            GlobalGrayManagerOp.INSTANCE.getClass();
            AbstractC21678119lw abstractC21678119lwLJI = GlobalGrayManagerOp.LJI();
            if (abstractC21678119lwLJI.LIZIZ()) {
                GlobalGrayManagerOp.LIZ.log("enterRecommendTab, applyToMainActivity", null);
                abstractC21678119lwLJI.LIZ();
            }
        } else {
            GlobalGrayManagerOp.INSTANCE.getClass();
            AbstractC21678119lw abstractC21678119lwLJI2 = GlobalGrayManagerOp.LJI();
            if (abstractC21678119lwLJI2.LIZJ && Intrinsics.areEqual(GlobalGrayManagerOp.LJ().LIZIZ(), "recommend")) {
                GlobalGrayManagerOp.LIZ.log("exitRecommendTab, resetMainActivity", null);
                abstractC21678119lwLJI2.LJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS404S0000000_45 aFLambdaS404S0000000_45, Object obj) {
        C1A36 build = (C1A36) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZJ = Integer.valueOf(R.string.app_name);
        IaC iaC = IaC.INSTANCE;
        C815690VsS.LIZ(iaC).LIZIZ().getClass();
        build.LIZLLL = "aweme";
        C815690VsS.LIZ(iaC).LIZIZ().getClass();
        build.LJFF = "douyin";
        C1258020ijV.LIZ();
        String str = C1258020ijV.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        build.LJ = str;
        C1258020ijV.LIZ();
        build.LJI = C1258020ijV.LIZ;
        C815690VsS.LIZ(iaC).LIZIZ().getClass();
        build.LJII = "aweme-android";
        C815690VsS.LIZ(iaC).LIZIZ().getClass();
        build.LJIIIIZZ = 1128;
        C815690VsS.LIZ(iaC).LIZIZ().getClass();
        build.LJIIIZ = 0;
        C1258020ijV.LIZ();
        build.LJIIJ = C1258020ijV.LIZJ;
        build.LIZIZ = new C1A38() { // from class: X.1A37
            @Override // X.C1A38
            public final boolean LIZ(Activity activity) {
                if (activity == null) {
                    return false;
                }
                return !(activity instanceof AmeActivity);
            }
        };
        C1258020ijV.LIZ();
        build.LJIIJJI = C1258020ijV.LIZLLL;
        C1565600qjb.LIZ(iaC).LIZ().LIZ.getClass();
        build.LJIIL = false;
        String str2 = build.LIZLLL;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appName");
            str2 = null;
        }
        build.LJIILIIL = Intrinsics.areEqual("aweme_hotsoon", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS404S0000000_45 aFLambdaS404S0000000_45, Object obj) {
        C21684319mw c21684319mw = (C21684319mw) obj;
        if (C21685819nB.LIZJ()) {
            Activity activity = c21684319mw.LIZIZ;
            if (activity != null) {
                if ((activity instanceof AbsActivity) || C21685819nB.LIZIZ()) {
                    AbstractC1633080sUR<C790930Utc> abstractC1633080sUR = C21684219mv.LIZ;
                    Activity activity2 = c21684319mw.LIZIZ;
                    Intrinsics.checkNotNull(activity2);
                    C21684219mv.LIZIZ(activity2);
                }
            } else if (C21685819nB.LIZLLL(c21684319mw.LIZ)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) c21684319mw.LIZ, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                String str = (String) listSplit$default.get(listSplit$default.size() - 1);
                AbstractC1633080sUR<C790930Utc> abstractC1633080sUR2 = C21684219mv.LIZ;
                Context applicationContext = ApplicationHolder.getApplication().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(c21684319mw.LIZJ);
                String activityName = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(activityName, "activityName");
                if (!C02HD.LIZ && C235800or.LIZ) {
                    C02HD.LIZJ = new WeakReference<>(applicationContext);
                    C02HD.LIZLLL = activityName;
                } else {
                    if (C1256280igh.LIZIZ()) {
                        C1256280igh.LIZJ();
                    }
                    DBHelper.enableCacheOpt = true;
                    C1105300elB.LIZ.LIZJ(applicationContext, activityName);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS404S0000000_45 aFLambdaS404S0000000_45, Object obj) {
        C21684319mw c21684319mw = (C21684319mw) obj;
        if (C21685819nB.LIZJ()) {
            Activity activity = c21684319mw.LIZIZ;
            if (activity != null) {
                if ((activity instanceof AbsActivity) || C21685819nB.LIZIZ()) {
                    AbstractC1633080sUR<C790930Utc> abstractC1633080sUR = C21684219mv.LIZ;
                    Activity activity2 = c21684319mw.LIZIZ;
                    Intrinsics.checkNotNull(activity2);
                    C21684219mv.LIZ(activity2);
                }
            } else if (C21685819nB.LIZLLL(c21684319mw.LIZ)) {
                String str = (String) StringsKt__StringsKt.split$default((CharSequence) c21684319mw.LIZ, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).get(r1.size() - 1);
                AbstractC1633080sUR<C790930Utc> abstractC1633080sUR2 = C21684219mv.LIZ;
                Context applicationContext = ApplicationHolder.getApplication().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(c21684319mw.LIZJ);
                String activityName = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(activityName, "activityName");
                boolean z = C02HD.LIZ;
                if (C1256280igh.LIZIZ()) {
                    C1256280igh.LIZJ();
                }
                if (ProcessUtils.isMainProcess(ApplicationHolder.getApplication())) {
                    C0H2B.LJI().LJ(new RunnableC21658019ih());
                }
                C21684019mt c21684019mt = C1105300elB.LIZ;
                if (c21684019mt.LIZLLL.get()) {
                    C19889012l3 c19889012l3 = c21684019mt.LIZJ;
                    int iHashCode = applicationContext.hashCode();
                    Iterator it = ((ArrayList) c19889012l3.LIZ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC21684819n1) it.next()).onPause(applicationContext, activityName, iHashCode);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
