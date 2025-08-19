package com.ss.android.ugc.aweme.familiar.notice.component;

import X.C039G;
import X.C0O4K;
import X.C1022180cb7;
import X.C1D5G;
import X.C20286214Jd;
import X.InterfaceC1005100c9Z;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes36.dex */
public final class FamiliarDotTopComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "FamiliarDotTopComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean z2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C20286214Jd c20286214Jd = C20286214Jd.LIZ;
            c20286214Jd.getClass();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (!C20286214Jd.LIZJ.LIZ(c20286214Jd, C20286214Jd.LIZIZ[0]) && !C20286214Jd.LJI) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                callResult.value = Boolean.valueOf(z2);
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                C20286214Jd.LJI = true;
                String stringValue = SettingsManager.getInstance().getStringValue("familiar_main_tab_bubble_settings", "朋友搬到这里了");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_familiar", stringValue, 5);
                c1022180cb7.LIZJ = 3;
                c1022180cb7.LIZLLL = false;
                c1022180cb7.LIZIZ = "familiar_move_guide_bubble";
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.14Je
                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                            LifecycleOwner lifecycleOwner;
                            C20286214Jd.LIZ.getClass();
                            ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if (currentActivity instanceof LifecycleOwner) {
                                lifecycleOwner = (LifecycleOwner) currentActivity;
                            } else {
                                lifecycleOwner = null;
                            }
                            if (lifecycleOwner != null) {
                                TabRouteConfig tabRouteConfig = new TabRouteConfig("FamiliarMainTabBubbleManager", "click_guide_bubble", "FamiliarMainTabBubbleManager_onGuideClick_top", 0);
                                C788130Up6.LIZ.getClass();
                                InterfaceC2209271BRy interfaceC2209271BRy = (InterfaceC2209271BRy) C788130Up6.LJFF(InterfaceC2209271BRy.class, lifecycleOwner);
                                if (interfaceC2209271BRy != null) {
                                    interfaceC2209271BRy.Nt0("click", tabRouteConfig);
                                }
                            }
                            C20286214Jd.LIZ("click");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            C20286214Jd c20286214Jd2 = C20286214Jd.LIZ;
                            c20286214Jd2.getClass();
                            C19511611Ff c19511611Ff = C20286214Jd.LIZJ;
                            KProperty<?>[] kPropertyArr = C20286214Jd.LIZIZ;
                            c19511611Ff.LIZIZ(c20286214Jd2, kPropertyArr[0], true);
                            C20286214Jd.LIZLLL = true;
                            C20286214Jd.LJI = false;
                            C20286214Jd.LJ.LIZIZ(c20286214Jd2, kPropertyArr[1], System.currentTimeMillis());
                            C20286214Jd.LIZ("show");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failType) {
                            Intrinsics.checkNotNullParameter(failType, "failType");
                            C20286214Jd.LIZ.getClass();
                            C20286214Jd.LJI = false;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("bubble failed ");
                            sb.append(failType);
                            String str = StringBuilderCache.release(sb);
                            Intrinsics.checkNotNullParameter(str, "str");
                        }
                    });
                }
            }
        }
    }
}
