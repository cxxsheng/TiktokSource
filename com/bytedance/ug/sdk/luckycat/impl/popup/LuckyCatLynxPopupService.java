package com.bytedance.ug.sdk.luckycat.impl.popup;

import O.O;
import X.C1155410g40;
import X.C1155470g46;
import X.C1156650g60;
import X.C1156710g66;
import X.C1157010g6a;
import X.C1160410gC4;
import X.InterfaceC1152050fya;
import X.InterfaceC1156690g64;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.SchemaUIConfig;
import com.bytedance.ug.sdk.luckycat.impl.popup.LuckyCatPopupFragment;
import com.bytedance.ug.sdk.luckycat.impl.popup.utils.LuckyCatPopupConfig;
import com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatLynxPopupService implements ILuckyCatLynxPopupService {
    public static final /* synthetic */ KProperty[] c;
    public final C1157010g6a a = new C1157010g6a();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(130));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyCatLynxPopupService.class), "isDebugChannel", "isDebugChannel()Z");
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ug.sdk.service.IUgService
    public final String name() {
        return "LuckyCatLynxPopupService";
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final boolean isPopupSchema(String str) {
        return C1155470g46.LJIIJJI(str);
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final void closePopup(String str) {
        InterfaceC1152050fya interfaceC1152050fyaLIZ = LuckyCatContainerIDManager.LIZ(str);
        if (interfaceC1152050fyaLIZ != null) {
            interfaceC1152050fyaLIZ.close(CloseType.CLOSE_BY_CONTAINER_ID);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final List<String> getShowingLynxPopup(Activity activity) {
        Set setKeySet;
        Map map = (Map) ((LinkedHashMap) LuckyCatContainerIDManager.LIZIZ).get(activity.toString());
        if (map != null && (setKeySet = map.keySet()) != null) {
            return CollectionsKt___CollectionsKt.toList(setKeySet);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final boolean showPopup(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback, boolean z) {
        return ILuckyCatLynxPopupService.DefaultImpls.showPopup$default(this, fragmentActivity, str, null, iLynxPopupCallback, false, 16, null);
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public final boolean showPopup(final FragmentActivity fragmentActivity, final String str, JSONObject jSONObject, final ILynxPopupCallback iLynxPopupCallback, final boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            if (iLynxPopupCallback != null) {
                iLynxPopupCallback.onLoadFailed(91002, "schema is null");
            }
            C1160410gC4.LIZJ("LuckyCatLynxPopupService", "showPopup, schema is null");
            return false;
        }
        if (!C1155470g46.LJIIJJI(str)) {
            if (iLynxPopupCallback != null) {
                iLynxPopupCallback.onLoadFailed(91003, "is not popup schema");
            }
            C1160410gC4.LIZJ("LuckyCatLynxPopupService", "showPopup, schema is not popup schema");
            return false;
        }
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (!luckyCatConfigManager.isLynxInited()) {
            if (LuckyCatConfigManager.getInstance().enableBulletContainer(str)) {
                LuckyCatConfigManager.getInstance().tryInitLynxAsync();
                LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                if (!luckyCatConfigManager2.isLynxInited()) {
                    if (iLynxPopupCallback != null) {
                        iLynxPopupCallback.onLoadFailed(91004, "Lynx not init");
                    }
                    C1160410gC4.LIZJ("LuckyCatLynxPopupService", "showPopup, lynx not init");
                    return false;
                }
            } else {
                if (iLynxPopupCallback != null) {
                    iLynxPopupCallback.onLoadFailed(91004, "Lynx not init");
                }
                C1160410gC4.LIZJ("LuckyCatLynxPopupService", "showPopup, lynx not init");
                return false;
            }
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "activity.supportFragmentManager");
        if (supportFragmentManager.isStateSaved()) {
            if (iLynxPopupCallback != null) {
                iLynxPopupCallback.onLoadFailed(91005, "activity save state");
            }
            C1160410gC4.LIZJ("LuckyCatLynxPopupService", "showPopup, activity save state");
            return false;
        }
        if (LuckyCatConfigManager.getInstance().enableBulletContainer(str)) {
            return C1155410g40.b.showPopup(fragmentActivity, str, jSONObject, iLynxPopupCallback, z);
        }
        final C1156650g60 c1156650g60 = new C1156650g60(fragmentActivity, str, iLynxPopupCallback, jSONObject);
        final String str2 = c1156650g60.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPopup is called, containerId = ");
        sb.append(str2);
        sb.append(", preload = ");
        SchemaUIConfig schemaUIConfig = c1156650g60.d;
        if (schemaUIConfig != null && schemaUIConfig.isPreloadPopup()) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        C1160410gC4.LIZJ("LuckyCatLynxPopupService", StringBuilderCache.release(sb));
        SchemaUIConfig schemaUIConfig2 = c1156650g60.d;
        if (schemaUIConfig2 != null && schemaUIConfig2.isPreloadPopup()) {
            this.a.LIZ(c1156650g60);
            c1156650g60.h = new InterfaceC1156690g64() { // from class: X.0g61
                @Override // X.InterfaceC1156690g64
                public final void LIZ(int i, boolean z3) {
                    boolean zIsDebug;
                    boolean zBooleanValue;
                    RuntimeException runtimeException;
                    this.LIZ.a.LIZIZ(c1156650g60);
                    if (z3) {
                        FragmentManager supportFragmentManager2 = fragmentActivity.getSupportFragmentManager();
                        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager2, "activity.supportFragmentManager");
                        if (supportFragmentManager2.isStateSaved()) {
                            ILynxPopupCallback iLynxPopupCallback2 = iLynxPopupCallback;
                            if (iLynxPopupCallback2 != null) {
                                iLynxPopupCallback2.onLoadFailed(91005, "activity save state");
                            }
                            C1160410gC4.LIZJ("LuckyCatLynxPopupService", "showPopup, pageLoadEnd, activity save state");
                            return;
                        }
                        if (fragmentActivity.isFinishing()) {
                            ILynxPopupCallback iLynxPopupCallback3 = iLynxPopupCallback;
                            if (iLynxPopupCallback3 != null) {
                                iLynxPopupCallback3.onLoadFailed(91007, "activity destroyed");
                            }
                            C1160410gC4.LIZJ("LuckyCatLynxPopupService", "activity destroyed");
                            return;
                        }
                        if (fragmentActivity.isDestroyed()) {
                            ILynxPopupCallback iLynxPopupCallback4 = iLynxPopupCallback;
                            if (iLynxPopupCallback4 != null) {
                                iLynxPopupCallback4.onLoadFailed(91007, "activity destroyed");
                            }
                            C1160410gC4.LIZJ("LuckyCatLynxPopupService", "activity destroyed");
                            return;
                        }
                        if (z) {
                            Intrinsics.checkExpressionValueIsNotNull(LifecycleManager.getInstance(), "LifecycleManager.getInstance()");
                            if (!Intrinsics.areEqual(r1.getTopActivity(), fragmentActivity)) {
                                ILynxPopupCallback iLynxPopupCallback5 = iLynxPopupCallback;
                                if (iLynxPopupCallback5 != null) {
                                    iLynxPopupCallback5.onLoadFailed(91006, "activity error");
                                }
                                C1160410gC4.LIZJ("LuckyCatLynxPopupService", "showPopup, activity error");
                                return;
                            }
                        }
                        LuckyCatPopupFragment luckyCatPopupFragment = new LuckyCatPopupFragment();
                        String strLJFF = C1155470g46.LJFF(str);
                        LuckyCatPopupConfig luckyCatPopupConfigLIZ = C1156710g66.LIZ(str);
                        Bundle bundle = new Bundle();
                        bundle.putString("schema", str);
                        bundle.putString("url", strLJFF);
                        bundle.putSerializable("popup_config", luckyCatPopupConfigLIZ);
                        luckyCatPopupFragment.setArguments(bundle);
                        luckyCatPopupFragment.bindFakeLynxPopupContainer(c1156650g60);
                        try {
                            luckyCatPopupFragment.show(fragmentActivity.getSupportFragmentManager(), O.C("luckycat_lynx_popup_", str2));
                            ILynxPopupCallback iLynxPopupCallback6 = iLynxPopupCallback;
                            if (iLynxPopupCallback6 != null) {
                                iLynxPopupCallback6.onLoadSucceed();
                            }
                        } finally {
                            if (zIsDebug) {
                                if (zBooleanValue) {
                                }
                            }
                        }
                    } else {
                        C1156650g60 c1156650g602 = c1156650g60;
                        InterfaceC1155450g44 interfaceC1155450g44 = c1156650g602.e;
                        if (interfaceC1155450g44 != null) {
                            interfaceC1155450g44.destroy();
                        }
                        C0WWY.LIZJ(c1156650g602);
                        ILynxPopupCallback iLynxPopupCallback7 = iLynxPopupCallback;
                        if (iLynxPopupCallback7 != null) {
                            iLynxPopupCallback7.onLoadFailed(i, "popup lynxview load error");
                        }
                    }
                }
            };
        } else {
            LuckyCatPopupFragment luckyCatPopupFragment = new LuckyCatPopupFragment();
            String strLJFF = C1155470g46.LJFF(str);
            LuckyCatPopupConfig.Companion.getClass();
            LuckyCatPopupConfig luckyCatPopupConfigLIZ = C1156710g66.LIZ(str);
            Bundle bundle = new Bundle();
            bundle.putString("schema", str);
            bundle.putString("url", strLJFF);
            bundle.putSerializable("popup_config", luckyCatPopupConfigLIZ);
            luckyCatPopupFragment.setArguments(bundle);
            luckyCatPopupFragment.bindFakeLynxPopupContainer(c1156650g60);
            if (fragmentActivity.isFinishing()) {
                if (iLynxPopupCallback != null) {
                    iLynxPopupCallback.onLoadFailed(91007, "activity destroyed");
                }
                C1160410gC4.LIZJ("LuckyCatLynxPopupService", "activity destroyed");
                return false;
            }
            if (fragmentActivity.isDestroyed()) {
                if (iLynxPopupCallback != null) {
                    iLynxPopupCallback.onLoadFailed(91007, "activity destroyed");
                }
                C1160410gC4.LIZJ("LuckyCatLynxPopupService", "activity destroyed");
                return false;
            }
            FragmentManager supportFragmentManager2 = fragmentActivity.getSupportFragmentManager();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("luckycat_lynx_popup_");
            sb2.append(str2);
            luckyCatPopupFragment.show(supportFragmentManager2, StringBuilderCache.release(sb2));
            if (iLynxPopupCallback != null) {
                iLynxPopupCallback.onLoadSucceed();
            }
        }
        return !TextUtils.isEmpty(str2);
    }
}
