package kotlin.jvm.internal;

import X.C0S1H;
import X.C0SG2;
import X.C0SH6;
import X.C0SPH;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C535310KsI;
import X.C620802Nn;
import X.C701970RYq;
import X.C722500SFp;
import X.InterfaceC716890RxU;
import Y.AConsumerS104S0100000_17;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.gamora.editor.music.MusicCheckHelper;
import com.ss.android.ugc.gamora.editor.text.TextTopScene;
import com.ss.android.ugc.gamora.editor.text.ab.TextModeIsOpenSnapshotAsyncNotInPublish;
import com.ss.android.ugc.gamora.editor.text.util.TextUtil;
import com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public class ALambdaS29S1110000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S1110000_17 aLambdaS29S1110000_17) {
        String effectId;
        Effect effectFI0;
        if (aLambdaS29S1110000_17.z2) {
            InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) aLambdaS29S1110000_17.l1;
            String str = aLambdaS29S1110000_17.s0;
            C0SH6 c0sh6O0 = infiniMusicPanelComponent.O0();
            if (c0sh6O0 == null || (effectFI0 = c0sh6O0.FI0()) == null || (effectId = effectFI0.getEffectId()) == null) {
                effectId = "";
            }
            CreativeMonitorExperiment.LJII("prop_click", new ALambdaS33S2100000_9(str, infiniMusicPanelComponent, effectId, 25));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S1110000_17 aLambdaS29S1110000_17) {
        String effectId;
        Effect effectFI0;
        if (aLambdaS29S1110000_17.z2) {
            InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) aLambdaS29S1110000_17.l1;
            String str = aLambdaS29S1110000_17.s0;
            C0SH6 c0sh6D0 = infiniPublishMusicPanelComponent.D0();
            if (c0sh6D0 == null || (effectFI0 = c0sh6D0.FI0()) == null || (effectId = effectFI0.getEffectId()) == null) {
                effectId = "";
            }
            CreativeMonitorExperiment.LJII("prop_click", new ALambdaS38S2100000_17(str, infiniPublishMusicPanelComponent, effectId, 9));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS29S1110000_17 aLambdaS29S1110000_17) {
        String strB6;
        EditRootScene editRootScene;
        InterfaceC716890RxU interfaceC716890RxULLLLIILLL;
        if (aLambdaS29S1110000_17.z2) {
            String str = aLambdaS29S1110000_17.s0;
            Scene parentScene = ((EditMusicScene) aLambdaS29S1110000_17.l1).getParentScene();
            if (!(parentScene instanceof EditRootScene) || (editRootScene = (EditRootScene) parentScene) == null || (interfaceC716890RxULLLLIILLL = editRootScene.LLLLIILLL()) == null || (strB6 = interfaceC716890RxULLLLIILLL.b6()) == null) {
                strB6 = "";
            }
            VideoEditPageMobHelper.LJJJJI(true, str, strB6, ((EditMusicScene) aLambdaS29S1110000_17.l1).LLJLIL());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S1110000_17 aLambdaS29S1110000_17) {
        C2268221DjV.LIZ().LJJJZ();
        DraftMobService draftMobService = DraftMobService.LIZ;
        String creationId = ((InfiniMusicPreloadComponent) aLambdaS29S1110000_17.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        draftMobService.LIZIZ(creationId);
        if (!aLambdaS29S1110000_17.z2) {
            ((InfiniMusicPreloadComponent) aLambdaS29S1110000_17.l1).E0().LJIIJ(null, C0SG2.LIZ);
            ((InfiniMusicPreloadComponent) aLambdaS29S1110000_17.l1).A.setValue(C722500SFp.LIZ(new Exception("music url not available")));
        } else {
            InfiniMusicPreloadComponent infiniMusicPreloadComponent = (InfiniMusicPreloadComponent) aLambdaS29S1110000_17.l1;
            String str = aLambdaS29S1110000_17.s0;
            NLEModel nLEModelLJIIIZ = infiniMusicPreloadComponent.D0().r5().getEditor().LIZ.LJIIIZ();
            NLEEditor nLEEditor = infiniMusicPreloadComponent.D0().r5().getEditor().LIZ;
            if (!TextUtils.isEmpty(infiniMusicPreloadComponent.D0().r5().getData().getNleString())) {
                Intrinsics.checkNotNull(nLEModelLJIIIZ);
                Pair pairLIZ = MusicCheckHelper.LIZ(nLEModelLJIIIZ, str);
                NLETrackSlot nLETrackSlot = (NLETrackSlot) pairLIZ.getFirst();
                NLETrack nLETrack = (NLETrack) pairLIZ.getSecond();
                if (nLETrackSlot != null && nLETrack != null) {
                    nLETrack.LJL(nLETrackSlot);
                    if (nLETrack.LJJLIIIJLLLLLLLZ().size() == 0) {
                        nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ(nLETrack);
                    }
                    C620802Nn.LIZ(new ALambdaS848S0100000_17(nLEEditor, 621));
                }
                infiniMusicPreloadComponent.D0().r5().LIZ(false);
                C0SPH c0sphU0 = infiniMusicPreloadComponent.u0();
                if (c0sphU0 != null) {
                    c0sphU0.hB0(infiniMusicPreloadComponent.D0().r5());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS29S1110000_17 aLambdaS29S1110000_17) {
        Integer numValueOf;
        ((TextTopScene) aLambdaS29S1110000_17.l1).LLJJL().getSaveLocalModel().setEndCheckPermissionTime(Long.valueOf(System.currentTimeMillis()));
        boolean z = true;
        ((TextTopScene) aLambdaS29S1110000_17.l1).LLJJL().getPublishModel().setEditPageSaveLocal(true);
        final TextTopScene textTopScene = (TextTopScene) aLambdaS29S1110000_17.l1;
        boolean z2 = aLambdaS29S1110000_17.z2;
        final View viewMe0 = textTopScene.LLLILZ().me0();
        if (viewMe0 != null) {
            textTopScene.LLJJL().getSaveLocalModel().setStartLoadingTime(Long.valueOf(System.currentTimeMillis()));
            textTopScene.LLJJJ().Cp0(textTopScene.LLJJL().getQuickSaveType(), true);
            C0S1H c0s1h = (C0S1H) textTopScene.LLJJJ().Ll().getValue();
            if (c0s1h != null) {
                numValueOf = Integer.valueOf(Intrinsics.compare(c0s1h.getDuration(), 20000));
            } else {
                numValueOf = null;
            }
            SaveLocalModel saveLocalModel = textTopScene.LLJJL().getSaveLocalModel();
            if (ABManager.getInstance().getBooleanValue(true, "save_local_time_consuming_content_dont_mock_success", 31744, false) && numValueOf != null && numValueOf.intValue() > 0) {
                z = false;
            }
            saveLocalModel.setNeedMockSuccess(z);
            if (textTopScene.LLJJL().getSaveLocalModel().getNeedMockSuccess()) {
                ((EditSaveLocalHelper) textTopScene.K.getValue()).LIZJ(textTopScene.LLJJL().getQuickSaveType(), textTopScene.F);
            }
            final VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(textTopScene.LLJJL());
            Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
            Single singleJust = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.gamora.editor.text.TextTopScene$updateSnapShot$1

                @DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.TextTopScene$updateSnapShot$1$1", f = "TextTopScene.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.gamora.editor.text.TextTopScene$updateSnapShot$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ View $contentView;
                    public final /* synthetic */ SingleEmitter<Boolean> $it;
                    public final /* synthetic */ VideoPublishEditModel $model;
                    public int label;
                    public final /* synthetic */ TextTopScene this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(View view, VideoPublishEditModel videoPublishEditModel, SingleEmitter<Boolean> singleEmitter, TextTopScene textTopScene, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$contentView = view;
                        this.$model = videoPublishEditModel;
                        this.$it = singleEmitter;
                        this.this$0 = textTopScene;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$contentView, this.$model, this.$it, this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        long duration;
                        Object objLJ = obj;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(objLJ);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(objLJ);
                            View view = this.$contentView;
                            String creationId = this.$model.getEditContextModel().getCreationId();
                            this.label = 1;
                            objLJ = TextUtil.LJ(view, creationId, this);
                            if (objLJ == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        String str = (String) ((Pair) objLJ).getFirst();
                        if (!FileUtils.LIZJ(str)) {
                            C535310KsI.LIZIZ("saveLocal makeSnapShot error");
                            this.$it.tryOnError(new Throwable("snapshot fail"));
                        }
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                        int i2 = options.outHeight;
                        if (i2 <= 0) {
                            i2 = 1920;
                        }
                        int i3 = options.outWidth;
                        if (i3 <= 0) {
                            i3 = 1080;
                        }
                        C0S1H c0s1h = (C0S1H) this.this$0.LLJJJ().Ll().getValue();
                        if (c0s1h != null) {
                            duration = c0s1h.getDuration();
                        } else {
                            duration = 5000;
                        }
                        CanvasVideoData canvasVideoData = new CanvasVideoData(CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(str, 0L, duration)), null, new CanvasExtra(0, 0, i3, i2, 5000, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null), null, false, null);
                        canvasVideoData.setPhotoPath(CollectionsKt__CollectionsJVMKt.listOf(str));
                        this.$model.canvasVideoData = canvasVideoData;
                        this.$model.setPreviewInfo(new C701970RYq(i3, i2, 12).LIZ(new EditVideoSegment("", null, new VideoFileInfo(i3, i2, duration, 30, 0, -1, -1, -1, 30, false, 0, 0))));
                        VideoPublishEditModel videoPublishEditModel = this.$model;
                        videoPublishEditModel.mVideoCanvasWidth = i3;
                        videoPublishEditModel.mVideoCanvasHeight = i2;
                        videoPublishEditModel.setNleData("");
                        this.$it.onSuccess(Boxing.boxBoolean(true));
                        return Unit.INSTANCE;
                    }
                }

                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Boolean> it) {
                    long duration;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!TextModeIsOpenSnapshotAsyncNotInPublish.LIZ()) {
                        String str = (String) TextUtil.LIZLLL(viewMe0, videoPublishEditModelMakeCopy.getEditContextModel().getCreationId()).getFirst();
                        if (!FileUtils.LIZJ(str)) {
                            C535310KsI.LIZIZ("saveLocal makeSnapShot error");
                            it.tryOnError(new Throwable("snapshot fail"));
                        }
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                        int i = options.outHeight;
                        if (i <= 0) {
                            i = 1920;
                        }
                        int i2 = options.outWidth;
                        if (i2 <= 0) {
                            i2 = 1080;
                        }
                        C0S1H c0s1h2 = (C0S1H) textTopScene.LLJJJ().Ll().getValue();
                        if (c0s1h2 != null) {
                            duration = c0s1h2.getDuration();
                        } else {
                            duration = 5000;
                        }
                        CanvasVideoData canvasVideoData = new CanvasVideoData(CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(str, 0L, duration)), null, new CanvasExtra(0, 0, i2, i, 5000, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null), null, false, null);
                        canvasVideoData.setPhotoPath(CollectionsKt__CollectionsJVMKt.listOf(str));
                        videoPublishEditModelMakeCopy.canvasVideoData = canvasVideoData;
                        videoPublishEditModelMakeCopy.setPreviewInfo(new C701970RYq(i2, i, 12).LIZ(new EditVideoSegment("", null, new VideoFileInfo(i2, i, duration, 30, 0, -1, -1, -1, 30, false, 0, 0))));
                        VideoPublishEditModel videoPublishEditModel = videoPublishEditModelMakeCopy;
                        videoPublishEditModel.mVideoCanvasWidth = i2;
                        videoPublishEditModel.mVideoCanvasHeight = i;
                        videoPublishEditModel.setNleData("");
                        it.onSuccess(Boolean.TRUE);
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(viewMe0, videoPublishEditModelMakeCopy, it, textTopScene, null), 2, null);
                }
            }).onErrorReturn(new Function() { // from class: X.02MN
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    Intrinsics.checkNotNullParameter(obj, "<unused var>");
                    return Boolean.FALSE;
                }
            }).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
            final AFLambdaS430S0000000_17 aFLambdaS430S0000000_17 = AFLambdaS430S0000000_17.get$arr$(11);
            Single.zip(singleJust, singleSubscribeOn, new BiFunction(aFLambdaS430S0000000_17) { // from class: X.0K46
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS430S0000000_17, "function");
                    this.LIZ = aFLambdaS430S0000000_17;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS45S0210000_17(videoPublishEditModelMakeCopy, textTopScene, z2, 2), 31), new AConsumerS104S0100000_17(new ALambdaS45S0210000_17(videoPublishEditModelMakeCopy, textTopScene, z2, 3), 31));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1110000_17(InfiniMusicPreloadComponent infiniMusicPreloadComponent, boolean z, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniMusicPreloadComponent;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1110000_17(TextTopScene textTopScene, boolean z, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = textTopScene;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1110000_17(boolean z, InfiniMusicPanelComponent infiniMusicPanelComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = infiniMusicPanelComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1110000_17(boolean z, InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = infiniPublishMusicPanelComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1110000_17(boolean z, String str, EditMusicScene editMusicScene, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.s0 = str;
        this.l1 = editMusicScene;
    }
}
