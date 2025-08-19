package com.tt.miniapp.change;

import com.bytedance.bdp.appbase.change.BreakingChangeService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BreakingChangeServiceImpl extends BreakingChangeService {
    public final Lazy jsConfig$delegate;
    public final Lazy nativeConfig$delegate;

    private final JSONObject getJsConfig() {
        return (JSONObject) this.jsConfig$delegate.getValue();
    }

    private final JSONObject getNativeConfig() {
        return (JSONObject) this.nativeConfig$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BreakingChangeServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.nativeConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(524));
        this.jsConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(523));
    }

    @Override // com.bytedance.bdp.appbase.change.BreakingChangeService
    public String getJsBreakingChangeType(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(str, "default");
        return getBreakingChangeType(getJsConfig(), name, str);
    }

    @Override // com.bytedance.bdp.appbase.change.BreakingChangeService
    public String getNativeBreakingChangeType(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(str, "default");
        return getBreakingChangeType(getNativeConfig(), name, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getBreakingChangeType(org.json.JSONObject r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            if (r9 == 0) goto Ld8
            org.json.JSONObject r2 = r9.optJSONObject(r10)
            if (r2 == 0) goto Ld8
            com.tt.miniapp.settings.keys.Settings$BreakingChangeConfig r0 = com.tt.miniapp.settings.keys.Settings.BreakingChangeConfig.ALLOW_LIST
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "ALLOW_LIST.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r1 = com.tt.miniapp.settings.data.MiniAppSettingsHelper.optListString(r2, r1)
            if (r1 != 0) goto L1d
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L1d:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r8.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto L33
            java.lang.String r0 = "unchanged"
            return r0
        L33:
            com.tt.miniapp.settings.keys.Settings$BreakingChangeConfig r0 = com.tt.miniapp.settings.keys.Settings.BreakingChangeConfig.BREAKING_CHANGE_TYPE
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = r2.optString(r0)
            com.tt.miniapp.settings.keys.Settings$BreakingChangeConfig r0 = com.tt.miniapp.settings.keys.Settings.BreakingChangeConfig.BREAKING_CHANGE_DDL
            java.lang.String r0 = r0.toString()
            long r6 = r2.optLong(r0)
            com.tt.miniapp.settings.keys.Settings$BreakingChangeConfig r0 = com.tt.miniapp.settings.keys.Settings.BreakingChangeConfig.DDL_TIME_TYPE
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = r2.optString(r0)
            if (r5 == 0) goto Lbf
            int r4 = r5.hashCode()
            r0 = 688591589(0x290b12e5, float:3.088059E-14)
            if (r4 == r0) goto La9
            r0 = 1164424061(0x4567b37d, float:3707.218)
            r1 = 0
            if (r4 == r0) goto L90
            r0 = 1454567827(0x56b2f193, float:9.8375312E13)
            if (r4 != r0) goto Lbf
            java.lang.String r0 = "registerTimeStamp"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lbf
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r8.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r0.getMetaInfo()
            if (r0 == 0) goto L80
            long r1 = r0.registerTimeStamp
        L80:
            r4 = 1
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto Lcc
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lcc
            java.lang.String r0 = "changeType"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
        L90:
            java.lang.String r0 = "currentTimeStamp"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lbf
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r8.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r0.getMetaInfo()
            if (r0 == 0) goto L80
            long r1 = r0.latestUpdateTimeStamp
            goto L80
        La9:
            java.lang.String r0 = "versionCode"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lbf
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r8.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            long r1 = r0.getVersionCode()
            goto L80
        Lbf:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r8.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            long r1 = r0.getVersionCode()
            goto L80
        Lcc:
            java.lang.String r0 = "offline"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Ld8
            java.lang.String r0 = "warning_offline"
            return r0
        Ld8:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.change.BreakingChangeServiceImpl.getBreakingChangeType(org.json.JSONObject, java.lang.String, java.lang.String):java.lang.String");
    }
}
