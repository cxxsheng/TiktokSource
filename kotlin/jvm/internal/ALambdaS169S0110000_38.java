package kotlin.jvm.internal;

import X.C10TZ;
import X.C1289380jY5;
import X.C2178201A6l;
import X.C415510GAw;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.core.ProfileLoadFailedType;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes33.dex */
public class ALambdaS169S0110000_38 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0110000_38(UserPandaFragment userPandaFragment, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = userPandaFragment;
        this.z1 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS169S0110000_38 aLambdaS169S0110000_38, Object obj, Object obj2) {
        Exception runtimeException;
        C10TZ c10tz;
        C415510GAw param = (C415510GAw) obj;
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        UserPandaFragment userPandaFragment = (UserPandaFragment) aLambdaS169S0110000_38.l0;
        boolean z = aLambdaS169S0110000_38.z1;
        userPandaFragment.getClass();
        if (z) {
            C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), throwable), "profile", "info", null);
        }
        if (!(throwable instanceof Exception) || (runtimeException = (Exception) throwable) == null) {
            runtimeException = new RuntimeException(throwable.getMessage());
        }
        userPandaFragment.WO0(runtimeException);
        if (ProfileNetworkErrorUIOptExp.LIZ() && (c10tz = ((UserPandaFragment) aLambdaS169S0110000_38.l0).f) != null) {
            ProfileLoadFailedType type = ProfileLoadFailedType.USER;
            Intrinsics.checkNotNullParameter(type, "type");
            PandaEventViewModel pandaEventViewModel = c10tz.e;
            pandaEventViewModel.getClass();
            pandaEventViewModel.h.setValue(type);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d2  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS169S0110000_38 r10, java.lang.Object r11, java.lang.Object r12) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS169S0110000_38.invoke$0(kotlin.jvm.internal.ALambdaS169S0110000_38, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
