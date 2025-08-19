package kotlin.jvm.internal;

import X.C1720600ulb;
import X.C1750190vXK;
import com.bd.im.model.group.dispatch.GroupLinkInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.model.InfoOtherSceneResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS3S2000100_34 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2000100_34 aLambdaS3S2000100_34, Object obj) {
        boolean z;
        InfoOtherSceneResponse infoOtherSceneResponse = (InfoOtherSceneResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGroupOtherScene ");
        sb.append(infoOtherSceneResponse);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (infoOtherSceneResponse.status_code == 0) {
            GroupLinkInfo groupLinkInfoLJJLIIIJLJLI = infoOtherSceneResponse.LJJLIIIJLJLI();
            if (groupLinkInfoLJJLIIIJLJLI != null) {
                String str = aLambdaS3S2000100_34.s0;
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setImGroupLinkInfo(str, groupLinkInfoLJJLIIIJLJLI);
            }
        } else {
            IMLog2.LIZJ(IMModuleTag.ERROR, "fetchGroupOtherScene error");
        }
        C1720600ulb c1720600ulb = C1720600ulb.LIZIZ;
        String str2 = aLambdaS3S2000100_34.s1;
        String str3 = aLambdaS3S2000100_34.s0;
        int i = infoOtherSceneResponse.status_code;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = Integer.valueOf(i);
        String str4 = infoOtherSceneResponse.status_msg;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S2000100_34.j2;
        c1720600ulb.getClass();
        C1720600ulb.LIZIZ(str2, str3, jCurrentTimeMillis, z, numValueOf, str4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS3S2000100_34 r11, java.lang.Object r12) {
        /*
            java.lang.Throwable r12 = (java.lang.Throwable) r12
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            r10 = 0
            if (r0 == 0) goto L5d
            r3 = r12
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r3 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r3
            r0 = r12
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
            if (r0 == 0) goto L5e
            java.lang.Object r4 = r0.getRawResponse()
        L13:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ERROR
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetchGroupOtherScene error "
            r1.append(r0)
            java.lang.String r0 = r12.getMessage()
            r1.append(r0)
            java.lang.String r0 = ", rsp: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            X.0ulb r2 = X.C1720600ulb.LIZIZ
            java.lang.String r4 = r11.s1
            java.lang.String r5 = r11.s0
            r8 = 0
            if (r3 == 0) goto L5b
            int r0 = r3.getErrorCode()
        L41:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L4b
            java.lang.String r10 = r3.getErrorMsg()
        L4b:
            long r6 = java.lang.System.currentTimeMillis()
            long r0 = r11.j2
            long r6 = r6 - r0
            r2.getClass()
            X.C1720600ulb.LIZIZ(r4, r5, r6, r8, r9, r10)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5b:
            r0 = -1
            goto L41
        L5d:
            r3 = r10
        L5e:
            r4 = r10
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S2000100_34.invoke$1(kotlin.jvm.internal.ALambdaS3S2000100_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2000100_34(String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.j2 = j;
    }
}
