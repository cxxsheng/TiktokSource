package kotlin.jvm.internal;

import X.AbstractActivityC763900Tr7;
import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0R66;
import X.C0T8M;
import X.C0TAL;
import X.C0TFA;
import X.C0TGO;
import X.C0UC2;
import X.C1373490ljk;
import X.C1879630yu6;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C424860GeX;
import X.C426560GhH;
import X.C520050KKy;
import X.C744930T3w;
import X.C751260TSf;
import X.C767570Tx2;
import X.C767630Tx8;
import X.C768970TzI;
import X.InterfaceC744940T3x;
import X.InterfaceC767530Twy;
import android.app.Activity;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.utility.url.UrlUtils;
import com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.privacy.DismissAction;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterVideoDownLoadComponent;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.AuthorSettingData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.SolidInfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.InfiniSlideGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm.OneClickFilmPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorRootComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.trim.UnifyEditorTrimGestureComponent;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS96S0400000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniBusinessRootComponent infiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, UnifyEditorRootComponent unifyEditorRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = unifyEditorRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ImageTemplateParams imageTemplateParams, C0UC2 c0uc2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = imageTemplateParams;
        this.l1 = c0uc2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, InfiniBusinessRootComponent infiniBusinessRootComponent, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = infiniBusinessRootComponent;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidInfiniBusinessRootComponent solidInfiniBusinessRootComponent, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = solidInfiniBusinessRootComponent;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C426560GhH c426560GhH, Ref.IntRef intRef, C751260TSf c751260TSf, SQLiteDatabase sQLiteDatabase, int i) {
        super(1);
        this.$t = i;
        this.l2 = c426560GhH;
        this.l1 = intRef;
        this.l3 = c751260TSf;
        this.l0 = sQLiteDatabase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C520050KKy c520050KKy, CreationData creationData, PublishModel publishModel, InterfaceC744940T3x interfaceC744940T3x, int i) {
        super(1);
        this.$t = i;
        this.l3 = c520050KKy;
        this.l0 = creationData;
        this.l2 = publishModel;
        this.l1 = interfaceC744940T3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS96S0400000_18(C0TGO c0tgo, C0TGO c0tgo2, PaymentChargePermissionResponse paymentChargePermissionResponse, BaseShortVideoContext baseShortVideoContext, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = c0tgo;
        this.l2 = c0tgo2;
        this.l1 = paymentChargePermissionResponse;
        this.l0 = baseShortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C767570Tx2 c767570Tx2, InfiniClipOriginalData infiniClipOriginalData, UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent, C767630Tx8 c767630Tx8, int i) {
        super(1);
        this.$t = i;
        this.l1 = c767570Tx2;
        this.l2 = infiniClipOriginalData;
        this.l3 = unifyEditorCropPreviewComponent;
        this.l0 = c767630Tx8;
    }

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        C0TGO c0tgo = (C0TGO) aLambdaS96S0400000_18.l3;
        PaymentChargePermissionResponse paymentChargePermissionResponse = (PaymentChargePermissionResponse) aLambdaS96S0400000_18.l2;
        c0tgo.LIZJ((BaseShortVideoContext) aLambdaS96S0400000_18.l1, (AuthorSettingData) obj, paymentChargePermissionResponse, (HashMap) aLambdaS96S0400000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        InfiniPackMode infiniPackMode;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS96S0400000_18((InfiniComposerImportBuilder) aLambdaS96S0400000_18.l3, (InfiniComposerImportBuilder) aLambdaS96S0400000_18.l1, (C1879630yu6) aLambdaS96S0400000_18.l0, (C424860GeX) aLambdaS96S0400000_18.l2, (List<? extends C1879630yu6>) 0));
        if (pack.getClips().get(0).getType() == InfiniResourceMode.VIDEO) {
            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
        } else {
            infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
        }
        pack.setType(infiniPackMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        GenericTemplateCutComponent genericTemplateCutComponent = new GenericTemplateCutComponent((AbstractC2274651Dts) aLambdaS96S0400000_18.l1, ((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).b);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        genericTemplateCutComponent.afterInit$als_release(jUptimeMillis);
        return genericTemplateCutComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        GenericTemplateCutComponent genericTemplateCutComponent = new GenericTemplateCutComponent((AbstractC2274651Dts) aLambdaS96S0400000_18.l1, ((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).b);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        genericTemplateCutComponent.afterInit$als_release(jUptimeMillis);
        return genericTemplateCutComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniStickerPanelComponent infiniStickerPanelComponent = new InfiniStickerPanelComponent(it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1, !CreationReviewerExtKt.LLLLZ(((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).p));
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniStickerPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniStickerPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        StickerPanelUIComponent stickerPanelUIComponent = new StickerPanelUIComponent(it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1, !CreationReviewerExtKt.LLLLZ(((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).p));
        ((FeatureDSLComponentBuilder) aLambdaS96S0400000_18.l3).afterInit(stickerPanelUIComponent, jUptimeMillis);
        return stickerPanelUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OneClickFilmSlideComponent oneClickFilmSlideComponent = new OneClickFilmSlideComponent(it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1);
        InterfaceC767530Twy interfaceC767530TwyP0 = ((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).P0();
        if (interfaceC767530TwyP0 != null) {
            interfaceC767530TwyP0.SE0(new C1373490ljk(oneClickFilmSlideComponent, oneClickFilmSlideComponent, false));
        }
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        oneClickFilmSlideComponent.afterInit$als_release(jUptimeMillis);
        return oneClickFilmSlideComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Activity activityLJ = C2274291DtI.LJ((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        OneClickFilmPanelComponent oneClickFilmPanelComponent = new OneClickFilmPanelComponent((AppCompatActivity) activityLJ, it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        oneClickFilmPanelComponent.afterInit$als_release(jUptimeMillis);
        return oneClickFilmPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        GenericTemplateCutComponent genericTemplateCutComponent = new GenericTemplateCutComponent((AbstractC2274651Dts) aLambdaS96S0400000_18.l1, ((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).b);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        genericTemplateCutComponent.afterInit$als_release(jUptimeMillis);
        return genericTemplateCutComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniStickerPanelComponent infiniStickerPanelComponent = new InfiniStickerPanelComponent(it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1, !CreationReviewerExtKt.LLLLZ(((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).p));
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniStickerPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniStickerPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        StickerPanelUIComponent stickerPanelUIComponent = new StickerPanelUIComponent(it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1, !CreationReviewerExtKt.LLLLZ(((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).p));
        ((FeatureDSLComponentBuilder) aLambdaS96S0400000_18.l3).afterInit(stickerPanelUIComponent, jUptimeMillis);
        return stickerPanelUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSlideEffectComponent infiniSlideEffectComponent = new InfiniSlideEffectComponent(((InfiniSlideGroupComponent) aLambdaS96S0400000_18.l2).k, it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniSlideEffectComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideEffectComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent = new InfiniSlideGenericTemplateComponent(((InfiniSlideGroupComponent) aLambdaS96S0400000_18.l2).k, it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniSlideGenericTemplateComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideGenericTemplateComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS96S0400000_18.l1;
        UnifyEditorRootComponent unifyEditorRootComponent = (UnifyEditorRootComponent) aLambdaS96S0400000_18.l2;
        UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent = new UnifyEditorCropPreviewComponent(abstractC2274651Dts, unifyEditorRootComponent.b, unifyEditorRootComponent.U);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        unifyEditorCropPreviewComponent.afterInit$als_release(jUptimeMillis);
        return unifyEditorCropPreviewComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UnifyEditorTrimGestureComponent unifyEditorTrimGestureComponent = new UnifyEditorTrimGestureComponent((AbstractC2274651Dts) aLambdaS96S0400000_18.l1, ((UnifyEditorRootComponent) aLambdaS96S0400000_18.l2).b);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        unifyEditorTrimGestureComponent.afterInit$als_release(jUptimeMillis);
        return unifyEditorTrimGestureComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterVideoDownLoadComponent chapterVideoDownLoadComponent = new ChapterVideoDownLoadComponent(it, (IChapterEditData) aLambdaS96S0400000_18.l1);
        ((AbstractActivityC763900Tr7) aLambdaS96S0400000_18.l2).l = chapterVideoDownLoadComponent;
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        chapterVideoDownLoadComponent.afterInit$als_release(jUptimeMillis);
        return chapterVideoDownLoadComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        DismissAction action = (DismissAction) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == DismissAction.CONFIRM) {
            C744930T3w c744930T3w = (C744930T3w) aLambdaS96S0400000_18.l1;
            if (c744930T3w != null) {
                LightningMobKt.LIZIZ("allow_share_notify_click", new ALambdaS902S0100000_18(c744930T3w, 403));
            }
            C0TAL.LIZJ((BaseShortVideoContext) aLambdaS96S0400000_18.l3, (Function0) aLambdaS96S0400000_18.l2, (C0TFA) aLambdaS96S0400000_18.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SimpleImageTemplateComponent simpleImageTemplateComponent = new SimpleImageTemplateComponent(it, (ImageTemplateParams) aLambdaS96S0400000_18.l2, (C0UC2) aLambdaS96S0400000_18.l1);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        simpleImageTemplateComponent.afterInit$als_release(jUptimeMillis);
        return simpleImageTemplateComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OneClickFilmSlideComponent oneClickFilmSlideComponent = new OneClickFilmSlideComponent(it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1);
        InterfaceC767530Twy interfaceC767530TwyO0 = ((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).O0();
        if (interfaceC767530TwyO0 != null) {
            interfaceC767530TwyO0.SE0(new C1373490ljk(oneClickFilmSlideComponent, oneClickFilmSlideComponent, false));
        }
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        oneClickFilmSlideComponent.afterInit$als_release(jUptimeMillis);
        return oneClickFilmSlideComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Activity activityLJ = C2274291DtI.LJ((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        OneClickFilmPanelComponent oneClickFilmPanelComponent = new OneClickFilmPanelComponent((AppCompatActivity) activityLJ, it, (AbstractC2274651Dts) aLambdaS96S0400000_18.l1);
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        oneClickFilmPanelComponent.afterInit$als_release(jUptimeMillis);
        return oneClickFilmPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        List<String> list;
        int iIndexOf;
        String str;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        InfiniComposerImportBuilder infiniComposerImportBuilder = (InfiniComposerImportBuilder) aLambdaS96S0400000_18.l3;
        C1879630yu6 c1879630yu6 = (C1879630yu6) aLambdaS96S0400000_18.l1;
        infiniComposerImportBuilder.getClass();
        InfiniComposerImportBuilder.LIZIZ(clip, c1879630yu6, true);
        C424860GeX c424860GeX = (C424860GeX) aLambdaS96S0400000_18.l0;
        if (c424860GeX != null && (list = c424860GeX.LIZ) != null && (!list.isEmpty()) && (iIndexOf = ((List) aLambdaS96S0400000_18.l2).indexOf((C1879630yu6) aLambdaS96S0400000_18.l1)) >= 0 && iIndexOf < ((C424860GeX) aLambdaS96S0400000_18.l0).LIZ.size()) {
            C424860GeX c424860GeX2 = (C424860GeX) aLambdaS96S0400000_18.l0;
            if (c424860GeX2 != null) {
                str = c424860GeX2.LIZ.get(iIndexOf);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                clip.setVoicePath(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS96S0400000_18.l1;
        InfiniBusinessRootComponent infiniBusinessRootComponent = (InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2;
        ObjectContainer objectContainer = infiniBusinessRootComponent.b;
        Activity activityLJ = C2274291DtI.LJ(infiniBusinessRootComponent);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        InfiniSlideGroupComponent infiniSlideGroupComponent = new InfiniSlideGroupComponent(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), it, abstractC2274651Dts);
        InterfaceC767530Twy interfaceC767530TwyO0 = ((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).O0();
        if (interfaceC767530TwyO0 != null) {
            interfaceC767530TwyO0.SE0(new C1373490ljk(infiniSlideGroupComponent, infiniSlideGroupComponent, false));
        }
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniSlideGroupComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS96S0400000_18.l1;
        InfiniBusinessRootComponent infiniBusinessRootComponent = (InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2;
        ObjectContainer objectContainer = infiniBusinessRootComponent.b;
        Activity activityLJ = C2274291DtI.LJ(infiniBusinessRootComponent);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = new InfiniSlideSlipBottomStickerComponent(abstractC2274651Dts, C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), new ArrayList(), it);
        InterfaceC767530Twy interfaceC767530TwyO0 = ((InfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).O0();
        if (interfaceC767530TwyO0 != null) {
            interfaceC767530TwyO0.SE0(new C1373490ljk(infiniSlideSlipBottomStickerComponent, infiniSlideSlipBottomStickerComponent, false));
        }
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniSlideSlipBottomStickerComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideSlipBottomStickerComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        List<String> list;
        int iIndexOf;
        String str;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        InfiniComposerImportBuilder infiniComposerImportBuilder = (InfiniComposerImportBuilder) aLambdaS96S0400000_18.l3;
        C1879630yu6 c1879630yu6 = (C1879630yu6) aLambdaS96S0400000_18.l1;
        infiniComposerImportBuilder.getClass();
        InfiniComposerImportBuilder.LIZIZ(clip, c1879630yu6, false);
        C424860GeX c424860GeX = (C424860GeX) aLambdaS96S0400000_18.l0;
        if (c424860GeX != null && (list = c424860GeX.LIZ) != null && (!list.isEmpty()) && (iIndexOf = ((List) aLambdaS96S0400000_18.l2).indexOf((C1879630yu6) aLambdaS96S0400000_18.l1)) >= 0 && iIndexOf < ((C424860GeX) aLambdaS96S0400000_18.l0).LIZ.size()) {
            C424860GeX c424860GeX2 = (C424860GeX) aLambdaS96S0400000_18.l0;
            if (c424860GeX2 != null) {
                str = c424860GeX2.LIZ.get(iIndexOf);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                clip.setVoicePath(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS96S0400000_18.l1;
        SolidInfiniBusinessRootComponent solidInfiniBusinessRootComponent = (SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2;
        ObjectContainer objectContainer = solidInfiniBusinessRootComponent.b;
        Activity activityLJ = C2274291DtI.LJ(solidInfiniBusinessRootComponent);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        InfiniSlideGroupComponent infiniSlideGroupComponent = new InfiniSlideGroupComponent(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), it, abstractC2274651Dts);
        InterfaceC767530Twy interfaceC767530TwyP0 = ((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).P0();
        if (interfaceC767530TwyP0 != null) {
            interfaceC767530TwyP0.SE0(new C1373490ljk(infiniSlideGroupComponent, infiniSlideGroupComponent, false));
        }
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniSlideGroupComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS96S0400000_18.l1;
        Activity activityLJ = C2274291DtI.LJ((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = new InfiniSlideSlipBottomStickerComponent(abstractC2274651Dts, (androidx.core.app.ComponentActivity) activityLJ, new ArrayList(), it);
        InterfaceC767530Twy interfaceC767530TwyP0 = ((SolidInfiniBusinessRootComponent) aLambdaS96S0400000_18.l2).P0();
        if (interfaceC767530TwyP0 != null) {
            interfaceC767530TwyP0.SE0(new C1373490ljk(infiniSlideSlipBottomStickerComponent, infiniSlideSlipBottomStickerComponent, false));
        }
        ((AlsComponentBuilder) aLambdaS96S0400000_18.l3).getClass();
        infiniSlideSlipBottomStickerComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideSlipBottomStickerComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        boolean z;
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int duration = (int) (((C767570Tx2) aLambdaS96S0400000_18.l1).LIZ().getDuration() / 1000);
        ToolsSeekBarState.Action action = ToolsSeekBarState.Action.VIDEO_CHANGE;
        if (((InfiniClipOriginalData) aLambdaS96S0400000_18.l2).getType() == InfiniResourceMode.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        return C768970TzI.LIZ(setState, (C767630Tx8) aLambdaS96S0400000_18.l0, null, 0, duration, action, false, z, null, null, null, null, null, ((UnifyEditorCropPreviewComponent) aLambdaS96S0400000_18.l3).x0().k20(), false, false, 28578);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) throws SQLException {
        BaseTableEntity it = (BaseTableEntity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C426560GhH c426560GhH = (C426560GhH) aLambdaS96S0400000_18.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("step: ");
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS96S0400000_18.l1;
        int i = intRef.element;
        intRef.element = i + 1;
        sb.append(i);
        sb.append('/');
        sb.append(((C751260TSf) aLambdaS96S0400000_18.l3).LIZ.size());
        sb.append(", tableName: ");
        sb.append(it.getTableName());
        c426560GhH.LIZJ(StringBuilderCache.release(sb));
        ((SQLiteDatabase) aLambdaS96S0400000_18.l0).execSQL(it.buildCreateSQL());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS96S0400000_18 r4, java.lang.Object r5) {
        /*
            X.0U8j r5 = (X.C771580U8j) r5
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            X.0SwN r0 = r0.M4
            if (r0 == 0) goto Lcf
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto Lcf
            java.util.List r0 = r0.getOriginDataList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            if (r0 == 0) goto Lcf
            int r1 = r0.getRotatedWidth()
            int r0 = r0.getRotatedHeight()
            if (r1 == 0) goto Lcf
            if (r0 == 0) goto Lcf
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
        L30:
            r5.LIZLLL = r1
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            com.ss.android.ugc.aweme.sticker.image.ImageEffect r2 = X.C771660U8r.LIZ(r0)
            if (r2 == 0) goto L43
            long r0 = java.lang.System.currentTimeMillis()
            r2.setApplyStartTime(r0)
        L43:
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            com.ss.android.ugc.aweme.sticker.image.ImageEffect r0 = X.C771660U8r.LIZ(r0)
            X.C0U8U.LIZLLL(r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = (com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime) r0
            kotlin.Lazy r0 = r0.LJJIIJZLJL
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.image.INLEImageTemplateEditor r2 = (com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.image.INLEImageTemplateEditor) r2
            X.0U8k r1 = new X.0U8k
            r1.<init>()
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = r5.LIZ
            r1.LIZ = r0
            java.lang.Boolean r0 = r5.LIZIZ
            r1.LIZIZ = r0
            java.lang.String r0 = r5.LIZJ
            r1.LIZJ = r0
            float r0 = r5.LIZLLL
            r1.LIZLLL = r0
            r2.LJLLL(r1)
            X.0S5E r2 = X.C0S5E.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "apply image template "
            r1.append(r0)
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.sticker.image.ImageEffect r0 = (com.ss.android.ugc.aweme.sticker.image.ImageEffect) r0
            com.ss.android.ugc.aweme.sticker.image.TemplateItem r0 = r0.getTemplateItem()
            r3 = 0
            if (r0 == 0) goto Lcd
            java.lang.Long r0 = r0.LIZJ()
        L8c:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJIIJ(r0)
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            kotlin.Lazy r0 = r0.H0
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel r2 = (com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel) r2
            if (r2 == 0) goto Lca
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.sticker.image.ImageEffect r1 = (com.ss.android.ugc.aweme.sticker.image.ImageEffect) r1
            r0 = 1
            r2.setUseImageTemplate(r0)
            com.ss.android.ugc.aweme.sticker.image.TemplateItem r0 = r1.getTemplateItem()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)
            r2.setTemplateStr(r0)
            com.ss.android.ugc.aweme.sticker.image.TemplateItem r0 = r1.getTemplateItem()
            if (r0 == 0) goto Lc7
            java.lang.Long r0 = r0.LIZJ()
            if (r0 == 0) goto Lc7
            java.lang.String r3 = r0.toString()
        Lc7:
            r2.setTemplateId(r3)
        Lca:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lcd:
            r0 = r3
            goto L8c
        Lcf:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS96S0400000_18.invoke$23(kotlin.jvm.internal.ALambdaS96S0400000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS96S0400000_18 aLambdaS96S0400000_18, Object obj) {
        int i;
        long playDuration;
        String shootEnterFrom;
        String enterMethod;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        List<InfiniClipOriginalData> originDataList2;
        InfiniClipOriginalData infiniClipOriginalData2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AutoRetryMob.LJ((C520050KKy) aLambdaS96S0400000_18.l3, creativeMobEvent);
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS96S0400000_18.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS96S0400000_18.l0));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS96S0400000_18.l0).getEditReportModel().getShootWay());
        int i2 = 1;
        if (((CreationData) aLambdaS96S0400000_18.l0).getEditReportModel().getDraftId() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_from_draft", i);
        creativeMobEvent.appendParam("is_republish", ((PublishModel) aLambdaS96S0400000_18.l2).isRetry() ? 1 : 0);
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS96S0400000_18.l0));
        creativeMobEvent.appendParam("is_multi_content", 0);
        creativeMobEvent.appendParam("app_background", ActivityStack.isAppBackGround() ? 1 : 0);
        creativeMobEvent.appendParam("is_infini", 1);
        creativeMobEvent.appendParam("prop_list", CreationReviewerExtKt.LJJIJIIJI((CreationData) aLambdaS96S0400000_18.l0));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationData) aLambdaS96S0400000_18.l0).getEditorData().getPackData());
        if (infiniPackData != null && (originDataList2 = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData2 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList2)) != null) {
            playDuration = infiniClipOriginalData2.getPlayDuration();
        } else {
            playDuration = 0;
        }
        creativeMobEvent.appendParam("source_duration", playDuration);
        Integer materialMediaType = ((CreationData) aLambdaS96S0400000_18.l0).getEditDuetModel().getMaterialMediaType();
        String originResourcePath = null;
        if (materialMediaType != null && materialMediaType.intValue() != -1) {
            creativeMobEvent.appendParam("duet_from_type", materialMediaType.intValue());
        }
        CreationData creationData = (CreationData) aLambdaS96S0400000_18.l0;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) aLambdaS96S0400000_18.l1;
        try {
            boolean zAreEqual = Intrinsics.areEqual("share", creationData.getEditReportModel().getContentType());
            if (!zAreEqual) {
                i2 = 0;
            }
            creativeMobEvent.appendParam("is_share_post", i2);
            if (zAreEqual) {
                creativeMobEvent.appendParam("share_from_key", CreationReviewerExtKt.LJL(creationData));
                creativeMobEvent.appendParam("share_from_type", CreationReviewerExtKt.LJLI(creationData));
                EditReportModel editReportModel = creationData.getEditReportModel();
                if (editReportModel != null) {
                    shootEnterFrom = editReportModel.getShootEnterFrom();
                } else {
                    shootEnterFrom = null;
                }
                creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
                EditReportModel editReportModel2 = creationData.getEditReportModel();
                if (editReportModel2 != null) {
                    enterMethod = editReportModel2.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                creativeMobEvent.appendParam("share_enter_method", enterMethod);
                InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData2 != null && (originDataList = infiniPackData2.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
                    originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                }
                creativeMobEvent.appendParam("is_edit_stream", Boolean.valueOf(UrlUtils.isHttpUrl(originResourcePath)));
            }
            creativeMobEvent.appendParam("mv_id", CreationReviewerExtKt.LJJLIIIJLJLI(creationData));
            MobUtilsKt.LJI(creativeMobEvent, interfaceC744940T3x);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.inf.cal2.InfiniPublishEndingTaskCallback$onError$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        InterfaceC744940T3x interfaceC744940T3x2 = (InterfaceC744940T3x) aLambdaS96S0400000_18.l1;
        try {
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
            String creationId = interfaceC744940T3x2.getEditContextModel().getCreationId();
            String str = "none";
            if (creationId == null) {
                creationId = "none";
            }
            String shootWay = interfaceC744940T3x2.getEditReportModel().getShootWay();
            if (shootWay != null) {
                str = shootWay;
            }
            String json = GsonUtil.toJson(creativeMobEvent.builder());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            creationXBizServiceImpl.LIZIZ(new C0T8M(creationId, str, "publish_fail", json));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wa.inf.cal2.InfiniPublishEndingTaskCallback$onError$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS96S0400000_18(InfiniComposerImportBuilder infiniComposerImportBuilder, InfiniComposerImportBuilder infiniComposerImportBuilder2, C1879630yu6 c1879630yu6, C424860GeX c424860GeX, List<? extends C1879630yu6> list) {
        super(1);
        this.$t = list;
        this.l3 = infiniComposerImportBuilder;
        this.l1 = infiniComposerImportBuilder2;
        this.l0 = c1879630yu6;
        this.l2 = c424860GeX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, Effect effect, PackEditorRuntime packEditorRuntime, ImageEffect imageEffect, int i) {
        super(1);
        this.$t = i;
        this.l3 = infiniSlideSlipBottomStickerComponent;
        this.l1 = effect;
        this.l0 = packEditorRuntime;
        this.l2 = imageEffect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS96S0400000_18(C744930T3w c744930T3w, C744930T3w c744930T3w2, C0TFA c0tfa, BaseShortVideoContext baseShortVideoContext, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = c744930T3w;
        this.l0 = c744930T3w2;
        this.l3 = c0tfa;
        this.l2 = baseShortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, SolidInfiniBusinessRootComponent solidInfiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = solidInfiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, SolidInfiniBusinessRootComponent solidInfiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = solidInfiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, IChapterEditData iChapterEditData, AbstractActivityC763900Tr7 abstractActivityC763900Tr7, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = iChapterEditData;
        this.l2 = abstractActivityC763900Tr7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniBusinessRootComponent infiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0400000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniSlideGroupComponent infiniSlideGroupComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniSlideGroupComponent;
    }
}
