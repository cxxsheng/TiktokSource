package com.ss.android.ugc.aweme.out;

import X.C0S1H;
import X.C0S2O;
import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0TEP;
import X.C0TEQ;
import X.C0TTE;
import X.C0TTS;
import X.C717980RzF;
import X.C717990RzG;
import X.C748320TGx;
import X.C748340TGz;
import X.C758380TiD;
import X.InterfaceC744940T3x;
import Y.ACallableS4S1000000_12;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.editpageprepublish.InfiniEditPagePrePublishController;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import com.ss.android.ugc.aweme.property.PublishLayoutImprove;
import com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishExperiment;
import com.ss.android.ugc.aweme.publish.InfiniSlidesEditPagePrePublishExperiment;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager;
import com.ss.android.ugc.aweme.smartslice.NetworkSmartSliceConfiguration;
import com.ss.android.ugc.aweme.smartslice.NetworkSmartSliceController;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.video.experiment.PublishCacheSupportUserClearSwitch;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class InternalPublishServiceImpl implements C0S2O {
    @Override // X.C0S2O
    public final boolean LIZJ() {
        return PublishCacheSupportUserClearSwitch.INSTANCE.isOpen();
    }

    @Override // X.C0S2O
    public final boolean LJIIZILJ() {
        Lazy<NetworkSmartSliceController> lazy = NetworkSmartSliceController.LIZ;
        return NetworkSmartSliceConfiguration.LIZ();
    }

    @Override // X.C0S2O
    public final void LIZLLL() {
        PublicationExamineController.LJ(AFLambdaS431S0000000_18.get$arr$(1));
    }

    @Override // X.C0S2O
    public final boolean LJFF(VideoPublishEditModel videoPublishEditModel) {
        return PublicationExamineController.LJII(videoPublishEditModel);
    }

    @Override // X.C0S2O
    public final void LJII(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        PublishExtractCoverManager.LJ(editModel);
    }

    @Override // X.C0S2O
    public final void LJIILL(String clearScene) {
        Intrinsics.checkNotNullParameter(clearScene, "clearScene");
        Task.call(new ACallableS4S1000000_12(clearScene, 2));
    }

    @Override // X.C0S2O
    public final void LJIL(String clearScene) {
        Intrinsics.checkNotNullParameter(clearScene, "clearScene");
        Task.call(new ACallableS4S1000000_12(clearScene, 1));
    }

    @Override // X.C0S2O
    public final void LJIIIIZZ(FragmentActivity context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PublishLayoutImprove.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d12c3, new FrameLayout(context), false);
        }
    }

    @Override // X.C0S2O
    public final InfiniEditPagePrePublishController LJIJJLI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if ((creationData instanceof CreationData) && LIZ(creationData)) {
            return new InfiniEditPagePrePublishController(creationData);
        }
        return null;
    }

    @Override // X.C0S2O
    public final boolean LJIIJJI(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0TTE c0tte = C0TTE.LIZ;
        ALambdaS135S1100000_9 aLambdaS135S1100000_9 = new ALambdaS135S1100000_9(creationId, booleanRef, 11);
        synchronized (c0tte) {
            List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
            for (C0TTS c0tts : mPublishRecordList) {
                Intrinsics.checkNotNull(c0tts);
                aLambdaS135S1100000_9.invoke(c0tts);
            }
        }
        return booleanRef.element;
    }

    @Override // X.C0S2O
    public final void LJIJ(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel != null) {
            VEImagePublishEditPresenter vEImagePublishEditPresenter = new VEImagePublishEditPresenter(null, false, false, 14);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            vEImagePublishEditPresenter.LIZ(videoPublishEditModel, string, AFLambdaS365S0000000_12.get$arr$(550), (InternalPublishServiceImpl$saveImageToLocal$1$2) new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.out.InternalPublishServiceImpl$saveImageToLocal$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                    num.intValue();
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.C0S2O
    public final void LJJ(C0S1H c0s1h) {
        String strLIZJ;
        boolean z = EditPagePrePublishController.LIZ;
        synchronized (EditPagePrePublishController.class) {
            if (!EditPagePrePublishController.LIZ) {
                return;
            }
            if (c0s1h == null) {
                strLIZJ = null;
            } else {
                strLIZJ = EditPagePrePublishController.LIZJ(c0s1h);
            }
            EditPagePrePublishController.LJ = strLIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStartChooseMusic md5:");
            sb.append(EditPagePrePublishController.LJ);
            EditPagePrePublishController.LJI(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0S2O
    public final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!(creationData instanceof CreationData)) {
            return false;
        }
        C0T4E c0t4eLIZ = C0T54.LIZ(creationData);
        if (c0t4eLIZ instanceof C0T52) {
            return !CreationReviewerExtKt.LLLLJ(creationData);
        }
        if (c0t4eLIZ instanceof C0T4G) {
            if (CreationReviewerExtKt.LLZZZIL(creationData) || !((Boolean) InfiniSingleVideoEditPagePrePublishExperiment.LIZ.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }
        if (c0t4eLIZ instanceof C0T53) {
            return ((Boolean) InfiniSlidesEditPagePrePublishExperiment.LIZ.getValue()).booleanValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C0S2O
    public final boolean LJIIIZ(CreationData creationData) {
        SaveLocalModel saveLocalModel;
        if (!(creationData instanceof CreationData)) {
            return false;
        }
        InterfaceC744940T3x interfaceC744940T3xLIZIZ = new C0TEQ(creationData).LIZIZ(0);
        if (!CreationReviewerExtKt.g(creationData) || !interfaceC744940T3xLIZIZ.lj() || interfaceC744940T3xLIZIZ.Qk() || interfaceC744940T3xLIZIZ.kf() || interfaceC744940T3xLIZIZ.hs() || interfaceC744940T3xLIZIZ.Km() || interfaceC744940T3xLIZIZ.LJJIIJ() || CreationReviewerExtKt.LLZLL(creationData) || interfaceC744940T3xLIZIZ.isMvThemeVideoType() || !StringUtils.isEmpty(interfaceC744940T3xLIZIZ.Sk()) || !interfaceC744940T3xLIZIZ.Xj() || interfaceC744940T3xLIZIZ.LJIJ() || InfiniPackDataReviewerExtKt.LJIILJJIL((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())) || (((saveLocalModel = creationData.getSaveLocalModel()) != null && saveLocalModel.getAiCreationSaveLocalImage()) || creationData.getEditorData().getAudioData().getMusic() != null)) {
            return false;
        }
        return true;
    }

    @Override // X.C0S2O
    public final void LIZIZ(VideoPublishEditModel editModel, Object obj) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        boolean z = obj instanceof C0S1H;
        boolean z2 = EditPagePrePublishController.LIZ;
        synchronized (EditPagePrePublishController.class) {
        }
    }

    @Override // X.C0S2O
    public final void LJIILLIIL(VideoPublishEditModel editModel, String cancelDetail) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(cancelDetail, "cancelDetail");
        EditPagePrePublishController.LIZIZ(editModel, cancelDetail);
    }

    @Override // X.C0S2O
    public final String publishFromDraft(FragmentActivity activity, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (awemeDraft != null) {
            C748340TGz c748340TGzLIZIZ = C748320TGx.LIZIZ(RealStartPublishServiceFrom.DRAFT, awemeDraft, false, activity);
            if (c748340TGzLIZIZ != null) {
                return c748340TGzLIZIZ.LIZ;
            }
            return null;
        }
        return "";
    }

    @Override // X.C0S2O
    public final void LJIILJJIL(Activity activity, final Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.out.InternalPublishServiceImpl$enterReeditPublishPage$1
            /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(9:4|(0)(1:8)|9|93|12|95|13|19|(2:91|92)(26:25|(2:27|(1:90)(1:31))(0)|32|(1:34)(1:89)|35|(1:88)(4:37|(1:87)(1:41)|42|(0)(1:48))|49|(1:51)|52|(1:54)|55|(1:57)(1:86)|58|(1:85)(1:62)|63|(1:65)(1:84)|66|(1:68)(1:83)|69|(1:71)(1:82)|72|(1:81)|76|(1:78)|79|80))(1:10)|11|9|93|12|95|13|19|(0)|91|92|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
            
                r9 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
            
                r9 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
            
                r8 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.s.a.u.aw.out7.InternalPublishServiceImpl$enterReeditPublishPage$1", "sub1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r9));
             */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0075 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0267  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x026d  */
            @Override // io.reactivex.SingleOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.SingleEmitter<com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams> r30) {
                /*
                    Method dump skipped, instructions count: 635
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.out.InternalPublishServiceImpl$enterReeditPublishPage$1.subscribe(io.reactivex.SingleEmitter):void");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(activity, 67), 9), new AConsumerS105S0100000_18((Function1) AFLambdaS362S0000000_9.get$arr$(172), 9));
    }

    @Override // X.C0S2O
    public final void LJ(VideoPublishEditModel editModel, Object obj) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        C0S1H c0s1h = (C0S1H) obj;
        boolean z = EditPagePrePublishController.LIZ;
        synchronized (EditPagePrePublishController.class) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareGoPublishPage isEnable: ");
            boolean z2 = EditPagePrePublishController.LIZ;
            sb.append(z2);
            EditPagePrePublishController.LJI(StringBuilderCache.release(sb));
            if (!z2) {
                return;
            }
            if (EditPagePrePublishController.LIZLLL != null) {
                if (c0s1h == null) {
                    EditPagePrePublishController.LIZIZ(editModel, "edit_pre_publish_ve_null");
                } else {
                    String strLIZJ = EditPagePrePublishController.LIZJ(c0s1h);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prepareGoPublishPage last:");
                    sb2.append(EditPagePrePublishController.LIZLLL);
                    sb2.append(" new:");
                    sb2.append(strLIZJ);
                    EditPagePrePublishController.LJI(StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(EditPagePrePublishController.LIZLLL, strLIZJ)) {
                        editModel.getPublishModel().setEditPageSaveLocal(false);
                        String strLIZLLL = EditPagePrePublishController.LIZLLL(editModel, c0s1h);
                        if (strLIZLLL != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("cancel pre publish reason:");
                            sb3.append(strLIZLLL);
                            EditPagePrePublishController.LJI(StringBuilderCache.release(sb3));
                            EditPagePrePublishController.LIZIZ(editModel, "edit_pre_publish_md5_change_2");
                        }
                    } else {
                        EditPagePrePublishController.LIZIZ(editModel, "edit_pre_publish_md5_change");
                    }
                }
            } else {
                EditPagePrePublishController.LJIILIIL(false);
            }
        }
    }

    @Override // X.C0S2O
    public final void LJIJI(Activity activity, VideoPublishEditModel editModel, Object obj) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        EditPagePrePublishController.LJIIIIZZ(activity, editModel, (C0S1H) obj);
    }

    @Override // X.C0S2O
    public final void LJI(Context context, final HashMap extraMap, VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (videoPublishEditModel != null && context != null) {
            PublishMob.LJJIJ(context, new C0TEP(videoPublishEditModel, null).LIZ(), "draft_play_page", false, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.out.InternalPublishServiceImpl$mobPublish$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder it = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (extraMap.size() > 0) {
                        for (Map.Entry<String, Object> entry : extraMap.entrySet()) {
                            it.appendParam(entry.getKey(), entry.getValue());
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.C0S2O
    public final void LJIJJ(FragmentActivity context, VideoPublishEditModel editModel, Object veEditor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        EditPagePrePublishController.LJIILJJIL(context, editModel, (C0S1H) veEditor);
    }

    @Override // X.C0S2O
    public final void LJIILIIL(Activity activity, VideoPublishEditModel editModel, Object obj) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        C0S1H c0s1h = (C0S1H) obj;
        boolean z = EditPagePrePublishController.LIZ;
        synchronized (EditPagePrePublishController.class) {
            if (!EditPagePrePublishController.LIZ) {
                return;
            }
            if (c0s1h == null) {
                strLIZJ = null;
            } else {
                strLIZJ = EditPagePrePublishController.LIZJ(c0s1h);
            }
            String str = EditPagePrePublishController.LJ;
            if (str != null && strLIZJ != null && !Intrinsics.areEqual(str, strLIZJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEndChooseMusic old:");
                sb.append(EditPagePrePublishController.LJ);
                sb.append(" new:");
                sb.append(strLIZJ);
                EditPagePrePublishController.LJI(StringBuilderCache.release(sb));
                EditPagePrePublishController.LIZIZ(editModel, "edit_pre_publish_music_change");
                EditPagePrePublishController.LJIILIIL(true);
                EditPagePrePublishController.LJIIIZ(activity, editModel, c0s1h, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0188  */
    @Override // X.C0S2O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings LJIIJ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r23, final com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.out.InternalPublishServiceImpl.LJIIJ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, boolean):com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings");
    }

    @Override // X.C0S2O
    public final void LJIIL(Activity activity, CreationData shortVideoContext, int i, int i2) {
        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaTypeLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (shortVideoContext instanceof CreationData) {
            if (CreationReviewerExtKt.H0(shortVideoContext)) {
                CoverExtKt.LJIJ(shortVideoContext, i);
                InfiniPackData infiniPackData = shortVideoContext.getEditorData().getPackData().get(i);
                if (infiniPackData != null && ((iMetadataCacheManager$MediaTypeLJJLIIIJLLLLLLLZ = InfiniPackDataReviewerExtKt.LJJLIIIJLLLLLLLZ(infiniPackData)) == IMetadataCacheManager$MediaType.LIVEPHOTO || iMetadataCacheManager$MediaTypeLJJLIIIJLLLLLLLZ == IMetadataCacheManager$MediaType.VIDEO)) {
                    C758380TiD.LIZ.LJ(activity, i, false, new InfiniCoverEditData(shortVideoContext, 0), i2);
                    return;
                } else {
                    C717980RzF.LIZ(activity, shortVideoContext, "preview_page", i2);
                    return;
                }
            }
            if (CoverExtKt.LIZ(shortVideoContext)) {
                CoverExtKt.LJIJ(shortVideoContext, i);
                C717980RzF.LIZ(activity, shortVideoContext, "preview_page", i2);
            } else {
                C717990RzG.LIZIZ(activity, shortVideoContext, "preview_page", i2);
            }
        }
    }
}
