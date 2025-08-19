package com.bytedance.ies.bullet.service.monitor;

import X.C1525940phd;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AbsBulletMonitorCallback {
    public static final /* synthetic */ int c = 0;
    public BulletContext a;
    public final C1525940phd b = new IBulletLifeCycleV2.Base() { // from class: X.0phd
    };

    public long LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return 0L;
    }

    public void LJFF(BulletContext context, Integer num, Float f) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJII(IBulletContainer monitorContainer) {
        Intrinsics.checkNotNullParameter(monitorContainer, "monitorContainer");
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ(Long l) {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI(String eventName, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public void LJIIL() {
    }

    public void LJIILIIL() {
    }

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public void LJIILLIIL(long j, boolean z) {
    }

    public void LJIIZILJ(ErrStage errStage, String errMessage, boolean z) {
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
    }

    public void LJIJ() {
    }

    public void LJIJI() {
    }

    public void LJIJJ() {
    }

    public void LJIJJLI() {
    }

    public void LJIL() {
    }

    public void LJJ() {
    }

    public void LJJI(IBulletContainer monitorContainer) {
        Intrinsics.checkNotNullParameter(monitorContainer, "monitorContainer");
    }

    public void LJJIFFI() {
    }

    public void LJJII() {
    }

    public void LJJIIJ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJJIIJZLJL() {
    }

    public void LJJIIZ() {
    }

    public void LJJIIZI() {
    }

    public void onPrepareTemplateBegin() {
    }

    public void onPrepareTemplateEnd() {
    }

    public void onWebLoadUrl() {
    }

    public void onWebPageFinished() {
    }

    public void onWebPageStarted() {
    }

    public enum ErrStage {
        Container("bullet"),
        Engine("engine"),
        Plugin("plugin"),
        Business("business"),
        RL("resource");

        public final String tag;

        public final String getTag() {
            return this.tag;
        }

        ErrStage(String str) {
            this.tag = str;
        }
    }

    public IBulletLifeCycleV2.Base LIZIZ() {
        return this.b;
    }

    public Map<String, Long> LIZ() {
        return new LinkedHashMap();
    }

    public final BulletContext LIZJ() {
        BulletContext bulletContext = this.a;
        if (bulletContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBulletContext");
            return null;
        }
        return bulletContext;
    }

    public final String LJ() {
        BulletContext bulletContext = this.a;
        if (bulletContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBulletContext");
            bulletContext = null;
        }
        return bulletContext.getSessionId();
    }

    public void LJI(BulletContext context) {
        MonitorSettingsConfig monitorSettingsConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.a != null) {
            return;
        }
        this.a = context;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (monitorSettingsConfig = (MonitorSettingsConfig) iBulletSettingsService.obtainSettings(MonitorSettingsConfig.class)) != null && !monitorSettingsConfig.LJFF()) {
            context.setMonitorCallback(new AbsBulletMonitorCallback());
        }
    }

    public void LJJIII(String key, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke();
    }
}
