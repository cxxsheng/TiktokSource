package com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.presenter;

import X.C0XNL;
import X.C1184790gpO;
import X.C1200500hEj;
import X.C1208580hRl;
import X.C1208630hRq;
import X.C1208720hRz;
import X.C1208910hSI;
import X.C1209030hSU;
import X.C1209120hSd;
import X.C850710XIs;
import X.InterfaceC1208750hS2;
import X.InterfaceC1209220hSn;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.presenter.AiCopilotDisplayPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultClickEvent;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class AiCopilotDisplayPresenter<S> extends BaseAiCopilotPresenter<S> implements View.OnClickListener {
    public final C1209120hSd f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public final TextView Z() {
        return (TextView) this.g.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184790gpO<C1209030hSU> c1184790gpO;
        C1184790gpO<C1209030hSU> c1184790gpO2;
        super.onUnBind();
        C1208580hRl c1208580hRlV = V();
        if (c1208580hRlV != null && (c1184790gpO2 = c1208580hRlV.a) != null) {
            c1184790gpO2.removeObserver(this.f);
        }
        C1208580hRl c1208580hRlV2 = V();
        if (c1208580hRlV2 != null && (c1184790gpO = c1208580hRlV2.a) != null) {
            c1184790gpO.setValue(null);
        }
        C1208910hSI c1208910hSI = (C1208910hSI) this.b;
        if (c1208910hSI != null && c1208910hSI.d) {
            return;
        }
        IMExtKt.LJI(getView());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X(this, view);
        } else {
            OperateMonitor.onClick(view, AiCopilotDisplayPresenter.class.getName());
            X(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiCopilotDisplayPresenter(InterfaceC1208750hS2<S, C1208910hSI> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.f = new C1209120hSd(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiCopilotDisplayPresenter) this, 470));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiCopilotDisplayPresenter) this, 468));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiCopilotDisplayPresenter) this, 467));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiCopilotDisplayPresenter) this, 469));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(864));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013c  */
    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(X.C1208910hSI r10) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.presenter.AiCopilotDisplayPresenter.U(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(final C1209030hSU c1209030hSU) {
        String str;
        CharSequence charSequence;
        TextView textViewZ;
        TextView textViewZ2;
        InterfaceC1209220hSn interfaceC1209220hSn;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCopilotDisplayPresenter: onCopilotContentChange copilotContent=");
        sb.append(c1209030hSU);
        sb.append(", identity=");
        C1208910hSI c1208910hSI = (C1208910hSI) this.b;
        String str2 = null;
        if (c1208910hSI != null) {
            str = c1208910hSI.a;
        } else {
            str = null;
        }
        sb.append(str);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
        if (c1209030hSU != null && c1209030hSU.LIZIZ != AiCopilotState.HIDE) {
            C1208910hSI c1208910hSI2 = (C1208910hSI) this.b;
            if (c1208910hSI2 != null && (interfaceC1209220hSn = c1208910hSI2.c) != null) {
                interfaceC1209220hSn.LIZ();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AiCopilotDisplayPresenter: show copilot module root view, identity=");
            C1208910hSI c1208910hSI3 = (C1208910hSI) this.b;
            if (c1208910hSI3 != null) {
                str2 = c1208910hSI3.a;
            }
            sb2.append(str2);
            sb2.append(", copilotContent=");
            sb2.append(c1209030hSU);
            C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb2));
            IMExtKt.LJJ(getView());
            AiCopilotState aiCopilotState = c1209030hSU.LIZIZ;
            if (aiCopilotState == AiCopilotState.QUESTION_ANALYZE) {
                TextView textViewZ3 = Z();
                if (textViewZ3 != null) {
                    IMExtKt.LJI(textViewZ3);
                }
                SmartImageView smartImageView = (SmartImageView) this.h.getValue();
                if (smartImageView != null) {
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    layoutParams.width = (int) C850710XIs.LIZIZ(60);
                    layoutParams.height = (int) C850710XIs.LIZIZ(21);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                    IMExtKt.LJJ(smartImageView);
                    W(smartImageView, R.drawable.__res_0x7f08535a);
                    return;
                }
                return;
            }
            if (aiCopilotState == AiCopilotState.CHECK_INFORMATION) {
                TextView textViewZ4 = Z();
                if (textViewZ4 != null) {
                    IMExtKt.LJI(textViewZ4);
                }
                SmartImageView smartImageView2 = (SmartImageView) this.h.getValue();
                if (smartImageView2 == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
                layoutParams2.width = (int) C850710XIs.LIZIZ(60);
                layoutParams2.height = (int) C850710XIs.LIZIZ(21);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
                IMExtKt.LJJ(smartImageView2);
                W(smartImageView2, R.drawable.__res_0x7f085357);
                return;
            }
            if (aiCopilotState == AiCopilotState.SEARCHING_WITHOUT_QUERY) {
                TextView textViewZ5 = Z();
                if (textViewZ5 != null) {
                    IMExtKt.LJI(textViewZ5);
                }
                SmartImageView smartImageView3 = (SmartImageView) this.h.getValue();
                if (smartImageView3 == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams3 = smartImageView3.getLayoutParams();
                layoutParams3.width = (int) C850710XIs.LIZIZ(125);
                layoutParams3.height = (int) C850710XIs.LIZIZ(23);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams3);
                IMExtKt.LJJ(smartImageView3);
                W(smartImageView3, R.drawable.__res_0x7f08535b);
                return;
            }
            View view = (View) this.h.getValue();
            if (view != null) {
                view.clearAnimation();
            }
            View view2 = (View) this.h.getValue();
            if (view2 != null) {
                IMExtKt.LJI(view2);
            }
            TextView textViewZ6 = Z();
            if (textViewZ6 != null) {
                IMExtKt.LJJ(textViewZ6);
            }
            TextView textViewZ7 = Z();
            if (textViewZ7 != null) {
                textViewZ7.setText(c1209030hSU.LIZ);
            }
            if (c1209030hSU.LIZIZ != AiCopilotState.SEARCHING_QUERY || (textViewZ2 = Z()) == null) {
                return;
            }
            TimonTransmit.android_view_View_post(textViewZ2, new Runnable(this) { // from class: X.0hST
                public CallbackRunnable _d_p;
                public final /* synthetic */ AiCopilotDisplayPresenter<S> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AiCopilotState aiCopilotState2;
                    TextView textViewZ8;
                    C1184790gpO<C1209030hSU> c1184790gpO;
                    C1209030hSU value;
                    try {
                        C1208580hRl c1208580hRlV = this.a.V();
                        if (c1208580hRlV != null && (c1184790gpO = c1208580hRlV.a) != null && (value = c1184790gpO.getValue()) != null) {
                            aiCopilotState2 = value.LIZIZ;
                        } else {
                            aiCopilotState2 = null;
                        }
                        if (aiCopilotState2 == AiCopilotState.SEARCHING_QUERY && (textViewZ8 = this.a.Z()) != null) {
                            textViewZ8.setText(C05ZC.LIZ(this.a.Z(), c1209030hSU.LIZ));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.copilot.pre.AiCopilotDisplayPresenter$onCopilotContentChange$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        if (c1209030hSU != null && (charSequence = c1209030hSU.LIZ) != null && charSequence.length() > 0 && (textViewZ = Z()) != null) {
            textViewZ.setText(charSequence);
        }
        C1208910hSI c1208910hSI4 = (C1208910hSI) this.b;
        if (c1208910hSI4 != null && c1208910hSI4.d) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("AiCopilotDisplayPresenter: hide copilot module root view, identity=");
        C1208910hSI c1208910hSI5 = (C1208910hSI) this.b;
        if (c1208910hSI5 != null) {
            str2 = c1208910hSI5.a;
        }
        sb3.append(str2);
        C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb3));
        IMExtKt.LJI(getView());
    }

    public static void W(SmartImageView smartImageView, int i) {
        try {
            FrescoHelper.LIZ(smartImageView, Uri.parse("res://" + SearchTool.LJ().getPackageName() + '/' + i).toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.copilot.pre.AiCopilotDisplayPresenter", "bindAnimation", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(C1209030hSU c1209030hSU, String str) {
        Map<String, Object> map;
        InterfaceC1209220hSn interfaceC1209220hSn;
        C1208910hSI c1208910hSI = (C1208910hSI) this.b;
        if (c1208910hSI == null || (interfaceC1209220hSn = c1208910hSI.c) == null || !interfaceC1209220hSn.LIZIZ(c1209030hSU)) {
            SmartRouter.buildRoute(getQContext().context(), str).open();
        }
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL("click_summary_button");
        C1208910hSI c1208910hSI2 = (C1208910hSI) this.b;
        Map<String, Object> map2 = null;
        if (c1208910hSI2 != null) {
            map = c1208910hSI2.f;
        } else {
            map = null;
        }
        searchResultClickEvent.LJJ(map, false);
        C1208910hSI c1208910hSI3 = (C1208910hSI) this.b;
        if (c1208910hSI3 != null) {
            map2 = c1208910hSI3.g;
        }
        searchResultClickEvent.LJJIIZ(map2);
        searchResultClickEvent.post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void X(final AiCopilotDisplayPresenter aiCopilotDisplayPresenter, View view) {
        Object obj;
        final C1209030hSU value;
        TextView textViewZ;
        final String str;
        String str2;
        C1184790gpO<C1209030hSU> c1184790gpO;
        aiCopilotDisplayPresenter.getClass();
        C1208720hRz c1208720hRz = (C1208720hRz) aiCopilotDisplayPresenter.d.getValue();
        String simpleName = null;
        if (c1208720hRz == null || (obj = ((LinkedHashMap) c1208720hRz.a).get(C1208630hRq.class)) == null) {
            obj = null;
        }
        C1208630hRq c1208630hRq = (C1208630hRq) obj;
        if (c1208630hRq != null && c1208630hRq.b && !NoDoubleClickUtils.isDoubleClick(aiCopilotDisplayPresenter.getView())) {
            C1208580hRl c1208580hRlV = aiCopilotDisplayPresenter.V();
            if (c1208580hRlV != null && (c1184790gpO = c1208580hRlV.a) != null) {
                value = c1184790gpO.getValue();
            } else {
                value = null;
            }
            TextView textViewZ2 = aiCopilotDisplayPresenter.Z();
            if (textViewZ2 != null && textViewZ2.getSelectionStart() == -1 && (textViewZ = aiCopilotDisplayPresenter.Z()) != null && textViewZ.getSelectionEnd() == -1) {
                if (value != null) {
                    str = value.LIZJ;
                } else {
                    str = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AiCopilotDisplayPresenter: onClick detailUrl=");
                sb.append(str);
                sb.append(", identity=");
                C1208910hSI c1208910hSI = (C1208910hSI) aiCopilotDisplayPresenter.b;
                if (c1208910hSI != null) {
                    str2 = c1208910hSI.a;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
                if (str != null && str.length() != 0) {
                    if (AccountProxyService.userService().isLogin()) {
                        aiCopilotDisplayPresenter.Y(value, str);
                    } else {
                        Context context = aiCopilotDisplayPresenter.getQContext().context();
                        Bundle bundle = new Bundle();
                        bundle.putString("login_title", aiCopilotDisplayPresenter.getQContext().context().getString(R.string.__res_0x7f1104b7));
                        AccountProxyService.showLogin(context, "ai_search_copilot", "click_ai_summary_button", bundle, new AccountProxyService.OnLoginCallback(aiCopilotDisplayPresenter) { // from class: X.0hSh
                            public final /* synthetic */ AiCopilotDisplayPresenter<Object> a;

                            {
                                this.a = aiCopilotDisplayPresenter;
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                this.a.Y(value, str);
                            }
                        });
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aiCopilotDisplayPresenter.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.copilot.pre.AiCopilotDisplayPresenter", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_copilot_presenter_AiCopilotDisplayPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
