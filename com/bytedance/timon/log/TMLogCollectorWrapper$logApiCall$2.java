package com.bytedance.timon.log;

import com.bytedance.timon.log.codec_v2.ApiCall;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes21.dex */
public final class TMLogCollectorWrapper$logApiCall$2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ int $appMode;
    public final /* synthetic */ int $hashToken;
    public final /* synthetic */ int $id;
    public final /* synthetic */ boolean $isDowngrade;
    public final /* synthetic */ Map $params;
    public final /* synthetic */ long $pts;
    public final /* synthetic */ String $sceneContext;
    public final /* synthetic */ List $throwableList;
    public final /* synthetic */ String $token;
    public final /* synthetic */ String $topPage;
    public final /* synthetic */ ApiCall.TraceType $traceType;
    public final /* synthetic */ TMLogCollectorWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMLogCollectorWrapper$logApiCall$2(TMLogCollectorWrapper tMLogCollectorWrapper, int i, String str, boolean z, Map map, String str2, int i2, ApiCall.TraceType traceType, List list, int i3, long j, String str3) {
        super(0);
        this.this$0 = tMLogCollectorWrapper;
        this.$id = i;
        this.$token = str;
        this.$isDowngrade = z;
        this.$params = map;
        this.$topPage = str2;
        this.$appMode = i2;
        this.$traceType = traceType;
        this.$throwableList = list;
        this.$hashToken = i3;
        this.$pts = j;
        this.$sceneContext = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        TMLogCollectorWrapper tMLogCollectorWrapper = this.this$0;
        int i = tMLogCollectorWrapper.LJIJ + 1;
        tMLogCollectorWrapper.LJIJ = i;
        if (i < tMLogCollectorWrapper.LJIJJ) {
            tMLogCollectorWrapper.LJIIZILJ.add(new ALambdaS858S0100000_27(this, 91));
        }
        return Unit.INSTANCE;
    }
}
