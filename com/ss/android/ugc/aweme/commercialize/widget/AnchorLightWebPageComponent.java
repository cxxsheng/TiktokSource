package com.ss.android.ugc.aweme.commercialize.widget;

import X.C0W42;
import X.C1329330kaW;
import X.C1340550ksc;
import X.C146D;
import X.C1552100qNp;
import X.C1556000qU7;
import X.C1556240qUV;
import X.C1556250qUW;
import X.InterfaceC1556050qUC;
import X.InterfaceC1557270qWA;
import X.InterfaceC944310aZW;
import X.RunnableC1556350qUg;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.views.AdBottomSheetContainer;
import com.ss.android.ugc.aweme.commercialize.widget.AnchorLightWebPageComponent;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeQuickModuleDegradeExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS59S1300000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class AnchorLightWebPageComponent extends BaseAdFeedComponent {
    public static final /* synthetic */ int C = 0;
    public C1556000qU7 A;
    public final RunnableC1556350qUg B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.ANCHOR_LIGHT_WEB_PAGE;
    }

    public final void LJJLIIIJLJLI() {
        Fragment fragment;
        FragmentActivity activity;
        if (this.A != null && (fragment = this.a.getFragment()) != null && (activity = fragment.getActivity()) != null) {
            C1329330kaW.LIZLLL(activity);
            this.A = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        EventBusWrapper.register(this);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            if (fragment.getActivity() != null && FeedPinchService.INSTANCE.isUnderPinchDependentActivity(fragment.getActivity(), this.a.getEventType())) {
                return;
            }
            if (NunkiOptAB.LIZ()) {
                LJJLIIIJL();
            } else {
                if (BizDegradeStrategy.LIZ("enable_feed_anchor_degrade")) {
                    return;
                }
                LJJLIIIJL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        EventBusWrapper.unregister(this);
        if (NunkiOptAB.LIZ()) {
            if (((Set) AwemeQuickModuleDegradeExp.LIZJ.getValue()).isEmpty()) {
                LJJLIIIJLJLI();
            }
        } else {
            if (BizDegradeStrategy.LIZ("enable_feed_anchor_degrade")) {
                return;
            }
            LJJLIIIJLJLI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLIIIJJIZ() {
        final FragmentActivity activity;
        Aweme aweme = this.a.getAweme();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            C1340550ksc.LIZ.getClass();
            String strLJFF = C1340550ksc.LJFF(aweme);
            if (strLJFF == null) {
                return;
            }
            Map mapLIZ = C0W42.LIZ(aweme);
            C1556250qUW c1556250qUW = new C1556250qUW();
            c1556250qUW.LIZ(new ALambdaS59S1300000_31(strLJFF, (String) mapLIZ, (Map<String, String>) activity, (FragmentActivity) aweme, (Aweme) 6));
            C1556240qUV params = (C1556240qUV) c1556250qUW.LIZ;
            Intrinsics.checkNotNullParameter(params, "params");
            C1556000qU7 c1556000qU7LIZ = C1329330kaW.LIZ(activity);
            if (c1556000qU7LIZ == null) {
                c1556000qU7LIZ = C1329330kaW.LIZJ(activity, params);
            }
            this.A = c1556000qU7LIZ;
            c1556000qU7LIZ.setCallback(new InterfaceC1556050qUC() { // from class: X.0qUZ
                @Override // X.InterfaceC1556050qUC
                public final void LIZ() {
                }

                @Override // X.InterfaceC1556050qUC
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1556050qUC
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1556050qUC
                public final void onHidden() {
                }

                @Override // X.InterfaceC1556050qUC
                public final void LIZLLL() {
                    FragmentActivity fragmentActivity = activity;
                    final AnchorLightWebPageComponent anchorLightWebPageComponent = this;
                    TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0qUp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1673830tYA<String> c1673830tYA;
                            String aid;
                            AnchorLightWebPageComponent anchorLightWebPageComponent2 = anchorLightWebPageComponent;
                            AdFeedPlayerVM adFeedPlayerVM = anchorLightWebPageComponent2.d;
                            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.n) != null) {
                                Aweme aweme2 = anchorLightWebPageComponent2.a.getAweme();
                                if (aweme2 != null) {
                                    aid = aweme2.getAid();
                                } else {
                                    aid = null;
                                }
                                c1673830tYA.setValue(aid);
                            }
                        }
                    });
                }

                @Override // X.InterfaceC1556050qUC
                public final void LJ() {
                    FragmentActivity fragmentActivity = activity;
                    final AnchorLightWebPageComponent anchorLightWebPageComponent = this;
                    TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0qUr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1673830tYA<String> c1673830tYA;
                            String aid;
                            AnchorLightWebPageComponent anchorLightWebPageComponent2 = anchorLightWebPageComponent;
                            AdFeedPlayerVM adFeedPlayerVM = anchorLightWebPageComponent2.d;
                            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
                                Aweme aweme2 = anchorLightWebPageComponent2.a.getAweme();
                                if (aweme2 != null) {
                                    aid = aweme2.getAid();
                                } else {
                                    aid = null;
                                }
                                c1673830tYA.setValue(aid);
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJL() {
        /*
            r18 = this;
            r2 = r18
            X.146D r0 = r2.a
            com.ss.android.ugc.aweme.feed.model.Aweme r11 = r0.getAweme()
            X.146D r0 = r2.a
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            if (r0 == 0) goto L9e
            androidx.fragment.app.FragmentActivity r10 = r0.getActivity()
            if (r10 == 0) goto L9e
            X.0ksc r0 = X.C1340550ksc.LIZ
            r0.getClass()
            java.lang.String r8 = X.C1340550ksc.LJFF(r11)
            if (r8 != 0) goto L22
            return
        L22:
            java.util.Map r9 = X.C0W42.LIZ(r11)
            X.0qUW r0 = new X.0qUW
            r0.<init>()
            kotlin.jvm.internal.ALambdaS59S1300000_31 r7 = new kotlin.jvm.internal.ALambdaS59S1300000_31
            r12 = 7
            r7.<init>(r8, r9, r10, r11, r12)
            r0.LIZ(r7)
            T r0 = r0.LIZ
            X.0qUV r0 = (X.C1556240qUV) r0
            X.C1329330kaW.LIZJ(r10, r0)
            r3 = 1
            r14 = 0
            if (r11 == 0) goto L9f
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r11.getAnchorInfo()
            if (r0 == 0) goto L9f
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L9f
            int r7 = r0.intValue()
            java.lang.String r12 = "10004"
            java.util.ArrayList<java.lang.String> r0 = X.C010C.LIZ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8f
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = "anchor_preload_opt_except_list"
            java.lang.String r1 = r1.getStringValue(r0, r12)     // Catch: java.lang.Throwable -> L67
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L67
            goto L74
        L67:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r1 = "c.s.a.u.aw.set1.anc82"
            java.lang.String r0 = "shoexc5"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r4)
            r1 = r12
        L74:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L7b
            r12 = r1
        L7b:
            java.util.ArrayList<java.lang.String> r1 = X.C010C.LIZ
            java.lang.String r0 = ","
            java.lang.String[] r13 = new java.lang.String[]{r0}
            r16 = 6
            r17 = 0
            r15 = r14
            java.util.List r0 = kotlin.text.StringsKt.split$default(r12, r13, r14, r15, r16, r17)
            r1.addAll(r0)
        L8f:
            java.util.ArrayList<java.lang.String> r1 = X.C010C.LIZ
            java.lang.String r0 = java.lang.String.valueOf(r7)
            boolean r0 = r1.contains(r0)
            if (r0 != r3) goto L9f
        L9b:
            r2.LJJLIIIJJIZ()
        L9e:
            return
        L9f:
            java.lang.String r0 = "sslocal://micro"
            r3 = 2
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r14, r3, r1)
            if (r0 != 0) goto Lb1
            java.lang.String r0 = "aweme://studio/upload"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r14, r3, r1)
            if (r0 == 0) goto Lc0
        Lb1:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.AdH5OptUnNeedAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc0
            return
        Lc0:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.AdH5OptNoPreloadAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L9b
            if (r11 == 0) goto L9e
            java.lang.String r3 = r11.getAid()
            if (r3 == 0) goto L9e
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            X.0qUg r0 = r2.B
            r1.<init>(r0)
            X.C1556000qU7.x = r3
            java.util.Map<java.lang.String, java.lang.ref.WeakReference<java.lang.Runnable>> r0 = X.C1556000qU7.y
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.widget.AnchorLightWebPageComponent.LJJLIIIJL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qUg] */
    public AnchorLightWebPageComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new Runnable() { // from class: X.0qUg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLIIIJJIZ();
            }
        };
    }

    @Subscribe
    public final void onJsBridgeEvent(C1552100qNp c1552100qNp) throws JSONException {
        IESJsBridge iesJsBridge;
        double dDoubleValue;
        boolean z;
        C1556000qU7 c1556000qU7;
        DMTJsBridge dMTJsBridge;
        if (c1552100qNp == null) {
            return;
        }
        if ((ActivityStack.getValidTopActivity() instanceof InterfaceC1557270qWA) && TextUtils.equals(c1552100qNp.LIZ, "openLightLandingPage")) {
            return;
        }
        Object obj = c1552100qNp.LIZLLL;
        Object obj2 = null;
        if (!(obj instanceof DMTJsBridge) || (dMTJsBridge = (DMTJsBridge) obj) == null || (iesJsBridge = dMTJsBridge.getIesJsBridge()) == null) {
            Object obj3 = c1552100qNp.LIZLLL;
            if (obj3 instanceof IESJsBridge) {
                iesJsBridge = (IESJsBridge) obj3;
            } else {
                iesJsBridge = null;
            }
        }
        String str = c1552100qNp.LIZ;
        if (Intrinsics.areEqual(str, "closeLightLandingPage")) {
            C1556000qU7 c1556000qU72 = this.A;
            if (c1556000qU72 != null && c1556000qU72.LIZJ() && (c1556000qU7 = this.A) != null) {
                c1556000qU7.LIZIZ();
            }
            if (iesJsBridge != null) {
                iesJsBridge.invokeJsCallback(c1552100qNp.LIZJ, new JSONObject(MapsKt__MapsJVMKt.mapOf(new Pair("code", 1))));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "updateWebViewPresentedHeight")) {
            return;
        }
        JSONObject jSONObject = c1552100qNp.LIZIZ;
        if (jSONObject != null) {
            obj2 = jSONObject.get("height");
        }
        Double d = (Double) obj2;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.9d;
        }
        C1556000qU7 c1556000qU73 = this.A;
        if (c1556000qU73 != null && c1556000qU73.n) {
            if (dDoubleValue == 0.0d) {
                c1556000qU73.LIZIZ();
            } else {
                AdBottomSheetContainer mBottomSheet = c1556000qU73.getMBottomSheet();
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = mBottomSheet.b;
                if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && dDoubleValue == 0.9d) {
                    BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = mBottomSheet.b;
                    if (bottomSheetBehavior2 != null) {
                        bottomSheetBehavior2.setState(3);
                    }
                } else {
                    BottomSheetBehavior<FrameLayout> bottomSheetBehavior3 = mBottomSheet.b;
                    if (bottomSheetBehavior3 != null && bottomSheetBehavior3.getState() == 3 && dDoubleValue == 0.6d) {
                        mBottomSheet.LIZIZ();
                    }
                }
            }
        }
        if (iesJsBridge == null) {
            return;
        }
        iesJsBridge.invokeJsCallback(c1552100qNp.LIZJ, new JSONObject(MapsKt__MapsJVMKt.mapOf(new Pair("code", 1))));
    }
}
