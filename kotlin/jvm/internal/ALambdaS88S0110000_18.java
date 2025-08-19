package kotlin.jvm.internal;

import X.C0T4Q;
import X.C0TA1;
import X.C0TQX;
import X.C0UCM;
import X.C1341480ku7;
import X.C2268221DjV;
import X.C23659098s;
import X.C545170LJo;
import X.C677390Qas;
import X.C693630R2o;
import X.C739690StA;
import X.C744930T3w;
import X.C747580TEb;
import X.C749650TMa;
import X.C756170Tee;
import X.C766230Tus;
import X.C766240Tut;
import X.C771820U9h;
import X.C771880U9n;
import X.InterfaceC383470Ety;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC761440Tn9;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiRecoverData;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDownloadSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.adapt.EffectApplyFeatureAdaptComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.packsclipschange.BugFixLivePhotoStaticImport;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.packsclipschange.PacksClipsChangeLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS88S0110000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(C0TA1 c0ta1, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0ta1;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(ChapterMob chapterMob, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = chapterMob;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(EditInfoStickerConfigure editInfoStickerConfigure, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editInfoStickerConfigure;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishAdvancedSettingsPanelManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(AllowDownloadSettingItem allowDownloadSettingItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = allowDownloadSettingItem;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniMomentStyleBottomBarComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniSlideSlipBottomStickerComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(PacksClipsChangeLogicComponent packsClipsChangeLogicComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = packsClipsChangeLogicComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(OneClickFilmSlideComponent oneClickFilmSlideComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = oneClickFilmSlideComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(InfiniPixelTemplateComponent infiniPixelTemplateComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniPixelTemplateComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(EditPageSlideSlipBottomStickerComponent editPageSlideSlipBottomStickerComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editPageSlideSlipBottomStickerComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(StoryEditBottomBarScene storyEditBottomBarScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = storyEditBottomBarScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0110000_18(List list, List<C756170Tee> list2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.z1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(boolean z, IEditDataDelegate iEditDataDelegate, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = iEditDataDelegate;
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
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS88S0110000_18.z1) {
            str = "auto";
        } else {
            str = "click";
        }
        creativeMobEvent.appendParam("enter_method", str);
        VideoEditPageMobHelper.LIZIZ(creativeMobEvent, (IEditDataDelegate) aLambdaS88S0110000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0TA1 c0ta1 = (C0TA1) aLambdaS88S0110000_18.l0;
        C0T4Q.LIZ(it, c0ta1.LIZ, c0ta1.LIZIZ.getPageType());
        it.appendParam("to_status", aLambdaS88S0110000_18.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C744930T3w) aLambdaS88S0110000_18.l0).LIZ(it);
        it.appendParam("to_status", aLambdaS88S0110000_18.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        C766240Tut setState = (C766240Tut) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C766240Tut.LIZ(setState, null, new C766230Tus((Bitmap) aLambdaS88S0110000_18.l0, aLambdaS88S0110000_18.z1), null, 0.0f, null, 123);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0UCM c0ucmT0 = ((EffectApplyFeatureAdaptComponent) aLambdaS88S0110000_18.l0).t0();
        if (c0ucmT0 != null) {
            c0ucmT0.jI(OptimizeEditToolbarLocalPosition.CROP, aLambdaS88S0110000_18.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        ((InfiniSlideSlipBottomStickerComponent) aLambdaS88S0110000_18.l0).o1().changeFavoriteIcon(!aLambdaS88S0110000_18.z1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS88S0110000_18.z1) {
            str = "auto_landing";
        } else {
            str = "click_tab";
        }
        creativeMobEvent.appendParam("enter_method", str);
        VideoEditPageMobHelper.LIZIZ(creativeMobEvent, (IEditDataDelegate) aLambdaS88S0110000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0UCM c0ucmW1 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS88S0110000_18.l0).w1();
        if (c0ucmW1 != null) {
            c0ucmW1.jI(OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE, !aLambdaS88S0110000_18.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0UCM c0ucmZ0 = ((GenericTemplateEntranceComponent) aLambdaS88S0110000_18.l0).z0();
        if (c0ucmZ0 != null) {
            c0ucmZ0.jI(OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE, !aLambdaS88S0110000_18.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        infini.pack(new ALambdaS88S0110000_18((PacksClipsChangeLogicComponent) aLambdaS88S0110000_18.l0, aLambdaS88S0110000_18.z1, 22));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GenericTemplateUIComponent) aLambdaS88S0110000_18.l0).T0().jI(OptimizeEditToolbarLocalPosition.EFFECT, aLambdaS88S0110000_18.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OneClickFilmSlideComponent) aLambdaS88S0110000_18.l0).X0().jI(OptimizeEditToolbarLocalPosition.EFFECT, aLambdaS88S0110000_18.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(VideoEditPageMobHelper.LJFF((EditInfoStickerConfigure) aLambdaS88S0110000_18.l0, aLambdaS88S0110000_18.z1, false, 4).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        ((EditPageSlideSlipBottomStickerComponent) aLambdaS88S0110000_18.l0).z0().changeFavoriteIcon(!aLambdaS88S0110000_18.z1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(VideoEditPageMobHelper.LJFF((EditInfoStickerConfigure) aLambdaS88S0110000_18.l0, false, aLambdaS88S0110000_18.z1, 2).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(VideoEditPageMobHelper.LJFF((EditInfoStickerConfigure) aLambdaS88S0110000_18.l0, false, aLambdaS88S0110000_18.z1, 2).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C744930T3w) aLambdaS88S0110000_18.l0).LIZ(it);
        it.appendParam("enter_method", "publishing");
        if (aLambdaS88S0110000_18.z1) {
            str = "on";
        } else {
            str = "off";
        }
        it.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0UCM c0ucmT0 = ((EffectApplyFeatureAdaptComponent) aLambdaS88S0110000_18.l0).t0();
        if (c0ucmT0 != null) {
            c0ucmT0.jI(OptimizeEditToolbarLocalPosition.UNIFY_EDITOR, aLambdaS88S0110000_18.z1);
            c0ucmT0.jI(OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED, aLambdaS88S0110000_18.z1);
            c0ucmT0.jI(OptimizeEditToolbarLocalPosition.TAG_STICKER, aLambdaS88S0110000_18.z1);
            c0ucmT0.jI(OptimizeEditToolbarLocalPosition.TRIM, aLambdaS88S0110000_18.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        if (((GenericEffectPanelModel) aLambdaS88S0110000_18.l0).getEffectId() != null) {
            C2268221DjV.LIZ().getIStickerPropService().getClass();
            EventBusWrapper.post(new C1341480ku7());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, new C693630R2o(((InfiniPixelTemplateComponent) aLambdaS88S0110000_18.l0).z), null, null, null, null, null, null, new C693630R2o(C771880U9n.LIZ), null, new C693630R2o(Boolean.valueOf(aLambdaS88S0110000_18.z1)), null, null, 27645);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, new C693630R2o(((InfiniPixelTemplateComponent) aLambdaS88S0110000_18.l0).x), null, null, null, null, null, null, Boolean.valueOf(aLambdaS88S0110000_18.z1), null, null, null, 30715);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS88S0110000_18.l0).LIZ();
        eventMapBuilderLIZ.appendParam("enter_from", "video_post_page");
        if (aLambdaS88S0110000_18.z1) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderLIZ.appendParam("ai_chapter_auto_application_to_status", str);
        eventMapBuilderLIZ.appendParam("author_id", AccountProxyService.userService().getCurUser().getUid());
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PublishAdvancedSettingsPanelManager) aLambdaS88S0110000_18.l0).LIZ(it);
        it.appendParam("enter_method", "publishing");
        if (aLambdaS88S0110000_18.z1) {
            str = "on";
        } else {
            str = "off";
        }
        it.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AllowDownloadSettingItem allowDownloadSettingItem = (AllowDownloadSettingItem) aLambdaS88S0110000_18.l0;
        C0T4Q.LIZ(it, allowDownloadSettingItem.LIZ, allowDownloadSettingItem.LIZIZ.getPageType());
        it.appendParam("enter_method", "publishing");
        if (aLambdaS88S0110000_18.z1) {
            str = "on";
        } else {
            str = "off";
        }
        it.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        for (InterfaceC741680SwN interfaceC741680SwN : ((GenericTemplateUIComponent) aLambdaS88S0110000_18.l0).ik().Ae().LJJIJLIJ()) {
            GenericTemplateUIComponent genericTemplateUIComponent = (GenericTemplateUIComponent) aLambdaS88S0110000_18.l0;
            InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) genericTemplateUIComponent.F.getValue(genericTemplateUIComponent, GenericTemplateUIComponent.v2[22]);
            if (interfaceC761440Tn9 != null) {
                interfaceC761440Tn9.VU0(aLambdaS88S0110000_18.z1, interfaceC741680SwN, new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("一键成片")));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        for (InterfaceC741680SwN interfaceC741680SwN : ((OneClickFilmSlideComponent) aLambdaS88S0110000_18.l0).ik().Ae().LJJIJLIJ()) {
            OneClickFilmSlideComponent oneClickFilmSlideComponent = (OneClickFilmSlideComponent) aLambdaS88S0110000_18.l0;
            InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) oneClickFilmSlideComponent.q.getValue(oneClickFilmSlideComponent, OneClickFilmSlideComponent.x2[13]);
            if (interfaceC761440Tn9 != null) {
                interfaceC761440Tn9.VU0(aLambdaS88S0110000_18.z1, interfaceC741680SwN, new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("一键成片")));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS88S0110000_18.l0).LIZ();
        eventMapBuilderLIZ.appendParam("creation_id", ((ChapterMob) aLambdaS88S0110000_18.l0).LIZ.getCreationId());
        eventMapBuilderLIZ.appendParam("author_id", AccountProxyService.userService().getCurUser().getUid());
        eventMapBuilderLIZ.appendParam("enter_from", "video_post_page");
        if (aLambdaS88S0110000_18.z1) {
            str = "synchronize";
        } else {
            str = BuiltinFetcher.BUILTIN_DIR;
        }
        eventMapBuilderLIZ.appendParam("popup_type", str);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        InfiniPackMode infiniPackMode;
        boolean z;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        if (((List) aLambdaS88S0110000_18.l0).size() > 1) {
            infiniPackMode = InfiniPackMode.MULTI;
        } else if (!Intrinsics.areEqual(((C756170Tee) ((List) aLambdaS88S0110000_18.l0).get(0)).LJIIJ, C677390Qas.LIZ) && aLambdaS88S0110000_18.z1) {
            infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
        } else {
            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
        }
        pack.setType(infiniPackMode);
        for (C756170Tee c756170Tee : (List) aLambdaS88S0110000_18.l0) {
            int i = c756170Tee.LJIIIZ;
            if (i != 90 && i != 270) {
                z = false;
            } else {
                z = true;
            }
            String str = c756170Tee.LIZLLL;
            if (str.length() == 0) {
                str = c756170Tee.LIZIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("assembleInfiniComposer ");
            sb.append(c756170Tee.LIZIZ);
            sb.append(' ');
            sb.append(z);
            sb.append(' ');
            sb.append(c756170Tee.LJIIIZ);
            C545170LJo.LIZ(StringBuilderCache.release(sb));
            pack.clip(new ALambdaS16S1110000_18(c756170Tee, str, z, 3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        FragmentActivity activity;
        int i;
        ((Boolean) obj).booleanValue();
        UploadSaveModel saveModel = ((C0TA1) aLambdaS88S0110000_18.l0).LIZ.getPublishModel().getSaveModel();
        if (saveModel != null) {
            saveModel.setWaterMark(aLambdaS88S0110000_18.z1);
        }
        C0TA1 c0ta1 = (C0TA1) aLambdaS88S0110000_18.l0;
        boolean z = aLambdaS88S0110000_18.z1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C0TA1) aLambdaS88S0110000_18.l0).LIZIZ.getActivity().getString(R.string.__res_0x7f11b865));
        if (PrivacyPermissionService.LIZIZ.isWaterMarkChecked(null)) {
            activity = ((C0TA1) aLambdaS88S0110000_18.l0).LIZIZ.getActivity();
            i = R.string.__res_0x7f11871c;
        } else {
            activity = ((C0TA1) aLambdaS88S0110000_18.l0).LIZIZ.getActivity();
            i = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i));
        BasePublishSwitchSettingItem.LJJIII(c0ta1, null, z, new C747580TEb(StringBuilderCache.release(sb)), 79);
        LightningMobKt.LIZIZ("click_watermark_button", new ALambdaS88S0110000_18((C0TA1) aLambdaS88S0110000_18.l0, aLambdaS88S0110000_18.z1, 10));
        C749650TMa c749650TMa = C749650TMa.LIZ;
        ((C0TA1) aLambdaS88S0110000_18.l0).LIZIZ.getActivity();
        c749650TMa.getClass();
        C749650TMa.LIZIZ("change_self_watermark_config");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS88S0110000_18 r13, java.lang.Object r14) {
        /*
            r5 = r14
            X.0Tr0 r5 = (X.C763830Tr0) r5
            java.lang.String r0 = "$this$setState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent r0 = (com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r6 = X.C0TQY.LJII(r0)
            boolean r7 = r13.z1
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent r0 = (com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZLLIL(r0)
            r3 = 1
            r8 = r0 ^ 1
            java.lang.Object r2 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent r2 = (com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent) r2
            X.0TnV r1 = r2.l
            kotlin.reflect.KProperty<java.lang.Object>[] r4 = com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent.u
            r0 = 5
            r0 = r4[r0]
            java.lang.Object r0 = r1.getValue(r2, r0)
            if (r0 != 0) goto L85
            java.lang.Object r2 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent r2 = (com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent) r2
            X.0TnW r1 = r2.f13197m
            r0 = 6
            r0 = r4[r0]
            java.lang.Object r0 = r1.getValue(r2, r0)
            if (r0 != 0) goto L85
            r9 = 0
        L46:
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent r0 = (com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.getCreationData()
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishNew.LIZ()
            if (r0 == 0) goto L78
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationStoryPublishExtKt.LIZ(r1, r3)
        L5d:
            if (r0 != 0) goto L76
            boolean r0 = com.ss.android.ugc.aweme.property.SimplePublisherBottomRightBtn.LIZ()
            if (r0 == 0) goto L76
            r10 = 1
        L66:
            com.bytedance.als.ui.state.UIEvent r11 = new com.bytedance.als.ui.state.UIEvent
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r11.<init>(r0)
            r12 = 0
            r14 = 385(0x181, float:5.4E-43)
            r13 = r12
            X.0Tr0 r0 = X.C763830Tr0.LIZ(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L76:
            r10 = 0
            goto L66
        L78:
            r0 = 534(0x216, float:7.48E-43)
            kotlin.jvm.internal.AFLambdaS316S0000000_18 r0 = kotlin.jvm.internal.AFLambdaS316S0000000_18.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS316S0000000_18 r0 = (kotlin.jvm.internal.AFLambdaS316S0000000_18) r0
            boolean r0 = X.C0TQY.LJIIIIZZ(r1, r0)
            goto L5d
        L85:
            r9 = 1
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S0110000_18.invoke$14(kotlin.jvm.internal.ALambdaS88S0110000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        View view = ((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).i;
        Integer numValueOf2 = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("nextStep.visibility", numValueOf);
        creativeMobEvent.appendParam("fromLiveData", Boolean.valueOf(aLambdaS88S0110000_18.z1));
        creativeMobEvent.appendParam("shootWay", ((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLJLIL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shootMode", ((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLJLIL().getEditContextModel().getShootMode());
        creativeMobEvent.appendParam("isPhotoVideo", Boolean.valueOf(VideoPublishEditModelExtKt.LJJZZI(((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLJLIL())));
        creativeMobEvent.appendParam("isUploadVideo", Boolean.valueOf(!((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLJLIL().isUploadVideo()));
        EditContextModel editContextModel = ((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLJLIL().getEditContextModel();
        if (editContextModel != null) {
            numValueOf2 = Integer.valueOf(editContextModel.getEditPageBottomButtonStyle());
        }
        creativeMobEvent.appendParam("editPageButtonStyle", numValueOf2);
        VideoPublishEditModel videoPublishEditModelLLJLIL = ((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLJLIL();
        ((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLLFF();
        creativeMobEvent.appendParam("!needDisableQuickPublish", Boolean.valueOf(!C0TQX.LIZJ(videoPublishEditModelLLJLIL, ((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).LLJZIJLIL())));
        creativeMobEvent.appendParam("!disableNextStepFromOut", Boolean.valueOf(!((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).f13900X));
        creativeMobEvent.appendParam("disableNextStepWhenEnter", Boolean.valueOf(((StoryEditBottomBarScene) aLambdaS88S0110000_18.l0).f13901Y));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        ArrayList arrayList;
        InfiniClipOriginalData originalData;
        AIImageRecoveryData recoveryData;
        boolean z;
        InfiniAiRecoverData infiniAiRecoverData;
        AIImageRecoveryData recoveryData2;
        Object objT0;
        Integer numValueOf;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.setType(InfiniPackMode.MULTI);
        List<InfiniPackData> packData = ((PacksClipsChangeLogicComponent) aLambdaS88S0110000_18.l0).getCreationData().getEditorData().getPackData();
        PacksClipsChangeLogicComponent packsClipsChangeLogicComponent = (PacksClipsChangeLogicComponent) aLambdaS88S0110000_18.l0;
        boolean z2 = aLambdaS88S0110000_18.z1;
        for (InfiniPackData infiniPackData : packData) {
            Lazy lazy = BugFixLivePhotoStaticImport.LIZ;
            int i = 0;
            if (((Boolean) BugFixLivePhotoStaticImport.LIZ.getValue()).booleanValue()) {
                arrayList = new ArrayList();
                if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
                    if (InfiniPackDataReviewerExtKt.LJJJLZIJ(infiniPackData)) {
                        arrayList.addAll(infiniPackData.getOriginDataList());
                    } else {
                        InfiniPackLivePhotoData livePhotoData = infiniPackData.getLivePhotoData();
                        if (livePhotoData != null && (numValueOf = Integer.valueOf(livePhotoData.getMode())) != null && numValueOf.intValue() != 1 && numValueOf.intValue() != 2 && numValueOf.intValue() == 3) {
                            Iterator<T> it = infiniPackData.getOriginDataList().iterator();
                            while (it.hasNext()) {
                                objT0 = it.next();
                                if (((InfiniClipOriginalData) objT0).getType() == InfiniResourceMode.IMAGE) {
                                }
                            }
                        } else {
                            objT0 = packsClipsChangeLogicComponent.t0(infiniPackData);
                        }
                        if (objT0 != null) {
                            arrayList.add(objT0);
                        }
                    }
                } else {
                    List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
                    for (Object originalData2 : originDataList) {
                        if (z2 && (infiniAiRecoverData = (InfiniAiRecoverData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getAiCommonData().getRecoverDataStack())) != null && infiniAiRecoverData.getRecoveryData() != null) {
                            InfiniAiRecoverData infiniAiRecoverData2 = (InfiniAiRecoverData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getAiCommonData().getRecoverDataStack());
                            if (infiniAiRecoverData2 != null && (recoveryData2 = infiniAiRecoverData2.getRecoveryData()) != null) {
                                originalData2 = recoveryData2.getOriginalData();
                            } else {
                                originalData2 = null;
                            }
                            Intrinsics.checkNotNull(originalData2);
                        }
                        arrayList.add(originalData2);
                    }
                }
            } else {
                List<InfiniClipOriginalData> originDataList2 = infiniPackData.getOriginDataList();
                arrayList = new ArrayList();
                for (InfiniClipOriginalData infiniClipOriginalData : originDataList2) {
                    InfiniClipOriginalData infiniClipOriginalDataLIZ = infiniClipOriginalData;
                    if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
                        if (infiniClipOriginalData.getType() == InfiniResourceMode.VIDEO) {
                            z = true;
                        } else {
                            z = false;
                        }
                        infiniClipOriginalDataLIZ = C23659098s.LIZ(Boolean.valueOf(z), infiniClipOriginalData);
                    } else if (z2) {
                        InfiniAiRecoverData infiniAiRecoverData3 = (InfiniAiRecoverData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getAiCommonData().getRecoverDataStack());
                        infiniClipOriginalDataLIZ = infiniClipOriginalData;
                        if (infiniAiRecoverData3 != null) {
                            infiniClipOriginalDataLIZ = infiniClipOriginalData;
                            if (infiniAiRecoverData3.getRecoveryData() != null) {
                                InfiniAiRecoverData infiniAiRecoverData4 = (InfiniAiRecoverData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getAiCommonData().getRecoverDataStack());
                                if (infiniAiRecoverData4 != null && (recoveryData = infiniAiRecoverData4.getRecoveryData()) != null) {
                                    originalData = recoveryData.getOriginalData();
                                } else {
                                    originalData = null;
                                }
                                Intrinsics.checkNotNull(originalData);
                                infiniClipOriginalDataLIZ = originalData;
                            }
                        }
                    }
                    if (infiniClipOriginalDataLIZ != null) {
                        arrayList.add(infiniClipOriginalDataLIZ);
                    }
                }
            }
            for (Object obj2 : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                pack.clip(new ALambdaS69S0201000_18((InfiniClipOriginalData) obj2, infiniPackData, i, 8));
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String str;
        String str2;
        String str3;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("entrance", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getEditReportModel().getShootEntrance());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getEditReportModel().getContentType());
        if (((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).LJIIJ()) {
            str = "cover_editor_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        if (aLambdaS88S0110000_18.z1) {
            str2 = "adjust";
        } else if (!((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).Un() && !((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).Sr() && !((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).il()) {
            str2 = "off";
        } else {
            str2 = "on";
        }
        creativeMobEvent.appendParam("to_status", str2);
        if (!aLambdaS88S0110000_18.z1 && !((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).il()) {
            if (!((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).Sr()) {
                if (((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).Eq() == 1) {
                    str3 = "light";
                } else {
                    str3 = "hdr";
                }
                creativeMobEvent.appendParam("improve_method", str3);
            } else {
                creativeMobEvent.appendParam("improve_method", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).Fo());
            }
        } else {
            creativeMobEvent.appendParam("improve_method", "ai_enhance");
        }
        ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).LJIIJJI();
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).LIZ());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getContentType());
        MobUtilsKt.LJJIJL(creativeMobEvent, ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getEditReportModel(), ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).getContentType());
        if (((InterfaceC744940T3x) aLambdaS88S0110000_18.l0).LJIJJ()) {
            C739690StA.LIZ(creativeMobEvent, (InterfaceC744940T3x) aLambdaS88S0110000_18.l0);
        }
        InfiniEditPageMobKt.LJIIIZ((InterfaceC744940T3x) aLambdaS88S0110000_18.l0, "quality_improve", creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS88S0110000_18 aLambdaS88S0110000_18, Object obj) {
        String xiguaUid;
        String douyinUid;
        Integer numValueOf;
        boolean z;
        String str;
        String str2;
        String enterFrom;
        boolean z2;
        Integer numValueOf2;
        Long l;
        String coverType;
        String titleEdit;
        Integer numValueOf3;
        boolean z3;
        String str3;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo2;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo3;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo4;
        Long lValueOf;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo5;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo6;
        EditPreviewInfo previewInfo;
        String enterFrom2;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo7;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo8;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo9;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        Integer numValueOf4 = null;
        if (videoPublishEditModel != null && (appletXiguaPublishSaveInfo9 = videoPublishEditModel.appletXiguaPublishSaveInfo) != null) {
            xiguaUid = appletXiguaPublishSaveInfo9.getXiguaUid();
        } else {
            xiguaUid = null;
        }
        creativeMobEvent.appendParam("xigua_uid", xiguaUid);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel2 != null && (appletXiguaPublishSaveInfo8 = videoPublishEditModel2.appletXiguaPublishSaveInfo) != null) {
            douyinUid = appletXiguaPublishSaveInfo8.getDouyinUid();
        } else {
            douyinUid = null;
        }
        creativeMobEvent.appendParam("douyin_uid", douyinUid);
        VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel3 != null && (appletXiguaPublishSaveInfo7 = videoPublishEditModel3.appletXiguaPublishSaveInfo) != null) {
            numValueOf = Integer.valueOf(appletXiguaPublishSaveInfo7.isExclusive());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("is_exclusive", numValueOf);
        VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel4 != null && videoPublishEditModel4.fromDraft()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (TextUtils.isEmpty(((VideoPublishEditModel) aLambdaS88S0110000_18.l0).tabName)) {
                creativeMobEvent.appendParam("tab_name", "draft");
            } else {
                creativeMobEvent.appendParam("tab_name", ((VideoPublishEditModel) aLambdaS88S0110000_18.l0).tabName);
            }
            creativeMobEvent.appendParam("video_status", "draft");
        } else {
            VideoPublishEditModel videoPublishEditModel5 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
            if (videoPublishEditModel5 != null) {
                str = videoPublishEditModel5.tabName;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                creativeMobEvent.appendParam("tab_name", "mp_homepage");
            } else {
                VideoPublishEditModel videoPublishEditModel6 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
                if (videoPublishEditModel6 != null) {
                    str2 = videoPublishEditModel6.tabName;
                } else {
                    str2 = null;
                }
                creativeMobEvent.appendParam("tab_name", str2);
            }
            creativeMobEvent.appendParam("video_status", "new");
        }
        VideoPublishEditModel videoPublishEditModel7 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel7 != null && (editReportModel2 = videoPublishEditModel7.getEditReportModel()) != null) {
            enterFrom = editReportModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (!TextUtils.isEmpty(enterFrom)) {
            VideoPublishEditModel videoPublishEditModel8 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
            if (videoPublishEditModel8 != null && (editReportModel = videoPublishEditModel8.getEditReportModel()) != null) {
                enterFrom2 = editReportModel.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            creativeMobEvent.appendParam("element_from", enterFrom2);
        }
        VideoPublishEditModel videoPublishEditModel9 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel9 != null && videoPublishEditModel9.isVertical) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            creativeMobEvent.appendParam("video_screen_type", "vertical");
        } else {
            creativeMobEvent.appendParam("video_screen_type", "landscape");
        }
        VideoPublishEditModel videoPublishEditModel10 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel10 != null && (previewInfo = videoPublishEditModel10.getPreviewInfo()) != null) {
            numValueOf2 = Integer.valueOf(previewInfo.getPreviewVideoLength());
        } else {
            numValueOf2 = null;
        }
        creativeMobEvent.appendParam("total_video_time", numValueOf2);
        VideoPublishEditModel videoPublishEditModel11 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel11 != null) {
            l = videoPublishEditModel11.realVideoSize;
        } else {
            l = null;
        }
        creativeMobEvent.appendParam("video_size", l);
        VideoPublishEditModel videoPublishEditModel12 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel12 != null && (appletXiguaPublishSaveInfo6 = videoPublishEditModel12.appletXiguaPublishSaveInfo) != null) {
            coverType = appletXiguaPublishSaveInfo6.getCoverType();
        } else {
            coverType = null;
        }
        creativeMobEvent.appendParam("cover_type", coverType);
        VideoPublishEditModel videoPublishEditModel13 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel13 != null && (appletXiguaPublishSaveInfo5 = videoPublishEditModel13.appletXiguaPublishSaveInfo) != null) {
            titleEdit = appletXiguaPublishSaveInfo5.getTitleEdit();
        } else {
            titleEdit = null;
        }
        creativeMobEvent.appendParam("title_edit", titleEdit);
        VideoPublishEditModel videoPublishEditModel14 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel14 != null && (appletXiguaPublishSaveInfo4 = videoPublishEditModel14.appletXiguaPublishSaveInfo) != null && (lValueOf = Long.valueOf(appletXiguaPublishSaveInfo4.getEnterTime())) != null) {
            creativeMobEvent.appendParam("stay_time", SystemClock.uptimeMillis() - lValueOf.longValue());
        }
        VideoPublishEditModel videoPublishEditModel15 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel15 != null && (appletXiguaPublishSaveInfo3 = videoPublishEditModel15.appletXiguaPublishSaveInfo) != null) {
            numValueOf3 = Integer.valueOf(appletXiguaPublishSaveInfo3.getVideoOriginalStatus());
        } else {
            numValueOf3 = null;
        }
        creativeMobEvent.appendParam("is_video_original", numValueOf3);
        VideoPublishEditModel videoPublishEditModel16 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel16 != null && (appletXiguaPublishSaveInfo2 = videoPublishEditModel16.appletXiguaPublishSaveInfo) != null && appletXiguaPublishSaveInfo2.getExclusiveOpen()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            creativeMobEvent.appendParam("is_video_exclusive", 1);
        } else {
            creativeMobEvent.appendParam("is_video_exclusive", 0);
        }
        VideoPublishEditModel videoPublishEditModel17 = (VideoPublishEditModel) aLambdaS88S0110000_18.l0;
        if (videoPublishEditModel17 != null && (appletXiguaPublishSaveInfo = videoPublishEditModel17.appletXiguaPublishSaveInfo) != null) {
            numValueOf4 = Integer.valueOf(appletXiguaPublishSaveInfo.getIncentiveUser());
        }
        creativeMobEvent.appendParam("incentive_user", numValueOf4);
        if (aLambdaS88S0110000_18.z1) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        creativeMobEvent.appendParam("result", str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(EffectApplyFeatureAdaptComponent effectApplyFeatureAdaptComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = effectApplyFeatureAdaptComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(GenericTemplateEntranceComponent genericTemplateEntranceComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = genericTemplateEntranceComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(VideoPublishEditModel videoPublishEditModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(GenericTemplateUIComponent genericTemplateUIComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = genericTemplateUIComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(C744930T3w c744930T3w, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c744930T3w;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(GenericEffectPanelModel genericEffectPanelModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = genericEffectPanelModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(InterfaceC744940T3x interfaceC744940T3x, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC744940T3x;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0110000_18(Bitmap bitmap, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = bitmap;
        this.z1 = z;
    }
}
