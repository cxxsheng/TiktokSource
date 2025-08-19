package com.ss.android.ugc.aweme.sticker.entrance;

import X.C0RHL;
import X.C0RHT;
import X.C0RHU;
import X.C0RHV;
import X.C0RHW;
import X.C0RQX;
import X.C0T61;
import X.C1015860cQv;
import X.C678570Qcm;
import X.C681580Qhd;
import X.C683960QlT;
import X.C684830Qms;
import X.C700060RRh;
import X.C701330RWe;
import X.C701360RWh;
import X.C701690RXo;
import X.C706930RhQ;
import X.InterfaceC681720Qhr;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import X.InterfaceC700130RRo;
import X.ViewOnTouchListenerC1018903rs;
import Y.ACallableS0S1100100_16;
import Y.ACallableS0S1310100_16;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EffectPreloadConfig;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.RecordDockerBarFixFontScale;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.aweme.sticker.helper.DynamicStickerIconHelper;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.preset.EffectIconLoaderEarlyManager;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.recommendsticker.MusicRecommendStickerViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS0S0331200_16;
import kotlin.jvm.internal.ALambdaS0S2120100_16;
import kotlin.jvm.internal.ALambdaS12S0300100_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS26S0200100_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class RecordStickerEntrancePresenter {
    public static boolean LJIILIIL = true;
    public final AppCompatActivity LIZ;
    public final ShortVideoContext LIZIZ;
    public final ObjectContainer LIZJ;
    public final ViewGroup LIZLLL;
    public final RemoteImageView LJ;
    public final DmtTextView LJFF;
    public Effect LJI;
    public Effect LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;
    public final CompositeDisposable LJIIJJI;
    public final Lazy LJIIL;

    /* renamed from: com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter$1, reason: invalid class name */
    public static final class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                LIZ(this, view);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter.AnonymousClass1 r6, android.view.View r7) {
            /*
                com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter r0 = com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter.this
                com.bytedance.objectcontainer.ObjectContainer r1 = r0.LIZJ
                java.lang.Class<X.0QzY> r0 = X.InterfaceC692690QzY.class
                r4 = 0
                java.lang.Object r0 = r1.LJIILIIL(r4, r0)
                X.0QzY r0 = (X.InterfaceC692690QzY) r0
                if (r0 == 0) goto L17
                boolean r1 = r0.UY0()
                r0 = 1
                if (r1 != r0) goto L17
                goto L5c
            L17:
                com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter r0 = com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter.this
                com.bytedance.objectcontainer.ObjectContainer r1 = r0.LIZJ
                java.lang.Class<X.0RHL> r0 = X.C0RHL.class
                java.lang.Object r5 = r1.LJIILIIL(r4, r0)
                X.0RHL r5 = (X.C0RHL) r5
                com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter r0 = com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter.this
                com.bytedance.objectcontainer.ObjectContainer r1 = r0.LIZJ
                java.lang.Class<X.0RHT> r0 = X.C0RHT.class
                java.lang.Object r3 = r1.LJIILIIL(r4, r0)
                X.0RHT r3 = (X.C0RHT) r3
                if (r5 == 0) goto L4f
                X.0RRo r2 = r5.B()
                if (r2 == 0) goto L3e
                long r0 = java.lang.System.currentTimeMillis()
                r2.setEffectIconClickTime(r0)
            L3e:
                X.0RRo r2 = r5.B()
                if (r2 == 0) goto L49
                r0 = -1
                r2.setEffectTabClickTime(r0)
            L49:
                java.util.List r0 = r5.oM0()
                if (r0 != 0) goto L53
            L4f:
                java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            L53:
                java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r0)
                com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter r0 = com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter.this
                LIZIZ(r1, r0, r7, r5, r3)
            L5c:
                X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La8
                boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La8
                if (r0 == 0) goto Lb4
                X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La8
                boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La8
                if (r0 == 0) goto Lb4
                java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> La8
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La8
                r2.<init>()     // Catch: java.lang.Exception -> La8
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> La8
                r2.append(r0)     // Catch: java.lang.Exception -> La8
                java.lang.String r0 = ",2,"
                r2.append(r0)     // Catch: java.lang.Exception -> La8
                java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> La8
                r2.append(r0)     // Catch: java.lang.Exception -> La8
                r1 = 44
                r2.append(r1)     // Catch: java.lang.Exception -> La8
                if (r7 == 0) goto L95
                java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> La8
                java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> La8
            L95:
                r2.append(r4)     // Catch: java.lang.Exception -> La8
                r2.append(r1)     // Catch: java.lang.Exception -> La8
                r2.append(r3)     // Catch: java.lang.Exception -> La8
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> La8
                X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> La8
                r0.LIZ(r1)     // Catch: java.lang.Exception -> La8
                return
            La8:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.st.ent.RecordStickerEntrancePresenter$1"
                java.lang.String r2 = "com_ss_android_ugc_aweme_sticker_entrance_RecordStickerEntrancePresenter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            Lb4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter.AnonymousClass1.LIZ(com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter$1, android.view.View):void");
        }

        public static final void LIZIZ(List<C0RHU> list, RecordStickerEntrancePresenter recordStickerEntrancePresenter, View view, C0RHL c0rhl, C0RHT c0rht) {
            Effect currentEffect;
            C0RHV c0rhv;
            Effect currentEffect2;
            Effect effectKE0;
            InterfaceC700130RRo interfaceC700130RRoB;
            InterfaceC700130RRo interfaceC700130RRoB2;
            RecordStickerEntrancePresenter$1$continuation$interceptResult$1 recordStickerEntrancePresenter$1$continuation$interceptResult$1 = new RecordStickerEntrancePresenter$1$continuation$interceptResult$1(list, recordStickerEntrancePresenter, view, c0rhl, c0rht);
            Iterator<C0RHU> it = list.iterator();
            while (true) {
                currentEffect = null;
                if (it.hasNext()) {
                    C0RHW c0rhwLIZ = it.next().LIZ(recordStickerEntrancePresenter$1$continuation$interceptResult$1);
                    it.remove();
                    if (c0rhwLIZ instanceof C0RHV) {
                        c0rhv = (C0RHV) c0rhwLIZ;
                        break;
                    }
                } else {
                    c0rhv = null;
                    break;
                }
            }
            EffectPlatformExtension.LJ("sliding_effect_panel");
            EnterRecordPreloadModel.Companion companion = EnterRecordPreloadModel.Companion;
            EnterRecordPreloadModel enterRecordPreloadModel = EffectPreloadConfig.LIZ().getEnterRecordPreloadModel();
            companion.getClass();
            EnterRecordPreloadModel.Companion.LIZ(enterRecordPreloadModel);
            if (c0rhv != null) {
                if (c0rhv.LIZ) {
                    Intrinsics.checkNotNull(view);
                    if (c0rhl != null && (interfaceC700130RRoB2 = c0rhl.B()) != null) {
                        currentEffect = interfaceC700130RRoB2.getCurrentEffect();
                    }
                    recordStickerEntrancePresenter.LJ("rec_normal", view, currentEffect);
                    return;
                }
                return;
            }
            Intrinsics.checkNotNull(view);
            if (c0rhl != null && (interfaceC700130RRoB = c0rhl.B()) != null) {
                currentEffect2 = interfaceC700130RRoB.getCurrentEffect();
            } else {
                currentEffect2 = null;
            }
            recordStickerEntrancePresenter.LJ(LiveAudienceAvatarConfig.DEFAULT, view, currentEffect2);
            if (c0rht != null) {
                c0rht.t70();
            }
            Object objLJIILIIL = recordStickerEntrancePresenter.LIZJ.LJIILIIL(null, MusicRecommendStickerViewModel.class);
            if (c0rht != null) {
                effectKE0 = c0rht.kE0();
            } else {
                effectKE0 = null;
            }
            if (effectKE0 != null) {
                if (c0rhl != null) {
                    c0rhl.Jc("", true);
                    C700060RRh.LJFF(c0rhl, CollectionsKt__CollectionsJVMKt.listOf(effectKE0), false, true, null, 0, null, null, false, null, null, 16376);
                }
                if (c0rht != null) {
                    c0rht.bP0();
                }
                CreativeMonitorExperiment.LJII("music_prop_recommend_pop_up_click", new ALambdaS482S0200000_9(recordStickerEntrancePresenter, effectKE0, 133));
                RecordStickerEntrancePresenter.LJII(recordStickerEntrancePresenter.LIZ, c0rhl);
                return;
            }
            if (c0rhl != null) {
                c0rhl.Jc("", true);
                if (objLJIILIIL != null) {
                    throw null;
                }
            }
            if (c0rht != null) {
                c0rht.bP0();
            }
            RecordStickerEntrancePresenter.LJII(recordStickerEntrancePresenter.LIZ, c0rhl);
        }
    }

    public final void LJIIIIZZ(final RemoteImageView remoteImageView) throws Resources.NotFoundException {
        String string;
        Resources resources;
        if (!EnableRecordEffectIconOpti.LJIIJ) {
            return;
        }
        if (EnableRecordEffectIconOpti.LJIIJJI && !EffectIconLoaderEarlyManager.LIZIZ(this.LIZIZ)) {
            return;
        }
        C706930RhQ c706930RhQ = SlideSlipBottomStickerExperiment.LIZ;
        int iIntValue = ((Number) EnableRecordEffectIconOpti.LJIIL.getValue()).intValue();
        if (iIntValue > 0) {
            Lazy<Keva> lazy = EffectIconPrefetchTask.LIZJ;
            long j = C678570Qcm.LIZJ().getLong("SAVE_TIME_KEY", -1L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (j > 0 && jCurrentTimeMillis > iIntValue) {
                return;
            }
        }
        Lazy<Keva> lazy2 = EffectIconPrefetchTask.LIZJ;
        Triple tripleLIZ = C678570Qcm.LIZ();
        final String str = (String) tripleLIZ.getFirst();
        Object second = tripleLIZ.getSecond();
        final String str2 = (String) tripleLIZ.getThird();
        if (str != null && second != null && str2 != null) {
            this.LJIIIIZZ = true;
            ViewGroup viewGroup = this.LIZLLL;
            GenericDraweeHierarchy genericDraweeHierarchy = null;
            if (viewGroup != null) {
                if (remoteImageView != null && (resources = remoteImageView.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f112a6a, second);
                } else {
                    string = null;
                }
                viewGroup.setContentDescription(string);
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            ImageRequest imageRequestLIZIZ = C678570Qcm.LIZIZ(uri);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestLIZIZ);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0Qht
                @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                public final void onImageLoaded(String str3, int i, boolean z) {
                    this.LIZ.LJIIJ = i;
                }
            });
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Qch
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str3, Throwable th) {
                    String message;
                    RecordStickerEntrancePresenter recordStickerEntrancePresenter = this.LIZ;
                    recordStickerEntrancePresenter.LJIIIIZZ = false;
                    recordStickerEntrancePresenter.LJIIIZ = -1L;
                    recordStickerEntrancePresenter.LJIIJ = -1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("default show failed error:");
                    String message2 = null;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    StringBuilderCache.release(sb);
                    RecordStickerEntrancePresenter recordStickerEntrancePresenter2 = this.LIZ;
                    String str4 = str2;
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Error:");
                    if (th != null) {
                        message2 = th.getMessage();
                    }
                    sb2.append(message2);
                    String strRelease = StringBuilderCache.release(sb2);
                    recordStickerEntrancePresenter2.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show_default", new ALambdaS0S2120100_16(str4, false, recordStickerEntrancePresenter2, true, jCurrentTimeMillis3, strRelease, 0));
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (EnableRecordEffectIconOpti.LJIIIIZZ) {
                        this.LIZ.LIZJ(imageInfo, str, remoteImageView);
                    }
                    this.LIZ.LJIIIZ = System.currentTimeMillis();
                    RecordStickerEntrancePresenter recordStickerEntrancePresenter = this.LIZ;
                    Task.callInBackground(new ACallableS0S1100100_16(recordStickerEntrancePresenter, str2, recordStickerEntrancePresenter.LJIIIZ - jCurrentTimeMillis2, 0));
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            if (EnableRecordEffectIconOpti.LJIJJ) {
                if (remoteImageView != null) {
                    GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setFadeDuration(0);
                        hierarchy.setPlaceholderImage((Drawable) null);
                        genericDraweeHierarchy = hierarchy;
                    }
                    remoteImageView.setHierarchy(genericDraweeHierarchy);
                } else {
                    return;
                }
            } else if (remoteImageView == null) {
                return;
            }
            remoteImageView.setController(abstractDraweeControllerBuild);
        }
    }

    public final boolean LIZLLL(String str, String str2) {
        ReuseMobParamModel reuseMobParamModel;
        if (str2 == null || (reuseMobParamModel = this.LIZIZ.G6) == null || !reuseMobParamModel.isEffectReady() || !Intrinsics.areEqual(str, str2)) {
            return false;
        }
        return true;
    }

    public static void LJII(AppCompatActivity appCompatActivity, C0RHL c0rhl) {
        Effect effectLIZLLL;
        C701360RWh c701360RWh;
        List<String> children;
        if (c0rhl == null || (effectLIZLLL = C700060RRh.LIZLLL(c0rhl)) == null || (c701360RWh = C701690RXo.LJ().LJFF) == null || c701360RWh.LIZJ) {
            return;
        }
        if ((!C0RQX.LJJII(effectLIZLLL) || (children = effectLIZLLL.getChildren()) == null || !children.contains(c701360RWh.LIZIZ)) && !Intrinsics.areEqual(effectLIZLLL.getEffectId(), c701360RWh.LIZIZ)) {
            c701360RWh.LIZJ = true;
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116153, appCompatActivity);
            CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new ALambdaS900S0100000_16(c701360RWh, 823));
        }
    }

    public final void LIZ(final RemoteImageView remoteImageView, final Effect effect) {
        Uri imageUri;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (Intrinsics.areEqual(this.LIZIZ.LJIILLIIL().getIconShowMob(), Boolean.FALSE)) {
            booleanRef.element = true;
            PropInfoData propInfoDataLJIILLIIL = this.LIZIZ.LJIILLIIL();
            Intrinsics.checkNotNullExpressionValue(propInfoDataLJIILLIIL, "getPropInfoData(...)");
            long firstFrameTime = jCurrentTimeMillis - this.LIZIZ.getEditReportModel().getFirstFrameTime();
            if (this.LIZIZ.getEditReportModel().getFirstFrameTime() != 0) {
                CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show", new ALambdaS12S0300100_16(effect, this, propInfoDataLJIILLIIL, firstFrameTime, 1));
            } else {
                CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show", new ALambdaS26S0200100_9(effect, firstFrameTime, this, 6));
            }
            this.LIZIZ.LJIILLIIL().setIconShowMob(Boolean.TRUE);
        }
        DynamicStickerIconHelper dynamicStickerIconHelper = DynamicStickerIconHelper.LIZ;
        String path = null;
        final String dynamicIcon = dynamicStickerIconHelper.getDynamicIcon(effect, "dynamic_icon");
        if (dynamicIcon != null) {
            if (remoteImageView != null && (imageUri = remoteImageView.getImageUri()) != null) {
                path = imageUri.getPath();
            }
            if (LIZLLL(dynamicIcon, path)) {
                return;
            }
            AVFrescoHelper.bindGifImage(remoteImageView, dynamicIcon, -1, -1, new BaseControllerListener<ImageInfo>() { // from class: X.0Qci
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    if (booleanRef.element) {
                        this.LJFF(effect, false, jCurrentTimeMillis, false, -1, true, -1L);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (booleanRef.element) {
                        this.LJFF(effect, true, jCurrentTimeMillis, false, -1, true, -1L);
                    }
                    this.LIZJ(imageInfo, dynamicIcon, remoteImageView);
                }
            });
            dynamicStickerIconHelper.setShowDynamicIconEffectId(2, 0, effect.getId());
            return;
        }
        LIZIZ(remoteImageView, effect, booleanRef.element, jCurrentTimeMillis);
    }

    public final void LJ(String str, View view, Effect effect) {
        CreativeMonitorExperiment.LJFF(MobUtilsKt.LJJJLL(this.LIZIZ, "click_prop_entrance"), C0T61.LIZIZ(this.LIZIZ), new ALambdaS98S1200000_16(this, str, effect, 16));
        if (C701330RWe.LJJIJIIJI(this.LIZIZ)) {
            C1015860cQv.LIZ(view, this.LIZIZ.I, "a1128.b27683.c9191.d2759", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(ImageInfo imageInfo, String str, RemoteImageView remoteImageView) {
        if (imageInfo != null && remoteImageView != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setRegionToDecode(new Rect(C681580Qhd.LIZ(3.0f, this.LIZ), C681580Qhd.LIZ(3.0f, this.LIZ), imageInfo.getWidth() - C681580Qhd.LIZ(3.0f, this.LIZ), imageInfo.getHeight() - C681580Qhd.LIZ(3.0f, this.LIZ)));
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(C681580Qhd.LIZ(50.0f, this.LIZ), C681580Qhd.LIZ(50.0f, this.LIZ)));
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(remoteImageView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            remoteImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
            if (hierarchy != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(C681580Qhd.LIZ(12.0f, this.LIZ));
                hierarchy.setRoundingParams(roundingParams);
            }
        }
    }

    public final void LIZIZ(final RemoteImageView remoteImageView, final Effect effect, final boolean z, final long j) {
        String path;
        Uri imageUri;
        String path2;
        String string;
        Resources resources;
        Uri imageUri2;
        C706930RhQ c706930RhQ = SlideSlipBottomStickerExperiment.LIZ;
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
        GenericDraweeHierarchy genericDraweeHierarchy = null;
        if (remoteImageView != null && (imageUri2 = remoteImageView.getImageUri()) != null) {
            path = imageUri2.getPath();
        } else {
            path = null;
        }
        if (LIZLLL(str, path)) {
            return;
        }
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            if (remoteImageView != null && (resources = remoteImageView.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f112a6a, effect.getName());
            } else {
                string = null;
            }
            viewGroup.setContentDescription(string);
        }
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "icon_start_show", null, 4, null);
        final String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
        if (str2 != null) {
            if (!z) {
                if (EnableRecordEffectIconOpti.LJIJI && remoteImageView != null && (imageUri = remoteImageView.getImageUri()) != null && (path2 = imageUri.getPath()) != null && Intrinsics.areEqual(Uri.parse(str2).getPath(), Uri.parse(path2).getPath())) {
                    return;
                }
            } else if (EnableRecordEffectIconOpti.LJI) {
                Lazy<Keva> lazy = EffectIconPrefetchTask.LIZJ;
                Pair pairLJ = C678570Qcm.LJ(str2);
                Uri uri = (Uri) pairLJ.getFirst();
                final boolean zBooleanValue = ((Boolean) pairLJ.getSecond()).booleanValue();
                if (this.LJIIIIZZ && zBooleanValue) {
                    LJFF(effect, true, j, zBooleanValue, this.LJIIJ, false, this.LJIIIZ);
                    return;
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                ImageRequest imageRequestLIZIZ = C678570Qcm.LIZIZ(uri);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestLIZIZ);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0Qhs
                    @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                    public final void onImageLoaded(String str3, int i, boolean z2) {
                        intRef.element = i;
                    }
                });
                pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Qcj
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str3, Throwable th) {
                        String message;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("show failed error:");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        StringBuilderCache.release(sb);
                        this.LIZ.LJFF(effect, false, j, zBooleanValue, intRef.element, false, -1L);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                        ImageInfo imageInfo = (ImageInfo) obj;
                        if (EnableRecordEffectIconOpti.LJIIIIZZ || (RecordDockerBarFixFontScale.LIZ() && C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio() > 1.0f)) {
                            this.LIZ.LIZJ(imageInfo, str2, remoteImageView);
                        }
                        Task.callInBackground(new ACallableS0S1310100_16(this.LIZ, effect, j, zBooleanValue, intRef, str2, 0));
                    }
                });
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                if (EnableRecordEffectIconOpti.LJIJJ) {
                    if (remoteImageView == null) {
                        return;
                    }
                    GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setFadeDuration(0);
                        hierarchy.setPlaceholderImage((Drawable) null);
                        genericDraweeHierarchy = hierarchy;
                    }
                    remoteImageView.setHierarchy(genericDraweeHierarchy);
                } else if (remoteImageView == null) {
                    return;
                }
                remoteImageView.setController(abstractDraweeControllerBuild);
                return;
            }
            AVFrescoHelper.bindImage(remoteImageView, str2, -1, -1, (Bitmap.Config) null, (RequestListener) null, new BaseControllerListener<ImageInfo>() { // from class: X.0Qcy
                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onControllerStart(ImageRequest imageRequest, long j2) {
                    Uri sourceUri;
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onControllerStart: ");
                    if (imageRequest != null) {
                        sourceUri = imageRequest.getSourceUri();
                    } else {
                        sourceUri = null;
                    }
                    sb.append(sourceUri);
                    C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str3, Throwable th) {
                    if (z) {
                        this.LJFF(effect, false, j, false, -1, false, -1L);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    Integer numValueOf;
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (z) {
                        this.LJFF(effect, true, j, false, -1, false, -1L);
                    }
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFinalImageSet: ");
                    Integer numValueOf2 = null;
                    if (imageInfo != null) {
                        numValueOf = Integer.valueOf(imageInfo.getWidth());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(' ');
                    if (imageInfo != null) {
                        numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                    }
                    sb.append(numValueOf2);
                    C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                    this.LIZJ(imageInfo, str2, remoteImageView);
                }
            });
        }
    }

    public final void LJFF(Effect effect, boolean z, long j, boolean z2, int i, boolean z3, long j2) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jCurrentTimeMillis = j2;
        Lazy lazy = EnableRecordEffectIconOpti.LIZ;
        if (!EnableRecordEffectIconOpti.LJII) {
            return;
        }
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        PropInfoData propInfoDataLJIILLIIL = this.LIZIZ.LJIILLIIL();
        Intrinsics.checkNotNullExpressionValue(propInfoDataLJIILLIIL, "getPropInfoData(...)");
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_effect_icon_first_frame", new ALambdaS0S0331200_16(effect, this, z, z3, z2, i, propInfoDataLJIILLIIL, j, jCurrentTimeMillis, 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all:");
        sb.append(Math.max(jCurrentTimeMillis - C683960QlT.LIZLLL, 0L));
        sb.append(" ui_first_frame_dur:");
        sb.append(C683960QlT.LIZLLL - C683960QlT.LIZIZ);
        sb.append(" click_2_fetch_panel:");
        Long panelInfoInvokeTime1 = propInfoDataLJIILLIIL.getPanelInfoInvokeTime1();
        if (panelInfoInvokeTime1 != null) {
            jLongValue = panelInfoInvokeTime1.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append(jLongValue - C683960QlT.LIZIZ);
        sb.append(" fetch_panel:");
        Long receivePanelInfoTime3 = propInfoDataLJIILLIIL.getReceivePanelInfoTime3();
        if (receivePanelInfoTime3 != null) {
            jLongValue2 = receivePanelInfoTime3.longValue();
        } else {
            jLongValue2 = 0;
        }
        Long panelInfoInvokeTime12 = propInfoDataLJIILLIIL.getPanelInfoInvokeTime1();
        if (panelInfoInvokeTime12 != null) {
            jLongValue3 = panelInfoInvokeTime12.longValue();
        } else {
            jLongValue3 = 0;
        }
        sb.append(jLongValue2 - jLongValue3);
        sb.append(" to_bind_image:");
        Long receivePanelInfoTime32 = propInfoDataLJIILLIIL.getReceivePanelInfoTime3();
        if (receivePanelInfoTime32 != null) {
            jLongValue4 = receivePanelInfoTime32.longValue();
        } else {
            jLongValue4 = 0;
        }
        sb.append(j - jLongValue4);
        sb.append(" icon_show:");
        sb.append(jCurrentTimeMillis - j);
        StringBuilderCache.release(sb);
    }

    public RecordStickerEntrancePresenter(AppCompatActivity activity, LifecycleOwner owner, ShortVideoContext shortVideoContext, ObjectContainer diContainer, ViewGroup viewGroup, RemoteImageView remoteImageView, RemoteImageView remoteImageView2, DmtTextView dmtTextView) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = activity;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = diContainer;
        this.LIZLLL = viewGroup;
        this.LJ = remoteImageView;
        this.LJFF = dmtTextView;
        this.LJIIIZ = -1L;
        this.LJIIJ = -1;
        this.LJIIJJI = new CompositeDisposable();
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 820));
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "icon_wait_show", null, 4, null);
        EffectIconLoaderEarlyManager.LIZLLL = false;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new AnonymousClass1());
        }
        if (remoteImageView != null && viewGroup != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ViewOnTouchListenerC1018903rs(1.2f, 150L, remoteImageView, new ALambdaS953S0100000_16(this, 62)));
        }
        ObjectContainerExtensionsKt.LIZIZ(diContainer, C0RHL.class, new ALambdaS239S0300000_16(owner, this, remoteImageView2, 247));
        if (C684830Qms.LIZLLL) {
            ObjectContainerExtensionsKt.LIZIZ(diContainer, InterfaceC688630Qt0.class, new ALambdaS489S0200000_16(owner, this, 284));
        }
        InterfaceC681720Qhr interfaceC681720Qhr = (InterfaceC681720Qhr) diContainer.LJIILIIL(null, InterfaceC681720Qhr.class);
        if (interfaceC681720Qhr == null) {
            LJIIIIZZ(remoteImageView);
        } else {
            Effect effectYj1 = interfaceC681720Qhr.Yj1();
            if (effectYj1 != null) {
                if (remoteImageView != null) {
                    LIZ(remoteImageView, effectYj1);
                }
            } else {
                LJIIIIZZ(remoteImageView);
                interfaceC681720Qhr.EP0().observe(owner, new AObjectS286S0100000_16(this, 380));
            }
        }
        ObjectContainerExtensionsKt.LIZIZ(diContainer, InterfaceC692890Qzs.class, new ALambdaS489S0200000_16(owner, this, 285));
    }
}
