package com.ss.android.ugc.aweme.im.picker.rips.container;

import X.AbstractC1866010yY8;
import X.C1728470uyI;
import X.C1841180xu5;
import X.C1843980xyb;
import X.C1866710yZG;
import X.C1E64;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.nita.Nita;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.picker.preload.PickerNitaPreloader;
import com.ss.android.ugc.aweme.im.picker.preload.PickerPreloadManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes31.dex */
public abstract class PickerFragment extends AbstractC1866010yY8 implements C1E64, InterfaceC1721500un3, PanelApi {
    public C1841180xu5 e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(131));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 526));

    @Override // X.AbstractC1866010yY8
    public String CV() {
        return "RipsPickerFragment";
    }

    public abstract void IV();

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        return true;
    }

    public abstract int getLayoutId();

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/picker/rips/container/PickerFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PickerFragment";
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return RipsScene.ChatRoom;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadCustomDialogAdapter;
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.f.getValue();
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        return (FragmentActivity) this.g.getValue();
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        return PlatformAbility.LIZIZ.getApplication().getApplicationContext();
    }

    @Override // X.C1E64
    public final Context provideContext() {
        return (Context) this.g.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Context context;
        Map<String, String> map;
        super.onDestroy();
        PickerNitaPreloader pickerNitaPreloader = (PickerNitaPreloader) PickerPreloadManager.LIZ.getValue();
        pickerNitaPreloader.getClass();
        String tag = PickerNitaPreloader.PreloadTag.VIEW_HOLDER.getTag();
        WeakReference<Context> weakReference = pickerNitaPreloader.LIZ;
        Context context2 = null;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        Nita nita = Nita.INSTANCE;
        nita.getClass();
        Nita.LJ(context, tag);
        Nita.LJIIZILJ(tag);
        String tag2 = PickerNitaPreloader.PreloadTag.FRAGMENT.getTag();
        WeakReference<Context> weakReference2 = pickerNitaPreloader.LIZ;
        if (weakReference2 != null) {
            context2 = weakReference2.get();
        }
        nita.getClass();
        Nita.LJ(context2, tag2);
        Nita.LJIIZILJ(tag2);
        WeakReference<Context> weakReference3 = pickerNitaPreloader.LIZ;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1841180xu5 c1841180xu5 = this.e;
        if (c1841180xu5 != null && (map = c1841180xu5.LJIIJ) != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("is_new_panel", "2");
        C1866710yZG.LJFF("select_panel_close", linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C1841180xu5 c1841180xu5;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ContactSelectPanelMonitor.LJI();
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        C1843980xyb c1843980xyb = (C1843980xyb) viewModelProviderOf.get(Reflection.getOrCreateKotlinClass(C1843980xyb.class));
        C1841180xu5 c1841180xu52 = this.e;
        if (c1841180xu52 != null) {
            c1843980xyb.a = c1841180xu52;
            c1841180xu5 = c1841180xu52;
        } else {
            c1841180xu5 = c1843980xyb.a;
            if (c1841180xu5 == null) {
                IMLog2.LIZJ(IMModuleTag.PICKER, "params is null, open picker failed");
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            if (c1841180xu52 == null) {
                this.e = c1841180xu5;
            }
        }
        RipsDslKt.scopedData(this, null, new ALambdaS920S0100000_36(c1841180xu5, 221));
        IV();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1841180xu5 c1841180xu53 = this.e;
        if (c1841180xu53 != null && (map = c1841180xu53.LJIIJ) != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("is_new_panel", "2");
        C1866710yZG.LJFF("select_panel_enter", linkedHashMap);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
