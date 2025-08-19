package kotlin.jvm.internal;

import X.C0GW1;
import X.C0R23;
import X.C0RB9;
import X.C0RBD;
import X.C0RKU;
import X.C0RZL;
import X.C0T5T;
import X.C0T70;
import X.C1GAH;
import X.C2269431DlS;
import X.C675660QVl;
import X.C687760Qrb;
import X.C691690Qxw;
import X.C692320Qyx;
import X.C694170R4q;
import X.C694400R5n;
import X.C694830R7e;
import X.C695500R9t;
import X.C697550RHq;
import X.C698620RLt;
import X.C701330RWe;
import X.C701500RWv;
import X.C702440RaB;
import X.C702560RaN;
import X.C702680RaZ;
import X.C703670RcA;
import X.C705310Reo;
import X.C755540Tdd;
import X.C8182031l;
import X.HandlerC285110Azi;
import X.InterfaceC688790QtG;
import X.InterfaceC689830Quw;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC690840QwZ;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC694420R5p;
import X.InterfaceC697230RGk;
import X.InterfaceC699930RQu;
import android.animation.Animator;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.creativex.recorder.beauty.RecordBeautyLogicComponent;
import com.bytedance.creativex.recorder.camera.api.CameraChangedLogEvent;
import com.bytedance.creativex.recorder.filter.core.FilterLogicComponent;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.album.api.impl.InfiniReChosenForEditPageResultImpl;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.component.BeautyComponentLayerConfig;
import com.ss.android.ugc.aweme.ecommerce.ECommerceRecordActivity;
import com.ss.android.ugc.aweme.ecommerce.record.ui.rootui.ECommerceRecordRootUIComponent;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.property.RatioSupport1TO1;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.RecordCKBeautyMigrateAllBusiness;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.RecordBeautyComponentFactoryKt;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.scan.CreativeScanServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterLogicComponent;
import com.ss.android.ugc.aweme.sticker.channel.frame.EffectFrameDrawResolver;
import com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent;
import com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent;
import com.ss.android.ugc.aweme.xemoji.record.XmojiFaceRecordActivity;
import com.ss.android.ugc.aweme.xemoji.record.XmojiRecordRootUIComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aigc.RecordAIGCSyncEffectComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public class ALambdaS44S0210000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l1 = alsComponentBuilder;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(InterfaceC690730QwO interfaceC690730QwO, RecordAIGCSyncEffectComponent recordAIGCSyncEffectComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC690730QwO;
        this.l1 = recordAIGCSyncEffectComponent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(InterfaceC690730QwO interfaceC690730QwO, UnifyRecordAIGCEffectComponent unifyRecordAIGCEffectComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC690730QwO;
        this.l1 = unifyRecordAIGCEffectComponent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(InterfaceC690730QwO interfaceC690730QwO, UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC690730QwO;
        this.l1 = unifyRecordAIGCSyncEffectComponent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(C705310Reo c705310Reo, ShortVideoContext shortVideoContext, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c705310Reo;
        this.l1 = shortVideoContext;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(Activity activity, IScanExtService.Builder builder, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(InfiniReChosenForEditPageResultImpl infiniReChosenForEditPageResultImpl, Intent intent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniReChosenForEditPageResultImpl;
        this.l0 = intent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(ECommerceRecordActivity eCommerceRecordActivity, C0RB9 c0rb9, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCommerceRecordActivity;
        this.l0 = c0rb9;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(CKRecordBeautyMobImpl cKRecordBeautyMobImpl, boolean z, BeautifySegmentInfo beautifySegmentInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = cKRecordBeautyMobImpl;
        this.z2 = z;
        this.l0 = beautifySegmentInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(RecordService recordService, boolean z, RecordService.RecordConfig recordConfig, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordService;
        this.z2 = z;
        this.l0 = recordConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S0210000_16(RecordStickerGreyCoreComponent recordStickerGreyCoreComponent, RecordStickerGreyCoreComponent<API> recordStickerGreyCoreComponent2, Effect effect, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = recordStickerGreyCoreComponent;
        this.l0 = recordStickerGreyCoreComponent2;
        this.z2 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(ADVEditorNavigationBarComponent aDVEditorNavigationBarComponent, boolean z, ADVEditorNavigationBarAPI.BarShowStateChangeFrom barShowStateChangeFrom, int i) {
        super(1);
        this.$t = i;
        this.l1 = aDVEditorNavigationBarComponent;
        this.z2 = z;
        this.l0 = barShowStateChangeFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S0210000_16(List list, List<C8182031l> list2, boolean z, Ref.LongRef longRef) {
        super(1);
        this.$t = longRef;
        this.l1 = list;
        this.z2 = list2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S0210000_16(Function1 function1, Function1<? super Animator, Unit> function12, RecordRatioComponentV2 recordRatioComponentV2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = function1;
        this.l1 = function12;
        this.z2 = recordRatioComponentV2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        C675660QVl setState = (C675660QVl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C675660QVl.LIZ(setState, false, false, ((ADVEditorNavigationBarComponent) aLambdaS44S0210000_16.l1).s0((ADVEditorNavigationBarAPI.BarShowStateChangeFrom) aLambdaS44S0210000_16.l0, aLambdaS44S0210000_16.z2), 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordBeautyLogicComponent component = RecordBeautyComponentFactoryKt.LIZ(it);
        if (aLambdaS44S0210000_16.z2) {
            component.zL0();
        }
        ((AlsComponentBuilder) aLambdaS44S0210000_16.l1).getClass();
        Intrinsics.checkNotNullParameter(component, "component");
        component.afterInit$als_release(jUptimeMillis);
        return component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C697550RHq.LIZ.e("Scan-Route", "load search success");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Activity) aLambdaS44S0210000_16.l0, "aweme://search/visual?");
        IScanExtService.Builder builder = (IScanExtService.Builder) aLambdaS44S0210000_16.l1;
        Intrinsics.checkNotNull(smartRouteBuildRoute);
        C698620RLt.LIZ(builder, smartRouteBuildRoute);
        smartRouteBuildRoute.withParam("is_shoot", aLambdaS44S0210000_16.z2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) aLambdaS44S0210000_16.l0, smartRouteBuildRoute.buildIntent(), BuildConfig.VERSION_CODE);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordBeautyLogicComponent component = RecordBeautyComponentFactoryKt.LIZ(it);
        if (aLambdaS44S0210000_16.z2) {
            component.zL0();
        }
        ((AlsComponentBuilder) aLambdaS44S0210000_16.l1).getClass();
        Intrinsics.checkNotNullParameter(component, "component");
        component.afterInit$als_release(jUptimeMillis);
        return component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        Map<? extends String, ? extends String> mapBuilder;
        EventMapBuilder eventMapBuilderLJIJ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((CKRecordBeautyMobImpl) aLambdaS44S0210000_16.l1).LIZ;
        if (shortVideoContext != null && (eventMapBuilderLJIJ = CKRecordBeautyMobImpl.LJIJ(shortVideoContext)) != null) {
            mapBuilder = eventMapBuilderLJIJ.builder();
        } else {
            mapBuilder = null;
        }
        creativeMobEvent.appendParam(mapBuilder);
        creativeMobEvent.appendParam("is_changed", aLambdaS44S0210000_16.z2 ? 1 : 0);
        creativeMobEvent.appendParam(((BeautifySegmentInfo) aLambdaS44S0210000_16.l0).getBeautyParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        final RecordService recordService;
        HandlerC285110Azi handlerC285110Azi;
        RecordControlCoreComponent<?> recordControlCoreComponent;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue <= 0 && (recordControlCoreComponent = ((RecordService) aLambdaS44S0210000_16.l1).LJ) != null) {
            recordControlCoreComponent.u0(new C694170R4q(iIntValue));
        }
        if (!aLambdaS44S0210000_16.z2 && (handlerC285110Azi = (recordService = (RecordService) aLambdaS44S0210000_16.l1).LJFF) != null) {
            final RecordService.RecordConfig recordConfig = (RecordService.RecordConfig) aLambdaS44S0210000_16.l0;
            handlerC285110Azi.post(new Runnable() { // from class: X.0R4r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecordControlCoreComponent<?> recordControlCoreComponent2 = recordService.LJ;
                    if (recordControlCoreComponent2 != null) {
                        recordControlCoreComponent2.X0(true);
                    }
                    recordConfig.LJIJ.invoke();
                }
            });
        }
        ((RecordService.RecordConfig) aLambdaS44S0210000_16.l0).LJIJI.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS44S0210000_16.l0).invoke(it);
        ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).A0(aLambdaS44S0210000_16.z2);
        Object value = ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).K.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((PublishSubject) value).onNext(new C695500R9t(((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).f12504J, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordRatioComponentV2 showRatioChangeAnim ");
        sb.append(((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).z);
        sb.append(" onEnd");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        ((Function1) aLambdaS44S0210000_16.l0).invoke(it);
        ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).A0(aLambdaS44S0210000_16.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        List<MyMediaModel> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniComposer infiniComposerLJ = ((InfiniReChosenForEditPageResultImpl) aLambdaS44S0210000_16.l1).LJ(it, null, Integer.valueOf(((Intent) aLambdaS44S0210000_16.l0).getIntExtra("key_start_activity_request_code", 0)), aLambdaS44S0210000_16.z2, (Intent) aLambdaS44S0210000_16.l0);
        Intent intent = (Intent) aLambdaS44S0210000_16.l0;
        InfiniReChosenForEditPageResultImpl infiniReChosenForEditPageResultImpl = (InfiniReChosenForEditPageResultImpl) aLambdaS44S0210000_16.l1;
        infiniComposerLJ.setEnterEditType(intent.getStringExtra("key_enter_edit_type"));
        C0T5T.LJ(new ALambdaS290S0300000_16(infiniReChosenForEditPageResultImpl, (InfiniReChosenForEditPageResultImpl) it, (List<MyMediaModel>) infiniComposerLJ, (InfiniComposer) 10));
        return infiniComposerLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        ITransparentContextBuilder strategy = (ITransparentContextBuilder) obj;
        Intrinsics.checkNotNullParameter(strategy, "$this$strategy");
        ((C705310Reo) aLambdaS44S0210000_16.l0).LIZ(RecordRatioApiComponent.StrategyTag.OTHER);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS44S0210000_16.l0;
        strategy.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        strategy.previewRatio(PreviewRatio.RATIO_9_TO_16);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS44S0210000_16.l1) || aLambdaS44S0210000_16.z2) {
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS44S0210000_16.l0;
            strategy.previewSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS44S0210000_16.l0;
            strategy.renderSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            strategy.fitMode(((C705310Reo) aLambdaS44S0210000_16.l0).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        ITransparentContextBuilder strategy = (ITransparentContextBuilder) obj;
        Intrinsics.checkNotNullParameter(strategy, "$this$strategy");
        ((C705310Reo) aLambdaS44S0210000_16.l0).LIZ(RecordRatioApiComponent.StrategyTag.PHOTO);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS44S0210000_16.l0;
        strategy.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        strategy.previewRatio(PreviewRatio.RATIO_3_TO_4);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS44S0210000_16.l1) || aLambdaS44S0210000_16.z2) {
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS44S0210000_16.l0;
            strategy.previewSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS44S0210000_16.l0;
            strategy.renderSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            strategy.fitMode(((C705310Reo) aLambdaS44S0210000_16.l0).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((EffectFrameDrawResolver) aLambdaS44S0210000_16.l1).b.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((EffectFrameDrawResolver) aLambdaS44S0210000_16.l1).b.F);
        Effect effect = (Effect) aLambdaS44S0210000_16.l0;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        creativeMobEvent.appendParam("prop_id", effectId);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("is_allow", aLambdaS44S0210000_16.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((C1GAH) aLambdaS44S0210000_16.l1).b.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((C1GAH) aLambdaS44S0210000_16.l1).b.F);
        Effect effect = (Effect) aLambdaS44S0210000_16.l0;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        creativeMobEvent.appendParam("prop_id", effectId);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("is_allow", aLambdaS44S0210000_16.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        int i = C702440RaB.LIZ[((IStickerGuideMob.StickerGuideType) aLambdaS44S0210000_16.l1).ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "lottie";
            }
        } else {
            str = "gif";
        }
        creativeMobEvent.appendParam("prop_id", ((Effect) aLambdaS44S0210000_16.l0).getEffectId());
        creativeMobEvent.appendParam("enter_from", "EffectStickerViewHolder");
        creativeMobEvent.appendParam("hint_type", str);
        if (aLambdaS44S0210000_16.z2) {
            str2 = "succeed";
        } else {
            str2 = "failed";
        }
        creativeMobEvent.appendParam("load_status", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        InfiniMusicEntranceComponent infiniMusicEntranceComponent = (InfiniMusicEntranceComponent) aLambdaS44S0210000_16.l1;
        return C691690Qxw.LIZ(setState, null, null, null, null, null, infiniMusicEntranceComponent.s0(infiniMusicEntranceComponent.getState().LIZIZ.peekContent(), (AdvanceEditorModel) aLambdaS44S0210000_16.l0), new UIEvent(Boolean.valueOf(aLambdaS44S0210000_16.z2)), null, null, null, null, null, 8095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        int i;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        C694830R7e it = (C694830R7e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) aLambdaS44S0210000_16.l0;
        Boolean boolLIZ = it.LIZLLL.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) && (((creation = ((RecordAIGCSyncEffectComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || !Intrinsics.areEqual(basic.getClickPhotoLongVideo(), bool)) && !aLambdaS44S0210000_16.z2)) {
            i = 1001;
        } else {
            i = 1000;
        }
        interfaceC690730QwO.R7(i, aLambdaS44S0210000_16.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        int i;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        C694830R7e it = (C694830R7e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) aLambdaS44S0210000_16.l0;
        Boolean boolLIZ = it.LIZLLL.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) && (((creation = ((UnifyRecordAIGCEffectComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || !Intrinsics.areEqual(basic.getClickPhotoLongVideo(), bool)) && !aLambdaS44S0210000_16.z2)) {
            i = 1001;
        } else {
            i = 1000;
        }
        interfaceC690730QwO.R7(i, aLambdaS44S0210000_16.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        int i;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        C694830R7e it = (C694830R7e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) aLambdaS44S0210000_16.l0;
        Boolean boolLIZ = it.LIZLLL.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) && (((creation = ((UnifyRecordAIGCSyncEffectComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || !Intrinsics.areEqual(basic.getClickPhotoLongVideo(), bool)) && !aLambdaS44S0210000_16.z2)) {
            i = 1001;
        } else {
            i = 1000;
        }
        interfaceC690730QwO.R7(i, aLambdaS44S0210000_16.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        InterfaceC688790QtG interfaceC688790QtG;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordRatioComponentV2 showRatioChangeAnim ");
        sb.append(((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).z);
        sb.append(" onStart");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        ((Function1) aLambdaS44S0210000_16.l0).invoke(it);
        ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).B0();
        if (((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).a1()) {
            IRecorderCallbackRegistry recordCallbackRegistry = ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).F0().l0().getRecordCallbackRegistry();
            RecordRatioComponentV2 recordRatioComponentV2 = (RecordRatioComponentV2) aLambdaS44S0210000_16.l1;
            boolean z = aLambdaS44S0210000_16.z2;
            recordCallbackRegistry.LJII(recordRatioComponentV2.W);
            recordCallbackRegistry.LJII(recordRatioComponentV2.V);
            if (z) {
                interfaceC688790QtG = recordRatioComponentV2.W;
            } else {
                interfaceC688790QtG = recordRatioComponentV2.V;
            }
            recordCallbackRegistry.LJIIIIZZ(interfaceC688790QtG);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS44S0210000_16.l1).F);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS44S0210000_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((ShortVideoContext) aLambdaS44S0210000_16.l1).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("to_status", ((CameraChangedLogEvent) aLambdaS44S0210000_16.l0).LIZJ);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("camera_type", ((CameraChangedLogEvent) aLambdaS44S0210000_16.l0).LIZIZ);
        creativeMobEvent.appendParam("duration", ((CameraChangedLogEvent) aLambdaS44S0210000_16.l0).LIZ);
        creativeMobEvent.appendParam("content_type", ((ShortVideoContext) aLambdaS44S0210000_16.l1).getEditReportModel().getContentType());
        String str = ((CameraChangedLogEvent) aLambdaS44S0210000_16.l0).LIZLLL;
        if (str == null) {
            str = "auto";
        }
        creativeMobEvent.appendParam("enter_method", str);
        creativeMobEvent.appendParam("is_recording", aLambdaS44S0210000_16.z2 ? 1 : 0);
        creativeMobEvent.appendParam("change_status", 1);
        String str2 = C687760Qrb.LIZ;
        creativeMobEvent.appendParam("tab_name", C687760Qrb.LIZIZ(((ShortVideoContext) aLambdaS44S0210000_16.l1).x2));
        creativeMobEvent.appendParam("shoot_enter_from", ((ShortVideoContext) aLambdaS44S0210000_16.l1).getEditReportModel().getShootEnterFrom());
        C0T70.LIZIZ(creativeMobEvent, "is_teen_mode", ProfileManager.VERSION, C692320Qyx.LIZ());
        if (C701330RWe.LJJJIL((ShortVideoContext) aLambdaS44S0210000_16.l1)) {
            creativeMobEvent.appendParam("shoot_way", "close_friends_moment");
            creativeMobEvent.appendParam("is_direct_shoot", 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        Number numberValueOf;
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        List list = (List) aLambdaS44S0210000_16.l1;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS44S0210000_16.l0;
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C8182031l c8182031l = (C8182031l) obj2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("param_frame_duration_");
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            long j = longRef.element;
            if (j > 0) {
                numberValueOf = Long.valueOf(c8182031l.LIZLLL - j);
            } else {
                numberValueOf = Float.valueOf(c8182031l.LIZJ);
            }
            path.param(strRelease, numberValueOf.longValue());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("param_frame_ve_duration_");
            sb2.append(i2);
            path.param(StringBuilderCache.release(sb2), (long) c8182031l.LIZJ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("param_frame_is_effect_");
            sb3.append(i2);
            path.param(StringBuilderCache.release(sb3), c8182031l.LJ);
            longRef.element = c8182031l.LIZLLL;
            i = i2;
        }
        path.param("param_is_pre_init_verecorder", aLambdaS44S0210000_16.z2);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "camera_frame_all_end", null, 2, null);
        path.pathEndWait("first_do_frame_end", "camera_first_frame_end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("creation_id", ((RecordStickerGreyCoreComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().F);
        String shootWay = ((RecordStickerGreyCoreComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().getEditReportModel().getShootWay();
        String str2 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", shootWay);
        String contentSource = ((RecordStickerGreyCoreComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().getEditReportModel().getContentSource();
        if (contentSource == null) {
            contentSource = "";
        }
        pairArr[2] = TuplesKt.to("content_source", contentSource);
        String contentType = ((RecordStickerGreyCoreComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().getEditReportModel().getContentType();
        if (contentType != null) {
            str2 = contentType;
        }
        pairArr[3] = TuplesKt.to("content_type", str2);
        pairArr[4] = TuplesKt.to("enter_from", "video_shoot_page");
        pairArr[5] = TuplesKt.to("prop_id", ((Effect) aLambdaS44S0210000_16.l0).getEffectId());
        if (aLambdaS44S0210000_16.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[6] = TuplesKt.to("is_recover", str);
        pairArr[7] = TuplesKt.to("enter_from", ((RecordStickerGreyCoreComponent) aLambdaS44S0210000_16.l1).getShortVideoContext().getEditReportModel().getEnterFrom());
        pairArr[8] = TuplesKt.to("from_gray_sticker", "true");
        creativeMobEvent.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        InterfaceC688790QtG interfaceC688790QtG;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordRatioComponentV2 showRatioChangeAnim ");
        sb.append(((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).z);
        sb.append(" onStart");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        ((Function1) aLambdaS44S0210000_16.l0).invoke(it);
        ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).B0();
        if (((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).a1()) {
            IRecorderCallbackRegistry recorderCallbackRegistry = ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).F0().l0().getIRecorder().getRecorderCallbackRegistry();
            RecordRatioComponentV2 recordRatioComponentV2 = (RecordRatioComponentV2) aLambdaS44S0210000_16.l1;
            boolean z = aLambdaS44S0210000_16.z2;
            recorderCallbackRegistry.LJII(recordRatioComponentV2.W);
            recorderCallbackRegistry.LJII(recordRatioComponentV2.V);
            if (z) {
                interfaceC688790QtG = recordRatioComponentV2.W;
            } else {
                interfaceC688790QtG = recordRatioComponentV2.V;
            }
            recorderCallbackRegistry.LJIIIIZZ(interfaceC688790QtG);
        } else {
            ((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).l0().getCameraController().LLLILZ(((RecordRatioComponentV2) aLambdaS44S0210000_16.l1).U);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        ECommerceRecordActivity eCommerceRecordActivity = (ECommerceRecordActivity) aLambdaS44S0210000_16.l1;
        C0RB9 c0rb9 = (C0RB9) aLambdaS44S0210000_16.l0;
        boolean z = aLambdaS44S0210000_16.z2;
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C703670RcA.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC690560Qw7.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC690560Qw7.class, C703670RcA.class, new ALambdaS11S0410000_16(new C0GW1(), attach, eCommerceRecordActivity, c0rb9, z, 0));
        ECommerceRecordActivity eCommerceRecordActivity2 = (ECommerceRecordActivity) aLambdaS44S0210000_16.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(RecordControlCoreComponent.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC692890Qzs.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC692890Qzs.class, RecordControlCoreComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, eCommerceRecordActivity2, 20));
        ECommerceRecordActivity eCommerceRecordActivity3 = (ECommerceRecordActivity) aLambdaS44S0210000_16.l1;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(AwemeFilterLogicComponent.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC689830Quw.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC689830Quw.class, AwemeFilterLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, eCommerceRecordActivity3, 21));
        if (RecordCKBeautyMigrateAllBusiness.enable()) {
            boolean z2 = !BeautyComponentLayerConfig.LIZ();
            ECommerceRecordActivity eCommerceRecordActivity4 = (ECommerceRecordActivity) aLambdaS44S0210000_16.l1;
            if (z2) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("register component ");
                sb4.append(CKRecordBeautyComponent.class.getName());
                sb4.append(" api ");
                sb4.append(InterfaceC690840QwZ.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb4));
                attach.LIZ.LIZ(null, attachOption, null, InterfaceC690840QwZ.class, CKRecordBeautyComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, eCommerceRecordActivity4, 22));
            }
        } else {
            boolean z3 = aLambdaS44S0210000_16.z2;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register component ");
            sb5.append(RecordBeautyLogicComponent.class.getName());
            sb5.append(" api ");
            sb5.append(InterfaceC690940Qwj.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC690940Qwj.class, RecordBeautyLogicComponent.class, new ALambdaS44S0210000_16(new C0GW1(), attach, z3, 1));
        }
        C2269431DlS.LIZ("register component " + StickerCoreLogicComponent.class.getName() + " api " + InterfaceC697230RGk.class.getName());
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC697230RGk.class, StickerCoreLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 49));
        C2269431DlS.LIZ("register component " + ECommerceRecordRootUIComponent.class.getName() + " api " + C0RZL.class.getName());
        attach.LIZ.LIZ(null, attachOption, null, C0RZL.class, ECommerceRecordRootUIComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        XmojiFaceRecordActivity xmojiFaceRecordActivity = (XmojiFaceRecordActivity) aLambdaS44S0210000_16.l1;
        C0RBD c0rbd = (C0RBD) aLambdaS44S0210000_16.l0;
        boolean z = aLambdaS44S0210000_16.z2;
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C703670RcA.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC690560Qw7.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC690560Qw7.class, C703670RcA.class, new ALambdaS11S0410000_16(new C0GW1(), attach, xmojiFaceRecordActivity, c0rbd, z, 3));
        XmojiFaceRecordActivity xmojiFaceRecordActivity2 = (XmojiFaceRecordActivity) aLambdaS44S0210000_16.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(RecordControlCoreComponent.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC692890Qzs.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC692890Qzs.class, RecordControlCoreComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, xmojiFaceRecordActivity2, 325));
        XmojiFaceRecordActivity xmojiFaceRecordActivity3 = (XmojiFaceRecordActivity) aLambdaS44S0210000_16.l1;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(FilterLogicComponent.class.getName());
        sb3.append(" api ");
        sb3.append(C0R23.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        attach.LIZ.LIZ(null, attachOption, null, C0R23.class, FilterLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, xmojiFaceRecordActivity3, 326));
        if (RecordCKBeautyMigrateAllBusiness.enable()) {
            XmojiFaceRecordActivity xmojiFaceRecordActivity4 = (XmojiFaceRecordActivity) aLambdaS44S0210000_16.l1;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("register component ");
            sb4.append(CKRecordBeautyComponent.class.getName());
            sb4.append(" api ");
            sb4.append(InterfaceC690840QwZ.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb4));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC690840QwZ.class, CKRecordBeautyComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, xmojiFaceRecordActivity4, 327));
        } else {
            boolean z2 = aLambdaS44S0210000_16.z2;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register component ");
            sb5.append(RecordBeautyLogicComponent.class.getName());
            sb5.append(" api ");
            sb5.append(InterfaceC690940Qwj.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC690940Qwj.class, RecordBeautyLogicComponent.class, new ALambdaS44S0210000_16(new C0GW1(), attach, z2, 21));
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("register component ");
        sb6.append(C694400R5n.class.getName());
        sb6.append(" api ");
        sb6.append(C0RKU.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
        attach.LIZ.LIZ(null, attachOption, null, C0RKU.class, C694400R5n.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 389));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("register component ");
        sb7.append(XmojiRecordRootUIComponent.class.getName());
        sb7.append(" api ");
        sb7.append(InterfaceC694420R5p.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb7));
        attach.LIZ.LIZ(null, attachOption, null, InterfaceC694420R5p.class, XmojiRecordRootUIComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 390));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS44S0210000_16 aLambdaS44S0210000_16, Object obj) {
        String str;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        CreativeScanServiceImpl creativeScanServiceImpl = (CreativeScanServiceImpl) aLambdaS44S0210000_16.l1;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS44S0210000_16.l0;
        boolean z = aLambdaS44S0210000_16.z2;
        creativeScanServiceImpl.getClass();
        if (shortVideoContext != null) {
            intent.putExtra("scan_type", shortVideoContext.LJJ().d);
            intent.putExtra("scan_enter_from", shortVideoContext.LJJ().b);
            intent.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
            intent.putExtra("extract_model", shortVideoContext.b.B);
            ShareContext shareContext = shortVideoContext.f12355O;
            if (shareContext != null) {
                intent.putExtra("extra_share_context", shareContext);
            }
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            editReportModel.setContentType("reality");
            if (z) {
                str = "shoot";
            } else {
                str = "upload";
            }
            editReportModel.setContentSource(str);
            intent.putExtra("creation_id", shortVideoContext.F);
            intent.putExtra("origin", 0);
            intent.putExtra("task_id", shortVideoContext.V1);
            intent.putExtra("tag_id", shortVideoContext.v2);
            intent.putExtra("comment_video_model", shortVideoContext.s);
            QuestionInfoModel questionInfoModel = shortVideoContext.f12359t;
            if (questionInfoModel != null) {
                intent.putExtra("extra_video_question_answer", questionInfoModel);
            }
            intent.putExtra("extra_start_enter_edit_page", System.currentTimeMillis());
            intent.putExtra("extra_start_enter_edit_reason", "reality");
            intent.putExtra("contribution_hot_spot", shortVideoContext.Z4);
            intent.putExtra("micro_app_info", shortVideoContext.k4);
            intent.putExtra("shoot_previous_page", shortVideoContext.b4);
            PublishExternalModel publishExternalModel = shortVideoContext.j5;
            if (publishExternalModel != null) {
                Intrinsics.checkNotNull(publishExternalModel, "null cannot be cast to non-null type android.os.Parcelable");
                intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModel);
            }
            intent.putExtra("poi_data_in_tools_line", shortVideoContext.Q);
            C702680RaZ.LJII(intent, shortVideoContext.L0);
            EditChallengeModel editChallengeModel = new EditChallengeModel();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C701500RWv.LIZ(shortVideoContext));
            arrayList.addAll(C701500RWv.LIZJ(shortVideoContext));
            editChallengeModel.setChallengeList(arrayList);
            editChallengeModel.setChallengeFromChallengePage(C701500RWv.LIZIZ(shortVideoContext));
            editChallengeModel.setChallengeCenter(shortVideoContext.P0);
            C702560RaN.LJIJJ(intent, editChallengeModel);
            C702680RaZ.LJIIIZ(intent, shortVideoContext.k5);
            C702680RaZ.LJIIJ(intent, shortVideoContext.getSocialData());
            C702680RaZ.LJIIIIZZ(intent, shortVideoContext.getEditReportModel());
            PublishModel publishModel = shortVideoContext.getPublishModel();
            Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
            C702560RaN.LJJIIJ(intent, new C755540Tdd(publishModel).LIZIZ(shortVideoContext));
            intent.putExtra("activity_video_type", shortVideoContext.X4);
            intent.putExtra("activity_task_token", shortVideoContext.Y4);
            POIModel pOIModel = shortVideoContext.P;
            AnchorNoteModel anchorNoteModel = null;
            if (!(pOIModel instanceof Parcelable)) {
                pOIModel = null;
            }
            intent.putExtra("poi_struct_in_tools_line", (Parcelable) pOIModel);
            intent.putExtra("creation_params_config", shortVideoContext.H);
            String str2 = shortVideoContext.d5;
            if (str2 != null && str2.length() != 0) {
                intent.putExtra("extra_plus_icon_type", shortVideoContext.d5);
            }
            intent.putExtra("extra_publish_stage", shortVideoContext.z4);
            String str3 = shortVideoContext.m6;
            if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                intent.putExtra("last_group_id", shortVideoContext.m6);
            }
            String str4 = shortVideoContext.n6;
            if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                intent.putExtra("last_gid_id", shortVideoContext.n6);
            }
            String str5 = shortVideoContext.o6;
            if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                intent.putExtra("original_group_id", shortVideoContext.o6);
            }
            int i = shortVideoContext.p6;
            if (i != -1) {
                intent.putExtra("original_gid_distance", i);
            }
            AnchorNoteModel anchorNoteModelLJ = shortVideoContext.LJ();
            if (anchorNoteModelLJ instanceof Parcelable) {
                anchorNoteModel = anchorNoteModelLJ;
            }
            intent.putExtra("anchor_monitor_model", (Parcelable) anchorNoteModel);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(EffectFrameDrawResolver effectFrameDrawResolver, Effect effect, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = effectFrameDrawResolver;
        this.l0 = effect;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(IStickerGuideMob.StickerGuideType stickerGuideType, Effect effect, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = stickerGuideType;
        this.l0 = effect;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(InfiniMusicEntranceComponent infiniMusicEntranceComponent, AdvanceEditorModel advanceEditorModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniMusicEntranceComponent;
        this.l0 = advanceEditorModel;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(CreativeScanServiceImpl creativeScanServiceImpl, ShortVideoContext shortVideoContext, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = creativeScanServiceImpl;
        this.l0 = shortVideoContext;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(XmojiFaceRecordActivity xmojiFaceRecordActivity, C0RBD c0rbd, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = xmojiFaceRecordActivity;
        this.l0 = c0rbd;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S0210000_16(RecordRatioComponentV2 recordRatioComponentV2, RecordRatioComponentV2 recordRatioComponentV22, Function1<? super Animator, Unit> function1, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = recordRatioComponentV2;
        this.l0 = recordRatioComponentV22;
        this.z2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(C1GAH c1gah, Effect effect, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1gah;
        this.l0 = effect;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0210000_16(ShortVideoContext shortVideoContext, CameraChangedLogEvent cameraChangedLogEvent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = shortVideoContext;
        this.l0 = cameraChangedLogEvent;
        this.z2 = z;
    }
}
