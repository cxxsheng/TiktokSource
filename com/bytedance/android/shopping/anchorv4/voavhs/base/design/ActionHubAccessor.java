package com.bytedance.android.shopping.anchorv4.voavhs.base.design;

import X.C321390Cc2;
import X.C323940Cg9;
import X.InterfaceC319430CXi;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface ActionHubAccessor {
    InterfaceC319430CXi actionHub();

    Action associatedAction();

    Object descriptionVO();

    void dispatchPossibleShow();

    String getOnLimitClickBindKey(Action action);

    void setActionHub(InterfaceC319430CXi interfaceC319430CXi);

    public static final class DefaultImpls {
        public static void LIZIZ(ActionHubAccessor actionHubAccessor) {
            InterfaceC319430CXi interfaceC319430CXiActionHub = actionHubAccessor.actionHub();
            if (interfaceC319430CXiActionHub != null) {
                interfaceC319430CXiActionHub.G(actionHubAccessor.associatedAction(), actionHubAccessor.descriptionVO());
            }
        }

        public static String LIZJ(Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            String id = action.getId();
            if (id == null) {
                return null;
            }
            switch (id.hashCode()) {
                case -262296112:
                    if (!id.equals("action_enter_cart")) {
                        return null;
                    }
                    return "bind_key_promotion_detail_bottom";
                case -261812826:
                    if (!id.equals("action_enter_shop")) {
                        return null;
                    }
                    return "bind_key_promotion_detail_bottom";
                case 198295501:
                    if (!id.equals("action_im")) {
                        return null;
                    }
                    return "bind_key_promotion_detail_bottom";
                case 1852186877:
                    if (!id.equals("action_buy")) {
                        return null;
                    }
                    return "bind_key_promotion_detail_bottom";
                case 1852202900:
                    if (!id.equals("action_sku")) {
                        return null;
                    }
                    return "bind_key_promotion_detail_bottom";
                default:
                    return null;
            }
        }

        public static void LIZ(final ActionHubAccessor actionHubAccessor, final View theView, final Action action) {
            Intrinsics.checkNotNullParameter(theView, "theView");
            if (action == null) {
                return;
            }
            String refId = action.getRefId();
            if (refId != null) {
                theView.setTag(refId);
            }
            C321390Cc2.LIZIZ(theView, null, actionHubAccessor.getOnLimitClickBindKey(action), new Function1<View, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor$configPossibleAction$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    Function0<Unit> function0I;
                    boolean zOptBoolean;
                    JSONObject jSONObjectOrNull;
                    final View it = view;
                    Intrinsics.checkNotNullParameter(it, "it");
                    LoginUtil loginUtil = LoginUtil.INSTANCE;
                    Context context = theView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String id = action.getId();
                    final ActionHubAccessor actionHubAccessor2 = actionHubAccessor;
                    final Action action2 = action;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor$configPossibleAction$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            InterfaceC319430CXi interfaceC319430CXiActionHub = actionHubAccessor2.actionHub();
                            if (interfaceC319430CXiActionHub != null) {
                                interfaceC319430CXiActionHub.h0(it, action2, actionHubAccessor2.descriptionVO());
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    InterfaceC319430CXi interfaceC319430CXiActionHub = actionHubAccessor.actionHub();
                    if (interfaceC319430CXiActionHub != null) {
                        function0I = interfaceC319430CXiActionHub.I(action);
                    } else {
                        function0I = null;
                    }
                    String checkParams = action.getCheckParams();
                    if (checkParams != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(checkParams)) != null) {
                        zOptBoolean = jSONObjectOrNull.optBoolean("check_login");
                    } else {
                        zOptBoolean = false;
                    }
                    loginUtil.getClass();
                    if (function0I != null) {
                        function0I.invoke();
                    }
                    if (zOptBoolean) {
                        Activity activityLIZ = C323940Cg9.LIZ(context);
                        if (activityLIZ != null) {
                            String str = LoginUtil.LIZ.get(id);
                            if (str != null) {
                                loginUtil.checkLogin(activityLIZ, "", "livesdk_click_product", str, function0);
                            } else {
                                loginUtil.checkLogin(activityLIZ, "", "livesdk_click_product", "", function0);
                            }
                        }
                    } else {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
