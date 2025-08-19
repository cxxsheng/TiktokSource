package com.ss.ugc.aweme.large_font_mode_impl.view.opt;

import X.C042J;
import X.C20643915jW;
import X.C831550Wcw;
import Y.ACListenerS261S0200000_42;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS535S0100000_6;
import Y.ACListenerS79S0100000_42;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.view.opt.FontPreviewViewOpt;
import com.ss.ugc.aweme.large_font_mode_impl.view.opt.FontSettingSlider;
import com.ss.ugc.aweme.large_font_mode_impl.view.opt.LargeFontSettingsFragmentOpt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class LargeFontSettingsFragmentOpt extends AbsFragment {
    public final ILargeFontModeService c;
    public final List<C831550Wcw> d;
    public String e;
    public FontMode f;
    public FontMode g;
    public FontSettingSlider h;
    public FontPreviewViewOpt j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f14178m;
    public DuxSwitch n;
    public View o;
    public View p;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/aweme/large_font_mode_impl/view/opt/LargeFontSettingsFragmentOpt";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LargeFontSettingsFragmentOpt";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    public LargeFontSettingsFragmentOpt() {
        List<C831550Wcw> listListOf;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        this.c = iLargeFontModeServiceLIZ;
        if (iLargeFontModeServiceLIZ.needLimitFontScale()) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C831550Wcw[]{new C831550Wcw(FontMode.StandardFont100, "标准"), new C831550Wcw(FontMode.LargeFont115, "大号")});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C831550Wcw[]{new C831550Wcw(FontMode.StandardFont100, "标准"), new C831550Wcw(FontMode.LargeFont115, "大号"), new C831550Wcw(FontMode.LargeFont130, "超大号")});
        }
        this.d = listListOf;
        this.e = "";
        FontMode fontMode = FontMode.Uninitialized;
        this.f = fontMode;
        this.g = fontMode;
    }

    public final void uV(FontMode fontMode, boolean z) {
        boolean z2;
        if (fontMode != null && this.g != fontMode) {
            this.g = fontMode;
            DuxSwitch duxSwitch = this.n;
            if (duxSwitch != null) {
                if (fontMode == FontMode.FollowSystem) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                duxSwitch.setChecked(z2);
            }
            FontPreviewViewOpt fontPreviewViewOpt = this.j;
            if (fontPreviewViewOpt != null) {
                FontMode fontMode2 = this.g;
                Intrinsics.checkNotNullParameter(fontMode2, "fontMode");
                if (fontMode2 != fontPreviewViewOpt.j && fontMode2.getFontScale() != fontPreviewViewOpt.j.getFontScale()) {
                    for (Map.Entry entry : ((LinkedHashMap) fontPreviewViewOpt.h).entrySet()) {
                        View view = (View) entry.getKey();
                        C042J c042j = (C042J) entry.getValue();
                        if (view instanceof TextView) {
                            ((TextView) view).setTextSize(0, c042j.LIZJ * fontMode2.getFontScale());
                        } else if (view instanceof ImageView) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = MathKt__MathJVMKt.roundToInt(c042j.LIZ * fontMode2.getFontScale());
                                layoutParams.height = MathKt__MathJVMKt.roundToInt(c042j.LIZIZ * fontMode2.getFontScale());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        } else {
                            continue;
                        }
                    }
                    fontPreviewViewOpt.requestLayout();
                    fontPreviewViewOpt.j = fontMode2;
                } else {
                    fontPreviewViewOpt.j = fontMode2;
                }
            }
            if (!z) {
                Iterator<C831550Wcw> it = this.d.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().LIZ.getFontScale() >= this.g.getFontScale()) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                FontSettingSlider fontSettingSlider = this.h;
                if (fontSettingSlider != null) {
                    fontSettingSlider.LIZIZ(i, false);
                }
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Intent intent;
        Bundle extras;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.e = string;
            Intrinsics.checkNotNullExpressionValue(extras.getString("setting_previous_page", ""), "getString(...)");
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060123);
        immersionBarWith.autoDarkModeEnable(true);
        immersionBarWith.titleBarMarginTop(R.id.title_bar);
        immersionBarWith.init();
        this.h = (FontSettingSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tay);
        this.j = (FontPreviewViewOpt) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ult);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        this.f14178m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jeg);
        this.n = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jeh);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading_view);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fnp);
        View view2 = this.k;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4500));
        }
        View view3 = this.l;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS79S0100000_42(this, 76));
        }
        View view4 = getView();
        if (view4 != null) {
            view4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.15dr
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view5, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9 = i3 - i;
                    if (i9 != i7 - i5) {
                        LargeFontSettingsFragmentOpt largeFontSettingsFragmentOpt = this.a;
                        largeFontSettingsFragmentOpt.getClass();
                        if (i9 >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                            FontPreviewViewOpt fontPreviewViewOpt = largeFontSettingsFragmentOpt.j;
                            if (fontPreviewViewOpt != null) {
                                float f = 40;
                                ViewExtensionFunctionsKt.setMargin(fontPreviewViewOpt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            FontPreviewViewOpt fontPreviewViewOpt2 = largeFontSettingsFragmentOpt.j;
                            if (fontPreviewViewOpt2 != null) {
                                fontPreviewViewOpt2.LJIIJ(true);
                            }
                            if (i9 >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 800, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                                FontSettingSlider fontSettingSlider = largeFontSettingsFragmentOpt.h;
                                if (fontSettingSlider != null) {
                                    ViewGroup.LayoutParams layoutParams = fontSettingSlider.getLayoutParams();
                                    if (layoutParams != null) {
                                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 470, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fontSettingSlider, layoutParams);
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                }
                                return;
                            }
                            FontSettingSlider fontSettingSlider2 = largeFontSettingsFragmentOpt.h;
                            if (fontSettingSlider2 == null) {
                                return;
                            }
                            ViewGroup.LayoutParams layoutParams2 = fontSettingSlider2.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 390, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fontSettingSlider2, layoutParams2);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        FontPreviewViewOpt fontPreviewViewOpt3 = largeFontSettingsFragmentOpt.j;
                        if (fontPreviewViewOpt3 != null) {
                            float f2 = 16;
                            ViewExtensionFunctionsKt.setMargin(fontPreviewViewOpt3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        FontPreviewViewOpt fontPreviewViewOpt4 = largeFontSettingsFragmentOpt.j;
                        if (fontPreviewViewOpt4 != null) {
                            fontPreviewViewOpt4.LJIIJ(false);
                        }
                        if (i9 <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 400, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                            FontSettingSlider fontSettingSlider3 = largeFontSettingsFragmentOpt.h;
                            if (fontSettingSlider3 == null) {
                                return;
                            }
                            ViewGroup.LayoutParams layoutParams3 = fontSettingSlider3.getLayoutParams();
                            if (layoutParams3 != null) {
                                layoutParams3.width = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fontSettingSlider3, layoutParams3);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        FontSettingSlider fontSettingSlider4 = largeFontSettingsFragmentOpt.h;
                        if (fontSettingSlider4 == null) {
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams4 = fontSettingSlider4.getLayoutParams();
                        if (layoutParams4 != null) {
                            layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 390, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fontSettingSlider4, layoutParams4);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            });
        }
        this.f = FontUserSetting.LJIIIIZZ;
        FontSettingSlider fontSettingSlider = this.h;
        if (fontSettingSlider != null) {
            fontSettingSlider.LIZJ(this.d, new ALambdaS926S0100000_42(this, 557));
        }
        View view5 = this.f14178m;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        DuxSwitch duxSwitch = this.n;
        if (duxSwitch != null) {
            duxSwitch.setClickable(true);
        }
        DuxSwitch duxSwitch2 = this.n;
        if (duxSwitch2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(duxSwitch2, new CompoundButton.OnCheckedChangeListener() { // from class: X.15jL
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    FontMode fontMode;
                    if (z) {
                        this.a.uV(FontMode.FollowSystem, false);
                        return;
                    }
                    LargeFontSettingsFragmentOpt largeFontSettingsFragmentOpt = this.a;
                    FontSettingSlider fontSettingSlider2 = largeFontSettingsFragmentOpt.h;
                    if (fontSettingSlider2 != null) {
                        fontMode = this.a.d.get(fontSettingSlider2.getCurrentItemIndex()).LIZ;
                    } else {
                        fontMode = null;
                    }
                    largeFontSettingsFragmentOpt.uV(fontMode, false);
                }
            });
        }
        uV(this.f, false);
        if (FontUserSetting.LJFF && (activity = getActivity()) != null) {
            DmtDialog.Builder builder = new DmtDialog.Builder(activity);
            builder.setTitle(getString(R.string.__res_0x7f114fec));
            builder.setMessage(getString(R.string.__res_0x7f114feb));
            builder.setNegativeButton(getString(R.string.__res_0x7f114fe7), new ACListenerS535S0100000_6(activity, 87));
            builder.setPositiveButton(getString(R.string.__res_0x7f114ff7), new ACListenerS261S0200000_42(activity, this, 6));
            builder.setCancelable(false);
            builder.create().showDmtDialog();
        }
        int i = C20643915jW.LIZ;
        C20643915jW.LIZLLL(this.f.getModeLevel(), "enter_large_font_mode_setting", this.e, "v2");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ebd, viewGroup, false);
    }
}
