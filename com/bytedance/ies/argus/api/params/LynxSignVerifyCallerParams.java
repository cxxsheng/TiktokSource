package com.bytedance.ies.argus.api.params;

import X.AbstractC1523670pdy;
import X.C03BY;
import X.C1524640pfX;
import X.C1524890pfw;
import X.InterfaceC1523310pdO;
import android.net.Uri;
import com.bytedance.ies.argus.bean.ArgusFeId;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.service.security.ILynxSecurityService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxSignVerifyCallerParams extends AbstractC1523670pdy implements InterfaceC1523310pdO {
    public final C1524640pfX LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public long LJFF;
    public C1524890pfw LJI;
    public final String LJII;
    public final ILynxSecurityService.LynxTasmType LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public SignBlockVersion LJIIJJI;
    public boolean LJIIL;
    public TimestampStatus LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIILL;

    @Override // X.InterfaceC1523310pdO
    public final long LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1523310pdO
    public final String LIZIZ() {
        return LJII();
    }

    public final String LJII() {
        String str;
        C1524890pfw c1524890pfw = this.LJI;
        if (c1524890pfw != null && (str = c1524890pfw.LJIILIIL) != null) {
            return str;
        }
        String str2 = this.LJII;
        if (str2 != null) {
            if (this.LJIIIIZZ == ILynxSecurityService.LynxTasmType.TYPE_TEMPLATE && (StringsKt__StringsJVMKt.startsWith$default(str2, "http://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str2, "https://", false, 2, null))) {
                return str2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown://raw/");
            Uri uri = Uri.parse(str2);
            if (uri != null) {
                CommonUtils.LIZ.getClass();
                String strLIZ = CommonUtils.LIZ(uri);
                if (strLIZ != null) {
                    str2 = strLIZ;
                }
            }
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return "unknown://empty";
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == ArgusVerifyAction.BLOCK) {
            return (JSONObject) this.LIZLLL.getValue();
        }
        return (JSONObject) this.LIZJ.getValue();
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = (JSONObject) this.LIZLLL.getValue();
        C03BY.LIZIZ("origin_verify_url", LJII(), jSONObject);
        return jSONObject;
    }

    public LynxSignVerifyCallerParams(C1524640pfX verification) {
        Intrinsics.checkNotNullParameter(verification, "verification");
        this.LIZIZ = verification;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, BalanceExecutionNormalLow.ID));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 161));
        ArgusFeId argusFeId = ArgusFeId.UNSET;
        this.LJ = argusFeId.getLongValue();
        this.LJFF = argusFeId.getLongValue();
        this.LJII = verification.LIZIZ;
        this.LJIIIIZZ = verification.LJIIIIZZ;
        this.LJIIL = true;
    }
}
