package com.ss.android.ugc.aweme.lvideo.theater.newui;

import X.C03VU;
import X.C09HE;
import X.C09HI;
import X.C1697090u9g;
import X.C1G05;
import X.C1G07;
import X.C1G09;
import X.InterfaceC853900XUz;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.lvideo.theater.newui.module.LVTheaterPageRootModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class LVTheaterPageFragmentV3 extends Fragment implements SceneInterface {
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(new ALambdaS881S0100000_50((Fragment) this, 231), 371), null);
    public final QUIManager d = new QUIManager();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/lvideo/theater/newui/LVTheaterPageFragmentV3";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LVTheaterPageFragmentV3";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.d.unbind(LVTheaterPageRootModule.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        C1G09 c1g09 = new C1G09();
        c1g09.LIZ(getArguments());
        getLifecycle().addObserver(c1g09);
        C09HI c09hi = (C09HI) this.c.getValue();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null) {
            c09hi.g = "lvideo_page";
            String string = arguments.getString("from_page");
            if (string == null && (string = arguments.getString("entrance", "")) == null) {
                string = "";
            }
            c09hi.h = string;
            c09hi.Zk1(arguments);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str2 = ((C09HI) this.c.getValue()).g;
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("previous_page", c09hi.h);
            InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
            if (interfaceC853900XUzLJIILIIL != null && interfaceC853900XUzLJIILIIL.LIZ() != null) {
                z = true;
            } else {
                z = false;
            }
            eventMapBuilderNewBuilder.appendParam("is_red_dot", Boolean.valueOf(z));
            for (Map.Entry<String, String> entry : new C09HE(c09hi).LIZ().entrySet()) {
                eventMapBuilderNewBuilder.appendParamIfNotNull(entry.getKey(), entry.getValue());
            }
            String str3 = ((C09HI) this.c.getValue()).g;
            if (str3 == null) {
                str3 = "";
            }
            Map<String, String> mapLJII = C1697090u9g.LJII(str3, "enter_lvideo_page", null, null, null, Boolean.FALSE);
            if (mapLJII != null) {
                for (Map.Entry<String, String> entry2 : mapLJII.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_lvideo_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.LVTheaterPageFragmentV3", "com.ss.android.ugc.aweme.lvideo.theater.newui.LVTheaterPageFragmentV3", "initPage", "()V", "0");
        }
        Pair[] pairArr = new Pair[2];
        String str4 = c09hi.g;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str4);
        String str5 = c09hi.h;
        if (str5 != null) {
            str = str5;
        }
        pairArr[1] = TuplesKt.to("previous_page", str);
        new C03VU(this, MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d.bind(LVTheaterPageRootModule.class, new C1G05());
        EventBusWrapper.post(new C1G07("page_ui_end"));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.d;
        LVTheaterPageRootModule lVTheaterPageRootModule = new LVTheaterPageRootModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(lVTheaterPageRootModule, contextRequireContext, this);
        return this.d.rootView();
    }
}
