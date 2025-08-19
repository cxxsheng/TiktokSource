package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup;

import X.AbstractC1510410pIa;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.ContainerContext;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.BizExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayAbsPopupFragment extends AbsPopupFragment implements ITTPayAnnieService {
    public final Lazy contextProviderFactory$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 91));

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBid() {
        return "caijing";
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/caijing/sdk/infra/base/impl/container/ttpay_container/popup/TTPayAbsPopupFragment";
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TTPayAbsPopupFragment";
    }

    public final void invokeBackPress() {
        callbackDialogOnBackPressed();
    }

    private final ContextProviderFactory getContextProviderFactory() {
        return (ContextProviderFactory) this.contextProviderFactory$delegate.getValue();
    }

    public final int getPopupHeight() {
        return getConfig().getHeight();
    }

    private final boolean useCJTitleBar() {
        String fromCJQuery = null;
        ISchemaData schemaData = getSchemaData(getContextProviderFactory(), null);
        if (schemaData != null) {
            fromCJQuery = getFromCJQuery(schemaData, "use_cj_title_bar");
        }
        return Intrinsics.areEqual(fromCJQuery, ProfileManager.VERSION);
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment
    public IBulletViewProvider.IBulletTitleBarProvider offerTitleBarProvider() {
        if (useCJTitleBar()) {
            return new TTPayTitleBarProvider(getContextProviderFactory());
        }
        return super.offerTitleBarProvider();
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLJ(getContextProviderFactory(), null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLJLI(getContextProviderFactory(), null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment
    public void callbackDialogOnBackPressed() {
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            ContextProviderFactory contextProviderFactory = getContextProviderFactory();
            if (abstractC1510410pIa.LJJLIIIJLLLLLLLZ(contextProviderFactory, null)) {
                abstractC1510410pIa.LJJLIIJ(contextProviderFactory, null);
                return;
            }
        }
        super.callbackDialogOnBackPressed();
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            super.dismiss();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TTPayAbsPopupFragment_dismiss");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment.dismiss.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTPayAbsPopupFragment.super.dismiss();
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void publishEvent(CJEvent cJEvent) {
        ITTPayAnnieService.DefaultImpls.LJIIJ(cJEvent);
    }

    public Boolean isBulletContainerViewLoadSuccess(ContextProviderFactory receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        BulletCardView bulletCardView = (BulletCardView) receiver.provideInstance(BulletContainerView.class);
        if (bulletCardView != null) {
            return Boolean.valueOf(bulletCardView.isLoadSuccess());
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class) != null) {
            getContextProviderFactory();
        }
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ContextProviderFactory contextProviderFactory = getContextProviderFactory();
        contextProviderFactory.registerProvider(TTPayAbsPopupFragment.class, new ALambdaS862S0100000_31(this, 92));
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLIL(getContextProviderFactory(), null, bundle);
        }
        addPopupDragCallback(new CJBottomSheetCallback(contextProviderFactory));
    }

    public ContainerContext createBizContainerContext(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LIZ(this, contextProviderFactory, iContainer);
    }

    public AbsBulletMonitorCallback getBulletMonitorCallback(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LIZIZ(contextProviderFactory);
    }

    public BizExtension getCJBizExtension(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LIZJ(this, contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, str);
    }

    public String getFromSchema(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LJ(iSchemaData, str);
    }

    public String getKitType(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJFF(this, contextProviderFactory, iContainer);
    }

    public String getPageType(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJI(this, contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    public Map<String, Object> getSchemaEventParams(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJIIIIZZ(this, contextProviderFactory, iContainer);
    }

    public State getStateOrInit(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJIIIZ(contextProviderFactory, iContainer);
    }
}
