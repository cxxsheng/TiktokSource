package com.bytedance.android.livesdk.livecommerce.skin;

import X.C0OPA;
import X.C0OPB;
import X.C0OPD;
import X.InterfaceC2345951Gla;
import X.InterfaceC624230OTq;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.TextLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBackgroundElement;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBaseViewUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinTabUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinTextElement;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveListSkinUIHelper implements InterfaceC2345951Gla {
    public List<String> LIZ;
    public final InterfaceC624230OTq LIZIZ;
    public Map<String, ? extends AbsECLiveSkinBaseUIConfig> LIZJ;
    public final C0OPA LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC2345951Gla
    public final C0OPA LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2345951Gla
    public final C0OPD LJII() {
        return (C0OPD) this.LJ.getValue();
    }

    @Override // X.InterfaceC2345951Gla
    public final List LIZJ() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZJ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("tab");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinTabUIConfig) || absECLiveSkinBaseUIConfig == null) {
            return null;
        }
        return absECLiveSkinBaseUIConfig.getRadius();
    }

    @Override // X.InterfaceC2345951Gla
    public final void LIZIZ(List<String> themes) {
        Intrinsics.checkNotNullParameter(themes, "themes");
        ECLiveSkinUtil eCLiveSkinUtil = ECLiveSkinUtil.LIZ;
        List<String> list = this.LIZ;
        eCLiveSkinUtil.getClass();
        if (!Intrinsics.areEqual(ECLiveSkinUtil.LJII(list), ECLiveSkinUtil.LJII(themes))) {
            this.LIZ = themes;
            this.LIZJ = ECLiveSkinUtil.LJFF("list", themes);
            C0OPA c0opa = this.LIZLLL;
            List<String> themes2 = this.LIZ;
            c0opa.getClass();
            Intrinsics.checkNotNullParameter(themes2, "themes");
            if (!Intrinsics.areEqual(ECLiveSkinUtil.LJII(c0opa.LIZ), ECLiveSkinUtil.LJII(themes2))) {
                c0opa.LIZ = themes2;
                c0opa.LIZIZ = ECLiveSkinUtil.LJFF("promotion_card", themes2);
            }
        }
    }

    public ECLiveListSkinUIHelper(List<String> themes, InterfaceC624230OTq interfaceC624230OTq) {
        Intrinsics.checkNotNullParameter(themes, "themes");
        this.LIZ = themes;
        this.LIZIZ = interfaceC624230OTq;
        ECLiveSkinUtil.LIZ.getClass();
        this.LIZJ = ECLiveSkinUtil.LJFF("list", themes);
        this.LIZLLL = new C0OPA(this.LIZ);
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(198));
    }

    @Override // X.InterfaceC2345951Gla
    public final ECLiveSkinBackgroundElement LJI(boolean z, boolean z2) {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinTabUIConfig eCLiveSkinTabUIConfig;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZJ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("tab");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinTabUIConfig) || (eCLiveSkinTabUIConfig = (ECLiveSkinTabUIConfig) absECLiveSkinBaseUIConfig) == null) {
            return null;
        }
        if (!z) {
            ECLiveSkinBaseViewUIConfig disabled = eCLiveSkinTabUIConfig.getDisabled();
            if (disabled == null) {
                return null;
            }
            return disabled.getBackground();
        }
        if (z2) {
            ECLiveSkinBaseViewUIConfig selected = eCLiveSkinTabUIConfig.getSelected();
            if (selected == null) {
                return null;
            }
            return selected.getBackground();
        }
        ECLiveSkinBaseViewUIConfig unselected = eCLiveSkinTabUIConfig.getUnselected();
        if (unselected == null) {
            return null;
        }
        return unselected.getBackground();
    }

    @Override // X.InterfaceC2345951Gla
    public final Integer LIZLLL(boolean z, boolean z2) {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinTabUIConfig eCLiveSkinTabUIConfig;
        ECLiveSkinTextElement text;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ;
        TextLargeModeConfig textConfig;
        Integer fontSize;
        ECLiveSkinTextElement text2;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ2;
        TextLargeModeConfig textConfig2;
        ECLiveSkinTextElement text3;
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ3;
        TextLargeModeConfig textConfig3;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZJ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("tab");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinTabUIConfig) || (eCLiveSkinTabUIConfig = (ECLiveSkinTabUIConfig) absECLiveSkinBaseUIConfig) == null) {
            return null;
        }
        if (!z) {
            InterfaceC624230OTq interfaceC624230OTq = this.LIZIZ;
            if (interfaceC624230OTq == null || (componentLargeModeConfigLIZIZ3 = interfaceC624230OTq.LIZIZ("List", "List.Tab.Text.Disabled")) == null || (textConfig3 = componentLargeModeConfigLIZIZ3.getTextConfig()) == null || (fontSize = textConfig3.getFontSize()) == null) {
                ECLiveSkinBaseViewUIConfig disabled = eCLiveSkinTabUIConfig.getDisabled();
                if (disabled == null || (text3 = disabled.getText()) == null) {
                    return null;
                }
                return Integer.valueOf(text3.getFontSize());
            }
        } else if (z2) {
            InterfaceC624230OTq interfaceC624230OTq2 = this.LIZIZ;
            if (interfaceC624230OTq2 == null || (componentLargeModeConfigLIZIZ2 = interfaceC624230OTq2.LIZIZ("List", "List.Tab.Text.Selected")) == null || (textConfig2 = componentLargeModeConfigLIZIZ2.getTextConfig()) == null || (fontSize = textConfig2.getFontSize()) == null) {
                ECLiveSkinBaseViewUIConfig selected = eCLiveSkinTabUIConfig.getSelected();
                if (selected == null || (text2 = selected.getText()) == null) {
                    return null;
                }
                return Integer.valueOf(text2.getFontSize());
            }
        } else {
            InterfaceC624230OTq interfaceC624230OTq3 = this.LIZIZ;
            if (interfaceC624230OTq3 == null || (componentLargeModeConfigLIZIZ = interfaceC624230OTq3.LIZIZ("List", "List.Tab.Text.Unselected")) == null || (textConfig = componentLargeModeConfigLIZIZ.getTextConfig()) == null || (fontSize = textConfig.getFontSize()) == null) {
                ECLiveSkinBaseViewUIConfig unselected = eCLiveSkinTabUIConfig.getUnselected();
                if (unselected == null || (text = unselected.getText()) == null) {
                    return null;
                }
                return Integer.valueOf(text.getFontSize());
            }
        }
        return fontSize;
    }

    @Override // X.InterfaceC2345951Gla
    public final Integer LJFF(boolean z, boolean z2) {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinTabUIConfig eCLiveSkinTabUIConfig;
        ECLiveSkinTextElement text;
        List<String> color;
        ECLiveSkinTextElement text2;
        List<String> color2;
        ECLiveSkinTextElement text3;
        List<String> color3;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZJ;
        String str = null;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("tab");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinTabUIConfig) || (eCLiveSkinTabUIConfig = (ECLiveSkinTabUIConfig) absECLiveSkinBaseUIConfig) == null) {
            return null;
        }
        if (!z) {
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            ECLiveSkinBaseViewUIConfig disabled = eCLiveSkinTabUIConfig.getDisabled();
            if (disabled != null && (text3 = disabled.getText()) != null && (color3 = text3.getColor()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) color3);
            }
            eCColorUtils.getClass();
            return ECColorUtils.LIZIZ(str);
        }
        if (z2) {
            ECColorUtils eCColorUtils2 = ECColorUtils.INSTANCE;
            ECLiveSkinBaseViewUIConfig selected = eCLiveSkinTabUIConfig.getSelected();
            if (selected != null && (text2 = selected.getText()) != null && (color2 = text2.getColor()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) color2);
            }
            eCColorUtils2.getClass();
            return ECColorUtils.LIZIZ(str);
        }
        ECColorUtils eCColorUtils3 = ECColorUtils.INSTANCE;
        ECLiveSkinBaseViewUIConfig unselected = eCLiveSkinTabUIConfig.getUnselected();
        if (unselected != null && (text = unselected.getText()) != null && (color = text.getColor()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        }
        eCColorUtils3.getClass();
        return ECColorUtils.LIZIZ(str);
    }

    @Override // X.InterfaceC2345951Gla
    public final Drawable LIZ(Context context, boolean z, boolean z2, ECDraweeView eCDraweeView) {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBackgroundElement eCLiveSkinBackgroundElementLJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZJ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("tab");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinTabUIConfig) || absECLiveSkinBaseUIConfig == null || (eCLiveSkinBackgroundElementLJI = LJI(z, z2)) == null) {
            return null;
        }
        ECLiveSkinBackgroundElement.Companion.getClass();
        return C0OPB.LIZ(eCLiveSkinBackgroundElementLJI, context, null, eCDraweeView);
    }
}
