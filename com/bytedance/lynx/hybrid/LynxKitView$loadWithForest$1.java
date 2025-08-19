package com.bytedance.lynx.hybrid;

import com.bytedance.forest.model.Response;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class LynxKitView$loadWithForest$1 extends Lambda implements Function1<Response, Unit> {
    public final /* synthetic */ long $loadStart;
    public final /* synthetic */ Ref.ObjectRef $surl;
    public final /* synthetic */ LynxKitView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxKitView$loadWithForest$1(LynxKitView lynxKitView, long j, Ref.ObjectRef objectRef) {
        super(1);
        this.this$0 = lynxKitView;
        this.$loadStart = j;
        this.$surl = objectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.forest.model.Response r15) throws org.json.JSONException {
        /*
            r14 = this;
            r8 = r15
            com.bytedance.forest.model.Response r8 = (com.bytedance.forest.model.Response) r8
            boolean r0 = r8.isSucceed()
            if (r0 == 0) goto Ld1
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            X.0qem r0 = r0.c
            if (r0 == 0) goto L16
            X.0NBf r0 = r0.LJII
            if (r0 == 0) goto L16
            r0.LIZ(r8)
        L16:
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            com.bytedance.lynx.hybrid.param.LoadSession r4 = r0.h
            if (r4 == 0) goto L33
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r14.$loadStart
            long r2 = r2 - r0
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r4.LJFF = r0
            boolean r0 = r8.isCache()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.LIZ = r0
        L33:
            long r4 = java.lang.System.currentTimeMillis()
            byte[] r2 = r8.provideBytes()
            long r11 = java.lang.System.currentTimeMillis()
            if (r2 != 0) goto L4d
            com.bytedance.lynx.hybrid.LynxKitView r2 = r14.this$0
            r1 = 205(0xcd, float:2.87E-43)
            java.lang.String r0 = "forest load succeeded but null bytes"
            r2.LJIIIIZZ(r8, r1, r0)
        L4a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4d:
            kotlin.jvm.internal.Ref$ObjectRef r0 = r14.$surl
            T r6 = r0.element
            java.lang.String r6 = (java.lang.String) r6
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            com.bytedance.lynx.hybrid.param.HybridContext r0 = r0.getHybridContext()
            org.json.JSONObject r7 = r0.LJFF
            long r9 = r14.$loadStart
            r13 = 0
            X.C1562430qeU.LJFF(r6, r7, r8, r9, r11, r13)
            com.bytedance.forest.model.ResourceFrom r1 = r8.getFrom()
            com.bytedance.forest.model.ResourceFrom r0 = com.bytedance.forest.model.ResourceFrom.CDN
            if (r1 != r0) goto Lcc
            X.0qf8 r0 = com.bytedance.lynx.hybrid.HybridEnvironment.LJI
            r0.getClass()
            com.bytedance.lynx.hybrid.HybridEnvironment r0 = X.C1562830qf8.LIZ()
            boolean r0 = r0.LIZ
            if (r0 == 0) goto Lcc
            com.bytedance.forest.model.Request r0 = r8.LJIILLIIL
            java.lang.String r3 = r0.getUrl()
        L7c:
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            X.0qem r1 = r0.c
            if (r1 == 0) goto Lc3
            X.0NBf r0 = r1.LJII
            com.bytedance.lynx.hybrid.param.HybridSchemaParam r0 = r1.LJIIJ
            if (r0 == 0) goto Lc3
            boolean r1 = r0.getParallelFetchResource()
            r0 = 1
            if (r1 != r0) goto Lc3
            X.0qfS r0 = new X.0qfS
            r0.<init>()
            com.bytedance.forest.utils.ThreadUtils.LIZLLL(r0)
        L97:
            long r2 = java.lang.System.currentTimeMillis()
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            com.bytedance.lynx.hybrid.param.HybridContext r0 = r0.getHybridContext()
            java.lang.String r1 = r0.getContainerId()
            java.lang.String r0 = "prepare_template_end"
            X.C1562740qez.LIZ(r1, r0, r2)
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            com.bytedance.lynx.hybrid.param.HybridContext r1 = r0.getHybridContext()
            java.lang.Class<com.bytedance.lynx.hybrid.param.LoadSession> r0 = com.bytedance.lynx.hybrid.param.LoadSession.class
            r1.LIZ(r0)
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            com.bytedance.lynx.hybrid.param.LoadSession r1 = r0.h
            if (r1 == 0) goto L4a
            long r2 = r2 - r4
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.LJ = r0
            goto L4a
        Lc3:
            com.bytedance.lynx.hybrid.LynxKitView r0 = r14.this$0
            r8.getVersion()
            r0.LJII(r2, r3)
            goto L97
        Lcc:
            java.lang.String r3 = r8.getFilePath()
            goto L7c
        Ld1:
            com.bytedance.lynx.hybrid.LynxKitView r2 = r14.this$0
            r1 = 204(0xcc, float:2.86E-43)
            java.lang.String r0 = "forest load failed"
            r2.LJIIIIZZ(r8, r1, r0)
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.hybrid.LynxKitView$loadWithForest$1.invoke(java.lang.Object):java.lang.Object");
    }
}
