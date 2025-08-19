package com.ss.ugc.android.editor.components.base.resourcepanel;

import X.C0SOL;
import X.C0SOM;
import X.C0SOS;
import X.C1235704lk;
import X.C722910SHe;
import X.C723210SIi;
import X.InterfaceC726420SUr;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.components.base.bottombar.ResourceBottomBar;
import com.ss.ugc.android.editor.components.base.resourcepanel.ResourcePanelFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class ResourcePanelFragment<VM extends BaseEditorViewModel> extends BaseResourcePanelFragment {
    public Map<Integer, View> f = new LinkedHashMap();
    public final C0SOL g = new C722910SHe(this) { // from class: X.0SOL
        public final /* synthetic */ ResourcePanelFragment<VM> LIZ;

        {
            this.LIZ = this;
        }

        @Override // X.C0SM5
        public final void LIZIZ(Operation op, boolean z) {
            Intrinsics.checkNotNullParameter(op, "op");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BaseUndoRedoFragment::UndoRedoListener::succeed=");
            sb.append(z);
            sb.append(", Operation=");
            sb.append(op);
            C721270SAw.LIZ(StringBuilderCache.release(sb));
            if (z) {
                this.LIZ.zV();
            }
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17((ResourcePanelFragment) this, 1366));

    public abstract VM AV();

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/ugc/android/editor/components/base/resourcepanel/ResourcePanelFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ResourcePanelFragment";
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final int uV() {
        return R.layout.__res_0x7f0d0f58;
    }

    public abstract int xV();

    public abstract void zV();

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public void _$_clearFindViewByIdCache() {
        this.f.clear();
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ((BaseEditorViewModel) this.h.getValue()).removeUndoRedoListener(this.g);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0SOL] */
    public ResourcePanelFragment() {
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        InterfaceC726420SUr interfaceC726420SUr = C723210SIi.LIZ().LIZ().LIZ;
        if (interfaceC726420SUr != null) {
            interfaceC726420SUr.getResourceConfig();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((BaseEditorViewModel) this.h.getValue()).addUndoRedoListener(this.g);
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final void vV(LayoutInflater inflater, View view) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, xV(), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v50), true);
    }

    @Override // com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0SOS c0sos = this.d;
        if (c0sos != null) {
            if (c0sos.LIZJ) {
                ResourceBottomBar resourceBottomBar = (ResourceBottomBar) _$_findCachedViewById(R.id.v5u);
                C0SOM resBottomBarConfig = c0sos.LIZLLL;
                resourceBottomBar.getClass();
                Intrinsics.checkNotNullParameter(resBottomBarConfig, "resBottomBarConfig");
                if (!resourceBottomBar.b) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(resourceBottomBar.getContext()), R.layout.__res_0x7f0d0f57, resourceBottomBar, true);
                    if (resBottomBarConfig.LIZJ) {
                        resourceBottomBar.LIZ(R.id.h4p).setVisibility(0);
                        ((ViewGroup) resourceBottomBar.LIZ(R.id.h4p)).addView(resBottomBarConfig.LIZLLL);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(resourceBottomBar.LIZ(R.id.h4p), new ACListenerS40S0100000_2(resBottomBarConfig, 4582));
                    }
                    ((ImageView) resourceBottomBar.LIZ(R.id.clw)).setImageResource(resBottomBarConfig.LIZIZ);
                    ((TextView) resourceBottomBar.LIZ(R.id.s2y)).setText(resBottomBarConfig.LIZ);
                    resourceBottomBar.b = true;
                }
                C1235704lk.LIZ(600L, ((ResourceBottomBar) _$_findCachedViewById(R.id.v5u)).LIZ(R.id.clw), new ALambdaS901S0100000_17(this, (ResourcePanelFragment<BaseEditorViewModel>) 985));
                return;
            }
            _$_findCachedViewById(R.id.v5u).setVisibility(8);
        }
    }
}
