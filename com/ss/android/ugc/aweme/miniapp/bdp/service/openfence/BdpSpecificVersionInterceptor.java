package com.ss.android.ugc.aweme.miniapp.bdp.service.openfence;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpplatform.Bdp;
import com.ss.android.ugc.aweme.miniapp.utils.BdpOpenHelper;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.sandbox.impl.OpenPlatformDevelopModeService;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.util.ChannelUtil;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class BdpSpecificVersionInterceptor implements BdpOpenInterceptor {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor
    public final boolean LIZ(final BdpOpenInterceptorChain chain) throws InterruptedException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        BdpLogger.i("BdpSpecificVersionInterceptor", "onIntercept");
        final Context context = chain.LIZJ;
        final SchemaInfo schemaInfo = chain.LIZLLL;
        final SharedPreferences specificVersionSp = DebugSettingHelper.getSpecificVersionSp(context);
        final String string = specificVersionSp.getString(schemaInfo.getAppId(), null);
        if (string == null) {
            return false;
        }
        if (!OpenPlatformDevelopModeService.LIZ().isDevelopMode()) {
            if (DebugUtil.DEBUG) {
                BdpLogger.d("BdpSpecificVersionInterceptor", "develop mode close, do not replace schema");
            }
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        OpenPlatformDevelopModeService.LIZ().getLatestBindDevelopAppList(new Function1<List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpSpecificVersionInterceptor$onIntercept$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:49:0x0169  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.List<? extends java.lang.String> r21) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 396
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpSpecificVersionInterceptor$onIntercept$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, new ALambdaS331S0300000_11(specificVersionSp, schemaInfo, countDownLatch, 153));
        countDownLatch.await();
        return booleanRef.element;
    }

    public static void LIZIZ(Context context, BdpAppStatusListener bdpAppStatusListener, BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo, String str) {
        if (ChannelUtil.isLocalTest()) {
            BdpOpenHelper bdpOpenHelper = BdpOpenHelper.LIZ;
            if (bdpStartUpParam == null) {
                bdpStartUpParam = new BdpStartUpParam();
            }
            bdpOpenHelper.getClass();
            BdpOpenHelper.LIZ(str, bdpStartUpParam, bdpAppStatusListener);
        } else {
            Bdp.getInst().open(str, bdpStartUpParam, bdpAppStatusListener);
        }
        MiniAppLaunchSpUtil.updateLastLaunchTime(context, schemaInfo);
    }
}
