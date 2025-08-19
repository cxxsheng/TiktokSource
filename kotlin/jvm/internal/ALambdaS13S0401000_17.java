package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C0GW1;
import X.InterfaceC1826950xX8;
import X.InterfaceC738030SqU;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.sticker.text2.edit.image.ImageTextStickerEditComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerComponentV2;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public class ALambdaS13S0401000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0401000_17 aLambdaS13S0401000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditStickerComponentV2 editStickerComponentV2 = new EditStickerComponentV2(it, (AbstractC2274651Dts) aLambdaS13S0401000_17.l2, aLambdaS13S0401000_17.i4, (Function1) aLambdaS13S0401000_17.l1);
        ((AlsComponentBuilder) aLambdaS13S0401000_17.l3).getClass();
        editStickerComponentV2.afterInit$als_release(jUptimeMillis);
        return editStickerComponentV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0401000_17 aLambdaS13S0401000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ImageTextStickerEditComponent imageTextStickerEditComponent = new ImageTextStickerEditComponent(it, (AbstractC2274651Dts) aLambdaS13S0401000_17.l2, aLambdaS13S0401000_17.i4, (InterfaceC738030SqU) aLambdaS13S0401000_17.l1);
        ((AlsComponentBuilder) aLambdaS13S0401000_17.l3).getClass();
        imageTextStickerEditComponent.afterInit$als_release(jUptimeMillis);
        return imageTextStickerEditComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0401000_17 aLambdaS13S0401000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditRootScene editRootScene = (EditRootScene) aLambdaS13S0401000_17.l2;
        int i = aLambdaS13S0401000_17.i4;
        View view = (View) aLambdaS13S0401000_17.l1;
        editRootScene.getClass();
        JediView.DefaultImpls.getLifecycleOwner(editRootScene);
        String stickers = ((EditRootScene) aLambdaS13S0401000_17.l2).LLLLIILL().getStickers();
        if (stickers == null) {
            stickers = "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickers, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listSplit$default) {
            if (!Intrinsics.areEqual(obj2, ((EditRootScene) aLambdaS13S0401000_17.l2).LLLLIILL().getEditPageSlideEffectMobModel().getEffectListString()) && !Intrinsics.areEqual(obj2, ((EditRootScene) aLambdaS13S0401000_17.l2).LLLLIILL().getSlideGenericTemplateModel().getTemplateId())) {
                arrayList.add(obj2);
            }
        }
        final VideoPublishEditModel videoPublishEditModelLLLLIILL = ((EditRootScene) aLambdaS13S0401000_17.l2).LLLLIILL();
        EditPageSlideSlipBottomStickerComponent editPageSlideSlipBottomStickerComponent = new EditPageSlideSlipBottomStickerComponent(editRootScene, i, view, editRootScene, arrayList, new EditSlideEffectMobHelper(new InterfaceC1826950xX8(videoPublishEditModelLLLLIILL) { // from class: X.0Tfc
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC1826950xX8
            public final ShortVideoContext LIZ() {
                return null;
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJFF() {
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJI() {
                return "video_edit_page";
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJIIJ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJIIJJI() {
                return "编辑页_prop_panel_";
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJIILIIL(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return "";
            }

            @Override // X.InterfaceC1826950xX8
            public final MvMobModel LJIILL() {
                return null;
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJIIZILJ() {
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJIJI(Effect effect) {
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJIJJ() {
                return null;
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJJ() {
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJJI() {
                return null;
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJJII() {
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final Triple<Integer, Integer, Integer> LJJIIJZLJL() {
                return null;
            }

            @Override // X.InterfaceC1826950xX8
            public final Map<String, Map<String, String>> LJLJLJ() {
                return null;
            }

            @Override // X.InterfaceC1826950xX8
            public final void T3() {
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean We() {
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final String scene() {
                return null;
            }

            @Override // X.InterfaceC1826950xX8
            public final BaseShortVideoContext LJ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1826950xX8
            public final Boolean LJIILLIIL() {
                return Boolean.FALSE;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LIZIZ() {
                return VideoPublishEditModelExtKt.LJIJJ(this.LIZ);
            }

            @Override // X.InterfaceC1826950xX8
            public final Pair<Integer, Integer> LIZJ() {
                return MobUtilsKt.LJJLIIIJ(this.LIZ);
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJIILJJIL() {
                return this.LIZ.fromPropEffectId;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJJIIZ() {
                return this.LIZ.musicId;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LIZLLL() {
                String creationId = this.LIZ.getEditContextModel().getCreationId();
                if (creationId == null) {
                    return "";
                }
                return creationId;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJII() {
                return this.LIZ.getEditReportModel().getEnterMethod();
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJIIIIZZ() {
                return this.LIZ.getEditReportModel().getShootEnterFrom();
            }

            @Override // X.InterfaceC1826950xX8
            public final Boolean LJIIIZ() {
                return Boolean.valueOf(VideoPublishEditModelExt.LJJLIIIIJ(this.LIZ));
            }

            @Override // X.InterfaceC1826950xX8
            public final Integer LJIJJLI() {
                return Integer.valueOf(this.LIZ.mCameraPosition);
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJIL() {
                return String.valueOf(this.LIZ.getEditReportModel().getDraftId());
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJJIII() {
                String str = this.LIZ.plusIconType;
                if (str == null) {
                    return "";
                }
                return str;
            }

            @Override // X.InterfaceC1826950xX8
            public final String contentType() {
                String contentType = this.LIZ.getEditReportModel().getContentType();
                if (contentType == null) {
                    return "";
                }
                return contentType;
            }

            @Override // X.InterfaceC1826950xX8
            public final String shootWay() {
                String shootWay = this.LIZ.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    return "";
                }
                return shootWay;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModelLLLLIILL, "editModel");
                this.LIZ = videoPublishEditModelLLLLIILL;
            }

            @Override // X.InterfaceC1826950xX8
            public final boolean LJJIFFI(Effect effect) {
                String propId;
                if (effect != null && VideoPublishEditModelExtKt.LJJLJLI(this.LIZ) && effect.getEffectId().length() > 0) {
                    EditInsertPropParam editInsertPropParam = this.LIZ.getEditInsertPropParam();
                    if (editInsertPropParam != null) {
                        propId = editInsertPropParam.getPropId();
                    } else {
                        propId = null;
                    }
                    if (Intrinsics.areEqual(propId, effect.getEffectId())) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC1826950xX8
            public final String LJIJ(C700330RSi c700330RSi) {
                boolean z;
                String string;
                String string2;
                String str = "";
                if (c700330RSi == null) {
                    return "";
                }
                Bundle bundle = c700330RSi.LJ;
                boolean z2 = false;
                if (bundle != null) {
                    z = bundle.getBoolean("is_edit_panel", false);
                } else {
                    z = false;
                }
                Bundle bundle2 = c700330RSi.LJ;
                if (bundle2 == null || (string = bundle2.getString("prop_tab_name")) == null) {
                    string = "";
                }
                Bundle bundle3 = c700330RSi.LJ;
                if (bundle3 != null && (string2 = bundle3.getString("search_method")) != null) {
                    str = string2;
                }
                if (z) {
                    if (str.length() > 0) {
                        z2 = true;
                    }
                    if (z2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("编辑页_prop_panel_面板_");
                        sb.append(str);
                        return StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("编辑页_prop_panel_面板_");
                    sb2.append(string);
                    return StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("编辑页_prop_panel_");
                sb3.append(string);
                return StringBuilderCache.release(sb3);
            }

            @Override // X.InterfaceC1826950xX8
            public final Pair<String, String> LJJIIJ(C700330RSi session, String str) {
                String string;
                Intrinsics.checkNotNullParameter(session, "session");
                Bundle bundle = session.LJ;
                if (bundle != null) {
                    string = bundle.getString("tab_type");
                } else {
                    string = null;
                }
                return new Pair<>(null, string);
            }
        }), it);
        ((AlsComponentBuilder) aLambdaS13S0401000_17.l3).getClass();
        editPageSlideSlipBottomStickerComponent.afterInit$als_release(jUptimeMillis);
        return editPageSlideSlipBottomStickerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0401000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, EditRootScene editRootScene, int i, View view, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = editRootScene;
        this.i4 = i;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0401000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i, Function1 function1, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = abstractC2274651Dts;
        this.i4 = i;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0401000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i, InterfaceC738030SqU interfaceC738030SqU, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = abstractC2274651Dts;
        this.i4 = i;
        this.l1 = interfaceC738030SqU;
    }
}
