package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C16XT;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishViewModel$requestRecommendPoi$1", f = "PoiPublishViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1}, l = {459, 474}, m = "invokeSuspend", n = {"doorplateLevelId", "originPoiModel", "finalTopIdsByVideo", "readExifDuration", "activityType", "cityCode", "beginTime", "readExifDuration"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0", "L$0"})
/* loaded from: classes38.dex */
public final class PoiPublishViewModel$requestRecommendPoi$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ boolean $isShootHome;
    public final /* synthetic */ String $requestFrom;
    public final /* synthetic */ String $scene;
    public final /* synthetic */ String $shootWay;
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ C16XT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPublishViewModel$requestRecommendPoi$1(boolean z, C16XT c16xt, String str, String str2, String str3, String str4, Continuation<? super PoiPublishViewModel$requestRecommendPoi$1> continuation) {
        super(2, continuation);
        this.$isShootHome = z;
        this.this$0 = c16xt;
        this.$creationId = str;
        this.$shootWay = str2;
        this.$scene = str3;
        this.$requestFrom = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPublishViewModel$requestRecommendPoi$1(this.$isShootHome, this.this$0, this.$creationId, this.$shootWay, this.$scene, this.$requestFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0217 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x024c A[Catch: Exception -> 0x0366, TRY_ENTER, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0277 A[Catch: Exception -> 0x0366, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0288 A[Catch: Exception -> 0x0366, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ac A[Catch: Exception -> 0x0366, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b4 A[Catch: Exception -> 0x0366, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0300 A[Catch: Exception -> 0x0366, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0333 A[Catch: Exception -> 0x0366, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0351 A[Catch: Exception -> 0x0366, TryCatch #7 {Exception -> 0x0366, blocks: (B:117:0x0221, B:122:0x0245, B:125:0x024c, B:129:0x025d, B:134:0x026e, B:139:0x0282, B:141:0x0288, B:149:0x02a1, B:151:0x02ac, B:152:0x02ae, B:154:0x02b4, B:156:0x02ba, B:157:0x02bc, B:164:0x02cb, B:166:0x02d6, B:168:0x02e6, B:171:0x02f5, B:173:0x0300, B:174:0x0304, B:176:0x030a, B:179:0x0319, B:181:0x0333, B:184:0x034a, B:185:0x034d, B:187:0x0351, B:188:0x0356, B:138:0x027d, B:137:0x0277), top: B:226:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015b A[Catch: Exception -> 0x0370, TryCatch #0 {Exception -> 0x0370, blocks: (B:56:0x0114, B:58:0x0121, B:63:0x012c, B:64:0x012e, B:68:0x0144, B:70:0x0148, B:71:0x014c, B:73:0x0152, B:75:0x0158, B:76:0x015b, B:78:0x0165, B:83:0x016e, B:84:0x0170, B:50:0x00e4, B:52:0x00ec, B:53:0x00f0), top: B:212:0x00e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0165 A[Catch: Exception -> 0x0370, TryCatch #0 {Exception -> 0x0370, blocks: (B:56:0x0114, B:58:0x0121, B:63:0x012c, B:64:0x012e, B:68:0x0144, B:70:0x0148, B:71:0x014c, B:73:0x0152, B:75:0x0158, B:76:0x015b, B:78:0x0165, B:83:0x016e, B:84:0x0170, B:50:0x00e4, B:52:0x00ec, B:53:0x00f0), top: B:212:0x00e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bb  */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.poi.model.SearchPOI, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r44) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishViewModel$requestRecommendPoi$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
