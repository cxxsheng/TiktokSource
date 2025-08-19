package com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart;

import X.C0QLM;
import X.C1875930yo8;
import X.C2268221DjV;
import X.C545170LJo;
import X.C756170Tee;
import X.InterfaceC1235804ll;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.ToolFixLauncherCrash;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album.SmartVideoMaterialProcess;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui.AlbumAutoFileBottomDialog;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.template.EnableMultiMaterialMusicBeatTemplateFollowMusic;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsSmartAlbumPanelCount;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.OneClickFilmConfig;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1104000_37;
import kotlin.jvm.internal.ALambdaS156S0400000_37;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS35S0102000_37;
import kotlin.jvm.internal.ALambdaS49S0301000_37;
import kotlin.jvm.internal.ALambdaS7S0202000_16;
import kotlin.jvm.internal.ALambdaS7S0302000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class AlbumAutoFilmChosenResultImpl implements C0QLM {
    public final FragmentActivity a;
    public final LifecycleOwner b;
    public final ShortVideoContext c;
    public final PixelPlasticEnterFrom d;
    public Tarot e;
    public TarotV2 f;
    public final Lazy g;
    public final Lazy h;
    public int i;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12269m;
    public CKGenericTemplateModel n;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public final AlbumAutoFilmPerformanceMob LJIIIZ() {
        return (AlbumAutoFilmPerformanceMob) this.k.getValue();
    }

    public final AlbumAutoFileBottomDialog LJIIJ() {
        return (AlbumAutoFileBottomDialog) this.h.getValue();
    }

    public final boolean LJII() {
        if (!this.j) {
            if (this.b.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) || ((Boolean) this.f12269m.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI() {
        String str;
        Creation creation;
        DataConfig dataConfig;
        OneClickFilmConfig oneClickFilmConfig;
        List<String> musicIdList;
        Creation creation2 = this.c.U6;
        if (creation2 != null && (dataConfig = creation2.getDataConfig()) != null && (oneClickFilmConfig = dataConfig.getOneClickFilmConfig()) != null && (musicIdList = oneClickFilmConfig.getMusicIdList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) musicIdList);
        } else {
            str = null;
        }
        if (!((Boolean) EnableMultiMaterialMusicBeatTemplateFollowMusic.LIZ.getValue()).booleanValue() || (creation = this.c.U6) == null || !CreationReviewerExtKt.M(creation) || !StringExtKt.isNotNullOrEmpty(str)) {
            return false;
        }
        return true;
    }

    @Override // X.C0QLM
    public final void LIZJ(TarotV2 tarotV2) {
        this.f = tarotV2;
    }

    @Override // X.C0QLM
    public final void LIZLLL(Tarot tarot) {
        this.e = tarot;
    }

    public final void LJ(EventMapBuilder eventMapBuilder) {
        String str = this.c.F;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("creation_id", str);
        String shootWay = this.c.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        eventMapBuilder.appendParam("shoot_way", shootWay);
        String enterFrom = this.c.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str2 = enterFrom;
        }
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("retry_times", this.i);
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TemplateMob.LJFF = System.currentTimeMillis();
        Iterable parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            if (((MediaModel) it.next()).isVideoType()) {
                intRef.element++;
            } else {
                intRef2.element++;
            }
        }
        CreativeMonitorExperiment.LJII("tools_album_auto_film_performance", new ALambdaS260S0300000_37(this, intRef, intRef2, 19));
        LJIIIIZZ(-1, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(final int i, final Intent intent) {
        Object objFirstOrNull;
        DataConfig dataConfig;
        OneClickFilmConfig oneClickFilmConfig;
        List<String> musicIdList;
        LJIIIZ().setTimestampStart(System.currentTimeMillis());
        this.j = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PresetSmartVideoChosenResultImpl begin start smart video by preset ");
        sb.append(this.i);
        sb.append(":)  ");
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        final List<? extends MediaModel> parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        Iterator<T> it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            if (((MediaModel) it.next()).isVideoType()) {
                intRef2.element++;
            } else {
                intRef.element++;
            }
        }
        int i2 = intRef2.element;
        int i3 = intRef.element;
        if (this.i <= 0) {
            CreativeMonitorExperiment.LJII("click_ai_upload", new ALambdaS7S0202000_16(this, (AlbumAutoFilmChosenResultImpl) i3, i2, (int) parcelableArrayListExtra, (List<? extends MediaModel>) 2));
        }
        if (parcelableArrayListExtra.isEmpty()) {
            LJIIL(-1, 1, intRef2.element, intRef.element, "selectMediaModel is null");
            C545170LJo.LIZ("PresetSmartVideoChosenResultImpl onChosenResult selectMediaModel is null");
            return;
        }
        if (this.e == null && this.f == null) {
            LJIIL(-2, 1, intRef2.element, intRef.element, "tarot is null");
            C545170LJo.LIZ("PresetSmartVideoChosenResultImpl onChosenResult tarot is null");
            return;
        }
        if (this.i <= 0) {
            LJIIJ().injectLoadingAction(new InterfaceC1235804ll() { // from class: X.0yoA
                @Override // X.InterfaceC1235804ll
                public final void close() {
                    C545170LJo.LIZ("PresetSmartVideoChosenResultImpl onChosenResult AlbumAutoFileBottomDialog close");
                    this.LIZ.LJIIJ().dismiss();
                    AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = this.LIZ;
                    albumAutoFilmChosenResultImpl.j = true;
                    CreativeMonitorExperiment.LJII("tools_album_auto_film_performance", new ALambdaS35S0102000_37(intRef2.element, intRef.element, albumAutoFilmChosenResultImpl, 1));
                }

                @Override // X.InterfaceC1235804ll
                public final void retry() {
                    C545170LJo.LIZ("PresetSmartVideoChosenResultImpl onChosenResult AlbumAutoFileBottomDialog retry");
                    AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = this.LIZ;
                    albumAutoFilmChosenResultImpl.i++;
                    albumAutoFilmChosenResultImpl.LJIIJ().retryProcess();
                    AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl2 = this.LIZ;
                    int i4 = albumAutoFilmChosenResultImpl2.i;
                    List<MediaModel> list = parcelableArrayListExtra;
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    Ref.IntRef intRef4 = new Ref.IntRef();
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((MediaModel) it2.next()).isVideoType()) {
                            intRef4.element++;
                        } else {
                            intRef3.element++;
                        }
                    }
                    CreativeMonitorExperiment.LJII("click_ai_upload_retry", new ALambdaS49S0301000_37(albumAutoFilmChosenResultImpl2, i4, intRef4, intRef3, 5));
                    this.LIZ.LJIIIIZZ(i, intent);
                }
            });
            LJIIJ().show(parcelableArrayListExtra);
        }
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LJIIJ().updateErrorUI("网络错误，请重试", false);
            C545170LJo.LIZ("PresetSmartVideoChosenResultImpl onChosenResult no net");
            CreativeMonitorExperiment.LJII("tools_album_auto_film_performance", new ALambdaS0S1104000_37(-3, "no net", 1, intRef2.element, intRef.element, this, 0));
            return;
        }
        boolean z = intent.getParcelableExtra("extra_record_inspire_model") instanceof RecordInspireModel;
        if (LJI()) {
            Creation creation = this.c.U6;
            if (creation != null && (dataConfig = creation.getDataConfig()) != null && (oneClickFilmConfig = dataConfig.getOneClickFilmConfig()) != null && (musicIdList = oneClickFilmConfig.getMusicIdList()) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) musicIdList);
            } else {
                objFirstOrNull = null;
            }
            Intrinsics.checkNotNull(objFirstOrNull);
            GsonUtils gsonUtils = GsonUtils.LIZIZ;
            String json = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), new String[]{objFirstOrNull});
            String strLJIILL = C2268221DjV.LIZ().LJLJJL().LJIILL();
            String json2 = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), NLETemplateJNI.NLETemplateModel_getSupportFeatureList());
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            Pair pair = TuplesKt.to(new CKGenericTemplateIdRequest("[]", strLJIILL, json2, json, 24), null);
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService.LIZ.LJJII((CKGenericTemplateIdRequest) pair.getFirst(), (HashMap) pair.getSecond(), new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0yoB
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CKGenericTemplateList cKGenericTemplateList) {
                    CKGenericTemplateModel cKGenericTemplateModel;
                    CKGenericTemplateList response = cKGenericTemplateList;
                    Intrinsics.checkNotNullParameter(response, "response");
                    AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = this.LIZ;
                    List<CKGenericTemplateModel> template_list = response.getTemplate_list();
                    if (template_list != null) {
                        cKGenericTemplateModel = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.firstOrNull((List) template_list);
                    } else {
                        cKGenericTemplateModel = null;
                    }
                    albumAutoFilmChosenResultImpl.n = cKGenericTemplateModel;
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                }
            });
        }
        Tarot tarot = this.e;
        TarotV2 tarotV2 = this.f;
        int i4 = intRef2.element;
        int i5 = intRef.element;
        if (LJII()) {
            C545170LJo.LIZ("PresetSmartVideoChosenResultImpl onChosenResult startStepOneTarotProcess");
            LJIIJ().updateProgressStatus(1);
            LJIIIZ().setTimestampTarotProcessStart(System.currentTimeMillis());
            new SmartVideoMaterialProcess(tarot, tarotV2).LIZIZ(parcelableArrayListExtra, new ALambdaS7S0302000_37(this, parcelableArrayListExtra, intent, i4, i5, 0));
        }
    }

    public final void LJIIJJI(final C1875930yo8 c1875930yo8, final List<C756170Tee> list, final Intent intent) {
        if (!LJII()) {
            return;
        }
        if (!this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && ((Boolean) this.f12269m.getValue()).booleanValue()) {
            C545170LJo.LIZ("launchEdit in back, so just wait resume");
            this.a.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0yoJ
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    C545170LJo.LIZ("launchEdit in back, resume again");
                    this.a.a.getLifecycle().removeObserver(this);
                    if (((Boolean) ToolFixLauncherCrash.LIZ.getValue()).booleanValue()) {
                        TransmitHandler transmitHandler = new TransmitHandler();
                        QmiHandler.setName2(transmitHandler, "AlbumAutoFilmChosenResultImpl$createLifeCycleObserver$1_onResume");
                        final AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = this.a;
                        final C1875930yo8 c1875930yo82 = c1875930yo8;
                        final List<C756170Tee> list2 = list;
                        final Intent intent2 = intent;
                        transmitHandler.post(new Runnable() { // from class: X.0yoH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                albumAutoFilmChosenResultImpl.LJIIJJI(c1875930yo82, list2, intent2);
                            }
                        });
                        return;
                    }
                    this.a.LJIIJJI(c1875930yo8, list, intent);
                }
            });
        } else {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS156S0400000_37(this, (AlbumAutoFilmChosenResultImpl) list, (List<C756170Tee>) c1875930yo8, (C1875930yo8) intent, (Intent) 9));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AlbumAutoFilmChosenResultImpl(androidx.fragment.app.FragmentActivity r3, androidx.lifecycle.LifecycleOwner r4, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r5, com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom r6) {
        /*
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "shortVideoContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "mvSource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r2.<init>()
            r2.a = r3
            r2.b = r4
            r2.c = r5
            r2.d = r6
            r0 = 649(0x289, float:9.1E-43)
            kotlin.jvm.internal.AFLambdaS335S0000000_37 r0 = kotlin.jvm.internal.AFLambdaS335S0000000_37.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS335S0000000_37 r0 = (kotlin.jvm.internal.AFLambdaS335S0000000_37) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r2.g = r0
            kotlin.jvm.internal.ALambdaS868S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS868S0100000_37
            r0 = 361(0x169, float:5.06E-43)
            r1.<init>(r2, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r2.h = r0
            r0 = 647(0x287, float:9.07E-43)
            kotlin.jvm.internal.AFLambdaS335S0000000_37 r0 = kotlin.jvm.internal.AFLambdaS335S0000000_37.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS335S0000000_37 r0 = (kotlin.jvm.internal.AFLambdaS335S0000000_37) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r2.k = r0
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r5.U6
            if (r0 == 0) goto L86
            boolean r1 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.M(r0)
            r0 = 1
            if (r1 != r0) goto L86
        L53:
            java.lang.String r1 = "getValue(...)"
            if (r0 == 0) goto L7c
            kotlin.Lazy r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.MusicOneClickFilmPanelName.LIZ
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L60:
            kotlin.jvm.internal.ALambdaS868S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS868S0100000_37
            r0 = 362(0x16a, float:5.07E-43)
            r1.<init>(r2, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r2.l = r0
            r0 = 648(0x288, float:9.08E-43)
            kotlin.jvm.internal.AFLambdaS335S0000000_37 r0 = kotlin.jvm.internal.AFLambdaS335S0000000_37.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS335S0000000_37 r0 = (kotlin.jvm.internal.AFLambdaS335S0000000_37) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r2.f12269m = r0
            return
        L7c:
            kotlin.Lazy r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsSmartAlbumPanelName.LIZ
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L60
        L86:
            r0 = 0
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl.<init>(androidx.fragment.app.FragmentActivity, androidx.lifecycle.LifecycleOwner, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom):void");
    }

    public static void LJFF(EventMapBuilder eventMapBuilder, String str, long j, long j2, String str2) {
        if (j == 0) {
            eventMapBuilder.appendParam(str, 0);
            return;
        }
        if (j <= 0) {
            return;
        }
        if (j2 > 0) {
            eventMapBuilder.appendParam(str, j2 - j);
        }
        if (j2 > 0) {
            return;
        }
        eventMapBuilder.appendParam("cancel_stage", str2);
    }

    public final void LJIIL(int i, int i2, int i3, int i4, String str) {
        CreativeMonitorExperiment.LJII("tools_album_auto_film_performance", new ALambdaS0S1104000_37(i, str, i2, i3, i4, this, 1));
    }

    public final void LJIILIIL(final int i, final int i2, final int i3, final int i4, final String str) {
        CreativeMonitorExperiment.LJII("tools_album_auto_film_fetch_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl$mobResultCount$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String shootWay = this.this$0.c.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("count", i2);
                creativeMobEvent.appendParam("error_msg", str);
                creativeMobEvent.appendParam("video_cnt", i3);
                creativeMobEvent.appendParam("pic_cnt", i4);
                creativeMobEvent.appendParam("expect_count", ((Number) ToolsSmartAlbumPanelCount.LIZ.getValue()).intValue());
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "preset");
                return Unit.INSTANCE;
            }
        });
    }
}
