package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.debug.presenter;

import X.C1207210hPY;
import X.C1207240hPb;
import X.C1207310hPi;
import X.C2171608Vz;
import X.C850710XIs;
import X.C882050YcC;
import X.C898070Z4w;
import X.InterfaceC1207360hPn;
import Y.ACListenerS40S0100000_2;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.view.JsonRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiTextCardDebugPresenter extends C882050YcC<C1207240hPb<?>> implements InterfaceC1207360hPn<C1207240hPb<C1207210hPY>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 633));

    @Override // X.C882050YcC
    public final void T(C1207240hPb<?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C1207310hPi c1207310hPi = (C1207310hPi) this.c.getValue();
        if (c1207310hPi != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.debug.AiDebugHandler<com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.AiCardParams<*>>");
            c1207310hPi.a.put(737614, this);
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    @Override // X.InterfaceC1207360hPn
    public final void LLLJL(QUIManager uiManager, C1207240hPb cardParams) throws JSONException {
        Object objRemove;
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        JSONObject jSONObject = null;
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(uiManager.getContext(), null, null, false, false, 30, null);
        basicPanelDefaultHeader.setForceSupportSwipeToClose(false);
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, "NA正文卡", null, null, 6, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 3677));
        builder.header(basicPanelDefaultHeader);
        T t2 = cardParams.c;
        FragmentManager childFragmentManager = null;
        if (t2 != 0 && (jSONObject = FormatExtensionKtKt.toJSONObject(t2)) != null && (objRemove = jSONObject.remove("raw_data")) != null) {
            try {
                Object objFromJson = C898070Z4w.LIZ.fromJson(objRemove.toString(), Map.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                jSONObject.put("raw_data", FormatExtensionKtKt.toJSONObject(objFromJson));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.deb.pre.AiTextCardDebugPresenter", "getDebugContentView", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LinearLayout linearLayout = new LinearLayout(uiManager.getContext());
        linearLayout.setOrientation(1);
        JsonRecyclerView jsonRecyclerView = new JsonRecyclerView(uiManager.getContext(), null);
        jsonRecyclerView.setPadding((int) C850710XIs.LIZIZ(16), (int) C850710XIs.LIZIZ(10), (int) C850710XIs.LIZIZ(16), (int) C850710XIs.LIZIZ(20));
        jsonRecyclerView.a = null;
        C2171608Vz c2171608Vz = new C2171608Vz(jSONObject);
        jsonRecyclerView.a = c2171608Vz;
        jsonRecyclerView.setAdapter(c2171608Vz);
        linearLayout.addView(jsonRecyclerView);
        builder.content(linearLayout);
        builder.useToneBg(false);
        builder.isExpandable(false);
        builder.maxPanelHeight((int) (ScreenUtils.getScreenHeight(uiManager.getContext()) * 0.9f));
        ?? Build = builder.build();
        objectRef.element = Build;
        Fragment fragment = cardParams.b;
        if (fragment != null) {
            childFragmentManager = fragment.getChildFragmentManager();
        }
        Intrinsics.checkNotNull(childFragmentManager);
        Build.show(childFragmentManager, "");
    }
}
