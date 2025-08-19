package com.ss.android.ugc.aweme.helper.ambient.searchbox;

import X.C0Z8X;
import X.C1096904Aq;
import X.C1166390gLi;
import X.C1167830gO2;
import X.C1170870gSw;
import X.C1176360gbn;
import X.C1176760gcR;
import X.C1176780gcT;
import X.C1176790gcU;
import X.C1176800gcV;
import X.C1176810gcW;
import X.C1176840gcZ;
import X.C1176860gcb;
import X.C1176870gcc;
import X.C1179550ggw;
import X.C1185720gqt;
import X.InterfaceC1177720gdz;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfigKt;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.widget.SearchCommodityAccessibleTabTextView;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchBoxHeaderAmbientHelper {
    public FrameLayout LIZ;
    public FrameLayout LIZIZ;
    public FrameLayout LIZJ;
    public View LIZLLL;
    public View LJ;
    public LinearLayout LJFF;
    public FrameLayout LJI;
    public ViewGroup LJII;
    public View LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public ViewGroup LJIIJ;
    public View LJIIJJI;
    public EditText LJIIL;
    public View LJIILIIL;
    public TextView LJIILJJIL;
    public ViewGroup LJIILL;
    public ViewGroup LJIILLIIL;
    public DmtTabLayout LJIIZILJ;
    public AppBarLayout LJIJ;
    public ImageView LJIJI;
    public ImageView LJIJJ;
    public ImageButton LJIJJLI;
    public ImageButton LJIL;
    public View LJJ;
    public View LJJI;
    public View LJJIFFI;
    public View LJJII;
    public C1179550ggw LJJIII;
    public ViewGroup LJJIIJ;
    public ViewGroup LJJIIJZLJL;
    public ViewGroup LJJIIZ;
    public Activity LJJIIZI;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public int LJJIJIL;
    public int LJJIJL;
    public int LJJIJLIJ;
    public int LJJIL;
    public int LJJIZ;
    public int LJJJ;
    public int LJJJI;
    public int LJJJIL;
    public int LJJJJ;
    public int LJJJJI;
    public int LJJJJIZL;
    public int LJJJJJ;
    public Drawable LJJJJJL;
    public Drawable LJJJJL;
    public Drawable LJJJJLI;
    public Drawable LJJJJLL;
    public Drawable LJJJJZ;
    public Drawable LJJJJZI;
    public Drawable LJJJLIIL;
    public Drawable LJJJLL;
    public Drawable LJJJLZIJ;
    public Drawable LJJJZ;
    public Drawable LJJL;
    public Drawable LJJLI;
    public int LJJLIIIIJ;
    public int LJJLIIIJ;
    public Drawable LJJLIIIJILLIZJL;
    public Drawable LJJLIIIJJI;
    public ScrollHeadBgHelper LJJLIIIJJIZ;
    public C1176810gcW LJJLIIIJL;
    public C1176790gcU LJJLIIIJLJLI;
    public C1176760gcR LJJLIIIJLLLLLLLZ;
    public C1176870gcc LJJLIIJ;
    public C1176840gcZ LJJLIL;
    public C1176360gbn LJJLJ;
    public C1176780gcT LJJLJLI;
    public C1176860gcb LJJLL;
    public boolean LJJZZIII;
    public CapsuleTextAmbientHelper LJL;
    public boolean LJLI;
    public boolean LJLIIIL;
    public boolean LJLIIL;
    public boolean LJLIL;
    public boolean LJLILLLLZI;
    public boolean LJLJI;
    public boolean LJLJJI;
    public boolean LJLJJL;
    public boolean LJLJJLL;
    public final C1185720gqt LJJIJ = new C1185720gqt();
    public String LJJZ = "";
    public String LJJZZI = "";
    public final Map<PropertyHolderViewTag, View> LJLJL = new LinkedHashMap();

    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    @Deprecated(message = "【氛围色重构】删除", replaceWith = @ReplaceWith(expression = "PropertyHolderBuilderManager", imports = {}))
    public final void LIZJ() {
        PropertyManager propertyManager;
        if (SearchAmbientRefactorAB.LIZ()) {
            return;
        }
        C1176810gcW c1176810gcW = this.LJJLIIIJL;
        if (c1176810gcW != null) {
            c1176810gcW.LIZIZ = 0;
        }
        ScrollHeadBgHelper scrollHeadBgHelper = this.LJJLIIIJJIZ;
        if (scrollHeadBgHelper != null && (propertyManager = scrollHeadBgHelper.h) != null) {
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJLIIIJL});
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJLIIIJLJLI});
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJLIIIJLLLLLLLZ});
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJLIL});
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJLJ});
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJLJLI});
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJLL});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZLLL() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.LJII
            r4 = 0
            if (r0 == 0) goto L42
            int r3 = r0.getHeight()
        L9:
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r5.LJIIZILJ
            if (r0 == 0) goto L40
            boolean r1 = r0.isShown()
            r0 = 1
            if (r1 != r0) goto L40
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r5.LJIIZILJ
            if (r0 == 0) goto L40
            int r2 = r0.getHeight()
        L1c:
            boolean r0 = r5.LJLI
            if (r0 == 0) goto L33
            android.view.ViewGroup r0 = r5.LJJIIJZLJL
            if (r0 == 0) goto L3e
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L3e
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto L3e
            int r0 = r1.bottomMargin
        L32:
            int r2 = r2 + r0
        L33:
            android.view.View r0 = r5.LJJIFFI
            if (r0 == 0) goto L3b
            int r4 = r0.getHeight()
        L3b:
            int r3 = r3 + r2
            int r3 = r3 + r4
            return r3
        L3e:
            r0 = 0
            goto L32
        L40:
            r2 = 0
            goto L1c
        L42:
            r3 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper.LIZLLL():int");
    }

    public final void LJIIIZ() {
        if (!this.LJLJI) {
            return;
        }
        if (this.LJLJJI) {
            if (!this.LJLIL) {
                View view = this.LJIIIIZZ;
                if (view != null) {
                    view.setBackground(null);
                }
                ViewGroup viewGroup = this.LJIIIZ;
                if (viewGroup != null) {
                    viewGroup.setBackground(null);
                }
            }
            C1096904Aq c1096904AqLIZ = C1167830gO2.LIZ(1, this.LJLIL);
            ViewGroup viewGroup2 = this.LJJIIJ;
            if (viewGroup2 != null) {
                viewGroup2.setBackground(c1096904AqLIZ);
                return;
            }
            return;
        }
        if (this.LJLJJL) {
            if (!this.LJLIL) {
                View view2 = this.LJIIIIZZ;
                if (view2 != null) {
                    view2.setBackground(null);
                }
                ViewGroup viewGroup3 = this.LJIIIZ;
                if (viewGroup3 != null) {
                    viewGroup3.setBackground(null);
                }
            }
            if (this.LJLJJLL) {
                C1096904Aq c1096904AqLIZ2 = C1167830gO2.LIZ(2, false);
                ViewGroup viewGroup4 = this.LJJIIJ;
                if (viewGroup4 != null) {
                    viewGroup4.setBackground(c1096904AqLIZ2);
                    return;
                }
                return;
            }
            C1096904Aq c1096904AqLIZ3 = C1167830gO2.LIZ(0, this.LJLIL);
            ViewGroup viewGroup5 = this.LJJIIJ;
            if (viewGroup5 == null) {
                return;
            }
            viewGroup5.setBackground(c1096904AqLIZ3);
            return;
        }
        if (!this.LJLIL) {
            View view3 = this.LJIIIIZZ;
            if (view3 != null) {
                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#eeeeee"));
            }
            ViewGroup viewGroup6 = this.LJIIIZ;
            if (viewGroup6 != null) {
                viewGroup6.setBackgroundResource(R.drawable.__res_0x7f0853ba);
            }
        }
        C1096904Aq c1096904AqLIZ4 = C1167830gO2.LIZ(0, this.LJLIL);
        ViewGroup viewGroup7 = this.LJJIIJ;
        if (viewGroup7 != null) {
            viewGroup7.setBackground(c1096904AqLIZ4);
        }
    }

    public final View LJ(PropertyHolderViewTag propertyHolderViewTag) {
        if (propertyHolderViewTag == null) {
            return null;
        }
        return (View) ((LinkedHashMap) this.LJLJL).get(propertyHolderViewTag);
    }

    public final void LJI(SearchBackgroundConfig searchBackgroundConfig) {
        if (this.LJLJI && searchBackgroundConfig != null) {
            int i = SearchUiQualityUpgradeHelper.LIZ;
            if (!Intrinsics.areEqual(searchBackgroundConfig, SearchBackgroundConfigKt.LIZIZ())) {
                this.LJLJJL = true;
                LJIIIZ();
            }
        }
    }

    @Deprecated(message = "【氛围色重构】删除", replaceWith = @ReplaceWith(expression = "PropertyHolderBuilderManager", imports = {}))
    public final void LJIIIIZZ(boolean z) {
        ScrollHeadBgHelper scrollHeadBgHelper;
        if (!SearchAmbientRefactorAB.LIZ() && (scrollHeadBgHelper = this.LJJLIIIJJIZ) != null && scrollHeadBgHelper.h != null) {
            PropertyManager.hl1(z, this.LJJLIIIJLJLI, this.LJJLIIIJLLLLLLLZ, this.LJJLIL, this.LJJLJ, this.LJJLJLI, this.LJJLL);
        }
    }

    @Deprecated(message = "【氛围色重构】删除", replaceWith = @ReplaceWith(expression = "GeneralSearchTabColorPropertyHolderBuilder", imports = {}))
    public final void LJII(ColorStateList colorStateList) {
        SearchTabWithTagView searchTabWithTagView;
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        DmtTabLayout dmtTabLayout = this.LJIIZILJ;
        if (dmtTabLayout != null) {
            int tabCount = dmtTabLayout.getTabCount();
            for (int i = 0; i < tabCount; i++) {
                DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(i);
                if (tabAt != null) {
                    View customView = tabAt.getCustomView();
                    if (customView instanceof SearchTabTextView) {
                        ((TextView) customView).setTextColor(colorStateList);
                    } else {
                        View viewLIZIZ = null;
                        if ((customView instanceof SearchTabWithTagView) && (searchTabWithTagView = (SearchTabWithTagView) customView) != null) {
                            viewLIZIZ = searchTabWithTagView.LIZIZ();
                        }
                        if (viewLIZIZ instanceof SearchTabTextView) {
                            ((TextView) viewLIZIZ).setTextColor(colorStateList);
                        }
                        if (viewLIZIZ instanceof SearchCommodityAccessibleTabTextView) {
                            ((TextView) viewLIZIZ).setTextColor(colorStateList);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    public final void LIZIZ(boolean z) {
        C1176800gcV c1176800gcV;
        C1176800gcV c1176800gcV2;
        C1176800gcV c1176800gcV3;
        C1176800gcV c1176800gcV4;
        if (!this.LJLILLLLZI && !SearchAmbientRefactorAB.LIZ()) {
            if (z) {
                Activity activity = this.LJJIIZI;
                if (activity != null) {
                    if (C0Z8X.LIZ(activity)) {
                        C1176790gcU c1176790gcU = this.LJJLIIIJLJLI;
                        if (c1176790gcU != null && (c1176800gcV4 = (C1176800gcV) c1176790gcU.LIZ) != null) {
                            c1176800gcV4.LJ = C1170870gSw.LIZLLL(activity, R.drawable.__res_0x7f085619);
                            c1176800gcV4.LIZJ = C1166390gLi.LIZJ(activity, R.drawable.__res_0x7f083025, R.color.__res_0x7f060192, 3);
                            c1176800gcV4.LIZLLL = this.LJJJLL;
                            if (!PrivacySearchManager.LIZIZ()) {
                                c1176800gcV4.LIZIZ = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f085655);
                            }
                        }
                        C1176760gcR c1176760gcR = this.LJJLIIIJLLLLLLLZ;
                        if (c1176760gcR != null) {
                            c1176760gcR.LIZ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061861));
                        }
                    } else {
                        C1176790gcU c1176790gcU2 = this.LJJLIIIJLJLI;
                        if (c1176790gcU2 != null && (c1176800gcV3 = (C1176800gcV) c1176790gcU2.LIZIZ) != null) {
                            c1176800gcV3.LJ = C1170870gSw.LIZLLL(activity, R.drawable.__res_0x7f085619);
                            c1176800gcV3.LIZJ = C1166390gLi.LIZJ(activity, R.drawable.__res_0x7f083025, R.color.__res_0x7f060192, 3);
                            c1176800gcV3.LIZLLL = this.LJJJLIIL;
                            if (!PrivacySearchManager.LIZIZ()) {
                                c1176800gcV3.LIZIZ = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f085655);
                            }
                        }
                        C1176760gcR c1176760gcR2 = this.LJJLIIIJLLLLLLLZ;
                        if (c1176760gcR2 != null) {
                            c1176760gcR2.LIZIZ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061861));
                        }
                    }
                }
                if (this.LJLJI) {
                    this.LJLJJI = true;
                    LJIIIZ();
                    return;
                }
                return;
            }
            if (C0Z8X.LIZ(this.LJJIIZI)) {
                C1176790gcU c1176790gcU3 = this.LJJLIIIJLJLI;
                if (c1176790gcU3 != null && (c1176800gcV2 = (C1176800gcV) c1176790gcU3.LIZ) != null) {
                    c1176800gcV2.LJ = this.LJJJLZIJ;
                    c1176800gcV2.LIZJ = this.LJJJJLL;
                    c1176800gcV2.LIZLLL = this.LJJJLIIL;
                    if (!PrivacySearchManager.LIZIZ()) {
                        c1176800gcV2.LIZIZ = this.LJJJJLI;
                    }
                }
                C1176760gcR c1176760gcR3 = this.LJJLIIIJLLLLLLLZ;
                if (c1176760gcR3 != null) {
                    c1176760gcR3.LIZ = Integer.valueOf(this.LJJIJIIJIL);
                }
            } else {
                C1176790gcU c1176790gcU4 = this.LJJLIIIJLJLI;
                if (c1176790gcU4 != null && (c1176800gcV = (C1176800gcV) c1176790gcU4.LIZIZ) != null) {
                    c1176800gcV.LJ = this.LJJJZ;
                    c1176800gcV.LIZJ = this.LJJJJZI;
                    c1176800gcV.LIZLLL = this.LJJJLL;
                    if (!PrivacySearchManager.LIZIZ()) {
                        c1176800gcV.LIZIZ = this.LJJJJZ;
                    }
                }
                C1176760gcR c1176760gcR4 = this.LJJLIIIJLLLLLLLZ;
                if (c1176760gcR4 != null) {
                    c1176760gcR4.LIZIZ = Integer.valueOf(this.LJJIJIL);
                }
            }
            if (!this.LJLJI) {
                return;
            }
            this.LJLJJI = false;
            LJIIIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x056c  */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0gcb] */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.0gcW] */
    /* JADX WARN: Type inference failed for: r6v130, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v18, types: [X.0gcU] */
    /* JADX WARN: Type inference failed for: r6v19, types: [X.0gcR] */
    /* JADX WARN: Type inference failed for: r6v20, types: [X.0gcc] */
    /* JADX WARN: Type inference failed for: r6v29, types: [X.0gcZ] */
    /* JADX WARN: Type inference failed for: r6v30, types: [X.0gbn] */
    /* JADX WARN: Type inference failed for: r6v31, types: [X.0gcT] */
    /* JADX WARN: Type inference failed for: r6v38, types: [X.0gcY] */
    /* JADX WARN: Type inference failed for: r6v84, types: [T, android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r7v9, types: [X.0gca] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.content.Context r20) {
        /*
            Method dump skipped, instructions count: 1390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper.LJFF(android.content.Context):void");
    }

    public final void LIZ(PropertyHolderViewTag tag, View view) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (view == null) {
            return;
        }
        this.LJLJL.put(tag, view);
    }
}
