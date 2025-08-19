package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component;

import X.C039G;
import X.C03LH;
import X.C0O4K;
import X.C582920Mmt;
import X.C589050Mwm;
import X.C592460N5l;
import X.C593130N8a;
import X.C593180N8f;
import X.InterfaceC593150N8c;
import X.InterfaceC593240N8l;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabPerfAbility;
import com.bytedance.android.shopping.mall.homepage.multitab.service.ECMultiTabService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMTHybridPageMobComponent extends MallBaseComponent<C593130N8a, C582920Mmt> implements InterfaceC593240N8l {
    public static final /* synthetic */ Collection g;
    public Long b;
    public Long c;
    public Boolean d;
    public Long e;
    public boolean f;

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, MallPageState.VISIBILITY_CHANGED, false, "visibilityChanged"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "ECMTHybridPageMobComponent";
    }

    @Override // X.InterfaceC593240N8l
    public final void onLoadSuccess(View view) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadStatus[] $VALUES;
        public static final LoadStatus FAIL;
        public static final LoadStatus SUCCESS;
        public final int value;

        public static EnumEntries<LoadStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LoadStatus[] values() {
            return (LoadStatus[]) $VALUES.clone();
        }

        static {
            LoadStatus loadStatus = new LoadStatus("SUCCESS", 0, 1);
            SUCCESS = loadStatus;
            LoadStatus loadStatus2 = new LoadStatus("FAIL", 1, 2);
            FAIL = loadStatus2;
            LoadStatus[] loadStatusArr = {loadStatus, loadStatus2};
            $VALUES = loadStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
        }

        public static LoadStatus valueOf(String str) {
            return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
        }

        public LoadStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.InterfaceC593240N8l
    public final void LIZIZ() throws JSONException {
        long jLongValue;
        LoadStatus loadStatus = LoadStatus.FAIL;
        Long l = getViewModel().f;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = this.e;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        LJFF(loadStatus, jLongValue, jLongValue2, null, 0L);
    }

    @Override // X.InterfaceC593240N8l
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        long jLongValue;
        long jLongValue2;
        Long lValueOf = null;
        if (jSONObject != null) {
            Long lValueOf2 = Long.valueOf(jSONObject.optLong("C_draw_end_lepus"));
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("C_STRAIGHT_SUCCESS"));
            lValueOf = Long.valueOf(jSONObject.optLong("T_INTERACTIVE"));
            if (numValueOf != null && numValueOf.intValue() > 0) {
                this.b = lValueOf2;
            }
        }
        this.c = lValueOf;
        if (this.d != null) {
            LoadStatus loadStatus = LoadStatus.SUCCESS;
            Long l = getViewModel().f;
            long jLongValue3 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Long l2 = this.e;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            Long l3 = this.b;
            Long l4 = this.c;
            if (l4 != null) {
                jLongValue3 = l4.longValue();
            }
            LJFF(loadStatus, jLongValue, jLongValue2, l3, jLongValue3);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) throws JSONException {
        C593180N8f c593180N8f;
        Boolean bool;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        InterfaceC593150N8c interfaceC593150N8c;
        if (i == 101) {
            EzMallMultiTab.INSTANCE.getClass();
            LifecycleOwner lifecycleOwner = EzMallMultiTab.LIZ;
            if (lifecycleOwner != null && (interfaceC593150N8c = (InterfaceC593150N8c) ECMultiTabService.LIZ().get(InterfaceC593150N8c.class, lifecycleOwner)) != null) {
                interfaceC593150N8c.CA(this);
            }
            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner != null) {
                getViewModel().h.observe(mainActivityLifecycleOwner, new C03LH(new ALambdaS898S0100000_14(this, 557)));
                return;
            }
            return;
        }
        if (i == 102 && (c039g instanceof C593180N8f) && (c593180N8f = (C593180N8f) c039g) != null && (bool = c593180N8f.LJ) != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (zBooleanValue && this.d == null) {
                this.e = Long.valueOf(System.currentTimeMillis());
            }
            this.d = Boolean.valueOf(zBooleanValue);
            if (!this.f && this.c != null) {
                LoadStatus loadStatus = LoadStatus.SUCCESS;
                Long l = getViewModel().f;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l2 = this.e;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                Long l3 = this.b;
                Long l4 = this.c;
                if (l4 != null) {
                    jLongValue3 = l4.longValue();
                } else {
                    jLongValue3 = 0;
                }
                LJFF(loadStatus, jLongValue, jLongValue2, l3, jLongValue3);
            }
        }
    }

    public final void LJFF(LoadStatus loadStatus, long j, long j2, Long l, long j3) throws JSONException {
        IECMultiTabPerfAbility iECMultiTabPerfAbilityTabTabPerfAbility;
        long jLongValue;
        this.f = true;
        long jLongValue2 = 0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.putOpt("type", "LYNX_RENDER_LOG");
            jSONObject.putOpt("tab_id", getViewModel().d);
            jSONObject.putOpt("status", Integer.valueOf(loadStatus.getValue()));
            jSONObject.putOpt("t_open_time", Long.valueOf(j));
            jSONObject.putOpt("t_real_open_time", Long.valueOf(j2));
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.putOpt("t_list_first_screen", Long.valueOf(jLongValue));
            jSONObject.putOpt("t_list_real_first_screen", Long.valueOf(j3));
            jSONObject.putOpt("template_url", getViewModel().a.LIZ);
            jSONObject.putOpt(Scene.SCENE_SERVICE, "mall_hybrid");
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(LIZJ());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c0.d0", pageFinderVia).entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
            C589050Mwm c589050Mwm = C589050Mwm.LIZ;
            C592460N5l.LIZ.getClass();
            C589050Mwm.LIZIZ(c589050Mwm, jSONObject, C592460N5l.LIZ().LJIILLIIL(), false, 12);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.cha1.hy.com3.ecm52", "rper2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mall webcast handleLoadSuccess: ");
            sb.append(e.getMessage());
            EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
        }
        if (loadStatus == LoadStatus.SUCCESS && (iECMultiTabPerfAbilityTabTabPerfAbility = EzMallMultiTab.INSTANCE.tabTabPerfAbility()) != null) {
            String str = getViewModel().d;
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(j2);
            if (l != null) {
                jLongValue2 = l.longValue();
            }
            iECMultiTabPerfAbilityTabTabPerfAbility.trackerTabFirstScreenWithTabId(str, lValueOf, lValueOf2, Long.valueOf(jLongValue2), Long.valueOf(j3));
        }
    }
}
