package kotlin.jvm.internal;

import X.C0FTY;
import X.C0UCT;
import X.C1841070xtu;
import X.C425320GfH;
import X.InterfaceC1373650lk0;
import X.InterfaceC1840990xtm;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.ui.IncentiveShareDialog;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS84S0201000_36 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        RecyclerView.Adapter runSafely = (RecyclerView.Adapter) obj;
        Intrinsics.checkNotNullParameter(runSafely, "$this$runSafely");
        runSafely.onBindViewHolder((RecyclerView.ViewHolder) aLambdaS84S0201000_36.l0, aLambdaS84S0201000_36.i2, (List) aLambdaS84S0201000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        RecyclerView.Adapter runSafely = (RecyclerView.Adapter) obj;
        Intrinsics.checkNotNullParameter(runSafely, "$this$runSafely");
        runSafely.onBindViewHolder((RecyclerView.ViewHolder) aLambdaS84S0201000_36.l0, aLambdaS84S0201000_36.i2, (List) aLambdaS84S0201000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        ((ArrayList) ((EnterpriseRecommendModel) aLambdaS84S0201000_36.l1).j).add(aLambdaS84S0201000_36.i2, (C0FTY) aLambdaS84S0201000_36.l0);
        EnterpriseRecommendModel enterpriseRecommendModel = (EnterpriseRecommendModel) aLambdaS84S0201000_36.l1;
        enterpriseRecommendModel.i = true;
        enterpriseRecommendModel.kl1();
        EnterpriseRecommendModel enterpriseRecommendModel2 = (EnterpriseRecommendModel) aLambdaS84S0201000_36.l1;
        enterpriseRecommendModel2.jl1(enterpriseRecommendModel2.j, enterpriseRecommendModel2.g);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1841070xtu c1841070xtu = (C1841070xtu) aLambdaS84S0201000_36.l1;
        InterfaceC1840990xtm interfaceC1840990xtm = c1841070xtu.f;
        if (interfaceC1840990xtm != null) {
            interfaceC1840990xtm.LIZ(c1841070xtu, (View) aLambdaS84S0201000_36.l0, aLambdaS84S0201000_36.i2);
        }
        ((C1841070xtu) aLambdaS84S0201000_36.l1).LIZ(aLambdaS84S0201000_36.i2, (View) aLambdaS84S0201000_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (aLambdaS84S0201000_36.i2 == ShareScene.GROUP.getValue() && iIntValue == 7601) {
            View view = ((IncentiveShareDialog) aLambdaS84S0201000_36.l1).confirmBtn;
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f08234e);
            }
            DuxTextView duxTextView = ((IncentiveShareDialog) aLambdaS84S0201000_36.l1).confirmBtnTextView;
            if (duxTextView != null) {
                duxTextView.setText(((Context) aLambdaS84S0201000_36.l0).getString(R.string.__res_0x7f1136ae));
            }
            View view2 = ((IncentiveShareDialog) aLambdaS84S0201000_36.l1).confirmBtn;
            if (view2 != null) {
                view2.setEnabled(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        C0UCT c0uct;
        CKGenericTemplateModel cKGenericTemplateModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((GenericTemplateMobHelper) aLambdaS84S0201000_36.l1).LJIJJ("edit_template_preview_page").builder());
        creativeMobEvent.appendParam(((GenericTemplateMobHelper) aLambdaS84S0201000_36.l1).LJIL((InterfaceC1373650lk0) aLambdaS84S0201000_36.l0, aLambdaS84S0201000_36.i2).builder());
        InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) aLambdaS84S0201000_36.l0;
        String bizExtra = null;
        if ((interfaceC1373650lk0 instanceof C0UCT) && (c0uct = (C0UCT) interfaceC1373650lk0) != null && (cKGenericTemplateModel = c0uct.LIZ) != null) {
            bizExtra = cKGenericTemplateModel.getBizExtra();
        }
        C425320GfH.LIZJ("show_mv_template", bizExtra, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        int type;
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS84S0201000_36.l0;
        if (genericTemplate != null && (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) != null) {
            type = (int) genericTemplateModel2.getType();
        } else {
            type = -1;
        }
        creativeMobEvent.appendParam("template_type", type);
        creativeMobEvent.appendParam("position", aLambdaS84S0201000_36.i2);
        GenericTemplate genericTemplate2 = (GenericTemplate) aLambdaS84S0201000_36.l0;
        if (genericTemplate2 == null || (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
            template_id = "";
        }
        creativeMobEvent.appendParam("template_id", template_id);
        BaseShortVideoContext baseShortVideoContextLJ = ((EditSlideEffectMobHelper) aLambdaS84S0201000_36.l1).a.LJ();
        if (baseShortVideoContextLJ != null) {
            creativeMobEvent.appendParam("is_multi_content", String.valueOf(MobUtilsKt.LJJJJLI(baseShortVideoContextLJ)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS84S0201000_36 aLambdaS84S0201000_36, Object obj) {
        int type;
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS84S0201000_36.l0;
        if (genericTemplate != null && (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) != null) {
            type = (int) genericTemplateModel2.getType();
        } else {
            type = -1;
        }
        creativeMobEvent.appendParam("template_type", type);
        creativeMobEvent.appendParam("position", aLambdaS84S0201000_36.i2);
        GenericTemplate genericTemplate2 = (GenericTemplate) aLambdaS84S0201000_36.l0;
        if (genericTemplate2 == null || (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
            template_id = "";
        }
        creativeMobEvent.appendParam("template_id", template_id);
        BaseShortVideoContext baseShortVideoContextLJ = ((EditSlideEffectMobHelper) aLambdaS84S0201000_36.l1).a.LJ();
        if (baseShortVideoContextLJ != null) {
            creativeMobEvent.appendParam("is_multi_content", String.valueOf(MobUtilsKt.LJJJJLI(baseShortVideoContextLJ)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0201000_36(GenericTemplateMobHelper genericTemplateMobHelper, InterfaceC1373650lk0 interfaceC1373650lk0, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = genericTemplateMobHelper;
        this.l0 = interfaceC1373650lk0;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0201000_36(EnterpriseRecommendModel enterpriseRecommendModel, int i, C0FTY c0fty, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = enterpriseRecommendModel;
        this.i2 = i;
        this.l0 = c0fty;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0201000_36(C1841070xtu c1841070xtu, View view, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1841070xtu;
        this.l0 = view;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0201000_36(GenericTemplate genericTemplate, int i, EditSlideEffectMobHelper editSlideEffectMobHelper, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = genericTemplate;
        this.i2 = i;
        this.l1 = editSlideEffectMobHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S0201000_36(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, List<Object> list) {
        super(1);
        this.$t = list;
        this.l0 = viewHolder;
        this.i2 = viewHolder2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0201000_36(int i, IncentiveShareDialog incentiveShareDialog, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = incentiveShareDialog;
        this.l0 = context;
    }
}
