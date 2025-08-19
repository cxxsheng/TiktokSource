package com.ss.android.ugc.aweme.tools.external.ma;

import X.C039G;
import X.C0O4K;
import X.C0XIN;
import X.C0XNK;
import X.C1302550jtK;
import X.C1345620l0n;
import X.C1345650l0q;
import X.C1BSL;
import X.C788130Up6;
import X.InterfaceC1145560fo7;
import X.InterfaceC1303320juZ;
import X.InterfaceC1303350juc;
import X.InterfaceC1345630l0o;
import X.InterfaceC1345640l0p;
import X.InterfaceC21634319es;
import X.InterfaceC714370RtQ;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IRecordFragmentAbility;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes22.dex */
public final class MARecordSceneComponent extends BaseComponent<Object> implements InterfaceC21634319es, InterfaceC1145560fo7, InterfaceC714370RtQ, InterfaceC1303350juc, InterfaceC1303320juZ {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 974));

    static {
        ArrayList arrayList = new ArrayList(5);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(103, 0, State.ON_ACTIVITY_RESULT, false, "onActivityResult"));
        arrayList.add(new C0O4K(104, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
        arrayList.add(new C0O4K(105, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MARecordSceneComponent";
    }

    public static boolean LLFZ() {
        IABTestService iABTestServiceAbTestService;
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orDefault$default2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
        if (orDefault$default2 != null && (iABTestServiceAbTestService = orDefault$default2.abTestService()) != null && iABTestServiceAbTestService.enableVideoRecordFragment() && (orDefault$default = IExternalService.Companion.getOrDefault$default(companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null && iRecordPageFragmentServiceRecordPageFragmentService.isVideoRecordFragmentInStack()) {
            return true;
        }
        return false;
    }

    public static boolean LLI() {
        IABTestService iABTestServiceAbTestService;
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orDefault$default2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
        if (orDefault$default2 != null && (iABTestServiceAbTestService = orDefault$default2.abTestService()) != null && iABTestServiceAbTestService.enableVideoRecordFragment() && (orDefault$default = IExternalService.Companion.getOrDefault$default(companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null && iRecordPageFragmentServiceRecordPageFragmentService.isVideoRecordFragmentVisible()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService2;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService3;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (LLFZ()) {
            if (!intent.hasExtra("multi_publish_id") && !intent.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT")) {
                if (!intent.hasExtra("extra_from_save_draft_back_to_record") && !intent.hasExtra("return_shoot_page_when_publish_directly")) {
                    IExternalService.Companion companion = IExternalService.Companion;
                    IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
                    if (orDefault$default != null && (iRecordPageFragmentServiceRecordPageFragmentService2 = orDefault$default.recordPageFragmentService()) != null && iRecordPageFragmentServiceRecordPageFragmentService2.isVideoRecordFragmentInStack()) {
                        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                        if (iMPFPageAbility != null) {
                            iMPFPageAbility.Y50();
                        }
                        IExternalService orDefault$default2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
                        if (orDefault$default2 == null || (iRecordPageFragmentServiceRecordPageFragmentService3 = orDefault$default2.recordPageFragmentService()) == null) {
                            return false;
                        }
                        return iRecordPageFragmentServiceRecordPageFragmentService3.onNewIntent(intent);
                    }
                } else {
                    IExternalService orDefault$default3 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
                    if (orDefault$default3 != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default3.recordPageFragmentService()) != null) {
                        iRecordPageFragmentServiceRecordPageFragmentService.resetRecordFragment();
                        return false;
                    }
                }
            } else {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                IRecordFragmentAbility iRecordFragmentAbility = (IRecordFragmentAbility) C788130Up6.LJFF(IRecordFragmentAbility.class, activity);
                if (iRecordFragmentAbility != null) {
                    iRecordFragmentAbility.JF0(true);
                    iRecordFragmentAbility.updateMainRootViewPagerVisibility(true);
                    iRecordFragmentAbility.removeRecordFragment(false);
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1303320juZ
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        if (LLI() && (orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null) {
            return iRecordPageFragmentServiceRecordPageFragmentService.onKeyLongPress(i, keyEvent);
        }
        return false;
    }

    @Override // X.InterfaceC1303350juc
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        if (LLI() && (orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null) {
            return iRecordPageFragmentServiceRecordPageFragmentService.onKeyUp(i, keyEvent);
        }
        return false;
    }

    @Override // X.InterfaceC714370RtQ
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean zOnKeyDown;
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        String string = null;
        if (LLI() && (orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null) {
            zOnKeyDown = iRecordPageFragmentServiceRecordPageFragmentService.onKeyDown(i, keyEvent);
        } else {
            zOnKeyDown = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnKeyDown);
        Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (zBooleanValue) {
            C0XNK c0xnk = C0XNK.LJII;
            String[] strArr = new String[2];
            strArr[0] = String.valueOf(i);
            if (keyEvent != null) {
                string = keyEvent.toString();
            }
            strArr[1] = string;
            c0xnk.LJIILIIL("onKeyDown", false, strArr);
        }
        return zBooleanValue;
    }

    @Override // X.InterfaceC1145560fo7
    public final boolean onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (LLFZ() && (orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null) {
            return iRecordPageFragmentServiceRecordPageFragmentService.onRequestPermissionsResult(i, permissions, grantResults);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IRecordFragmentAbility iRecordFragmentAbility;
        C1302550jtK c1302550jtK;
        Configuration configuration;
        IExternalService orDefault$default;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        Intent intent;
        IExternalService orDefault$default2;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService2;
        C1345620l0n c1345620l0n;
        InterfaceC1345630l0o interfaceC1345630l0o;
        InterfaceC1345640l0p interfaceC1345640l0p;
        C0XIN c0xin;
        InterfaceC1345630l0o interfaceC1345630l0o2;
        InterfaceC1345640l0p interfaceC1345640l0p2;
        C0XIN c0xin2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            KeyEventDispatcher.Component activity = getActivity();
            if ((activity instanceof C0XIN) && (c0xin2 = (C0XIN) activity) != null) {
                c0xin2.registerActivityOnKeyDownListener(this);
            }
            KeyEventDispatcher.Component activity2 = getActivity();
            if ((activity2 instanceof InterfaceC1345640l0p) && (interfaceC1345640l0p2 = (InterfaceC1345640l0p) activity2) != null) {
                interfaceC1345640l0p2.registerActivityOnKeyUpListener(this);
            }
            KeyEventDispatcher.Component activity3 = getActivity();
            if ((activity3 instanceof InterfaceC1345630l0o) && (interfaceC1345630l0o2 = (InterfaceC1345630l0o) activity3) != null) {
                interfaceC1345630l0o2.registerActivityOnKeyLongPressListener(this);
                return;
            }
            return;
        }
        if (i == 102) {
            KeyEventDispatcher.Component activity4 = getActivity();
            if ((activity4 instanceof C0XIN) && (c0xin = (C0XIN) activity4) != null) {
                c0xin.unRegisterActivityOnKeyDownListener(this);
            }
            KeyEventDispatcher.Component activity5 = getActivity();
            if ((activity5 instanceof InterfaceC1345640l0p) && (interfaceC1345640l0p = (InterfaceC1345640l0p) activity5) != null) {
                interfaceC1345640l0p.unRegisterActivityOnKeyUpListener(this);
            }
            KeyEventDispatcher.Component activity6 = getActivity();
            if ((activity6 instanceof InterfaceC1345630l0o) && (interfaceC1345630l0o = (InterfaceC1345630l0o) activity6) != null) {
                interfaceC1345630l0o.unRegisterActivityOnKeyLongPressListener(this);
                return;
            }
            return;
        }
        if (i == 103) {
            if (bundle != null) {
                int i2 = bundle.getInt("onActivityResult_requestCode");
                int i3 = bundle.getInt("onActivityResult_resultCode");
                if ((c039g instanceof C1345620l0n) && (c1345620l0n = (C1345620l0n) c039g) != null) {
                    intent = c1345620l0n.LIZ;
                } else {
                    intent = null;
                }
                EventBus.getDefault().post(new C1345650l0q(i2, i3, intent));
                if (LLFZ() && (orDefault$default2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService2 = orDefault$default2.recordPageFragmentService()) != null) {
                    iRecordPageFragmentServiceRecordPageFragmentService2.onActivityResult(i2, i3, intent);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 104) {
            if ((c039g instanceof C1302550jtK) && (c1302550jtK = (C1302550jtK) c039g) != null && (configuration = c1302550jtK.LIZ) != null && LLFZ() && (orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null)) != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null) {
                iRecordPageFragmentServiceRecordPageFragmentService.onConfigurationChanged(configuration);
                return;
            }
            return;
        }
        if (i == 105 && (iRecordFragmentAbility = (IRecordFragmentAbility) this.a.getValue()) != null) {
            iRecordFragmentAbility.I01();
        }
    }
}
