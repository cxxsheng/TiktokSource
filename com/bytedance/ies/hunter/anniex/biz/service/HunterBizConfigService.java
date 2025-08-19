package com.bytedance.ies.hunter.anniex.biz.service;

import X.AbstractC1535220pwb;
import X.C1535730pxQ;
import X.C1536140py5;
import X.C1539450q3Q;
import X.C1561920qdf;
import X.C1561980qdl;
import X.C1EH0;
import X.C2272111Dpm;
import Y.ARunnableS146S0200000_4;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.anniex.biz.HunterBizPlugin;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class HunterBizConfigService implements IAnnieXLifecycleConfigService {
    @Override // com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService
    public final void LJJIJIIJI() {
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService
    public final C1535730pxQ LJJIJL() {
        return new C1535730pxQ() { // from class: X.0pxX
            @Override // X.C1535730pxQ
            public final void LIZ(IContainer iContainer) {
            }

            @Override // X.C1535730pxQ
            public final void LIZIZ(IContainer iContainer) {
            }
        };
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService
    public final AbstractC1535220pwb LJJJJI(Uri uri) {
        if (uri == null) {
            return null;
        }
        C1536140py5.LIZ.getClass();
        final HunterBizPlugin hunterBizPlugin = (HunterBizPlugin) ((LinkedHashMap) C1536140py5.LIZIZ).get(C1561980qdl.LIZ(uri));
        if (hunterBizPlugin == null) {
            return null;
        }
        return new C1539450q3Q() { // from class: com.bytedance.ies.hunter.anniex.biz.HunterBizPlugin$getAnnieXLifecycle$1
            @Override // X.C1539450q3Q, X.AbstractC1535220pwb
            public final void LJFF(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJFF(schema, container);
                List<IHunterAbility> listLIZ = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ, AFLambdaS410S0000000_50.get$arr$(38));
            }

            @Override // X.C1539450q3Q, X.AbstractC1535220pwb
            public final void LJII(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJII(schema, container);
                List<IHunterAbility> listLIZ = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ, new ALambdaS934S0100000_50(hunterBizPlugin, 80));
            }

            @Override // X.C1539450q3Q, X.AbstractC1535220pwb
            public final void LJIIIIZZ(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJIIIIZZ(schema, container);
                List<IHunterAbility> listLIZ = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ, new ALambdaS934S0100000_50(hunterBizPlugin, 81));
                List<IHunterAbility> listLIZ2 = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ2, new ALambdaS934S0100000_50(hunterBizPlugin, 82));
            }

            @Override // X.C1539450q3Q, X.AbstractC1535220pwb
            public final void LJIIJ(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJIIJ(schema, container);
                List<IHunterAbility> listLIZ = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ, AFLambdaS410S0000000_50.get$arr$(39));
            }

            @Override // X.C1539450q3Q, X.AbstractC1535220pwb
            public final void LJ(String schema, IContainer container) {
                String queryParameter;
                HunterConfig hunterConfig;
                C1EH0 c1eh0;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJ(schema, container);
                View kitView = container.getKitView();
                if (kitView != null) {
                    HunterBizPlugin hunterBizPlugin2 = hunterBizPlugin;
                    Uri uriLIZJ = C1561980qdl.LIZJ(schema);
                    if (uriLIZJ == null || (queryParameter = uriLIZJ.getQueryParameter("page_type_opt")) == null) {
                        queryParameter = "flow";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Hunter_Page (");
                    sb.append(queryParameter);
                    sb.append(')');
                    String content = StringBuilderCache.release(sb);
                    hunterBizPlugin2.getClass();
                    HunterContext context = hunterBizPlugin2.LIZIZ();
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(content, "content");
                    if ((C1561920qdf.LIZJ || C1561920qdf.LIZLLL) && ((hunterConfig = context.LIZLLL) == null || (c1eh0 = hunterConfig.LIZIZ) == null || !c1eh0.LJFF)) {
                        TextView textView = new TextView(context.LIZ);
                        textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.LIZ.getResources(), R.color.colorPrimary));
                        textView.setPadding(12, 0, 12, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.0qdk
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                view.setVisibility(8);
                                return true;
                            }
                        });
                        textView.setText(content);
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.LIZ.getResources(), R.color.__res_0x7f0601b1));
                        textView.setTextSize(10.0f);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
                        layoutParams.setMargins(0, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "status_bar_height", "dimen", "android")) + 48, 48, 0);
                        layoutParams.gravity = 8388613;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                        TimonTransmit.android_view_View_post(kitView, new ARunnableS146S0200000_4(kitView, textView, 0));
                    }
                }
                List<IHunterAbility> listLIZ = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ, new ALambdaS934S0100000_50(hunterBizPlugin, 78));
            }

            @Override // X.C1539450q3Q, X.AbstractC1535220pwb
            public final void LJI(String schema, IContainer container, Throwable throwable) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LJI(schema, container, throwable);
                List<IHunterAbility> listLIZ = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ, new ALambdaS934S0100000_50(throwable, 79));
                List<IHunterAbility> listLIZ2 = hunterBizPlugin.LIZ();
                hunterBizPlugin.LIZIZ();
                C2272111Dpm.LIZ(listLIZ2, new ALambdaS522S0200000_50(hunterBizPlugin, throwable, 17));
            }
        };
    }
}
