package com.ss.android.ugc.aweme.shortvideo.ui.common.components.materialscheck;

import X.AbstractC428100Gjl;
import X.C0TF3;
import X.C428060Gjh;
import X.C428070Gji;
import X.C428080Gjj;
import X.C428090Gjk;
import X.C428130Gjo;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.HandlerC276560Alv;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC428120Gjn;
import X.InterfaceC428140Gjp;
import X.InterfaceC680210QfQ;
import Y.AConsumerS97S0100000_9;
import android.os.SystemClock;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.publish.MaterialUtils;
import com.ss.android.ugc.aweme.publish.PublishFailOpt2;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishCoverProduceLimitTimeSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.materialscheck.MaterialsCheckComponent;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS26S0200100_9;
import kotlin.jvm.internal.ALambdaS72S0100100_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class MaterialsCheckComponent extends LogicComponent<InterfaceC428120Gjn> implements InterfaceC428120Gjn, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public Disposable d;
    public final C0TF3 e;
    public volatile AbstractC428100Gjl f;
    public final String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.InterfaceC428120Gjn
    public final AbstractC428100Gjl tn0() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MaterialsCheckComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MaterialsCheckComponent.class, "debugBoardApi", "getDebugBoardApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/debugboard/DebugBoardApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.d = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.materialscheck.MaterialsCheckComponent.onCreate.1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) throws UnsupportedBranchException {
                C428090Gjk c428090Gjk;
                AbstractC428100Gjl c428080Gjj;
                String originResourcePath;
                Intrinsics.checkNotNullParameter(it, "it");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                MaterialsCheckComponent materialsCheckComponent = MaterialsCheckComponent.this;
                int i = 0;
                PublishData publishData = ((PublishPageParams) materialsCheckComponent.b.getValue(materialsCheckComponent, MaterialsCheckComponent.h[0])).a;
                if (!(publishData instanceof EditModelPublishData)) {
                    if (publishData instanceof CreationDataPublishData) {
                        CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                        MaterialsCheckComponent.this.getClass();
                        Iterator<T> it2 = creationData.getEditorData().getPackData().iterator();
                        loop0: while (true) {
                            if (it2.hasNext()) {
                                T next = it2.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) next).getOriginDataList()) {
                                    if (StringExtKt.isNotNullOrEmpty(infiniClipOriginalData.getDraftDirFilePath())) {
                                        originResourcePath = infiniClipOriginalData.getDraftDirFilePath();
                                    } else {
                                        originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                                    }
                                    if (!NetworkUtils.LIZJ(originResourcePath)) {
                                        if (FileUtils.LJIIJ(originResourcePath) <= 0) {
                                            c428090Gjk = new C428090Gjk(i, originResourcePath, infiniClipOriginalData.getFrom(), "0kb");
                                            break loop0;
                                        }
                                        if (((PublishFailOpt2.Config) PublishFailOpt2.LIZIZ.getValue()).getEditorToPublishCheckFileOpt()) {
                                            int i3 = C428060Gjh.LIZ[infiniClipOriginalData.getType().ordinal()];
                                            if (i3 != 1) {
                                                if (i3 != 2) {
                                                    if (i3 != 3) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                } else if (!MaterialUtils.LIZ(originResourcePath, MaterialUtils.MaterialType.IMAGE)) {
                                                    c428090Gjk = new C428090Gjk(i, originResourcePath, infiniClipOriginalData.getFrom(), "image_corrupt");
                                                    break loop0;
                                                }
                                            } else if (!MaterialUtils.LIZ(originResourcePath, MaterialUtils.MaterialType.VIDEO)) {
                                                c428090Gjk = new C428090Gjk(i, originResourcePath, infiniClipOriginalData.getFrom(), "video_corrupt");
                                                break loop0;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                i = i2;
                            } else {
                                c428090Gjk = null;
                                break;
                            }
                        }
                        MaterialsCheckComponent materialsCheckComponent2 = MaterialsCheckComponent.this;
                        if (c428090Gjk == null) {
                            c428080Gjj = C428070Gji.LIZ;
                        } else {
                            C0TF3 c0tf3 = materialsCheckComponent2.e;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("error! ");
                            sb.append(c428090Gjk.LIZ);
                            sb.append(' ');
                            sb.append(c428090Gjk.LIZ);
                            c0tf3.LIZ(StringBuilderCache.release(sb));
                            c428080Gjj = new C428080Gjj(c428090Gjk);
                        }
                        materialsCheckComponent2.getClass();
                        Intrinsics.checkNotNullParameter(c428080Gjj, "<set-?>");
                        materialsCheckComponent2.f = c428080Gjj;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        CreativeMonitorExperiment.LJII("editor_next_check_materials_valid", new ALambdaS26S0200100_9(creationData, c428090Gjk, jElapsedRealtime2, 5));
                        C0TF3 c0tf32 = MaterialsCheckComponent.this.e;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("all pack pass ");
                        sb2.append(jElapsedRealtime2);
                        sb2.append("ms");
                        c0tf32.LIZJ(StringBuilderCache.release(sb2));
                        MaterialsCheckComponent materialsCheckComponent3 = MaterialsCheckComponent.this;
                        MapModeKtxKt.runOnUiThread(materialsCheckComponent3, 0L, new ALambdaS72S0100100_9(materialsCheckComponent3, jElapsedRealtime2, 2));
                        return;
                    }
                    throw new IllegalStateException();
                }
                ((EditModelPublishData) publishData).getEditModel();
                throw new UnsupportedBranchException();
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(378), 58), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(379), 58));
        HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
        QmiHandler.setName2(handlerC276560Alv, "MaterialsCheckComponent_onCreate");
        handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0Gjm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual(this.a.f, C428130Gjo.LIZ)) {
                    MaterialsCheckComponent materialsCheckComponent = this.a;
                    C428070Gji c428070Gji = C428070Gji.LIZ;
                    materialsCheckComponent.getClass();
                    Intrinsics.checkNotNullParameter(c428070Gji, "<set-?>");
                    materialsCheckComponent.f = c428070Gji;
                }
            }
        }, PublishCoverProduceLimitTimeSwitch.LIZ());
    }

    public MaterialsCheckComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC428140Gjp.class);
        this.e = new C0TF3("MaterialsCheckComponent");
        this.f = C428130Gjo.LIZ;
        this.g = "MaterialsCheckComponent";
    }
}
