package com.ss.android.ugc.aweme.privacy.permissionpanel.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ContentModule extends PermissionGroupModule {
    public View LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentModule(PermissionPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(params, 439));
        this.LIZLLL = lazy;
        for (final List list : (List) lazy.getValue()) {
            final PermissionPanelParams permissionPanelParams = this.LIZ;
            LJ(new PermissionGroupModule(permissionPanelParams, list) { // from class: X.1DAs
                public final List<Integer> LIZJ;
                public ViewGroup LIZLLL;

                @Override // X.AbstractC2255671DAk, X.C0WTE
                public final void onViewCreated(View view) {
                    Context context;
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_n);
                    ViewGroup viewGroup = this.LIZLLL;
                    if (viewGroup != null) {
                        context = viewGroup.getContext();
                    } else {
                        context = null;
                    }
                    RoundedLinearLayout roundedLinearLayout = new RoundedLinearLayout(context, null);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    roundedLinearLayout.setOrientation(1);
                    layoutParams.leftMargin = UnitUtils.dp2px(16.0d);
                    layoutParams.rightMargin = UnitUtils.dp2px(16.0d);
                    layoutParams.bottomMargin = UnitUtils.dp2px(8.0d);
                    roundedLinearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(roundedLinearLayout.getContext().getResources(), R.color.BGCard));
                    roundedLinearLayout.setRadius(UnitUtils.dp2px(12.0d));
                    ViewGroup viewGroup2 = this.LIZLLL;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(roundedLinearLayout, layoutParams);
                    }
                    LIZLLL(new ALambdaS932S0100000_48(roundedLinearLayout, 364));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(permissionPanelParams);
                    Intrinsics.checkNotNullParameter(permissionPanelParams, "params");
                    Intrinsics.checkNotNullParameter(list, "itemConfigList");
                    this.LIZJ = list;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        C1DAR c1dar = new C1DAR();
                        PermissionItemType permissionItemTypeLIZIZ = C1DB7.LIZIZ(iIntValue);
                        Intrinsics.checkNotNullParameter(permissionItemTypeLIZIZ, "<set-?>");
                        c1dar.LIZIZ = permissionItemTypeLIZIZ;
                        c1dar.LIZJ = 0;
                        c1dar.LIZLLL = this.LIZJ.size();
                        LJ(new C2255681DAl(c1dar, permissionPanelParams) { // from class: X.1DAm
                            @Override // X.C2255681DAl
                            public final C05FD LIZLLL(View root) {
                                Intrinsics.checkNotNullParameter(root, "root");
                                Context context = root.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                return new C05FD(context);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbstractC2255671DAk(c1dar, permissionPanelParams) { // from class: X.1DAl
                                    public final C1DAR LIZIZ;
                                    public final InterfaceC2255711DAo LIZJ;

                                    public C05FD LIZLLL(View view) {
                                        throw null;
                                    }

                                    @Override // X.AbstractC2255671DAk, X.C0WTE
                                    public final void onCreate() {
                                        this.LIZJ.onCreate();
                                    }

                                    @Override // X.AbstractC2255671DAk, X.C0WTE
                                    public final void onDestroyView() {
                                        this.LIZJ.onDestroyView();
                                    }

                                    @Override // X.AbstractC2255671DAk, X.C0WTE
                                    public final void onStart() {
                                        this.LIZJ.onStart();
                                    }

                                    @Override // X.AbstractC2255671DAk, X.C0WTE
                                    public final void onStop() {
                                        this.LIZJ.onStop();
                                    }

                                    @Override // X.AbstractC2255671DAk, X.C0WTE
                                    public final void onViewCreated(View view) {
                                        ViewGroup viewGroup;
                                        Intrinsics.checkNotNullParameter(view, "view");
                                        this.LIZIZ.LIZ = view.getContext();
                                        C05FD c05fdLIZLLL = LIZLLL(view);
                                        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                                            c05fdLIZLLL.getItemView();
                                            viewGroup.addView(c05fdLIZLLL);
                                        }
                                        this.LIZIZ.getClass();
                                        this.LIZJ.LIZ(c05fdLIZLLL);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        InterfaceC2255711DAo interfaceC2255711DAoLIZ;
                                        super(permissionPanelParams);
                                        Intrinsics.checkNotNullParameter(permissionPanelParams, "params");
                                        Intrinsics.checkNotNullParameter(c1dar, "permissionItemParams");
                                        this.LIZIZ = c1dar;
                                        PermissionItemFactory.LIZ.getClass();
                                        InterfaceC2255701DAn interfaceC2255701DAn = (InterfaceC2255701DAn) ((LinkedHashMap) PermissionItemFactory.LIZIZ).get(c1dar.LIZIZ);
                                        if (interfaceC2255701DAn == null || (interfaceC2255711DAoLIZ = interfaceC2255701DAn.LIZ(c1dar, permissionPanelParams)) == null) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("未注册权限类型: ");
                                            sb.append(c1dar.LIZIZ.name());
                                            C23568095f.LIZ("PermissionItemFactory", StringBuilderCache.release(sb));
                                            interfaceC2255711DAoLIZ = new C2255621DAf().LIZ(c1dar, permissionPanelParams);
                                        }
                                        this.LIZJ = interfaceC2255711DAoLIZ;
                                    }
                                };
                                Intrinsics.checkNotNullParameter(permissionPanelParams, "params");
                                Intrinsics.checkNotNullParameter(c1dar, "permissionItemParams");
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // X.AbstractC2255671DAk, X.C0WTE
    public final void onViewCreated(View view) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d29ee, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_x), true);
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            LIZLLL(new ALambdaS932S0100000_48(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 364));
        }
    }
}
