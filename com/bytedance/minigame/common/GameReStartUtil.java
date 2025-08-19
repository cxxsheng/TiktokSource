package com.bytedance.minigame.common;

import X.C483820IrR;
import android.app.Application;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameReStartUtil {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final void reStartGame(BdpAppContext bdpAppContext) {
            String schema;
            Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
            Application applicationContext = bdpAppContext.getApplicationContext();
            String appId = bdpAppContext.getAppInfo().getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null && (schema = schemeInfo.toSchema()) != null) {
                str = schema;
            }
            C483820IrR.LJI(applicationContext, appId, str);
        }
    }
}
