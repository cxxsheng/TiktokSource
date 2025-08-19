package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import X.C1708080uRP;
import X.C1736950vBy;
import X.C1846730y32;
import X.C1864860yWH;
import X.C579310Mh4;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.DebugScreenLogOpenSettings;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class TabSessionRootUI extends NestedRipsUI<TabSessionRootLogic, C1708080uRP> implements SpecActSessionRootApi, TabSessionRootApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1864860yWH Companion;
    public final boolean isReduction;
    public final ReadOnlyProperty popupWindowCoordinator$delegate;
    public final MutableLiveData<Boolean> specActTipsShow;

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootApi
    public MutableLiveData<Boolean> getSpecActTipsShow() {
        return this.specActTipsShow;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.SpecActSessionRootApi, com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootApi
    public void closePopupWindow() {
        getPopupWindowCoordinator().close();
    }

    private final void bindChooseSchool() {
        attach(new ALambdaS867S0100000_36(this, 574));
    }

    private final void bindFullPageMultiTab() {
        attach(new ALambdaS867S0100000_36(this, 575));
    }

    private final void bindHalfPageMultiTab() {
        attach(new ALambdaS867S0100000_36(this, 576));
    }

    private final void bindSingleTab() {
        attach(new ALambdaS867S0100000_36(this, 577));
    }

    private final PopupWindowCoordinator getPopupWindowCoordinator() {
        return (PopupWindowCoordinator) this.popupWindowCoordinator$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        Companion.getClass();
        return R.layout.__res_0x7f0d1c00;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yWH] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TabSessionRootUI.class, "popupWindowCoordinator", "getPopupWindowCoordinator()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/PopupWindowCoordinator;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0yWH
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsDslKt.scopedData(this, AFLambdaS394S0000000_36.get$arr$(99));
        onBindChild();
    }

    private final void initDebugView() {
        final ViewStub viewStub;
        if (((Boolean) DebugScreenLogOpenSettings.LIZ.getValue()).booleanValue() && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.fqn)) != null) {
            new ExViewStub(viewStub) { // from class: X.0yWF
                @Override // com.ss.android.ugc.exview.ExViewStub
                public final void init(View view) {
                }

                @Override // com.ss.android.ugc.exview.ExViewStub
                public final int layoutDesc() {
                    return R.layout.__res_0x7f0d0ae0;
                }

                @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    super.onViewDetachedFromWindow(view);
                }
            }.tryInflate();
        }
    }

    public void onBindChild() {
        if (!this.isReduction && EnterpriseModeManager.LIZLLL() && EnterpriseModeManager.LIZJ()) {
            bindHalfPageMultiTab();
        } else {
            bindSingleTab();
        }
        bindChooseSchool();
    }

    private final void initRipsDebugFlag() {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.v_j_res_0x7f0a920d);
        textView.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        sb.append("rips2.0-new_cell");
        Context context = getMyView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<Integer> list = ZoomUtils.LIZ;
        C1846730y32 c1846730y32LJIIJJI = PlatformAbility.LIZIZ.getFont().LJIIJJI(context);
        if (c1846730y32LJIIJJI != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("-fs:");
            sb2.append(c1846730y32LJIIJJI.LIZ);
            sb2.append("-vs:");
            sb2.append(c1846730y32LJIIJJI.LIZIZ);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (IMServiceInitOptAB.LJFF()) {
            sb.append("-init_opt");
        }
        if (IMServiceInitOptAB.LJI()) {
            sb.append("-init_opt_template");
        }
        textView.setText(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.SpecActSessionRootApi
    public void onSpecActTipsShow(boolean z) {
        getSpecActTipsShow().setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabSessionRootUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
        this.isReduction = ((Boolean) getInjectionAware().get(Boolean.class, "is_im_reduction")).booleanValue();
        this.specActTipsShow = new MutableLiveData<>();
        this.popupWindowCoordinator$delegate = getInjectionAware().LJIIIZ(this, PopupWindowCoordinator.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        int iLIZIZ = platformAbility.getAwemeMain().LIZIZ();
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = myView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        if (!C1736950vBy.LJIIIZ(activityLIZ)) {
            platformAbility.getPad().LJIILLIIL();
            if (iLIZIZ > 0) {
                IMExtKt.setBottomMargin(myView, iLIZIZ);
            }
        } else {
            IMExtKt.setBottomMargin(myView, 0);
        }
        initDebugView();
        initRipsDebugFlag();
    }
}
