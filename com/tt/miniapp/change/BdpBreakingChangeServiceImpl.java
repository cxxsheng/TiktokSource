package com.tt.miniapp.change;

import com.bytedance.bdp.appbase.change.BdpBreakingChangeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpBreakingChangeServiceImpl implements BdpBreakingChangeService {
    public final Lazy nativeConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(522));

    @Override // com.bytedance.bdp.appbase.change.BdpBreakingChangeService
    public void preload() {
        getNativeConfig();
    }

    private final JSONObject getNativeConfig() {
        return (JSONObject) this.nativeConfig$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac A[RETURN] */
    @Override // com.bytedance.bdp.appbase.change.BdpBreakingChangeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getNativeBreakingChangeType(com.bytedance.bdp.appbase.context.BdpAppContext r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "apiName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r2 = "unchanged"
            if (r11 != 0) goto L10
            r11 = r2
        L10:
            org.json.JSONObject r0 = r8.getNativeConfig()
            if (r0 == 0) goto Lb0
            org.json.JSONObject r3 = r0.optJSONObject(r10)
            if (r3 == 0) goto Lb0
            java.lang.String r0 = "allow_list"
            java.util.List r1 = com.tt.miniapp.settings.data.MiniAppSettingsHelper.optListString(r3, r0)
            if (r1 != 0) goto L28
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            com.bytedance.bdp.appbase.core.IAppInfo r6 = r9.getAppInfo()
            java.lang.String r0 = r6.getAppId()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto L37
            return r2
        L37:
            java.lang.String r0 = "ddl_time_type"
            java.lang.String r5 = r3.optString(r0)
            if (r5 == 0) goto L9f
            int r4 = r5.hashCode()
            r0 = 688591589(0x290b12e5, float:3.088059E-14)
            if (r4 == r0) goto L91
            r0 = 1164424061(0x4567b37d, float:3707.218)
            r1 = 0
            if (r4 == r0) goto L80
            r0 = 1454567827(0x56b2f193, float:9.8375312E13)
            if (r4 != r0) goto L9f
            java.lang.String r0 = "registerTimeStamp"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L9f
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r6.getMetaInfo()
            if (r0 == 0) goto L64
            long r1 = r0.registerTimeStamp
        L64:
            java.lang.String r0 = "breaking_change_ddl"
            long r6 = r3.optLong(r0)
            java.lang.String r0 = "breaking_change_type"
            java.lang.String r5 = r3.optString(r0)
            r3 = 1
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 > 0) goto La4
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto La4
            java.lang.String r0 = "changeType"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            return r5
        L80:
            java.lang.String r0 = "currentTimeStamp"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L9f
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r6.getMetaInfo()
            if (r0 == 0) goto L64
            long r1 = r0.latestUpdateTimeStamp
            goto L64
        L91:
            java.lang.String r0 = "versionCode"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L9f
            long r1 = r6.getVersionCode()
            goto L64
        L9f:
            long r1 = r6.getVersionCode()
            goto L64
        La4:
            java.lang.String r0 = "offline"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lb0
            java.lang.String r0 = "warning_offline"
            return r0
        Lb0:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.change.BdpBreakingChangeServiceImpl.getNativeBreakingChangeType(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String, java.lang.String):java.lang.String");
    }
}
