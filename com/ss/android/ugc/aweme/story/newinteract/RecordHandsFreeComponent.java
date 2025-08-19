package com.ss.android.ugc.aweme.story.newinteract;

import X.AbstractC2274651Dts;
import X.C0R04;
import X.C0RBX;
import X.C1339120kqJ;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693070R0k;
import X.C693100R0n;
import X.InterfaceC2384761IGx;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC686860Qq9;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeComponent;
import com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeState;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemId;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS7S1000100_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordHandsFreeComponent extends UIStateComponent<C0R04, RecordHandsFreeState, C693100R0n> implements C0R04, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final ShortVideoContext c;
    public final Rect d;
    public boolean e;
    public final C680160QfL f;
    public final C680150QfK g;
    public long h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Object> f12870m;
    public final MutableLiveData<JediIntEvent> n;
    public final int o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12871t;
    public final Function0<RecordHandsFreeState> u;
    public final Function0<C693100R0n> v;
    public final C693070R0k w;

    @Override // X.C0R04
    public final MutableLiveData EH0() {
        return this.n;
    }

    @Override // X.C0R04
    public final MutableLiveData JC() {
        return this.i;
    }

    @Override // X.C0R04
    public final MutableLiveData Rd1() {
        return this.f12870m;
    }

    @Override // X.C0R04
    public final MutableLiveData Yt() {
        return this.j;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<RecordHandsFreeState> getDefaultStates() {
        return this.u;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C693100R0n> getSceneActions() {
        return this.v;
    }

    @Override // X.C0R04
    public final C693070R0k gy0() {
        return this.w;
    }

    @Override // X.C0R04
    public final MutableLiveData uT0() {
        return this.k;
    }

    public final InterfaceC689590QuY s0() {
        return (InterfaceC689590QuY) this.p.getValue(this, x[2]);
    }

    public final InterfaceC692890Qzs t0() {
        return (InterfaceC692890Qzs) this.r.getValue(this, x[4]);
    }

    public final RecordHandsFreeScene u0() {
        return (RecordHandsFreeScene) this.f12871t.getValue();
    }

    public final InterfaceC687510QrC x0() {
        return (InterfaceC687510QrC) this.q.getValue(this, x[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordHandsFreeComponent.class, "recordToolBarRootApi", "getRecordToolBarRootApi()Lcom/ss/android/ugc/gamora/recorder/toolbar/root/RecordToolbarRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordHandsFreeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordHandsFreeComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordHandsFreeComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordHandsFreeComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordHandsFreeComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void hide() {
        String tabName;
        CameraShootMode cameraShootModeD2;
        if (!this.e) {
            return;
        }
        if (this.h != -1) {
            InterfaceC689590QuY interfaceC689590QuYS0 = s0();
            if (interfaceC689590QuYS0 == null || (tabName = interfaceC689590QuYS0.P1()) == null) {
                InterfaceC687510QrC interfaceC687510QrCX0 = x0();
                if (interfaceC687510QrCX0 != null && (cameraShootModeD2 = interfaceC687510QrCX0.d2()) != null) {
                    tabName = cameraShootModeD2.getUiTag();
                } else {
                    tabName = "";
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            CreativeMonitorExperiment.LJII("hands_free_turn_off", new ALambdaS7S1000100_16(tabName, jCurrentTimeMillis, 2));
        }
        this.h = -1L;
        this.i.setValue(Boolean.FALSE);
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            return;
        }
        setState(AFLambdaS371S0000000_16.get$arr$(391));
        if (this.b.isAdded(u0())) {
            this.b.hide(u0());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        attachStateAndAction(u0());
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 880));
        }
        if (this.a.LIZLLL(C0RBX.class)) {
            whenReadyOrThrowInternal(this.a, C0RBX.class, new ALambdaS900S0100000_16(this, 881));
        }
        if (this.a.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        }
    }

    @Override // X.C0R04
    public final void ho(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    @Override // X.C0R04
    public final void Eg0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.getGlobalVisibleRect(this.d);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-D RecordHandsFreeComponent-updateViewRect: ");
        sb.append(this.d);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [X.0R0k] */
    public RecordHandsFreeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = diContainer;
        this.b = parentScene;
        this.c = shortVideoContext;
        this.d = new Rect();
        this.e = true;
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC686860Qq9.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.h = -1L;
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f12870m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = 60000;
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.r = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.s = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f12871t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 899));
        this.u = AFLambdaS314S0000000_16.get$arr$(739);
        this.v = new ALambdaS847S0100000_16(this, 900);
        this.w = new InterfaceC2384761IGx() { // from class: X.0R0k
            public float LIZ;
            public float LIZIZ;
            public float LIZJ;
            public float LIZLLL;

            @Override // X.InterfaceC2384761IGx
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC2384761IGx
            public final boolean LIZJ() {
                Boolean value;
                RecordHandsFreeComponent recordHandsFreeComponent = this.LJ;
                if (!recordHandsFreeComponent.e || (value = recordHandsFreeComponent.k.getValue()) == null) {
                    return false;
                }
                return value.booleanValue();
            }

            @Override // X.InterfaceC2384761IGx
            public final boolean LIZIZ() {
                if (!this.LJ.e) {
                    return false;
                }
                if (this.LIZ == 0.0f && this.LIZIZ == 0.0f) {
                    return false;
                }
                float f = this.LIZJ;
                float f2 = this.LIZLLL;
                if (f >= 0.0f || Math.abs(f) < Math.abs(f2)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2384761IGx
            public final void LJJJLZIJ() {
                String str;
                String tabName;
                CameraShootMode cameraShootModeD2;
                int iLIZIZ;
                CameraShootMode cameraShootModeD22;
                FeatureConfig featureConfig;
                PageCamera pageCamera;
                FeatureCamera feature;
                String strP1;
                InterfaceC692730Qzc interfaceC692730QzcUQ;
                InterfaceC684770Qmm interfaceC684770Qmm;
                RecordHandsFreeComponent recordHandsFreeComponent = this.LJ;
                if (recordHandsFreeComponent.e) {
                    RecordHandsFreeState recordHandsFreeState = (RecordHandsFreeState) recordHandsFreeComponent.getSceneStatesContainer().getState();
                    boolean z = true;
                    if ((recordHandsFreeState.isRecording() || ((interfaceC684770Qmm = (InterfaceC684770Qmm) recordHandsFreeComponent.findReadyComponent(recordHandsFreeComponent, InterfaceC684770Qmm.class)) != null && interfaceC684770Qmm.OD(RecordDockBarSlotItemId.HANDS_FREE))) && recordHandsFreeState.getTouchingArea()) {
                        recordHandsFreeComponent.setState(AFLambdaS371S0000000_16.get$arr$(392));
                        MutableLiveData<Boolean> mutableLiveData = recordHandsFreeComponent.i;
                        Boolean bool = Boolean.FALSE;
                        mutableLiveData.setValue(bool);
                        MutableLiveData<Boolean> mutableLiveData2 = recordHandsFreeComponent.l;
                        Boolean bool2 = Boolean.TRUE;
                        mutableLiveData2.setValue(bool2);
                        recordHandsFreeComponent.j.setValue(bool2);
                        if (recordHandsFreeComponent.b.isAdded(recordHandsFreeComponent.u0())) {
                            recordHandsFreeComponent.b.hide(recordHandsFreeComponent.u0());
                        }
                        C680150QfK c680150QfK = recordHandsFreeComponent.g;
                        KProperty<?>[] kPropertyArr = RecordHandsFreeComponent.x;
                        if (((C0R1H) c680150QfK.getValue(recordHandsFreeComponent, kPropertyArr[1])).getCameraFacing() == 1) {
                            str = "front";
                        } else {
                            str = "back";
                        }
                        InterfaceC689590QuY interfaceC689590QuYS0 = recordHandsFreeComponent.s0();
                        String uiTag = "";
                        if (interfaceC689590QuYS0 == null || (tabName = interfaceC689590QuYS0.P1()) == null) {
                            InterfaceC687510QrC interfaceC687510QrCX0 = recordHandsFreeComponent.x0();
                            if (interfaceC687510QrCX0 == null || (cameraShootModeD2 = interfaceC687510QrCX0.d2()) == null) {
                                tabName = "";
                            } else {
                                tabName = cameraShootModeD2.getUiTag();
                            }
                        }
                        Intrinsics.checkNotNullParameter(tabName, "tabName");
                        CreativeMonitorExperiment.LJII("hands_free_turn_on", new ALambdaS23S2000000_16(tabName, str, 10));
                        recordHandsFreeComponent.c.getEditReportModel().setHandsFree(bool2);
                        recordHandsFreeComponent.h = System.currentTimeMillis();
                        recordHandsFreeComponent.f12870m.setValue(new Object());
                        InterfaceC686860Qq9 interfaceC686860Qq9 = (InterfaceC686860Qq9) recordHandsFreeComponent.f.getValue(recordHandsFreeComponent, kPropertyArr[0]);
                        if (interfaceC686860Qq9 != null && (interfaceC692730QzcUQ = interfaceC686860Qq9.UQ()) != null) {
                            iLIZIZ = interfaceC692730QzcUQ.LIZIZ();
                        } else {
                            iLIZIZ = 15;
                        }
                        if (recordHandsFreeComponent.c.b.u == null) {
                            z = false;
                        }
                        InterfaceC689590QuY interfaceC689590QuYS02 = recordHandsFreeComponent.s0();
                        if (interfaceC689590QuYS02 != null && (strP1 = interfaceC689590QuYS02.P1()) != null) {
                            uiTag = strP1;
                        } else {
                            InterfaceC687510QrC interfaceC687510QrCX02 = recordHandsFreeComponent.x0();
                            if (interfaceC687510QrCX02 != null && (cameraShootModeD22 = interfaceC687510QrCX02.d2()) != null) {
                                uiTag = cameraShootModeD22.getUiTag();
                            }
                        }
                        if (C687760Qrb.LIZLLL(uiTag) && iLIZIZ < recordHandsFreeComponent.o && !z) {
                            ShortVideoContext shortVideoContext2 = recordHandsFreeComponent.c;
                            if (!shortVideoContext2.R4) {
                                Creation creation = shortVideoContext2.U6;
                                if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || !Intrinsics.areEqual(feature.getHandsFreeChangeRecordDuration(), bool)) {
                                    ShortVideoContext shortVideoContext3 = recordHandsFreeComponent.c;
                                    long j = shortVideoContext3.b.b;
                                    int i = recordHandsFreeComponent.o;
                                    long j2 = i;
                                    if (j >= j2) {
                                        int i2 = (shortVideoContext3.X6 > j2 ? 1 : (shortVideoContext3.X6 == j2 ? 0 : -1));
                                        return;
                                    } else {
                                        recordHandsFreeComponent.n.setValue(new JediIntEvent(i));
                                        recordHandsFreeComponent.c.LJIJJ().setTimeChangedByHandsFree(bool2);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    recordHandsFreeComponent.setState(new ALambdaS900S0100000_16(recordHandsFreeComponent, 883));
                    MutableLiveData<Boolean> mutableLiveData3 = recordHandsFreeComponent.l;
                    Boolean bool3 = Boolean.FALSE;
                    mutableLiveData3.setValue(bool3);
                    recordHandsFreeComponent.j.setValue(bool3);
                }
            }

            @Override // X.InterfaceC2384761IGx
            public final float LJ(float f, float f2) {
                float f3 = this.LIZ;
                if (f3 == 0.0f && this.LIZIZ == 0.0f) {
                    return f2;
                }
                float f4 = f - f3;
                float f5 = f2 - this.LIZIZ;
                if (f4 < 0.0f) {
                    if (f4 < 0.0f && Math.abs(f4) >= Math.abs(f5)) {
                        return 0.0f;
                    }
                    return f5 - f4;
                }
                return f5;
            }

            @Override // X.InterfaceC2384761IGx
            public final void onDown(float f, float f2) {
                if (!this.LJ.e) {
                    return;
                }
                this.LIZ = f;
                this.LIZIZ = f2;
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ZAG-D RecordHandsFreeComponent-onDown: {");
                sb.append(f);
                sb.append(',');
                sb.append(f2);
                sb.append('}');
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2384761IGx
            public final void LIZ(float f, float f2) {
                int i;
                InterfaceC684770Qmm interfaceC684770Qmm;
                RecordHandsFreeComponent recordHandsFreeComponent = this.LJ;
                if (!recordHandsFreeComponent.e) {
                    return;
                }
                this.LIZJ = f - this.LIZ;
                this.LIZLLL = f2 - this.LIZIZ;
                Point point = new Point((int) f, (int) f2);
                if (recordHandsFreeComponent.e) {
                    if (((RecordHandsFreeState) recordHandsFreeComponent.getSceneStatesContainer().getState()).isRecording() || ((interfaceC684770Qmm = (InterfaceC684770Qmm) recordHandsFreeComponent.findReadyComponent(recordHandsFreeComponent, InterfaceC684770Qmm.class)) != null && interfaceC684770Qmm.OD(RecordDockBarSlotItemId.HANDS_FREE))) {
                        int i2 = point.x;
                        Rect rect = recordHandsFreeComponent.d;
                        if (i2 > rect.left && i2 < rect.right && (i = point.y) > rect.top && i < rect.bottom) {
                            recordHandsFreeComponent.i.setValue(Boolean.TRUE);
                            recordHandsFreeComponent.setState(AFLambdaS371S0000000_16.get$arr$(393));
                            MutableLiveData<Boolean> mutableLiveData = recordHandsFreeComponent.l;
                            Boolean bool = Boolean.FALSE;
                            mutableLiveData.setValue(bool);
                            recordHandsFreeComponent.j.setValue(bool);
                            return;
                        }
                        MutableLiveData<Boolean> mutableLiveData2 = recordHandsFreeComponent.i;
                        Boolean bool2 = Boolean.FALSE;
                        mutableLiveData2.setValue(bool2);
                        recordHandsFreeComponent.setState(AFLambdaS371S0000000_16.get$arr$(394));
                        recordHandsFreeComponent.l.setValue(bool2);
                        recordHandsFreeComponent.j.setValue(bool2);
                    }
                }
            }
        };
    }
}
