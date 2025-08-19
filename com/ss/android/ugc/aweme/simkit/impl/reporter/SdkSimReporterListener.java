package com.ss.android.ugc.aweme.simkit.impl.reporter;

import X.InterfaceC1689710txm;
import com.ss.android.ugc.aweme.video.config.EventPlayType;
import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SdkSimReporterListener implements InterfaceC1689710txm {
    public final Lazy a;
    public final Lazy b;

    @Override // X.InterfaceC1689710txm
    public /* synthetic */ HashMap LJJIJIIJIL(String str, JSONObject jSONObject) {
        return null;
    }

    @Override // X.InterfaceC1689710txm
    public /* synthetic */ HashMap LJJJI(String str, boolean z) {
        return null;
    }

    @Override // X.InterfaceC1689710txm
    public /* synthetic */ HashMap onReportPlayFailed(int i, String str) {
        return null;
    }

    @Override // X.InterfaceC1689710txm
    public /* synthetic */ HashMap onReportPlayResponse(String str) {
        return null;
    }

    @Override // X.InterfaceC1689710txm
    public /* synthetic */ HashMap onReportPreparePlay(String str) {
        return null;
    }

    @Override // X.InterfaceC1689710txm
    public /* synthetic */ HashMap onReportVideoBuffering(String str, boolean z) {
        return null;
    }

    @Override // X.InterfaceC1689710txm
    public final EventPlayType LJJIJIIJI() {
        return EventPlayType.VIDEO;
    }

    @Override // X.InterfaceC1689710txm
    public final BusinessType businessType() {
        return BusinessType.DEFAULT;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LIZJ() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJ() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJFF() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJIJJ() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIII() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIIJZLJL() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIIZ() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIJLIJ() {
        return LIZ();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIZ() {
        return LIZ();
    }

    public final boolean LIZ() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1689710txm
    public final boolean canUseSimReport() {
        if (!LIZ() && !((Boolean) this.b.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public SdkSimReporterListener() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(841));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(840));
    }
}
