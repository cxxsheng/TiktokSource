package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title;

import X.C1435805cv;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1865420yXB;
import X.C1865430yXC;
import X.C1865690yXc;
import X.C515020K1p;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleLayoutApi;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes31.dex */
public class SessionTitleUI extends RipsUI<SessionTitleLogic, C1865420yXB> implements TitleLayoutApi {
    public static final C1865430yXC Companion = new Object() { // from class: X.0yXC
    };
    public TextView ellipsesTv;
    public DuxButton loadingView;
    public LinearLayout titleLayout;
    public TextView titleView;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleLayoutApi
    public boolean enableSwitch() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleLayoutApi
    public void onStartPull() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleLayoutApi
    public void onStopPull() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C1865420yXB initialState() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1163f7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C1865420yXB(string, false, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        if (ImMessageTabShowLoadingExp.LIZ()) {
            return R.layout.__res_0x7f0d1860;
        }
        Companion.getClass();
        return R.layout.__res_0x7f0d185f;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1865420yXB provideInitialState() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1163f7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C1865420yXB(string, false, false);
    }

    private final void initRefs() {
        this.titleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.tv_title);
        this.titleLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.qs4);
        if (ImMessageTabShowLoadingExp.LIZ()) {
            this.loadingView = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.cka);
            this.ellipsesTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._18n_res_0x7f0ab732);
        }
    }

    private final void initTitle() {
        C1754270vdu.LJFF().LJJIIJ();
        LinearLayout linearLayout = this.titleLayout;
        if (linearLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout, null);
        }
        if (IMMessageTabBigFontOpt.LIZ()) {
            TextView textView = this.titleView;
            if (textView != null) {
                List<Integer> list = ZoomUtils.LIZ;
                ZoomUtils.LIZJ(textView);
            }
            if (ImMessageTabShowLoadingExp.LIZ()) {
                DuxButton duxButton = this.loadingView;
                if (duxButton != null) {
                    List<Integer> list2 = ZoomUtils.LIZ;
                    ZoomUtils.LIZ(16.0f, 16.0f, duxButton);
                }
                TextView textView2 = this.ellipsesTv;
                if (textView2 != null) {
                    List<Integer> list3 = ZoomUtils.LIZ;
                    ZoomUtils.LIZJ(textView2);
                }
            }
        }
        LinearLayout linearLayout2 = this.titleLayout;
        if (linearLayout2 != null) {
            linearLayout2.setImportantForAccessibility(2);
        }
        TextView textView3 = this.titleView;
        if (textView3 != null) {
            textView3.setImportantForAccessibility(1);
        }
        C1435805cv.LIZIZ(this.titleView, C1740710vI2.LIZJ().getString(R.string.__res_0x7f1163f7));
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1865420yXB) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C515020K1p(new ALambdaS920S0100000_36(this, 330)));
        if (ImMessageTabShowLoadingExp.LIZ()) {
            RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI.observeUIState.3
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C1865420yXB) obj).b);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C1865420yXB) obj).b = ((Boolean) obj2).booleanValue();
                }
            }).observe(getLifecycleOwner(), new C515020K1p(new ALambdaS903S0100000_19(this, 501)));
            RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI.observeUIState.5
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C1865420yXB) obj).c);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C1865420yXB) obj).c = ((Boolean) obj2).booleanValue();
                }
            }).observe(getLifecycleOwner(), new C515020K1p(new ALambdaS920S0100000_36(this, 331)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleLayoutApi
    public boolean switchTitleLayoutVisible(boolean z) {
        int i;
        LinearLayout linearLayout = this.titleLayout;
        if (linearLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initRefs();
        initTitle();
        observeUIState();
        if (ImMessageTabShowLoadingExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                AhaUtil.Companion.getClass();
                marginLayoutParams.width = C1865690yXc.LIZ(160.0f);
            }
        }
    }
}
